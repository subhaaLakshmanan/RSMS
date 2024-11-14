package com.ridsys.rsms.TELECAS;

public class Utils {
	 //message type define
    public static final int MessageSmsCasChannelSetup = 0x41;
    public static final int MessageSmsCasChannelTest = 0x42;
    public static final int MessageSmsCasChannelStatus = 0x43;
    public static final int MessageSmsCasChannelClose = 0x44;

    public static final int MessageSmsCasChannelError = 0x46;

    public static final int MessageSmsCasSubscriberAuthRequest = 0x101;
    public static final int MessageSmsCasSubscriberAuthResponse = 0x102;
    public static final int MessageSmsCasCreateSmartcardRequest = 0x103;
    public static final int MessageSmsCasCreateSmartcardResponse = 0x104;
    public static final int MessageSmsCasCreateSmartcardSuccess = 0x105;
    public static final int MessageSmsCasCreateSmartcardUpdate = 0x106;
    public static final int MessageSmsCasDeleteSmartcardRequest = 0x107;
    public static final int MessageSmsCasDeleteSmartcardResponse = 0x108;

    public static final int MessageSmsCasCreatePpvRequest = 0x309;
    public static final int MessgaeSmsCasCreatePpvResponse = 0x30a;
    public static final int MessageSmsCasChangeSkRequest = 0x30b;
    public static final int MessageSmsCasChangeSkResponse = 0x30c;

    public static final int MessageSmsCasLimitAreaRequest = 0x310;
    public static final int MessageSmsCasLimitAreaResponse = 0x311;
    public static final int MessageSmsCasLimitSmartcardRequest = 0x312;
    public static final int MessageSmsCasLimitSmartcardResponse = 0x313;
    public static final int MessageSmsCasCancelLimitAreaRequest = 0x314;
    public static final int MessageSmsCasCancelLimitAreaResponse = 0x315;
    public static final int MessageSmsCasCancelLimitSmartcardRequest = 0x316;
    public static final int MessageSmsCasCancelLimitSmartcardResponse = 0x317;


    public static final int MessageSmsCasSendMessageRequest = 0x324;
    public static final int MessageSmsCasSendMessageResponse = 0x325;
    public static final int MessageSmsCasSendAreaMessageRequest = 0x326;
    public static final int MessageSmsCasSendAreaMessageResponse = 0x327;
    public static final int MessageSmsCasSendMailRequest = 0x328;
    public static final int MessageSmsCasSendMailResponse = 0x329;
    public static final int MessageSmsCasSendAreaMailRequest = 0x32a;
    public static final int MessageSmsCasSendAreaMailResponse = 0x32b;

    public static final int MessageSmsCasSendCardFingerprintRequest = 0X330;
    public static final int MessageSmsCasSendCardFingerprintResponse = 0X331;
    public static final int MessageSmsCasSendAreaFingerprintRequest = 0X332;
    public static final int MessageSmsCasSendAreaFingerprintResponse = 0X333;
    public static final int MessageSmsCasSendForceOsdRequest = 0X334;
    public static final int MessageSmsCasSendForceOsdResponse = 0X335;
    public static final int MessageSmsCasDeleteCardFingerprintRequest = 0X340;
    public static final int MessageSmsCasDeleteCardFingerprintResponse = 0X341;
    public static final int MessageSmsCasDeleteAreaFingerprintRequest = 0X342;
    public static final int MessageSmsCasDeleteAreaFingerprintResponse = 0X343;

    public static final int MessageSmsCasSetChildRequest = 0x600;
    public static final int MessageSmsCasSetChildResponse = 0x601;

