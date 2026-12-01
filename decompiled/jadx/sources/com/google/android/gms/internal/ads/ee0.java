package com.google.android.gms.internal.ads;

import ae.C0186f;
import ae.C0195o;
import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Objects;
import p657ud.C19052a;
import p657ud.C19070s;
import p680vd.C19466x;
import p781zd.C21148d2;
import p781zd.C21183m1;
import se.InterfaceC18477p;

/* JADX INFO: loaded from: classes4.dex */
public final class ee0 implements vd0, td0 {

    /* JADX INFO: renamed from: a */
    public sv0 f46916a;

    public ee0(Context context, VersionInfoParcel versionInfoParcel, C9017gs c9017gs, C19052a c19052a) throws iw0 {
        C19070s.m92442h();
        sv0 sv0VarM51503a = jw0.m51503a(context, gy0.m50092b(), "", false, false, null, null, versionInfoParcel, null, null, null, C9396qz.m54890a(), null, null, null, null, null);
        this.f46916a = sv0VarM51503a;
        sv0VarM51503a.mo54455y().setWillNotDraw(true);
    }

    /* JADX INFO: renamed from: u */
    public static final void m48681u(Runnable runnable) {
        C19466x.m93622a();
        if (C0186f.m851b()) {
            C21183m1.m98902k("runOnUiThread > the UI thread is the main thread, the runnable will be run now");
            runnable.run();
        } else {
            C21183m1.m98902k("runOnUiThread > the UI thread is not the main thread, the runnable will be added to the message queue");
            if (C21148d2.f102776l.post(runnable)) {
                return;
            }
            C0195o.m907f("runOnUiThread > the runnable could not be placed to the message queue");
        }
    }

    @Override // com.google.android.gms.internal.ads.vd0
    /* JADX INFO: renamed from: H */
    public final void mo48682H(final String str) {
        C21183m1.m98902k("loadHtml on adWebView from html");
        m48681u(new Runnable() { // from class: com.google.android.gms.internal.ads.zd0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f61002a.m48692p(str);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.vd0
    /* JADX INFO: renamed from: I0 */
    public final void mo48683I0() {
        sv0 sv0Var = this.f46916a;
        if (sv0Var != null) {
            sv0Var.destroy();
            this.f46916a = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.vd0
    /* JADX INFO: renamed from: J */
    public final void mo48684J(final String str) {
        C21183m1.m98902k("loadHtmlWrapper on adWebView from path: ".concat(String.valueOf(str)));
        m48681u(new Runnable() { // from class: com.google.android.gms.internal.ads.ae0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f42710a.m48693s(str);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.vd0
    /* JADX INFO: renamed from: J0 */
    public final boolean mo48685J0() {
        sv0 sv0Var = this.f46916a;
        return sv0Var == null || sv0Var.mo54439o0();
    }

    @Override // com.google.android.gms.internal.ads.vd0
    /* JADX INFO: renamed from: K */
    public final void mo48686K(final ud0 ud0Var) {
        sv0 sv0Var = this.f46916a;
        if (sv0Var != null) {
            tx0 tx0VarMo54418b0 = sv0Var.mo54418b0();
            Objects.requireNonNull(ud0Var);
            tx0VarMo54418b0.mo48898L(new sx0() { // from class: com.google.android.gms.internal.ads.xd0
                @Override // com.google.android.gms.internal.ads.sx0
                /* JADX INFO: renamed from: k */
                public final /* synthetic */ void mo50464k() {
                    ud0Var.mo54224k();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.vd0
    /* JADX INFO: renamed from: K0 */
    public final ef0 mo48687K0() {
        return new ef0(this);
    }

    @Override // com.google.android.gms.internal.ads.fe0, com.google.android.gms.internal.ads.td0
    /* JADX INFO: renamed from: h */
    public final void mo48688h(final String str) {
        C21183m1.m98902k("invokeJavascript on adWebView from js");
        m48681u(new Runnable() { // from class: com.google.android.gms.internal.ads.de0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f45910a.m48689l(str);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.cf0
    /* JADX INFO: renamed from: k */
    public final void mo47771k(String str, final eb0 eb0Var) {
        sv0 sv0Var = this.f46916a;
        if (sv0Var != null) {
            sv0Var.mo54409U0(str, new InterfaceC18477p() { // from class: com.google.android.gms.internal.ads.be0
                @Override // se.InterfaceC18477p
                public final /* synthetic */ boolean apply(Object obj) {
                    eb0 eb0Var2 = (eb0) obj;
                    if (eb0Var2 instanceof wd0) {
                        return ((wd0) eb0Var2).m57362b().equals(eb0Var);
                    }
                    return false;
                }
            });
        }
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ void m48689l(String str) {
        sv0 sv0Var = this.f46916a;
        if (sv0Var != null) {
            sv0Var.mo48688h(str);
        }
    }

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ void m48690m(String str) {
        sv0 sv0Var = this.f46916a;
        if (sv0Var != null) {
            sv0Var.loadData(str, "text/html", "UTF-8");
        }
    }

    @Override // com.google.android.gms.internal.ads.vd0
    /* JADX INFO: renamed from: n */
    public final void mo48691n(String str) {
        C21183m1.m98902k("loadJavascript on adWebView from path: ".concat(String.valueOf(str)));
        final String str2 = String.format("<!DOCTYPE html><html><head><script src=\"%s\"></script></head><body></body></html>", str);
        m48681u(new Runnable() { // from class: com.google.android.gms.internal.ads.yd0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f60192a.m48690m(str2);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.cf0
    /* JADX INFO: renamed from: o */
    public final void mo47772o(String str, eb0 eb0Var) {
        sv0 sv0Var = this.f46916a;
        if (sv0Var != null) {
            sv0Var.mo54429h1(str, new wd0(this, eb0Var));
        }
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ void m48692p(String str) {
        sv0 sv0Var = this.f46916a;
        if (sv0Var != null) {
            sv0Var.loadData(str, "text/html", "UTF-8");
        }
    }

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ void m48693s(String str) {
        sv0 sv0Var = this.f46916a;
        if (sv0Var != null) {
            sv0Var.loadUrl(str);
        }
    }
}
