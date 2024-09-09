package com.ridsys.rsms.TELECAS;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.service.ProductTypeService;
@Component
public class GenerateStreamTCAS {
	
	@Autowired
	CommonClass c;
	@Autowired
	public GenerateStreamTCAS(CommonClass c) {
		this.c = c;
	}

//  Command1  Activation 
//	 CommonClass c=new CommonClass();
@Autowired
	 ProductTypeService pt;
   public int Activation(int cardId, byte areaCode) {
	  
       String serverAddress =c.getServerIp(pt.telecastype);
       int port =Integer.parseInt(c.getServerIp(pt.telecastype));
       int channelId = 1;
       ActiveInfoOfSubscriber[] activations = new ActiveInfoOfSubscriber[1];
       activations[0] = new ActiveInfoOfSubscriber();
       activations[0].AreaCode = areaCode;
       activations[0].CardId = cardId;
       int result = Communication.SendActiveDataCards(serverAddress, port, channelId, activations);
       if (result == Communication.Success) {
           System.out.println("Activation Success" + result);
       }
       return result;
   }


//   public int AddPackage(int cardId, int prodId, String expiry_date) {
//       int result = 1;
//       try {
//
//           int year = dateformat.dateformatclass.Getyear1(expiry_date);
//           int month = dateformat.dateformatclass.GetMonth1(expiry_date);
//           int day = dateformat.dateformatclass.GetDay1(expiry_date);
//
//           String serverAddress = new serverdetails().GetServerIpaddress();
//           int port = new serverdetails().GetServerPort();
//           int channelId = 1;
//           EntitleOfSubscriber entitleOfSubscriber = new EntitleOfSubscriber();
//           entitleOfSubscriber.CardId = cardId;
//           entitleOfSubscriber.EntitlePpcs = new EntitlePpc[1];
//           entitleOfSubscriber.EntitlePpvs = new EntitlePpv[1];
//           entitleOfSubscriber.EntitlePpcs[0] = new EntitlePpc();
//           entitleOfSubscriber.EntitlePpcs[0].ProgramPackageId = prodId;
//           entitleOfSubscriber.EntitlePpcs[0].Create = true;
//           entitleOfSubscriber.EntitlePpcs[0].ExpireYear = year;
//           entitleOfSubscriber.EntitlePpcs[0].ExpireMonth = month;
//           entitleOfSubscriber.EntitlePpcs[0].ExpireDay = day;
//           entitleOfSubscriber.EntitlePpvs[0] = new EntitlePpv();
//           entitleOfSubscriber.EntitlePpvs[0].ChannelIndex = 0;
//           entitleOfSubscriber.EntitlePpvs[0].PpvCode = 1;
//
//           EntitleOfSubscriber[] entitleOfSubscribers1 = new EntitleOfSubscriber[1];
//           entitleOfSubscribers1[0] = entitleOfSubscriber;
//           result = Communication.SendAuthDataCards(serverAddress, port, channelId, entitleOfSubscribers1);
//           if (result == Communication.Success) {
//               System.out.println("Authorize success");
//           }
//
//       } catch (Exception e) {
//       }
//       return result;
//
//   }
//
////   Command2 Package Addition (or) Extend Package expirydate
//   public int addEntitlement(int cardId, int[] prodId, String expiry_date) {
//       int result = 1;
//       try {
//
//           int year = dateformatclass.Getyear1(expiry_date);
//           int month = dateformatclass.GetMonth1(expiry_date);
//           int day = dateformatclass.GetDay1(expiry_date);
//
//           String serverAddress = new serverdetails().GetServerIpaddress();
//           int port = new serverdetails().GetServerPort();
//           int channelId = 1;
//           EntitleOfSubscriber entitleOfSubscriber = new EntitleOfSubscriber();
//           entitleOfSubscriber.CardId = cardId;
//           entitleOfSubscriber.EntitlePpcs = new EntitlePpc[prodId.length];
//           entitleOfSubscriber.EntitlePpvs = new EntitlePpv[prodId.length];
//           for (int i = 0; i < prodId.length; i++) {
//
//               entitleOfSubscriber.EntitlePpcs[i] = new EntitlePpc();
//               entitleOfSubscriber.EntitlePpcs[i].ProgramPackageId = prodId[i];
//               entitleOfSubscriber.EntitlePpcs[i].Create = true;
//               entitleOfSubscriber.EntitlePpcs[i].ExpireYear = year;
//               entitleOfSubscriber.EntitlePpcs[i].ExpireMonth = month;
//               entitleOfSubscriber.EntitlePpcs[i].ExpireDay = day;
//               entitleOfSubscriber.EntitlePpvs[i] = new EntitlePpv();
//               entitleOfSubscriber.EntitlePpvs[i].ChannelIndex = 0;
//               entitleOfSubscriber.EntitlePpvs[i].PpvCode = 1;
//           }
//
//           EntitleOfSubscriber[] entitleOfSubscribers1 = new EntitleOfSubscriber[1];
//           entitleOfSubscribers1[0] = entitleOfSubscriber;
//           result = Communication.SendAuthDataCards(serverAddress, port, channelId, entitleOfSubscribers1);
//           if (result == Communication.Success) {
//               System.out.println("Authorize success");
//           }
//       } catch (Exception e) {
//       }
//       return result;
//
//   }
//
   public int addEntitlement6_0(int cardId, List<PackageInformation> prodId, String expiry_date) {
       int result = 1;
       try {

           int year = Dateformat.Getyear1(expiry_date);
           int month = Dateformat.GetMonth1(expiry_date);
           int day = Dateformat.GetDay1(expiry_date);

           String serverAddress = c.getServerIp(pt.telecastype);
        		   
           int port = c.getServerPort(pt.telecastype);
           int channelId = 1;
           EntitleOfSubscriber entitleOfSubscriber = new EntitleOfSubscriber();
           entitleOfSubscriber.CardId = cardId;
           entitleOfSubscriber.EntitlePpcs = new EntitlePpc[prodId.size()];
           entitleOfSubscriber.EntitlePpvs = new EntitlePpv[prodId.size()];
           int i = 0;
           for (PackageInformation pi : prodId) {

               entitleOfSubscriber.EntitlePpcs[i] = new EntitlePpc();
               entitleOfSubscriber.EntitlePpcs[i].ProgramPackageId = pi.getCasproductid();
               entitleOfSubscriber.EntitlePpcs[i].Create = true;
               entitleOfSubscriber.EntitlePpcs[i].ExpireYear = year;
               entitleOfSubscriber.EntitlePpcs[i].ExpireMonth = month;
               entitleOfSubscriber.EntitlePpcs[i].ExpireDay = day;
               entitleOfSubscriber.EntitlePpvs[i] = new EntitlePpv();
               entitleOfSubscriber.EntitlePpvs[i].ChannelIndex = 0;
               entitleOfSubscriber.EntitlePpvs[i].PpvCode = 1;
               i++;
           }

           EntitleOfSubscriber[] entitleOfSubscribers1 = new EntitleOfSubscriber[1];
           entitleOfSubscribers1[0] = entitleOfSubscriber;
           result = Communication.SendAuthDataCards(serverAddress, port, channelId, entitleOfSubscribers1);
           if (result == Communication.Success) {
               System.out.println("Authorize success");
           }
       } catch (Exception e) {
       }
       return result;

   }
//
////   De-Activate
//   public int Deactivate(int cardId, int[] prodId) {
//       String serverAddress = new serverdetails().GetServerIpaddress();
//       int port = new serverdetails().GetServerPort();
//       int channelId = 1;
//       EntitleOfSubscriber entitleOfSubscriber = new EntitleOfSubscriber();
//       entitleOfSubscriber.CardId = cardId;
//       int year = new dateconversion().getcurrentyear();
//       int month = new dateconversion().getcurrentmonth();
//       int day = new dateconversion().getcurrentday();
//       entitleOfSubscriber.EntitlePpcs = new EntitlePpc[prodId.length];
//       entitleOfSubscriber.EntitlePpvs = new EntitlePpv[prodId.length];
//       for (int i = 0; i < prodId.length; i++) {
//           entitleOfSubscriber.EntitlePpcs[i] = new EntitlePpc();
//           entitleOfSubscriber.EntitlePpcs[i].ProgramPackageId = prodId[i];
//           entitleOfSubscriber.EntitlePpcs[i].Create = false;
//           entitleOfSubscriber.EntitlePpcs[i].ExpireYear = year;
//           entitleOfSubscriber.EntitlePpcs[i].ExpireMonth = month;
//           entitleOfSubscriber.EntitlePpcs[i].ExpireDay = day;
//           entitleOfSubscriber.EntitlePpvs[i] = new EntitlePpv();
//           entitleOfSubscriber.EntitlePpvs[i].ChannelIndex = 0;
//           entitleOfSubscriber.EntitlePpvs[i].PpvCode = 1;
//       }
//
//       EntitleOfSubscriber[] entitleOfSubscribers1 = new EntitleOfSubscriber[1];
//       entitleOfSubscribers1[0] = entitleOfSubscriber;
//       int result = Communication.SendAuthDataCards(serverAddress, port, channelId, entitleOfSubscribers1);
//       if (result == Communication.Success) {
//           System.out.println("De-Activated success");
//       }
//       return result;
//
//   }
//
////  Command3  add a card to blacklist    
//   public int AddToBlock(int cardId) {
//       System.out.println("ADD BLOCK LIST COMMAND CardId : " + cardId);
//       String serverAddress = new serverdetails().GetServerIpaddress();
//       int port = new serverdetails().GetServerPort();
//       int channelId = 1;
//       int cardIdToBlacklist = cardId;
//       int result = Communication.AddSubscriberToBlacklist(serverAddress, port, channelId, cardIdToBlacklist);
//       if (result == Communication.Success) {
//           System.out.println("Card Blocked");
//       }
//       return result;
//   }

//   Command4  send fingerprint    
   public int SendFingerPrint(int cardId, int fp_type, int fp_direction, int transparency, int position, int service_id, int x, int y, String f_color, String bg_color, int pertime, int total_time, int font_size, int unit_time, int flag,int castype) {
       System.out.println("SEND FINGER PRINT COMMAND  CardId : " + cardId + " Fp_Type : " + fp_type + " fp_direction : " + fp_direction + " transparency : " + transparency + " position : " + position + " service_id : " + service_id + " x : " + x + " y: " + y + " f_color : " + f_color + " bg_color : " + bg_color + " pertime : " + pertime + " total_time : " + total_time + " font_size : " + font_size + " unit_time : " + unit_time + " flag : " + flag);
       String serverAddress = c.getServerIp(castype);
       int port = c.getServerPort(castype);
       int channelId = 1;
       FingerPrint fingerPrint = new FingerPrint(flag, fp_type, fp_direction, transparency, position, service_id, x, y, f_color, bg_color, pertime, total_time, font_size, unit_time);
//       FingerPrint fingerPrint = new FingerPrint();
       int result = Communication.SendFingerPrint(serverAddress, port, channelId, cardId, fingerPrint);
       System.out.println("tele api finger print:" + result);
       if (result == Communication.Success) {
           System.out.println("Finger Print Sent Success");
       }
       return result;
   }
//  Command5    delete fingerprint    

