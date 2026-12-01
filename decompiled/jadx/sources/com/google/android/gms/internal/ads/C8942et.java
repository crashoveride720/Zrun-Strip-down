package com.google.android.gms.internal.ads;

import android.view.View;
import com.umeng.analytics.pro.C11807bt;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.et */
/* JADX INFO: loaded from: classes4.dex */
public final class C8942et implements ml3 {

    /* JADX INFO: renamed from: a */
    public final vj3 f47113a;

    /* JADX INFO: renamed from: b */
    public final lk3 f47114b;

    /* JADX INFO: renamed from: c */
    public final ViewOnAttachStateChangeListenerC9464st f47115c;

    /* JADX INFO: renamed from: d */
    public final C8905dt f47116d;

    /* JADX INFO: renamed from: e */
    public final C9239ms f47117e;

    /* JADX INFO: renamed from: f */
    public final C9614wt f47118f;

    /* JADX INFO: renamed from: g */
    public final C9240mt f47119g;

    /* JADX INFO: renamed from: h */
    public final C8868ct f47120h;

    public C8942et(vj3 vj3Var, lk3 lk3Var, ViewOnAttachStateChangeListenerC9464st viewOnAttachStateChangeListenerC9464st, C8905dt c8905dt, C9239ms c9239ms, C9614wt c9614wt, C9240mt c9240mt, C8868ct c8868ct) {
        this.f47113a = vj3Var;
        this.f47114b = lk3Var;
        this.f47115c = viewOnAttachStateChangeListenerC9464st;
        this.f47116d = c8905dt;
        this.f47117e = c9239ms;
        this.f47118f = c9614wt;
        this.f47119g = c9240mt;
        this.f47120h = c8868ct;
    }

    /* JADX INFO: renamed from: a */
    public final void m48849a(View view) {
        this.f47115c.m55817a(view);
    }

    /* JADX INFO: renamed from: b */
    public final Map m48850b() {
        HashMap map = new HashMap();
        vj3 vj3Var = this.f47113a;
        C9572vp c9572vpM52339b = this.f47114b.m52339b();
        map.put(C11807bt.f67027aK, vj3Var.mo46310a());
        map.put("gms", Boolean.valueOf(vj3Var.mo46312c()));
        map.put("gv", Long.valueOf(c9572vpM52339b.m57105j1()));
        map.put("int", c9572vpM52339b.m57101h1());
        map.put("attts", Long.valueOf(c9572vpM52339b.m57111m1().m53591g0()));
        map.put("att", c9572vpM52339b.m57111m1().m53595k0());
        map.put("attkid", c9572vpM52339b.m57111m1().m53593i0());
        map.put("up", Boolean.valueOf(this.f47116d.m48350a()));
        map.put(C11807bt.f67031aO, new Throwable());
        C9240mt c9240mt = this.f47119g;
        map.put("tcq", Long.valueOf(c9240mt.m53124e()));
        map.put("tpq", Long.valueOf(c9240mt.m53123d()));
        map.put("tcv", Long.valueOf(c9240mt.m53125f()));
        map.put("tpv", Long.valueOf(c9240mt.m53126g()));
        map.put("tchv", Long.valueOf(c9240mt.m53128i()));
        map.put("tphv", Long.valueOf(c9240mt.m53127h()));
        map.put("tcc", Long.valueOf(c9240mt.m53129j()));
        map.put("tpc", Long.valueOf(c9240mt.m53130k()));
        C9239ms c9239ms = this.f47117e;
        if (c9239ms != null) {
            map.put("nt", Long.valueOf(c9239ms.m53098c()));
        }
        C9614wt c9614wt = this.f47118f;
        map.put("vs", Long.valueOf(c9614wt.m57585c()));
        map.put("vf", Long.valueOf(c9614wt.m57586d()));
        return map;
    }

    @Override // com.google.android.gms.internal.ads.ml3
    /* JADX INFO: renamed from: i */
    public final Map mo48851i() {
        HashMap map = new HashMap();
        map.put(C11807bt.f67031aO, new Throwable());
        return map;
    }

    @Override // com.google.android.gms.internal.ads.ml3
    /* JADX INFO: renamed from: j */
    public final Map mo48852j() {
        ViewOnAttachStateChangeListenerC9464st viewOnAttachStateChangeListenerC9464st = this.f47115c;
        Map mapM48850b = m48850b();
        mapM48850b.put("lts", Long.valueOf(viewOnAttachStateChangeListenerC9464st.m55819c()));
        return mapM48850b;
    }

    @Override // com.google.android.gms.internal.ads.ml3
    /* JADX INFO: renamed from: p */
    public final Map mo48853p() {
        return m48850b();
    }

    @Override // com.google.android.gms.internal.ads.ml3
    public final Map zzc() {
        Map mapM48850b = m48850b();
        mapM48850b.put("vst", this.f47120h.m47928b());
        return mapM48850b;
    }
}
