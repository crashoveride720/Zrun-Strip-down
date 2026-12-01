package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class i43 implements m12 {

    /* JADX INFO: renamed from: b */
    public static final List f49747b = new ArrayList(50);

    /* JADX INFO: renamed from: a */
    public final Handler f49748a;

    public i43(Handler handler) {
        this.f49748a = handler;
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m50582n(h33 h33Var) {
        List list = f49747b;
        synchronized (list) {
            try {
                if (list.size() < 50) {
                    list.add(h33Var);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public static h33 m50583o() {
        h33 h33Var;
        List list = f49747b;
        synchronized (list) {
            try {
                h33Var = list.isEmpty() ? new h33(null) : (h33) list.remove(list.size() - 1);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return h33Var;
    }

    @Override // com.google.android.gms.internal.ads.m12
    /* JADX INFO: renamed from: S0 */
    public final void mo50584S0(int i10) {
        this.f49748a.removeMessages(i10);
    }

    @Override // com.google.android.gms.internal.ads.m12
    /* JADX INFO: renamed from: a */
    public final k02 mo50585a(int i10, int i11, int i12) {
        Handler handler = this.f49748a;
        h33 h33VarM50583o = m50583o();
        h33VarM50583o.m50156a(handler.obtainMessage(i10, i11, i12), this);
        return h33VarM50583o;
    }

    @Override // com.google.android.gms.internal.ads.m12
    /* JADX INFO: renamed from: b */
    public final boolean mo50586b(int i10) {
        return this.f49748a.hasMessages(i10);
    }

    @Override // com.google.android.gms.internal.ads.m12
    /* JADX INFO: renamed from: c */
    public final k02 mo50587c(int i10) {
        Handler handler = this.f49748a;
        h33 h33VarM50583o = m50583o();
        h33VarM50583o.m50156a(handler.obtainMessage(i10), this);
        return h33VarM50583o;
    }

    @Override // com.google.android.gms.internal.ads.m12
    /* JADX INFO: renamed from: d */
    public final boolean mo50588d(int i10) {
        return this.f49748a.sendEmptyMessage(i10);
    }

    @Override // com.google.android.gms.internal.ads.m12
    /* JADX INFO: renamed from: e */
    public final void mo50589e(Object obj) {
        this.f49748a.removeCallbacksAndMessages(null);
    }

    @Override // com.google.android.gms.internal.ads.m12
    /* JADX INFO: renamed from: f */
    public final boolean mo50590f(k02 k02Var) {
        return ((h33) k02Var).m50157b(this.f49748a);
    }

    @Override // com.google.android.gms.internal.ads.m12
    /* JADX INFO: renamed from: g */
    public final boolean mo50591g(int i10, long j10) {
        return this.f49748a.sendEmptyMessageAtTime(2, j10);
    }

    @Override // com.google.android.gms.internal.ads.m12
    /* JADX INFO: renamed from: h */
    public final boolean mo50592h(int i10, int i11) {
        return this.f49748a.sendEmptyMessageDelayed(i10, i11);
    }

    @Override // com.google.android.gms.internal.ads.m12
    /* JADX INFO: renamed from: i */
    public final boolean mo50593i(Runnable runnable) {
        return this.f49748a.post(runnable);
    }

    @Override // com.google.android.gms.internal.ads.m12
    /* JADX INFO: renamed from: j */
    public final k02 mo50594j(int i10, Object obj) {
        Handler handler = this.f49748a;
        h33 h33VarM50583o = m50583o();
        h33VarM50583o.m50156a(handler.obtainMessage(i10, obj), this);
        return h33VarM50583o;
    }

    @Override // com.google.android.gms.internal.ads.m12
    /* JADX INFO: renamed from: k */
    public final Looper mo50595k() {
        return this.f49748a.getLooper();
    }

    @Override // com.google.android.gms.internal.ads.m12
    /* JADX INFO: renamed from: l */
    public final boolean mo50596l(Runnable runnable, long j10) {
        return this.f49748a.postDelayed(runnable, 1000L);
    }

    @Override // com.google.android.gms.internal.ads.m12
    /* JADX INFO: renamed from: m */
    public final k02 mo50597m(int i10, int i11, int i12, Object obj) {
        Handler handler = this.f49748a;
        h33 h33VarM50583o = m50583o();
        h33VarM50583o.m50156a(handler.obtainMessage(31, 0, 0, obj), this);
        return h33VarM50583o;
    }
}
