package com.ridsys.rsms.TELECAS;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

import static java.nio.charset.StandardCharsets.US_ASCII;

public class Communication {
	 public static final int Success = 0;
	    public static final int ErrorCannotConnectToServer = -1;
	    public static final int ErrorServerNotRespond = -2;
	    public static final int ErrorCannotReceiveMessageHead = -3;
	    public static final int ErrorCannotReceiveMessageBody = -4;
	    public static final int ErrorServerRespondErrorMessage = -5;
	    public static final int ErrorUnkownError = -6;
	    public static final int ErrorCannotCreateProgram = -7;
	    public static final int ErrorCannotDeleteProgram = -8;
	    public static final int ErrorCannotGetProgramList = -9;
	    public static final int ErrorCannotCreatePpv = -10;

	    private static final int authCreate = 0x5a;
	    private static final int authDelete = 0xa5;

	    private static int receiveMessage(CommMessage commMessage, InputStream inputStream, byte[] inputBuffer) throws IOException {
	        int ret = inputStream.read(inputBuffer, 0, Utils.MessageHeadLength);
	        if (ret < Utils.MessageHeadLength) {
	            return ErrorCannotReceiveMessageHead;
	        }
	        commMessage.ParseMessage(inputBuffer, Utils.MessageHeadLength);
	        int rest = inputStream.read(inputBuffer, ret,
	                commMessage.GteMessageLength() + Utils.MessageHeadLength - ret);
	        if (rest < commMessage.GteMessageLength() + Utils.MessageHeadLength - ret) {
	            return ErrorCannotReceiveMessageBody;
	        }
	        commMessage.ParseMessage(inputBuffer, Utils.MessageHeadLength + commMessage.GteMessageLength());
	        return Communication.Success;
	    }

	    private static int setupChannel(int channelId, CommMessage commMessage, InputStream inputStream, OutputStream outputStream, byte[] outputBuffer, byte[] inputBuffer) throws IOException {
	        int pkgLen = Utils.ChannelSetup(Utils.ProtocolVersion, channelId, outputBuffer);
	        outputStream.write(outputBuffer, 0, pkgLen);
	        int result = receiveMessage(commMessage, inputStream, inputBuffer);
	        if (result != Communication.Success) {
	            return result;
	        }

	        if (commMessage.GetMessageType() != Utils.MessageSmsCasChannelStatus) {
	            return ErrorServerRespondErrorMessage;
	        }
	        return Communication.Success;
	    }

	    private static int sendEntitle(int channelId, CommMessage commMessage, InputStream inputStream,
	            OutputStream outputStream, byte[] outputBuffer, byte[] inputBuffer,
	            byte[] cache, EntitleOfSubscriber entitleOfSubscriber) throws IOException {
	        int pkgLen;
	        int result;
	        int dataLength = 0;
	        int groupSize = entitleOfSubscriber.EntitlePpcs.length;
	        dataLength += Utils.PackageWord(groupSize, cache, dataLength);
	        for (EntitlePpc entitlePpc : entitleOfSubscriber.EntitlePpcs) {
	            if (entitlePpc.Create) {
	                cache[dataLength++] = authCreate;
	                dataLength += Utils.PackageWord(entitlePpc.ProgramPackageId, cache, dataLength);
	                dataLength += Utils.PackageWord(entitlePpc.ExpireYear, cache, dataLength);
	                cache[dataLength++] = (byte) entitlePpc.ExpireMonth;
	                cache[dataLength++] = (byte) entitlePpc.ExpireDay;
	            } else {
	                cache[dataLength++] = (byte) authDelete;
	                dataLength += Utils.PackageWord(entitlePpc.ProgramPackageId, cache, dataLength);
	            }
	        }
	        //ppv
	        int ppvSize = entitleOfSubscriber.EntitlePpvs.length;
	        dataLength += Utils.PackageWord(ppvSize, cache, dataLength);
	        if (ppvSize > 0) {
	            for (EntitlePpv entitlePpv : entitleOfSubscriber.EntitlePpvs) {
	                dataLength += Utils.PackageWord(entitlePpv.ChannelIndex, cache, dataLength);
	                dataLength += Utils.PackageWord(entitlePpv.PpvCode, cache, dataLength);
	            }
	        }
	        int crc = Utils.Crc32(cache, dataLength);
	        dataLength += Utils.PackageDWord(crc, cache, dataLength);
	        pkgLen = Utils.SubscriberAuthRequest(Utils.ProtocolVersion, channelId,
	                entitleOfSubscriber.CardId, cache, dataLength, outputBuffer);
	        outputStream.write(outputBuffer, 0, pkgLen);
	        result = receiveMessage(commMessage, inputStream, inputBuffer);
	        if (result != Communication.Success) {
	            return result;
	        }
	        if (commMessage.GetMessageType() != Utils.MessageSmsCasSubscriberAuthResponse) {
	            return Utils.ErrorInvalidMessagePackage;
	        }
	        return Communication.Success;
	    }
	    public static int SendAuthDataCards(String serverAddress, int port, int channelId, EntitleOfSubscriber[] entitleOfSubscribers) {
	        if (entitleOfSubscribers == null || entitleOfSubscribers.length == 0) {
	            return Communication.Success;
	        }
	        Socket socket = null;

	        try {
	            CommMessage commMessage = CommMessage.Create();
	            socket = new Socket(serverAddress, port);
	            socket.setSoTimeout(3000);
	            InputStream inputStream = socket.getInputStream();
	            OutputStream outputStream = socket.getOutputStream();

	            byte[] outputBuffer = new byte[10240];
	            byte[] inputBuffer = new byte[1024];

	            int result = setupChannel(channelId, commMessage, inputStream, outputStream, outputBuffer, inputBuffer);
	            if (result != Communication.Success) {
	                return result;
	            }

	            byte[] cache = new byte[10240];
	            for (EntitleOfSubscriber entitleOfSubscriber : entitleOfSubscribers) {
	                //package ppc data
	                result = sendEntitle(channelId, commMessage, inputStream, outputStream, outputBuffer, inputBuffer, cache, entitleOfSubscriber);
	                if (result != Communication.Success) {
	                    return result;
	                }
	            }

	            int pkgLen = Utils.ChannelClose(Utils.ProtocolVersion, channelId, outputBuffer);
	            outputStream.write(outputBuffer, 0, pkgLen);
	        } catch (IOException e) {
	            System.out.println("Exception at SendAuthDataCards: "+e.getMessage());
	            return Communication.ErrorCannotConnectToServer;
	        }
	        return Communication.Success;
	    }