   public int StopFingerPrint(int cardId,int castype) {
       System.out.println("STOP FINGER PRINT COMMAND  CardId : " + cardId);
       String serverAddress = c.getServerIp(castype);
       int port = c.getServerPort(castype);
       int channelId = 1;
       int result = Communication.StopFingerPrint(serverAddress, port, channelId, cardId);
       if (result == Communication.Success) {
           System.out.println("Stopped Finger Print Sucess");
       }
       return result;
   }

//  Command6   send area fingerprint    
   public int SendAreaFingerPrint(byte areaCode, int fp_type, int fp_direction, int transparency, int position, int service_id, int x, int y, String f_color, String bg_color, int pertime, int total_time, int font_size, int unit_time, int flag,int castype) {
       System.out.println("TELECAST SEND AREA FINGER PRINT COMMAND  AreaCode : " + areaCode + " Fp_Type : " + fp_type + " fp_direction : " + fp_direction + " transparency : " + transparency + " position : " + position + " service_id : " + service_id + " x : " + x + " y: " + y + " f_color : " + f_color + " bg_color : " + bg_color + " pertime : " + pertime + " total_time : " + total_time + " font_size : " + font_size + " unit_time : " + unit_time + " flag : " + flag);
       String serverAddress = c.getServerIp(castype);
       int port = c.getServerPort(castype);
       int channelId = pt.telecaschannelid;
       FingerPrint fingerPrint = new FingerPrint(flag, fp_type, fp_direction, transparency, position, service_id, x, y, f_color, bg_color, pertime, total_time, font_size, unit_time);
       int result = Communication.SendAreaFingerPrint(serverAddress, port, channelId, areaCode, fingerPrint);
       if (result == Communication.Success) {
           System.out.println("send area Finger print");
       }
       return result;
   }
//  Command7     delete area fingerprint    

