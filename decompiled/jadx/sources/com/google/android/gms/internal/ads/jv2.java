package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import p518og.InterfaceFutureC16850n;
import p641te.C18881c;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class jv2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final ApplicationInfo f51001a;

    /* JADX INFO: renamed from: b */
    public final PackageInfo f51002b;

    /* JADX INFO: renamed from: c */
    public final Context f51003c;

    public jv2(ApplicationInfo applicationInfo, PackageInfo packageInfo, Context context) {
        this.f51001a = applicationInfo;
        this.f51002b = packageInfo;
        this.f51003c = context;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0077  */
    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        String strValueOf;
        String installingPackageName;
        String initiatingPackageName;
        String str = this.f51001a.packageName;
        PackageInfo packageInfo = this.f51002b;
        String str2 = null;
        Integer numValueOf = packageInfo == null ? null : Integer.valueOf(packageInfo.versionCode);
        String str3 = packageInfo == null ? null : packageInfo.versionName;
        try {
            Context context = this.f51003c;
            tm3 tm3Var = C21148d2.f102776l;
            strValueOf = String.valueOf(C18881c.m91789a(context).m91785d(str));
        } catch (PackageManager.NameNotFoundException unused) {
            strValueOf = null;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43484He)).booleanValue()) {
                try {
                    InstallSourceInfo installSourceInfo = this.f51003c.getPackageManager().getInstallSourceInfo(str);
                    if (installSourceInfo != null) {
                        installingPackageName = installSourceInfo.getInstallingPackageName();
                        try {
                            if (TextUtils.isEmpty(installingPackageName)) {
                                C21183m1.m98902k("No installing package name found");
                                installingPackageName = null;
                            }
                            initiatingPackageName = installSourceInfo.getInitiatingPackageName();
                            try {
                                if (TextUtils.isEmpty(initiatingPackageName)) {
                                    C21183m1.m98902k("No initiating package name found");
                                    initiatingPackageName = str2;
                                }
                            } catch (PackageManager.NameNotFoundException e10) {
                                e = e10;
                                str2 = initiatingPackageName;
                                C19070s.m92446l().m57511l(e, "PackageInfoSignalSource.getInstallSourceInfo");
                            }
                        } catch (PackageManager.NameNotFoundException e11) {
                            e = e11;
                        }
                    } else {
                        installingPackageName = null;
                        initiatingPackageName = null;
                    }
                } catch (PackageManager.NameNotFoundException e12) {
                    e = e12;
                    installingPackageName = null;
                }
            } else {
                installingPackageName = null;
                initiatingPackageName = null;
            }
        } else {
            installingPackageName = null;
            initiatingPackageName = null;
        }
        return jf4.m51318a(new kv2(str, numValueOf, str3, strValueOf, installingPackageName, initiatingPackageName));
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 29;
    }
}
