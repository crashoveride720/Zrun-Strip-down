package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.view.ViewGroup;
import be.AbstractC1586a;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.nativead.NativeAd;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import me.AbstractC15978a;
import p332fe.C13666c;
import p457le.AbstractC15720c;
import p457le.InterfaceC15719b;
import p515od.AbstractC16759l;
import p515od.C16753f;
import p515od.C16761n;
import p515od.C16766s;
import p515od.C16769v;
import p515od.InterfaceC16764q;
import p559pd.C17452b;
import p577qd.AbstractC17654a;
import p657ud.C19070s;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.AbstractBinderC19427q2;
import p680vd.C19327a0;
import p680vd.InterfaceC19457v2;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class q62 extends AbstractBinderC19427q2 {

    /* JADX INFO: renamed from: a */
    public final Map f54838a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final Context f54839b;

    /* JADX INFO: renamed from: c */
    public final WeakReference f54840c;

    /* JADX INFO: renamed from: d */
    public final e62 f54841d;

    /* JADX INFO: renamed from: e */
    public final tf4 f54842e;

    /* JADX INFO: renamed from: f */
    public t52 f54843f;

    public q62(Context context, WeakReference weakReference, e62 e62Var, t62 t62Var, tf4 tf4Var) {
        this.f54839b = context;
        this.f54840c = weakReference;
        this.f54841d = e62Var;
        this.f54842e = tf4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final synchronized void m54608n(String str) {
        try {
            jf4.m51336s(this.f54843f.m56004o(str), new l62(this), this.f54842e);
        } catch (NullPointerException e10) {
            C19070s.m92446l().m57511l(e10, "OutOfContextTester.setAdAsOutOfContext");
            this.f54841d.m48565d();
        }
    }

    /* JADX INFO: renamed from: i6 */
    public static String m54600i6(Object obj) {
        C16766s c16766sMo45573c;
        InterfaceC19457v2 interfaceC19457v2M83934g;
        if (obj instanceof C16761n) {
            c16766sMo45573c = ((C16761n) obj).m83916f();
        } else if (obj instanceof AbstractC17654a) {
            c16766sMo45573c = ((AbstractC17654a) obj).mo50479a();
        } else if (obj instanceof AbstractC1586a) {
            c16766sMo45573c = ((AbstractC1586a) obj).mo8274a();
        } else if (obj instanceof AbstractC15720c) {
            c16766sMo45573c = ((AbstractC15720c) obj).mo53521a();
        } else if (obj instanceof AbstractC15978a) {
            c16766sMo45573c = ((AbstractC15978a) obj).mo57907a();
        } else if (obj instanceof AdView) {
            c16766sMo45573c = ((AdView) obj).getResponseInfo();
        } else {
            if (!(obj instanceof NativeAd)) {
                return "";
            }
            c16766sMo45573c = ((NativeAd) obj).mo45573c();
        }
        if (c16766sMo45573c == null || (interfaceC19457v2M83934g = c16766sMo45573c.m83934g()) == null) {
            return "";
        }
        try {
            return interfaceC19457v2M83934g.mo51275I0();
        } catch (RemoteException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a6 */
    public final void m54601a6(t52 t52Var) {
        this.f54843f = t52Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: b6 */
    public final synchronized void m54602b6(s62 s62Var) {
        try {
            String strM55508b = s62Var.m55508b();
            switch (strM55508b.hashCode()) {
                case -1999289321:
                    if (strM55508b.equals("NATIVE")) {
                        final String strM55507a = s62Var.m55507a();
                        C16753f.a aVar = new C16753f.a(m54607h6(), strM55507a);
                        aVar.m83878b(new NativeAd.InterfaceC8608c() { // from class: com.google.android.gms.internal.ads.o62
                            @Override // com.google.android.gms.ads.nativead.NativeAd.InterfaceC8608c
                            /* JADX INFO: renamed from: a */
                            public final /* synthetic */ void mo45575a(NativeAd nativeAd) {
                                this.f53700a.m54604d6(strM55507a, nativeAd);
                            }
                        });
                        aVar.m83879c(new k62(this));
                        C13666c c13666cM55511e = s62Var.m55511e();
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43858db)).booleanValue() && c13666cM55511e != null) {
                            aVar.m83880d(c13666cM55511e);
                        }
                        aVar.m83877a().m83874a(s62Var.m55509c());
                        return;
                    }
                    break;
                case -1372958932:
                    if (strM55508b.equals("INTERSTITIAL")) {
                        String strM55507a2 = s62Var.m55507a();
                        AbstractC1586a.m8273b(m54607h6(), strM55507a2, s62Var.m55509c(), new h62(this, strM55507a2));
                        return;
                    }
                    break;
                case -428325382:
                    if (strM55508b.equals("APP_OPEN_AD")) {
                        String strM55507a3 = s62Var.m55507a();
                        AbstractC17654a.m86203b(m54607h6(), strM55507a3, s62Var.m55509c(), new f62(this, strM55507a3));
                        return;
                    }
                    break;
                case 543046670:
                    if (strM55508b.equals("REWARDED")) {
                        String strM55507a4 = s62Var.m55507a();
                        AbstractC15720c.m80773b(m54607h6(), strM55507a4, s62Var.m55509c(), new i62(this, strM55507a4));
                        return;
                    }
                    break;
                case 1854800829:
                    if (strM55508b.equals("REWARDED_INTERSTITIAL")) {
                        String strM55507a5 = s62Var.m55507a();
                        AbstractC15978a.m81594b(m54607h6(), strM55507a5, s62Var.m55509c(), new j62(this, strM55507a5));
                        return;
                    }
                    break;
                case 1951953708:
                    if (strM55508b.equals("BANNER")) {
                        String strM55507a6 = s62Var.m55507a();
                        s30 s30Var = b40.f43858db;
                        AbstractC16759l c17452b = (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue() && s62Var.m55513g()) ? new C17452b(m54607h6()) : new AdView(m54607h6());
                        c17452b.setAdSize(s62Var.m55510d());
                        c17452b.setAdUnitId(strM55507a6);
                        c17452b.setAdListener(new g62(this, strM55507a6, c17452b));
                        C16769v c16769vM55512f = s62Var.m55512f();
                        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue() && s62Var.m55513g() && c16769vM55512f != null) {
                            ((C17452b) c17452b).setVideoOptions(c16769vM55512f);
                        }
                        c17452b.m83911b(s62Var.m55509c());
                        return;
                    }
                    break;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c6 */
    public final synchronized void m54603c6(String str) {
        Map map;
        Object obj;
        try {
            Activity activityM48566e = this.f54841d.m48566e();
            if (activityM48566e != null && (obj = (map = this.f54838a).get(str)) != null) {
                s30 s30Var = b40.f43840cb;
                if (!((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue() || (obj instanceof AbstractC17654a) || (obj instanceof AbstractC1586a) || (obj instanceof AbstractC15720c) || (obj instanceof AbstractC15978a)) {
                    map.remove(str);
                }
                m54606g6(m54600i6(obj));
                if (obj instanceof AbstractC17654a) {
                    ((AbstractC17654a) obj).mo50481d(activityM48566e);
                    return;
                }
                if (obj instanceof AbstractC1586a) {
                    ((AbstractC1586a) obj).mo8277e(activityM48566e);
                    return;
                }
                if (obj instanceof AbstractC15720c) {
                    ((AbstractC15720c) obj).mo53522c(activityM48566e, new InterfaceC16764q() { // from class: com.google.android.gms.internal.ads.p62
                        @Override // p515od.InterfaceC16764q
                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ void mo53289a(InterfaceC15719b interfaceC15719b) {
                        }
                    });
                    return;
                }
                if (obj instanceof AbstractC15978a) {
                    ((AbstractC15978a) obj).mo57908c(activityM48566e, new InterfaceC16764q() { // from class: com.google.android.gms.internal.ads.n62
                        @Override // p515od.InterfaceC16764q
                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ void mo53289a(InterfaceC15719b interfaceC15719b) {
                        }
                    });
                    return;
                }
                if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue() && ((obj instanceof AdView) || (obj instanceof NativeAd))) {
                    Intent intent = new Intent();
                    Context contextM54607h6 = m54607h6();
                    intent.setClassName(contextM54607h6, "com.google.android.gms.ads.OutOfContextTestingActivity");
                    intent.putExtra("adUnit", str);
                    C19070s.m92441g();
                    C21148d2.m98847y(contextM54607h6, intent);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d6 */
    public final synchronized void m54604d6(String str, Object obj) {
        this.f54838a.put(str, obj);
        m54608n(m54600i6(obj));
    }

    /* JADX INFO: renamed from: f6 */
    public final /* synthetic */ e62 m54605f6() {
        return this.f54841d;
    }

    /* JADX INFO: renamed from: g6 */
    public final synchronized void m54606g6(String str) {
        try {
            jf4.m51336s(this.f54843f.m56004o(str), new m62(this), this.f54842e);
        } catch (NullPointerException e10) {
            C19070s.m92446l().m57511l(e10, "OutOfContextTester.setAdAsShown");
            this.f54841d.m48565d();
        }
    }

    /* JADX INFO: renamed from: h6 */
    public final Context m54607h6() {
        Context context = (Context) this.f54840c.get();
        return context == null ? this.f54839b : context;
    }

    @Override // p680vd.InterfaceC19433r2
    /* JADX INFO: renamed from: y2 */
    public final void mo54609y2(String str, InterfaceC19071a interfaceC19071a, InterfaceC19071a interfaceC19071a2) {
        Context context = (Context) BinderC19072b.m92463z0(interfaceC19071a);
        ViewGroup viewGroup = (ViewGroup) BinderC19072b.m92463z0(interfaceC19071a2);
        if (context == null || viewGroup == null) {
            return;
        }
        Map map = this.f54838a;
        Object obj = map.get(str);
        if (obj != null) {
            map.remove(str);
        }
        if (obj instanceof AdView) {
            t62.m56019a(context, viewGroup, (AdView) obj);
        } else if (obj instanceof NativeAd) {
            t62.m56020b(context, viewGroup, (NativeAd) obj);
        }
    }
}
