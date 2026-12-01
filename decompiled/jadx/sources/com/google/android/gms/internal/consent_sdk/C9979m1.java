package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.m1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9979m1 {

    /* JADX INFO: renamed from: a */
    public final Application f61925a;

    /* JADX INFO: renamed from: b */
    public C9781c6 f61926b;

    /* JADX INFO: renamed from: d */
    public C10223y5 f61928d;

    /* JADX INFO: renamed from: c */
    public C10163v5 f61927c = null;

    /* JADX INFO: renamed from: e */
    public String f61929e = null;

    public C9979m1(Application application) {
        this.f61925a = application;
    }

    /* JADX INFO: renamed from: a */
    public final C9886h7 m59194a(int i10, String str, long j10) {
        Bundle bundle;
        C9845f7 c9845f7M59109v = C9886h7.m59109v();
        C10183w5 c10183w5M58976v = C9823e6.m58976v();
        C10243z5 c10243z5M58864v = C9739a6.m58864v();
        c10243z5M58864v.m59495j(i10);
        if (str != null) {
            c10243z5M58864v.m59493h(str);
        }
        if (j10 > 0) {
            c10243z5M58864v.m59494i(j10);
        }
        c10183w5M58976v.m59433l((C9739a6) c10243z5M58864v.m59402c());
        String str2 = this.f61929e;
        PackageInfo packageInfo = null;
        if (str2 == null) {
            try {
                Application application = this.f61925a;
                bundle = application.getPackageManager().getApplicationInfo(application.getPackageName(), 128).metaData;
            } catch (PackageManager.NameNotFoundException unused) {
                bundle = null;
            }
            if (bundle != null) {
                this.f61929e = bundle.getString("com.google.android.gms.ads.APPLICATION_ID");
            }
            if (TextUtils.isEmpty(this.f61929e)) {
                Log.w("UserMessagingPlatform", "The UMP SDK requires a valid application ID in your AndroidManifest.xml through a com.google.android.gms.ads.APPLICATION_ID meta-data tag.\nExample AndroidManifest:\n    <meta-data\n        android:name=\"com.google.android.gms.ads.APPLICATION_ID\"\n        android:value=\"ca-app-pub-0000000000000000~0000000000\">");
            }
            str2 = this.f61929e;
        }
        if (str2 != null) {
            c10183w5M58976v.m59430i(str2);
        }
        C9781c6 c9781c6 = this.f61926b;
        if (c9781c6 == null) {
            C9760b6 c9760b6M58925v = C9781c6.m58925v();
            c9760b6M58925v.m58894h("4.0.0");
            c9781c6 = (C9781c6) c9760b6M58925v.m59402c();
            this.f61926b = c9781c6;
        }
        c10183w5M58976v.m59434n(c9781c6);
        C10223y5 c10223y5 = this.f61928d;
        if (c10223y5 == null) {
            C10203x5 c10203x5M59462v = C10223y5.m59462v();
            c10203x5M59462v.m59449h(Build.VERSION.SDK_INT);
            c10203x5M59462v.m59450i(Build.MODEL);
            c10203x5M59462v.m59452k(3);
            c10203x5M59462v.m59451j(Build.VERSION.RELEASE);
            c10223y5 = (C10223y5) c10203x5M59462v.m59402c();
            this.f61928d = c10223y5;
        }
        c10183w5M58976v.m59432k(c10223y5);
        C10163v5 c10163v5 = this.f61927c;
        if (c10163v5 == null) {
            Application application2 = this.f61925a;
            String packageName = application2.getPackageName();
            try {
                packageInfo = application2.getPackageManager().getPackageInfo(packageName, 0);
            } catch (PackageManager.NameNotFoundException unused2) {
            }
            if (packageInfo != null) {
                C10143u5 c10143u5M59394v = C10163v5.m59394v();
                c10143u5M59394v.m59372i(Long.toString(Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode));
                c10143u5M59394v.m59371h(packageName);
                this.f61927c = (C10163v5) c10143u5M59394v.m59402c();
            }
            c10163v5 = this.f61927c;
        }
        if (c10163v5 != null) {
            c10183w5M58976v.m59431j(c10163v5);
        }
        String string = PreferenceManager.getDefaultSharedPreferences(this.f61925a).getString("UMP_eids", "");
        if (string != null && !string.isEmpty()) {
            Iterator it = C10000n2.m59213a(',').m59215b(string).iterator();
            while (it.hasNext()) {
                c10183w5M58976v.m59429h((String) it.next());
            }
        }
        c9845f7M59109v.m58995h((C9823e6) c10183w5M58976v.m59402c());
        c9845f7M59109v.m58996i(System.currentTimeMillis());
        return (C9886h7) c9845f7M59109v.m59402c();
    }
}
