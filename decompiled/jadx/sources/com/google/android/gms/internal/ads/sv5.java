package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class sv5 implements hw5 {

    /* JADX INFO: renamed from: a */
    public final MediaCodec f56657a;

    /* JADX INFO: renamed from: b */
    public final xv5 f56658b;

    /* JADX INFO: renamed from: c */
    public final iw5 f56659c;

    /* JADX INFO: renamed from: d */
    public final dw5 f56660d;

    /* JADX INFO: renamed from: e */
    public boolean f56661e;

    /* JADX INFO: renamed from: f */
    public int f56662f = 0;

    public /* synthetic */ sv5(MediaCodec mediaCodec, HandlerThread handlerThread, iw5 iw5Var, dw5 dw5Var, byte[] bArr) {
        this.f56657a = mediaCodec;
        this.f56658b = new xv5(handlerThread);
        this.f56659c = iw5Var;
        this.f56660d = dw5Var;
    }

    /* JADX INFO: renamed from: r */
    public static String m55890r(int i10, String str) {
        StringBuilder sb2 = new StringBuilder(str);
        if (i10 == 1) {
            sb2.append("Audio");
        } else if (i10 == 2) {
            sb2.append("Video");
        } else {
            sb2.append("Unknown(");
            sb2.append(i10);
            sb2.append(")");
        }
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: D */
    public final void mo49480D(int i10) {
        this.f56657a.setVideoScalingMode(i10);
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: J0 */
    public final void mo49481J0() {
        this.f56659c.mo50089i();
        MediaCodec mediaCodec = this.f56657a;
        mediaCodec.flush();
        this.f56658b.m58005g();
        mediaCodec.start();
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: K0 */
    public final void mo49482K0() {
        dw5 dw5Var;
        dw5 dw5Var2;
        try {
            try {
                if (this.f56662f == 1) {
                    this.f56659c.mo50084G0();
                    this.f56658b.m58000b();
                }
                this.f56662f = 2;
            } finally {
                if (!this.f56661e) {
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 30 && i10 < 33) {
                        this.f56657a.stop();
                    }
                    if (i10 >= 35 && (dw5Var2 = this.f56660d) != null) {
                        dw5Var2.m48416c(this.f56657a);
                    }
                    this.f56657a.release();
                    this.f56661e = true;
                }
            }
        } catch (Throwable th2) {
            if (Build.VERSION.SDK_INT >= 35 && (dw5Var = this.f56660d) != null) {
                dw5Var.m48416c(this.f56657a);
            }
            this.f56657a.release();
            this.f56661e = true;
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: N */
    public final ByteBuffer mo49483N(int i10) {
        return this.f56657a.getOutputBuffer(i10);
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: P0 */
    public final void mo49484P0() {
        this.f56657a.detachOutputSurface();
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: a */
    public final void mo49485a(Bundle bundle) {
        this.f56659c.mo50087c(bundle);
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: b */
    public final void mo49486b(Surface surface) {
        this.f56657a.setOutputSurface(surface);
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: c */
    public final int mo49487c(MediaCodec.BufferInfo bufferInfo) {
        this.f56659c.mo50088e();
        return this.f56658b.m58003e(bufferInfo);
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: d */
    public final ByteBuffer mo49488d(int i10) {
        return this.f56657a.getInputBuffer(i10);
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: e */
    public final MediaFormat mo49489e() {
        return this.f56658b.m58004f();
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: f */
    public final void mo49490f(int i10, int i11, si5 si5Var, long j10, int i12) {
        this.f56659c.mo50085a(i10, 0, si5Var, j10, i12);
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: g */
    public final void mo49491g(int i10, boolean z10) {
        this.f56657a.releaseOutputBuffer(i10, false);
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: h */
    public final void mo49492h(int i10, long j10) {
        this.f56657a.releaseOutputBuffer(i10, j10);
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: i */
    public final int mo49493i() {
        this.f56659c.mo50088e();
        return this.f56658b.m58002d();
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: j */
    public final boolean mo50468j(gw5 gw5Var) {
        this.f56658b.m58006h(gw5Var);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: k */
    public final void mo49494k(int i10, int i11, int i12, long j10, int i13) {
        this.f56659c.mo50086b(i10, 0, i12, j10, i13);
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: l */
    public final void mo50469l(final Runnable runnable) {
        this.f56658b.m58001c(new Runnable() { // from class: com.google.android.gms.internal.ads.nv5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f53536a.m55891n(runnable);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.hw5
    /* JADX INFO: renamed from: m */
    public final void mo49495m(List list) {
        this.f56657a.subscribeToVendorParameters(list);
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ void m55891n(Runnable runnable) {
        this.f56659c.mo50088e();
        this.f56658b.m58001c(runnable);
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ void m55892o(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i10) {
        dw5 dw5Var;
        xv5 xv5Var = this.f56658b;
        MediaCodec mediaCodec = this.f56657a;
        xv5Var.m57999a(mediaCodec);
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, (MediaCrypto) null, i10);
        Trace.endSection();
        this.f56659c.mo50090k();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (dw5Var = this.f56660d) != null) {
            dw5Var.m48415b(mediaCodec);
        }
        this.f56662f = 1;
    }
}
