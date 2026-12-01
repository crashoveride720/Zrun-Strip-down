package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes4.dex */
public final class e03 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9425rr f46531a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC9161kp f46532b;

    /* JADX INFO: renamed from: c */
    public final vt2 f46533c;

    /* JADX INFO: renamed from: d */
    public final C9539ut f46534d = new C9539ut();

    /* JADX INFO: renamed from: e */
    public final m12 f46535e;

    /* JADX INFO: renamed from: f */
    public final xu2 f46536f;

    /* JADX INFO: renamed from: g */
    public final bx2 f46537g;

    /* JADX INFO: renamed from: h */
    public final cy2 f46538h;

    /* JADX INFO: renamed from: i */
    public final dz2 f46539i;

    public e03(InterfaceC9425rr interfaceC9425rr, vt2 vt2Var, zp1 zp1Var, int i10, int i11, int i12, int i13) {
        this.f46531a = interfaceC9425rr;
        this.f46533c = vt2Var;
        this.f46535e = zp1Var.mo49555a(interfaceC9425rr.mo52914j(), new Handler.Callback() { // from class: com.google.android.gms.internal.ads.bw2
            @Override // android.os.Handler.Callback
            public final /* synthetic */ boolean handleMessage(Message message) {
                return this.f44756a.m48462b(message);
            }
        });
        this.f46536f = new xu2(this, i10);
        this.f46537g = new bx2(this, i11);
        this.f46538h = new cy2(this, i12);
        this.f46539i = new dz2(this, i13);
        us2 us2Var = new us2(this);
        this.f46532b = us2Var;
        interfaceC9425rr.mo52869F(us2Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m48461a() {
        this.f46535e.mo50589e(null);
        this.f46531a.mo52868E(this.f46532b);
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean m48462b(Message message) {
        int i10 = message.what;
        if (i10 == 1) {
            this.f46536f.m57982a();
            return true;
        }
        if (i10 == 2) {
            this.f46537g.m47387a();
            return true;
        }
        if (i10 == 3) {
            this.f46538h.m47982a();
            return true;
        }
        if (i10 != 4) {
            return false;
        }
        this.f46539i.m48447a();
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m48463c() {
        this.f46536f.m57982a();
        this.f46537g.m47387a();
        this.f46538h.m47982a();
        this.f46539i.m48447a();
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC9425rr m48464d() {
        return this.f46531a;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ vt2 m48465e() {
        return this.f46533c;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C9539ut m48466f() {
        return this.f46534d;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ m12 m48467g() {
        return this.f46535e;
    }
}
