package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class WCAppSendMsgBean {
    private int chatAppType;
    private String contact;
    private String contactId;
    private String msgContent;
    private long msgSerNum;
    private WeChatMsgType msgType;
    private long time;
    private int voiceDuration;

    public int getChatAppType() {
        return this.chatAppType;
    }

    public String getContact() {
        return this.contact;
    }

    public String getContactId() {
        return this.contactId;
    }

    public String getMsgContent() {
        return this.msgContent;
    }

    public long getMsgSerNum() {
        return this.msgSerNum;
    }

    public WeChatMsgType getMsgType() {
        return this.msgType;
    }

    public long getTime() {
        return this.time;
    }

    public int getVoiceDuration() {
        return this.voiceDuration;
    }

    public void setChatAppType(int i10) {
        this.chatAppType = i10;
    }

    public void setContact(String str) {
        this.contact = str;
    }

    public void setContactId(String str) {
        this.contactId = str;
    }

    public void setMsgContent(String str) {
        this.msgContent = str;
    }

    public void setMsgSerNum(long j10) {
        this.msgSerNum = j10;
    }

    public void setMsgType(WeChatMsgType weChatMsgType) {
        this.msgType = weChatMsgType;
    }

    public void setTime(long j10) {
        this.time = j10;
    }

    public void setVoiceDuration(int i10) {
        this.voiceDuration = i10;
    }

    public String toString() {
        return "WCAppSendMsgBean{chatAppType=" + this.chatAppType + ", msgType=" + this.msgType + ", contactId='" + this.contactId + "', msgSerNum=" + this.msgSerNum + ", time=" + this.time + ", contact='" + this.contact + "', msgContent='" + this.msgContent + "', voiceDuration=" + this.voiceDuration + '}';
    }
}
