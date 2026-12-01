package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import com.umeng.analytics.pro.C11807bt;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class ll3 {

    /* JADX INFO: renamed from: h */
    public static final HashMap f52066h = new HashMap();

    /* JADX INFO: renamed from: a */
    public final Context f52067a;

    /* JADX INFO: renamed from: b */
    public final ml3 f52068b;

    /* JADX INFO: renamed from: c */
    public final tj3 f52069c;

    /* JADX INFO: renamed from: d */
    public final oj3 f52070d;

    /* JADX INFO: renamed from: e */
    public final boolean f52071e;

    /* JADX INFO: renamed from: f */
    public cl3 f52072f;

    /* JADX INFO: renamed from: g */
    public final Object f52073g = new Object();

    public ll3(Context context, ml3 ml3Var, tj3 tj3Var, oj3 oj3Var, boolean z10) {
        this.f52067a = context;
        this.f52068b = ml3Var;
        this.f52069c = tj3Var;
        this.f52070d = oj3Var;
        this.f52071e = z10;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m52347a(dl3 dl3Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                cl3 cl3Var = new cl3(m52350d(dl3Var).getDeclaredConstructor(Context.class, String.class, byte[].class, Object.class, Bundle.class, Integer.TYPE).newInstance(this.f52067a, "msa-r", dl3Var.m48272d(), null, new Bundle(), 2), dl3Var, this.f52068b, this.f52069c, this.f52071e);
                if (!cl3Var.m47837f()) {
                    throw new kl3(4000, "init failed");
                }
                int iM47839h = cl3Var.m47839h();
                if (iM47839h != 0) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iM47839h).length() + 4);
                    sb2.append("ci: ");
                    sb2.append(iM47839h);
                    throw new kl3(4001, sb2.toString());
                }
                synchronized (this.f52073g) {
                    cl3 cl3Var2 = this.f52072f;
                    if (cl3Var2 != null) {
                        try {
                            cl3Var2.m47838g();
                        } catch (kl3 e10) {
                            this.f52069c.mo56156c(e10.m51861a(), -1L, e10);
                        }
                        this.f52072f = cl3Var;
                    } else {
                        this.f52072f = cl3Var;
                    }
                    throw th;
                }
                this.f52069c.mo56155b(3000, System.currentTimeMillis() - jCurrentTimeMillis);
                return true;
            } catch (Exception e11) {
                throw new kl3(2004, e11);
            }
        } catch (kl3 e12) {
            this.f52069c.mo56156c(e12.m51861a(), System.currentTimeMillis() - jCurrentTimeMillis, e12);
            return false;
        } catch (Exception e13) {
            this.f52069c.mo56156c(4010, System.currentTimeMillis() - jCurrentTimeMillis, e13);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final yj3 m52348b() {
        cl3 cl3Var;
        synchronized (this.f52073g) {
            cl3Var = this.f52072f;
        }
        return cl3Var;
    }

    /* JADX INFO: renamed from: c */
    public final dl3 m52349c() {
        synchronized (this.f52073g) {
            try {
                cl3 cl3Var = this.f52072f;
                if (cl3Var == null) {
                    return null;
                }
                return cl3Var.m47836e();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized Class m52350d(dl3 dl3Var) throws kl3 {
        try {
            if (dl3Var.m48269a() == null) {
                throw new kl3(4010, C11807bt.f66990A);
            }
            String strM46646f0 = dl3Var.m48269a().m46646f0();
            HashMap map = f52066h;
            Class cls = (Class) map.get(strM46646f0);
            if (cls != null) {
                return cls;
            }
            try {
                if (!this.f52070d.m53907a(dl3Var.m48270b())) {
                    throw new kl3(2026, "VM did not pass signature verification");
                }
                try {
                    File fileM48271c = dl3Var.m48271c();
                    if (!fileM48271c.exists()) {
                        fileM48271c.mkdirs();
                    }
                    Class<?> clsLoadClass = new DexClassLoader(dl3Var.m48270b().getAbsolutePath(), fileM48271c.getAbsolutePath(), null, this.f52067a.getClassLoader()).loadClass("com.google.ccc.abuse.droidguard.DroidGuard");
                    map.put(strM46646f0, clsLoadClass);
                    return clsLoadClass;
                } catch (ClassNotFoundException e10) {
                    e = e10;
                    throw new kl3(2008, e);
                } catch (IllegalArgumentException e11) {
                    e = e11;
                    throw new kl3(2008, e);
                } catch (SecurityException e12) {
                    e = e12;
                    throw new kl3(2008, e);
                }
            } catch (GeneralSecurityException e13) {
                throw new kl3(2026, e13);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
