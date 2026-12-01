package com.qix.library.bean;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class MassiveDialInfo {
    private long freeSpace;
    private List<Integer> serials;
    private int showDial;
    private int totalDial;

    public long getFreeSpace() {
        return this.freeSpace;
    }

    public List<Integer> getSerials() {
        return this.serials;
    }

    public int getShowDial() {
        return this.showDial;
    }

    public int getTotalDial() {
        return this.totalDial;
    }

    public void setFreeSpace(long j10) {
        this.freeSpace = j10;
    }

    public void setSerials(List<Integer> list) {
        this.serials = list;
    }

    public void setShowDial(int i10) {
        this.showDial = i10;
    }

    public void setTotalDial(int i10) {
        this.totalDial = i10;
    }

    public String toString() {
        return "MassiveDialInfo{freeSpace=" + this.freeSpace + ", totalDial=" + this.totalDial + ", showDial=" + this.showDial + ", serials=" + this.serials + '}';
    }
}
