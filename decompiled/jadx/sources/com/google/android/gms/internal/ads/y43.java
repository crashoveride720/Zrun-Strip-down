package com.google.android.gms.internal.ads;

import com.umeng.ccg.C11902a;
import p680vd.C19327a0;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class y43 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18466e f60090a;

    /* JADX INFO: renamed from: b */
    public final j22 f60091b;

    /* JADX INFO: renamed from: c */
    public final Object f60092c = new Object();

    /* JADX INFO: renamed from: e */
    public volatile int f60094e = 1;

    /* JADX INFO: renamed from: d */
    public volatile long f60093d = 0;

    public y43(InterfaceC18466e interfaceC18466e, j22 j22Var) {
        this.f60090a = interfaceC18466e;
        this.f60091b = j22Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m58126a(boolean z10) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43916gf)).booleanValue()) {
            i22 i22VarM51083a = this.f60091b.m51083a();
            i22VarM51083a.m50570c(C11902a.f67838w, "mbs_state");
            i22VarM51083a.m50570c("mbs_state", true != z10 ? "0" : "1");
            i22VarM51083a.m50571d();
        }
        if (z10) {
            m58131f(1, 2);
        } else {
            m58131f(2, 1);
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m58127b() {
        boolean z10;
        synchronized (this.f60092c) {
            m58130e();
            z10 = this.f60094e == 2;
        }
        return z10;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m58128c() {
        boolean z10;
        synchronized (this.f60092c) {
            m58130e();
            z10 = this.f60094e == 3;
        }
        return z10;
    }

    /* JADX INFO: renamed from: d */
    public final void m58129d() {
        m58131f(2, 3);
    }

    /* JADX INFO: renamed from: e */
    public final void m58130e() {
        long jMo89628b = this.f60090a.mo89628b();
        synchronized (this.f60092c) {
            try {
                if (this.f60094e == 3) {
                    if (this.f60093d + ((Long) C19327a0.m93451c().m58502d(b40.f43926h7)).longValue() <= jMo89628b) {
                        this.f60094e = 1;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m58131f(int i10, int i11) {
        m58130e();
        Object obj = this.f60092c;
        long jMo89628b = this.f60090a.mo89628b();
        synchronized (obj) {
            try {
                if (this.f60094e != i10) {
                    return;
                }
                this.f60094e = i11;
                if (this.f60094e == 3) {
                    this.f60093d = jMo89628b;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
