package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.os.Build;
import android.os.Trace;
import android.view.Surface;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class zv5 implements fw5 {

    /* JADX INFO: renamed from: a */
    public final Context f61323a;

    /* JADX INFO: renamed from: b */
    public boolean f61324b = true;

    public zv5(Context context, z64 z64Var, z64 z64Var2) {
        this.f61323a = context;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0092  */
    @Override // com.google.android.gms.internal.ads.fw5
    /* JADX INFO: renamed from: a */
    public final hw5 mo49475a(ew5 ew5Var) throws Throwable {
        Context context;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31 || ((context = this.f61323a) != null && i10 >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int iM58228f = C9676yh.m58228f(ew5Var.f47201c.f52281p);
            t82.m56034b("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(m93.m52725t(iM58228f)));
            qv5 qv5Var = new qv5(iM58228f);
            qv5Var.m54865b(this.f61324b);
            return qv5Var.m54866c(ew5Var);
        }
        MediaCodec mediaCodec = null;
        try {
            lw5 lw5Var = ew5Var.f47199a;
            String str = lw5Var.f52309a;
            Trace.beginSection("createCodec:".concat(str));
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            Trace.endSection();
            try {
                Trace.beginSection("configureCodec");
                Surface surface = ew5Var.f47202d;
                int i11 = 0;
                if (surface == null && lw5Var.f52316h && i10 >= 35) {
                    i11 = 8;
                }
                mediaCodecCreateByCodecName.configure(ew5Var.f47200b, surface, (MediaCrypto) null, i11);
                Trace.endSection();
                Trace.beginSection("startCodec");
                mediaCodecCreateByCodecName.start();
                Trace.endSection();
                return new fx5(mediaCodecCreateByCodecName, ew5Var.f47204f, null);
            } catch (IOException e10) {
                e = e10;
                mediaCodec = mediaCodecCreateByCodecName;
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
                throw e;
            } catch (RuntimeException e11) {
                e = e11;
                mediaCodec = mediaCodecCreateByCodecName;
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
                throw e;
            }
        } catch (IOException e12) {
            e = e12;
        } catch (RuntimeException e13) {
            e = e13;
        }
    }
}
