package com.zijun.zrun.p266ui;

import android.app.Application;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import android.os.Looper;
import android.view.Window;
import android.widget.ImageView;
import androidx.lifecycle.C1049q;
import bm.AbstractC1862q4;
import bo.InterfaceC2014e;
import cl.C2238b;
import co.C2524c;
import com.jieli.jl_rcsp.constant.Command;
import com.zijun.zrun.C12348a;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.WelcomeActivity;
import java.util.concurrent.TimeUnit;
import ml.InterfaceC16036c2;
import nl.C16513l;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p029b7.C1525f;
import p029b7.C1527h;
import p029b7.C1530k;
import p300e7.C13291b;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p394ig.C14621d;
import p394ig.C14622e;
import p394ig.C14623f;
import p394ig.InterfaceC14619b;
import p394ig.InterfaceC14620c;
import p467lq.C15836a;
import p490n6.C16402c0;
import p490n6.InterfaceC16424r;
import p508o6.C16666h;
import p583qj.C17709h;
import p585ql.C17726d0;
import p614rp.C18248r0;
import p683vj.C19531e;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21283e;
import p789zl.C21307o;
import p789zl.C21328y0;
import pk.EnumC17471d;
import qa.C17650b;

/* JADX INFO: loaded from: classes5.dex */
public final class WelcomeActivity extends AbstractActivityC12349a<AbstractC1862q4> {

    /* JADX INFO: renamed from: h */
    public final Handler f69766h = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: i */
    public boolean f69767i;

    /* JADX INFO: renamed from: j */
    public boolean f69768j;

    /* JADX INFO: renamed from: k */
    public boolean f69769k;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.WelcomeActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.WelcomeActivity$maybeNavigate$1", m71961f = "WelcomeActivity.kt", m71962l = {Command.CMD_GET_EXTERNAL_FLASH_MSG}, m71963m = "invokeSuspend")
    public static final class C12374a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69770h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f69771i;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.WelcomeActivity$a$a */
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f69772a;