	    public static int SendActiveDataCards(String serverAddress, int port, int channelId, ActiveInfoOfSubscriber[] activeInfoOfSubscribers) {
	        if (activeInfoOfSubscribers == null || activeInfoOfSubscribers.length == 0) {
	            return Communication.Success;
	        }
	        Socket socket = null;
	        try {
	            CommMessage commMessage = CommMessage.Create();
	            socket = new Socket(serverAddress, port);
	            socket.setSoTimeout(3000);
	            InputStream inputStream = socket.getInputStream();
	            OutputStream outputStream = socket.getOutputStream();

	            byte[] outputBuffer = new byte[1024];
	            byte[] inputBuffer = new byte[1024];

	            int result = setupChannel(channelId, commMessage, inputStream, outputStream, outputBuffer, inputBuffer);
	            if (result != Communication.Success) {
	                return result;
	            }

	            byte[] cache = new byte[1024];
	            for (ActiveInfoOfSubscriber activeInfoOfSubscriber : activeInfoOfSubscribers) {
	                int pkgLen = Utils.CreateSmartcardRequest(Utils.ProtocolVersion, channelId,
	                        activeInfoOfSubscriber.CardId, activeInfoOfSubscriber.AreaCode, outputBuffer);
	                outputStream.write(outputBuffer, 0, pkgLen);
	                result = receiveMessage(commMessage, inputStream, inputBuffer);
	                if (result != Communication.Success) {
	                    return result;
	                }
	                if (commMessage.GetMessageType() != Utils.MessageSmsCasCreateSmartcardResponse) {
	                    return Utils.ErrorInvalidMessagePackage;
	                }
	            }
	            int pkgLen = Utils.ChannelClose(Utils.ProtocolVersion, channelId, outputBuffer);
	            outputStream.write(outputBuffer, 0, pkgLen);
	        } catch (Exception e) {
	            return Communication.ErrorCannotConnectToServer;
	        }
	        return Communication.Success;
	    }
//
//	    public static int AddSubscriberToBlacklist(String serverAddress, int port, int channelId, int cardId) {
//	        Socket socket = null;
//	        try {
//	            CommMessage commMessage = CommMessage.Create();
//	            socket = new Socket(serverAddress, port);
//	            socket.setSoTimeout(3000);
//	            InputStream inputStream = socket.getInputStream();
//	            OutputStream outputStream = socket.getOutputStream();
//
//	            byte[] outputBuffer = new byte[1024];
//	            byte[] inputBuffer = new byte[1024];
//
//	            int result = setupChannel(channelId, commMessage, inputStream, outputStream, outputBuffer, inputBuffer);
//	            if (result != Communication.Success) {
//	                return result;
//	            }
//
//	            int pkgLen = Utils.AddBlacklistItemRequest(Utils.ProtocolVersion, channelId, cardId, outputBuffer);
//	            outputStream.write(outputBuffer, 0, pkgLen);
//	            result = receiveMessage(commMessage, inputStream, inputBuffer);
//	            if (result != Communication.Success) {
//	                return result;
//	            }
//	            if (commMessage.GetMessageType() != Utils.MessageSmsCasAddBlacklistItemResponse) {
//	                return ErrorServerRespondErrorMessage;
//	            }
//	            pkgLen = Utils.ChannelClose(Utils.ProtocolVersion, channelId, outputBuffer);
//	            outputStream.write(outputBuffer, 0, pkgLen);
//	        } catch (Exception e) {
//	            return Communication.ErrorCannotConnectToServer;
//	        }
//	        return Communication.Success;
//	    }
//
//	    public static int CreateProgramChannel(String serverAddress, int port, int channelId,
//	            ProgramChannel channel) {
//	        Socket socket = null;
//	        try {
//	            CommMessage commMessage = CommMessage.Create();
//	            socket = new Socket(serverAddress, port);
//	            socket.setSoTimeout(3000);
//	            InputStream inputStream = socket.getInputStream();
//	            OutputStream outputStream = socket.getOutputStream();
//
//	            byte[] outputBuffer = new byte[1024];
//	            byte[] inputBuffer = new byte[1024];
//
//	            int result = setupChannel(channelId, commMessage, inputStream, outputStream, outputBuffer, inputBuffer);
//	            if (result != Communication.Success) {
//	                return result;
//	            }
//	            byte[] cache = new byte[1024];
//	            int len = channel.Package(cache);
//	            int crc = Utils.Crc32(cache, len);
//	            len += Utils.PackageDWord(crc, cache, len);
//	            int pkgLen = Utils.CreateProgramChannelRequest(Utils.ProtocolVersion, channelId, cache, len, outputBuffer);
//	            outputStream.write(outputBuffer, 0, pkgLen);
//	            result = receiveMessage(commMessage, inputStream, inputBuffer);
//	            if (result != Communication.Success) {
//	                return result;
//	            }
//	            if (commMessage.GetMessageType() != Utils.MessageSmsCasCreateProgramChannelResponse) {
//	                return ErrorServerRespondErrorMessage;
//	            }
//	            pkgLen = Utils.ChannelClose(Utils.ProtocolVersion, channelId, outputBuffer);
//	            outputStream.write(outputBuffer, 0, pkgLen);
//	        } catch (Exception e) {
//	            return Communication.ErrorCannotConnectToServer;
//	        }
//	        return Communication.Success;
//	    }
//
//	    //here, the parameter productId is the ProductId of the program channel to be delete
//	    public static int DeleteProgramChannel(String serverAddress, int port, int channelId, int productId) {
//	        Socket socket = null;
//	        try {
//	            CommMessage commMessage = CommMessage.Create();
//	            socket = new Socket(serverAddress, port);
//	            socket.setSoTimeout(3000);
//	            InputStream inputStream = socket.getInputStream();
//	            OutputStream outputStream = socket.getOutputStream();
//
//	            byte[] outputBuffer = new byte[1024];
//	            byte[] inputBuffer = new byte[1024];
//
//	            int result = setupChannel(channelId, commMessage, inputStream, outputStream, outputBuffer, inputBuffer);
//	            if (result != Communication.Success) {
//	                return result;
//	            }
//
//	            int pkgLen = Utils.DeleteProgramChannelRequest(Utils.ProtocolVersion, channelId, productId, outputBuffer);
//	            outputStream.write(outputBuffer, 0, pkgLen);
//	            result = receiveMessage(commMessage, inputStream, inputBuffer);
//	            if (result != Communication.Success) {
//	                return result;
//	            }
//	            if (commMessage.GetMessageType() != Utils.MessageSmsCasDeleteProgramChannelResponse) {
//	                return ErrorServerRespondErrorMessage;
//	            }
//	            pkgLen = Utils.ChannelClose(Utils.ProtocolVersion, channelId, outputBuffer);
//	            outputStream.write(outputBuffer, 0, pkgLen);
//	        } catch (Exception e) {
//	            return Communication.ErrorCannotConnectToServer;
//	        }
//	        return Communication.Success;
//	    }
//
//	    public static int GetProgramChannelList(String serverAddress, int port, int channelId,
//	            ArrayList<ProgramChannel> programChannels) {
//	        Socket socket = null;
//	        try {
//	            CommMessage commMessage = CommMessage.Create();
//	            socket = new Socket(serverAddress, port);
//	            socket.setSoTimeout(3000);
//	            InputStream inputStream = socket.getInputStream();
//	            OutputStream outputStream = socket.getOutputStream();
//
//	            byte[] outputBuffer = new byte[1024];
//	            byte[] inputBuffer = new byte[1024];
//
//	            int result = setupChannel(channelId, commMessage, inputStream, outputStream, outputBuffer, inputBuffer);
//	            if (result != Communication.Success) {
//	                return result;
//	            }
//
//	            int pkgLen = Utils.GetProgramChannelListRequest(Utils.ProtocolVersion, channelId, outputBuffer);
//	            outputStream.write(outputBuffer, 0, pkgLen);
//	            result = receiveMessage(commMessage, inputStream, inputBuffer);
//	            if (result != Communication.Success) {
//	                return result;
//	            }
//	            if (commMessage.GetMessageType() != Utils.MessageSmsCasGetProgramChannelListResponse) {
//	                return ErrorServerRespondErrorMessage;
//	            }
//	            WordParameter wordParameter = new WordParameter();
//	            if (!commMessage.GetProductSize(wordParameter)) {
//	                return ErrorCannotGetProgramList;
//	            }
//	            for (int channelIndex = 0; channelIndex < wordParameter.value; ++channelIndex) {
//	                pkgLen = Utils.GetProgramChannelRequest(Utils.ProtocolVersion, channelId, channelIndex, outputBuffer);
//	                outputStream.write(outputBuffer, 0, pkgLen);
//	                result = receiveMessage(commMessage, inputStream, inputBuffer);
//	                if (result != Communication.Success) {
//	                    return result;
//	                }
//	                if (commMessage.GetMessageType() == Utils.MessageSmsCasGetProgramChannelResponse) {
//	                    Parameter parameter = new Parameter();
//	                    if (commMessage.GetProductData(parameter)) {
//	                        int crc = Utils.Crc32(parameter.parameter, parameter.parameterLength - 4);
//	                        int receivedCrc = Utils.byteArrayToInt(parameter.parameter, parameter.parameterLength - 4);
//	                        if (crc == receivedCrc) {
//	                            ProgramChannel item = new ProgramChannel();
//	                            item.Unpackage(parameter.parameter);
//	                            programChannels.add(item);
//	                        }
//	                    }
//	                }
//	            }
//	            pkgLen = Utils.ChannelClose(Utils.ProtocolVersion, channelId, outputBuffer);
//	            outputStream.write(outputBuffer, 0, pkgLen);
//	        } catch (Exception e) {
//	            return Communication.ErrorCannotConnectToServer;
//	        }
//	        return Communication.Success;
//	    }
//
//	    public static int CreateProgramPackage(String serverAddress, int port, int channelId, ProgramPackage programPackage) {
//	        Socket socket = null;
//	        try {
//	            CommMessage commMessage = CommMessage.Create();
//	            socket = new Socket(serverAddress, port);
//	            socket.setSoTimeout(3000);
//	            InputStream inputStream = socket.getInputStream();
//	            OutputStream outputStream = socket.getOutputStream();
//
//	            byte[] outputBuffer = new byte[1024];
//	            byte[] inputBuffer = new byte[1024];
//
//	            int result = setupChannel(channelId, commMessage, inputStream, outputStream, outputBuffer, inputBuffer);
//	            if (result != Communication.Success) {
//	                return result;
//	            }
//	            byte[] cache = new byte[4096];
//	            int len = programPackage.Package(cache);
//	            int crc = Utils.Crc32(cache, len);
//	            len += Utils.PackageDWord(crc, cache, len);
//
//	            int pkgLen = Utils.CreateProgramPackageRequest(Utils.ProtocolVersion, channelId, cache, len, outputBuffer);
//	            outputStream.write(outputBuffer, 0, pkgLen);
//	            result = receiveMessage(commMessage, inputStream, inputBuffer);
//	            if (result != Communication.Success) {
//	                return result;
//	            }
//	            if (commMessage.GetMessageType() != Utils.MessageSmsCasCreateProgramPackageResponse) {
//	                return ErrorServerRespondErrorMessage;
//	            }
//	            pkgLen = Utils.ChannelClose(Utils.ProtocolVersion, channelId, outputBuffer);
//	            outputStream.write(outputBuffer, 0, pkgLen);
//	        } catch (Exception e) {
//	            return Communication.ErrorCannotConnectToServer;
//	        }
//	        return Communication.Success;
//	    }
//
//	    public static int DeleteProgramPackage(String serverAddress, int port, int channelId, int productId) {
//	        Socket socket = null;
//	        try {
//	            CommMessage commMessage = CommMessage.Create();
//	            socket = new Socket(serverAddress, port);
//	            socket.setSoTimeout(3000);
//	            InputStream inputStream = socket.getInputStream();
//	            OutputStream outputStream = socket.getOutputStream();
//
//	            byte[] outputBuffer = new byte[1024];
//	            byte[] inputBuffer = new byte[1024];
//
//	            int result = setupChannel(channelId, commMessage, inputStream, outputStream, outputBuffer, inputBuffer);
//	            if (result != Communication.Success) {
//	                return result;
//	            }
//
//	            int pkgLen = Utils.DeleteProgramPackageRequest(Utils.ProtocolVersion, channelId, productId, outputBuffer);
//	            outputStream.write(outputBuffer, 0, pkgLen);
//	            result = receiveMessage(commMessage, inputStream, inputBuffer);
//	            if (result != Communication.Success) {
//	                return result;
//	            }
//	            if (commMessage.GetMessageType() != Utils.MessageSmsCasDeleteProgramPackageResponse) {
//	                return ErrorServerRespondErrorMessage;
//	            }
//	            pkgLen = Utils.ChannelClose(Utils.ProtocolVersion, channelId, outputBuffer);
//	            outputStream.write(outputBuffer, 0, pkgLen);
//	        } catch (Exception e) {
//	            return Communication.ErrorCannotConnectToServer;
//	        }
//	        return Communication.Success;
//	    }
//
//	    public static int GetProgramPackageList(String serverAddress, int port, int channelId,
//	            ArrayList<ProgramPackage> programPackages) {
//	        Socket socket = null;
//	        try {
//	            CommMessage commMessage = CommMessage.Create();
//	            socket = new Socket(serverAddress, port);
//	            socket.setSoTimeout(3000);
//	            InputStream inputStream = socket.getInputStream();
//	            OutputStream outputStream = socket.getOutputStream();
//
//	            byte[] outputBuffer = new byte[1024];
//	            byte[] inputBuffer = new byte[1024];
//
//	            int result = setupChannel(channelId, commMessage, inputStream, outputStream, outputBuffer, inputBuffer);
//	            if (result != Communication.Success) {
//	                return result;
//	            }
//
//	            int pkgLen = Utils.GetProgramPackageListRequest(Utils.ProtocolVersion, channelId, outputBuffer);
//	            outputStream.write(outputBuffer, 0, pkgLen);
//	            result = receiveMessage(commMessage, inputStream, inputBuffer);
//	            if (result != Communication.Success) {
//	                return result;
//	            }
//	            if (commMessage.GetMessageType() != Utils.MessageSmsCasGetProgramPackageListResponse) {
//	                return ErrorServerRespondErrorMessage;
//	            }
//	            WordParameter wordParameter = new WordParameter();
//	            if (!commMessage.GetProductSize(wordParameter)) {
//	                return ErrorCannotGetProgramList;
//	            }
//	            for (int packageIndex = 0; packageIndex < wordParameter.value; ++packageIndex) {
//	                pkgLen = Utils.GetProgramPackageRequest(Utils.ProtocolVersion, channelId, packageIndex, outputBuffer);
//	                outputStream.write(outputBuffer, 0, pkgLen);
//	                result = receiveMessage(commMessage, inputStream, inputBuffer);
//	                if (result != Communication.Success) {
//	                    return result;
//	                }
//	                if (commMessage.GetMessageType() == Utils.MessageSmsCasGetProgramPackageResponse) {
//	                    Parameter parameter = new Parameter();
//	                    if (commMessage.GetProductData(parameter)) {
//	                        int crc = Utils.Crc32(parameter.parameter, parameter.parameterLength - 4);
//	                        int receivedCrc = Utils.byteArrayToInt(parameter.parameter, parameter.parameterLength - 4);
//	                        if (crc == receivedCrc) {
//	                            ProgramPackage item = new ProgramPackage();
//	                            item.Unpackage(parameter.parameter);
//	                            programPackages.add(item);
//	                        }
//	                    }
//	                }
//	            }
//	            pkgLen = Utils.ChannelClose(Utils.ProtocolVersion, channelId, outputBuffer);
//	            outputStream.write(outputBuffer, 0, pkgLen);
//	        } catch (Exception e) {
//	            return Communication.ErrorCannotConnectToServer;
//	        }
//	        return Communication.Success;
//	    }
//
//	    public static int CreatePpv(String serverAddress, int port, int channelId, Ppv ppv, Integer ppvCode) {
//	        byte[] ppvData = new byte[128];
//	        int byteCount = 0;
//	        ppvData[byteCount++] = (byte) (ppv.ChannelIndex >> 8);
//	        ppvData[byteCount++] = (byte) (ppv.ChannelIndex & 0xff);
//	        ppvData[byteCount++] = (byte) (ppv.StartYear >> 8);
//	        ppvData[byteCount++] = (byte) (ppv.StartYear & 0xff);
//	        ppvData[byteCount++] = (byte) ppv.StartMonth;
//	        ppvData[byteCount++] = (byte) ppv.StartDay;
//	        ppvData[byteCount++] = (byte) ppv.StartHour;
//	        ppvData[byteCount++] = (byte) ppv.StartMinute;
//	        ppvData[byteCount++] = (byte) ppv.StartSecond;
//	        ppvData[byteCount++] = (byte) (ppv.EndYear >> 8);
//	        ppvData[byteCount++] = (byte) (ppv.EndYear & 0xff);
//	        ppvData[byteCount++] = (byte) ppv.EndMonth;
//	        ppvData[byteCount++] = (byte) ppv.EndDay;
//	        ppvData[byteCount++] = (byte) ppv.EndHour;
//	        ppvData[byteCount++] = (byte) ppv.EndMinute;
//	        ppvData[byteCount++] = (byte) ppv.EndSecond;
//
//	        Socket socket = null;
//	        try {
//	            CommMessage commMessage = CommMessage.Create();
//	            socket = new Socket(serverAddress, port);
//	            socket.setSoTimeout(3000);
//	            InputStream inputStream = socket.getInputStream();
//	            OutputStream outputStream = socket.getOutputStream();
//
//	            byte[] outputBuffer = new byte[1024];
//	            byte[] inputBuffer = new byte[1024];
//
//	            int result = setupChannel(channelId, commMessage, inputStream, outputStream, outputBuffer, inputBuffer);
//	            if (result != Communication.Success) {
//	                return result;
//	            }
//
//	            int pkgLen = Utils.CreatePpvRequest(Utils.ProtocolVersion, channelId, ppvData, byteCount, outputBuffer);
//	            outputStream.write(outputBuffer, 0, pkgLen);
//	            result = receiveMessage(commMessage, inputStream, inputBuffer);
//	            if (result != Communication.Success) {
//	                return result;
//	            }
//	            if (commMessage.GetMessageType() != Utils.MessgaeSmsCasCreatePpvResponse) {
//	                return ErrorServerRespondErrorMessage;
//	            }
//	            pkgLen = Utils.ChannelClose(Utils.ProtocolVersion, channelId, outputBuffer);
//	            outputStream.write(outputBuffer, 0, pkgLen);
//	        } catch (Exception e) {
//	            return Communication.ErrorCannotConnectToServer;
//	        }
//	        return Communication.Success;
//	    }
//
	    private static byte[] PackageOsd(Osd osd, boolean stopForceOsd) {
	        byte[] bt = osd.Message.getBytes(US_ASCII);

	        byte[] message = new byte[bt.length + 14 + 4];
	        int msgLen = 0;
	        int position = osd.Position;
	        if (stopForceOsd) {
	            position = 0;
	        }
	        message[msgLen++] = (byte) position;
	        message[msgLen++] = (byte) (osd.Duration >> 8);
	        message[msgLen++] = (byte) (osd.Duration & 0xff);
	        message[msgLen++] = (byte) (bt.length >> 8);
	        message[msgLen++] = (byte) (bt.length & 0xff);
	        message[msgLen++] = (byte) (osd.ServiceId >> 8);
	        message[msgLen++] = (byte) (osd.ServiceId & 0xff);
	        message[msgLen++] = (byte) osd.Foreground.Red;
	        message[msgLen++] = (byte) osd.Foreground.Green;
	        message[msgLen++] = (byte) osd.Foreground.Blue;
	        message[msgLen++] = (byte) osd.Background.Red;
	        message[msgLen++] = (byte) osd.Background.Green;
	        message[msgLen++] = (byte) osd.Background.Blue;
	        message[msgLen++] = (byte) osd.FontSize;

	        for (int i = 0; i < bt.length && i < 1024; ++i) {
	            message[msgLen++] = bt[i];
	        }

	        int crc = Utils.Crc32(message, msgLen);
	        message[msgLen++] = (byte) (crc >> 24);
	        message[msgLen++] = (byte) (crc >> 16);
	        message[msgLen++] = (byte) (crc >> 8);
	        message[msgLen] = (byte) (crc & 0xff);

	        return message;
	    }

