package com.google.android.gms.internal.ads;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.View;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class f24 implements t14, qr3 {

    /* JADX INFO: renamed from: a */
    public final Context f47303a;

    /* JADX INFO: renamed from: b */
    public final a34 f47304b;

    /* JADX INFO: renamed from: c */
    public final tf4 f47305c;

    /* JADX INFO: renamed from: d */
    public final np3 f47306d;

    /* JADX INFO: renamed from: f */
    public final yq3 f47308f;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f47307e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g */
    public InterfaceFutureC16850n f47309g = jf4.m51318a(null);

    public f24(Context context, a34 a34Var, tf4 tf4Var, np3 np3Var, a24 a24Var, yq3 yq3Var) {
        this.f47303a = context;
        this.f47304b = a34Var;
        this.f47305c = tf4Var;
        this.f47306d = np3Var;
        this.f47308f = yq3Var;
    }

    @Override // com.google.android.gms.internal.ads.t14
    /* JADX INFO: renamed from: a */
    public final void mo49039a(Map map) {
        map.put("gs", this.f47309g);
    }

    @Override // com.google.android.gms.internal.ads.t14
    /* JADX INFO: renamed from: b */
    public final void mo49040b(Map map) {
        map.put("gs", this.f47309g);
    }

    @Override // com.google.android.gms.internal.ads.t14
    /* JADX INFO: renamed from: c */
    public final void mo49041c(Map map, Context context, View view) {
        map.put("gs", this.f47309g);
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m49042d(gg4 gg4Var) {
        m49045g(1, 0L, gg4Var);
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m49043e(final gg4 gg4Var, final int i10, final long j10) {
        this.f47305c.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.d24
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f45684a.m49044f(gg4Var, i10, j10);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m49044f(gg4 gg4Var, int i10, long j10) {
        try {
            Context context = this.f47303a;
            C9572vp c9572vpM47819a = ck3.m47819a(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
            if (c9572vpM47819a != null && (!c9572vpM47819a.m57071F0() || c9572vpM47819a.m57097f1() != PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID)) {
                gg4Var.mo49719k(c9572vpM47819a);
                return;
            }
        } catch (Throwable unused) {
        }
        if (i10 < 3) {
            m49045g(i10 + 1, i10 == 1 ? 100L : j10 + j10, gg4Var);
        } else {
            gg4Var.mo49719k(null);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m49045g(final int i10, final long j10, final gg4 gg4Var) {
        Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.b24
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f43317a.m49043e(gg4Var, i10, j10);
            }
        };
        if (j10 > 0) {
            this.f47308f.mo46496a(runnable, j10);
        } else {
            runnable.run();
        }
    }

    @Override // com.google.android.gms.internal.ads.qr3
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46564k() {
        if (!this.f47307e.getAndSet(true) && this.f47306d.m53545C0()) {
            final gg4 gg4VarM49718C = gg4.m49718C();
            this.f47309g = gg4VarM49718C;
            this.f47304b.m46010f(53, new Runnable() { // from class: com.google.android.gms.internal.ads.e24
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f46704a.m49042d(gg4VarM49718C);
                }
            });
            return jf4.m51319b();
        }
        return jf4.m51319b();
    }
}
