package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.Objects;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class ut5 implements sr5 {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f58098k = 0;

    /* JADX INFO: renamed from: a */
    public final Context f58099a;

    /* JADX INFO: renamed from: b */
    public final tt5 f58100b;

    /* JADX INFO: renamed from: c */
    public final float f58101c;

    /* JADX INFO: renamed from: d */
    public s72 f58102d;

    /* JADX INFO: renamed from: e */
    public zp1 f58103e;

    /* JADX INFO: renamed from: f */
    public qq5 f58104f;

    /* JADX INFO: renamed from: g */
    public wq5 f58105g;

    /* JADX INFO: renamed from: h */
    public Looper f58106h;

    /* JADX INFO: renamed from: i */
    public Context f58107i;

    /* JADX INFO: renamed from: j */
    public final zt5 f58108j;

    static {
        c74.m47670a(new z64() { // from class: com.google.android.gms.internal.ads.qt5
            @Override // com.google.android.gms.internal.ads.z64
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object mo46013k() {
                int i10 = ut5.f58098k;
                boolean z10 = false;
                if (Build.VERSION.SDK_INT > 37 && Objects.equals(m93.m52728w("persist.audio.compressed_offload_implicit_aac"), SpeechSynthesizer.PARAM_CLOSE_UPLOG)) {
                    z10 = true;
                }
                return new Boolean(z10);
            }
        });
    }

    public /* synthetic */ ut5(st5 st5Var, byte[] bArr) {
        this.f58099a = st5Var.m55841d();
        zt5 zt5VarM55844g = st5Var.m55844g();
        zt5VarM55844g.getClass();
        this.f58108j = zt5VarM55844g;
        this.f58104f = st5Var.m55842e();
        this.f58100b = st5Var.m55841d() != null ? new tt5(this, null) : null;
        this.f58101c = 8.0f;
        this.f58103e = zp1.f61197a;
    }

    /* JADX INFO: renamed from: m */
    public static String m56710m(Looper looper) {
        return looper == null ? "null" : looper.getThread().getName();
    }

    @Override // com.google.android.gms.internal.ads.sr5
    /* JADX INFO: renamed from: a */
    public final nr5 mo55806a(lr5 lr5Var) {
        m56716k(lr5Var);
        zt5 zt5Var = this.f58108j;
        lv5 lv5Var = lr5Var.f52155a;
        ja1 ja1Var = lr5Var.f52156b;
        fr5 fr5VarM58798a = zt5Var.m58798a(lv5Var, ja1Var);
        mr5 mr5Var = new mr5();
        int i10 = 0;
        if (!Objects.equals(lv5Var.f52281p, "audio/raw") ? this.f58104f.m54804f(lv5Var, ja1Var) != null : lv5Var.f52259L == 2) {
            i10 = 2;
        }
        mr5Var.m53090d(i10);
        mr5Var.m53087a(fr5VarM58798a.f47714a);
        mr5Var.m53088b(fr5VarM58798a.f47715b);
        mr5Var.m53089c(fr5VarM58798a.f47716c);
        return mr5Var.m53091e();
    }

    @Override // com.google.android.gms.internal.ads.sr5
    /* JADX INFO: renamed from: b */
    public final rr5 mo55807b(lr5 lr5Var) throws jr5 {
        int i10;
        int iM52714i;
        int iIntValue;
        int i11;
        int iIntValue2;
        m56716k(lr5Var);
        lv5 lv5Var = lr5Var.f52155a;
        String str = lv5Var.f52281p;
        if (Objects.equals(str, "audio/raw")) {
            int i12 = lv5Var.f52259L;
            g64.m49630a(m93.m52710e(i12));
            i10 = lv5Var.f52258K;
            iIntValue2 = m93.m52711f(lv5Var);
            iM52714i = m93.m52714i(i12) * lv5Var.f52256I;
            iIntValue = i12;
            i11 = 0;
        } else {
            i10 = lv5Var.f52258K;
            fr5 fr5Var = fr5.f47713d;
            Pair pairM54804f = this.f58104f.m54804f(lv5Var, lr5Var.f52156b);
            if (pairM54804f == null) {
                throw new jr5("Unable to configure passthrough for: ".concat(String.valueOf(lv5Var)));
            }
            iM52714i = -1;
            iIntValue = ((Integer) pairM54804f.first).intValue();
            i11 = 2;
            iIntValue2 = ((Integer) pairM54804f.second).intValue();
        }
        int i13 = i10;
        int i14 = lv5Var.f52275j;
        if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr") && i14 == -1) {
            i14 = 768000;
        }
        int i15 = i14;
        int iMax = lr5Var.f52160f;
        if (iMax == -1) {
            int i16 = iM52714i;
            int minBufferSize = AudioTrack.getMinBufferSize(i13, iIntValue2, iIntValue);
            g64.m49637h(minBufferSize != -2);
            int i17 = i16 == -1 ? 1 : i16;
            int i18 = i17;
            iMax = (((Math.max(minBufferSize, mu5.m53149a(minBufferSize, iIntValue, i11, i17, i13, i15)) + i18) - 1) / i18) * i18;
        }
        qr5 qr5Var = new qr5();
        qr5Var.m54810b(i13);
        qr5Var.m54811c(iIntValue2);
        qr5Var.m54809a(iIntValue);
        qr5Var.m54813e(iMax);
        qr5Var.m54815g(lr5Var.f52158d);
        qr5Var.m54814f(lr5Var.f52156b);
        qr5Var.m54812d(false);
        qr5Var.m54816h(lr5Var.f52159e);
        return new rr5(qr5Var, null);
    }

    @Override // com.google.android.gms.internal.ads.sr5
    /* JADX INFO: renamed from: c */
    public final void mo55808c(pr5 pr5Var) {
        m56717l();
        if (this.f58102d == null) {
            this.f58102d = new s72(Thread.currentThread());
        }
        this.f58102d.m55556c(pr5Var);
    }

    @Override // com.google.android.gms.internal.ads.sr5
    /* JADX INFO: renamed from: d */
    public final void mo55809d(zp1 zp1Var) {
        this.f58103e = zp1Var;
    }

    /* JADX INFO: renamed from: e */
    public final ot5 m56711e(rr5 rr5Var) throws or5 {
        Context context;
        try {
            int i10 = rr5Var.f55776g;
            int i11 = rr5Var.f55777h;
            Context context2 = null;
            if (i11 != -1 && (context = this.f58099a) != null && Build.VERSION.SDK_INT >= 34) {
                Context context3 = this.f58107i;
                if (context3 == null || context3.getDeviceId() != i11) {
                    this.f58107i = context.createDeviceContext(i11);
                }
                context2 = this.f58107i;
                i10 = 0;
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(rr5Var.f55775f.m51205a()).setAudioFormat(new AudioFormat.Builder().setSampleRate(rr5Var.f55771b).setChannelMask(rr5Var.f55772c).setEncoding(rr5Var.f55770a).build()).setTransferMode(1).setBufferSizeInBytes(rr5Var.f55774e).setSessionId(i10);
            int i12 = Build.VERSION.SDK_INT;
            if (i12 >= 29) {
                sessionId.setOffloadedPlayback(false);
            }
            if (i12 >= 34 && context2 != null) {
                sessionId.setContext(context2);
            }
            AudioTrack audioTrackBuild = sessionId.build();
            if (audioTrackBuild.getState() == 1) {
                return new ot5(audioTrackBuild, rr5Var, this.f58100b, this.f58101c, this.f58103e);
            }
            try {
                audioTrackBuild.release();
            } catch (Exception unused) {
            }
            throw new or5();
        } catch (IllegalArgumentException e10) {
            e = e10;
            throw new or5(e);
        } catch (UnsupportedOperationException e11) {
            e = e11;
            throw new or5(e);
        }
    }

    /* JADX INFO: renamed from: f */
    public final qq5 m56712f() {
        return this.f58104f;
    }

    /* JADX INFO: renamed from: g */
    public final void m56713g(qq5 qq5Var) {
        m56717l();
        qq5 qq5Var2 = this.f58104f;
        if (qq5Var2 == null || qq5Var.equals(qq5Var2)) {
            return;
        }
        this.f58104f = qq5Var;
        s72 s72Var = this.f58102d;
        if (s72Var != null) {
            s72Var.m55558e(-1, new n22() { // from class: com.google.android.gms.internal.ads.pt5
                @Override // com.google.android.gms.internal.ads.n22
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46321a(Object obj) {
                    ((pr5) obj).mo49449k();
                }
            });
            s72Var.m55559f();
        }
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ void m56714h(qq5 qq5Var) {
        this.f58104f = qq5Var;
    }

    @Override // com.google.android.gms.internal.ads.sr5
    /* JADX INFO: renamed from: i */
    public final void mo55810i() {
        s72 s72Var = this.f58102d;
        if (s72Var != null) {
            s72Var.m55560g();
        }
        wq5 wq5Var = this.f58105g;
        if (wq5Var != null) {
            wq5Var.m57539e();
        }
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ wq5 m56715j() {
        return this.f58105g;
    }

    /* JADX INFO: renamed from: k */
    public final void m56716k(lr5 lr5Var) {
        Context context;
        m56717l();
        wq5 wq5Var = this.f58105g;
        if (wq5Var == null && (context = this.f58099a) != null) {
            wq5 wq5Var2 = new wq5(context, new vq5() { // from class: com.google.android.gms.internal.ads.rt5
                @Override // com.google.android.gms.internal.ads.vq5
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo55298a(qq5 qq5Var) {
                    this.f55810a.m56713g(qq5Var);
                }
            }, lr5Var.f52156b, lr5Var.f52157c);
            this.f58105g = wq5Var2;
            this.f58104f = wq5Var2.m57538d();
        } else if (wq5Var != null) {
            AudioDeviceInfo audioDeviceInfo = lr5Var.f52157c;
            if (audioDeviceInfo != null) {
                wq5Var.m57537c(audioDeviceInfo);
            }
            this.f58105g.m57536b(lr5Var.f52156b);
        }
        this.f58104f.getClass();
    }

    /* JADX INFO: renamed from: l */
    public final void m56717l() {
        if (this.f58099a == null) {
            return;
        }
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f58106h;
        boolean z10 = true;
        if (looper != null && looper != looperMyLooper) {
            z10 = false;
        }
        String strM56710m = m56710m(looper);
        String strM56710m2 = m56710m(looperMyLooper);
        if (z10) {
            this.f58106h = looperMyLooper;
        } else {
            C18248r0.m88772a(y64.m58148d("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", strM56710m, strM56710m2));
        }
    }
}
