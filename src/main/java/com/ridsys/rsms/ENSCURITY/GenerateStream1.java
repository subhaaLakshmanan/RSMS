package com.ridsys.rsms.ENSCURITY;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.models.Master;
@Component
public class GenerateStream1 {
@Autowired
CommonClass c;
    //LOGIN
    public ResponceObject login() {
        ResponceObject responce = null;
        try {
            BitOutputStream os = new BitOutputStream(102 * 8);

            //wVer(2bytes)
            os.writeFromLSB(0x0061, 16);
            //wSign(2bytes)
            os.writeFromLSB(0x0000, 16);
            //wType(2bytes)
            os.writeFromLSB(0x01, 8);
            os.writeFromLSB(0x01, 8);
            //nDataLen(2bytes)
            os.writeFromLSB(102, 16);
            //nHeadExLen(2bytes)
            os.writeFromLSB(88, 16);
            //pDataExt(4bytes)
            os.writeFromLSB(0x00, 32);
            //iLcoId(4bytes)
            os.writeFromLSB(1, 32);
            //iOperatorId(4bytes)
            os.writeFromLSB(1, 32);
            //szOperatorName(80bytes)
            int extra_id = 80 - "mso".length();
            os.write("mso".getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }

            responce = sendCommand(os.toByteArray(), false);

        } catch (Exception e) {
            System.out.println("Exception at login:" + e.getMessage());
        }
        return responce;
    }

    //LOGOUT
    public ResponceObject logout() {
        ResponceObject responce = null;
        try {
            BitOutputStream os = new BitOutputStream(102 * 8);

            //wVer(2bytes)
            os.writeFromLSB(0x0061, 16);
            //wSign(2bytes)
            os.writeFromLSB(0x0000, 16);
            //wType(2bytes)
            os.writeFromLSB(0x01, 8);
            os.writeFromLSB(0x02, 8);
            //nDataLen(2bytes)
            os.writeFromLSB(102, 16);
            //nHeadExLen(2bytes)
            os.writeFromLSB(88, 16);
            //pDataExt(4bytes)
            os.writeFromLSB(0x00, 32);
            //iLcoId(4bytes)
            os.writeFromLSB(1, 32);
            //iOperatorId(4bytes)
            os.writeFromLSB(1, 32);
            //szOperatorName(80bytes)
            int extra_id = 80 - "mso".length();
            os.write("mso".getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }

            responce = sendCommand(os.toByteArray(), false);
        } catch (Exception e) {
            System.out.println("Exception at login:" + e.getMessage());
        }
        return responce;
    }

    //ADD OSD
    public ResponceObject sendOSD(int card, String message, String start_time, String end_time, int position, int font_size, String text_color, String bg_color, String operator_name) {
        ResponceObject responce = null;
        try {

            ECalender eobj;

            String b_rgb[] = bg_color.split(",");
            String t_rgb[] = text_color.split(",");

            BitOutputStream os = new BitOutputStream(399 * 8);

            //wVer(2bytes)
            os.writeFromLSB(0x0061, 16);
            //wSign(2bytes)
            os.writeFromLSB(0x0000, 16);
            //wType(2bytes)
            os.writeFromLSB(0x04, 8);
            os.writeFromLSB(0x01, 8);
            //nDataLen(2bytes)
            os.writeFromLSB(399, 16);
            //nHeadExLen(2bytes)
            os.writeFromLSB(385, 16);
            //pDataExt(4bytes)
            os.writeFromLSB(0x00, 32);
            //uStartCardNum(4bytes)
            os.write(card);
            //uEndCardNum(4bytes)
            os.write(card);
            //iProductID(4bytes)
            os.writeFromLSB(0, 32);
            //szContent(256bytes)
            int extra_id = 256 - message.length();
            os.write(message.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }
            //StartTime(7 bytes)
            eobj = new ECalender(start_time);
            //wYear(2 bytes)
            os.writeFromLSB(eobj.getYear(), 16);
            //iMonth(1 byte)
            os.writeFromLSB(eobj.getMonth(), 8);
            //iDay(1 byte)
            os.writeFromLSB(eobj.getDay(), 8);
            //iHour(1 byte)
            os.writeFromLSB(eobj.getHour(), 8);
            //iMinute(1 byte)
            os.writeFromLSB(eobj.getMinute(), 8);
            //iSecond(1 byte)
            os.writeFromLSB(eobj.getSecond(), 8);

            //EndTime(7 bytes)
            eobj = new ECalender(end_time);
            //wYear(2 bytes)
            os.writeFromLSB(eobj.getYear(), 16);
            //iMonth(1 byte)
            os.writeFromLSB(eobj.getMonth(), 8);
            //iDay(1 byte)
            os.writeFromLSB(eobj.getDay(), 8);
            //iHour(1 byte)
            os.writeFromLSB(eobj.getHour(), 8);
            //iMinute(1 byte)
            os.writeFromLSB(eobj.getMinute(), 8);
            //iSecond(1 byte)
            os.writeFromLSB(eobj.getSecond(), 8);

            //iCounts(4byte)  // prefer 0 ,will work based on duration
            os.writeFromLSB(0, 32);
            //iPriority(1byte) //0-normal 1-high 2-real_time priority
            os.writeFromLSB(0, 8);
            //iPosition(1byte) //0-top 1-bottom 2-top,bottom 3-left 4-right 5-left,right from 7 to force 
            os.writeFromLSB(position, 8);
            //iFont_Size(1byte) //255 max
            os.writeFromLSB(font_size, 8);
            //iFont_Type(1byte)  //reserved 00
            os.writeFromLSB(0, 8);
            //iFont_Color(4byte)
            for (String fc : t_rgb) {
                os.writeFromLSB(Integer.parseInt(fc), 8);
            }
            //iBackground_Color(4byte)
            for (String bc : b_rgb) {
                os.writeFromLSB(Integer.parseInt(bc), 8);
            }
            //szOperatorName(80byte)
            extra_id = 80 - operator_name.length();
            os.write(operator_name.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }
            //szAddressRegion(7byte)
            os.writeFromLSB(0, 56);
            //nLcoId(4byte)
//            os.writeFromLSB(0, position);

            responce = sendCommand(os.toByteArray(), true);

        } catch (Exception e) {
            System.out.println("Exception at send OSD e:" + e.getMessage());
        }
        return responce;
    }

    //DELETE OSD
    public ResponceObject deleteOSD(String message_id, String operator_name) {
        ResponceObject responce = null;
        try {

            BitOutputStream os = new BitOutputStream(102 * 8);

            int subint = 0;

            byte[] buffer = new byte[message_id.length() / 2];
            for (int i = 0; i < message_id.length() / 2; i++) {
                int temp = i + subint;
                String substr = message_id.substring(temp, temp + 2);
                subint = Integer.parseInt(substr, 16);
                buffer[i] = (byte) subint;
                subint = i + 1;
            }

            //wVer(2bytes)
            os.writeFromLSB(0x0061, 16);
            //wSign(2bytes)
            os.writeFromLSB(0x0000, 16);
            //wType(2bytes)
            os.writeFromLSB(0x04, 8);
            os.writeFromLSB(0x02, 8);
            //nDataLen(2bytes)
            os.writeFromLSB(102, 16);
            //nHeadExLen(2bytes)
            os.writeFromLSB(88, 16);
            //pDataExt(4bytes)
            os.writeFromLSB(0x00, 32);
            //i64MessageID(8bytes)
            for (int i = 0; i < buffer.length; i++) {
                os.writeFromLSB(buffer[i], 8);
            }
            //szOperatorName(80bytes)
//            int extra_id = 80 - operator_name.length();
//            os.write(operator_name.getBytes());
//            for (int i = 0; i < extra_id; i++) {
//                os.writeFromLSB(0x00, 8);
//            }
//            
            int extra_id = 80 - (operator_name.length() * 2);
            int j = 0;
            for (int i = 0; i < (operator_name.length() * 2); i++) {
                if (i % 2 == 0) {
                    System.out.println("I :" + i + " J" + j);
                    System.out.println("Get char:" + operator_name.charAt(j));
                    os.write(operator_name.charAt(j));
                    j++;
                } else {
                    System.out.println("else I :" + i + " J" + j);
//                    os.writeFromLSB(0x00, 8);
                }
            }
//            os.write(customer_name.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }

            responce = sendCommand(os.toByteArray(), false);

        } catch (Exception e) {
            System.out.println("Exception at delete OSD:" + e.getMessage());
        }

        return responce;
    }

