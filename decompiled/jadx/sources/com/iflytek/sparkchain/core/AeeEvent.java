package com.iflytek.sparkchain.core;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public enum AeeEvent implements Const {
    AEE_EVENT_UNKNOWN(0),
    AEE_EVENT_START(1),
    AEE_EVENT_END(2),
    AEE_EVENT_TIMEOUT(3),
    AEE_EVENT_PROGRESS(4);


    /* JADX INFO: renamed from: a */
    private final int f64093a;

    AeeEvent(int i10) {
        this.f64093a = i10;
    }

    public static AeeEvent valueOf(int i10) {
        if (i10 == 0) {
            return AEE_EVENT_UNKNOWN;
        }
        if (i10 == 1) {
            return AEE_EVENT_START;
        }
        if (i10 == 2) {
            return AEE_EVENT_END;
        }
        if (i10 == 3) {
            return AEE_EVENT_TIMEOUT;
        }
        if (i10 == 4) {
            return AEE_EVENT_PROGRESS;
        }
        return null;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.f64093a;
    }
}
