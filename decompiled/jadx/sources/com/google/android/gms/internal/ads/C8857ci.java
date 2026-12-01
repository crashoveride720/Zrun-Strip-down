package com.google.android.gms.internal.ads;

import com.jieli.jl_rcsp.constant.WatchConstant;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ci */
/* JADX INFO: loaded from: classes4.dex */
public final class C8857ci {

    /* JADX INFO: renamed from: a */
    public final String f45337a;

    /* JADX INFO: renamed from: b */
    public final int f45338b;

    /* JADX INFO: renamed from: c */
    public final int f45339c;

    /* JADX INFO: renamed from: d */
    public int f45340d;

    /* JADX INFO: renamed from: e */
    public String f45341e;

    public C8857ci(int i10, int i11, int i12) {
        String string;
        if (i10 != Integer.MIN_VALUE) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 1);
            sb2.append(i10);
            sb2.append(WatchConstant.FAT_FS_ROOT);
            string = sb2.toString();
        } else {
            string = "";
        }
        this.f45337a = string;
        this.f45338b = i11;
        this.f45339c = i12;
        this.f45340d = Integer.MIN_VALUE;
        this.f45341e = "";
    }

    /* JADX INFO: renamed from: a */
    public final void m47787a() {
        int i10 = this.f45340d;
        int i11 = i10 == Integer.MIN_VALUE ? this.f45338b : i10 + this.f45339c;
        this.f45340d = i11;
        String str = this.f45337a;
        StringBuilder sb2 = new StringBuilder(str.length() + String.valueOf(i11).length());
        sb2.append(str);
        sb2.append(i11);
        this.f45341e = sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public final int m47788b() {
        m47790d();
        return this.f45340d;
    }

    /* JADX INFO: renamed from: c */
    public final String m47789c() {
        m47790d();
        return this.f45341e;
    }

    /* JADX INFO: renamed from: d */
    public final void m47790d() {
        if (this.f45340d != Integer.MIN_VALUE) {
            return;
        }
        C18248r0.m88772a("generateNewId() must be called before retrieving ids.");
    }
}
