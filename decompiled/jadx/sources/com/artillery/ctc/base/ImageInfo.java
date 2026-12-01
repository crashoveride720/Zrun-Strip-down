package com.artillery.ctc.base;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class ImageInfo {
    private final String src;

    public ImageInfo(String str) {
        str.getClass();
        this.src = str;
    }

    public static /* synthetic */ ImageInfo copy$default(ImageInfo imageInfo, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = imageInfo.src;
        }
        return imageInfo.copy(str);
    }

    public final String component1() {
        return this.src;
    }

    public final ImageInfo copy(String str) {
        str.getClass();
        return new ImageInfo(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ImageInfo) && C15526s.m79938b(this.src, ((ImageInfo) obj).src);
    }

    public final String getSrc() {
        return this.src;
    }

    public int hashCode() {
        return this.src.hashCode();
    }

    public String toString() {
        return "ImageInfo(src=" + this.src + ')';
    }
}
