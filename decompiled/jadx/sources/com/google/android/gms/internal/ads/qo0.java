package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class qo0 implements InterfaceC9356pw {

    /* JADX INFO: renamed from: a */
    public final Context f55079a;

    /* JADX INFO: renamed from: b */
    public final Object f55080b;

    /* JADX INFO: renamed from: c */
    public final String f55081c;

    /* JADX INFO: renamed from: d */
    public boolean f55082d;

    public qo0(Context context, String str) {
        this.f55079a = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f55081c = str;
        this.f55082d = false;
        this.f55080b = new Object();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9356pw
    /* JADX INFO: renamed from: V */
    public final void mo46348V(C9318ow c9318ow) {
        m54756a(c9318ow.f54092j);
    }

    /* JADX INFO: renamed from: a */
    public final void m54756a(boolean z10) {
        to0 to0VarM92438d = C19070s.m92438d();
        Context context = this.f55079a;
        if (to0VarM92438d.m56283b(context)) {
            synchronized (this.f55080b) {
                try {
                    if (this.f55082d == z10) {
                        return;
                    }
                    this.f55082d = z10;
                    String str = this.f55081c;
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    if (this.f55082d) {
                        C19070s.m92438d().m56286e(context, str);
                    } else {
                        C19070s.m92438d().m56287f(context, str);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final String m54757e() {
        return this.f55081c;
    }
}
