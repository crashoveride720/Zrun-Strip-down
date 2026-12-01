package com.jieli.jl_rcsp.model.device;

/* JADX INFO: loaded from: classes4.dex */
public class MusicStatusInfo {
    private int currentDev;
    private int currentTime;
    private boolean isPlay;
    private int totalTime;

    public MusicStatusInfo(boolean z10, int i10, int i11, int i12) {
        setPlay(z10);
        setCurrentTime(i10);
        setTotalTime(i11);
        setCurrentDev(i12);
    }

    public int getCurrentDev() {
        return this.currentDev;
    }

    public int getCurrentTime() {
        return this.currentTime;
    }

    public int getTotalTime() {
        return this.totalTime;
    }

    public boolean isPlay() {
        return this.isPlay;
    }

    public void setCurrentDev(int i10) {
        this.currentDev = i10;
    }

    public void setCurrentTime(int i10) {
        this.currentTime = i10;
    }

    public void setPlay(boolean z10) {
        this.isPlay = z10;
    }

    public void setTotalTime(int i10) {
        this.totalTime = i10;
    }

    public String toString() {
        return "MusicStatusInfo{isPlay=" + this.isPlay + ", currentTime=" + this.currentTime + ", totalTime=" + this.totalTime + ", currentDev=" + this.currentDev + '}';
    }

    public MusicStatusInfo() {
    }
}
