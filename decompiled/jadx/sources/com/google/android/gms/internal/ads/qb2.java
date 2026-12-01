package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.C19466x;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class qb2 extends ol0 {

    /* JADX INFO: renamed from: a */
    public final Context f54896a;

    /* JADX INFO: renamed from: b */
    public final tf4 f54897b;

    /* JADX INFO: renamed from: c */
    public final zb2 f54898c;

    /* JADX INFO: renamed from: d */
    public final w21 f54899d;

    /* JADX INFO: renamed from: e */
    public final ArrayDeque f54900e;

    /* JADX INFO: renamed from: f */
    public final kb3 f54901f;

    /* JADX INFO: renamed from: g */
    public final iy0 f54902g;

    /* JADX INFO: renamed from: h */
    public final im0 f54903h;

    public qb2(Context context, tf4 tf4Var, im0 im0Var, w21 w21Var, zb2 zb2Var, ArrayDeque arrayDeque, vb2 vb2Var, kb3 kb3Var, iy0 iy0Var) {
        b40.m46816a(context);
        this.f54896a = context;
        this.f54897b = tf4Var;
        this.f54903h = im0Var;
        this.f54898c = zb2Var;
        this.f54899d = w21Var;
        this.f54900e = arrayDeque;
        this.f54901f = kb3Var;
        this.f54902g = iy0Var;
    }

    /* JADX INFO: renamed from: P0 */
    private final synchronized void m54647P0() {
        int iIntValue = ((Long) l60.f51870b.m53280e()).intValue();
        while (true) {
            ArrayDeque arrayDeque = this.f54900e;
            if (arrayDeque.size() >= iIntValue) {
                arrayDeque.removeFirst();
            }
        }
    }

    /* JADX INFO: renamed from: f6 */
    public static InterfaceFutureC16850n m54648f6(final zzcch zzcchVar, ia3 ia3Var, final zx2 zx2Var) {
        pe4 pe4Var = new pe4() { // from class: com.google.android.gms.internal.ads.eb2
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return zx2Var.mo45886a().m58816a(C19466x.m93622a().m874x((Bundle) obj), zzcchVar.zzm);
            }
        };
        return ia3Var.m46128a(ca3.GMS_SIGNALS, jf4.m51318a(zzcchVar.zza)).m58567c(pe4Var).m58566b(new h93() { // from class: com.google.android.gms.internal.ads.fb2
            @Override // com.google.android.gms.internal.ads.h93
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Object mo48183a(Object obj) {
                JSONObject jSONObject = (JSONObject) obj;
                C21183m1.m98902k("Ad request signals:");
                C21183m1.m98902k(jSONObject.toString(2));
                return jSONObject;
            }
        }).m58573i();
    }

    /* JADX INFO: renamed from: g6 */
    public static InterfaceFutureC16850n m54649g6(InterfaceFutureC16850n interfaceFutureC16850n, ia3 ia3Var, qf0 qf0Var, hb3 hb3Var, xa3 xa3Var) {
        gf0 gf0VarM54682a = qf0Var.m54682a("AFMA_getAdDictionary", nf0.f53311a, new if0() { // from class: com.google.android.gms.internal.ads.kb2
            @Override // com.google.android.gms.internal.ads.if0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Object mo50706a(JSONObject jSONObject) {
                return new cm0(jSONObject);
            }
        });
        gb3.m49673b(interfaceFutureC16850n, xa3Var);
        p93 p93VarM58573i = ia3Var.m46128a(ca3.BUILD_URL, interfaceFutureC16850n).m58567c(gf0VarM54682a).m58573i();
        gb3.m49677f(p93VarM58573i, hb3Var, xa3Var);
        return p93VarM58573i;
    }

    @Override // com.google.android.gms.internal.ads.pl0
    /* JADX INFO: renamed from: A3 */
    public final void mo53506A3(zzcch zzcchVar, sl0 sl0Var) {
        Bundle bundle;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43710V2)).booleanValue() && (bundle = zzcchVar.zzm) != null) {
            bundle.putLong(s12.SERVICE_CONNECTED.m55406a(), C19070s.m92449o().mo89628b());
        }
        m54655h6(m54653d6(zzcchVar, Binder.getCallingUid()), sl0Var, zzcchVar);
    }

    @Override // com.google.android.gms.internal.ads.pl0
    /* JADX INFO: renamed from: F1 */
    public final void mo54298F1(zzcbq zzcbqVar, tl0 tl0Var) {
        if (!((Boolean) u60.f57787a.m53280e()).booleanValue()) {
            if (tl0Var != null) {
                try {
                    tl0Var.m56170R1("", zzcbqVar);
                    return;
                } catch (RemoteException e10) {
                    C21183m1.m98903l("Service can't call client", e10);
                    return;
                }
            }
            return;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43652Rc)).booleanValue()) {
            Context context = this.f54896a;
            int callingUid = Binder.getCallingUid();
            if (context != null && context.getPackageManager() != null) {
                context.getPackageManager().getNameForUid(callingUid);
            }
        }
        this.f54899d.mo52541v();
        jf4.m51336s(jf4.m51318a(null), new za2(this, tl0Var, zzcbqVar), kq0.f51524h);
    }

    @Override // com.google.android.gms.internal.ads.pl0
    /* JADX INFO: renamed from: H5 */
    public final void mo53507H5(String str, sl0 sl0Var) {
        m54655h6(m54652c6(str), sl0Var, null);
    }

    @Override // com.google.android.gms.internal.ads.pl0
    /* JADX INFO: renamed from: K */
    public final void mo53508K(String str) throws RemoteException {
        int callingUid = Binder.getCallingUid();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43899fg)).booleanValue()) {
            String str2 = (String) C19327a0.m93451c().m58502d(b40.f43917gg);
            if (str2.isEmpty()) {
                return;
            }
            Iterable<String> iterableM57267f = w64.m57262a(u54.m56421d(',')).m57267f(str2);
            C21183m1.m98902k("AdRequestServiceImpl: Preconnecting");
            for (String str3 : iterableM57267f) {
                Context context = this.f54896a;
                ub2 ub2Var = new ub2(context, str, this.f54903h, callingUid, "HEAD");
                HashMap map = new HashMap();
                map.put("User-Agent", C19070s.m92441g().m98852P(context, str));
                try {
                    tb2 tb2VarM56495b = ub2Var.mo48183a(new sb2(str3, 30000, map, new byte[0], "", false));
                    if (tb2VarM56495b.f56932a != 200) {
                        int i10 = tb2VarM56495b.f56932a;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 32);
                        sb2.append("Unexpected preconnect response: ");
                        sb2.append(i10);
                        throw new RemoteException(sb2.toString());
                    }
                } catch (Exception e10) {
                    throw new RemoteException(e10.getMessage());
                }
            }
        }
    }

    /* JADX INFO: renamed from: a6 */
    public final InterfaceFutureC16850n m54650a6(final zzcch zzcchVar, int i10) {
        lb2 lb2VarM54657j6;
        p93 p93VarM58573i;
        hf0 hf0VarM92456v = C19070s.m92456v();
        Context context = this.f54896a;
        qf0 qf0VarM50326a = hf0VarM92456v.m50326a(context, VersionInfoParcel.forPackage(), this.f54901f);
        zx2 zx2VarMo52540a = this.f54899d.mo52540a(zzcchVar, i10);
        gf0 gf0VarM54682a = qf0VarM50326a.m54682a("google.afma.response.normalize", nb2.f53239d, nf0.f53312b);
        if (((Boolean) l60.f51869a.m53280e()).booleanValue()) {
            lb2VarM54657j6 = m54657j6(zzcchVar.zzh);
            if (lb2VarM54657j6 == null) {
                C21183m1.m98902k("Request contained a PoolKey but no matching parameters were found.");
            }
        } else {
            String str = zzcchVar.zzj;
            lb2VarM54657j6 = null;
            if (str != null && !str.isEmpty()) {
                C21183m1.m98902k("Request contained a PoolKey but split request is disabled.");
            }
        }
        lb2 lb2Var = lb2VarM54657j6;
        xa3 xa3VarM57782f = lb2Var == null ? xa3.m57782f(context, 9) : lb2Var.f51929d;
        hb3 hb3VarMo45889d = zx2VarMo52540a.mo45889d();
        hb3VarMo45889d.m50290b(zzcchVar.zza.getStringArrayList("ad_types"));
        yb2 yb2Var = new yb2(zzcchVar.zzg, hb3VarMo45889d, xa3VarM57782f, this.f54902g);
        ub2 ub2Var = new ub2(context, zzcchVar.zzb.afmaVersion, this.f54903h, i10, null);
        ia3 ia3VarMo45888c = zx2VarMo52540a.mo45888c();
        xa3 xa3VarM57782f2 = xa3.m57782f(context, 11);
        if (lb2Var == null) {
            final InterfaceFutureC16850n interfaceFutureC16850nM54648f6 = m54648f6(zzcchVar, ia3VarMo45888c, zx2VarMo52540a);
            final InterfaceFutureC16850n interfaceFutureC16850nM54649g6 = m54649g6(interfaceFutureC16850nM54648f6, ia3VarMo45888c, qf0VarM50326a, hb3VarMo45889d, xa3VarM57782f);
            xa3 xa3VarM57782f3 = xa3.m57782f(context, 10);
            final p93 p93VarM58573i2 = ia3VarMo45888c.m46129b(ca3.HTTP, interfaceFutureC16850nM54649g6, interfaceFutureC16850nM54648f6).m55006a(new Callable() { // from class: com.google.android.gms.internal.ads.jb2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    Bundle bundle;
                    cm0 cm0Var = (cm0) interfaceFutureC16850nM54649g6.get();
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43710V2)).booleanValue() && (bundle = zzcchVar.zzm) != null) {
                        bundle.putLong(s12.GET_AD_DICTIONARY_SDKCORE_START.m55406a(), cm0Var.m47852j());
                        bundle.putLong(s12.GET_AD_DICTIONARY_SDKCORE_END.m55406a(), cm0Var.m47853k());
                    }
                    return new wb2((JSONObject) interfaceFutureC16850nM54648f6.get(), cm0Var);
                }
            }).m58566b(yb2Var).m58566b(gb3.m49674c(xa3VarM57782f3)).m58566b(ub2Var).m58573i();
            gb3.m49675d(p93VarM58573i2, hb3VarMo45889d, xa3VarM57782f3);
            gb3.m49673b(p93VarM58573i2, xa3VarM57782f2);
            p93VarM58573i = ia3VarMo45888c.m46129b(ca3.PRE_PROCESS, interfaceFutureC16850nM54648f6, interfaceFutureC16850nM54649g6, p93VarM58573i2).m55006a(new Callable() { // from class: com.google.android.gms.internal.ads.cb2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    Bundle bundle;
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43710V2)).booleanValue() && (bundle = zzcchVar.zzm) != null) {
                        bundle.putLong(s12.HTTP_RESPONSE_READY.m55406a(), C19070s.m92449o().mo89628b());
                    }
                    return new nb2((tb2) p93VarM58573i2.get(), (JSONObject) interfaceFutureC16850nM54648f6.get(), (cm0) interfaceFutureC16850nM54649g6.get());
                }
            }).m58567c(gf0VarM54682a).m58573i();
        } else {
            wb2 wb2Var = new wb2(lb2Var.f51927b, lb2Var.f51926a);
            xa3 xa3VarM57782f4 = xa3.m57782f(context, 10);
            final p93 p93VarM58573i3 = ia3VarMo45888c.m46128a(ca3.HTTP, jf4.m51318a(wb2Var)).m58566b(yb2Var).m58566b(gb3.m49674c(xa3VarM57782f4)).m58566b(ub2Var).m58573i();
            gb3.m49675d(p93VarM58573i3, hb3VarMo45889d, xa3VarM57782f4);
            final InterfaceFutureC16850n interfaceFutureC16850nM51318a = jf4.m51318a(lb2Var);
            gb3.m49673b(p93VarM58573i3, xa3VarM57782f2);
            p93VarM58573i = ia3VarMo45888c.m46129b(ca3.PRE_PROCESS, p93VarM58573i3, interfaceFutureC16850nM51318a).m55006a(new Callable() { // from class: com.google.android.gms.internal.ads.db2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    tb2 tb2Var = (tb2) p93VarM58573i3.get();
                    InterfaceFutureC16850n interfaceFutureC16850n = interfaceFutureC16850nM51318a;
                    return new nb2(tb2Var, ((lb2) interfaceFutureC16850n.get()).f51927b, ((lb2) interfaceFutureC16850n.get()).f51926a);
                }
            }).m58567c(gf0VarM54682a).m58573i();
        }
        gb3.m49675d(p93VarM58573i, hb3VarMo45889d, xa3VarM57782f2);
        return p93VarM58573i;
    }

    /* JADX INFO: renamed from: b6 */
    public final InterfaceFutureC16850n m54651b6(final zzcch zzcchVar, int i10) {
        if (!((Boolean) l60.f51869a.m53280e()).booleanValue()) {
            return jf4.m51320c(new Exception("Split request is disabled."));
        }
        zzfof zzfofVar = zzcchVar.zzi;
        if (zzfofVar == null) {
            return jf4.m51320c(new Exception("Pool configuration missing from request."));
        }
        if (zzfofVar.zzc == 0 || zzfofVar.zzd == 0) {
            return jf4.m51320c(new Exception("Caching is disabled."));
        }
        Context context = this.f54896a;
        qf0 qf0VarM50326a = C19070s.m92456v().m50326a(context, VersionInfoParcel.forPackage(), this.f54901f);
        zx2 zx2VarMo52540a = this.f54899d.mo52540a(zzcchVar, i10);
        ia3 ia3VarMo45888c = zx2VarMo52540a.mo45888c();
        final InterfaceFutureC16850n interfaceFutureC16850nM54648f6 = m54648f6(zzcchVar, ia3VarMo45888c, zx2VarMo52540a);
        hb3 hb3VarMo45889d = zx2VarMo52540a.mo45889d();
        final xa3 xa3VarM57782f = xa3.m57782f(context, 9);
        final InterfaceFutureC16850n interfaceFutureC16850nM54649g6 = m54649g6(interfaceFutureC16850nM54648f6, ia3VarMo45888c, qf0VarM50326a, hb3VarMo45889d, xa3VarM57782f);
        return ia3VarMo45888c.m46129b(ca3.GET_URL_AND_CACHE_KEY, interfaceFutureC16850nM54648f6, interfaceFutureC16850nM54649g6).m55006a(new Callable() { // from class: com.google.android.gms.internal.ads.gb2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f48251a.m54654e6(interfaceFutureC16850nM54649g6, interfaceFutureC16850nM54648f6, zzcchVar, xa3VarM57782f);
            }
        }).m58573i();
    }

    /* JADX INFO: renamed from: c6 */
    public final InterfaceFutureC16850n m54652c6(String str) {
        if (((Boolean) l60.f51869a.m53280e()).booleanValue()) {
            return m54657j6(str) == null ? jf4.m51320c(new Exception("URL to be removed not found for cache key: ".concat(String.valueOf(str)))) : jf4.m51318a(new ab2(this));
        }
        return jf4.m51320c(new Exception("Split request is disabled."));
    }

    /* JADX INFO: renamed from: d6 */
    public final InterfaceFutureC16850n m54653d6(final zzcch zzcchVar, int i10) {
        hf0 hf0VarM92456v = C19070s.m92456v();
        Context context = this.f54896a;
        qf0 qf0VarM50326a = hf0VarM92456v.m50326a(context, VersionInfoParcel.forPackage(), this.f54901f);
        if (!((Boolean) s60.f56255a.m53280e()).booleanValue()) {
            return jf4.m51320c(new Exception("Signal collection disabled."));
        }
        zx2 zx2VarMo52540a = this.f54899d.mo52540a(zzcchVar, i10);
        final zw2 zw2VarMo45887b = zx2VarMo52540a.mo45887b();
        gf0 gf0VarM54682a = qf0VarM50326a.m54682a("google.afma.request.getSignals", nf0.f53311a, nf0.f53312b);
        xa3 xa3VarM57782f = xa3.m57782f(context, 22);
        ia3 ia3VarMo45888c = zx2VarMo52540a.mo45888c();
        ca3 ca3Var = ca3.GET_SIGNALS;
        Bundle bundle = zzcchVar.zza;
        p93 p93VarM58573i = ia3VarMo45888c.m46128a(ca3Var, jf4.m51318a(bundle)).m58566b(gb3.m49674c(xa3VarM57782f)).m58567c(new pe4() { // from class: com.google.android.gms.internal.ads.hb2
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) throws JSONException {
                return zw2VarMo45887b.m58816a(C19466x.m93622a().m874x((Bundle) obj), zzcchVar.zzm);
            }
        }).m58574j(ca3.JS_SIGNALS).m58567c(gf0VarM54682a).m58573i();
        hb3 hb3VarMo45889d = zx2VarMo52540a.mo45889d();
        hb3VarMo45889d.m50290b(bundle.getStringArrayList("ad_types"));
        hb3VarMo45889d.m50292d(bundle.getBundle("extras"));
        gb3.m49676e(p93VarM58573i, hb3VarMo45889d, xa3VarM57782f);
        if (((Boolean) e60.f46782j.m53280e()).booleanValue()) {
            final zb2 zb2Var = this.f54898c;
            Objects.requireNonNull(zb2Var);
            p93VarM58573i.mo245e(new Runnable() { // from class: com.google.android.gms.internal.ads.ob2
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zb2Var.m58612a();
                }
            }, this.f54897b);
        }
        return p93VarM58573i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e6 */
    public final /* synthetic */ InputStream m54654e6(InterfaceFutureC16850n interfaceFutureC16850n, InterfaceFutureC16850n interfaceFutureC16850n2, zzcch zzcchVar, xa3 xa3Var) {
        String strM47851i = ((cm0) interfaceFutureC16850n.get()).m47851i();
        m54656i6(new lb2((cm0) interfaceFutureC16850n.get(), (JSONObject) interfaceFutureC16850n2.get(), zzcchVar.zzh, strM47851i, xa3Var));
        return new ByteArrayInputStream(strM47851i.getBytes(StandardCharsets.UTF_8));
    }

    /* JADX INFO: renamed from: h6 */
    public final void m54655h6(InterfaceFutureC16850n interfaceFutureC16850n, sl0 sl0Var, zzcch zzcchVar) {
        jf4.m51336s(jf4.m51327j(interfaceFutureC16850n, new pe4(this) { // from class: com.google.android.gms.internal.ads.ib2
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return jf4.m51318a(v63.m56858a((InputStream) obj));
            }
        }, kq0.f51517a), new bb2(this, zzcchVar, sl0Var), kq0.f51524h);
    }

    /* JADX INFO: renamed from: i6 */
    public final synchronized void m54656i6(lb2 lb2Var) {
        m54647P0();
        this.f54900e.addLast(lb2Var);
    }

    /* JADX INFO: renamed from: j6 */
    public final synchronized lb2 m54657j6(String str) {
        Iterator it = this.f54900e.iterator();
        while (it.hasNext()) {
            lb2 lb2Var = (lb2) it.next();
            if (lb2Var.f51928c.equals(str)) {
                it.remove();
                return lb2Var;
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.pl0
    /* JADX INFO: renamed from: n3 */
    public final void mo53509n3(zzcch zzcchVar, sl0 sl0Var) {
        m54655h6(m54651b6(zzcchVar, Binder.getCallingUid()), sl0Var, zzcchVar);
    }

    @Override // com.google.android.gms.internal.ads.pl0
    /* JADX INFO: renamed from: v2 */
    public final void mo53510v2(zzcch zzcchVar, sl0 sl0Var) {
        Bundle bundle;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43710V2)).booleanValue() && (bundle = zzcchVar.zzm) != null) {
            bundle.putLong(s12.SERVICE_CONNECTED.m55406a(), C19070s.m92449o().mo89628b());
        }
        InterfaceFutureC16850n interfaceFutureC16850nM54650a6 = m54650a6(zzcchVar, Binder.getCallingUid());
        m54655h6(interfaceFutureC16850nM54650a6, sl0Var, zzcchVar);
        if (((Boolean) e60.f46781i.m53280e()).booleanValue()) {
            final zb2 zb2Var = this.f54898c;
            Objects.requireNonNull(zb2Var);
            interfaceFutureC16850nM54650a6.mo245e(new Runnable() { // from class: com.google.android.gms.internal.ads.pb2
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zb2Var.m58612a();
                }
            }, this.f54897b);
        }
    }
}
