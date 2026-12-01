package com.zijun.zrun.core.services;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.telephony.TelephonyManager;
import bo.InterfaceC2014e;
import cm.C2285p0;
import co.C2524c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.p055ar.face.algo.FAUEnum;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.zijun.zrun.R;
import com.zijun.zrun.core.services.AppService;
import com.zijun.zrun.p266ui.main.MainActivity;
import com.zijun.zrun.p266ui.main.badge.HomeBadgeActivity;
import java.util.Timer;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.i18n.TextBundle;
import p020ap.InterfaceC1311g;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p382i1.C14448n;
import p467lq.C15836a;
import p549p2.C17381a;
import p585ql.C17762r;
import p614rp.C18248r0;
import p687vo.C19620j0;
import p710wl.C19733d;
import p710wl.C19738i;
import p739xn.C20221e0;
import p739xn.C20224g;
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20835e2;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20917x0;
import p766yo.C20923y2;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21325x;
import pk.EnumC17471d;
import tl.C18902a;

/* JADX INFO: loaded from: classes5.dex */
public final class AppService extends Service {

    /* JADX INFO: renamed from: t */
    public static final C12351a f69656t = new C12351a(null);

    /* JADX INFO: renamed from: d */
    public boolean f69660d;

    /* JADX INFO: renamed from: e */
    public Timer f69661e;

    /* JADX INFO: renamed from: g */
    public final InterfaceC2058w<Boolean> f69663g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC2041k0<Boolean> f69664h;

    /* JADX INFO: renamed from: i */
    public InterfaceC20820b2 f69665i;

    /* JADX INFO: renamed from: j */
    public InterfaceC20820b2 f69666j;

    /* JADX INFO: renamed from: k */
    public final long f69667k;

    /* JADX INFO: renamed from: l */
    public long f69668l;

    /* JADX INFO: renamed from: m */
    public long f69669m;

    /* JADX INFO: renamed from: n */
    public int f69670n;

    /* JADX INFO: renamed from: o */
    public long f69671o;

    /* JADX INFO: renamed from: p */
    public final InterfaceC20877n0 f69672p;

    /* JADX INFO: renamed from: q */
    public final C12355e f69673q;

    /* JADX INFO: renamed from: r */
    public C19733d f69674r;

    /* JADX INFO: renamed from: s */
    public C19738i f69675s;

    /* JADX INFO: renamed from: a */
    public final String f69657a = "AppService";

    /* JADX INFO: renamed from: b */
    public final String f69658b = "PrivacyGate";

    /* JADX INFO: renamed from: c */
    public final BinderC12352b f69659c = new BinderC12352b();

    /* JADX INFO: renamed from: f */
    public final long f69662f = 10000;

    /* JADX INFO: renamed from: com.zijun.zrun.core.services.AppService$b */
    public final class BinderC12352b extends Binder {
        public BinderC12352b() {
        }

