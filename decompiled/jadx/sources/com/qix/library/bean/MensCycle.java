package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class MensCycle {
    private byte cyclelength;
    private byte lastday;
    private byte lastmonth;
    private short lastyear;
    private byte menslength;
    private byte mensremind;
    private byte ovulationremind;
    private byte remindhour;
    private byte remindminute;
    private byte remindswitch;
    private byte showswitch;

    public byte getCyclelength() {
        return this.cyclelength;
    }

    public byte getLastday() {
        return this.lastday;
    }

    public byte getLastmonth() {
        return this.lastmonth;
    }

    public short getLastyear() {
        return this.lastyear;
    }

    public byte getMenslength() {
        return this.menslength;
    }

    public byte getMensremind() {
        return this.mensremind;
    }

    public byte getOvulationremind() {
        return this.ovulationremind;
    }

    public byte getRemindhour() {
        return this.remindhour;
    }

    public byte getRemindminute() {
        return this.remindminute;
    }

    public byte getRemindswitch() {
        return this.remindswitch;
    }

    public byte getShowswitch() {
        return this.showswitch;
    }

    public void setCyclelength(byte b10) {
        this.cyclelength = b10;
    }

    public void setLastday(byte b10) {
        this.lastday = b10;
    }

    public void setLastmonth(byte b10) {
        this.lastmonth = b10;
    }

    public void setLastyear(short s10) {
        this.lastyear = s10;
    }

    public void setMenslength(byte b10) {
        this.menslength = b10;
    }

    public void setMensremind(byte b10) {
        this.mensremind = b10;
    }

    public void setOvulationremind(byte b10) {
        this.ovulationremind = b10;
    }

    public void setRemindhour(byte b10) {
        this.remindhour = b10;
    }

    public void setRemindminute(byte b10) {
        this.remindminute = b10;
    }

    public void setRemindswitch(byte b10) {
        this.remindswitch = b10;
    }

    public void setShowswitch(byte b10) {
        this.showswitch = b10;
    }

    public String toString() {
        return "MensCycle{showswitch=" + ((int) this.showswitch) + ", menslength=" + ((int) this.menslength) + ", cyclelength=" + ((int) this.cyclelength) + ", lastyear=" + ((int) this.lastyear) + ", lastmonth=" + ((int) this.lastmonth) + ", lastday=" + ((int) this.lastday) + ", remindswitch=" + ((int) this.remindswitch) + ", mensremind=" + ((int) this.mensremind) + ", ovulationremind=" + ((int) this.ovulationremind) + ", remindhour=" + ((int) this.remindhour) + ", remindminute=" + ((int) this.remindminute) + '}';
    }
}
