package com.zijun.zrun;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.provider.Settings;
import android.view.View;
import android.view.WindowManager;
import bo.InterfaceC2014e;
import ca.C2159b;
import cl.C2238b;
import co.C2524c;
import com.artillery.wechat.WeChatHelper;
import com.artillery.wechat.model.SliderVerificationListener;
import com.artillery.wechat.model.SliderVerificationState;
import com.artillery.wechat.model.WxAccountState;
import com.baidu.p055ar.constants.HttpConstants;
import com.jieli.watchtool.JLBluetoothHelper;
import com.kongzue.dialogx.DialogX;
import com.kongzue.dialogx.util.TextInfo;
import com.tencent.mmkv.MMKV;
import com.zijun.zrun.MyApp;
import com.zijun.zrun.core.services.AppService;
import com.zijun.zrun.core.services.NotificationReceiver;
import com.zijun.zrun.core.services.SliderVerificationReminderService;
import com.zijun.zrun.p266ui.wechatverify.WeChatVerifyBridgeActivity;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15526s;
import kotlin.jvm.internal.C15532y;
import kotlin.reflect.InterfaceC15545k;
import la.C15670a;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import okhttp3.OkHttpClient;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p366ha.C14198a;
import p394ig.C14623f;
import p394ig.InterfaceC14620c;
import p421jl.C15020q2;
import p467lq.C15836a;
import p522ok.C16871a;
import p585ql.C17719b;
import p585ql.C17726d0;
import p585ql.C17762r;
import p588qo.C17790a;
import p588qo.InterfaceC17793d;
import p610rk.C18160i;
import p614rp.C18248r0;
import p683vj.C19531e;
import p683vj.C19533g;
import p685vl.C19550j;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p710wl.C19732c;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20923y2;
import p766yo.InterfaceC20877n0;
import p787zj.C21256b;
import p789zl.C21275b0;
import p789zl.C21283e;
import p789zl.C21295i;
import p789zl.C21319u;
import sl.C18515b;
import to.C18912h;

/* JADX INFO: loaded from: classes5.dex */
public final class MyApp extends Application {

    /* JADX INFO: renamed from: f */
    public static final C12341a f69527f = new C12341a(null);

    /* JADX INFO: renamed from: g */
    public static final InterfaceC17793d<Object, MyApp> f69528g = C17790a.f91561a.m87017a();

    /* JADX INFO: renamed from: h */
    public static volatile boolean f69529h;

    /* JADX INFO: renamed from: b */
    public AppService f69531b;

    /* JADX INFO: renamed from: c */
    public int f69532c;

