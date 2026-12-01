package com.qix.library.bean;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class BadgeInfoReturn {
    private int configFlag;
    private int deviceSeries;
    private boolean hasCustomConfig;
    private int height;
    private int imageQuality;
    private int memory;
    private int pictureHeigh;
    private int pictureWidth;
    private int state;
    private int subCmd;
    private int supportParamFlag;
    private int supportParamType;
    private int width;
    private int[] videoQuality = new int[3];
    private int[] videoFps = new int[4];

    public int getConfigFlag() {
        return this.configFlag;
    }

    public int getDeviceSeries() {
        return this.deviceSeries;
    }

    public int getHeight() {
        return this.height;
    }

    public int getImageQuality() {
        return this.imageQuality;
    }

    public int getMemory() {
        return this.memory;
    }

    public int getPictureHeigh() {
        return this.pictureHeigh;
    }

    public int getPictureWidth() {
        return this.pictureWidth;
    }

    public int getState() {
        return this.state;
    }

    public int getSubCmd() {
        return this.subCmd;
    }

    public int getSupportParamFlag() {
        return this.supportParamFlag;
    }

    public int getSupportParamType() {
        return this.supportParamType;
    }

    public int[] getVideoFps() {
        return this.videoFps;
    }

    public int[] getVideoQuality() {
        return this.videoQuality;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isHasCustomConfig() {
        return this.hasCustomConfig;
    }

    public void setConfigFlag(int i10) {
        this.configFlag = i10;
    }

    public void setDeviceSeries(int i10) {
        this.deviceSeries = i10;
    }

    public void setHasCustomConfig(boolean z10) {
        this.hasCustomConfig = z10;
    }

    public void setHeight(int i10) {
        this.height = i10;
    }

    public void setImageQuality(int i10) {
        this.imageQuality = i10;
    }

    public void setMemory(int i10) {
        this.memory = i10;
    }

    public void setPictureHeigh(int i10) {
        this.pictureHeigh = i10;
    }

    public void setPictureWidth(int i10) {
        this.pictureWidth = i10;
    }

    public void setState(int i10) {
        this.state = i10;
    }

    public void setSubCmd(int i10) {
        this.subCmd = i10;
    }

    public void setSupportParamFlag(int i10) {
        this.supportParamFlag = i10;
    }

    public void setSupportParamType(int i10) {
        this.supportParamType = i10;
    }

    public void setVideoFps(int[] iArr) {
        this.videoFps = iArr;
    }

    public void setVideoQuality(int[] iArr) {
        this.videoQuality = iArr;
    }

    public void setWidth(int i10) {
        this.width = i10;
    }

    public String toString() {
        return "BadgeInfoReturn{width=" + this.width + ", height=" + this.height + ", pictureWidth=" + this.pictureWidth + ", pictureHeigh=" + this.pictureHeigh + ", memory=" + this.memory + ", subCmd=" + this.subCmd + ", state=" + this.state + ", supportParamType=" + this.supportParamType + ", supportParamFlag=" + this.supportParamFlag + ", configFlag=" + this.configFlag + ", deviceSeries=" + this.deviceSeries + ", videoQuality=" + Arrays.toString(this.videoQuality) + ", videoFps=" + Arrays.toString(this.videoFps) + ", imageQuality=" + this.imageQuality + ", hasCustomConfig=" + this.hasCustomConfig + '}';
    }
}
