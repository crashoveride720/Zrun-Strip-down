package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class WCDeviceMsgBean {
    private int chatAppType;
    private int sendType;
    private int targetLanguage;
    private Text text;
    private int translateState;

    public static class Text {
        private String contactId;
        private long msgSerNum;
        private String text;

        public String getContactId() {
            return this.contactId;
        }

        public long getMsgSerNum() {
            return this.msgSerNum;
        }

        public String getText() {
            return this.text;
        }

        public void setContactId(String str) {
            this.contactId = str;
        }

        public void setMsgSerNum(long j10) {
            this.msgSerNum = j10;
        }

        public void setText(String str) {
            this.text = str;
        }

        public String toString() {
            return "Text{userId='" + this.contactId + "', msgSerNum='" + this.msgSerNum + "', text='" + this.text + "'}";
        }
    }

    public int getChatAppType() {
        return this.chatAppType;
    }

    public int getSendType() {
        return this.sendType;
    }

    public int getTargetLanguage() {
        return this.targetLanguage;
    }

    public Text getText() {
        return this.text;
    }

    public int getTranslateState() {
        return this.translateState;
    }

    public void setChatAppType(int i10) {
        this.chatAppType = i10;
    }

    public void setSendType(int i10) {
        this.sendType = i10;
    }

    public void setTargetLanguage(int i10) {
        this.targetLanguage = i10;
    }

    public void setText(Text text) {
        this.text = text;
    }

    public void setTranslateState(int i10) {
        this.translateState = i10;
    }

    public String toString() {
        return "WCDeviceMsgBean{chatAppType=" + this.chatAppType + ", sendType=" + this.sendType + ", targetLanguage=" + this.targetLanguage + ", translateState=" + this.translateState + ", text=" + this.text + '}';
    }
}