    /* JADX INFO: renamed from: a */
    public final InterfaceC20877n0 f69530a = C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97805c()));

    /* JADX INFO: renamed from: d */
    public final Handler f69533d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: e */
    public final ServiceConnectionC12343c f69534e = new ServiceConnectionC12343c();

    /* JADX INFO: renamed from: com.zijun.zrun.MyApp$b */
    public static final /* synthetic */ class C12342b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f69536a;

        static {
            int[] iArr = new int[SliderVerificationState.values().length];
            try {
                iArr[SliderVerificationState.REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SliderVerificationState.SHOWING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SliderVerificationState.DISMISSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f69536a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.MyApp$c */
    public static final class ServiceConnectionC12343c implements ServiceConnection {
        public ServiceConnectionC12343c() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            componentName.getClass();
            iBinder.getClass();
            MyApp.this.m66877B(((AppService.BinderC12352b) iBinder).m67013a());
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            componentName.getClass();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.MyApp$d */
    public static final class C12344d extends C21256b {
        @Override // p787zj.C21256b
        /* JADX INFO: renamed from: c */
        public void mo66899c(C19531e c19531e) {
            c19531e.getClass();
            C18160i.f93260a.m88473a();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.MyApp$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.MyApp$onCreate$3", m71961f = "MyApp.kt", m71962l = {231}, m71963m = "invokeSuspend")
    public static final class C12345e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69538h;

        /* JADX INFO: renamed from: com.zijun.zrun.MyApp$e$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public static final a<T> f69539a = new a<>();

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(WxAccountState wxAccountState, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C15020q2.m77609Z0().m77785s2(wxAccountState.getStatus().name(), wxAccountState.getWxid());
                return C20221e0.f100007a;
            }
        }

        public C12345e(InterfaceC2014e<? super C12345e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new C12345e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12345e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69538h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<WxAccountState> interfaceC2041k0AccountState = WeChatHelper.Companion.get().accountState();
                InterfaceC2028e<? super WxAccountState> interfaceC2028e = a.f69539a;
                this.f69538h = 1;
                if (interfaceC2041k0AccountState.mo1397a(interfaceC2028e, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.MyApp$f */
    public static final class C12346f implements Application.ActivityLifecycleCallbacks {
        public C12346f() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            activity.getClass();
            if (C21295i.f103124a.m99217c() && C15526s.m79938b(activity.getClass().getSimpleName(), "MainActivity") && WeChatHelper.Companion.get().showPendingSliderVerification(activity)) {
                SliderVerificationReminderService.f69703a.m67055x(MyApp.this);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            activity.getClass();
            bundle.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            activity.getClass();
            MyApp.this.f69532c++;
            MyApp.f69529h = true;
            if (MyApp.this.f69532c == 1) {
                C17762r.f90892k1.m86958a().m86861b3();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            activity.getClass();
            MyApp myApp = MyApp.this;
            myApp.f69532c = C18912h.m91892d(myApp.f69532c - 1, 0);
            MyApp.f69529h = MyApp.this.f69532c > 0;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.MyApp$g */
    public static final class C12347g implements Application.ActivityLifecycleCallbacks {
        public C12347g() {
        }

        /* JADX INFO: renamed from: a */
        public static C20221e0 m66901a() {
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: b */
        public static C20221e0 m66902b(Activity activity) {
            C2238b c2238b = C2238b.f9989a;
            if (c2238b.m9342j()) {
                c2238b.m9347o(activity, new InterfaceC16556a() { // from class: al.h
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return MyApp.C12347g.m66903c();
                    }
                });
            }
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: c */
        public static C20221e0 m66903c() {
            return C20221e0.f100007a;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(final Activity activity) {
            boolean zM99167a;
            InterfaceC14620c interfaceC14620cM76146a;
            activity.getClass();
            if (C15526s.m79938b(activity.getClass().getName(), "com.zijun.zrun.ui.WelcomeActivity")) {
                return;
            }
            boolean zMo58931c = false;
            try {
                zM99167a = C21275b0.f103086a.m99167a("agree_pp_flag", false);
            } catch (Throwable unused) {
                zM99167a = false;
            }
            if (zM99167a) {
                try {
                    interfaceC14620cM76146a = C14623f.m76146a(activity);
                } catch (Throwable unused2) {
                    interfaceC14620cM76146a = null;
                }
                if (interfaceC14620cM76146a != null) {
                    try {
                        zMo58931c = interfaceC14620cM76146a.mo58931c();
                    } catch (Throwable unused3) {
                    }
                }
                if (zMo58931c) {
                    C2238b c2238b = C2238b.f9989a;
                    if (c2238b.m9342j()) {
                        c2238b.m9347o(activity, new InterfaceC16556a() { // from class: al.f
                            @Override // no.InterfaceC16556a
                            public final Object invoke() {
                                return MyApp.C12347g.m66901a();
                            }
                        });
                        return;
                    }
                    String string = MyApp.this.getString(R.string.admob_open_id);
                    string.getClass();
                    c2238b.m9344l(activity, string, new InterfaceC16556a() { // from class: al.g
                        @Override // no.InterfaceC16556a
                        public final Object invoke() {
                            return MyApp.C12347g.m66902b(activity);
                        }
                    });
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            activity.getClass();
            bundle.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            activity.getClass();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66867a(MyApp myApp, View view) {
        myApp.m66876A(view);
    }

    /* JADX INFO: renamed from: b */
    public static C20221e0 m66868b(OkHttpClient.Builder builder) {
        builder.getClass();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.connectTimeout(30L, timeUnit);
        builder.readTimeout(30L, timeUnit);
        builder.writeTimeout(30L, timeUnit);
        C15670a.m80375c(builder, false, null, 2, null);
        C15670a.m80373a(builder, new C18515b(null, null, null, 7, null));
        builder.addInterceptor(new C14198a(false, 0L, 0L, 6, null));
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: c */
    public static void m66869c(final MyApp myApp, final View view) {
        try {
            myApp.startActivity(new Intent(myApp, (Class<?>) WeChatVerifyBridgeActivity.class).addFlags(268435456));
            C15836a.f84054a.m80962q("MyApp").mo80953a("slider verification: overlay launch (delayed)", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("MyApp").mo80955c(e10, "slider verification overlay launch failed", new Object[0]);
        }
        if (view != null) {
            myApp.f69533d.postDelayed(new Runnable() { // from class: al.e
                @Override // java.lang.Runnable
                public final void run() {
                    MyApp.m66867a(this.f1148a, view);
                }
            }, 1000L);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m66870d(MyApp myApp, SliderVerificationState sliderVerificationState) {
        sliderVerificationState.getClass();
        int i10 = C12342b.f69536a[sliderVerificationState.ordinal()];
        if (i10 == 1) {
            C15836a.f84054a.m80962q("MyApp").mo80953a("slider REQUIRED: foreground=%b, canDrawOverlays=%b", Boolean.valueOf(myApp.m66893x()), Boolean.valueOf(Settings.canDrawOverlays(myApp)));
            if (myApp.m66893x()) {
                return;
            }
            myApp.m66878C();
            SliderVerificationReminderService.f69703a.m67056y(myApp);
            return;
        }
        if (i10 == 2) {
            SliderVerificationReminderService.f69703a.m67055x(myApp);
        } else {
            if (i10 != 3) {
                return;
            }
            SliderVerificationReminderService.f69703a.m67054w(myApp);
            C15020q2.m77609Z0().m77767n2();
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m66876A(View view) {
        try {
            ((WindowManager) getSystemService(WindowManager.class)).removeView(view);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m66877B(AppService appService) {
        this.f69531b = appService;
    }

    /* JADX INFO: renamed from: C */
    public final void m66878C() {
        if (C21295i.f103124a.m99217c() && Settings.canDrawOverlays(this)) {
            try {
                final View viewM66879j = m66879j();
                this.f69533d.postDelayed(new Runnable() { // from class: al.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        MyApp.m66869c(this.f1146a, viewM66879j);
                    }
                }, 400L);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q("MyApp").mo80955c(e10, "add BAL helper overlay failed", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final View m66879j() {
        try {
            View view = new View(this);
            view.setBackgroundColor(0);
            ((WindowManager) getSystemService(WindowManager.class)).addView(view, new WindowManager.LayoutParams(1, 1, 2038, 56, -3));
            return view;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("MyApp").mo80955c(e10, "add BAL helper overlay failed", new Object[0]);
            return null;
        }
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: k */
    public final void m66880k() {
        String string = Settings.Secure.getString(getContentResolver(), "enabled_notification_listeners");
        String str = getPackageName() + "/com.zijun.zrun.core.services.NotificationReceiver";
        if (string == null || !C19614g0.m93895a0(string, str, false, 2, null)) {
            return;
        }
        ComponentName componentName = new ComponentName(this, (Class<?>) NotificationReceiver.class);
        PackageManager packageManager = getPackageManager();
        packageManager.setComponentEnabledSetting(componentName, 2, 1);
        packageManager.setComponentEnabledSetting(componentName, 1, 1);
        C15836a.f84054a.m80962q("MyApp").mo80956h("setComponentEnabledSetting", new Object[0]);
    }

    /* JADX INFO: renamed from: l */
    public final AppService m66881l() {
        return this.f69531b;
    }

    /* JADX INFO: renamed from: m */
    public final void m66882m() {
        try {
            C17719b.f90458u.m86435a().m86397A();
            C15836a.f84054a.m80962q("MyApp").mo80956h("AIManager 初始化成功", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("MyApp").mo80955c(e10, "AIManager 初始化失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m66883n() {
        if (m66895z()) {
            try {
                C19550j.m93784b(this);
                C17762r.f90892k1.m86958a().m86955z2(this);
                C15836a.f84054a.m80962q("MyApp").mo80956h("AppBleManager 初始化成功", new Object[0]);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q("MyApp").mo80955c(e10, "AppBleManager 初始化失败", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m66884o() {
        if (m66895z()) {
            C16871a.m84281a().m84282b(this, true);
        }
        JLBluetoothHelper.getInstance().init(this);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        try {
            C17762r.f90892k1.m86958a().m86874e4();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        f69527f.m66898c(this);
        m66887r();
        m66885p();
        m66888s();
        m66886q();
        m66884o();
        m66890u();
        m66883n();
        m66889t();
        C19533g.m93750g(new C12344d());
        m66891v();
        if (C21295i.f103124a.m99217c()) {
            try {
                WeChatHelper.Companion.get().setAutoSliding(false).addSliderVerificationListener(new SliderVerificationListener() { // from class: al.b
                    @Override // com.artillery.wechat.model.SliderVerificationListener
                    public final void onStateChanged(SliderVerificationState sliderVerificationState) {
                        MyApp.m66870d(this.f1145a, sliderVerificationState);
                    }
                });
                try {
                    C20852i.m97865d(this.f69530a, null, null, new C12345e(null), 3, null);
                } catch (Exception e10) {
                    C15836a.f84054a.m80962q("MyApp").mo80955c(e10, "accountState subscribe failed", new Object[0]);
                    C20221e0 c20221e0 = C20221e0.f100007a;
                }
            } catch (Exception e11) {
                C15836a.f84054a.m80962q("MyApp").mo80954b("微信滑块验证接入异常: %s", e11);
            }
        }
        registerActivityLifecycleCallbacks(new C12346f());
        m66880k();
        if (C19614g0.m93891Y("zrun", "google", true)) {
            C2238b.f9989a.m9341i(this);
            registerActivityLifecycleCallbacks(new C12347g());
        }
        if (C21275b0.f103086a.m99167a("agree_pp_flag", false)) {
            C12348a.f69610b.m66908a().m66907d(this);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m66885p() {
        C17726d0.f90531a.m86443c(this);
    }

    /* JADX INFO: renamed from: q */
    public final void m66886q() {
        DialogX.init(this);
        DialogX.DEBUGMODE = false;
        TextInfo textInfo = new TextInfo();
        textInfo.setFontColor(getColor(R.color.theme_color));
        DialogX.okButtonTextInfo = textInfo;
    }

    /* JADX INFO: renamed from: r */
    public final void m66887r() {
        C15836a.f84054a.m80961p(C21319u.f103245l.m99369a(this));
    }

    /* JADX INFO: renamed from: s */
    public final void m66888s() {
        MMKV.m63897u(this);
        m66892w();
    }

    /* JADX INFO: renamed from: t */
    public final void m66889t() {
        if (!C21275b0.f103086a.m99167a("agree_pp_flag", false)) {
            C15836a.f84054a.m80962q("MyApp").mo80959n("用户未同意隐私政策，跳过百度地图初始化", new Object[0]);
            return;
        }
        C21283e c21283e = C21283e.f103103a;
        c21283e.m99198c(this, true);
        c21283e.m99197b(this);
        c21283e.m99196a(this);
        C15836a.f84054a.m80962q("MyApp").mo80953a("百度地图SDK初始化完成", new Object[0]);
    }

    /* JADX INFO: renamed from: u */
    public final void m66890u() {
        C2159b.f9801a.m9174k("https://www.zgntec.com/", this, new InterfaceC16567l() { // from class: al.d
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return MyApp.m66868b((OkHttpClient.Builder) obj);
            }
        });
    }

    /* JADX INFO: renamed from: v */
    public final void m66891v() {
        C19732c.f98433a.m94241a(this, "MyApp.initService", this.f69534e);
    }

    /* JADX INFO: renamed from: w */
    public final void m66892w() {
        C21275b0 c21275b0 = C21275b0.f103086a;
        String strM99174n = c21275b0.m99174n(HttpConstants.HTTP_USER_ID, "");
        if (strM99174n == null || strM99174n.length() == 0) {
            String string = UUID.randomUUID().toString();
            string.getClass();
            c21275b0.m99175p(HttpConstants.HTTP_USER_ID, string);
        } else if (c21275b0.m99167a("agree_pp_flag", false)) {
            m66882m();
        }
    }

    /* JADX INFO: renamed from: x */
    public final boolean m66893x() {
        return f69529h;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m66894y() {
        while (true) {
            boolean z10 = false;
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) getSystemService(ActivityManager.class)).getRunningAppProcesses()) {
                if (C15526s.m79938b(getPackageName(), runningAppProcessInfo.processName)) {
                    if (runningAppProcessInfo.importance == 100) {
                        z10 = true;
                    }
                }
            }
            return z10;
        }
    }

    /* JADX INFO: renamed from: z */
    public final boolean m66895z() {
        ActivityManager activityManager = (ActivityManager) getSystemService(ActivityManager.class);
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses != null) {
            List<ActivityManager.RunningAppProcessInfo> list = runningAppProcesses;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : list) {
                    if (runningAppProcessInfo.pid == iMyPid && C15526s.m79938b(runningAppProcessInfo.processName, getPackageName())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: com.zijun.zrun.MyApp$a */
    public static final class C12341a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ InterfaceC15545k<Object>[] f69535a = {C15512k0.m79895d(new C15532y(C12341a.class, "instance", "getInstance()Lcom/zijun/zrun/MyApp;", 0))};

        public /* synthetic */ C12341a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final MyApp m66896a() {
            return (MyApp) MyApp.f69528g.mo87020b(this, f69535a[0]);
        }

        /* JADX INFO: renamed from: b */
        public final boolean m66897b() {
            return MyApp.f69529h;
        }

        /* JADX INFO: renamed from: c */
        public final void m66898c(MyApp myApp) {
            myApp.getClass();
            MyApp.f69528g.mo87019a(this, f69535a[0], myApp);
        }

        public C12341a() {
        }
    }
}
