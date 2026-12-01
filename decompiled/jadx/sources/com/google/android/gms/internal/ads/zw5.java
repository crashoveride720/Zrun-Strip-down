package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;

/* JADX INFO: loaded from: classes4.dex */
public final class zw5 {

    /* JADX INFO: renamed from: a */
    public final int f61340a;

    /* JADX INFO: renamed from: b */
    public MediaCodecInfo[] f61341b;

    public zw5(boolean z10, boolean z11, boolean z12) {
        int i10 = 1;
        if (!z10 && !z11 && !z12) {
            i10 = 0;
        }
        this.f61340a = i10;
    }

    /* JADX INFO: renamed from: a */
    public final int m58820a() {
        m58822c();
        return this.f61341b.length;
    }

    /* JADX INFO: renamed from: b */
    public final MediaCodecInfo m58821b(int i10) {
        m58822c();
        return this.f61341b[i10];
    }

    /* JADX INFO: renamed from: c */
    public final void m58822c() {
        if (this.f61341b == null) {
            this.f61341b = new MediaCodecList(this.f61340a).getCodecInfos();
        }
    }
}