	    public static int SendOsd(String serverAddress, int port, int channelId, int cardId, Osd osd) {
	        byte[] osdBytes = PackageOsd(osd, false);
	        Socket socket = null;
	        try {
	            CommMessage commMessage = CommMessage.Create();
	            socket = new Socket(serverAddress, port);
	            socket.setSoTimeout(3000);
	            InputStream inputStream = socket.getInputStream();
	            OutputStream outputStream = socket.getOutputStream();

	            byte[] outputBuffer = new byte[4096];
	            byte[] inputBuffer = new byte[1024];

	            int result = setupChannel(channelId, commMessage, inputStream, outputStream, outputBuffer, inputBuffer);
	            if (result != Communication.Success) {
	                return result;
	            }

	            int pkgLen = Utils.SendMessageRequest(Utils.ProtocolVersion, channelId, cardId, osdBytes, osdBytes.length, outputBuffer);
	            outputStream.write(outputBuffer, 0, pkgLen);
	            result = receiveMessage(commMessage, inputStream, inputBuffer);
	            if (result != Communication.Success) {
	                return result;
	            }
	            if (commMessage.GetMessageType() != Utils.MessageSmsCasSendMessageResponse) {
	                return ErrorServerRespondErrorMessage;
	            }
	            pkgLen = Utils.ChannelClose(Utils.ProtocolVersion, channelId, outputBuffer);
	            outputStream.write(outputBuffer, 0, pkgLen);
	        } catch (Exception e) {
	            return Communication.ErrorCannotConnectToServer;
	        }
	        return Communication.Success;
	    }

