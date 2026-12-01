package com.zijun.voicelib.iflytek.translation;

/* JADX INFO: loaded from: classes5.dex */
public final class TranslateException extends Exception {
    private final int code;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranslateException(int i10, String str) {
        super(str);
        str.getClass();
        this.code = i10;
    }

    public final int getCode() {
        return this.code;
    }
}
