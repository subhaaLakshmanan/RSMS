package com.ridsys.rsms.TELECAS;

public class FingerPrint {
	public FingerPrintFlag fingerPrintFlag;
    public FingerPrintType fingerPrintType;
    public FingerPrintDirection fingerPrintDirection;
    //0~100
    public byte transparency;
    //0~4, 0 for random
    public byte positionCount;
    public Coordinate coordinate1;
    public Coordinate coordinate2;
    public Coordinate coordinate3;
    public Coordinate coordinate4;
    public int serviceId;
    public byte length;
    public Rgb foreGround;
    public Rgb backGround;
    public byte unitTime;
    public byte perTime;
    public int totalTime;
    public byte fontSize;
    private int r, g, b;

    public FingerPrint(int flag, int fp_type, int fp_direction, int transparency1, int position, int service_id, int x, int y, String f_color, String bg_color, int pertime, int total_time, int font_size, int unittime) {

//        if(fp_type==1)
//        fingerPrintType = FingerPrintType.SHOWCARD;
//        else
//        fingerPrintType = FingerPrintType.SHOWSETTOPBOX;
//        
//        if(fp_direction==1)
//        fingerPrintDirection = FingerPrintDirection.VERTICALLY;
//        else
//        fingerPrintDirection = FingerPrintDirection.HORIZONTALLY;
//        
//        transparency =transparency;
//        
//        positionCount = (byte)position;
//        coordinate1 = new Coordinate(x, y);
//        coordinate2 = new Coordinate(x, y);
//        coordinate3 = new Coordinate(x, y);
//        coordinate4 = new Coordinate(x, y);
//        
//        serviceId = service_id;
//        length = 10;
//        
//        String rgb[]=f_color.split(",");
//        r=Integer.parseInt(rgb[0]);
//        g=Integer.parseInt(rgb[1]);
//        b=Integer.parseInt(rgb[2]);
//        foreGround = new Rgb(r,g,b);
//        
//        rgb=bg_color.split(",");
//        r=Integer.parseInt(rgb[0]);
//        g=Integer.parseInt(rgb[1]);
//        b=Integer.parseInt(rgb[2]);
//        backGround = new Rgb(r,g,b);
//        
//        unitTime = 1;
//        perTime = (byte)pertime;
//        totalTime = (byte)total_time;
//        
//        fontSize = (byte)font_size;
//     
        System.out.println("flag in api:" + flag);
        if (flag == 1) {
            fingerPrintFlag = FingerPrintFlag.SHOW;
        } else if (flag == 2) {
            fingerPrintFlag = FingerPrintFlag.FORCE;
        } else if(flag==3){
            fingerPrintFlag = FingerPrintFlag.HIDE;
        } else {
            fingerPrintFlag = FingerPrintFlag.CANCEL;
        }
        if (fp_type == 1) {
            fingerPrintType = FingerPrintType.SHOWCARD;
        } else {
            fingerPrintType = FingerPrintType.SHOWSETTOPBOX;
        }

        if (fp_direction == 1) {
            fingerPrintDirection = FingerPrintDirection.VERTICALLY;
        } else {
            fingerPrintDirection = FingerPrintDirection.HORIZONTALLY;
        }

        transparency = (byte) transparency1;

        positionCount = (byte) position;
        coordinate1 = new Coordinate(x, y);
        coordinate2 = new Coordinate(x, y);
        coordinate3 = new Coordinate(x, y);
        coordinate4 = new Coordinate(x, y);

        serviceId = service_id;
        length = 10;

        String rgb[] = f_color.split(",");
        r = Integer.parseInt(rgb[0]);
        g = Integer.parseInt(rgb[1]);
        b = Integer.parseInt(rgb[2]);
        System.out.println("transaprance:" + transparency);
        System.out.println(" font colorr:" + r + "g:" + g + "b:" + b);
        foreGround = new Rgb(r, g, b);

        rgb = bg_color.split(",");
        r = Integer.parseInt(rgb[0]);
        g = Integer.parseInt(rgb[1]);
        b = Integer.parseInt(rgb[2]);
        System.out.println("bg r:" + r + "g:" + g + "b:" + b);
        backGround = new Rgb(r, g, b);

        unitTime = (byte) unittime;
        perTime = (byte) pertime;
        totalTime = (byte) total_time;

        fontSize = (byte) font_size;
    }

    public byte[] Package() {
        byte[] info = new byte[38];
        int iType;
        if (fingerPrintDirection == FingerPrintDirection.VERTICALLY) {
            if (fingerPrintType == FingerPrintType.SHOWCARD) {
                iType = 129;
            } else {
                iType = 66;
            }
        } else {
            if (fingerPrintType == FingerPrintType.SHOWCARD) {
                iType = 1;
            } else {
                iType = 2;
            }
        }
        info[0] = (byte) fingerPrintFlag.ordinal();
        info[1] = (byte) (serviceId >> 8);
        info[2] = (byte) (serviceId & 0xff);
        info[3] = (byte) foreGround.Red;
        info[4] = (byte) foreGround.Green;
        info[5] = (byte) foreGround.Blue;
        info[6] = (byte) backGround.Red;
        info[7] = (byte) backGround.Green;
        info[8] = (byte) backGround.Blue;
        info[9] = transparency;
        info[10] = (byte) iType;
        info[11] = length;
        info[12] = unitTime;
        info[13] = perTime;
        info[14] = (byte) (totalTime >> 8);
        info[15] = (byte) (totalTime & 0xff);
        info[16] = positionCount;
        info[17] = (byte) (coordinate1.X >> 8);
        info[18] = (byte) (coordinate1.X & 0xff);
        info[19] = (byte) (coordinate1.Y >> 8);
        info[20] = (byte) (coordinate1.Y & 0xff);

        int msgLen = 21;

        if (positionCount == 2 || positionCount == 3 || positionCount == 4) {
            info[21] = (byte) (coordinate2.X >> 8);
            info[22] = (byte) (coordinate2.X & 0xff);
            info[23] = (byte) (coordinate2.Y >> 8);
            info[24] = (byte) (coordinate2.Y & 0xff);
            msgLen = 25;
        }

        if (positionCount == 3 || positionCount == 4) {
            info[25] = (byte) (coordinate3.X >> 8);
            info[26] = (byte) (coordinate3.X & 0xff);
            info[27] = (byte) (coordinate3.Y >> 8);
            info[28] = (byte) (coordinate3.Y & 0xff);
            msgLen = 29;
        }

        if (positionCount == 4) {
            info[29] = (byte) (coordinate4.X >> 8);
            info[30] = (byte) (coordinate4.X & 0xff);
            info[31] = (byte) (coordinate4.Y >> 8);
            info[32] = (byte) (coordinate4.Y & 0xff);
            msgLen = 33;
        }

        info[msgLen] = fontSize;
        msgLen += 1;
        int crc = Utils.Crc32(info, msgLen);
        msgLen += Utils.PackageDWord(crc, info, msgLen);
        byte[] fp = new byte[msgLen];
        System.arraycopy(info, 0, fp, 0, msgLen);
        return fp;
    }

}