	    //areaCode:0~124 125 used      126 is for EmergencyOsd      127 is for All area
	    public static int SendAreaOsd(String serverAddress, int port, int channelId, byte areaCode, Osd osd) {
	        byte[] osdBytes = PackageOsd(osd, false);
	        Socket socket = null;
	        try {
	            CommMessage commMessage = CommMessage.Create();
	            socket = new Socket(serverAddress, port);
	            socket.setSoTimeout(3000);
	            InputStream inputStream = socket.getInputStream();
	            OutputStream outputStream = socket.getOutputStream();

	            byte[] outputBuffer = new byte[4096];
	            byte[] inputBuffer = new byte[1024];

	            int result = setupChannel(channelId, commMessage, inputStream, outputStream, outputBuffer, inputBuffer);
	            if (result != Communication.Success) {
	                return result;
	            }

	            int pkgLen = Utils.SendAreaMessageRequest(Utils.ProtocolVersion, channelId, areaCode, osdBytes, osdBytes.length, outputBuffer);
	            outputStream.write(outputBuffer, 0, pkgLen);
	            result = receiveMessage(commMessage, inputStream, inputBuffer);
	            if (result != Communication.Success) {
	                return result;
	            }
	            if (commMessage.GetMessageType() != Utils.MessageSmsCasSendAreaMessageResponse) {
	                return ErrorServerRespondErrorMessage;
	            }
	            pkgLen = Utils.ChannelClose(Utils.ProtocolVersion, channelId, outputBuffer);
	            outputStream.write(outputBuffer, 0, pkgLen);
	        } catch (Exception e) {
	            return Communication.ErrorCannotConnectToServer;
	        }
	        return Communication.Success;
	    }

