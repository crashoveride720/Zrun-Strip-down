package com.baidu.navisdk.util.logic;

import android.annotation.SuppressLint;
import android.location.GpsSatellite;
import android.location.GpsStatus;
import android.location.LocationManager;
import android.os.Build;
import android.os.SystemClock;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import java.text.DecimalFormat;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.baidu.navisdk.util.logic.e */
/* JADX INFO: loaded from: classes3.dex */
public class C7363e {

    /* JADX INFO: renamed from: g */
    private static final String f35120g = "e";

    /* JADX INFO: renamed from: h */
    private static C7363e f35121h;

    /* JADX INFO: renamed from: a */
    private final DecimalFormat f35122a = new DecimalFormat(".00");

    /* JADX INFO: renamed from: b */
    private long f35123b = 0;

    /* JADX INFO: renamed from: c */
    private GpsStatus f35124c = null;

    /* JADX INFO: renamed from: d */
    private final Set<String> f35125d = new HashSet();

    /* JADX INFO: renamed from: e */
    private int f35126e = 0;

    /* JADX INFO: renamed from: f */
    private int f35127f = 0;

    private C7363e() {
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: a */
    private void m38684a(LocationManager locationManager) {
        int i10;
        int i11;
        try {
            GpsStatus gpsStatus = this.f35124c;
            if (gpsStatus == null) {
                this.f35124c = locationManager.getGpsStatus(null);
            } else {
                locationManager.getGpsStatus(gpsStatus);
            }
            GpsStatus gpsStatus2 = this.f35124c;
            if (gpsStatus2 != null) {
                HashSet hashSet = new HashSet();
                char c10 = 0;
                if (this.f35125d.size() == 0) {
                    i10 = 0;
                    i11 = 0;
                    c10 = 1;
                } else {
                    i10 = 0;
                    i11 = 0;
                }
                for (GpsSatellite gpsSatellite : gpsStatus2.getSatellites()) {
                    if (gpsSatellite.usedInFix()) {
                        i10++;
                        String str = ((int) gpsSatellite.getAzimuth()) + "-" + ((int) gpsSatellite.getElevation()) + "-" + gpsSatellite.getPrn() + "-" + this.f35122a.format(gpsSatellite.getSnr()) + "-" + gpsSatellite.hasAlmanac() + "-" + gpsSatellite.hasEphemeris();
                        hashSet.add(str);
                        if (this.f35125d.size() <= 0) {
                            LogUtil.m37974e(f35120g, "jsate, compare, last set is null.");
                        } else if (this.f35125d.contains(str)) {
                            this.f35125d.remove(str);
                            LogUtil.m37974e(f35120g, "jsate, compare, last set contains : " + str);
                        } else {
                            LogUtil.m37974e(f35120g, "jsate, compare, last set do not contains : " + str);
                        }
                    }
                    i11++;
                }
                if (c10 == 0 && this.f35125d.size() == 0) {
                    c10 = 2;
                }
                if (c10 == 2) {
                    this.f35127f++;
                    LogUtil.m37974e(f35120g, "jsate, compare, is same!!!!");
                } else {
                    LogUtil.m37974e(f35120g, "jsate, compare, is not same.");
                }
                this.f35126e++;
                this.f35125d.clear();
                this.f35125d.addAll(hashSet);
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e(f35120g, "jsate, totalCount=" + this.f35126e + ", sameCount=" + this.f35127f + ", fixedS=" + i10 + ", searchS=" + i11);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public static C7363e m38686c() {
        if (f35121h == null) {
            synchronized (C7363e.class) {
                try {
                    if (f35121h == null) {
                        f35121h = new C7363e();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f35121h;
    }

    /* JADX INFO: renamed from: b */
    public void m38689b() {
        this.f35123b = 0L;
        this.f35124c = null;
        this.f35125d.clear();
        this.f35126e = 0;
        this.f35127f = 0;
    }

    /* JADX INFO: renamed from: a */
    public void m38687a(LocationManager locationManager, C7371m c7371m) {
        if (locationManager != null && SystemClock.elapsedRealtime() - this.f35123b > 5000) {
            this.f35123b = SystemClock.elapsedRealtime();
            LogUtil.m37974e(f35120g, "judgeSatellite");
            if (Build.VERSION.SDK_INT >= 31) {
                m38685a(c7371m);
            } else {
                m38684a(locationManager);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m38685a(C7371m c7371m) {
        if (c7371m == null) {
            return;
        }
        int iM38781a = c7371m.m38781a();
        HashSet hashSet = new HashSet();
        char c10 = this.f35125d.size() == 0 ? (char) 1 : (char) 0;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < iM38781a; i12++) {
            if (c7371m.m38789h(i12)) {
                i10++;
                String str = ((int) c7371m.m38783b(i12)) + "-" + ((int) c7371m.m38786e(i12)) + "-" + c7371m.m38785d(i12) + "-" + this.f35122a.format(c7371m.m38784c(i12)) + "-" + c7371m.m38787f(i12) + "-" + c7371m.m38788g(i12);
                hashSet.add(str);
                if (this.f35125d.size() > 0) {
                    if (this.f35125d.contains(str)) {
                        this.f35125d.remove(str);
                        LogUtil.m37974e(f35120g, "jsate, compare, last set contains : ".concat(str));
                    } else {
                        LogUtil.m37974e(f35120g, "jsate, compare, last set do not contains : ".concat(str));
                    }
                } else {
                    LogUtil.m37974e(f35120g, "jsate, compare, last set is null.");
                }
            }
            i11++;
        }
        if (c10 == 0 && this.f35125d.size() == 0) {
            c10 = 2;
        }
        if (c10 == 2) {
            this.f35127f++;
            LogUtil.m37974e(f35120g, "jsate, compare, is same!!!!");
        } else {
            LogUtil.m37974e(f35120g, "jsate, compare, is not same.");
        }
        this.f35126e++;
        this.f35125d.clear();
        this.f35125d.addAll(hashSet);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f35120g, "jsate, totalCount=" + this.f35126e + ", sameCount=" + this.f35127f + ", fixedS=" + i10 + ", searchS=" + i11);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m38688a() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f35120g, "ism, totalCount=" + this.f35126e + ", sameCount=" + this.f35127f + ", r=" + ((((double) this.f35127f) * 1.0d) / ((double) this.f35126e)));
        }
        int i10 = this.f35126e;
        if (i10 > 10 && (((double) this.f35127f) * 1.0d) / ((double) i10) > 0.3d) {
            LogUtil.m37974e(f35120g, "ism, true");
            C7411b.m39083r().m39087a("7.3", "5", null, null);
            return true;
        }
        LogUtil.m37974e(f35120g, "ism, false");
        return false;
    }
}
