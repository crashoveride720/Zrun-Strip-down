package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Handler;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.x2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9624x2 {

    /* JADX INFO: renamed from: a */
    public final Context f59491a;

    /* JADX INFO: renamed from: b */
    public boolean f59492b;

    /* JADX INFO: renamed from: c */
    public ww5 f59493c = ww5.f59400a;

    /* JADX INFO: renamed from: d */
    public final fw5 f59494d;

    /* JADX INFO: renamed from: e */
    public Handler f59495e;

    /* JADX INFO: renamed from: f */
    public InterfaceC9402r4 f59496f;

    public C9624x2(Context context) {
        this.f59491a = context;
        this.f59494d = new zv5(context, null, null);
    }

    /* JADX INFO: renamed from: a */
    public final C9624x2 m57679a(ww5 ww5Var) {
        this.f59493c = ww5Var;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final C9624x2 m57680b(Handler handler) {
        this.f59495e = handler;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final C9624x2 m57681c(InterfaceC9402r4 interfaceC9402r4) {
        this.f59496f = interfaceC9402r4;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0010  */
    /* JADX INFO: renamed from: d */
    public final C8768a3 m57682d() {
        boolean z10;
        g64.m49637h(!this.f59492b);
        Handler handler = this.f59495e;
        if (handler == null && this.f59496f == null) {
            z10 = true;
        } else {
            z10 = false;
            if (handler != null && this.f59496f != null) {
                z10 = true;
            }
        }
        g64.m49637h(z10);
        this.f59492b = true;
        return new C8768a3(this);
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Context m57683e() {
        return this.f59491a;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ww5 m57684f() {
        return this.f59493c;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ fw5 m57685g() {
        return this.f59494d;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Handler m57686h() {
        return this.f59495e;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ InterfaceC9402r4 m57687i() {
        return this.f59496f;
    }
}
