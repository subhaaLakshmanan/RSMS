package com.ridsys.rsms.TELECAS;

import java.time.LocalDateTime;
import static java.nio.charset.StandardCharsets.US_ASCII;

public class Mail {
	  public int MailId;
	    public String Message;

	    public byte[] Package()
	    {
	        byte[] message = new byte[1024];
	        byte[] mailSender = ("fox " + MailId).getBytes(US_ASCII);
	        byte[] mailCaption = ("Say hello " + MailId).getBytes(US_ASCII);
	        byte[] mailBody = Message.getBytes(US_ASCII);

	        LocalDateTime timePoint = LocalDateTime.now();
	        int year = timePoint.getYear();
	        int msgLen = 0;
	        message[msgLen++] = (byte)MailId;
	        message[msgLen++] = (byte)(year >> 8);
	        message[msgLen++] = (byte)year;
	        message[msgLen++] = (byte)timePoint.getMonth().getValue();
	        message[msgLen++] = (byte)timePoint.getDayOfMonth();
	        message[msgLen++] = (byte)timePoint.getHour();
	        message[msgLen++] = (byte)timePoint.getMinute();
	        message[msgLen++] = (byte)timePoint.getSecond();
	        message[msgLen++] = (byte)mailSender.length;
	        System.arraycopy(mailSender, 0, message, msgLen, mailSender.length);
	        msgLen += mailSender.length;
	        message[msgLen++] = (byte)mailCaption.length;
	        System.arraycopy(mailCaption, 0, message, msgLen, mailCaption.length);
	        msgLen += mailCaption.length;
	        message[msgLen++] = (byte)mailBody.length;
	        System.arraycopy(mailBody, 0, message, msgLen, mailBody.length);
	        msgLen += mailBody.length;
	        int crc = Utils.Crc32(message, msgLen);
	        msgLen += Utils.PackageDWord(crc, message, msgLen);

	        byte[] msg = new byte[msgLen];
	        System.arraycopy(message, 0, msg, 0, msgLen);
	        return msg;
	    }
	}

