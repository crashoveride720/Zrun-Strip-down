package com.artillery.ctc.base;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class TranslateModelResult {
    private final int code;
    private final List<Result> data;
    private final String message;
    private final boolean success;
    private final long timestamp;

    public TranslateModelResult(int i10, boolean z10, List<Result> list, String str, long j10) {
        this.code = i10;
        this.success = z10;
        this.data = list;
        this.message = str;
        this.timestamp = j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TranslateModelResult copy$default(TranslateModelResult translateModelResult, int i10, boolean z10, List list, String str, long j10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = translateModelResult.code;
        }
        if ((i11 & 2) != 0) {
            z10 = translateModelResult.success;
        }
        if ((i11 & 4) != 0) {
            list = translateModelResult.data;
        }
        if ((i11 & 8) != 0) {
            str = translateModelResult.message;
        }
        if ((i11 & 16) != 0) {
            j10 = translateModelResult.timestamp;
        }
        long j11 = j10;
        return translateModelResult.copy(i10, z10, list, str, j11);
    }

    public final int component1() {
        return this.code;
    }

    public final boolean component2() {
        return this.success;
    }

    public final List<Result> component3() {
        return this.data;
    }

    public final String component4() {
        return this.message;
    }

    public final long component5() {
        return this.timestamp;
    }

    public final TranslateModelResult copy(int i10, boolean z10, List<Result> list, String str, long j10) {
        return new TranslateModelResult(i10, z10, list, str, j10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TranslateModelResult)) {
            return false;
        }
        TranslateModelResult translateModelResult = (TranslateModelResult) obj;
        return this.code == translateModelResult.code && this.success == translateModelResult.success && C15526s.m79938b(this.data, translateModelResult.data) && C15526s.m79938b(this.message, translateModelResult.message) && this.timestamp == translateModelResult.timestamp;
    }

    public final int getCode() {
        return this.code;
    }

    public final List<Result> getData() {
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
        List<Result> list = this.data;
        int iHashCode2 = (i10 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.message;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Long.hashCode(this.timestamp);
    }

    public String toString() {
        return "TranslateModelResult(code=" + this.code + ", success=" + this.success + ", data=" + this.data + ", message=" + this.message + ", timestamp=" + this.timestamp + ')';
    }
}