   public int StopAreaFingerPrint(byte areaCode,int castype) {
       System.out.println("STOP AREA FINGER PRINT COMMAND  AreaCode : " + areaCode);
       String serverAddress = c.getServerIp(castype);
       int port = c.getServerPort(castype);
       int channelId = 1;
       int result = Communication.StopAreaFingerPrint(serverAddress, port, channelId, areaCode);
       if (result == Communication.Success) {
           System.out.println("delete area finger print");
       }
       return result;
   }

//  Command8 Mail
   public int SendMailToCard(int cardId, String Msg, int count,int castype) {
       System.out.println("SEND MAIL TO CARD COMMAND  CardId : " + cardId + " Msg : " + Msg + " Count : " + count);
       String serverAddress = c.getServerIp(castype);
       int port = c.getServerPort(castype);
       int channelId = 1;
       Mail mail = new Mail();
       mail.MailId = count;
       mail.Message = Msg;
       int result = Communication.SendMail(serverAddress, port, channelId, cardId, mail);
       if (result == Communication.Success) {
           System.out.println("Mail send success");
       }
       return result;
   }

//  Command9 Area Mail
   public int SendAreaMail(byte areaCode, String Msg, int count,int castype) {
       System.out.println("SEND AREA MAIL COMMAND  AreaCode : " + areaCode + " Msg : " + Msg + " Count : " + count);
       String serverAddress = c.getServerIp(castype);
       int port = c.getServerPort(castype);
       int channelId = 1;
       Mail mail = new Mail();
       mail.MailId = count;
       mail.Message = Msg;
       int result = Communication.SendAreaMail(serverAddress, port, channelId, areaCode, mail);
       if (result == Communication.Success) {
           System.out.println("send area mail success");
       }
       return result;
   }

