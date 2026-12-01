package com.gowtham.library.utils;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes4.dex */
public class CompressOption {
    private int bitRate;
    private float compressionScale;
    private boolean isUserSelection;
    private VideoRes videoRes;

    public CompressOption(boolean z10) {
        this.bitRate = 0;
        this.compressionScale = LlmConfig.TEMPERATURE_MIN;
        this.videoRes = null;
        this.isUserSelection = z10;
    }

    public int getBitRate() {
        return this.bitRate;
    }

    public float getCompressionScale() {
        return this.compressionScale;
    }

    public VideoRes getVideoRes() {
        return this.videoRes;
    }

    public void setBitRate(int i10) {
        this.bitRate = i10;
    }

    public void setCompressionScale(float f10) {
        this.compressionScale = f10;
    }

    public void setVideoRes(VideoRes videoRes) {
        this.videoRes = videoRes;
    }

    public CompressOption(int i10, float f10) {
        this.videoRes = null;
        this.bitRate = i10;
        this.compressionScale = f10;
    }

    public CompressOption(VideoRes videoRes) {
        this.bitRate = 0;
        this.compressionScale = LlmConfig.TEMPERATURE_MIN;
        this.videoRes = videoRes;
    }

    public CompressOption() {
        this.bitRate = 0;
        this.compressionScale = LlmConfig.TEMPERATURE_MIN;
        this.videoRes = null;
    }
}