    //DELETE MAIL
    public ResponceObject deleteMail(String mail_id, String operator_name) {
        ResponceObject responce = null;
        try {

            BitOutputStream os = new BitOutputStream(102 * 8);

            int subint = 0;

            byte[] buffer = new byte[mail_id.length() / 2];
            for (int i = 0; i < mail_id.length() / 2; i++) {
                int temp = i + subint;
                String substr = mail_id.substring(temp, temp + 2);
                subint = Integer.parseInt(substr, 16);
                buffer[i] = (byte) subint;
                subint = i + 1;
            }

            //wVer(2bytes)
            os.writeFromLSB(0x0061, 16);
            //wSign(2bytes)
            os.writeFromLSB(0x0000, 16);
            //wType(2bytes)
            os.writeFromLSB(0x03, 8);
            os.writeFromLSB(0x02, 8);
            //nDataLen(2bytes)
            os.writeFromLSB(102, 16);
            //nHeadExLen(2bytes)
            os.writeFromLSB(88, 16);
            //pDataExt(4bytes)
            os.writeFromLSB(0x00, 32);
            //i64MessageID(8bytes)
            for (int i = 0; i < buffer.length; i++) {
                os.writeFromLSB(buffer[i], 8);
            }
            //szOperatorName(80bytes)
            int extra_id = 80 - operator_name.length();
            os.write(operator_name.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }

            responce = sendCommand(os.toByteArray(), false);

        } catch (Exception e) {
            System.out.println("Exception at delete Mail:" + e.getMessage());
        }

        return responce;
    }

    //DELETE FINGERPRINT EMM
    public ResponceObject deleteFingerprintEMM(String message_id, String operator_name) {
        ResponceObject responce = null;
        try {

            BitOutputStream os = new BitOutputStream(102 * 8);

            int subint = 0;

            byte[] buffer = new byte[message_id.length() / 2];
            for (int i = 0; i < message_id.length() / 2; i++) {
                int temp = i + subint;
                String substr = message_id.substring(temp, temp + 2);
                subint = Integer.parseInt(substr, 16);
                buffer[i] = (byte) subint;
                subint = i + 1;
            }

            //wVer(2bytes)
            os.writeFromLSB(0x0061, 16);
            //wSign(2bytes)
            os.writeFromLSB(0x0000, 16);
            //wType(2bytes)
            os.writeFromLSB(0x0C, 8);
            os.writeFromLSB(0x02, 8);
            //nDataLen(2bytes)
            os.writeFromLSB(102, 16);
            //nHeadExLen(2bytes)
            os.writeFromLSB(88, 16);
            //pDataExt(4bytes)
            os.writeFromLSB(0x00, 32);
            //i64MessageID(8bytes)
            for (int i = 0; i < buffer.length; i++) {
                os.writeFromLSB(buffer[i], 8);
            }
//            os.writeFromLSB(0x4000000000000012l, 64);
            //szOperatorName(80bytes)
            int extra_id = 80 - operator_name.length();
            os.write(operator_name.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }

            responce = sendCommand(os.toByteArray(), false);

        } catch (Exception e) {
            System.out.println("Exception at delete Mail:" + e.getMessage());
        }

        return responce;
    }

    //CONDITIONAL OSD
    public ResponceObject sendConditionalOSD(int lco_id, String operator_name, String start_time, String end_time, String intend_to, int intend_id, String message, String bg_color, String text_color, int position, int font_size) {
        ResponceObject responce = null;
        try {

            BitOutputStream os = new BitOutputStream(417 * 8);

            ECalender eobj;

            String b_rgb[] = bg_color.split(",");
            String t_rgb[] = text_color.split(",");

            //wVer(2bytes)
            os.writeFromLSB(0x0061, 16);
            //wSign(2bytes)
            os.writeFromLSB(0x0000, 16);
            //wType(2bytes)
            os.writeFromLSB(0x0C, 8);
            os.writeFromLSB(0x01, 8);
            //nDataLen(2bytes)
            os.writeFromLSB(417, 16);
            //nHeadExLen(2bytes)
            os.writeFromLSB(403, 16);
            //pDataExt(4bytes)
            os.writeFromLSB(0x00, 32);
            //nLcoId(4bytes)
            os.writeFromLSB(lco_id, 32);
            //szOperatorName(80bytes)
            int extra_id = 80 - operator_name.length();
            os.write(operator_name.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }
            //conditionType(4bytes)
            os.writeFromLSB(0x05, 32);
            //StartTime(7 bytes)
            eobj = new ECalender(start_time);
            //wYear(2 bytes)
            os.writeFromLSB(eobj.getYear(), 16);
            //iMonth(1 byte)
            os.writeFromLSB(eobj.getMonth(), 8);
            //iDay(1 byte)
            os.writeFromLSB(eobj.getDay(), 8);
            //iHour(1 byte)
            os.writeFromLSB(eobj.getHour(), 8);
            //iMinute(1 byte)
            os.writeFromLSB(eobj.getMinute(), 8);
            //iSecond(1 byte)
            os.writeFromLSB(eobj.getSecond(), 8);

            //EndTime(7 bytes)
            ECalender eobj1 = new ECalender(end_time);
            //wYear(2 bytes)
            os.writeFromLSB(eobj1.getYear(), 16);
            //iMonth(1 byte)
            os.writeFromLSB(eobj1.getMonth(), 8);
            //iDay(1 byte)
            os.writeFromLSB(eobj1.getDay(), 8);
            //iHour(1 byte)
            os.writeFromLSB(eobj1.getHour(), 8);
            System.out.println("hour:" + eobj1.getHour());
            //iMinute(1 byte)
            os.writeFromLSB(eobj1.getMinute(), 8);
            //iSecond(1 byte)
            os.writeFromLSB(eobj1.getSecond(), 8);

            //iConditionLength(4bytes)
            os.writeFromLSB(7, 32);
            //iContentLength(4bytes)
            os.writeFromLSB(262, 32);
            //iCounts(1bytes)
            os.writeFromLSB(1, 8);
            //iTypeData(1bytes)
            if (intend_to.contains("cardonly") | intend_to.contains("mso")) {
                os.writeFromLSB(0x30, 8);

            } else if (intend_to.contains("lco")) {
                os.writeFromLSB(0x33, 8);

            } else if (intend_to.contains("group")) {
                os.writeFromLSB(0x32, 8);
            }
            //iTypeOperator(1bytes) = operator
            os.writeFromLSB(0x74, 8);
            //iCardNumber(4bytes)
            if (intend_to.contains("mso")) {
                os.writeFromLSB(0xffffffff, 32);
            } else {
                os.writeFromLSB(intend_id, 32);
            }
            //szReserved(4bytes)
            os.writeFromLSB(0xffffffff, 32);
            //szContent(256bytes)
            extra_id = 256 - message.length();
            os.write(message.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }
            //iCounts(4bytes)
            os.writeFromLSB(0, 32);
            //iPriotity(1bytes)
            os.writeFromLSB(0, 8);
            //iPosition(1byte) //0-top 1-bottom 2-top,bottom 3-left 4-right 5-left,right from 7 to force 
            os.writeFromLSB(position, 8);
            //iFont_Size(1byte) //255 max
            os.writeFromLSB(font_size, 8);
            //iFont_Type(1byte)  //reserved 00
            os.writeFromLSB(0, 8);
            //iFont_Color(4byte)
            for (String fc : t_rgb) {
                os.writeFromLSB(Integer.parseInt(fc), 8);
            }
            //iBackground_Color(4byte)
            for (String bc : b_rgb) {
                os.writeFromLSB(Integer.parseInt(bc), 8);
            }

            responce = sendCommand(os.toByteArray(), true);

        } catch (Exception e) {
            System.out.println("Exception at send conditional OSD:" + e.getMessage());
        }
        return responce;
    }

