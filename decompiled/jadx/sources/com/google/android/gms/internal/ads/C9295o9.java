package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.metadata.id3.ChapterTocFrame;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.o9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9295o9 extends C9594w9 {

    /* JADX INFO: renamed from: b */
    public final String f53733b;

    /* JADX INFO: renamed from: c */
    public final boolean f53734c;

    /* JADX INFO: renamed from: d */
    public final boolean f53735d;

    /* JADX INFO: renamed from: e */
    public final String[] f53736e;

    /* JADX INFO: renamed from: f */
    public final C9594w9[] f53737f;

    public C9295o9(String str, boolean z10, boolean z11, String[] strArr, C9594w9[] c9594w9Arr) {
        super(ChapterTocFrame.f41878ID);
        this.f53733b = str;
        this.f53734c = z10;
        this.f53735d = z11;
        this.f53736e = strArr;
        this.f53737f = c9594w9Arr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9295o9.class == obj.getClass()) {
            C9295o9 c9295o9 = (C9295o9) obj;
            if (this.f53734c == c9295o9.f53734c && this.f53735d == c9295o9.f53735d && Objects.equals(this.f53733b, c9295o9.f53733b) && Arrays.equals(this.f53736e, c9295o9.f53736e) && Arrays.equals(this.f53737f, c9295o9.f53737f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f53734c ? 1 : 0) + 527) * 31) + (this.f53735d ? 1 : 0)) * 31) + this.f53733b.hashCode();
    }
}