	    public static int SendForceOsd(String serverAddress, int port, int channelId, byte areaCode, Osd osd, boolean stop) {
	        byte[] osdBytes = PackageOsd(osd, stop);
	        Socket socket = null;
	        try {
	            CommMessage commMessage = CommMessage.Create();
	            socket = new Socket(serverAddress, port);
	            socket.setSoTimeout(3000);
	            InputStream inputStream = socket.getInputStream();
	            OutputStream outputStream = socket.getOutputStream();

	            byte[] outputBuffer = new byte[4096];
	            byte[] inputBuffer = new byte[1024];

	            int result = setupChannel(channelId, commMessage, inputStream, outputStream, outputBuffer, inputBuffer);
	            if (result != Communication.Success) {
	                return result;
	            }

	            int pkgLen = Utils.SendForceOsdRequest(Utils.ProtocolVersion, channelId, areaCode, osdBytes, osdBytes.length, outputBuffer);
	            outputStream.write(outputBuffer, 0, pkgLen);
	            result = receiveMessage(commMessage, inputStream, inputBuffer);
	            if (result != Communication.Success) {
	                return result;
	            }
	            if (commMessage.GetMessageType() != Utils.MessageSmsCasSendForceOsdResponse) {
	                return ErrorServerRespondErrorMessage;
	            }
	            pkgLen = Utils.ChannelClose(Utils.ProtocolVersion, channelId, outputBuffer);
	            outputStream.write(outputBuffer, 0, pkgLen);
	        } catch (Exception e) {
	            return Communication.ErrorCannotConnectToServer;
	        }
	        return Communication.Success;
	    }

