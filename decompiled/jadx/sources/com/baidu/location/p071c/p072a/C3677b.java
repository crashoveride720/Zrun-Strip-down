package com.baidu.location.p071c.p072a;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.DhcpInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.baidu.location.p071c.C3717e;
import com.baidu.location.p071c.C3719g;
import com.baidu.location.p071c.C3723k;
import com.baidu.location.p071c.p073b.InterfaceC3713a;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.efs.sdk.base.core.util.NetworkUtil;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.baidu.location.c.a.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3677b implements InterfaceC3713a {

    /* JADX INFO: renamed from: h */
    private Context f17456h;

    /* JADX INFO: renamed from: b */
    private boolean f17452b = false;

    /* JADX INFO: renamed from: e */
    private WifiManager f17453e = null;

    /* JADX INFO: renamed from: f */
    private b f17454f = null;

    /* JADX INFO: renamed from: g */
    private C3723k f17455g = null;

    /* JADX INFO: renamed from: i */
    private AtomicInteger f17457i = new AtomicInteger(0);

    /* JADX INFO: renamed from: a */
    public long f17451a = 0;

    /* JADX INFO: renamed from: j */
    private long f17458j = 0;

    /* JADX INFO: renamed from: k */
    private long f17459k = 0;

    /* JADX INFO: renamed from: l */
    private long f17460l = 0;

    /* JADX INFO: renamed from: m */
    private String f17461m = null;

    /* JADX INFO: renamed from: n */
    private final Object f17462n = new Object();

    /* JADX INFO: renamed from: o */
    private final Object f17463o = new Object();

    /* JADX INFO: renamed from: p */
    private Handler f17464p = null;

    /* JADX INFO: renamed from: q */
    private String f17465q = null;

    /* JADX INFO: renamed from: com.baidu.location.c.a.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static C3677b f17466a = new C3677b();
    }

    /* JADX INFO: renamed from: com.baidu.location.c.a.b$b */
    public class b extends BroadcastReceiver {
        private b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (context == null) {
                return;
            }
            if ((!InterfaceC3713a.f17470d || C3719g.m16373h().mo16314a(intent)) && intent.getAction().equals("android.net.wifi.SCAN_RESULTS")) {
                C3677b.this.f17451a = System.currentTimeMillis() / 1000;
                C3677b.this.f17464p.post(new Runnable() { // from class: com.baidu.location.c.a.b.b.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C3677b.this.m16172i();
                        synchronized (C3677b.this.f17462n) {
                            try {
                                C3677b.this.f17462n.notifyAll();
                                if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                                    C3719g.m16373h().mo16313a("WifiScan finished, in callback.");
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private String m16167b(long j10) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(String.valueOf((int) (j10 & 255)));
        stringBuffer.append('.');
        stringBuffer.append(String.valueOf((int) ((j10 >> 8) & 255)));
        stringBuffer.append('.');
        stringBuffer.append(String.valueOf((int) ((j10 >> 16) & 255)));
        stringBuffer.append('.');
        stringBuffer.append(String.valueOf((int) ((j10 >> 24) & 255)));
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: g */
    private void m16170g() {
        try {
            if (this.f17453e.isWifiEnabled() || this.f17453e.isScanAlwaysAvailable()) {
                this.f17453e.startScan();
                if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                    C3719g.m16373h().mo16313a("wifimanager start scan ...");
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f17458j = System.currentTimeMillis();
        synchronized (this.f17462n) {
            try {
                int i10 = this.f17457i.get();
                if (i10 != 0) {
                    this.f17462n.wait(i10);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private String m16171h() {
        DhcpInfo dhcpInfo;
        WifiManager wifiManager = this.f17453e;
        if (wifiManager == null || (dhcpInfo = wifiManager.getDhcpInfo()) == null) {
            return null;
        }
        return m16167b(dhcpInfo.gateway);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m16172i() {
        WifiManager wifiManager = this.f17453e;
        if (wifiManager == null) {
            return;
        }
        try {
            List<ScanResult> scanResults = wifiManager.getScanResults();
            if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (scanResults != null && scanResults.size() > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    long j10 = 0;
                    for (int i10 = 0; i10 < scanResults.size(); i10++) {
                        if (i10 == 0) {
                            try {
                                j10 = (jCurrentTimeMillis - scanResults.get(0).timestamp) / 1000000;
                            } catch (Exception e10) {
                                e10.printStackTrace();
                                j10 = 0;
                            }
                            sb2.append(scanResults.get(0).BSSID + ";" + Math.abs(scanResults.get(0).level) + ";" + scanResults.get(0).SSID.trim() + ";" + scanResults.get(0).frequency + ";" + j10 + "|");
                        }
                        sb2.append(scanResults.get(i10).BSSID + ";" + Math.abs(scanResults.get(i10).level) + ";" + scanResults.get(i10).SSID.trim() + ";" + scanResults.get(i10).frequency + ";" + (((jCurrentTimeMillis - scanResults.get(i10).timestamp) / 1000000) - j10) + "|");
                    }
                    sb2.append("\t");
                    sb2.append(simpleDateFormat.format(new Date(jCurrentTimeMillis)));
                    sb2.append("\t");
                    sb2.append(jCurrentTimeMillis);
                    sb2.append("\tnull\n");
                    C3719g.m16373h().mo16313a(sb2.toString());
                }
            }
            if (scanResults != null) {
                C3723k c3723k = new C3723k(scanResults, System.currentTimeMillis());
                synchronized (this.f17463o) {
                    try {
                        C3723k c3723k2 = this.f17455g;
                        if (c3723k2 == null || !m16179a(c3723k, c3723k2)) {
                            this.f17455g = c3723k;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } catch (Exception e11) {
            if (InterfaceC3713a.f17469c) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:142:0x02ba A[Catch: Exception -> 0x0084, Error -> 0x0087, TryCatch #5 {Error -> 0x0087, blocks: (B:11:0x0042, B:14:0x0055, B:16:0x0059, B:18:0x005d, B:39:0x00ae, B:49:0x00da, B:51:0x00e2, B:55:0x00f9, B:57:0x0105, B:110:0x0200, B:117:0x021a, B:119:0x0220, B:121:0x022c, B:123:0x023c, B:153:0x031a, B:140:0x02b6, B:142:0x02ba, B:131:0x0270, B:133:0x0276, B:135:0x0282, B:137:0x0292, B:145:0x02c1, B:147:0x02c9, B:149:0x02cd, B:150:0x02ef, B:65:0x011a, B:154:0x0327, B:156:0x0333, B:158:0x0337, B:161:0x0356, B:163:0x035e, B:165:0x036a, B:169:0x037b, B:171:0x0385, B:173:0x0391, B:176:0x03a5, B:180:0x03bb, B:170:0x0382, B:182:0x03c0, B:184:0x03d8, B:188:0x03eb, B:191:0x0405, B:193:0x040b, B:195:0x041a, B:196:0x0432, B:198:0x0438, B:200:0x0440, B:204:0x045c, B:201:0x0449, B:203:0x0456, B:205:0x0460, B:207:0x0464, B:209:0x0468, B:210:0x0484, B:211:0x048b, B:213:0x04ab, B:215:0x04ba, B:216:0x04c4), top: B:231:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x02be A[PHI: r7 r8
      0x02be: PHI (r7v21 char) = (r7v19 char), (r7v19 char), (r7v19 char), (r7v19 char), (r7v26 char) binds: [B:129:0x026c, B:132:0x0274, B:134:0x0280, B:136:0x0290, B:127:0x0264] A[DONT_GENERATE, DONT_INLINE]
      0x02be: PHI (r8v12 java.util.Random) = 
      (r8v10 java.util.Random)
      (r8v10 java.util.Random)
      (r8v10 java.util.Random)
      (r8v10 java.util.Random)
      (r8v14 java.util.Random)
     binds: [B:129:0x026c, B:132:0x0274, B:134:0x0280, B:136:0x0290, B:127:0x0264] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:225:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:249:0x031a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00bc A[PHI: r14
      0x00bc: PHI (r14v2 int) = (r14v1 int), (r14v12 int) binds: [B:40:0x00b4, B:42:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    public String m16174a(int i10, boolean z10, C3723k c3723k, int i11) {
        String str;
        String str2;
        String strReplace;
        int rssi;
        long jElapsedRealtimeNanos;
        int size;
        boolean z11;
        boolean z12;
        StringBuffer stringBuffer;
        long j10;
        int i12;
        int i13;
        int i14;
        char c10;
        boolean z13;
        int i15;
        int i16;
        Random random;
        char c11;
        Random random2;
        char c12;
        long j11;
        boolean z14;
        C3677b c3677b = this;
        if (c3723k == null || c3723k.m16399a() < 1) {
            return null;
        }
        try {
            Random random3 = new Random();
            StringBuffer stringBuffer2 = new StringBuffer(512);
            StringBuilder sb2 = new StringBuilder();
            ArrayList<Long> arrayList = new ArrayList();
            WifiInfo wifiInfoM16184f = c3677b.m16184f();
            String strM16175a = c3677b.m16175a(wifiInfoM16184f, (String) null);
            str = null;
            if (wifiInfoM16184f == null || strM16175a == null) {
                str2 = null;
                strReplace = null;
                rssi = -1;
            } else {
                try {
                    try {
                        strReplace = strM16175a.replace(SystemInfoUtil.COLON, "");
                        rssi = wifiInfoM16184f.getRssi();
                        String strM16171h = m16161a().m16171h();
                        if (rssi < 0) {
                            rssi = -rssi;
                        }
                        if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                            C3719g.m16373h().mo16313a("wifi connected mac = " + strReplace);
                            C3719g.m16373h().mo16313a("wifi connected mac rssi= " + rssi);
                        }
                        str2 = strM16171h;
                    } catch (Error e10) {
                        e = e10;
                        if (InterfaceC3713a.f17469c) {
                            return str;
                        }
                        e.printStackTrace();
                        return str;
                    }
                } catch (Exception e11) {
                    e = e11;
                    if (InterfaceC3713a.f17469c) {
                        return str;
                    }
                    e.printStackTrace();
                    return str;
                }
            }
            try {
                jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
                while (true) {
                    i16 = i13;
                    if (i14 >= size) {
                        break;
                    }
                    int i17 = i12 + 1;
                    if (c3723k.f17645a.get(i14) == null || c3723k.f17645a.get(i14).level == 0) {
                        char c13 = c10;
                        random = random3;
                        c11 = c13;
                        size = size;
                    } else {
                        if (z12) {
                            try {
                                random2 = random3;
                                c12 = c10;
                                try {
                                    j11 = (jElapsedRealtimeNanos - c3723k.f17645a.get(i14).timestamp) / 1000000;
                                } catch (Exception e12) {
                                    e = e12;
                                    if (InterfaceC3713a.f17469c) {
                                        e.printStackTrace();
                                    }
                                    j11 = 0;
                                }
                            } catch (Exception e13) {
                                e = e13;
                                random2 = random3;
                                c12 = c10;
                            }
                            try {
                                boolean z15 = InterfaceC3713a.f17469c;
                                if (z15 && InterfaceC3713a.f17470d) {
                                    C3719g.m16373h().mo16313a("wifi noUpdateTime = " + j11);
                                }
                                arrayList.add(Long.valueOf(j11));
                                if (j11 > j10) {
                                    if (z15) {
                                        C3719g.m16373h().mo16313a("wifi maxScanTime = " + j11);
                                    }
                                    j10 = j11;
                                }
                            } catch (Error e14) {
                                e = e14;
                                if (InterfaceC3713a.f17469c) {
                                    return str;
                                }
                                e.printStackTrace();
                                return str;
                            } catch (Exception e15) {
                                e = e15;
                                if (InterfaceC3713a.f17469c) {
                                    return str;
                                }
                                e.printStackTrace();
                                return str;
                            }
                        } else {
                            random2 = random3;
                            c12 = c10;
                            size = size;
                        }
                        try {
                            if (c3723k.f17645a.get(i14).is80211mcResponder()) {
                                StringBuffer stringBuffer3 = stringBuffer == null ? new StringBuffer() : stringBuffer;
                                try {
                                    stringBuffer3.append(i14);
                                    stringBuffer3.append("|");
                                    stringBuffer = stringBuffer3;
                                } catch (Throwable th2) {
                                    th = th2;
                                    stringBuffer = stringBuffer3;
                                    th.printStackTrace();
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        if (z13) {
                            stringBuffer2.append("&wf=");
                            z13 = false;
                        } else {
                            stringBuffer2.append("|");
                            sb2.append("|");
                        }
                        String str3 = c3723k.f17645a.get(i14).BSSID;
                        if (str3 != null) {
                            String strReplace2 = str3.replace(SystemInfoUtil.COLON, "");
                            stringBuffer2.append(strReplace2);
                            sb2.append(strReplace2);
                            int i18 = c3723k.f17645a.get(i14).level;
                            if (i18 < 0) {
                                i18 = -i18;
                            }
                            String str4 = String.format(Locale.CHINA, ";%d;", Integer.valueOf(i18));
                            stringBuffer2.append(str4);
                            sb2.append(str4);
                            i15++;
                            if (strReplace == null || !strReplace.equals(strReplace2)) {
                                c3677b = this;
                                i13 = i16;
                                z14 = false;
                            } else {
                                c3677b = this;
                                c3723k.f17649e = c3677b.m16165a(c3723k.f17645a.get(i14).capabilities);
                                i13 = i15;
                                z14 = true;
                            }
                            if (z14) {
                                random = random2;
                                c11 = c12;
                                if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                                    C3719g.m16373h().mo16313a("wifi str add connected ssid = " + c3723k.f17645a.get(i14).SSID);
                                }
                                stringBuffer2.append(c3677b.m16168b(c3723k.f17645a.get(i14).SSID));
                                sb2.append(c3677b.m16168b(c3723k.f17645a.get(i14).SSID));
                            } else {
                                char c14 = 2;
                                if (c12 == 0) {
                                    random = random2;
                                    try {
                                        if (random.nextInt(10) != 2 || c3723k.f17645a.get(i14).SSID == null || c3723k.f17645a.get(i14).SSID.length() >= 30) {
                                            c11 = c12;
                                            c14 = c11;
                                        } else {
                                            stringBuffer2.append(c3677b.m16168b(c3723k.f17645a.get(i14).SSID));
                                            sb2.append(c3677b.m16168b(c3723k.f17645a.get(i14).SSID));
                                            c14 = 1;
                                        }
                                        c11 = c14;
                                    } catch (Exception e16) {
                                        e = e16;
                                        c11 = c12;
                                        if (InterfaceC3713a.f17469c) {
                                            e.printStackTrace();
                                        }
                                    }
                                } else {
                                    random = random2;
                                    c11 = c12;
                                    if (c11 == 1) {
                                        try {
                                            if (random.nextInt(20) != 1 || c3723k.f17645a.get(i14).SSID == null || c3723k.f17645a.get(i14).SSID.length() >= 30) {
                                                c14 = c11;
                                            } else {
                                                stringBuffer2.append(c3677b.m16168b(c3723k.f17645a.get(i14).SSID));
                                                sb2.append(c3677b.m16168b(c3723k.f17645a.get(i14).SSID));
                                            }
                                        } catch (Exception e17) {
                                            e = e17;
                                            if (InterfaceC3713a.f17469c) {
                                                e.printStackTrace();
                                            }
                                        }
                                    } else {
                                        c14 = c11;
                                    }
                                    c11 = c14;
                                }
                            }
                        } else {
                            c3677b = this;
                            random = random2;
                            c11 = c12;
                        }
                        i14++;
                        Random random4 = random;
                        c10 = c11;
                        random3 = random4;
                        i12 = i17;
                        size = size;
                    }
                    i13 = i16;
                    i14++;
                    Random random5 = random;
                    c10 = c11;
                    random3 = random5;
                    i12 = i17;
                    size = size;
                }
            } catch (Error unused) {
                jElapsedRealtimeNanos = 0;
            }
            boolean z16 = jElapsedRealtimeNanos > 0;
            if (z16) {
                z16 = z16 && z10;
            }
            size = c3723k.f17645a.size();
            if (size > i10) {
                size = i10;
                if (i10 < i11) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            } else {
                z11 = false;
            }
            String str5 = str2;
            z12 = z16;
            int i19 = rssi;
            stringBuffer = null;
            j10 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            c10 = 0;
            z13 = true;
            i15 = 0;
            int i20 = size;
            c3677b.f17465q = sb2.toString();
            if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                C3719g.m16373h().mo16313a("last wifi str = " + c3677b.f17465q);
            }
            if (z11) {
                boolean z17 = true;
                for (int i21 = i20; i21 < c3723k.f17645a.size(); i21++) {
                    i12++;
                    if (c3723k.f17645a.get(i21) != null && c3723k.f17645a.get(i21).level != 0) {
                        if (z17) {
                            stringBuffer2.append("&wf2=");
                            z17 = false;
                        } else {
                            stringBuffer2.append("|");
                        }
                        String str6 = c3723k.f17645a.get(i21).BSSID;
                        if (str6 != null) {
                            stringBuffer2.append(str6.replace(SystemInfoUtil.COLON, ""));
                            int i22 = c3723k.f17645a.get(i21).level;
                            if (i22 < 0) {
                                i22 = -i22;
                            }
                            stringBuffer2.append(String.format(Locale.CHINA, ";%d;", Integer.valueOf(i22)));
                        }
                        if (i12 >= i11) {
                            break;
                        }
                    }
                }
            }
            if (z13) {
                return null;
            }
            stringBuffer2.append("&wf_n=" + i16);
            if (stringBuffer != null) {
                stringBuffer2.append("&wf_mc=");
                stringBuffer2.append(stringBuffer.toString());
            }
            if (strReplace != null && i19 != -1) {
                stringBuffer2.append("&wf_rs=" + i19);
            }
            if (j10 > 10 && arrayList.size() > 0 && ((Long) arrayList.get(0)).longValue() > 0) {
                StringBuffer stringBuffer4 = new StringBuffer(128);
                stringBuffer4.append("&wf_ut=");
                Long l10 = (Long) arrayList.get(0);
                boolean z18 = true;
                for (Long l11 : arrayList) {
                    if (z18) {
                        stringBuffer4.append(l11.longValue());
                        z18 = false;
                    } else {
                        long jLongValue = l11.longValue() - l10.longValue();
                        if (jLongValue != 0) {
                            stringBuffer4.append("");
                            stringBuffer4.append(jLongValue);
                        }
                    }
                    stringBuffer4.append("|");
                }
                if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                    C3719g.m16373h().mo16313a("wifi scantime list str = " + stringBuffer4.toString());
                }
                stringBuffer2.append(stringBuffer4.toString());
            }
            stringBuffer2.append("&wf_st=");
            stringBuffer2.append(c3723k.f17646b);
            stringBuffer2.append("&wf_et=");
            stringBuffer2.append(c3723k.f17647c);
            stringBuffer2.append("&wf_vt=");
            stringBuffer2.append(c3677b.f17451a);
            if (i16 > 0) {
                c3723k.f17648d = true;
                stringBuffer2.append("&wf_en=");
                stringBuffer2.append(c3723k.f17649e ? 1 : 0);
            }
            if (str5 != null) {
                stringBuffer2.append("&wf_gw=");
                stringBuffer2.append(str5);
            }
            return stringBuffer2.toString();
        } catch (Error | Exception e18) {
            e = e18;
            str = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public long m16181c() {
        return this.f17458j;
    }

    /* JADX INFO: renamed from: d */
    public C3723k m16182d() {
        C3723k c3723kM16162a;
        synchronized (this.f17463o) {
            c3723kM16162a = m16162a(this.f17455g);
        }
        if (c3723kM16162a == null || !c3723kM16162a.m16402b()) {
            try {
                WifiManager wifiManager = this.f17453e;
                return wifiManager != null ? new C3723k(wifiManager.getScanResults(), this.f17458j) : new C3723k(null, 0L);
            } catch (Exception e10) {
                if (InterfaceC3713a.f17469c) {
                    e10.printStackTrace();
                }
            }
        }
        return c3723kM16162a;
    }

    /* JADX INFO: renamed from: e */
    public String m16183e() {
        StringBuffer stringBuffer = new StringBuffer();
        WifiInfo wifiInfoM16184f = m16161a().m16184f();
        String strM16175a = m16175a(wifiInfoM16184f, (String) null);
        if (wifiInfoM16184f != null && strM16175a != null) {
            String strReplace = strM16175a.replace(SystemInfoUtil.COLON, "");
            int rssi = wifiInfoM16184f.getRssi();
            String strM16171h = m16161a().m16171h();
            if (rssi < 0) {
                rssi = -rssi;
            }
            if (strReplace != null && rssi < 100 && !"020000000000".equals(strReplace)) {
                stringBuffer.append("&wf=");
                stringBuffer.append(strReplace);
                stringBuffer.append(";");
                stringBuffer.append("" + rssi + ";");
                String ssid = wifiInfoM16184f.getSSID();
                if (ssid != null && (ssid.contains("&") || ssid.contains(";"))) {
                    ssid = ssid.replace("&", JNISearchConst.LAYER_ID_DIVIDER);
                }
                stringBuffer.append(ssid);
                stringBuffer.append("&wf_n=1");
                if (strM16171h != null) {
                    stringBuffer.append("&wf_gw=");
                    stringBuffer.append(strM16171h);
                }
                return stringBuffer.toString();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public WifiInfo m16184f() {
        try {
            WifiManager wifiManager = this.f17453e;
            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
            String strM16175a = m16175a(connectionInfo, (String) null);
            if (connectionInfo != null && strM16175a != null && connectionInfo.getRssi() > -100) {
                String strReplace = strM16175a.replace(SystemInfoUtil.COLON, "");
                if (!"000000000000".equals(strReplace) && !"".equals(strReplace) && !"020000000000".equals(strReplace)) {
                    return connectionInfo;
                }
            }
        } catch (Error | Exception unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private String m16168b(String str) {
        if (str != null) {
            return (str.contains("&") || str.contains(";")) ? str.replace("&", JNISearchConst.LAYER_ID_DIVIDER).replace(";", JNISearchConst.LAYER_ID_DIVIDER) : str;
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    public void m16180b() {
        if (this.f17452b) {
            try {
                this.f17456h.unregisterReceiver(this.f17454f);
                this.f17451a = 0L;
            } catch (Exception e10) {
                if (InterfaceC3713a.f17469c) {
                    e10.printStackTrace();
                }
            }
            this.f17454f = null;
            this.f17453e = null;
            this.f17452b = false;
            if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                C3719g.m16373h().mo16313a("wifimanager stop ...");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public C3723k m16173a(long j10) {
        C3717e c3717eM16373h;
        String str;
        if (this.f17453e != null && j10 < 2147483647L) {
            boolean z10 = InterfaceC3713a.f17469c;
            if (z10 && InterfaceC3713a.f17470d) {
                C3719g.m16373h().mo16313a("Wi-Fi diffTime = " + j10 + "mLastDiffTime = " + this.f17459k);
            }
            if (j10 == this.f17459k) {
                if (z10 && InterfaceC3713a.f17470d) {
                    C3719g.m16373h().mo16313a("System.currentTimeMillis() = " + System.currentTimeMillis() + "wifi diffTime = " + j10 + ", mScanTime = " + this.f17458j);
                }
                if (System.currentTimeMillis() - this.f17458j > j10) {
                    if (z10 && InterfaceC3713a.f17470d) {
                        c3717eM16373h = C3719g.m16373h();
                        str = "time is over";
                        c3717eM16373h.mo16313a(str);
                    }
                    m16170g();
                }
            } else {
                if (z10 && InterfaceC3713a.f17470d) {
                    c3717eM16373h = C3719g.m16373h();
                    str = "diffTime is changed";
                    c3717eM16373h.mo16313a(str);
                }
                m16170g();
            }
        }
        this.f17459k = j10;
        return this.f17455g;
    }

    /* JADX INFO: renamed from: a */
    private C3723k m16162a(C3723k c3723k) {
        if (c3723k != null) {
            return new C3723k(c3723k.f17645a, c3723k.f17646b);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static C3677b m16161a() {
        return a.f17466a;
    }

    /* JADX INFO: renamed from: a */
    public synchronized String m16175a(WifiInfo wifiInfo, String str) {
        if (wifiInfo == null && str == null) {
            return null;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f17460l > 1000) {
                if (wifiInfo != null) {
                    this.f17461m = wifiInfo.getBSSID();
                } else {
                    this.f17461m = str;
                }
                this.f17460l = jCurrentTimeMillis;
            }
            return this.f17461m;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m16176a(C3723k c3723k, int i10, String str, boolean z10, int i11) {
        long jElapsedRealtimeNanos;
        boolean z11;
        StringBuffer stringBuffer;
        int size;
        boolean z12;
        long j10;
        int i12;
        int i13;
        int i14;
        int i15;
        long j11;
        int i16;
        long j12;
        long j13;
        if (c3723k.m16399a() < 1) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        long j14 = 0;
        try {
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
            while (true) {
                j11 = j14;
                if (i13 >= size) {
                    i16 = i14;
                    break;
                }
                int i17 = i12;
                if (c3723k.f17645a.get(i13) == null || c3723k.f17645a.get(i13).level == 0) {
                    i13 = i13;
                    j12 = jElapsedRealtimeNanos;
                    z11 = z11;
                } else {
                    i17++;
                    if (z12) {
                        stringBuffer.append("&wf=");
                        z12 = false;
                    } else {
                        stringBuffer.append("|");
                    }
                    String strReplace = c3723k.f17645a.get(i13).BSSID.replace(SystemInfoUtil.COLON, "");
                    stringBuffer.append(strReplace);
                    if (str != 0 && strReplace.equals(str)) {
                        i15 = i17;
                    }
                    int i18 = c3723k.f17645a.get(i13).level;
                    if (i18 < 0) {
                        i18 = -i18;
                    }
                    stringBuffer.append(String.format(Locale.CHINA, ";%d;", Integer.valueOf(i18)));
                    i16 = i14 + 1;
                    if (z11) {
                        try {
                            j12 = jElapsedRealtimeNanos;
                            try {
                                j13 = (j12 - c3723k.f17645a.get(i13).timestamp) / 1000000;
                            } catch (Throwable th2) {
                                th = th2;
                                if (InterfaceC3713a.f17469c) {
                                    th.printStackTrace();
                                }
                                j13 = j11;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            j12 = jElapsedRealtimeNanos;
                        }
                        boolean z13 = InterfaceC3713a.f17469c;
                        if (z13 && InterfaceC3713a.f17470d) {
                            C3719g.m16373h().mo16313a("wifi noUpdateTime = " + j13);
                        }
                        arrayList.add(Long.valueOf(j13));
                        if (j13 > j10) {
                            if (z13 && InterfaceC3713a.f17470d) {
                                C3719g.m16373h().mo16313a("wifi maxScanTime = " + j13);
                            }
                            j10 = j13;
                        }
                    } else {
                        i13 = i13;
                        j12 = jElapsedRealtimeNanos;
                        z11 = z11;
                    }
                    if (i16 > i10) {
                        break;
                    }
                    i14 = i16;
                }
                i12 = i17;
                i13++;
                j14 = j11;
                jElapsedRealtimeNanos = j12;
                z11 = z11;
            }
        } catch (Error unused) {
            jElapsedRealtimeNanos = 0;
        }
        z11 = jElapsedRealtimeNanos > 0;
        stringBuffer = new StringBuffer(512);
        size = c3723k.f17645a.size();
        z12 = true;
        j10 = 0;
        i12 = 0;
        i13 = 0;
        i14 = 0;
        i15 = 0;
        int i19 = i15;
        if (z10) {
            return stringBuffer.toString();
        }
        if (i19 > 0) {
            stringBuffer.append("&wf_n=");
            stringBuffer.append(i19);
        }
        if (i16 > i10 && i11 > i10 + 1) {
            for (int i20 = i16; i20 < size; i20++) {
                if (i20 == i16) {
                    stringBuffer.append("&wf2=");
                } else {
                    stringBuffer.append("|");
                }
                stringBuffer.append(c3723k.f17645a.get(i20).BSSID.replace(SystemInfoUtil.COLON, ""));
                int i21 = c3723k.f17645a.get(i20).level;
                if (i21 < 0) {
                    i21 = -i21;
                }
                stringBuffer.append(String.format(Locale.CHINA, ";%d;", Integer.valueOf(i21)));
                if (i20 >= i11) {
                    break;
                }
            }
        }
        if (z12) {
            return null;
        }
        if (j10 > 10 && arrayList.size() > 0 && ((Long) arrayList.get(0)).longValue() > j11) {
            StringBuffer stringBuffer2 = new StringBuffer(128);
            stringBuffer2.append("&wf_ut=");
            Long l10 = (Long) arrayList.get(0);
            Iterator it = arrayList.iterator();
            boolean z14 = true;
            while (it.hasNext()) {
                long jLongValue = ((Long) it.next()).longValue();
                if (z14) {
                    stringBuffer2.append(jLongValue);
                    z14 = false;
                } else {
                    long jLongValue2 = jLongValue - l10.longValue();
                    if (jLongValue2 != j11) {
                        stringBuffer2.append("" + jLongValue2);
                    }
                }
                stringBuffer2.append("|");
            }
            if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                C3719g.m16373h().mo16313a("wifi scantime list str = " + stringBuffer2.toString());
            }
            stringBuffer.append(stringBuffer2.toString());
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m16177a(int i10) {
        this.f17457i.set(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m16178a(Context context, List<String> list) {
        if (this.f17452b) {
            return;
        }
        this.f17456h = context;
        this.f17453e = (WifiManager) context.getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI);
        this.f17454f = new b();
        if (this.f17464p == null) {
            this.f17464p = new Handler(Looper.getMainLooper());
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        if (!list.contains("android.net.wifi.SCAN_RESULTS")) {
            list.add("android.net.wifi.SCAN_RESULTS");
        }
        try {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                this.f17456h.registerReceiver(this.f17454f, new IntentFilter(it.next()));
            }
        } catch (Exception e10) {
            if (InterfaceC3713a.f17469c) {
                e10.printStackTrace();
            }
        }
        this.f17452b = true;
        if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
            C3719g.m16373h().mo16313a("wifimanager start ...");
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m16179a(C3723k c3723k, C3723k c3723k2) {
        List<ScanResult> list = c3723k.f17645a;
        if (list == null || c3723k2 == null || c3723k2.f17645a == null) {
            return false;
        }
        int iMin = Math.min(list.size(), c3723k2.f17645a.size());
        for (int i10 = 0; i10 < iMin; i10++) {
            try {
                if (c3723k.f17645a.get(i10) != null) {
                    String str = c3723k.f17645a.get(i10).BSSID;
                    String str2 = c3723k2.f17645a.get(i10).BSSID;
                    if (!TextUtils.isEmpty(str) && !str.equals(str2)) {
                        return false;
                    }
                }
            } catch (Exception e10) {
                if (InterfaceC3713a.f17469c) {
                    e10.printStackTrace();
                }
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m16164a(C3723k c3723k, C3723k c3723k2, float f10) {
        if (c3723k != null && c3723k2 != null) {
            List<ScanResult> list = c3723k.f17645a;
            List<ScanResult> list2 = c3723k2.f17645a;
            if (list == list2) {
                return true;
            }
            if (list != null && list2 != null) {
                int size = list.size();
                int size2 = list2.size();
                if (size == 0 && size2 == 0) {
                    return true;
                }
                if (size != 0 && size2 != 0) {
                    int i10 = 0;
                    for (int i11 = 0; i11 < size; i11++) {
                        String str = list.get(i11) != null ? list.get(i11).BSSID : null;
                        if (str != null) {
                            for (int i12 = 0; i12 < size2; i12++) {
                                String str2 = list2.get(i12) != null ? list2.get(i12).BSSID : null;
                                if (str2 != null && str.equals(str2)) {
                                    i10++;
                                    break;
                                }
                            }
                        }
                    }
                    if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                        C3719g.m16373h().mo16313a("wifi same!" + (i10 / size));
                    }
                    if (i10 >= size * f10) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m16165a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("wpa|wep", 2).matcher(str).find();
    }
}
