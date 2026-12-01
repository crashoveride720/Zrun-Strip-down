package com.google.android.gms.internal.ads;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p515od.EnumC16748c;
import p680vd.C19327a0;
import p781zd.InterfaceC21190o1;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class zd3 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21190o1 f61010a;

    /* JADX INFO: renamed from: c */
    public ScheduledFuture f61012c;

    /* JADX INFO: renamed from: f */
    public final ScheduledExecutorService f61015f;

    /* JADX INFO: renamed from: g */
    public final pe3 f61016g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC18466e f61017h;

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f61011b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d */
    public final Map f61013d = new LinkedHashMap();

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f61014e = new AtomicBoolean(false);

    public zd3(InterfaceC21190o1 interfaceC21190o1, ScheduledExecutorService scheduledExecutorService, pe3 pe3Var, InterfaceC18466e interfaceC18466e) {
        this.f61010a = interfaceC21190o1;
        this.f61015f = scheduledExecutorService;
        this.f61016g = pe3Var;
        this.f61017h = interfaceC18466e;
    }

    /* JADX INFO: renamed from: s */
    public static String m58633s(String str, EnumC16748c enumC16748c) {
        return String.format("%s:%s", str, enumC16748c);
    }

    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final void m58645k(of3 of3Var, int i10) {
        this.f61016g.m54242r(this.f61017h.mo89628b(), of3Var.m53845L(), of3Var.m53847N(), of3Var.m53846M(), of3Var.m53848O(), of3Var.m53849P(), i10, m58642h(), m58652r());
    }

    /* JADX INFO: renamed from: a */
    public final boolean m58635a(of3 of3Var) {
        if (this.f61011b.get() || of3Var.m53849P() != 0 || !of3Var.m53850Q()) {
            return false;
        }
        of3Var.m53834A();
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m58636b(of3 of3Var) {
        int i10 = 1;
        if (of3Var.m53849P() <= 0 && !of3Var.m53852S()) {
            i10 = 0;
        }
        m58639e(of3Var, i10);
    }

    /* JADX INFO: renamed from: c */
    public final void m58637c(of3 of3Var) {
        if (m58654u(of3Var)) {
            return;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43758Y)).booleanValue()) {
            m58653t(of3Var);
            return;
        }
        long jM53858c = of3Var.m53858c();
        if (jM53858c <= 0) {
            m58636b(of3Var);
            return;
        }
        m58653t(of3Var);
        synchronized (this) {
            this.f61012c = this.f61015f.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.yd3
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f60196a.m58643i();
                }
            }, jM53858c, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m58638d(of3 of3Var, boolean z10) {
        this.f61016g.m54245u(this.f61017h.mo89628b(), of3Var.m53846M(), of3Var.m53845L(), of3Var.m53847N(), z10);
        m58643i();
    }

    /* JADX INFO: renamed from: e */
    public final void m58639e(final of3 of3Var, final int i10) {
        if (m58654u(of3Var)) {
            return;
        }
        if (i10 > 0) {
            this.f61015f.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.rd3
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f55564a.m58645k(of3Var, i10);
                }
            });
        }
        if (!m58635a(of3Var)) {
            m58656w(0L);
        } else {
            m58656w(((Long) C19327a0.m93451c().m58502d(b40.f43865e0)).longValue());
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m58640f(String str, EnumC16748c enumC16748c, final of3 of3Var) {
        Map map = this.f61013d;
        String strM58633s = m58633s(str, enumC16748c);
        synchronized (map) {
            if (map.containsKey(strM58633s)) {
                return;
            }
            map.put(strM58633s, of3Var);
            this.f61015f.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.wd3
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f59040a.m58650p(of3Var);
                }
            });
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m58641g(final of3 of3Var) {
        EnumC16748c enumC16748cM53846M = of3Var.m53846M();
        if (enumC16748cM53846M == null) {
            return;
        }
        String strM58633s = m58633s(of3Var.m53845L(), enumC16748cM53846M);
        Map map = this.f61013d;
        synchronized (map) {
            if (map.containsKey(strM58633s)) {
                map.remove(strM58633s);
                final int iM53853T = of3Var.m53853T();
                this.f61015f.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.xd3
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f59695a.m58651q(iM53853T, of3Var);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final int m58642h() {
        m94 m94VarM52742y;
        Map map = this.f61013d;
        synchronized (map) {
            m94VarM52742y = m94.m52742y(map.values());
        }
        int size = m94VarM52742y.size();
        int iM53853T = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iM53853T += ((of3) m94VarM52742y.get(i10)).m53853T();
        }
        return iM53853T;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ void m58644j(of3 of3Var) {
        m58645k(of3Var, 1);
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ void m58650p(of3 of3Var) {
        m58635a(of3Var);
        m58656w(((Long) C19327a0.m93451c().m58502d(b40.f43865e0)).longValue());
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ void m58651q(int i10, of3 of3Var) {
        if (i10 > 0) {
            m58645k(of3Var, i10);
        }
        m58656w(0L);
    }

    /* JADX INFO: renamed from: r */
    public final int m58652r() {
        int iMo98932j0 = this.f61010a.mo98932j0();
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43656S)).booleanValue() && iMo98932j0 > 0) {
            return iMo98932j0;
        }
        return ((Integer) C19327a0.m93451c().m58502d(b40.f43847d0)).intValue();
    }

    /* JADX INFO: renamed from: t */
    public final void m58653t(final of3 of3Var) {
        if (of3Var.m53849P() > 0 || of3Var.m53852S()) {
            this.f61015f.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.pd3
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f54426a.m58644j(of3Var);
                }
            });
        }
        this.f61011b.set(true);
        synchronized (this) {
            try {
                ScheduledFuture scheduledFuture = this.f61012c;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.f61012c = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f61014e.set(true);
    }

    /* JADX INFO: renamed from: u */
    public final boolean m58654u(of3 of3Var) {
        boolean z10;
        EnumC16748c enumC16748cM53846M = of3Var.m53846M();
        if (enumC16748cM53846M == null) {
            return true;
        }
        Map map = this.f61013d;
        synchronized (map) {
            z10 = !map.containsKey(m58633s(of3Var.m53845L(), enumC16748cM53846M));
        }
        return z10;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m58655v() {
        m94 m94VarM52742y;
        Map map = this.f61013d;
        synchronized (map) {
            m94VarM52742y = m94.m52742y(map.values());
        }
        int size = m94VarM52742y.size();
        for (int i10 = 0; i10 < size; i10++) {
            of3 of3Var = (of3) m94VarM52742y.get(i10);
            if (of3Var.m53849P() == 0 && of3Var.m53850Q()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public final void m58656w(long j10) {
        if (this.f61014e.compareAndSet(false, true)) {
            synchronized (this) {
                ScheduledExecutorService scheduledExecutorService = this.f61015f;
                try {
                    if (j10 > 0) {
                        this.f61012c = scheduledExecutorService.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.td3
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.f56959a.m58647m();
                            }
                        }, j10, TimeUnit.MILLISECONDS);
                    } else {
                        scheduledExecutorService.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.sd3
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.f56390a.m58646l();
                            }
                        });
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void m58649o() {
        of3 of3Var;
        m94 m94VarM52742y;
        if (this.f61011b.get()) {
            return;
        }
        synchronized (this) {
            of3Var = null;
            this.f61012c = null;
        }
        int iM58652r = m58652r();
        if (m58642h() < iM58652r || m58655v()) {
            Map map = this.f61013d;
            synchronized (map) {
                m94VarM52742y = m94.m52742y(map.values());
            }
            int size = m94VarM52742y.size();
            double d10 = Double.MAX_VALUE;
            for (int i10 = 0; i10 < size; i10++) {
                of3 of3Var2 = (of3) m94VarM52742y.get(i10);
                if (of3Var2.m53850Q()) {
                    double dM53849P = ((double) of3Var2.m53849P()) / ((double) of3Var2.m53848O());
                    if (dM53849P < d10) {
                        d10 = dM53849P;
                    }
                    if (dM53849P < d10) {
                        of3Var = of3Var2;
                    }
                }
            }
            if (of3Var != null) {
                of3Var.m53834A();
                if (of3Var.m53849P() > 0) {
                    this.f61016g.m54241q(this.f61017h.mo89628b(), of3Var.m53845L(), of3Var.m53847N(), of3Var.m53846M(), of3Var.m53848O(), of3Var.m53849P(), m58642h(), iM58652r);
                }
            }
            if (m58642h() >= iM58652r) {
                m58659z();
            }
            if (m58642h() < iM58652r || m58655v()) {
                if (m58655v()) {
                    this.f61015f.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.ud3
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f57896a.m58648n();
                        }
                    });
                    return;
                }
                synchronized (this) {
                    this.f61012c = this.f61015f.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.vd3
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f58424a.m58649o();
                        }
                    }, ((Long) C19327a0.m93451c().m58502d(b40.f43883f0)).longValue(), TimeUnit.MILLISECONDS);
                }
                return;
            }
        } else {
            m58659z();
        }
        this.f61014e.set(false);
    }

    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final void m58643i() {
        this.f61011b.set(false);
        m58649o();
    }

    /* JADX INFO: renamed from: z */
    public final void m58659z() {
        int size;
        Map map = this.f61013d;
        synchronized (map) {
            size = map.size();
        }
        this.f61016g.m54243s(this.f61017h.mo89628b(), m58652r(), size);
    }
}
