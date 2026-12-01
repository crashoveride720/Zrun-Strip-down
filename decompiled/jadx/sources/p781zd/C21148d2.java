package p781zd;

import ae.C0186f;
import ae.C0192l;
import ae.C0195o;
import ae.EnumC0200t;
import ae.InterfaceC0185e;
import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.KeyguardManager;
import android.app.LocaleManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.widget.AbsListView;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import androidx.core.view.InterfaceC0815p0;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.google.android.gms.ads.impl.R$string;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.C8660h;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.c53;
import com.google.android.gms.internal.ads.cx0;
import com.google.android.gms.internal.ads.d50;
import com.google.android.gms.internal.ads.ez1;
import com.google.android.gms.internal.ads.hi5;
import com.google.android.gms.internal.ads.i22;
import com.google.android.gms.internal.ads.j22;
import com.google.android.gms.internal.ads.jf4;
import com.google.android.gms.internal.ads.jv0;
import com.google.android.gms.internal.ads.km0;
import com.google.android.gms.internal.ads.o60;
import com.google.android.gms.internal.ads.s30;
import com.google.android.gms.internal.ads.tm3;
import com.google.android.gms.internal.ads.u54;
import com.google.android.gms.internal.ads.w64;
import com.google.android.gms.internal.ads.y64;
import com.google.android.gms.internal.ads.yx0;
import com.google.android.gms.internal.ads.z43;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.ccg.C11902a;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.ByteArrayInputStream;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p332fe.C13667d;
import p501o.C16619d;
import p518og.InterfaceFutureC16850n;
import p604rd.C18104m;
import p641te.C18881c;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.C19466x;
import se.C18465d;
import se.C18468g;
import se.C18470i;
import se.C18480s;