    //CONDITIONAL MAIL
    public ResponceObject sendConditionalMail(int lco_id, String operator_name, String start_time, String end_time, String intend_to, int intend_id, String message, String mail_title, String sender) {
        ResponceObject responce = null;
        try {

            BitOutputStream os = new BitOutputStream(1234 * 8);

            ECalender eobj;

            //wVer(2bytes)
            os.writeFromLSB(0x0061, 16);
            //wSign(2bytes)
            os.writeFromLSB(0x0000, 16);
            //wType(2bytes)
            os.writeFromLSB(0x0C, 8);
            os.writeFromLSB(0x01, 8);
            //nDataLen(2bytes)
            os.writeFromLSB(1234, 16);
            //nHeadExLen(2bytes)
            os.writeFromLSB(1220, 16);
            //pDataExt(4bytes)
            os.writeFromLSB(0x00, 32);
            //nLcoId(4bytes)
            os.writeFromLSB(lco_id, 32);
            //szOperatorName(80bytes)
            int extra_id = 80 - operator_name.length();
            os.write(operator_name.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }
            //conditionType(4bytes)
            os.writeFromLSB(0x06, 32);
            //StartTime(7 bytes)
            eobj = new ECalender(start_time);
            //wYear(2 bytes)
            os.writeFromLSB(eobj.getYear(), 16);
            //iMonth(1 byte)
            os.writeFromLSB(eobj.getMonth(), 8);
            //iDay(1 byte)
            os.writeFromLSB(eobj.getDay(), 8);
            //iHour(1 byte)
            os.writeFromLSB(eobj.getHour(), 8);
            //iMinute(1 byte)
            os.writeFromLSB(eobj.getMinute(), 8);
            //iSecond(1 byte)
            os.writeFromLSB(eobj.getSecond(), 8);

            //EndTime(7 bytes)
            eobj = new ECalender(end_time);
            //wYear(2 bytes)
            os.writeFromLSB(eobj.getYear(), 16);
            //iMonth(1 byte)
            os.writeFromLSB(eobj.getMonth(), 8);
            //iDay(1 byte)
            os.writeFromLSB(eobj.getDay(), 8);
            //iHour(1 byte)
            os.writeFromLSB(eobj.getHour(), 8);
            //iMinute(1 byte)
            os.writeFromLSB(eobj.getMinute(), 8);
            //iSecond(1 byte)
            os.writeFromLSB(eobj.getSecond(), 8);

            //iConditionLength(4bytes)
            os.writeFromLSB(7, 32);
            //iContentLength(4bytes)
            os.writeFromLSB(1065, 32);
            //iCounts(1bytes)
            os.writeFromLSB(1, 8);
            //iTypeData(1bytes)
            if (intend_to.contains("cardonly") | intend_to.contains("mso")) {
                os.writeFromLSB(0x30, 8);

            } else if (intend_to.contains("lco")) {
                os.writeFromLSB(0x33, 8);

            } else if (intend_to.contains("group")) {
                os.writeFromLSB(0x32, 8);
            }
            //iTypeOperator(1bytes) = operator
            os.writeFromLSB(0x74, 8);
            //iCardNumber(4bytes)
            if (intend_to.contains("mso")) {
                os.writeFromLSB(0xffffffff, 32);
            } else {
                os.writeFromLSB(intend_id, 32);
            }
            //szReserved(4bytes)
            os.writeFromLSB(0xffffffff, 32);
            //szTitle(32bytes)
            extra_id = 32 - mail_title.length();
            os.write(mail_title.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }
            //szContent(1024bytes)
            extra_id = 1024 - message.length();
            os.write(message.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }
            //szSign(32bytes)
            extra_id = 32 - sender.length();
            os.write(sender.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }
            //iPriotity(1bytes)
            os.writeFromLSB(0, 8);

            responce = sendCommand(os.toByteArray(), true);

        } catch (Exception e) {
            System.out.println("Exception at conditional mail send:" + e.getMessage());
        }
        return responce;
    }

    //CONDITIONAL FINGERPRINT
    public ResponceObject sendConditionalFingerprint(int lco_id, String operator_name, String start_time, String end_time, String intend_to, int intend_id, int position, int duration, int time_gap, int font_size, String text_color, String bg_color, int overt, int no_transparency, int show_type, int x_position, int y_position) {
        ResponceObject responce = null;
        try {

            BitOutputStream os = new BitOutputStream(163 * 8);

            ECalender eobj;

            String b_rgb[] = bg_color.split(",");
            String t_rgb[] = text_color.split(",");

            //wVer(2bytes)
            os.writeFromLSB(0x0061, 16);
            //wSign(2bytes)
            os.writeFromLSB(0x0000, 16);
            //wType(2bytes)
            os.writeFromLSB(0x0C, 8);
            os.writeFromLSB(0x01, 8);
            //nDataLen(2bytes)
            os.writeFromLSB(163, 16);
            //nHeadExLen(2bytes)
            os.writeFromLSB(149, 16);
            //pDataExt(4bytes)
            os.writeFromLSB(0x00, 32);
            //nLcoId(4bytes)
            os.writeFromLSB(lco_id, 32);
            //szOperatorName(80bytes)
            int extra_id = 80 - operator_name.length();
            os.write(operator_name.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }
            //conditionType(4bytes)
            os.writeFromLSB(0x0D, 32);
            //StartTime(7 bytes)
            eobj = new ECalender(start_time);
            //wYear(2 bytes)
            os.writeFromLSB(eobj.getYear(), 16);
            //iMonth(1 byte)
            os.writeFromLSB(eobj.getMonth(), 8);
            //iDay(1 byte)
            os.writeFromLSB(eobj.getDay(), 8);
            //iHour(1 byte)
            os.writeFromLSB(eobj.getHour(), 8);
            //iMinute(1 byte)
            os.writeFromLSB(eobj.getMinute(), 8);
            //iSecond(1 byte)
            os.writeFromLSB(eobj.getSecond(), 8);

            //EndTime(7 bytes)
            eobj = new ECalender(end_time);
            //wYear(2 bytes)
            os.writeFromLSB(eobj.getYear(), 16);
            //iMonth(1 byte)
            os.writeFromLSB(eobj.getMonth(), 8);
            //iDay(1 byte)
            os.writeFromLSB(eobj.getDay(), 8);
            //iHour(1 byte)
            os.writeFromLSB(eobj.getHour(), 8);
            //iMinute(1 byte)
            os.writeFromLSB(eobj.getMinute(), 8);
            //iSecond(1 byte)
            os.writeFromLSB(eobj.getSecond(), 8);

            //iConditionLength(4bytes)
            os.writeFromLSB(7, 32);
            //iContentLength(4bytes)
            os.writeFromLSB(1065, 32);
            //iCounts(1bytes)
            os.writeFromLSB(1, 8);
            //iTypeData(1bytes)
            if (intend_to.contains("cardonly") | intend_to.contains("mso")) {
                os.writeFromLSB(0x30, 8);

            } else if (intend_to.contains("lco")) {
                os.writeFromLSB(0x33, 8);

            } else if (intend_to.contains("group")) {
                os.writeFromLSB(0x32, 8);
            }
            //iTypeOperator(1bytes) = operator
            os.writeFromLSB(0x74, 8);
            //iCardNumber(4bytes)
            if (intend_to.contains("mso")) {
                os.writeFromLSB(0xffffffff, 32);
            } else {
                os.writeFromLSB(intend_id, 32);
            }
            //szReserved(4bytes)
            os.writeFromLSB(0xffffffff, 32);
            //cPostionFlag(1bytes) 0xff-fixed position , 0x04 random position , 0x05 force fixed , 0x06 force random
            os.writeFromLSB(position, 8);
            //iShowTime(2bytes)
            os.writeFromLSB(duration, 16);
            //iStopTime(2bytes)
            os.writeFromLSB(time_gap, 16);
            //iFont_Size(1bytes)
            os.writeFromLSB(font_size, 8);
            //iFont_Type(1byte)
            os.writeFromLSB(0, 8);
            //cColorType(1byte)
            os.writeFromLSB(3, 8);
            //iFont_Color(4byte)
            for (String fc : t_rgb) {
                os.writeFromLSB(Integer.parseInt(fc), 8);
            }
            //iBackground_Color(4byte)
            for (String bc : b_rgb) {
                os.writeFromLSB(Integer.parseInt(bc), 8);
            }
            //uOvertFlag(1byte)
            os.writeFromLSB(overt, 8);
            //uShowBKFlag(1byte)
            os.writeFromLSB(no_transparency, 8);
            //uShowSTBnumberFlag(1byte)
            os.writeFromLSB(show_type, 8);
            //sXposition(2byte)
            os.writeFromLSB(x_position, 16);
            //sYposition(2byte)
            os.writeFromLSB(y_position, 16);

            responce = sendCommand(os.toByteArray(), true);

        } catch (Exception e) {
            System.out.println("Exception at conditional fingerprint send:" + e.getMessage());
        }
        return responce;
    }

