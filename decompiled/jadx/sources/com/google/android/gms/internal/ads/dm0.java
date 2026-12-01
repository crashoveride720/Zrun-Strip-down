package com.google.android.gms.internal.ads;

import ae.C0186f;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.jieli.component.audio.AudioConfig;
import java.util.Locale;
import p641te.C18881c;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.C19466x;
import p781zd.C21148d2;
import se.C18470i;
import se.C18476o;

/* JADX INFO: loaded from: classes4.dex */
public final class dm0 {

    /* JADX INFO: renamed from: A */
    public int f46026A;

    /* JADX INFO: renamed from: B */
    public final String f46027B;

    /* JADX INFO: renamed from: C */
    public boolean f46028C;

    /* JADX INFO: renamed from: a */
    public int f46029a;

    /* JADX INFO: renamed from: b */
    public boolean f46030b;

    /* JADX INFO: renamed from: c */
    public boolean f46031c;

    /* JADX INFO: renamed from: d */
    public int f46032d;

    /* JADX INFO: renamed from: e */
    public int f46033e;

    /* JADX INFO: renamed from: f */
    public int f46034f;

    /* JADX INFO: renamed from: g */
    public String f46035g;

    /* JADX INFO: renamed from: h */
    public int f46036h;

    /* JADX INFO: renamed from: i */
    public int f46037i;

    /* JADX INFO: renamed from: j */
    public int f46038j;

    /* JADX INFO: renamed from: k */
    public boolean f46039k;

    /* JADX INFO: renamed from: l */
    public int f46040l;

    /* JADX INFO: renamed from: m */
    public double f46041m;

    /* JADX INFO: renamed from: n */
    public boolean f46042n;

    /* JADX INFO: renamed from: o */
    public String f46043o;

    /* JADX INFO: renamed from: p */
    public String f46044p;

    /* JADX INFO: renamed from: q */
    public final boolean f46045q;

    /* JADX INFO: renamed from: r */
    public final boolean f46046r;

    /* JADX INFO: renamed from: s */
    public final String f46047s;

    /* JADX INFO: renamed from: t */
    public final boolean f46048t;

    /* JADX INFO: renamed from: u */
    public final boolean f46049u;

    /* JADX INFO: renamed from: v */
    public final boolean f46050v;

    /* JADX INFO: renamed from: w */
    public final String f46051w;

    /* JADX INFO: renamed from: x */
    public final String f46052x;

    /* JADX INFO: renamed from: y */
    public float f46053y;

    /* JADX INFO: renamed from: z */
    public int f46054z;

