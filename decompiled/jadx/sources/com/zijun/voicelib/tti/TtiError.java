package com.zijun.voicelib.tti;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public final class TtiError {
    private final int code;
    private final String message;
    private final String sid;

    public TtiError(int i10, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.code = i10;
        this.message = str;
        this.sid = str2;
    }

    public static /* synthetic */ TtiError copy$default(TtiError ttiError, int i10, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = ttiError.code;
        }
        if ((i11 & 2) != 0) {
            str = ttiError.message;
        }
        if ((i11 & 4) != 0) {
            str2 = ttiError.sid;
        }
        return ttiError.copy(i10, str, str2);
    }

    public final int component1() {
        return this.code;
    }

    public final String component2() {
        return this.message;
    }

    public final String component3() {
        return this.sid;
    }

    public final TtiError copy(int i10, String str, String str2) {
        str.getClass();
        str2.getClass();
        return new TtiError(i10, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TtiError)) {
            return false;
        }
        TtiError ttiError = (TtiError) obj;
        return this.code == ttiError.code && C15526s.m79938b(this.message, ttiError.message) && C15526s.m79938b(this.sid, ttiError.sid);
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getSid() {
        return this.sid;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.code) * 31) + this.message.hashCode()) * 31) + this.sid.hashCode();
    }

    public String toString() {
        return "TtiError(code=" + this.code + ", message=" + this.message + ", sid=" + this.sid + ")";
    }

    public /* synthetic */ TtiError(int i10, String str, String str2, int i11, C15509j c15509j) {
        this(i10, str, (i11 & 4) != 0 ? "" : str2);
    }
}
