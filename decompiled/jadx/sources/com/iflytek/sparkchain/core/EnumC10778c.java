package com.iflytek.sparkchain.core;

import p490n6.C16412h0;

/* JADX INFO: renamed from: com.iflytek.sparkchain.core.c */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC10778c implements Const {
    TEXT(0),
    AUDIO(1),
    IMAGE(2),
    VIDEO(3),
    PER(4),
    OTHER(-1);


    /* JADX INFO: renamed from: a */
    private final int f64154a;

    EnumC10778c(int i10) {
        this.f64154a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC10778c m61756a(int i10) {
        EnumC10778c enumC10778c = TEXT;
        if (i10 == enumC10778c.f64154a) {
            return enumC10778c;
        }
        EnumC10778c enumC10778c2 = AUDIO;
        if (i10 == enumC10778c2.f64154a) {
            return enumC10778c2;
        }
        EnumC10778c enumC10778c3 = IMAGE;
        if (i10 == enumC10778c3.f64154a) {
            return enumC10778c3;
        }
        EnumC10778c enumC10778c4 = VIDEO;
        if (i10 == enumC10778c4.f64154a) {
            return enumC10778c4;
        }
        EnumC10778c enumC10778c5 = PER;
        if (i10 == enumC10778c5.f64154a) {
            return enumC10778c5;
        }
        EnumC10778c enumC10778c6 = OTHER;
        if (i10 == enumC10778c6.f64154a) {
            return enumC10778c6;
        }
        C16412h0.m82600a("type not supported");
        return null;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.f64154a;
    }
}
