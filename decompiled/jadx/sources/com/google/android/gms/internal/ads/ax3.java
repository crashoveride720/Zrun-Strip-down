package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.View;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class ax3 implements fs3 {

    /* JADX INFO: renamed from: a */
    public final lh5 f43094a;

    /* JADX INFO: renamed from: b */
    public final lh5 f43095b;

    /* JADX INFO: renamed from: c */
    public final lh5 f43096c;

    /* JADX INFO: renamed from: d */
    public final boolean f43097d;

    /* JADX INFO: renamed from: e */
    public final long f43098e;

    /* JADX INFO: renamed from: f */
    public final boolean f43099f;

    /* JADX INFO: renamed from: g */
    public final boolean f43100g;

    public ax3(lh5 lh5Var, lh5 lh5Var2, lh5 lh5Var3, boolean z10, long j10, boolean z11, boolean z12) {
        this.f43094a = lh5Var;
        this.f43095b = lh5Var2;
        this.f43096c = lh5Var3;
        this.f43097d = z10;
        this.f43098e = j10;
        this.f43099f = z11;
        this.f43100g = z12;
    }

    @Override // com.google.android.gms.internal.ads.fs3
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n mo46668a(Context context) {
        return ((gy3) this.f43095b.m52294p()).mo50101a(context);
    }

    @Override // com.google.android.gms.internal.ads.fs3
    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n mo46669b(Context context, String str, View view, Activity activity) {
        return ((gy3) this.f43095b.m52294p()).mo50102b(context, null, view, activity);
    }

    @Override // com.google.android.gms.internal.ads.fs3
    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC16850n mo46670c(Context context, String str, View view, Activity activity) {
        return ((gy3) this.f43095b.m52294p()).mo50103c(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.fs3
    /* JADX INFO: renamed from: d */
    public final void mo46671d(InputEvent inputEvent) {
        ((gy3) this.f43095b.m52294p()).mo50104d(inputEvent);
    }

    @Override // com.google.android.gms.internal.ads.fs3
    /* JADX INFO: renamed from: e */
    public final int mo46672e() {
        return ((gy3) this.f43095b.m52294p()).mo50105e();
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceFutureC16850n m46673f(Boolean bool) {
        return ((gy3) this.f43095b.m52294p()).mo50107p();
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceFutureC16850n m46674g(Boolean bool) {
        return ((gy3) this.f43095b.m52294p()).mo50107p();
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ void m46675h() {
        ((sx3) this.f43094a.m52294p()).m55910a(this.f43098e);
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ InterfaceFutureC16850n m46676i(rx3 rx3Var) {
        return ((h04) this.f43096c.m52294p()).mo50139k();
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceFutureC16850n m46677j(Boolean bool) {
        return ((gy3) this.f43095b.m52294p()).mo50107p();
    }

    @Override // com.google.android.gms.internal.ads.fs3
    /* JADX INFO: renamed from: k */
    public final String mo46678k() {
        return ((gy3) this.f43095b.m52294p()).mo50106k();
    }

    @Override // com.google.android.gms.internal.ads.fs3
    /* JADX INFO: renamed from: p */
    public final InterfaceFutureC16850n mo46679p() {
        if (((gy3) this.f43095b.m52294p()).mo50105e() == 4 && this.f43099f && this.f43100g) {
            return (ze4) jf4.m51327j((ze4) jf4.m51324g(ze4.m58686C(((h04) this.f43096c.m52294p()).mo50139k()), Throwable.class, new x54() { // from class: com.google.android.gms.internal.ads.zw3
                @Override // com.google.android.gms.internal.ads.x54
                public final /* synthetic */ Object apply(Object obj) {
                    return Boolean.FALSE;
                }
            }, ag4.m46226a()), new pe4() { // from class: com.google.android.gms.internal.ads.rw3
                @Override // com.google.android.gms.internal.ads.pe4
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                    return this.f55860a.m46673f((Boolean) obj);
                }
            }, ag4.m46226a());
        }
        if (this.f43097d) {
            return (ze4) jf4.m51327j((ze4) jf4.m51327j((ze4) jf4.m51324g(ze4.m58686C(((sx3) this.f43094a.m52294p()).m55911b()), Throwable.class, new x54() { // from class: com.google.android.gms.internal.ads.vw3
                @Override // com.google.android.gms.internal.ads.x54
                public final /* synthetic */ Object apply(Object obj) {
                    return rx3.RESULT_UNKNOWN;
                }
            }, ag4.m46226a()), new pe4() { // from class: com.google.android.gms.internal.ads.ww3
                @Override // com.google.android.gms.internal.ads.pe4
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                    return this.f59399a.m46676i((rx3) obj);
                }
            }, ag4.m46226a()), new pe4() { // from class: com.google.android.gms.internal.ads.yw3
                @Override // com.google.android.gms.internal.ads.pe4
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                    return this.f60589a.m46677j((Boolean) obj);
                }
            }, ag4.m46226a());
        }
        ze4 ze4Var = (ze4) jf4.m51327j((ze4) jf4.m51324g(ze4.m58686C(((h04) this.f43096c.m52294p()).mo50139k()), Throwable.class, new x54() { // from class: com.google.android.gms.internal.ads.sw3
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return Boolean.FALSE;
            }
        }, ag4.m46226a()), new pe4() { // from class: com.google.android.gms.internal.ads.tw3
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f57435a.m46674g((Boolean) obj);
            }
        }, ag4.m46226a());
        ze4Var.mo245e(new Runnable() { // from class: com.google.android.gms.internal.ads.uw3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f58149a.m46675h();
            }
        }, ag4.m46226a());
        return ze4Var;
    }
}
