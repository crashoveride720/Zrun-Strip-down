package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import p394ig.C14618a;
import p394ig.C14621d;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.gc */
/* JADX INFO: loaded from: classes4.dex */
public final class C9871gc {

    /* JADX INFO: renamed from: a */
    public final Application f61798a;

    /* JADX INFO: renamed from: b */
    public final C10077r f61799b;

    public C9871gc(Application application, C10077r c10077r) {
        this.f61798a = application;
        this.f61799b = c10077r;
    }

    /* JADX INFO: renamed from: c */
    public final C9919j1 m59059c(Activity activity, C14621d c14621d) throws C9759b5 {
        C14618a c14618aM76136a = c14621d.m76136a();
        if (c14618aM76136a == null) {
            c14618aM76136a = new C14618a.a(this.f61798a).m76135a();
        }
        return C9932je.m59133a(new C9932je(this, activity, c14618aM76136a, c14621d, null));
    }
}
