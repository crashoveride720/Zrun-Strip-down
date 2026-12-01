package com.google.android.gms.internal.ads;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import java.util.Map;
import java.util.concurrent.Executor;
import p518og.InterfaceFutureC16850n;
import p657ud.C19053b;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.InterfaceC19326a;
import p756yd.InterfaceC20629e;

/* JADX INFO: loaded from: classes4.dex */
public final class az1 {

    /* JADX INFO: renamed from: a */
    public final pe1 f43118a;

    /* JADX INFO: renamed from: b */
    public final en1 f43119b;

    /* JADX INFO: renamed from: c */
    public final zf1 f43120c;

    /* JADX INFO: renamed from: d */
    public final mg1 f43121d;

    /* JADX INFO: renamed from: e */
    public final eh1 f43122e;

    /* JADX INFO: renamed from: f */
    public final ak1 f43123f;

    /* JADX INFO: renamed from: g */
    public final Executor f43124g;

    /* JADX INFO: renamed from: h */
    public final an1 f43125h;

    /* JADX INFO: renamed from: i */
    public final p51 f43126i;

    /* JADX INFO: renamed from: j */
    public final C19053b f43127j;

    /* JADX INFO: renamed from: k */
    public final ho0 f43128k;

    /* JADX INFO: renamed from: l */
    public final C9017gs f43129l;

    /* JADX INFO: renamed from: m */
    public final qj1 f43130m;

    /* JADX INFO: renamed from: n */
    public final qd2 f43131n;

    /* JADX INFO: renamed from: o */
    public final nd3 f43132o;

    /* JADX INFO: renamed from: p */
    public final j22 f43133p;

    /* JADX INFO: renamed from: q */
    public final r41 f43134q;

    /* JADX INFO: renamed from: r */
    public final gz1 f43135r;

    /* JADX INFO: renamed from: s */
    public final n32 f43136s;

    /* JADX INFO: renamed from: t */
    public final rd1 f43137t;

    /* JADX INFO: renamed from: u */
    public final kd1 f43138u;

    /* JADX INFO: renamed from: v */
    public final gd1 f43139v;

    public az1(pe1 pe1Var, zf1 zf1Var, mg1 mg1Var, eh1 eh1Var, ak1 ak1Var, Executor executor, an1 an1Var, p51 p51Var, C19053b c19053b, ho0 ho0Var, C9017gs c9017gs, qj1 qj1Var, qd2 qd2Var, nd3 nd3Var, j22 j22Var, en1 en1Var, r41 r41Var, gz1 gz1Var, n32 n32Var, rd1 rd1Var, kd1 kd1Var, gd1 gd1Var) {
        this.f43118a = pe1Var;
        this.f43120c = zf1Var;
        this.f43121d = mg1Var;
        this.f43122e = eh1Var;
        this.f43123f = ak1Var;
        this.f43124g = executor;
        this.f43125h = an1Var;
        this.f43126i = p51Var;
        this.f43127j = c19053b;
        this.f43128k = ho0Var;
        this.f43129l = c9017gs;
        this.f43130m = qj1Var;
        this.f43131n = qd2Var;
        this.f43132o = nd3Var;
        this.f43133p = j22Var;
        this.f43119b = en1Var;
        this.f43134q = r41Var;
        this.f43135r = gz1Var;
        this.f43136s = n32Var;
        this.f43137t = rd1Var;
        this.f43138u = kd1Var;
        this.f43139v = gd1Var;
    }