   public int SendOsdToCard(int cardId, String OsdMsg, int ServiceId, int duration, int fontsize, int position, String frgb, String brgb,int castype) {
       System.out.println("SEND OSD TO CARD COMMAND CardId : " + cardId + " Msg : " + OsdMsg + " Service Id : " + ServiceId + " Duration : " + duration + " Fontsize : " + fontsize + " Position : " + position + " frgb : " + frgb + " bgrgb : " + brgb);
       String serverAddress = c.getServerIp(castype);
       int port = c.getServerPort(castype);
       int channelId = 1;
       String[] split = frgb.split(",");
       String[] bgsplit = brgb.split(",");
       Osd osd = new Osd();
       osd.Message = OsdMsg;
       osd.ServiceId = ServiceId;
       osd.Duration = duration;
       osd.FontSize = fontsize;
       osd.Position = position;
       osd.Foreground = new Rgb(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]));
       osd.Background = new Rgb(Integer.parseInt(bgsplit[0]), Integer.parseInt(bgsplit[1]), Integer.parseInt(bgsplit[2]));
       int result = Communication.SendOsd(serverAddress, port, channelId, cardId, osd);
       System.out.println("osd result tele:" + result);
       if (result == Communication.Success) {
           System.out.println("OSD Success");
       }
       return result;
   }

