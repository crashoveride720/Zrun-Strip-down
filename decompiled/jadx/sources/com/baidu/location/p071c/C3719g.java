package com.baidu.location.p071c;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.telephony.TelephonyManager;
import com.baidu.location.p071c.p072a.C3675a;
import com.baidu.location.p071c.p072a.C3677b;
import com.baidu.p055ar.C2968b0;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.location.c.g */
/* JADX INFO: loaded from: classes2.dex */
public class C3719g {

    /* JADX INFO: renamed from: d */
    private static boolean f17607d = false;

    /* JADX INFO: renamed from: e */
    private static C3717e f17608e;

    /* JADX INFO: renamed from: a */
    private boolean f17609a = true;

    /* JADX INFO: renamed from: b */
    private boolean f17610b = true;

    /* JADX INFO: renamed from: c */
    private boolean f17611c = false;

    /* JADX INFO: renamed from: com.baidu.location.c.g$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f17612a;

        static {
            int[] iArr = new int[a.values().length];
            f17612a = iArr;
            try {
                iArr[a.ONLY_CELL_MODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17612a[a.ONLY_WIFI_MODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17612a[a.GET_ALL_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.c.g$a */
    public enum a {
        ONLY_CELL_MODE,
        ONLY_WIFI_MODE,
        GET_ALL_DATA
    }

    /* JADX INFO: renamed from: h */
    public static C3717e m16373h() {
        return f17608e;
    }

    /* JADX INFO: renamed from: a */
    public void m16382a(a aVar) {
        int i10 = AnonymousClass1.f17612a[aVar.ordinal()];
        if (i10 == 1) {
            this.f17609a = true;
            this.f17610b = false;
        } else if (i10 == 2) {
            this.f17609a = false;
            this.f17610b = true;
        } else if (i10 != 3) {
            C2968b0.m13077a("Illegal this mode : ", aVar);
        } else {
            this.f17609a = true;
            this.f17610b = true;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m16386b() {
        if (this.f17609a) {
            C3675a.m16121a().m16153b();
        }
        if (this.f17610b) {
            C3677b.m16161a().m16180b();
        }
        this.f17611c = false;
    }

    /* JADX INFO: renamed from: c */
    public void m16391c(int i10) {
        C3675a.m16121a().m16154b(Math.max(i10, 29));
    }

    /* JADX INFO: renamed from: d */
    public C3674a m16392d(int i10) {
        if (this.f17611c && this.f17609a) {
            return C3675a.m16121a().m16156c(i10);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public C3723k m16394e(int i10) {
        if (this.f17611c && this.f17610b) {
            return C3677b.m16161a().m16173a(i10);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public WifiInfo m16396f() {
        return C3677b.m16161a().m16184f();
    }

    /* JADX INFO: renamed from: g */
    public C3723k m16397g() {
        return C3677b.m16161a().m16182d();
    }

    /* JADX INFO: renamed from: c */
    public String m16390c(C3674a c3674a) {
        return C3675a.m16121a().m16152b(c3674a);
    }

    /* JADX INFO: renamed from: c */
    public long m16389c() {
        return C3677b.m16161a().m16181c();
    }

    /* JADX INFO: renamed from: d */
    public boolean m16393d() {
        return C3675a.m16121a().m16158c();
    }

    /* JADX INFO: renamed from: e */
    public String m16395e() {
        return C3677b.m16161a().m16183e();
    }

    /* JADX INFO: renamed from: b */
    public HashSet<String> m16385b(C3674a c3674a) {
        return C3675a.m16121a().m16157c(c3674a);
    }

    /* JADX INFO: renamed from: b */
    public void m16387b(int i10) {
        if (i10 >= 0) {
            C3677b.m16161a().m16177a(i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m16388b(boolean z10) {
        C3675a.m16121a().m16155b(z10);
    }

    /* JADX INFO: renamed from: a */
    public String m16375a(int i10, boolean z10, C3723k c3723k, int i11) {
        return C3677b.m16161a().m16174a(i10, z10, c3723k, i11);
    }

    /* JADX INFO: renamed from: a */
    public String m16376a(WifiInfo wifiInfo, String str) {
        return C3677b.m16161a().m16175a(wifiInfo, str);
    }

    /* JADX INFO: renamed from: a */
    public String m16377a(C3674a c3674a) {
        return C3675a.m16121a().m16146a(c3674a);
    }

    /* JADX INFO: renamed from: a */
    public String m16378a(C3723k c3723k, int i10, String str, boolean z10, int i11) {
        return C3677b.m16161a().m16176a(c3723k, i10, str, z10, i11);
    }

    /* JADX INFO: renamed from: a */
    public void m16379a(int i10) {
        if (i10 >= 0) {
            C3675a.m16121a().m16147a(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m16380a(Context context, List<String> list) {
        if (this.f17609a) {
            C3675a.m16121a().m16148a(context);
        }
        if (this.f17610b) {
            C3677b.m16161a().m16178a(context, list);
        }
        this.f17611c = true;
    }

    /* JADX INFO: renamed from: a */
    public void m16381a(C3717e c3717e) {
        f17608e = c3717e;
    }

    /* JADX INFO: renamed from: a */
    public C3674a m16374a(C3674a c3674a, TelephonyManager telephonyManager) {
        return C3675a.m16121a().m16151b(c3674a, telephonyManager);
    }

    /* JADX INFO: renamed from: a */
    public void m16383a(boolean z10) {
        C3675a.m16121a().m16149a(z10);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m16372a() {
        return f17607d;
    }

    /* JADX INFO: renamed from: a */
    public boolean m16384a(C3674a c3674a, C3674a c3674a2) {
        return C3675a.m16121a().m16150a(c3674a, c3674a2);
    }
}
