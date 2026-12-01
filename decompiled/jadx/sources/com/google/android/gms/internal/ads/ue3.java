package com.google.android.gms.internal.ads;

import ae.C0186f;
import ae.C0195o;
import android.content.Context;
import android.net.ConnectivityManager;
import com.google.android.gms.ads.internal.client.zzfp;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p515od.EnumC16748c;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.InterfaceC19328a1;
import p680vd.InterfaceC19449u0;
import p781zd.C21183m1;
import se.C18476o;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class ue3 {

    /* JADX INFO: renamed from: c */
    public final pf3 f57911c;

    /* JADX INFO: renamed from: d */
    public final pe3 f57912d;

    /* JADX INFO: renamed from: e */
    public final Context f57913e;

    /* JADX INFO: renamed from: f */
    public volatile ConnectivityManager f57914f;

    /* JADX INFO: renamed from: h */
    public final InterfaceC18466e f57916h;

    /* JADX INFO: renamed from: i */
    public AtomicInteger f57917i;

    /* JADX INFO: renamed from: g */
    public final AtomicBoolean f57915g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    public final ConcurrentMap f57909a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    public final ConcurrentMap f57910b = new ConcurrentHashMap();

    public ue3(pf3 pf3Var, pe3 pe3Var, Context context, InterfaceC18466e interfaceC18466e) {
        this.f57911c = pf3Var;
        this.f57912d = pe3Var;
        this.f57913e = context;
        this.f57916h = interfaceC18466e;
    }

    /* JADX INFO: renamed from: h */
    public static String m56549h(String str, EnumC16748c enumC16748c) {
        String strName = enumC16748c == null ? "NULL" : enumC16748c.name();
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(strName).length());
        sb2.append(str);
        sb2.append("#");
        sb2.append(strName);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m56550a(List list, InterfaceC19328a1 interfaceC19328a1) {
        try {
            if (!this.f57915g.getAndSet(true)) {
                if (this.f57914f == null) {
                    synchronized (this) {
                        if (this.f57914f == null) {
                            try {
                                this.f57914f = (ConnectivityManager) this.f57913e.getSystemService("connectivity");
                            } catch (ClassCastException e10) {
                                int i10 = C21183m1.f102850b;
                                C0195o.m908g("Failed to get connectivity manager", e10);
                            }
                        }
                    }
                }
                if (!C18476o.m89658c() || this.f57914f == null) {
                    this.f57917i = new AtomicInteger(((Integer) C19327a0.m93451c().m58502d(b40.f43537L)).intValue());
                } else {
                    try {
                        this.f57914f.registerDefaultNetworkCallback(new te3(this));
                    } catch (RuntimeException e11) {
                        int i11 = C21183m1.f102850b;
                        C0195o.m908g("Failed to register network callback", e11);
                        this.f57917i = new AtomicInteger(((Integer) C19327a0.m93451c().m58502d(b40.f43537L)).intValue());
                    }
                }
                C19070s.m92445k().m52517b(new se3(this));
            }
            List<zzfp> listM56561m = m56561m(list);
            EnumMap enumMap = new EnumMap(EnumC16748c.class);
            for (zzfp zzfpVar : listM56561m) {
                String str = zzfpVar.zza;
                EnumC16748c enumC16748cM83871a = EnumC16748c.m83871a(zzfpVar.zzb);
                of3 of3VarM54251a = this.f57911c.m54251a(zzfpVar, interfaceC19328a1);
                if (enumC16748cM83871a != null && of3VarM54251a != null) {
                    AtomicInteger atomicInteger = this.f57917i;
                    if (atomicInteger != null) {
                        of3VarM54251a.m53843J(atomicInteger.get());
                    }
                    pe3 pe3Var = this.f57912d;
                    of3VarM54251a.m53842I(pe3Var);
                    m56562n(m56549h(str, enumC16748cM83871a), of3VarM54251a);
                    enumMap.put(enumC16748cM83871a, Integer.valueOf(((Integer) C0186f.m858o(enumMap, enumC16748cM83871a, 0)).intValue() + 1));
                    pe3Var.m54225a(zzfpVar.zzd, this.f57916h.mo89628b(), new xe3(new we3(str, enumC16748cM83871a), null), "1");
                }
            }
            this.f57912d.m54226b(enumMap, this.f57916h.mo89628b(), "1");
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m56551b(String str) {
        return m56563o(str, EnumC16748c.REWARDED);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized en0 m56552c(String str) {
        return (en0) m56564p(en0.class, str, EnumC16748c.REWARDED);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized boolean m56553d(String str) {
        return m56563o(str, EnumC16748c.APP_OPEN_AD);
    }

    /* JADX INFO: renamed from: e */
    public final synchronized InterfaceC9208ly m56554e(String str) {
        return (InterfaceC9208ly) m56564p(InterfaceC9208ly.class, str, EnumC16748c.APP_OPEN_AD);
    }

    /* JADX INFO: renamed from: f */
    public final synchronized boolean m56555f(String str) {
        return m56563o(str, EnumC16748c.INTERSTITIAL);
    }

    /* JADX INFO: renamed from: g */
    public final synchronized InterfaceC19449u0 m56556g(String str) {
        return (InterfaceC19449u0) m56564p(InterfaceC19449u0.class, str, EnumC16748c.INTERSTITIAL);
    }

    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final synchronized void m56557i(boolean z10) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43384C)).booleanValue()) {
            m56558j(z10);
        }
    }

    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final synchronized void m56558j(boolean z10) {
        ConcurrentMap concurrentMap = this.f57909a;
        try {
            if (z10) {
                Iterator it = concurrentMap.values().iterator();
                while (it.hasNext()) {
                    ((of3) it.next()).m53839F();
                }
            } else {
                Iterator it2 = concurrentMap.values().iterator();
                while (it2.hasNext()) {
                    ((of3) it2.next()).m53838E();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00f4 A[Catch: all -> 0x0046, TryCatch #0 {all -> 0x0046, blocks: (B:3:0x0001, B:4:0x000f, B:6:0x0015, B:8:0x0034, B:10:0x003a, B:13:0x0049, B:14:0x004f, B:16:0x0057, B:18:0x0063, B:19:0x0072, B:20:0x0076, B:21:0x007a, B:22:0x0084, B:24:0x008a, B:26:0x009c, B:27:0x00b1, B:28:0x00bb, B:30:0x00c1, B:32:0x00e2, B:35:0x00f7, B:37:0x00fd, B:34:0x00f4), top: B:43:0x0001 }] */
    /* JADX INFO: renamed from: m */
    public final synchronized List m56561m(List list) {
        ArrayList arrayList;
        try {
            HashSet hashSet = new HashSet();
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzfp zzfpVar = (zzfp) it.next();
                String strM56549h = m56549h(zzfpVar.zza, EnumC16748c.m83871a(zzfpVar.zzb));
                hashSet.add(strM56549h);
                ConcurrentMap concurrentMap = this.f57909a;
                of3 of3Var = (of3) concurrentMap.get(strM56549h);
                if (of3Var == null) {
                    ConcurrentMap concurrentMap2 = this.f57910b;
                    if (concurrentMap2.containsKey(strM56549h)) {
                        of3 of3Var2 = (of3) concurrentMap2.get(strM56549h);
                        if (of3Var2.m53840G(zzfpVar)) {
                            of3Var2.m53856a(zzfpVar.zzd);
                            of3Var2.m53839F();
                            concurrentMap.put(strM56549h, of3Var2);
                            concurrentMap2.remove(strM56549h);
                        } else {
                            arrayList.add(zzfpVar);
                        }
                    } else {
                        arrayList.add(zzfpVar);
                    }
                } else if (of3Var.m53840G(zzfpVar)) {
                    of3Var.m53856a(zzfpVar.zzd);
                } else {
                    this.f57910b.put(strM56549h, of3Var);
                    concurrentMap.remove(strM56549h);
                    arrayList.add(zzfpVar);
                }
            }
            Iterator it2 = this.f57909a.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains((String) entry.getKey())) {
                    this.f57910b.put((String) entry.getKey(), (of3) entry.getValue());
                    it2.remove();
                }
            }
            Iterator it3 = this.f57910b.entrySet().iterator();
            while (it3.hasNext()) {
                of3 of3Var3 = (of3) ((Map.Entry) it3.next()).getValue();
                of3Var3.m53837D();
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43418E)).booleanValue()) {
                    of3Var3.m53851R();
                } else {
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43435F)).booleanValue()) {
                        of3Var3.m53851R();
                    }
                }
                if (!of3Var3.m53835B()) {
                    it3.remove();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    public final synchronized void m56562n(String str, of3 of3Var) {
        of3Var.m53876z();
        this.f57909a.put(str, of3Var);
    }

    /* JADX INFO: renamed from: o */
    public final synchronized boolean m56563o(String str, EnumC16748c enumC16748c) {
        boolean z10;
        try {
            InterfaceC18466e interfaceC18466e = this.f57916h;
            long jMo89628b = interfaceC18466e.mo89628b();
            of3 of3VarM56565q = m56565q(str, enumC16748c);
            int iM53849P = 0;
            z10 = of3VarM56565q != null && of3VarM56565q.m53835B();
            Long lValueOf = z10 ? Long.valueOf(interfaceC18466e.mo89628b()) : null;
            xe3 xe3Var = new xe3(new we3(str, enumC16748c), null);
            pe3 pe3Var = this.f57912d;
            int iM53848O = of3VarM56565q == null ? 0 : of3VarM56565q.m53848O();
            if (of3VarM56565q != null) {
                iM53849P = of3VarM56565q.m53849P();
            }
            pe3Var.m54228d(iM53848O, iM53849P, jMo89628b, lValueOf, of3VarM56565q != null ? of3VarM56565q.m53841H() : null, xe3Var, "1");
        } catch (Throwable th2) {
            throw th2;
        }
        return z10;
    }

    /* JADX INFO: renamed from: p */
    public final synchronized Object m56564p(Class cls, String str, EnumC16748c enumC16748c) {
        xe3 xe3Var = new xe3(new we3(str, enumC16748c), null);
        pe3 pe3Var = this.f57912d;
        InterfaceC18466e interfaceC18466e = this.f57916h;
        pe3Var.m54230f(interfaceC18466e.mo89628b(), xe3Var, -1, -1, "1");
        of3 of3VarM56565q = m56565q(str, enumC16748c);
        if (of3VarM56565q == null) {
            return null;
        }
        try {
            String strM53841H = of3VarM56565q.m53841H();
            Object objM53836C = of3VarM56565q.m53836C();
            Object objCast = objM53836C == null ? null : cls.cast(objM53836C);
            if (objCast != null) {
                pe3Var.m54232h(interfaceC18466e.mo89628b(), of3VarM56565q.m53848O(), of3VarM56565q.m53849P(), strM53841H, xe3Var, "1");
            }
            return objCast;
        } catch (ClassCastException e10) {
            C19070s.m92446l().m57511l(e10, "PreloadAdManager.pollAd");
            C21183m1.m98903l("Unable to cast ad to the requested type:".concat(cls.getName()), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    public final synchronized of3 m56565q(String str, EnumC16748c enumC16748c) {
        return (of3) this.f57909a.get(m56549h(str, enumC16748c));
    }
}