//Command11 Area Osd 
   public int SendAreaOsd(byte areaCode, String OsdMsg, int ServiceId, int duration, int fontsize, int position, String font_color, String back_color,int castype) {
       System.out.println("SEND AREA OSD COMMAND AreaCode : " + areaCode + " Msg : " + OsdMsg + " Service Id : " + ServiceId + " Duration : " + duration + " Fontsize : " + fontsize + " Position : " + position + " font_color : " + font_color + " bg_color: " + back_color);
       String serverAddress = c.getServerIp(castype);
       int port = c.getServerPort(castype);
       int channelId = 1;
       String[] split = font_color.split(",");
       String[] bgsplit = back_color.split(",");
       Osd osd = new Osd();
       osd.Message = OsdMsg;
       osd.ServiceId = ServiceId;
       osd.Duration = duration;
       osd.FontSize = fontsize;
       osd.Position = position;
       osd.Foreground = new Rgb(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]));
       osd.Background = new Rgb(Integer.parseInt(bgsplit[0]), Integer.parseInt(bgsplit[1]), Integer.parseInt(bgsplit[2]));
       int result = Communication.SendAreaOsd(serverAddress, port, channelId, areaCode, osd);
       if (result == Communication.Success) {
           System.out.println("send area osd sucess");
       }
       return result;
   }

//Command12 send force osd
   public int ForceOsdSend(byte areaCode, String OsdMsg, int ServiceId, int duration, int fontsize, int position, String font_color, String back_color,int castype) {
       System.out.println("FORCE OSD SEND COMMAND AreaCode : " + areaCode + " Msg : " + OsdMsg + " Service Id : " + ServiceId + " Duration : " + duration + " Fontsize : " + fontsize + " Position : " + position + " font_color : " + font_color + " bg_color: " + back_color);
       String serverAddress = c.getServerIp(castype);
       int port = c.getServerPort(castype);
       int channelId = 1;
       String[] split = font_color.split(",");
       String[] bgsplit = back_color.split(",");
       Osd osd = new Osd();
       osd.Message = OsdMsg;
       osd.ServiceId = ServiceId;
       osd.Duration = duration;
       osd.FontSize = fontsize;
       osd.Position = position;
       osd.Foreground = new Rgb(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]));
       osd.Background = new Rgb(Integer.parseInt(bgsplit[0]), Integer.parseInt(bgsplit[1]), Integer.parseInt(bgsplit[2]));
       int result = Communication.SendForceOsd(serverAddress, port, channelId, areaCode, osd, false);
       if (result == Communication.Success) {
           System.out.println("force osd success");
       }
       return result;
   }

//Command13 stop force osd 
   public int ForceOsdStop(byte areaCode, String OsdMsg, int ServiceId, int duration, int fontsize, int position, String font_color, String back_color,int castype) {
       System.out.println("FORCE OSD STOP COMMAND AreaCode : " + areaCode + " Msg : " + OsdMsg + " Service Id : " + ServiceId + " Duration : " + duration + " Fontsize : " + fontsize + " Position : " + position + " font_color : " + font_color + " bg_color: " + back_color);
       String serverAddress = c.getServerIp(castype);
       int port = c.getServerPort(castype);
       int channelId = 1;
       String[] split = font_color.split(",");
       String[] bgsplit = back_color.split(",");
       Osd osd = new Osd();
       osd.Message = OsdMsg;
       osd.ServiceId = ServiceId;
       osd.Duration = duration;
       osd.FontSize = fontsize;
       osd.Position = position;
       osd.Foreground = new Rgb(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]));
       osd.Background = new Rgb(Integer.parseInt(bgsplit[0]), Integer.parseInt(bgsplit[1]), Integer.parseInt(bgsplit[2]));
       int result = Communication.SendForceOsd(serverAddress, port, channelId, areaCode, osd, true);
       if (result == Communication.Success) {
           System.out.println("stop osd :");
       }
       return result;
   }

