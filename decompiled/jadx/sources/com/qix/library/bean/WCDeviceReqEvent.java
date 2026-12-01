package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class WCDeviceReqEvent {
    private int chatAppType;
    private int eventType;
    private boolean isPlaying;
    private long msgSerNum;
    private String userId;
    private int voiceDownloadPlaybackSupport = -1;

    public int getChatAppType() {
        return this.chatAppType;
    }

    public int getEventType() {
        return this.eventType;
    }

    public long getMsgSerNum() {
        return this.msgSerNum;
    }

    public String getUserId() {
        return this.userId;
    }

    public int getVoiceDownloadPlaybackSupport() {
        return this.voiceDownloadPlaybackSupport;
    }

    public boolean isPlaying() {
        return this.isPlaying;
    }

    public void setChatAppType(int i10) {
        this.chatAppType = i10;
    }

    public void setEventType(int i10) {
        this.eventType = i10;
    }

    public void setMsgSerNum(long j10) {
        this.msgSerNum = j10;
    }

    public void setPlaying(boolean z10) {
        this.isPlaying = z10;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void setVoiceDownloadPlaybackSupport(int i10) {
        this.voiceDownloadPlaybackSupport = i10;
    }

    public String toString() {
        return "WCDeviceReqEvent{eventType=" + this.eventType + ", chatAppType=" + this.chatAppType + ", userId='" + this.userId + "', msgSerNum=" + this.msgSerNum + ", isPlaying=" + this.isPlaying + '}';
    }
}
