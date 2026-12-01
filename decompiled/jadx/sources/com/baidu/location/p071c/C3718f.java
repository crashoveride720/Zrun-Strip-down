package com.baidu.location.p071c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityNr;
import android.telephony.CellIdentityTdscdma;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthNr;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.location.p070b.C3647aa;
import com.baidu.location.p070b.C3649b;
import com.baidu.location.p070b.C3650c;
import com.baidu.location.p070b.C3663p;
import com.baidu.location.p070b.C3669v;
import com.baidu.location.p071c.p072a.C3681d;
import com.baidu.location.p071c.p072a.C3686f0;
import com.baidu.location.p071c.p072a.C3692i0;
import com.baidu.location.p071c.p072a.C3694j0;
import com.baidu.location.p071c.p072a.C3695k;
import com.baidu.location.p071c.p072a.C3708w;
import com.baidu.location.p075e.C3746h;
import com.baidu.location.p078pb.CellCommonValue;
import com.baidu.location.p078pb.CellValue;
import com.baidu.location.p078pb.CellValueList;
import com.baidu.location.p078pb.LteCellValue;
import com.baidu.location.p078pb.NrCellValue;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.google.protobuf.micro.ByteStringMicro;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.baidu.location.c.f */
/* JADX INFO: loaded from: classes2.dex */
public class C3718f {

    /* JADX INFO: renamed from: e */
    private C3719g f17586e;

    /* JADX INFO: renamed from: f */
    private b f17587f;

    /* JADX INFO: renamed from: g */
    private TelephonyManager f17588g;

    /* JADX INFO: renamed from: a */
    private final String f17582a = "NetLocDataManager";

    /* JADX INFO: renamed from: b */
    private final int f17583b = 2000;

    /* JADX INFO: renamed from: c */
    private final int f17584c = 100;

    /* JADX INFO: renamed from: d */
    private final int f17585d = 30000;

    /* JADX INFO: renamed from: h */
    private ConnectivityManager f17589h = null;

    /* JADX INFO: renamed from: i */
    private WifiManager f17590i = null;

    /* JADX INFO: renamed from: j */
    private Handler f17591j = null;

    /* JADX INFO: renamed from: k */
    private String f17592k = null;

    /* JADX INFO: renamed from: l */
    private boolean f17593l = false;

    /* JADX INFO: renamed from: m */
    private long f17594m = 0;

    /* JADX INFO: renamed from: n */
    private long f17595n = 0;

    /* JADX INFO: renamed from: o */
    private long f17596o = 0;

    /* JADX INFO: renamed from: p */
    private long f17597p = 0;

    /* JADX INFO: renamed from: q */
    private boolean f17598q = false;

    /* JADX INFO: renamed from: r */
    private boolean f17599r = false;

    /* JADX INFO: renamed from: s */
    private long f17600s = 0;

