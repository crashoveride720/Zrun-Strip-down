package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import p394ig.C14618a;
import p394ig.C14621d;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.je */
/* JADX INFO: loaded from: classes4.dex */
public final class C9932je {

    /* JADX INFO: renamed from: a */
    public final C9871gc f61869a;

    /* JADX INFO: renamed from: b */
    public final Activity f61870b;

    /* JADX INFO: renamed from: c */
    public final C14618a f61871c;

    /* JADX INFO: renamed from: d */
    public final C14621d f61872d;

    public /* synthetic */ C9932je(C9871gc c9871gc, Activity activity, C14618a c14618a, C14621d c14621d, C9892hd c9892hd) {
        this.f61869a = c9871gc;
        this.f61870b = activity;
        this.f61871c = c14618a;
        this.f61872d = c14621d;
    }

    /* JADX INFO: renamed from: a */
    public static /* bridge */ /* synthetic */ C9919j1 m59133a(C9932je c9932je) throws C9759b5 {
        Bundle bundle;
        List list;
        List list2;
        PackageInfo packageInfo;
        C9919j1 c9919j1 = new C9919j1();
        String strM76139d = c9932je.f61872d.m76139d();
        if (TextUtils.isEmpty(strM76139d)) {
            try {
                C9871gc c9871gc = c9932je.f61869a;
                bundle = c9871gc.f61798a.getPackageManager().getApplicationInfo(c9871gc.f61798a.getPackageName(), 128).metaData;
            } catch (PackageManager.NameNotFoundException unused) {
                bundle = null;
            }
            if (bundle != null) {
                strM76139d = bundle.getString("com.google.android.gms.ads.APPLICATION_ID");
            }
            if (TextUtils.isEmpty(strM76139d)) {
                throw new C9759b5(3, "The UMP SDK requires a valid application ID in your AndroidManifest.xml through a com.google.android.gms.ads.APPLICATION_ID meta-data tag.\nExample AndroidManifest:\n    <meta-data\n        android:name=\"com.google.android.gms.ads.APPLICATION_ID\"\n        android:value=\"ca-app-pub-0000000000000000~0000000000\">");
            }
        }
        c9919j1.f61856a = strM76139d;
        C14618a c14618a = c9932je.f61871c;
        if (c14618a.m76133b()) {
            ArrayList arrayList = new ArrayList();
            int iM76132a = c14618a.m76132a();
            if (iM76132a == 1) {
                arrayList.add(EnumC9818e1.GEO_OVERRIDE_EEA);
            } else if (iM76132a == 2) {
                arrayList.add(EnumC9818e1.GEO_OVERRIDE_NON_EEA);
            } else if (iM76132a == 3) {
                arrayList.add(EnumC9818e1.GEO_OVERRIDE_REGULATED_US_STATE);
            } else if (iM76132a == 4) {
                arrayList.add(EnumC9818e1.GEO_OVERRIDE_OTHER);
            }
            arrayList.add(EnumC9818e1.PREVIEWING_DEBUG_MESSAGES);
            list = arrayList;
        } else {
            list = Collections.EMPTY_LIST;
        }
        c9919j1.f61865j = list;
        C9871gc c9871gc2 = c9932je.f61869a;
        c9919j1.f61861f = c9871gc2.f61799b.m59301b();
        c9919j1.f61860e = Boolean.valueOf(c9932je.f61872d.m76138c());
        c9919j1.f61859d = Locale.getDefault().toLanguageTag();
        C9839f1 c9839f1 = new C9839f1();
        int i10 = Build.VERSION.SDK_INT;
        c9839f1.f61753b = Integer.valueOf(i10);
        c9839f1.f61752a = Build.MODEL;
        c9839f1.f61754c = 2;
        c9919j1.f61858c = c9839f1;
        Configuration configuration = c9871gc2.f61798a.getResources().getConfiguration();
        c9871gc2.f61798a.getResources().getConfiguration();
        C9880h1 c9880h1 = new C9880h1();
        c9880h1.f61825a = Integer.valueOf(configuration.screenWidthDp);
        c9880h1.f61826b = Integer.valueOf(configuration.screenHeightDp);
        c9880h1.f61827c = Double.valueOf(c9871gc2.f61798a.getResources().getDisplayMetrics().density);
        if (i10 < 28) {
            list2 = Collections.EMPTY_LIST;
        } else {
            Activity activity = c9932je.f61870b;
            Window window = activity == null ? null : activity.getWindow();
            View decorView = window == null ? null : window.getDecorView();
            WindowInsets rootWindowInsets = decorView == null ? null : decorView.getRootWindowInsets();
            DisplayCutout displayCutout = rootWindowInsets == null ? null : rootWindowInsets.getDisplayCutout();
            if (displayCutout == null) {
                list2 = Collections.EMPTY_LIST;
            } else {
                displayCutout.getSafeInsetBottom();
                ArrayList arrayList2 = new ArrayList();
                for (Rect rect : displayCutout.getBoundingRects()) {
                    if (rect != null) {
                        C9860g1 c9860g1 = new C9860g1();
                        c9860g1.f61795b = Integer.valueOf(rect.left);
                        c9860g1.f61796c = Integer.valueOf(rect.right);
                        c9860g1.f61794a = Integer.valueOf(rect.top);
                        c9860g1.f61797d = Integer.valueOf(rect.bottom);
                        arrayList2.add(c9860g1);
                    }
                }
                list2 = arrayList2;
            }
        }
        c9880h1.f61828d = list2;
        c9919j1.f61862g = c9880h1;
        Application application = c9871gc2.f61798a;
        try {
            packageInfo = c9871gc2.f61798a.getPackageManager().getPackageInfo(application.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused2) {
            packageInfo = null;
        }
        C9797d1 c9797d1 = new C9797d1();
        c9797d1.f61703a = application.getPackageName();
        C9871gc c9871gc3 = c9932je.f61869a;
        CharSequence applicationLabel = c9871gc3.f61798a.getPackageManager().getApplicationLabel(c9871gc3.f61798a.getApplicationInfo());
        c9797d1.f61704b = applicationLabel != null ? applicationLabel.toString() : null;
        if (packageInfo != null) {
            c9797d1.f61705c = Long.toString(Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode);
        }
        c9919j1.f61863h = c9797d1;
        C9900i1 c9900i1 = new C9900i1();
        c9900i1.f61849a = "4.0.0";
        c9919j1.f61864i = c9900i1;
        c9919j1.f61857b = c9932je.f61872d.m76137b();
        return c9919j1;
    }
}