//// Command10  Send OSD To Card
//   public int SendOsdToCard(int cardId, String OsdMsg, int ServiceId, int duration, int fontsize, int position, String frgb, String brgb) {
//       System.out.println("SEND OSD TO CARD COMMAND  CardId : " + cardId + " Msg : " + OsdMsg + " Service Id : " + ServiceId + " Duration : " + duration + " Fontsize : " + fontsize + " Position : " + position + " frgb : " + frgb + " bgrgb : " + brgb);
//       String serverAddress = new serverdetails().GetServerIpaddress();
//       int port = new serverdetails().GetServerPort();
//       int channelId = 1;
//       String[] split = frgb.split(",");
//       String[] bgsplit = brgb.split(",");
//       Osd osd = new Osd();
//       osd.Message = OsdMsg;
//       osd.ServiceId = ServiceId;
//       osd.Duration = duration;
//       osd.FontSize = fontsize;
//       osd.Position = position;
//       osd.Foreground = new Rgb(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]));
//       osd.Background = new Rgb(Integer.parseInt(bgsplit[0]), Integer.parseInt(bgsplit[0]), Integer.parseInt(bgsplit[0]));
//       int result = Communication.SendOsd(serverAddress, port, channelId, cardId, osd);
//       System.out.println("osd result tele:" + result);
//       if (result == Communication.Success) {
//           System.out.println("OSD Success");
//       }
//       return result;
//   }
//
////  Command11 Area Osd    
//   public int SendAreaOsd(byte areaCode, String OsdMsg, int ServiceId, int duration, int fontsize, int position) {
//       System.out.println("SEND AREA OSD COMMAND  AreaCode : " + areaCode + " Msg : " + OsdMsg + " Service Id : " + ServiceId + " Duration : " + duration + " Fontsize : " + fontsize + " Position : " + position);
//       String serverAddress = new serverdetails().GetServerIpaddress();
//       int port = new serverdetails().GetServerPort();
//       int channelId = 1;
//       Osd osd = new Osd();
//       osd.Message = OsdMsg;
//       osd.ServiceId = ServiceId;
//       osd.Duration = duration;
//       osd.FontSize = fontsize;
//       osd.Position = position;
//       osd.Foreground = new Rgb(255, 255, 255);
//       osd.Background = new Rgb(0, 128, 255);
//       int result = Communication.SendAreaOsd(serverAddress, port, channelId, areaCode, osd);
//       if (result == Communication.Success) {
//           System.out.println("send area osd sucess");
//       }
//       return result;
//   }
//
////  Command12  send force osd
//   public int ForceOsdSend(byte areaCode, String OsdMsg, int ServiceId, int duration, int fontsize, int position) {
//       System.out.println("FORCE OSD SEND COMMAND  AreaCode : " + areaCode + " Msg : " + OsdMsg + " Service Id : " + ServiceId + " Duration : " + duration + " Fontsize : " + fontsize + " Position : " + position);
//       String serverAddress = new serverdetails().GetServerIpaddress();
//       int port = new serverdetails().GetServerPort();
//       int channelId = 1;
//       Osd osd = new Osd();
//       osd.Message = OsdMsg;
//       osd.ServiceId = ServiceId;
//       osd.Duration = duration;
//       osd.FontSize = fontsize;
//       osd.Position = position;
//       osd.Foreground = new Rgb(255, 255, 255);
//       osd.Background = new Rgb(0, 128, 255);
//       int result = Communication.SendForceOsd(serverAddress, port, channelId, areaCode, osd, false);
//       if (result == Communication.Success) {
//           System.out.println("force osd success");
//       }
//       return result;
//   }
//
////  Command13 stop force osd    
//   public int ForceOsdStop(byte areaCode, String OsdMsg, int ServiceId, int duration, int fontsize, int position) {
//       System.out.println("FORCE OSD STOP COMMAND  AreaCode : " + areaCode + " Msg : " + OsdMsg + " Service Id : " + ServiceId + " Duration : " + duration + " Fontsize : " + fontsize + " Position : " + position);
//       String serverAddress = new serverdetails().GetServerIpaddress();
//       int port = new serverdetails().GetServerPort();
//       int channelId = 1;
//       Osd osd = new Osd();
//       osd.Message = OsdMsg;
//       osd.ServiceId = ServiceId;
//       osd.Duration = duration;
//       osd.FontSize = fontsize;
//       osd.Position = position;
//       osd.Foreground = new Rgb(255, 255, 255);
//       osd.Background = new Rgb(0, 128, 255);
//       int result = Communication.SendForceOsd(serverAddress, port, channelId, areaCode, osd, true);
//       if (result == Communication.Success) {
//           System.out.println("stop osd :");
//       }
//       return result;
//   }
//  Command14  create program channel    
//   public int ProgramChannelCreate(String ServiceName, int productId, int TsId, int ServiceId) {
//       String serverAddress = new serverdetails().GetServerIpaddress();
//       int port = new serverdetails().GetServerPort();
//       int channelId = 1;
//       Main m = new Main();
//       ProgramChannel channel = new ProgramChannel();
//       channel.setProductId(productId);
//       channel.setName(ServiceName);
//       channel.setTransportStreamId(TsId);
//       channel.setServiceId(ServiceId);
//       int result = Communication.CreateProgramChannel(serverAddress, port, channelId, channel);
//       if (result == Communication.Success) {
//           System.out.println("program channel success");
//       }
//       return result;
//   }

