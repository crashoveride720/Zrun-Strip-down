package com.p259uc.crashsdk.p260a;

import android.os.Build;
import android.os.Process;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.SparseArray;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p057b.p058a.C3531m;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.p259uc.crashsdk.C11729a;
import com.p259uc.crashsdk.C11739b;
import com.p259uc.crashsdk.C11742e;
import com.p259uc.crashsdk.C11744g;
import com.p259uc.crashsdk.JNIBridge;
import com.qix.library.sdk.BTConstants;
import com.umeng.analytics.pro.C11791bd;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.analytics.pro.C11869f;
import com.umeng.ccg.C11902a;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: com.uc.crashsdk.a.h */
/* JADX INFO: loaded from: classes3.dex */
public class C11737h {

    /* JADX INFO: renamed from: a */
    static final /* synthetic */ boolean f66514a = true;

    /* JADX INFO: renamed from: b */
    private static final Object f66515b = new Object();

    /* JADX INFO: renamed from: c */
    private static final Map<String, String> f66516c = new HashMap();

    /* JADX INFO: renamed from: d */
    private static int f66517d = 0;

    /* JADX INFO: renamed from: e */
    private static final Map<String, a> f66518e = new HashMap();

    /* JADX INFO: renamed from: f */
    private static final Object f66519f = new Object();

    /* JADX INFO: renamed from: g */
    private static final Object f66520g = new Object();

    /* JADX INFO: renamed from: h */
    private static final SparseArray<String> f66521h = new SparseArray<>();

    /* JADX INFO: renamed from: i */
    private static boolean f66522i = false;

    /* JADX INFO: renamed from: j */
    private static boolean f66523j = false;

    /* JADX INFO: renamed from: k */
    private static final Object f66524k = new Object();

    /* JADX INFO: renamed from: l */
    private static String f66525l = null;

