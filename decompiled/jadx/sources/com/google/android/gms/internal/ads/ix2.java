package com.google.android.gms.internal.ads;

import ae.C0186f;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.StatFs;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;
import p641te.C18881c;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.C19466x;
import p781zd.C21148d2;
import p781zd.C21220y1;
import se.C18470i;

/* JADX INFO: loaded from: classes4.dex */
public final class ix2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final tf4 f50118a;

    /* JADX INFO: renamed from: b */
    public final Context f50119b;

    /* JADX INFO: renamed from: c */
    public final e72 f50120c;

    /* JADX INFO: renamed from: d */
    public final String f50121d;

    public ix2(tf4 tf4Var, Context context, e72 e72Var, String str) {
        this.f50118a = tf4Var;
        this.f50119b = context;
        this.f50120c = e72Var;
        this.f50121d = str;
    }

    /* JADX INFO: renamed from: b */
    public static ResolveInfo m50936b(PackageManager packageManager, String str) {
        return packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)), 65536);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0131 A[PHI: r1
      0x0131: PHI (r1v17 java.lang.String) = (r1v7 java.lang.String), (r1v7 java.lang.String), (r1v7 java.lang.String), (r1v8 java.lang.String) binds: [B:34:0x012f, B:37:0x014d, B:38:0x014f, B:77:0x0131] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x01b6  */
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ gx2 m50937a() {
        ActivityInfo activityInfo;
        boolean z10;
        String string;
        String string2;
        String str;
        boolean zEquals;
        boolean z11;
        Context context = this.f50119b;
        PackageManager packageManager = context.getPackageManager();
        Locale locale = Locale.getDefault();
        ResolveInfo resolveInfoM50936b = m50936b(packageManager, "geo:0,0?q=donuts");
        ResolveInfo resolveInfoM50936b2 = m50936b(packageManager, "http://www.google.com");
        String country = locale.getCountry();
        C19070s.m92441g();
        C19466x.m93622a();
        boolean zM848C = C0186f.m848C();
        boolean zM89639c = C18470i.m89639c(context);
        boolean zM89640d = C18470i.m89640d(context);
        String language = locale.getLanguage();
        ArrayList arrayList = new ArrayList();
        LocaleList localeList = LocaleList.getDefault();
        for (int i10 = 0; i10 < localeList.size(); i10++) {
            arrayList.add(localeList.get(i10).getLanguage());
        }
        ResolveInfo resolveInfoM50936b3 = m50936b(packageManager, "market://details?id=com.google.android.gms.ads");
        if (resolveInfoM50936b3 == null || (activityInfo = resolveInfoM50936b3.activityInfo) == null) {
            string = null;
            z10 = true;
        } else {
            try {
                z10 = true;
                try {
                    PackageInfo packageInfoM91787f = C18881c.m91789a(context).m91787f(activityInfo.packageName, 0);
                    if (packageInfoM91787f != null) {
                        int i11 = packageInfoM91787f.versionCode;
                        String str2 = activityInfo.packageName;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 1 + String.valueOf(str2).length());
                        sb2.append(i11);
                        sb2.append(".");
                        sb2.append(str2);
                        string = sb2.toString();
                    } else {
                        string = null;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
            } catch (PackageManager.NameNotFoundException unused2) {
                z10 = true;
            }
        }
        try {
            PackageInfo packageInfoM91787f2 = C18881c.m91789a(this.f50119b).m91787f("com.android.vending", 128);
            if (packageInfoM91787f2 != null) {
                int i12 = packageInfoM91787f2.versionCode;
                String str3 = packageInfoM91787f2.packageName;
                StringBuilder sb3 = new StringBuilder(String.valueOf(i12).length() + 1 + String.valueOf(str3).length());
                sb3.append(i12);
                sb3.append(".");
                sb3.append(str3);
                string2 = sb3.toString();
            } else {
                string2 = null;
            }
        } catch (Exception unused3) {
        }
        String strM99028a = null;
        String str4 = Build.FINGERPRINT;
        String language2 = Locale.getDefault().getLanguage();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43364Af)).booleanValue()) {
            C21220y1 c21220y1M98810V = C21148d2.m98810V(this.f50119b);
            language2 = c21220y1M98810V.m99029b();
            strM99028a = c21220y1M98810V.m99028a();
        } else if (((Boolean) C19327a0.m93451c().m58502d(b40.f44257zf)).booleanValue()) {
            language2 = C21148d2.m98810V(this.f50119b).m99029b();
        }
        String str5 = strM99028a;
        String str6 = language2;
        Context context2 = this.f50119b;
        if (packageManager == null) {
            str = string2;
            zEquals = false;
            break;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
        if (listQueryIntentActivities == null || resolveInfoResolveActivity == null) {
            str = string2;
            zEquals = false;
            break;
        }
        int i13 = 0;
        while (true) {
            if (i13 >= listQueryIntentActivities.size()) {
                str = string2;
                zEquals = false;
                break;
            }
            str = string2;
            if (resolveInfoResolveActivity.activityInfo.name.equals(listQueryIntentActivities.get(i13).activityInfo.name)) {
                zEquals = resolveInfoResolveActivity.activityInfo.packageName.equals(hi5.m50365a(context2));
                break;
            }
            i13++;
            string2 = str;
        }
        C19070s.m92441g();
        long availableBytes = new StatFs(Environment.getDataDirectory().getAbsolutePath()).getAvailableBytes() / 1024;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43950id)).booleanValue()) {
            C19070s.m92441g();
            if (C21148d2.m98820e(context2)) {
                z11 = z10;
            } else {
                z11 = false;
            }
        } else {
            z11 = false;
        }
        return new gx2(resolveInfoM50936b != null ? z10 : false, resolveInfoM50936b2 != null ? z10 : false, country, zM848C, zM89639c, zM89640d, language, arrayList, string, str, str4, zEquals, Build.MODEL, availableBytes, z11, ((Boolean) C19327a0.m93451c().m58502d(b40.f44021md)).booleanValue() ? ((Boolean) C19327a0.m93451c().m58502d(b40.f44057od)).booleanValue() ? this.f50121d : C0186f.m860q(context2) : "", Build.VERSION.SDK_INT, str6, str5, this.f50120c.m48585a());
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f50118a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.hx2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f49527a.m50937a();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 38;
    }
}
