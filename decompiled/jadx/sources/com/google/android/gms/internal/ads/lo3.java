package com.google.android.gms.internal.ads;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C15526s;
import kotlinx.coroutines.sync.Mutex;
import p024b2.InterfaceC1462f;
import p035bp.C2030f;
import p035bp.InterfaceC2026d;
import p378hp.C14410g;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20771a0;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes4.dex */
public final class lo3 implements bn3 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC20877n0 f52105a;

    /* JADX INFO: renamed from: b */
    public final i54 f52106b;

    /* JADX INFO: renamed from: c */
    public final Mutex f52107c;

    /* JADX INFO: renamed from: d */
    public final Mutex f52108d;

    /* JADX INFO: renamed from: e */
    public final Mutex f52109e;

    /* JADX INFO: renamed from: f */
    public boolean f52110f;

    /* JADX INFO: renamed from: g */
    public zm3 f52111g;

    /* JADX INFO: renamed from: h */
    public boolean f52112h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC1462f f52113i;

    /* JADX INFO: renamed from: j */
    public final qz1 f52114j;

    public lo3(InterfaceC1462f interfaceC1462f, mn3 mn3Var, qz1 qz1Var, jn3 jn3Var) {
        interfaceC1462f.getClass();
        mn3Var.getClass();
        qz1Var.getClass();
        jn3Var.getClass();
        this.f52114j = qz1Var;
        this.f52105a = mn3Var.mo52981k();
        this.f52106b = new i54();
        this.f52107c = C14410g.m75290b(false, 1, null);
        this.f52108d = C14410g.m75290b(false, 1, null);
        this.f52109e = C14410g.m75290b(false, 1, null);
        this.f52113i = interfaceC1462f;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX INFO: renamed from: d */
    public static final boolean m52359d(an3 an3Var) {
        boolean z10;
        List listM46372s0 = an3Var.m46372s0();
        Long l10 = listM46372s0 != null ? (Long) C20771a0.m97545k0(listM46372s0) : null;
        boolean z11 = an3Var.m46373t0() > an3Var.m46374u0() && !an3Var.m46366m0();
        if (l10 != null) {
            if (an3Var.m46370q0() - l10.longValue() > 5000) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return z11 || z10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: A */
    public final Object m52371A(InterfaceC2014e interfaceC2014e) throws Throwable {
        co3 co3Var;
        Mutex mutex;
        long j10;
        if (interfaceC2014e instanceof co3) {
            co3Var = (co3) interfaceC2014e;
            int i10 = co3Var.f45437l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                co3Var.f45437l = i10 - Integer.MIN_VALUE;
            } else {
                co3Var = new co3(this, interfaceC2014e);
            }
        } else {
            co3Var = new co3(this, interfaceC2014e);
        }
        Object obj = co3Var.f45435j;
        Object objM10689f = C2524c.m10689f();
        int i11 = co3Var.f45437l;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            Mutex mutex2 = this.f52107c;
            long jCurrentTimeMillis = System.currentTimeMillis();
            co3Var.f45434i = mutex2;
            co3Var.f45433h = jCurrentTimeMillis;
            co3Var.f45437l = 1;
            if (mutex2.mo73556c(null, co3Var) == objM10689f) {
                return objM10689f;
            }
            mutex = mutex2;
            j10 = jCurrentTimeMillis;
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j10 = co3Var.f45433h;
            mutex = (Mutex) co3Var.f45434i;
            C20234p.m95621b(obj);
        }
        try {
            zm3 zm3Var = this.f52111g;
            if (zm3Var == null) {
                C15526s.m79949m("adQualityDataBuilder");
                zm3Var = null;
            }
            zm3Var.m58751S(j10);
            return C20221e0.f100007a;
        } finally {
            mutex.mo73557d(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: B */
    public final Object m52372B(String str, InterfaceC2014e interfaceC2014e) throws Throwable {
        qn3 qn3Var;
        Mutex mutex;
        Throwable th2;
        Mutex mutex2;
        if (interfaceC2014e instanceof qn3) {
            qn3Var = (qn3) interfaceC2014e;
            int i10 = qn3Var.f55071l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                qn3Var.f55071l = i10 - Integer.MIN_VALUE;
            } else {
                qn3Var = new qn3(this, interfaceC2014e);
            }
        } else {
            qn3Var = new qn3(this, interfaceC2014e);
        }
        Object obj = qn3Var.f55069j;
        Object objM10689f = C2524c.m10689f();
        int i11 = qn3Var.f55071l;
        try {
            if (i11 == 0) {
                C20234p.m95621b(obj);
                mutex = this.f52109e;
                qn3Var.f55067h = str;
                qn3Var.f55068i = mutex;
                qn3Var.f55071l = 1;
                if (mutex.mo73556c(null, qn3Var) != objM10689f) {
                }
                return objM10689f;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = (Mutex) qn3Var.f55067h;
                try {
                    C20234p.m95621b(obj);
                    mutex2.mo73557d(null);
                    return C20221e0.f100007a;
                } catch (Throwable th3) {
                    th2 = th3;
                    mutex2.mo73557d(null);
                    throw th2;
                }
            }
            Mutex mutex3 = (Mutex) qn3Var.f55068i;
            String str2 = (String) qn3Var.f55067h;
            C20234p.m95621b(obj);
            mutex = mutex3;
            str = str2;
            InterfaceC1462f interfaceC1462f = this.f52113i;
            rn3 rn3Var = new rn3(str, null);
            qn3Var.f55067h = mutex;
            qn3Var.f55068i = null;
            qn3Var.f55071l = 2;
            Object objMo7758a = interfaceC1462f.mo7758a(rn3Var, qn3Var);
            if (objMo7758a != objM10689f) {
                Mutex mutex4 = mutex;
                obj = objMo7758a;
                mutex2 = mutex4;
                mutex2.mo73557d(null);
                return C20221e0.f100007a;
            }
            return objM10689f;
        } catch (Throwable th4) {
            Mutex mutex5 = mutex;
            th2 = th4;
            mutex2 = mutex5;
            mutex2.mo73557d(null);
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.bn3
    /* JADX INFO: renamed from: G0 */
    public final void mo47163G0() {
        l54.m52147a(this.f52105a, this.f52106b, new ho3(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m52373a(InterfaceC2014e interfaceC2014e) throws Throwable {
        tn3 tn3Var;
        Mutex mutex;
        Mutex mutex2;
        Throwable th2;
        if (interfaceC2014e instanceof tn3) {
            tn3Var = (tn3) interfaceC2014e;
            int i10 = tn3Var.f57096k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                tn3Var.f57096k = i10 - Integer.MIN_VALUE;
            } else {
                tn3Var = new tn3(this, interfaceC2014e);
            }
        } else {
            tn3Var = new tn3(this, interfaceC2014e);
        }
        Object obj = tn3Var.f57094i;
        Object objM10689f = C2524c.m10689f();
        int i11 = tn3Var.f57096k;
        try {
            if (i11 == 0) {
                C20234p.m95621b(obj);
                mutex = this.f52109e;
                tn3Var.f57093h = mutex;
                tn3Var.f57096k = 1;
                if (mutex.mo73556c(null, tn3Var) != objM10689f) {
                }
                return objM10689f;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = (Mutex) tn3Var.f57093h;
                try {
                    C20234p.m95621b(obj);
                    mutex2.mo73557d(null);
                    return C20221e0.f100007a;
                } catch (Throwable th3) {
                    th2 = th3;
                    mutex2.mo73557d(null);
                    throw th2;
                }
            }
            Mutex mutex3 = (Mutex) tn3Var.f57093h;
            C20234p.m95621b(obj);
            mutex = mutex3;
            InterfaceC1462f interfaceC1462f = this.f52113i;
            un3 un3Var = new un3(null);
            tn3Var.f57093h = mutex;
            tn3Var.f57096k = 2;
            Object objMo7758a = interfaceC1462f.mo7758a(un3Var, tn3Var);
            if (objMo7758a != objM10689f) {
                mutex2 = mutex;
                obj = objMo7758a;
                mutex2.mo73557d(null);
                return C20221e0.f100007a;
            }
            return objM10689f;
        } catch (Throwable th4) {
            mutex2 = mutex;
            th2 = th4;
            mutex2.mo73557d(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m52374b(long j10, InterfaceC2014e interfaceC2014e) throws Throwable {
        sn3 sn3Var;
        Mutex mutex;
        if (interfaceC2014e instanceof sn3) {
            sn3Var = (sn3) interfaceC2014e;
            int i10 = sn3Var.f56524l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                sn3Var.f56524l = i10 - Integer.MIN_VALUE;
            } else {
                sn3Var = new sn3(this, interfaceC2014e);
            }
        } else {
            sn3Var = new sn3(this, interfaceC2014e);
        }
        Object obj = sn3Var.f56522j;
        Object objM10689f = C2524c.m10689f();
        int i11 = sn3Var.f56524l;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            Mutex mutex2 = this.f52107c;
            sn3Var.f56521i = mutex2;
            sn3Var.f56520h = j10;
            sn3Var.f56524l = 1;
            if (mutex2.mo73556c(null, sn3Var) == objM10689f) {
                return objM10689f;
            }
            mutex = mutex2;
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j10 = sn3Var.f56520h;
            mutex = (Mutex) sn3Var.f56521i;
            C20234p.m95621b(obj);
        }
        try {
            zm3 zm3Var = this.f52111g;
            if (zm3Var == null) {
                C15526s.m79949m("adQualityDataBuilder");
                zm3Var = null;
            }
            zm3 zm3Var2 = this.f52111g;
            if (zm3Var2 == null) {
                C15526s.m79949m("adQualityDataBuilder");
                zm3Var2 = null;
            }
            long jM58741I = j10 - zm3Var2.m58741I();
            zm3 zm3Var3 = this.f52111g;
            if (zm3Var3 == null) {
                C15526s.m79949m("adQualityDataBuilder");
                zm3Var3 = null;
            }
            zm3Var.m58734B(jM58741I - zm3Var3.m58739G());
            return C20221e0.f100007a;
        } finally {
            mutex.mo73557d(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m52375c(InterfaceC2014e interfaceC2014e) throws Throwable {
        xn3 xn3Var;
        Mutex mutex;
        Mutex mutex2;
        an3 an3Var;
        Mutex mutex3;
        if (interfaceC2014e instanceof xn3) {
            xn3Var = (xn3) interfaceC2014e;
            int i10 = xn3Var.f59822l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xn3Var.f59822l = i10 - Integer.MIN_VALUE;
            } else {
                xn3Var = new xn3(this, interfaceC2014e);
            }
        } else {
            xn3Var = new xn3(this, interfaceC2014e);
        }
        Object objMo7758a = xn3Var.f59820j;
        Object objM10689f = C2524c.m10689f();
        int i11 = xn3Var.f59822l;
        try {
            if (i11 == 0) {
                C20234p.m95621b(objMo7758a);
                mutex = this.f52107c;
                xn3Var.f59818h = mutex;
                xn3Var.f59822l = 1;
                if (mutex.mo73556c(null, xn3Var) != objM10689f) {
                }
                return objM10689f;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mutex3 = (Mutex) xn3Var.f59818h;
                    try {
                        C20234p.m95621b(objMo7758a);
                        mutex3.mo73557d(null);
                        return C20221e0.f100007a;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex3.mo73557d(null);
                        throw th;
                    }
                }
                mutex2 = (Mutex) xn3Var.f59819i;
                an3Var = (an3) xn3Var.f59818h;
                C20234p.m95621b(objMo7758a);
                try {
                    InterfaceC1462f interfaceC1462f = this.f52113i;
                    yn3 yn3Var = new yn3(an3Var, null);
                    xn3Var.f59818h = mutex2;
                    xn3Var.f59819i = null;
                    xn3Var.f59822l = 3;
                    objMo7758a = interfaceC1462f.mo7758a(yn3Var, xn3Var);
                    if (objMo7758a != objM10689f) {
                        mutex3 = mutex2;
                        mutex3.mo73557d(null);
                        return C20221e0.f100007a;
                    }
                    return objM10689f;
                } catch (Throwable th3) {
                    th = th3;
                    mutex3 = mutex2;
                    mutex3.mo73557d(null);
                    throw th;
                }
            }
            mutex = (Mutex) xn3Var.f59818h;
            C20234p.m95621b(objMo7758a);
            zm3 zm3Var = this.f52111g;
            if (zm3Var == null) {
                C15526s.m79949m("adQualityDataBuilder");
                zm3Var = null;
            }
            an3 an3Var2 = (an3) zm3Var.m48133v();
            mutex.mo73557d(null);
            an3Var2.getClass();
            mutex2 = this.f52109e;
            xn3Var.f59818h = an3Var2;
            xn3Var.f59819i = mutex2;
            xn3Var.f59822l = 2;
            if (mutex2.mo73556c(null, xn3Var) != objM10689f) {
                an3Var = an3Var2;
                InterfaceC1462f interfaceC1462f2 = this.f52113i;
                yn3 yn3Var2 = new yn3(an3Var, null);
                xn3Var.f59818h = mutex2;
                xn3Var.f59819i = null;
                xn3Var.f59822l = 3;
                objMo7758a = interfaceC1462f2.mo7758a(yn3Var2, xn3Var);
                if (objMo7758a != objM10689f) {
                    mutex3 = mutex2;
                    mutex3.mo73557d(null);
                    return C20221e0.f100007a;
                }
            }
            return objM10689f;
        } catch (Throwable th4) {
            mutex.mo73557d(null);
            throw th4;
        }
    }

    @Override // com.google.android.gms.internal.ads.bn3
    /* JADX INFO: renamed from: e */
    public final void mo47164e() {
        l54.m52147a(this.f52105a, this.f52106b, new bo3(this, null));
    }

    @Override // com.google.android.gms.internal.ads.bn3
    /* JADX INFO: renamed from: i */
    public final void mo47165i() {
        l54.m52147a(this.f52105a, this.f52106b, new do3(this, null));
    }

    @Override // com.google.android.gms.internal.ads.bn3
    /* JADX INFO: renamed from: j */
    public final void mo47166j() {
        l54.m52147a(this.f52105a, this.f52106b, new jo3(this, null));
    }

    @Override // com.google.android.gms.internal.ads.bn3
    /* JADX INFO: renamed from: k */
    public final void mo47167k() {
        C20852i.m97865d(this.f52105a, null, null, new fo3(this, null), 3, null);
    }

    @Override // com.google.android.gms.internal.ads.bn3
    /* JADX INFO: renamed from: o */
    public final void mo47168o(String str) {
        str.getClass();
        l54.m52147a(this.f52105a, this.f52106b, new zn3(this, str, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v5, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.google.android.gms.internal.ads.lo3] */
    /* JADX INFO: renamed from: u */
    public final Object m52376u(InterfaceC2014e interfaceC2014e) throws Throwable {
        go3 go3Var;
        Mutex mutex;
        dn3 dn3Var;
        if (interfaceC2014e instanceof go3) {
            go3Var = (go3) interfaceC2014e;
            int i10 = go3Var.f48440k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                go3Var.f48440k = i10 - Integer.MIN_VALUE;
            } else {
                go3Var = new go3(this, interfaceC2014e);
            }
        } else {
            go3Var = new go3(this, interfaceC2014e);
        }
        Object objM8715u = go3Var.f48438i;
        Object objM10689f = C2524c.m10689f();
        ?? r10 = go3Var.f48440k;
        try {
            if (r10 == 0) {
                C20234p.m95621b(objM8715u);
                Mutex mutex2 = this.f52109e;
                go3Var.f48437h = mutex2;
                go3Var.f48440k = 1;
                if (mutex2.mo73556c(null, go3Var) != objM10689f) {
                    mutex = mutex2;
                }
            }
            if (r10 == 1) {
                Mutex mutex3 = (Mutex) go3Var.f48437h;
                C20234p.m95621b(objM8715u);
                mutex = mutex3;
            } else {
                if (r10 != 2) {
                    if (r10 == 3) {
                        C20234p.m95621b(objM8715u);
                        return objM8715u;
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Mutex mutex4 = (Mutex) go3Var.f48437h;
                C20234p.m95621b(objM8715u);
                r10 = mutex4;
            }
            dn3Var = (dn3) objM8715u;
            r10.mo73557d(null);
            if (dn3Var != null || dn3Var.m48288f0() == 0) {
                return C20221e0.f100007a;
            }
            for (Map.Entry entry : dn3Var.m48289g0().entrySet()) {
                d95 d95VarM52203Q = ((an3) entry.getValue()).m52203Q();
                d95VarM52203Q.getClass();
                zm3 zm3Var = (zm3) d95VarM52203Q;
                Object value = entry.getValue();
                value.getClass();
                if (m52359d((an3) value)) {
                    zm3Var.m58738F(true);
                }
                qz1 qz1Var = this.f52114j;
                l95 l95VarM48133v = zm3Var.m48133v();
                l95VarM48133v.getClass();
                qz1Var.m54896a((an3) l95VarM48133v);
            }
            go3Var.f48437h = null;
            go3Var.f48440k = 3;
            Object objM52373a = m52373a(go3Var);
            return objM52373a == objM10689f ? objM10689f : objM52373a;
            InterfaceC2026d data = this.f52113i.getData();
            go3Var.f48437h = mutex;
            go3Var.f48440k = 2;
            objM8715u = C2030f.m8715u(data, go3Var);
            r10 = mutex;
            if (objM8715u != objM10689f) {
                dn3Var = (dn3) objM8715u;
                r10.mo73557d(null);
                if (dn3Var != null) {
                }
                return C20221e0.f100007a;
            }
        } catch (Throwable th2) {
            r10.mo73557d(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: v */
    public final Object m52377v(String str, InterfaceC2014e interfaceC2014e) throws Throwable {
        ao3 ao3Var;
        String str2;
        Mutex mutex;
        long j10;
        if (interfaceC2014e instanceof ao3) {
            ao3Var = (ao3) interfaceC2014e;
            int i10 = ao3Var.f42902l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                ao3Var.f42902l = i10 - Integer.MIN_VALUE;
            } else {
                ao3Var = new ao3(this, interfaceC2014e);
            }
        } else {
            ao3Var = new ao3(this, interfaceC2014e);
        }
        Object obj = ao3Var.f42900j;
        Object objM10689f = C2524c.m10689f();
        int i11 = ao3Var.f42902l;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            Mutex mutex2 = this.f52107c;
            long jCurrentTimeMillis = System.currentTimeMillis();
            ao3Var.f42903m = str;
            ao3Var.f42898h = mutex2;
            ao3Var.f42899i = jCurrentTimeMillis;
            ao3Var.f42902l = 1;
            if (mutex2.mo73556c(null, ao3Var) == objM10689f) {
                return objM10689f;
            }
            str2 = str;
            mutex = mutex2;
            j10 = jCurrentTimeMillis;
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j10 = ao3Var.f42899i;
            mutex = (Mutex) ao3Var.f42898h;
            str2 = ao3Var.f42903m;
            C20234p.m95621b(obj);
        }
        try {
            if (this.f52110f) {
                return C20221e0.f100007a;
            }
            this.f52110f = true;
            d95 d95VarM52203Q = an3.m46351x0().m52203Q();
            d95VarM52203Q.getClass();
            zm3 zm3Var = (zm3) d95VarM52203Q;
            this.f52111g = zm3Var;
            if (zm3Var == null) {
                C15526s.m79949m("adQualityDataBuilder");
                zm3Var = null;
            }
            zm3Var.m58733A(str2);
            zm3Var.m58742J(j10);
            return C20221e0.f100007a;
        } finally {
            mutex.mo73557d(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0088 A[Catch: all -> 0x008f, TryCatch #1 {all -> 0x008f, blocks: (B:34:0x0084, B:36:0x0088, B:39:0x0091), top: B:53:0x0084 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: w */
    public final Object m52378w(InterfaceC2014e interfaceC2014e) throws Throwable {
        wn3 wn3Var;
        Mutex mutex;
        Mutex mutex2;
        long j10;
        zm3 zm3Var;
        Object objM52375c;
        if (interfaceC2014e instanceof wn3) {
            wn3Var = (wn3) interfaceC2014e;
            int i10 = wn3Var.f59185l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                wn3Var.f59185l = i10 - Integer.MIN_VALUE;
            } else {
                wn3Var = new wn3(this, interfaceC2014e);
            }
        } else {
            wn3Var = new wn3(this, interfaceC2014e);
        }
        Object obj = wn3Var.f59183j;
        Object objM10689f = C2524c.m10689f();
        int i11 = wn3Var.f59185l;
        try {
            if (i11 == 0) {
                C20234p.m95621b(obj);
                mutex = this.f52108d;
                wn3Var.f59181h = mutex;
                wn3Var.f59185l = 1;
                if (mutex.mo73556c(null, wn3Var) != objM10689f) {
                }
                return objM10689f;
            }
            if (i11 == 1) {
                mutex = (Mutex) wn3Var.f59181h;
                C20234p.m95621b(obj);
            } else {
                if (i11 == 2) {
                    j10 = wn3Var.f59182i;
                    mutex2 = (Mutex) wn3Var.f59181h;
                    C20234p.m95621b(obj);
                    try {
                        zm3Var = this.f52111g;
                        if (zm3Var == null) {
                            C15526s.m79949m("adQualityDataBuilder");
                            zm3Var = null;
                        }
                        zm3Var.m58747O(j10);
                        mutex2.mo73557d(null);
                        wn3Var.f59181h = null;
                        wn3Var.f59185l = 3;
                        if (m52374b(j10, wn3Var) != objM10689f) {
                        }
                        return objM10689f;
                    } catch (Throwable th2) {
                        mutex2.mo73557d(null);
                        throw th2;
                    }
                }
                if (i11 != 3) {
                    if (i11 == 4) {
                        C20234p.m95621b(obj);
                        return obj;
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            wn3Var.f59185l = 4;
            objM52375c = m52375c(wn3Var);
            if (objM52375c != objM10689f) {
                return objM10689f;
            }
            return objM52375c;
            if (this.f52112h) {
                C20221e0 c20221e0 = C20221e0.f100007a;
                mutex.mo73557d(null);
                return c20221e0;
            }
            this.f52112h = true;
            C20221e0 c20221e1 = C20221e0.f100007a;
            mutex.mo73557d(null);
            mutex2 = this.f52107c;
            long jCurrentTimeMillis = System.currentTimeMillis();
            wn3Var.f59181h = mutex2;
            wn3Var.f59182i = jCurrentTimeMillis;
            wn3Var.f59185l = 2;
            if (mutex2.mo73556c(null, wn3Var) != objM10689f) {
                j10 = jCurrentTimeMillis;
                zm3Var = this.f52111g;
                if (zm3Var == null) {
                    C15526s.m79949m("adQualityDataBuilder");
                    zm3Var = null;
                }
                zm3Var.m58747O(j10);
                mutex2.mo73557d(null);
                wn3Var.f59181h = null;
                wn3Var.f59185l = 3;
                if (m52374b(j10, wn3Var) != objM10689f) {
                    wn3Var.f59185l = 4;
                    objM52375c = m52375c(wn3Var);
                    if (objM52375c != objM10689f) {
                        return objM52375c;
                    }
                }
            }
            return objM10689f;
        } catch (Throwable th3) {
            mutex.mo73557d(null);
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007f A[Catch: all -> 0x0084, TRY_ENTER, TryCatch #0 {all -> 0x0084, blocks: (B:30:0x0079, B:33:0x007f, B:36:0x0087, B:38:0x008d, B:40:0x0091, B:41:0x0095, B:43:0x00af, B:44:0x00b3, B:46:0x00bc, B:48:0x00c0, B:49:0x00c4, B:50:0x00cc, B:52:0x00d0, B:53:0x00d4, B:55:0x00da, B:57:0x00de, B:58:0x00e2, B:60:0x00fc, B:61:0x0100, B:62:0x0108, B:64:0x010c, B:65:0x0110), top: B:73:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x008d A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:30:0x0079, B:33:0x007f, B:36:0x0087, B:38:0x008d, B:40:0x0091, B:41:0x0095, B:43:0x00af, B:44:0x00b3, B:46:0x00bc, B:48:0x00c0, B:49:0x00c4, B:50:0x00cc, B:52:0x00d0, B:53:0x00d4, B:55:0x00da, B:57:0x00de, B:58:0x00e2, B:60:0x00fc, B:61:0x0100, B:62:0x0108, B:64:0x010c, B:65:0x0110), top: B:73:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0091 A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:30:0x0079, B:33:0x007f, B:36:0x0087, B:38:0x008d, B:40:0x0091, B:41:0x0095, B:43:0x00af, B:44:0x00b3, B:46:0x00bc, B:48:0x00c0, B:49:0x00c4, B:50:0x00cc, B:52:0x00d0, B:53:0x00d4, B:55:0x00da, B:57:0x00de, B:58:0x00e2, B:60:0x00fc, B:61:0x0100, B:62:0x0108, B:64:0x010c, B:65:0x0110), top: B:73:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00af A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:30:0x0079, B:33:0x007f, B:36:0x0087, B:38:0x008d, B:40:0x0091, B:41:0x0095, B:43:0x00af, B:44:0x00b3, B:46:0x00bc, B:48:0x00c0, B:49:0x00c4, B:50:0x00cc, B:52:0x00d0, B:53:0x00d4, B:55:0x00da, B:57:0x00de, B:58:0x00e2, B:60:0x00fc, B:61:0x0100, B:62:0x0108, B:64:0x010c, B:65:0x0110), top: B:73:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00bc A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:30:0x0079, B:33:0x007f, B:36:0x0087, B:38:0x008d, B:40:0x0091, B:41:0x0095, B:43:0x00af, B:44:0x00b3, B:46:0x00bc, B:48:0x00c0, B:49:0x00c4, B:50:0x00cc, B:52:0x00d0, B:53:0x00d4, B:55:0x00da, B:57:0x00de, B:58:0x00e2, B:60:0x00fc, B:61:0x0100, B:62:0x0108, B:64:0x010c, B:65:0x0110), top: B:73:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c0 A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:30:0x0079, B:33:0x007f, B:36:0x0087, B:38:0x008d, B:40:0x0091, B:41:0x0095, B:43:0x00af, B:44:0x00b3, B:46:0x00bc, B:48:0x00c0, B:49:0x00c4, B:50:0x00cc, B:52:0x00d0, B:53:0x00d4, B:55:0x00da, B:57:0x00de, B:58:0x00e2, B:60:0x00fc, B:61:0x0100, B:62:0x0108, B:64:0x010c, B:65:0x0110), top: B:73:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d0 A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:30:0x0079, B:33:0x007f, B:36:0x0087, B:38:0x008d, B:40:0x0091, B:41:0x0095, B:43:0x00af, B:44:0x00b3, B:46:0x00bc, B:48:0x00c0, B:49:0x00c4, B:50:0x00cc, B:52:0x00d0, B:53:0x00d4, B:55:0x00da, B:57:0x00de, B:58:0x00e2, B:60:0x00fc, B:61:0x0100, B:62:0x0108, B:64:0x010c, B:65:0x0110), top: B:73:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00da A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:30:0x0079, B:33:0x007f, B:36:0x0087, B:38:0x008d, B:40:0x0091, B:41:0x0095, B:43:0x00af, B:44:0x00b3, B:46:0x00bc, B:48:0x00c0, B:49:0x00c4, B:50:0x00cc, B:52:0x00d0, B:53:0x00d4, B:55:0x00da, B:57:0x00de, B:58:0x00e2, B:60:0x00fc, B:61:0x0100, B:62:0x0108, B:64:0x010c, B:65:0x0110), top: B:73:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00de A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:30:0x0079, B:33:0x007f, B:36:0x0087, B:38:0x008d, B:40:0x0091, B:41:0x0095, B:43:0x00af, B:44:0x00b3, B:46:0x00bc, B:48:0x00c0, B:49:0x00c4, B:50:0x00cc, B:52:0x00d0, B:53:0x00d4, B:55:0x00da, B:57:0x00de, B:58:0x00e2, B:60:0x00fc, B:61:0x0100, B:62:0x0108, B:64:0x010c, B:65:0x0110), top: B:73:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00fc A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:30:0x0079, B:33:0x007f, B:36:0x0087, B:38:0x008d, B:40:0x0091, B:41:0x0095, B:43:0x00af, B:44:0x00b3, B:46:0x00bc, B:48:0x00c0, B:49:0x00c4, B:50:0x00cc, B:52:0x00d0, B:53:0x00d4, B:55:0x00da, B:57:0x00de, B:58:0x00e2, B:60:0x00fc, B:61:0x0100, B:62:0x0108, B:64:0x010c, B:65:0x0110), top: B:73:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x010c A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:30:0x0079, B:33:0x007f, B:36:0x0087, B:38:0x008d, B:40:0x0091, B:41:0x0095, B:43:0x00af, B:44:0x00b3, B:46:0x00bc, B:48:0x00c0, B:49:0x00c4, B:50:0x00cc, B:52:0x00d0, B:53:0x00d4, B:55:0x00da, B:57:0x00de, B:58:0x00e2, B:60:0x00fc, B:61:0x0100, B:62:0x0108, B:64:0x010c, B:65:0x0110), top: B:73:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: x */
    public final Object m52379x(InterfaceC2014e interfaceC2014e) throws Throwable {
        ko3 ko3Var;
        Mutex mutex;
        Mutex mutex2;
        long j10;
        zm3 zm3Var;
        zm3 zm3Var2;
        zm3 zm3Var3;
        zm3 zm3Var4;
        zm3 zm3Var5;
        zm3 zm3Var6;
        long jLongValue;
        zm3 zm3Var7;
        zm3 zm3Var8;
        if (interfaceC2014e instanceof ko3) {
            ko3Var = (ko3) interfaceC2014e;
            int i10 = ko3Var.f51505l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                ko3Var.f51505l = i10 - Integer.MIN_VALUE;
            } else {
                ko3Var = new ko3(this, interfaceC2014e);
            }
        } else {
            ko3Var = new ko3(this, interfaceC2014e);
        }
        Object obj = ko3Var.f51503j;
        Object objM10689f = C2524c.m10689f();
        int i11 = ko3Var.f51505l;
        try {
            if (i11 == 0) {
                C20234p.m95621b(obj);
                mutex = this.f52108d;
                ko3Var.f51501h = mutex;
                ko3Var.f51505l = 1;
                if (mutex.mo73556c(null, ko3Var) != objM10689f) {
                }
                return objM10689f;
            }
            if (i11 == 1) {
                mutex = (Mutex) ko3Var.f51501h;
                C20234p.m95621b(obj);
            } else {
                if (i11 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j10 = ko3Var.f51502i;
                mutex2 = (Mutex) ko3Var.f51501h;
                C20234p.m95621b(obj);
            }
            try {
                zm3Var = this.f52111g;
                if (zm3Var == null) {
                    C15526s.m79949m("adQualityDataBuilder");
                    zm3Var = null;
                }
                if (zm3Var.m58750R() > 0) {
                    zm3Var6 = this.f52111g;
                    if (zm3Var6 == null) {
                        C15526s.m79949m("adQualityDataBuilder");
                        zm3Var6 = null;
                    }
                    List listM58749Q = zm3Var6.m58749Q();
                    listM58749Q.getClass();
                    Object objM97544j0 = C20771a0.m97544j0(listM58749Q);
                    objM97544j0.getClass();
                    jLongValue = j10 - ((Number) objM97544j0).longValue();
                    zm3Var7 = this.f52111g;
                    if (zm3Var7 == null) {
                        C15526s.m79949m("adQualityDataBuilder");
                        zm3Var7 = null;
                    }
                    zm3Var7.m58752T();
                    if (jLongValue < 5000) {
                        zm3Var8 = this.f52111g;
                        if (zm3Var8 == null) {
                            C15526s.m79949m("adQualityDataBuilder");
                            zm3Var8 = null;
                        }
                        zm3Var8.m58736D(zm3Var8.m58735C() + 1);
                    }
                }
                zm3Var2 = this.f52111g;
                if (zm3Var2 == null) {
                    C15526s.m79949m("adQualityDataBuilder");
                    zm3Var2 = null;
                }
                if (zm3Var2.m58746N() > 0) {
                    zm3Var4 = this.f52111g;
                    if (zm3Var4 == null) {
                        C15526s.m79949m("adQualityDataBuilder");
                        zm3Var4 = null;
                    }
                    List listM58745M = zm3Var4.m58745M();
                    listM58745M.getClass();
                    Object objM97544j1 = C20771a0.m97544j0(listM58745M);
                    objM97544j1.getClass();
                    long jLongValue2 = j10 - ((Number) objM97544j1).longValue();
                    zm3Var5 = this.f52111g;
                    if (zm3Var5 == null) {
                        C15526s.m79949m("adQualityDataBuilder");
                        zm3Var5 = null;
                    }
                    zm3Var5.m58740H(zm3Var5.m58739G() + jLongValue2);
                }
                zm3Var3 = this.f52111g;
                if (zm3Var3 == null) {
                    C15526s.m79949m("adQualityDataBuilder");
                    zm3Var3 = null;
                }
                zm3Var3.m58748P(j10);
                return C20221e0.f100007a;
            } finally {
                mutex2.mo73557d(null);
            }
            if (!this.f52112h) {
                C20221e0 c20221e0 = C20221e0.f100007a;
                mutex.mo73557d(null);
                return c20221e0;
            }
            this.f52112h = false;
            C20221e0 c20221e1 = C20221e0.f100007a;
            mutex.mo73557d(null);
            Mutex mutex3 = this.f52107c;
            long jCurrentTimeMillis = System.currentTimeMillis();
            ko3Var.f51501h = mutex3;
            ko3Var.f51502i = jCurrentTimeMillis;
            ko3Var.f51505l = 2;
            if (mutex3.mo73556c(null, ko3Var) != objM10689f) {
                mutex2 = mutex3;
                j10 = jCurrentTimeMillis;
                zm3Var = this.f52111g;
                if (zm3Var == null) {
                    C15526s.m79949m("adQualityDataBuilder");
                    zm3Var = null;
                }
                if (zm3Var.m58750R() > 0) {
                    zm3Var6 = this.f52111g;
                    if (zm3Var6 == null) {
                        C15526s.m79949m("adQualityDataBuilder");
                        zm3Var6 = null;
                    }
                    List listM58749Q2 = zm3Var6.m58749Q();
                    listM58749Q2.getClass();
                    Object objM97544j2 = C20771a0.m97544j0(listM58749Q2);
                    objM97544j2.getClass();
                    jLongValue = j10 - ((Number) objM97544j2).longValue();
                    zm3Var7 = this.f52111g;
                    if (zm3Var7 == null) {
                        C15526s.m79949m("adQualityDataBuilder");
                        zm3Var7 = null;
                    }
                    zm3Var7.m58752T();
                    if (jLongValue < 5000) {
                        zm3Var8 = this.f52111g;
                        if (zm3Var8 == null) {
                            C15526s.m79949m("adQualityDataBuilder");
                            zm3Var8 = null;
                        }
                        zm3Var8.m58736D(zm3Var8.m58735C() + 1);
                    }
                }
                zm3Var2 = this.f52111g;
                if (zm3Var2 == null) {
                    C15526s.m79949m("adQualityDataBuilder");
                    zm3Var2 = null;
                }
                if (zm3Var2.m58746N() > 0) {
                    zm3Var4 = this.f52111g;
                    if (zm3Var4 == null) {
                        C15526s.m79949m("adQualityDataBuilder");
                        zm3Var4 = null;
                    }
                    List listM58745M2 = zm3Var4.m58745M();
                    listM58745M2.getClass();
                    Object objM97544j3 = C20771a0.m97544j0(listM58745M2);
                    objM97544j3.getClass();
                    long jLongValue3 = j10 - ((Number) objM97544j3).longValue();
                    zm3Var5 = this.f52111g;
                    if (zm3Var5 == null) {
                        C15526s.m79949m("adQualityDataBuilder");
                        zm3Var5 = null;
                    }
                    zm3Var5.m58740H(zm3Var5.m58739G() + jLongValue3);
                }
                zm3Var3 = this.f52111g;
                if (zm3Var3 == null) {
                    C15526s.m79949m("adQualityDataBuilder");
                    zm3Var3 = null;
                }
                zm3Var3.m58748P(j10);
                return C20221e0.f100007a;
            }
            return objM10689f;
        } catch (Throwable th2) {
            mutex.mo73557d(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0091 A[Catch: all -> 0x0096, TRY_ENTER, TryCatch #0 {all -> 0x0096, blocks: (B:35:0x008b, B:38:0x0091, B:41:0x0098, B:43:0x009c, B:44:0x00a0, B:46:0x00aa, B:47:0x00ae, B:49:0x00ba, B:50:0x00be, B:52:0x00c5, B:53:0x00c9), top: B:70:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:43:0x009c A[Catch: all -> 0x0096, TryCatch #0 {all -> 0x0096, blocks: (B:35:0x008b, B:38:0x0091, B:41:0x0098, B:43:0x009c, B:44:0x00a0, B:46:0x00aa, B:47:0x00ae, B:49:0x00ba, B:50:0x00be, B:52:0x00c5, B:53:0x00c9), top: B:70:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00aa A[Catch: all -> 0x0096, TryCatch #0 {all -> 0x0096, blocks: (B:35:0x008b, B:38:0x0091, B:41:0x0098, B:43:0x009c, B:44:0x00a0, B:46:0x00aa, B:47:0x00ae, B:49:0x00ba, B:50:0x00be, B:52:0x00c5, B:53:0x00c9), top: B:70:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ba A[Catch: all -> 0x0096, TryCatch #0 {all -> 0x0096, blocks: (B:35:0x008b, B:38:0x0091, B:41:0x0098, B:43:0x009c, B:44:0x00a0, B:46:0x00aa, B:47:0x00ae, B:49:0x00ba, B:50:0x00be, B:52:0x00c5, B:53:0x00c9), top: B:70:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c5 A[Catch: all -> 0x0096, TryCatch #0 {all -> 0x0096, blocks: (B:35:0x008b, B:38:0x0091, B:41:0x0098, B:43:0x009c, B:44:0x00a0, B:46:0x00aa, B:47:0x00ae, B:49:0x00ba, B:50:0x00be, B:52:0x00c5, B:53:0x00c9), top: B:70:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00df  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: y */
    public final Object m52380y(InterfaceC2014e interfaceC2014e) throws Throwable {
        eo3 eo3Var;
        Mutex mutex;
        Mutex mutex2;
        long j10;
        zm3 zm3Var;
        zm3 zm3Var2;
        zm3 zm3Var3;
        zm3 zm3Var4;
        zm3 zm3Var5;
        an3 an3Var;
        an3 an3Var2;
        Object objM52372B;
        if (interfaceC2014e instanceof eo3) {
            eo3Var = (eo3) interfaceC2014e;
            int i10 = eo3Var.f47061l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eo3Var.f47061l = i10 - Integer.MIN_VALUE;
            } else {
                eo3Var = new eo3(this, interfaceC2014e);
            }
        } else {
            eo3Var = new eo3(this, interfaceC2014e);
        }
        Object obj = eo3Var.f47059j;
        Object objM10689f = C2524c.m10689f();
        int i11 = eo3Var.f47061l;
        try {
            if (i11 == 0) {
                C20234p.m95621b(obj);
                mutex = this.f52107c;
                eo3Var.f47057h = mutex;
                eo3Var.f47061l = 1;
                if (mutex.mo73556c(null, eo3Var) != objM10689f) {
                }
                return objM10689f;
            }
            if (i11 == 1) {
                mutex = (Mutex) eo3Var.f47057h;
                C20234p.m95621b(obj);
            } else {
                if (i11 == 2) {
                    j10 = eo3Var.f47058i;
                    mutex2 = (Mutex) eo3Var.f47057h;
                    C20234p.m95621b(obj);
                    try {
                        zm3Var = this.f52111g;
                        if (zm3Var == null) {
                            C15526s.m79949m("adQualityDataBuilder");
                            zm3Var = null;
                        }
                        zm3Var2 = this.f52111g;
                        if (zm3Var2 == null) {
                            C15526s.m79949m("adQualityDataBuilder");
                            zm3Var2 = null;
                        }
                        long jM58741I = j10 - zm3Var2.m58741I();
                        zm3Var3 = this.f52111g;
                        if (zm3Var3 == null) {
                            C15526s.m79949m("adQualityDataBuilder");
                            zm3Var3 = null;
                        }
                        zm3Var.m58734B(jM58741I - zm3Var3.m58739G());
                        zm3Var4 = this.f52111g;
                        if (zm3Var4 == null) {
                            C15526s.m79949m("adQualityDataBuilder");
                            zm3Var4 = null;
                        }
                        zm3Var4.m58744L(j10);
                        zm3Var5 = this.f52111g;
                        if (zm3Var5 == null) {
                            C15526s.m79949m("adQualityDataBuilder");
                            zm3Var5 = null;
                        }
                        an3Var = (an3) zm3Var5.m48133v();
                        mutex2.mo73557d(null);
                        an3Var.getClass();
                        eo3Var.f47057h = an3Var;
                        eo3Var.f47061l = 3;
                        if (m52375c(eo3Var) != objM10689f) {
                            an3Var2 = an3Var;
                        }
                        return objM10689f;
                    } catch (Throwable th2) {
                        mutex2.mo73557d(null);
                        throw th2;
                    }
                }
                if (i11 != 3) {
                    if (i11 == 4) {
                        C20234p.m95621b(obj);
                        return obj;
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                an3Var2 = (an3) eo3Var.f47057h;
                C20234p.m95621b(obj);
            }
            if (this.f52114j.m54896a(an3Var2)) {
                return C20221e0.f100007a;
            }
            String strM46363j0 = an3Var2.m46363j0();
            strM46363j0.getClass();
            eo3Var.f47057h = null;
            eo3Var.f47061l = 4;
            objM52372B = m52372B(strM46363j0, eo3Var);
            if (objM52372B != objM10689f) {
                return objM10689f;
            }
            return objM52372B;
            if (!this.f52110f) {
                C20221e0 c20221e0 = C20221e0.f100007a;
                mutex.mo73557d(null);
                return c20221e0;
            }
            this.f52110f = false;
            C20221e0 c20221e1 = C20221e0.f100007a;
            mutex.mo73557d(null);
            mutex2 = this.f52107c;
            long jCurrentTimeMillis = System.currentTimeMillis();
            eo3Var.f47057h = mutex2;
            eo3Var.f47058i = jCurrentTimeMillis;
            eo3Var.f47061l = 2;
            if (mutex2.mo73556c(null, eo3Var) != objM10689f) {
                j10 = jCurrentTimeMillis;
                zm3Var = this.f52111g;
                if (zm3Var == null) {
                    C15526s.m79949m("adQualityDataBuilder");
                    zm3Var = null;
                }
                zm3Var2 = this.f52111g;
                if (zm3Var2 == null) {
                    C15526s.m79949m("adQualityDataBuilder");
                    zm3Var2 = null;
                }
                long jM58741I2 = j10 - zm3Var2.m58741I();
                zm3Var3 = this.f52111g;
                if (zm3Var3 == null) {
                    C15526s.m79949m("adQualityDataBuilder");
                    zm3Var3 = null;
                }
                zm3Var.m58734B(jM58741I2 - zm3Var3.m58739G());
                zm3Var4 = this.f52111g;
                if (zm3Var4 == null) {
                    C15526s.m79949m("adQualityDataBuilder");
                    zm3Var4 = null;
                }
                zm3Var4.m58744L(j10);
                zm3Var5 = this.f52111g;
                if (zm3Var5 == null) {
                    C15526s.m79949m("adQualityDataBuilder");
                    zm3Var5 = null;
                }
                an3Var = (an3) zm3Var5.m48133v();
                mutex2.mo73557d(null);
                an3Var.getClass();
                eo3Var.f47057h = an3Var;
                eo3Var.f47061l = 3;
                if (m52375c(eo3Var) != objM10689f) {
                    an3Var2 = an3Var;
                    if (this.f52114j.m54896a(an3Var2)) {
                        return C20221e0.f100007a;
                    }
                    String strM46363j1 = an3Var2.m46363j0();
                    strM46363j1.getClass();
                    eo3Var.f47057h = null;
                    eo3Var.f47061l = 4;
                    objM52372B = m52372B(strM46363j1, eo3Var);
                    if (objM52372B != objM10689f) {
                        return objM52372B;
                    }
                }
            }
            return objM10689f;
        } catch (Throwable th3) {
            mutex.mo73557d(null);
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0090 A[Catch: all -> 0x0095, TRY_ENTER, TryCatch #0 {all -> 0x0095, blocks: (B:34:0x008a, B:37:0x0090, B:40:0x0098, B:42:0x009c, B:43:0x00a0, B:45:0x00aa, B:46:0x00ae, B:48:0x00ba, B:49:0x00be, B:51:0x00c5, B:52:0x00c9, B:54:0x00d0, B:55:0x00d4), top: B:72:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:42:0x009c A[Catch: all -> 0x0095, TryCatch #0 {all -> 0x0095, blocks: (B:34:0x008a, B:37:0x0090, B:40:0x0098, B:42:0x009c, B:43:0x00a0, B:45:0x00aa, B:46:0x00ae, B:48:0x00ba, B:49:0x00be, B:51:0x00c5, B:52:0x00c9, B:54:0x00d0, B:55:0x00d4), top: B:72:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00aa A[Catch: all -> 0x0095, TryCatch #0 {all -> 0x0095, blocks: (B:34:0x008a, B:37:0x0090, B:40:0x0098, B:42:0x009c, B:43:0x00a0, B:45:0x00aa, B:46:0x00ae, B:48:0x00ba, B:49:0x00be, B:51:0x00c5, B:52:0x00c9, B:54:0x00d0, B:55:0x00d4), top: B:72:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ba A[Catch: all -> 0x0095, TryCatch #0 {all -> 0x0095, blocks: (B:34:0x008a, B:37:0x0090, B:40:0x0098, B:42:0x009c, B:43:0x00a0, B:45:0x00aa, B:46:0x00ae, B:48:0x00ba, B:49:0x00be, B:51:0x00c5, B:52:0x00c9, B:54:0x00d0, B:55:0x00d4), top: B:72:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c5 A[Catch: all -> 0x0095, TryCatch #0 {all -> 0x0095, blocks: (B:34:0x008a, B:37:0x0090, B:40:0x0098, B:42:0x009c, B:43:0x00a0, B:45:0x00aa, B:46:0x00ae, B:48:0x00ba, B:49:0x00be, B:51:0x00c5, B:52:0x00c9, B:54:0x00d0, B:55:0x00d4), top: B:72:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00d0 A[Catch: all -> 0x0095, TryCatch #0 {all -> 0x0095, blocks: (B:34:0x008a, B:37:0x0090, B:40:0x0098, B:42:0x009c, B:43:0x00a0, B:45:0x00aa, B:46:0x00ae, B:48:0x00ba, B:49:0x00be, B:51:0x00c5, B:52:0x00c9, B:54:0x00d0, B:55:0x00d4), top: B:72:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:64:0x0105 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0106  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: z */
    public final Object m52381z(InterfaceC2014e interfaceC2014e) throws Throwable {
        io3 io3Var;
        Mutex mutex;
        Mutex mutex2;
        long jCurrentTimeMillis;
        zm3 zm3Var;
        zm3 zm3Var2;
        zm3 zm3Var3;
        zm3 zm3Var4;
        zm3 zm3Var5;
        zm3 zm3Var6;
        an3 an3Var;
        an3 an3Var2;
        Object objM52372B;
        if (interfaceC2014e instanceof io3) {
            io3Var = (io3) interfaceC2014e;
            int i10 = io3Var.f49999l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                io3Var.f49999l = i10 - Integer.MIN_VALUE;
            } else {
                io3Var = new io3(this, interfaceC2014e);
            }
        } else {
            io3Var = new io3(this, interfaceC2014e);
        }
        Object obj = io3Var.f49997j;
        Object objM10689f = C2524c.m10689f();
        int i11 = io3Var.f49999l;
        try {
            if (i11 == 0) {
                C20234p.m95621b(obj);
                mutex = this.f52107c;
                io3Var.f49995h = mutex;
                io3Var.f49999l = 1;
                if (mutex.mo73556c(null, io3Var) != objM10689f) {
                }
                return objM10689f;
            }
            if (i11 == 1) {
                mutex = (Mutex) io3Var.f49995h;
                C20234p.m95621b(obj);
            } else {
                if (i11 == 2) {
                    jCurrentTimeMillis = io3Var.f49996i;
                    mutex2 = (Mutex) io3Var.f49995h;
                    C20234p.m95621b(obj);
                    try {
                        zm3Var = this.f52111g;
                        if (zm3Var == null) {
                            C15526s.m79949m("adQualityDataBuilder");
                            zm3Var = null;
                        }
                        zm3Var2 = this.f52111g;
                        if (zm3Var2 == null) {
                            C15526s.m79949m("adQualityDataBuilder");
                            zm3Var2 = null;
                        }
                        long jM58741I = jCurrentTimeMillis - zm3Var2.m58741I();
                        zm3Var3 = this.f52111g;
                        if (zm3Var3 == null) {
                            C15526s.m79949m("adQualityDataBuilder");
                            zm3Var3 = null;
                        }
                        zm3Var.m58734B(jM58741I - zm3Var3.m58739G());
                        zm3Var4 = this.f52111g;
                        if (zm3Var4 == null) {
                            C15526s.m79949m("adQualityDataBuilder");
                            zm3Var4 = null;
                        }
                        zm3Var4.m58743K(jCurrentTimeMillis);
                        zm3Var5 = this.f52111g;
                        if (zm3Var5 == null) {
                            C15526s.m79949m("adQualityDataBuilder");
                            zm3Var5 = null;
                        }
                        zm3Var5.m58737E(true);
                        zm3Var6 = this.f52111g;
                        if (zm3Var6 == null) {
                            C15526s.m79949m("adQualityDataBuilder");
                            zm3Var6 = null;
                        }
                        an3Var = (an3) zm3Var6.m48133v();
                        mutex2.mo73557d(null);
                        an3Var.getClass();
                        io3Var.f49995h = an3Var;
                        io3Var.f49999l = 3;
                        if (m52375c(io3Var) != objM10689f) {
                            an3Var2 = an3Var;
                        }
                        return objM10689f;
                    } catch (Throwable th2) {
                        mutex2.mo73557d(null);
                        throw th2;
                    }
                }
                if (i11 != 3) {
                    if (i11 == 4) {
                        C20234p.m95621b(obj);
                        return obj;
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                an3Var2 = (an3) io3Var.f49995h;
                C20234p.m95621b(obj);
            }
            if (this.f52114j.m54896a(an3Var2)) {
                return C20221e0.f100007a;
            }
            String strM46363j0 = an3Var2.m46363j0();
            strM46363j0.getClass();
            io3Var.f49995h = null;
            io3Var.f49999l = 4;
            objM52372B = m52372B(strM46363j0, io3Var);
            if (objM52372B != objM10689f) {
                return objM10689f;
            }
            return objM52372B;
            if (!this.f52110f) {
                C20221e0 c20221e0 = C20221e0.f100007a;
                mutex.mo73557d(null);
                return c20221e0;
            }
            this.f52110f = false;
            C20221e0 c20221e1 = C20221e0.f100007a;
            mutex.mo73557d(null);
            mutex2 = this.f52107c;
            jCurrentTimeMillis = System.currentTimeMillis();
            io3Var.f49995h = mutex2;
            io3Var.f49996i = jCurrentTimeMillis;
            io3Var.f49999l = 2;
            if (mutex2.mo73556c(null, io3Var) != objM10689f) {
                zm3Var = this.f52111g;
                if (zm3Var == null) {
                    C15526s.m79949m("adQualityDataBuilder");
                    zm3Var = null;
                }
                zm3Var2 = this.f52111g;
                if (zm3Var2 == null) {
                    C15526s.m79949m("adQualityDataBuilder");
                    zm3Var2 = null;
                }
                long jM58741I2 = jCurrentTimeMillis - zm3Var2.m58741I();
                zm3Var3 = this.f52111g;
                if (zm3Var3 == null) {
                    C15526s.m79949m("adQualityDataBuilder");
                    zm3Var3 = null;
                }
                zm3Var.m58734B(jM58741I2 - zm3Var3.m58739G());
                zm3Var4 = this.f52111g;
                if (zm3Var4 == null) {
                    C15526s.m79949m("adQualityDataBuilder");
                    zm3Var4 = null;
                }
                zm3Var4.m58743K(jCurrentTimeMillis);
                zm3Var5 = this.f52111g;
                if (zm3Var5 == null) {
                    C15526s.m79949m("adQualityDataBuilder");
                    zm3Var5 = null;
                }
                zm3Var5.m58737E(true);
                zm3Var6 = this.f52111g;
                if (zm3Var6 == null) {
                    C15526s.m79949m("adQualityDataBuilder");
                    zm3Var6 = null;
                }
                an3Var = (an3) zm3Var6.m48133v();
                mutex2.mo73557d(null);
                an3Var.getClass();
                io3Var.f49995h = an3Var;
                io3Var.f49999l = 3;
                if (m52375c(io3Var) != objM10689f) {
                    an3Var2 = an3Var;
                    if (this.f52114j.m54896a(an3Var2)) {
                        return C20221e0.f100007a;
                    }
                    String strM46363j1 = an3Var2.m46363j0();
                    strM46363j1.getClass();
                    io3Var.f49995h = null;
                    io3Var.f49999l = 4;
                    objM52372B = m52372B(strM46363j1, io3Var);
                    if (objM52372B != objM10689f) {
                        return objM52372B;
                    }
                }
            }
            return objM10689f;
        } catch (Throwable th3) {
            mutex.mo73557d(null);
            throw th3;
        }
    }

    @Override // com.google.android.gms.internal.ads.bn3
    public final void zzc() {
        l54.m52147a(this.f52105a, this.f52106b, new vn3(this, null));
    }
}
