package com.google.android.gms.internal.ads;

import android.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public final class dq5 implements mq5 {

    /* JADX INFO: renamed from: h */
    public static final z64 f46129h = new z64() { // from class: com.google.android.gms.internal.ads.bq5
        @Override // com.google.android.gms.internal.ads.z64
        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Object mo46013k() {
            return dq5.m48317o();
        }
    };

    /* JADX INFO: renamed from: i */
    public static final Random f46130i = new Random();

    /* JADX INFO: renamed from: d */
    public lq5 f46134d;

    /* JADX INFO: renamed from: f */
    public String f46136f;

    /* JADX INFO: renamed from: a */
    public final C9615wu f46131a = new C9615wu();

    /* JADX INFO: renamed from: b */
    public final C9539ut f46132b = new C9539ut();

    /* JADX INFO: renamed from: c */
    public final HashMap f46133c = new HashMap();

    /* JADX INFO: renamed from: e */
    public AbstractC9653xv f46135e = AbstractC9653xv.f59903a;

    /* JADX INFO: renamed from: g */
    public long f46137g = -1;

    public dq5(z64 z64Var) {
    }

    /* JADX INFO: renamed from: o */
    public static String m48317o() {
        byte[] bArr = new byte[12];
        f46130i.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    @Override // com.google.android.gms.internal.ads.mq5
    /* JADX INFO: renamed from: G0 */
    public final synchronized String mo48318G0() {
        return this.f46136f;
    }

    @Override // com.google.android.gms.internal.ads.mq5
    /* JADX INFO: renamed from: a */
    public final synchronized void mo48319a(vn5 vn5Var, int i10) {
        try {
            if (this.f46134d == null) {
                throw null;
            }
            Iterator it = this.f46133c.values().iterator();
            while (it.hasNext()) {
                cq5 cq5Var = (cq5) it.next();
                if (cq5Var.m47889d(vn5Var)) {
                    it.remove();
                    boolean zEquals = cq5Var.m47890e().equals(this.f46136f);
                    if (zEquals) {
                        m48329l(cq5Var);
                    }
                    if (cq5Var.m47894i()) {
                        boolean z10 = false;
                        if (i10 == 0 && zEquals && cq5Var.m47896k()) {
                            z10 = true;
                        }
                        this.f46134d.mo51902h(vn5Var, cq5Var.m47890e(), z10);
                    }
                }
            }
            m48328k(vn5Var);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.mq5
    /* JADX INFO: renamed from: b */
    public final synchronized void mo48320b(vn5 vn5Var) {
        lq5 lq5Var;
        try {
            String str = this.f46136f;
            if (str != null) {
                cq5 cq5Var = (cq5) this.f46133c.get(str);
                if (cq5Var == null) {
                    throw null;
                }
                m48329l(cq5Var);
            }
            Iterator it = this.f46133c.values().iterator();
            while (it.hasNext()) {
                cq5 cq5Var2 = (cq5) it.next();
                it.remove();
                if (cq5Var2.m47894i() && (lq5Var = this.f46134d) != null) {
                    lq5Var.mo51902h(vn5Var, cq5Var2.m47890e(), false);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.mq5
    /* JADX INFO: renamed from: c */
    public final synchronized String mo48321c(AbstractC9653xv abstractC9653xv, iy5 iy5Var) {
        return m48331n(abstractC9653xv.mo57868o(iy5Var.f50140a, this.f46132b).f58076c, iy5Var).m47890e();
    }

    @Override // com.google.android.gms.internal.ads.mq5
    /* JADX INFO: renamed from: d */
    public final synchronized void mo48322d(vn5 vn5Var) {
        try {
            if (this.f46134d == null) {
                throw null;
            }
            AbstractC9653xv abstractC9653xv = this.f46135e;
            this.f46135e = vn5Var.f58659b;
            Iterator it = this.f46133c.values().iterator();
            while (it.hasNext()) {
                cq5 cq5Var = (cq5) it.next();
                if (!cq5Var.m47886a(abstractC9653xv, this.f46135e) || cq5Var.m47889d(vn5Var)) {
                    it.remove();
                    if (cq5Var.m47890e().equals(this.f46136f)) {
                        m48329l(cq5Var);
                    }
                    if (cq5Var.m47894i()) {
                        this.f46134d.mo51902h(vn5Var, cq5Var.m47890e(), false);
                    }
                }
            }
            m48328k(vn5Var);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0043 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000f, B:10:0x0013, B:12:0x001b, B:17:0x0027, B:19:0x0033, B:21:0x003b, B:23:0x0043, B:25:0x004d, B:28:0x0056, B:30:0x005c, B:32:0x0071, B:33:0x008a, B:35:0x0090, B:36:0x0093, B:38:0x009f, B:40:0x00a5, B:46:0x00b6), top: B:49:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x004d A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000f, B:10:0x0013, B:12:0x001b, B:17:0x0027, B:19:0x0033, B:21:0x003b, B:23:0x0043, B:25:0x004d, B:28:0x0056, B:30:0x005c, B:32:0x0071, B:33:0x008a, B:35:0x0090, B:36:0x0093, B:38:0x009f, B:40:0x00a5, B:46:0x00b6), top: B:49:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0071 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000f, B:10:0x0013, B:12:0x001b, B:17:0x0027, B:19:0x0033, B:21:0x003b, B:23:0x0043, B:25:0x004d, B:28:0x0056, B:30:0x005c, B:32:0x0071, B:33:0x008a, B:35:0x0090, B:36:0x0093, B:38:0x009f, B:40:0x00a5, B:46:0x00b6), top: B:49:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0090 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000f, B:10:0x0013, B:12:0x001b, B:17:0x0027, B:19:0x0033, B:21:0x003b, B:23:0x0043, B:25:0x004d, B:28:0x0056, B:30:0x005c, B:32:0x0071, B:33:0x008a, B:35:0x0090, B:36:0x0093, B:38:0x009f, B:40:0x00a5, B:46:0x00b6), top: B:49:0x0001 }] */
    @Override // com.google.android.gms.internal.ads.mq5
    /* JADX INFO: renamed from: e */
    public final synchronized void mo48323e(vn5 vn5Var) {
        int i10;
        cq5 cq5VarM48331n;
        Object obj;
        int i11;
        cq5 cq5VarM48331n2;
        try {
            if (this.f46134d == null) {
                throw null;
            }
            AbstractC9653xv abstractC9653xv = vn5Var.f58659b;
            if (!abstractC9653xv.m57992g()) {
                iy5 iy5Var = vn5Var.f58661d;
                if (iy5Var != null) {
                    long j10 = iy5Var.f50143d;
                    if (j10 == -1 || j10 >= m48325h()) {
                        cq5 cq5Var = (cq5) this.f46133c.get(this.f46136f);
                        if (cq5Var == null || cq5Var.m47892g() != -1 || cq5Var.m47891f() == vn5Var.f58660c) {
                            i10 = vn5Var.f58660c;
                            cq5VarM48331n = m48331n(i10, iy5Var);
                            if (this.f46136f == null) {
                                this.f46136f = cq5VarM48331n.m47890e();
                            }
                            if (iy5Var != null && iy5Var.m50982b()) {
                                obj = iy5Var.f50140a;
                                long j11 = iy5Var.f50143d;
                                i11 = iy5Var.f50141b;
                                cq5VarM48331n2 = m48331n(i10, new iy5(obj, j11, i11));
                                if (!cq5VarM48331n2.m47894i()) {
                                    cq5VarM48331n2.m47895j(true);
                                    C9539ut c9539ut = this.f46132b;
                                    abstractC9653xv.mo57868o(obj, c9539ut);
                                    c9539ut.m56695c(i11);
                                    Math.max(0L, m93.m52698S(0L) + m93.m52698S(0L));
                                }
                            }
                            if (!cq5VarM48331n.m47894i()) {
                                cq5VarM48331n.m47895j(true);
                            }
                            if (cq5VarM48331n.m47890e().equals(this.f46136f) && !cq5VarM48331n.m47896k()) {
                                cq5VarM48331n.m47897l(true);
                                this.f46134d.mo51905m(vn5Var, cq5VarM48331n.m47890e());
                            }
                        }
                    }
                } else {
                    i10 = vn5Var.f58660c;
                    cq5VarM48331n = m48331n(i10, iy5Var);
                    if (this.f46136f == null) {
                        this.f46136f = cq5VarM48331n.m47890e();
                    }
                    if (iy5Var != null) {
                        obj = iy5Var.f50140a;
                        long j12 = iy5Var.f50143d;
                        i11 = iy5Var.f50141b;
                        cq5VarM48331n2 = m48331n(i10, new iy5(obj, j12, i11));
                        if (!cq5VarM48331n2.m47894i()) {
                            cq5VarM48331n2.m47895j(true);
                            C9539ut c9539ut2 = this.f46132b;
                            abstractC9653xv.mo57868o(obj, c9539ut2);
                            c9539ut2.m56695c(i11);
                            Math.max(0L, m93.m52698S(0L) + m93.m52698S(0L));
                        }
                    }
                    if (!cq5VarM48331n.m47894i()) {
                        cq5VarM48331n.m47895j(true);
                    }
                    if (cq5VarM48331n.m47890e().equals(this.f46136f)) {
                        cq5VarM48331n.m47897l(true);
                        this.f46134d.mo51905m(vn5Var, cq5VarM48331n.m47890e());
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.mq5
    /* JADX INFO: renamed from: f */
    public final void mo48324f(lq5 lq5Var) {
        this.f46134d = lq5Var;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C9615wu m48326i() {
        return this.f46131a;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C9539ut m48327j() {
        return this.f46132b;
    }

    /* JADX INFO: renamed from: k */
    public final void m48328k(vn5 vn5Var) {
        if (vn5Var.f58659b.m57992g()) {
            String str = this.f46136f;
            if (str != null) {
                cq5 cq5Var = (cq5) this.f46133c.get(str);
                cq5Var.getClass();
                m48329l(cq5Var);
                return;
            }
            return;
        }
        cq5 cq5Var2 = (cq5) this.f46133c.get(this.f46136f);
        int i10 = vn5Var.f58660c;
        iy5 iy5Var = vn5Var.f58661d;
        this.f46136f = m48331n(i10, iy5Var).m47890e();
        mo48323e(vn5Var);
        if (iy5Var == null || !iy5Var.m50982b()) {
            return;
        }
        if (cq5Var2 != null) {
            if (cq5Var2.m47892g() == iy5Var.f50143d && cq5Var2.m47893h() != null) {
                iy5 iy5VarM47893h = cq5Var2.m47893h();
                if (iy5VarM47893h.f50141b == iy5Var.f50141b) {
                    iy5 iy5VarM47893h2 = cq5Var2.m47893h();
                    if (iy5VarM47893h2.f50142c == iy5Var.f50142c) {
                        return;
                    }
                }
            }
        }
        m48331n(i10, new iy5(iy5Var.f50140a, iy5Var.f50143d));
    }

    /* JADX INFO: renamed from: l */
    public final void m48329l(cq5 cq5Var) {
        if (cq5Var.m47892g() != -1 && cq5Var.m47894i()) {
            this.f46137g = cq5Var.m47892g();
        }
        this.f46136f = null;
    }

    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final long m48325h() {
        cq5 cq5Var = (cq5) this.f46133c.get(this.f46136f);
        return (cq5Var == null || cq5Var.m47892g() == -1) ? this.f46137g + 1 : cq5Var.m47892g();
    }

    /* JADX INFO: renamed from: n */
    public final cq5 m48331n(int i10, iy5 iy5Var) {
        HashMap map = this.f46133c;
        long j10 = Long.MAX_VALUE;
        cq5 cq5Var = null;
        for (cq5 cq5Var2 : map.values()) {
            cq5Var2.m47888c(i10, iy5Var);
            if (cq5Var2.m47887b(i10, iy5Var)) {
                long jM47892g = cq5Var2.m47892g();
                if (jM47892g == -1 || jM47892g < j10) {
                    cq5Var = cq5Var2;
                    j10 = jM47892g;
                } else if (jM47892g == j10) {
                    String str = m93.f52494a;
                    if (cq5Var.m47893h() != null && cq5Var2.m47893h() != null) {
                        cq5Var = cq5Var2;
                    }
                }
            }
        }
        if (cq5Var != null) {
            return cq5Var;
        }
        String strM48317o = m48317o();
        cq5 cq5Var3 = new cq5(this, strM48317o, i10, iy5Var);
        map.put(strM48317o, cq5Var3);
        return cq5Var3;
    }
}
