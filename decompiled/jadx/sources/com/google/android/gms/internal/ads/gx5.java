package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final class gx5 implements iw5 {

    /* JADX INFO: renamed from: a */
    public final MediaCodec f48880a;

    public gx5(MediaCodec mediaCodec) {
        this.f48880a = mediaCodec;
    }

    @Override // com.google.android.gms.internal.ads.iw5
    /* JADX INFO: renamed from: G0 */
    public final void mo50084G0() {
    }

    @Override // com.google.android.gms.internal.ads.iw5
    /* JADX INFO: renamed from: a */
    public final void mo50085a(int i10, int i11, si5 si5Var, long j10, int i12) {
        this.f48880a.queueSecureInputBuffer(i10, 0, si5Var.m55724b(), j10, i12);
    }

    @Override // com.google.android.gms.internal.ads.iw5
    /* JADX INFO: renamed from: b */
    public final void mo50086b(int i10, int i11, int i12, long j10, int i13) {
        this.f48880a.queueInputBuffer(i10, 0, i12, j10, i13);
    }

    @Override // com.google.android.gms.internal.ads.iw5
    /* JADX INFO: renamed from: c */
    public final void mo50087c(Bundle bundle) {
        this.f48880a.setParameters(bundle);
    }

    @Override // com.google.android.gms.internal.ads.iw5
    /* JADX INFO: renamed from: e */
    public final void mo50088e() {
    }

    @Override // com.google.android.gms.internal.ads.iw5
    /* JADX INFO: renamed from: i */
    public final void mo50089i() {
    }

    @Override // com.google.android.gms.internal.ads.iw5
    /* JADX INFO: renamed from: k */
    public final void mo50090k() {
    }
}