    //CONDITIONAL FINGERPRINT ECM
    public ResponceObject sendConditionalFingerprintECM(int lco_id, String operator_name, String start_time, String end_time, String intend_to, int intend_id, int force, int service_id) {
        ResponceObject responce = null;
        try {

            BitOutputStream os = new BitOutputStream(146 * 8);

            ECalender eobj;

            //wVer(2bytes)
            os.writeFromLSB(0x0061, 16);
            //wSign(2bytes)
            os.writeFromLSB(0x0000, 16);
            //wType(2bytes)
            os.writeFromLSB(0x0C, 8);
            os.writeFromLSB(0x01, 8);
            //nDataLen(2bytes)
            os.writeFromLSB(146, 16);
            //nHeadExLen(2bytes)
            os.writeFromLSB(132, 16);
            //pDataExt(4bytes)
            os.writeFromLSB(0x00, 32);
            //nLcoId(4bytes)
            os.writeFromLSB(lco_id, 32);
            //szOperatorName(80bytes)
            int extra_id = 80 - operator_name.length();
            os.write(operator_name.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }
            //conditionType(4bytes)
            os.writeFromLSB(0x0E, 32);
            //StartTime(7 bytes)
            eobj = new ECalender(start_time);
            //wYear(2 bytes)
            os.writeFromLSB(eobj.getYear(), 16);
            //iMonth(1 byte)
            os.writeFromLSB(eobj.getMonth(), 8);
            //iDay(1 byte)
            os.writeFromLSB(eobj.getDay(), 8);
            //iHour(1 byte)
            os.writeFromLSB(eobj.getHour(), 8);
            //iMinute(1 byte)
            os.writeFromLSB(eobj.getMinute(), 8);
            //iSecond(1 byte)
            os.writeFromLSB(eobj.getSecond(), 8);

            //EndTime(7 bytes)
            eobj = new ECalender(end_time);
            //wYear(2 bytes)
            os.writeFromLSB(eobj.getYear(), 16);
            //iMonth(1 byte)
            os.writeFromLSB(eobj.getMonth(), 8);
            //iDay(1 byte)
            os.writeFromLSB(eobj.getDay(), 8);
            //iHour(1 byte)
            os.writeFromLSB(eobj.getHour(), 8);
            //iMinute(1 byte)
            os.writeFromLSB(eobj.getMinute(), 8);
            //iSecond(1 byte)
            os.writeFromLSB(eobj.getSecond(), 8);

            //iConditionLength(4bytes)
            os.writeFromLSB(7, 32);
            //iContentLength(4bytes)
            os.writeFromLSB(6, 32);
            //iCounts(1bytes)
            os.writeFromLSB(1, 8);
            //iTypeData(1bytes)
            if (intend_to.contains("cardonly") | intend_to.contains("mso")) {
                os.writeFromLSB(0x30, 8);

            } else if (intend_to.contains("lco")) {
                os.writeFromLSB(0x33, 8);

            } else if (intend_to.contains("group")) {
                os.writeFromLSB(0x32, 8);
            }
            //iTypeOperator(1bytes) = operator
            os.writeFromLSB(0x74, 8);
            //iCardNumber(4bytes)
            if (intend_to.contains("mso")) {
                os.writeFromLSB(0xffffffff, 32);
            } else {
                os.writeFromLSB(intend_id, 32);
            }
            //szReserved(4bytes)
            os.writeFromLSB(0xffffffff, 32);
            //szReserved(2bytes)
            os.writeFromLSB(0x00, 16);
            //isForce(1 bit)
            os.writeFromLSB(force, 1);
            //iPrgCount(15 bit)
            os.writeFromLSB(1, 15);
            //iProgramID(2bytes)
            os.writeFromLSB(service_id, 16);

            responce = sendCommand(os.toByteArray(), true);

        } catch (Exception e) {
            System.out.println("Exception at conditional fingerprint send:" + e.getMessage());
        }
        return responce;
    }

    //CONDITIONAL FORCE OSD
    public ResponceObject sendConditionalForceOSD(int lco_id, String operator_name, String start_time, String end_time, String intend_to, int intend_id, String message, String bg_color, String text_color, int font_size, int service_id) {
        ResponceObject responce = null;
        try {

            BitOutputStream os = new BitOutputStream(810 * 8);

            ECalender eobj;

            String b_rgb[] = bg_color.split(",");
            String t_rgb[] = text_color.split(",");

            //wVer(2bytes)
            os.writeFromLSB(0x0061, 16);
            //wSign(2bytes)
            os.writeFromLSB(0x0000, 16);
            //wType(2bytes)
            os.writeFromLSB(0x0C, 8);
            os.writeFromLSB(0x01, 8);
            //nDataLen(2bytes)
            os.writeFromLSB(810, 16);
            //nHeadExLen(2bytes)
            os.writeFromLSB(796, 16);
            //pDataExt(4bytes)
            os.writeFromLSB(0x00, 32);
            //nLcoId(4bytes)
            os.writeFromLSB(lco_id, 32);
            //szOperatorName(80bytes)
            int extra_id = 80 - operator_name.length();
            os.write(operator_name.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }
            //conditionType(4bytes)
            os.writeFromLSB(0x0F, 32);
            //StartTime(7 bytes)
            eobj = new ECalender(start_time);
            //wYear(2 bytes)
            os.writeFromLSB(eobj.getYear(), 16);
            //iMonth(1 byte)
            os.writeFromLSB(eobj.getMonth(), 8);
            //iDay(1 byte)
            os.writeFromLSB(eobj.getDay(), 8);
            //iHour(1 byte)
            os.writeFromLSB(eobj.getHour(), 8);
            //iMinute(1 byte)
            os.writeFromLSB(eobj.getMinute(), 8);
            //iSecond(1 byte)
            os.writeFromLSB(eobj.getSecond(), 8);

            //EndTime(7 bytes)
            eobj = new ECalender(end_time);
            //wYear(2 bytes)
            os.writeFromLSB(eobj.getYear(), 16);
            //iMonth(1 byte)
            os.writeFromLSB(eobj.getMonth(), 8);
            //iDay(1 byte)
            os.writeFromLSB(eobj.getDay(), 8);
            //iHour(1 byte)
            os.writeFromLSB(eobj.getHour(), 8);
            //iMinute(1 byte)
            os.writeFromLSB(eobj.getMinute(), 8);
            //iSecond(1 byte)
            os.writeFromLSB(eobj.getSecond(), 8);

            //iConditionLength(4bytes)
            os.writeFromLSB(7, 32);
            //iContentLength(4bytes)
            os.writeFromLSB(647, 32);
            //iCounts(1bytes)
            os.writeFromLSB(1, 8);
            //iTypeData(1bytes)
            if (intend_to.contains("cardonly") | intend_to.contains("mso")) {
                os.writeFromLSB(0x30, 8);

            } else if (intend_to.contains("lco")) {
                os.writeFromLSB(0x33, 8);

            } else if (intend_to.contains("group")) {
                os.writeFromLSB(0x32, 8);
            }
            //iTypeOperator(1bytes) = operator
            os.writeFromLSB(0x74, 8);
            //iCardNumber(4bytes)
            if (intend_to.contains("mso")) {
                os.writeFromLSB(0xffffffff, 32);
            } else {
                os.writeFromLSB(intend_id, 32);
            }
            //szReserved(4bytes)
            os.writeFromLSB(0xffffffff, 32);
            //szContent(256bytes)
            extra_id = 640 - message.length();
            os.write(message.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }
            //iRatio(1bytes) approx 80,100
            os.writeFromLSB(80, 8);
            //iShowTime(2bytes)
            os.writeFromLSB(2, 16);
            //iStopTime(2bytes)
            os.writeFromLSB(0, 16);
            //iFont_Size(1byte) //255 max
            os.writeFromLSB(font_size, 8);
            //iFont_Type(1byte)  //reserved 00
            os.writeFromLSB(0, 8);
            //iColorType(1bytes)
            os.writeFromLSB(3, 8);
            //iFont_Color(4byte) 
            for (String fc : t_rgb) {
                os.writeFromLSB(Integer.parseInt(fc), 8);
            }
            //iBackground_Color(4byte)
            for (String bc : b_rgb) {
                os.writeFromLSB(Integer.parseInt(bc), 8);
            }
            //iClarity(1bytes) 0-100
            os.writeFromLSB(64, 8);
            //iPrgCount(4bytes)
            os.writeFromLSB(1, 8);
            //iProgramID(4bytes)
            os.writeFromLSB(service_id, 32);
            responce = sendCommand(os.toByteArray(), true);

        } catch (Exception e) {
            System.out.println("Exception at send conditional OSD:" + e.getMessage());
        }
        return responce;
    }

