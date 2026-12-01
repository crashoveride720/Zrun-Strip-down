package com.artillery.ctc.base;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class Text2AudioSilkyResult {
    private final int code;
    private final Text2AudioSilkyData data;
    private final String message;
    private final String sid;
    private final String tid;

    public Text2AudioSilkyResult(int i10, String str, Text2AudioSilkyData text2AudioSilkyData, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.code = i10;
        this.sid = str;
        this.data = text2AudioSilkyData;
        this.message = str2;
        this.tid = str3;
    }

    public static /* synthetic */ Text2AudioSilkyResult copy$default(Text2AudioSilkyResult text2AudioSilkyResult, int i10, String str, Text2AudioSilkyData text2AudioSilkyData, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = text2AudioSilkyResult.code;
        }
        if ((i11 & 2) != 0) {
            str = text2AudioSilkyResult.sid;
        }
        if ((i11 & 4) != 0) {
            text2AudioSilkyData = text2AudioSilkyResult.data;
        }
        if ((i11 & 8) != 0) {
            str2 = text2AudioSilkyResult.message;
        }
        if ((i11 & 16) != 0) {
            str3 = text2AudioSilkyResult.tid;
        }
        String str4 = str3;
        Text2AudioSilkyData text2AudioSilkyData2 = text2AudioSilkyData;
        return text2AudioSilkyResult.copy(i10, str, text2AudioSilkyData2, str2, str4);
    }

    public final int component1() {
        return this.code;
    }

    public final String component2() {
        return this.sid;
    }

    public final Text2AudioSilkyData component3() {
        return this.data;
    }

    public final String component4() {
        return this.message;
    }

    public final String component5() {
        return this.tid;
    }

    public final Text2AudioSilkyResult copy(int i10, String str, Text2AudioSilkyData text2AudioSilkyData, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new Text2AudioSilkyResult(i10, str, text2AudioSilkyData, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Text2AudioSilkyResult)) {
            return false;
        }
        Text2AudioSilkyResult text2AudioSilkyResult = (Text2AudioSilkyResult) obj;
        return this.code == text2AudioSilkyResult.code && C15526s.m79938b(this.sid, text2AudioSilkyResult.sid) && C15526s.m79938b(this.data, text2AudioSilkyResult.data) && C15526s.m79938b(this.message, text2AudioSilkyResult.message) && C15526s.m79938b(this.tid, text2AudioSilkyResult.tid);
    }

    public final int getCode() {
        return this.code;
    }

    public final Text2AudioSilkyData getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getSid() {
        return this.sid;
    }

    public final String getTid() {
        return this.tid;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.code) * 31) + this.sid.hashCode()) * 31;
        Text2AudioSilkyData text2AudioSilkyData = this.data;
        return ((((iHashCode + (text2AudioSilkyData == null ? 0 : text2AudioSilkyData.hashCode())) * 31) + this.message.hashCode()) * 31) + this.tid.hashCode();
    }

    public String toString() {
        return "Text2AudioSilkyResult(code=" + this.code + ", sid=" + this.sid + ", data=" + this.data + ", message=" + this.message + ", tid=" + this.tid + ')';
    }
}
