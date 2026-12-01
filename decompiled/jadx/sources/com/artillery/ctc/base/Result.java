package com.artillery.ctc.base;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class Result {
    private final int code;
    private final String data;
    private final String message;
    private final boolean success;
    private final long timestamp;

    public Result(int i10, boolean z10, String str, String str2, long j10) {
        this.code = i10;
        this.success = z10;
        this.data = str;
        this.message = str2;
        this.timestamp = j10;
    }

    public static /* synthetic */ Result copy$default(Result result, int i10, boolean z10, String str, String str2, long j10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = result.code;
        }
        if ((i11 & 2) != 0) {
            z10 = result.success;
        }
        if ((i11 & 4) != 0) {
            str = result.data;
        }
        if ((i11 & 8) != 0) {
            str2 = result.message;
        }
        if ((i11 & 16) != 0) {
            j10 = result.timestamp;
        }
        long j11 = j10;
        return result.copy(i10, z10, str, str2, j11);
    }

    public final int component1() {
        return this.code;
    }

    public final boolean component2() {
        return this.success;
    }

    public final String component3() {
        return this.data;
    }

    public final String component4() {
        return this.message;
    }

    public final long component5() {
        return this.timestamp;
    }

    public final Result copy(int i10, boolean z10, String str, String str2, long j10) {
        return new Result(i10, z10, str, str2, j10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Result)) {
            return false;
        }
        Result result = (Result) obj;
        return this.code == result.code && this.success == result.success && C15526s.m79938b(this.data, result.data) && C15526s.m79938b(this.message, result.message) && this.timestamp == result.timestamp;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        int iHashCode = Integer.hashCode(this.code) * 31;
        boolean z10 = this.success;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int i10 = (iHashCode + r10) * 31;
        String str = this.data;
        int iHashCode2 = (i10 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Long.hashCode(this.timestamp);
    }

    public String toString() {
        return "Result(code=" + this.code + ", success=" + this.success + ", data=" + this.data + ", message=" + this.message + ", timestamp=" + this.timestamp + ')';
    }
}
