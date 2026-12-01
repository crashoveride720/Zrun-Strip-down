package com.google.android.gms.internal.ads;

import ae.C0186f;
import ae.C0195o;
import ae.C0201u;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.tts.emstatistics.TtsStatsUploadBag;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.C8648d;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import p641te.C18881c;
import p680vd.C19327a0;
import p680vd.C19466x;

/* JADX INFO: loaded from: classes4.dex */
public final class al0 implements cl0 {

    /* JADX INFO: renamed from: l */
    public static final Object f42825l = new Object();

    /* JADX INFO: renamed from: m */
    public static cl0 f42826m;

    /* JADX INFO: renamed from: n */
    public static cl0 f42827n;

    /* JADX INFO: renamed from: o */
    public static cl0 f42828o;

    /* JADX INFO: renamed from: p */
    public static Boolean f42829p;

    /* JADX INFO: renamed from: a */
    public final Object f42830a;

    /* JADX INFO: renamed from: b */
    public final Context f42831b;

    /* JADX INFO: renamed from: c */
    public final WeakHashMap f42832c;

    /* JADX INFO: renamed from: d */
    public final ExecutorService f42833d;

    /* JADX INFO: renamed from: e */
    public final VersionInfoParcel f42834e;

    /* JADX INFO: renamed from: f */
    public final PackageInfo f42835f;

    /* JADX INFO: renamed from: g */
    public final String f42836g;

    /* JADX INFO: renamed from: h */
    public final String f42837h;

    /* JADX INFO: renamed from: i */
    public final AtomicBoolean f42838i;

    /* JADX INFO: renamed from: j */
    public boolean f42839j;

    /* JADX INFO: renamed from: k */
    public Set f42840k;