    //BLACK LIST
    public ResponceObject sendBlacklist(int card, String remarks, String operator_name) {
        ResponceObject responce = null;
        try {

            BitOutputStream os = new BitOutputStream(182 * 8);

            //wVer(2bytes)
            os.writeFromLSB(0x0061, 16);
            //wSign(2bytes)
            os.writeFromLSB(0x0000, 16);
            //wType(2bytes)
            os.writeFromLSB(0xF0, 8);
            os.writeFromLSB(0x04, 8);
            //nDataLen(2bytes)
            os.writeFromLSB(182, 16);
            //nHeadExLen(2bytes)
            os.writeFromLSB(168, 16);
            //pDataExt(4bytes)
            os.writeFromLSB(0x00, 32);
            //nCardNumber(8bytes)
            os.write(card);
//            os.write(0x00000000);
            //szRemark(80bytes)
            int extra_id = 80 - remarks.length();
            os.write(remarks.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }
            //szOperatorName(80bytes)
            extra_id = 80 - operator_name.length();
            os.write(operator_name.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }

            responce = sendCommand(os.toByteArray(), false);

        } catch (Exception e) {
            System.out.println("Exception at sendBlocklist e:" + e.getMessage());
        }
        return responce;
    }

    //PAIR/UNPAIR
    public ResponceObject pairUnpair(int card, int status, String stb, String operator_name) {
        ResponceObject responce = null;
        try {

            BitOutputStream os = new BitOutputStream(107 * 8);

//            String stb_id = longToByteArray2(stb);
//
//            int subint = 0;
//
//            byte[] buffer = new byte[stb_id.length() / 2];
//            for (int i = 0; i < stb_id.length() / 2; i++) {
//                int temp = i + subint;
//                String substr = stb_id.substring(temp, temp + 2);
//                subint = Integer.parseInt(substr, 16);
//                buffer[i] = (byte) subint;
//                subint = i + 1;
//            }
            //wVer(2bytes)
            os.writeFromLSB(0x0061, 16);
            //wSign(2bytes)
            os.writeFromLSB(0x0000, 16);
            //wType(2bytes)
            os.writeFromLSB(0x09, 8);
            os.writeFromLSB(0x03, 8);
            //nDataLen(2bytes)
            os.writeFromLSB(107, 16);
            //nHeadExLen(2bytes)
            os.writeFromLSB(93, 16);
            //pDataExt(4bytes)
            os.writeFromLSB(0x00, 32);
            //nCardNumber(8bytes)
            os.write(card);
            //iMatch(1bytes)
            os.writeFromLSB(status, 8);
            //iStbNo(8bytes)
//            for (int i = 0; i < 16; i++) {  
//                os.writeFromLSB(stb.charAt(i), 4);
//            }

            int order = 0;
            for (int i = 0; i < 8; i++) {
                String data = stb.charAt(order) + "" + stb.charAt(order + 1);
                int decimal = hex_to_decimal(data);
                os.writeFromLSB(decimal, 8);
                order = order + 2;
            }
//            for (int i = 0; i < 8; i++) {
//                os.writeFromLSB(buffer[i], 8);
//            }
            //szOperatorName(80bytes)
            int extra_id = 80 - operator_name.length();
            os.write(operator_name.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }

            responce = sendCommand(os.toByteArray(), false);

        } catch (Exception e) {
            System.out.println("Exception at pairunpair:" + e.getMessage());
        }
        return responce;
    }

