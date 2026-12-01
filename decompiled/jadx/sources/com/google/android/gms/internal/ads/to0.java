package com.google.android.gms.internal.ads;

import ae.C0186f;
import ae.C0195o;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zzfr;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.umeng.ccg.C11902a;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p629t0.C18570g;
import p680vd.C19327a0;
import p680vd.C19466x;
import p781zd.C21183m1;
import se.C18465d;

/* JADX INFO: loaded from: classes4.dex */
public final class to0 {

    /* JADX INFO: renamed from: e */
    public j22 f57109e;

    /* JADX INFO: renamed from: a */
    public final AtomicReference f57105a = new AtomicReference(null);

    /* JADX INFO: renamed from: b */
    public final Object f57106b = new Object();

    /* JADX INFO: renamed from: c */
    public String f57107c = null;

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f57108d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f */
    public final AtomicInteger f57110f = new AtomicInteger(-1);

    /* JADX INFO: renamed from: g */
    public final AtomicReference f57111g = new AtomicReference(null);

    /* JADX INFO: renamed from: h */
    public final AtomicReference f57112h = new AtomicReference(null);

    /* JADX INFO: renamed from: i */
    public final ConcurrentMap f57113i = new ConcurrentHashMap(9);

    /* JADX INFO: renamed from: j */
    public final Object f57114j = new Object();

