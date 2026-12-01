package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import p781zd.C21183m1;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.lx */
/* JADX INFO: loaded from: classes4.dex */
public final class C9207lx {

    /* JADX INFO: renamed from: a */
    public final Object f52321a = new Object();

    /* JADX INFO: renamed from: b */
    public C9132jx f52322b = null;

    /* JADX INFO: renamed from: c */
    public boolean f52323c = false;

    /* JADX INFO: renamed from: a */
    public final void m52516a(Context context) {
        synchronized (this.f52321a) {
            try {
                if (!this.f52323c) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext == null) {
                        applicationContext = context;
                    }
                    Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                    if (application == null) {
                        int i10 = C21183m1.f102850b;
                        C0195o.m907f("Can not cast Context to Application");
                    } else {
                        if (this.f52322b == null) {
                            this.f52322b = new C9132jx();
                        }
                        this.f52322b.m51510a(application, context);
                        this.f52323c = true;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m52517b(InterfaceC9169kx interfaceC9169kx) {
        synchronized (this.f52321a) {
            try {
                if (this.f52322b == null) {
                    this.f52322b = new C9132jx();
                }
                this.f52322b.m51511b(interfaceC9169kx);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m52518c(InterfaceC9169kx interfaceC9169kx) {
        synchronized (this.f52321a) {
            try {
                C9132jx c9132jx = this.f52322b;
                if (c9132jx == null) {
                    return;
                }
                c9132jx.m51512c(interfaceC9169kx);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final Activity m52519d() {
        synchronized (this.f52321a) {
            try {
                C9132jx c9132jx = this.f52322b;
                if (c9132jx == null) {
                    return null;
                }
                return c9132jx.m51513d();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final Context m52520e() {
        synchronized (this.f52321a) {
            try {
                C9132jx c9132jx = this.f52322b;
                if (c9132jx == null) {
                    return null;
                }
                return c9132jx.m51514e();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m52521f() {
        synchronized (this.f52321a) {
            try {
                C9132jx c9132jx = this.f52322b;
                if (c9132jx == null) {
                    return false;
                }
                return c9132jx.m51516g().get();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m52522g(oz1 oz1Var) {
        synchronized (this.f52321a) {
            try {
                if (this.f52322b == null) {
                    this.f52322b = new C9132jx();
                }
                this.f52322b.m51519j(oz1Var);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
