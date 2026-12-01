package com.iflytek.sparkchain.core;

import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public enum DataStatus implements Const {
    BEGIN(0),
    CONTINUE(1),
    END(2),
    ONCE(3);


    /* JADX INFO: renamed from: a */
    private final int f64129a;

    DataStatus(int i10) {
        this.f64129a = i10;
    }

    public static DataStatus valueOf(int i10) {
        if (i10 == 0) {
            return BEGIN;
        }
        if (i10 == 1) {
            return CONTINUE;
        }
        if (i10 == 2) {
            return END;
        }
        if (i10 == 3) {
            return ONCE;
        }
        C16412h0.m82600a("type not supported");
        return null;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.f64129a;
    }

    public AiStatus next() {
        return AiStatus.valueOf(this.f64129a);
    }
}
