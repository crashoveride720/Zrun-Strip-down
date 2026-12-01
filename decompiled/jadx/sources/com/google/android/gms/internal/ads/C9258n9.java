package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.metadata.id3.ChapterFrame;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.n9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9258n9 extends C9594w9 implements InterfaceC8848c9 {

    /* JADX INFO: renamed from: b */
    public final String f53194b;

    /* JADX INFO: renamed from: c */
    public final int f53195c;

    /* JADX INFO: renamed from: d */
    public final int f53196d;

    /* JADX INFO: renamed from: e */
    public final long f53197e;

    /* JADX INFO: renamed from: f */
    public final long f53198f;

    /* JADX INFO: renamed from: g */
    public final C9594w9[] f53199g;

    public C9258n9(String str, int i10, int i11, long j10, long j11, C9594w9[] c9594w9Arr) {
        String str2;
        super(ChapterFrame.f41877ID);
        g64.m49630a(i10 <= i11);
        this.f53194b = str;
        this.f53195c = i10;
        this.f53196d = i11;
        int length = c9594w9Arr.length;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                str2 = null;
                break;
            }
            C9594w9 c9594w9 = c9594w9Arr[i12];
            if (c9594w9 instanceof C8813ba) {
                C8813ba c8813ba = (C8813ba) c9594w9;
                if (c8813ba.f58970a.equals("TIT2") && !c8813ba.f44370c.isEmpty()) {
                    str2 = (String) c8813ba.f44370c.get(0);
                    break;
                }
            }
            i12++;
        }
        if (str2 != null) {
            new ox5(null, str2);
        }
        this.f53197e = j10;
        this.f53198f = j11;
        this.f53199g = c9594w9Arr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9258n9.class == obj.getClass()) {
            C9258n9 c9258n9 = (C9258n9) obj;
            if (this.f53195c == c9258n9.f53195c && this.f53196d == c9258n9.f53196d && this.f53197e == c9258n9.f53197e && this.f53198f == c9258n9.f53198f && Objects.equals(this.f53194b, c9258n9.f53194b) && Arrays.equals(this.f53199g, c9258n9.f53199g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f53195c + 527;
        String str = this.f53194b;
        long j10 = this.f53198f;
        return (((((((i10 * 31) + this.f53196d) * 31) + ((int) this.f53197e)) * 31) + ((int) j10)) * 31) + str.hashCode();
    }
}
