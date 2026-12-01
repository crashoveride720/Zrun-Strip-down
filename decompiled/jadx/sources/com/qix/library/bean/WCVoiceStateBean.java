package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class WCVoiceStateBean {
    private int chatAppType;
    private String contactId;
    private long msgSerNum;
    private int state;
    private int type;

    public int getChatAppType() {
        return this.chatAppType;
    }

    public String getContactId() {
        return this.contactId;
    }

    public long getMsgSerNum() {
        return this.msgSerNum;
    }

    public int getState() {
        return this.state;
    }

    public int getType() {
        return this.type;
    }

    public void setChatAppType(int i10) {
        this.chatAppType = i10;
    }

    public void setContactId(String str) {
        this.contactId = str;
    }

    public void setMsgSerNum(long j10) {
        this.msgSerNum = j10;
    }

    public void setState(int i10) {
        this.state = i10;
    }

    public void setType(int i10) {
        this.type = i10;
    }

    public String toString() {
        return "WCVoiceStateBean{chatAppType=" + this.chatAppType + ", type=" + this.type + ", state=" + this.state + ", contactId='" + this.contactId + "', msgSerNum=" + this.msgSerNum + '}';
    }
}
