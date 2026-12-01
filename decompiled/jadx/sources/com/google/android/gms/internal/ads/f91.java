package com.google.android.gms.internal.ads;

import java.util.List;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public class f91 implements ti2 {

    /* JADX INFO: renamed from: a */
    public final l53 f47425a;

    /* JADX INFO: renamed from: b */
    public final z43 f47426b;

    /* JADX INFO: renamed from: c */
    public final rf1 f47427c;

    /* JADX INFO: renamed from: d */
    public final eg1 f47428d;

    /* JADX INFO: renamed from: e */
    public final l23 f47429e;

    /* JADX INFO: renamed from: f */
    public final je1 f47430f;

    /* JADX INFO: renamed from: g */
    public final mj1 f47431g;

    /* JADX INFO: renamed from: h */
    public final ig1 f47432h;

    /* JADX INFO: renamed from: i */
    public final um1 f47433i;

    /* JADX INFO: renamed from: j */
    public final kd1 f47434j;

    /* JADX INFO: renamed from: k */
    public final n32 f47435k;

    public f91(e91 e91Var) {
        this.f47425a = e91Var.m48626a();
        this.f47426b = e91Var.m48627b();
        this.f47427c = e91Var.m48628c();
        this.f47428d = e91Var.m48629d();
        this.f47429e = e91Var.m48630e();
        this.f47430f = e91Var.m48631f();
        this.f47431g = e91Var.m48632g();
        this.f47432h = e91Var.m48633h();
        this.f47433i = e91Var.m48634i();
        this.f47434j = e91Var.m48635j();
        this.f47435k = e91Var.m48636k();
    }

    @Override // com.google.android.gms.internal.ads.ti2
    /* JADX INFO: renamed from: M0 */
    public final void mo49144M0() {
        this.f47433i.mo48540L0();
    }

    /* JADX INFO: renamed from: a */
    public void mo46531a() {
        this.f47427c.m55113u1(null);
    }

    /* JADX INFO: renamed from: b */
    public void mo46533b() {
        this.f47428d.mo46416e();
        this.f47432h.mo49608k0(this);
    }

    /* JADX INFO: renamed from: c */
    public final rf1 m49145c() {
        return this.f47427c;
    }

    /* JADX INFO: renamed from: d */
    public final je1 m49146d() {
        return this.f47430f;
    }

    /* JADX INFO: renamed from: e */
    public final kd1 m49147e() {
        return this.f47434j;
    }

    /* JADX INFO: renamed from: f */
    public final l23 m49148f() {
        return this.f47429e;
    }

    /* JADX INFO: renamed from: g */
    public final ki1 m49149g() {
        return this.f47431g.m52852a();
    }

    /* JADX INFO: renamed from: h */
    public final l53 m49150h() {
        return this.f47425a;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m49151i() {
        return this.f47426b.f60774q0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public final void m49152j() {
        n32 n32Var;
        List list = this.f47426b.f60708C0;
        if (list == null || list.isEmpty() || (n32Var = this.f47435k) == null) {
            return;
        }
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43767Y8)).booleanValue() || list.isEmpty()) {
            return;
        }
        dc4 dc4VarListIterator = ((m94) list).listIterator(0);
        while (dc4VarListIterator.hasNext()) {
            p32 p32Var = (p32) dc4VarListIterator.next();
            for (int i10 : p32Var.f54197b) {
                if (i10 == 1) {
                    n32Var.m53257a(p32Var.f54196a, 1, C19070s.m92449o().mo89628b());
                    break;
                }
            }
        }
    }
}