    /* JADX INFO: renamed from: a */
    public static void m64054a(String str, int i10, int i11) {
        if (C11744g.m64371R()) {
            synchronized (f66519f) {
                try {
                    Map<String, a> map = f66518e;
                    a aVar = map.get(str);
                    if (aVar == null) {
                        aVar = new a("cst", false, true);
                        map.put(str, aVar);
                        m64052a(aVar);
                    }
                    SparseArray<String> sparseArray = f66521h;
                    synchronized (sparseArray) {
                        try {
                            if (sparseArray.size() == 0) {
                                m64049a(100, C11869f.f67393T);
                                m64049a(102, "hpv");
                                m64049a(1, "all");
                                m64049a(2, "afg");
                                m64049a(101, "abg");
                                m64049a(3, "jfg");
                                m64049a(4, "jbg");
                                m64049a(7, "nfg");
                                m64049a(8, "nbg");
                                m64049a(27, "nafg");
                                m64049a(28, "nabg");
                                m64049a(9, "nho");
                                m64049a(10, "uar");
                                m64049a(29, "ulm");
                                m64049a(30, "ukt");
                                m64049a(31, "uet");
                                m64049a(32, "urs");
                                m64049a(11, "ufg");
                                m64049a(12, "ubg");
                                m64049a(40, "anf");
                                m64049a(41, "anb");
                                m64049a(42, "ancf");
                                m64049a(43, "ancb");
                                m64049a(13, "lup");
                                m64049a(14, "luf");
                                m64049a(15, "lef");
                                m64049a(200, "ltf");
                                m64049a(16, "laf");
                                m64049a(22, "lac");
                                m64049a(23, "lau");
                                m64049a(17, "llf");
                                m64049a(18, "lul");
                                m64049a(19, "lub");
                                m64049a(20, "luc");
                                m64049a(21, "luu");
                                m64049a(24, "lzc");
                                m64049a(201, "lec");
                                m64049a(25, "lrc");
                                m64049a(26, "lss");
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    String str2 = sparseArray.get(i10);
                    if (str2 == null) {
                        C11730a.m63967a("crashsdk", "map key is not set with: " + i10, null);
                    }
                    aVar.m64090a("prc", str);
                    if (str2 != null) {
                        aVar.m64090a(str2, String.valueOf(i11));
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m64067b(int i10, Object[] objArr) {
        switch (i10) {
            case 351:
                if (!f66514a && objArr == null) {
                    C3531m.m15300a();
                    return false;
                }
                String str = (String) objArr[0];
                int iIntValue = ((Integer) objArr[1]).intValue();
                if (iIntValue == 1) {
                    if (f66523j) {
                        return false;
                    }
                    f66523j = true;
                }
                if (!C11744g.m64388aa()) {
                    return false;
                }
                File file = new File(str);
                ArrayList<a> arrayListM64046a = m64046a(file, "crp", 100);
                if (iIntValue != 4) {
                    a aVar = new a("crp", false, false);
                    if (iIntValue == 1) {
                        aVar.m64090a("et", String.valueOf(C11739b.m64103I()));
                        aVar.m64090a("ete", String.valueOf(C11739b.m64104J()));
                    } else if (iIntValue == 3) {
                        aVar.m64090a("et", "1");
                        aVar.m64090a("ete", "1");
                    } else if (iIntValue == 2) {
                        aVar.m64090a("hpv", "1");
                    }
                    aVar.m64090a("prc", C11742e.m64280h());
                    aVar.m64090a(C11791bd.f66930c, C11739b.m64100F() ? "1" : "0");
                    m64052a(aVar);
                    arrayListM64046a.add(0, aVar);
                }
                if (!arrayListM64046a.isEmpty()) {
                    boolean zM64072c = m64072c(C11742e.m64298q(), m64045a((Iterable<a>) arrayListM64046a, true, false).toString());
                    C11736g.m64026b(file);
                    if (!zM64072c) {
                        C11736g.m64021a(file, m64045a((Iterable<a>) arrayListM64046a, false, true).toString());
                    }
                }
                return true;
            case 352:
                if (f66514a || objArr != null) {
                    return m64074d((String) objArr[0]);
                }
                C3531m.m15300a();
                return false;
            case 353:
                if (f66514a || objArr != null) {
                    return m64069b((String) objArr[0], (String) objArr[1], ((Boolean) objArr[2]).booleanValue(), ((Boolean) objArr[3]).booleanValue());
                }
                C3531m.m15300a();
                return false;
            case 354:
                if (!f66514a && objArr == null) {
                    C3531m.m15300a();
                    return false;
                }
                File file2 = new File((String) objArr[0]);
                boolean zM64072c2 = m64072c(C11742e.m64298q(), m64045a((Iterable<a>) m64046a(file2, "cst", 30), true, false).toString());
                if (zM64072c2) {
                    C11736g.m64026b(file2);
                }
                return zM64072c2;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m64072c(String str, String str2) {
        boolean z10;
        String string;
        byte[] bArrM63982a;
        if (C11736g.m64023a(str2)) {
            return true;
        }
        byte[] bytes = str2.getBytes();
        try {
            byte[] bArr = new byte[16];
            C11732c.m63977a(bArr, 0, C11732c.m63980a());
            C11732c.m63977a(bArr, 4, m64080j());
            C11732c.m63977a(bArr, 8, C11729a.m63954f());
            C11732c.m63977a(bArr, 12, C11733d.m63995d());
            byte[] bArrM63984a = C11732c.m63984a(bytes, bArr);
            if (bArrM63984a != null) {
                bytes = bArrM63984a;
                z10 = true;
            } else {
                z10 = false;
            }
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
        }
        if (str == null) {
            str = NetworkUtil.NETWORK_CLASS_UNKNOWN;
        }
        String str3 = C11744g.m64372S() ? "4ea4e41a3993" : "28ef1713347d";
        String strValueOf = String.valueOf(System.currentTimeMillis());
        String strM64034d = C11736g.m64034d(str3 + str + strValueOf + "AppChk#2014");
        if (strM64034d == null) {
            string = null;
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C11744g.m64354A());
            sb2.append("?chk=");
            sb2.append(strM64034d.substring(strM64034d.length() - 8, strM64034d.length()));
            sb2.append("&vno=");
            sb2.append(strValueOf);
            sb2.append("&uuid=");
            sb2.append(str);
            sb2.append("&app=");
            sb2.append(str3);
            if (z10) {
                sb2.append("&enc=aes");
            }
            string = sb2.toString();
        }
        return (string == null || (bArrM63982a = C11732c.m63982a(string, bytes)) == null || !new String(bArrM63982a).contains("retcode=0")) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m64074d(String str) {
        File file = new File(str);
        for (a aVar : m64046a(file, "cst", 30)) {
            String strM64087a = aVar.m64087a("prc");
            if (!C11736g.m64023a(strM64087a)) {
                Map<String, a> map = f66518e;
                a aVar2 = map.get(strM64087a);
                if (aVar2 != null) {
                    aVar2.m64091a(aVar);
                } else {
                    map.put(strM64087a, aVar);
                }
            }
        }
        Map<String, a> map2 = f66518e;
        StringBuilder sbM64045a = m64045a((Iterable<a>) map2.values(), true, false);
        boolean zM64068b = C11744g.m64389ab() ? m64068b(C11742e.m64298q(), sbM64045a.toString()) : m64072c(C11742e.m64298q(), sbM64045a.toString());
        C11736g.m64026b(file);
        if (zM64068b || C11736g.m64021a(file, m64045a((Iterable<a>) map2.values(), false, true).toString())) {
            map2.clear();
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m64075e() {
        return f66523j;
    }

    /* JADX INFO: renamed from: f */
    public static void m64076f() {
        m64063b(1, 2000L);
    }

    /* JADX INFO: renamed from: g */
    public static void m64077g() {
        m64063b(3, 0L);
    }

    /* JADX INFO: renamed from: h */
    public static void m64078h() {
        m64063b(4, 0L);
    }

    /* JADX INFO: renamed from: i */
    public static void m64079i() {
        if (C11744g.m64371R()) {
            C11735f.m64004a(1, new RunnableC11734e(303));
        }
    }

    /* JADX INFO: renamed from: j */
    public static byte[] m64080j() {
        return new byte[]{127, 100, 110, BTConstants.NOTIFY_TYPE_OTHER};
    }

    /* JADX INFO: renamed from: k */
    public static void m64081k() {
        synchronized (f66524k) {
            f66525l = null;
        }
    }

    /* JADX INFO: renamed from: m */
    private static String m64083m() {
        return C11744g.m64377X() + "pv.wa";
    }

    /* JADX INFO: renamed from: n */
    private static String m64084n() {
        return C11744g.m64377X() + "cdt.wa";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static long m64085o() {
        for (String str : C11736g.m64013a(new File("/proc/meminfo"), 2)) {
            if (str.contains("MemTotal:")) {
                try {
                    return Long.parseLong(str.replaceAll("\\D+", ""));
                } catch (NumberFormatException e10) {
                    C11736g.m64018a(e10);
                    return 0L;
                }
            }
        }
        return 0L;
    }

    /* JADX INFO: renamed from: d */
    public static void m64073d() {
        m64063b(2, 2000L);
        m64048a(1, 70000L);
    }

    /* JADX INFO: renamed from: c */
    public static void m64071c() {
        m64048a(3, 0L);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Map m64070c(String str) {
        HashMap map = new HashMap();
        for (String str2 : str.split("`")) {
            if (str2.length() > 1) {
                String[] strArrSplit = str2.split("=", 3);
                if (strArrSplit.length == 2) {
                    map.put(strArrSplit[0], strArrSplit[1]);
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: b */
    public static void m64062b() {
        m64048a(2, 0L);
    }

    /* JADX INFO: renamed from: b */
    private static void m64063b(int i10, long j10) {
        if (C11744g.m64371R()) {
            C11735f.m64005a(1, new RunnableC11734e(301, new Object[]{Integer.valueOf(i10)}), j10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m64065b(StringBuilder sb2, String str, String str2) {
        sb2.append(str);
        sb2.append("=");
        sb2.append(str2);
        sb2.append("`");
    }

    /* JADX INFO: renamed from: b */
    public static void m64066b(boolean z10) {
        if (m64061a(z10, "crash detail upload")) {
            return;
        }
        String str = C11744g.m64377X() + "dt.wa";
        C11739b.m64128a(f66519f, str, new RunnableC11734e(352, new Object[]{str}));
        String strM64084n = m64084n();
        C11739b.m64128a(f66520g, strM64084n, new RunnableC11734e(354, new Object[]{strM64084n}));
    }

    /* JADX INFO: renamed from: b */
    private static boolean m64068b(String str, String str2) {
        boolean z10;
        if (C11736g.m64023a(str2)) {
            return true;
        }
        byte[] bytes = str2.getBytes();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM64034d = C11736g.m64034d(C11744g.m64399e() + str + jCurrentTimeMillis + "AppChk#2014");
        try {
            byte[] bArrM63984a = C11732c.m63984a(bytes, strM64034d.substring(strM64034d.length() - 16, strM64034d.length()).getBytes());
            if (bArrM63984a != null) {
                bytes = bArrM63984a;
                z10 = true;
            } else {
                z10 = false;
            }
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
        }
        String strSubstring = strM64034d.substring(strM64034d.length() - 8, strM64034d.length());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C11744g.m64354A());
        sb2.append("/api/v1/crashtrack/upload?chk=");
        sb2.append(strSubstring);
        sb2.append("&vno=");
        sb2.append(jCurrentTimeMillis);
        sb2.append("&uuid=");
        sb2.append(str);
        sb2.append("&app=");
        sb2.append(C11744g.m64399e());
        if (z10) {
            sb2.append("&enc=aes");
        }
        byte[] bArrM63982a = C11732c.m63982a(sb2.toString(), bytes);
        return bArrM63982a != null && new String(bArrM63982a).contains("retcode=0");
    }

    /* JADX INFO: renamed from: com.uc.crashsdk.a.h$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        long f66526a = 0;

        /* JADX INFO: renamed from: b */
        int f66527b = 0;

        /* JADX INFO: renamed from: c */
        Map<String, String> f66528c = new HashMap();

        /* JADX INFO: renamed from: d */
        private String f66529d;

        /* JADX INFO: renamed from: e */
        private boolean f66530e;

        /* JADX INFO: renamed from: f */
        private boolean f66531f;

        public a(String str, boolean z10, boolean z11) {
            this.f66530e = false;
            this.f66531f = false;
            this.f66529d = str;
            this.f66530e = z10;
            this.f66531f = z11;
        }

        /* JADX INFO: renamed from: d */
        private long m64086d(String str) {
            return C11736g.m64029c(m64087a(str));
        }

        /* JADX INFO: renamed from: a */
        public final String m64088a(boolean z10, boolean z11, boolean z12) {
            if (this.f66529d == null) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            if (z10) {
                C11737h.m64065b(sb2, "lt", "uc");
                C11737h.m64065b(sb2, "pre", C11744g.m64399e());
                C11737h.m64065b(sb2, "pkg", C11729a.f66452a);
                C11737h.m64065b(sb2, "rom", Build.VERSION.RELEASE);
                C11737h.m64065b(sb2, "brd", Build.BRAND);
                C11737h.m64065b(sb2, "model", Build.MODEL);
                C11737h.m64055a(sb2, C11902a.f67836u, Build.VERSION.SDK_INT);
                C11737h.m64065b(sb2, C11807bt.f67115w, C11742e.m64266e());
                C11737h.m64065b(sb2, "hdw", C11742e.m64271f());
                long jM64085o = C11737h.m64085o();
                C11737h.m64055a(sb2, "ram", jM64085o);
                C11737h.m64065b(sb2, "aram", C11737h.m64044a(jM64085o));
                C11737h.m64065b(sb2, "cver", "3.3.2.2");
                C11737h.m64065b(sb2, "cseq", "240515102041");
                C11737h.m64065b(sb2, "ctag", "umeng");
                C11737h.m64065b(sb2, "aver", C11729a.m63933a());
                C11737h.m64065b(sb2, "ver", C11744g.m64374U());
                C11737h.m64065b(sb2, "sver", C11744g.m64375V());
                C11737h.m64065b(sb2, "seq", C11744g.m64376W());
                C11737h.m64065b(sb2, "grd", C11739b.m64095A() ? "fg" : "bg");
                C11737h.m64065b(sb2, C11807bt.f67116x, HttpConstants.OS_TYPE_VALUE);
                C11737h.m64065b(sb2, "dn", C11742e.m64298q());
                String strM64390ac = C11744g.m64390ac();
                if (TextUtils.isEmpty(strM64390ac)) {
                    strM64390ac = C11742e.m64298q();
                }
                C11737h.m64065b(sb2, "k_uid", strM64390ac);
                String strM64391ad = C11744g.m64391ad();
                if (!TextUtils.isEmpty(strM64391ad)) {
                    C11737h.m64065b(sb2, "k_channel", strM64391ad);
                }
                sb2.append("\n");
            }
            C11737h.m64065b(sb2, "lt", this.f66529d);
            C11737h.m64057a(sb2, this.f66528c);
            if (this.f66530e && !z11) {
                long j10 = this.f66526a;
                if (j10 != 0) {
                    C11737h.m64065b(sb2, "up", String.valueOf(j10));
                }
                if (z12) {
                    C11737h.m64065b(sb2, MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, String.format(Locale.US, "%d", Integer.valueOf(Process.myPid())));
                } else {
                    int i10 = this.f66527b;
                    if (i10 != 0) {
                        C11737h.m64065b(sb2, MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, String.format(Locale.US, "%d", Integer.valueOf(i10)));
                    }
                }
            }
            sb2.append("\n");
            return sb2.toString();
        }

        /* JADX INFO: renamed from: b */
        public final String m64092b(String str) {
            String strM64087a = m64087a(str);
            return strM64087a == null ? "" : strM64087a;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m64093c(String str) {
            if (C11736g.m64023a(str)) {
                return false;
            }
            HashMap map = new HashMap();
            Map mapM64070c = C11737h.m64070c(str);
            String str2 = null;
            long jM64029c = 0;
            int iM64029c = 0;
            for (String str3 : mapM64070c.keySet()) {
                String str4 = (String) mapM64070c.get(str3);
                if (str3.equals("lt")) {
                    str2 = str4;
                } else if (this.f66530e && str3.equals("up")) {
                    jM64029c = C11736g.m64029c(str4);
                } else if (this.f66530e && str3.equals(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID)) {
                    iM64029c = (int) C11736g.m64029c(str4);
                } else {
                    map.put(str3, str4);
                }
            }
            String str5 = this.f66529d;
            if (str5 != null && !str5.equals(str2)) {
                return false;
            }
            this.f66526a = jM64029c;
            this.f66527b = iM64029c;
            this.f66529d = str2;
            this.f66528c = map;
            return true;
        }

        /* JADX INFO: renamed from: a */
        public final void m64089a(String str, long j10) {
            long jM64086d = m64086d(str) + j10;
            if (jM64086d <= 100) {
                j10 = 0;
                if (jM64086d >= 0) {
                    j10 = jM64086d;
                }
            }
            m64090a(str, String.valueOf(j10));
        }

        /* JADX INFO: renamed from: a */
        public final boolean m64091a(a aVar) {
            if (!this.f66531f) {
                C11730a.m63967a("crashsdk", String.format(Locale.US, "WaItem '%s' is not mergable!", this.f66529d), null);
                return false;
            }
            for (String str : aVar.f66528c.keySet()) {
                if (str.startsWith("c_")) {
                    m64090a(str, aVar.m64087a(str));
                } else {
                    long jM64086d = aVar.m64086d(str);
                    if (jM64086d == 0) {
                        m64090a(str, aVar.m64087a(str));
                    } else if (jM64086d < 100) {
                        m64089a(str, jM64086d);
                    }
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: a */
        public final String m64087a(String str) {
            return this.f66528c.get(str);
        }

        /* JADX INFO: renamed from: a */
        public final void m64090a(String str, String str2) {
            this.f66528c.put(str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m64069b(String str, String str2, boolean z10, boolean z11) {
        a aVar;
        File file = new File(m64084n());
        ArrayList<a> arrayListM64046a = m64046a(file, "cst", 30);
        String str3 = str + str2;
        Iterator<a> it = arrayListM64046a.iterator();
        do {
            if (!it.hasNext()) {
                aVar = null;
                break;
            }
            aVar = it.next();
        } while (!str3.equals(aVar.m64092b("prc") + aVar.m64092b("typ")));
        if (aVar == null) {
            aVar = new a("cst", false, true);
            aVar.m64090a("prc", str);
            aVar.m64090a("typ", str2);
            m64052a(aVar);
            arrayListM64046a.add(aVar);
        }
        aVar.m64089a("cnt", 1L);
        if (z10) {
            aVar.m64089a("lim", 1L);
        }
        if (z11) {
            aVar.m64089a("syu", 1L);
        }
        return C11736g.m64021a(file, m64045a((Iterable<a>) arrayListM64046a, false, false).toString());
    }

    /* JADX INFO: renamed from: b */
    public static void m64064b(String str) {
        synchronized (f66524k) {
            f66525l = str;
            C11731b.m63974a(C11739b.m64152k(), str + "\n");
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m64055a(StringBuilder sb2, String str, long j10) {
        m64065b(sb2, str, String.valueOf(j10));
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m64057a(StringBuilder sb2, Map map) {
        for (String str : map.keySet()) {
            m64065b(sb2, str, (String) map.get(str));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m64053a(String str) {
        synchronized (f66515b) {
            try {
                File file = new File(m64083m());
                a aVar = new a(C11869f.f67393T, true, true);
                String strM64031c = C11736g.m64031c(file);
                if (!C11736g.m64023a(strM64031c)) {
                    aVar.m64093c(strM64031c);
                }
                aVar.m64089a(str, 1L);
                aVar.m64089a("aujv", 1L);
                C11736g.m64021a(file, aVar.m64088a(false, false, false));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m64047a() {
        m64048a(0, C11739b.m64102H() ? 700000L : 70000L);
    }

    /* JADX INFO: renamed from: a */
    private static void m64048a(int i10, long j10) {
        if (C11739b.m64100F()) {
            C11735f.m64005a(0, new RunnableC11734e(302, new Object[]{Integer.valueOf(i10)}), j10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m64059a(String str, String str2) {
        String strReplaceAll;
        try {
            String str3 = "c_" + str.replaceAll("[^0-9a-zA-Z-_]", "-");
            if (C11736g.m64023a(str2)) {
                strReplaceAll = "";
            } else {
                strReplaceAll = str2.replaceAll("[`=]", "-");
            }
            Map<String, String> map = f66516c;
            synchronized (map) {
                try {
                    if (map.get(str3) == null) {
                        int i10 = f66517d;
                        if (i10 >= 20) {
                            return false;
                        }
                        f66517d = i10 + 1;
                    }
                    map.put(str3, strReplaceAll);
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            C11736g.m64018a(th3);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m64052a(a aVar) {
        Map<String, String> map = f66516c;
        synchronized (map) {
            try {
                for (String str : map.keySet()) {
                    aVar.m64090a(str, f66516c.get(str));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m64058a(boolean z10) {
        m64050a(1, z10);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m64061a(boolean z10, String str) {
        if (!C11739b.f66572d || z10 || !JNIBridge.nativeIsCrashing()) {
            return false;
        }
        C11730a.m63969b("crashsdk", "Native is crashing, skip stat for " + str);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static void m64050a(int i10, boolean z10) {
        if (m64061a(z10, "crash rate")) {
            return;
        }
        String str = C11744g.m64377X() + "cr.wa";
        C11739b.m64128a(f66515b, str, new RunnableC11734e(351, new Object[]{str, Integer.valueOf(i10)}));
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0046 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:19:0x001f, B:21:0x002a, B:23:0x002e, B:55:0x00cb, B:26:0x0034, B:28:0x003e, B:30:0x0046, B:32:0x0060, B:34:0x0065, B:39:0x0072, B:40:0x0079, B:46:0x008d, B:48:0x0099, B:53:0x00b1, B:54:0x00c4, B:51:0x00a7, B:45:0x0085), top: B:67:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0060 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:19:0x001f, B:21:0x002a, B:23:0x002e, B:55:0x00cb, B:26:0x0034, B:28:0x003e, B:30:0x0046, B:32:0x0060, B:34:0x0065, B:39:0x0072, B:40:0x0079, B:46:0x008d, B:48:0x0099, B:53:0x00b1, B:54:0x00c4, B:51:0x00a7, B:45:0x0085), top: B:67:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0065 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:19:0x001f, B:21:0x002a, B:23:0x002e, B:55:0x00cb, B:26:0x0034, B:28:0x003e, B:30:0x0046, B:32:0x0060, B:34:0x0065, B:39:0x0072, B:40:0x0079, B:46:0x008d, B:48:0x0099, B:53:0x00b1, B:54:0x00c4, B:51:0x00a7, B:45:0x0085), top: B:67:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:19:0x001f, B:21:0x002a, B:23:0x002e, B:55:0x00cb, B:26:0x0034, B:28:0x003e, B:30:0x0046, B:32:0x0060, B:34:0x0065, B:39:0x0072, B:40:0x0079, B:46:0x008d, B:48:0x0099, B:53:0x00b1, B:54:0x00c4, B:51:0x00a7, B:45:0x0085), top: B:67:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:41:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x007f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0082  */
    /* JADX WARN: Code duplicated, block: B:45:0x0085 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:19:0x001f, B:21:0x002a, B:23:0x002e, B:55:0x00cb, B:26:0x0034, B:28:0x003e, B:30:0x0046, B:32:0x0060, B:34:0x0065, B:39:0x0072, B:40:0x0079, B:46:0x008d, B:48:0x0099, B:53:0x00b1, B:54:0x00c4, B:51:0x00a7, B:45:0x0085), top: B:67:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0099 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:19:0x001f, B:21:0x002a, B:23:0x002e, B:55:0x00cb, B:26:0x0034, B:28:0x003e, B:30:0x0046, B:32:0x0060, B:34:0x0065, B:39:0x0072, B:40:0x0079, B:46:0x008d, B:48:0x0099, B:53:0x00b1, B:54:0x00c4, B:51:0x00a7, B:45:0x0085), top: B:67:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a7 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:19:0x001f, B:21:0x002a, B:23:0x002e, B:55:0x00cb, B:26:0x0034, B:28:0x003e, B:30:0x0046, B:32:0x0060, B:34:0x0065, B:39:0x0072, B:40:0x0079, B:46:0x008d, B:48:0x0099, B:53:0x00b1, B:54:0x00c4, B:51:0x00a7, B:45:0x0085), top: B:67:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b1 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:19:0x001f, B:21:0x002a, B:23:0x002e, B:55:0x00cb, B:26:0x0034, B:28:0x003e, B:30:0x0046, B:32:0x0060, B:34:0x0065, B:39:0x0072, B:40:0x0079, B:46:0x008d, B:48:0x0099, B:53:0x00b1, B:54:0x00c4, B:51:0x00a7, B:45:0x0085), top: B:67:0x001f }] */
    /* JADX INFO: renamed from: a */
    public static void m64051a(int i10, Object[] objArr) {
        File file;
        String strM64031c;
        a aVar;
        String str;
        String strM64298q;
        long j10;
        boolean zM64072c;
        switch (i10) {
            case 301:
                if (f66514a || objArr != null) {
                    m64050a(((Integer) objArr[0]).intValue(), false);
                    return;
                } else {
                    C3531m.m15300a();
                    return;
                }
            case 302:
                if (!f66514a && objArr == null) {
                    C3531m.m15300a();
                    return;
                }
                synchronized (f66515b) {
                    try {
                        int iIntValue = ((Integer) objArr[0]).intValue();
                        if (iIntValue != 0) {
                            if (C11729a.f66453b.equals("2.0") || !C11739b.m64141c(268435456)) {
                                file = new File(m64083m());
                                strM64031c = C11736g.m64031c(file);
                                aVar = new a(C11869f.f67393T, true, true);
                                if (!C11736g.m64023a(strM64031c)) {
                                    aVar.m64093c(strM64031c);
                                }
                                if (iIntValue == 0 || aVar.f66527b != Process.myPid()) {
                                    if (iIntValue == 0) {
                                        aVar.m64089a(C11869f.f67393T, 1L);
                                        str = "fjv";
                                    } else if (iIntValue == 1) {
                                        str = "hpv";
                                    } else {
                                        if (iIntValue == 2) {
                                            aVar.m64089a(C11869f.f67393T, 1L);
                                            str = "npv";
                                        }
                                        strM64298q = C11742e.m64298q();
                                        j10 = aVar.f66526a;
                                        if (j10 != 0 || System.currentTimeMillis() - j10 >= 28800000) {
                                            zM64072c = m64072c(strM64298q, aVar.m64088a(true, true, false));
                                        } else {
                                            zM64072c = false;
                                        }
                                        if (zM64072c) {
                                            aVar.f66528c = new HashMap();
                                            aVar.f66526a = System.currentTimeMillis();
                                            aVar.f66527b = Process.myPid();
                                        }
                                        C11736g.m64021a(file, aVar.m64088a(false, false, true));
                                    }
                                    aVar.m64089a(str, 1L);
                                    strM64298q = C11742e.m64298q();
                                    j10 = aVar.f66526a;
                                    if (j10 != 0) {
                                        zM64072c = m64072c(strM64298q, aVar.m64088a(true, true, false));
                                    } else {
                                        zM64072c = m64072c(strM64298q, aVar.m64088a(true, true, false));
                                    }
                                    if (zM64072c) {
                                        aVar.f66528c = new HashMap();
                                        aVar.f66526a = System.currentTimeMillis();
                                        aVar.f66527b = Process.myPid();
                                    }
                                    C11736g.m64021a(file, aVar.m64088a(false, false, true));
                                }
                            }
                        } else if (!f66522i) {
                            f66522i = true;
                            if (C11729a.f66453b.equals("2.0")) {
                                file = new File(m64083m());
                                strM64031c = C11736g.m64031c(file);
                                aVar = new a(C11869f.f67393T, true, true);
                                if (!C11736g.m64023a(strM64031c)) {
                                    aVar.m64093c(strM64031c);
                                }
                                if (iIntValue == 0) {
                                    if (iIntValue == 0) {
                                        aVar.m64089a(C11869f.f67393T, 1L);
                                        str = "fjv";
                                    } else if (iIntValue == 1) {
                                        str = "hpv";
                                    } else {
                                        if (iIntValue == 2) {
                                            aVar.m64089a(C11869f.f67393T, 1L);
                                            str = "npv";
                                        }
                                        strM64298q = C11742e.m64298q();
                                        j10 = aVar.f66526a;
                                        if (j10 != 0) {
                                            zM64072c = m64072c(strM64298q, aVar.m64088a(true, true, false));
                                        } else {
                                            zM64072c = m64072c(strM64298q, aVar.m64088a(true, true, false));
                                        }
                                        if (zM64072c) {
                                            aVar.f66528c = new HashMap();
                                            aVar.f66526a = System.currentTimeMillis();
                                            aVar.f66527b = Process.myPid();
                                        }
                                        C11736g.m64021a(file, aVar.m64088a(false, false, true));
                                    }
                                    aVar.m64089a(str, 1L);
                                    strM64298q = C11742e.m64298q();
                                    j10 = aVar.f66526a;
                                    if (j10 != 0) {
                                        zM64072c = m64072c(strM64298q, aVar.m64088a(true, true, false));
                                    } else {
                                        zM64072c = m64072c(strM64298q, aVar.m64088a(true, true, false));
                                    }
                                    if (zM64072c) {
                                        aVar.f66528c = new HashMap();
                                        aVar.f66526a = System.currentTimeMillis();
                                        aVar.f66527b = Process.myPid();
                                    }
                                    C11736g.m64021a(file, aVar.m64088a(false, false, true));
                                } else {
                                    if (iIntValue == 0) {
                                        aVar.m64089a(C11869f.f67393T, 1L);
                                        str = "fjv";
                                    } else if (iIntValue == 1) {
                                        str = "hpv";
                                    } else {
                                        if (iIntValue == 2) {
                                            aVar.m64089a(C11869f.f67393T, 1L);
                                            str = "npv";
                                        }
                                        strM64298q = C11742e.m64298q();
                                        j10 = aVar.f66526a;
                                        if (j10 != 0) {
                                            zM64072c = m64072c(strM64298q, aVar.m64088a(true, true, false));
                                        } else {
                                            zM64072c = m64072c(strM64298q, aVar.m64088a(true, true, false));
                                        }
                                        if (zM64072c) {
                                            aVar.f66528c = new HashMap();
                                            aVar.f66526a = System.currentTimeMillis();
                                            aVar.f66527b = Process.myPid();
                                        }
                                        C11736g.m64021a(file, aVar.m64088a(false, false, true));
                                    }
                                    aVar.m64089a(str, 1L);
                                    strM64298q = C11742e.m64298q();
                                    j10 = aVar.f66526a;
                                    if (j10 != 0) {
                                        zM64072c = m64072c(strM64298q, aVar.m64088a(true, true, false));
                                    } else {
                                        zM64072c = m64072c(strM64298q, aVar.m64088a(true, true, false));
                                    }
                                    if (zM64072c) {
                                        aVar.f66528c = new HashMap();
                                        aVar.f66526a = System.currentTimeMillis();
                                        aVar.f66527b = Process.myPid();
                                    }
                                    C11736g.m64021a(file, aVar.m64088a(false, false, true));
                                }
                            } else {
                                file = new File(m64083m());
                                strM64031c = C11736g.m64031c(file);
                                aVar = new a(C11869f.f67393T, true, true);
                                if (!C11736g.m64023a(strM64031c)) {
                                    aVar.m64093c(strM64031c);
                                }
                                if (iIntValue == 0) {
                                    if (iIntValue == 0) {
                                        aVar.m64089a(C11869f.f67393T, 1L);
                                        str = "fjv";
                                    } else if (iIntValue == 1) {
                                        str = "hpv";
                                    } else {
                                        if (iIntValue == 2) {
                                            aVar.m64089a(C11869f.f67393T, 1L);
                                            str = "npv";
                                        }
                                        strM64298q = C11742e.m64298q();
                                        j10 = aVar.f66526a;
                                        if (j10 != 0) {
                                            zM64072c = m64072c(strM64298q, aVar.m64088a(true, true, false));
                                        } else {
                                            zM64072c = m64072c(strM64298q, aVar.m64088a(true, true, false));
                                        }
                                        if (zM64072c) {
                                            aVar.f66528c = new HashMap();
                                            aVar.f66526a = System.currentTimeMillis();
                                            aVar.f66527b = Process.myPid();
                                        }
                                        C11736g.m64021a(file, aVar.m64088a(false, false, true));
                                    }
                                    aVar.m64089a(str, 1L);
                                    strM64298q = C11742e.m64298q();
                                    j10 = aVar.f66526a;
                                    if (j10 != 0) {
                                        zM64072c = m64072c(strM64298q, aVar.m64088a(true, true, false));
                                    } else {
                                        zM64072c = m64072c(strM64298q, aVar.m64088a(true, true, false));
                                    }
                                    if (zM64072c) {
                                        aVar.f66528c = new HashMap();
                                        aVar.f66526a = System.currentTimeMillis();
                                        aVar.f66527b = Process.myPid();
                                    }
                                    C11736g.m64021a(file, aVar.m64088a(false, false, true));
                                } else {
                                    if (iIntValue == 0) {
                                        aVar.m64089a(C11869f.f67393T, 1L);
                                        str = "fjv";
                                    } else if (iIntValue == 1) {
                                        str = "hpv";
                                    } else {
                                        if (iIntValue == 2) {
                                            aVar.m64089a(C11869f.f67393T, 1L);
                                            str = "npv";
                                        }
                                        strM64298q = C11742e.m64298q();
                                        j10 = aVar.f66526a;
                                        if (j10 != 0) {
                                            zM64072c = m64072c(strM64298q, aVar.m64088a(true, true, false));
                                        } else {
                                            zM64072c = m64072c(strM64298q, aVar.m64088a(true, true, false));
                                        }
                                        if (zM64072c) {
                                            aVar.f66528c = new HashMap();
                                            aVar.f66526a = System.currentTimeMillis();
                                            aVar.f66527b = Process.myPid();
                                        }
                                        C11736g.m64021a(file, aVar.m64088a(false, false, true));
                                    }
                                    aVar.m64089a(str, 1L);
                                    strM64298q = C11742e.m64298q();
                                    j10 = aVar.f66526a;
                                    if (j10 != 0) {
                                        zM64072c = m64072c(strM64298q, aVar.m64088a(true, true, false));
                                    } else {
                                        zM64072c = m64072c(strM64298q, aVar.m64088a(true, true, false));
                                    }
                                    if (zM64072c) {
                                        aVar.f66528c = new HashMap();
                                        aVar.f66526a = System.currentTimeMillis();
                                        aVar.f66527b = Process.myPid();
                                    }
                                    C11736g.m64021a(file, aVar.m64088a(false, false, true));
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            case 303:
                m64066b(false);
                return;
            default:
                if (f66514a) {
                    return;
                }
                C3531m.m15300a();
                return;
        }
    }

    /* JADX INFO: renamed from: a */
    private static StringBuilder m64045a(Iterable<a> iterable, boolean z10, boolean z11) {
        StringBuilder sb2 = new StringBuilder();
        boolean z12 = true;
        for (a aVar : iterable) {
            if (z12) {
                sb2.append(aVar.m64088a(z10, z10, z11));
                z12 = false;
            } else {
                sb2.append(aVar.m64088a(false, z10, z11));
            }
        }
        return sb2;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m64044a(long j10) {
        return j10 < PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED ? "512M" : String.format(Locale.US, "%dG", Long.valueOf(((j10 / 1024) + 512) / 1024));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m64060a(String str, String str2, boolean z10, boolean z11) {
        if (!C11744g.m64371R()) {
            return false;
        }
        return C11739b.m64128a(f66520g, m64084n(), new RunnableC11734e(353, new Object[]{str, str2, Boolean.valueOf(z10), Boolean.valueOf(z11)}));
    }

    /* JADX INFO: renamed from: a */
    private static void m64049a(int i10, String str) {
        f66521h.put(i10, str);
    }

    /* JADX INFO: renamed from: a */
    private static ArrayList<a> m64046a(File file, String str, int i10) {
        ArrayList<String> arrayListM64013a = C11736g.m64013a(file, i10);
        ArrayList<a> arrayList = new ArrayList<>();
        for (String str2 : arrayListM64013a) {
            a aVar = new a(str, false, false);
            if (aVar.m64093c(str2)) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }
}