//  Command15  get channel list    
//   public int GetProgramChannelList(ArrayList<ProgramChannel> channelList) {
//       String serverAddress = new serverdetails().GetServerIpaddress();
//       int port = new serverdetails().GetServerPort();
//       int channelId = 1;
//       int result = Communication.GetProgramChannelList(serverAddress, port, channelId, channelList);
//       if (result == Communication.Success) {
//           System.out.println("Successfully Get Program Channel list");
//       }
//       return result;
//   }

//  Command16 delete channel    
//   public int ProgramChannelDelete(int ProductId) {
//       String serverAddress = new serverdetails().GetServerIpaddress();
//       int port = new serverdetails().GetServerPort();
//       int channelId = 1;
//       int result = Communication.DeleteProgramChannel(serverAddress, port, channelId, ProductId);
//       if (result == Communication.Success) {
//           System.out.println("Channel Deleted ");
//       }
//       return result;
//   }

//  Command17 create Alacarte program package    (or) Update
//   public int AlacartePackageCreate(int productId, String Name, int AddChannelProductId) {
//       String serverAddress = new serverdetails().GetServerIpaddress();
//       int port = new serverdetails().GetServerPort();
//       int channelId = 1;
//       ProgramPackage programPackage = new ProgramPackage();
//       programPackage.setProductId(productId);
//       programPackage.setName(Name);
//       programPackage.AddChannelProductId(AddChannelProductId);
//       int result = Communication.CreateProgramPackage(serverAddress, port, channelId, programPackage);
//       if (result == Communication.Success) {
//           System.out.println("package created successfully");
//       }
//       return result;
//   }

//   Create program package
//   public int ProgramPackageCreate(int productId, String Name, int[] AddChannelProductId) {
//       String serverAddress = new serverdetails().GetServerIpaddress();
//       int port = new serverdetails().GetServerPort();
//       int channelId = 1;
//       ProgramPackage programPackage = new ProgramPackage();
//       programPackage.setProductId(productId);
//       programPackage.setName(Name);
//
//       for (int i = 0; i < AddChannelProductId.length; i++) {
//           programPackage.AddChannelProductId(AddChannelProductId[i]);
//       }
//       int result = Communication.CreateProgramPackage(serverAddress, port, channelId, programPackage);
//       if (result == Communication.Success) {
//           System.out.println("package created successfully");
//       }
//       return result;
//   }

//   Command18 get program package list    
//   public int GetProgramPackageList(ArrayList<ProgramPackage> programPackageList) {
//       String serverAddress = new serverdetails().GetServerIpaddress();
//       int port = new serverdetails().GetServerPort();
//       int channelId = 1;
//       int result = Communication.GetProgramPackageList(serverAddress, port, channelId, programPackageList);
//       if (result == Communication.Success) {
//           int i = 1;
//           for (ProgramPackage pp : programPackageList) {
//               System.out.println(" pp " + i + ": " + pp.GetName() + " id : " + pp.GetProductId());
//           }
//       }
//       return result;
//   }

//  Command19  delete program package    
//   public int ProgramPackageDelete(int productId) {
//       String serverAddress = new serverdetails().GetServerIpaddress();
//       int port = new serverdetails().GetServerPort();
//       int channelId = 1;
//       int result = Communication.DeleteProgramPackage(serverAddress, port, channelId, productId);
//       if (result == Communication.Success) {
//           System.out.println("package deleted successfully");
//       }
//       return result;
//   }

}


