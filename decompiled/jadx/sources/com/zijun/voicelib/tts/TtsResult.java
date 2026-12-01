package com.zijun.voicelib.tts;

import java.util.Arrays;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public final class TtsResult {
    private final byte[] audioData;
    private final boolean isComplete;
    private final int seq;
    private final String sid;

    public TtsResult(byte[] bArr, int i10, boolean z10, String str) {
        bArr.getClass();
        this.audioData = bArr;
        this.seq = i10;
        this.isComplete = z10;
        this.sid = str;
    }

    public static /* synthetic */ TtsResult copy$default(TtsResult ttsResult, byte[] bArr, int i10, boolean z10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bArr = ttsResult.audioData;
        }
        if ((i11 & 2) != 0) {
            i10 = ttsResult.seq;
        }
        if ((i11 & 4) != 0) {
            z10 = ttsResult.isComplete;
        }
        if ((i11 & 8) != 0) {
            str = ttsResult.sid;
        }
        return ttsResult.copy(bArr, i10, z10, str);
    }

    public final byte[] component1() {
        return this.audioData;
    }

    public final int component2() {
        return this.seq;
    }

    public final boolean component3() {
        return this.isComplete;
    }

    public final String component4() {
        return this.sid;
    }

    public final TtsResult copy(byte[] bArr, int i10, boolean z10, String str) {
        bArr.getClass();
        return new TtsResult(bArr, i10, z10, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C15526s.m79938b(TtsResult.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        TtsResult ttsResult = (TtsResult) obj;
        return Arrays.equals(this.audioData, ttsResult.audioData) && this.seq == ttsResult.seq && this.isComplete == ttsResult.isComplete && C15526s.m79938b(this.sid, ttsResult.sid);
    }

    public final byte[] getAudioData() {
        return this.audioData;
    }

    public final int getSeq() {
        return this.seq;
    }

    public final String getSid() {
        return this.sid;
    }

    public int hashCode() {
        int iHashCode = ((((Arrays.hashCode(this.audioData) * 31) + this.seq) * 31) + Boolean.hashCode(this.isComplete)) * 31;
        String str = this.sid;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final boolean isComplete() {
        return this.isComplete;
    }

    public String toString() {
        return "TtsResult(audioData=" + Arrays.toString(this.audioData) + ", seq=" + this.seq + ", isComplete=" + this.isComplete + ", sid=" + this.sid + ")";
    }

    public /* synthetic */ TtsResult(byte[] bArr, int i10, boolean z10, String str, int i11, C15509j c15509j) {
        this(bArr, i10, z10, (i11 & 8) != 0 ? null : str);
    }
}
