package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"RestrictedApi"})
public final class m44 {

    /* JADX INFO: renamed from: c */
    public static final e54 f52431c = new e54("OverlayDisplayService");

    /* JADX INFO: renamed from: d */
    public static final Intent f52432d = new Intent("com.google.android.play.core.lmd.BIND_OVERLAY_DISPLAY_SERVICE").setPackage("com.android.vending");

    /* JADX INFO: renamed from: a */
    public final d54 f52433a;

    /* JADX INFO: renamed from: b */
    public final String f52434b;

    public m44(Context context) {
        if (h54.m50180a(context)) {
            this.f52433a = new d54(context.getApplicationContext(), f52431c, "OverlayDisplayService", f52432d, new u44() { // from class: com.google.android.gms.internal.ads.w34
            });
        } else {
            this.f52433a = null;
        }
        this.f52434b = context.getPackageName();
    }

    /* JADX INFO: renamed from: h */
    public static boolean m52640h(String str) {
        return y64.m58145a(str).trim().isEmpty();
    }

    /* JADX INFO: renamed from: i */
    public static void m52641i(String str, l44 l44Var) {
        if (m52640h(str)) {
            return;
        }
        str.getClass();
        l44Var.mo46019h(str.trim());
    }

    /* JADX INFO: renamed from: j */
    public static boolean m52642j(r44 r44Var, String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!m52640h((String) it.next())) {
                return true;
            }
        }
        f52431c.m48560c(str, new Object[0]);
        p44 p44VarM54588e = q44.m54588e();
        p44VarM54588e.mo53262c(0);
        p44VarM54588e.mo53260a(8160);
        r44Var.mo54962a(p44VarM54588e.mo53264e());
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m52643a(final o44 o44Var, final r44 r44Var) {
        d54 d54Var = this.f52433a;
        if (d54Var == null) {
            f52431c.m48560c("error: %s", "Play Store not found.");
        } else if (m52642j(r44Var, "Failed to apply OverlayDisplayShowRequest: missing appId and sessionToken.", Arrays.asList(null, o44Var.mo52615b()))) {
            d54Var.m48080a(new Runnable() { // from class: com.google.android.gms.internal.ads.j44
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f50627a.m52647e(o44Var, r44Var);
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m52644b(final s34 s34Var, final r44 r44Var) {
        d54 d54Var = this.f52433a;
        if (d54Var == null) {
            f52431c.m48560c("error: %s", "Play Store not found.");
        } else if (m52642j(r44Var, "Failed to apply OverlayDisplayDismissRequest: missing appId and sessionToken.", Arrays.asList(s34Var.mo51607a(), s34Var.mo51608b()))) {
            d54Var.m48080a(new Runnable() { // from class: com.google.android.gms.internal.ads.x34
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f59515a.m52648f(s34Var, r44Var);
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m52645c(final t44 t44Var, final r44 r44Var, final int i10) {
        d54 d54Var = this.f52433a;
        if (d54Var == null) {
            f52431c.m48560c("error: %s", "Play Store not found.");
        } else if (m52642j(r44Var, "Failed to apply OverlayDisplayUpdateRequest: missing appId and sessionToken.", Arrays.asList(t44Var.mo54557a(), t44Var.mo54558b()))) {
            d54Var.m48080a(new Runnable() { // from class: com.google.android.gms.internal.ads.z34
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f60686a.m52649g(t44Var, i10, r44Var);
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m52646d() {
        d54 d54Var = this.f52433a;
        if (d54Var == null) {
            return;
        }
        f52431c.m48558a("unbind LMD display overlay service", new Object[0]);
        d54Var.m48081b();
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m52647e(o44 o44Var, r44 r44Var) {
        try {
            d54 d54Var = this.f52433a;
            if (d54Var == null) {
                throw null;
            }
            g34 g34Var = (g34) d54Var.m48082c();
            if (g34Var == null) {
                return;
            }
            String str = this.f52434b;
            final Bundle bundle = new Bundle();
            bundle.putString("callerPackage", str);
            bundle.putBinder("windowToken", o44Var.mo52614a());
            m52641i(o44Var.mo52624k(), new l44() { // from class: com.google.android.gms.internal.ads.a44
                @Override // com.google.android.gms.internal.ads.l44
                /* JADX INFO: renamed from: h */
                public final /* synthetic */ void mo46019h(String str2) {
                    e54 e54Var = m44.f52431c;
                    bundle.putString("adFieldEnifd", str2);
                }
            });
            bundle.putInt("layoutGravity", o44Var.mo52616c());
            bundle.putFloat("layoutVerticalMargin", o44Var.mo52617d());
            bundle.putInt("displayMode", 0);
            bundle.putInt("triggerMode", 0);
            bundle.putInt("theme", 0);
            bundle.putInt("windowWidthPx", o44Var.mo52622i());
            m52641i(null, new l44() { // from class: com.google.android.gms.internal.ads.b44
                @Override // com.google.android.gms.internal.ads.l44
                /* JADX INFO: renamed from: h */
                public final /* synthetic */ void mo46019h(String str2) {
                    e54 e54Var = m44.f52431c;
                    bundle.putString("deeplinkUrl", str2);
                }
            });
            m52641i(null, new l44() { // from class: com.google.android.gms.internal.ads.c44
                @Override // com.google.android.gms.internal.ads.l44
                /* JADX INFO: renamed from: h */
                public final /* synthetic */ void mo46019h(String str2) {
                    e54 e54Var = m44.f52431c;
                    bundle.putString("sessionToken", str2);
                }
            });
            m52641i(o44Var.mo52615b(), new l44() { // from class: com.google.android.gms.internal.ads.d44
                @Override // com.google.android.gms.internal.ads.l44
                /* JADX INFO: renamed from: h */
                public final /* synthetic */ void mo46019h(String str2) {
                    e54 e54Var = m44.f52431c;
                    bundle.putString("appId", str2);
                }
            });
            m52641i(null, new l44() { // from class: com.google.android.gms.internal.ads.e44
                @Override // com.google.android.gms.internal.ads.l44
                /* JADX INFO: renamed from: h */
                public final /* synthetic */ void mo46019h(String str2) {
                    e54 e54Var = m44.f52431c;
                    bundle.putString("thirdPartyAuthCallerId", str2);
                }
            });
            bundle.putBoolean("stableSessionToken", true);
            g34Var.mo48037D1(str, bundle, new k44(this, r44Var));
        } catch (RemoteException e10) {
            f52431c.m48561d(e10, "show overlay display from: %s", this.f52434b);
        }
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m52648f(s34 s34Var, r44 r44Var) {
        try {
            d54 d54Var = this.f52433a;
            if (d54Var == null) {
                throw null;
            }
            g34 g34Var = (g34) d54Var.m48082c();
            if (g34Var == null) {
                return;
            }
            String str = this.f52434b;
            final Bundle bundle = new Bundle();
            bundle.putString("callerPackage", str);
            m52641i(s34Var.mo51607a(), new l44() { // from class: com.google.android.gms.internal.ads.g44
                @Override // com.google.android.gms.internal.ads.l44
                /* JADX INFO: renamed from: h */
                public final /* synthetic */ void mo46019h(String str2) {
                    e54 e54Var = m44.f52431c;
                    bundle.putString("sessionToken", str2);
                }
            });
            m52641i(s34Var.mo51608b(), new l44() { // from class: com.google.android.gms.internal.ads.h44
                @Override // com.google.android.gms.internal.ads.l44
                /* JADX INFO: renamed from: h */
                public final /* synthetic */ void mo46019h(String str2) {
                    e54 e54Var = m44.f52431c;
                    bundle.putString("appId", str2);
                }
            });
            g34Var.mo48038f3(bundle, new k44(this, r44Var));
        } catch (RemoteException e10) {
            f52431c.m48561d(e10, "dismiss overlay display from: %s", this.f52434b);
        }
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m52649g(t44 t44Var, int i10, r44 r44Var) {
        try {
            d54 d54Var = this.f52433a;
            if (d54Var == null) {
                throw null;
            }
            g34 g34Var = (g34) d54Var.m48082c();
            if (g34Var == null) {
                return;
            }
            String str = this.f52434b;
            final Bundle bundle = new Bundle();
            bundle.putString("callerPackage", str);
            bundle.putInt("displayMode", i10);
            m52641i(t44Var.mo54557a(), new l44() { // from class: com.google.android.gms.internal.ads.i44
                @Override // com.google.android.gms.internal.ads.l44
                /* JADX INFO: renamed from: h */
                public final /* synthetic */ void mo46019h(String str2) {
                    e54 e54Var = m44.f52431c;
                    bundle.putString("sessionToken", str2);
                }
            });
            m52641i(t44Var.mo54558b(), new l44() { // from class: com.google.android.gms.internal.ads.y34
                @Override // com.google.android.gms.internal.ads.l44
                /* JADX INFO: renamed from: h */
                public final /* synthetic */ void mo46019h(String str2) {
                    e54 e54Var = m44.f52431c;
                    bundle.putString("appId", str2);
                }
            });
            g34Var.mo48039y3(bundle, new k44(this, r44Var));
        } catch (RemoteException e10) {
            f52431c.m48561d(e10, "switchDisplayMode overlay display to %d from: %s", Integer.valueOf(i10), this.f52434b);
        }
    }
}
