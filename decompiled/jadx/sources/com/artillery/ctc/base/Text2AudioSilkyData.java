package com.artillery.ctc.base;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class Text2AudioSilkyData {
    private final String audio;
    private final String ced;
    private final int status;

    public Text2AudioSilkyData(int i10, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.status = i10;
        this.audio = str;
        this.ced = str2;
    }

    public static /* synthetic */ Text2AudioSilkyData copy$default(Text2AudioSilkyData text2AudioSilkyData, int i10, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = text2AudioSilkyData.status;
        }
        if ((i11 & 2) != 0) {
            str = text2AudioSilkyData.audio;
        }
        if ((i11 & 4) != 0) {
            str2 = text2AudioSilkyData.ced;
        }
        return text2AudioSilkyData.copy(i10, str, str2);
    }

    public final int component1() {
        return this.status;
    }

    public final String component2() {
        return this.audio;
    }

    public final String component3() {
        return this.ced;
    }

    public final Text2AudioSilkyData copy(int i10, String str, String str2) {
        str.getClass();
        str2.getClass();
        return new Text2AudioSilkyData(i10, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Text2AudioSilkyData)) {
            return false;
        }
        Text2AudioSilkyData text2AudioSilkyData = (Text2AudioSilkyData) obj;
        return this.status == text2AudioSilkyData.status && C15526s.m79938b(this.audio, text2AudioSilkyData.audio) && C15526s.m79938b(this.ced, text2AudioSilkyData.ced);
    }

    public final String getAudio() {
        return this.audio;
    }

    public final String getCed() {
        return this.ced;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.status) * 31) + this.audio.hashCode()) * 31) + this.ced.hashCode();
    }

    public String toString() {
        return "Text2AudioSilkyData(status=" + this.status + ", audio=" + this.audio + ", ced=" + this.ced + ')';
    }
}