    public static final int MessageSmsCasCreateProgramChannelRequest = 0x801;
    public static final int MessageSmsCasCreateProgramChannelResponse = 0X802;
    public static final int MessageSmsCasCreateProgramPackageRequest = 0X803;
    public static final int MessageSmsCasCreateProgramPackageResponse = 0x804;
    public static final int MessageSmsCasGetProgramChannelListRequest = 0X805;
    public static final int MessageSmsCasGetProgramChannelListResponse = 0X806;
    public static final int MessageSmsCasGetProgramChannelRequest = 0X807;
    public static final int MessageSmsCasGetProgramChannelResponse = 0X808;
    public static final int MessageSmsCasGetProgramPackageListRequest = 0X809;
    public static final int MessageSmsCasGetProgramPackageListResponse = 0X80A;
    public static final int MessageSmsCasGetProgramPackageRequest = 0X80B;
    public static final int MessageSmsCasGetProgramPackageResponse = 0X80C;
    public static final int MessageSmsCasDeleteProgramChannelRequest = 0X80D;
    public static final int MessageSmsCasDeleteProgramChannelResponse = 0X80E;
    public static final int MessageSmsCasDeleteProgramPackageRequest = 0X80F;
    public static final int MessageSmsCasDeleteProgramPackageResponse = 0X810;

    public static final int MessageSmsCasAddBlacklistItemRequest = 0X900;
    public static final int MessageSmsCasAddBlacklistItemResponse = 0X901;
    public static final int MessageSmsCasGetBlacklistRequest = 0X902;
    public static final int MessageSmsCasGetBlacklistResponse = 0X903;
    public static final int MessageSmsCasDeleteBlacklistItemRequest = 0X904;
    public static final int MessageSmsCasDeleteBlacklistItemResponse = 0X905;

    //parameter types
    public static final int ParameterSmsCasChannelId = 0x0001;
    public static final int ParameterSmsCasSmartcardId = 0x0002;
    public static final int ParameterSmsCasPpcData = 0x0003;
    public static final int ParameterSmsCasPpvData = 0x0004;
    public static final int ParameterSmsCasStbSn = 0x0005;
    public static final int ParameterSmsCasAreaCode = 0x0006;
    public static final int ParameterSmsCasSmartcardClassCode = 0x0007;
    public static final int ParameterSmsCasSmartcardIniData = 0x0008;
    public static final int ParameterSmsCasSmartcardCardId = 0x0009;
    public static final int ParameterSmsCasSmartcardCardNo = 0x000a;
    public static final int ParameterSmsCasProductPpc = 0x000b;
    public static final int ParameterSmsCasProductPpv = 0x000c;
    public static final int ParameterSmsCasLimitArea = 0x000d;
    public static final int ParameterSmsCasLimitCard = 0x000e;
    public static final int ParameterSmsCasMessage = 0x000f;
    public static final int ParameterSmsCasChildData = 0x0010;
    public static final int ParameterSmsCasCardVersion = 0x0012;
    public static final int ParameterSmsCasGroupId = 0x0013;
    public static final int ParameterSmsCasFingerprintInfo = 0x0014;
    public static final int ParameterSmsCasPpvCode = 0x0016;
    public static final int ParameterSmsCasProductSize = 0X0018;
    public static final int ParameterSmsCasProductId = 0X0019;
    public static final int ParameterSmsCasProductData = 0X001A;
    public static final int ParameterSmsCasBlacklist = 0X001B;
    public static final int ParameterSmsCasVersion = 0x0020;

    public static final int ParameterSmsCasErrorStatus = 0x7000;
    public static final int ParameterSmsCasErrorInformation = 0x7001;

    public static final int ParameterSmsCasCrc = 0x9001;

    //Error code
    public static final int ErrorInvalidMessagePackage = 0x0001;
    public static final int ErrorUnsupportedProtocolVersion = 0x0002;
    public static final int ErrorUnknownMessageTypeValue = 0x0003;
    public static final int ErrorMessageTooLong = 0x0004;
    public static final int ErrorUnknownDataChannelIdValue = 0x0005;
    public static final int ErrorTooManyChannelsOnThisMux = 0x0006;
    public static final int ErrorUnknownParameterType = 0x0007;
    public static final int ErrorDataChannelIdValueAlreadyInUse = 0x0008;
    public static final int ErrorSmartcardIdValueAlreadyInUse = 0x0009;
    public static final int ErrorSmartcardIdNotExist = 0x000a;
    public static final int ErrorCasFileNotFound = 0x000b;
    public static final int ErrorWrongFileName = 0x000c;
    public static final int ErrorCannotCreateFile = 0x000d;
    public static final int ErrorCrcInvalid = 0x000e;
    public static final int ErrorCardVerion = 0x0010;
    public static final int ErrorBlacklist = 0X0011;
    public static final int ErrorUnknownError = 0x7000;
    public static final int ErrorUnrecoverableError = 0x7001;