        /* JADX INFO: renamed from: a */
        public final AppService m67013a() {
            return AppService.this;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.core.services.AppService$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.services.AppService$executePollingTask$2", m71961f = "AppService.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C12353c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69677h;

        public C12353c(InterfaceC2014e<? super C12353c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AppService.this.new C12353c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12353c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f69677h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            AppService.this.f69670n++;
            AppService.this.f69671o = System.currentTimeMillis();
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q(AppService.this.f69657a).mo80953a("轮询器：执行 (" + AppService.this.f69670n + "次)", new Object[0]);
            C21275b0 c21275b0 = C21275b0.f103086a;
            C21275b0.m99166o(c21275b0, "device_mac", null, 2, null);
            boolean zM99160b = C21275b0.m99160b(c21275b0, "device_bind_state", false, 2, null);
            AppService appService = AppService.this;
            if (zM99160b) {
                appService.f69663g.setValue(C13431b.m71954a(false));
                return C20221e0.f100007a;
            }
            aVar.m80962q(appService.f69657a).mo80953a("设备未绑定，停止轮询", new Object[0]);
            AppService.this.f69663g.setValue(C13431b.m71954a(false));
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.core.services.AppService$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.services.AppService$observeConnectionState$1", m71961f = "AppService.kt", m71962l = {251}, m71963m = "invokeSuspend")
    public static final class C12354d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69679h;

        /* JADX INFO: renamed from: com.zijun.zrun.core.services.AppService$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AppService f69681a;

            public a(AppService appService) {
                this.f69681a = appService;
            }

            /* JADX INFO: renamed from: a */
            public final Object m67014a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                boolean z10 = false;
                C15836a.f84054a.m80962q(this.f69681a.f69657a).mo80953a("连接状态变化: " + i10, new Object[0]);
                boolean zM99160b = C21275b0.m99160b(C21275b0.f103086a, "device_bind_state", false, 2, null);
                if (i10 != C17762r.f90892k1.m86960c() && zM99160b) {
                    z10 = true;
                }
                this.f69681a.m67002B(z10);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m67014a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public C12354d(InterfaceC2014e<? super C12354d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AppService.this.new C12354d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12354d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69679h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<Integer> interfaceC2041k0M86799K1 = C17762r.f90892k1.m86958a().m86799K1();
                    a aVar = new a(AppService.this);
                    this.f69679h = 1;
                    if (interfaceC2041k0M86799K1.mo1397a(aVar, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                throw new C20224g();
            } catch (Exception e10) {
                if (e10 instanceof CancellationException) {
                    C15836a.f84054a.m80962q(AppService.this.f69657a).mo80953a("状态观察协程被取消", new Object[0]);
                } else {
                    C15836a.f84054a.m80962q(AppService.this.f69657a).mo80955c(e10, "状态观察异常", new Object[0]);
                }
                return C20221e0.f100007a;
            }
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.core.services.AppService$e */
    public static final class C12355e extends BroadcastReceiver {

        /* JADX INFO: renamed from: com.zijun.zrun.core.services.AppService$e$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.services.AppService$receiver$1$onReceive$1", m71961f = "AppService.kt", m71962l = {394}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public Object f69683h;

            /* JADX INFO: renamed from: i */
            public Object f69684i;

            /* JADX INFO: renamed from: j */
            public Object f69685j;

            /* JADX INFO: renamed from: k */
            public int f69686k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Intent f69687l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ AppService f69688m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Intent intent, AppService appService, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f69687l = intent;
                this.f69688m = appService;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f69687l, this.f69688m, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f69686k;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    Intent intent = this.f69687l;
                    String stringExtra = intent != null ? intent.getStringExtra("packageName") : null;
                    Intent intent2 = this.f69687l;
                    String stringExtra2 = intent2 != null ? intent2.getStringExtra(MessageBundle.TITLE_ENTRY) : null;
                    Intent intent3 = this.f69687l;
                    String stringExtra3 = intent3 != null ? intent3.getStringExtra(TextBundle.TEXT_ENTRY) : null;
                    C15836a.f84054a.m80962q(this.f69688m.f69657a).mo80953a("接受到消息通知：" + stringExtra3, new Object[0]);
                    if (stringExtra != null && stringExtra2 != null && stringExtra3 != null) {
                        InterfaceC1311g<C2285p0> interfaceC1311gM86860b2 = C17762r.f90892k1.m86958a().m86860b2();
                        C2285p0 c2285p0 = new C2285p0(stringExtra, stringExtra2, stringExtra3);
                        this.f69683h = C13441l.m71974a(stringExtra);
                        this.f69684i = C13441l.m71974a(stringExtra2);
                        this.f69685j = C13441l.m71974a(stringExtra3);
                        this.f69686k = 1;
                        if (interfaceC1311gM86860b2.mo7048t(c2285p0, this) == objM10689f) {
                            return objM10689f;
                        }
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
        }

        public C12355e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C20852i.m97865d(AppService.this.f69672p, C20834e1.m97804b(), null, new a(intent, AppService.this, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.core.services.AppService$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.services.AppService$startPollingCoroutine$1", m71961f = "AppService.kt", m71962l = {199}, m71963m = "invokeSuspend")
    public static final class C12356f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69689h;

        /* JADX INFO: renamed from: com.zijun.zrun.core.services.AppService$f$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AppService f69691a;

            /* JADX INFO: renamed from: com.zijun.zrun.core.services.AppService$f$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.core.services.AppService$startPollingCoroutine$1$1", m71961f = "AppService.kt", m71962l = {FAUEnum.PR_TRACK_FAILED, FAUEnum.PR_TRACK_ERROR}, m71963m = "emit")
            public static final class C21576a extends AbstractC13433d {

                /* JADX INFO: renamed from: h */
                public boolean f69692h;

                /* JADX INFO: renamed from: i */
                public /* synthetic */ Object f69693i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ a<T> f69694j;

                /* JADX INFO: renamed from: k */
                public int f69695k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C21576a(a<? super T> aVar, InterfaceC2014e<? super C21576a> interfaceC2014e) {
                    super(interfaceC2014e);
                    this.f69694j = aVar;
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) {
                    this.f69693i = obj;
                    this.f69695k |= Integer.MIN_VALUE;
                    return this.f69694j.m67015a(false, this);
                }
            }

            public a(AppService appService) {
                this.f69691a = appService;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0099 -> B:24:0x0062). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00a0 -> B:24:0x0062). Please report as a decompilation issue!!! */
            /* JADX INFO: renamed from: a */
            public final Object m67015a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Exception {
                C21576a c21576a;
                long j10;
                if (interfaceC2014e instanceof C21576a) {
                    c21576a = (C21576a) interfaceC2014e;
                    int i10 = c21576a.f69695k;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c21576a.f69695k = i10 - Integer.MIN_VALUE;
                    } else {
                        c21576a = new C21576a(this, interfaceC2014e);
                    }
                } else {
                    c21576a = new C21576a(this, interfaceC2014e);
                }
                Object obj = c21576a.f69693i;
                Object objM10689f = C2524c.m10689f();
                int i11 = c21576a.f69695k;
                try {
                    if (i11 == 0) {
                        C20234p.m95621b(obj);
                        C15836a.f84054a.m80962q(this.f69691a.f69657a).mo80953a("轮询状态变化: " + z10, new Object[0]);
                        if (z10) {
                        }
                        return C20221e0.f100007a;
                    }
                    if (i11 == 1) {
                        z10 = c21576a.f69692h;
                        C20234p.m95621b(obj);
                        j10 = this.f69691a.f69662f;
                        c21576a.f69692h = z10;
                        c21576a.f69695k = 2;
                        if (C20917x0.m98062a(j10, c21576a) != objM10689f) {
                        }
                        return objM10689f;
                    }
                    if (i11 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z10 = c21576a.f69692h;
                    C20234p.m95621b(obj);
                } catch (Exception e10) {
                    if (e10 instanceof CancellationException) {
                        throw e10;
                    }
                    C15836a.f84054a.m80962q(this.f69691a.f69657a).mo80955c(e10, "轮询任务执行失败", new Object[0]);
                }
                if (C20835e2.m97817k(c21576a.getContext()) || !((Boolean) this.f69691a.f69664h.getValue()).booleanValue()) {
                    C15836a.f84054a.m80962q(this.f69691a.f69657a).mo80953a("轮询循环退出", new Object[0]);
                    return C20221e0.f100007a;
                }
                AppService appService = this.f69691a;
                c21576a.f69692h = z10;
                c21576a.f69695k = 1;
                if (appService.m67005s(c21576a) != objM10689f) {
                    j10 = this.f69691a.f69662f;
                    c21576a.f69692h = z10;
                    c21576a.f69695k = 2;
                    if (C20917x0.m98062a(j10, c21576a) != objM10689f) {
                    }
                }
                return objM10689f;
                if (C20835e2.m97817k(c21576a.getContext())) {
                }
                C15836a.f84054a.m80962q(this.f69691a.f69657a).mo80953a("轮询循环退出", new Object[0]);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m67015a(((Boolean) obj).booleanValue(), interfaceC2014e);
            }
        }

        public C12356f(InterfaceC2014e<? super C12356f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AppService.this.new C12356f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12356f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69689h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0 interfaceC2041k0 = AppService.this.f69664h;
                a aVar = new a(AppService.this);
                this.f69689h = 1;
                if (interfaceC2041k0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.core.services.AppService$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.services.AppService$updatePollingState$1", m71961f = "AppService.kt", m71962l = {BNMapObserver.EventMapView.EVENT_CLICKED_POI_LAYER}, m71963m = "invokeSuspend")
    public static final class C12357g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69696h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ long f69698j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f69699k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12357g(long j10, boolean z10, InterfaceC2014e<? super C12357g> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f69698j = j10;
            this.f69699k = z10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AppService.this.new C12357g(this.f69698j, this.f69699k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12357g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69696h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                long j10 = AppService.this.f69667k;
                this.f69696h = 1;
                if (C20917x0.m98062a(j10, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            if (this.f69698j == AppService.this.f69668l) {
                boolean zBooleanValue = ((Boolean) AppService.this.f69663g.getValue()).booleanValue();
                if (zBooleanValue != this.f69699k) {
                    AppService.this.f69663g.setValue(C13431b.m71954a(this.f69699k));
                    if (this.f69699k) {
                        AppService.this.f69669m = System.currentTimeMillis();
                        AppService.this.f69670n = 0;
                        C15836a.f84054a.m80962q(AppService.this.f69657a).mo80956h("轮询器启动: " + zBooleanValue + " -> " + this.f69699k, new Object[0]);
                    } else {
                        long jCurrentTimeMillis = System.currentTimeMillis() - AppService.this.f69669m;
                        C15836a.f84054a.m80962q(AppService.this.f69657a).mo80956h("轮询器停止: " + zBooleanValue + " -> " + this.f69699k + " (运行" + (jCurrentTimeMillis / ((long) 1000)) + "秒, 执行" + AppService.this.f69670n + "次)", new Object[0]);
                    }
                }
            } else {
                C15836a.f84054a.m80962q(AppService.this.f69657a).mo80953a("防抖：发现更新状态变化，取消本次更新", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    public AppService() {
        InterfaceC2058w<Boolean> interfaceC2058wM8759a = C2045m0.m8759a(Boolean.FALSE);
        this.f69663g = interfaceC2058wM8759a;
        this.f69664h = C2030f.m8696b(interfaceC2058wM8759a);
        this.f69667k = 2000L;
        this.f69672p = C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97804b()));
        this.f69673q = new C12355e();
    }

    /* JADX INFO: renamed from: a */
    public static C20221e0 m66985a(int i10, String str) {
        str.getClass();
        C17762r.a aVar = C17762r.f90892k1;
        aVar.m86958a().m86850Y3(i10);
        if (i10 == 1) {
            aVar.m86958a().m86785F3(str);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: b */
    public static C20221e0 m66986b(String str, String str2) {
        str.getClass();
        str2.getClass();
        C17762r.f90892k1.m86958a().m86792H3(str, str2);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: A */
    public final void m67001A() {
        C21275b0 c21275b0 = C21275b0.f103086a;
        boolean zM99167a = c21275b0.m99167a("device_bind_state", false);
        String strM99174n = c21275b0.m99174n("device_mac", "");
        String str = strM99174n != null ? strM99174n : "";
        if (!zM99167a || str.length() == 0) {
            C15836a.f84054a.m80962q(this.f69657a).mo80953a("冷启动回连跳过：未绑定设备", new Object[0]);
            return;
        }
        Object systemService = getSystemService(BluetoothConstant.BLUETOOTH_MANAGER);
        BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
        BluetoothAdapter adapter = bluetoothManager != null ? bluetoothManager.getAdapter() : null;
        if (adapter == null || !adapter.isEnabled()) {
            C15836a.f84054a.m80962q(this.f69657a).mo80953a("冷启动回连跳过：蓝牙未开启（SDK 监听蓝牙恢复后自动重连）", new Object[0]);
        } else if (!XXPermissions.isGrantedPermissions(this, Permission.BLUETOOTH_CONNECT)) {
            C15836a.f84054a.m80962q(this.f69657a).mo80959n("冷启动回连跳过：BLUETOOTH_CONNECT 未授权", new Object[0]);
        } else {
            C15836a.f84054a.m80962q(this.f69657a).mo80956h("冷启动主动回连已绑定设备: ".concat(str), new Object[0]);
            C17762r.f90892k1.m86958a().m86891j1(str);
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m67002B(boolean z10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f69668l = jCurrentTimeMillis;
        C15836a.f84054a.m80962q(this.f69657a).mo80953a("更新轮询状态请求: " + z10, new Object[0]);
        C20852i.m97865d(this.f69672p, null, null, new C12357g(jCurrentTimeMillis, z10, null), 3, null);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        intent.getClass();
        return this.f69659c;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C15836a.a aVar = C15836a.f84054a;
        aVar.m80962q(this.f69657a).mo80953a("AppService -> onCreate()", new Object[0]);
        if (!C18902a.f96106a.m91864a(this)) {
            aVar.m80962q(this.f69658b).mo80959n("self_stop_not_agreed source=AppService.onCreate", new Object[0]);
            stopSelf();
            return;
        }
        C17762r.a aVar2 = C17762r.f90892k1;
        if (aVar2.m86958a().m86828T1() != C17762r.b.SUCCESS) {
            aVar.m80962q(this.f69657a).mo80959n("AppBleManager 未初始化，尝试降级初始化", new Object[0]);
            C17762r c17762rM86958a = aVar2.m86958a();
            Context applicationContext = getApplicationContext();
            applicationContext.getClass();
            c17762rM86958a.m86955z2(applicationContext);
        }
        m67010x();
        m67007u();
        m67001A();
        try {
            startForeground(1001, m67003q());
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(this.f69657a).mo80955c(e10, "启动前台服务失败", new Object[0]);
        }
        m67006t();
        C21325x.m99392g(this).m99396i(this);
        C17381a.m84982b(this).m84984c(this.f69673q, new IntentFilter("ACTION_NOTIFICATION_EVENT"));
    }

    @Override // android.app.Service
    public void onDestroy() {
        C15836a.f84054a.m80962q(this.f69657a).mo80953a("AppService -> onDestroy()", new Object[0]);
        m67011y();
        m67012z();
        C20881o0.m98020d(this.f69672p, null, 1, null);
        stopForeground(1);
        this.f69660d = false;
        C21325x.m99392g(this).m99394f();
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        C15836a.a aVar = C15836a.f84054a;
        aVar.m80962q(this.f69657a).mo80953a("AppService -> onStartCommand()", new Object[0]);
        if (!C18902a.f96106a.m91864a(this)) {
            aVar.m80962q(this.f69658b).mo80959n("self_stop_not_agreed source=AppService.onStartCommand", new Object[0]);
            stopSelf();
            return 2;
        }
        if (this.f69660d) {
            aVar.m80962q(this.f69657a).mo80953a("AppService is running！", new Object[0]);
        } else {
            this.f69660d = true;
        }
        m67001A();
        return 1;
    }

    /* JADX INFO: renamed from: q */
    public final Notification m67003q() {
        String strM67004r = m67004r();
        PendingIntent activity = PendingIntent.getActivity(this, 0, C21275b0.f103086a.m99171i("device_type", EnumC17471d.WATCH.m85422c()) == EnumC17471d.BAJI.m85422c() ? new Intent(this, (Class<?>) HomeBadgeActivity.class) : new Intent(this, (Class<?>) MainActivity.class), 67108864);
        activity.getClass();
        C14448n.e eVarM75474x = new C14448n.e(this, strM67004r).m75460j(getString(R.string.app_service_title)).m75458h(activity).m75471u(R.mipmap.ic_launcher).m75468r(true).m75456f("service").m75469s(0).m75474x(1);
        eVarM75474x.getClass();
        if (Build.VERSION.SDK_INT >= 31) {
            eVarM75474x.m75464n(1);
        }
        Notification notificationM75453b = eVarM75474x.m75453b();
        notificationM75453b.getClass();
        return notificationM75453b;
    }

    /* JADX INFO: renamed from: r */
    public final String m67004r() {
        NotificationChannel notificationChannel = new NotificationChannel("bluetooth_service", getString(R.string.app_name), 2);
        notificationChannel.setShowBadge(false);
        notificationChannel.setLockscreenVisibility(1);
        ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
        return "bluetooth_service";
    }

    /* JADX INFO: renamed from: s */
    public final Object m67005s(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM97842g = C20842g.m97842g(C20834e1.m97805c(), new C12353c(null), interfaceC2014e);
        return objM97842g == C2524c.m10689f() ? objM97842g : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: t */
    public final void m67006t() {
        if (XXPermissions.isGrantedPermissions(this, Permission.READ_PHONE_STATE) && this.f69674r == null) {
            C19733d c19733d = new C19733d(this);
            this.f69674r = c19733d;
            c19733d.m94243a(new InterfaceC16571p() { // from class: wl.a
                @Override // no.InterfaceC16571p
                public final Object invoke(Object obj, Object obj2) {
                    return AppService.m66985a(((Integer) obj).intValue(), (String) obj2);
                }
            });
            m67009w();
        }
        if (XXPermissions.isGrantedPermissions(this, Permission.RECEIVE_SMS) && this.f69675s == null) {
            this.f69675s = new C19738i();
            m67008v();
            C19738i c19738i = this.f69675s;
            c19738i.getClass();
            c19738i.m94244a(new InterfaceC16571p() { // from class: wl.b
                @Override // no.InterfaceC16571p
                public final Object invoke(Object obj, Object obj2) {
                    return AppService.m66986b((String) obj, (String) obj2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m67007u() {
        InterfaceC20820b2 interfaceC20820b2 = this.f69666j;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f69666j = C20852i.m97865d(this.f69672p, null, null, new C12354d(null), 3, null);
    }

    /* JADX INFO: renamed from: v */
    public final void m67008v() {
        try {
            registerReceiver(this.f69675s, new IntentFilter("android.provider.Telephony.SMS_RECEIVED"));
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m67009w() {
        Object systemService = getSystemService((Class<Object>) TelephonyManager.class);
        systemService.getClass();
        ((TelephonyManager) systemService).listen(this.f69674r, 32);
    }

    /* JADX INFO: renamed from: x */
    public final void m67010x() {
        C15836a.f84054a.m80962q(this.f69657a).mo80953a("初始化协程轮询器", new Object[0]);
        InterfaceC20820b2 interfaceC20820b2 = this.f69665i;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f69665i = C20852i.m97865d(this.f69672p, null, null, new C12356f(null), 3, null);
    }

    /* JADX INFO: renamed from: y */
    public final void m67011y() {
        C15836a.f84054a.m80962q(this.f69657a).mo80953a("停止协程轮询器", new Object[0]);
        this.f69663g.setValue(Boolean.FALSE);
        InterfaceC20820b2 interfaceC20820b2 = this.f69665i;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f69665i = null;
        InterfaceC20820b2 interfaceC20820b3 = this.f69666j;
        if (interfaceC20820b3 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b3, null, 1, null);
        }
        this.f69666j = null;
    }

    /* JADX INFO: renamed from: z */
    public final void m67012z() {
        Timer timer = this.f69661e;
        if (timer != null) {
            Timer timer2 = null;
            if (timer == null) {
                C15526s.m79949m("timer");
                timer = null;
            }
            timer.cancel();
            Timer timer3 = this.f69661e;
            if (timer3 == null) {
                C15526s.m79949m("timer");
            } else {
                timer2 = timer3;
            }
            timer2.purge();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.core.services.AppService$a */
    public static final class C12351a {
        public /* synthetic */ C12351a(C15509j c15509j) {
            this();
        }

        public C12351a() {
        }
    }
}