    /* JADX WARN: Code duplicated, block: B:12:0x0062  */
    public dm0(Context context) {
        ActivityInfo activityInfo;
        String string;
        DisplayMetrics displayMetrics;
        PackageManager packageManager = context.getPackageManager();
        b40.m46816a(context);
        m48277b(context);
        m48278c(context);
        m48279d(context);
        Locale locale = Locale.getDefault();
        this.f46045q = m48275e(packageManager, "geo:0,0?q=donuts") != null;
        this.f46046r = m48275e(packageManager, "http://www.google.com") != null;
        this.f46047s = locale.getCountry();
        C19070s.m92441g();
        C19466x.m93622a();
        this.f46048t = C0186f.m848C();
        this.f46049u = C18470i.m89639c(context);
        this.f46050v = C18470i.m89640d(context);
        this.f46051w = locale.getLanguage();
        ResolveInfo resolveInfoM48275e = m48275e(packageManager, "market://details?id=com.google.android.gms.ads");
        String string2 = null;
        if (resolveInfoM48275e == null || (activityInfo = resolveInfoM48275e.activityInfo) == null) {
            string = null;
        } else {
            try {
                PackageInfo packageInfoM91787f = C18881c.m91789a(context).m91787f(activityInfo.packageName, 0);
                if (packageInfoM91787f != null) {
                    int i10 = packageInfoM91787f.versionCode;
                    String str = activityInfo.packageName;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 1 + String.valueOf(str).length());
                    sb2.append(i10);
                    sb2.append(".");
                    sb2.append(str);
                    string = sb2.toString();
                } else {
                    string = null;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        this.f46052x = string;
        try {
            PackageInfo packageInfoM91787f2 = C18881c.m91789a(context).m91787f("com.android.vending", 128);
            if (packageInfoM91787f2 != null) {
                int i11 = packageInfoM91787f2.versionCode;
                String str2 = packageInfoM91787f2.packageName;
                StringBuilder sb3 = new StringBuilder(String.valueOf(i11).length() + 1 + String.valueOf(str2).length());
                sb3.append(i11);
                sb3.append(".");
                sb3.append(str2);
                string2 = sb3.toString();
            }
        } catch (Exception unused2) {
        }
        this.f46027B = string2;
        Resources resources = context.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return;
        }
        this.f46053y = displayMetrics.density;
        this.f46054z = displayMetrics.widthPixels;
        this.f46026A = displayMetrics.heightPixels;
    }

    /* JADX INFO: renamed from: e */
    public static ResolveInfo m48275e(PackageManager packageManager, String str) {
        try {
            return packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)), 65536);
        } catch (Throwable th2) {
            C19070s.m92446l().m57511l(th2, "DeviceInfo.getResolveInfo");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final em0 m48276a() {
        return new em0(this.f46029a, this.f46045q, this.f46046r, this.f46035g, this.f46047s, this.f46048t, this.f46049u, this.f46050v, this.f46030b, this.f46031c, this.f46051w, this.f46052x, this.f46027B, this.f46032d, this.f46036h, this.f46037i, this.f46038j, this.f46033e, this.f46034f, this.f46053y, this.f46054z, this.f46026A, this.f46041m, this.f46042n, this.f46039k, this.f46040l, this.f46043o, this.f46028C, this.f46044p);
    }

    /* JADX INFO: renamed from: b */
    public final void m48277b(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO);
        if (audioManager != null) {
            try {
                this.f46029a = audioManager.getMode();
                this.f46030b = audioManager.isMusicActive();
                this.f46031c = audioManager.isSpeakerphoneOn();
                this.f46032d = audioManager.getStreamVolume(3);
                this.f46033e = audioManager.getRingerMode();
                this.f46034f = audioManager.getStreamVolume(2);
                return;
            } catch (Throwable th2) {
                C19070s.m92446l().m57511l(th2, "DeviceInfo.gatherAudioInfo");
            }
        }
        this.f46029a = -2;
        this.f46030b = false;
        this.f46031c = false;
        this.f46032d = 0;
        this.f46033e = 2;
        this.f46034f = 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0031  */
    /* JADX INFO: renamed from: c */
    public final void m48278c(Context context) {
        int networkType;
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        this.f46035g = telephonyManager.getNetworkOperator();
        if (C18476o.m89661f()) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43929ha)).booleanValue()) {
                networkType = 0;
            } else {
                networkType = telephonyManager.getNetworkType();
            }
        } else {
            networkType = telephonyManager.getNetworkType();
        }
        this.f46037i = networkType;
        this.f46038j = telephonyManager.getPhoneType();
        this.f46036h = -2;
        this.f46039k = false;
        this.f46040l = -1;
        C19070s.m92441g();
        if (C21148d2.m98818d(context, "android.permission.ACCESS_NETWORK_STATE")) {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                this.f46036h = activeNetworkInfo.getType();
                this.f46040l = activeNetworkInfo.getDetailedState().ordinal();
            } else {
                this.f46036h = -1;
            }
            this.f46039k = connectivityManager.isActiveNetworkMetered();
        }
    }

    @SuppressLint({"UnprotectedReceiver"})
    /* JADX INFO: renamed from: d */
    public final void m48279d(Context context) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        Intent intentRegisterReceiver = (!((Boolean) C19327a0.m93451c().m58502d(b40.f43618Pc)).booleanValue() || Build.VERSION.SDK_INT < 33) ? context.registerReceiver(null, intentFilter) : context.registerReceiver(null, intentFilter, 4);
        if (intentRegisterReceiver == null) {
            this.f46041m = -1.0d;
            this.f46042n = false;
        } else {
            int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
            this.f46041m = intentRegisterReceiver.getIntExtra(MapBundleKey.MapObjKey.OBJ_LEVEL, -1) / intentRegisterReceiver.getIntExtra("scale", -1);
            this.f46042n = intExtra == 2 || intExtra == 5;
        }
    }

    public dm0(Context context, em0 em0Var) {
        b40.m46816a(context);
        m48277b(context);
        m48278c(context);
        m48279d(context);
        this.f46043o = Build.FINGERPRINT;
        this.f46044p = Build.DEVICE;
        this.f46028C = d50.m48062a(context);
        this.f46045q = em0Var.f47010a;
        this.f46046r = em0Var.f47011b;
        this.f46047s = em0Var.f47012c;
        this.f46048t = em0Var.f47013d;
        this.f46049u = em0Var.f47014e;
        this.f46050v = em0Var.f47015f;
        this.f46051w = em0Var.f47016g;
        this.f46052x = em0Var.f47017h;
        this.f46027B = em0Var.f47018i;
        this.f46053y = em0Var.f47021l;
        this.f46054z = em0Var.f47022m;
        this.f46026A = em0Var.f47023n;
    }
}
