package com.iflytek.sparkchain.core;

/* JADX INFO: loaded from: classes4.dex */
public enum LogLvl implements Const {
    VERBOSE(0),
    DEBUG(1),
    INFO(2),
    WARN(3),
    ERROR(4),
    FATAL(5),
    OFF(100);


    /* JADX INFO: renamed from: a */
    private final int f64134a;

    LogLvl(int i10) {
        this.f64134a = i10;
    }

    public static LogLvl valueOf(int i10) {
        if (i10 == 100) {
            return OFF;
        }
        if (i10 == 0) {
            return VERBOSE;
        }
        if (i10 == 1) {
            return DEBUG;
        }
        if (i10 == 2) {
            return INFO;
        }
        if (i10 == 3) {
            return WARN;
        }
        if (i10 == 4) {
            return ERROR;
        }
        if (i10 == 5) {
            return FATAL;
        }
        return null;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.f64134a;
    }
}
