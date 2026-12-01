package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import p359h3.C14136s;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.c2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8841c2 {

    /* JADX INFO: renamed from: a */
    public final Spatializer f45049a;

    /* JADX INFO: renamed from: b */
    public final boolean f45050b;

    /* JADX INFO: renamed from: c */
    public final Handler f45051c;

    /* JADX INFO: renamed from: d */
    public final Spatializer$OnSpatializerStateChangedListener f45052d;

    public C8841c2(Context context, Runnable runnable, Boolean bool) {
        AudioManager audioManagerM55291a = context == null ? null : rs0.m55291a(context);
        if (audioManagerM55291a == null || (bool != null && bool.booleanValue())) {
            this.f45049a = null;
            this.f45050b = false;
            this.f45051c = null;
            this.f45052d = null;
            return;
        }
        Spatializer spatializer = audioManagerM55291a.getSpatializer();
        this.f45049a = spatializer;
        this.f45050b = spatializer.getImmersiveAudioLevel() != 0;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        final Handler handler = new Handler(looperMyLooper);
        this.f45051c = handler;
        C9697z1 c9697z1 = new C9697z1(this, runnable);
        this.f45052d = c9697z1;
        Objects.requireNonNull(handler);
        spatializer.addOnSpatializerStateChangedListener(new Executor() { // from class: com.google.android.gms.internal.ads.a2
            @Override // java.util.concurrent.Executor
            public final /* synthetic */ void execute(Runnable runnable2) {
                handler.post(runnable2);
            }
        }, c9697z1);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m47555a() {
        return this.f45049a != null && this.f45050b && m47557c() && m47558d();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m47556b() {
        return this.f45050b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m47557c() {
        Spatializer spatializer = this.f45049a;
        return spatializer != null && spatializer.isAvailable();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m47558d() {
        Spatializer spatializer = this.f45049a;
        return spatializer != null && spatializer.isEnabled();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m47559e(ja1 ja1Var, lv5 lv5Var) {
        int i10;
        if (!m47555a()) {
            return false;
        }
        String str = lv5Var.f52281p;
        if (Objects.equals(str, "audio/eac3-joc")) {
            i10 = lv5Var.f52256I;
            if (i10 == 16) {
                i10 = 12;
            }
        } else if (Objects.equals(str, "audio/iamf")) {
            i10 = lv5Var.f52256I;
            if (i10 == -1) {
                i10 = 6;
            }
        } else {
            boolean zEquals = Objects.equals(str, "audio/ac4");
            int i11 = lv5Var.f52256I;
            i10 = (zEquals && (i11 == 18 || i11 == 21)) ? 24 : i11;
        }
        int iM52712g = lv5Var.f52257J;
        if (iM52712g == -1 || lv5Var.f52256I != i10) {
            iM52712g = m93.m52712g(i10);
        }
        if (iM52712g == 0) {
            return false;
        }
        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iM52712g);
        int i12 = lv5Var.f52258K;
        if (i12 != -1) {
            channelMask.setSampleRate(i12);
        }
        Spatializer spatializer = this.f45049a;
        spatializer.getClass();
        return C14136s.m74489a(spatializer).canBeSpatialized(ja1Var.m51205a(), channelMask.build());
    }

    /* JADX INFO: renamed from: f */
    public final List m47560f() {
        if (!m47555a()) {
            return m94.m52735r();
        }
        if (Build.VERSION.SDK_INT < 36) {
            return m94.m52736s(252);
        }
        Spatializer spatializer = this.f45049a;
        spatializer.getClass();
        return C14136s.m74489a(spatializer).getSpatializedChannelMasks();
    }

    /* JADX INFO: renamed from: g */
    public final void m47561g() {
        Spatializer$OnSpatializerStateChangedListener spatializer$OnSpatializerStateChangedListener;
        Handler handler;
        Spatializer spatializer = this.f45049a;
        if (spatializer == null || (spatializer$OnSpatializerStateChangedListener = this.f45052d) == null || (handler = this.f45051c) == null) {
            return;
        }
        spatializer.removeOnSpatializerStateChangedListener(spatializer$OnSpatializerStateChangedListener);
        handler.removeCallbacksAndMessages(null);
    }
}
