package com.google.android.gms.internal.consent_sdk;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.view.Window;
import androidx.core.view.C0808n1;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.internal.http2.Http2Connection;
import p394ig.C14623f;
import p394ig.InterfaceC14619b;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.g0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9859g0 implements InterfaceC14619b {

    /* JADX INFO: renamed from: a */
    public final Application f61780a;

    /* JADX INFO: renamed from: b */
    public final C10178w0 f61781b;

    /* JADX INFO: renamed from: c */
    public final C10077r f61782c;

    /* JADX INFO: renamed from: d */
    public final C10038p0 f61783d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC10256zi f61784e;

    /* JADX INFO: renamed from: f */
    public final C10039p1 f61785f;

    /* JADX INFO: renamed from: g */
    public Dialog f61786g;

    /* JADX INFO: renamed from: h */
    public C10138u0 f61787h;

    /* JADX INFO: renamed from: i */
    public final AtomicBoolean f61788i = new AtomicBoolean();

    /* JADX INFO: renamed from: j */
    public final AtomicReference f61789j = new AtomicReference();

    /* JADX INFO: renamed from: k */
    public final AtomicReference f61790k = new AtomicReference();

    /* JADX INFO: renamed from: l */
    public final AtomicReference f61791l = new AtomicReference();

    /* JADX INFO: renamed from: m */
    public boolean f61792m = false;

    /* JADX INFO: renamed from: n */
    public boolean f61793n = false;

    public C9859g0(Application application, C9816e c9816e, C10178w0 c10178w0, C10077r c10077r, C10038p0 c10038p0, InterfaceC10256zi interfaceC10256zi, C10039p1 c10039p1) {
        this.f61780a = application;
        this.f61781b = c10178w0;
        this.f61782c = c10077r;
        this.f61783d = c10038p0;
        this.f61784e = interfaceC10256zi;
        this.f61785f = c10039p1;
    }

    @Override // p394ig.InterfaceC14619b
    /* JADX INFO: renamed from: a */
    public final void mo59043a(Activity activity, InterfaceC14619b.a aVar) {
        C10199x1.m59448a();
        this.f61785f.m59238f();
        if (!this.f61788i.compareAndSet(false, true)) {
            C9759b5 c9759b5 = new C9759b5(3, true != this.f61792m ? "ConsentForm#show can only be invoked once." : "Privacy options form is being loading. Please try again later.");
            m59051m(c9759b5);
            aVar.mo71953a(c9759b5.m58893a());
            return;
        }
        this.f61787h.m59365c();
        C9796d0 c9796d0 = new C9796d0(this, activity);
        this.f61780a.registerActivityLifecycleCallbacks(c9796d0);
        this.f61791l.set(c9796d0);
        this.f61781b.m59425a(activity);
        Dialog dialog = new Dialog(activity, R.style.Theme.Translucent.NoTitleBar);
        dialog.setContentView(this.f61787h);
        dialog.setCancelable(false);
        Window window = dialog.getWindow();
        if (window == null) {
            C9759b5 c9759b6 = new C9759b5(3, "Activity with null windows is passed in.");
            m59051m(c9759b6);
            aVar.mo71953a(c9759b6.m58893a());
            return;
        }
        window.setLayout(-1, -1);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setFlags(Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE, Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE);
        C0808n1.m4223b(window, false);
        this.f61790k.set(aVar);
        dialog.show();
        this.f61786g = dialog;
        this.f61787h.m59366d("UMP_messagePresented", "");
        m59051m(null);
    }

    /* JADX INFO: renamed from: d */
    public final C10138u0 m59044d() {
        return this.f61787h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public final void m59045g(C14623f.b bVar, C14623f.a aVar) {
        this.f61787h = ((C10158v0) this.f61784e).mo58863p();
        if (!this.f61792m) {
            this.f61785f.m59241i();
        }
        C10138u0 c10138u0 = this.f61787h;
        c10138u0.setBackgroundColor(0);
        c10138u0.getSettings().setJavaScriptEnabled(true);
        c10138u0.getSettings().setAllowFileAccess(false);
        c10138u0.getSettings().setAllowContentAccess(false);
        Object[] objArr = 0;
        c10138u0.setWebViewClient(new C10098s0(c10138u0, null));
        if (!this.f61792m) {
            this.f61785f.m59242j();
        }
        this.f61789j.set(new C9817e0(bVar, aVar, objArr == true ? 1 : 0));
        C10138u0 c10138u1 = this.f61787h;
        C10038p0 c10038p0 = this.f61783d;
        c10138u1.loadDataWithBaseURL(c10038p0.m59231a(), c10038p0.m59232b(), "text/html", "UTF-8", null);
        C10199x1.f62176a.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.c0
            @Override // java.lang.Runnable
            public final void run() {
                this.f61672a.m59049k(new C9759b5(4, "Web view timed out."));
            }
        }, 10000L);
    }

    /* JADX INFO: renamed from: h */
    public final void m59046h(int i10) {
        m59050l();
        InterfaceC14619b.a aVar = (InterfaceC14619b.a) this.f61790k.getAndSet(null);
        if (aVar == null) {
            return;
        }
        this.f61782c.m59304e(i10);
        aVar.mo71953a(null);
    }

    /* JADX INFO: renamed from: i */
    public final void m59047i(C9759b5 c9759b5) {
        m59050l();
        InterfaceC14619b.a aVar = (InterfaceC14619b.a) this.f61790k.getAndSet(null);
        if (aVar == null) {
            return;
        }
        m59051m(c9759b5);
        aVar.mo71953a(c9759b5.m58893a());
    }

    /* JADX INFO: renamed from: j */
    public final void m59048j() {
        C9817e0 c9817e0 = (C9817e0) this.f61789j.getAndSet(null);
        if (c9817e0 == null) {
            return;
        }
        if (!this.f61792m && !this.f61793n) {
            this.f61785f.m59236d(null);
        }
        c9817e0.mo58971b(this);
    }

    /* JADX INFO: renamed from: k */
    public final void m59049k(C9759b5 c9759b5) {
        C9817e0 c9817e0 = (C9817e0) this.f61789j.getAndSet(null);
        if (c9817e0 == null) {
            return;
        }
        if (!this.f61792m) {
            String message = c9759b5.getMessage();
            boolean z10 = this.f61793n;
            C10039p1 c10039p1 = this.f61785f;
            if (z10) {
                c10039p1.m59234b(message);
            } else {
                c10039p1.m59236d(message);
            }
        }
        c9817e0.mo58970a(c9759b5.m58893a());
    }

    /* JADX INFO: renamed from: l */
    public final void m59050l() {
        Dialog dialog = this.f61786g;
        if (dialog != null) {
            dialog.dismiss();
            this.f61786g = null;
        }
        this.f61781b.m59425a(null);
        C9796d0 c9796d0 = (C9796d0) this.f61791l.getAndSet(null);
        if (c9796d0 != null) {
            c9796d0.m58949b();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m59051m(C9759b5 c9759b5) {
        if (this.f61792m) {
            return;
        }
        String message = c9759b5 == null ? null : c9759b5.getMessage();
        boolean z10 = this.f61793n;
        C10039p1 c10039p1 = this.f61785f;
        if (z10) {
            c10039p1.m59234b(message);
        } else {
            c10039p1.m59237e(message);
        }
    }
}
