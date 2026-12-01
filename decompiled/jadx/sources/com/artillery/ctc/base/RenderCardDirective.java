package com.artillery.ctc.base;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class RenderCardDirective {
    private final RenderCardData data;
    private final int ended;
    private final String qid;
    private final String ttsLocalFilePath;
    private final String type;

    public RenderCardDirective(String str, String str2, int i10, RenderCardData renderCardData, String str3) {
        str.getClass();
        str2.getClass();
        renderCardData.getClass();
        str3.getClass();
        this.type = str;
        this.qid = str2;
        this.ended = i10;
        this.data = renderCardData;
        this.ttsLocalFilePath = str3;
    }

    public static /* synthetic */ RenderCardDirective copy$default(RenderCardDirective renderCardDirective, String str, String str2, int i10, RenderCardData renderCardData, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = renderCardDirective.type;
        }
        if ((i11 & 2) != 0) {
            str2 = renderCardDirective.qid;
        }
        if ((i11 & 4) != 0) {
            i10 = renderCardDirective.ended;
        }
        if ((i11 & 8) != 0) {
            renderCardData = renderCardDirective.data;
        }
        if ((i11 & 16) != 0) {
            str3 = renderCardDirective.ttsLocalFilePath;
        }
        String str4 = str3;
        int i12 = i10;
        return renderCardDirective.copy(str, str2, i12, renderCardData, str4);
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.qid;
    }

    public final int component3() {
        return this.ended;
    }

    public final RenderCardData component4() {
        return this.data;
    }

    public final String component5() {
        return this.ttsLocalFilePath;
    }

    public final RenderCardDirective copy(String str, String str2, int i10, RenderCardData renderCardData, String str3) {
        str.getClass();
        str2.getClass();
        renderCardData.getClass();
        str3.getClass();
        return new RenderCardDirective(str, str2, i10, renderCardData, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RenderCardDirective)) {
            return false;
        }
        RenderCardDirective renderCardDirective = (RenderCardDirective) obj;
        return C15526s.m79938b(this.type, renderCardDirective.type) && C15526s.m79938b(this.qid, renderCardDirective.qid) && this.ended == renderCardDirective.ended && C15526s.m79938b(this.data, renderCardDirective.data) && C15526s.m79938b(this.ttsLocalFilePath, renderCardDirective.ttsLocalFilePath);
    }

    public final RenderCardData getData() {
        return this.data;
    }

    public final int getEnded() {
        return this.ended;
    }

    public final String getQid() {
        return this.qid;
    }

    public final String getTtsLocalFilePath() {
        return this.ttsLocalFilePath;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((this.type.hashCode() * 31) + this.qid.hashCode()) * 31) + Integer.hashCode(this.ended)) * 31) + this.data.hashCode()) * 31) + this.ttsLocalFilePath.hashCode();
    }

    public String toString() {
        return "RenderCardDirective(type=" + this.type + ", qid=" + this.qid + ", ended=" + this.ended + ", data=" + this.data + ", ttsLocalFilePath=" + this.ttsLocalFilePath + ')';
    }

    public /* synthetic */ RenderCardDirective(String str, String str2, int i10, RenderCardData renderCardData, String str3, int i11, C15509j c15509j) {
        this(str, str2, i10, renderCardData, (i11 & 16) != 0 ? "" : str3);
    }
}