    //通讯数据打包及解包函数
    public static final int MessageHeadLength = 5;
    public static final byte ProtocolVersion = 2;

    static final int[] Crc32Tab =
            {
                    0x00000000, 0x04c11db7, 0x09823b6e, 0x0d4326d9, 0x130476dc, 0x17c56b6b,
                    0x1a864db2, 0x1e475005, 0x2608edb8, 0x22c9f00f, 0x2f8ad6d6, 0x2b4bcb61,
                    0x350c9b64, 0x31cd86d3, 0x3c8ea00a, 0x384fbdbd, 0x4c11db70, 0x48d0c6c7,
                    0x4593e01e, 0x4152fda9, 0x5f15adac, 0x5bd4b01b, 0x569796c2, 0x52568b75,
                    0x6a1936c8, 0x6ed82b7f, 0x639b0da6, 0x675a1011, 0x791d4014, 0x7ddc5da3,
                    0x709f7b7a, 0x745e66cd, 0x9823b6e0, 0x9ce2ab57, 0x91a18d8e, 0x95609039,
                    0x8b27c03c, 0x8fe6dd8b, 0x82a5fb52, 0x8664e6e5, 0xbe2b5b58, 0xbaea46ef,
                    0xb7a96036, 0xb3687d81, 0xad2f2d84, 0xa9ee3033, 0xa4ad16ea, 0xa06c0b5d,
                    0xd4326d90, 0xd0f37027, 0xddb056fe, 0xd9714b49, 0xc7361b4c, 0xc3f706fb,
                    0xceb42022, 0xca753d95, 0xf23a8028, 0xf6fb9d9f, 0xfbb8bb46, 0xff79a6f1,
                    0xe13ef6f4, 0xe5ffeb43, 0xe8bccd9a, 0xec7dd02d, 0x34867077, 0x30476dc0,
                    0x3d044b19, 0x39c556ae, 0x278206ab, 0x23431b1c, 0x2e003dc5, 0x2ac12072,
                    0x128e9dcf, 0x164f8078, 0x1b0ca6a1, 0x1fcdbb16, 0x018aeb13, 0x054bf6a4,
                    0x0808d07d, 0x0cc9cdca, 0x7897ab07, 0x7c56b6b0, 0x71159069, 0x75d48dde,
                    0x6b93dddb, 0x6f52c06c, 0x6211e6b5, 0x66d0fb02, 0x5e9f46bf, 0x5a5e5b08,
                    0x571d7dd1, 0x53dc6066, 0x4d9b3063, 0x495a2dd4, 0x44190b0d, 0x40d816ba,
                    0xaca5c697, 0xa864db20, 0xa527fdf9, 0xa1e6e04e, 0xbfa1b04b, 0xbb60adfc,
                    0xb6238b25, 0xb2e29692, 0x8aad2b2f, 0x8e6c3698, 0x832f1041, 0x87ee0df6,
                    0x99a95df3, 0x9d684044, 0x902b669d, 0x94ea7b2a, 0xe0b41de7, 0xe4750050,
                    0xe9362689, 0xedf73b3e, 0xf3b06b3b, 0xf771768c, 0xfa325055, 0xfef34de2,
                    0xc6bcf05f, 0xc27dede8, 0xcf3ecb31, 0xcbffd686, 0xd5b88683, 0xd1799b34,
                    0xdc3abded, 0xd8fba05a, 0x690ce0ee, 0x6dcdfd59, 0x608edb80, 0x644fc637,
                    0x7a089632, 0x7ec98b85, 0x738aad5c, 0x774bb0eb, 0x4f040d56, 0x4bc510e1,
                    0x46863638, 0x42472b8f, 0x5c007b8a, 0x58c1663d, 0x558240e4, 0x51435d53,
                    0x251d3b9e, 0x21dc2629, 0x2c9f00f0, 0x285e1d47, 0x36194d42, 0x32d850f5,
                    0x3f9b762c, 0x3b5a6b9b, 0x0315d626, 0x07d4cb91, 0x0a97ed48, 0x0e56f0ff,
                    0x1011a0fa, 0x14d0bd4d, 0x19939b94, 0x1d528623, 0xf12f560e, 0xf5ee4bb9,
                    0xf8ad6d60, 0xfc6c70d7, 0xe22b20d2, 0xe6ea3d65, 0xeba91bbc, 0xef68060b,
                    0xd727bbb6, 0xd3e6a601, 0xdea580d8, 0xda649d6f, 0xc423cd6a, 0xc0e2d0dd,
                    0xcda1f604, 0xc960ebb3, 0xbd3e8d7e, 0xb9ff90c9, 0xb4bcb610, 0xb07daba7,
                    0xae3afba2, 0xaafbe615, 0xa7b8c0cc, 0xa379dd7b, 0x9b3660c6, 0x9ff77d71,
                    0x92b45ba8, 0x9675461f, 0x8832161a, 0x8cf30bad, 0x81b02d74, 0x857130c3,
                    0x5d8a9099, 0x594b8d2e, 0x5408abf7, 0x50c9b640, 0x4e8ee645, 0x4a4ffbf2,
                    0x470cdd2b, 0x43cdc09c, 0x7b827d21, 0x7f436096, 0x7200464f, 0x76c15bf8,
                    0x68860bfd, 0x6c47164a, 0x61043093, 0x65c52d24, 0x119b4be9, 0x155a565e,
                    0x18197087, 0x1cd86d30, 0x029f3d35, 0x065e2082, 0x0b1d065b, 0x0fdc1bec,
                    0x3793a651, 0x3352bbe6, 0x3e119d3f, 0x3ad08088, 0x2497d08d, 0x2056cd3a,
                    0x2d15ebe3, 0x29d4f654, 0xc5a92679, 0xc1683bce, 0xcc2b1d17, 0xc8ea00a0,
                    0xd6ad50a5, 0xd26c4d12, 0xdf2f6bcb, 0xdbee767c, 0xe3a1cbc1, 0xe760d676,
                    0xea23f0af, 0xeee2ed18, 0xf0a5bd1d, 0xf464a0aa, 0xf9278673, 0xfde69bc4,
                    0x89b8fd09, 0x8d79e0be, 0x803ac667, 0x84fbdbd0, 0x9abc8bd5, 0x9e7d9662,
                    0x933eb0bb, 0x97ffad0c, 0xafb010b1, 0xab710d06, 0xa6322bdf, 0xa2f33668,
                    0xbcb4666d, 0xb8757bda, 0xb5365d03, 0xb1f740b4
            };