    public int hex_to_decimal(String s) {
        // Define a string containing hexadecimal digits
        String digits = "0123456789ABCDEF";
        s = s.toUpperCase(); // Convert the input string to uppercase
        int val = 0; // Initialize the decimal value to 0

        // Iterate through each character in the input string
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i); // Get the current character
            int d = digits.indexOf(c); // Find the index of the character in the digits string
            val = 16 * val + d; // Update the decimal value using hexadecimal conversion
        }

        return val; // Return the decimal value
    }

    public ResponceObject oldpairUnpair(int card, int status, long stb, String operator_name) {
        ResponceObject responce = null;
        try {

            BitOutputStream os = new BitOutputStream(121 * 8);

            //wVer(2bytes)
            os.writeFromLSB(0x0061, 16);
            //wSign(2bytes)
            os.writeFromLSB(0x0000, 16);
            //wType(2bytes)
            os.writeFromLSB(0x09, 8);
            os.writeFromLSB(0x03, 8);
            //nDataLen(2bytes)
            os.writeFromLSB(121, 16);
            //nHeadExLen(2bytes)
            os.writeFromLSB(107, 16);
            //pDataExt(4bytes)
            os.writeFromLSB(0x00, 32);
            //nCardNumber(8bytes)
            os.write(card);
            //iMatch(1bytes)
            os.writeFromLSB(status, 8);
            //iStbNo(8bytes)
            os.writeFromLSB(stb, 64);
            //szOperatorName(80bytes)
            int extra_id = 80 - operator_name.length();
            os.write(operator_name.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }

            responce = sendCommand(os.toByteArray(), false);

        } catch (Exception e) {
            System.out.println("Exception at pairunpair:" + e.getMessage());
        }
        return responce;
    }

    public String longToByteArray2(long l) {
        String stb_id = "";

        stb_id = Long.toHexString((l) % 16);
        long sub = (l) / 16;
        stb_id += Long.toHexString((sub) % 16);
        sub = (sub) / 16;
        stb_id += Long.toHexString((sub) % 16);
        sub = (sub) / 16;
        stb_id += Long.toHexString((sub) % 16);
        sub = (sub) / 16;
        stb_id += Long.toHexString((sub) % 16);
        sub = (sub) / 16;
        stb_id += Long.toHexString((sub) % 16);
        sub = (sub) / 16;
        stb_id += Long.toHexString((sub) % 16);
        sub = (sub) / 16;
        stb_id += Long.toHexString((sub) % 16);
        sub = (sub) / 16;
        stb_id += Long.toHexString((sub) % 16);
        sub = (sub) / 16;
        stb_id += Long.toHexString((sub) % 16);
        sub = (sub) / 16;
        stb_id += Long.toHexString((sub) % 16);
        sub = (sub) / 16;
        stb_id += Long.toHexString((sub) % 16);
        sub = (sub) / 16;
        stb_id += Long.toHexString((sub) % 16);
        sub = (sub) / 16;
        stb_id += Long.toHexString((sub) % 16);
        sub = (sub) / 16;
        stb_id += Long.toHexString((sub) % 16);
        sub = (sub) / 16;
        stb_id += Long.toHexString((sub) % 16);

        StringBuffer sbr = new StringBuffer(stb_id);
        // To reverse the string
        sbr.reverse();
        stb_id = sbr.toString();

        return stb_id;
    }

    //CUSTOMER INFORMATION
    public ResponceObject sendCustomerInformation(int customer_id, String customer_name, String mobile_no, int street_id, int area_id, int lco_id, String address, String mail_address, String operator_name) {
        ResponceObject responce = null;
        try {

            BitOutputStream os = new BitOutputStream(449 * 8);

            //wVer(2bytes)
            os.writeFromLSB(0x0061, 16);
            //wSign(2bytes)
            os.writeFromLSB(0x0000, 16);
            //wType(2bytes)
            os.writeFromLSB(0xE0, 8);
            os.writeFromLSB(0x02, 8);
            //nDataLen(2bytes)
            os.writeFromLSB(449, 16);
            //nHeadExLen(2bytes)
            os.writeFromLSB(435, 16);
            //pDataExt(4bytes)
            os.writeFromLSB(0x00, 32);
            //nCustomID(8bytes)
            os.writeFromLSB(customer_id, 64);
            //tCustName(100bytes)
            int extra_id = 100 - customer_name.length();
            os.write(customer_name.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }
            //tMobilePhone(40bytes)
            extra_id = 40 - mobile_no.length();
            os.write(mobile_no.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }
            //cAddressCode(7bytes)
            os.writeFromLSB(street_id, 8);
            os.writeFromLSB(area_id, 16);
            os.writeFromLSB(lco_id, 16);
            os.writeFromLSB(0x01, 16);
            //tAddrContent(120bytes)
            extra_id = 120 - address.length();
            os.write(address.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }
            //tMailAddress(80bytes)
            extra_id = 80 - mail_address.length();
            os.write(mail_address.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }
            //szOperatorName(80bytes)
            extra_id = 80 - operator_name.length();
            os.write(operator_name.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }

            responce = sendCommand(os.toByteArray(), false);

        } catch (Exception e) {
            System.out.println("Exception at customer information:" + e.getMessage());
        }
        return responce;
    }

    public ResponceObject sendUpdateCardInformation(int card, int group_id, int street_id, int area_id, int lco_id, int status, int pairing_status, String stbid, int customer_id, String operator_name) {
        ResponceObject responce = null;
        try {

            BitOutputStream os = new BitOutputStream(137 * 8);

//            String stb_id = longToByteArray2(stbid);
            String stb_id = stbid;

            int subint = 0;

            byte[] buffer = new byte[stb_id.length() / 2];
            for (int i = 0; i < stb_id.length() / 2; i++) {
                int temp = i + subint;
                String substr = stb_id.substring(temp, temp + 2);
                subint = Integer.parseInt(substr, 16);
                buffer[i] = (byte) subint;
                subint = i + 1;
            }

            //wVer(2bytes)
            os.writeFromLSB(0x0061, 16);
            //wSign(2bytes)
            os.writeFromLSB(0x0000, 16);
            //wType(2bytes)
            os.writeFromLSB(0x02, 8);
            os.writeFromLSB(0x03, 8);
            //nDataLen(2bytes)
            os.writeFromLSB(137, 16);
            //nHeadExLen(2bytes)
            os.writeFromLSB(123, 16);
            //pDataExt(4bytes)
            os.writeFromLSB(0x00, 32);
            //uCardNum(4bytes)
            os.write(card);
            //uGroupID(4bytes)
            os.writeFromLSB(group_id, 32);
            //uMotherCardNum(4bytes)
            os.write(0x00000000);
            //CardStatus(1byte) 0-cancelled , 1-normal , 2-suspension , 3-unactivated
            os.writeFromLSB(status, 8);
            //MainCard_Flag(1byte)
            os.writeFromLSB(1, 8);
            //szAddressRegion(7bytes)
            os.writeFromLSB(street_id, 8);
            os.writeFromLSB(area_id, 16);
            os.writeFromLSB(lco_id, 16);
            os.writeFromLSB(0x01, 16);
            //MatchFlag(1 byte) 1-pairing 0-unpairing
            os.writeFromLSB(pairing_status, 8);
            //iPriority(1 byte)
            os.writeFromLSB(0, 8);
            //LCOID(4ytes)
            os.writeFromLSB(lco_id, 32);
            //iStbNo(8bytes)
            for (int i = 0; i < 8; i++) {
                os.writeFromLSB(buffer[i], 8);
            }
            //nCustomerId(8bytes)
            os.writeFromLSB(customer_id, 64);
            //szOperatorName(80bytes)
            int extra_id = 80 - operator_name.length();
            os.write(operator_name.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }

            responce = sendCommand(os.toByteArray(), false);

        } catch (Exception e) {
            System.out.println("Exception e:" + e.getMessage());
        }
        return responce;
    }

    public ResponceObject sendAuthorization(int card, String operator_name, List<PackageInformation> content, String expiry_date, int flag) {
        ResponceObject responce = null;
        try {
            Calendar cal1 = Calendar.getInstance();
            cal1.add(Calendar.HOUR, -2);
            cal1.add(Calendar.MINUTE, -30);
            Date result1 = cal1.getTime();
            System.out.println("date start:" + result1);
            DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String start_time = df1.format(result1);

            ECalender eobj;

            BitOutputStream os = new BitOutputStream((102 + (17 * content.size())) * 8);

            //wVer(2bytes)
            os.writeFromLSB(0x0061, 16);
            //wSign(2bytes)
            os.writeFromLSB(0x0000, 16);
            //wType(2bytes)
            os.writeFromLSB(0x02, 8);
            os.writeFromLSB(0x02, 8);
            //nDataLen(2bytes)
            os.writeFromLSB(102 + (17 * content.size()), 16);
            //nHeadExLen(2bytes)
            os.writeFromLSB(88 + (17 * content.size()), 16);
            //pDataExt(4bytes)
            os.writeFromLSB(0x00, 32);
            //uCardNum(4 bytes)
            os.write(card);
            //szOperatorName(80 bytes)
            int extra_id = 80 - operator_name.length();
            os.write(operator_name.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }
            //iAuthCounts(4 bytes)
            os.writeFromLSB(content.size(), 32);
            //loop(17 bytes)
            for (PackageInformation object : content) {
                //iProduct_ID(2 bytes)
                System.out.println("CPID: " + object.getCasproductid());
                os.writeFromLSB(object.getCasproductid(), 16);
                //StartTime(7 bytes)
                eobj = new ECalender(start_time);//current date
                //wYear(2 bytes)
                os.writeFromLSB(eobj.getYear(), 16);
                //iMonth(1 byte)
                os.writeFromLSB(eobj.getMonth(), 8);
                //iDay(1 byte)
                os.writeFromLSB(eobj.getDay(), 8);
                //iHour(1 byte)
                os.writeFromLSB(eobj.getHour(), 8);
                //iMinute(1 byte)
                os.writeFromLSB(eobj.getMinute(), 8);
                //iSecond(1 byte)
                os.writeFromLSB(eobj.getSecond(), 8);

                //EndTime(7 bytes)
                eobj = new ECalender(expiry_date);
                //wYear(2 bytes)
                os.writeFromLSB(eobj.getYear(), 16);
                //iMonth(1 byte)
                os.writeFromLSB(eobj.getMonth(), 8);
                //iDay(1 byte)
                os.writeFromLSB(eobj.getDay(), 8);
                //iHour(1 byte)
                os.writeFromLSB(eobj.getHour(), 8);
                //iMinute(1 byte)
                os.writeFromLSB(eobj.getMinute(), 8);
                //iSecond(1 byte)
                os.writeFromLSB(eobj.getSecond(), 8);

                //flag(1 byte)
                os.writeFromLSB(flag, 8);
            }

            responce = sendCommand(os.toByteArray(), false);

        } catch (Exception e) {
            System.out.println("Exception at send authorization:" + e.getMessage());
        }
        return responce;
    }

    public ResponceObject sendAuthorizationCancel(int card, String operator_name, List<PackageInformation> content, String expiry_date) {
        ResponceObject responce = null;
        try {
            Calendar cal1 = Calendar.getInstance();
            cal1.add(Calendar.HOUR, -2);
            cal1.add(Calendar.MINUTE, -30);
            Date result1 = cal1.getTime();
            System.out.println("date start:" + result1);
            DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String start_time = df1.format(result1);

            ECalender eobj;

            BitOutputStream os = new BitOutputStream((102 + (17 * content.size())) * 8);

            //wVer(2bytes)
            os.writeFromLSB(0x0061, 16);
            //wSign(2bytes)
            os.writeFromLSB(0x0000, 16);
            //wType(2bytes)
            os.writeFromLSB(0x02, 8);
            os.writeFromLSB(0x02, 8);
            //nDataLen(2bytes)
            os.writeFromLSB(102 + (17 * content.size()), 16);
            //nHeadExLen(2bytes)
            os.writeFromLSB(88 + (17 * content.size()), 16);
            //pDataExt(4bytes)
            os.writeFromLSB(0x00, 32);
            //uCardNum(4 bytes)
            os.write(card);
            //szOperatorName(80 bytes)
            int extra_id = 80 - operator_name.length();
            os.write(operator_name.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }
            //iAuthCounts(4 bytes)
            os.writeFromLSB(content.size(), 32);
            //loop(17 bytes)
            for (PackageInformation object : content) {
                if (object.getCasproductid() == 1) {
                    //iProduct_ID(2 bytes)
                    os.writeFromLSB(object.getCasproductid(), 16);
                    //StartTime(7 bytes)
                    eobj = new ECalender(start_time);//current date
                    //wYear(2 bytes)
                    os.writeFromLSB(eobj.getYear(), 16);
                    //iMonth(1 byte)
                    os.writeFromLSB(eobj.getMonth(), 8);
                    //iDay(1 byte)
                    os.writeFromLSB(eobj.getDay(), 8);
                    //iHour(1 byte)
                    os.writeFromLSB(eobj.getHour(), 8);
                    //iMinute(1 byte)
                    os.writeFromLSB(eobj.getMinute(), 8);
                    //iSecond(1 byte)
                    os.writeFromLSB(eobj.getSecond(), 8);

                    //EndTime(7 bytes)
                    eobj = new ECalender(expiry_date);
                    //wYear(2 bytes)
                    os.writeFromLSB(eobj.getYear(), 16);
                    //iMonth(1 byte)
                    os.writeFromLSB(eobj.getMonth(), 8);
                    //iDay(1 byte)
                    os.writeFromLSB(eobj.getDay(), 8);
                    //iHour(1 byte)
                    os.writeFromLSB(eobj.getHour(), 8);
                    //iMinute(1 byte)
                    os.writeFromLSB(eobj.getMinute(), 8);
                    //iSecond(1 byte)
                    os.writeFromLSB(eobj.getSecond(), 8);

                    //flag(1 byte)
                    os.writeFromLSB(0, 8);
                }
            }

            responce = sendCommand(os.toByteArray(), false);

        } catch (Exception e) {
            System.out.println("Exception at send authorization:" + e.getMessage());
        }
        return responce;
    }

    public ResponceObject sendAuthorizationRemove(int card, String operator_name, List<PackageInformation> content, String expiry_date) {
        ResponceObject responce = null;
        try {
            Calendar cal1 = Calendar.getInstance();
            cal1.add(Calendar.HOUR, -2);
            cal1.add(Calendar.MINUTE, -30);
            Date result1 = cal1.getTime();
            System.out.println("date start:" + result1);
            DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String start_time = df1.format(result1);

            ECalender eobj;

            BitOutputStream os = new BitOutputStream((102 + (17 * content.size())) * 8);

            //wVer(2bytes)
            os.writeFromLSB(0x0061, 16);
            //wSign(2bytes)
            os.writeFromLSB(0x0000, 16);
            //wType(2bytes)
            os.writeFromLSB(0x02, 8);
            os.writeFromLSB(0x02, 8);
            //nDataLen(2bytes)
            os.writeFromLSB(102 + (17 * content.size()), 16);
            //nHeadExLen(2bytes)
            os.writeFromLSB(88 + (17 * content.size()), 16);
            //pDataExt(4bytes)
            os.writeFromLSB(0x00, 32);
            //uCardNum(4 bytes)
            os.write(card);
            //szOperatorName(80 bytes)
            int extra_id = 80 - operator_name.length();
            os.write(operator_name.getBytes());
            for (int i = 0; i < extra_id; i++) {
                os.writeFromLSB(0x00, 8);
            }
            //iAuthCounts(4 bytes)
            os.writeFromLSB(content.size(), 32);
            //loop(17 bytes)
            for (PackageInformation object : content) {

                //iProduct_ID(2 bytes)
                os.writeFromLSB(object.getCasproductid(), 16);
                //StartTime(7 bytes)
                eobj = new ECalender(start_time);//current date
                //wYear(2 bytes)
                os.writeFromLSB(eobj.getYear(), 16);
                //iMonth(1 byte)
                os.writeFromLSB(eobj.getMonth(), 8);
                //iDay(1 byte)
                os.writeFromLSB(eobj.getDay(), 8);
                //iHour(1 byte)
                os.writeFromLSB(eobj.getHour(), 8);
                //iMinute(1 byte)
                os.writeFromLSB(eobj.getMinute(), 8);
                //iSecond(1 byte)
                os.writeFromLSB(eobj.getSecond(), 8);

                //EndTime(7 bytes)
                eobj = new ECalender(expiry_date);
                //wYear(2 bytes)
                os.writeFromLSB(eobj.getYear(), 16);
                //iMonth(1 byte)
                os.writeFromLSB(eobj.getMonth(), 8);
                //iDay(1 byte)
                os.writeFromLSB(eobj.getDay(), 8);
                //iHour(1 byte)
                os.writeFromLSB(eobj.getHour(), 8);
                //iMinute(1 byte)
                os.writeFromLSB(eobj.getMinute(), 8);
                //iSecond(1 byte)
                os.writeFromLSB(eobj.getSecond(), 8);

                //flag(1 byte)
                os.writeFromLSB(0, 8);

            }

            responce = sendCommand(os.toByteArray(), false);

        } catch (Exception e) {
            System.out.println("Exception at send authorization:" + e.getMessage());
        }
        return responce;
    }

    public ResponceObject sendCommand(byte[] command, boolean message_flag) throws IOException {
        ResponceObject obj = null;

        try {

           
        	 Master m = c.getmaster(7);//  set Enscurity type =3
//         String ip ="192.168.70.201";    
            String ip = m.getServerIp();
            int port = Integer.parseInt(m.getServerPort());
//            String ip = "192.168.3.101";
//        int port = 4500;
//        String ip = "182.150.56.235";
//        int port = 8002;
//            int port = 4502;

            byte[] input;
            List<String> arr1 = new ArrayList<String>();
            for (byte f : command) {
                String by = String.format("%02X", f);
                arr1.add(by);
//            System.out.println(by);
            }
            Socket client_socket = new Socket(ip, port);
            OutputStream os = client_socket.getOutputStream();
            InputStream in = client_socket.getInputStream();
            input = command;

            os.write(input);

            System.out.println("Message Sended");

            byte[] buffer = new byte[22];
            // or 4096, or more
            in.read(buffer);

            List<String> arr = new ArrayList<String>();
            for (byte f : buffer) {
                String by = String.format("%02X", f);
                arr.add(by);
//            System.out.println(by);
            }

            obj = getResponceContent(arr, message_flag);
        } catch (Exception e) {
            System.out.println("Exception at@@@@@: " + e);
        }

        return obj;

    }

    public ResponceObject getResponceContent(List<String> res_array, boolean mess_flag) {
        ResponceObject obj = new ResponceObject();
        try {
            List<String> responce_arr = res_array.subList(2, 4);

            String responce = "";
            for (String s : responce_arr) {
                responce += s;
            }

            if (mess_flag) {
                List<String> mess_id = res_array.subList(14, 22);

                String id = "";
                for (String i : mess_id) {
                    id += i;
                }
                System.out.println("message id string:" + id);

                int subint = 0;

                byte[] buffer = new byte[id.length() / 2];
                for (int i = 0; i < id.length() / 2; i++) {
                    int temp = i + subint;
                    String substr = id.substring(temp, temp + 2);
                    subint = Integer.parseInt(substr, 16);
                    buffer[i] = (byte) subint;
                    subint = i + 1;
                }

                long message_id = byteToLong(buffer, 0, 8);

                obj.setMessage_id(id);
                System.out.println("message id:" + message_id);
            }
            System.out.println("res" + responce);
            obj.setResponce(getResponce(responce));

        } catch (Exception e) {
            System.out.println("Exception e:" + e.getMessage());
        }
        return obj;
    }

    public int byteToLong(byte[] b, int start, int length) {

        if (length == 8) {
            return b[start] << 56 | (b[start + 1] & 0xff) << 48 | (b[start + 2] & 0xff) << 40
                    | (b[start + 3] & 0xff) << 32 | (b[start + 4] & 0xff) << 24 | (b[start + 5] & 0xff) << 16
                    | (b[start + 6] & 0xff) << 8 | (b[start + 7] & 0xff);
        } else {
            return b[start] << 48 | (b[start + 1] & 0xff) << 40 | (b[start + 2] & 0xff) << 32
                    | (b[start + 3] & 0xff) << 24 | (b[start + 4] & 0xff) << 16 | (b[start + 5] & 0xff) << 8
                    | (b[start + 7] & 0xff);
        }
    }

    public String getResponce(String responcecode) {
        String responce = "";
        try {

            switch (responcecode) {

                case "0000":
                    return "Success";
                case "1002":
                    return "SMS version and CAS version conflict";
                case "1003":
                    return "Unsupported command Type";
                case "1005":
                    return "CAS failed to connect data base";
                case "1006":
                    return "0xFFFFFFF is for reserved card ID";
                case "1007":
                    return "0 is for reserve card ID and currently unused";
                case "1008":
                    return "Operator’s name is overlong";
                case "100F":
                    return "Unidentified Error";
                case "1011":
                    return "Trial version supports maximum 100 cards";
                case "1101":
                    return "Mother card ID error, mother card ID and child card ID cannot be the same";
                case "1102":
                    return "Priority level error";
                case "1103":
                    return "card status error";
                case "1104":
                    return "Flag of STB&IC Pairing is wrong";
                case "1105":
                    return "Flag of mother card is wrong";
                case "1106":
                    return "invalid card ID";
                case "1107":
                    return "LCOID error: LCO ID from SMS is different with that stored in database";
                case "1108":
                    return "The STB has been paired with other card";
                case "1201":
                    return "The amount of authorization exceeds the maximum";
                case "1202":
                    return "The starting time of authorization can not be equal/greater than ending time or the current time can not be equal/greater than ending time";
                case "1203":
                    return "Nonexistent card ID";
                case "1204":
                    return "The amount of same “product ID”exceeds 10";
                case "1205":
                    return "Product time error, it is a future time";
                case "1301":
                    return "Starting card ID cannot be greater than ending card ID";
                case "1302":
                    return "OSD content is too long";
                case "1304":
                    return "The starting time of the OSD cannot be equal or greater than ending time";
                case "1305":
                    return "position error";
                case "1306":
                    return "Card ID and address code cannot be empty simultaneously";
                case "2101":
                    return "wrong time format or invalid time";
                case "1401":
                    return "OSD does not exist";
                case "1601":
                    return "overlong mail title";
                case "1602":
                    return "overlong mail content";
                case "1603":
                    return "invalid time";
                case "1604":
                    return "overlong mail sign";
                case "1605":
                    return "The length of mail address cannot exceed the maximum length";
                case "1701":
                    return "deleted mail, nonexistent";
                case "1801":
                    return "Recharge amount cannot be less than 0";
                case "1802":
                    return "The amount in E-wallet is too large after recharge";
                case "1901":
                    return "Product ID cannot be 0";
                case "1902":
                    return "Invalid product ID";
                case "1903":
                    return "Flag of product broadcasting limit error, it supports 2 statuses: 1 & 0";
                case "1904":
                    return "Flag of product match error, it supports 2 statuses:1 & 0. It is reserved and not put in use currently";
                case "1905":
                    return "The number of programs contained in the product exceeds 200. It supports maximum 200 programs currently";
                case "1906":
                    return "Crossed program package error - the product contains excessive crossed programs. One program cannot simultaneously exist in more than 50 products";
                case "1907":
                    return "The program does not exist";
                case "1908":
                    return "Product name is overlong, it currently supports maximum 39 wide characters";
                case "1909":
                    return "“Data Broadcast” or “unencrypted program product” cannot contain any program";
                case "1910":
                    return "“Data Broadcast” or “unencrypted program product” cannot contain any program";
                case "1911":
                    return "Product ID must be in sequence. For example: After using IDs“1”, “2”, and “3”, you add the next product with its ID being “5”, it is not allowed to skip ID “4”";
                case "1A01":
                    return "Product does not exist when deleting it";
                case "1B01":
                    return "The product ID cannot be 0";
                case "1B02":
                    return "The flag to indicate PPV program is wrong";
                case "1B03":
                    return "The flag to indicate finger print display function is wrong";
                case "1B04":
                    return "The value of program visible level is wrong";
                case "1B05":
                    return "The display position of finger print is wrong";
                case "1B06":
                    return "The number of programs cannot exceed 200,000";
                case "1B07":
                    return "The coordinates of finger print is wrong";
                case "1B08":
                    return "The program ID cannot exceed 200,000";
                case "1C01":
                    return "PPV event name cannot be empty";
                case "1C02":
                    return "ID of PPV event provider is wrong. It supports 1-4 provider IDs";
                case "1C03":
                    return "The points for program watching cannot exceed 65535";
                case "1C04":
                    return "Starting time or ending time is wrong. The error may be caused from that the starting time is greater than ending time or ending time is earlier than the current system time";
                case "1C05":
                    return "There is PPV event time cross in one program";
                case "1C06":
                    return "PPV event name is overlong";
                case "1D01":
                    return "PPV event ID does not exist when deleting a PPV event";
                case "2001":
                    return "PPV program cannot be set as an “Emergency Broadcast” program";
                case "2002":
                    return "Emergency broadcast and conditional broadcast cannot exist at the same time";
                case "2102":
                    return "The program in conditional addressing cannot be in a counter-authorization status";
                case "2103":
                    return "‘Conditional Authorization’ and ‘all cards authorization’ cannot coexist";
                case "2105":
                    return "Non-scrambled program package cannot be conditionally limited to broadcast";
                case "2106":
                    return "Data broadcasting cannot be conditionally limited to broadcast";
                case "2201":
                    return "Operator mismatching";
                case "2301":
                    return "Inappropriate force OSD screen ratio";
                case "2302":
                    return "Show time cannot set";
                case "2303":
                    return "Wrong color type";
                case "2304":
                    return "Wrong force OSD frame transparency value,(~100)represents fully transparent";
                case "2305":
                    return "Force OSD simultaneously supports maximum programs and programs must be covered in force OSD";
                case "2306":
                    return "The value of EMM fingerprint position is wrong";
                case "2307":
                    return "The flag to indicate fingerprint visiblity is wrong";
                case "2308":
                    return "The flag to indicate whether to show background color is wrong";
                case "2309":
                    return "The flag to indicate whether to show STB number or card number is wrong";
                case "230A":
                    return "Programs in conditional EMM fingerprint and force OSD cannot overlap with history valid data";
                case "3002":
                    return "The amount of SMS logging on CAS cannot exceed 30 at the same time";
                case "3001":
                    return "This IP has logged on CAS";
                case "5101":
                    return "Wrong Conditional time";
                case "5102":
                    return "Wrong content in reserved data in conditional command, it shall be 0xffffffff";
                case "5103":
                    return "Wrong operational character";
                case "5104":
                    return "Wrong type";
                case "5105":
                    return "Wrong connector";
                case "5106":
                    return "Condition number error";

            }

        } catch (Exception e) {
            System.out.println("Exception at getresponce e:" + e.getMessage());
        }
        return responce;
    }

