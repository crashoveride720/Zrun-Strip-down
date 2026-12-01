package com.artillery.ctc.base;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class TtsData {
    private final String logid;
    private final String text;
    private final String tts_optional;

    public TtsData(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.logid = str;
        this.text = str2;
        this.tts_optional = str3;
    }

    public static /* synthetic */ TtsData copy$default(TtsData ttsData, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = ttsData.logid;
        }
        if ((i10 & 2) != 0) {
            str2 = ttsData.text;
        }
        if ((i10 & 4) != 0) {
            str3 = ttsData.tts_optional;
        }
        return ttsData.copy(str, str2, str3);
    }

    public final String component1() {
        return this.logid;
    }

    public final String component2() {
        return this.text;
    }

    public final String component3() {
        return this.tts_optional;
    }

    public final TtsData copy(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new TtsData(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TtsData)) {
            return false;
        }
        TtsData ttsData = (TtsData) obj;
        return C15526s.m79938b(this.logid, ttsData.logid) && C15526s.m79938b(this.text, ttsData.text) && C15526s.m79938b(this.tts_optional, ttsData.tts_optional);
    }

    public final String getLogid() {
        return this.logid;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTts_optional() {
        return this.tts_optional;
    }

    public int hashCode() {
        return (((this.logid.hashCode() * 31) + this.text.hashCode()) * 31) + this.tts_optional.hashCode();
    }

    public String toString() {
        return "TtsData(logid=" + this.logid + ", text=" + this.text + ", tts_optional=" + this.tts_optional + ')';
    }
}
