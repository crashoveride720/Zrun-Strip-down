package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class fx5 implements hw5 {

    /* JADX INFO: renamed from: a */
    public final MediaCodec f47785a;

    /* JADX INFO: renamed from: b */
    public final dw5 f47786b;

    public /* synthetic */ fx5(MediaCodec mediaCodec, dw5 dw5Var, byte[] bArr) {
        this.f47785a = mediaCodec;
        this.f47786b = dw5Var;
        if (Build.VERSION.SDK_INT < 35 || dw5Var == null) {
            return;
        }
        dw5Var.m48415b(mediaCodec);
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: D */
    public final void mo49480D(int i10) {
        this.f47785a.setVideoScalingMode(i10);
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: J0 */
    public final void mo49481J0() {
        this.f47785a.flush();
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: K0 */
    public final void mo49482K0() {
        dw5 dw5Var;
        try {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30 && i10 < 33) {
                this.f47785a.stop();
            }
            if (i10 >= 35 && this.f47786b != null) {
            }
        } finally {
            if (Build.VERSION.SDK_INT >= 35 && (dw5Var = this.f47786b) != null) {
                dw5Var.m48416c(this.f47785a);
            }
            this.f47785a.release();
        }
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: N */
    public final ByteBuffer mo49483N(int i10) {
        return this.f47785a.getOutputBuffer(i10);
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: P0 */
    public final void mo49484P0() {
        this.f47785a.detachOutputSurface();
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: a */
    public final void mo49485a(Bundle bundle) {
        this.f47785a.setParameters(bundle);
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: b */
    public final void mo49486b(Surface surface) {
        this.f47785a.setOutputSurface(surface);
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: c */
    public final int mo49487c(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f47785a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: d */
    public final ByteBuffer mo49488d(int i10) {
        return this.f47785a.getInputBuffer(i10);
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: e */
    public final MediaFormat mo49489e() {
        return this.f47785a.getOutputFormat();
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: f */
    public final void mo49490f(int i10, int i11, si5 si5Var, long j10, int i12) {
        this.f47785a.queueSecureInputBuffer(i10, 0, si5Var.m55724b(), j10, i12);
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: g */
    public final void mo49491g(int i10, boolean z10) {
        this.f47785a.releaseOutputBuffer(i10, false);
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: h */
    public final void mo49492h(int i10, long j10) {
        this.f47785a.releaseOutputBuffer(i10, j10);
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: i */
    public final int mo49493i() {
        return this.f47785a.dequeueInputBuffer(0L);
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: k */
    public final void mo49494k(int i10, int i11, int i12, long j10, int i13) {
        this.f47785a.queueInputBuffer(i10, 0, i12, j10, i13);
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: m */
    public final void mo49495m(List list) {
        this.f47785a.subscribeToVendorParameters(list);
    }
}
