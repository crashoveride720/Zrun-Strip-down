package com.jieli.watchtool.data.bean;

/* JADX INFO: loaded from: classes4.dex */
public class RecordStatus {
    public static final int REASON_NORMAL = 0;
    public static final int REASON_STOP = 1;
    public static final int RECORD_STATE_IDLE = 0;
    public static final int RECORD_STATE_START = 1;
    public static final int RECORD_STATE_WORKING = 2;
    private String message;
    private Param recordParam;
    private byte[] voiceData;
    private byte[] voiceDataBlock;
    private int state = 0;
    private int reason = 0;

    public static class Param {
        public static final int SAMPLE_RATE_16K = 16;
        public static final int SAMPLE_RATE_8K = 8;
        public static final int VAD_WAY_DEVICE = 0;
        public static final int VAD_WAY_SDK = 1;
        public static final int VOICE_TYPE_OPUS = 2;
        public static final int VOICE_TYPE_PCM = 0;
        public static final int VOICE_TYPE_SPEEX = 1;
        private final int sampleRate;
        private final int vadWay;
        private final int voiceType;

        public Param(int i10, int i11, int i12) {
            this.voiceType = i10;
            this.sampleRate = i11;
            this.vadWay = i12;
        }

        public int getSampleRate() {
            return this.sampleRate;
        }

        public int getVadWay() {
            return this.vadWay;
        }

        public int getVoiceType() {
            return this.voiceType;
        }

        public String toString() {
            return "Param{voiceType=" + this.voiceType + ", sampleRate=" + this.sampleRate + ", vadWay=" + this.vadWay + '}';
        }
    }

    public String getMessage() {
        return this.message;
    }

    public int getReason() {
        return this.reason;
    }

    public Param getRecordParam() {
        return this.recordParam;
    }

    public int getState() {
        return this.state;
    }

    public byte[] getVoiceData() {
        return this.voiceData;
    }

    public byte[] getVoiceDataBlock() {
        return this.voiceDataBlock;
    }

    public RecordStatus setMessage(String str) {
        this.message = str;
        return this;
    }

    public RecordStatus setReason(int i10) {
        this.reason = i10;
        return this;
    }

    public RecordStatus setRecordParam(Param param) {
        this.recordParam = param;
        return this;
    }

    public RecordStatus setState(int i10) {
        this.state = i10;
        return this;
    }

    public RecordStatus setVoiceData(byte[] bArr) {
        this.voiceData = bArr;
        return this;
    }

    public RecordStatus setVoiceDataBlock(byte[] bArr) {
        this.voiceDataBlock = bArr;
        return this;
    }
}
