package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.net.ConnectivityManager;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.android.gms.ads.internal.client.zzfp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p515od.EnumC16748c;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.InterfaceC19342c1;
import p680vd.InterfaceC19449u0;
import p781zd.C21183m1;
import p781zd.InterfaceC21190o1;
import se.C18476o;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class ee3 {

    /* JADX INFO: renamed from: a */
    public final Map f46918a;

    /* JADX INFO: renamed from: b */
    public final pf3 f46919b;

    /* JADX INFO: renamed from: c */
    public final pe3 f46920c;

    /* JADX INFO: renamed from: d */
    public final Context f46921d;

    /* JADX INFO: renamed from: e */
    public volatile ConnectivityManager f46922e;

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f46923f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g */
    public final InterfaceC18466e f46924g;

    /* JADX INFO: renamed from: h */
    public AtomicInteger f46925h;

    /* JADX INFO: renamed from: i */
    public final zd3 f46926i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC21190o1 f46927j;

    public ee3(pf3 pf3Var, pe3 pe3Var, Context context, InterfaceC18466e interfaceC18466e, zd3 zd3Var, InterfaceC21190o1 interfaceC21190o1) {
        HashMap map = new HashMap();
        this.f46918a = map;
        map.put(EnumC16748c.APP_OPEN_AD, new HashMap());
        map.put(EnumC16748c.INTERSTITIAL, new HashMap());
        map.put(EnumC16748c.REWARDED, new HashMap());
        this.f46919b = pf3Var;
        this.f46920c = pe3Var;
        this.f46921d = context;
        this.f46924g = interfaceC18466e;
        this.f46926i = zd3Var;
        this.f46927j = interfaceC21190o1;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m48701a(String str, zzfp zzfpVar, InterfaceC19342c1 interfaceC19342c1) {
        int iMo98921a0;
        if (!this.f46923f.getAndSet(true)) {
            if (this.f46922e == null) {
                synchronized (this) {
                    if (this.f46922e == null) {
                        try {
                            this.f46922e = (ConnectivityManager) this.f46921d.getSystemService("connectivity");
                        } catch (ClassCastException e10) {
                            int i10 = C21183m1.f102850b;
                            C0195o.m908g("Failed to get connectivity manager", e10);
                        }
                    }
                }
            }
            if (!C18476o.m89658c() || this.f46922e == null) {
                this.f46925h = new AtomicInteger(((Integer) C19327a0.m93451c().m58502d(b40.f43537L)).intValue());
            } else {
                try {
                    this.f46922e.registerDefaultNetworkCallback(new ce3(this));
                } catch (RuntimeException e11) {
                    int i11 = C21183m1.f102850b;
                    C0195o.m908g("Failed to register network callback", e11);
                    this.f46925h = new AtomicInteger(((Integer) C19327a0.m93451c().m58502d(b40.f43537L)).intValue());
                }
            }
            C19070s.m92445k().m52517b(new de3(this));
        }
        EnumC16748c enumC16748cM83871a = EnumC16748c.m83871a(zzfpVar.zzb);
        if (enumC16748cM83871a == null) {
            return false;
        }
        Map map = this.f46918a;
        synchronized (map) {
            try {
                if (map.containsKey(enumC16748cM83871a)) {
                    if (!((Map) map.get(enumC16748cM83871a)).containsKey(str)) {
                        if (m48715o(enumC16748cM83871a)) {
                            if (zzfpVar.zze) {
                                if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43673T)).booleanValue() && (iMo98921a0 = this.f46927j.mo98921a0()) > 0) {
                                    zzfpVar = zzfpVar.zza(iMo98921a0);
                                }
                            }
                            of3 of3VarM54252b = this.f46919b.m54252b(str, zzfpVar, interfaceC19342c1);
                            if (of3VarM54252b != null) {
                                AtomicInteger atomicInteger = this.f46925h;
                                if (atomicInteger != null) {
                                    of3VarM54252b.m53843J(atomicInteger.get());
                                }
                                pe3 pe3Var = this.f46920c;
                                of3VarM54252b.m53842I(pe3Var);
                                synchronized (map) {
                                    if (!((Map) map.get(enumC16748cM83871a)).containsKey(str) && m48715o(enumC16748cM83871a)) {
                                        ((Map) map.get(enumC16748cM83871a)).put(str, of3VarM54252b);
                                        zd3 zd3Var = this.f46926i;
                                        if (zd3Var != null) {
                                            zd3Var.m58640f(str, enumC16748cM83871a, of3VarM54252b);
                                        } else {
                                            of3VarM54252b.m53876z();
                                        }
                                        we3 we3Var = new we3(zzfpVar.zza, enumC16748cM83871a);
                                        we3Var.m57374a(str);
                                        pe3Var.m54225a(zzfpVar.zzd, this.f46924g.mo89628b(), new xe3(we3Var, null), SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m48702b(EnumC16748c enumC16748c, String str) {
        xe3 xe3Var;
        InterfaceC18466e interfaceC18466e = this.f46924g;
        long jMo89628b = interfaceC18466e.mo89628b();
        Map map = this.f46918a;
        synchronized (map) {
            try {
                if (!map.containsKey(enumC16748c)) {
                    return false;
                }
                of3 of3Var = (of3) ((Map) map.get(enumC16748c)).get(str);
                String strM53841H = of3Var == null ? null : of3Var.m53841H();
                boolean z10 = strM53841H != null && enumC16748c.equals(of3Var.m53846M());
                Long lValueOf = z10 ? Long.valueOf(interfaceC18466e.mo89628b()) : null;
                if (of3Var == null) {
                    xe3Var = null;
                } else {
                    we3 we3Var = new we3(of3Var.m53847N(), enumC16748c);
                    we3Var.m57374a(str);
                    xe3Var = new xe3(we3Var, null);
                }
                this.f46920c.m54228d(of3Var == null ? 0 : of3Var.m53848O(), of3Var != null ? of3Var.m53849P() : 0, jMo89628b, lValueOf, strM53841H, xe3Var, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                return z10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final en0 m48703c(String str) {
        return (en0) m48714n(en0.class, EnumC16748c.REWARDED, str);
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC9208ly m48704d(String str) {
        return (InterfaceC9208ly) m48714n(InterfaceC9208ly.class, EnumC16748c.APP_OPEN_AD, str);
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC19449u0 m48705e(String str) {
        return (InterfaceC19449u0) m48714n(InterfaceC19449u0.class, EnumC16748c.INTERSTITIAL, str);
    }

    /* JADX INFO: renamed from: f */
    public final zzfp m48706f(EnumC16748c enumC16748c, String str) {
        Map map = this.f46918a;
        synchronized (map) {
            try {
                if (map.containsKey(enumC16748c)) {
                    of3 of3Var = (of3) ((Map) map.get(enumC16748c)).get(str);
                    this.f46920c.m54239o(this.f46924g.mo89628b(), str, of3Var == null ? null : of3Var.m53847N(), enumC16748c, of3Var == null ? -1 : of3Var.m53848O(), of3Var != null ? of3Var.m53849P() : -1);
                    if (of3Var != null) {
                        return of3Var.m53844K();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final int m48707g(EnumC16748c enumC16748c, String str) {
        Map map = this.f46918a;
        synchronized (map) {
            try {
                if (!map.containsKey(enumC16748c)) {
                    return 0;
                }
                of3 of3Var = (of3) ((Map) map.get(enumC16748c)).get(str);
                int iM53849P = of3Var != null ? of3Var.m53849P() : 0;
                this.f46920c.m54240p(iM53849P, this.f46924g.mo89628b(), str, of3Var == null ? null : of3Var.m53847N(), enumC16748c, of3Var == null ? -1 : of3Var.m53848O());
                return iM53849P;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final Map m48708h(int i10) {
        HashMap map = new HashMap();
        Map map2 = this.f46918a;
        EnumC16748c enumC16748cM83871a = EnumC16748c.m83871a(i10);
        synchronized (map2) {
            if (enumC16748cM83871a != null) {
                try {
                    if (map2.containsKey(enumC16748cM83871a)) {
                        for (of3 of3Var : ((Map) map2.get(enumC16748cM83871a)).values()) {
                            map.put(of3Var.m53845L(), of3Var.m53844K());
                        }
                        this.f46920c.m54238n(enumC16748cM83871a, this.f46924g.mo89628b(), map.size());
                        return map;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return map;
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m48709i(EnumC16748c enumC16748c, String str) {
        Map map = this.f46918a;
        synchronized (map) {
            try {
                if (!map.containsKey(enumC16748c)) {
                    return false;
                }
                of3 of3Var = (of3) ((Map) map.get(enumC16748c)).remove(str);
                if (of3Var == null) {
                    return false;
                }
                of3Var.m53837D();
                zd3 zd3Var = this.f46926i;
                if (zd3Var != null) {
                    zd3Var.m58641g(of3Var);
                }
                int iM53849P = of3Var.m53849P();
                of3Var.m53851R();
                this.f46920c.m54237m(this.f46924g.mo89628b(), str, of3Var.m53847N(), enumC16748c, of3Var.m53848O(), iM53849P);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m48710j(int i10) {
        EnumC16748c enumC16748cM83871a = EnumC16748c.m83871a(i10);
        if (enumC16748cM83871a == null) {
            return;
        }
        Map map = this.f46918a;
        synchronized (map) {
            try {
                if (map.containsKey(enumC16748cM83871a)) {
                    Map map2 = (Map) map.get(enumC16748cM83871a);
                    int size = map2.size();
                    if (size == 0) {
                        return;
                    }
                    m94 m94VarM52742y = m94.m52742y(map2.values());
                    map2.clear();
                    int size2 = m94VarM52742y.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        of3 of3Var = (of3) m94VarM52742y.get(i11);
                        if (of3Var != null) {
                            of3Var.m53837D();
                            zd3 zd3Var = this.f46926i;
                            if (zd3Var != null) {
                                zd3Var.m58641g(of3Var);
                            }
                            of3Var.m53851R();
                            String strValueOf = String.valueOf(of3Var.m53845L());
                            int i12 = C21183m1.f102850b;
                            C0195o.m906e("Destroyed ad preloader for preloadId: ".concat(strValueOf));
                        }
                    }
                    String strConcat = "Destroyed all ad preloaders for ad format: ".concat(enumC16748cM83871a.toString());
                    int i13 = C21183m1.f102850b;
                    C0195o.m906e(strConcat);
                    this.f46920c.m54236l(this.f46924g.mo89628b(), enumC16748cM83871a, size);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m48711k(boolean z10) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43384C)).booleanValue()) {
            m48712l(z10);
        }
    }

    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void m48712l(boolean z10) {
        ArrayList arrayList = new ArrayList();
        Map map = this.f46918a;
        synchronized (map) {
            try {
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    arrayList.addAll(((Map) it.next()).values());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            of3 of3Var = (of3) arrayList.get(i10);
            if (z10) {
                of3Var.m53839F();
            } else {
                of3Var.m53838E();
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final Object m48714n(Class cls, EnumC16748c enumC16748c, String str) {
        pe3 pe3Var = this.f46920c;
        InterfaceC18466e interfaceC18466e = this.f46924g;
        pe3Var.m54229e(interfaceC18466e.mo89628b(), SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        Map map = this.f46918a;
        synchronized (map) {
            try {
                if (!map.containsKey(enumC16748c)) {
                    return null;
                }
                of3 of3Var = (of3) ((Map) map.get(enumC16748c)).get(str);
                if (of3Var != null && enumC16748c.equals(of3Var.m53846M())) {
                    we3 we3Var = new we3(of3Var.m53847N(), of3Var.m53846M());
                    we3Var.m57374a(str);
                    xe3 xe3Var = new xe3(we3Var, null);
                    pe3Var.m54230f(interfaceC18466e.mo89628b(), xe3Var, of3Var.m53848O(), of3Var.m53849P(), SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                    try {
                        String strM53841H = of3Var.m53841H();
                        Object objM53836C = of3Var.m53836C();
                        Object objCast = objM53836C == null ? null : cls.cast(objM53836C);
                        if (objCast == null) {
                            return objCast;
                        }
                        pe3Var.m54232h(interfaceC18466e.mo89628b(), of3Var.m53848O(), of3Var.m53849P(), strM53841H, xe3Var, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                        return objCast;
                    } catch (ClassCastException e10) {
                        C19070s.m92446l().m57511l(e10, "PreloadAdManager.pollAd");
                        C21183m1.m98903l("Unable to cast ad to the requested type:".concat(cls.getName()), e10);
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m48715o(EnumC16748c enumC16748c) {
        int iMax;
        Map map = this.f46918a;
        int size = map.containsKey(enumC16748c) ? ((Map) map.get(enumC16748c)).size() : 0;
        int iOrdinal = enumC16748c.ordinal();
        if (iOrdinal == 1) {
            iMax = Math.max(((Integer) C19327a0.m93451c().m58502d(b40.f43492I5)).intValue(), 1);
        } else if (iOrdinal == 2) {
            iMax = Math.max(((Integer) C19327a0.m93451c().m58502d(b40.f43509J5)).intValue(), 1);
        } else if (iOrdinal != 5) {
            iMax = 0;
        } else {
            iMax = Math.max(((Integer) C19327a0.m93451c().m58502d(b40.f43526K5)).intValue(), 1);
        }
        return size < iMax;
    }
}
