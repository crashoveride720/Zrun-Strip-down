package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.baidu.navisdk.util.jar.style.StyleAttr;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.google.android.gms.ads.internal.client.zzm;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;
import p781zd.InterfaceC21190o1;

/* JADX INFO: loaded from: classes4.dex */
public final class yp0 {

    /* JADX INFO: renamed from: h */
    public final String f60396h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC21190o1 f60397i;

    /* JADX INFO: renamed from: a */
    public long f60389a = -1;

    /* JADX INFO: renamed from: b */
    public long f60390b = -1;

    /* JADX INFO: renamed from: c */
    public int f60391c = -1;

    /* JADX INFO: renamed from: d */
    public int f60392d = -1;

    /* JADX INFO: renamed from: e */
    public long f60393e = 0;

    /* JADX INFO: renamed from: f */
    public final Object f60394f = new Object();

    /* JADX INFO: renamed from: g */
    public final Object f60395g = new Object();

    /* JADX INFO: renamed from: j */
    public int f60398j = 0;

    /* JADX INFO: renamed from: k */
    public int f60399k = 0;

    /* JADX INFO: renamed from: l */
    public int f60400l = 0;

    /* JADX INFO: renamed from: m */
    public int f60401m = 0;

    /* JADX INFO: renamed from: n */
    public final Map f60402n = new HashMap();

    /* JADX INFO: renamed from: o */
    public final Map f60403o = new HashMap();

    public yp0(String str, InterfaceC21190o1 interfaceC21190o1) {
        this.f60396h = str;
        this.f60397i = interfaceC21190o1;
    }

    /* JADX INFO: renamed from: a */
    public final void m58321a() {
        synchronized (this.f60394f) {
            this.f60398j++;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m58322b() {
        synchronized (this.f60394f) {
            this.f60399k++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m58323c() {
        synchronized (this.f60394f) {
            this.f60400l++;
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m58324d() {
        int i10;
        synchronized (this.f60394f) {
            i10 = this.f60400l;
        }
        return i10;
    }

    /* JADX INFO: renamed from: e */
    public final void m58325e(zzm zzmVar, long j10) {
        Bundle bundle;
        synchronized (this.f60394f) {
            try {
                InterfaceC21190o1 interfaceC21190o1 = this.f60397i;
                long jMo98912M0 = interfaceC21190o1.mo98912M0();
                long jMo89628b = C19070s.m92449o().mo89628b();
                if (this.f60390b == -1) {
                    if (jMo89628b - jMo98912M0 > ((Long) C19327a0.m93451c().m58502d(b40.f43590O1)).longValue()) {
                        this.f60392d = -1;
                    } else {
                        this.f60392d = interfaceC21190o1.mo98915P0();
                    }
                    this.f60390b = j10;
                    this.f60389a = j10;
                } else {
                    this.f60389a = j10;
                }
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43542L4)).booleanValue() || (bundle = zzmVar.zzc) == null || bundle.getInt("gw", 2) != 1) {
                    this.f60391c++;
                    int i10 = this.f60392d + 1;
                    this.f60392d = i10;
                    if (i10 == 0) {
                        this.f60393e = 0L;
                        interfaceC21190o1.mo98906B(jMo89628b);
                    } else {
                        this.f60393e = jMo89628b - interfaceC21190o1.mo98913N0();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m58326f() {
        m58330j();
    }

    /* JADX INFO: renamed from: g */
    public final void m58327g() {
        m58330j();
    }

    /* JADX INFO: renamed from: h */
    public final Bundle m58328h(Context context, String str) {
        Bundle bundle;
        synchronized (this.f60394f) {
            try {
                bundle = new Bundle();
                if (!this.f60397i.mo98918R0()) {
                    bundle.putString("session_id", this.f60396h);
                }
                bundle.putLong("basets", this.f60390b);
                bundle.putLong("currts", this.f60389a);
                bundle.putString("seq_num", str);
                bundle.putInt("preqs", this.f60391c);
                bundle.putInt("preqs_in_session", this.f60392d);
                bundle.putLong("time_in_session", this.f60393e);
                bundle.putInt("pclick", this.f60398j);
                bundle.putInt("pimp", this.f60399k);
                Context contextM51863a = km0.m51863a(context);
                int identifier = contextM51863a.getResources().getIdentifier("Theme.Translucent", StyleAttr.NAME_STYLE, HttpConstants.OS_TYPE_VALUE);
                boolean z10 = false;
                if (identifier == 0) {
                    int i10 = C21183m1.f102850b;
                    C0195o.m906e("Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
                } else {
                    try {
                        if (identifier == contextM51863a.getPackageManager().getActivityInfo(new ComponentName(contextM51863a.getPackageName(), "com.google.android.gms.ads.AdActivity"), 0).theme) {
                            z10 = true;
                        } else {
                            int i11 = C21183m1.f102850b;
                            C0195o.m906e("Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                        int i12 = C21183m1.f102850b;
                        C0195o.m907f("Fail to fetch AdActivity theme");
                        C0195o.m906e("Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
                    }
                }
                bundle.putBoolean("support_transparent_background", z10);
                bundle.putInt("consent_form_action_identifier", m58324d());
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: i */
    public final xp0 m58329i(Set set, String str) {
        synchronized (this.f60395g) {
            try {
                int i10 = this.f60401m;
                this.f60401m = i10 + 1;
                if (set.isEmpty()) {
                    return new xp0(i10, -1, -1);
                }
                String strJoin = String.join(SystemInfoUtil.COMMA, new TreeSet(set));
                Map map = this.f60402n;
                Integer num = (Integer) map.get(strJoin);
                int iIntValue = 0;
                int iIntValue2 = num == null ? 0 : num.intValue();
                map.put(strJoin, Integer.valueOf(iIntValue2 + 1));
                if (str == null) {
                    return new xp0(i10, iIntValue2, -1);
                }
                StringBuilder sb2 = new StringBuilder(str.length() + 1 + String.valueOf(strJoin).length());
                sb2.append(str);
                sb2.append("|");
                sb2.append(strJoin);
                String string = sb2.toString();
                Map map2 = this.f60403o;
                Integer num2 = (Integer) map2.get(string);
                if (num2 != null) {
                    iIntValue = num2.intValue();
                }
                map2.put(string, Integer.valueOf(iIntValue + 1));
                return new xp0(i10, iIntValue2, iIntValue);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m58330j() {
        if (((Boolean) l60.f51869a.m53280e()).booleanValue()) {
            synchronized (this.f60394f) {
                this.f60391c--;
                this.f60392d--;
            }
        }
    }
}
