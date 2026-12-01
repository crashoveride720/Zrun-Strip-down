package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public final class ch3 {

    /* JADX INFO: renamed from: d */
    public static volatile ch3 f45326d;

    /* JADX INFO: renamed from: a */
    public volatile Boolean f45327a;

    /* JADX INFO: renamed from: b */
    public volatile Boolean f45328b;

    /* JADX INFO: renamed from: c */
    public final Context f45329c;

    public ch3(Context context) {
        this.f45329c = context;
        m47780b();
    }

    /* JADX INFO: renamed from: a */
    public static ch3 m47779a(Context context) {
        if (f45326d == null) {
            synchronized (ch3.class) {
                try {
                    if (f45326d == null) {
                        f45326d = new ch3(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f45326d;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m47780b() {
        if (this.f45327a != null) {
            return this.f45327a.booleanValue();
        }
        synchronized (this) {
            try {
                if (this.f45327a != null) {
                    return this.f45327a.booleanValue();
                }
                boolean z10 = false;
                if (this.f45329c != null && Build.MANUFACTURER.equalsIgnoreCase("Amazon") && Build.MODEL.toLowerCase().startsWith("aft") && Build.VERSION.SDK_INT <= 30) {
                    z10 = true;
                }
                this.f45327a = Boolean.valueOf(z10);
                return z10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m47781c() {
        if (this.f45328b != null) {
            return this.f45328b.booleanValue();
        }
        synchronized (this) {
            try {
                if (this.f45328b != null) {
                    return this.f45328b.booleanValue();
                }
                if (!m47780b()) {
                    this.f45328b = Boolean.FALSE;
                    return false;
                }
                try {
                    PackageManager packageManager = this.f45329c.getPackageManager();
                    if (packageManager == null) {
                        vf3.f58454a.getClass();
                        this.f45328b = Boolean.FALSE;
                        return false;
                    }
                    boolean zHasSystemFeature = packageManager.hasSystemFeature("com.amazon.privacypass");
                    this.f45328b = Boolean.valueOf(zHasSystemFeature);
                    return zHasSystemFeature;
                } catch (SecurityException e10) {
                    pi3.m54286a("Security exception when checking attestation capability", e10);
                    this.f45328b = Boolean.FALSE;
                    return false;
                } catch (Exception e11) {
                    pi3.m54286a("Unexpected error when checking attestation capability", e11);
                    this.f45328b = Boolean.FALSE;
                    return false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