    /* JADX INFO: renamed from: j */
    public static final InterfaceFutureC16850n m46725j(sv0 sv0Var, String str, String str2, final e22 e22Var, hb3 hb3Var) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43761Y2)).booleanValue()) {
            e22Var.m48502f(s12.RENDERING_WEBVIEW_LOAD_HTML_START.m55406a(), C19070s.m92449o().mo89628b());
        }
        final qq0 qq0Var = new qq0();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44234ya)).booleanValue()) {
            xa3 xa3VarM57782f = xa3.m57782f(sv0Var.getContext(), 112);
            xa3VarM57782f.mo48174k();
            gb3.m49675d(qq0Var, hb3Var, xa3VarM57782f);
        }
        sv0Var.mo54418b0().mo48907R(new rx0() { // from class: com.google.android.gms.internal.ads.yy1
            @Override // com.google.android.gms.internal.ads.rx0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46580a(boolean z10, int i10, String str3, String str4) {
                qq0 qq0Var2 = qq0Var;
                if (z10) {
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43761Y2)).booleanValue()) {
                        e22Var.m48502f(s12.RENDERING_WEBVIEW_LOAD_HTML_END.m55406a(), C19070s.m92449o().mo89628b());
                    }
                    qq0Var2.m54791c(null);
                    return;
                }
                int length = String.valueOf(i10).length();
                StringBuilder sb2 = new StringBuilder(length + 55 + String.valueOf(str3).length() + 15 + String.valueOf(str4).length());
                sb2.append("Ad Web View failed to load. Error code: ");
                sb2.append(i10);
                sb2.append(", Description: ");
                sb2.append(str3);
                sb2.append(", Failing URL: ");
                sb2.append(str4);
                qq0Var2.m54792d(new Exception(sb2.toString()));
            }
        });
        sv0Var.mo54431i1(str, str2, null);
        return qq0Var;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m46726a() {
        this.f43118a.mo45060B();
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m46727b(String str, String str2) {
        this.f43123f.mo46297c0(str, str2);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m46728c() {
        this.f43120c.m58692R0();
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean m46729d(View view, MotionEvent motionEvent) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43617Pb)).booleanValue() && motionEvent != null && motionEvent.getAction() == 0) {
            this.f43135r.m50112a(motionEvent);
        }
        this.f43127j.m92396a();
        if (view == null) {
            return false;
        }
        view.performClick();
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m46730e(View view) {
        this.f43127j.m92396a();
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m46731f(sv0 sv0Var, sv0 sv0Var2, Map map) {
        this.f43126i.m54114j(sv0Var);
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ zf1 m46732g() {
        return this.f43120c;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ qj1 m46733h() {
        return this.f43130m;
    }

    /* JADX INFO: renamed from: i */
    public final void m46734i(final sv0 sv0Var, boolean z10, hb0 hb0Var, e22 e22Var) {
        InterfaceC8831bs interfaceC8831bsM49852b;
        s30 s30Var = b40.f43761Y2;
        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
            e22Var.m48502f(s12.RENDERING_CONFIGURE_WEBVIEW_START.m55406a(), C19070s.m92449o().mo89628b());
        }
        sv0Var.mo54418b0().mo48893I(new InterfaceC19326a() { // from class: com.google.android.gms.internal.ads.zy1
            @Override // p680vd.InterfaceC19326a
            /* JADX INFO: renamed from: B */
            public final /* synthetic */ void mo45060B() {
                this.f61356a.m46726a();
            }
        }, this.f43121d, this.f43122e, new v90() { // from class: com.google.android.gms.internal.ads.sy1
            @Override // com.google.android.gms.internal.ads.v90
            /* JADX INFO: renamed from: c0 */
            public final /* synthetic */ void mo46297c0(String str, String str2) {
                this.f56693a.m46727b(str, str2);
            }
        }, new InterfaceC20629e() { // from class: com.google.android.gms.internal.ads.ty1
            @Override // p756yd.InterfaceC20629e
            /* JADX INFO: renamed from: K0 */
            public final /* synthetic */ void mo47974K0() {
                this.f57455a.m46728c();
            }
        }, z10, hb0Var, this.f43127j, new ry1(this), this.f43128k, this.f43131n, this.f43132o, this.f43133p, null, this.f43119b, null, null, null, this.f43134q, this.f43136s, this.f43137t, this.f43138u, this.f43139v);
        sv0Var.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.gms.internal.ads.uy1
            @Override // android.view.View.OnTouchListener
            public final /* synthetic */ boolean onTouch(View view, MotionEvent motionEvent) {
                this.f58237a.m46729d(view, motionEvent);
                return false;
            }
        });
        sv0Var.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.gms.internal.ads.vy1
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view) {
                this.f58807a.m46730e(view);
            }
        });
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43473H3)).booleanValue() && (interfaceC8831bsM49852b = this.f43129l.m49852b()) != null) {
            interfaceC8831bsM49852b.mo47248h(sv0Var.mo54455y());
        }
        an1 an1Var = this.f43125h;
        Executor executor = this.f43124g;
        an1Var.m56994E0(sv0Var, executor);
        an1Var.m56994E0(new InterfaceC9356pw() { // from class: com.google.android.gms.internal.ads.wy1
            @Override // com.google.android.gms.internal.ads.InterfaceC9356pw
            /* JADX INFO: renamed from: V */
            public final /* synthetic */ void mo46348V(C9318ow c9318ow) {
                Rect rect = c9318ow.f54086d;
                sv0Var.mo54418b0().mo48884C(rect.left, rect.top, false);
            }
        }, executor);
        an1Var.m46347R0(sv0Var.mo54455y());
        sv0Var.mo54429h1("/trackActiveViewUnit", new eb0() { // from class: com.google.android.gms.internal.ads.xy1
            @Override // com.google.android.gms.internal.ads.eb0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46122a(Object obj, Map map) {
                this.f59965a.m46731f(sv0Var, (sv0) obj, map);
            }
        });
        this.f43126i.m54115k(sv0Var);
        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
            e22Var.m48502f(s12.RENDERING_CONFIGURE_WEBVIEW_END.m55406a(), C19070s.m92449o().mo89628b());
        }
    }
}