    public static int Crc32(byte[] data)
    {
        return Crc32(data, data.length);
    }

    public static int Crc32(byte[] data, int len)
    {
        int ret = 0xFFFFFFFF;
        for (int i = 0; i < len; ++i)
        {
            ret = (ret << 8) ^ Crc32Tab[((ret >> 24) ^ data[i]) & 0x000000FF];
        }
        return ret;
    }

    private static int PackMessageHead(byte[] msg, int messageType, byte protocolVersion)
    {
        msg[0] = protocolVersion;
        msg[1] = (byte)(messageType >> 8);
        msg[2] = (byte)(messageType & 0xff);
        msg[3] = 0;
        msg[4] = 0;
        return 5;
    }

    private static int PackParameterBlock(byte[] msg, byte[] src, int len, int parameterType, int pos)
    {
        msg[pos++] = (byte)(parameterType >> 8);
        msg[pos++] = (byte)parameterType;
        msg[pos++] = (byte)(len >> 8);
        msg[pos++] = (byte)len;
        for (int i = 0; i < len; ++i)
        {
            msg[pos++] = src[i];
        }
        int msgLen = pos - MessageHeadLength;
        msg[3] = (byte)(msgLen >> 8);
        msg[4] = (byte)msgLen;
        return pos;
    }


    private static int PackParameterByte(byte[] msg, byte para, int parameterType, int pos)
    {
        byte[] src = new byte[1];
        src[0] = para;
        return PackParameterBlock(msg, src, 1, parameterType, pos);
    }

    private static int PackParameterWord(byte[] msg, int para, int parameterType, int pos)
    {
        byte[] src = new byte[2];
        src[0] = (byte)(para >> 8);
        src[1] = (byte)para;
        return PackParameterBlock(msg, src, 2, parameterType, pos);
    }

