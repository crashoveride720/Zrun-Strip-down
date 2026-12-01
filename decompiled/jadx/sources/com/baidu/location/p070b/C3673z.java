package com.baidu.location.p070b;

import android.location.Location;
import android.net.wifi.ScanResult;
import android.os.Build;
import com.baidu.location.Jni;
import com.baidu.location.p071c.C3674a;
import com.baidu.location.p071c.C3716d;
import com.baidu.location.p071c.C3718f;
import com.baidu.location.p071c.C3723k;
import com.baidu.location.p075e.AbstractC3744f;
import com.baidu.location.p075e.C3736a;
import com.baidu.location.p075e.C3742d;
import com.baidu.location.p075e.C3745g;
import com.baidu.location.p075e.C3746h;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.location.b.z */
/* JADX INFO: loaded from: classes2.dex */
public class C3673z {

    /* JADX INFO: renamed from: B */
    private int f17385B;

    /* JADX INFO: renamed from: a */
    long f17386a = 0;

    /* JADX INFO: renamed from: z */
    private a f17387z;

    /* JADX INFO: renamed from: b */
    private static ArrayList<String> f17361b = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    private static ArrayList<String> f17362c = new ArrayList<>();

    /* JADX INFO: renamed from: d */
    private static ArrayList<String> f17363d = new ArrayList<>();

    /* JADX INFO: renamed from: e */
    private static String f17364e = C3745g.f17792a + "/yo.dat";

    /* JADX INFO: renamed from: f */
    private static String f17365f = C3745g.f17792a + "/yoh.dat";

    /* JADX INFO: renamed from: g */
    private static String f17366g = C3745g.f17792a + "/yom.dat";

    /* JADX INFO: renamed from: h */
    private static String f17367h = C3745g.f17792a + "/yol.dat";

    /* JADX INFO: renamed from: i */
    private static String f17368i = C3745g.f17792a + "/yor.dat";

    /* JADX INFO: renamed from: j */
    private static File f17369j = null;

    /* JADX INFO: renamed from: k */
    private static int f17370k = 8;

    /* JADX INFO: renamed from: l */
    private static int f17371l = 8;

    /* JADX INFO: renamed from: m */
    private static int f17372m = 16;

    /* JADX INFO: renamed from: n */
    private static int f17373n = 2048;

    /* JADX INFO: renamed from: o */
    private static double f17374o = 0.0d;

    /* JADX INFO: renamed from: p */
    private static double f17375p = 0.1d;

    /* JADX INFO: renamed from: q */
    private static double f17376q = 30.0d;

    /* JADX INFO: renamed from: r */
    private static double f17377r = 100.0d;

    /* JADX INFO: renamed from: s */
    private static int f17378s = 0;

    /* JADX INFO: renamed from: t */
    private static int f17379t = 64;

    /* JADX INFO: renamed from: u */
    private static int f17380u = 128;

    /* JADX INFO: renamed from: v */
    private static Location f17381v = null;

    /* JADX INFO: renamed from: w */
    private static Location f17382w = null;

    /* JADX INFO: renamed from: x */
    private static Location f17383x = null;

    /* JADX INFO: renamed from: y */
    private static C3723k f17384y = null;

    /* JADX INFO: renamed from: A */
    private static C3673z f17359A = null;

    /* JADX INFO: renamed from: C */
    private static long f17360C = 0;

