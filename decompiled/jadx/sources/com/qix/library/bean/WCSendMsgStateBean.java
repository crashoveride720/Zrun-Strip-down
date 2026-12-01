package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class WCSendMsgStateBean {
    private int chatAppType;
    private long msgSerNum;
    private int msgType;
    private int stateCode;

    public int getChatAppType() {
        return this.chatAppType;
    }

    public long getMsgSerNum() {
        return this.msgSerNum;
    }

    public int getMsgType() {
        return this.msgType;
    }

    public int getStateCode() {
        return this.stateCode;
    }

    public void setChatAppType(int i10) {
        this.chatAppType = i10;
    }

    public void setMsgSerNum(long j10) {
        this.msgSerNum = j10;
    }

    public void setMsgType(int i10) {
        this.msgType = i10;
    }

    public void setStateCode(int i10) {
        this.stateCode = i10;
    }

    public String toString() {
        return "WCSendMsgStateBean{chatAppType=" + this.chatAppType + ", msgType=" + this.msgType + ", msgSerNum=" + this.msgSerNum + ", stateCode=" + this.stateCode + '}';
    }
}