    private static int PackParameterDWord(byte[] msg, int para, int parameterType, int pos)
    {
        byte[] src = new byte[4];
        src[0] = (byte)(para >> 24);
        src[1] = (byte)(para >> 16);
        src[2] = (byte)(para >> 8);
        src[3] = (byte)para;
        return PackParameterBlock(msg, src, 4, parameterType, pos);
    }



    public static MessageHead ParseMessageHead(byte[] msg) {
        MessageHead result = new MessageHead();
        result.protocolVersion = msg[0];
        result.messageType = (msg[1] << 8) + msg[2];
        result.messageLength = (msg[3] << 8) + msg[4];
        return result;
    }

    public static boolean ParseParameterBlock(byte[] msg, int msgLen, int parameterType,
                                            Parameter parameter)
    {
        int pos = MessageHeadLength;
        parameter.parameterType = parameterType;
        while (msgLen + MessageHeadLength > pos)
        {
            if (parameterType == (msg[pos] << 8) + msg[pos + 1])
            {
                pos += 2;
                parameter.parameterLength = (msg[pos] << 8) + msg[pos + 1];
                pos += 2;
                for (int i = 0; i < parameter.parameterLength; ++i)
                {
                    parameter.parameter[i] = msg[pos++];
                }
                return true;
            }
            pos += 4 + (msg[pos + 2] << 8) + msg[pos + 3];
        }
        return false;
    }

    public static boolean ParseParameterByte(byte[] msg, int msgLen, int parameterType, ByteParameter byteParameter)
    {
        Parameter parameter = new Parameter();
        if (ParseParameterBlock(msg, msgLen, parameterType, parameter))
        {
            byteParameter.parameterType = parameterType;
            byteParameter.value = parameter.parameter[0];
            return true;
        }
        return false;
    }

    public static boolean ParseParameterWord(byte[] msg, int msgLen, int parameterType, WordParameter wordParameter)
    {
        Parameter parameter = new Parameter();
        if (ParseParameterBlock(msg, msgLen, parameterType, parameter))
        {
            wordParameter.parameterType = parameterType;
            wordParameter.value = (parameter.parameter[0] << 8) + parameter.parameter[1];
            return true;
        }
        return false;
    }

    public static boolean ParseParameterDWord(byte[] msg, int msgLen, int parameterType, DWordParameter dWordParameter)
    {
        Parameter parameter = new Parameter();
        if (ParseParameterBlock(msg, msgLen, parameterType, parameter))
        {
            dWordParameter.parameterType = parameterType;
            dWordParameter.value = (parameter.parameter[0] << 24) + (parameter.parameter[1] << 16) + (parameter.parameter[2] << 8) + parameter.parameter[3];
            return true;
        }
        return false;
    }