/* JADX INFO: renamed from: zd.d2 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21148d2 {

    /* JADX INFO: renamed from: l */
    public static final tm3 f102776l = new HandlerC21187n1(Looper.getMainLooper());

    /* JADX INFO: renamed from: g */
    public String f102783g;

    /* JADX INFO: renamed from: h */
    public volatile String f102784h;

    /* JADX INFO: renamed from: a */
    public final AtomicReference f102777a = new AtomicReference(null);

    /* JADX INFO: renamed from: b */
    public final AtomicReference f102778b = new AtomicReference(null);

    /* JADX INFO: renamed from: c */
    public final AtomicReference f102779c = new AtomicReference(new Bundle());

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f102780d = new AtomicBoolean();

    /* JADX INFO: renamed from: e */
    public boolean f102781e = true;

    /* JADX INFO: renamed from: f */
    public final Object f102782f = new Object();

    /* JADX INFO: renamed from: i */
    public boolean f102785i = false;

    /* JADX INFO: renamed from: j */
    public boolean f102786j = false;

    /* JADX INFO: renamed from: k */
    public final Executor f102787k = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: A */
    public static int m98797A(int i10) {
        if (i10 >= 5000) {
            return i10;
        }
        if (i10 <= 0) {
            return 60000;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 86);
        sb2.append("HTTP timeout too low: ");
        sb2.append(i10);
        sb2.append(" milliseconds. Reverting to default timeout: 60000 milliseconds.");
        String string = sb2.toString();
        int i11 = C21183m1.f102850b;
        C0195o.m907f(string);
        return 60000;
    }

    /* JADX INFO: renamed from: B */
    public static final int[] m98798B(Activity activity) {
        int[] iArrM98844v = m98844v(activity);
        return new int[]{C19466x.m93622a().m868l(activity, iArrM98844v[0]), C19466x.m93622a().m868l(activity, iArrM98844v[1])};
    }

    /* JADX INFO: renamed from: C */
    public static final boolean m98799C(View view, Context context) {
        Context applicationContext = context.getApplicationContext();
        return m98846x(view, applicationContext != null ? (PowerManager) applicationContext.getSystemService("power") : null, m98801E(context));
    }

    /* JADX INFO: renamed from: D */
    public static final void m98800D(Context context, Intent intent, j22 j22Var, String str) {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43969jf)).booleanValue() || !(context instanceof yx0)) {
            m98847y(context, intent);
            return;
        }
        try {
            Uri data = intent.getData();
            if (data != null && data.toString() != null) {
                if (data.toString().matches((String) C19327a0.m93451c().m58502d(b40.f44005lf))) {
                    ((yx0) context).m58425a(intent, 236);
                    if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43987kf)).booleanValue() || j22Var == null) {
                        return;
                    }
                    i22 i22VarM51083a = j22Var.m51083a();
                    i22VarM51083a.m50570c(C11902a.f67838w, "hila");
                    i22VarM51083a.m50570c("gqi", y64.m58145a(str));
                    i22VarM51083a.m50573f();
                    return;
                }
            }
            m98847y(context, intent);
        } catch (ActivityNotFoundException e10) {
            e = e10;
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Error occurred while starting activity for result", e);
            C19070s.m92446l().m57511l(e, "AdUtil.startActivityForResult");
            m98847y(context, intent);
        } catch (SecurityException e11) {
            e = e11;
            int i11 = C21183m1.f102850b;
            C0195o.m905d("Error occurred while starting activity for result", e);
            C19070s.m92446l().m57511l(e, "AdUtil.startActivityForResult");
            m98847y(context, intent);
        } catch (Exception e12) {
            int i12 = C21183m1.f102850b;
            C0195o.m905d("Error occurred while starting activity for result", e12);
            C19070s.m92446l().m57511l(e12, "AdUtil.startActivityForResult");
            m98847y(context, intent);
        }
    }

    /* JADX INFO: renamed from: E */
    public static KeyguardManager m98801E(Context context) {
        Object systemService = context.getSystemService("keyguard");
        if (systemService == null || !(systemService instanceof KeyguardManager)) {
            return null;
        }
        return (KeyguardManager) systemService;
    }

    /* JADX INFO: renamed from: F */
    public static boolean m98802F(String str, AtomicReference atomicReference, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Pattern patternCompile = (Pattern) atomicReference.get();
            if (patternCompile == null || !str2.equals(patternCompile.pattern())) {
                patternCompile = Pattern.compile(str2);
                atomicReference.set(patternCompile);
            }
            return patternCompile.matcher(str).matches();
        } catch (PatternSyntaxException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: G */
    public static String m98803G(Bundle bundle) {
        if (bundle == null) {
            return "";
        }
        String string = bundle.getString("com.google.android.gms.ads.APPLICATION_ID");
        if (TextUtils.isEmpty(string)) {
            return "";
        }
        return (string.matches("^ca-app-pub-[0-9]{16}~[0-9]{10}$") || string.matches("^/\\d+~.+$")) ? string : "";
    }

    /* JADX INFO: renamed from: H */
    public static Bundle m98804H(Context context) throws RemoteException {
        try {
            return C18881c.m91789a(context).m91784c(context.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException | NullPointerException e10) {
            C21183m1.m98903l("Error getting metadata", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: I */
    public static final void m98805I(Context context, Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    /* JADX INFO: renamed from: J */
    public static final void m98806J(C16619d.d dVar, Bundle bundle) {
        if (bundle.isEmpty()) {
            return;
        }
        int i10 = bundle.getInt(C11807bt.f67029aM, -1);
        if (i10 >= 0) {
            dVar.m83289d(i10);
        }
        int i11 = bundle.getInt("cbp", -1);
        if (i11 < 0 || i11 > 2) {
            return;
        }
        dVar.m83287b(i11);
    }

    /* JADX INFO: renamed from: K */
    public static final void m98807K(Context context, Intent intent) {
        try {
            context.startActivity(intent);
        } catch (Throwable unused) {
            intent.addFlags(268435456);
            context.startActivity(intent);
        }
    }

    /* JADX INFO: renamed from: L */
    public static final String m98808L(final Context context, String str) {
        String strReplace;
        String str2;
        if (str == null) {
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43918h)).booleanValue()) {
                return m98819d0();
            }
            C19070s.m92446l().m57511l(new Exception("null afmaVersion"), "AdUtil.getUserAgent");
            str = VersionInfoParcel.forPackage().afmaVersion;
        }
        try {
            C21159g1 c21159g1M98870a = C21159g1.m98870a();
            if (TextUtils.isEmpty(c21159g1M98870a.f102813a)) {
                if (C18465d.m89626a()) {
                    str2 = (String) C21147d1.m98796a(context, new Callable() { // from class: zd.e1
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ Object call() {
                            Context context2 = context;
                            SharedPreferences sharedPreferences = context2.getSharedPreferences("admob_user_agent", 0);
                            String string = sharedPreferences.getString("user_agent", "");
                            if (!TextUtils.isEmpty(string)) {
                                C21183m1.m98902k("User agent is already initialized on Google Play Services.");
                                return string;
                            }
                            C21183m1.m98902k("User agent is not initialized on Google Play Services. Initializing.");
                            String defaultUserAgent = WebSettings.getDefaultUserAgent(context2);
                            C18480s.m89666a(context2, sharedPreferences.edit().putString("user_agent", defaultUserAgent), "admob_user_agent");
                            return defaultUserAgent;
                        }
                    });
                } else {
                    final Context contextM45673c = C8660h.m45673c(context);
                    str2 = (String) C21147d1.m98796a(context, new Callable() { // from class: zd.f1
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ Object call() {
                            SharedPreferences sharedPreferences;
                            Context context2 = contextM45673c;
                            Context context3 = context;
                            boolean z10 = false;
                            if (context2 != null) {
                                C21183m1.m98902k("Attempting to read user agent from Google Play Services.");
                                sharedPreferences = context2.getSharedPreferences("admob_user_agent", 0);
                            } else {
                                C21183m1.m98902k("Attempting to read user agent from local cache.");
                                sharedPreferences = context3.getSharedPreferences("admob_user_agent", 0);
                                z10 = true;
                            }
                            String string = sharedPreferences.getString("user_agent", "");
                            if (!TextUtils.isEmpty(string)) {
                                return string;
                            }
                            C21183m1.m98902k("Reading user agent from WebSettings");
                            String defaultUserAgent = WebSettings.getDefaultUserAgent(context3);
                            if (z10) {
                                sharedPreferences.edit().putString("user_agent", defaultUserAgent).apply();
                                C21183m1.m98902k("Persisting user agent.");
                            }
                            return defaultUserAgent;
                        }
                    });
                }
                c21159g1M98870a.f102813a = str2;
            }
            strReplace = c21159g1M98870a.f102813a;
        } catch (Exception unused) {
            strReplace = null;
        }
        if (TextUtils.isEmpty(strReplace)) {
            strReplace = WebSettings.getDefaultUserAgent(context);
        }
        if (TextUtils.isEmpty(strReplace)) {
            strReplace = m98819d0();
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44258zg)).booleanValue()) {
            String str3 = Build.VERSION.RELEASE;
            String str4 = Build.MODEL;
            String str5 = Build.ID;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 10 + String.valueOf(str4).length() + 7 + String.valueOf(str5).length());
            sb2.append("Android ");
            sb2.append(str3);
            sb2.append("; ");
            sb2.append(str4);
            sb2.append(" Build/");
            sb2.append(str5);
            strReplace = strReplace.replace("Android 10; K", sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(strReplace).length() + 10 + String.valueOf(str).length());
        sb3.append(strReplace);
        sb3.append(" (Mobile; ");
        sb3.append(str);
        String string = sb3.toString();
        try {
            if (C18881c.m91789a(context).m91788g()) {
                StringBuilder sb4 = new StringBuilder(string.length() + 4);
                sb4.append(string);
                sb4.append(";aia");
                string = sb4.toString();
            }
        } catch (Exception e10) {
            C19070s.m92446l().m57511l(e10, "AdUtil.getUserAgent");
        }
        return string.concat(")");
    }

    /* JADX INFO: renamed from: U */
    public static List m98809U() {
        s30 s30Var = b40.f43792a;
        List listM55961f = C19327a0.m93450b().m55961f();
        ArrayList arrayList = new ArrayList();
        Iterator it = listM55961f.iterator();
        while (it.hasNext()) {
            Iterator it2 = w64.m57262a(u54.m56421d(',')).m57267f((String) it.next()).iterator();
            while (it2.hasNext()) {
                try {
                    arrayList.add(Long.valueOf((String) it2.next()));
                } catch (NumberFormatException unused) {
                    C21183m1.m98902k("Experiment ID is not a number");
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: V */
    public static C21220y1 m98810V(Context context) {
        if (Build.VERSION.SDK_INT < 33) {
            Locale locale = context.getResources().getConfiguration().getLocales().get(0);
            return new C21220y1(locale.getLanguage(), locale.getCountry());
        }
        C21220y1 c21220y1 = new C21220y1(Locale.getDefault().getLanguage(), Locale.getDefault().getCountry());
        try {
            LocaleManager localeManagerM98789a = C21140b2.m98789a(context.getSystemService(C21136a2.m98780a()));
            if (localeManagerM98789a == null || localeManagerM98789a.getSystemLocales().isEmpty()) {
                return c21220y1;
            }
            Locale locale2 = localeManagerM98789a.getSystemLocales().get(0);
            return new C21220y1(locale2.getLanguage(), locale2.getCountry());
        } catch (Throwable th2) {
            C19070s.m92446l().m57511l(th2, "AdUtil.getSystemDefaultLocale");
            return c21220y1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0007  */
    /* JADX INFO: renamed from: Z */
    public static final boolean m98811Z(View view) {
        Activity activity;
        View rootView = view.getRootView();
        if (rootView == null) {
            activity = null;
        } else {
            Context context = rootView.getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
        }
        if (activity == null) {
            return false;
        }
        Window window = activity.getWindow();
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        return (attributes == null || (attributes.flags & 524288) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static final int m98812a(View view) {
        ViewParent parent = view.getParent();
        while (true) {
            if (parent == null) {
                return 0;
            }
            if (parent instanceof ScrollView) {
                return 1;
            }
            if (parent instanceof AbsListView) {
                return 2;
            }
            if (parent instanceof HorizontalScrollView) {
                return 3;
            }
            if (parent instanceof InterfaceC0815p0) {
                return 4;
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44179v9)).booleanValue()) {
                String str = (String) C19327a0.m93451c().m58502d(b40.f44197w9);
                if (TextUtils.isEmpty(str)) {
                    continue;
                } else {
                    for (String str2 : str.split(SystemInfoUtil.COMMA)) {
                        if (parent.getClass().getName().toLowerCase(Locale.ROOT).contains(str2)) {
                            return 5;
                        }
                    }
                }
            }
            parent = parent.getParent();
        }
    }

    /* JADX INFO: renamed from: a0 */
    public static final boolean m98813a0(final Context context, final WebSettings webSettings) {
        C21147d1.m98796a(context, new Callable() { // from class: zd.v1
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                tm3 tm3Var = C21148d2.f102776l;
                String absolutePath = context.getDatabasePath("com.google.android.gms.ads.db").getAbsolutePath();
                WebSettings webSettings2 = webSettings;
                webSettings2.setDatabasePath(absolutePath);
                webSettings2.setDatabaseEnabled(true);
                webSettings2.setDomStorageEnabled(true);
                webSettings2.setDisplayZoomControls(false);
                webSettings2.setBuiltInZoomControls(true);
                webSettings2.setSupportZoom(true);
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43420E1)).booleanValue()) {
                    webSettings2.setTextZoom(100);
                }
                webSettings2.setAllowContentAccess(false);
                return Boolean.TRUE;
            }
        });
        webSettings.setAllowFileAccessFromFileURLs(false);
        webSettings.setAllowUniversalAccessFromFileURLs(false);
        webSettings.setMediaPlaybackRequiresUserGesture(false);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final String m98814b() {
        Resources resourcesM57510k = C19070s.m92446l().m57510k();
        return resourcesM57510k != null ? resourcesM57510k.getString(R$string.f42165s7) : "Test Ad";
    }

    /* JADX INFO: renamed from: b0 */
    public static final void m98815b0(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        Bundle extras = intent.getExtras() != null ? intent.getExtras() : new Bundle();
        extras.putBinder("android.support.customtabs.extra.SESSION", null);
        extras.putString("com.android.browser.application_id", context.getPackageName());
        intent.putExtras(extras);
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC21192p0 m98816c(Context context) {
        try {
            Object objNewInstance = context.getClassLoader().loadClass("com.google.android.gms.ads.internal.util.WorkManagerUtil").getDeclaredConstructor(null).newInstance(null);
            if (objNewInstance instanceof IBinder) {
                IBinder iBinder = (IBinder) objNewInstance;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.util.IWorkManagerUtil");
                return iInterfaceQueryLocalInterface instanceof InterfaceC21192p0 ? (InterfaceC21192p0) iInterfaceQueryLocalInterface : new C21186n0(iBinder);
            }
            int i10 = C21183m1.f102850b;
            C0195o.m904c("Instantiated WorkManagerUtil not instance of IBinder.");
            return null;
        } catch (Exception e10) {
            C19070s.m92446l().m57511l(e10, "Failed to instantiate WorkManagerUtil");
            return null;
        }
    }

    /* JADX INFO: renamed from: c0 */
    public static final String m98817c0(Context context) throws RemoteException {
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        return m98803G(m98804H(context));
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m98818d(Context context, String str) {
        Context contextM51863a = km0.m51863a(context);
        return C18881c.m91789a(contextM51863a).m91783b("android.permission.ACCESS_NETWORK_STATE", contextM51863a.getPackageName()) == 0;
    }

    /* JADX INFO: renamed from: d0 */
    public static final String m98819d0() {
        StringBuilder sb2 = new StringBuilder(256);
        sb2.append("Mozilla/5.0 (Linux; U; Android");
        String str = Build.VERSION.RELEASE;
        if (str != null) {
            sb2.append(" ");
            sb2.append(str);
        }
        sb2.append("; ");
        sb2.append(Locale.getDefault());
        String str2 = Build.DEVICE;
        if (str2 != null) {
            sb2.append("; ");
            sb2.append(str2);
            String str3 = Build.DISPLAY;
            if (str3 != null) {
                sb2.append(" Build/");
                sb2.append(str3);
            }
        }
        sb2.append(") AppleWebKit/533 Version/4.0 Safari/533");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m98820e(Context context) {
        try {
            return C18470i.m89638b(context);
        } catch (NoSuchMethodError unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: e0 */
    public static final String m98821e0() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        if (str2.startsWith(str)) {
            return str2;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 1 + str2.length());
        sb2.append(str);
        sb2.append(" ");
        sb2.append(str2);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m98822f(String str) {
        if (!C0192l.m880j()) {
            return false;
        }
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44140t6)).booleanValue()) {
            return false;
        }
        String str2 = (String) C19327a0.m93451c().m58502d(b40.f44176v6);
        if (!str2.isEmpty()) {
            for (String str3 : str2.split(";")) {
                if (str3.equals(str)) {
                    return false;
                }
            }
        }
        String str4 = (String) C19327a0.m93451c().m58502d(b40.f44158u6);
        if (str4.isEmpty()) {
            return true;
        }
        for (String str5 : str4.split(";")) {
            if (str5.equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f0 */
    public static final Integer m98823f0(Context context) {
        Object systemService = context.getSystemService("display");
        if (systemService instanceof DisplayManager) {
            return Integer.valueOf(((DisplayManager) systemService).getDisplays().length);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m98824g(Context context) {
        KeyguardManager keyguardManagerM98801E;
        return (context == null || (keyguardManagerM98801E = m98801E(context)) == null || !keyguardManagerM98801E.isKeyguardLocked()) ? false : true;
    }

    /* JADX INFO: renamed from: g0 */
    public static final DisplayMetrics m98825g0(WindowManager windowManager) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m98826h(Context context) {
        try {
            context.getClassLoader().loadClass("com.google.android.gms.ads.internal.ClientApi");
            return false;
        } catch (ClassNotFoundException unused) {
            return true;
        } catch (Throwable th2) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Error loading class.", th2);
            C19070s.m92446l().m57511l(th2, "AdUtil.isLiteSdk");
            return false;
        }
    }

    /* JADX INFO: renamed from: h0 */
    public static final int[] m98827h0() {
        return new int[]{0, 0};
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m98828i() {
        int iMyUid = Process.myUid();
        return iMyUid == 0 || iMyUid == 1000;
    }

    /* JADX INFO: renamed from: i0 */
    public static final Map m98829i0(String str) {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                HashSet hashSet = new HashSet();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                if (jSONArrayOptJSONArray != null) {
                    for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i10);
                        if (strOptString != null) {
                            hashSet.add(strOptString);
                        }
                    }
                    map.put(next, hashSet);
                }
            }
            return map;
        } catch (JSONException e10) {
            C19070s.m92446l().m57511l(e10, "AdUtil.getMapOfFileNamesToKeysFromJsonString");
            return map;
        }
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m98830j(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        PowerManager powerManager;
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
            if (activityManager == null || keyguardManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                return false;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (Process.myPid() == runningAppProcessInfo.pid) {
                    return runningAppProcessInfo.importance != 100 || keyguardManager.inKeyguardRestrictedInputMode() || (powerManager = (PowerManager) context.getSystemService("power")) == null || !powerManager.isScreenOn();
                }
            }
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v6, types: [android.view.ViewParent] */
    /* JADX INFO: renamed from: j0 */
    public static final long m98831j0(View view) {
        float f10;
        float fMin = Float.MAX_VALUE;
        do {
            boolean z10 = view instanceof View;
            f10 = LlmConfig.TEMPERATURE_MIN;
            if (!z10) {
                break;
            }
            View view2 = (View) view;
            fMin = Math.min(fMin, view2.getAlpha());
            view = view2.getParent();
        } while (fMin > LlmConfig.TEMPERATURE_MIN);
        if (fMin >= LlmConfig.TEMPERATURE_MIN) {
            f10 = fMin;
        }
        return Math.round(f10 * 100.0f);
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m98832k(Context context) {
        try {
            Bundle bundleM98804H = m98804H(context);
            return TextUtils.isEmpty(m98803G(bundleM98804H)) && !TextUtils.isEmpty(bundleM98804H.getString("com.google.android.gms.ads.INTEGRATION_MANAGER"));
        } catch (RemoteException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k0 */
    public static final WebResourceResponse m98833k0(Context context, String str, String str2) {
        try {
            HashMap map = new HashMap();
            map.put("User-Agent", C19070s.m92441g().m98852P(context, str));
            map.put("Cache-Control", "max-stale=3600");
            String str3 = (String) new C21182m0(context).m98901b(0, str2, map, null).get(60L, TimeUnit.SECONDS);
            if (str3 != null) {
                return new WebResourceResponse("application/javascript", "UTF-8", new ByteArrayInputStream(str3.getBytes(StandardCharsets.UTF_8)));
            }
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Could not fetch MRAID JS.", e10);
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m98834l(Context context) {
        Window window;
        if ((context instanceof Activity) && (window = ((Activity) context).getWindow()) != null && window.getDecorView() != null) {
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            window.getDecorView().getGlobalVisibleRect(rect, null);
            window.getDecorView().getWindowVisibleDisplayFrame(rect2);
            if (rect.bottom != 0 && rect2.bottom != 0 && rect.top == rect2.top) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static final void m98835m(View view, int i10, MotionEvent motionEvent) {
        String strM58511a;
        int i11;
        int iHeight;
        int iWidth;
        String str;
        z43 z43VarMo51491A;
        c53 c53VarMo47972f0;
        View childAt = view;
        int[] iArr = new int[2];
        Rect rect = new Rect();
        try {
            String packageName = childAt.getContext().getPackageName();
            if (childAt instanceof ez1) {
                childAt = ((ez1) childAt).getChildAt(0);
            }
            if ((childAt instanceof C18104m) || (childAt instanceof C13667d)) {
                strM58511a = "NATIVE";
                i11 = 1;
            } else {
                strM58511a = "UNKNOWN";
                i11 = 0;
            }
            if (childAt.getLocalVisibleRect(rect)) {
                iWidth = rect.width();
                iHeight = rect.height();
            } else {
                iHeight = 0;
                iWidth = 0;
            }
            C19070s.m92441g();
            long jM98831j0 = m98831j0(childAt);
            childAt.getLocationOnScreen(iArr);
            int i12 = iArr[0];
            int i13 = iArr[1];
            String str2 = "none";
            if (!(childAt instanceof cx0) || (c53VarMo47972f0 = ((cx0) childAt).mo47972f0()) == null) {
                str = "none";
            } else {
                str = c53VarMo47972f0.f45117b;
                int iHashCode = childAt.hashCode();
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(iHashCode).length());
                sb2.append(str);
                sb2.append(SystemInfoUtil.COLON);
                sb2.append(iHashCode);
                childAt.setContentDescription(sb2.toString());
            }
            if ((childAt instanceof jv0) && (z43VarMo51491A = ((jv0) childAt).mo51491A()) != null) {
                strM58511a = z43.m58511a(z43VarMo51491A.f60743b);
                i11 = z43VarMo51491A.f60749e;
                str2 = z43VarMo51491A.f60711E;
            }
            String str3 = String.format(Locale.US, "<Ad hashCode=%d, package=%s, adNetCls=%s, gwsQueryId=%s, format=%s, impType=%d, class=%s, x=%d, y=%d, width=%d, height=%d, vWidth=%d, vHeight=%d, alpha=%d, state=%s>", Integer.valueOf(childAt.hashCode()), packageName, str2, str, strM58511a, Integer.valueOf(i11), childAt.getClass().getName(), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(childAt.getWidth()), Integer.valueOf(childAt.getHeight()), Integer.valueOf(iWidth), Integer.valueOf(iHeight), Long.valueOf(jM98831j0), Integer.toString(i10, 2));
            int i14 = C21183m1.f102850b;
            C0195o.m906e(str3);
        } catch (Exception e10) {
            int i15 = C21183m1.f102850b;
            C0195o.m905d("Failure getting view location.", e10);
        }
    }

    /* JADX INFO: renamed from: n */
    public static final AlertDialog.Builder m98836n(Context context) {
        C19070s.m92444j();
        return new AlertDialog.Builder(context, R.style.Theme.Material.Dialog.Alert);
    }

    /* JADX INFO: renamed from: o */
    public static final void m98837o(Context context, String str, String str2) {
        new C21207u0(context, str, str2, null, null).mo54002b();
    }

    /* JADX INFO: renamed from: p */
    public static final void m98838p(Context context, Throwable th2) {
        if (context == null) {
            return;
        }
        try {
            if (((Boolean) o60.f53691b.m53280e()).booleanValue()) {
                C18468g.m89635a(context, th2);
            }
        } catch (IllegalStateException unused) {
        }
    }

    /* JADX INFO: renamed from: q */
    public static final void m98839q(Context context, z43 z43Var, j22 j22Var) {
        i22 i22VarM51083a = j22Var.m51083a();
        i22VarM51083a.m50570c(C11902a.f67838w, "can_show");
        C19070s.m92441g();
        i22VarM51083a.m50570c("foreground", true != m98830j(context) ? "1" : "0");
        i22VarM51083a.m50570c("fg_al", true == C19070s.m92445k().m52521f() ? "1" : "0");
        if (z43Var != null) {
            List list = z43Var.f60779t;
            if (!list.isEmpty()) {
                i22VarM51083a.m50570c("ancn", (String) list.get(0));
            }
            i22VarM51083a.m50570c("ad_format", z43.m58511a(z43Var.f60743b));
        }
        i22VarM51083a.m50571d();
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m98840r(z43 z43Var) {
        return ((Boolean) C19327a0.m93451c().m58502d(b40.f43417Df)).booleanValue() && z43Var != null && z43Var.f60749e == 4;
    }

    /* JADX INFO: renamed from: s */
    public static final int m98841s(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e10) {
            String strConcat = "Could not parse value:".concat(e10.toString());
            int i10 = C21183m1.f102850b;
            C0195o.m907f(strConcat);
            return 0;
        }
    }

    /* JADX INFO: renamed from: t */
    public static final Map m98842t(Uri uri) {
        String encodedQuery;
        if (uri == null) {
            return null;
        }
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44205x)).booleanValue()) {
            HashMap map = new HashMap();
            for (String str : uri.getQueryParameterNames()) {
                if (!TextUtils.isEmpty(str)) {
                    map.put(str, uri.getQueryParameter(str));
                }
            }
            return map;
        }
        HashMap map2 = new HashMap();
        if (!uri.isOpaque() && (encodedQuery = uri.getEncodedQuery()) != null) {
            int i10 = 0;
            while (true) {
                int iIndexOf = encodedQuery.indexOf(38, i10);
                int length = encodedQuery.length();
                if (iIndexOf != -1) {
                    length = iIndexOf;
                }
                int iIndexOf2 = encodedQuery.indexOf(61, i10);
                if (iIndexOf2 > length || iIndexOf2 == -1) {
                    iIndexOf2 = length;
                }
                map2.put(Uri.decode(encodedQuery.substring(i10, iIndexOf2)), iIndexOf2 == length ? "" : Uri.decode(encodedQuery.substring(iIndexOf2 + 1, length)));
                if (iIndexOf == -1) {
                    break;
                }
                i10 = iIndexOf + 1;
            }
        }
        return map2;
    }

    /* JADX INFO: renamed from: v */
    public static final int[] m98844v(Activity activity) {
        View viewFindViewById;
        Window window = activity.getWindow();
        return (window == null || (viewFindViewById = window.findViewById(R.id.content)) == null) ? m98827h0() : new int[]{viewFindViewById.getWidth(), viewFindViewById.getHeight()};
    }

    /* JADX INFO: renamed from: w */
    public static final int[] m98845w(Activity activity) {
        View viewFindViewById;
        Window window = activity.getWindow();
        int[] iArrM98827h0 = (window == null || (viewFindViewById = window.findViewById(R.id.content)) == null) ? m98827h0() : new int[]{viewFindViewById.getTop(), viewFindViewById.getBottom()};
        return new int[]{C19466x.m93622a().m868l(activity, iArrM98827h0[0]), C19466x.m93622a().m868l(activity, iArrM98827h0[1])};
    }

    /* JADX INFO: renamed from: x */
    public static final boolean m98846x(View view, PowerManager powerManager, KeyguardManager keyguardManager) {
        boolean z10 = C19070s.m92441g().f102781e || keyguardManager == null || !keyguardManager.inKeyguardRestrictedInputMode() || m98811Z(view);
        long jM98831j0 = m98831j0(view);
        if (view.getVisibility() != 0 || !view.isShown() || ((powerManager != null && !powerManager.isScreenOn()) || !z10)) {
            return false;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43885f2)).booleanValue() && !view.getLocalVisibleRect(new Rect()) && !view.getGlobalVisibleRect(new Rect())) {
            return false;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44110rc)).booleanValue()) {
            if (jM98831j0 < ((Integer) C19327a0.m93451c().m58502d(b40.f44146tc)).intValue()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: y */
    public static final void m98847y(Context context, Intent intent) {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43635Qc)).booleanValue()) {
            m98807K(context, intent);
            return;
        }
        try {
            m98807K(context, intent);
        } catch (SecurityException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m908g("", e10);
            C19070s.m92446l().m57511l(e10, "AdUtil.startActivityWithUnknownContext");
        }
    }

    /* JADX INFO: renamed from: z */
    public static final void m98848z(Context context, Uri uri) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            Bundle bundle = new Bundle();
            intent.putExtras(bundle);
            m98815b0(context, intent);
            bundle.putString("com.android.browser.application_id", context.getPackageName());
            context.startActivity(intent);
            String string = uri.toString();
            StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 26);
            sb2.append("Opening ");
            sb2.append(string);
            sb2.append(" in a new browser.");
            String string2 = sb2.toString();
            int i10 = C21183m1.f102850b;
            C0195o.m902a(string2);
        } catch (ActivityNotFoundException e10) {
            int i11 = C21183m1.f102850b;
            C0195o.m905d("No browser is found.", e10);
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m98849M(Context context, String str, boolean z10, HttpURLConnection httpURLConnection, boolean z11, int i10) {
        int iM98797A = m98797A(i10);
        StringBuilder sb2 = new StringBuilder(String.valueOf(iM98797A).length() + 28);
        sb2.append("HTTP timeout: ");
        sb2.append(iM98797A);
        sb2.append(" milliseconds.");
        String string = sb2.toString();
        int i11 = C21183m1.f102850b;
        C0195o.m906e(string);
        httpURLConnection.setConnectTimeout(iM98797A);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setReadTimeout(iM98797A);
        if (TextUtils.isEmpty(httpURLConnection.getRequestProperty("User-Agent"))) {
            httpURLConnection.setRequestProperty("User-Agent", m98852P(context, str));
        }
        httpURLConnection.setUseCaches(false);
    }

    @SuppressLint({"UnprotectedReceiver"})
    /* JADX INFO: renamed from: N */
    public final boolean m98850N(Context context) {
        if (this.f102785i) {
            return false;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        b40.m46816a(context);
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43618Pc)).booleanValue() || Build.VERSION.SDK_INT < 33) {
            context.getApplicationContext().registerReceiver(new C21223z1(this, null), intentFilter);
        } else {
            context.getApplicationContext().registerReceiver(new C21223z1(this, null), intentFilter, 4);
        }
        this.f102785i = true;
        return true;
    }

    @SuppressLint({"UnprotectedReceiver"})
    /* JADX INFO: renamed from: O */
    public final boolean m98851O(Context context) {
        if (this.f102786j) {
            return false;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.ads.intent.DEBUG_LOGGING_ENABLEMENT_CHANGED");
        b40.m46816a(context);
        byte[] bArr = null;
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43618Pc)).booleanValue() || Build.VERSION.SDK_INT < 33) {
            context.getApplicationContext().registerReceiver(new C21217x1(this, bArr), intentFilter);
        } else {
            context.getApplicationContext().registerReceiver(new C21217x1(this, bArr), intentFilter, 4);
        }
        this.f102786j = true;
        return true;
    }

    /* JADX INFO: renamed from: P */
    public final String m98852P(Context context, String str) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43860dd)).booleanValue()) {
            if (this.f102784h != null) {
                return this.f102784h;
            }
            String strM98808L = m98808L(context, str);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43918h)).booleanValue() && str == null) {
                return strM98808L;
            }
            this.f102784h = strM98808L;
            return strM98808L;
        }
        synchronized (this.f102782f) {
            try {
                String str2 = this.f102783g;
                if (str2 != null) {
                    return str2;
                }
                String strM98808L2 = m98808L(context, str);
                if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43918h)).booleanValue() || str != null) {
                    this.f102783g = strM98808L2;
                }
                return strM98808L2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    public final InterfaceFutureC16850n m98853Q(final Uri uri) {
        return jf4.m51321d(new Callable() { // from class: zd.w1
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                tm3 tm3Var = C21148d2.f102776l;
                C19070s.m92441g();
                return C21148d2.m98842t(uri);
            }
        }, this.f102787k);
    }

    /* JADX INFO: renamed from: R */
    public final void m98854R(final Context context, final String str, String str2, Bundle bundle, boolean z10) {
        C19070s.m92441g();
        bundle.putString("device", m98821e0());
        s30 s30Var = b40.f43792a;
        bundle.putString("eids", TextUtils.join(SystemInfoUtil.COMMA, C19327a0.m93450b().m55960e()));
        if (bundle.isEmpty()) {
            int i10 = C21183m1.f102850b;
            C0195o.m902a("Empty or null bundle.");
        } else {
            final String str3 = (String) C19327a0.m93451c().m58502d(b40.f44074pc);
            if (!this.f102780d.getAndSet(true)) {
                this.f102779c.set(C21145d.m98795c(context, str3, new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: zd.u1
                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                    public final /* synthetic */ void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str4) {
                        this.f102924a.m98857W(context, str3, sharedPreferences, str4);
                    }
                }));
            }
            bundle.putAll((Bundle) this.f102779c.get());
        }
        C19466x.m93622a();
        C0186f.m853d(context, str, "gmob-apps", bundle, true, new InterfaceC0185e() { // from class: zd.t1
            @Override // ae.InterfaceC0185e
            /* JADX INFO: renamed from: h */
            public final /* synthetic */ EnumC0200t mo845h(String str4) {
                tm3 tm3Var = C21148d2.f102776l;
                C19070s.m92441g();
                C21148d2.m98837o(context, str, str4);
                return EnumC0200t.SUCCESS;
            }
        });
    }

    /* JADX INFO: renamed from: S */
    public final boolean m98855S(String str) {
        return m98802F(str, this.f102777a, (String) C19327a0.m93451c().m58502d(b40.f43742X0));
    }

    /* JADX INFO: renamed from: T */
    public final boolean m98856T(String str) {
        return m98802F(str, this.f102778b, (String) C19327a0.m93451c().m58502d(b40.f43759Y0));
    }

    /* JADX INFO: renamed from: W */
    public final /* synthetic */ void m98857W(Context context, String str, SharedPreferences sharedPreferences, String str2) {
        this.f102779c.set(C21145d.m98794b(context, str));
    }

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ void m98858X(boolean z10) {
        this.f102781e = z10;
    }

    /* JADX INFO: renamed from: Y */
    public final int m98859Y(Context context, Uri uri, Bundle bundle) {
        if (context == null) {
            C21183m1.m98902k("Trying to open chrome custom tab on a null context");
            return 3;
        }
        if (!(context instanceof Activity)) {
            m98805I(context, uri);
            return 2;
        }
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43611P5)).booleanValue()) {
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43577N5)).booleanValue()) {
                m98805I(context, uri);
                return 9;
            }
            d50 d50Var = new d50();
            d50Var.m48065d(new C21202s1(this, d50Var, bundle, context, uri));
            d50Var.m48066e((Activity) context);
            return 5;
        }
        C16619d.d dVar = new C16619d.d(C19070s.m92452r().m46829d());
        m98806J(dVar, bundle);
        C16619d c16619dM83286a = dVar.m83286a();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43853d6)).booleanValue()) {
            C19466x.m93622a();
            if (C0186f.m848C()) {
                return 5;
            }
        }
        c16619dM83286a.f86409a.setPackage(hi5.m50365a(context));
        c16619dM83286a.m83282a(context, uri);
        return 5;
    }
}
