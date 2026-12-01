package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import java.util.List;
import p501o.AbstractServiceConnectionC16620e;
import p501o.C16618c;
import p501o.C16621f;

/* JADX INFO: loaded from: classes4.dex */
public final class d50 {

    /* JADX INFO: renamed from: a */
    public C16621f f45719a;

    /* JADX INFO: renamed from: b */
    public C16618c f45720b;

    /* JADX INFO: renamed from: c */
    public AbstractServiceConnectionC16620e f45721c;

    /* JADX INFO: renamed from: d */
    public c50 f45722d;

    /* JADX INFO: renamed from: a */
    public static boolean m48062a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
            ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            if (listQueryIntentActivities != null && resolveInfoResolveActivity != null) {
                for (int i10 = 0; i10 < listQueryIntentActivities.size(); i10++) {
                    if (resolveInfoResolveActivity.activityInfo.name.equals(listQueryIntentActivities.get(i10).activityInfo.name)) {
                        return resolveInfoResolveActivity.activityInfo.packageName.equals(hi5.m50365a(context));
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m48063b(Activity activity) {
        AbstractServiceConnectionC16620e abstractServiceConnectionC16620e = this.f45721c;
        if (abstractServiceConnectionC16620e == null) {
            return;
        }
        activity.unbindService(abstractServiceConnectionC16620e);
        this.f45720b = null;
        this.f45719a = null;
        this.f45721c = null;
    }

    /* JADX INFO: renamed from: c */
    public final C16621f m48064c() {
        C16618c c16618c = this.f45720b;
        if (c16618c == null) {
            this.f45719a = null;
        } else if (this.f45719a == null) {
            this.f45719a = c16618c.m83279e(null);
        }
        return this.f45719a;
    }

    /* JADX INFO: renamed from: d */
    public final void m48065d(c50 c50Var) {
        this.f45722d = c50Var;
    }

    /* JADX INFO: renamed from: e */
    public final void m48066e(Activity activity) {
        String strM50365a;
        if (this.f45720b == null && (strM50365a = hi5.m50365a(activity)) != null) {
            ii5 ii5Var = new ii5(this);
            this.f45721c = ii5Var;
            C16618c.m83275a(activity, strM50365a, ii5Var);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m48067f(C16618c c16618c) {
        this.f45720b = c16618c;
        c16618c.m83281g(0L);
        c50 c50Var = this.f45722d;
        if (c50Var != null) {
            c50Var.mo47633k();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m48068g() {
        this.f45720b = null;
        this.f45719a = null;
    }
}