    private C3673z() {
        String strM16497i;
        this.f17387z = null;
        this.f17385B = 0;
        this.f17387z = new a();
        this.f17385B = 0;
        if (Build.VERSION.SDK_INT <= 28 || (strM16497i = C3746h.m16497i()) == null) {
            return;
        }
        f17364e = strM16497i.concat("/yo2.dat");
        f17365f = strM16497i.concat("/yoh2.dat");
        f17366g = strM16497i.concat("/yom2.dat");
        f17367h = strM16497i.concat("/yol2.dat");
        f17368i = strM16497i.concat("/yor2.dat");
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:78:0x0150  */
    /* JADX WARN: Code duplicated, block: B:81:0x0168  */
    /* JADX WARN: Code duplicated, block: B:82:0x016d  */
    /* JADX WARN: Code duplicated, block: B:87:0x017b  */
    /* JADX WARN: Code duplicated, block: B:90:0x0186  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static void m16096a(C3674a c3674a, C3723k c3723k, Location location, String str, String str2) {
        StringBuilder sb2;
        String str3;
        String strEncodeTp4;
        String strEncode;
        StringBuilder sb3;
        String str4;
        String strEncodeTp5;
        String strEncode2;
        String strEncode3;
        if ((C3746h.f17896u == 3 && !m16100a(location, c3723k) && !m16101a(location, false)) || c3674a == null || c3674a.m16116c()) {
            return;
        }
        if (c3674a.m16113a()) {
            if (!m16100a(location, c3723k)) {
                c3723k = null;
            }
            String str5 = C3746h.m16467a(c3674a, c3723k, location, str, 1) + str2;
            if (Build.VERSION.SDK_INT > 28) {
                strEncode3 = Jni.encodeTp4(str5);
            } else {
                String strEncodeTp6 = Jni.encodeTp4(str5);
                strEncode3 = (strEncodeTp6 == null || strEncodeTp6.length() >= 1000) ? Jni.encode(str5) : strEncodeTp6;
            }
            m16097a(strEncode3);
            f17382w = location;
            f17381v = location;
            if (c3723k != null) {
                f17384y = c3723k;
                return;
            }
            return;
        }
        if (c3723k != null && c3723k.m16403c() && m16100a(location, c3723k)) {
            if (m16099a(location) || C3718f.m16318a().m16355e()) {
                if (!m16099a(location) && C3718f.m16318a().m16355e()) {
                    sb3 = new StringBuilder("&cfr=3");
                } else if (C3718f.m16318a().m16355e()) {
                    str = "&cfr=2" + str;
                }
                str4 = C3746h.m16467a(c3674a, c3723k, location, str, 2) + str2;
                if (Build.VERSION.SDK_INT > 28) {
                    strEncode2 = Jni.encodeTp4(str4);
                } else {
                    strEncodeTp5 = Jni.encodeTp4(str4);
                    if (strEncodeTp5 != null || strEncodeTp5.length() >= 1000) {
                        strEncode2 = Jni.encode(str4);
                    } else {
                        strEncode2 = strEncodeTp5;
                    }
                }
                m16104b(strEncode2);
                f17383x = location;
                f17381v = location;
                f17384y = c3723k;
                return;
            }
            sb3 = new StringBuilder("&cfr=1");
            sb3.append(str);
            str = sb3.toString();
            str4 = C3746h.m16467a(c3674a, c3723k, location, str, 2) + str2;
            if (Build.VERSION.SDK_INT > 28) {
                strEncode2 = Jni.encodeTp4(str4);
            } else {
                strEncodeTp5 = Jni.encodeTp4(str4);
                if (strEncodeTp5 != null) {
                    strEncode2 = Jni.encode(str4);
                } else {
                    strEncode2 = Jni.encode(str4);
                }
            }
            m16104b(strEncode2);
            f17383x = location;
            f17381v = location;
            f17384y = c3723k;
            return;
        }
        if (m16099a(location) || C3718f.m16318a().m16355e()) {
            if (!m16099a(location) && C3718f.m16318a().m16355e()) {
                sb2 = new StringBuilder("&cfr=3");
            } else if (C3718f.m16318a().m16355e()) {
                str = "&cfr=2" + str;
            }
            if (!m16100a(location, c3723k)) {
                c3723k = null;
            }
            str3 = C3746h.m16467a(c3674a, c3723k, location, str, 3) + str2;
            if (Build.VERSION.SDK_INT > 28) {
                strEncode = Jni.encodeTp4(str3);
            } else {
                strEncodeTp4 = Jni.encodeTp4(str3);
                if (strEncodeTp4 != null || strEncodeTp4.length() >= 1000) {
                    strEncode = Jni.encode(str3);
                } else {
                    strEncode = strEncodeTp4;
                }
            }
            m16105c(strEncode);
            f17381v = location;
            if (c3723k != null) {
                f17384y = c3723k;
            }
        }
        sb2 = new StringBuilder("&cfr=1");
        sb2.append(str);
        str = sb2.toString();
        if (!m16100a(location, c3723k)) {
            c3723k = null;
        }
        str3 = C3746h.m16467a(c3674a, c3723k, location, str, 3) + str2;
        if (Build.VERSION.SDK_INT > 28) {
            strEncode = Jni.encodeTp4(str3);
        } else {
            strEncodeTp4 = Jni.encodeTp4(str3);
            if (strEncodeTp4 != null) {
                strEncode = Jni.encode(str3);
            } else {
                strEncode = Jni.encode(str3);
            }
        }
        m16105c(strEncode);
        f17381v = location;
        if (c3723k != null) {
            f17384y = c3723k;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m16103b() {
        return m16110f();
    }

    /* JADX INFO: renamed from: d */
    private static void m16107d(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return;
            }
            File file2 = new File(C3745g.f17792a);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            if (!file.createNewFile()) {
                file = null;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(0L);
            randomAccessFile.writeInt(32);
            randomAccessFile.writeInt(2048);
            randomAccessFile.writeInt(BmLocated.HALF_LEFT_TOP);
            randomAccessFile.writeInt(0);
            randomAccessFile.writeInt(0);
            randomAccessFile.writeInt(0);
            randomAccessFile.close();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m16108e() {
        File file = new File(f17366g);
        if (file.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(20L);
                int i10 = randomAccessFile.readInt();
                if (i10 > 128) {
                    String str = "&p1=" + i10;
                    randomAccessFile.seek(20L);
                    randomAccessFile.writeInt(0);
                    randomAccessFile.close();
                    return str;
                }
                randomAccessFile.close();
            } catch (Exception unused) {
            }
        }
        File file2 = new File(f17367h);
        if (file2.exists()) {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
                randomAccessFile2.seek(20L);
                int i11 = randomAccessFile2.readInt();
                if (i11 > 256) {
                    String str2 = "&p2=" + i11;
                    randomAccessFile2.seek(20L);
                    randomAccessFile2.writeInt(0);
                    randomAccessFile2.close();
                    return str2;
                }
                randomAccessFile2.close();
            } catch (Exception unused2) {
            }
        }
        File file3 = new File(f17368i);
        if (file3.exists()) {
            try {
                RandomAccessFile randomAccessFile3 = new RandomAccessFile(file3, "rw");
                randomAccessFile3.seek(20L);
                int i12 = randomAccessFile3.readInt();
                if (i12 > 512) {
                    String str3 = "&p3=" + i12;
                    randomAccessFile3.seek(20L);
                    randomAccessFile3.writeInt(0);
                    randomAccessFile3.close();
                    return str3;
                }
                randomAccessFile3.close();
            } catch (Exception unused3) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    private static String m16110f() {
        String strM16094a = null;
        for (int i10 = 1; i10 < 5; i10++) {
            strM16094a = m16094a(i10);
            if (strM16094a != null) {
                return strM16094a;
            }
        }
        m16092a(f17363d, f17379t);
        try {
            if (f17363d.size() > 0) {
                String str = f17363d.get(0);
                try {
                    f17363d.remove(0);
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
                strM16094a = str;
            }
        } catch (ArrayIndexOutOfBoundsException unused2) {
        }
        if (strM16094a != null) {
            return strM16094a;
        }
        m16092a(f17363d, f17378s);
        try {
            if (f17363d.size() > 0) {
                String str2 = f17363d.get(0);
                try {
                    f17363d.remove(0);
                } catch (ArrayIndexOutOfBoundsException unused3) {
                }
                strM16094a = str2;
            }
        } catch (ArrayIndexOutOfBoundsException unused4) {
        }
        if (strM16094a != null) {
            return strM16094a;
        }
        m16092a(f17363d, f17380u);
        try {
            if (f17363d.size() <= 0) {
                return strM16094a;
            }
            String str3 = f17363d.get(0);
            try {
                f17363d.remove(0);
            } catch (ArrayIndexOutOfBoundsException unused5) {
            }
            return str3;
        } catch (ArrayIndexOutOfBoundsException unused6) {
            return strM16094a;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m16111c() {
        if (C3718f.m16318a().m16362l() && !C3746h.m16480b()) {
            this.f17387z.m16112b();
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m16104b(String str) {
        m16109e(str);
    }

    /* JADX INFO: renamed from: c */
    private static void m16105c(String str) {
        m16109e(str);
    }

    /* JADX INFO: renamed from: d */
    public static void m16106d() {
        f17371l = 0;
        m16095a(1, false);
        m16095a(2, false);
        m16095a(3, false);
        f17371l = 8;
    }

    /* JADX INFO: renamed from: com.baidu.location.b.z$a */
    public class a extends AbstractC3744f {

        /* JADX INFO: renamed from: a */
        boolean f17388a = false;

        /* JADX INFO: renamed from: b */
        int f17389b = 0;

        /* JADX INFO: renamed from: c */
        int f17390c = 0;

        /* JADX INFO: renamed from: e */
        private ArrayList<String> f17392e = new ArrayList<>();

        /* JADX INFO: renamed from: f */
        private boolean f17393f = true;

        public a() {
            this.f17767el = new HashMap();
        }

        @Override // com.baidu.location.p075e.AbstractC3744f
        /* JADX INFO: renamed from: a */
        public void mo15754a() {
            if (this.f17389b != 1) {
                this.f17763eh = C3746h.m16486d();
            }
            this.f17764ei = 2;
            if (this.f17392e != null) {
                for (int i10 = 0; i10 < this.f17392e.size(); i10++) {
                    int i11 = this.f17389b;
                    Map<String, Object> map = this.f17767el;
                    StringBuilder sb2 = i11 == 1 ? new StringBuilder("cldc[") : new StringBuilder("cltr[");
                    sb2.append(i10);
                    sb2.append("]");
                    map.put(sb2.toString(), this.f17392e.get(i10));
                }
                this.f17767el.put("trtm", String.format(Locale.CHINA, "%d", Long.valueOf(System.currentTimeMillis())));
                if (this.f17389b != 1) {
                    this.f17767el.put("qt", "cltrg");
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public synchronized void m16112b() {
            ExecutorService executorServiceM16083c;
            String strM16486d;
            String strM16486d2;
            int i10;
            try {
                if (this.f17388a) {
                    return;
                }
                int i11 = AbstractC3744f.f17762et;
                if (i11 > 4 && (i10 = this.f17390c) < i11) {
                    this.f17390c = i10 + 1;
                    return;
                }
                this.f17390c = 0;
                this.f17388a = true;
                this.f17389b = 0;
                try {
                    ArrayList<String> arrayList = this.f17392e;
                    if (arrayList == null || arrayList.size() < 1) {
                        if (this.f17392e == null) {
                            this.f17392e = new ArrayList<>();
                        }
                        this.f17389b = 0;
                        int length = 0;
                        while (true) {
                            String strM15912a = null;
                            String strM16103b = this.f17389b < 2 ? C3673z.m16103b() : null;
                            if (strM16103b == null && this.f17389b != 1 && this.f17393f) {
                                this.f17389b = 2;
                                try {
                                    strM15912a = C3657j.m15912a();
                                } catch (Exception unused) {
                                }
                            } else {
                                this.f17389b = 1;
                                strM15912a = strM16103b;
                            }
                            if (strM15912a == null) {
                                break;
                            }
                            if (!strM15912a.contains("err!")) {
                                this.f17392e.add(strM15912a);
                                length += strM15912a.length();
                                if (length >= C3736a.f17671h) {
                                    break;
                                }
                            }
                        }
                    }
                    ArrayList<String> arrayList2 = this.f17392e;
                    if (arrayList2 == null || arrayList2.size() < 1) {
                        ArrayList<String> arrayList3 = this.f17392e;
                        if (arrayList3 != null) {
                            arrayList3.clear();
                        }
                        this.f17388a = false;
                        return;
                    }
                    if (this.f17389b != 1) {
                        executorServiceM16083c = C3671x.m16081a().m16083c();
                        if (executorServiceM16083c != null) {
                            strM16486d2 = C3746h.m16486d();
                            m16458a(executorServiceM16083c, strM16486d2);
                        } else {
                            strM16486d = C3746h.m16486d();
                            m16460b(strM16486d);
                        }
                    } else {
                        executorServiceM16083c = C3671x.m16081a().m16083c();
                        if (executorServiceM16083c != null) {
                            strM16486d2 = C3742d.f17733e;
                            m16458a(executorServiceM16083c, strM16486d2);
                        } else {
                            strM16486d = C3742d.f17733e;
                            m16460b(strM16486d);
                        }
                    }
                } catch (Exception unused2) {
                    ArrayList<String> arrayList4 = this.f17392e;
                    if (arrayList4 != null) {
                        arrayList4.clear();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }

        @Override // com.baidu.location.p075e.AbstractC3744f
        /* JADX INFO: renamed from: a */
        public void mo15756a(boolean z10) {
            if (z10 && this.f17765ej != null) {
                ArrayList<String> arrayList = this.f17392e;
                if (arrayList != null) {
                    arrayList.clear();
                }
                try {
                    JSONObject jSONObject = new JSONObject(this.f17765ej);
                    if (jSONObject.has("ison") && jSONObject.getInt("ison") == 0) {
                        this.f17393f = false;
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            Map<String, Object> map = this.f17767el;
            if (map != null) {
                map.clear();
            }
            this.f17388a = false;
        }
    }

    /* JADX INFO: renamed from: e */
    private static synchronized void m16109e(String str) {
        ArrayList<String> arrayList;
        try {
            if (str.contains("err!")) {
                return;
            }
            int i10 = C3746h.f17891p;
            if (i10 == 1) {
                arrayList = f17361b;
            } else if (i10 == 2) {
                arrayList = f17362c;
            } else if (i10 != 3) {
                return;
            } else {
                arrayList = f17363d;
            }
            if (arrayList == null) {
                return;
            }
            if (arrayList.size() <= f17372m) {
                arrayList.add(str);
            }
            if (arrayList.size() >= f17372m) {
                m16095a(i10, false);
            }
            while (arrayList.size() > f17372m) {
                arrayList.remove(0);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C3673z m16093a() {
        try {
            if (f17359A == null) {
                f17359A = new C3673z();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f17359A;
    }

    /* JADX INFO: renamed from: a */
    private static String m16094a(int i10) {
        String str;
        ArrayList<String> arrayList;
        String str2 = null;
        if (i10 == 1) {
            str = f17365f;
            arrayList = f17361b;
        } else if (i10 == 2) {
            str = f17366g;
            arrayList = f17362c;
        } else {
            if (i10 == 3) {
                str = f17367h;
            } else {
                if (i10 != 4) {
                    return null;
                }
                str = f17368i;
            }
            arrayList = f17363d;
        }
        if (arrayList == null) {
            return null;
        }
        if (arrayList.size() < 1) {
            m16102a(str, arrayList);
        }
        synchronized (C3673z.class) {
            int size = arrayList.size();
            if (size > 0) {
                int i11 = size - 1;
                try {
                    String str3 = arrayList.get(i11);
                    try {
                        arrayList.remove(i11);
                    } catch (Exception unused) {
                    }
                    str2 = str3;
                } catch (Exception unused2) {
                }
            }
        }
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0035  */
    /* JADX WARN: Code duplicated, block: B:30:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0063 A[Catch: Exception -> 0x00e8, TryCatch #0 {Exception -> 0x00e8, blocks: (B:27:0x0038, B:28:0x005c, B:31:0x0063, B:33:0x0067, B:40:0x00cb, B:35:0x0098, B:42:0x00cf, B:45:0x00e4), top: B:48:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0067 A[Catch: Exception -> 0x00e8, TryCatch #0 {Exception -> 0x00e8, blocks: (B:27:0x0038, B:28:0x005c, B:31:0x0063, B:33:0x0067, B:40:0x00cb, B:35:0x0098, B:42:0x00cf, B:45:0x00e4), top: B:48:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0098 A[Catch: Exception -> 0x00e8, TryCatch #0 {Exception -> 0x00e8, blocks: (B:27:0x0038, B:28:0x005c, B:31:0x0063, B:33:0x0067, B:40:0x00cb, B:35:0x0098, B:42:0x00cf, B:45:0x00e4), top: B:48:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00cf A[EDGE_INSN: B:51:0x00cf->B:42:0x00cf BREAK  A[LOOP:0: B:28:0x005c->B:40:0x00cb], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x0067, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x0098, please report this as an issue */
    /* JADX INFO: renamed from: a */
    private static void m16095a(int i10, boolean z10) {
        String str;
        ArrayList<String> arrayList;
        File file;
        RandomAccessFile randomAccessFile;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int size;
        int i16;
        int i17;
        try {
            if (i10 != 1) {
                if (i10 == 2) {
                    str = f17366g;
                    if (z10) {
                    }
                    file = new File(str);
                    if (!file.exists()) {
                        m16107d(str);
                    }
                    randomAccessFile = new RandomAccessFile(file, "rw");
                    randomAccessFile.seek(4L);
                    i11 = randomAccessFile.readInt();
                    i12 = randomAccessFile.readInt();
                    i13 = randomAccessFile.readInt();
                    i14 = randomAccessFile.readInt();
                    i15 = randomAccessFile.readInt();
                    size = arrayList.size();
                    while (true) {
                        i16 = 0;
                        if (size <= f17371l) {
                            break;
                        }
                        if (z10) {
                            i15++;
                        }
                        if (i13 >= i11) {
                            if (!z10) {
                                i16 = 1;
                                break;
                            }
                            randomAccessFile.seek((i14 * i12) + 128);
                            byte[] bytes = (arrayList.get(0) + (char) 0).getBytes();
                            randomAccessFile.writeInt(bytes.length);
                            randomAccessFile.write(bytes, 0, bytes.length);
                            arrayList.remove(0);
                            i17 = i14 + 1;
                            if (i17 <= i13) {
                                i16 = i17;
                            }
                            i14 = i16;
                        } else {
                            randomAccessFile.seek((i12 * i13) + 128);
                            byte[] bytes2 = (arrayList.get(0) + (char) 0).getBytes();
                            randomAccessFile.writeInt(bytes2.length);
                            randomAccessFile.write(bytes2, 0, bytes2.length);
                            arrayList.remove(0);
                            i13++;
                        }
                        size--;
                    }
                    randomAccessFile.seek(12L);
                    randomAccessFile.writeInt(i13);
                    randomAccessFile.writeInt(i14);
                    randomAccessFile.writeInt(i15);
                    randomAccessFile.close();
                    if (i16 != 0 || i10 >= 4) {
                        return;
                    }
                    m16095a(i10 + 1, true);
                    return;
                }
                if (i10 == 3) {
                    str = f17367h;
                    if (z10) {
                    }
                    file = new File(str);
                    if (!file.exists()) {
                        m16107d(str);
                    }
                    randomAccessFile = new RandomAccessFile(file, "rw");
                    randomAccessFile.seek(4L);
                    i11 = randomAccessFile.readInt();
                    i12 = randomAccessFile.readInt();
                    i13 = randomAccessFile.readInt();
                    i14 = randomAccessFile.readInt();
                    i15 = randomAccessFile.readInt();
                    size = arrayList.size();
                    while (true) {
                        i16 = 0;
                        if (size <= f17371l) {
                            break;
                            break;
                        }
                        if (z10) {
                            i15++;
                        }
                        if (i13 >= i11) {
                            if (!z10) {
                                i16 = 1;
                                break;
                            }
                            randomAccessFile.seek((i14 * i12) + 128);
                            byte[] bytes3 = (arrayList.get(0) + (char) 0).getBytes();
                            randomAccessFile.writeInt(bytes3.length);
                            randomAccessFile.write(bytes3, 0, bytes3.length);
                            arrayList.remove(0);
                            i17 = i14 + 1;
                            if (i17 <= i13) {
                                i16 = i17;
                            }
                            i14 = i16;
                        } else {
                            randomAccessFile.seek((i12 * i13) + 128);
                            byte[] bytes4 = (arrayList.get(0) + (char) 0).getBytes();
                            randomAccessFile.writeInt(bytes4.length);
                            randomAccessFile.write(bytes4, 0, bytes4.length);
                            arrayList.remove(0);
                            i13++;
                        }
                        size--;
                    }
                    randomAccessFile.seek(12L);
                    randomAccessFile.writeInt(i13);
                    randomAccessFile.writeInt(i14);
                    randomAccessFile.writeInt(i15);
                    randomAccessFile.close();
                    if (i16 != 0) {
                        return;
                    } else {
                        return;
                    }
                }
                if (i10 != 4) {
                    return;
                }
                str = f17368i;
                if (!z10) {
                    return;
                }
                arrayList = f17363d;
                file = new File(str);
                if (!file.exists()) {
                    m16107d(str);
                }
                randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(4L);
                i11 = randomAccessFile.readInt();
                i12 = randomAccessFile.readInt();
                i13 = randomAccessFile.readInt();
                i14 = randomAccessFile.readInt();
                i15 = randomAccessFile.readInt();
                size = arrayList.size();
                while (true) {
                    i16 = 0;
                    if (size <= f17371l) {
                        break;
                        break;
                    }
                    if (z10) {
                        i15++;
                    }
                    if (i13 >= i11) {
                        if (!z10) {
                            i16 = 1;
                            break;
                        }
                        randomAccessFile.seek((i14 * i12) + 128);
                        byte[] bytes5 = (arrayList.get(0) + (char) 0).getBytes();
                        randomAccessFile.writeInt(bytes5.length);
                        randomAccessFile.write(bytes5, 0, bytes5.length);
                        arrayList.remove(0);
                        i17 = i14 + 1;
                        if (i17 <= i13) {
                            i16 = i17;
                        }
                        i14 = i16;
                    } else {
                        randomAccessFile.seek((i12 * i13) + 128);
                        byte[] bytes6 = (arrayList.get(0) + (char) 0).getBytes();
                        randomAccessFile.writeInt(bytes6.length);
                        randomAccessFile.write(bytes6, 0, bytes6.length);
                        arrayList.remove(0);
                        i13++;
                    }
                    size--;
                }
                randomAccessFile.seek(12L);
                randomAccessFile.writeInt(i13);
                randomAccessFile.writeInt(i14);
                randomAccessFile.writeInt(i15);
                randomAccessFile.close();
                if (i16 != 0) {
                    return;
                } else {
                    return;
                }
                arrayList = f17362c;
                file = new File(str);
                if (!file.exists()) {
                    m16107d(str);
                }
                randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(4L);
                i11 = randomAccessFile.readInt();
                i12 = randomAccessFile.readInt();
                i13 = randomAccessFile.readInt();
                i14 = randomAccessFile.readInt();
                i15 = randomAccessFile.readInt();
                size = arrayList.size();
                while (true) {
                    i16 = 0;
                    if (size <= f17371l) {
                        break;
                        break;
                    }
                    if (z10) {
                        i15++;
                    }
                    if (i13 >= i11) {
                        if (!z10) {
                            i16 = 1;
                            break;
                        }
                        randomAccessFile.seek((i14 * i12) + 128);
                        byte[] bytes7 = (arrayList.get(0) + (char) 0).getBytes();
                        randomAccessFile.writeInt(bytes7.length);
                        randomAccessFile.write(bytes7, 0, bytes7.length);
                        arrayList.remove(0);
                        i17 = i14 + 1;
                        if (i17 <= i13) {
                            i16 = i17;
                        }
                        i14 = i16;
                    } else {
                        randomAccessFile.seek((i12 * i13) + 128);
                        byte[] bytes8 = (arrayList.get(0) + (char) 0).getBytes();
                        randomAccessFile.writeInt(bytes8.length);
                        randomAccessFile.write(bytes8, 0, bytes8.length);
                        arrayList.remove(0);
                        i13++;
                    }
                    size--;
                }
                randomAccessFile.seek(12L);
                randomAccessFile.writeInt(i13);
                randomAccessFile.writeInt(i14);
                randomAccessFile.writeInt(i15);
                randomAccessFile.close();
                if (i16 != 0) {
                    return;
                } else {
                    return;
                }
            }
            str = f17365f;
            if (z10) {
                return;
            }
            randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(4L);
            i11 = randomAccessFile.readInt();
            i12 = randomAccessFile.readInt();
            i13 = randomAccessFile.readInt();
            i14 = randomAccessFile.readInt();
            i15 = randomAccessFile.readInt();
            size = arrayList.size();
            while (true) {
                i16 = 0;
                if (size <= f17371l) {
                    break;
                    break;
                }
                if (z10) {
                    i15++;
                }
                if (i13 >= i11) {
                    if (!z10) {
                        i16 = 1;
                        break;
                    }
                    randomAccessFile.seek((i14 * i12) + 128);
                    byte[] bytes9 = (arrayList.get(0) + (char) 0).getBytes();
                    randomAccessFile.writeInt(bytes9.length);
                    randomAccessFile.write(bytes9, 0, bytes9.length);
                    arrayList.remove(0);
                    i17 = i14 + 1;
                    if (i17 <= i13) {
                        i16 = i17;
                    }
                    i14 = i16;
                } else {
                    randomAccessFile.seek((i12 * i13) + 128);
                    byte[] bytes10 = (arrayList.get(0) + (char) 0).getBytes();
                    randomAccessFile.writeInt(bytes10.length);
                    randomAccessFile.write(bytes10, 0, bytes10.length);
                    arrayList.remove(0);
                    i13++;
                }
                size--;
            }
            randomAccessFile.seek(12L);
            randomAccessFile.writeInt(i13);
            randomAccessFile.writeInt(i14);
            randomAccessFile.writeInt(i15);
            randomAccessFile.close();
            if (i16 != 0) {
                return;
            } else {
                return;
            }
        } catch (Exception unused) {
            return;
        }
        arrayList = f17361b;
        file = new File(str);
        if (!file.exists()) {
            m16107d(str);
        }
    }

    /* JADX INFO: renamed from: a */
    private static synchronized int m16092a(List<String> list, int i10) {
        if (list != null && i10 <= 256) {
            if (i10 >= 0) {
                try {
                    if (f17369j == null) {
                        File file = new File(f17364e);
                        f17369j = file;
                        if (!file.exists()) {
                            f17369j = null;
                            return -2;
                        }
                    }
                    RandomAccessFile randomAccessFile = new RandomAccessFile(f17369j, "rw");
                    if (randomAccessFile.length() < 1) {
                        randomAccessFile.close();
                        return -3;
                    }
                    long j10 = i10;
                    randomAccessFile.seek(j10);
                    int i11 = randomAccessFile.readInt();
                    int i12 = randomAccessFile.readInt();
                    int i13 = randomAccessFile.readInt();
                    int i14 = randomAccessFile.readInt();
                    long j11 = randomAccessFile.readLong();
                    if (m16098a(i11, i12, i13, i14, j11)) {
                        int i15 = 1;
                        if (i12 >= 1) {
                            byte[] bArr = new byte[f17373n];
                            int i16 = f17370k;
                            while (i16 > 0 && i12 > 0) {
                                randomAccessFile.seek(((long) ((((i11 + i12) - i15) % i13) * i14)) + j11);
                                int i17 = randomAccessFile.readInt();
                                if (i17 > 0 && i17 < i14) {
                                    randomAccessFile.read(bArr, 0, i17);
                                    int i18 = i17 - 1;
                                    if (bArr[i18] == 0) {
                                        list.add(new String(bArr, 0, i18));
                                    }
                                }
                                i16--;
                                i12--;
                                i15 = 1;
                            }
                            randomAccessFile.seek(j10);
                            randomAccessFile.writeInt(i11);
                            randomAccessFile.writeInt(i12);
                            randomAccessFile.writeInt(i13);
                            randomAccessFile.writeInt(i14);
                            randomAccessFile.writeLong(j11);
                            randomAccessFile.close();
                            return f17370k - i16;
                        }
                    }
                    randomAccessFile.close();
                    return -4;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return -5;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    private static void m16097a(String str) {
        m16109e(str);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m16098a(int i10, int i11, int i12, int i13, long j10) {
        return i10 >= 0 && i10 < i12 && i11 >= 0 && i11 <= i12 && i12 >= 0 && i12 <= 1024 && i13 >= 128 && i13 <= 1024;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m16099a(Location location) {
        if (location == null) {
            return false;
        }
        Location location2 = f17382w;
        if (location2 == null || f17381v == null) {
            f17382w = location;
            return true;
        }
        double dDistanceTo = location.distanceTo(location2);
        return ((double) location.distanceTo(f17381v)) > (((((double) C3746h.f17812S) * dDistanceTo) * dDistanceTo) + (((double) C3746h.f17813T) * dDistanceTo)) + ((double) C3746h.f17814U);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m16100a(Location location, C3723k c3723k) {
        List<ScanResult> list;
        boolean z10 = false;
        if (location != null && c3723k != null && (list = c3723k.f17645a) != null && !list.isEmpty()) {
            if (c3723k.m16400a(f17384y)) {
                return false;
            }
            z10 = true;
            if (f17383x == null) {
                f17383x = location;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m16101a(Location location, boolean z10) {
        return C3716d.m16256a(f17381v, location, z10);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m16102a(String str, List<String> list) {
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(8L);
            int i10 = randomAccessFile.readInt();
            int i11 = randomAccessFile.readInt();
            int i12 = randomAccessFile.readInt();
            byte[] bArr = new byte[f17373n];
            int i13 = f17371l + 1;
            boolean z10 = false;
            while (i13 > 0 && i11 > 0) {
                if (i11 < i12) {
                    i12 = 0;
                }
                try {
                    randomAccessFile.seek(((i11 - 1) * i10) + 128);
                    int i14 = randomAccessFile.readInt();
                    if (i14 > 0 && i14 < i10) {
                        randomAccessFile.read(bArr, 0, i14);
                        int i15 = i14 - 1;
                        if (bArr[i15] == 0) {
                            list.add(0, new String(bArr, 0, i15));
                            z10 = true;
                        }
                    }
                    i13--;
                    i11--;
                } catch (Exception unused) {
                    return z10;
                }
            }
            randomAccessFile.seek(12L);
            randomAccessFile.writeInt(i11);
            randomAccessFile.writeInt(i12);
            randomAccessFile.close();
            return z10;
        } catch (Exception unused2) {
            return false;
        }
    }
}
