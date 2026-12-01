package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class WCAppRepEvent {
    private int authState;
    private int chatAppType;
    private int eventType;
    private boolean isPlaying;
    private String loginCode;
    private int loginState;
    private long msgSerNum;
    private boolean result;
    private String userId;

    public int getAuthState() {
        return this.authState;
    }

    public int getChatAppType() {
        return this.chatAppType;
    }

    public int getEventType() {
        return this.eventType;
    }

    public String getLoginCode() {
        return this.loginCode;
    }

    public int getLoginState() {
        return this.loginState;
    }

    public long getMsgSerNum() {
        return this.msgSerNum;
    }

    public String getUserId() {
        return this.userId;
    }

    public boolean isPlaying() {
        return this.isPlaying;
    }

    public boolean isResult() {
        return this.result;
    }

    public void setAuthState(int i10) {
        this.authState = i10;
    }

    public void setChatAppType(int i10) {
        this.chatAppType = i10;
    }

    public void setEventType(int i10) {
        this.eventType = i10;
    }

    public void setLoginCode(String str) {
        this.loginCode = str;
    }

    public void setLoginState(int i10) {
        this.loginState = i10;
    }

    public void setMsgSerNum(long j10) {
        this.msgSerNum = j10;
    }

    public void setPlaying(boolean z10) {
        this.isPlaying = z10;
    }

    public void setResult(boolean z10) {
        this.result = z10;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String toString() {
        return "WCAppRepEvent{eventType=" + this.eventType + ", authState=" + this.authState + ", chatAppType=" + this.chatAppType + ", loginState=" + this.loginState + ", loginCode='" + this.loginCode + "', userId='" + this.userId + "', result=" + this.result + ", isPlaying=" + this.isPlaying + ", msgSerNum=" + this.msgSerNum + '}';
    }
}