	    public static int SendMail(String serverAddress, int port, int channelId, int cardId, Mail mail) {
	        byte[] mailBytes = mail.Package();
	        Socket socket = null;
	        try {
	            CommMessage commMessage = CommMessage.Create();
	            socket = new Socket(serverAddress, port);
	            socket.setSoTimeout(3000);
	            InputStream inputStream = socket.getInputStream();
	            OutputStream outputStream = socket.getOutputStream();

	            byte[] outputBuffer = new byte[4096];
	            byte[] inputBuffer = new byte[1024];

	            int result = setupChannel(channelId, commMessage, inputStream, outputStream, outputBuffer, inputBuffer);
	            if (result != Communication.Success) {
	                return result;
	            }

	            int pkgLen = Utils.SendMailRequest(Utils.ProtocolVersion, channelId, cardId, mailBytes, mailBytes.length, outputBuffer);
	            outputStream.write(outputBuffer, 0, pkgLen);
	            result = receiveMessage(commMessage, inputStream, inputBuffer);
	            if (result != Communication.Success) {
	                return result;
	            }
	            if (commMessage.GetMessageType() != Utils.MessageSmsCasSendMailResponse) {
	                return ErrorServerRespondErrorMessage;
	            }
	            pkgLen = Utils.ChannelClose(Utils.ProtocolVersion, channelId, outputBuffer);
	            outputStream.write(outputBuffer, 0, pkgLen);
	        } catch (Exception e) {
	            return Communication.ErrorCannotConnectToServer;
	        }
	        return Communication.Success;
	    }

