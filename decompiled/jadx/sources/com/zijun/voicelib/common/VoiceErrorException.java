package com.zijun.voicelib.common;

/* JADX INFO: loaded from: classes5.dex */
public final class VoiceErrorException extends Exception {
    private final VoiceError voiceError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceErrorException(VoiceError voiceError) {
        super(voiceError.getMessage());
        voiceError.getClass();
        this.voiceError = voiceError;
    }

    public final int getCode() {
        return this.voiceError.getCode();
    }

    public final String getSid() {
        return this.voiceError.getSid();
    }

    public final VoiceError getVoiceError() {
        return this.voiceError;
    }
}
