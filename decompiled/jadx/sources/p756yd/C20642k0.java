package p756yd;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.h54;
import com.google.android.gms.internal.ads.kq0;
import com.google.android.gms.internal.ads.o44;
import com.google.android.gms.internal.ads.q44;
import com.google.android.gms.internal.ads.r34;
import com.google.android.gms.internal.ads.r44;
import com.google.android.gms.internal.ads.s34;
import com.google.android.gms.internal.ads.s44;
import com.google.android.gms.internal.ads.sv0;
import com.google.android.gms.internal.ads.t34;
import com.google.android.gms.internal.ads.t44;
import com.google.android.gms.internal.ads.u34;
import com.umeng.analytics.pro.C11869f;
import com.umeng.ccg.C11902a;
import java.util.HashMap;
import java.util.Map;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: renamed from: yd.k0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C20642k0 {

    /* JADX INFO: renamed from: f */
    public r44 f101489f;

    /* JADX INFO: renamed from: c */
    public sv0 f101486c = null;

    /* JADX INFO: renamed from: e */
    public boolean f101488e = false;

    /* JADX INFO: renamed from: a */
    public String f101484a = null;

    /* JADX INFO: renamed from: d */
    public t34 f101487d = null;

    /* JADX INFO: renamed from: b */
    public String f101485b = null;

    /* JADX INFO: renamed from: a */
    public final synchronized void m97222a(sv0 sv0Var, Context context) {
        this.f101486c = sv0Var;
        if (!m97223b(context)) {
            m97228g("Unable to bind", "on_play_store_bind");
            return;
        }
        HashMap map = new HashMap();
        map.put(C11902a.f67838w, "fetch_completed");
        m97230i("on_play_store_bind", map);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m97223b(Context context) {
        if (!h54.m50180a(context)) {
            return false;
        }
        try {
            this.f101487d = u34.m56414a(context);
        } catch (NullPointerException e10) {
            C21183m1.m98902k("Error connecting LMD Overlay service");
            C19070s.m92446l().m57511l(e10, "LastMileDeliveryOverlay.bindLastMileDeliveryService");
        }
        if (this.f101487d == null) {
            this.f101488e = false;
            return false;
        }
        m97233l();
        this.f101488e = true;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m97224c(sv0 sv0Var, o44 o44Var) {
        if (sv0Var == null) {
            m97228g("adWebview missing", "onLMDShow");
            return;
        }
        this.f101486c = sv0Var;
        if (!this.f101488e && !m97223b(sv0Var.getContext())) {
            m97228g("LMDOverlay not bound", "on_play_store_bind");
            return;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44129sd)).booleanValue()) {
            this.f101485b = o44Var.mo52615b();
        }
        m97233l();
        t34 t34Var = this.f101487d;
        if (t34Var != null) {
            t34Var.mo55966c(o44Var, this.f101489f);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m97225d() {
        t34 t34Var;
        if (!this.f101488e || (t34Var = this.f101487d) == null) {
            C21183m1.m98902k("LastMileDelivery not connected");
        } else {
            t34Var.mo55964a(m97234m(), this.f101489f);
            m97229h("onLMDOverlayExpand");
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m97226e() {
        t34 t34Var;
        if (!this.f101488e || (t34Var = this.f101487d) == null) {
            C21183m1.m98902k("LastMileDelivery not connected");
        } else {
            t34Var.mo55965b(m97234m(), this.f101489f);
            m97229h("onLMDOverlayCollapse");
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m97227f() {
        t34 t34Var;
        if (!this.f101488e || (t34Var = this.f101487d) == null) {
            C21183m1.m98902k("LastMileDelivery not connected");
            return;
        }
        r34 r34VarM55435c = s34.m55435c();
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44129sd)).booleanValue() || TextUtils.isEmpty(this.f101485b)) {
            String str = this.f101484a;
            if (str != null) {
                r34VarM55435c.mo51097a(str);
            } else {
                m97228g("Missing session token and/or appId", "onLMDupdate");
            }
        } else {
            r34VarM55435c.mo51098b(this.f101485b);
        }
        t34Var.mo55967d(r34VarM55435c.mo51099c(), this.f101489f);
    }

    /* JADX INFO: renamed from: g */
    public final void m97228g(String str, String str2) {
        C21183m1.m98902k(str);
        if (this.f101486c != null) {
            HashMap map = new HashMap();
            map.put("message", str);
            map.put(C11902a.f67838w, str2);
            m97230i("onError", map);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m97229h(String str) {
        m97230i(str, new HashMap());
    }

    /* JADX INFO: renamed from: i */
    public final void m97230i(final String str, final Map map) {
        kq0.f51522f.execute(new Runnable() { // from class: yd.j0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f101481a.m97232k(str, map);
            }
        });
    }

    /* JADX INFO: renamed from: j */
    public final void m97231j(q44 q44Var) {
        if (!TextUtils.isEmpty(q44Var.mo53723b())) {
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44129sd)).booleanValue()) {
                this.f101484a = q44Var.mo53723b();
            }
        }
        switch (q44Var.mo53722a()) {
            case 8152:
                m97229h("onLMDOverlayOpened");
                break;
            case 8153:
                m97229h("onLMDOverlayClicked");
                break;
            case 8155:
                m97229h("onLMDOverlayClose");
                break;
            case 8157:
                this.f101484a = null;
                this.f101485b = null;
                this.f101488e = false;
                break;
            case 8160:
            case 8161:
            case 8162:
                HashMap map = new HashMap();
                map.put(C11869f.f67394U, String.valueOf(q44Var.mo53722a()));
                m97230i("onLMDOverlayFailedToOpen", map);
                break;
        }
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m97232k(String str, Map map) {
        sv0 sv0Var = this.f101486c;
        if (sv0Var != null) {
            sv0Var.mo54430i(str, map);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m97233l() {
        if (this.f101489f == null) {
            this.f101489f = new C20638i0(this);
        }
    }

    /* JADX INFO: renamed from: m */
    public final t44 m97234m() {
        s44 s44VarM55983c = t44.m55983c();
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44129sd)).booleanValue() || TextUtils.isEmpty(this.f101485b)) {
            String str = this.f101484a;
            if (str != null) {
                s44VarM55983c.mo54101a(str);
            } else {
                m97228g("Missing session token and/or appId", "onLMDupdate");
            }
        } else {
            s44VarM55983c.mo54102b(this.f101485b);
        }
        return s44VarM55983c.mo54103c();
    }
}
