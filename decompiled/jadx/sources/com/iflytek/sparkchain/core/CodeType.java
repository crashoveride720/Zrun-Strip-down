package com.iflytek.sparkchain.core;

/* JADX INFO: loaded from: classes4.dex */
public enum CodeType implements Const {
    CODEC_ENCODE(0),
    CODEC_DECODE(1);


    /* JADX INFO: renamed from: a */
    private final int f64127a;

    CodeType(int i10) {
        this.f64127a = i10;
    }

    public static CodeType valueOf(int i10) {
        if (i10 == 0) {
            return CODEC_ENCODE;
        }
        if (i10 == 1) {
            return CODEC_DECODE;
        }
        return null;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.f64127a;
    }
}
