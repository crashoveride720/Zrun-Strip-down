package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class qv5 implements fw5 {

    /* JADX INFO: renamed from: a */
    public final z64 f55211a;

    /* JADX INFO: renamed from: b */
    public final z64 f55212b;

    /* JADX INFO: renamed from: c */
    public boolean f55213c;

    public qv5(final int i10) {
        z64 z64Var = new z64() { // from class: com.google.android.gms.internal.ads.pv5
            @Override // com.google.android.gms.internal.ads.z64
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object mo46013k() {
                return new HandlerThread(sv5.m55890r(i10, "ExoPlayer:MediaCodecAsyncAdapter:"));
            }
        };
        z64 z64Var2 = new z64() { // from class: com.google.android.gms.internal.ads.ov5
            @Override // com.google.android.gms.internal.ads.z64
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object mo46013k() {
                return new HandlerThread(sv5.m55890r(i10, "ExoPlayer:MediaCodecQueueingThread:"));
            }
        };
        this.f55211a = z64Var;
        this.f55212b = z64Var2;
        this.f55213c = true;
    }

    @Override // com.google.android.gms.internal.ads.fw5
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ hw5 mo49475a(ew5 ew5Var) throws IOException {
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final void m54865b(boolean z10) {
        this.f55213c = z10;
    }

    /* JADX INFO: renamed from: c */
    public final sv5 m54866c(ew5 ew5Var) throws Exception {
        Exception exc;
        MediaCodec mediaCodecCreateByCodecName;
        iw5 gx5Var;
        int i10;
        lw5 lw5Var = ew5Var.f47199a;
        String str = lw5Var.f52309a;
        sv5 sv5Var = null;
        try {
            StringBuilder sb2 = new StringBuilder(str.length() + 12);
            sb2.append("createCodec:");
            sb2.append(str);
            Trace.beginSection(sb2.toString());
            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                if (this.f55213c && Build.VERSION.SDK_INT >= 36) {
                    gx5Var = new gx5(mediaCodecCreateByCodecName);
                    i10 = 4;
                } else {
                    gx5Var = new vv5(mediaCodecCreateByCodecName, (HandlerThread) this.f55212b.mo46013k(), new du1(zp1.f61197a), false);
                    i10 = 0;
                }
                sv5 sv5Var2 = new sv5(mediaCodecCreateByCodecName, (HandlerThread) this.f55211a.mo46013k(), gx5Var, ew5Var.f47204f, null);
                try {
                    Trace.endSection();
                    Surface surface = ew5Var.f47202d;
                    if (surface == null && lw5Var.f52316h && Build.VERSION.SDK_INT >= 35) {
                        i10 |= 8;
                    }
                    sv5Var2.m55892o(ew5Var.f47200b, surface, null, i10);
                    return sv5Var2;
                } catch (Exception e10) {
                    exc = e10;
                    sv5Var = sv5Var2;
                    if (sv5Var != null) {
                        sv5Var.mo49482K0();
                        throw exc;
                    }
                    if (mediaCodecCreateByCodecName == null) {
                        throw exc;
                    }
                    mediaCodecCreateByCodecName.release();
                    throw exc;
                }
            } catch (Exception e11) {
                exc = e11;
            }
        } catch (Exception e12) {
            exc = e12;
            mediaCodecCreateByCodecName = null;
        }
    }
}