    /* JADX INFO: renamed from: r */
    public static final Bundle m56280r(Map map) {
        Bundle bundle = new Bundle();
        if (map != null) {
            for (String str : map.keySet()) {
                try {
                    if (Objects.equals(str, "value")) {
                        bundle.putDouble(str, Double.parseDouble((String) map.get(str)));
                    } else {
                        bundle.putString(str, (String) map.get(str));
                    }
                } catch (NullPointerException | NumberFormatException unused) {
                }
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: s */
    public static final boolean m56281s(Context context) {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43866e1)).booleanValue()) {
            return false;
        }
        if (DynamiteModule.m45864a(context, ModuleDescriptor.MODULE_ID) < ((Integer) C19327a0.m93451c().m58502d(b40.f43884f1)).intValue()) {
            return false;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43902g1)).booleanValue()) {
            try {
                context.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                return false;
            } catch (ClassNotFoundException unused) {
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m56282a(j22 j22Var) {
        this.f57109e = j22Var;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    /* JADX INFO: renamed from: b */
    public final boolean m56283b(Context context) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43725W0)).booleanValue() && !this.f57108d.get()) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43920h1)).booleanValue()) {
                return true;
            }
            AtomicInteger atomicInteger = this.f57110f;
            if (atomicInteger.get() == -1) {
                C19466x.m93622a();
                if (C0186f.m849D(context, 12451000)) {
                    atomicInteger.set(1);
                } else {
                    C19466x.m93622a();
                    if (C0186f.m850a(context)) {
                        int i10 = C21183m1.f102850b;
                        C0195o.m907f("Google Play Service is out of date, the Google Mobile Ads SDK will not integrate with Firebase. Admob/Firebase integration requires updated Google Play Service.");
                        atomicInteger.set(0);
                    } else {
                        atomicInteger.set(1);
                    }
                }
            }
            if (atomicInteger.get() == 1) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final void m56284c(Context context, zzfr zzfrVar) {
        uo0.m56657b(context).mo54341a().m53042c(zzfrVar);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43955j1)).booleanValue() && m56283b(context) && m56281s(context)) {
            synchronized (this.f57114j) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m56285d(Context context, zzm zzmVar) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43955j1)).booleanValue() && m56283b(context) && m56281s(context)) {
            synchronized (this.f57114j) {
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m56286e(Context context, String str) {
        if (m56283b(context)) {
            m56301v(context, str, "beginAdUnitExposure");
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m56287f(Context context, String str) {
        if (m56283b(context)) {
            m56301v(context, str, "endAdUnitExposure");
        }
    }

    /* JADX INFO: renamed from: g */
    public final String m56288g(Context context) {
        if (m56283b(context)) {
            AtomicReference atomicReference = this.f57111g;
            if (m56304y(context, "com.google.android.gms.measurement.AppMeasurement", atomicReference, true)) {
                try {
                    String str = (String) m56300u(context, "getCurrentScreenName").invoke(atomicReference.get(), null);
                    if (str == null) {
                        str = (String) m56300u(context, "getCurrentScreenClass").invoke(atomicReference.get(), null);
                    }
                    return str == null ? "" : str;
                } catch (Exception unused) {
                    m56303x("getCurrentScreenName", false);
                }
            }
        }
        return "";
    }

    @Deprecated
    /* JADX INFO: renamed from: h */
    public final void m56289h(Context context, String str) {
        if (m56283b(context) && (context instanceof Activity) && m56304y(context, "com.google.firebase.analytics.FirebaseAnalytics", this.f57112h, false)) {
            ConcurrentMap concurrentMap = this.f57113i;
            Method declaredMethod = (Method) concurrentMap.get("setCurrentScreen");
            if (declaredMethod == null) {
                try {
                    declaredMethod = context.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics").getDeclaredMethod("setCurrentScreen", Activity.class, String.class, String.class);
                    concurrentMap.put("setCurrentScreen", declaredMethod);
                } catch (Exception unused) {
                    m56303x("setCurrentScreen", false);
                    declaredMethod = null;
                }
            }
            try {
                declaredMethod.invoke(this.f57112h.get(), (Activity) context, str, context.getPackageName());
            } catch (Exception unused2) {
                m56303x("setCurrentScreen", false);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final String m56290i(Context context) {
        if (!m56283b(context)) {
            return null;
        }
        synchronized (this.f57106b) {
            try {
                String str = this.f57107c;
                if (str != null) {
                    return str;
                }
                String str2 = (String) m56302w("getGmpAppId", context);
                this.f57107c = str2;
                return str2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final String m56291j(final Context context) {
        ExecutorService threadPoolExecutor;
        if (!m56283b(context)) {
            return null;
        }
        long jLongValue = ((Long) C19327a0.m93451c().m58502d(b40.f43830c1)).longValue();
        if (jLongValue < 0) {
            return (String) m56302w("getAppInstanceId", context);
        }
        AtomicReference atomicReference = this.f57105a;
        if (atomicReference.get() == null) {
            if (C18465d.m89626a()) {
                threadPoolExecutor = sm3.m55744a().mo54330d(((Integer) C19327a0.m93451c().m58502d(b40.f43848d1)).intValue(), new ro0(this), 2);
            } else {
                s30 s30Var = b40.f43848d1;
                threadPoolExecutor = new ThreadPoolExecutor(((Integer) C19327a0.m93451c().m58502d(s30Var)).intValue(), ((Integer) C19327a0.m93451c().m58502d(s30Var)).intValue(), 1L, TimeUnit.MINUTES, new LinkedBlockingQueue(), new ro0(this));
            }
            C18570g.m89983a(atomicReference, null, threadPoolExecutor);
        }
        try {
            return (String) ((ExecutorService) atomicReference.get()).submit(new Callable() { // from class: com.google.android.gms.internal.ads.so0
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return this.f56528a.m56298q(context);
                }
            }).get(jLongValue, TimeUnit.MILLISECONDS);
        } catch (TimeoutException unused) {
            return "TIME_OUT";
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public final String m56292k(Context context) {
        Object objM56302w;
        if (m56283b(context) && (objM56302w = m56302w("generateEventId", context)) != null) {
            return objM56302w.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final void m56293l(Context context, String str, Map map) {
        m56299t(context, "_ac", str, m56280r(map));
    }

    /* JADX INFO: renamed from: m */
    public final void m56294m(Context context, String str, Map map) {
        m56299t(context, "_ai", str, m56280r(map));
    }

    /* JADX INFO: renamed from: n */
    public final void m56295n(Context context, String str) {
        m56299t(context, "_aq", str, null);
    }

    /* JADX INFO: renamed from: o */
    public final void m56296o(Context context, String str) {
        m56299t(context, "_aa", str, null);
    }

    /* JADX INFO: renamed from: p */
    public final void m56297p(Context context, String str, String str2, String str3, int i10) {
        if (m56283b(context)) {
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str2);
            bundle.putString("reward_type", str3);
            bundle.putInt("reward_value", i10);
            m56299t(context, "_ar", str, bundle);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 64 + String.valueOf(i10).length());
            sb2.append("Log a Firebase reward video event, reward type: ");
            sb2.append(str3);
            sb2.append(", reward value: ");
            sb2.append(i10);
            C21183m1.m98902k(sb2.toString());
        }
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ String m56298q(Context context) {
        return (String) m56302w("getAppInstanceId", context);
    }

    /* JADX INFO: renamed from: t */
    public final void m56299t(Context context, String str, String str2, Bundle bundle) {
        if (m56283b(context)) {
            Bundle bundle2 = new Bundle();
            try {
                bundle2.putLong("_aeid", Long.parseLong(str2));
            } catch (NullPointerException | NumberFormatException e10) {
                String strValueOf = String.valueOf(str2);
                int i10 = C21183m1.f102850b;
                C0195o.m905d("Invalid event ID: ".concat(strValueOf), e10);
            }
            if ("_ac".equals(str)) {
                bundle2.putInt("_r", 1);
            }
            if (bundle != null) {
                bundle2.putAll(bundle);
            }
            if (m56304y(context, "com.google.android.gms.measurement.AppMeasurement", this.f57111g, true)) {
                ConcurrentMap concurrentMap = this.f57113i;
                Method declaredMethod = (Method) concurrentMap.get("logEventInternal");
                if (declaredMethod == null) {
                    try {
                        declaredMethod = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod("logEventInternal", String.class, String.class, Bundle.class);
                        concurrentMap.put("logEventInternal", declaredMethod);
                    } catch (Exception unused) {
                        m56303x("logEventInternal", true);
                        declaredMethod = null;
                    }
                }
                try {
                    declaredMethod.invoke(this.f57111g.get(), "am", str, bundle2);
                } catch (Exception unused2) {
                    m56303x("logEventInternal", true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final Method m56300u(Context context, String str) {
        ConcurrentMap concurrentMap = this.f57113i;
        Method method = (Method) concurrentMap.get(str);
        if (method != null) {
            return method;
        }
        try {
            Method declaredMethod = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod(str, null);
            concurrentMap.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception unused) {
            m56303x(str, false);
            return null;
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m56301v(Context context, String str, String str2) {
        if (m56304y(context, "com.google.android.gms.measurement.AppMeasurement", this.f57111g, true)) {
            ConcurrentMap concurrentMap = this.f57113i;
            Method declaredMethod = (Method) concurrentMap.get(str2);
            if (declaredMethod == null) {
                try {
                    declaredMethod = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod(str2, String.class);
                    concurrentMap.put(str2, declaredMethod);
                } catch (Exception unused) {
                    m56303x(str2, false);
                    declaredMethod = null;
                }
            }
            try {
                declaredMethod.invoke(this.f57111g.get(), str);
                StringBuilder sb2 = new StringBuilder(str2.length() + 37 + String.valueOf(str).length());
                sb2.append("Invoke Firebase method ");
                sb2.append(str2);
                sb2.append(", Ad Unit Id: ");
                sb2.append(str);
                C21183m1.m98902k(sb2.toString());
            } catch (Exception unused2) {
                m56303x(str2, false);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final Object m56302w(String str, Context context) {
        AtomicReference atomicReference = this.f57111g;
        if (!m56304y(context, "com.google.android.gms.measurement.AppMeasurement", atomicReference, true)) {
            return null;
        }
        try {
            return m56300u(context, str).invoke(atomicReference.get(), null);
        } catch (Exception unused) {
            m56303x(str, true);
            return null;
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m56303x(String str, boolean z10) {
        AtomicBoolean atomicBoolean = this.f57108d;
        if (atomicBoolean.get()) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 30);
        sb2.append("Invoke Firebase method ");
        sb2.append(str);
        sb2.append(" error.");
        String string = sb2.toString();
        int i10 = C21183m1.f102850b;
        C0195o.m907f(string);
        if (z10) {
            C0195o.m907f("The Google Mobile Ads SDK will not integrate with Firebase. Admob/Firebase integration requires the latest Firebase SDK jar, but Firebase SDK is either missing or out of date");
            atomicBoolean.set(true);
        }
        if (this.f57109e != null) {
            if (this.f57112h.get() == null && this.f57111g.get() == null) {
                return;
            }
            i22 i22VarM51083a = this.f57109e.m51083a();
            i22VarM51083a.m50570c(C11902a.f67838w, "ga_log_event_error");
            i22VarM51083a.m50570c("method_name", str);
            i22VarM51083a.m50571d();
        }
    }

    /* JADX INFO: renamed from: y */
    public final boolean m56304y(Context context, String str, AtomicReference atomicReference, boolean z10) {
        if (atomicReference.get() != null) {
            return true;
        }
        try {
            C18570g.m89983a(atomicReference, null, context.getClassLoader().loadClass(str).getDeclaredMethod("getInstance", Context.class).invoke(null, context));
            return true;
        } catch (Exception unused) {
            m56303x("getInstance", z10);
            return false;
        }
    }
}