	    //areaCode:0~124, 125 used,      126 is for EmergencyOsd      127 is for All area
	    public static int SendAreaMail(String serverAddress, int port, int channelId, byte areaCode, Mail mail) {
	        Socket socket = null;
	        try {
	            CommMessage commMessage = CommMessage.Create();
	            socket = new Socket(serverAddress, port);
	            socket.setSoTimeout(3000);
	            InputStream inputStream = socket.getInputStream();
	            OutputStream outputStream = socket.getOutputStream();

	            byte[] outputBuffer = new byte[4096];
	            byte[] inputBuffer = new byte[1024];

	            int result = setupChannel(channelId, commMessage, inputStream, outputStream, outputBuffer, inputBuffer);
	            if (result != Communication.Success) {
	                return result;
	            }
	            byte[] mailBytes = mail.Package();
	            int pkgLen = Utils.SendAreaMailRequest(Utils.ProtocolVersion, channelId, areaCode, mailBytes, mailBytes.length, outputBuffer);
	            outputStream.write(outputBuffer, 0, pkgLen);
	            result = receiveMessage(commMessage, inputStream, inputBuffer);
	            if (result != Communication.Success) {
	                return result;
	            }
	            if (commMessage.GetMessageType() != Utils.MessageSmsCasSendAreaMailResponse) {
	                return ErrorServerRespondErrorMessage;
	            }
	            pkgLen = Utils.ChannelClose(Utils.ProtocolVersion, channelId, outputBuffer);
	            outputStream.write(outputBuffer, 0, pkgLen);
	        } catch (Exception e) {
	            return Communication.ErrorCannotConnectToServer;
	        }
	        return Communication.Success;
	    }

	    public static int SendFingerPrint(String serverAddress, int port, int channelId, int cardId,
	            FingerPrint fingerPrint) {
	        Socket socket = null;
	        try {
	            CommMessage commMessage = CommMessage.Create();
	            socket = new Socket(serverAddress, port);
	            socket.setSoTimeout(3000);
	            InputStream inputStream = socket.getInputStream();
	            OutputStream outputStream = socket.getOutputStream();

	            byte[] outputBuffer = new byte[4096];
	            byte[] inputBuffer = new byte[1024];

	            int result = setupChannel(channelId, commMessage, inputStream, outputStream, outputBuffer, inputBuffer);
	            if (result != Communication.Success) {
	                return result;
	            }
	            byte[] bytes = fingerPrint.Package();
	            int pkgLen = Utils.SendCardFingerprintRequest(Utils.ProtocolVersion, channelId, cardId, bytes, bytes.length, outputBuffer);
	            outputStream.write(outputBuffer, 0, pkgLen);
	            result = receiveMessage(commMessage, inputStream, inputBuffer);
	            if (result != Communication.Success) {
	                return result;
	            }
	            if (commMessage.GetMessageType() != Utils.MessageSmsCasSendCardFingerprintResponse) {
	                return ErrorServerRespondErrorMessage;
	            }
	            pkgLen = Utils.ChannelClose(Utils.ProtocolVersion, channelId, outputBuffer);
	            outputStream.write(outputBuffer, 0, pkgLen);
	        } catch (Exception e) {
	            return Communication.ErrorCannotConnectToServer;
	        }
	        return Communication.Success;
	    }