    /* JADX INFO: renamed from: com.baidu.location.c.f$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C3718f f17601a = new C3718f();
    }

    /* JADX INFO: renamed from: com.baidu.location.c.f$c */
    public static class c implements Comparator<ScanResult> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ScanResult scanResult, ScanResult scanResult2) {
            return scanResult2.level - scanResult.level;
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.c.f$d */
    public static class d implements Comparator<C3720h> {
        private d() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C3720h c3720h, C3720h c3720h2) {
            return c3720h.f17623g - c3720h2.f17623g;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [android.telephony.TelephonyManager] */
    /* JADX WARN: Type inference failed for: r14v1, types: [com.baidu.location.c.h] */
    /* JADX WARN: Type inference failed for: r14v2, types: [com.baidu.location.c.h] */
    /* JADX WARN: Type inference failed for: r14v22, types: [com.baidu.location.c.h] */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.baidu.location.c.h] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX INFO: renamed from: a */
    private C3720h m16319a(CellInfo cellInfo, TelephonyManager telephonyManager) {
        long jElapsedRealtimeNanos;
        long jCurrentTimeMillis;
        int i10 = Build.VERSION.SDK_INT;
        CellIdentityNr cellIdentityNrM16189a = null;
        try {
            if (!(cellInfo instanceof CellInfoGsm)) {
                ?? r10 = cellInfo instanceof CellInfoCdma;
                try {
                    if (r10 != 0) {
                        C3720h c3720h = new C3720h();
                        CellIdentityCdma cellIdentity = ((CellInfoCdma) cellInfo).getCellIdentity();
                        c3720h.f17617a = 2;
                        c3720h.f17619c = cellIdentity.getSystemId() != Integer.MAX_VALUE ? String.valueOf(cellIdentity.getSystemId()) : null;
                        if (cellInfo.isRegistered()) {
                            c3720h.f17620d = 1;
                        }
                        if (i10 >= 28) {
                            c3720h.f17622f = cellInfo.getCellConnectionStatus();
                        }
                        try {
                            String networkOperator = telephonyManager.getNetworkOperator();
                            if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
                                c3720h.f17618b = networkOperator.substring(0, 3);
                            }
                        } catch (Exception unused) {
                        }
                        if (i10 >= 30) {
                            c3720h.f17621e = System.currentTimeMillis() - (SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis());
                            r10 = c3720h;
                        } else {
                            c3720h.f17621e = System.currentTimeMillis() - ((SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000);
                            r10 = c3720h;
                        }
                    } else if (cellInfo instanceof CellInfoWcdma) {
                        C3720h c3720h2 = new C3720h();
                        CellIdentityWcdma cellIdentity2 = ((CellInfoWcdma) cellInfo).getCellIdentity();
                        c3720h2.f17617a = 4;
                        if (cellInfo.isRegistered()) {
                            c3720h2.f17620d = 1;
                        }
                        if (i10 >= 28) {
                            c3720h2.f17618b = cellIdentity2.getMccString();
                            c3720h2.f17619c = cellIdentity2.getMncString();
                            c3720h2.f17622f = cellInfo.getCellConnectionStatus();
                        } else {
                            c3720h2.f17618b = cellIdentity2.getMcc() == Integer.MAX_VALUE ? null : String.valueOf(cellIdentity2.getMcc());
                            c3720h2.f17619c = cellIdentity2.getMnc() != Integer.MAX_VALUE ? String.valueOf(cellIdentity2.getMnc()) : null;
                        }
                        if (i10 >= 30) {
                            jElapsedRealtimeNanos = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            telephonyManager = c3720h2;
                        } else {
                            jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            telephonyManager = c3720h2;
                        }
                    } else if (i10 >= 29 && C3708w.m16216a(cellInfo)) {
                        C3720h c3720h3 = new C3720h();
                        CellIdentityTdscdma cellIdentity3 = C3686f0.m16194a(cellInfo).getCellIdentity();
                        c3720h3.f17617a = 5;
                        if (cellInfo.isRegistered()) {
                            c3720h3.f17620d = 1;
                        }
                        c3720h3.f17618b = cellIdentity3.getMccString();
                        c3720h3.f17619c = cellIdentity3.getMncString();
                        c3720h3.f17622f = cellInfo.getCellConnectionStatus();
                        if (i10 >= 30) {
                            jElapsedRealtimeNanos = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            telephonyManager = c3720h3;
                        } else {
                            jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            telephonyManager = c3720h3;
                        }
                    } else if (cellInfo instanceof CellInfoLte) {
                        C3721i c3721i = new C3721i();
                        CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                        CellIdentityLte cellIdentity4 = cellInfoLte.getCellIdentity();
                        CellSignalStrengthLte cellSignalStrength = cellInfoLte.getCellSignalStrength();
                        c3721i.f17617a = 3;
                        if (cellInfo.isRegistered()) {
                            c3721i.f17620d = 1;
                        }
                        c3721i.f17624h = cellIdentity4.getCi();
                        c3721i.f17625i = cellIdentity4.getPci();
                        c3721i.f17626j = cellIdentity4.getTac();
                        c3721i.f17634r = cellSignalStrength.getTimingAdvance();
                        if (i10 >= 28) {
                            c3721i.f17618b = cellIdentity4.getMccString();
                            c3721i.f17619c = cellIdentity4.getMncString();
                            c3721i.f17622f = cellInfo.getCellConnectionStatus();
                            c3721i.f17628l = cellIdentity4.getBandwidth();
                        } else {
                            if (cellIdentity4.getMcc() != Integer.MAX_VALUE) {
                                c3721i.f17618b = String.valueOf(cellIdentity4.getMcc());
                            }
                            if (cellIdentity4.getMnc() != Integer.MAX_VALUE) {
                                c3721i.f17619c = String.valueOf(cellIdentity4.getMnc());
                            }
                        }
                        c3721i.f17627k = cellIdentity4.getEarfcn();
                        if (i10 >= 29) {
                            c3721i.f17629m = Math.abs(cellSignalStrength.getRssi());
                        }
                        c3721i.f17630n = Math.abs(cellSignalStrength.getRsrp());
                        c3721i.f17623g = Math.abs(cellSignalStrength.getRsrp());
                        c3721i.f17631o = cellSignalStrength.getRsrq();
                        int rssnr = cellSignalStrength.getRssnr();
                        if (rssnr == Integer.MAX_VALUE && cellInfo.isRegistered()) {
                            rssnr = m16331t();
                        }
                        c3721i.f17632p = rssnr;
                        c3721i.f17633q = cellSignalStrength.getCqi();
                        if (i10 >= 30) {
                            c3721i.f17621e = System.currentTimeMillis() - (SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis());
                            r10 = c3721i;
                        } else {
                            c3721i.f17621e = System.currentTimeMillis() - ((SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000);
                            r10 = c3721i;
                        }
                    } else {
                        if (i10 < 29 || !C3692i0.m16200a(cellInfo)) {
                            return null;
                        }
                        C3722j c3722j = new C3722j();
                        try {
                            cellIdentityNrM16189a = C3681d.m16189a(C3694j0.m16202a(cellInfo).getCellIdentity());
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                        CellSignalStrengthNr cellSignalStrengthNrM16203a = C3695k.m16203a(C3694j0.m16202a(cellInfo).getCellSignalStrength());
                        if (cellIdentityNrM16189a != null) {
                            c3722j.f17617a = 6;
                            c3722j.f17618b = cellIdentityNrM16189a.getMccString();
                            c3722j.f17619c = cellIdentityNrM16189a.getMncString();
                            c3722j.f17635h = cellIdentityNrM16189a.getNci();
                            c3722j.f17636i = cellIdentityNrM16189a.getPci();
                            int tac = cellIdentityNrM16189a.getTac();
                            c3722j.f17637j = tac;
                            if (tac == Integer.MAX_VALUE) {
                                try {
                                    c3722j.f17637j = m16332a(cellIdentityNrM16189a);
                                } catch (Throwable unused2) {
                                }
                            }
                            if (c3722j.f17637j == Integer.MAX_VALUE) {
                                try {
                                    c3722j.f17637j = m16334a(cellIdentityNrM16189a.toString());
                                } catch (Throwable unused3) {
                                }
                            }
                            c3722j.f17638k = cellIdentityNrM16189a.getNrarfcn();
                        }
                        if (cellInfo.isRegistered()) {
                            c3722j.f17620d = 1;
                        }
                        c3722j.f17622f = cellInfo.getCellConnectionStatus();
                        c3722j.f17639l = Math.abs(cellSignalStrengthNrM16203a.getSsRsrp());
                        c3722j.f17623g = Math.abs(cellSignalStrengthNrM16203a.getSsRsrp());
                        c3722j.f17640m = Math.abs(cellSignalStrengthNrM16203a.getSsRsrq());
                        c3722j.f17641n = cellSignalStrengthNrM16203a.getSsSinr();
                        c3722j.f17642o = Math.abs(cellSignalStrengthNrM16203a.getCsiRsrp());
                        c3722j.f17643p = Math.abs(cellSignalStrengthNrM16203a.getCsiRsrq());
                        c3722j.f17644q = cellSignalStrengthNrM16203a.getCsiSinr();
                        if (i10 >= 30) {
                            jElapsedRealtimeNanos = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            telephonyManager = c3722j;
                        } else {
                            jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            telephonyManager = c3722j;
                        }
                    }
                } catch (Error unused4) {
                    r10.f17621e = System.currentTimeMillis();
                }
                return r10;
            }
            C3720h c3720h4 = new C3720h();
            CellIdentityGsm cellIdentity5 = ((CellInfoGsm) cellInfo).getCellIdentity();
            c3720h4.f17617a = 1;
            if (cellInfo.isRegistered()) {
                c3720h4.f17620d = 1;
            }
            if (i10 >= 28) {
                c3720h4.f17618b = cellIdentity5.getMccString();
                c3720h4.f17619c = cellIdentity5.getMncString();
                c3720h4.f17622f = cellInfo.getCellConnectionStatus();
            } else {
                c3720h4.f17618b = cellIdentity5.getMcc() == Integer.MAX_VALUE ? null : String.valueOf(cellIdentity5.getMcc());
                c3720h4.f17619c = cellIdentity5.getMnc() != Integer.MAX_VALUE ? String.valueOf(cellIdentity5.getMnc()) : null;
            }
            if (i10 >= 30) {
                jElapsedRealtimeNanos = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                jCurrentTimeMillis = System.currentTimeMillis();
                telephonyManager = c3720h4;
            } else {
                jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                jCurrentTimeMillis = System.currentTimeMillis();
                telephonyManager = c3720h4;
            }
            telephonyManager.f17621e = jCurrentTimeMillis - jElapsedRealtimeNanos;
            return telephonyManager;
        } catch (Error unused5) {
            telephonyManager.f17621e = System.currentTimeMillis();
            return telephonyManager;
        }
    }

    /* JADX INFO: renamed from: s */
    private synchronized String m16330s() {
        String str;
        str = this.f17592k;
        return (str == null || str.length() == 0) ? null : this.f17592k.replace("\n", "");
    }

    /* JADX INFO: renamed from: t */
    private int m16331t() {
        try {
            TelephonyManager telephonyManager = this.f17588g;
            if (telephonyManager != null) {
                return C3746h.m16464a(telephonyManager.getSignalStrength(), "getLteRssnr");
            }
            return Integer.MAX_VALUE;
        } catch (Exception unused) {
            return Integer.MAX_VALUE;
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: b */
    public long m16347b(C3723k c3723k) {
        long jElapsedRealtimeNanos;
        long j10;
        List<ScanResult> list = c3723k.f17645a;
        if (list == null || list.size() == 0) {
            return 0L;
        }
        try {
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        } catch (Error | Exception unused) {
            jElapsedRealtimeNanos = 0;
        }
        boolean z10 = jElapsedRealtimeNanos > 0;
        if (!z10) {
            return 0L;
        }
        int size = c3723k.f17645a.size();
        if (size > 16) {
            size = 16;
        }
        long j11 = 2147483647L;
        for (int i10 = 0; i10 < size; i10++) {
            if (c3723k.f17645a.get(i10) != null && c3723k.f17645a.get(i10).level != 0 && z10) {
                try {
                    j10 = (jElapsedRealtimeNanos - c3723k.f17645a.get(i10).timestamp) / 1000000;
                } catch (Error | Exception unused2) {
                    j10 = 0;
                }
                if (j10 < j11) {
                    j11 = j10;
                }
            }
        }
        if (!z10) {
            j11 = 0;
        }
        if (j11 < 0) {
            return 0L;
        }
        return j11;
    }

    /* JADX INFO: renamed from: c */
    public long m16351c(C3723k c3723k) {
        long jElapsedRealtimeNanos;
        long j10;
        if (c3723k.m16399a() != 0) {
            try {
                jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
            } catch (Error | Exception unused) {
                jElapsedRealtimeNanos = 0;
            }
            boolean z10 = jElapsedRealtimeNanos > 0;
            if (z10) {
                int size = c3723k.f17645a.size();
                if (size > 16) {
                    size = 16;
                }
                long j11 = 0;
                long j12 = 0;
                long j13 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    if (c3723k.f17645a.get(i10) != null && c3723k.f17645a.get(i10).level != 0 && z10) {
                        try {
                            j10 = (jElapsedRealtimeNanos - c3723k.f17645a.get(i10).timestamp) / 1000000;
                        } catch (Error | Exception unused2) {
                            j10 = 0;
                        }
                        j13 += j10;
                        j11++;
                        if (j10 > j12) {
                            j12 = j10;
                        }
                    }
                }
                return j11 > 1 ? (j13 - j12) / (j11 - 1) : j12;
            }
        }
        return 0L;
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m16354d() {
        m16353c();
        this.f17588g = null;
        this.f17590i = null;
        this.f17587f = null;
    }

    /* JADX INFO: renamed from: e */
    public boolean m16355e() {
        C3719g c3719g = this.f17586e;
        if (c3719g != null) {
            return c3719g.m16393d();
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public synchronized C3674a m16356f() {
        try {
            try {
                if (this.f17586e == null) {
                    return null;
                }
                m16323a(this.f17588g, C3746h.f17830aJ, C3746h.f17831aK, C3746h.f17832aL, C3746h.f17833aM);
                C3674a c3674aM16392d = this.f17586e.m16392d(30000);
                this.f17598q = m16324a(c3674aM16392d, 30000, C3650c.m15807b().f16978dI);
                return c3674aM16392d;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    public int m16357g() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = this.f17589h;
            if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return 0;
            }
            return activeNetworkInfo.getSubtype();
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: h */
    public String m16358h() {
        int simState = -1;
        try {
            TelephonyManager telephonyManager = this.f17588g;
            if (telephonyManager != null) {
                simState = telephonyManager.getSimState();
            }
        } catch (Exception unused) {
        }
        return "&sim=" + simState;
    }

    /* JADX INFO: renamed from: i */
    public void m16359i() {
        this.f17600s = 0L;
    }

    /* JADX INFO: renamed from: j */
    public boolean m16360j() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = this.f17594m;
        if (jCurrentTimeMillis - j10 > 0 && jCurrentTimeMillis - j10 <= 5000) {
            return false;
        }
        this.f17594m = jCurrentTimeMillis;
        m16359i();
        return m16361k();
    }

    /* JADX INFO: renamed from: k */
    public boolean m16361k() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C3719g c3719g = this.f17586e;
        long jM16389c = c3719g != null ? c3719g.m16389c() : 0L;
        long j10 = jCurrentTimeMillis - jM16389c;
        if (j10 > 0) {
            long j11 = this.f17600s;
            if (j10 <= j11 + 5000 || jCurrentTimeMillis - (this.f17595n * 1000) <= j11 + 5000) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 28 && j10 < 25000) {
                return false;
            }
            if (m16362l() && !m16363m() && j10 <= this.f17600s + 10000) {
                return false;
            }
        }
        return m16344a(jM16389c);
    }

    /* JADX INFO: renamed from: l */
    public boolean m16362l() {
        try {
            ConnectivityManager connectivityManager = this.f17589h;
            if (connectivityManager != null) {
                return connectivityManager.getNetworkInfo(1).isConnected();
            }
            return false;
        } catch (Error | Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: m */
    public boolean m16363m() {
        return false;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: n */
    public String m16364n() {
        WifiManager wifiManager = this.f17590i;
        if (wifiManager == null) {
            return "";
        }
        try {
            return (wifiManager.isWifiEnabled() || this.f17590i.isScanAlwaysAvailable()) ? "&wifio=1" : "";
        } catch (Exception | NoSuchMethodError unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: o */
    public String m16365o() {
        C3719g c3719g = this.f17586e;
        if (c3719g == null || C3746h.f17881f == 4) {
            return null;
        }
        return c3719g.m16395e();
    }

    /* JADX INFO: renamed from: p */
    public WifiInfo m16366p() {
        C3719g c3719g;
        if (C3746h.f17881f == 4 || (c3719g = this.f17586e) == null) {
            return null;
        }
        return c3719g.m16396f();
    }

    /* JADX INFO: renamed from: q */
    public String m16367q() {
        C3723k c3723kM16368r;
        if (C3650c.m15807b().f17007dl == 0 || (c3723kM16368r = m16368r()) == null || c3723kM16368r.m16399a() < 1) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (ScanResult scanResult : c3723kM16368r.f17645a) {
            if (scanResult != null && scanResult.level != 0 && scanResult.BSSID != null) {
                arrayList.add(scanResult);
            }
        }
        Collections.sort(arrayList, new c());
        int iMin = Math.min(C3650c.m15807b().f17009dn, arrayList.size());
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < iMin; i10++) {
            String strReplace = ((ScanResult) arrayList.get(i10)).BSSID.replace(SystemInfoUtil.COLON, "");
            String strM16327b = m16327b(((ScanResult) arrayList.get(i10)).SSID);
            int i11 = ((ScanResult) arrayList.get(i10)).level;
            if (i11 < 0) {
                i11 = -i11;
            }
            sb2.append(strReplace + SystemInfoUtil.COMMA + strM16327b + SystemInfoUtil.COMMA + i11);
            sb2.append(";");
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: r */
    public C3723k m16368r() {
        C3719g c3719g = this.f17586e;
        return (c3719g == null || C3746h.f17881f == 4) ? new C3723k(null, 0L) : c3719g.m16397g();
    }

    /* JADX INFO: renamed from: b */
    public String m16348b(C3674a c3674a) {
        if (this.f17586e == null) {
            return null;
        }
        return this.f17586e.m16390c(c3674a) + "&cl_list=" + m16330s();
    }

    /* JADX INFO: renamed from: b */
    private String m16327b(String str) {
        if (str != null && str.length() > C3650c.m15807b().f17008dm) {
            str = str.substring(0, C3650c.m15807b().f17008dm);
        }
        if (str != null) {
            return (str.contains("&") || str.contains(";")) ? str.replace("&", JNISearchConst.LAYER_ID_DIVIDER).replace(";", JNISearchConst.LAYER_ID_DIVIDER) : str;
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m16349b() {
        if (this.f17586e == null) {
            this.f17586e = new C3719g();
        }
        try {
            b bVar = new b();
            this.f17587f = bVar;
            C3719g c3719g = this.f17586e;
            if (c3719g != null) {
                c3719g.m16381a(bVar);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    private String m16329c(String str) {
        if (str != null) {
            return (str.contains("&") || str.contains(";")) ? str.replace("&", JNISearchConst.LAYER_ID_DIVIDER).replace(";", JNISearchConst.LAYER_ID_DIVIDER) : str;
        }
        return str;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: b */
    public boolean m16350b(long j10) {
        C3723k c3723kM16368r;
        try {
            return (this.f17590i.isWifiEnabled() || this.f17590i.isScanAlwaysAvailable()) && !m16362l() && (c3723kM16368r = m16368r()) != null && m16326a(c3723kM16368r, j10);
        } catch (Exception | NoSuchMethodError unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public HashSet<String> m16352c(C3674a c3674a) {
        C3719g c3719g = this.f17586e;
        if (c3719g != null) {
            return c3719g.m16385b(c3674a);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public void m16353c() {
        C3719g c3719g = this.f17586e;
        if (c3719g != null) {
            c3719g.m16386b();
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.c.f$b */
    public class b extends C3717e {

        /* JADX INFO: renamed from: b */
        private long f17603b = 0;

        /* JADX INFO: renamed from: c */
        private boolean f17604c = false;

        public b() {
        }

        @Override // com.baidu.location.p071c.C3717e
        /* JADX INFO: renamed from: a */
        public boolean mo16314a(Intent intent) {
            String action = intent.getAction();
            if (action.equals("android.net.wifi.SCAN_RESULTS")) {
                final boolean booleanExtra = intent.getBooleanExtra("resultsUpdated", true);
                C3718f.this.f17595n = System.currentTimeMillis() / 1000;
                if (C3718f.this.f17591j == null) {
                    return true;
                }
                C3718f.this.f17591j.post(new Runnable() { // from class: com.baidu.location.c.f.b.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!C3718f.this.f17593l) {
                            C3718f.this.f17593l = booleanExtra;
                        }
                        C3663p.m15989c().m16014i();
                        if (System.currentTimeMillis() - C3669v.m16075b() <= 5000) {
                            C3647aa.m15758a().m15762c();
                        }
                    }
                });
            } else if (action.equals("android.net.wifi.STATE_CHANGE")) {
                if (!((NetworkInfo) intent.getParcelableExtra("networkInfo")).getState().equals(NetworkInfo.State.CONNECTED) || System.currentTimeMillis() - this.f17603b < 5000) {
                    return false;
                }
                this.f17603b = System.currentTimeMillis();
                if (!this.f17604c) {
                    this.f17604c = true;
                    return false;
                }
                if (C3718f.this.f17591j == null) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.baidu.location.p071c.C3717e
        /* JADX INFO: renamed from: a */
        public void mo16313a(String str) {
        }

        @Override // com.baidu.location.p071c.C3717e
        /* JADX INFO: renamed from: a */
        public boolean mo16315a(List<CellInfo> list) {
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m16333a(C3723k c3723k) {
        int i10;
        for (int i11 = 0; i11 < c3723k.m16399a(); i11++) {
            if (c3723k.f17645a.get(i11) != null && (i10 = -c3723k.f17645a.get(i11).level) > 0) {
                return i10;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public int m16334a(String str) {
        if (str == null || !str.contains("mNrTac")) {
            return -1;
        }
        Matcher matcher = Pattern.compile("mNrTac=(.+?)\\}").matcher(str.replace(" ", ""));
        while (true) {
            int i10 = -1;
            while (matcher.find()) {
                if (matcher.groupCount() >= 1) {
                    try {
                        i10 = Integer.parseInt(matcher.group(1));
                    } catch (Throwable unused) {
                    }
                }
            }
            return i10;
        }
    }

    /* JADX INFO: renamed from: a */
    public C3674a m16335a(C3674a c3674a, TelephonyManager telephonyManager) {
        C3719g c3719g = this.f17586e;
        if (c3719g != null) {
            return c3719g.m16374a(c3674a, telephonyManager);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static C3718f m16318a() {
        return a.f17601a;
    }

    /* JADX INFO: renamed from: a */
    public int m16332a(CellIdentityNr cellIdentityNr) {
        try {
            return C3746h.m16464a(cellIdentityNr, "getHwTac");
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public C3723k m16336a(int i10) {
        C3719g c3719g = this.f17586e;
        if (c3719g != null) {
            return c3719g.m16394e(i10);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public String m16337a(int i10, C3723k c3723k) {
        if (i10 == 0) {
            return null;
        }
        int i11 = 1;
        if (c3723k.m16399a() < 1) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(256);
        int size = c3723k.f17645a.size();
        int i12 = C3746h.f17807N;
        if (size > i12) {
            size = i12;
        }
        int i13 = 0;
        for (int i14 = 0; i14 < size; i14++) {
            if (c3723k.f17645a.get(i14) != null) {
                if ((i11 & i10) != 0 && c3723k.f17645a.get(i14).BSSID != null) {
                    stringBuffer.append(i13 == 0 ? "&ssid=" : "|");
                    stringBuffer.append(c3723k.f17645a.get(i14).BSSID.replace(SystemInfoUtil.COLON, ""));
                    stringBuffer.append(";");
                    stringBuffer.append(m16329c(c3723k.f17645a.get(i14).SSID));
                    i13++;
                }
                i11 <<= 1;
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public String m16338a(int i10, boolean z10, C3723k c3723k, int i11) {
        C3719g c3719g = this.f17586e;
        if (c3719g != null) {
            return c3719g.m16375a(i10, z10, c3723k, i11);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public String m16339a(WifiInfo wifiInfo, String str) {
        C3719g c3719g = this.f17586e;
        if (c3719g != null) {
            return c3719g.m16376a(wifiInfo, str);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public String m16340a(C3674a c3674a) {
        C3719g c3719g = this.f17586e;
        if (c3719g != null) {
            return c3719g.m16377a(c3674a);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public String m16341a(C3723k c3723k, int i10, String str, boolean z10, int i11) {
        C3719g c3719g = this.f17586e;
        if (c3719g != null) {
            return c3719g.m16378a(c3723k, i10, str, z10, i11);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private String m16320a(List<CellInfo> list, TelephonyManager telephonyManager, int i10, int[] iArr, boolean z10, int i11) {
        ArrayList arrayList = new ArrayList();
        if (i10 != 1 && C3650c.m15807b().f16944cb != 1) {
            return null;
        }
        boolean z11 = C3650c.m15807b().f16944cb != 1 && z10;
        Iterator<CellInfo> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m16319a(it.next(), telephonyManager));
        }
        return m16321a(m16322a(arrayList, i11), iArr, z11);
    }

    /* JADX INFO: renamed from: a */
    private String m16321a(List<C3720h> list, int[] iArr, boolean z10) {
        if (list == null || list.size() == 0) {
            return null;
        }
        CellValueList cellValueList = new CellValueList();
        for (C3720h c3720h : list) {
            CellValue cellValue = new CellValue();
            CellCommonValue cellCommonValue = new CellCommonValue();
            cellCommonValue.setCellType(c3720h.f17617a);
            String str = c3720h.f17618b;
            if (str != null) {
                cellCommonValue.setMcc(ByteStringMicro.copyFromUtf8(str));
            }
            String str2 = c3720h.f17619c;
            if (str2 != null) {
                cellCommonValue.setMnc(ByteStringMicro.copyFromUtf8(str2));
            }
            cellCommonValue.setRegistered(c3720h.f17620d);
            cellCommonValue.setTimestamp(c3720h.f17621e);
            int i10 = c3720h.f17622f;
            if (i10 != Integer.MAX_VALUE) {
                cellCommonValue.setCellconnectionstatus(i10);
            }
            if (!z10) {
                cellValue.setCellCommonValue(cellCommonValue);
            }
            if (c3720h instanceof C3721i) {
                LteCellValue lteCellValue = new LteCellValue();
                C3721i c3721i = (C3721i) c3720h;
                int i11 = c3721i.f17624h;
                if (i11 != Integer.MAX_VALUE && (!z10 || iArr[0] == 1)) {
                    lteCellValue.setCi(i11);
                }
                int i12 = c3721i.f17625i;
                if (i12 != Integer.MAX_VALUE && (!z10 || iArr[1] == 1)) {
                    lteCellValue.setPci(i12);
                }
                int i13 = c3721i.f17626j;
                if (i13 != Integer.MAX_VALUE && (!z10 || iArr[2] == 1)) {
                    lteCellValue.setTac(i13);
                }
                int i14 = c3721i.f17627k;
                if (i14 != Integer.MAX_VALUE && (!z10 || iArr[3] == 1)) {
                    lteCellValue.setEarfcn(i14);
                }
                int i15 = c3721i.f17628l;
                if (i15 != Integer.MAX_VALUE && (!z10 || iArr[4] == 1)) {
                    lteCellValue.setBandwidth(i15);
                }
                int i16 = c3721i.f17629m;
                if (i16 != Integer.MAX_VALUE && (!z10 || iArr[5] == 1)) {
                    lteCellValue.setRssi(i16);
                }
                int i17 = c3721i.f17630n;
                if (i17 != Integer.MAX_VALUE && (!z10 || iArr[6] == 1)) {
                    lteCellValue.setRsrp(i17);
                }
                int i18 = c3721i.f17631o;
                if (i18 != Integer.MAX_VALUE && (!z10 || iArr[7] == 1)) {
                    lteCellValue.setRsrq(i18);
                }
                int i19 = c3721i.f17632p;
                if (i19 != Integer.MAX_VALUE && (!z10 || iArr[8] == 1)) {
                    lteCellValue.setRssnr(i19);
                }
                int i20 = c3721i.f17633q;
                if (i20 != Integer.MAX_VALUE && (!z10 || iArr[9] == 1)) {
                    lteCellValue.setCqi(i20);
                }
                int i21 = c3721i.f17634r;
                if (i21 != Integer.MAX_VALUE && (!z10 || iArr[10] == 1)) {
                    lteCellValue.setTimingadvance(i21);
                }
                cellValue.setLteCellValue(lteCellValue);
            } else if (c3720h instanceof C3722j) {
                NrCellValue nrCellValue = new NrCellValue();
                C3722j c3722j = (C3722j) c3720h;
                long j10 = c3722j.f17635h;
                if (j10 != Long.MAX_VALUE && (!z10 || iArr[0] == 1)) {
                    nrCellValue.setCi(j10);
                }
                int i22 = c3722j.f17636i;
                if (i22 != Integer.MAX_VALUE && (!z10 || iArr[1] == 1)) {
                    nrCellValue.setPci(i22);
                }
                int i23 = c3722j.f17637j;
                if (i23 != Integer.MAX_VALUE && (!z10 || iArr[2] == 1)) {
                    nrCellValue.setTac(i23);
                }
                int i24 = c3722j.f17638k;
                if (i24 != Integer.MAX_VALUE && (!z10 || iArr[11] == 1)) {
                    nrCellValue.setNrarfcn(i24);
                }
                int i25 = c3722j.f17639l;
                if (i25 != Integer.MAX_VALUE && (!z10 || iArr[12] == 1)) {
                    nrCellValue.setSsrsrp(i25);
                }
                int i26 = c3722j.f17640m;
                if (i26 != Integer.MAX_VALUE && (!z10 || iArr[13] == 1)) {
                    nrCellValue.setSsrsrq(i26);
                }
                int i27 = c3722j.f17641n;
                if (i27 != Integer.MAX_VALUE && (!z10 || iArr[14] == 1)) {
                    nrCellValue.setSssinr(i27);
                }
                int i28 = c3722j.f17642o;
                if (i28 != Integer.MAX_VALUE && (!z10 || iArr[15] == 1)) {
                    nrCellValue.setCsirsrp(i28);
                }
                int i29 = c3722j.f17643p;
                if (i29 != Integer.MAX_VALUE && (!z10 || iArr[16] == 1)) {
                    nrCellValue.setCsirsrq(i29);
                }
                int i30 = c3722j.f17644q;
                if (i30 != Integer.MAX_VALUE && (!z10 || iArr[17] == 1)) {
                    nrCellValue.setCsisinr(i30);
                }
                cellValue.setNrCellValue(nrCellValue);
            }
            cellValueList.addCellValue(cellValue);
        }
        return Base64.encodeToString(cellValueList.toByteArray(), 0);
    }

    /* JADX INFO: renamed from: a */
    private static List<C3720h> m16322a(List<C3720h> list, int i10) {
        if (list.size() == 0) {
            return null;
        }
        if (list.size() == 1) {
            return list;
        }
        Collections.sort(list.subList(1, list.size()), new d());
        list.size();
        return list.subList(0, Math.min(list.size(), i10));
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m16342a(Context context) {
        try {
            if (this.f17586e == null) {
                return;
            }
            try {
                this.f17588g = (TelephonyManager) context.getSystemService("phone");
                this.f17590i = (WifiManager) context.getSystemService(NetworkUtil.NETWORK_TYPE_WIFI);
                this.f17589h = (ConnectivityManager) context.getSystemService("connectivity");
                if (Looper.myLooper() != null) {
                    this.f17591j = new Handler();
                }
                this.f17586e.m16382a(C3719g.a.GET_ALL_DATA);
                m16343a(true);
                this.f17586e.m16388b(true);
                this.f17586e.m16391c(30);
                this.f17586e.m16383a(false);
                this.f17586e.m16380a(context, new ArrayList());
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16323a(TelephonyManager telephonyManager, int i10, int[] iArr, boolean z10, int i11) {
        if (telephonyManager != null) {
            try {
                try {
                    this.f17592k = m16320a(telephonyManager.getAllCellInfo(), telephonyManager, i10, iArr, z10, i11);
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m16343a(boolean z10) {
        int i10;
        C3719g c3719g;
        C3719g c3719g2 = this.f17586e;
        if (c3719g2 == null || this.f17599r == z10) {
            return;
        }
        if (z10) {
            c3719g2.m16379a(100);
            c3719g = this.f17586e;
            i10 = 2000;
        } else {
            i10 = 0;
            c3719g2.m16379a(0);
            c3719g = this.f17586e;
        }
        c3719g.m16387b(i10);
        this.f17599r = z10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m16344a(long j10) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f17596o;
        if (jCurrentTimeMillis >= 0 && jCurrentTimeMillis <= 2000) {
            return false;
        }
        this.f17596o = System.currentTimeMillis();
        if (C3746h.f17881f != 4) {
            m16336a(0);
        }
        C3719g c3719g = this.f17586e;
        return c3719g != null && c3719g.m16389c() - j10 > 0;
    }

    /* JADX INFO: renamed from: a */
    private boolean m16324a(C3674a c3674a, int i10, int i11) {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m16345a(C3674a c3674a, C3674a c3674a2) {
        C3719g c3719g = this.f17586e;
        if (c3719g != null) {
            return c3719g.m16384a(c3674a, c3674a2);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m16326a(C3723k c3723k, long j10) {
        long jElapsedRealtimeNanos;
        List<ScanResult> list;
        long j11;
        long j12;
        long j13 = 1000;
        try {
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        } catch (Error | Exception unused) {
            jElapsedRealtimeNanos = 0;
        }
        boolean z10 = jElapsedRealtimeNanos > 0;
        if (!z10 || (list = c3723k.f17645a) == null || list.size() == 0) {
            return false;
        }
        int size = c3723k.f17645a.size();
        if (size > 16) {
            size = 16;
        }
        long j14 = 0;
        long j15 = 0;
        int i10 = 0;
        while (true) {
            j11 = j13;
            if (i10 >= size) {
                break;
            }
            if (c3723k.f17645a.get(i10) != null && c3723k.f17645a.get(i10).level != 0 && z10) {
                try {
                    j12 = (jElapsedRealtimeNanos - c3723k.f17645a.get(i10).timestamp) / 1000000;
                } catch (Error | Exception unused2) {
                    j12 = 0;
                }
                j14 += j12;
                if (j12 > j15) {
                    j15 = j12;
                }
            }
            i10++;
            j13 = j11;
        }
        return j15 * j11 > j10 || (j14 / ((long) size)) * j11 > j10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m16346a(C3723k c3723k, C3723k c3723k2, float f10) {
        boolean zM16401a = c3723k2.m16401a(c3723k, f10);
        long jCurrentTimeMillis = System.currentTimeMillis() - C3649b.f16752c;
        if (jCurrentTimeMillis <= 0 || jCurrentTimeMillis >= 30000 || !zM16401a || m16351c(c3723k2) - m16351c(c3723k) <= 30) {
            return zM16401a;
        }
        return false;
    }
}