            static {
                int[] iArr = new int[EnumC17471d.values().length];
                try {
                    iArr[EnumC17471d.WATCH.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC17471d.PHONE_CASE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC17471d.ALARM_CLOCK.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC17471d.SPEAKER.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC17471d.BAJI.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f69772a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12374a(String str, InterfaceC2014e<? super C12374a> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f69771i = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new C12374a(this.f69771i, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12374a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69770h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC16036c2 interfaceC16036c2Mo66942p = C17726d0.f90531a.m86442b().mo66942p();
                String str = this.f69771i;
                this.f69770h = 1;
                obj = interfaceC16036c2Mo66942p.mo81755a(str, this);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C16513l c16513l = (C16513l) obj;
            if (c16513l != null) {
                int i11 = a.f69772a[EnumC17471d.f89081c.m85423a(c16513l.m83014a()).ordinal()];
                if (i11 == 1 || i11 == 2) {
                    C19531e.m93722s(C17709h.m86336c("/app/MainActivity"), null, null, 3, null);
                } else if (i11 == 3) {
                    C19531e.m93722s(C17709h.m86336c("/app/AudioActivity"), null, null, 3, null);
                } else if (i11 == 4) {
                    C19531e.m93722s(C17709h.m86336c("/app/MainActivity"), null, null, 3, null);
                } else {
                    if (i11 != 5) {
                        C16666h.m83504a();
                        return null;
                    }
                    C19531e.m93722s(C17709h.m86336c("/app/HomeBadgeActivity"), null, null, 3, null);
                }
            } else {
                C19531e.m93722s(C17709h.m86336c("/app/DeviceListActivity"), null, null, 3, null);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static C20221e0 m67145K(final WelcomeActivity welcomeActivity) {
        if (welcomeActivity.f69768j) {
            welcomeActivity.f69766h.removeCallbacksAndMessages(null);
            welcomeActivity.f69768j = false;
        }
        try {
            C2238b.f9989a.getClass();
        } catch (Throwable unused) {
        }
        C2238b c2238b = C2238b.f9989a;
        if (c2238b.m9342j()) {
            c2238b.m9347o(welcomeActivity, new InterfaceC16556a() { // from class: em.r
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return WelcomeActivity.m67146M(this.f75341a);
                }
            });
        } else {
            welcomeActivity.m67159Z();
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: M */
    public static C20221e0 m67146M(WelcomeActivity welcomeActivity) {
        welcomeActivity.m67159Z();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m67147N(WelcomeActivity welcomeActivity) {
        welcomeActivity.m67155V();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O */
    public static C20221e0 m67148O(WelcomeActivity welcomeActivity, C17650b c17650b, long j10) {
        c17650b.getClass();
        welcomeActivity.m67159Z();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: P */
    public static void m67149P(InterfaceC16556a interfaceC16556a, C14622e c14622e) {
        C15836a.f84054a.m80962q("UMP").mo80953a("同意表单已处理", new Object[0]);
        interfaceC16556a.invoke();
    }

    /* JADX INFO: renamed from: Q */
    public static C20221e0 m67150Q(C17650b c17650b, long j10) {
        c17650b.getClass();
        C15836a.f84054a.m80962q("倒计时").mo80953a(String.valueOf(j10), new Object[0]);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: R */
    public static void m67151R(WelcomeActivity welcomeActivity) {
        C15836a.f84054a.m80962q("UMP").mo80959n("ConsentInfo 超时，继续广告流程", new Object[0]);
        welcomeActivity.m67155V();
    }

    /* JADX INFO: renamed from: S */
    public static void m67152S(final WelcomeActivity welcomeActivity) {
        welcomeActivity.m67158Y(new InterfaceC16556a() { // from class: em.n
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return WelcomeActivity.m67147N(this.f75337a);
            }
        });
    }

    /* JADX INFO: renamed from: T */
    public static void m67153T(WelcomeActivity welcomeActivity, C14622e c14622e) {
        C15836a.f84054a.m80962q("UMP").mo80954b("ConsentInfo 更新失败: " + c14622e.m76145a(), new Object[0]);
        welcomeActivity.m67155V();
    }

    /* JADX INFO: renamed from: U */
    public static void m67154U(WelcomeActivity welcomeActivity) {
        C15836a.f84054a.m80962q("AdMob").mo80959n("AppOpenAd 加载超时，进入主页面", new Object[0]);
        welcomeActivity.f69768j = false;
        welcomeActivity.m67159Z();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    /* JADX INFO: renamed from: H */
    public boolean mo66919H() {
        return false;
    }

    /* JADX INFO: renamed from: V */
    public final void m67155V() {
        try {
            C2238b c2238b = C2238b.f9989a;
            Application application = getApplication();
            application.getClass();
            c2238b.m9341i(application);
        } catch (Throwable unused) {
        }
        if (m67156W()) {
            if (!m67157X()) {
                C15836a.f84054a.m80962q("AdMob").mo80959n("当前无网络，直接进入主页面", new Object[0]);
                m67159Z();
                return;
            }
            if (!this.f69768j) {
                this.f69768j = true;
                this.f69766h.postDelayed(new Runnable() { // from class: em.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        WelcomeActivity.m67154U(this.f75338a);
                    }
                }, 6000L);
            }
            String string = getString(R.string.admob_open_id);
            string.getClass();
            C2238b.f9989a.m9344l(this, string, new InterfaceC16556a() { // from class: em.p
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return WelcomeActivity.m67145K(this.f75339a);
                }
            });
        }
    }

    /* JADX INFO: renamed from: W */
    public final boolean m67156W() {
        try {
            return C19614g0.m93891Y("zrun", "google", true);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: X */
    public final boolean m67157X() {
        NetworkCapabilities networkCapabilities;
        try {
            Object systemService = getSystemService("connectivity");
            systemService.getClass();
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                return false;
            }
            return networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(3);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m67158Y(final InterfaceC16556a<C20221e0> interfaceC16556a) {
        if (C14623f.m76146a(this).mo58929a() == 2) {
            C14623f.m76147b(this, new InterfaceC14619b.a() { // from class: em.q
                @Override // p394ig.InterfaceC14619b.a
                /* JADX INFO: renamed from: a */
                public final void mo71953a(C14622e c14622e) {
                    WelcomeActivity.m67149P(interfaceC16556a, c14622e);
                }
            });
        } else {
            interfaceC16556a.invoke();
        }
        if (this.f69767i) {
            this.f69766h.removeCallbacksAndMessages(null);
            this.f69767i = false;
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m67159Z() {
        if (this.f69769k) {
            return;
        }
        this.f69769k = true;
        C21275b0 c21275b0 = C21275b0.f103086a;
        if (c21275b0.m99167a("agree_pp_flag", false)) {
            C21283e.f103103a.m99198c(C21328y0.f103277a.m99414j(), true);
            String strM99174n = c21275b0.m99174n("device_mac", "");
            if (strM99174n == null || strM99174n.length() == 0) {
                C19531e.m93722s(C17709h.m86336c("/app/DeviceListActivity"), null, null, 3, null);
            } else {
                C20852i.m97865d(C1049q.m5330a(this), null, null, new C12374a(strM99174n, null), 3, null);
            }
            C12348a.f69610b.m66908a().m66906c(this);
        } else {
            C19531e.m93722s(C17709h.m86336c("/app/PrivacyPolicyActivity"), null, null, 3, null);
        }
        finish();
    }

    /* JADX INFO: renamed from: a0 */
    public final void m67160a0() {
        try {
            C14621d c14621dM76144a = new C14621d.a().m76144a();
            InterfaceC14620c interfaceC14620cM76146a = C14623f.m76146a(this);
            if (!this.f69767i) {
                this.f69767i = true;
                this.f69766h.postDelayed(new Runnable() { // from class: em.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        WelcomeActivity.m67151R(this.f75334a);
                    }
                }, 5000L);
            }
            interfaceC14620cM76146a.mo58930b(this, c14621dM76144a, new InterfaceC14620c.b() { // from class: em.l
                @Override // p394ig.InterfaceC14620c.b
                /* JADX INFO: renamed from: a */
                public final void mo71951a() {
                    WelcomeActivity.m67152S(this.f75335a);
                }
            }, new InterfaceC14620c.a() { // from class: em.m
                @Override // p394ig.InterfaceC14620c.a
                /* JADX INFO: renamed from: a */
                public final void mo71952a(C14622e c14622e) {
                    WelcomeActivity.m67153T(this.f75336a, c14622e);
                }
            });
        } catch (Throwable th2) {
            C15836a.f84054a.m80962q("UMP").mo80955c(th2, "requestConsentAndProceed 异常", new Object[0]);
            m67155V();
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_welcome;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        Window window = getWindow();
        window.getClass();
        transparentSystemBar2(window);
        ImageView imageView = getMBind().f8624B;
        imageView.getClass();
        Integer numValueOf = Integer.valueOf(R.mipmap.app_logo);
        InterfaceC16424r interfaceC16424rM82562a = C16402c0.m82562a(imageView.getContext());
        C1525f.a aVarM8114r = C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(numValueOf), imageView);
        C1527h.m8096i(aVarM8114r, new C13291b(C21307o.m99311b(24.0f)));
        interfaceC16424rM82562a.mo82643d(aVarM8114r.m8039a());
        if (!m67156W()) {
            C17650b.m86185h0(new C17650b(1L, 1L, TimeUnit.SECONDS, 3L, 0L, 16, null), this, null, 2, null).m86200q0(new InterfaceC16571p() { // from class: em.i
                @Override // no.InterfaceC16571p
                public final Object invoke(Object obj, Object obj2) {
                    return WelcomeActivity.m67150Q((C17650b) obj, ((Long) obj2).longValue());
                }
            }).m86192W(new InterfaceC16571p() { // from class: em.j
                @Override // no.InterfaceC16571p
                public final Object invoke(Object obj, Object obj2) {
                    return WelcomeActivity.m67148O(this.f75333a, (C17650b) obj, ((Long) obj2).longValue());
                }
            }).m86199p0();
        } else if (C21275b0.f103086a.m99167a("agree_pp_flag", false)) {
            m67160a0();
        } else {
            C19531e.m93722s(C17709h.m86336c("/app/PrivacyPolicyActivity"), null, null, 3, null);
            finish();
        }
    }
}
