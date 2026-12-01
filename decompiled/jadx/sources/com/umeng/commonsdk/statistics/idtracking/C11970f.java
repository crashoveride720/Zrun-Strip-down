package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.analytics.pro.C11791bd;
import com.umeng.analytics.pro.C11826ck;
import com.umeng.analytics.pro.C11832cq;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.statistics.proto.C11988a;
import com.umeng.commonsdk.statistics.proto.C11989b;
import com.umeng.commonsdk.statistics.proto.C11990c;
import com.umeng.commonsdk.utils.C11996d;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.umeng.commonsdk.statistics.idtracking.f */
/* JADX INFO: loaded from: classes3.dex */
public class C11970f {

    /* JADX INFO: renamed from: a */
    public static final long f68299a = 86400000;

    /* JADX INFO: renamed from: b */
    public static C11970f f68300b;

    /* JADX INFO: renamed from: c */
    private static final String f68301c = C11791bd.m64668b().m64671b("id");

    /* JADX INFO: renamed from: j */
    private static Object f68302j = new Object();

    /* JADX INFO: renamed from: d */
    private File f68303d;

    /* JADX INFO: renamed from: f */
    private long f68305f;

    /* JADX INFO: renamed from: i */
    private a f68308i;

    /* JADX INFO: renamed from: e */
    private C11990c f68304e = null;

    /* JADX INFO: renamed from: h */
    private Set<AbstractC11965a> f68307h = new HashSet();

    /* JADX INFO: renamed from: g */
    private long f68306g = 86400000;

    public C11970f(Context context) {
        this.f68308i = null;
        this.f68303d = new File(context.getFilesDir(), f68301c);
        a aVar = new a(context);
        this.f68308i = aVar;
        aVar.m65695b();
    }

    /* JADX INFO: renamed from: a */
    private void m65681a(C11990c c11990c) {
        Map<String, C11989b> map;
        if (c11990c == null || (map = c11990c.f68395a) == null) {
            return;
        }
        if (map.containsKey("mac") && !FieldManager.allow(C11996d.f68524h)) {
            c11990c.f68395a.remove("mac");
        }
        if (c11990c.f68395a.containsKey("imei") && !FieldManager.allow(C11996d.f68523g)) {
            c11990c.f68395a.remove("imei");
        }
        if (c11990c.f68395a.containsKey("android_id") && !FieldManager.allow(C11996d.f68525i)) {
            c11990c.f68395a.remove("android_id");
        }
        if (c11990c.f68395a.containsKey("serial") && !FieldManager.allow(C11996d.f68526j)) {
            c11990c.f68395a.remove("serial");
        }
        if (c11990c.f68395a.containsKey("idfa") && !FieldManager.allow(C11996d.f68539w)) {
            c11990c.f68395a.remove("idfa");
        }
        if (!c11990c.f68395a.containsKey("oaid") || FieldManager.allow(C11996d.f68474G)) {
            return;
        }
        c11990c.f68395a.remove("oaid");
    }

