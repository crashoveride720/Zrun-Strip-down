package com.google.android.gms.internal.consent_sdk;

import android.os.Handler;
import android.webkit.WebView;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.u0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10138u0 extends WebView {

    /* JADX INFO: renamed from: a */
    public final Handler f62129a;

    /* JADX INFO: renamed from: b */
    public final C9755b1 f62130b;

    /* JADX INFO: renamed from: c */
    public boolean f62131c;

    public C10138u0(C10178w0 c10178w0, Handler handler, C9755b1 c9755b1) {
        super(c10178w0);
        this.f62131c = false;
        this.f62129a = handler;
        this.f62130b = c9755b1;
    }

    /* JADX INFO: renamed from: f */
    public static /* bridge */ /* synthetic */ boolean m59364f(C10138u0 c10138u0, String str) {
        return str != null && str.startsWith("consent://");
    }

    /* JADX INFO: renamed from: c */
    public final void m59365c() {
        final C9755b1 c9755b1 = this.f62130b;
        Objects.requireNonNull(c9755b1);
        this.f62129a.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.r0
            @Override // java.lang.Runnable
            public final void run() {
                c9755b1.m58884b();
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final void m59366d(String str, String str2) {
        final String str3 = str + "(" + str2 + ");";
        this.f62129a.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.q0
            @Override // java.lang.Runnable
            public final void run() {
                C10239z1.m59489a(this.f62024a, str3);
            }
        });
    }
}
