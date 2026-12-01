package com.google.android.gms.internal.ads;

import android.content.Context;
import p680vd.C19327a0;
import p781zd.InterfaceC21190o1;

/* JADX INFO: loaded from: classes4.dex */
public final class b72 {

    /* JADX INFO: renamed from: a */
    public final Context f44343a;

    /* JADX INFO: renamed from: b */
    public final y62 f44344b;

    /* JADX INFO: renamed from: c */
    public final j22 f44345c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21190o1 f44346d;

    /* JADX INFO: renamed from: e */
    public cl0 f44347e;

    /* JADX INFO: renamed from: f */
    public cl0 f44348f;

    public b72(y62 y62Var, j22 j22Var, Context context, InterfaceC21190o1 interfaceC21190o1) {
        this.f44344b = y62Var;
        this.f44345c = j22Var;
        this.f44343a = context;
        this.f44346d = interfaceC21190o1;
    }

    /* JADX INFO: renamed from: a */
    public final void m46856a() {
        try {
            if (this.f44346d.mo98923b0()) {
                return;
            }
            y62 y62Var = this.f44344b;
            y62Var.m58140a();
            y62Var.m58141b(new a72(this));
        } catch (Exception e10) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43907g6)).booleanValue()) {
                if (this.f44348f == null) {
                    this.f44348f = al0.m46325e(this.f44343a);
                }
                this.f44348f.mo46331b(e10, "InstallReferrerUnsampled.initializeAndReport");
            } else {
                if (this.f44347e == null) {
                    this.f44347e = al0.m46323c(this.f44343a);
                }
                this.f44347e.mo46331b(e10, "InstallReferrer.initializeAndReport");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context m46857b() {
        return this.f44343a;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ y62 m46858c() {
        return this.f44344b;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ j22 m46859d() {
        return this.f44345c;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21190o1 m46860e() {
        return this.f44346d;
    }
}
