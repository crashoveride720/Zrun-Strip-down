package com.google.android.gms.internal.ads;

import android.media.MediaCodec;

/* JADX INFO: loaded from: classes4.dex */
public final class ri5 {

    /* JADX INFO: renamed from: a */
    public final MediaCodec.CryptoInfo f55638a;

    /* JADX INFO: renamed from: b */
    public final MediaCodec.CryptoInfo.Pattern f55639b = new MediaCodec.CryptoInfo.Pattern(0, 0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m55130a(int i10, int i11) {
        MediaCodec.CryptoInfo.Pattern pattern = this.f55639b;
        pattern.set(i10, i11);
        this.f55638a.setPattern(pattern);
    }
}
