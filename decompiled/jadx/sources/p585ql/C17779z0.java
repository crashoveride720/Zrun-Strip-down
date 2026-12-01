package p585ql;

import android.view.View;
import androidx.appcompat.app.ActivityC0509d;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1030g0;
import androidx.lifecycle.C1049q;
import bo.InterfaceC2014e;
import co.C2524c;
import com.kongzue.dialogx.dialogs.MessageDialog;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.OnDialogButtonClickListener;
import com.kongzue.dialogx.util.TextInfo;
import com.zijun.baidu.location.BaiduLocationProvider;
import com.zijun.zrun.R;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p035bp.C2045m0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p508o6.C16666h;
import p583qj.C17709h;
import p614rp.C18248r0;
import p683vj.C19531e;
import p685vl.C19545e;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20917x0;
import p766yo.C20923y2;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;

/* JADX INFO: renamed from: ql.z0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C17779z0 {

    /* JADX INFO: renamed from: b */
    public static MessageDialog f91532b;

    /* JADX INFO: renamed from: c */
    public static boolean f91533c;

    /* JADX INFO: renamed from: d */
    public static volatile boolean f91534d;

    /* JADX INFO: renamed from: e */
    public static boolean f91535e;

    /* JADX INFO: renamed from: f */
    public static boolean f91536f;

    /* JADX INFO: renamed from: a */
    public static final C17779z0 f91531a = new C17779z0();

    /* JADX INFO: renamed from: g */
    public static final InterfaceC2058w<Boolean> f91537g = C2045m0.m8759a(Boolean.FALSE);

    /* JADX INFO: renamed from: ql.z0$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.OtaDialogHelper$scheduleRescuePreConnect$1", m71961f = "OtaDialogHelper.kt", m71962l = {128}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91538h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ActivityC0509d f91539i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C17738h0.a f91540j;

        /* JADX INFO: renamed from: ql.z0$a$a, reason: collision with other inner class name */
        public static final /* synthetic */ class C21766a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f91541a;

            static {
                int[] iArr = new int[C17738h0.c.values().length];
                try {
                    iArr[C17738h0.c.Scanning.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[C17738h0.c.Connected.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[C17738h0.c.Failed.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f91541a = iArr;
            }
        }

        /* JADX INFO: renamed from: ql.z0$a$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.OtaDialogHelper$scheduleRescuePreConnect$1$launched$1$1", m71961f = "OtaDialogHelper.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f91542h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ActivityC0509d f91543i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ActivityC0509d activityC0509d, InterfaceC2014e<? super b> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f91543i = activityC0509d;
            }

            /* JADX INFO: renamed from: j */
            public static boolean m87013j(MessageDialog messageDialog, View view) {
                C19531e.m93722s(C17709h.m86336c("/app/UpgradeActivity").m93733u("auto_continue_rescue", true), null, null, 3, null);
                return false;
            }

            /* JADX INFO: renamed from: k */
            public static boolean m87014k(MessageDialog messageDialog, View view) {
                return false;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f91543i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f91542h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                MessageDialog.build().setTitle(this.f91543i.getString(R.string.upgrade_continue_title)).setMessage(this.f91543i.getString(R.string.upgrade_continue_message)).setCancelable(false).setOkButton(this.f91543i.getString(R.string.common_confirm), new OnDialogButtonClickListener() { // from class: ql.a1
                    @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
                    public final boolean onClick(BaseDialog baseDialog, View view) {
                        return C17779z0.a.b.m87013j((MessageDialog) baseDialog, view);
                    }
                }).setCancelButton(this.f91543i.getString(R.string.common_cancel), new OnDialogButtonClickListener() { // from class: ql.b1
                    @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
                    public final boolean onClick(BaseDialog baseDialog, View view) {
                        return C17779z0.a.b.m87014k((MessageDialog) baseDialog, view);
                    }
                }).show();
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ActivityC0509d activityC0509d, C17738h0.a aVar, InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91539i = activityC0509d;
            this.f91540j = aVar;
        }

        /* JADX INFO: renamed from: j */
        public static C20221e0 m87012j(ActivityC0509d activityC0509d, C17738h0.c cVar) {
            int i10 = C21766a.f91541a[cVar.ordinal()];
            if (i10 == 1) {
                C15836a.f84054a.m80962q("OtaDialogHelper").mo80956h("OTA 预连接：开始扫描升级模式设备（只连不刷）", new Object[0]);
            } else if (i10 == 2) {
                C15836a.f84054a.m80962q("OtaDialogHelper").mo80956h("OTA 预连接：已连上设备，等待用户到升级页手动续刷", new Object[0]);
                C17779z0.f91531a.m87004l().setValue(Boolean.TRUE);
                if (!activityC0509d.isFinishing() && !activityC0509d.isDestroyed() && activityC0509d.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.RESUMED)) {
                    C20852i.m97865d(C1049q.m5330a(activityC0509d), null, null, new b(activityC0509d, null), 3, null);
                }
            } else if (i10 == 3) {
                C15836a.f84054a.m80962q("OtaDialogHelper").mo80959n("OTA 预连接失败，保留上下文；用户可进升级页手动续刷", new Object[0]);
            }
            return C20221e0.f100007a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new a(this.f91539i, this.f91540j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91538h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f91538h = 1;
                if (C20917x0.m98062a(BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C17779z0.f91536f = false;
            C17762r.a aVar = C17762r.f90892k1;
            if (aVar.m86958a().m86799K1().getValue().intValue() == aVar.m86960c()) {
                C15836a.f84054a.m80962q("OtaDialogHelper").mo80953a("主链路已自愈连接，跳过 OTA 预连接", new Object[0]);
                return C20221e0.f100007a;
            }
            if (C19545e.f98052a.m93779a()) {
                C15836a.f84054a.m80962q("OtaDialogHelper").mo80953a("OTA 刷写流程进行中，跳过预连接（避免双连接互踢）", new Object[0]);
                return C20221e0.f100007a;
            }
            final ActivityC0509d activityC0509d = this.f91539i;
            if (C17738h0.m86472g(activityC0509d, false, new InterfaceC16567l() { // from class: ql.y0
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj2) {
                    return C17779z0.a.m87012j(activityC0509d, (C17738h0.c) obj2);
                }
            })) {
                C15836a.f84054a.m80962q("OtaDialogHelper").mo80956h("已发起 OTA 预连接：oldMac=" + this.f91540j.m86476a(), new Object[0]);
            } else {
                C15836a.f84054a.m80962q("OtaDialogHelper").mo80953a("OTA 预连接未发起（无上下文或已在进行中）", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.z0$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.OtaDialogHelper$setupOtaObserver$1", m71961f = "OtaDialogHelper.kt", m71962l = {197}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91544h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ActivityC0509d f91545i;

        /* JADX INFO: renamed from: ql.z0$b$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.OtaDialogHelper$setupOtaObserver$1$1", m71961f = "OtaDialogHelper.kt", m71962l = {198}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f91546h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ActivityC0509d f91547i;

            /* JADX INFO: renamed from: ql.z0$b$a$a, reason: collision with other inner class name */
            public static final class C21767a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ ActivityC0509d f91548a;

                public C21767a(ActivityC0509d activityC0509d) {
                    this.f91548a = activityC0509d;
                }

                @Override // p035bp.InterfaceC2028e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(AbstractC17759p0 abstractC17759p0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    C15836a.a aVar = C15836a.f84054a;
                    C15836a.b bVarM80962q = aVar.m80962q("OtaDialogHelper");
                    MessageDialog messageDialog = C17779z0.f91532b;
                    bVarM80962q.mo80953a("收到OTA状态: " + abstractC17759p0 + ", 弹窗isShow=" + (messageDialog != null ? C13431b.m71954a(messageDialog.isShow()) : null), new Object[0]);
                    if (abstractC17759p0 instanceof AbstractC17759p0.c) {
                        C17762r.a aVar2 = C17762r.f90892k1;
                        if (aVar2.m86958a().m86799K1().getValue().intValue() != aVar2.m86960c()) {
                            aVar.m80962q("OtaDialogHelper").mo80953a("设备未连接，忽略升级弹窗状态（等待连接后复检）", new Object[0]);
                        } else {
                            String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                            String str = strM99174n != null ? strM99174n : "";
                            AbstractC17759p0.c cVar = (AbstractC17759p0.c) abstractC17759p0;
                            if (cVar.m86651a().length() <= 0 || C15526s.m79938b(cVar.m86651a(), str)) {
                                int iM86653c = cVar.m86653c();
                                if (iM86653c == 0) {
                                    aVar.m80962q("OtaDialogHelper").mo80953a("homePopStyle=0，本次不弹升级窗", new Object[0]);
                                    C17755n0.f90816a.m86636u();
                                } else if (iM86653c != 2) {
                                    C17779z0.f91531a.m87010r(this.f91548a, cVar.m86652b(), cVar.m86657g(), cVar.m86654d(), cVar.m86655e(), cVar.m86656f());
                                } else {
                                    C17779z0.f91531a.m87009q(this.f91548a, cVar.m86652b(), cVar.m86657g(), cVar.m86654d(), cVar.m86655e(), cVar.m86656f());
                                }
                            } else {
                                aVar.m80962q("OtaDialogHelper").mo80953a("弹窗状态属于其他设备(" + cVar.m86651a() + ")，当前 " + str + "，忽略", new Object[0]);
                            }
                        }
                    } else if ((abstractC17759p0 instanceof AbstractC17759p0.e) || (abstractC17759p0 instanceof AbstractC17759p0.a) || (abstractC17759p0 instanceof AbstractC17759p0.d)) {
                        C17755n0.f90816a.m86635t();
                    } else if (!(abstractC17759p0 instanceof AbstractC17759p0.b)) {
                        C16666h.m83504a();
                        return null;
                    }
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ActivityC0509d activityC0509d, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f91547i = activityC0509d;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f91547i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f91546h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<AbstractC17759p0> interfaceC2041k0M86627l = C17755n0.f90816a.m86627l();
                    C21767a c21767a = new C21767a(this.f91547i);
                    this.f91546h = 1;
                    if (interfaceC2041k0M86627l.mo1397a(c21767a, this) == objM10689f) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ActivityC0509d activityC0509d, InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91545i = activityC0509d;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new b(this.f91545i, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91544h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                ActivityC0509d activityC0509d = this.f91545i;
                AbstractC1035j.b bVar = AbstractC1035j.b.RESUMED;
                a aVar = new a(activityC0509d, null);
                this.f91544h = 1;
                if (C1030g0.m5278b(activityC0509d, bVar, aVar, this) == objM10689f) {
                    return objM10689f;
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

    /* JADX INFO: renamed from: ql.z0$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.OtaDialogHelper$startConnectionWatchOnce$1", m71961f = "OtaDialogHelper.kt", m71962l = {57}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91549h;

        /* JADX INFO: renamed from: ql.z0$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public static final a<T> f91550a = new a<>();

            /* JADX INFO: renamed from: a */
            public final Object m87016a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (i10 != C17762r.f90892k1.m86960c()) {
                    C17779z0.f91534d = false;
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m87016a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91549h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M86799K1 = C17762r.f90892k1.m86958a().m86799K1();
                InterfaceC2028e<? super Integer> interfaceC2028e = a.f91550a;
                this.f91549h = 1;
                if (interfaceC2041k0M86799K1.mo1397a(interfaceC2028e, this) == objM10689f) {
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

    /* JADX INFO: renamed from: a */
    public static boolean m86993a(String str, String str2, MessageDialog messageDialog, View view) {
        C19531e.m93722s(C17709h.m86336c("/app/UpgradeActivity").m93738z("auto_upgrade_url", str).m93738z("auto_ota_type", str2), null, null, 3, null);
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m86994b(MessageDialog messageDialog, View view) {
        C19531e.m93722s(C17709h.m86336c("/app/UpgradeActivity").m93733u("auto_continue_rescue", true), null, null, 3, null);
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m86995c(MessageDialog messageDialog, View view) {
        f91534d = true;
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m86996d(String str, String str2, MessageDialog messageDialog, View view) {
        C19531e.m93722s(C17709h.m86336c("/app/UpgradeActivity").m93738z("auto_upgrade_url", str).m93738z("auto_ota_type", str2), null, null, 3, null);
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m86997e(MessageDialog messageDialog, View view) {
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final String m87003k(ActivityC0509d activityC0509d, String str, String str2, String str3) {
        activityC0509d.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        String string = str.length() > 0 ? activityC0509d.getString(R.string.upgrade_new_version_message, str) : activityC0509d.getString(R.string.upgrade_new_firmware_message);
        string.getClass();
        if (C15526s.m79938b(str3, "1") || str2.length() <= 0) {
            return string;
        }
        return string + "\n" + str2;
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC2058w<Boolean> m87004l() {
        return f91537g;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m87005m() {
        MessageDialog messageDialog = f91532b;
        return messageDialog != null && messageDialog.isShow();
    }

    /* JADX INFO: renamed from: n */
    public final void m87006n(ActivityC0509d activityC0509d) {
        activityC0509d.getClass();
        C17738h0.a aVarM86474e = C17738h0.f90567a.m86474e(activityC0509d);
        if (aVarM86474e == null) {
            return;
        }
        String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
        String str = strM99174n != null ? strM99174n : "";
        if (!C15526s.m79938b(aVarM86474e.m86476a(), str)) {
            C15836a.f84054a.m80962q("OtaDialogHelper").mo80953a("救援上下文属于其他设备(" + aVarM86474e.m86476a() + ")，当前 " + str + "，不引导", new Object[0]);
            return;
        }
        if (!f91533c) {
            f91533c = true;
            MessageDialog.build().setTitle(activityC0509d.getString(R.string.upgrade_continue_title)).setMessage(activityC0509d.getString(R.string.upgrade_continue_message)).setCancelable(false).setOkButton(activityC0509d.getString(R.string.common_confirm), new OnDialogButtonClickListener() { // from class: ql.t0
                @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
                public final boolean onClick(BaseDialog baseDialog, View view) {
                    return C17779z0.m86994b((MessageDialog) baseDialog, view);
                }
            }).setCancelButton(activityC0509d.getString(R.string.common_cancel), new OnDialogButtonClickListener() { // from class: ql.u0
                @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
                public final boolean onClick(BaseDialog baseDialog, View view) {
                    return C17779z0.m86997e((MessageDialog) baseDialog, view);
                }
            }).show();
            C15836a.f84054a.m80962q("OtaDialogHelper").mo80956h("检测到未完成升级，已弹引导：oldMac=" + aVarM86474e.m86476a() + ", ufw=" + aVarM86474e.m86477b(), new Object[0]);
        }
        m87007o(activityC0509d, aVarM86474e);
    }

    /* JADX INFO: renamed from: o */
    public final void m87007o(ActivityC0509d activityC0509d, C17738h0.a aVar) {
        if (f91536f) {
            return;
        }
        f91536f = true;
        C20852i.m97865d(C1049q.m5330a(activityC0509d), null, null, new a(activityC0509d, aVar, null), 3, null);
    }

    /* JADX INFO: renamed from: p */
    public final void m87008p(ActivityC0509d activityC0509d) {
        activityC0509d.getClass();
        m87006n(activityC0509d);
        m87011s();
        C20852i.m97865d(C1049q.m5330a(activityC0509d), null, null, new b(activityC0509d, null), 3, null);
    }

    /* JADX INFO: renamed from: q */
    public final void m87009q(ActivityC0509d activityC0509d, final String str, String str2, final String str3, String str4, String str5) {
        MessageDialog messageDialog = f91532b;
        if (messageDialog == null || !messageDialog.isShow()) {
            MessageDialog okButton = MessageDialog.build().setTitle(activityC0509d.getString(R.string.upgrade_dialog_title)).setMessage(m87003k(activityC0509d, str2, str4, str5)).setCancelable(false).setOkButton(activityC0509d.getString(R.string.common_confirm), new OnDialogButtonClickListener() { // from class: ql.x0
                @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
                public final boolean onClick(BaseDialog baseDialog, View view) {
                    return C17779z0.m86993a(str, str3, (MessageDialog) baseDialog, view);
                }
            });
            f91532b = okButton;
            if (okButton != null) {
                okButton.show();
            }
            C15836a.f84054a.m80962q("OtaDialogHelper").mo80956h("已展示强制升级弹窗: " + str2, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m87010r(ActivityC0509d activityC0509d, final String str, String str2, final String str3, String str4, String str5) {
        MessageDialog messageDialog = f91532b;
        if (messageDialog == null || !messageDialog.isShow()) {
            if (f91534d) {
                C15836a.f84054a.m80962q("OtaDialogHelper").mo80953a("用户已取消过升级弹窗，本次连接内不再弹", new Object[0]);
                return;
            }
            MessageDialog message = MessageDialog.build().setTitle(activityC0509d.getString(R.string.upgrade_dialog_title)).setMessage(m87003k(activityC0509d, str2, str4, str5));
            TextInfo textInfo = new TextInfo();
            textInfo.setFontColor(activityC0509d.getColor(R.color.theme_color));
            MessageDialog cancelButton = message.setCancelTextInfo(textInfo).setCancelable(false).setOkButton(activityC0509d.getString(R.string.common_confirm), new OnDialogButtonClickListener() { // from class: ql.v0
                @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
                public final boolean onClick(BaseDialog baseDialog, View view) {
                    return C17779z0.m86996d(str, str3, (MessageDialog) baseDialog, view);
                }
            }).setCancelButton(activityC0509d.getString(R.string.common_cancel), new OnDialogButtonClickListener() { // from class: ql.w0
                @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
                public final boolean onClick(BaseDialog baseDialog, View view) {
                    return C17779z0.m86995c((MessageDialog) baseDialog, view);
                }
            });
            f91532b = cancelButton;
            if (cancelButton != null) {
                cancelButton.show();
            }
            C15836a.f84054a.m80962q("OtaDialogHelper").mo80956h("已展示常规升级弹窗: " + str2, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m87011s() {
        if (f91535e) {
            return;
        }
        f91535e = true;
        C20852i.m97865d(C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97803a())), null, null, new c(null), 3, null);
    }
}
