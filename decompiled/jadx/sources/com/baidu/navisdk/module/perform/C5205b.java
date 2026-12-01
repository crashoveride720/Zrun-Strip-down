package com.baidu.navisdk.module.perform;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.module.perform.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5205b {

    /* JADX INFO: renamed from: a */
    private static SimpleDateFormat f25365a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS");

    /* JADX INFO: renamed from: b */
    public static ConcurrentHashMap<String, Long> f25366b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c */
    public static ConcurrentHashMap<String, Long> f25367c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: d */
    public static CopyOnWriteArrayList<a> f25368d = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: e */
    public static ArrayList<String> f25369e = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    public static long f25370f = -1;

    /* JADX INFO: renamed from: g */
    public static int f25371g = 0;

    /* JADX INFO: renamed from: h */
    public static int f25372h = 0;

    /* JADX INFO: renamed from: i */
    private static C5205b f25373i;

    public C5205b() {
        f25369e.add("maps_start_time");
        f25369e.add("app_start_time");
        f25369e.add("navi_init");
        f25369e.add("navi_init_engine");
    }

    /* JADX INFO: renamed from: a */
    private void m24636a(String str, String str2, boolean z10, long j10, boolean z11) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (z11) {
            m24635a(str, str2, z10, j10);
        } else {
            m24638b(str, str2, z10, j10);
        }
        if (z10 || !(f25366b.containsKey(str) || f25367c.containsKey(str))) {
            if (m24650d(str) || str.startsWith("cost_")) {
                f25367c.put(str, Long.valueOf(j10));
            } else {
                f25366b.put(str, Long.valueOf(j10));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m24638b(String str, String str2, boolean z10, long j10) {
        a aVar = new a(null);
        aVar.f25374a = "cost_" + str;
        aVar.f25375b = str2;
        aVar.f25376c = System.currentTimeMillis();
        aVar.f25379f = SystemClock.currentThreadTimeMillis();
        aVar.f25378e = Thread.currentThread().getId();
        aVar.f25377d = j10;
        aVar.f25380g = z10;
        f25368d.add(aVar);
        if (EnumC7268i.f34754g0) {
            Log.e("navi_perf", aVar.toString());
        }
    }

    /* JADX INFO: renamed from: d */
    public static C5205b m24640d() {
        if (f25373i == null) {
            synchronized (C5205b.class) {
                try {
                    if (f25373i == null) {
                        f25373i = new C5205b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f25373i;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m24641f(String str) {
        return f25366b.containsKey(str) || f25367c.containsKey(str);
    }

    /* JADX INFO: renamed from: g */
    public static long m24642g(String str) {
        Long l10;
        if (str != null && f25366b.containsKey(str)) {
            Long l11 = f25366b.get(str);
            if (l11 == null) {
                return 0L;
            }
            return l11.longValue();
        }
        if (str == null || !f25367c.containsKey(str) || (l10 = f25367c.get(str)) == null) {
            return 0L;
        }
        return l10.longValue();
    }

    /* JADX INFO: renamed from: c */
    public void m24649c(String str) {
        if (m24651e(str)) {
            m24645a(str, true);
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m24651e(String str) {
        return m24650d(str) || m24646a();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.perform.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        String f25374a;

        /* JADX INFO: renamed from: b */
        String f25375b;

        /* JADX INFO: renamed from: c */
        long f25376c;

        /* JADX INFO: renamed from: d */
        long f25377d;

        /* JADX INFO: renamed from: e */
        long f25378e;

        /* JADX INFO: renamed from: f */
        long f25379f;

        /* JADX INFO: renamed from: g */
        boolean f25380g;

        private a() {
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("[LOG][");
            sb2.append(C5205b.f25365a.format(new Date(this.f25376c)));
            sb2.append("][");
            sb2.append(this.f25378e);
            sb2.append("][");
            sb2.append(this.f25379f);
            sb2.append("],");
            sb2.append(this.f25380g);
            sb2.append(SystemInfoUtil.COMMA);
            sb2.append(this.f25374a);
            sb2.append(SystemInfoUtil.COMMA);
            sb2.append(this.f25377d);
            if (!TextUtils.isEmpty(this.f25375b)) {
                sb2.append(SystemInfoUtil.COMMA);
                sb2.append(this.f25375b);
            }
            return sb2.toString();
        }

        public /* synthetic */ a(C5204a c5204a) {
            this();
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m24650d(String str) {
        return f25369e.contains(str);
    }

    /* JADX INFO: renamed from: b */
    private void m24637b(String str, long j10) {
        m24636a(str, null, true, j10, true);
    }

    /* JADX INFO: renamed from: a */
    public void m24643a(String str) {
        if (m24651e(str)) {
            m24634a(str, SystemClock.elapsedRealtime());
        }
    }

    /* JADX INFO: renamed from: b */
    public void m24648b(String str) {
        if (m24651e(str)) {
            m24637b(str, SystemClock.elapsedRealtime());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m24634a(String str, long j10) {
        m24636a(str + "_end", null, true, j10, true);
        if (m24641f(str)) {
            m24636a("cost_" + str, null, true, j10 - m24642g(str), false);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m24647b() {
        if (!m24646a()) {
            f25367c.clear();
        }
        f25366b.clear();
    }

    /* JADX INFO: renamed from: a */
    public void m24645a(String str, boolean z10) {
        if (m24651e(str)) {
            m24644a(str, null, z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24644a(String str, String str2, boolean z10) {
        m24636a(str, str2, z10, SystemClock.elapsedRealtime(), true);
    }

    /* JADX INFO: renamed from: a */
    public boolean m24646a() {
        return C5032a.m23099b().m23110b("is_open_perform_monitor", false);
    }

    /* JADX INFO: renamed from: a */
    private void m24635a(String str, String str2, boolean z10, long j10) {
        a aVar = new a(null);
        aVar.f25374a = str;
        aVar.f25375b = str2;
        aVar.f25376c = System.currentTimeMillis();
        long j11 = f25370f;
        aVar.f25377d = j11 == -1 ? 0L : j10 - j11;
        aVar.f25380g = z10;
        aVar.f25379f = SystemClock.currentThreadTimeMillis();
        aVar.f25378e = Thread.currentThread().getId();
        f25368d.add(aVar);
        f25370f = j10;
        if (EnumC7268i.f34754g0) {
            Log.e("navi_perf", aVar.toString());
        }
    }
}
