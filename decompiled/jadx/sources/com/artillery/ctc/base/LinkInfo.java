package com.artillery.ctc.base;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class LinkInfo {
    private final String anchorText;
    private final String url;

    public LinkInfo(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.anchorText = str;
        this.url = str2;
    }

    public static /* synthetic */ LinkInfo copy$default(LinkInfo linkInfo, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = linkInfo.anchorText;
        }
        if ((i10 & 2) != 0) {
            str2 = linkInfo.url;
        }
        return linkInfo.copy(str, str2);
    }

    public final String component1() {
        return this.anchorText;
    }

    public final String component2() {
        return this.url;
    }

    public final LinkInfo copy(String str, String str2) {
        str.getClass();
        str2.getClass();
        return new LinkInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LinkInfo)) {
            return false;
        }
        LinkInfo linkInfo = (LinkInfo) obj;
        return C15526s.m79938b(this.anchorText, linkInfo.anchorText) && C15526s.m79938b(this.url, linkInfo.url);
    }

    public final String getAnchorText() {
        return this.anchorText;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (this.anchorText.hashCode() * 31) + this.url.hashCode();
    }

    public String toString() {
        return "LinkInfo(anchorText=" + this.anchorText + ", url=" + this.url + ')';
    }
}
