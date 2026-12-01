package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class f83 {

    /* JADX INFO: renamed from: a */
    public final j73 f47417a;

    /* JADX INFO: renamed from: b */
    public final c83 f47418b;

    /* JADX INFO: renamed from: c */
    public final f73 f47419c;

    /* JADX INFO: renamed from: e */
    public m83 f47421e;

    /* JADX INFO: renamed from: f */
    public int f47422f = 1;

    /* JADX INFO: renamed from: d */
    public final ArrayDeque f47420d = new ArrayDeque();

    public f83(j73 j73Var, f73 f73Var, c83 c83Var) {
        this.f47417a = j73Var;
        this.f47419c = f73Var;
        this.f47418b = c83Var;
        f73Var.m49090a(new e73() { // from class: com.google.android.gms.internal.ads.e83
            @Override // com.google.android.gms.internal.ads.e73
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ void mo48588k() {
                this.f46815a.m49135c();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m49133a(d83 d83Var) {
        this.f47420d.add(d83Var);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized InterfaceFutureC16850n m49134b(d83 d83Var) {
        this.f47422f = 2;
        if (m49141i()) {
            return null;
        }
        return this.f47421e.m52677b(d83Var);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m49135c() {
        synchronized (this) {
            this.f47422f = 1;
            m49136d();
        }
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ArrayDeque m49137e() {
        return this.f47420d;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m49138f(m83 m83Var) {
        this.f47421e = null;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int m49139g() {
        return this.f47422f;
    }

    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final synchronized void m49136d() {
        d83 d83Var;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44213x7)).booleanValue() && !C19070s.m92446l().m57519t().mo98911L0().m55214i()) {
            this.f47420d.clear();
            return;
        }
        if (m49141i()) {
            while (true) {
                ArrayDeque arrayDeque = this.f47420d;
                if (!arrayDeque.isEmpty()) {
                    d83Var = (d83) arrayDeque.pollFirst();
                    if (d83Var == null || (d83Var.mo48110p() != null && this.f47417a.mo51122c(d83Var.mo48110p()))) {
                        break;
                    }
                }
            }
            m83 m83Var = new m83(this.f47417a, this.f47418b, d83Var);
            this.f47421e = m83Var;
            m83Var.m52676a(new a83(this, d83Var));
        }
    }

    /* JADX INFO: renamed from: i */
    public final synchronized boolean m49141i() {
        return this.f47421e == null;
    }
}
