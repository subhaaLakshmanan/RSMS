package com.ridsys.rsms.TELECAS;

public class CommMessage {
	 private byte[] dataCache = new byte[2048];
	    private byte protocolVersion;
	    private int messageType;
	    private int messageLength;

	    private CommMessage(){}

	    public static CommMessage Create()
	    {
	        return new CommMessage();
	    }

	    public byte GetProtocolVersion()
	    {
	        return protocolVersion;
	    }

	    public int GetMessageType()
	    {
	        return messageType;
	    }

	    public int GteMessageLength()
	    {
	        return messageLength;
	    }

	    public void ParseMessage(byte[] msg, int len)
	    {
	        System.arraycopy(msg, 0, dataCache, 0, len);
	        MessageHead messageHead =Utils.ParseMessageHead(msg);
	        protocolVersion = messageHead.protocolVersion;
	        messageType = messageHead.messageType;
	        messageLength = messageHead.messageLength;
	    }

	    public boolean GetChannelId(WordParameter wordParameter)
	    {
	        return Utils.ParseParameterWord(dataCache, messageLength, Utils.ParameterSmsCasChannelId, wordParameter);
	    }

	    public boolean GetPpvCode(WordParameter wordParameter)
	    {
	        return Utils.ParseParameterWord(dataCache, messageLength, Utils.ParameterSmsCasPpvCode, wordParameter);
	    }

	    public boolean GetCardId(DWordParameter dWordParameter)
	    {
	        return Utils.ParseParameterDWord(dataCache, messageLength, Utils.ParameterSmsCasSmartcardId, dWordParameter);
	    }

	    public boolean GetAreaCode(ByteParameter byteParameter)
	    {
	        return Utils.ParseParameterByte(dataCache, messageLength, Utils.ParameterSmsCasAreaCode, byteParameter);
	    }

	    public boolean GetProductSize(WordParameter wordParameter)
	    {
	        return Utils.ParseParameterWord(dataCache, messageLength, Utils.ParameterSmsCasProductSize, wordParameter);
	    }

	    public boolean GetProductId(WordParameter wordParameter)
	    {
	        return Utils.ParseParameterWord(dataCache, messageLength, Utils.ParameterSmsCasProductId, wordParameter);
	    }

	    public boolean GetProductData(Parameter parameter)
	    {
	        return Utils.ParseParameterBlock(dataCache, messageLength, Utils.ParameterSmsCasProductData, parameter);
	    }

	    public boolean GetBlacklist(Parameter parameter)
	    {
	        return Utils.ParseParameterBlock(dataCache, messageLength, Utils.ParameterSmsCasBlacklist, parameter);
	    }

	    public boolean GetErrorCode(WordParameter wordParameter)
	    {
	        return Utils.ParseParameterWord(dataCache, messageLength, Utils.ParameterSmsCasErrorStatus, wordParameter);
	    }
	}