	    public static int StopFingerPrint(String serverAddress, int port, int channelId, int cardId) {
	        Socket socket = null;
	        try {
	            CommMessage commMessage = CommMessage.Create();
	            socket = new Socket(serverAddress, port);
	            socket.setSoTimeout(3000);
	            InputStream inputStream = socket.getInputStream();
	            OutputStream outputStream = socket.getOutputStream();

	            byte[] outputBuffer = new byte[4096];
	            byte[] inputBuffer = new byte[1024];

	            int result = setupChannel(channelId, commMessage, inputStream, outputStream, outputBuffer, inputBuffer);
	            if (result != Communication.Success) {
	                return result;
	            }

	            int pkgLen = Utils.DeleteCardFingerprintRequest(Utils.ProtocolVersion, channelId, cardId, outputBuffer);
	            outputStream.write(outputBuffer, 0, pkgLen);
	            result = receiveMessage(commMessage, inputStream, inputBuffer);
	            if (result != Communication.Success) {
	                return result;
	            }
	            if (commMessage.GetMessageType() != Utils.MessageSmsCasDeleteCardFingerprintResponse) {
	                return ErrorServerRespondErrorMessage;
	            }
	            pkgLen = Utils.ChannelClose(Utils.ProtocolVersion, channelId, outputBuffer);
	            outputStream.write(outputBuffer, 0, pkgLen);
	        } catch (Exception e) {
	            return Communication.ErrorCannotConnectToServer;
	        }
	        return Communication.Success;
	    }

	    public static int SendAreaFingerPrint(String serverAddress, int port, int channelId, byte areaCode,
	            FingerPrint fingerPrint) {
	        Socket socket = null;
	        try {
	            CommMessage commMessage = CommMessage.Create();
	            socket = new Socket(serverAddress, port);
	            socket.setSoTimeout(3000);
	            InputStream inputStream = socket.getInputStream();
	            OutputStream outputStream = socket.getOutputStream();

	            byte[] outputBuffer = new byte[4096];
	            byte[] inputBuffer = new byte[1024];

	            int result = setupChannel(channelId, commMessage, inputStream, outputStream, outputBuffer, inputBuffer);
	            if (result != Communication.Success) {
	                return result;
	            }
	            byte[] bytes = fingerPrint.Package();
	            int pkgLen = Utils.SendAreaFingerprintRequest(Utils.ProtocolVersion, channelId, areaCode, bytes, bytes.length, outputBuffer);
	            outputStream.write(outputBuffer, 0, pkgLen);
	            result = receiveMessage(commMessage, inputStream, inputBuffer);
	            if (result != Communication.Success) {
	                return result;
	            }
	            if (commMessage.GetMessageType() != Utils.MessageSmsCasSendAreaFingerprintResponse) {
	                return ErrorServerRespondErrorMessage;
	            }
	            pkgLen = Utils.ChannelClose(Utils.ProtocolVersion, channelId, outputBuffer);
	            outputStream.write(outputBuffer, 0, pkgLen);
	        } catch (Exception e) {
	            return Communication.ErrorCannotConnectToServer;
	        }
	        return Communication.Success;
	    }

	    public static int StopAreaFingerPrint(String serverAddress, int port, int channelId, byte areaCode) {
	        Socket socket = null;
	        try {
	            CommMessage commMessage = CommMessage.Create();
	            socket = new Socket(serverAddress, port);
	            socket.setSoTimeout(3000);
	            InputStream inputStream = socket.getInputStream();
	            OutputStream outputStream = socket.getOutputStream();

	            byte[] outputBuffer = new byte[4096];
	            byte[] inputBuffer = new byte[1024];

	            int result = setupChannel(channelId, commMessage, inputStream, outputStream, outputBuffer, inputBuffer);
	            if (result != Communication.Success) {
	                return result;
	            }

	            int pkgLen = Utils.DeleteAreaFingerprintRequest(Utils.ProtocolVersion, channelId, areaCode, outputBuffer);
	            outputStream.write(outputBuffer, 0, pkgLen);
	            result = receiveMessage(commMessage, inputStream, inputBuffer);
	            if (result != Communication.Success) {
	                return result;
	            }
	            if (commMessage.GetMessageType() != Utils.MessageSmsCasDeleteAreaFingerprintResponse) {
	                return ErrorServerRespondErrorMessage;
	            }
	            pkgLen = Utils.ChannelClose(Utils.ProtocolVersion, channelId, outputBuffer);
	            outputStream.write(outputBuffer, 0, pkgLen);
	        } catch (Exception e) {
	            return Communication.ErrorCannotConnectToServer;
	        }
	        return Communication.Success;
	    }
	}