    /* JADX INFO: renamed from: h */
    private synchronized void m65684h() {
        try {
            C11990c c11990c = new C11990c();
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            for (AbstractC11965a abstractC11965a : this.f68307h) {
                if (abstractC11965a.m65675c()) {
                    if (abstractC11965a.m65676d() != null) {
                        map.put(abstractC11965a.m65674b(), abstractC11965a.m65676d());
                    }
                    if (abstractC11965a.m65677e() != null && !abstractC11965a.m65677e().isEmpty()) {
                        arrayList.addAll(abstractC11965a.m65677e());
                    }
                }
            }
            c11990c.m65811a(arrayList);
            c11990c.m65812a(map);
            synchronized (this) {
                this.f68304e = c11990c;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: i */
    private C11990c m65685i() {
        Throwable th2;
        FileInputStream fileInputStream;
        synchronized (f68302j) {
            if (!this.f68303d.exists()) {
                return null;
            }
            try {
                fileInputStream = new FileInputStream(this.f68303d);
                try {
                    try {
                        byte[] streamToByteArray = HelperUtils.readStreamToByteArray(fileInputStream);
                        C11990c c11990c = new C11990c();
                        new C11826ck().m64893a(c11990c, streamToByteArray);
                        HelperUtils.safeClose(fileInputStream);
                        return c11990c;
                    } catch (Exception e10) {
                        e = e10;
                        e.printStackTrace();
                        HelperUtils.safeClose(fileInputStream);
                        return null;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    HelperUtils.safeClose(fileInputStream);
                    throw th2;
                }
            } catch (Exception e11) {
                e = e11;
                fileInputStream = null;
            } catch (Throwable th4) {
                th2 = th4;
                fileInputStream = null;
                HelperUtils.safeClose(fileInputStream);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m65687b() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f68305f >= this.f68306g) {
                boolean z10 = false;
                for (AbstractC11965a abstractC11965a : this.f68307h) {
                    if (abstractC11965a.m65675c() && abstractC11965a.m65673a()) {
                        if (!abstractC11965a.m65675c()) {
                            this.f68308i.m65696b(abstractC11965a.m65674b());
                        }
                        z10 = true;
                    }
                }
                if (z10) {
                    m65684h();
                    this.f68308i.m65693a();
                    m65692g();
                }
                this.f68305f = jCurrentTimeMillis;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized C11990c m65688c() {
        return this.f68304e;
    }

    /* JADX INFO: renamed from: d */
    public String m65689d() {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m65690e() {
        try {
            if (f68300b == null) {
                return;
            }
            boolean z10 = false;
            for (AbstractC11965a abstractC11965a : this.f68307h) {
                if (abstractC11965a.m65675c() && abstractC11965a.m65677e() != null && !abstractC11965a.m65677e().isEmpty()) {
                    abstractC11965a.m65672a((List<C11988a>) null);
                    z10 = true;
                }
            }
            if (z10) {
                this.f68304e.m65817b(false);
                m65692g();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m65691f() {
        C11990c c11990cM65685i = m65685i();
        if (c11990cM65685i == null) {
            return;
        }
        m65681a(c11990cM65685i);
        ArrayList arrayList = new ArrayList(this.f68307h.size());
        synchronized (this) {
            try {
                this.f68304e = c11990cM65685i;
                for (AbstractC11965a abstractC11965a : this.f68307h) {
                    abstractC11965a.m65671a(this.f68304e);
                    if (!abstractC11965a.m65675c()) {
                        arrayList.add(abstractC11965a);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.f68307h.remove((AbstractC11965a) it.next());
                }
                m65684h();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m65692g() {
        C11990c c11990c = this.f68304e;
        if (c11990c != null) {
            m65683b(c11990c);
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.idtracking.f$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private Context f68309a;

        /* JADX INFO: renamed from: b */
        private Set<String> f68310b = new HashSet();

        public a(Context context) {
            this.f68309a = context;
        }

        /* JADX INFO: renamed from: a */
        public synchronized void m65693a() {
            try {
                if (!this.f68310b.isEmpty()) {
                    StringBuilder sb2 = new StringBuilder();
                    Iterator<String> it = this.f68310b.iterator();
                    while (it.hasNext()) {
                        sb2.append(it.next());
                        sb2.append(',');
                    }
                    sb2.deleteCharAt(sb2.length() - 1);
                    PreferenceWrapper.getDefault(this.f68309a).edit().putString("invld_id", sb2.toString()).commit();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }

        /* JADX INFO: renamed from: b */
        public synchronized void m65695b() {
            String[] strArrSplit;
            String string = PreferenceWrapper.getDefault(this.f68309a).getString("invld_id", null);
            if (!TextUtils.isEmpty(string) && (strArrSplit = string.split(SystemInfoUtil.COMMA)) != null) {
                for (String str : strArrSplit) {
                    if (!TextUtils.isEmpty(str)) {
                        this.f68310b.add(str);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public void m65697c(String str) {
            this.f68310b.remove(str);
        }

        /* JADX INFO: renamed from: b */
        public synchronized void m65696b(String str) {
            this.f68310b.add(str);
        }

        /* JADX INFO: renamed from: a */
        public synchronized boolean m65694a(String str) {
            return !this.f68310b.contains(str);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m65683b(C11990c c11990c) {
        byte[] bArrM64905a;
        synchronized (f68302j) {
            if (c11990c != null) {
                try {
                    synchronized (this) {
                        m65681a(c11990c);
                        bArrM64905a = new C11832cq().m64905a(c11990c);
                    }
                    if (bArrM64905a != null) {
                        HelperUtils.writeFile(this.f68303d, bArrM64905a);
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C11970f m65679a(Context context) {
        try {
            if (f68300b == null) {
                C11970f c11970f = new C11970f(context);
                f68300b = c11970f;
                c11970f.m65682a(new C11971g(context));
                f68300b.m65682a(new C11966b(context));
                f68300b.m65682a(new C11975k(context));
                f68300b.m65682a(new C11969e(context));
                f68300b.m65682a(new C11968d(context));
                f68300b.m65682a(new C11972h(context));
                f68300b.m65682a(new C11974j());
                if (FieldManager.allow(C11996d.f68474G)) {
                    f68300b.m65682a(new C11973i(context));
                    if (DeviceConfig.isHonorDevice()) {
                        f68300b.m65682a(new C11967c(context));
                    }
                }
                f68300b.m65691f();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f68300b;
    }

    /* JADX INFO: renamed from: a */
    private boolean m65682a(AbstractC11965a abstractC11965a) {
        if (this.f68308i.m65694a(abstractC11965a.m65674b())) {
            return this.f68307h.add(abstractC11965a);
        }
        if (!AnalyticsConstants.UM_DEBUG) {
            return false;
        }
        MLog.m65585w("invalid domain: " + abstractC11965a.m65674b());
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m65686a(long j10) {
        this.f68306g = j10;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m65680a() {
        C11970f c11970f = f68300b;
        if (c11970f != null) {
            c11970f.m65690e();
            f68300b = null;
        }
    }
}
