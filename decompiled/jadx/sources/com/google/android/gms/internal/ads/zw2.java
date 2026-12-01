package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class zw2 {

    /* JADX INFO: renamed from: a */
    public final Context f61335a;

    /* JADX INFO: renamed from: b */
    public final Set f61336b;

    /* JADX INFO: renamed from: c */
    public final Executor f61337c;

    /* JADX INFO: renamed from: d */
    public final hb3 f61338d;

    public zw2(Context context, Executor executor, Set set, hb3 hb3Var) {
        this.f61335a = context;
        this.f61337c = executor;
        this.f61336b = set;
        this.f61338d = hb3Var;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n m58816a(final Object obj, final Bundle bundle) {
        xa3 xa3VarM57782f = xa3.m57782f(this.f61335a, 8);
        xa3VarM57782f.mo48174k();
        Set<ww2> set = this.f61336b;
        final ArrayList arrayList = new ArrayList(set.size());
        List arrayList2 = new ArrayList();
        s30 s30Var = b40.f43432Ed;
        if (!((String) C19327a0.m93451c().m58502d(s30Var)).isEmpty()) {
            arrayList2 = Arrays.asList(((String) C19327a0.m93451c().m58502d(s30Var)).split(SystemInfoUtil.COMMA));
        }
        final Bundle bundle2 = new Bundle();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43710V2)).booleanValue() && bundle != null) {
            long jMo89628b = C19070s.m92449o().mo89628b();
            if (obj instanceof Bundle) {
                bundle.putLong(s12.CLIENT_SIGNALS_START.m55406a(), jMo89628b);
            } else {
                bundle.putLong(s12.GMS_SIGNALS_START.m55406a(), jMo89628b);
            }
        }
        for (final ww2 ww2Var : set) {
            if (!arrayList2.contains(String.valueOf(ww2Var.mo46736p()))) {
                final long jMo89627a = C19070s.m92449o().mo89627a();
                InterfaceFutureC16850n interfaceFutureC16850nMo46735k = ww2Var.mo46735k();
                interfaceFutureC16850nMo46735k.mo245e(new Runnable() { // from class: com.google.android.gms.internal.ads.xw2
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        long jMo89627a2 = C19070s.m92449o().mo89627a() - jMo89627a;
                        boolean zBooleanValue = ((Boolean) g60.f48162a.m53280e()).booleanValue();
                        Bundle bundle3 = bundle2;
                        ww2 ww2Var2 = ww2Var;
                        if (zBooleanValue) {
                            String strM58145a = y64.m58145a(ww2Var2.getClass().getCanonicalName());
                            StringBuilder sb2 = new StringBuilder(strM58145a.length() + 25 + String.valueOf(jMo89627a2).length());
                            sb2.append("Signal runtime (ms) : ");
                            sb2.append(strM58145a);
                            sb2.append(" = ");
                            sb2.append(jMo89627a2);
                            C21183m1.m98902k(sb2.toString());
                        }
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43710V2)).booleanValue()) {
                            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43814b3)).booleanValue()) {
                                synchronized (this.f59942a) {
                                    int iMo46736p = ww2Var2.mo46736p();
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(iMo46736p).length() + 3);
                                    sb3.append("sig");
                                    sb3.append(iMo46736p);
                                    bundle3.putLong(sb3.toString(), jMo89627a2);
                                }
                            }
                        }
                    }
                }, kq0.f51524h);
                arrayList.add(interfaceFutureC16850nMo46735k);
            }
        }
        InterfaceFutureC16850n interfaceFutureC16850nM50329a = jf4.m51333p(arrayList).m50329a(new Callable() { // from class: com.google.android.gms.internal.ads.yw2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                Object obj2;
                Bundle bundle3;
                Iterator it = arrayList.iterator();
                while (true) {
                    obj2 = obj;
                    if (!it.hasNext()) {
                        break;
                    }
                    vw2 vw2Var = (vw2) ((InterfaceFutureC16850n) it.next()).get();
                    if (vw2Var != null) {
                        vw2Var.mo46581a(obj2);
                    }
                }
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43710V2)).booleanValue() && (bundle3 = bundle) != null) {
                    Bundle bundle4 = bundle2;
                    long jMo89628b2 = C19070s.m92449o().mo89628b();
                    if (obj2 instanceof Bundle) {
                        bundle3.putLong(s12.CLIENT_SIGNALS_END.m55406a(), jMo89628b2);
                        bundle3.putBundle("client_sig_latency_key", bundle4);
                        return obj2;
                    }
                    bundle3.putLong(s12.GMS_SIGNALS_END.m55406a(), jMo89628b2);
                    bundle3.putBundle("gms_sig_latency_key", bundle4);
                }
                return obj2;
            }
        }, this.f61337c);
        if (kb3.m51760a()) {
            gb3.m49675d(interfaceFutureC16850nM50329a, this.f61338d, xa3VarM57782f);
        }
        return interfaceFutureC16850nM50329a;
    }
}