//    public ResponceObject sendAuthorization(int parseInt, String valueOf, List<entity.PackageInfo> content, int flag) {
//        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
//    }
//    ResponceObject sendAuthorization(int card, String operator_name, List<ensuritycas.PackageInfo> content, int flag) {
//        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
//    }
//    public ResponceObject sendAuthorization(int parseInt, String valueOf, List<ensuritycas.PackageInfo> content, int flag) {
//        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
//    }
}

class ECalender {

    private int day;
    private int year;
    private int month;
    private int hour;
    private int minute;
    private int second;
    private String dateTime;

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public int getHour() {
        return hour;
    }

    public void setHour(int hour) {
        this.hour = hour;
    }

    public int getMinute() {
        return minute;
    }

    public void setMinute(int minute) {
        this.minute = minute;
    }

    public int getSecond() {
        return second;
    }

    public void setSecond(int second) {
        this.second = second;
    }

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    public ECalender(String dateTime) {
        this.dateTime = dateTime.trim();
        String[] datetime = dateTime.split(" ");

        String date = datetime[0];
        String time = datetime[1];

        String[] split_date = date.split("-");
        String[] split_time = time.split(":");

        this.year = (Integer.parseInt(split_date[0]));
        this.month = Integer.parseInt(split_date[1]);
        this.day = Integer.parseInt(split_date[2]);

        this.hour = Integer.parseInt(split_time[0]);
        this.minute = Integer.parseInt(split_time[1]);
        this.second = Integer.parseInt(split_time[2]);
    }
}
