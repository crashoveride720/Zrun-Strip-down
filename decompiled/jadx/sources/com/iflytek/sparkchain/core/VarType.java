package com.iflytek.sparkchain.core;

import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public enum VarType implements Const {
    STRING(0),
    INT(1),
    DOUBLE(2),
    BOOL(3),
    UNKNOWN(-1);


    /* JADX INFO: renamed from: a */
    private final int f64137a;

    VarType(int i10) {
        this.f64137a = i10;
    }

    public static VarType valueOf(int i10) {
        if (i10 == 0) {
            return STRING;
        }
        if (i10 == 1) {
            return INT;
        }
        if (i10 == 2) {
            return DOUBLE;
        }
        if (i10 == 3) {
            return BOOL;
        }
        if (i10 == -1) {
            return UNKNOWN;
        }
        C16412h0.m82600a("type not supported");
        return null;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.f64137a;
    }
}
