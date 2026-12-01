package com.p259uc.crashsdk;

import android.util.SparseArray;
import com.baidu.p057b.p058a.C3531m;
import com.p259uc.crashsdk.export.CrashStatKey;
import com.p259uc.crashsdk.p260a.C11730a;
import com.p259uc.crashsdk.p260a.C11735f;
import com.p259uc.crashsdk.p260a.C11736g;
import com.p259uc.crashsdk.p260a.C11737h;
import com.p259uc.crashsdk.p260a.RunnableC11734e;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.uc.crashsdk.f */
/* JADX INFO: loaded from: classes3.dex */
public class C11743f {

    /* JADX INFO: renamed from: a */
    static final /* synthetic */ boolean f66679a = true;

    /* JADX INFO: renamed from: b */
    private static final Object f66680b = new Object();

    /* JADX INFO: renamed from: c */
    private static final SparseArray<String> f66681c = new SparseArray<>();

    /* JADX INFO: renamed from: d */
    private static final Object f66682d = new Object();

    /* JADX INFO: renamed from: e */
    private static boolean f66683e = false;

    /* JADX INFO: renamed from: a */
    public static boolean m64333a(int i10, Object[] objArr) {
        switch (i10) {
            case 751:
                if (f66679a || objArr != null) {
                    return m64342b(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue());
                }
                C3531m.m15300a();
                return false;
            case 752:
                if (f66679a || objArr != null) {
                    return m64343b((String) objArr[0]);
                }
                C3531m.m15300a();
                return false;
            case 753:
                if (!f66679a && objArr == null) {
                    C3531m.m15300a();
                    return false;
                }
                File file = new File((String) objArr[0]);
                if (!file.exists()) {
                    return false;
                }
                file.delete();
                return true;
            case 754:
                if (f66679a || objArr != null) {
                    m64341b((String) objArr[0], (HashMap) objArr[1], (String) objArr[2]);
                    return true;
                }
                C3531m.m15300a();
                return false;
            case 755:
                if (f66679a || objArr != null) {
                    return m64349d((String) objArr[0]);
                }
                C3531m.m15300a();
                return false;
            case 756:
                if (!f66679a && objArr == null) {
                    C3531m.m15300a();
                    return false;
                }
                File file2 = new File((String) objArr[0]);
                if (!file2.exists()) {
                    return false;
                }
                file2.delete();
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m64343b(String str) throws Throwable {
        boolean z10;
        File file = new File(str);
        StringBuffer stringBufferM64328a = m64328a(file);
        if (C11736g.m64024a(stringBufferM64328a)) {
            return false;
        }
        String strM64327a = m64327a(stringBufferM64328a);
        StringBuffer stringBuffer = null;
        if (strM64327a == null || strM64327a.length() <= 0) {
            C11730a.m63967a("crashsdk", "reportCrashStatImpl: process name is invalid", null);
            return false;
        }
        SparseArray<String> sparseArrayM64351e = m64351e();
        HashMap map = new HashMap();
        boolean zM64369P = C11744g.m64369P();
        if (zM64369P) {
            stringBuffer = new StringBuffer();
            stringBuffer.append("reportCrashStatImpl: processName: ");
            stringBuffer.append(strM64327a.concat("\n"));
        }
        boolean z11 = false;
        for (int i10 = 0; i10 < sparseArrayM64351e.size(); i10++) {
            try {
                int iKeyAt = sparseArrayM64351e.keyAt(i10);
                String str2 = sparseArrayM64351e.get(iKeyAt);
                int iM64325a = m64325a(stringBufferM64328a, str2);
                if (iM64325a > 0) {
                    if (zM64369P) {
                        z10 = true;
                        stringBuffer.append("name: ");
                        stringBuffer.append(str2);
                        stringBuffer.append(", key: ");
                        stringBuffer.append(iKeyAt);
                        stringBuffer.append(", count: ");
                        stringBuffer.append(iM64325a);
                        stringBuffer.append("\n");
                    } else {
                        z10 = true;
                    }
                    C11737h.m64054a(strM64327a, iKeyAt, iM64325a);
                    map.put(str2, Integer.valueOf(iM64325a));
                    m64332a(stringBufferM64328a, str2, 0);
                    z11 = z10;
                }
            } catch (Throwable th2) {
                if (z11) {
                    m64334a(file, stringBufferM64328a);
                    if (map.size() > 0) {
                        m64331a(strM64327a, (HashMap<String, Integer>) map, C11739b.m64123a(str));
                    }
                }
                throw th2;
            }
        }
        if (zM64369P) {
            C11730a.m63965a(stringBuffer.toString());
        }
        if (z11) {
            m64334a(file, stringBufferM64328a);
            if (map.size() > 0) {
                m64331a(strM64327a, (HashMap<String, Integer>) map, C11739b.m64123a(str));
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static void m64346c(boolean z10) {
        if (C11744g.m64371R() && !C11739b.m64106L()) {
            C11742e.m64285j();
            if (!C11737h.m64075e()) {
                C11737h.m64058a(z10);
            }
            if (C11739b.m64100F()) {
                m64348d(z10);
                m64337a(C11739b.m64139c(), z10);
                C11737h.m64066b(z10);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static boolean m64349d(String str) throws Throwable {
        if (!f66679a && str == null) {
            C3531m.m15300a();
            return false;
        }
        File file = new File(str);
        StringBuffer stringBufferM64328a = m64328a(file);
        if (C11736g.m64024a(stringBufferM64328a)) {
            return false;
        }
        String strM64327a = m64327a(stringBufferM64328a);
        StringBuffer stringBuffer = null;
        if (strM64327a == null || strM64327a.length() <= 0) {
            C11730a.m63967a("crashsdk", "notifyStatsDetailImpl: process name is invalid", null);
            return false;
        }
        SparseArray<String> sparseArrayM64351e = m64351e();
        boolean zM64369P = C11744g.m64369P();
        if (zM64369P) {
            stringBuffer = new StringBuffer();
            stringBuffer.append("notifyStatsDetailImpl: processName: ");
            stringBuffer.append(strM64327a.concat("\n"));
        }
        boolean z10 = false;
        for (int i10 = 0; i10 < sparseArrayM64351e.size(); i10++) {
            try {
                int iKeyAt = sparseArrayM64351e.keyAt(i10);
                String str2 = sparseArrayM64351e.get(iKeyAt);
                int iM64325a = m64325a(stringBufferM64328a, str2);
                if (iM64325a > 0) {
                    if (zM64369P) {
                        stringBuffer.append("name: ");
                        stringBuffer.append(str2);
                        stringBuffer.append(", key: ");
                        stringBuffer.append(iKeyAt);
                        stringBuffer.append(", count: ");
                        stringBuffer.append(iM64325a);
                        stringBuffer.append("\n");
                    }
                    C11741d.m64173a(strM64327a, iKeyAt, iM64325a);
                    m64332a(stringBufferM64328a, str2, 0);
                    z10 = true;
                }
            } catch (Throwable th2) {
                if (z10) {
                    m64334a(file, stringBufferM64328a);
                }
                throw th2;
            }
        }
        if (zM64369P) {
            C11730a.m63965a(stringBuffer.toString());
        }
        if (z10) {
            C11741d.m64173a(strM64327a, CrashStatKey.STATS_REPORT_FINISHED, 0);
        }
        if (z10) {
            m64334a(file, stringBufferM64328a);
        }
        return z10;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m64352e(String str) {
        if (!C11736g.m64023a(str) && new File(str).exists()) {
            return m64336a(str, new RunnableC11734e(756, new Object[]{str}));
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    private static void m64353f() {
        SparseArray<String> sparseArray = f66681c;
        synchronized (sparseArray) {
            try {
                if (sparseArray.size() != 0) {
                    return;
                }
                sparseArray.put(100, "start_pv");
                sparseArray.put(102, "start_hpv");
                sparseArray.put(1, "all_all");
                sparseArray.put(2, "all_fg");
                sparseArray.put(101, "all_bg");
                sparseArray.put(3, "java_fg");
                sparseArray.put(4, "java_bg");
                sparseArray.put(7, "native_fg");
                sparseArray.put(8, "native_bg");
                sparseArray.put(27, "native_anr_fg");
                sparseArray.put(28, "native_anr_bg");
                sparseArray.put(9, "native_ok");
                sparseArray.put(10, "unexp_anr");
                sparseArray.put(29, "unexp_lowmem");
                sparseArray.put(30, "unexp_killed");
                sparseArray.put(31, "unexp_exit");
                sparseArray.put(32, "unexp_restart");
                sparseArray.put(11, "unexp_fg");
                sparseArray.put(12, "unexp_bg");
                sparseArray.put(40, "anr_fg");
                sparseArray.put(41, "anr_bg");
                sparseArray.put(42, "anr_cr_fg");
                sparseArray.put(43, "anr_cr_bg");
                sparseArray.put(13, "log_up_succ");
                sparseArray.put(14, "log_up_fail");
                sparseArray.put(15, "log_empty");
                sparseArray.put(200, "log_tmp");
                sparseArray.put(16, "log_abd_all");
                sparseArray.put(22, "log_abd_builtin");
                sparseArray.put(23, "log_abd_custom");
                sparseArray.put(17, "log_large");
                sparseArray.put(18, "log_up_all");
                sparseArray.put(19, "log_up_bytes");
                sparseArray.put(20, "log_up_crash");
                sparseArray.put(21, "log_up_custom");
                sparseArray.put(24, "log_zipped");
                sparseArray.put(201, "log_enced");
                sparseArray.put(25, "log_renamed");
                sparseArray.put(26, "log_safe_skip");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private static SparseArray<String> m64351e() {
        SparseArray<String> sparseArrayClone;
        m64353f();
        SparseArray<String> sparseArray = f66681c;
        synchronized (sparseArray) {
            sparseArrayClone = sparseArray.clone();
        }
        return sparseArrayClone;
    }

    /* JADX INFO: renamed from: c */
    private static String m64344c(int i10) {
        String str;
        m64353f();
        SparseArray<String> sparseArray = f66681c;
        synchronized (sparseArray) {
            str = sparseArray.get(i10);
        }
        return str;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m64347c(String str) {
        if (!C11736g.m64023a(str) && new File(str).exists()) {
            return m64336a(str, new RunnableC11734e(755, new Object[]{str}));
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static void m64345c() {
        C11735f.m64005a(1, new RunnableC11734e(700), 3000L);
    }

    /* JADX INFO: renamed from: a */
    public static void m64330a(int i10, int i11) {
        if (i11 == 0) {
            C11730a.m63968b("Add stat for type " + i10 + " with count 0!");
            return;
        }
        m64336a(C11739b.m64139c(), new RunnableC11734e(751, new Object[]{Integer.valueOf(i10), Integer.valueOf(i11)}));
    }

    /* JADX INFO: renamed from: d */
    private static char[] m64350d() {
        char[] cArr = null;
        int i10 = 1024;
        while (cArr == null && i10 > 0) {
            try {
                cArr = new char[i10];
            } catch (Throwable unused) {
                i10 /= 2;
                if (i10 < 512) {
                    return cArr;
                }
            }
        }
        return cArr;
    }

    /* JADX INFO: renamed from: d */
    public static void m64348d(boolean z10) {
        if (f66683e) {
            return;
        }
        synchronized (f66682d) {
            try {
                if (f66683e) {
                    return;
                }
                if (C11737h.m64061a(z10, "crash detail")) {
                    return;
                }
                if (C11739b.m64160s()) {
                    m64330a(2, 1);
                    if (C11739b.m64159r()) {
                        m64330a(42, 1);
                    }
                } else {
                    if (C11739b.m64161t()) {
                        m64330a(101, 1);
                        if (C11739b.m64159r()) {
                            m64330a(43, 1);
                        }
                    }
                    m64330a(100, 1);
                    f66683e = true;
                }
                m64330a(1, 1);
                m64330a(100, 1);
                f66683e = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static StringBuffer m64328a(File file) throws Throwable {
        FileReader fileReader = null;
        if (!file.exists()) {
            return null;
        }
        char[] cArrM64350d = m64350d();
        if (cArrM64350d == null) {
            C11730a.m63967a("crashsdk", "readCrashStatData alloc buffer failed!", null);
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            try {
                FileReader fileReader2 = new FileReader(file);
                try {
                    int i10 = fileReader2.read(cArrM64350d);
                    if (i10 > 0) {
                        stringBuffer.append(cArrM64350d, 0, i10);
                    }
                    C11736g.m64016a(fileReader2);
                    return stringBuffer;
                } catch (Exception e10) {
                    e = e10;
                    fileReader = fileReader2;
                    C11736g.m64018a(e);
                    C11736g.m64016a(fileReader);
                    return stringBuffer;
                } catch (Throwable th2) {
                    th = th2;
                    fileReader = fileReader2;
                    C11736g.m64016a(fileReader);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m64327a(StringBuffer stringBuffer) {
        if (stringBuffer == null) {
            return null;
        }
        int iIndexOf = stringBuffer.indexOf("[");
        if (iIndexOf < 0) {
            C11730a.m63967a("crashsdk", "getProcessName: Can not found process name start!", null);
            return null;
        }
        int i10 = iIndexOf + 1;
        int iIndexOf2 = stringBuffer.indexOf("]", i10);
        if (iIndexOf2 < 0) {
            C11730a.m63967a("crashsdk", "getProcessName: Can not found process name end!", null);
            return null;
        }
        String strSubstring = stringBuffer.substring(i10, iIndexOf2);
        if (strSubstring.length() > 0) {
            return strSubstring;
        }
        C11730a.m63967a("crashsdk", "getProcessName: process name is empty", null);
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static int m64325a(StringBuffer stringBuffer, String str) {
        int iIndexOf = stringBuffer.indexOf(str);
        if (iIndexOf < 0) {
            return 0;
        }
        int iIndexOf2 = stringBuffer.indexOf("=", iIndexOf + str.length());
        if (iIndexOf2 < 0) {
            C11730a.m63968b(str.concat(" line not contain '='!"));
            return 0;
        }
        int i10 = iIndexOf2 + 1;
        int iIndexOf3 = stringBuffer.indexOf("\n", i10);
        if (iIndexOf3 < 0) {
            iIndexOf3 = stringBuffer.length();
        }
        try {
            int i11 = Integer.parseInt(stringBuffer.substring(i10, iIndexOf3));
            if (i11 < 0) {
                return 0;
            }
            return i11;
        } catch (NumberFormatException e10) {
            C11736g.m64018a(e10);
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m64342b(int i10, int i11) {
        try {
            C11739b.m64165x();
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
        }
        try {
            String strM64344c = m64344c(i10);
            if (strM64344c == null) {
                C11730a.m63967a("crashsdk", "Stat type not exists: " + i10, null);
                return false;
            }
            File file = new File(C11739b.m64139c());
            try {
                if (!file.exists()) {
                    file.createNewFile();
                }
            } catch (Throwable th3) {
                C11736g.m64018a(th3);
            }
            StringBuffer stringBufferM64328a = m64328a(file);
            if (C11736g.m64024a(stringBufferM64328a)) {
                if (stringBufferM64328a == null) {
                    stringBufferM64328a = new StringBuffer();
                }
                stringBufferM64328a.append("[");
                stringBufferM64328a.append(C11742e.m64280h());
                stringBufferM64328a.append("]\n");
            }
            m64332a(stringBufferM64328a, strM64344c, m64325a(stringBufferM64328a, strM64344c) + i11);
            return m64334a(file, stringBufferM64328a);
        } catch (Throwable th4) {
            C11736g.m64018a(th4);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m64332a(StringBuffer stringBuffer, String str, int i10) {
        int iIndexOf = stringBuffer.indexOf(str);
        if (iIndexOf < 0) {
            if (i10 > 0) {
                stringBuffer.append(str);
                stringBuffer.append("=");
                stringBuffer.append(i10);
                stringBuffer.append("\n");
                return;
            }
            return;
        }
        int iIndexOf2 = stringBuffer.indexOf("\n", iIndexOf);
        if (iIndexOf2 < 0) {
            iIndexOf2 = stringBuffer.length();
        }
        stringBuffer.replace(iIndexOf, iIndexOf2, str + "=" + String.valueOf(i10));
    }

    /* JADX INFO: renamed from: a */
    private static boolean m64334a(File file, StringBuffer stringBuffer) throws Throwable {
        FileWriter fileWriter = null;
        try {
            try {
                FileWriter fileWriter2 = new FileWriter(file);
                try {
                    String string = stringBuffer.toString();
                    fileWriter2.write(string, 0, string.length());
                    C11736g.m64016a(fileWriter2);
                    return true;
                } catch (Exception e10) {
                    e = e10;
                    fileWriter = fileWriter2;
                    C11736g.m64018a(e);
                    C11736g.m64016a(fileWriter);
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    fileWriter = fileWriter2;
                    C11736g.m64016a(fileWriter);
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m64331a(String str, HashMap<String, Integer> map, String str2) {
        if (map.size() <= 0) {
            return;
        }
        if (C11736g.m64023a(str)) {
            C11730a.m63967a("crashsdk", "cacheReportedStatsForCallback: processName is null", null);
        } else if (C11736g.m64023a(str2)) {
            C11730a.m63967a("crashsdk", "cacheReportedStatsForCallback: callbackCacheFilePathName is null", null);
        } else {
            m64336a(str2, new RunnableC11734e(754, new Object[]{str, map, str2}));
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m64341b(String str, HashMap<String, Integer> map, String str2) {
        try {
            C11739b.m64165x();
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
        }
        try {
            File file = new File(str2);
            try {
                if (!file.exists()) {
                    file.createNewFile();
                }
            } catch (Throwable th3) {
                C11736g.m64018a(th3);
            }
            StringBuffer stringBufferM64328a = m64328a(file);
            if (C11736g.m64024a(stringBufferM64328a)) {
                if (stringBufferM64328a == null) {
                    stringBufferM64328a = new StringBuffer();
                }
                stringBufferM64328a.append("[");
                stringBufferM64328a.append(str);
                stringBufferM64328a.append("]\n");
            }
            boolean z10 = false;
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                int iIntValue = entry.getValue().intValue();
                if (iIntValue > 0) {
                    String key = entry.getKey();
                    m64332a(stringBufferM64328a, key, iIntValue + m64325a(stringBufferM64328a, key));
                    z10 = true;
                }
            }
            if (z10) {
                m64334a(file, stringBufferM64328a);
            }
        } catch (Throwable th4) {
            C11736g.m64018a(th4);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m64326a(boolean z10) {
        if (z10) {
            return m64347c(C11739b.m64144e()) ? 1 : 0;
        }
        File[] fileArrM64147f = C11739b.m64147f();
        if (fileArrM64147f == null) {
            return 0;
        }
        int i10 = 0;
        for (File file : fileArrM64147f) {
            if (m64347c(file.getAbsolutePath())) {
                i10++;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m64336a(String str, RunnableC11734e runnableC11734e) {
        return C11739b.m64128a(f66680b, str, runnableC11734e);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m64337a(String str, boolean z10) {
        if (C11737h.m64061a(z10, "crash detail report")) {
            return false;
        }
        return m64336a(str, new RunnableC11734e(752, new Object[]{str}));
    }

    /* JADX INFO: renamed from: a */
    public static int m64324a() {
        File[] fileArrM64143d = C11739b.m64143d();
        if (fileArrM64143d == null) {
            return 0;
        }
        int i10 = 0;
        for (File file : fileArrM64143d) {
            if (m64337a(file.getAbsolutePath(), false)) {
                i10++;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m64335a(String str) {
        return m64336a(str, new RunnableC11734e(753, new Object[]{str}));
    }

    /* JADX INFO: renamed from: a */
    public static void m64329a(int i10) {
        m64330a(i10, 1);
    }

    /* JADX INFO: renamed from: b */
    public static int m64339b(boolean z10) {
        if (z10) {
            return m64352e(C11739b.m64144e()) ? 1 : 0;
        }
        File[] fileArrM64147f = C11739b.m64147f();
        if (fileArrM64147f == null) {
            return 0;
        }
        int i10 = 0;
        for (File file : fileArrM64147f) {
            if (m64352e(file.getAbsolutePath())) {
                i10++;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: b */
    public static int m64338b() {
        File[] fileArrM64143d = C11739b.m64143d();
        if (fileArrM64143d == null) {
            return 0;
        }
        int i10 = 0;
        for (File file : fileArrM64143d) {
            if (m64335a(file.getAbsolutePath())) {
                i10++;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: b */
    public static void m64340b(int i10) {
        if (i10 != 700) {
            return;
        }
        m64348d(false);
    }
}
