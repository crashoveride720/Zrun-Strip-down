package com.zijun.voicelib.tti;

import java.util.Arrays;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public final class TtiResult {
    private final int completionTokens;
    private final byte[] imageData;
    private final int promptTokens;
    private final String sid;
    private final int totalTokens;

    public /* synthetic */ TtiResult(byte[] bArr, String str, int i10, int i11, int i12, int i13, C15509j c15509j) {
        this(bArr, (i13 & 2) != 0 ? "" : str, (i13 & 4) != 0 ? 0 : i10, (i13 & 8) != 0 ? 0 : i11, (i13 & 16) != 0 ? 0 : i12);
    }

    public static /* synthetic */ TtiResult copy$default(TtiResult ttiResult, byte[] bArr, String str, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            bArr = ttiResult.imageData;
        }
        if ((i13 & 2) != 0) {
            str = ttiResult.sid;
        }
        if ((i13 & 4) != 0) {
            i10 = ttiResult.completionTokens;
        }
        if ((i13 & 8) != 0) {
            i11 = ttiResult.promptTokens;
        }
        if ((i13 & 16) != 0) {
            i12 = ttiResult.totalTokens;
        }
        int i14 = i12;
        int i15 = i10;
        return ttiResult.copy(bArr, str, i15, i11, i14);
    }

    public final byte[] component1() {
        return this.imageData;
    }

    public final String component2() {
        return this.sid;
    }

    public final int component3() {
        return this.completionTokens;
    }

    public final int component4() {
        return this.promptTokens;
    }

    public final int component5() {
        return this.totalTokens;
    }

    public final TtiResult copy(byte[] bArr, String str, int i10, int i11, int i12) {
        bArr.getClass();
        str.getClass();
        return new TtiResult(bArr, str, i10, i11, i12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C15526s.m79938b(TtiResult.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        TtiResult ttiResult = (TtiResult) obj;
        return Arrays.equals(this.imageData, ttiResult.imageData) && C15526s.m79938b(this.sid, ttiResult.sid);
    }

    public final int getCompletionTokens() {
        return this.completionTokens;
    }

    public final byte[] getImageData() {
        return this.imageData;
    }

    public final int getPromptTokens() {
        return this.promptTokens;
    }

    public final String getSid() {
        return this.sid;
    }

    public final int getTotalTokens() {
        return this.totalTokens;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.imageData) * 31) + this.sid.hashCode();
    }

    public String toString() {
        return "TtiResult(imageData=" + Arrays.toString(this.imageData) + ", sid=" + this.sid + ", completionTokens=" + this.completionTokens + ", promptTokens=" + this.promptTokens + ", totalTokens=" + this.totalTokens + ")";
    }

    public TtiResult(byte[] bArr, String str, int i10, int i11, int i12) {
        bArr.getClass();
        str.getClass();
        this.imageData = bArr;
        this.sid = str;
        this.completionTokens = i10;
        this.promptTokens = i11;
        this.totalTokens = i12;
    }
}
