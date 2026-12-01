package com.umeng.commonsdk.config;

import android.content.Context;
import android.util.Pair;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class FieldManager {

    /* JADX INFO: renamed from: a */
    private static final String f67928a = "cfgfd";

    /* JADX INFO: renamed from: b */
    private static C11920b f67929b = C11920b.m65365b();

    /* JADX INFO: renamed from: c */
    private static boolean f67930c = false;

    /* JADX INFO: renamed from: d */
    private static Object f67931d = new Object();

    /* JADX INFO: renamed from: com.umeng.commonsdk.config.FieldManager$a */
    public static class C11918a {

        /* JADX INFO: renamed from: a */
        private static final FieldManager f67932a = new FieldManager();

        private C11918a() {
        }
    }

    public static boolean allow(String str) {
        synchronized (f67931d) {
            try {
                if (!f67930c) {
                    return false;
                }
                return C11920b.m65364a(str);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m65354b() {
        boolean z10;
        synchronized (f67931d) {
            z10 = f67930c;
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public void m65356a(Context context, String str) {
        String str2;
        String str3 = "1001@3749699455,2130669566,262139,1983";
        String[] strArr = {C11922d.a.class.getName(), C11922d.b.class.getName(), C11922d.c.class.getName(), C11922d.d.class.getName()};
        synchronized (f67931d) {
            try {
                f67929b.m65366a();
                if (str != null) {
                    Pair<Long, String> pairM65352a = m65352a(str);
                    if (((Long) pairM65352a.first).longValue() > 1000 && (str2 = (String) pairM65352a.second) != null && str2.length() > 0) {
                        str3 = str2;
                    }
                }
                String[] strArrSplit = str3.split(SystemInfoUtil.COMMA);
                int length = strArrSplit.length;
                if (length > 0) {
                    ArrayList arrayList = new ArrayList();
                    C11925g c11925g = new C11925g();
                    for (int i10 = 0; i10 < length; i10++) {
                        arrayList.add(c11925g);
                        ((InterfaceC11923e) arrayList.get(i10)).mo65369a(strArrSplit[i10], f67929b, C11922d.m65371b(strArr[i10]));
                    }
                }
                f67930c = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private FieldManager() {
    }

    /* JADX INFO: renamed from: a */
    public void m65355a(Context context) {
        String str;
        String str2 = "1001@3749699455,2130669566,262139,1983";
        String[] strArr = {C11922d.a.class.getName(), C11922d.b.class.getName(), C11922d.c.class.getName(), C11922d.d.class.getName()};
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(context, "cfgfd", "1001@3749699455,2130669566,262139,1983");
        synchronized (f67931d) {
            try {
                Pair<Long, String> pairM65352a = m65352a(strImprintProperty);
                if (((Long) pairM65352a.first).longValue() > 1000 && (str = (String) pairM65352a.second) != null && str.length() > 0) {
                    str2 = str;
                }
                String[] strArrSplit = str2.split(SystemInfoUtil.COMMA);
                int length = strArrSplit.length;
                if (length > 0) {
                    ArrayList arrayList = new ArrayList();
                    C11925g c11925g = new C11925g();
                    for (int i10 = 0; i10 < length; i10++) {
                        arrayList.add(c11925g);
                        ((InterfaceC11923e) arrayList.get(i10)).mo65369a(strArrSplit[i10], f67929b, C11922d.m65371b(strArr[i10]));
                    }
                }
                f67930c = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static FieldManager m65353a() {
        return C11918a.f67932a;
    }

    /* JADX INFO: renamed from: a */
    private static Pair<Long, String> m65352a(String str) {
        Pair<Long, String> pair = new Pair<>(-1L, null);
        if (str != null && str.length() >= 2) {
            String[] strArrSplit = str.split("@");
            if (strArrSplit.length >= 2) {
                try {
                    long j10 = Long.parseLong(strArrSplit[0]);
                    return new Pair<>(Long.valueOf(j10), strArrSplit[1]);
                } catch (Throwable unused) {
                }
            }
        }
        return pair;
    }
}
