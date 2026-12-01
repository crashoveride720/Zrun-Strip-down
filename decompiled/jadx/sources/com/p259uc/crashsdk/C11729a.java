package com.p259uc.crashsdk;

import android.content.pm.PackageInfo;
import android.util.Log;
import android.util.SparseArray;
import com.baidu.p057b.p058a.C3531m;
import com.jieli.jl_rcsp.constant.WatchError;
import com.p259uc.crashsdk.export.LogType;
import com.p259uc.crashsdk.p260a.C11730a;
import com.p259uc.crashsdk.p260a.C11731b;
import com.p259uc.crashsdk.p260a.C11735f;
import com.p259uc.crashsdk.p260a.C11736g;
import com.p259uc.crashsdk.p260a.RunnableC11734e;
import com.qix.library.sdk.BTConstants;
import java.io.File;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.uc.crashsdk.a */
/* JADX INFO: loaded from: classes3.dex */
public class C11729a {

    /* JADX INFO: renamed from: a */
    public static String f66452a = "";

    /* JADX INFO: renamed from: b */
    public static String f66453b = "";

    /* JADX INFO: renamed from: d */
    static final /* synthetic */ boolean f66455d = true;

    /* JADX INFO: renamed from: e */
    private static final Map<String, String> f66456e = new HashMap();

    /* JADX INFO: renamed from: f */
    private static final List<String> f66457f = new ArrayList();

    /* JADX INFO: renamed from: g */
    private static String f66458g = "";

    /* JADX INFO: renamed from: h */
    private static String f66459h = null;

    /* JADX INFO: renamed from: i */
    private static int f66460i = -1;

    /* JADX INFO: renamed from: j */
    private static long f66461j = 0;

    /* JADX INFO: renamed from: k */
    private static final HashMap<String, Object[]> f66462k = new HashMap<>();

    /* JADX INFO: renamed from: l */
    private static final List<String> f66463l = new ArrayList();

    /* JADX INFO: renamed from: m */
    private static int f66464m = 0;

    /* JADX INFO: renamed from: n */
    private static int f66465n = 0;

    /* JADX INFO: renamed from: o */
    private static int f66466o = 0;

    /* JADX INFO: renamed from: p */
    private static int f66467p = 0;

    /* JADX INFO: renamed from: q */
    private static final HashMap<String, Object[]> f66468q = new HashMap<>();

    /* JADX INFO: renamed from: r */
    private static final List<String> f66469r = new ArrayList();

    /* JADX INFO: renamed from: s */
    private static int f66470s = 0;

    /* JADX INFO: renamed from: t */
    private static int f66471t = 0;

    /* JADX INFO: renamed from: u */
    private static int f66472u = 0;

    /* JADX INFO: renamed from: v */
    private static int f66473v = 0;

    /* JADX INFO: renamed from: w */
    private static int f66474w = 0;

    /* JADX INFO: renamed from: x */
    private static int f66475x = 0;

    /* JADX INFO: renamed from: y */
    private static final SparseArray<Object[]> f66476y = new SparseArray<>();

    /* JADX INFO: renamed from: z */
    private static final List<Integer> f66477z = new ArrayList();

    /* JADX INFO: renamed from: A */
    private static final HashMap<String, Object[]> f66443A = new HashMap<>();

    /* JADX INFO: renamed from: B */
    private static final List<String> f66444B = new ArrayList();

    /* JADX INFO: renamed from: C */
    private static int f66445C = 0;

    /* JADX INFO: renamed from: D */
    private static int f66446D = 0;

    /* JADX INFO: renamed from: E */
    private static int f66447E = 0;

    /* JADX INFO: renamed from: c */
    static boolean f66454c = false;

    /* JADX INFO: renamed from: F */
    private static Runnable f66448F = new RunnableC11734e(201);

    /* JADX INFO: renamed from: G */
    private static boolean f66449G = false;

    /* JADX INFO: renamed from: H */
    private static boolean f66450H = false;

    /* JADX INFO: renamed from: I */
    private static boolean f66451I = false;