    /* JADX WARN: Code duplicated, block: B:11:0x004e  */
    public al0(Context context, VersionInfoParcel versionInfoParcel) {
        PackageInfo packageInfoM91787f;
        String country;
        this.f42830a = new Object();
        this.f42832c = new WeakHashMap();
        this.f42833d = sm3.m55744a().mo54327a(2);
        this.f42838i = new AtomicBoolean();
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f42831b = context;
        this.f42834e = versionInfoParcel;
        String string = null;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43946i9)).booleanValue()) {
            Handler handler = C0186f.f763b;
            if (context == null || context.getApplicationInfo() == null) {
                packageInfoM91787f = null;
            } else {
                try {
                    packageInfoM91787f = C18881c.m91789a(context).m91787f(context.getApplicationInfo().packageName, 0);
                } catch (PackageManager.NameNotFoundException unused) {
                    packageInfoM91787f = null;
                }
            }
        } else {
            packageInfoM91787f = null;
        }
        this.f42835f = packageInfoM91787f;
        s30 s30Var = b40.f43716V8;
        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
            Handler handler2 = C0186f.f763b;
            country = Locale.getDefault().getCountry();
        } else {
            country = NetworkUtil.NETWORK_CLASS_UNKNOWN;
        }
        this.f42836g = country;
        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
            Context context2 = this.f42831b;
            Handler handler3 = C0186f.f763b;
            if (context2 != null) {
                try {
                    PackageInfo packageInfoM91787f2 = C18881c.m91789a(context2).m91787f("com.android.vending", 128);
                    if (packageInfoM91787f2 != null) {
                        string = Integer.toString(packageInfoM91787f2.versionCode);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                }
            }
        } else {
            string = NetworkUtil.NETWORK_CLASS_UNKNOWN;
        }
        this.f42837h = string;
        if (((Integer) C19327a0.m93451c().m58502d(b40.f43648R8)).intValue() > 0) {
            this.f42840k = new HashSet();
        }
    }

    /* JADX INFO: renamed from: c */
    public static cl0 m46323c(Context context) {
        synchronized (f42825l) {
            try {
                if (f42826m == null) {
                    if (m46329j(context)) {
                        f42826m = new al0(context, VersionInfoParcel.forPackage());
                    } else {
                        f42826m = new bl0();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f42826m;
    }

    /* JADX INFO: renamed from: d */
    public static cl0 m46324d(Context context, VersionInfoParcel versionInfoParcel) {
        synchronized (f42825l) {
            try {
                if (f42828o == null) {
                    boolean z10 = false;
                    if (((Boolean) w50.f58914c.m53280e()).booleanValue()) {
                        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43614P8)).booleanValue() || ((Boolean) w50.f58912a.m53280e()).booleanValue()) {
                            z10 = true;
                        }
                    }
                    if (m46329j(context)) {
                        al0 al0Var = new al0(context, versionInfoParcel);
                        al0Var.m46334l();
                        al0Var.m46333k();
                        f42828o = al0Var;
                    } else if (!z10 || context == null) {
                        f42828o = new bl0();
                    } else {
                        al0 al0Var2 = new al0(context, versionInfoParcel, true);
                        al0Var2.m46334l();
                        al0Var2.m46333k();
                        f42828o = al0Var2;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f42828o;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003b A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x0019, B:11:0x002d, B:14:0x003b, B:15:0x0042), top: B:20:0x0003 }] */
    /* JADX INFO: renamed from: e */
    public static cl0 m46325e(Context context) {
        synchronized (f42825l) {
            try {
                if (f42827n == null) {
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43631Q8)).booleanValue()) {
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43614P8)).booleanValue() || context == null) {
                            f42827n = new bl0();
                        } else {
                            f42827n = new al0(context, VersionInfoParcel.forPackage());
                        }
                    } else {
                        f42827n = new bl0();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f42827n;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0035 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x0019, B:10:0x002b, B:13:0x0035, B:14:0x003c), top: B:19:0x0003 }] */
    /* JADX INFO: renamed from: f */
    public static cl0 m46326f(Context context, VersionInfoParcel versionInfoParcel) {
        synchronized (f42825l) {
            try {
                if (f42827n == null) {
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43631Q8)).booleanValue()) {
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43614P8)).booleanValue()) {
                            f42827n = new bl0();
                        } else {
                            f42827n = new al0(context, versionInfoParcel);
                        }
                    } else {
                        f42827n = new bl0();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f42827n;
    }

    /* JADX INFO: renamed from: g */
    public static String m46327g(Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    /* JADX INFO: renamed from: h */
    public static String m46328h(Throwable th2) {
        return y64.m58145a(C0186f.m862s(m46327g(th2)));
    }

    /* JADX INFO: renamed from: j */
    public static boolean m46329j(Context context) {
        if (context == null) {
            return false;
        }
        synchronized (f42825l) {
            try {
                if (f42829p == null) {
                    f42829p = Boolean.valueOf(C19466x.m93629h().nextInt(100) < ((Integer) C19327a0.m93451c().m58502d(b40.f43433Ee)).intValue());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (f42829p.booleanValue()) {
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43614P8)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.cl0
    /* JADX INFO: renamed from: a */
    public final void mo46330a(Throwable th2, String str, float f10) {
        Throwable th3;
        String packageName;
        ActivityManager.MemoryInfo memoryInfoM859p;
        if (this.f42839j) {
            return;
        }
        Handler handler = C0186f.f763b;
        boolean zM91788g = false;
        if (((Boolean) o60.f53694e.m53280e()).booleanValue()) {
            th3 = th2;
        } else {
            LinkedList linkedList = new LinkedList();
            for (Throwable cause = th2; cause != null; cause = cause.getCause()) {
                linkedList.push(cause);
            }
            th3 = null;
            while (!linkedList.isEmpty()) {
                Throwable th4 = (Throwable) linkedList.pop();
                StackTraceElement[] stackTrace = th4.getStackTrace();
                boolean z10 = ((Boolean) C19327a0.m93451c().m58502d(b40.f44029n3)).booleanValue() && stackTrace != null && stackTrace.length == 0 && C0186f.m864z(th4.getClass().getName());
                ArrayList arrayList = new ArrayList();
                arrayList.add(new StackTraceElement(th4.getClass().getName(), "<filtered>", "<filtered>", 1));
                for (StackTraceElement stackTraceElement : stackTrace) {
                    if (C0186f.m864z(stackTraceElement.getClassName())) {
                        arrayList.add(stackTraceElement);
                        z10 = true;
                    } else {
                        String className = stackTraceElement.getClassName();
                        if (!TextUtils.isEmpty(className) && (className.startsWith("android.") || className.startsWith("java."))) {
                            arrayList.add(stackTraceElement);
                        } else {
                            arrayList.add(new StackTraceElement("<filtered>", "<filtered>", "<filtered>", 1));
                        }
                    }
                }
                if (z10) {
                    th3 = th3 == null ? new Throwable(th4.getMessage()) : new Throwable(th4.getMessage(), th3);
                    th3.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
                }
            }
        }
        if (th3 != null) {
            String name = th2.getClass().getName();
            String strM46327g = m46327g(th2);
            String strM46328h = ((Boolean) C19327a0.m93451c().m58502d(b40.f44108ra)).booleanValue() ? m46328h(th2) : "";
            double d10 = f10;
            double dRandom = Math.random();
            int i10 = f10 > LlmConfig.TEMPERATURE_MIN ? (int) (1.0f / f10) : 1;
            if (dRandom < d10) {
                ArrayList<String> arrayList2 = new ArrayList();
                try {
                    zM91788g = C18881c.m91789a(this.f42831b).m91788g();
                } catch (Throwable th5) {
                    C0195o.m905d("Error fetching instant app info", th5);
                }
                try {
                    packageName = this.f42831b.getPackageName();
                } catch (Throwable unused) {
                    C0195o.m907f("Cannot obtain package name, proceeding.");
                    packageName = NetworkUtil.NETWORK_CLASS_UNKNOWN;
                }
                Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme(SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS).path("//pagead2.googlesyndication.com/pagead/gen_204").appendQueryParameter("is_aia", Boolean.toString(zM91788g)).appendQueryParameter("id", "gmob-apps-report-exception").appendQueryParameter(C11807bt.f67116x, Build.VERSION.RELEASE).appendQueryParameter("api", String.valueOf(Build.VERSION.SDK_INT));
                String str2 = Build.MANUFACTURER;
                String string = Build.MODEL;
                if (!string.startsWith(str2)) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + string.length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(string);
                    string = sb2.toString();
                }
                Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("device", string);
                VersionInfoParcel versionInfoParcel = this.f42834e;
                Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("js", versionInfoParcel.afmaVersion).appendQueryParameter(TtsStatsUploadBag.KEY_APP_ID, packageName).appendQueryParameter("exceptiontype", name).appendQueryParameter("stacktrace", strM46327g).appendQueryParameter("eids", TextUtils.join(SystemInfoUtil.COMMA, C19327a0.m93450b().m55960e())).appendQueryParameter("exceptionkey", str).appendQueryParameter("cl", "982601081").appendQueryParameter("rc", "dev").appendQueryParameter("sampling_rate", Integer.toString(i10)).appendQueryParameter("pb_tm", String.valueOf(o60.f53692c.m53280e()));
                Context context = this.f42831b;
                Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("gmscv", String.valueOf(C8648d.m45663f().m45664a(context))).appendQueryParameter("lite", true != versionInfoParcel.isLiteSdk ? "0" : "1");
                if (!TextUtils.isEmpty(strM46328h)) {
                    builderAppendQueryParameter4.appendQueryParameter("hash", strM46328h);
                }
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43733W8)).booleanValue() && (memoryInfoM859p = C0186f.m859p(context)) != null) {
                    builderAppendQueryParameter4.appendQueryParameter("available_memory", Long.toString(memoryInfoM859p.availMem));
                    builderAppendQueryParameter4.appendQueryParameter("total_memory", Long.toString(memoryInfoM859p.totalMem));
                    builderAppendQueryParameter4.appendQueryParameter("is_low_memory", true != memoryInfoM859p.lowMemory ? "0" : "1");
                }
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43716V8)).booleanValue()) {
                    String str3 = this.f42836g;
                    if (!TextUtils.isEmpty(str3)) {
                        builderAppendQueryParameter4.appendQueryParameter("countrycode", str3);
                    }
                    String str4 = this.f42837h;
                    if (!TextUtils.isEmpty(str4)) {
                        builderAppendQueryParameter4.appendQueryParameter("psv", str4);
                    }
                    PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
                    if (currentWebViewPackage != null) {
                        builderAppendQueryParameter4.appendQueryParameter("wvvc", Integer.toString(currentWebViewPackage.versionCode));
                        builderAppendQueryParameter4.appendQueryParameter("wvvn", currentWebViewPackage.versionName);
                        builderAppendQueryParameter4.appendQueryParameter("wvpn", currentWebViewPackage.packageName);
                    }
                }
                PackageInfo packageInfo = this.f42835f;
                if (packageInfo != null) {
                    builderAppendQueryParameter4.appendQueryParameter("appvc", String.valueOf(packageInfo.versionCode));
                    builderAppendQueryParameter4.appendQueryParameter("appvn", packageInfo.versionName);
                }
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44093qd)).booleanValue()) {
                    builderAppendQueryParameter4.appendQueryParameter("uev", y64.m58145a(C0186f.m860q(this.f42831b)));
                }
                arrayList2.add(builderAppendQueryParameter4.toString());
                for (final String str5 : arrayList2) {
                    final C0201u c0201u = new C0201u(this.f42831b, null);
                    this.f42833d.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zk0
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            c0201u.m919b(str5, null);
                        }
                    });
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.cl0
    /* JADX INFO: renamed from: b */
    public final void mo46331b(Throwable th2, String str) {
        if (this.f42839j) {
            return;
        }
        mo46330a(th2, str, 1.0f);
    }

    /* JADX INFO: renamed from: i */
    public final void m46332i(Thread thread, Throwable th2) {
        if (th2 != null) {
            boolean zM864z = false;
            boolean zEquals = false;
            for (Throwable cause = th2; cause != null; cause = cause.getCause()) {
                for (StackTraceElement stackTraceElement : cause.getStackTrace()) {
                    zM864z |= C0186f.m864z(stackTraceElement.getClassName());
                    zEquals |= al0.class.getName().equals(stackTraceElement.getClassName());
                }
            }
            int iIntValue = ((Integer) C19327a0.m93451c().m58502d(b40.f43648R8)).intValue();
            if (iIntValue > 0) {
                if (this.f42840k.size() >= iIntValue) {
                    return;
                }
                String strM46328h = m46328h(th2);
                if (this.f42840k.contains(strM46328h)) {
                    return;
                } else {
                    this.f42840k.add(strM46328h);
                }
            }
            if (!zM864z || zEquals) {
                return;
            }
            if (!this.f42839j) {
                mo46331b(th2, "");
            }
            if (this.f42838i.getAndSet(true) || !((Boolean) w50.f58914c.m53280e()).booleanValue()) {
                return;
            }
            m30.m52605b(this.f42831b);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m46333k() {
        Thread.setDefaultUncaughtExceptionHandler(new wk0(this, Thread.getDefaultUncaughtExceptionHandler()));
    }

    /* JADX INFO: renamed from: l */
    public final void m46334l() {
        Thread thread = Looper.getMainLooper().getThread();
        if (thread == null) {
            return;
        }
        synchronized (this.f42830a) {
            this.f42832c.put(thread, Boolean.TRUE);
        }
        thread.setUncaughtExceptionHandler(new yk0(this, thread.getUncaughtExceptionHandler()));
    }

    public al0(Context context, VersionInfoParcel versionInfoParcel, boolean z10) {
        this(context, versionInfoParcel);
        this.f42839j = true;
    }
}
