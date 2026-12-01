package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class sb0 {
    /* JADX INFO: renamed from: a */
    public static final Intent m55605a(Uri uri, Context context, C9017gs c9017gs, View view, x53 x53Var) {
        if (uri == null) {
            return null;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(268435456);
        intent.setData(uri);
        intent.setAction("android.intent.action.VIEW");
        return intent;
    }

    /* JADX INFO: renamed from: b */
    public static final ResolveInfo m55606b(Intent intent, Context context, C9017gs c9017gs, View view, x53 x53Var) {
        return m55607c(intent, new ArrayList(), context, c9017gs, view, x53Var);
    }

    /* JADX INFO: renamed from: c */
    public static final ResolveInfo m55607c(Intent intent, ArrayList arrayList, Context context, C9017gs c9017gs, View view, x53 x53Var) {
        ResolveInfo resolveInfo = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return null;
            }
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 65536);
            if (listQueryIntentActivities != null && resolveInfoResolveActivity != null) {
                for (int i10 = 0; i10 < listQueryIntentActivities.size(); i10++) {
                    if (resolveInfoResolveActivity.activityInfo.name.equals(listQueryIntentActivities.get(i10).activityInfo.name)) {
                        resolveInfo = resolveInfoResolveActivity;
                        break;
                    }
                }
            }
            arrayList.addAll(listQueryIntentActivities);
            return resolveInfo;
        } catch (Throwable th2) {
            C19070s.m92446l().m57511l(th2, "OpenSystemBrowserHandler.getDefaultBrowserResolverForIntent");
            return resolveInfo;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final Intent m55608d(Intent intent, ResolveInfo resolveInfo, Context context, C9017gs c9017gs, View view, x53 x53Var) {
        Intent intent2 = new Intent(intent);
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        intent2.setClassName(activityInfo.packageName, activityInfo.name);
        return intent2;
    }
}
