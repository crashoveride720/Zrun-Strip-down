package com.zijun.voicelib.common;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public class VoiceError extends Exception {
    private final int code;
    private final String message;
    private final String sid;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceError(int i10, String str, String str2) {
        super(str);
        str.getClass();
        this.code = i10;
        this.message = str;
        this.sid = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VoiceError)) {
            return false;
        }
        VoiceError voiceError = (VoiceError) obj;
        return this.code == voiceError.code && C15526s.m79938b(getMessage(), voiceError.getMessage()) && C15526s.m79938b(this.sid, voiceError.sid);
    }

    public final int getCode() {
        return this.code;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public final String getSid() {
        return this.sid;
    }

    public int hashCode() {
        int iHashCode = ((this.code * 31) + getMessage().hashCode()) * 31;
        String str = this.sid;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "VoiceError(code=" + this.code + ", message='" + getMessage() + "', sid=" + this.sid + ")";
    }

    public /* synthetic */ VoiceError(int i10, String str, String str2, int i11, C15509j c15509j) {
        this(i10, str, (i11 & 4) != 0 ? null : str2);
    }
}
