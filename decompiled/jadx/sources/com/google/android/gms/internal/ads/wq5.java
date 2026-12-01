package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class wq5 {

    /* JADX INFO: renamed from: a */
    public final Context f59243a;

    /* JADX INFO: renamed from: b */
    public final vq5 f59244b;

    /* JADX INFO: renamed from: c */
    public final Handler f59245c;

    /* JADX INFO: renamed from: d */
    public final sq5 f59246d;

    /* JADX INFO: renamed from: e */
    public final BroadcastReceiver f59247e;

    /* JADX INFO: renamed from: f */
    public final tq5 f59248f;

    /* JADX INFO: renamed from: g */
    public C8841c2 f59249g;

    /* JADX INFO: renamed from: h */
    public qq5 f59250h;

    /* JADX INFO: renamed from: i */
    public AudioDeviceInfo f59251i;

    /* JADX INFO: renamed from: j */
    public ja1 f59252j;

    /* JADX INFO: renamed from: k */
    public boolean f59253k;

    /* JADX WARN: Multi-variable type inference failed */
    public wq5(Context context, vq5 vq5Var, ja1 ja1Var, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.f59243a = applicationContext;
        this.f59244b = vq5Var;
        this.f59252j = ja1Var;
        this.f59251i = audioDeviceInfo;
        Handler handler = new Handler(m93.m52685F(), null);
        this.f59245c = handler;
        this.f59246d = new sq5(this, null);
        this.f59247e = new uq5(this, 0 == true ? 1 : 0);
        Uri uriM54799c = qq5.m54799c();
        this.f59248f = uriM54799c != null ? new tq5(this, handler, applicationContext.getContentResolver(), uriM54799c) : null;
    }

    /* JADX INFO: renamed from: a */
    public final void m57535a(qq5 qq5Var) {
        m57542h(qq5Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m57536b(ja1 ja1Var) {
        if (Objects.equals(ja1Var, this.f59252j)) {
            return;
        }
        this.f59252j = ja1Var;
        m57542h(qq5.m54797a(this.f59243a, ja1Var, this.f59251i, m57541g()));
    }

    /* JADX INFO: renamed from: c */
    public final void m57537c(AudioDeviceInfo audioDeviceInfo) {
        if (Objects.equals(audioDeviceInfo, this.f59251i)) {
            return;
        }
        this.f59251i = audioDeviceInfo;
        m57542h(qq5.m54797a(this.f59243a, this.f59252j, audioDeviceInfo, m57541g()));
    }

    /* JADX INFO: renamed from: d */
    public final qq5 m57538d() {
        if (this.f59253k) {
            qq5 qq5Var = this.f59250h;
            qq5Var.getClass();
            return qq5Var;
        }
        this.f59253k = true;
        tq5 tq5Var = this.f59248f;
        if (tq5Var != null) {
            tq5Var.m56324a();
        }
        Context context = this.f59243a;
        sq5 sq5Var = this.f59246d;
        Handler handler = this.f59245c;
        rs0.m55291a(context).registerAudioDeviceCallback(sq5Var, handler);
        if (Build.VERSION.SDK_INT >= 32 && this.f59249g == null) {
            this.f59249g = new C8841c2(context, new Runnable() { // from class: com.google.android.gms.internal.ads.rq5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f55762a.m57540f();
                }
            }, Boolean.valueOf(m93.m52723r(context)));
        }
        qq5 qq5VarM54798b = qq5.m54798b(context, context.registerReceiver(this.f59247e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), this.f59252j, this.f59251i, m57541g());
        this.f59250h = qq5VarM54798b;
        return qq5VarM54798b;
    }

    /* JADX INFO: renamed from: e */
    public final void m57539e() {
        C8841c2 c8841c2;
        if (this.f59253k) {
            this.f59250h = null;
            Context context = this.f59243a;
            rs0.m55291a(context).unregisterAudioDeviceCallback(this.f59246d);
            if (Build.VERSION.SDK_INT >= 32 && (c8841c2 = this.f59249g) != null) {
                c8841c2.m47561g();
                this.f59249g = null;
            }
            context.unregisterReceiver(this.f59247e);
            tq5 tq5Var = this.f59248f;
            if (tq5Var != null) {
                tq5Var.m56325b();
            }
            this.f59253k = false;
        }
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ AudioDeviceInfo m57544j() {
        return this.f59251i;
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m57545k(AudioDeviceInfo audioDeviceInfo) {
        this.f59251i = null;
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ja1 m57546l() {
        return this.f59252j;
    }

    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final List m57541g() {
        C8841c2 c8841c2;
        return (Build.VERSION.SDK_INT < 32 || (c8841c2 = this.f59249g) == null) ? m94.m52735r() : c8841c2.m47560f();
    }

    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final void m57542h(qq5 qq5Var) {
        if (!this.f59253k || qq5Var.equals(this.f59250h)) {
            return;
        }
        this.f59250h = qq5Var;
        this.f59244b.mo55298a(qq5Var);
    }

    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void m57543i() {
        m57542h(qq5.m54797a(this.f59243a, this.f59252j, this.f59251i, m57541g()));
    }
}