    public static int ChannelSetup(
            byte protocolVersion,
            int channelId,
            byte[] msgCache
    )
    {
        int result = PackMessageHead(msgCache, MessageSmsCasChannelSetup, protocolVersion);
        result = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, result);
        return result;
    }

    public static int ChannelTest(
            byte protocolVersion,
            int channelId,
            byte[] msgCache
    )
    {
        int ret = PackMessageHead(msgCache, MessageSmsCasChannelTest, protocolVersion);
        ret = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, ret);
        return ret;
    }

    public static int ChannelStatus(
            byte protocolVersion,
            int channelId,
            byte[] msgCache
    )
    {
        int ret = PackMessageHead(msgCache, MessageSmsCasChannelStatus, protocolVersion);
        ret = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, ret);
        return ret;
    }

    public static int ChannelClose(
            byte protocolVersion,
            int channelId,
            byte[] msgCache
    )
    {
        int ret = PackMessageHead(msgCache, MessageSmsCasChannelClose, protocolVersion);
        ret = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, ret);
        return ret;
    }

    public static int ChannelError(
            byte protocolVersion,
            int channelId,
            int errorCode,
            byte[] msgCache
    )
    {
        int ret = PackMessageHead(msgCache, MessageSmsCasChannelError, protocolVersion);
        ret = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, ret);
        ret = PackParameterWord(msgCache, errorCode, ParameterSmsCasErrorStatus, ret);
        return ret;
    }

    //entitle message package
    public static int SubscriberAuthRequest(
            byte protocolVersion,
            int channelId,
            int cardId,
            byte[] entitleData,
            int entitleDataLength,
            byte[] msgCache
    )
    {
        int ret = PackMessageHead(msgCache, MessageSmsCasSubscriberAuthRequest, protocolVersion);
        ret = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, ret);
        ret = PackParameterDWord(msgCache, cardId, ParameterSmsCasSmartcardId, ret);
        if (entitleDataLength > 0)
        {
            ret = PackParameterBlock(msgCache, entitleData, entitleDataLength, ParameterSmsCasPpcData, ret);
        }
        ret = PackParameterByte(msgCache, (byte) 9, ParameterSmsCasVersion, ret);
        return ret;
    }

    public static int CreateSmartcardRequest(
            byte protocolVersion,
            int channelId,
            int smartcardId,
            byte areaCode,
            byte[] msgCache
    )
    {
        int ret = PackMessageHead(msgCache, MessageSmsCasCreateSmartcardRequest, protocolVersion);
        ret = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, ret);
        ret = PackParameterDWord(msgCache, smartcardId, ParameterSmsCasSmartcardId, ret);
        ret = PackParameterByte(msgCache, areaCode, ParameterSmsCasAreaCode, ret);
        ret = PackParameterByte(msgCache, (byte) 9, ParameterSmsCasVersion, ret);
        return ret;
    }

    public static int SendMessageRequest(
            byte protocolVersion,
            int channelId,
            int smartcardId,
            byte[] message,
            int messageLength,
            byte[] msgCache
    )
    {
        return packageMessageWithVersion(protocolVersion, channelId, smartcardId, message, messageLength, msgCache, MessageSmsCasSendMessageRequest);
    }

    public static int SendMailRequest(
            byte protocolVersion,
            int channelId,
            int smartcardId,
            byte[] message,
            int messageLength,
            byte[] msgCache
    )
    {
        return packageMessageWithVersion(protocolVersion, channelId, smartcardId, message, messageLength, msgCache, MessageSmsCasSendMailRequest);
    }

    private static int packageMessageWithVersion(byte protocolVersion, int channelId, int smartcardId, byte[] message, int messageLength, byte[] msgCache, int messageSmsCasSendMailRequest) {
        int ret = PackMessageHead(msgCache, messageSmsCasSendMailRequest, protocolVersion);
        ret = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, ret);
        ret = PackParameterDWord(msgCache, smartcardId, ParameterSmsCasSmartcardId, ret);
        ret = PackParameterBlock(msgCache, message, messageLength, ParameterSmsCasMessage, ret);
        ret = PackParameterByte(msgCache, (byte) 9, ParameterSmsCasVersion, ret);
        return ret;
    }

    private static int packageMessage(byte protocolVersion, int channelId, int smartcardId, byte[] message, int messageLength, byte[] msgCache, int messageSmsCasSendMailRequest) {
        int ret = PackMessageHead(msgCache, messageSmsCasSendMailRequest, protocolVersion);
        ret = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, ret);
        ret = PackParameterDWord(msgCache, smartcardId, ParameterSmsCasSmartcardId, ret);
        ret = PackParameterBlock(msgCache, message, messageLength, ParameterSmsCasMessage, ret);
        return ret;
    }

    public static int SendAreaMessageRequest(
            byte protocolVersion,
            int channelId,
            byte areaCode,
            byte[] message,
            int messageLength,
            byte[] msgCache
    )
    {
        return packageMessageArea(protocolVersion, channelId, areaCode, message, messageLength, msgCache, MessageSmsCasSendAreaMessageRequest);
    }

    private static int packageMessageArea(byte protocolVersion, int channelId, byte areaCode, byte[] message, int messageLength, byte[] msgCache, int messageSmsCasSendAreaMessageRequest) {
        int ret;
        ret = PackMessageHead(msgCache, messageSmsCasSendAreaMessageRequest, protocolVersion);
        ret = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, ret);
        ret = PackParameterByte(msgCache, areaCode, ParameterSmsCasAreaCode, ret);
        ret = PackParameterBlock(msgCache, message, messageLength, ParameterSmsCasMessage, ret);
        return ret;
    }

    public static int SendAreaMailRequest(
            byte protocolVersion,
            int channelId,
            byte areaCode,
            byte[] message,
            int messageLength,
            byte[] msgCache
    )
    {
        return packageMessageArea(protocolVersion, channelId, areaCode, message, messageLength, msgCache, MessageSmsCasSendAreaMailRequest);
    }

    public static int SendCardFingerprintRequest(
            byte protocolVersion,
            int channelId,
            int cardId,
            byte[] message,
            int messageLength,
            byte[] msgCache
    )
    {
        return packageMessage(protocolVersion, channelId, cardId, message, messageLength, msgCache, MessageSmsCasSendCardFingerprintRequest);
    }

    public static int SendAreaFingerprintRequest(
            byte protocolVersion,
            int channelId,
            byte areaCode,
            byte[] message,
            int messageLength,
            byte[] msgCache
    )
    {
        return packageMessageArea(protocolVersion, channelId, areaCode, message, messageLength, msgCache, MessageSmsCasSendAreaFingerprintRequest);
    }

    public static int DeleteCardFingerprintRequest(
            byte protocolVersion,
            int channelId,
            int cardId,
            byte[] msgCache
    )
    {
        int ret = PackMessageHead(msgCache, MessageSmsCasDeleteCardFingerprintRequest, protocolVersion);
        ret = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, ret);
        ret = PackParameterDWord(msgCache, cardId, ParameterSmsCasSmartcardId, ret);
        return ret;
    }

    public static int DeleteAreaFingerprintRequest(
            byte protocolVersion,
            int channelId,
            byte areaCode,
            byte[] msgCache
    )
    {
        int ret = PackMessageHead(msgCache, MessageSmsCasDeleteAreaFingerprintRequest, protocolVersion);
        ret = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, ret);
        ret = PackParameterByte(msgCache, areaCode, ParameterSmsCasAreaCode, ret);
        return ret;
    }

    public static int SendForceOsdRequest(
            byte protocolVersion,
            int channelId,
            byte areaCode,
            byte[] message,
            int messageLength,
            byte[] msgCache
    )
    {
        int ret = PackMessageHead(msgCache, MessageSmsCasSendForceOsdRequest, protocolVersion);
        ret = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, ret);
        ret = PackParameterByte(msgCache, areaCode, ParameterSmsCasAreaCode, ret);
        ret = PackParameterBlock(msgCache, message, messageLength, ParameterSmsCasMessage, ret);
        return ret;
    }

    public static int CreatePpvRequest(
            byte protocolVersion,
            int channelId,
            byte[] ppvData,
            int ppvDataLength,
            byte[] msgCache
    )
    {
        int ret = PackMessageHead(msgCache, MessageSmsCasCreatePpvRequest, protocolVersion);
        ret = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, ret);
        ret = PackParameterBlock(msgCache, ppvData, ppvDataLength, ParameterSmsCasProductPpv, ret);
        return ret;
    }

    public static int CreateProgramChannelRequest(
            byte protocolVersion,
            int channelId,
            byte[] productData,
            int productDataLength,
            byte[] msgCache
    )
    {
        int ret = PackMessageHead(msgCache, MessageSmsCasCreateProgramChannelRequest, protocolVersion);
        ret = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, ret);
        ret = PackParameterBlock(msgCache, productData, productDataLength, ParameterSmsCasProductData, ret);
        return ret;
    }

    public static int CreateProgramPackageRequest(
            byte protocolVersion,
            int channelId,
            byte[] productData,
            int productDataLength,
            byte[] msgCache
    )
    {
        int ret = PackMessageHead(msgCache, MessageSmsCasCreateProgramPackageRequest, protocolVersion);
        ret = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, ret);
        ret = PackParameterBlock(msgCache, productData, productDataLength, ParameterSmsCasProductData, ret);
        return ret;
    }

    public static int GetProgramChannelListRequest(
            byte protocolVersion,
            int channelId,
            byte[] msgCache
    )
    {
        int ret = PackMessageHead(msgCache, MessageSmsCasGetProgramChannelListRequest, protocolVersion);
        ret = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, ret);
        return ret;
    }

    public static int GetProgramChannelRequest(
            byte protocolVersion,
            int channelId,
            int productIndex,
            byte[] msgCache
    )
    {
        int ret = PackMessageHead(msgCache, MessageSmsCasGetProgramChannelRequest, protocolVersion);
        ret = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, ret);
        ret = PackParameterWord(msgCache, productIndex, ParameterSmsCasProductId, ret);
        return ret;
    }

    public static int GetProgramPackageListRequest(
            byte protocolVersion,
            int channelId,
            byte[] msgCache
    )
    {
        int ret = PackMessageHead(msgCache, MessageSmsCasGetProgramPackageListRequest, protocolVersion);
        ret = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, ret);
        return ret;
    }

    public static int GetProgramPackageRequest(
            byte protocolVersion,
            int channelId,
            int productIndex,
            byte[] msgCache
    )
    {
        int ret = PackMessageHead(msgCache, MessageSmsCasGetProgramPackageRequest, protocolVersion);
        ret = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, ret);
        ret = PackParameterWord(msgCache, productIndex, ParameterSmsCasProductId, ret);
        return ret;
    }

    public static int DeleteProgramChannelRequest(
            byte protocolVersion,
            int channelId,
            int productId,
            byte[] msgCache
    )
    {
        int ret = PackMessageHead(msgCache, MessageSmsCasDeleteProgramChannelRequest, protocolVersion);
        ret = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, ret);
        ret = PackParameterWord(msgCache, productId, ParameterSmsCasProductId, ret);
        return ret;
    }

    public static int DeleteProgramPackageRequest(
            byte protocolVersion,
            int channelId,
            int productId,
            byte[] msgCache
    )
    {
        int ret = PackMessageHead(msgCache, MessageSmsCasDeleteProgramPackageRequest, protocolVersion);
        ret = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, ret);
        ret = PackParameterWord(msgCache, productId, ParameterSmsCasProductId, ret);
        return ret;
    }

    public static int AddBlacklistItemRequest(
            byte protocolVersion,
            int channelId,
            int cardId,
            byte[] msgCache
    )
    {
        int ret = PackMessageHead(msgCache, MessageSmsCasAddBlacklistItemRequest, protocolVersion);
        ret = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, ret);
        ret = PackParameterDWord(msgCache, cardId, ParameterSmsCasSmartcardId, ret);
        return ret;
    }

    public static int GetBlacklistRequest(
            byte protocolVersion,
            int channelId,
            byte[] msgCache
    )
    {
        int ret = PackMessageHead(msgCache, MessageSmsCasGetBlacklistRequest, protocolVersion);
        ret = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, ret);
        return ret;
    }

    public static int DeleteBlacklistItemRequest(
            byte protocolVersion,
            int channelId,
            int cardId,
            byte[] msgCache
    )
    {
        int ret = PackMessageHead(msgCache, MessageSmsCasDeleteBlacklistItemRequest, protocolVersion);
        ret = PackParameterWord(msgCache, channelId, ParameterSmsCasChannelId, ret);
        ret = PackParameterDWord(msgCache, cardId, ParameterSmsCasSmartcardId, ret);
        return ret;
    }

    public static int PackageWord(int wordValue, byte[] buffer, int pos)
    {
        buffer[pos] = (byte)(wordValue >> 8);
        buffer[pos + 1] = (byte)wordValue;
        return 2;
    }

    public static int PackageDWord(int dWordValue, byte[] buffer, int pos)
    {
        buffer[pos] = (byte)(dWordValue >>> 24);
        buffer[pos + 1] = (byte)(dWordValue >>> 16);
        buffer[pos + 2] = (byte)(dWordValue >>> 8);
        buffer[pos + 3] = (byte)dWordValue;
        return 4;
    }

    public byte[] intToByteArray(final int integer) {
        int byteNum = (40 -Integer.numberOfLeadingZeros (integer < 0 ? ~integer : integer))/ 8;
        byte[] byteArray = new byte[4];

        for (int n = 0; n < byteNum; n++)
            byteArray[3 - n] = (byte) (integer>>> (n * 8));

        return (byteArray);
    }

    public static int byteArrayToInt(byte[] b, int offset) {
        int value= 0;
        for (int i = 0; i < 4; i++) {
            int shift= (4 - 1 - i) * 8;
            value +=(b[i + offset] & 0x000000FF) << shift;
        }
        return value;
    }
}