    /* JADX INFO: renamed from: a */
    public static int m63931a(String str, int i10, Callable<String> callable, long j10, int i11) {
        int iRemoveType;
        int iIntValue;
        boolean z10;
        boolean z11;
        boolean z12;
        int i12;
        boolean z13;
        boolean z14 = false;
        if (str == null) {
            return 0;
        }
        HashMap<String, Object[]> map = f66468q;
        synchronized (map) {
            try {
                if (map.containsKey(str)) {
                    iIntValue = ((Integer) map.get(str)[0]).intValue();
                    iRemoveType = LogType.addType(iIntValue, i10);
                    if (iIntValue == iRemoveType) {
                        return iIntValue;
                    }
                } else {
                    iRemoveType = i10;
                    iIntValue = 0;
                }
                if (LogType.isForJava(iRemoveType) && !LogType.isForJava(iIntValue)) {
                    int i13 = f66470s;
                    if (i13 < 8) {
                        if (j10 != 0) {
                            int i14 = f66474w;
                            if (i14 < 6) {
                                f66474w = i14 + 1;
                                f66470s = i13 + 1;
                            }
                        } else if (i13 - f66474w < 6) {
                            f66470s = i13 + 1;
                        }
                    }
                    iRemoveType = LogType.removeType(iRemoveType, 16);
                }
                if (!LogType.isForNative(iRemoveType) || LogType.isForNative(iIntValue)) {
                    z10 = false;
                    z11 = false;
                } else {
                    int i15 = f66471t;
                    if (i15 >= 6) {
                        z10 = false;
                        z11 = false;
                        z13 = true;
                    } else if (j10 != 0) {
                        int i16 = f66475x;
                        if (i16 >= 4) {
                            z10 = false;
                            z11 = false;
                            z13 = true;
                        } else {
                            f66475x = i16 + 1;
                            f66471t = i15 + 1;
                            z13 = false;
                            z10 = true;
                            z11 = true;
                        }
                    } else if (i15 - f66475x >= 4) {
                        z10 = false;
                        z11 = false;
                        z13 = true;
                    } else {
                        f66471t = i15 + 1;
                        z13 = false;
                        z11 = false;
                        z10 = true;
                    }
                    if (z13) {
                        iRemoveType = LogType.removeType(iRemoveType, 1);
                    }
                }
                if (!LogType.isForANR(iRemoveType) || LogType.isForANR(iIntValue)) {
                    z12 = false;
                } else {
                    int i17 = f66473v;
                    if (i17 >= 6) {
                        iRemoveType = LogType.removeType(iRemoveType, 1048576);
                        z12 = false;
                    } else {
                        f66473v = i17 + 1;
                        z12 = true;
                    }
                }
                if (LogType.isForUnexp(iRemoveType) && !LogType.isForUnexp(iIntValue)) {
                    int i18 = f66472u;
                    if (i18 >= 6) {
                        iRemoveType = LogType.removeType(iRemoveType, 256);
                    } else {
                        f66472u = i18 + 1;
                        z14 = true;
                    }
                }
                if ((1048849 & iRemoveType) == 0) {
                    return iRemoveType;
                }
                if (iIntValue == 0) {
                    f66469r.add(str);
                }
                if (!C11739b.f66572d || (1048833 & i10) == 0) {
                    i12 = i11;
                } else {
                    i12 = i11;
                    int iNativeAddCallbackInfo = JNIBridge.nativeAddCallbackInfo(str, i10, j10, i12);
                    if (!LogType.isForNative(iNativeAddCallbackInfo)) {
                        iRemoveType = LogType.removeType(iRemoveType, 1);
                        if (z10) {
                            f66471t--;
                        }
                        if (z11) {
                            f66475x--;
                        }
                    }
                    if (!LogType.isForANR(iNativeAddCallbackInfo)) {
                        iRemoveType = LogType.removeType(iRemoveType, 1048576);
                        if (z12) {
                            f66473v--;
                        }
                    }
                    if (!LogType.isForUnexp(iNativeAddCallbackInfo)) {
                        iRemoveType = LogType.removeType(iRemoveType, 256);
                        if (z14) {
                            f66472u--;
                        }
                    }
                }
                map.put(str, new Object[]{Integer.valueOf(iRemoveType), callable, Long.valueOf(j10), Integer.valueOf(i12)});
                return iRemoveType;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006f A[Catch: all -> 0x0086, TRY_LEAVE, TryCatch #1 {all -> 0x0086, blocks: (B:20:0x0065, B:21:0x0069, B:23:0x006f), top: B:46:0x0065, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static void m63949b(OutputStream outputStream, String str, String str2, ArrayList<String> arrayList) {
        Iterator it;
        synchronized (f66443A) {
            try {
                for (String str3 : f66444B) {
                    Object[] objArr = f66443A.get(str3);
                    Integer num = (Integer) objArr[0];
                    num.intValue();
                    int iIntValue = ((Integer) objArr[1]).intValue();
                    List list = (List) objArr[2];
                    if (arrayList == null) {
                        if (LogType.isForJava(iIntValue)) {
                            try {
                                outputStream.write(String.format(Locale.US, "%s (%d/%d)\n", str3, Integer.valueOf(list.size()), num).getBytes(str));
                            } catch (Throwable th2) {
                                C11742e.m64225a(th2, outputStream);
                            }
                            try {
                                it = list.iterator();
                                while (it.hasNext()) {
                                    outputStream.write(((String) it.next()).getBytes(str));
                                    outputStream.write("\n".getBytes(str));
                                }
                            } catch (Throwable th3) {
                                C11742e.m64225a(th3, outputStream);
                            }
                            try {
                                outputStream.write("\n".getBytes(str));
                                outputStream.write(str2.getBytes(str));
                            } catch (Throwable th4) {
                                C11742e.m64225a(th4, outputStream);
                            }
                        }
                    } else if (m63943a(arrayList, str3)) {
                        outputStream.write(String.format(Locale.US, "%s (%d/%d)\n", str3, Integer.valueOf(list.size()), num).getBytes(str));
                        it = list.iterator();
                        while (it.hasNext()) {
                            outputStream.write(((String) it.next()).getBytes(str));
                            outputStream.write("\n".getBytes(str));
                        }
                        outputStream.write("\n".getBytes(str));
                        outputStream.write(str2.getBytes(str));
                    }
                }
                if (arrayList != null && C11742e.m64185F()) {
                    for (String str4 : arrayList) {
                        if (!m63943a(f66444B, str4)) {
                            C11742e.m64221a(outputStream, "CUSTOMCACHEDINFO", str4);
                        }
                    }
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static ArrayList<String> m63951c(String str) {
        if (C11736g.m64023a(str)) {
            return null;
        }
        String[] strArrSplit = str.split(";", 20);
        ArrayList<String> arrayList = new ArrayList<>();
        for (String str2 : strArrSplit) {
            if (!C11736g.m64023a(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static void m63952d() {
        StringBuilder sb2 = new StringBuilder();
        synchronized (f66456e) {
            try {
                for (String str : f66457f) {
                    String str2 = f66456e.get(str);
                    sb2.append(str);
                    sb2.append(": ");
                    if (str2 != null) {
                        sb2.append(str2);
                    }
                    sb2.append("\n");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        sb2.append(String.format(Locale.US, "(saved at %s)\n", C11742e.m64292n()));
        C11731b.m63974a(C11739b.m64149h(), sb2.toString());
    }

    /* JADX INFO: renamed from: e */
    public static void m63953e() {
        if (!f66455d && !C11739b.f66572d) {
            C3531m.m15300a();
            return;
        }
        synchronized (f66456e) {
            try {
                for (String str : f66457f) {
                    JNIBridge.nativeAddHeaderInfo(str, f66456e.get(str));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m63954f() {
        return new byte[]{BTConstants.NOTIFY_TYPE_MEITUAN, 99, 121, 60};
    }

    /* JADX INFO: renamed from: g */
    public static void m63955g() {
        if (!f66455d && !C11739b.f66572d) {
            C3531m.m15300a();
            return;
        }
        synchronized (f66462k) {
            try {
                for (String str : f66463l) {
                    Object[] objArr = f66462k.get(str);
                    int iIntValue = ((Integer) objArr[0]).intValue();
                    if ((1048833 & iIntValue) != 0) {
                        JNIBridge.nativeAddDumpFile(str, (String) objArr[1], ((Boolean) objArr[2]).booleanValue(), ((Boolean) objArr[3]).booleanValue(), iIntValue, ((Boolean) objArr[4]).booleanValue());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m63956h() {
        StringBuilder sb2 = new StringBuilder();
        synchronized (f66462k) {
            try {
                boolean z10 = true;
                for (String str : f66463l) {
                    if (LogType.isForJava(((Integer) f66462k.get(str)[0]).intValue())) {
                        if (!z10) {
                            sb2.append("`");
                        }
                        sb2.append(str);
                        z10 = false;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: i */
    public static void m63957i() {
        if (!f66455d && !C11739b.f66572d) {
            C3531m.m15300a();
            return;
        }
        synchronized (f66468q) {
            try {
                for (String str : f66469r) {
                    Object[] objArr = f66468q.get(str);
                    int iIntValue = ((Integer) objArr[0]).intValue();
                    if ((1048833 & iIntValue) != 0) {
                        JNIBridge.nativeAddCallbackInfo(str, iIntValue, ((Long) objArr[2]).longValue(), ((Integer) objArr[3]).intValue());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static String m63958j() {
        String string;
        synchronized (f66468q) {
            StringBuilder sb2 = new StringBuilder();
            List<String> list = f66469r;
            synchronized (list) {
                try {
                    boolean z10 = true;
                    for (String str : list) {
                        if (LogType.isForJava(((Integer) f66468q.get(str)[0]).intValue())) {
                            if (!z10) {
                                sb2.append("`");
                            }
                            sb2.append(str);
                            z10 = false;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            string = sb2.toString();
        }
        return string;
    }

    /* JADX INFO: renamed from: k */
    public static void m63959k() {
        if (!f66455d && !C11739b.f66572d) {
            C3531m.m15300a();
            return;
        }
        synchronized (f66443A) {
            try {
                for (String str : f66444B) {
                    Object[] objArr = f66443A.get(str);
                    int iIntValue = ((Integer) objArr[0]).intValue();
                    int iIntValue2 = ((Integer) objArr[1]).intValue();
                    List list = (List) objArr[2];
                    if ((1048577 & iIntValue2) != 0 && JNIBridge.nativeCreateCachedInfo(str, iIntValue, iIntValue2) != 0) {
                        Iterator it = list.iterator();
                        while (it.hasNext() && JNIBridge.nativeAddCachedInfo(str, (String) it.next())) {
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public static String m63960l() {
        StringBuilder sb2 = new StringBuilder();
        synchronized (f66443A) {
            try {
                boolean z10 = true;
                for (String str : f66444B) {
                    if (LogType.isForJava(((Integer) f66443A.get(str)[1]).intValue())) {
                        if (!z10) {
                            sb2.append("`");
                        }
                        sb2.append(str);
                        z10 = false;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: m */
    public static String m63961m() throws Throwable {
        if (!f66449G) {
            String strM63972a = C11731b.m63972a(C11739b.m64154m());
            f66458g = strM63972a;
            f66449G = true;
            if (strM63972a == null) {
                f66458g = "";
            }
        }
        return f66458g;
    }

    /* JADX INFO: renamed from: n */
    public static void m63962n() {
        m63964p();
        if (!f66450H) {
            f66450H = true;
            C11735f.m64004a(0, new RunnableC11734e(202));
        } else if (C11739b.f66572d) {
            JNIBridge.set(128, f66458g);
        }
    }

    /* JADX INFO: renamed from: o */
    private static boolean m63963o() {
        try {
            PackageInfo packageInfo = C11736g.m64009a().getPackageManager().getPackageInfo(f66452a, 0);
            f66459h = packageInfo.versionName;
            f66461j = packageInfo.lastUpdateTime;
            f66460i = packageInfo.versionCode;
            return true;
        } catch (Throwable th2) {
            C11736g.m64027b(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: p */
    private static void m63964p() {
        if (!f66451I && C11742e.m64228a()) {
            if (C11739b.f66572d || !C11739b.f66575g) {
                String str = String.format(Locale.US, "%s/%s/%s", C11744g.m64374U(), C11744g.m64375V(), C11744g.m64376W());
                C11730a.m63969b("crashsdk", "UUID: " + C11742e.m64298q());
                C11730a.m63969b("crashsdk", "Version: ".concat(str));
                C11730a.m63969b("crashsdk", "Process Name: " + C11742e.m64280h());
                f66451I = true;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m63950c() {
        if (f66460i == -1) {
            m63963o();
        }
        return f66460i;
    }

    /* JADX INFO: renamed from: b */
    private static StringBuilder m63948b(String str, boolean z10) {
        String strM64171a;
        StringBuilder sb2 = new StringBuilder();
        try {
            Object[] objArr = f66468q.get(str);
            try {
                if (objArr == null) {
                    strM64171a = "Unknown callback: " + str;
                } else {
                    Callable callable = (Callable) objArr[1];
                    if (callable != null) {
                        strM64171a = (String) callable.call();
                    } else {
                        strM64171a = C11741d.m64171a(str, z10);
                    }
                }
                if (strM64171a != null) {
                    sb2.append(strM64171a);
                }
            } catch (Throwable th2) {
                sb2.append("[DEBUG] Callback occurred new exception:\n");
                sb2.append(Log.getStackTraceString(th2));
            }
        } catch (Throwable th3) {
            C11736g.m64018a(th3);
        }
        try {
            if (sb2.length() == 0) {
                sb2.append("(data is null)\n");
            }
        } catch (Throwable th4) {
            C11736g.m64018a(th4);
        }
        return sb2;
    }

    /* JADX INFO: renamed from: b */
    public static int m63945b(String str, String str2) {
        int iAddType;
        int iAddType2 = 0;
        if (str == null || str2 == null) {
            return 0;
        }
        if (str2.length() > 2048) {
            str2 = str2.substring(0, 2048);
        }
        HashMap<String, Object[]> map = f66443A;
        synchronized (map) {
            try {
                Object[] objArr = map.get(str);
                if (objArr != null) {
                    int iIntValue = ((Integer) objArr[0]).intValue();
                    int iIntValue2 = ((Integer) objArr[1]).intValue();
                    List list = (List) objArr[2];
                    if (list.size() >= iIntValue) {
                        list.remove(0);
                    }
                    list.add(str2);
                    iAddType2 = LogType.isForJava(iIntValue2) ? LogType.addType(0, 16) : 0;
                    if (!C11739b.f66572d) {
                        if (LogType.isForNative(iIntValue2)) {
                            iAddType2 = LogType.addType(iAddType2, 1);
                        }
                        if (LogType.isForANR(iIntValue2)) {
                            iAddType2 = LogType.addType(iAddType2, 1048576);
                        }
                    }
                    iAddType = iAddType2;
                    iAddType2 = iIntValue2;
                } else {
                    iAddType = 0;
                }
                if (C11739b.f66572d && JNIBridge.nativeAddCachedInfo(str, str2)) {
                    if (LogType.isForNative(iAddType2)) {
                        iAddType = LogType.addType(iAddType, 1);
                    }
                    if (LogType.isForANR(iAddType2)) {
                        iAddType = LogType.addType(iAddType, 1048576);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iAddType;
    }

    /* JADX INFO: renamed from: b */
    public static long m63946b() {
        return f66461j;
    }

    /* JADX INFO: renamed from: b */
    public static String m63947b(String str) {
        StringBuilder sb2 = new StringBuilder();
        HashMap<String, Object[]> map = f66443A;
        synchronized (map) {
            try {
                Object[] objArr = map.get(str);
                Integer num = (Integer) objArr[0];
                num.intValue();
                List list = (List) objArr[2];
                sb2.append(String.format(Locale.US, "%s (%d/%d)\n", str, Integer.valueOf(list.size()), num));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    sb2.append((String) it.next());
                    sb2.append("\n");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public static void m63941a(String str, String str2) {
        Map<String, String> map = f66456e;
        synchronized (map) {
            try {
                if (!map.containsKey(str)) {
                    f66457f.add(str);
                }
                map.put(str, str2);
                if (C11739b.f66572d) {
                    JNIBridge.nativeAddHeaderInfo(str, str2);
                }
                C11742e.m64309y();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m63937a(OutputStream outputStream, String str) {
        synchronized (f66456e) {
            try {
                for (String str2 : f66457f) {
                    try {
                        StringBuilder sb2 = new StringBuilder(11);
                        sb2.append(str2);
                        sb2.append(": ");
                        String str3 = f66456e.get(str2);
                        if (str3 != null) {
                            sb2.append(str3);
                        }
                        sb2.append("\n");
                        outputStream.write(sb2.toString().getBytes(str));
                    } catch (Throwable th2) {
                        C11742e.m64225a(th2, outputStream);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m63932a(String str, String str2, boolean z10, boolean z11, int i10, boolean z12) {
        int iRemoveType;
        int iIntValue = 0;
        if (str == null || str2 == null) {
            return 0;
        }
        if (str.length() > 256) {
            C11730a.m63967a("crashsdk", "addDumpFile: description is too long!", null);
            return 0;
        }
        HashMap<String, Object[]> map = f66462k;
        synchronized (map) {
            try {
                if (map.containsKey(str)) {
                    iIntValue = ((Integer) map.get(str)[0]).intValue();
                    iRemoveType = LogType.addType(iIntValue, i10);
                } else {
                    iRemoveType = i10;
                }
                if (LogType.isForJava(iRemoveType) && !LogType.isForJava(iIntValue)) {
                    int i11 = f66464m;
                    if (i11 >= 10) {
                        iRemoveType = LogType.removeType(iRemoveType, 16);
                    } else {
                        f66464m = i11 + 1;
                    }
                }
                if (LogType.isForNative(iRemoveType) && !LogType.isForNative(iIntValue)) {
                    int i12 = f66465n;
                    if (i12 >= 10) {
                        iRemoveType = LogType.removeType(iRemoveType, 1);
                    } else {
                        f66465n = i12 + 1;
                    }
                }
                if (LogType.isForUnexp(iRemoveType) && !LogType.isForUnexp(iIntValue)) {
                    int i13 = f66466o;
                    if (i13 >= 10) {
                        iRemoveType = LogType.removeType(iRemoveType, 256);
                    } else {
                        f66466o = i13 + 1;
                    }
                }
                if (LogType.isForANR(iRemoveType) && !LogType.isForANR(iIntValue)) {
                    int i14 = f66467p;
                    if (i14 >= 10) {
                        iRemoveType = LogType.removeType(iRemoveType, 1048576);
                    } else {
                        f66467p = i14 + 1;
                    }
                }
                if ((1048849 & iRemoveType) == 0) {
                    return iRemoveType;
                }
                if (iIntValue == 0) {
                    f66463l.add(str);
                }
                if (C11739b.f66572d && (1048833 & i10) != 0) {
                    int iNativeAddDumpFile = JNIBridge.nativeAddDumpFile(str, str2, z10, z11, i10, z12);
                    if (!LogType.isForNative(iNativeAddDumpFile)) {
                        iRemoveType = LogType.removeType(iRemoveType, 1);
                    }
                    if (!LogType.isForUnexp(iNativeAddDumpFile)) {
                        iRemoveType = LogType.removeType(iRemoveType, 256);
                    }
                    if (!LogType.isForANR(iNativeAddDumpFile)) {
                        iRemoveType = LogType.removeType(iRemoveType, 1048576);
                    }
                }
                map.put(str, new Object[]{Integer.valueOf(iRemoveType), str2, Boolean.valueOf(z10), Boolean.valueOf(z11), Boolean.valueOf(z12)});
                return iRemoveType;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0055 A[Catch: all -> 0x003e, TRY_LEAVE, TryCatch #3 {all -> 0x003e, blocks: (B:12:0x0025, B:14:0x002f, B:22:0x004a, B:24:0x0055, B:19:0x0043), top: B:78:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0073  */
    /* JADX WARN: Code duplicated, block: B:33:0x007a  */
    /* JADX WARN: Code duplicated, block: B:34:0x007c  */
    /* JADX WARN: Code duplicated, block: B:44:0x00af  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b2 A[Catch: all -> 0x00ac, TryCatch #2 {all -> 0x00ac, blocks: (B:36:0x0080, B:38:0x009c, B:40:0x00a4, B:46:0x00b2, B:47:0x00b6, B:48:0x00b8), top: B:76:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00b8 A[Catch: all -> 0x00ac, TRY_LEAVE, TryCatch #2 {all -> 0x00ac, blocks: (B:36:0x0080, B:38:0x009c, B:40:0x00a4, B:46:0x00b2, B:47:0x00b6, B:48:0x00b8), top: B:76:0x0080 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0055, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public static void m63940a(OutputStream outputStream, String str, ArrayList<String> arrayList) {
        int i10;
        int iMin;
        boolean zBooleanValue;
        String str2;
        boolean zBooleanValue2;
        String str3;
        int iM64238b;
        boolean z10 = arrayList == null;
        boolean zM64185F = C11742e.m64185F();
        synchronized (f66462k) {
            try {
                int i11 = 0;
                for (String str4 : f66463l) {
                    try {
                        Object[] objArr = f66462k.get(str4);
                        if (arrayList == null) {
                            if (LogType.isForJava(((Integer) objArr[0]).intValue())) {
                                if (((Boolean) objArr[3]).booleanValue()) {
                                    try {
                                        outputStream.write((str4 + "\n").getBytes(str));
                                    } catch (Throwable th2) {
                                        th = th2;
                                        C11742e.m64225a(th, outputStream);
                                    }
                                }
                                if (i11 > 153600) {
                                    i10 = 153600;
                                } else {
                                    i10 = i11;
                                }
                                try {
                                    iMin = Math.min(WatchError.ERR_NETWORK_OTA_UNKNOWN, 153600 - i10);
                                    zBooleanValue = ((Boolean) objArr[2]).booleanValue();
                                    str2 = (String) objArr[1];
                                    zBooleanValue2 = ((Boolean) objArr[4]).booleanValue();
                                    if (zM64185F || str2.startsWith("/proc/")) {
                                        str3 = str2;
                                        if (zBooleanValue) {
                                            iM64238b = C11742e.m64206a(outputStream, str3, iMin);
                                        } else {
                                            iM64238b = C11742e.m64238b(outputStream, str3, iMin);
                                        }
                                        i10 += iM64238b;
                                    } else {
                                        str3 = str2;
                                        C11742e.m64222a(outputStream, "FILE", str3, iMin, zBooleanValue, zBooleanValue2);
                                    }
                                    i11 = i10;
                                    if (!zBooleanValue2 && z10 && !zM64185F) {
                                        File file = new File(str3);
                                        if (file.exists()) {
                                            file.delete();
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    i11 = i10;
                                    C11742e.m64225a(th, outputStream);
                                }
                            }
                        } else if (m63943a(arrayList, str4)) {
                            if (((Boolean) objArr[3]).booleanValue()) {
                                outputStream.write((str4 + "\n").getBytes(str));
                            }
                            if (i11 > 153600) {
                                i10 = 153600;
                            } else {
                                i10 = i11;
                            }
                            iMin = Math.min(WatchError.ERR_NETWORK_OTA_UNKNOWN, 153600 - i10);
                            zBooleanValue = ((Boolean) objArr[2]).booleanValue();
                            str2 = (String) objArr[1];
                            zBooleanValue2 = ((Boolean) objArr[4]).booleanValue();
                            if (zM64185F) {
                                str3 = str2;
                                if (zBooleanValue) {
                                    iM64238b = C11742e.m64206a(outputStream, str3, iMin);
                                } else {
                                    iM64238b = C11742e.m64238b(outputStream, str3, iMin);
                                }
                                i10 += iM64238b;
                            } else {
                                str3 = str2;
                                if (zBooleanValue) {
                                    iM64238b = C11742e.m64206a(outputStream, str3, iMin);
                                } else {
                                    iM64238b = C11742e.m64238b(outputStream, str3, iMin);
                                }
                                i10 += iM64238b;
                            }
                            i11 = i10;
                            if (!zBooleanValue2) {
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                if (arrayList != null && zM64185F) {
                    for (String str5 : arrayList) {
                        if (!m63943a(f66463l, str5)) {
                            C11742e.m64221a(outputStream, "CUSTOMDUMPFILE", str5);
                        }
                    }
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m63934a(String str) {
        HashMap<String, Object[]> map = f66462k;
        synchronized (map) {
            try {
                Object[] objArr = map.get(str);
                if (objArr == null) {
                    return null;
                }
                return String.format(Locale.US, "%s%s%d%d", (String) objArr[1], "`", Integer.valueOf(((Boolean) objArr[2]).booleanValue() ? 1 : 0), Integer.valueOf(((Boolean) objArr[3]).booleanValue() ? 1 : 0));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m63943a(List<String> list, String str) {
        if (C11736g.m64023a(str)) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static String m63933a() {
        String str = f66459h;
        if (str != null) {
            return str;
        }
        if (m63963o()) {
            return f66459h;
        }
        return "";
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005f A[Catch: all -> 0x002f, TryCatch #2 {all -> 0x002f, blocks: (B:8:0x0015, B:10:0x0028, B:18:0x0038, B:20:0x005f, B:23:0x0077, B:25:0x007d, B:26:0x0085, B:21:0x006d, B:15:0x0031), top: B:52:0x0015, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x006d A[Catch: all -> 0x002f, TryCatch #2 {all -> 0x002f, blocks: (B:8:0x0015, B:10:0x0028, B:18:0x0038, B:20:0x005f, B:23:0x0077, B:25:0x007d, B:26:0x0085, B:21:0x006d, B:15:0x0031), top: B:52:0x0015, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0085 A[Catch: all -> 0x002f, TRY_LEAVE, TryCatch #2 {all -> 0x002f, blocks: (B:8:0x0015, B:10:0x0028, B:18:0x0038, B:20:0x005f, B:23:0x0077, B:25:0x007d, B:26:0x0085, B:21:0x006d, B:15:0x0031), top: B:52:0x0015, outer: #1 }] */
    /* JADX INFO: renamed from: a */
    public static void m63939a(OutputStream outputStream, String str, String str2, ArrayList<String> arrayList) {
        long jLongValue;
        String string;
        synchronized (f66468q) {
            try {
                for (String str3 : f66469r) {
                    try {
                        Object[] objArr = f66468q.get(str3);
                        int iIntValue = ((Integer) objArr[0]).intValue();
                        if (arrayList == null) {
                            if (LogType.isForJava(iIntValue)) {
                                outputStream.write((str3 + "\n").getBytes(str));
                                jLongValue = ((Long) objArr[2]).longValue();
                                if (jLongValue != 0) {
                                    string = JNIBridge.nativeGetCallbackInfo(str3, jLongValue, ((Integer) objArr[3]).intValue(), false);
                                } else {
                                    string = m63948b(str3, false).toString();
                                }
                                if (string == null && string.length() > 0) {
                                    outputStream.write(string.getBytes(str));
                                } else {
                                    outputStream.write("(data is null)\n".getBytes(str));
                                }
                                try {
                                    outputStream.write("\n".getBytes(str));
                                    outputStream.write(str2.getBytes(str));
                                } catch (Throwable th2) {
                                    C11742e.m64225a(th2, outputStream);
                                }
                            }
                        } else if (m63943a(arrayList, str3)) {
                            outputStream.write((str3 + "\n").getBytes(str));
                            jLongValue = ((Long) objArr[2]).longValue();
                            if (jLongValue != 0) {
                                string = JNIBridge.nativeGetCallbackInfo(str3, jLongValue, ((Integer) objArr[3]).intValue(), false);
                            } else {
                                string = m63948b(str3, false).toString();
                            }
                            if (string == null) {
                                outputStream.write("(data is null)\n".getBytes(str));
                            } else {
                                outputStream.write("(data is null)\n".getBytes(str));
                            }
                            outputStream.write("\n".getBytes(str));
                            outputStream.write(str2.getBytes(str));
                        }
                    } catch (Throwable th3) {
                        C11742e.m64225a(th3, outputStream);
                    }
                }
                if (arrayList != null && C11742e.m64185F()) {
                    for (String str4 : arrayList) {
                        if (!m63943a(f66469r, str4)) {
                            C11742e.m64221a(outputStream, "CUSTOMCALLBACKINFO", str4);
                        }
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m63935a(String str, boolean z10) {
        String string;
        HashMap<String, Object[]> map = f66468q;
        synchronized (map) {
            try {
                Object[] objArr = map.get(str);
                long jLongValue = ((Long) objArr[2]).longValue();
                if (jLongValue != 0) {
                    string = JNIBridge.nativeGetCallbackInfo(str, jLongValue, ((Integer) objArr[3]).intValue(), z10);
                } else {
                    string = m63948b(str, z10).toString();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return string;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m63942a(String str, Thread thread) {
        if (thread == null) {
            return false;
        }
        SparseArray<Object[]> sparseArray = f66476y;
        synchronized (sparseArray) {
            try {
                int id2 = (int) thread.getId();
                if (sparseArray.get(id2) == null) {
                    f66477z.add(Integer.valueOf(id2));
                }
                sparseArray.put(id2, new Object[]{new WeakReference(thread), str});
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0081  */
    /* JADX WARN: Code duplicated, block: B:32:0x0086  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b8 A[Catch: all -> 0x00c2, TryCatch #1 {all -> 0x00c2, blocks: (B:36:0x00b1, B:38:0x00b8, B:41:0x00c4, B:43:0x00c8, B:45:0x00cc, B:46:0x00d5), top: B:61:0x00b1, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c8 A[Catch: all -> 0x00c2, TryCatch #1 {all -> 0x00c2, blocks: (B:36:0x00b1, B:38:0x00b8, B:41:0x00c4, B:43:0x00c8, B:45:0x00cc, B:46:0x00d5), top: B:61:0x00b1, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00cc A[Catch: all -> 0x00c2, TryCatch #1 {all -> 0x00c2, blocks: (B:36:0x00b1, B:38:0x00b8, B:41:0x00c4, B:43:0x00c8, B:45:0x00cc, B:46:0x00d5), top: B:61:0x00b1, outer: #6 }] */
    /* JADX INFO: renamed from: a */
    public static void m63938a(OutputStream outputStream, String str, String str2) {
        Thread thread;
        StackTraceElement[] stackTrace;
        int length;
        int i10;
        String str3;
        synchronized (f66476y) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                for (Integer num : f66477z) {
                    int iIntValue = num.intValue();
                    String str4 = null;
                    boolean z10 = true;
                    try {
                        Object[] objArr = f66476y.get(iIntValue);
                        if (objArr != null) {
                            thread = (Thread) ((WeakReference) objArr[0]).get();
                            try {
                                String str5 = (String) objArr[1];
                                if (thread == null) {
                                    try {
                                        C11730a.m63968b("Thread (" + str5 + ", " + iIntValue + ") has exited!");
                                    } catch (Throwable th2) {
                                        th = th2;
                                        str4 = str5;
                                        C11742e.m64225a(th, outputStream);
                                        str5 = str4;
                                        try {
                                            Locale locale = Locale.US;
                                            outputStream.write(String.format(locale, "Thread Name: '%s'\n", str5).getBytes(str));
                                            if (thread.isDaemon()) {
                                                str3 = " daemon";
                                            } else {
                                                str3 = "";
                                            }
                                            outputStream.write(String.format(locale, "\"%s\"%s prio=%d tid=%d %s\n", thread.getName(), str3, Integer.valueOf(thread.getPriority()), num, thread.getState().toString()).getBytes(str));
                                        } catch (Throwable th3) {
                                            C11742e.m64225a(th3, outputStream);
                                        }
                                        try {
                                            stackTrace = thread.getStackTrace();
                                            if (stackTrace.length == 0) {
                                                outputStream.write("  (no stack frames)".getBytes(str));
                                            }
                                            length = stackTrace.length;
                                            i10 = 0;
                                            while (i10 < length) {
                                                StackTraceElement stackTraceElement = stackTrace[i10];
                                                if (!z10) {
                                                    outputStream.write("\n".getBytes(str));
                                                }
                                                outputStream.write(String.format(Locale.US, "  at %s", stackTraceElement.toString()).getBytes(str));
                                                i10++;
                                                z10 = false;
                                            }
                                        } catch (Throwable th4) {
                                            C11742e.m64225a(th4, outputStream);
                                        }
                                        try {
                                            outputStream.write("\n".getBytes(str));
                                            outputStream.write(str2.getBytes(str));
                                        } catch (Throwable th5) {
                                            C11742e.m64225a(th5, outputStream);
                                        }
                                    }
                                } else if (threadCurrentThread != thread) {
                                    Locale locale2 = Locale.US;
                                    outputStream.write(String.format(locale2, "Thread Name: '%s'\n", str5).getBytes(str));
                                    if (thread.isDaemon()) {
                                        str3 = " daemon";
                                    } else {
                                        str3 = "";
                                    }
                                    outputStream.write(String.format(locale2, "\"%s\"%s prio=%d tid=%d %s\n", thread.getName(), str3, Integer.valueOf(thread.getPriority()), num, thread.getState().toString()).getBytes(str));
                                    stackTrace = thread.getStackTrace();
                                    if (stackTrace.length == 0) {
                                        outputStream.write("  (no stack frames)".getBytes(str));
                                    }
                                    length = stackTrace.length;
                                    i10 = 0;
                                    while (i10 < length) {
                                        StackTraceElement stackTraceElement2 = stackTrace[i10];
                                        if (!z10) {
                                            outputStream.write("\n".getBytes(str));
                                        }
                                        outputStream.write(String.format(Locale.US, "  at %s", stackTraceElement2.toString()).getBytes(str));
                                        i10++;
                                        z10 = false;
                                    }
                                    outputStream.write("\n".getBytes(str));
                                    outputStream.write(str2.getBytes(str));
                                }
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        thread = null;
                    }
                }
            } catch (Throwable th8) {
                throw th8;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m63930a(String str, int i10, int i11) {
        int iRemoveType;
        int iIntValue = 0;
        if (str == null || i10 <= 0) {
            return 0;
        }
        if (i10 > 1500) {
            C11730a.m63967a("crashsdk", "createCachedInfo: capacity is too large!", null);
            return 0;
        }
        HashMap<String, Object[]> map = f66443A;
        synchronized (map) {
            try {
                if (map.containsKey(str)) {
                    iIntValue = ((Integer) map.get(str)[1]).intValue();
                    iRemoveType = LogType.addType(iIntValue, i11);
                } else {
                    iRemoveType = i11;
                }
                if (LogType.isForJava(iRemoveType) && !LogType.isForJava(iIntValue)) {
                    int i12 = f66445C;
                    if (i12 >= 8) {
                        iRemoveType = LogType.removeType(iRemoveType, 16);
                    } else {
                        f66445C = i12 + 1;
                    }
                }
                if (LogType.isForNative(iRemoveType) && !LogType.isForNative(iIntValue)) {
                    int i13 = f66446D;
                    if (i13 >= 8) {
                        iRemoveType = LogType.removeType(iRemoveType, 1);
                    } else {
                        f66446D = i13 + 1;
                    }
                }
                if (LogType.isForANR(iRemoveType) && !LogType.isForANR(iIntValue)) {
                    int i14 = f66447E;
                    if (i14 >= 8) {
                        iRemoveType = LogType.removeType(iRemoveType, 1048576);
                    } else {
                        f66447E = i14 + 1;
                    }
                }
                if ((1048849 & iRemoveType) == 0) {
                    return iRemoveType;
                }
                if (iIntValue == 0) {
                    f66444B.add(str);
                }
                if (C11739b.f66572d && (i11 & 1048577) != 0) {
                    int iNativeCreateCachedInfo = JNIBridge.nativeCreateCachedInfo(str, i10, iRemoveType);
                    if (!LogType.isForNative(iNativeCreateCachedInfo)) {
                        iRemoveType = LogType.removeType(iRemoveType, 1);
                    }
                    if (!LogType.isForANR(iNativeCreateCachedInfo)) {
                        iRemoveType = LogType.removeType(iRemoveType, 1048576);
                    }
                }
                map.put(str, new Object[]{Integer.valueOf(i10), Integer.valueOf(iRemoveType), new ArrayList()});
                return iRemoveType;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX INFO: renamed from: a */
    public static int m63929a(int i10, String str) {
        ?? r10;
        if (C11736g.m64023a(str)) {
            str = Thread.currentThread().getName();
        }
        if (!LogType.isForNative(i10) && !LogType.isForANR(i10)) {
            r10 = 0;
        } else if (C11739b.f66572d) {
            synchronized (f66476y) {
                JNIBridge.nativeCmd(4, i10, str, null);
            }
            boolean zIsForNative = LogType.isForNative(i10);
            r10 = zIsForNative;
            if (LogType.isForANR(i10)) {
                r10 = (zIsForNative ? 1 : 0) | 1048576;
            }
        } else {
            C11730a.m63967a("crashsdk", "crashsdk so has not loaded!", null);
            r10 = 0;
        }
        if (!LogType.isForJava(i10)) {
            return r10;
        }
        m63942a(str, Thread.currentThread());
        return r10 | 16;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m63944a(boolean z10) {
        int iM64361H;
        if (!C11739b.f66571c) {
            C11730a.m63966a("crashsdk", "Unexp log not enabled, skip update unexp info!");
            return false;
        }
        if (C11742e.m64185F() || C11739b.m64106L()) {
            return false;
        }
        if (z10) {
            C11735f.m64003a(f66448F);
            iM64361H = 0;
        } else {
            if (!C11739b.m64096B()) {
                C11730a.m63966a("crashsdk", "Stop update unexp info in background!");
                return false;
            }
            if (C11744g.m64361H() <= 0) {
                return false;
            }
            if (C11735f.m64007b(f66448F)) {
                return true;
            }
            iM64361H = C11744g.m64361H() * 1000;
        }
        C11735f.m64005a(0, f66448F, iM64361H);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static void m63936a(int i10) {
        if (i10 == 201) {
            C11730a.m63966a("crashsdk", "Begin update info ...");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (C11739b.f66572d && f66454c) {
                JNIBridge.nativeCmd(11, C11744g.m64361H(), String.valueOf(C11744g.m64362I()), null);
            }
            C11730a.m63966a("crashsdk", "Update info took " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
            m63944a(false);
            return;
        }
        if (i10 != 202) {
            if (f66455d) {
                return;
            }
            C3531m.m15300a();
            return;
        }
        m63964p();
        Locale locale = Locale.US;
        String str = String.format(locale, "%s/%s/%s", C11744g.m64374U(), C11744g.m64375V(), C11744g.m64376W());
        f66458g = m63961m();
        if (C11739b.f66572d) {
            JNIBridge.set(128, f66458g);
        }
        boolean zEquals = str.equals(f66458g);
        if (!zEquals) {
            C11731b.m63974a(C11739b.m64154m(), str);
        }
        if (zEquals || !C11744g.m64416v()) {
            return;
        }
        C11730a.m63966a("crashsdk", String.format(locale, "Is new version ('%s' -> '%s'), deleting old stats data!", f66458g, str));
        C11739b.m64163v();
    }
}
