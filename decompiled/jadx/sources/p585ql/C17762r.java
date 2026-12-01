package p585ql;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothManager;
import android.bluetooth.BluetoothProfile;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import bo.InterfaceC2014e;
import cm.AbstractC2273l0;
import cm.C2276m0;
import cm.C2285p0;
import cm.EnumC2240a0;
import co.C2523b;
import co.C2524c;
import com.artillery.ctc.CtHelper;
import com.artillery.ctc.base.FunctionType;
import com.artillery.ctc.uitls.StringUtils;
import com.baidu.navisdk.comapi.mapcontrol.MapParams;
import com.baidu.p055ar.base.MsgField;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.watchtool.JLBluetoothHelper;
import com.jieli.watchtool.WatchRecordManager;
import com.jieli.watchtool.tool.bluetooth.BluetoothEventListener;
import com.kongzue.dialogx.dialogs.PopTip;
import com.qix.library.bean.AIAudioConfigReturn;
import com.qix.library.bean.AIFunctionReturn;
import com.qix.library.bean.AlarmClockReturn;
import com.qix.library.bean.BadgeInfoReturn;
import com.qix.library.bean.BatteryReturn;
import com.qix.library.bean.BloodFatReturn;
import com.qix.library.bean.BloodOxygenDetectReturn;
import com.qix.library.bean.BloodPressureDetectReturn;
import com.qix.library.bean.BloodSugarReturn;
import com.qix.library.bean.BluetoothLeDevice;
import com.qix.library.bean.CustomTheme;
import com.qix.library.bean.DisturbReturn;
import com.qix.library.bean.HRDetectReturn;
import com.qix.library.bean.HealthDetect;
import com.qix.library.bean.HeartRatesReturn;
import com.qix.library.bean.MassiveDialInfo;
import com.qix.library.bean.MetReturn;
import com.qix.library.bean.MoreDial;
import com.qix.library.bean.NewRecordEventReturn;
import com.qix.library.bean.OxygensReturn;
import com.qix.library.bean.PictureSize;
import com.qix.library.bean.PressuresReturn;
import com.qix.library.bean.QRCodeConfigReturn;
import com.qix.library.bean.RecordEventReturn;
import com.qix.library.bean.ResponseState;
import com.qix.library.bean.ScheduleBean;
import com.qix.library.bean.ScheduleEventReturn;
import com.qix.library.bean.SedentaryReturn;
import com.qix.library.bean.SleepsReturn;
import com.qix.library.bean.SportReturn;
import com.qix.library.bean.SportSupportStepsReturn;
import com.qix.library.bean.StepsReturn;
import com.qix.library.bean.StressReturn;
import com.qix.library.bean.TempDetectReturn;
import com.qix.library.bean.TempsReturn;
import com.qix.library.bean.Theme;
import com.qix.library.bean.UricAcidReturn;
import com.qix.library.bean.VideoDialInfoReturn;
import com.qix.library.bean.WCDeviceMsgBean;
import com.qix.library.bean.WCDeviceReqEvent;
import com.qix.library.bean.WCVoiceStateBean;
import com.qix.library.bean.Weather;
import com.qix.library.sdk.BTBluetoothManager;
import com.qix.library.sdk.BTCommandManager;
import com.qix.library.sdk.BTConnectListener;
import com.qix.library.sdk.BTConstants;
import com.qix.library.sdk.CameraFastListener;
import com.qix.library.sdk.HIDBondUtils;
import com.qix.library.sdk.IReceiveListener;
import com.qix.library.sdk.UpdateManager;
import com.umeng.analytics.pro.C11869f;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.MyApp;
import com.zijun.zrun.R;
import com.zijun.zrun.model.NotDisturbModel;
import com.zijun.zrun.model.PictureSizeModel;
import com.zijun.zrun.model.SedentaryModel;
import com.zijun.zrun.model.ThemeConfig;
import com.zijun.zrun.model.WeatherResponse;
import com.zijun.zrun.p266ui.device.record.RecordListActivity;
import fo.C13782b;
import fo.InterfaceC13781a;
import il.C14661p;
import im.C14663a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import ml.InterfaceC16021a5;
import ml.InterfaceC16060f;
import ml.InterfaceC16086h7;
import nl.C16499b;
import nl.C16506e0;
import nl.C16522u;
import nl.C16524w;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import np.C16585d;
import np.C16592g0;
import np.C16599k;
import p020ap.C1314j;
import p020ap.EnumC1304a;
import p020ap.InterfaceC1311g;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p288dl.C13150d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13437h;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p352gj.C14028w;
import p352gj.EnumC14031z;
import p376hl.C14381a;
import p421jl.C14946d0;
import p421jl.C15020q2;
import p421jl.C15040u2;
import p421jl.C15066z3;
import p467lq.C15836a;
import p583qj.C17709h;
import p610rk.C18158g;
import p610rk.InterfaceC18153b;
import p610rk.InterfaceC18157f;
import p614rp.C18248r0;
import p666uo.C19138v;
import p683vj.C19531e;
import p685vl.C19545e;
import p687vo.C19601a;
import p687vo.C19605c;
import p687vo.C19606c0;
import p687vo.C19626o;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20230l;
import p739xn.C20232n;
import p739xn.C20233o;
import p739xn.C20234p;
import p739xn.C20238t;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p765yn.C20792l;
import p765yn.C20795m0;
import p765yn.C20796n;
import p765yn.C20803r;
import p765yn.C20804s;
import p766yo.AbstractC20858j0;
import p766yo.AbstractC20875m2;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20876n;
import p766yo.C20881o0;
import p766yo.C20917x0;
import p766yo.C20923y2;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20867l;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21278c0;
import p789zl.C21281d0;
import p789zl.C21282d1;
import p789zl.C21284e0;
import p789zl.C21295i;
import p789zl.C21296i0;
import p789zl.C21314r0;
import p789zl.C21318t0;
import p789zl.C21325x;
import p789zl.C21328y0;
import pk.EnumC17471d;

/* JADX INFO: renamed from: ql.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C17762r implements IReceiveListener {

    /* JADX INFO: renamed from: m1 */
    public static final int f90894m1 = 0;

    /* JADX INFO: renamed from: A */
    public final InterfaceC2057v<Integer> f90900A;

    /* JADX INFO: renamed from: A0 */
    public final InterfaceC2057v<Integer> f90901A0;

    /* JADX INFO: renamed from: B */
    public final InterfaceC2021a0<Integer> f90902B;

    /* JADX INFO: renamed from: B0 */
    public final InterfaceC2021a0<Integer> f90903B0;

    /* JADX INFO: renamed from: C */
    public final InterfaceC2058w<Theme> f90904C;

    /* JADX INFO: renamed from: C0 */
    public int f90905C0;

    /* JADX INFO: renamed from: D */
    public final InterfaceC2041k0<Theme> f90906D;

    /* JADX INFO: renamed from: D0 */
    public final int f90907D0;

    /* JADX INFO: renamed from: E */
    public final InterfaceC2057v<Theme> f90908E;

    /* JADX INFO: renamed from: E0 */
    public boolean f90909E0;

    /* JADX INFO: renamed from: F */
    public final InterfaceC2021a0<Theme> f90910F;

    /* JADX INFO: renamed from: F0 */
    public final InterfaceC2058w<Boolean> f90911F0;

    /* JADX INFO: renamed from: G */
    public final InterfaceC2058w<Boolean> f90912G;

    /* JADX INFO: renamed from: G0 */
    public final InterfaceC2041k0<Boolean> f90913G0;

    /* JADX INFO: renamed from: H */
    public final InterfaceC2041k0<Boolean> f90914H;

    /* JADX INFO: renamed from: H0 */
    public boolean f90915H0;

    /* JADX INFO: renamed from: I */
    public final InterfaceC2058w<Boolean> f90916I;

    /* JADX INFO: renamed from: I0 */
    public final InterfaceC2058w<Integer> f90917I0;

    /* JADX INFO: renamed from: J */
    public final InterfaceC2041k0<Boolean> f90918J;

    /* JADX INFO: renamed from: J0 */
    public final InterfaceC2041k0<Integer> f90919J0;

    /* JADX INFO: renamed from: K */
    public final InterfaceC2058w<MoreDial> f90920K;

    /* JADX INFO: renamed from: K0 */
    public int f90921K0;

    /* JADX INFO: renamed from: L */
    public final InterfaceC2041k0<MoreDial> f90922L;

    /* JADX INFO: renamed from: L0 */
    public final int f90923L0;

    /* JADX INFO: renamed from: M */
    public final InterfaceC2058w<MassiveDialInfo> f90924M;

    /* JADX INFO: renamed from: M0 */
    public boolean f90925M0;

    /* JADX INFO: renamed from: N */
    public final InterfaceC2041k0<MassiveDialInfo> f90926N;

    /* JADX INFO: renamed from: N0 */
    public C21296i0 f90927N0;

    /* JADX INFO: renamed from: O */
    public final InterfaceC2057v<Integer> f90928O;

    /* JADX INFO: renamed from: O0 */
    public b f90929O0;

    /* JADX INFO: renamed from: P */
    public final InterfaceC2021a0<Integer> f90930P;

    /* JADX INFO: renamed from: P0 */
    public InterfaceC20820b2 f90931P0;

    /* JADX INFO: renamed from: Q */
    public final InterfaceC2057v<C20221e0> f90932Q;

    /* JADX INFO: renamed from: Q0 */
    public InterfaceC20820b2 f90933Q0;

    /* JADX INFO: renamed from: R */
    public final InterfaceC2021a0<C20221e0> f90934R;

    /* JADX INFO: renamed from: R0 */
    public int f90935R0;

    /* JADX INFO: renamed from: S */
    public final InterfaceC2057v<AbstractC17724c1> f90936S;

    /* JADX INFO: renamed from: S0 */
    public final InterfaceC2057v<C20232n<Integer, Boolean>> f90937S0;

    /* JADX INFO: renamed from: T */
    public final InterfaceC2021a0<AbstractC17724c1> f90938T;

    /* JADX INFO: renamed from: T0 */
    public final InterfaceC2021a0<C20232n<Integer, Boolean>> f90939T0;

    /* JADX INFO: renamed from: U */
    public final InterfaceC2057v<C20221e0> f90940U;

    /* JADX INFO: renamed from: U0 */
    public final InterfaceC2057v<CustomTheme> f90941U0;

    /* JADX INFO: renamed from: V */
    public final InterfaceC2021a0<C20221e0> f90942V;

    /* JADX INFO: renamed from: V0 */
    public final InterfaceC2021a0<CustomTheme> f90943V0;

    /* JADX INFO: renamed from: W */
    public final InterfaceC2057v<AbstractC17727d1> f90944W;

    /* JADX INFO: renamed from: W0 */
    public boolean f90945W0;

    /* JADX INFO: renamed from: X */
    public final InterfaceC2021a0<AbstractC17727d1> f90946X;

    /* JADX INFO: renamed from: X0 */
    public final k f90947X0;

    /* JADX INFO: renamed from: Y */
    public final InterfaceC2057v<C20221e0> f90948Y;

    /* JADX INFO: renamed from: Y0 */
    public volatile boolean f90949Y0;

    /* JADX INFO: renamed from: Z */
    public final InterfaceC2021a0<C20221e0> f90950Z;

    /* JADX INFO: renamed from: Z0 */
    public volatile int f90951Z0;

    /* JADX INFO: renamed from: a0 */
    public final InterfaceC2057v<AbstractC17731f> f90953a0;

    /* JADX INFO: renamed from: a1 */
    public boolean f90954a1;

    /* JADX INFO: renamed from: b0 */
    public final InterfaceC2021a0<AbstractC17731f> f90956b0;

    /* JADX INFO: renamed from: b1 */
    public volatile C14661p f90957b1;

    /* JADX INFO: renamed from: c0 */
    public final InterfaceC2057v<C20221e0> f90959c0;

    /* JADX INFO: renamed from: c1 */
    public volatile long f90960c1;

    /* JADX INFO: renamed from: d */
    public volatile int f90961d;

    /* JADX INFO: renamed from: d0 */
    public final InterfaceC2021a0<C20221e0> f90962d0;

    /* JADX INFO: renamed from: d1 */
    public final m f90963d1;

    /* JADX INFO: renamed from: e */
    public volatile int f90964e;

    /* JADX INFO: renamed from: e0 */
    public final InterfaceC2058w<Integer> f90965e0;

    /* JADX INFO: renamed from: e1 */
    public int f90966e1;

    /* JADX INFO: renamed from: f */
    public volatile int f90967f;

    /* JADX INFO: renamed from: f0 */
    public final InterfaceC2041k0<Integer> f90968f0;

    /* JADX INFO: renamed from: f1 */
    public ConnectivityManager.NetworkCallback f90969f1;

    /* JADX INFO: renamed from: g0 */
    public final InterfaceC2057v<Boolean> f90971g0;

    /* JADX INFO: renamed from: g1 */
    public final Handler f90972g1;

    /* JADX INFO: renamed from: h0 */
    public final InterfaceC2021a0<Boolean> f90974h0;

    /* JADX INFO: renamed from: h1 */
    public Runnable f90975h1;

    /* JADX INFO: renamed from: i */
    public volatile boolean f90976i;

    /* JADX INFO: renamed from: i0 */
    public final InterfaceC2057v<C20221e0> f90977i0;

    /* JADX INFO: renamed from: i1 */
    public final l f90978i1;

    /* JADX INFO: renamed from: j */
    public Context f90979j;

    /* JADX INFO: renamed from: j0 */
    public final InterfaceC2021a0<C20221e0> f90980j0;

    /* JADX INFO: renamed from: j1 */
    public final j f90981j1;

    /* JADX INFO: renamed from: k0 */
    public final InterfaceC2057v<C2276m0> f90983k0;

    /* JADX INFO: renamed from: l0 */
    public final InterfaceC2021a0<C2276m0> f90985l0;

    /* JADX INFO: renamed from: m0 */
    public final InterfaceC2057v<AbstractC2273l0> f90987m0;

    /* JADX INFO: renamed from: n0 */
    public final InterfaceC2021a0<AbstractC2273l0> f90989n0;

    /* JADX INFO: renamed from: o */
    public final InterfaceC2058w<Integer> f90990o;

    /* JADX INFO: renamed from: o0 */
    public final InterfaceC2058w<Integer> f90991o0;

    /* JADX INFO: renamed from: p */
    public final InterfaceC2041k0<Integer> f90992p;

    /* JADX INFO: renamed from: p0 */
    public final InterfaceC2041k0<Integer> f90993p0;

    /* JADX INFO: renamed from: q */
    public final InterfaceC2058w<Integer> f90994q;

    /* JADX INFO: renamed from: q0 */
    public final InterfaceC2057v<Byte> f90995q0;

    /* JADX INFO: renamed from: r */
    public final InterfaceC2026d<Integer> f90996r;

    /* JADX INFO: renamed from: r0 */
    public final InterfaceC2021a0<Byte> f90997r0;

    /* JADX INFO: renamed from: s */
    public final InterfaceC2058w<C20232n<Integer, Integer>> f90998s;

    /* JADX INFO: renamed from: s0 */
    public final InterfaceC2057v<AbstractC17776y> f90999s0;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2041k0<C20232n<Integer, Integer>> f91000t;

    /* JADX INFO: renamed from: t0 */
    public final InterfaceC2021a0<AbstractC17776y> f91001t0;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2058w<Integer> f91002u;

    /* JADX INFO: renamed from: u0 */
    public final InterfaceC2058w<VideoDialInfoReturn> f91003u0;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2041k0<Integer> f91004v;

    /* JADX INFO: renamed from: v0 */
    public final InterfaceC2041k0<VideoDialInfoReturn> f91005v0;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2058w<Integer> f91006w;

    /* JADX INFO: renamed from: w0 */
    public final InterfaceC2058w<BadgeInfoReturn> f91007w0;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<Integer> f91008x;

    /* JADX INFO: renamed from: x0 */
    public final InterfaceC2041k0<BadgeInfoReturn> f91009x0;

    /* JADX INFO: renamed from: y */
    public final InterfaceC2058w<Integer> f91010y;

    /* JADX INFO: renamed from: y0 */
    public final InterfaceC2058w<QRCodeConfigReturn> f91011y0;

    /* JADX INFO: renamed from: z */
    public final InterfaceC2041k0<Integer> f91012z;

    /* JADX INFO: renamed from: z0 */
    public final InterfaceC2041k0<QRCodeConfigReturn> f91013z0;

    /* JADX INFO: renamed from: k1 */
    public static final a f90892k1 = new a(null);

    /* JADX INFO: renamed from: l1 */
    public static final InterfaceC20227i<C17762r> f90893l1 = C20228j.m95604b(EnumC20229k.SYNCHRONIZED, new InterfaceC16556a() { // from class: ql.o
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C17762r.m86710a();
        }
    });

    /* JADX INFO: renamed from: n1 */
    public static final int f90895n1 = 1;

    /* JADX INFO: renamed from: o1 */
    public static final int f90896o1 = 2;

    /* JADX INFO: renamed from: p1 */
    public static final int f90897p1 = 3;

    /* JADX INFO: renamed from: q1 */
    public static final int f90898q1 = 4;

    /* JADX INFO: renamed from: r1 */
    public static final int f90899r1 = 5;

    /* JADX INFO: renamed from: a */
    public final String f90952a = "AppBleManager";

    /* JADX INFO: renamed from: b */
    public final InterfaceC20877n0 f90955b = C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97804b()));

    /* JADX INFO: renamed from: c */
    public final InterfaceC1311g<C2285p0> f90958c = C1314j.m7104b(Integer.MAX_VALUE, null, null, 6, null);

    /* JADX INFO: renamed from: g */
    public volatile int f90970g = -1;

    /* JADX INFO: renamed from: h */
    public volatile int f90973h = -1;

    /* JADX INFO: renamed from: k */
    public final BTCommandManager f90982k = BTCommandManager.getInstance();

    /* JADX INFO: renamed from: l */
    public final BTBluetoothManager f90984l = BTBluetoothManager.getInstance();

    /* JADX INFO: renamed from: m */
    public final WatchRecordManager f90986m = WatchRecordManager.Companion.getInstance();

    /* JADX INFO: renamed from: n */
    public final InterfaceC18153b f90988n = (InterfaceC18153b) C17709h.m86337d(InterfaceC18153b.class, new Object[0]);

    /* JADX INFO: renamed from: ql.r$a0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$handleAiAlarmCommand$3", m71961f = "AppBleManager.kt", m71962l = {1596, 1598}, m71963m = "invokeSuspend")
    public static final class a0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91014h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f91015i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C17762r f91016j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a0(int i10, C17762r c17762r, InterfaceC2014e<? super a0> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91015i = i10;
            this.f91016j = c17762r;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new a0(this.f91015i, this.f91016j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
        
            if (r5.emit(r1, r4) == r0) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0042, code lost:
        
            if (r5.emit(r1, r4) == r0) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
        
            return r0;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91014h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                int i11 = this.f91015i;
                if (i11 == 1) {
                    InterfaceC2057v interfaceC2057v = this.f91016j.f90953a0;
                    AbstractC17731f.b bVar = AbstractC17731f.b.f90553a;
                    this.f91014h = 1;
                } else if (i11 == 0) {
                    InterfaceC2057v interfaceC2057v2 = this.f91016j.f90953a0;
                    AbstractC17731f.a aVar = AbstractC17731f.a.f90552a;
                    this.f91014h = 2;
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$a1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$onReceiveData$19", m71961f = "AppBleManager.kt", m71962l = {3424}, m71963m = "invokeSuspend")
    public static final class a1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91017h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Object f91019j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a1(Object obj, InterfaceC2014e<? super a1> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91019j = obj;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new a1(this.f91019j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91017h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C17762r.this.f90928O;
                Object obj2 = this.f91019j;
                this.f91017h = 1;
                if (interfaceC2057v.emit(obj2, this) == objM10689f) {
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

    /* JADX INFO: renamed from: ql.r$a2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$setAlarmClock$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class a2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91020h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<C16499b> f91021i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C17762r f91022j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a2(List<C16499b> list, C17762r c17762r, InterfaceC2014e<? super a2> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91021i = list;
            this.f91022j = c17762r;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new a2(this.f91021i, this.f91022j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91020h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            byte[] bArrM99161d = C21275b0.m99161d(C21275b0.f103086a, "function_bytes", null, 2, null);
            if (bArrM99161d.length < 8) {
                return C20221e0.f100007a;
            }
            int iM99412h = C21328y0.f103277a.m99412h(bArrM99161d, 38);
            List<C16499b> list = this.f91021i;
            ArrayList arrayList = new ArrayList(C20804s.m97735v(list, 10));
            for (C16499b c16499b : list) {
                AlarmClockReturn alarmClockReturn = new AlarmClockReturn();
                alarmClockReturn.setType(c16499b.m82916g());
                alarmClockReturn.setHour(c16499b.m82910a());
                alarmClockReturn.setMinute(c16499b.m82912c());
                alarmClockReturn.setRepeat(c16499b.m82913d());
                alarmClockReturn.setEnable(c16499b.m82917h());
                alarmClockReturn.setRingEnable(c16499b.m82914e());
                alarmClockReturn.setRingIndex(c16499b.m82915f());
                arrayList.add(alarmClockReturn);
            }
            List listM97517F0 = C20771a0.m97517F0(arrayList);
            BTCommandManager bTCommandManager = this.f91022j.f90982k;
            listM97517F0.getClass();
            bTCommandManager.command_a2d_setAlarmClock((ArrayList) listM97517F0, iM99412h == 1);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$a3 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$syncSportGoal$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class a3 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91023h;

        public a3(InterfaceC2014e<? super a3> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new a3(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a3) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91023h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C17762r.this.f90982k.command_a2d_getSportGoal();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$b */
    public enum b {
        IDLE,
        INITIALIZING,
        SUCCESS,
        FAILED;


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC13781a f91030f = C13782b.m73170a(m86965a());
    }

    /* JADX INFO: renamed from: ql.r$b0 */
    public static final class b0 implements InterfaceC18157f {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC20867l<C20221e0> f91032b;

        /* JADX WARN: Multi-variable type inference failed */
        public b0(InterfaceC20867l<? super C20221e0> interfaceC20867l) {
            this.f91032b = interfaceC20867l;
        }

        @Override // p610rk.InterfaceC18157f
        /* JADX INFO: renamed from: a */
        public void mo67323a(C18158g c18158g) {
            c18158g.getClass();
            if (!c18158g.m88472g()) {
                C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80954b("定位失败: " + c18158g.m88469d(), new Object[0]);
                InterfaceC20867l<C20221e0> interfaceC20867l = this.f91032b;
                C20233o.a aVar = C20233o.f100018b;
                interfaceC20867l.resumeWith(C20233o.m95611b(C20221e0.f100007a));
                return;
            }
            float fM76312b = C14663a.f80205a.m76312b((float) c18158g.m88467b(), c18158g.m88470e(), c18158g.m88471f());
            float fM99325b = C21314r0.a.m99325b(C21314r0.f103241a, fM76312b, LlmConfig.TEMPERATURE_MIN, 2, null);
            C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("定位成功：lat=" + c18158g.m88470e() + ", lng=" + c18158g.m88471f() + ", alt=" + fM76312b + "m, pressure=" + fM99325b + "hPa", new Object[0]);
            C17762r.this.m86781E3(fM76312b, fM99325b, "百度定位");
            InterfaceC20867l<C20221e0> interfaceC20867l2 = this.f91032b;
            C20233o.a aVar2 = C20233o.f100018b;
            interfaceC20867l2.resumeWith(C20233o.m95611b(C20221e0.f100007a));
        }
    }

    /* JADX INFO: renamed from: ql.r$b1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$onReceiveData$20", m71961f = "AppBleManager.kt", m71962l = {3457}, m71963m = "invokeSuspend")
    public static final class b1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91033h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Object f91035j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b1(Object obj, InterfaceC2014e<? super b1> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91035j = obj;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new b1(this.f91035j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91033h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C17762r.this.f90995q0;
                Byte bM71955b = C13431b.m71955b(((ResponseState) this.f91035j).getType());
                this.f91033h = 1;
                if (interfaceC2057v.emit(bM71955b, this) == objM10689f) {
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

    /* JADX INFO: renamed from: ql.r$b2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$setBloodOxygenMonitor$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class b2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91036h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f91038j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ int f91039k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b2(boolean z10, int i10, InterfaceC2014e<? super b2> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91038j = z10;
            this.f91039k = i10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new b2(this.f91038j, this.f91039k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91036h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            BloodOxygenDetectReturn bloodOxygenDetectReturn = new BloodOxygenDetectReturn();
            boolean z10 = this.f91038j;
            int i10 = this.f91039k;
            bloodOxygenDetectReturn.setEnable(z10);
            bloodOxygenDetectReturn.setInterval(i10);
            C17762r.this.f90982k.command_a2d_setBloodOxygenDetect(bloodOxygenDetectReturn);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$b3 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$takePhonePicture$1", m71961f = "AppBleManager.kt", m71962l = {3966}, m71963m = "invokeSuspend")
    public static final class b3 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public boolean f91040h;

        /* JADX INFO: renamed from: i */
        public int f91041i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f91042j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C17762r f91043k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b3(int i10, C17762r c17762r, InterfaceC2014e<? super b3> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91042j = i10;
            this.f91043k = c17762r;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new b3(this.f91042j, this.f91043k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b3) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91041i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                boolean zM66894y = MyApp.f69527f.m66896a().m66894y();
                if (!zM66894y) {
                    return C20221e0.f100007a;
                }
                int i11 = this.f91042j;
                if (i11 == 0) {
                    C19531e.m93722s(C17709h.m86336c(this.f91043k.m86871e1()), null, null, 3, null);
                } else if (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) {
                    InterfaceC2057v interfaceC2057v = this.f91043k.f90900A;
                    Integer numM71958e = C13431b.m71958e(this.f91042j);
                    this.f91040h = zM66894y;
                    this.f91041i = 1;
                    if (interfaceC2057v.emit(numM71958e, this) == objM10689f) {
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

    /* JADX INFO: renamed from: ql.r$c */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f91044a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.INITIALIZING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.IDLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f91044a = iArr;
        }
    }

    /* JADX INFO: renamed from: ql.r$c0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$heartMonitorResponse$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class c0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91045h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HRDetectReturn f91046i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c0(HRDetectReturn hRDetectReturn, InterfaceC2014e<? super c0> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91046i = hRDetectReturn;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new c0(this.f91046i, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91045h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C21275b0 c21275b0 = C21275b0.f103086a;
            c21275b0.m99175p("heart_monitor_switch", C13431b.m71954a(this.f91046i.isEnable()));
            c21275b0.m99175p("heart_monitor_time", C13431b.m71958e(this.f91046i.getInterval()));
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$c1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$onReceiveData$21", m71961f = "AppBleManager.kt", m71962l = {3488}, m71963m = "invokeSuspend")
    public static final class c1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91047h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Object f91049j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c1(Object obj, InterfaceC2014e<? super c1> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91049j = obj;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new c1(this.f91049j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91047h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C17762r.this.f90937S0;
                C20232n c20232nM95628a = C20238t.m95628a(C13431b.m71958e(C17762r.this.f90935R0), C13431b.m71954a(((ResponseState) this.f91049j).isState()));
                this.f91047h = 1;
                if (interfaceC2057v.emit(c20232nM95628a, this) == objM10689f) {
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

    /* JADX INFO: renamed from: ql.r$c2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$setBloodPressureMonitor$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class c2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91050h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f91052j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ int f91053k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c2(boolean z10, int i10, InterfaceC2014e<? super c2> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91052j = z10;
            this.f91053k = i10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new c2(this.f91052j, this.f91053k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91050h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            BloodPressureDetectReturn bloodPressureDetectReturn = new BloodPressureDetectReturn();
            boolean z10 = this.f91052j;
            int i10 = this.f91053k;
            bloodPressureDetectReturn.setEnable(z10);
            bloodPressureDetectReturn.setInterval(i10);
            C17762r.this.f90982k.command_a2d_setBloodPressureDetect(bloodPressureDetectReturn);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$c3 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$tempMonitorResponse$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class c3 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91054h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TempDetectReturn f91055i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c3(TempDetectReturn tempDetectReturn, InterfaceC2014e<? super c3> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91055i = tempDetectReturn;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new c3(this.f91055i, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c3) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91054h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C21275b0 c21275b0 = C21275b0.f103086a;
            c21275b0.m99175p("temp_monitor_switch", C13431b.m71954a(this.f91055i.isEnable()));
            c21275b0.m99175p("temp_monitor_time", C13431b.m71958e(this.f91055i.getInterval()));
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$alarmClockResponse$1", m71961f = "AppBleManager.kt", m71962l = {4046, 4047, 4049}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f91056h;

        /* JADX INFO: renamed from: i */
        public int f91057i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ArrayList<?> f91058j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C17762r f91059k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ArrayList<?> arrayList, C17762r c17762r, InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91058j = arrayList;
            this.f91059k = c17762r;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new d(this.f91058j, this.f91059k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x00ef, code lost:
        
            if (r3.mo81788f(r2, r22) == r1) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0105, code lost:
        
            if (r2.mo81785b(r22) == r1) goto L32;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            List<C16499b> list;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91057i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                if (this.f91058j.isEmpty()) {
                    InterfaceC16060f interfaceC16060fMo66932f = C17726d0.f90531a.m86442b().mo66932f();
                    this.f91057i = 3;
                } else {
                    ArrayList<?> arrayList = this.f91058j;
                    ArrayList<AlarmClockReturn> arrayList2 = new ArrayList(C20804s.m97735v(arrayList, 10));
                    for (Object obj2 : arrayList) {
                        obj2.getClass();
                        arrayList2.add((AlarmClockReturn) obj2);
                    }
                    C17762r c17762r = this.f91059k;
                    ArrayList arrayList3 = new ArrayList(C20804s.m97735v(arrayList2, 10));
                    for (AlarmClockReturn alarmClockReturn : arrayList2) {
                        C15836a.f84054a.m80962q(c17762r.f90952a).mo80953a("同步闹钟数据：" + alarmClockReturn, new Object[0]);
                        arrayList3.add(new C16499b(0, alarmClockReturn.getType(), alarmClockReturn.getHour(), alarmClockReturn.getMinute(), alarmClockReturn.getRepeat(), alarmClockReturn.isEnable(), alarmClockReturn.getRingEnable(), alarmClockReturn.getRingIndex(), 1, null));
                    }
                    InterfaceC16060f interfaceC16060fMo66932f2 = C17726d0.f90531a.m86442b().mo66932f();
                    this.f91056h = arrayList3;
                    this.f91057i = 1;
                    if (interfaceC16060fMo66932f2.mo81785b(this) != objM10689f) {
                        list = arrayList3;
                        InterfaceC16060f interfaceC16060fMo66932f3 = C17726d0.f90531a.m86442b().mo66932f();
                        this.f91056h = C13441l.m71974a(list);
                        this.f91057i = 2;
                    }
                }
                return objM10689f;
            }
            if (i10 == 1) {
                list = (List) this.f91056h;
                C20234p.m95621b(obj);
                InterfaceC16060f interfaceC16060fMo66932f4 = C17726d0.f90531a.m86442b().mo66932f();
                this.f91056h = C13441l.m71974a(list);
                this.f91057i = 2;
            } else if (i10 == 2) {
                C20234p.m95621b(obj);
                C20221e0 c20221e0 = C20221e0.f100007a;
            } else {
                if (i10 != 3) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$d0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$heartRateResponse$1", m71961f = "AppBleManager.kt", m71962l = {3919}, m71963m = "invokeSuspend")
    public static final class d0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f91060h;

        /* JADX INFO: renamed from: i */
        public Object f91061i;

        /* JADX INFO: renamed from: j */
        public Object f91062j;

        /* JADX INFO: renamed from: k */
        public Object f91063k;

        /* JADX INFO: renamed from: l */
        public Object f91064l;

        /* JADX INFO: renamed from: m */
        public Object f91065m;

        /* JADX INFO: renamed from: n */
        public Object f91066n;

        /* JADX INFO: renamed from: o */
        public Object f91067o;

        /* JADX INFO: renamed from: p */
        public Object f91068p;

        /* JADX INFO: renamed from: q */
        public Object f91069q;

        /* JADX INFO: renamed from: r */
        public int f91070r;

        /* JADX INFO: renamed from: s */
        public int f91071s;

        /* JADX INFO: renamed from: t */
        public long f91072t;

        /* JADX INFO: renamed from: u */
        public int f91073u;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ HeartRatesReturn f91075w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d0(HeartRatesReturn heartRatesReturn, InterfaceC2014e<? super d0> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91075w = heartRatesReturn;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new d0(this.f91075w, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0072  */
        /* JADX WARN: Code duplicated, block: B:19:0x0140 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x0141  */
        /* JADX WARN: Code duplicated, block: B:24:0x00a5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:27:? A[LOOP:0: B:13:0x006c->B:27:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0141 -> B:21:0x0148). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 340
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p585ql.C17762r.d0.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: ql.r$d1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$onReceiveData$2", m71961f = "AppBleManager.kt", m71962l = {3147}, m71963m = "invokeSuspend")
    public static final class d1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91076h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Object f91078j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d1(Object obj, InterfaceC2014e<? super d1> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91078j = obj;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new d1(this.f91078j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91076h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("获取地图：" + this.f91078j, new Object[0]);
                InterfaceC2057v interfaceC2057v = C17762r.this.f90901A0;
                Object obj2 = this.f91078j;
                this.f91076h = 1;
                if (interfaceC2057v.emit(obj2, this) == objM10689f) {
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

    /* JADX INFO: renamed from: ql.r$d2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$setDefaultDial$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class d2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91079h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f91080i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C17762r f91081j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d2(int i10, C17762r c17762r, InterfaceC2014e<? super d2> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91080i = i10;
            this.f91081j = c17762r;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new d2(this.f91080i, this.f91081j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91079h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            ThemeConfig themeConfig = (ThemeConfig) C21275b0.f103086a.m99172k().m63907f("theme_config", ThemeConfig.class);
            if (themeConfig != null) {
                int iM99422r = C21328y0.f103277a.m99422r(themeConfig.getBgStateValue(), this.f91080i, 0);
                CustomTheme customTheme = new CustomTheme();
                customTheme.setWidth(themeConfig.getWidth());
                customTheme.setHeight(themeConfig.getHeight());
                customTheme.setSupportCustom(themeConfig.getSupportBgValue());
                customTheme.setCustomState(iM99422r);
                this.f91081j.f90982k.command_a2d_setCustomThemeData(customTheme);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$d3 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$tempResponse$1", m71961f = "AppBleManager.kt", m71962l = {3743}, m71963m = "invokeSuspend")
    public static final class d3 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f91082h;

        /* JADX INFO: renamed from: i */
        public Object f91083i;

        /* JADX INFO: renamed from: j */
        public Object f91084j;

        /* JADX INFO: renamed from: k */
        public Object f91085k;

        /* JADX INFO: renamed from: l */
        public Object f91086l;

        /* JADX INFO: renamed from: m */
        public Object f91087m;

        /* JADX INFO: renamed from: n */
        public Object f91088n;

        /* JADX INFO: renamed from: o */
        public Object f91089o;

        /* JADX INFO: renamed from: p */
        public Object f91090p;

        /* JADX INFO: renamed from: q */
        public Object f91091q;

        /* JADX INFO: renamed from: r */
        public int f91092r;

        /* JADX INFO: renamed from: s */
        public int f91093s;

        /* JADX INFO: renamed from: t */
        public int f91094t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ TempsReturn f91096v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d3(TempsReturn tempsReturn, InterfaceC2014e<? super d3> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91096v = tempsReturn;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new d3(this.f91096v, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d3) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0074  */
        /* JADX WARN: Code duplicated, block: B:17:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:19:0x0151 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x0152  */
        /* JADX WARN: Code duplicated, block: B:22:0x015c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0152 -> B:21:0x0157). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x015c -> B:23:0x015e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                Method dump skipped, instruction units count: 356
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p585ql.C17762r.d3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: ql.r$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$badgeInfoResponse$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91097h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ BadgeInfoReturn f91099j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(BadgeInfoReturn badgeInfoReturn, InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91099j = badgeInfoReturn;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new e(this.f91099j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            String string;
            C2524c.m10689f();
            if (this.f91097h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q(C17762r.this.f90952a).mo80953a("获取到电子吧唧信息：" + this.f91099j, new Object[0]);
            BadgeInfoReturn badgeInfoReturn = (BadgeInfoReturn) C17762r.this.f91007w0.getValue();
            if (badgeInfoReturn == null) {
                badgeInfoReturn = new BadgeInfoReturn();
            }
            BadgeInfoReturn badgeInfoReturn2 = new BadgeInfoReturn();
            int subCmd = this.f91099j.getSubCmd();
            if (subCmd == 1) {
                badgeInfoReturn2.setWidth(this.f91099j.getWidth());
                badgeInfoReturn2.setHeight(this.f91099j.getHeight());
                badgeInfoReturn2.setPictureWidth(this.f91099j.getPictureWidth());
                badgeInfoReturn2.setPictureHeigh(this.f91099j.getPictureHeigh());
                badgeInfoReturn2.setMemory(this.f91099j.getMemory());
                if (this.f91099j.getPictureWidth() > 0 && this.f91099j.getPictureHeigh() > 0) {
                    C21275b0 c21275b0 = C21275b0.f103086a;
                    c21275b0.m99175p("badge_pic_w", C13431b.m71958e(this.f91099j.getPictureWidth()));
                    c21275b0.m99175p("badge_pic_h", C13431b.m71958e(this.f91099j.getPictureHeigh()));
                }
                C17762r.this.m86899l1(badgeInfoReturn, badgeInfoReturn2);
            } else {
                if (subCmd != 32) {
                    return C20221e0.f100007a;
                }
                C15836a.b bVarM80962q = aVar.m80962q(C17762r.this.f90952a);
                int supportParamType = this.f91099j.getSupportParamType();
                int supportParamFlag = this.f91099j.getSupportParamFlag();
                int configFlag = this.f91099j.getConfigFlag();
                int deviceSeries = this.f91099j.getDeviceSeries();
                int[] videoQuality = this.f91099j.getVideoQuality();
                String string2 = null;
                if (videoQuality != null) {
                    string = Arrays.toString(videoQuality);
                    string.getClass();
                } else {
                    string = null;
                }
                int[] videoFps = this.f91099j.getVideoFps();
                if (videoFps != null) {
                    string2 = Arrays.toString(videoFps);
                    string2.getClass();
                }
                bVarM80962q.mo80956h("0x20转码配置应答: supportParamType=" + supportParamType + ", supportParamFlag=" + supportParamFlag + ", configFlag=" + configFlag + ", deviceSeries=" + deviceSeries + ", videoQuality=" + string + ", videoFps=" + string2 + ", imageQuality=" + this.f91099j.getImageQuality() + ", hasCustomConfig=" + this.f91099j.isHasCustomConfig(), new Object[0]);
                badgeInfoReturn2.setWidth(badgeInfoReturn.getWidth());
                badgeInfoReturn2.setHeight(badgeInfoReturn.getHeight());
                badgeInfoReturn2.setPictureWidth(badgeInfoReturn.getPictureWidth());
                badgeInfoReturn2.setPictureHeigh(badgeInfoReturn.getPictureHeigh());
                badgeInfoReturn2.setMemory(badgeInfoReturn.getMemory());
                badgeInfoReturn2.setSupportParamType(this.f91099j.getSupportParamType());
                badgeInfoReturn2.setSupportParamFlag(this.f91099j.getSupportParamFlag());
                badgeInfoReturn2.setConfigFlag(this.f91099j.getConfigFlag());
                badgeInfoReturn2.setDeviceSeries(this.f91099j.getDeviceSeries());
                badgeInfoReturn2.setVideoQuality(this.f91099j.getVideoQuality());
                badgeInfoReturn2.setVideoFps(this.f91099j.getVideoFps());
                badgeInfoReturn2.setImageQuality(this.f91099j.getImageQuality());
                badgeInfoReturn2.setHasCustomConfig(this.f91099j.isHasCustomConfig());
            }
            C17762r.this.f91007w0.setValue(badgeInfoReturn2);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$e0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$init$1", m71961f = "AppBleManager.kt", m71962l = {654}, m71963m = "invokeSuspend")
    public static final class e0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91100h;

        /* JADX INFO: renamed from: ql.r$e0$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17762r f91102a;

            public a(C17762r c17762r) {
                this.f91102a = c17762r;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C2285p0 c2285p0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C15836a.f84054a.m80962q(this.f91102a.f90952a).mo80953a("消息监听：" + c2285p0, new Object[0]);
                this.f91102a.m86789G3(c2285p0.m9533b(), c2285p0.m9534c(), c2285p0.m9532a());
                Object objM98062a = C20917x0.m98062a(500L, interfaceC2014e);
                return objM98062a == C2524c.m10689f() ? objM98062a : C20221e0.f100007a;
            }
        }

        public e0(InterfaceC2014e<? super e0> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new e0(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91100h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d interfaceC2026dM8706l = C2030f.m8706l(C17762r.this.m86860b2());
                a aVar = new a(C17762r.this);
                this.f91100h = 1;
                if (interfaceC2026dM8706l.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: ql.r$e1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$onReceiveData$3", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class e1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91103h;

        public e1(InterfaceC2014e<? super e1> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new e1(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91103h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            if (MyApp.f69527f.m66896a().m66894y()) {
                C19531e.m93722s(C17709h.m86336c("/app/RecordListActivity").m93735w("functionType", RecordListActivity.f71098x.m68277a()).m93734v(603979776), null, null, 3, null);
                C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("导航到RecordListActivity", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$e2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$setDisturb$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class e2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91105h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ NotDisturbModel f91107j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e2(NotDisturbModel notDisturbModel, InterfaceC2014e<? super e2> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91107j = notDisturbModel;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new e2(this.f91107j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91105h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            DisturbReturn disturbReturn = new DisturbReturn();
            NotDisturbModel notDisturbModel = this.f91107j;
            disturbReturn.setEnable(notDisturbModel.isOpen());
            disturbReturn.setStartHour(notDisturbModel.getStartHour());
            disturbReturn.setStartMinute(notDisturbModel.getStartMinute());
            disturbReturn.setEndHour(notDisturbModel.getEndHour());
            disturbReturn.setEndMinute(notDisturbModel.getEndMinute());
            C17762r.this.f90982k.command_a2d_setDisturb(disturbReturn);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$e3 */
    public static final class e3 extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: ql.r$e3$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$triggerPayAuthorize$callback$1$onCapabilitiesChanged$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f91109h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C17762r f91110i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C17762r c17762r, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f91110i = c17762r;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f91110i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f91109h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f91110i.f90982k.command_a2d_pay_authorize_status();
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: ql.r$e3$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$triggerPayAuthorize$callback$1$onCapabilitiesChanged$retry$1$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f91111h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C17762r f91112i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C17762r c17762r, InterfaceC2014e<? super b> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f91112i = c17762r;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f91112i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f91111h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f91112i.f90982k.command_a2d_pay_authorize_status();
                return C20221e0.f100007a;
            }
        }

        public e3() {
        }

        /* JADX INFO: renamed from: a */
        public static void m86967a(C17762r c17762r) {
            C15836a.f84054a.m80962q(c17762r.f90952a).mo80953a("支付授权：10s 兜底补发 0x8B", new Object[0]);
            C20852i.m97865d(c17762r.f90955b, C20834e1.m97804b(), null, new b(c17762r, null), 2, null);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            network.getClass();
            networkCapabilities.getClass();
            if (networkCapabilities.hasCapability(16)) {
                C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("支付授权：网络已恢复，补发 0x8B", new Object[0]);
                C17762r.this.m86875f1();
                C20852i.m97865d(C17762r.this.f90955b, C20834e1.m97804b(), null, new a(C17762r.this, null), 2, null);
                final C17762r c17762r = C17762r.this;
                Runnable runnable = new Runnable() { // from class: ql.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        C17762r.e3.m86967a(c17762r);
                    }
                };
                C17762r.this.f90975h1 = runnable;
                C17762r.this.f90972g1.postDelayed(runnable, 10000L);
            }
        }
    }

    /* JADX INFO: renamed from: ql.r$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$bloodFatResponse$1", m71961f = "AppBleManager.kt", m71962l = {3620}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f91113h;

        /* JADX INFO: renamed from: i */
        public Object f91114i;

        /* JADX INFO: renamed from: j */
        public Object f91115j;

        /* JADX INFO: renamed from: k */
        public Object f91116k;

        /* JADX INFO: renamed from: l */
        public Object f91117l;

        /* JADX INFO: renamed from: m */
        public Object f91118m;

        /* JADX INFO: renamed from: n */
        public Object f91119n;

        /* JADX INFO: renamed from: o */
        public Object f91120o;

        /* JADX INFO: renamed from: p */
        public Object f91121p;

        /* JADX INFO: renamed from: q */
        public Object f91122q;

        /* JADX INFO: renamed from: r */
        public int f91123r;

        /* JADX INFO: renamed from: s */
        public int f91124s;

        /* JADX INFO: renamed from: t */
        public int f91125t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ BloodFatReturn f91127v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(BloodFatReturn bloodFatReturn, InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91127v = bloodFatReturn;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new f(this.f91127v, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0076  */
        /* JADX WARN: Code duplicated, block: B:17:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:19:0x016e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x016f  */
        /* JADX WARN: Code duplicated, block: B:22:0x0176  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x016f -> B:21:0x0173). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0176 -> B:23:0x017a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
            /*
                Method dump skipped, instruction units count: 385
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p585ql.C17762r.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: ql.r$f0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$init$2", m71961f = "AppBleManager.kt", m71962l = {665}, m71963m = "invokeSuspend")
    public static final class f0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91128h;

        /* JADX INFO: renamed from: ql.r$f0$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17762r f91130a;

            public a(C17762r c17762r) {
                this.f91130a = c17762r;
            }

            /* JADX INFO: renamed from: a */
            public static boolean m86968a(long j10, C16522u c16522u) {
                c16522u.getClass();
                return c16522u.m83073a() >= j10;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16522u> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                this.f91130a.m86795I3(C19138v.m92601I(C19138v.m92600H(C19138v.m92607x(C20771a0.m97524P(list), new InterfaceC16567l() { // from class: ql.t
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C17762r.f0.a.m86968a(jCurrentTimeMillis, (C16522u) obj));
                    }
                }), 20)));
                return C20221e0.f100007a;
            }
        }

        public f0(InterfaceC2014e<? super f0> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new f0(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91128h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<List<C16522u>> interfaceC2026dMo81973f = C17726d0.f90531a.m86442b().mo66950x().mo81973f();
                a aVar = new a(C17762r.this);
                this.f91128h = 1;
                if (interfaceC2026dMo81973f.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: ql.r$f1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$onReceiveData$4", m71961f = "AppBleManager.kt", m71962l = {3194}, m71963m = "invokeSuspend")
    public static final class f1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91131h;

        public f1(InterfaceC2014e<? super f1> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new f1(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91131h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C17762r.this.f90932Q;
                C20221e0 c20221e0 = C20221e0.f100007a;
                this.f91131h = 1;
                if (interfaceC2057v.emit(c20221e0, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("发送RecordListActivity关闭事件", new Object[0]);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$f2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$setDrinkSwitch$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class f2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91133h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f91135j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f2(boolean z10, InterfaceC2014e<? super f2> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91135j = z10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new f2(this.f91135j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91133h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C17762r.this.f90982k.command_a2d_setDrinkEnable(this.f91135j);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$f3 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$uricAcidResponse$1", m71961f = "AppBleManager.kt", m71962l = {3644}, m71963m = "invokeSuspend")
    public static final class f3 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f91136h;

        /* JADX INFO: renamed from: i */
        public Object f91137i;

        /* JADX INFO: renamed from: j */
        public Object f91138j;

        /* JADX INFO: renamed from: k */
        public Object f91139k;

        /* JADX INFO: renamed from: l */
        public Object f91140l;

        /* JADX INFO: renamed from: m */
        public Object f91141m;

        /* JADX INFO: renamed from: n */
        public Object f91142n;

        /* JADX INFO: renamed from: o */
        public Object f91143o;

        /* JADX INFO: renamed from: p */
        public Object f91144p;

        /* JADX INFO: renamed from: q */
        public Object f91145q;

        /* JADX INFO: renamed from: r */
        public int f91146r;

        /* JADX INFO: renamed from: s */
        public int f91147s;

        /* JADX INFO: renamed from: t */
        public int f91148t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ UricAcidReturn f91150v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f3(UricAcidReturn uricAcidReturn, InterfaceC2014e<? super f3> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91150v = uricAcidReturn;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new f3(this.f91150v, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f3) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0072  */
        /* JADX WARN: Code duplicated, block: B:19:0x013e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x013f  */
        /* JADX WARN: Code duplicated, block: B:24:0x00a5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:27:? A[LOOP:0: B:13:0x006c->B:27:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x013f -> B:21:0x0146). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 338
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p585ql.C17762r.f3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: ql.r$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$bloodOxygenMonitorResponse$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91151h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BloodOxygenDetectReturn f91152i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(BloodOxygenDetectReturn bloodOxygenDetectReturn, InterfaceC2014e<? super g> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91152i = bloodOxygenDetectReturn;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new g(this.f91152i, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91151h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C21275b0 c21275b0 = C21275b0.f103086a;
            c21275b0.m99175p("blood_oxygen_monitor_switch", C13431b.m71954a(this.f91152i.isEnable()));
            c21275b0.m99175p("blood_oxygen_monitor_time", C13431b.m71958e(this.f91152i.getInterval()));
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$g0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$massiveDialInfoResponse$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class g0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91153h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ MassiveDialInfo f91155j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g0(MassiveDialInfo massiveDialInfo, InterfaceC2014e<? super g0> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91155j = massiveDialInfo;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new g0(this.f91155j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91153h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C17762r.this.f90924M.setValue(this.f91155j);
            C21275b0 c21275b0 = C21275b0.f103086a;
            List<Integer> serials = this.f91155j.getSerials();
            serials.getClass();
            c21275b0.m99175p("massive_dial_id", C20771a0.m97542h0(serials, SystemInfoUtil.COMMA, null, null, 0, null, null, 62, null));
            C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("多海量表盘信息：" + this.f91155j, new Object[0]);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$g1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$onReceiveData$5", m71961f = "AppBleManager.kt", m71962l = {3203, 3206}, m71963m = "invokeSuspend")
    public static final class g1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91156h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Object f91157i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C17762r f91158j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g1(Object obj, C17762r c17762r, InterfaceC2014e<? super g1> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91157i = obj;
            this.f91158j = c17762r;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new g1(this.f91157i, this.f91158j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0048, code lost:
        
            if (r6.emit(r1, r5) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0072, code lost:
        
            if (r6.emit(r1, r5) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0074, code lost:
        
            return r0;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91156h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                Object obj2 = this.f91157i;
                if (((RecordEventReturn) obj2).action == 1) {
                    C15836a.f84054a.m80962q(this.f91158j.f90952a).mo80953a("设备端开始录音，通知打开录音弹窗", new Object[0]);
                    InterfaceC2057v interfaceC2057v = this.f91158j.f90936S;
                    AbstractC17724c1.b bVar = AbstractC17724c1.b.f90529a;
                    this.f91156h = 1;
                } else if (((RecordEventReturn) obj2).action == 0) {
                    C15836a.f84054a.m80962q(this.f91158j.f90952a).mo80953a("设备端结束录音，通知关闭录音弹窗", new Object[0]);
                    InterfaceC2057v interfaceC2057v2 = this.f91158j.f90936S;
                    AbstractC17724c1.a aVar = AbstractC17724c1.a.f90528a;
                    this.f91156h = 2;
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$g2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$setHeartMonitor$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class g2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91159h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f91161j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ int f91162k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g2(boolean z10, int i10, InterfaceC2014e<? super g2> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91161j = z10;
            this.f91162k = i10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new g2(this.f91161j, this.f91162k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91159h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            HRDetectReturn hRDetectReturn = new HRDetectReturn();
            boolean z10 = this.f91161j;
            int i10 = this.f91162k;
            hRDetectReturn.setEnable(z10);
            hRDetectReturn.setInterval(i10);
            C17762r.this.f90982k.command_a2d_setHRDetect(hRDetectReturn);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$g3 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$videoDialInfoResponse$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class g3 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91163h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ VideoDialInfoReturn f91165j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g3(VideoDialInfoReturn videoDialInfoReturn, InterfaceC2014e<? super g3> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91165j = videoDialInfoReturn;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new g3(this.f91165j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g3) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91163h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C17762r.this.f91003u0.setValue(this.f91165j);
            C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("视频表盘信息：" + this.f91165j, new Object[0]);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$bloodPressureMonitorResponse$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91166h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BloodPressureDetectReturn f91167i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(BloodPressureDetectReturn bloodPressureDetectReturn, InterfaceC2014e<? super h> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91167i = bloodPressureDetectReturn;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new h(this.f91167i, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91166h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C21275b0 c21275b0 = C21275b0.f103086a;
            c21275b0.m99175p("blood_pressure_monitor_switch", C13431b.m71954a(this.f91167i.isEnable()));
            c21275b0.m99175p("blood_pressure_monitor_time", C13431b.m71958e(this.f91167i.getInterval()));
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$h0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$measureBo$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class h0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91168h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f91169i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h0(boolean z10, InterfaceC2014e<? super h0> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91169i = z10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new h0(this.f91169i, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((h0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91168h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            HealthDetect healthDetect = new HealthDetect();
            boolean z10 = this.f91169i;
            healthDetect.setType(HealthDetect.Type.BLOOD_OXYGEN);
            healthDetect.setEnable(z10);
            BTCommandManager.getInstance().command_a2d_healthDetect(healthDetect);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$h1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$onReceiveData$6", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class h1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91170h;

        public h1(InterfaceC2014e<? super h1> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new h1(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((h1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91170h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            if (MyApp.f69527f.m66896a().m66894y()) {
                C19531e.m93722s(C17709h.m86336c("/app/InterpretationActivity").m93734v(603979776), null, null, 3, null);
                C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("导航到InterpretationActivity", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$h2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$setLengthUnit$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class h2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91172h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f91174j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h2(boolean z10, InterfaceC2014e<? super h2> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91174j = z10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new h2(this.f91174j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((h2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91172h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C17762r.this.f90982k.command_a2d_setMetricSystem(this.f91174j);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$bloodSugarResponse$1", m71961f = "AppBleManager.kt", m71962l = {3718}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f91175h;

        /* JADX INFO: renamed from: i */
        public Object f91176i;

        /* JADX INFO: renamed from: j */
        public Object f91177j;

        /* JADX INFO: renamed from: k */
        public Object f91178k;

        /* JADX INFO: renamed from: l */
        public Object f91179l;

        /* JADX INFO: renamed from: m */
        public Object f91180m;

        /* JADX INFO: renamed from: n */
        public Object f91181n;

        /* JADX INFO: renamed from: o */
        public Object f91182o;

        /* JADX INFO: renamed from: p */
        public Object f91183p;

        /* JADX INFO: renamed from: q */
        public Object f91184q;

        /* JADX INFO: renamed from: r */
        public int f91185r;

        /* JADX INFO: renamed from: s */
        public int f91186s;

        /* JADX INFO: renamed from: t */
        public int f91187t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ BloodSugarReturn f91189v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(BloodSugarReturn bloodSugarReturn, InterfaceC2014e<? super i> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91189v = bloodSugarReturn;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new i(this.f91189v, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0072  */
        /* JADX WARN: Code duplicated, block: B:19:0x0142 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x0143  */
        /* JADX WARN: Code duplicated, block: B:24:0x00a5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:27:? A[LOOP:0: B:13:0x006c->B:27:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0143 -> B:21:0x014a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 342
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p585ql.C17762r.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: ql.r$i0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$measureBp$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class i0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91190h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f91191i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i0(boolean z10, InterfaceC2014e<? super i0> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91191i = z10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new i0(this.f91191i, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91190h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            HealthDetect healthDetect = new HealthDetect();
            boolean z10 = this.f91191i;
            healthDetect.setType(HealthDetect.Type.BLOOD_PRESSURE);
            healthDetect.setEnable(z10);
            BTCommandManager.getInstance().command_a2d_healthDetect(healthDetect);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$i1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$onReceiveData$7", m71961f = "AppBleManager.kt", m71962l = {3232}, m71963m = "invokeSuspend")
    public static final class i1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91192h;

        public i1(InterfaceC2014e<? super i1> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new i1(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91192h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C17762r.this.f90940U;
                C20221e0 c20221e0 = C20221e0.f100007a;
                this.f91192h = 1;
                if (interfaceC2057v.emit(c20221e0, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("发送InterpretationActivity关闭事件", new Object[0]);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$i2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$setNotificationSwitch$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class i2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91194h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f91196j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i2(int i10, InterfaceC2014e<? super i2> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91196j = i10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new i2(this.f91196j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91194h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            byte[] bArrM99168c = C21275b0.f103086a.m99168c("function_bytes", new byte[0]);
            C21328y0.a aVar = C21328y0.f103277a;
            bArrM99168c.getClass();
            int iM99412h = aVar.m99412h(bArrM99168c, 55);
            C17762r c17762r = C17762r.this;
            if (iM99412h == 1) {
                c17762r.f90982k.command_a2d_setNotifySwitch1(this.f91196j);
            } else {
                c17762r.f90982k.command_a2d_setNotifySwitch(this.f91196j);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$j */
    public static final class j extends BluetoothEventListener {
        public j() {
        }

        @Override // com.jieli.watchtool.tool.bluetooth.BluetoothEventListener
        public void onConnection(BluetoothDevice bluetoothDevice, int i10) {
            super.onConnection(bluetoothDevice, i10);
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q(C17762r.this.f90952a).mo80953a("杰里蓝牙状态 status = " + i10, new Object[0]);
            if (i10 != 0) {
                if (i10 == 1) {
                    aVar.m80962q(C17762r.this.f90952a).mo80953a("杰里蓝牙状态 status 正在连接！", new Object[0]);
                    return;
                } else {
                    if (i10 != 2) {
                        return;
                    }
                    aVar.m80962q(C17762r.this.f90952a).mo80953a("杰里蓝牙状态 status 连接成功！", new Object[0]);
                    C17762r.this.f90911F0.setValue(Boolean.TRUE);
                    C17762r.this.f90905C0 = 0;
                    C17762r.this.f90909E0 = false;
                    return;
                }
            }
            aVar.m80962q(C17762r.this.f90952a).mo80953a("杰里蓝牙状态 status 已断开！", new Object[0]);
            C17762r.this.f90911F0.setValue(Boolean.FALSE);
            if (C17762r.this.f90905C0 < C17762r.this.f90907D0 && C17762r.this.f90915H0) {
                C17762r.this.m86944w3();
                return;
            }
            aVar.m80962q(C17762r.this.f90952a).mo80954b("杰里蓝牙连接失败，已达到最大重试次数(" + C17762r.this.f90907D0 + ")，停止重试", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: ql.r$j0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$measureHr$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class j0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91198h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f91199i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j0(boolean z10, InterfaceC2014e<? super j0> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91199i = z10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new j0(this.f91199i, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((j0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91198h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            HealthDetect healthDetect = new HealthDetect();
            boolean z10 = this.f91199i;
            healthDetect.setType(HealthDetect.Type.HEART_RATE);
            healthDetect.setEnable(z10);
            BTCommandManager.getInstance().command_a2d_healthDetect(healthDetect);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$j1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$onReceiveData$8", m71961f = "AppBleManager.kt", m71962l = {3239}, m71963m = "invokeSuspend")
    public static final class j1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91200h;

        public j1(InterfaceC2014e<? super j1> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new j1(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((j1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91200h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C17762r.this.f90971g0;
                Boolean boolM71954a = C13431b.m71954a(true);
                this.f91200h = 1;
                if (interfaceC2057v.emit(boolM71954a, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("发送同声传译开始事件", new Object[0]);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$j2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$setPhoneState$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class j2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91202h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f91204j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j2(int i10, InterfaceC2014e<? super j2> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91204j = i10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new j2(this.f91204j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((j2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91202h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C17762r.this.f90982k.command_a2d_hangPhone(this.f91204j);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$k */
    public static final class k extends BroadcastReceiver {
        public k() {
        }

        @Override // android.content.BroadcastReceiver
        @SuppressLint({"MissingPermission"})
        public void onReceive(Context context, Intent intent) {
            BluetoothDevice bluetoothDevice;
            BluetoothDevice bluetoothDeviceM86796J1;
            context.getClass();
            intent.getClass();
            if (C15526s.m79938b(intent.getAction(), "android.bluetooth.device.action.BOND_STATE_CHANGED") && (bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE")) != null && (bluetoothDeviceM86796J1 = C17762r.this.m86796J1()) != null && C15526s.m79938b(bluetoothDevice.getAddress(), bluetoothDeviceM86796J1.getAddress())) {
                int intExtra = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", 10);
                int intExtra2 = intent.getIntExtra("android.bluetooth.device.extra.PREVIOUS_BOND_STATE", 10);
                C15836a.a aVar = C15836a.f84054a;
                aVar.m80962q(C17762r.this.f90952a).mo80953a("BT配对状态变化: " + C17762r.this.m86855a1(intExtra2) + " -> " + C17762r.this.m86855a1(intExtra) + ", 设备: " + bluetoothDevice.getAddress(), new Object[0]);
                C17762r.this.f90917I0.setValue(Integer.valueOf(intExtra));
                switch (intExtra) {
                    case 10:
                        if (intExtra2 == 11) {
                            aVar.m80962q(C17762r.this.f90952a).mo80959n("经典蓝牙配对失败: " + bluetoothDevice.getAddress(), new Object[0]);
                            C17762r.this.m86940v3();
                        }
                        break;
                    case 11:
                        aVar.m80962q(C17762r.this.f90952a).mo80953a("经典蓝牙配对中: " + bluetoothDevice.getAddress(), new Object[0]);
                        break;
                    case 12:
                        C15836a.b bVarM80962q = aVar.m80962q(C17762r.this.f90952a);
                        String address = bluetoothDevice.getAddress();
                        C17762r c17762r = C17762r.this;
                        bVarM80962q.mo80956h("经典蓝牙配对成功: " + address + ", transport=" + c17762r.m86863c1(c17762r.f90951Z0), new Object[0]);
                        C17762r.this.f90921K0 = 0;
                        C17762r.this.f90925M0 = false;
                        C17762r.this.m86948x3(bluetoothDevice);
                        break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ql.r$k0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$measureStress$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class k0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91206h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f91207i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k0(boolean z10, InterfaceC2014e<? super k0> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91207i = z10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new k0(this.f91207i, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((k0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91206h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            HealthDetect healthDetect = new HealthDetect();
            boolean z10 = this.f91207i;
            healthDetect.setType(HealthDetect.Type.STRESS);
            healthDetect.setEnable(z10);
            BTCommandManager.getInstance().command_a2d_healthDetect(healthDetect);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$k1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$onReceiveData$9", m71961f = "AppBleManager.kt", m71962l = {3244}, m71963m = "invokeSuspend")
    public static final class k1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91208h;

        public k1(InterfaceC2014e<? super k1> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new k1(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((k1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91208h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C17762r.this.f90971g0;
                Boolean boolM71954a = C13431b.m71954a(false);
                this.f91208h = 1;
                if (interfaceC2057v.emit(boolM71954a, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("发送同声传译停止事件", new Object[0]);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$k2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$setRaiseWrist$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class k2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91210h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f91212j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k2(boolean z10, InterfaceC2014e<? super k2> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91212j = z10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new k2(this.f91212j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((k2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91210h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C17762r.this.f90982k.command_a2d_setRaiseHand(this.f91212j);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$l */
    public static final class l implements BTConnectListener {
        public l() {
        }

        /* JADX INFO: renamed from: a */
        public static CharSequence m86970a(byte b10) {
            return String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
        }

        @Override // com.qix.library.sdk.BTConnectListener
        public void onBleDataBlockChanged(BluetoothGatt bluetoothGatt, int i10, int i11) {
        }

        @Override // com.qix.library.sdk.BTConnectListener
        public void onCommand_d2a(byte[] bArr) {
            boolean z10;
            byte b10;
            if (bArr != null && bArr.length > 7) {
                byte b11 = bArr[3];
                if (b11 == 112) {
                    C17762r.this.f90961d = bArr[7] & 255;
                    switch (bArr[6] & 255) {
                        case 12:
                            C17762r.this.m86901l3(bArr);
                            break;
                        case 13:
                            C17762r.this.m86893j3(bArr);
                            break;
                        case 14:
                            C17762r.this.m86897k3(bArr);
                            break;
                        case 15:
                            if (bArr.length > 8) {
                                C17762r.this.f90967f = (bArr[7] & 255) | ((bArr[8] & 255) << 8);
                                C17762r.this.f90970g = bArr.length > 9 ? bArr[9] & 255 : -1;
                                C17762r.this.f90973h = bArr.length > 10 ? bArr[10] & 255 : -1;
                                C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("0x0F 协商应答: bitmask=" + C17762r.this.f90967f + ", 语音下载播放支持位=" + C17762r.this.m86935u2() + ", 图片下载和上传支持位=" + C17762r.this.m86824S1(), new Object[0]);
                            }
                            break;
                    }
                } else if (b11 == 115) {
                    C17762r.this.f90964e = bArr[6] & 255;
                    int i10 = C17762r.this.f90964e;
                    if ((i10 != 0 ? i10 != 1 ? true : C21295i.f103124a.m99218d() : C21295i.f103124a.m99217c()) && bArr.length > 9 && bArr[7] == 1 && bArr[8] == 0) {
                        C15040u2.f81526e.m77836a().m77830k(bArr[9] & 255);
                    }
                }
            }
            if (bArr != null && bArr.length > 6) {
                int i11 = bArr[6] & 255;
                byte b12 = bArr[3];
                if (b12 == -59) {
                    C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80959n("升级通道结果(0xC5): code=" + i11 + (i11 != 0 ? " <- 非0即onUpdateError来源" : ""), new Object[0]);
                } else if (b12 == -61) {
                    if (i11 != 0) {
                        C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80959n("升级通道数据应答(0xC3): status=" + i11 + " <- onUpdateError来源", new Object[0]);
                    }
                } else if (b12 == -63 && i11 != 1) {
                    C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80959n("升级通道请求应答(0xC1): state=" + i11 + " <- 设备拒绝", new Object[0]);
                }
            }
            if (bArr == null || bArr.length <= 7 || bArr[3] != -114) {
                z10 = true;
                b10 = -114;
            } else {
                b10 = -114;
                z10 = true;
                C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("0x8E 原始帧: size=" + bArr.length + ", hex=" + C20796n.m97684Z(bArr, " ", null, null, 0, null, new InterfaceC16567l() { // from class: ql.s
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj) {
                        return C17762r.l.m86970a(((Byte) obj).byteValue());
                    }
                }, 30, null), new Object[0]);
            }
            if (bArr != null && bArr.length > 7 && bArr[3] == b10 && bArr[6] == z10 && bArr[7] == 0) {
                boolean z11 = (bArr.length <= 18 || bArr[18] != z10) ? false : z10;
                boolean z12 = (bArr.length <= 19 || bArr[19] != z10) ? false : z10;
                if (bArr.length <= 20 || bArr[20] != z10) {
                    z10 = false;
                }
                C21275b0 c21275b0 = C21275b0.f103086a;
                c21275b0.m99175p("kv_ai_qa_support", Boolean.valueOf(z11));
                c21275b0.m99175p("kv_ai_alarm_support", Boolean.valueOf(z12));
                c21275b0.m99175p("kv_spoken_language_support", Boolean.valueOf(z10));
                C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("0x8E 能力位: AI问答=" + z11 + ", AI闹钟=" + z12 + ", 口语训练=" + z10 + " (size=" + bArr.length + ")", new Object[0]);
            }
            if (bArr != null && bArr.length > 7 && bArr[r11] == -111) {
                C17762r.this.m86939v2(bArr[r13] & 255, bArr[7] & 255, bArr.length > 8 ? bArr[8] & 255 : -1);
            }
            try {
                BTCommandManager bTCommandManager = BTCommandManager.getInstance();
                Context context = C17762r.this.f90979j;
                if (context == null) {
                    C15526s.m79949m(C11869f.f67397X);
                    context = null;
                }
                bTCommandManager.command_d2a_parse(context, bArr, C17762r.this);
                UpdateManager.getInstance().responseDisposal(bArr);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80954b("蓝牙数据解析 error =》》 " + e10, new Object[0]);
            }
        }

        @Override // com.qix.library.sdk.BTConnectListener
        public void onCommand_d2a_raw(byte[] bArr) {
        }

        @Override // com.qix.library.sdk.BTConnectListener
        public void onConnectDevice(BluetoothDevice bluetoothDevice) {
        }

        @Override // com.qix.library.sdk.BTConnectListener
        public void onConnectState(int i10) {
            C17762r.this.m86770B4(i10);
        }

        @Override // com.qix.library.sdk.BTConnectListener
        public void onScanDevice(BluetoothLeDevice bluetoothLeDevice) {
            bluetoothLeDevice.getClass();
        }
    }

    /* JADX INFO: renamed from: ql.r$l0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$measureTemp$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class l0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91214h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f91215i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l0(boolean z10, InterfaceC2014e<? super l0> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91215i = z10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new l0(this.f91215i, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((l0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91214h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            byte[] bArrM99168c = C21275b0.f103086a.m99168c("function_bytes", new byte[0]);
            C21328y0.a aVar = C21328y0.f103277a;
            bArrM99168c.getClass();
            if (aVar.m99412h(bArrM99168c, 19) != 0) {
                BTCommandManager.getInstance().command_a2d_startTempTest(this.f91215i);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$l1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$onSdkBindQueueDrained$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class l1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91216h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ byte[] f91217i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C17762r f91218j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l1(byte[] bArr, C17762r c17762r, InterfaceC2014e<? super l1> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91217i = bArr;
            this.f91218j = c17762r;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new l1(this.f91217i, this.f91218j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((l1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91216h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C17719b.f90458u.m86435a().m86398B();
            C21328y0.a aVar = C21328y0.f103277a;
            this.f91218j.f90912G.setValue(C13431b.m71954a(aVar.m99412h(this.f91217i, 0) == 1));
            boolean z10 = aVar.m99412h(this.f91217i, 33) == 1;
            boolean z11 = aVar.m99412h(this.f91217i, 34) == 1;
            boolean z12 = aVar.m99412h(this.f91217i, 35) == 1;
            boolean z13 = aVar.m99412h(this.f91217i, 36) == 1;
            boolean z14 = aVar.m99412h(this.f91217i, 40) == 1;
            boolean z15 = aVar.m99412h(this.f91217i, 42) == 1;
            boolean z16 = aVar.m99412h(this.f91217i, 47) == 1;
            boolean z17 = aVar.m99412h(this.f91217i, 51) == 1;
            boolean z18 = aVar.m99412h(this.f91217i, 63) == 1;
            this.f91218j.f90916I.setValue(C13431b.m71954a(aVar.m99412h(this.f91217i, 74) == 1));
            if (z10 || z11 || z12 || z13 || z14 || z15 || z16 || z17 || z18) {
                C15836a.f84054a.m80962q(this.f91218j.f90952a).mo80953a("检测到设备支持杰里SDK功能，开始初始化（队列排空时点）...", new Object[0]);
                this.f91218j.m86815P2();
                this.f91218j.m86768B2();
            } else {
                C15836a.f84054a.m80962q(this.f91218j.f90952a).mo80953a("设备不支持杰里SDK功能，跳过初始化", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$l2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$setResetDevice$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class l2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91219h;

        public l2(InterfaceC2014e<? super l2> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new l2(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((l2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91219h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C17762r.this.f90982k.command_a2d_setSystem(0);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$m */
    public static final class m implements CameraFastListener {
        public m() {
        }

        @Override // com.qix.library.sdk.CameraFastListener
        public void onCameraFastNotify(byte[] bArr) {
            C14661p c14661p = C17762r.this.f90957b1;
            if (c14661p != null && bArr != null) {
                c14661p.m76290X(bArr);
                return;
            }
            C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80959n("FD05 通知到达但无会话，丢弃 " + (bArr != null ? bArr.length : -1) + " 字节", new Object[0]);
        }

        @Override // com.qix.library.sdk.CameraFastListener
        public void onCameraFastNotifySubscribed(boolean z10) {
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q(C17762r.this.f90952a).mo80956h("FD05 订阅回调: " + z10, new Object[0]);
            C14661p c14661p = C17762r.this.f90957b1;
            if (c14661p != null) {
                c14661p.m76291Y(z10);
            } else {
                aVar.m80962q(C17762r.this.f90952a).mo80959n("FD05 订阅回调到达但无会话", new Object[0]);
            }
        }

        @Override // com.qix.library.sdk.CameraFastListener
        public void onCameraFastWriteReady() {
            C14661p c14661p = C17762r.this.f90957b1;
            if (c14661p != null) {
                c14661p.m76293a0();
            }
        }
    }

    /* JADX INFO: renamed from: ql.r$m0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$metResponse$1", m71961f = "AppBleManager.kt", m71962l = {3669}, m71963m = "invokeSuspend")
    public static final class m0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f91222h;

        /* JADX INFO: renamed from: i */
        public Object f91223i;

        /* JADX INFO: renamed from: j */
        public Object f91224j;

        /* JADX INFO: renamed from: k */
        public Object f91225k;

        /* JADX INFO: renamed from: l */
        public Object f91226l;

        /* JADX INFO: renamed from: m */
        public Object f91227m;

        /* JADX INFO: renamed from: n */
        public Object f91228n;

        /* JADX INFO: renamed from: o */
        public Object f91229o;

        /* JADX INFO: renamed from: p */
        public Object f91230p;

        /* JADX INFO: renamed from: q */
        public Object f91231q;

        /* JADX INFO: renamed from: r */
        public int f91232r;

        /* JADX INFO: renamed from: s */
        public int f91233s;

        /* JADX INFO: renamed from: t */
        public int f91234t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ MetReturn f91236v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m0(MetReturn metReturn, InterfaceC2014e<? super m0> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91236v = metReturn;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new m0(this.f91236v, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((m0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0072  */
        /* JADX WARN: Code duplicated, block: B:19:0x0142 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x0143  */
        /* JADX WARN: Code duplicated, block: B:24:0x00a5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:27:? A[LOOP:0: B:13:0x006c->B:27:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0143 -> B:21:0x014a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 342
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p585ql.C17762r.m0.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: ql.r$m1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$oxygenResponse$1", m71961f = "AppBleManager.kt", m71962l = {3942}, m71963m = "invokeSuspend")
    public static final class m1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f91237h;

        /* JADX INFO: renamed from: i */
        public Object f91238i;

        /* JADX INFO: renamed from: j */
        public Object f91239j;

        /* JADX INFO: renamed from: k */
        public Object f91240k;

        /* JADX INFO: renamed from: l */
        public Object f91241l;

        /* JADX INFO: renamed from: m */
        public Object f91242m;

        /* JADX INFO: renamed from: n */
        public Object f91243n;

        /* JADX INFO: renamed from: o */
        public Object f91244o;

        /* JADX INFO: renamed from: p */
        public Object f91245p;

        /* JADX INFO: renamed from: q */
        public Object f91246q;

        /* JADX INFO: renamed from: r */
        public int f91247r;

        /* JADX INFO: renamed from: s */
        public int f91248s;

        /* JADX INFO: renamed from: t */
        public long f91249t;

        /* JADX INFO: renamed from: u */
        public int f91250u;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ OxygensReturn f91252w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m1(OxygensReturn oxygensReturn, InterfaceC2014e<? super m1> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91252w = oxygensReturn;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new m1(this.f91252w, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((m1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0072  */
        /* JADX WARN: Code duplicated, block: B:19:0x0140 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x0141  */
        /* JADX WARN: Code duplicated, block: B:24:0x00a5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:27:? A[LOOP:0: B:13:0x006c->B:27:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0141 -> B:21:0x0148). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 340
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p585ql.C17762r.m1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: ql.r$m2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$setScreenTime$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class m2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91253h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f91255j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m2(int i10, InterfaceC2014e<? super m2> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91255j = i10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new m2(this.f91255j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((m2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91253h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C17762r.this.f90982k.command_a2d_setDormant(this.f91255j);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$n */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$connectBt$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class n extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91256h;

        public n(InterfaceC2014e<? super n> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new n(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((n) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91256h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            if (C17762r.this.m86921q4()) {
                C17762r.this.m86920q3();
                BluetoothDevice bluetoothDeviceM86796J1 = C17762r.this.m86796J1();
                if (bluetoothDeviceM86796J1 != null) {
                    C17762r c17762r = C17762r.this;
                    String address = bluetoothDeviceM86796J1.getAddress();
                    if (address != null && address.length() != 0) {
                        Context context = c17762r.f90979j;
                        Context context2 = null;
                        if (context == null) {
                            C15526s.m79949m(C11869f.f67397X);
                            context = null;
                        }
                        if (HIDBondUtils.pairConnectedState(context, bluetoothDeviceM86796J1.getAddress()) == 2 || bluetoothDeviceM86796J1.getBondState() == 12) {
                            c17762r.f90917I0.setValue(C13431b.m71958e(12));
                            C15836a.f84054a.m80962q(c17762r.f90952a).mo80953a("设备通话蓝牙已绑定！", new Object[0]);
                        } else if (MyApp.f69527f.m66897b()) {
                            c17762r.f90921K0 = 0;
                            c17762r.f90925M0 = false;
                            int iM86859b1 = c17762r.m86859b1();
                            c17762r.f90951Z0 = iM86859b1;
                            C15836a.f84054a.m80962q(c17762r.f90952a).mo80953a("发起BT配对: " + bluetoothDeviceM86796J1.getAddress() + ", transport=" + c17762r.m86863c1(iM86859b1), new Object[0]);
                            Context context3 = c17762r.f90979j;
                            if (context3 == null) {
                                C15526s.m79949m(C11869f.f67397X);
                            } else {
                                context2 = context3;
                            }
                            C13431b.m71954a(HIDBondUtils.createBond(context2, bluetoothDeviceM86796J1, iM86859b1));
                        } else {
                            C15836a.f84054a.m80962q(c17762r.f90952a).mo80953a("App 在后台，挂起 BT 配对请求，待回前台补发", new Object[0]);
                            c17762r.f90949Y0 = true;
                        }
                    }
                }
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$n0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$moreDialResponse$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class n0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91258h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ MoreDial f91259i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C17762r f91260j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n0(MoreDial moreDial, C17762r c17762r, InterfaceC2014e<? super n0> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91259i = moreDial;
            this.f91260j = c17762r;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new n0(this.f91259i, this.f91260j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((n0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91258h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C21275b0 c21275b0 = C21275b0.f103086a;
            c21275b0.m99175p("dial_type", C13431b.m71958e(this.f91259i.getType()));
            this.f91260j.f90920K.setValue(this.f91259i);
            c21275b0.m99175p("has_massive_dial_type", C13431b.m71954a(this.f91259i.getIsShow() == 1));
            C15836a.f84054a.m80962q(this.f91260j.f90952a).mo80953a("表盘类型返回：" + this.f91259i, new Object[0]);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$n1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$pressureResponse$1", m71961f = "AppBleManager.kt", m71962l = {3896}, m71963m = "invokeSuspend")
    public static final class n1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f91261h;

        /* JADX INFO: renamed from: i */
        public Object f91262i;

        /* JADX INFO: renamed from: j */
        public Object f91263j;

        /* JADX INFO: renamed from: k */
        public Object f91264k;

        /* JADX INFO: renamed from: l */
        public Object f91265l;

        /* JADX INFO: renamed from: m */
        public Object f91266m;

        /* JADX INFO: renamed from: n */
        public Object f91267n;

        /* JADX INFO: renamed from: o */
        public Object f91268o;

        /* JADX INFO: renamed from: p */
        public Object f91269p;

        /* JADX INFO: renamed from: q */
        public Object f91270q;

        /* JADX INFO: renamed from: r */
        public int f91271r;

        /* JADX INFO: renamed from: s */
        public int f91272s;

        /* JADX INFO: renamed from: t */
        public long f91273t;

        /* JADX INFO: renamed from: u */
        public int f91274u;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ PressuresReturn f91276w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n1(PressuresReturn pressuresReturn, InterfaceC2014e<? super n1> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91276w = pressuresReturn;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new n1(this.f91276w, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((n1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0074  */
        /* JADX WARN: Code duplicated, block: B:17:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:24:0x015d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0153 -> B:23:0x0158). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                Method dump skipped, instruction units count: 358
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p585ql.C17762r.n1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: ql.r$n2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$setSedentaryRemind$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class n2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91277h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SedentaryModel f91279j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n2(SedentaryModel sedentaryModel, InterfaceC2014e<? super n2> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91279j = sedentaryModel;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new n2(this.f91279j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((n2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91277h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            SedentaryReturn sedentaryReturn = new SedentaryReturn();
            SedentaryModel sedentaryModel = this.f91279j;
            sedentaryReturn.setEnable(sedentaryModel.isOpen());
            sedentaryReturn.setStartHour(sedentaryModel.getStartHour());
            sedentaryReturn.setStartMinute(sedentaryModel.getStartMinute());
            sedentaryReturn.setEndHour(sedentaryModel.getEndHour());
            sedentaryReturn.setEndMinute(sedentaryModel.getEndMinute());
            sedentaryReturn.setRepeat(sedentaryModel.getRepeat());
            sedentaryReturn.setTime(sedentaryModel.getInterval());
            C17762r.this.f90982k.command_a2d_setSedentary(sedentaryReturn);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$o */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$contactsTotalResponse$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class o extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91280h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f91282j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(int i10, InterfaceC2014e<? super o> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91282j = i10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new o(this.f91282j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((o) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91280h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("设备同步联系人的最大个数：" + this.f91282j, new Object[0]);
            C21275b0.f103086a.m99175p("contacts_total", C13431b.m71958e(this.f91282j));
            C17762r.this.f91002u.setValue(C13431b.m71958e(this.f91282j));
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$o0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$notifyResponse$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class o0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91283h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f91285j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o0(int i10, InterfaceC2014e<? super o0> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91285j = i10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new o0(this.f91285j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((o0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91283h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("消息通知返回：" + this.f91285j, new Object[0]);
            C21275b0.f103086a.m99175p("notify_value", C13431b.m71958e(this.f91285j));
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$o1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$requestEventResponse$1", m71961f = "AppBleManager.kt", m71962l = {4069}, m71963m = "invokeSuspend")
    public static final class o1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91286h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f91287i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C17762r f91288j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o1(int i10, C17762r c17762r, InterfaceC2014e<? super o1> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91287i = i10;
            this.f91288j = c17762r;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new o1(this.f91287i, this.f91288j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((o1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91286h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                if (this.f91287i == 3) {
                    C17762r c17762r = this.f91288j;
                    this.f91286h = 1;
                    if (c17762r.m86943w2(this) == objM10689f) {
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

    /* JADX INFO: renamed from: ql.r$o2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$setSportGoal$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class o2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91289h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f91291j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o2(int i10, InterfaceC2014e<? super o2> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91291j = i10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new o2(this.f91291j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((o2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91289h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C17762r.this.f90982k.command_a2d_setSportGoal(this.f91291j);
            C17762r.this.f91006w.setValue(C13431b.m71958e(this.f91291j));
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$p */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$customThemeResponse$1", m71961f = "AppBleManager.kt", m71962l = {3867}, m71963m = "invokeSuspend")
    public static final class p extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f91292h;

        /* JADX INFO: renamed from: i */
        public int f91293i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ CustomTheme f91294j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C17762r f91295k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(CustomTheme customTheme, C17762r c17762r, InterfaceC2014e<? super p> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91294j = customTheme;
            this.f91295k = c17762r;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new p(this.f91294j, this.f91295k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((p) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            ThemeConfig themeConfig;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91293i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                ThemeConfig themeConfig2 = new ThemeConfig(this.f91294j.getWidth(), this.f91294j.getHeight(), this.f91294j.getSupportCustom(), this.f91294j.getCustomState());
                C21275b0.f103086a.m99177r("theme_config", themeConfig2);
                InterfaceC2057v interfaceC2057v = this.f91295k.f90941U0;
                CustomTheme customTheme = this.f91294j;
                this.f91292h = themeConfig2;
                this.f91293i = 1;
                if (interfaceC2057v.emit(customTheme, this) == objM10689f) {
                    return objM10689f;
                }
                themeConfig = themeConfig2;
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                themeConfig = (ThemeConfig) this.f91292h;
                C20234p.m95621b(obj);
            }
            C15836a.f84054a.m80962q(this.f91295k.f90952a).mo80953a("表盘配置信息返回：" + themeConfig, new Object[0]);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$p0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$notifyResponse1$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class p0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91296h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f91298j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p0(int i10, InterfaceC2014e<? super p0> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91298j = i10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new p0(this.f91298j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((p0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91296h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("消息通知返回1：" + this.f91298j, new Object[0]);
            C21275b0.f103086a.m99175p("notify_support", C13431b.m71958e(this.f91298j));
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$p1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$restartJlBluetoothConnection$1", m71961f = "AppBleManager.kt", m71962l = {800, 802}, m71963m = "invokeSuspend")
    public static final class p1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f91299h;

        /* JADX INFO: renamed from: i */
        public Object f91300i;

        /* JADX INFO: renamed from: j */
        public Object f91301j;

        /* JADX INFO: renamed from: k */
        public Object f91302k;

        /* JADX INFO: renamed from: l */
        public int f91303l;

        public p1(InterfaceC2014e<? super p1> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new p1(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((p1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            BluetoothDevice bluetoothDeviceM86796J1;
            BluetoothManager bluetoothManager;
            BluetoothDevice remoteDevice;
            BluetoothDevice connectDevice;
            BluetoothDevice bluetoothDevice;
            BluetoothDevice bluetoothDevice2;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91303l;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        BluetoothDevice bluetoothDevice3 = (BluetoothDevice) this.f91302k;
                        BluetoothDevice bluetoothDevice4 = (BluetoothDevice) this.f91301j;
                        bluetoothManager = (BluetoothManager) this.f91300i;
                        BluetoothDevice bluetoothDevice5 = (BluetoothDevice) this.f91299h;
                        C20234p.m95621b(obj);
                        connectDevice = bluetoothDevice3;
                        remoteDevice = bluetoothDevice4;
                        bluetoothDeviceM86796J1 = bluetoothDevice5;
                    } else {
                        if (i10 != 2) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        bluetoothDevice = (BluetoothDevice) this.f91301j;
                        bluetoothDevice2 = (BluetoothDevice) this.f91299h;
                        C20234p.m95621b(obj);
                    }
                    bluetoothDeviceM86796J1 = bluetoothDevice2;
                    remoteDevice = bluetoothDevice;
                    C17762r.this.f90905C0 = 0;
                    C17762r.this.f90909E0 = false;
                    C17762r.this.f90915H0 = true;
                    C15836a.a aVar = C15836a.f84054a;
                    aVar.m80962q(C17762r.this.f90952a).mo80956h("restartJlBluetoothConnection: 发起杰里蓝牙强制连接，设备: " + bluetoothDeviceM86796J1.getName(), new Object[0]);
                    JLBluetoothHelper.getInstance().connectDevice(remoteDevice, C17762r.this.f90981j1);
                    aVar.m80962q(C17762r.this.f90952a).mo80953a("restartJlBluetoothConnection: 已发起杰里蓝牙重连", new Object[0]);
                    return C20221e0.f100007a;
                }
                C20234p.m95621b(obj);
                bluetoothDeviceM86796J1 = C17762r.this.m86796J1();
                if (bluetoothDeviceM86796J1 == null) {
                    C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80959n("restartJlBluetoothConnection: 未获取到已连接设备", new Object[0]);
                    return C20221e0.f100007a;
                }
                Context context = C17762r.this.f90979j;
                if (context == null) {
                    C15526s.m79949m(C11869f.f67397X);
                    context = null;
                }
                Object systemService = context.getSystemService(BluetoothConstant.BLUETOOTH_MANAGER);
                bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
                if (bluetoothManager == null) {
                    C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80959n("restartJlBluetoothConnection: BluetoothManager 为空", new Object[0]);
                    return C20221e0.f100007a;
                }
                remoteDevice = bluetoothManager.getAdapter().getRemoteDevice(bluetoothDeviceM86796J1.getAddress());
                connectDevice = JLBluetoothHelper.getInstance().getConnectDevice();
                if (connectDevice != null) {
                    C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80956h("restartJlBluetoothConnection: 发现已有杰里连接，先断开清理", new Object[0]);
                    JLBluetoothHelper.getInstance().disconnectDevice(connectDevice);
                    this.f91299h = bluetoothDeviceM86796J1;
                    this.f91300i = C13441l.m71974a(bluetoothManager);
                    this.f91301j = remoteDevice;
                    this.f91302k = C13441l.m71974a(connectDevice);
                    this.f91303l = 1;
                    if (C20917x0.m98062a(800L, this) == objM10689f) {
                    }
                    return objM10689f;
                }
                C17762r.this.f90905C0 = 0;
                C17762r.this.f90909E0 = false;
                C17762r.this.f90915H0 = true;
                C15836a.a aVar2 = C15836a.f84054a;
                aVar2.m80962q(C17762r.this.f90952a).mo80956h("restartJlBluetoothConnection: 发起杰里蓝牙强制连接，设备: " + bluetoothDeviceM86796J1.getName(), new Object[0]);
                JLBluetoothHelper.getInstance().connectDevice(remoteDevice, C17762r.this.f90981j1);
                aVar2.m80962q(C17762r.this.f90952a).mo80953a("restartJlBluetoothConnection: 已发起杰里蓝牙重连", new Object[0]);
                return C20221e0.f100007a;
                JLBluetoothHelper.getInstance().destroy();
                this.f91299h = bluetoothDeviceM86796J1;
                this.f91300i = C13441l.m71974a(bluetoothManager);
                this.f91301j = remoteDevice;
                this.f91302k = C13441l.m71974a(connectDevice);
                this.f91303l = 2;
                if (C20917x0.m98062a(200L, this) != objM10689f) {
                    bluetoothDevice = remoteDevice;
                    bluetoothDevice2 = bluetoothDeviceM86796J1;
                    bluetoothDeviceM86796J1 = bluetoothDevice2;
                    remoteDevice = bluetoothDevice;
                    C17762r.this.f90905C0 = 0;
                    C17762r.this.f90909E0 = false;
                    C17762r.this.f90915H0 = true;
                    C15836a.a aVar3 = C15836a.f84054a;
                    aVar3.m80962q(C17762r.this.f90952a).mo80956h("restartJlBluetoothConnection: 发起杰里蓝牙强制连接，设备: " + bluetoothDeviceM86796J1.getName(), new Object[0]);
                    JLBluetoothHelper.getInstance().connectDevice(remoteDevice, C17762r.this.f90981j1);
                    aVar3.m80962q(C17762r.this.f90952a).mo80953a("restartJlBluetoothConnection: 已发起杰里蓝牙重连", new Object[0]);
                    return C20221e0.f100007a;
                }
                return objM10689f;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80955c(e10, "restartJlBluetoothConnection 异常", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: ql.r$p2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$setTempMonitor$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class p2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91305h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f91307j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ int f91308k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p2(boolean z10, int i10, InterfaceC2014e<? super p2> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91307j = z10;
            this.f91308k = i10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new p2(this.f91307j, this.f91308k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((p2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91305h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            TempDetectReturn tempDetectReturn = new TempDetectReturn();
            boolean z10 = this.f91307j;
            int i10 = this.f91308k;
            tempDetectReturn.setEnable(z10);
            tempDetectReturn.setInterval(i10);
            C17762r.this.f90982k.command_a2d_setTempDetect(tempDetectReturn);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$q */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$deviceThemeResponse$1", m71961f = "AppBleManager.kt", m71962l = {3950, 3953}, m71963m = "invokeSuspend")
    public static final class q extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91309h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Theme f91311j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Theme theme, InterfaceC2014e<? super q> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91311j = theme;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new q(this.f91311j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((q) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0071, code lost:
        
            if (r7.emit(r1, r6) == r0) goto L15;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91309h;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                } else {
                    if (i10 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
            C20234p.m95621b(obj);
            C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("表盘信息：" + this.f91311j, new Object[0]);
            C17762r.this.f90966e1 = this.f91311j.getCount();
            this.f91309h = 1;
            if (C20917x0.m98062a(50L, this) != objM10689f) {
            }
            return objM10689f;
            C17762r.this.f90904C.setValue(this.f91311j);
            InterfaceC2057v interfaceC2057v = C17762r.this.f90908E;
            Theme theme = this.f91311j;
            this.f91309h = 2;
        }
    }

    /* JADX INFO: renamed from: ql.r$q0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$onReceiveData$1", m71961f = "AppBleManager.kt", m71962l = {3069, 3077}, m71963m = "invokeSuspend")
    public static final class q0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f91312h;

        /* JADX INFO: renamed from: i */
        public int f91313i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f91314j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ long f91315k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C17762r f91316l;

        /* JADX INFO: renamed from: ql.r$q0$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$onReceiveData$1$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f91317h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C17762r f91318i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C16506e0 f91319j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C17762r c17762r, C16506e0 c16506e0, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f91318i = c17762r;
                this.f91319j = c16506e0;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f91318i, this.f91319j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f91317h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C21282d1 c21282d1 = C21282d1.f103096a;
                Context context = this.f91318i.f90979j;
                if (context == null) {
                    C15526s.m79949m(C11869f.f67397X);
                    context = null;
                }
                c21282d1.m99192h(context, this.f91319j.m82965d());
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q0(String str, long j10, C17762r c17762r, InterfaceC2014e<? super q0> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91314j = str;
            this.f91315k = j10;
            this.f91316l = c17762r;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new q0(this.f91314j, this.f91315k, this.f91316l, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((q0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x008c, code lost:
        
            if (p766yo.C20842g.m97842g(r0, r2, r8) == r1) goto L25;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91313i;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                    } else {
                        if (i10 != 2) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    return C20221e0.f100007a;
                }
                C20234p.m95621b(obj);
                InterfaceC16086h7 interfaceC16086h7Mo66930H = C17726d0.f90531a.m86442b().mo66930H();
                String str = this.f91314j;
                str.getClass();
                long j10 = this.f91315k;
                this.f91313i = 1;
                obj = interfaceC16086h7Mo66930H.mo81876a(str, j10, this);
                if (obj == objM10689f) {
                }
                return objM10689f;
                C16506e0 c16506e0 = (C16506e0) obj;
                if (c16506e0 == null) {
                    C15836a.f84054a.m80962q(this.f91316l.f90952a).mo80959n("未找到语音记录: contact=" + this.f91314j + ", msgSeq=" + this.f91315k, new Object[0]);
                    return C20221e0.f100007a;
                }
                AbstractC20875m2 abstractC20875m2M97805c = C20834e1.m97805c();
                a aVar = new a(this.f91316l, c16506e0, null);
                this.f91312h = C13441l.m71974a(c16506e0);
                this.f91313i = 2;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(this.f91316l.f90952a).mo80955c(e10, "播放微信语音失败", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: ql.r$q1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$retryBtBond$1", m71961f = "AppBleManager.kt", m71962l = {1039}, m71963m = "invokeSuspend")
    public static final class q1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91320h;

        public q1(InterfaceC2014e<? super q1> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new q1(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((q1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91320h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("BT配对失败，开始第" + C17762r.this.f90921K0 + "次重试...", new Object[0]);
                    this.f91320h = 1;
                    if (C20917x0.m98062a(2000L, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                BluetoothDevice bluetoothDeviceM86796J1 = C17762r.this.m86796J1();
                if (bluetoothDeviceM86796J1 != null && ((Number) C17762r.this.f90990o.getValue()).intValue() == C17762r.f90892k1.m86960c()) {
                    Context context = C17762r.this.f90979j;
                    Context context2 = null;
                    if (context == null) {
                        C15526s.m79949m(C11869f.f67397X);
                        context = null;
                    }
                    if (HIDBondUtils.pairConnectedState(context, bluetoothDeviceM86796J1.getAddress()) == 2) {
                        C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("设备已配对，无需重试", new Object[0]);
                        C17762r.this.f90921K0 = 0;
                    } else {
                        if (!MyApp.f69527f.m66897b()) {
                            C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("App 在后台，BT配对重试挂起，待回前台补发", new Object[0]);
                            C17762r.this.f90949Y0 = true;
                            C20221e0 c20221e0 = C20221e0.f100007a;
                            C17762r.this.f90925M0 = false;
                            return c20221e0;
                        }
                        int iM86859b1 = C17762r.this.m86859b1();
                        C17762r.this.f90951Z0 = iM86859b1;
                        Context context3 = C17762r.this.f90979j;
                        if (context3 == null) {
                            C15526s.m79949m(C11869f.f67397X);
                        } else {
                            context2 = context3;
                        }
                        HIDBondUtils.createBond(context2, bluetoothDeviceM86796J1, iM86859b1);
                        C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("BT配对第" + C17762r.this.f90921K0 + "次重试已发起, transport=" + C17762r.this.m86863c1(iM86859b1), new Object[0]);
                    }
                }
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80954b("BT配对第" + C17762r.this.f90921K0 + "次重试异常: " + e10, new Object[0]);
            } finally {
                C17762r.this.f90925M0 = false;
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$q2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$setTimeMode$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class q2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91322h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f91324j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q2(boolean z10, InterfaceC2014e<? super q2> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91324j = z10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new q2(this.f91324j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((q2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91322h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C17762r.this.f90982k.command_a2d_set24HourSystem(this.f91324j);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$r */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$disconnectDevice$1", m71961f = "AppBleManager.kt", m71962l = {MapParams.Const.LayerType.MAP_LAYER_TYPE_THROUGH_NODE, 1279}, m71963m = "invokeSuspend")
    public static final class r extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public boolean f91325h;

        /* JADX INFO: renamed from: i */
        public boolean f91326i;

        /* JADX INFO: renamed from: j */
        public Object f91327j;

        /* JADX INFO: renamed from: k */
        public int f91328k;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ boolean f91330m;

        /* JADX INFO: renamed from: ql.r$r$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$disconnectDevice$1$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f91331h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f91332i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C17762r f91333j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z10, C17762r c17762r, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f91332i = z10;
                this.f91333j = c17762r;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f91332i, this.f91333j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f91331h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C15066z3.m77936p1().m78040n2();
                C15020q2.m77609Z0().m77770o2();
                if (this.f91332i) {
                    this.f91333j.f90982k.command_a2d_unbindRequest();
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(boolean z10, InterfaceC2014e<? super r> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91330m = z10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new r(this.f91330m, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((r) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x01a6  */
        /* JADX WARN: Code duplicated, block: B:36:0x01ae  */
        /* JADX WARN: Code duplicated, block: B:37:0x01b2  */
        /* JADX WARN: Code duplicated, block: B:41:0x021f  */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            boolean zIsGrantedPermissions;
            byte[] bArr;
            boolean z10;
            int iM99412h;
            BluetoothDevice connectDevice;
            String strM99174n;
            Context context;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91328k;
            Context context2 = null;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                if (C17762r.this.f90979j == null) {
                    C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80954b("AppBleManager，没有初始化, 断开设备失败！", new Object[0]);
                    return C20221e0.f100007a;
                }
                Context context3 = C17762r.this.f90979j;
                if (context3 == null) {
                    C15526s.m79949m(C11869f.f67397X);
                    context3 = null;
                }
                zIsGrantedPermissions = XXPermissions.isGrantedPermissions(context3, Permission.BLUETOOTH_CONNECT);
                if (!zIsGrantedPermissions) {
                    C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80954b("BLUETOOTH_CONNECT权限没有打开，断开设备失败！", new Object[0]);
                    PopTip.show(StringUtils.getString(R.string.bluetooth_permission_error)).iconError();
                    return C20221e0.f100007a;
                }
                C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("开始解绑设备！", new Object[0]);
                C20852i.m97865d(C17762r.this.f90955b, C20834e1.m97805c(), null, new a(this.f91330m, C17762r.this, null), 2, null);
                C21275b0.f103086a.m99175p("device_bind_state", C13431b.m71954a(false));
                InterfaceC16060f interfaceC16060fMo66932f = C17726d0.f90531a.m86442b().mo66932f();
                this.f91325h = zIsGrantedPermissions;
                this.f91328k = 1;
                if (interfaceC16060fMo66932f.mo81785b(this) != objM10689f) {
                }
                return objM10689f;
            }
            if (i10 == 1) {
                zIsGrantedPermissions = this.f91325h;
                C20234p.m95621b(obj);
            } else {
                if (i10 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z10 = this.f91326i;
                bArr = (byte[]) this.f91327j;
                C20234p.m95621b(obj);
            }
            C21328y0.a aVar = C21328y0.f103277a;
            bArr.getClass();
            iM99412h = aVar.m99412h(bArr, 31);
            if ((bArr.length < 4 && iM99412h == 1) || z10) {
                strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                strM99174n.getClass();
                if (strM99174n.length() > 0) {
                    context = C17762r.this.f90979j;
                    if (context == null) {
                        C15526s.m79949m(C11869f.f67397X);
                    } else {
                        context2 = context;
                    }
                    HIDBondUtils.removePairDevice(context2, strM99174n);
                    C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("解绑已移除系统配对: " + strM99174n + " (bit31=" + iM99412h + ", isHid=" + z10 + ")", new Object[0]);
                }
            }
            C17762r.this.m86766A4();
            C15836a.a aVar2 = C15836a.f84054a;
            aVar2.m80962q(C17762r.this.f90952a).mo80953a("开始断连设备！", new Object[0]);
            C17762r.this.f90984l.disconnect();
            C21275b0.f103086a.m99175p("device_mac", "");
            C17755n0.f90816a.m86634s();
            connectDevice = JLBluetoothHelper.getInstance().getConnectDevice();
            if (connectDevice != null) {
                JLBluetoothHelper.getInstance().disconnectDevice(connectDevice);
            }
            JLBluetoothHelper.getInstance().destroy();
            aVar2.m80962q(C17762r.this.f90952a).mo80953a("已成功断开设备并清理杰里SDK状态！", new Object[0]);
            return C20221e0.f100007a;
            C15020q2.m77609Z0().m77705Q2();
            C15066z3.m77936p1().m77971H2();
            C14946d0.m77414x().m77438c0();
            C21275b0 c21275b0 = C21275b0.f103086a;
            c21275b0.m99175p("massive_dial_image_path", "");
            c21275b0.m99175p("custom_dial_image_path", "");
            c21275b0.m99178s("device_picture_info");
            c21275b0.m99178s("ai_function_config");
            c21275b0.m99178s("video_hd");
            C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("解绑已清除视频质量档位 KV_VIDEO_HD", new Object[0]);
            byte[] bArrM99168c = c21275b0.m99168c("function_bytes", new byte[0]);
            boolean zM99167a = c21275b0.m99167a("device_is_hid", false);
            c21275b0.m99175p("function_bytes", new byte[0]);
            c21275b0.m99175p("device_is_hid", C13431b.m71954a(false));
            c21275b0.m99175p("kv_ai_qa_support", C13431b.m71954a(false));
            c21275b0.m99175p("kv_ai_alarm_support", C13431b.m71954a(false));
            c21275b0.m99175p("kv_spoken_language_support", C13431b.m71954a(false));
            C17762r.this.f90990o.setValue(C13431b.m71958e(C17762r.f90892k1.m86964g()));
            C17762r.this.f90904C.setValue(new Theme());
            this.f91327j = bArrM99168c;
            this.f91325h = zIsGrantedPermissions;
            this.f91326i = zM99167a;
            this.f91328k = 2;
            if (C20917x0.m98062a(500L, this) != objM10689f) {
                bArr = bArrM99168c;
                z10 = zM99167a;
                C21328y0.a aVar3 = C21328y0.f103277a;
                bArr.getClass();
                iM99412h = aVar3.m99412h(bArr, 31);
                if (bArr.length < 4) {
                    strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                    strM99174n.getClass();
                    if (strM99174n.length() > 0) {
                        context = C17762r.this.f90979j;
                        if (context == null) {
                            C15526s.m79949m(C11869f.f67397X);
                        } else {
                            context2 = context;
                        }
                        HIDBondUtils.removePairDevice(context2, strM99174n);
                        C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("解绑已移除系统配对: " + strM99174n + " (bit31=" + iM99412h + ", isHid=" + z10 + ")", new Object[0]);
                    }
                } else {
                    strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                    strM99174n.getClass();
                    if (strM99174n.length() > 0) {
                        context = C17762r.this.f90979j;
                        if (context == null) {
                            C15526s.m79949m(C11869f.f67397X);
                        } else {
                            context2 = context;
                        }
                        HIDBondUtils.removePairDevice(context2, strM99174n);
                        C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("解绑已移除系统配对: " + strM99174n + " (bit31=" + iM99412h + ", isHid=" + z10 + ")", new Object[0]);
                    }
                }
                C17762r.this.m86766A4();
                C15836a.a aVar4 = C15836a.f84054a;
                aVar4.m80962q(C17762r.this.f90952a).mo80953a("开始断连设备！", new Object[0]);
                C17762r.this.f90984l.disconnect();
                C21275b0.f103086a.m99175p("device_mac", "");
                C17755n0.f90816a.m86634s();
                connectDevice = JLBluetoothHelper.getInstance().getConnectDevice();
                if (connectDevice != null) {
                    JLBluetoothHelper.getInstance().disconnectDevice(connectDevice);
                }
                JLBluetoothHelper.getInstance().destroy();
                aVar4.m80962q(C17762r.this.f90952a).mo80953a("已成功断开设备并清理杰里SDK状态！", new Object[0]);
                return C20221e0.f100007a;
            }
            return objM10689f;
        }
    }

    /* JADX INFO: renamed from: ql.r$r0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$onReceiveData$10", m71961f = "AppBleManager.kt", m71962l = {3257}, m71963m = "invokeSuspend")
    public static final class r0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91334h;

        public r0(InterfaceC2014e<? super r0> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new r0(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((r0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91334h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C17762r.this.f90999s0;
                AbstractC17776y.a aVar = AbstractC17776y.a.f91513a;
                this.f91334h = 1;
                if (interfaceC2057v.emit(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: ql.r$r1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$retryJlBluetoothConnection$1", m71961f = "AppBleManager.kt", m71962l = {3542}, m71963m = "invokeSuspend")
    public static final class r1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91336h;

        public r1(InterfaceC2014e<? super r1> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new r1(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((r1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            String str;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91336h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("杰里蓝牙连接失败，开始第" + C17762r.this.f90905C0 + "次重试连接...", new Object[0]);
                    this.f91336h = 1;
                    if (C20917x0.m98062a(1000L, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                BluetoothDevice bluetoothDeviceM86796J1 = C17762r.this.m86796J1();
                if (bluetoothDeviceM86796J1 == null || ((Number) C17762r.this.f90990o.getValue()).intValue() != C17762r.f90892k1.m86960c()) {
                    if (bluetoothDeviceM86796J1 == null) {
                        str = "设备未连接";
                    } else {
                        str = ((Number) C17762r.this.f90990o.getValue()).intValue() != C17762r.f90892k1.m86960c() ? "绑定状态异常" : "未知错误";
                    }
                    C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80954b("杰里蓝牙重试连接失败：".concat(str), new Object[0]);
                } else {
                    C15836a.a aVar = C15836a.f84054a;
                    aVar.m80962q(C17762r.this.f90952a).mo80956h("开始第" + C17762r.this.f90905C0 + "次杰里蓝牙重试连接，设备: " + bluetoothDeviceM86796J1.getName(), new Object[0]);
                    JLBluetoothHelper.getInstance().connectDevice(bluetoothDeviceM86796J1, C17762r.this.f90981j1);
                    aVar.m80962q(C17762r.this.f90952a).mo80953a("杰里蓝牙第" + C17762r.this.f90905C0 + "次重试连接已发起", new Object[0]);
                }
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80954b("杰里蓝牙第" + C17762r.this.f90905C0 + "次重试连接异常: " + e10, new Object[0]);
            } finally {
                C17762r.this.f90909E0 = false;
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$r2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$sleepResponse$1", m71961f = "AppBleManager.kt", m71962l = {3840}, m71963m = "invokeSuspend")
    public static final class r2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f91338h;

        /* JADX INFO: renamed from: i */
        public Object f91339i;

        /* JADX INFO: renamed from: j */
        public Object f91340j;

        /* JADX INFO: renamed from: k */
        public Object f91341k;

        /* JADX INFO: renamed from: l */
        public Object f91342l;

        /* JADX INFO: renamed from: m */
        public Object f91343m;

        /* JADX INFO: renamed from: n */
        public Object f91344n;

        /* JADX INFO: renamed from: o */
        public Object f91345o;

        /* JADX INFO: renamed from: p */
        public Object f91346p;

        /* JADX INFO: renamed from: q */
        public int f91347q;

        /* JADX INFO: renamed from: r */
        public int f91348r;

        /* JADX INFO: renamed from: s */
        public long f91349s;

        /* JADX INFO: renamed from: t */
        public long f91350t;

        /* JADX INFO: renamed from: u */
        public int f91351u;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ SleepsReturn f91353w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r2(SleepsReturn sleepsReturn, InterfaceC2014e<? super r2> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91353w = sleepsReturn;
        }

        /* JADX INFO: renamed from: j */
        public static C20221e0 m86971j(SleepsReturn.Sleep sleep, C16592g0 c16592g0) {
            C16599k.m83224c(c16592g0, "timestamp", Integer.valueOf(sleep.getTimestamp()));
            C16599k.m83224c(c16592g0, "mode", Integer.valueOf(sleep.getMode()));
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: k */
        public static C20221e0 m86972k(SleepsReturn sleepsReturn, C16585d c16585d) {
            ArrayList<SleepsReturn.Sleep> sleepList = sleepsReturn.getSleepList();
            sleepList.getClass();
            for (final SleepsReturn.Sleep sleep : sleepList) {
                C16599k.m83222a(c16585d, new InterfaceC16567l() { // from class: ql.v
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj) {
                        return C17762r.r2.m86971j(sleep, (C16592g0) obj);
                    }
                });
            }
            return C20221e0.f100007a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new r2(this.f91353w, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((r2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0136  */
        /* JADX WARN: Code duplicated, block: B:24:0x0198  */
        /* JADX WARN: Code duplicated, block: B:27:0x01e7  */
        /* JADX WARN: Code duplicated, block: B:30:0x0269 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0267 -> B:31:0x026a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r30) {
            /*
                Method dump skipped, instruction units count: 626
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p585ql.C17762r.r2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: ql.r$s */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$disturbResponse$1", m71961f = "AppBleManager.kt", m71962l = {4011}, m71963m = "invokeSuspend")
    public static final class s extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f91354h;

        /* JADX INFO: renamed from: i */
        public int f91355i;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ DisturbReturn f91357k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(DisturbReturn disturbReturn, InterfaceC2014e<? super s> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91357k = disturbReturn;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new s(this.f91357k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((s) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91355i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("勿扰模式：" + this.f91357k, new Object[0]);
                NotDisturbModel notDisturbModel = new NotDisturbModel(this.f91357k.isEnable(), this.f91357k.getStartHour(), this.f91357k.getStartMinute(), this.f91357k.getEndHour(), this.f91357k.getEndMinute());
                C21275b0.f103086a.m99177r("not_disturb_model", notDisturbModel);
                InterfaceC2057v interfaceC2057v = C17762r.this.f90999s0;
                AbstractC17776y.b bVar = new AbstractC17776y.b(notDisturbModel);
                this.f91354h = C13441l.m71974a(notDisturbModel);
                this.f91355i = 1;
                if (interfaceC2057v.emit(bVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: ql.r$s0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$onReceiveData$11", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class s0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91358h;

        public s0(InterfaceC2014e<? super s0> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new s0(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((s0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91358h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            if (MyApp.f69527f.m66896a().m66894y()) {
                C19531e.m93722s(C17709h.m86336c("/app/ScheduleReminderActivity").m93734v(603979776), null, null, 3, null);
                C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("导航到ScheduleReminderActivity", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$s1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$scheduleClassicProfileReconnect$1", m71961f = "AppBleManager.kt", m71962l = {958}, m71963m = "invokeSuspend")
    public static final class s1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91360h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ BluetoothDevice f91362j;

        /* JADX INFO: renamed from: ql.r$s1$a */
        public static final class a implements BluetoothProfile.ServiceListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ BluetoothDevice f91363a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C17762r f91364b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ int f91365c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ BluetoothAdapter f91366d;

            public a(BluetoothDevice bluetoothDevice, C17762r c17762r, int i10, BluetoothAdapter bluetoothAdapter) {
                this.f91363a = bluetoothDevice;
                this.f91364b = c17762r;
                this.f91365c = i10;
                this.f91366d = bluetoothAdapter;
            }

            @Override // android.bluetooth.BluetoothProfile.ServiceListener
            public void onServiceConnected(int i10, BluetoothProfile bluetoothProfile) {
                bluetoothProfile.getClass();
                try {
                    try {
                        int connectionState = bluetoothProfile.getConnectionState(this.f91363a);
                        if (connectionState == 1 || connectionState == 2) {
                            C15836a.f84054a.m80962q(this.f91364b.f90952a).mo80953a("profile(" + this.f91364b.m86909n3(this.f91365c) + ") 系统已自动回连(state=" + connectionState + ")，无需补位", new Object[0]);
                        } else {
                            C15836a.f84054a.m80962q(this.f91364b.f90952a).mo80956h("profile(" + this.f91364b.m86909n3(this.f91365c) + ") 未自动回连，反射补位 connect: " + this.f91363a.getAddress(), new Object[0]);
                            bluetoothProfile.getClass().getMethod("connect", BluetoothDevice.class).invoke(bluetoothProfile, this.f91363a);
                        }
                    } catch (Exception e10) {
                        C15836a.f84054a.m80962q(this.f91364b.f90952a).mo80955c(e10, "profile(" + this.f91364b.m86909n3(this.f91365c) + ") 补位连接失败", new Object[0]);
                    }
                } finally {
                    this.f91366d.closeProfileProxy(i10, bluetoothProfile);
                }
            }

            @Override // android.bluetooth.BluetoothProfile.ServiceListener
            public void onServiceDisconnected(int i10) {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s1(BluetoothDevice bluetoothDevice, InterfaceC2014e<? super s1> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91362j = bluetoothDevice;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new s1(this.f91362j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((s1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            BluetoothAdapter adapter;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91360h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f91360h = 1;
                if (C20917x0.m98062a(3500L, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            BluetoothDevice bluetoothDeviceM86796J1 = C17762r.this.m86796J1();
            if (bluetoothDeviceM86796J1 != null && C15526s.m79938b(bluetoothDeviceM86796J1.getAddress(), this.f91362j.getAddress())) {
                Context context = C17762r.this.f90979j;
                if (context == null) {
                    C15526s.m79949m(C11869f.f67397X);
                    context = null;
                }
                Object systemService = context.getSystemService(BluetoothConstant.BLUETOOTH_MANAGER);
                BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
                if (bluetoothManager == null || (adapter = bluetoothManager.getAdapter()) == null) {
                    return C20221e0.f100007a;
                }
                List listM97728o = C20803r.m97728o(C13431b.m71958e(2), C13431b.m71958e(1));
                C17762r c17762r = C17762r.this;
                BluetoothDevice bluetoothDevice = this.f91362j;
                Iterator it = listM97728o.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    Context context2 = c17762r.f90979j;
                    if (context2 == null) {
                        C15526s.m79949m(C11869f.f67397X);
                        context2 = null;
                    }
                    adapter.getProfileProxy(context2, new a(bluetoothDevice, c17762r, iIntValue, adapter), iIntValue);
                }
                return C20221e0.f100007a;
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$s2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$sportGoalResponse$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class s2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91367h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f91369j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s2(int i10, InterfaceC2014e<? super s2> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91369j = i10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new s2(this.f91369j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((s2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91367h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("目标步数返回：" + this.f91369j, new Object[0]);
            C17762r.this.f91006w.setValue(C13431b.m71958e(this.f91369j));
            C21275b0.f103086a.m99175p("target_step", C13431b.m71958e(this.f91369j));
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$t */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$drinkResponse$1", m71961f = "AppBleManager.kt", m71962l = {4180}, m71963m = "invokeSuspend")
    public static final class t extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91370h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f91371i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C17762r f91372j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(boolean z10, C17762r c17762r, InterfaceC2014e<? super t> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91371i = z10;
            this.f91372j = c17762r;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new t(this.f91371i, this.f91372j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((t) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91370h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C21275b0.f103086a.m99175p("drink_switch", C13431b.m71954a(this.f91371i));
                C15836a.f84054a.m80962q(this.f91372j.f90952a).mo80953a("喝水提醒配置：" + this.f91371i, new Object[0]);
                InterfaceC2057v interfaceC2057v = this.f91372j.f90999s0;
                AbstractC17776y.c cVar = new AbstractC17776y.c(this.f91371i);
                this.f91370h = 1;
                if (interfaceC2057v.emit(cVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: ql.r$t0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$onReceiveData$12", m71961f = "AppBleManager.kt", m71962l = {3285}, m71963m = "invokeSuspend")
    public static final class t0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91373h;

        public t0(InterfaceC2014e<? super t0> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new t0(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((t0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91373h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C17762r.this.f90948Y;
                C20221e0 c20221e0 = C20221e0.f100007a;
                this.f91373h = 1;
                if (interfaceC2057v.emit(c20221e0, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("发送ScheduleReminderActivity关闭事件", new Object[0]);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$t1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$sedentaryRemindResponse$1", m71961f = "AppBleManager.kt", m71962l = {4172}, m71963m = "invokeSuspend")
    public static final class t1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f91375h;

        /* JADX INFO: renamed from: i */
        public int f91376i;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ SedentaryReturn f91378k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t1(SedentaryReturn sedentaryReturn, InterfaceC2014e<? super t1> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91378k = sedentaryReturn;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new t1(this.f91378k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((t1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91376i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                SedentaryModel sedentaryModel = new SedentaryModel(false, 0, 0, 0, 0, 0, 0, 127, null);
                SedentaryReturn sedentaryReturn = this.f91378k;
                sedentaryModel.setOpen(sedentaryReturn.isEnable());
                sedentaryModel.setStartHour(sedentaryReturn.getStartHour());
                sedentaryModel.setStartMinute(sedentaryReturn.getStartMinute());
                sedentaryModel.setEndHour(sedentaryReturn.getEndHour());
                sedentaryModel.setEndMinute(sedentaryReturn.getEndMinute());
                sedentaryModel.setRepeat(sedentaryReturn.getRepeat());
                sedentaryModel.setInterval(sedentaryReturn.getTime());
                C21275b0.f103086a.m99177r("sedentary_model", sedentaryModel);
                C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("久坐提醒配置：" + sedentaryModel, new Object[0]);
                InterfaceC2057v interfaceC2057v = C17762r.this.f90999s0;
                AbstractC17776y.d dVar = new AbstractC17776y.d(sedentaryModel);
                this.f91375h = C13441l.m71974a(sedentaryModel);
                this.f91376i = 1;
                if (interfaceC2057v.emit(dVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: ql.r$t2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$sportResponse$1", m71961f = "AppBleManager.kt", m71962l = {3778}, m71963m = "invokeSuspend")
    public static final class t2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f91379h;

        /* JADX INFO: renamed from: i */
        public Object f91380i;

        /* JADX INFO: renamed from: j */
        public Object f91381j;

        /* JADX INFO: renamed from: k */
        public int f91382k;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ SportReturn f91384m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t2(SportReturn sportReturn, InterfaceC2014e<? super t2> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91384m = sportReturn;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new t2(this.f91384m, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((t2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91382k;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("运动数据返回：" + this.f91384m, new Object[0]);
                BluetoothDevice bluetoothDeviceM86796J1 = C17762r.this.m86796J1();
                if (bluetoothDeviceM86796J1 == null) {
                    return C20221e0.f100007a;
                }
                String address = bluetoothDeviceM86796J1.getAddress();
                C21318t0 c21318t0 = C21318t0.f103244a;
                long jM99335a = c21318t0.m99335a(this.f91384m.getStartTimestamp());
                long jM99335a2 = c21318t0.m99335a(this.f91384m.getEndTimestamp());
                address.getClass();
                C16524w c16524w = new C16524w(0, false, jM99335a, jM99335a2, address, this.f91384m.getMode(), this.f91384m.getDuration(), this.f91384m.getStep(), this.f91384m.getDistance(), this.f91384m.getCalories(), this.f91384m.getTime(), this.f91384m.getAverageSpeed(), this.f91384m.getAverageEveryKMTime(), this.f91384m.getAveragePace(), this.f91384m.getAverageStride(), this.f91384m.getMaximumHeartRate(), this.f91384m.getAverageHeartRate(), 3, null);
                InterfaceC16021a5 interfaceC16021a5Mo66952z = C17726d0.f90531a.m86442b().mo66952z();
                this.f91379h = C13441l.m71974a(bluetoothDeviceM86796J1);
                this.f91380i = C13441l.m71974a(address);
                this.f91381j = C13441l.m71974a(c16524w);
                this.f91382k = 1;
                if (interfaceC16021a5Mo66952z.mo81715c(c16524w, this) == objM10689f) {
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

    /* JADX INFO: renamed from: ql.r$u */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$getBadgeInfo$1", m71961f = "AppBleManager.kt", m71962l = {MsgField.MSG_ON_CREATE_CASE_END}, m71963m = "invokeSuspend")
    public static final class u extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91385h;

        public u(InterfaceC2014e<? super u> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new u(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((u) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91385h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                BTCommandManager.getInstance().command_a2d_req_badge_info();
                this.f91385h = 1;
                if (C20917x0.m98062a(1000L, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            BTCommandManager.getInstance().command_a2d_req_badge_config();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$u0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$onReceiveData$13", m71961f = "AppBleManager.kt", m71962l = {3294, 3297}, m71963m = "invokeSuspend")
    public static final class u0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91386h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Object f91387i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C17762r f91388j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u0(Object obj, C17762r c17762r, InterfaceC2014e<? super u0> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91387i = obj;
            this.f91388j = c17762r;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new u0(this.f91387i, this.f91388j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((u0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0048, code lost:
        
            if (r6.emit(r1, r5) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0072, code lost:
        
            if (r6.emit(r1, r5) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0074, code lost:
        
            return r0;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91386h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                Object obj2 = this.f91387i;
                if (((ScheduleEventReturn) obj2).action == 1) {
                    C15836a.f84054a.m80962q(this.f91388j.f90952a).mo80953a("设备端开始录音，通知打开录音弹窗", new Object[0]);
                    InterfaceC2057v interfaceC2057v = this.f91388j.f90944W;
                    AbstractC17727d1.b bVar = AbstractC17727d1.b.f90537a;
                    this.f91386h = 1;
                } else if (((ScheduleEventReturn) obj2).action == 0) {
                    C15836a.f84054a.m80962q(this.f91388j.f90952a).mo80953a("设备端结束录音，通知关闭录音弹窗", new Object[0]);
                    InterfaceC2057v interfaceC2057v2 = this.f91388j.f90944W;
                    AbstractC17727d1.a aVar = AbstractC17727d1.a.f90536a;
                    this.f91386h = 2;
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$u1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$sendCallLog$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class u1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91389h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f91391j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u1(String str, InterfaceC2014e<? super u1> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91391j = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new u1(this.f91391j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((u1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91389h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C21328y0.a aVar = C21328y0.f103277a;
            Context context = C17762r.this.f90979j;
            if (context == null) {
                C15526s.m79949m(C11869f.f67397X);
                context = null;
            }
            String str = aVar.m99413i(context, this.f91391j) + SystemInfoUtil.COLON + this.f91391j;
            C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("发送来电通知：".concat(str), new Object[0]);
            C17762r.this.f90982k.command_a2d_sendNotification((byte) 0, str);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$u2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$sportStateResponse$1", m71961f = "AppBleManager.kt", m71962l = {3753}, m71963m = "invokeSuspend")
    public static final class u2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91392h;

        public u2(InterfaceC2014e<? super u2> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new u2(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((u2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91392h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f91392h = 1;
                if (C20917x0.m98062a(2000L, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C17762r.this.f90982k.command_a2d_requestSportData(15);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$v */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$getCardInfo$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class v extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91394h;

        public v(InterfaceC2014e<? super v> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new v(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((v) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91394h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C17762r.this.f90982k.command_a2d_getSupportQrCode();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$v0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$onReceiveData$14", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class v0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91396h;

        public v0(InterfaceC2014e<? super v0> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new v0(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((v0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91396h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            if (MyApp.f69527f.m66896a().m66894y()) {
                C19531e.m93722s(C17709h.m86336c("/app/RecordListActivity").m93735w("functionType", RecordListActivity.f71098x.m68278b()).m93734v(603979776), null, null, 3, null);
                C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("导航到RecordListActivity", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$v1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$sendNotification$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class v1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91398h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f91399i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C17762r f91400j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f91401k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ String f91402l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v1(String str, C17762r c17762r, String str2, String str3, InterfaceC2014e<? super v1> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91399i = str;
            this.f91400j = c17762r;
            this.f91401k = str2;
            this.f91402l = str3;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new v1(this.f91399i, this.f91400j, this.f91401k, this.f91402l, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((v1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:102:0x0154  */
        /* JADX WARN: Code duplicated, block: B:117:0x0183  */
        /* JADX WARN: Code duplicated, block: B:52:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:56:0x00bf  */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            int i10;
            C2524c.m10689f();
            if (this.f91398h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            switch (this.f91399i) {
                case "com.skype.raider":
                    i10 = 10;
                    break;
                case "com.zing.zalo":
                    i10 = 26;
                    break;
                case "com.ifeng.finance":
                    i10 = 22;
                    break;
                case "com.sankuai.meituan":
                    i10 = 24;
                    break;
                case "com.ss.android.ugc.live":
                    i10 = 19;
                    break;
                case "com.whatsapp":
                    i10 = 6;
                    break;
                case "jp.naver.line.android":
                    i10 = 11;
                    break;
                case "com.ss.android.ugc.aweme.lite":
                    i10 = 19;
                    break;
                case "com.xingin.xhs":
                    i10 = 18;
                    break;
                case "com.tencent.mm":
                    i10 = 3;
                    break;
                case "com.sdu.didi.psnger":
                    i10 = 25;
                    break;
                case "com.instagram.android":
                    i10 = 7;
                    break;
                case "com.google.android.gm":
                    i10 = 17;
                    break;
                case "com.twitter.android":
                    i10 = 5;
                    break;
                case "com.ss.android.ugc.aweme":
                    i10 = 19;
                    break;
                case "com.tencent.mobileqq":
                    i10 = 2;
                    break;
                case "com.kuaishou.nebula":
                    i10 = 20;
                    break;
                case "com.ximalaya.ting.android":
                    i10 = 23;
                    break;
                case "com.facebook.katana":
                    i10 = 4;
                    break;
                case "com.ximalaya.ting.lite":
                    i10 = 23;
                    break;
                case "com.facebook.orca":
                    i10 = 9;
                    break;
                case "com.linkedin.android":
                    i10 = 8;
                    break;
                case "com.kakao.talk":
                    i10 = 15;
                    break;
                case "com.alibaba.android.rimet":
                    i10 = 27;
                    break;
                case "com.sina.weibo":
                    i10 = 21;
                    break;
                case "com.smile.gifmaker":
                    i10 = 20;
                    break;
                case "com.taobao.taobao":
                    i10 = 13;
                    break;
                case "com.eg.android.AlipayGphone":
                    i10 = 12;
                    break;
                case "com.snapchat.android":
                    i10 = 16;
                    break;
                default:
                    i10 = 31;
                    break;
            }
            byte[] bArrM99168c = C21275b0.f103086a.m99168c("function_bytes", new byte[0]);
            if (bArrM99168c != null && C21328y0.f103277a.m99412h(bArrM99168c, 3) == 1) {
                this.f91400j.f90982k.command_a2d_sendNotification((byte) i10, this.f91401k + SystemInfoUtil.COLON + this.f91402l);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$v2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$sportSupportStepsResponse$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class v2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91403h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SportSupportStepsReturn f91404i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v2(SportSupportStepsReturn sportSupportStepsReturn, InterfaceC2014e<? super v2> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91404i = sportSupportStepsReturn;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new v2(this.f91404i, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((v2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91403h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C21275b0.f103086a.m99175p("sport_support_steps", C13431b.m71958e(this.f91404i.getSportGroup1()));
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$w */
    public static final class w implements C21296i0.b {
        public w() {
        }

        @Override // p789zl.C21296i0.b
        /* JADX INFO: renamed from: a */
        public void mo86973a(double d10, double d11, String str) {
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q(C17762r.this.f90952a).mo80953a("定位成功 纬度: " + d10 + ", 经度: " + d11 + ", 地址: " + (str == null ? "未知" : str), new Object[0]);
            if (d10 == 0.0d || d11 == 0.0d) {
                return;
            }
            C2276m0 c2276m0 = new C2276m0(d10, d11, str);
            aVar.m80962q(C17762r.this.f90952a).mo80953a("发送 locationInfo: " + c2276m0, new Object[0]);
            C17762r.this.f90983k0.mo8667b(c2276m0);
            C17762r.this.m86782E4(c2276m0);
        }

        @Override // p789zl.C21296i0.b
        /* JADX INFO: renamed from: b */
        public void mo86974b(String str) {
            C2276m0 c2276m0M86917p3;
            str.getClass();
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q(C17762r.this.f90952a).mo80953a("定位失败: " + str, new Object[0]);
            AbstractC2273l0 abstractC2273l0M99199a = C21284e0.f103104a.m99199a(str);
            C17762r.this.f90987m0.mo8667b(abstractC2273l0M99199a);
            if ((abstractC2273l0M99199a instanceof AbstractC2273l0.a) || (c2276m0M86917p3 = C17762r.this.m86917p3()) == null) {
                return;
            }
            aVar.m80962q(C17762r.this.f90952a).mo80953a("使用缓存坐标降级: " + c2276m0M86917p3, new Object[0]);
            C17762r.this.f90983k0.mo8667b(c2276m0M86917p3);
        }
    }

    /* JADX INFO: renamed from: ql.r$w0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$onReceiveData$15", m71961f = "AppBleManager.kt", m71962l = {3325}, m71963m = "invokeSuspend")
    public static final class w0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91406h;

        public w0(InterfaceC2014e<? super w0> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new w0(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((w0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91406h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C17762r.this.f90932Q;
                C20221e0 c20221e0 = C20221e0.f100007a;
                this.f91406h = 1;
                if (interfaceC2057v.emit(c20221e0, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("发送RecordListActivity关闭事件", new Object[0]);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$w1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$sendSMS$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class w1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91408h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f91410j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f91411k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w1(String str, String str2, InterfaceC2014e<? super w1> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91410j = str;
            this.f91411k = str2;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new w1(this.f91410j, this.f91411k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((w1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91408h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C17762r.this.f90982k.command_a2d_sendNotification((byte) 1, this.f91410j + SystemInfoUtil.COLON + this.f91411k);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$w2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$startJlBluetoothConnection$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class w2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91412h;

        public w2(InterfaceC2014e<? super w2> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new w2(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((w2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            String str;
            C2524c.m10689f();
            if (this.f91412h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            try {
                BluetoothDevice bluetoothDeviceM86796J1 = C17762r.this.m86796J1();
                BluetoothDevice connectDevice = JLBluetoothHelper.getInstance().getConnectDevice();
                if (bluetoothDeviceM86796J1 == null || connectDevice != null) {
                    if (bluetoothDeviceM86796J1 == null) {
                        str = "设备未连接";
                    } else {
                        str = connectDevice != null ? "杰里SDK已连接" : "未知错误";
                    }
                    if (bluetoothDeviceM86796J1 != null) {
                        C17762r.this.f90911F0.setValue(C13431b.m71954a(true));
                    }
                    C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80954b("无法启动杰里SDK连接: ".concat(str), new Object[0]);
                } else {
                    C15836a.a aVar = C15836a.f84054a;
                    aVar.m80962q(C17762r.this.f90952a).mo80956h("开始杰里SDK连接！设备: " + bluetoothDeviceM86796J1.getName(), new Object[0]);
                    Context context = C17762r.this.f90979j;
                    if (context == null) {
                        C15526s.m79949m(C11869f.f67397X);
                        context = null;
                    }
                    BluetoothManager bluetoothManager = (BluetoothManager) context.getSystemService(BluetoothConstant.BLUETOOTH_MANAGER);
                    if (bluetoothManager != null) {
                        JLBluetoothHelper.getInstance().connectDevice(bluetoothManager.getAdapter().getRemoteDevice(bluetoothDeviceM86796J1.getAddress()), C17762r.this.f90981j1);
                    }
                    aVar.m80962q(C17762r.this.f90952a).mo80953a("杰里蓝牙连接请求已发送", new Object[0]);
                }
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80954b("杰里蓝牙连接异常: " + e10, new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$x */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$getPushDialConfig$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class x extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91414h;

        public x(InterfaceC2014e<? super x> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new x(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((x) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91414h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C17762r.this.f90982k.command_a2d_getPushDialInfo();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$x0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$onReceiveData$16", m71961f = "AppBleManager.kt", m71962l = {3334, 3337}, m71963m = "invokeSuspend")
    public static final class x0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91416h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Object f91417i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C17762r f91418j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x0(Object obj, C17762r c17762r, InterfaceC2014e<? super x0> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91417i = obj;
            this.f91418j = c17762r;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new x0(this.f91417i, this.f91418j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((x0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0048, code lost:
        
            if (r6.emit(r1, r5) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0072, code lost:
        
            if (r6.emit(r1, r5) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0074, code lost:
        
            return r0;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91416h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                Object obj2 = this.f91417i;
                if (((NewRecordEventReturn) obj2).action == 1) {
                    C15836a.f84054a.m80962q(this.f91418j.f90952a).mo80953a("设备端开始录音，通知打开录音弹窗", new Object[0]);
                    InterfaceC2057v interfaceC2057v = this.f91418j.f90936S;
                    AbstractC17724c1.b bVar = AbstractC17724c1.b.f90529a;
                    this.f91416h = 1;
                } else if (((NewRecordEventReturn) obj2).action == 0) {
                    C15836a.f84054a.m80962q(this.f91418j.f90952a).mo80953a("设备端结束录音，通知关闭录音弹窗", new Object[0]);
                    InterfaceC2057v interfaceC2057v2 = this.f91418j.f90936S;
                    AbstractC17724c1.a aVar = AbstractC17724c1.a.f90528a;
                    this.f91416h = 2;
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$x1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$sendSchedule$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class x1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91419h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ List<C16522u> f91421j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x1(List<C16522u> list, InterfaceC2014e<? super x1> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91421j = list;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new x1(this.f91421j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((x1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91419h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            if (!C17762r.this.m86784F2()) {
                C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("sendSchedule skip: not connected", new Object[0]);
                return C20221e0.f100007a;
            }
            List<C16522u> listM97557w0 = C20771a0.m97557w0(this.f91421j, 20);
            ArrayList arrayList = new ArrayList(C20804s.m97735v(listM97557w0, 10));
            for (C16522u c16522u : listM97557w0) {
                int offset = TimeZone.getDefault().getOffset(c16522u.m83073a());
                ScheduleBean scheduleBean = new ScheduleBean();
                scheduleBean.setTime((c16522u.m83073a() + ((long) offset)) / ((long) 1000));
                scheduleBean.setTitle(c16522u.m83076d());
                arrayList.add(scheduleBean);
            }
            C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("sendSchedule size=" + arrayList.size(), new Object[0]);
            C17762r.this.f90982k.command_a2d_schedule(arrayList);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$x2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$stepsResponse$1", m71961f = "AppBleManager.kt", m71962l = {3997}, m71963m = "invokeSuspend")
    public static final class x2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f91422h;

        /* JADX INFO: renamed from: i */
        public Object f91423i;

        /* JADX INFO: renamed from: j */
        public Object f91424j;

        /* JADX INFO: renamed from: k */
        public Object f91425k;

        /* JADX INFO: renamed from: l */
        public Object f91426l;

        /* JADX INFO: renamed from: m */
        public Object f91427m;

        /* JADX INFO: renamed from: n */
        public Object f91428n;

        /* JADX INFO: renamed from: o */
        public Object f91429o;

        /* JADX INFO: renamed from: p */
        public Object f91430p;

        /* JADX INFO: renamed from: q */
        public Object f91431q;

        /* JADX INFO: renamed from: r */
        public int f91432r;

        /* JADX INFO: renamed from: s */
        public int f91433s;

        /* JADX INFO: renamed from: t */
        public long f91434t;

        /* JADX INFO: renamed from: u */
        public int f91435u;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ StepsReturn f91437w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x2(StepsReturn stepsReturn, InterfaceC2014e<? super x2> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91437w = stepsReturn;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new x2(this.f91437w, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((x2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0076  */
        /* JADX WARN: Code duplicated, block: B:17:0x00ec  */
        /* JADX WARN: Code duplicated, block: B:19:0x0167 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x0168  */
        /* JADX WARN: Code duplicated, block: B:22:0x016f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0168 -> B:21:0x016c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x016f -> B:23:0x0173). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r26) {
            /*
                Method dump skipped, instruction units count: 378
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p585ql.C17762r.x2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: ql.r$y */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$handleAiAlarmCommand$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class y extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91438h;

        public y(InterfaceC2014e<? super y> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new y(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((y) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91438h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            if (MyApp.f69527f.m66896a().m66894y()) {
                C19531e.m93722s(C17709h.m86336c("/app/AlarmClockActivity").m93734v(603979776), null, null, 3, null);
                C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("导航到AlarmClockActivity", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$y0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$onReceiveData$17", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class y0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91440h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Object f91441i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C17762r f91442j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y0(Object obj, C17762r c17762r, InterfaceC2014e<? super y0> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91441i = obj;
            this.f91442j = c17762r;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new y0(this.f91441i, this.f91442j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((y0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91440h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            if (MyApp.f69527f.m66896a().m66894y()) {
                C19531e.m93722s(C17709h.m86336c("/app/AiChatActivity").m93735w("type", ((int[]) this.f91441i)[1]).m93734v(603979776), null, null, 3, null);
                C15836a.f84054a.m80962q(this.f91442j.f90952a).mo80953a("导航到AiChatActivity", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$y1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$sendSportStatusNotify$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class y1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91443h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f91445j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y1(String str, InterfaceC2014e<? super y1> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91445j = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new y1(this.f91445j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((y1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91443h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            byte[] bArrM99168c = C21275b0.f103086a.m99168c("function_bytes", new byte[0]);
            if (bArrM99168c != null && C21328y0.f103277a.m99412h(bArrM99168c, 3) == 1) {
                C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("推送运动状态到设备：" + this.f91445j, new Object[0]);
                C17762r.this.f90982k.command_a2d_sendNotification(BTConstants.NOTIFY_TYPE_OTHER, this.f91445j);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$y2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$stressResponse$1", m71961f = "AppBleManager.kt", m71962l = {3694}, m71963m = "invokeSuspend")
    public static final class y2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f91446h;

        /* JADX INFO: renamed from: i */
        public Object f91447i;

        /* JADX INFO: renamed from: j */
        public Object f91448j;

        /* JADX INFO: renamed from: k */
        public Object f91449k;

        /* JADX INFO: renamed from: l */
        public Object f91450l;

        /* JADX INFO: renamed from: m */
        public Object f91451m;

        /* JADX INFO: renamed from: n */
        public Object f91452n;

        /* JADX INFO: renamed from: o */
        public Object f91453o;

        /* JADX INFO: renamed from: p */
        public Object f91454p;

        /* JADX INFO: renamed from: q */
        public Object f91455q;

        /* JADX INFO: renamed from: r */
        public int f91456r;

        /* JADX INFO: renamed from: s */
        public int f91457s;

        /* JADX INFO: renamed from: t */
        public int f91458t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ StressReturn f91460v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y2(StressReturn stressReturn, InterfaceC2014e<? super y2> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91460v = stressReturn;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new y2(this.f91460v, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((y2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0072  */
        /* JADX WARN: Code duplicated, block: B:19:0x013e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x013f  */
        /* JADX WARN: Code duplicated, block: B:24:0x00a5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:27:? A[LOOP:0: B:13:0x006c->B:27:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x013f -> B:21:0x0146). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 338
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p585ql.C17762r.y2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: ql.r$z */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$handleAiAlarmCommand$2", m71961f = "AppBleManager.kt", m71962l = {1580}, m71963m = "invokeSuspend")
    public static final class z extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91461h;

        public z(InterfaceC2014e<? super z> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new z(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((z) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91461h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C17762r.this.f90959c0;
                C20221e0 c20221e0 = C20221e0.f100007a;
                this.f91461h = 1;
                if (interfaceC2057v.emit(c20221e0, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("发送AlarmClockActivity关闭事件", new Object[0]);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$z0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$onReceiveData$18", m71961f = "AppBleManager.kt", m71962l = {3395}, m71963m = "invokeSuspend")
    public static final class z0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91463h;

        public z0(InterfaceC2014e<? super z0> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new z0(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((z0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f91463h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C17762r.this.f90977i0;
                C20221e0 c20221e0 = C20221e0.f100007a;
                this.f91463h = 1;
                if (interfaceC2057v.emit(c20221e0, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C13150d.f73859s.m70631a().m70625u();
            C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("关闭AiChatActivity", new Object[0]);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$z1 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$sendWeather$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class z1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91465h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ WeatherResponse f91467j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f91468k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z1(WeatherResponse weatherResponse, String str, InterfaceC2014e<? super z1> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f91467j = weatherResponse;
            this.f91468k = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17762r.this.new z1(this.f91467j, this.f91468k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((z1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f91465h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C21275b0 c21275b0 = C21275b0.f103086a;
            int iM99171i = c21275b0.m99171i("device_serial_num", -1);
            String strM99174n = c21275b0.m99174n("device_firmware_version", "");
            String str = strM99174n != null ? strM99174n : "";
            int iIntValue = ((Number) C17762r.this.f90994q.getValue()).intValue();
            if (C15526s.m79938b(C20795m0.m97645k(C20238t.m95628a(C13431b.m71958e(1570), "10.1.0.4"), C20238t.m95628a(C13431b.m71958e(1581), "10.1.0.7"), C20238t.m95628a(C13431b.m71958e(1574), "10.1.0.5"), C20238t.m95628a(C13431b.m71958e(1578), "10.1.0.6"), C20238t.m95628a(C13431b.m71958e(1580), "10.1.2.0")).get(C13431b.m71958e(iM99171i)), str)) {
                C15836a.f84054a.m80962q(C17762r.this.f90952a).mo80953a("低电量(" + iIntValue + "%)且设备型号(" + iM99171i + ")固件版本(" + str + ")匹配限制列表，跳过天气发送", new Object[0]);
                return C20221e0.f100007a;
            }
            byte[] bArrM99168c = c21275b0.m99168c("function_bytes", new byte[0]);
            int iMin = Math.min(this.f91467j.m67121d().size(), (bArrM99168c.length < 8 || C21328y0.f103277a.m99412h(bArrM99168c, 32) != 1) ? 3 : 7);
            String strM67122e = this.f91467j.m67122e();
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < iMin; i10++) {
                WeatherResponse.C12371b c12371b = this.f91467j.m67121d().get(i10);
                Weather weather = new Weather();
                weather.setState(C15526s.m79938b(strM67122e, "QWeather") ? C21328y0.f103277a.m99406b(c12371b.m67129d()) : C15526s.m79938b(strM67122e, "BaiduWeather") ? C21328y0.f103277a.m99405a(c12371b.m67129d()) : C21328y0.f103277a.m99407c(c12371b.m67129d()));
                weather.setTemp((int) c12371b.m67126a());
                weather.setHighTemp((int) c12371b.m67127b());
                weather.setLowTemp((int) c12371b.m67128c());
                arrayList.add(weather);
            }
            C17762r.this.f90982k.command_a2d_sendWeather(this.f91468k, arrayList);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.r$z2 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$syncData$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class z2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f91469h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f91470i;

        /* JADX INFO: renamed from: ql.r$z2$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$syncData$1$2", m71961f = "AppBleManager.kt", m71962l = {2496, 2499}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f91472h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ byte[] f91473i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C17762r f91474j;

            /* JADX INFO: renamed from: ql.r$z2$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AppBleManager$syncData$1$2$1", m71961f = "AppBleManager.kt", m71962l = {}, m71963m = "invokeSuspend")
            public static final class C21765a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f91475h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ byte[] f91476i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ C17762r f91477j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21765a(byte[] bArr, C17762r c17762r, InterfaceC2014e<? super C21765a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f91476i = bArr;
                    this.f91477j = c17762r;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new C21765a(this.f91476i, this.f91477j, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21765a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    C2524c.m10689f();
                    if (this.f91475h != 0) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    C21328y0.a aVar = C21328y0.f103277a;
                    byte[] bArr = this.f91476i;
                    bArr.getClass();
                    this.f91477j.f90912G.setValue(C13431b.m71954a(aVar.m99412h(bArr, 0) == 1));
                    byte[] bArr2 = this.f91476i;
                    bArr2.getClass();
                    boolean z10 = aVar.m99412h(bArr2, 33) == 1;
                    byte[] bArr3 = this.f91476i;
                    bArr3.getClass();
                    boolean z11 = aVar.m99412h(bArr3, 34) == 1;
                    byte[] bArr4 = this.f91476i;
                    bArr4.getClass();
                    boolean z12 = aVar.m99412h(bArr4, 35) == 1;
                    byte[] bArr5 = this.f91476i;
                    bArr5.getClass();
                    boolean z13 = aVar.m99412h(bArr5, 36) == 1;
                    byte[] bArr6 = this.f91476i;
                    bArr6.getClass();
                    boolean z14 = aVar.m99412h(bArr6, 40) == 1;
                    byte[] bArr7 = this.f91476i;
                    bArr7.getClass();
                    boolean z15 = aVar.m99412h(bArr7, 42) == 1;
                    byte[] bArr8 = this.f91476i;
                    bArr8.getClass();
                    boolean z16 = aVar.m99412h(bArr8, 47) == 1;
                    byte[] bArr9 = this.f91476i;
                    bArr9.getClass();
                    boolean z17 = aVar.m99412h(bArr9, 51) == 1;
                    byte[] bArr10 = this.f91476i;
                    bArr10.getClass();
                    boolean z18 = aVar.m99412h(bArr10, 63) == 1;
                    byte[] bArr11 = this.f91476i;
                    bArr11.getClass();
                    this.f91477j.f90916I.setValue(C13431b.m71954a(aVar.m99412h(bArr11, 74) == 1));
                    if (z10 || z11 || z12 || z13 || z14 || z15 || z16 || z17 || z18) {
                        C15836a.a aVar2 = C15836a.f84054a;
                        aVar2.m80962q(this.f91477j.f90952a).mo80953a("检测到设备支持杰里SDK功能，开始初始化...", new Object[0]);
                        this.f91477j.f90915H0 = true;
                        this.f91477j.m86910n4();
                        try {
                            this.f91477j.m86764A2();
                            WatchRecordManager companion = WatchRecordManager.Companion.getInstance();
                            Context context = this.f91477j.f90979j;
                            if (context == null) {
                                C15526s.m79949m(C11869f.f67397X);
                                context = null;
                            }
                            WatchRecordManager.init$default(companion, context, null, 2, null);
                            C17719b.f90458u.m86435a().m86397A();
                            aVar2.m80962q(this.f91477j.f90952a).mo80953a("杰里SDK相关组件初始化完成", new Object[0]);
                        } catch (Exception e10) {
                            C15836a.f84054a.m80962q(this.f91477j.f90952a).mo80954b("杰里SDK相关组件初始化异常: " + e10, new Object[0]);
                        }
                    } else {
                        C15836a.f84054a.m80962q(this.f91477j.f90952a).mo80953a("设备不支持杰里SDK功能，跳过初始化", new Object[0]);
                    }
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(byte[] bArr, C17762r c17762r, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f91473i = bArr;
                this.f91474j = c17762r;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f91473i, this.f91474j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
            
                if (p766yo.C20842g.m97842g(r7, r1, r6) == r0) goto L15;
             */
            @Override // p314eo.AbstractC13430a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f91472h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    this.f91472h = 1;
                    if (C20917x0.m98062a(5000L, this) != objM10689f) {
                    }
                    return objM10689f;
                }
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                } else {
                    if (i10 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
                AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                C21765a c21765a = new C21765a(this.f91473i, this.f91474j, null);
                this.f91472h = 2;
            }
        }

        public z2(InterfaceC2014e<? super z2> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            z2 z2Var = C17762r.this.new z2(interfaceC2014e);
            z2Var.f91470i = obj;
            return z2Var;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((z2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f91470i;
            C2524c.m10689f();
            if (this.f91469h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            int i10 = 0;
            C17762r.this.f90905C0 = 0;
            C17762r.this.f90909E0 = false;
            C21275b0 c21275b0 = C21275b0.f103086a;
            byte[] bArrM99168c = c21275b0.m99168c("function_bytes", new byte[]{0, 0, 0, 0});
            C17762r.this.f90982k.command_a2d_setTime();
            C17762r.this.f90982k.command_a2d_setLanguage(C21278c0.f103090a.m99183c());
            C21328y0.a aVar = C21328y0.f103277a;
            bArrM99168c.getClass();
            if (aVar.m99412h(bArrM99168c, 16) == 1) {
                C17762r.this.m86876f2();
                C17762r.this.f90982k.command_a2d_getCustomThemeData();
                C17762r.this.f90982k.command_a2d_getThemeData();
                if (C17762r.this.m86800K2()) {
                    C17762r.this.m86864c2();
                }
            }
            C17762r.this.f90982k.command_a2d_getSportGoal();
            if (bArrM99168c.length >= 4) {
                if (bArrM99168c.length >= 16) {
                    int iM99412h = aVar.m99412h(bArrM99168c, 71);
                    C17762r.this.f90976i = iM99412h == 1;
                    if (iM99412h == 1) {
                        C17762r.this.f90982k.command_a2d_get_ai_config(0);
                        C17762r.this.f90982k.command_a2d_get_ai_config(1);
                        C17719b.f90458u.m86435a().m86398B();
                        C13150d.f73859s.m70631a().m70606A(aVar.m99414j());
                    }
                }
                String strM99174n = c21275b0.m99174n("pact_version", "");
                if (!TextUtils.isEmpty(strM99174n)) {
                    try {
                        strM99174n.getClass();
                        i10 = Integer.parseInt(new C19626o("\\.").m93976h(strM99174n, ""));
                    } catch (NumberFormatException unused) {
                    }
                }
                if (i10 >= 28) {
                    C21328y0.a aVar2 = C21328y0.f103277a;
                    int iM99412h2 = aVar2.m99412h(bArrM99168c, 43);
                    int iM99412h3 = aVar2.m99412h(bArrM99168c, 44);
                    int iM99412h4 = aVar2.m99412h(bArrM99168c, 45);
                    int iM99412h5 = aVar2.m99412h(bArrM99168c, 64);
                    C17762r.this.f90982k.command_a2d_requestData(191, (aVar2.m99412h(bArrM99168c, 65) << 4) | iM99412h2 | (iM99412h3 << 1) | (iM99412h4 << 2) | (iM99412h5 << 3));
                    C17762r.this.f90982k.command_a2d_setSynchRealData(2047);
                } else {
                    C17762r.this.f90982k.command_a2d_requestData(191);
                    C17762r.this.f90982k.command_a2d_setSynchRealData(255);
                }
                C21328y0.a aVar3 = C21328y0.f103277a;
                if (aVar3.m99412h(bArrM99168c, 9) == 1) {
                    C17762r.this.f90982k.command_a2d_getMetricSystem();
                }
                if (aVar3.m99412h(bArrM99168c, 10) == 1) {
                    C17762r.this.f90982k.command_a2d_getHourSystem();
                }
                if (aVar3.m99412h(bArrM99168c, 17) == 1) {
                    C17762r.this.f90982k.command_a2d_getDormant();
                    C17762r.this.f90982k.command_a2d_getSportModeSupportSteps();
                }
                if (aVar3.m99412h(bArrM99168c, 13) == 1) {
                    C17762r.this.f90982k.command_a2d_requestSportData(15);
                }
                if (aVar3.m99412h(bArrM99168c, 28) == 1) {
                    C17762r.this.f90982k.command_a2d_getBloodPressureDetect();
                }
                if (aVar3.m99412h(bArrM99168c, 19) == 1) {
                    C17762r.this.f90982k.command_a2d_getTempDetect();
                }
                if (aVar3.m99412h(bArrM99168c, 54) == 1) {
                    C17762r.this.m86957z4();
                }
                int iM99412h6 = aVar3.m99412h(bArrM99168c, 55);
                C17762r c17762r = C17762r.this;
                if (iM99412h6 == 1) {
                    c17762r.f90982k.command_a2d_notify_expand();
                    C17762r.this.f90982k.command_a2d_notify_switch_state();
                } else {
                    c17762r.f90982k.command_a2d_getNotifySwitch();
                }
                if (aVar3.m99412h(bArrM99168c, 60) == 1) {
                    C17762r.this.f90982k.command_a2d_getBloodOxygenDetect();
                }
                aVar3.m99412h(bArrM99168c, 63);
                C20852i.m97865d(interfaceC20877n0, null, null, new a(bArrM99168c, C17762r.this, null), 3, null);
            }
            C17762r.this.f90982k.command_a2d_getSedentary();
            C17762r.this.f90982k.command_a2d_getDrinkEnable();
            C17762r.this.f90982k.command_a2d_getHRDetect();
            C17762r.this.f90982k.command_a2d_getDisturb();
            C17762r.this.f90982k.command_a2d_getRaiseHand();
            return C20221e0.f100007a;
        }
    }

    public C17762r() {
        InterfaceC2058w<Integer> interfaceC2058wM8759a = C2045m0.m8759a(Integer.valueOf(f90896o1));
        this.f90990o = interfaceC2058wM8759a;
        this.f90992p = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<Integer> interfaceC2058wM8759a2 = C2045m0.m8759a(0);
        this.f90994q = interfaceC2058wM8759a2;
        InterfaceC2021a0 interfaceC2021a0M8695a = C2030f.m8695a(interfaceC2058wM8759a2);
        EnumC1304a enumC1304a = EnumC1304a.DROP_OLDEST;
        this.f90996r = C2030f.m8697c(interfaceC2021a0M8695a, 3, enumC1304a);
        InterfaceC2058w<C20232n<Integer, Integer>> interfaceC2058wM8759a3 = C2045m0.m8759a(null);
        this.f90998s = interfaceC2058wM8759a3;
        this.f91000t = C2030f.m8696b(interfaceC2058wM8759a3);
        InterfaceC2058w<Integer> interfaceC2058wM8759a4 = C2045m0.m8759a(0);
        this.f91002u = interfaceC2058wM8759a4;
        this.f91004v = C2030f.m8696b(interfaceC2058wM8759a4);
        InterfaceC2058w<Integer> interfaceC2058wM8759a5 = C2045m0.m8759a(Integer.valueOf(C21275b0.f103086a.m99171i("target_step", 10000)));
        this.f91006w = interfaceC2058wM8759a5;
        this.f91008x = C2030f.m8696b(interfaceC2058wM8759a5);
        InterfaceC2058w<Integer> interfaceC2058wM8759a6 = C2045m0.m8759a(0);
        this.f91010y = interfaceC2058wM8759a6;
        this.f91012z = C2030f.m8696b(interfaceC2058wM8759a6);
        InterfaceC2057v<Integer> interfaceC2057vM8675a = C2025c0.m8675a(0, 10, EnumC1304a.SUSPEND);
        this.f90900A = interfaceC2057vM8675a;
        this.f90902B = C2030f.m8695a(interfaceC2057vM8675a);
        InterfaceC2058w<Theme> interfaceC2058wM8759a7 = C2045m0.m8759a(new Theme());
        this.f90904C = interfaceC2058wM8759a7;
        this.f90906D = C2030f.m8696b(interfaceC2058wM8759a7);
        InterfaceC2057v<Theme> interfaceC2057vM8675a2 = C2025c0.m8675a(0, 8, enumC1304a);
        this.f90908E = interfaceC2057vM8675a2;
        this.f90910F = C2030f.m8695a(interfaceC2057vM8675a2);
        Boolean bool = Boolean.TRUE;
        InterfaceC2058w<Boolean> interfaceC2058wM8759a8 = C2045m0.m8759a(bool);
        this.f90912G = interfaceC2058wM8759a8;
        this.f90914H = C2030f.m8696b(interfaceC2058wM8759a8);
        InterfaceC2058w<Boolean> interfaceC2058wM8759a9 = C2045m0.m8759a(bool);
        this.f90916I = interfaceC2058wM8759a9;
        this.f90918J = C2030f.m8696b(interfaceC2058wM8759a9);
        InterfaceC2058w<MoreDial> interfaceC2058wM8759a10 = C2045m0.m8759a(null);
        this.f90920K = interfaceC2058wM8759a10;
        this.f90922L = C2030f.m8696b(interfaceC2058wM8759a10);
        InterfaceC2058w<MassiveDialInfo> interfaceC2058wM8759a11 = C2045m0.m8759a(null);
        this.f90924M = interfaceC2058wM8759a11;
        this.f90926N = C2030f.m8696b(interfaceC2058wM8759a11);
        InterfaceC2057v<Integer> interfaceC2057vM8676b = C2025c0.m8676b(0, 0, null, 7, null);
        this.f90928O = interfaceC2057vM8676b;
        this.f90930P = C2030f.m8695a(interfaceC2057vM8676b);
        InterfaceC2057v<C20221e0> interfaceC2057vM8675a3 = C2025c0.m8675a(0, 1, enumC1304a);
        this.f90932Q = interfaceC2057vM8675a3;
        this.f90934R = C2030f.m8695a(interfaceC2057vM8675a3);
        InterfaceC2057v<AbstractC17724c1> interfaceC2057vM8675a4 = C2025c0.m8675a(0, 1, enumC1304a);
        this.f90936S = interfaceC2057vM8675a4;
        this.f90938T = C2030f.m8695a(interfaceC2057vM8675a4);
        InterfaceC2057v<C20221e0> interfaceC2057vM8675a5 = C2025c0.m8675a(0, 1, enumC1304a);
        this.f90940U = interfaceC2057vM8675a5;
        this.f90942V = C2030f.m8695a(interfaceC2057vM8675a5);
        InterfaceC2057v<AbstractC17727d1> interfaceC2057vM8675a6 = C2025c0.m8675a(0, 1, enumC1304a);
        this.f90944W = interfaceC2057vM8675a6;
        this.f90946X = C2030f.m8695a(interfaceC2057vM8675a6);
        InterfaceC2057v<C20221e0> interfaceC2057vM8675a7 = C2025c0.m8675a(0, 1, enumC1304a);
        this.f90948Y = interfaceC2057vM8675a7;
        this.f90950Z = C2030f.m8695a(interfaceC2057vM8675a7);
        InterfaceC2057v<AbstractC17731f> interfaceC2057vM8675a8 = C2025c0.m8675a(0, 1, enumC1304a);
        this.f90953a0 = interfaceC2057vM8675a8;
        this.f90956b0 = C2030f.m8695a(interfaceC2057vM8675a8);
        InterfaceC2057v<C20221e0> interfaceC2057vM8675a9 = C2025c0.m8675a(0, 1, enumC1304a);
        this.f90959c0 = interfaceC2057vM8675a9;
        this.f90962d0 = C2030f.m8695a(interfaceC2057vM8675a9);
        InterfaceC2058w<Integer> interfaceC2058wM8759a12 = C2045m0.m8759a(-1);
        this.f90965e0 = interfaceC2058wM8759a12;
        this.f90968f0 = C2030f.m8696b(interfaceC2058wM8759a12);
        InterfaceC2057v<Boolean> interfaceC2057vM8675a10 = C2025c0.m8675a(0, 1, enumC1304a);
        this.f90971g0 = interfaceC2057vM8675a10;
        this.f90974h0 = C2030f.m8695a(interfaceC2057vM8675a10);
        InterfaceC2057v<C20221e0> interfaceC2057vM8675a11 = C2025c0.m8675a(0, 1, enumC1304a);
        this.f90977i0 = interfaceC2057vM8675a11;
        this.f90980j0 = C2030f.m8695a(interfaceC2057vM8675a11);
        InterfaceC2057v<C2276m0> interfaceC2057vM8675a12 = C2025c0.m8675a(1, 1, enumC1304a);
        this.f90983k0 = interfaceC2057vM8675a12;
        this.f90985l0 = C2030f.m8695a(interfaceC2057vM8675a12);
        InterfaceC2057v<AbstractC2273l0> interfaceC2057vM8675a13 = C2025c0.m8675a(0, 1, enumC1304a);
        this.f90987m0 = interfaceC2057vM8675a13;
        this.f90989n0 = C2030f.m8695a(interfaceC2057vM8675a13);
        InterfaceC2058w<Integer> interfaceC2058wM8759a13 = C2045m0.m8759a(0);
        this.f90991o0 = interfaceC2058wM8759a13;
        this.f90993p0 = C2030f.m8696b(interfaceC2058wM8759a13);
        InterfaceC2057v<Byte> interfaceC2057vM8676b2 = C2025c0.m8676b(0, 10, enumC1304a, 1, null);
        this.f90995q0 = interfaceC2057vM8676b2;
        this.f90997r0 = C2030f.m8695a(interfaceC2057vM8676b2);
        InterfaceC2057v<AbstractC17776y> interfaceC2057vM8675a14 = C2025c0.m8675a(0, 20, enumC1304a);
        this.f90999s0 = interfaceC2057vM8675a14;
        this.f91001t0 = C2030f.m8695a(interfaceC2057vM8675a14);
        InterfaceC2058w<VideoDialInfoReturn> interfaceC2058wM8759a14 = C2045m0.m8759a(null);
        this.f91003u0 = interfaceC2058wM8759a14;
        this.f91005v0 = C2030f.m8696b(interfaceC2058wM8759a14);
        InterfaceC2058w<BadgeInfoReturn> interfaceC2058wM8759a15 = C2045m0.m8759a(null);
        this.f91007w0 = interfaceC2058wM8759a15;
        this.f91009x0 = C2030f.m8696b(interfaceC2058wM8759a15);
        InterfaceC2058w<QRCodeConfigReturn> interfaceC2058wM8759a16 = C2045m0.m8759a(null);
        this.f91011y0 = interfaceC2058wM8759a16;
        this.f91013z0 = C2030f.m8696b(interfaceC2058wM8759a16);
        InterfaceC2057v<Integer> interfaceC2057vM8676b3 = C2025c0.m8676b(0, 0, null, 7, null);
        this.f90901A0 = interfaceC2057vM8676b3;
        this.f90903B0 = C2030f.m8695a(interfaceC2057vM8676b3);
        this.f90907D0 = 5;
        InterfaceC2058w<Boolean> interfaceC2058wM8759a17 = C2045m0.m8759a(Boolean.FALSE);
        this.f90911F0 = interfaceC2058wM8759a17;
        this.f90913G0 = C2030f.m8696b(interfaceC2058wM8759a17);
        InterfaceC2058w<Integer> interfaceC2058wM8759a18 = C2045m0.m8759a(10);
        this.f90917I0 = interfaceC2058wM8759a18;
        this.f90919J0 = C2030f.m8696b(interfaceC2058wM8759a18);
        this.f90923L0 = 3;
        this.f90929O0 = b.IDLE;
        InterfaceC2057v<C20232n<Integer, Boolean>> interfaceC2057vM8676b4 = C2025c0.m8676b(0, 4, null, 5, null);
        this.f90937S0 = interfaceC2057vM8676b4;
        this.f90939T0 = C2030f.m8695a(interfaceC2057vM8676b4);
        InterfaceC2057v<CustomTheme> interfaceC2057vM8676b5 = C2025c0.m8676b(0, 2, null, 5, null);
        this.f90941U0 = interfaceC2057vM8676b5;
        this.f90943V0 = C2030f.m8695a(interfaceC2057vM8676b5);
        this.f90947X0 = new k();
        this.f90963d1 = new m();
        this.f90972g1 = new Handler(Looper.getMainLooper());
        this.f90978i1 = new l();
        this.f90981j1 = new j();
    }

    /* JADX INFO: renamed from: a */
    public static C17762r m86710a() {
        return new C17762r();
    }

    /* JADX INFO: renamed from: b */
    public static C20221e0 m86712b(C17762r c17762r, String str) {
        str.getClass();
        C15836a.f84054a.m80962q(c17762r.f90952a).mo80953a("初始化失败：".concat(str), new Object[0]);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: c */
    public static C20221e0 m86714c(C17762r c17762r, int i10) {
        C15836a.f84054a.m80962q(c17762r.f90952a).mo80953a("初始化成功！", new Object[0]);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: q1 */
    public static /* synthetic */ InterfaceC20820b2 m86744q1(C17762r c17762r, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return c17762r.m86915p1(z10);
    }

    /* JADX INFO: renamed from: A1 */
    public final InterfaceC2021a0<Integer> m86763A1() {
        return this.f90930P;
    }

    /* JADX INFO: renamed from: A2 */
    public final void m86764A2() {
        C21275b0 c21275b0 = C21275b0.f103086a;
        byte[] bArrM99168c = c21275b0.m99168c("function_bytes", new byte[0]);
        boolean z10 = bArrM99168c.length >= 6 && C21328y0.f103277a.m99412h(bArrM99168c, 40) == 1;
        boolean z11 = bArrM99168c.length >= 16 && C21328y0.f103277a.m99412h(bArrM99168c, 71) == 1;
        AIFunctionReturn aIFunctionReturn = (AIFunctionReturn) c21275b0.m99172k().m63907f("ai_function_config", AIFunctionReturn.class);
        int provider = aIFunctionReturn != null ? aIFunctionReturn.getProvider() : -1;
        if (!z10 || (z11 && provider != 0)) {
            C15836a.f84054a.m80962q(this.f90952a).mo80953a("initAISDK 跳过: isSupportGPT=" + z10 + "(bit40), supportNewAI=" + z11 + "(bit71), aiProvider=" + provider, new Object[0]);
            return;
        }
        String strM99174n = c21275b0.m99174n("device_mac", "");
        CtHelper ctHelper = CtHelper.Companion.get();
        Context context = this.f90979j;
        if (context == null) {
            C15526s.m79949m(C11869f.f67397X);
            context = null;
        }
        strM99174n.getClass();
        ctHelper.initMagicWithParams(context, strM99174n, "cc2f4eward4tqcxv2", FunctionType.AI, new InterfaceC16567l() { // from class: ql.p
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C17762r.m86712b(this.f90844a, (String) obj);
            }
        }, new InterfaceC16567l() { // from class: ql.q
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C17762r.m86714c(this.f90857a, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: renamed from: A3 */
    public final void m86765A3(boolean z10) {
        m86956z3(1, z10 ? 1 : 0);
    }

    /* JADX INFO: renamed from: A4 */
    public final void m86766A4() {
        if (this.f90945W0) {
            try {
                Context context = this.f90979j;
                if (context == null) {
                    C15526s.m79949m(C11869f.f67397X);
                    context = null;
                }
                context.unregisterReceiver(this.f90947X0);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(this.f90952a).mo80959n("注销BT配对广播接收器异常: " + e10, new Object[0]);
            }
            this.f90945W0 = false;
            this.f90921K0 = 0;
            this.f90925M0 = false;
            C15836a.f84054a.m80962q(this.f90952a).mo80953a("已注销BT配对状态广播接收器", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: B1 */
    public final InterfaceC2041k0<BadgeInfoReturn> m86767B1() {
        return this.f91009x0;
    }

    /* JADX INFO: renamed from: B2 */
    public final void m86768B2() {
        try {
            m86764A2();
            WatchRecordManager companion = WatchRecordManager.Companion.getInstance();
            Context context = this.f90979j;
            if (context == null) {
                C15526s.m79949m(C11869f.f67397X);
                context = null;
            }
            WatchRecordManager.init$default(companion, context, null, 2, null);
            C17719b.f90458u.m86435a().m86397A();
            C15836a.f84054a.m80962q(this.f90952a).mo80953a("杰里SDK相关组件初始化完成", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(this.f90952a).mo80954b("杰里SDK相关组件初始化异常: " + e10, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: B3 */
    public final void m86769B3() {
        m86956z3(3, 1);
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: B4 */
    public final void m86770B4(int i10) {
        BluetoothDevice device = this.f90984l.getDevice();
        if (i10 == 1) {
            if (device != null) {
                C15836a.f84054a.m80962q(this.f90952a).mo80953a("设备正在连接： " + device.getName() + " " + device.getAddress(), new Object[0]);
            }
            this.f90990o.setValue(Integer.valueOf(f90894m1));
            return;
        }
        if (i10 == 2) {
            if (device != null) {
                C15836a.f84054a.m80962q(this.f90952a).mo80953a("设备已连接： " + device.getName() + " " + device.getAddress(), new Object[0]);
            }
            this.f90990o.setValue(Integer.valueOf(f90895n1));
            m86887i1();
            return;
        }
        if (i10 != 3) {
            return;
        }
        if (device != null) {
            C15836a.f84054a.m80962q(this.f90952a).mo80953a("设备已断开： " + device.getName() + " " + device.getAddress(), new Object[0]);
        }
        this.f90990o.setValue(Integer.valueOf(f90896o1));
        this.f90911F0.setValue(Boolean.FALSE);
        this.f90994q.setValue(0);
        m86883h1();
        this.f90917I0.setValue(10);
        this.f90912G.setValue(Boolean.TRUE);
        m86766A4();
        C15020q2.m77609Z0().m77702P2();
        C15066z3.m77936p1().m77969G2();
        C14661p c14661p = this.f90957b1;
        if (c14661p != null) {
            c14661p.m76287U();
        }
        m86875f1();
    }

    /* JADX INFO: renamed from: C1 */
    public final void m86771C1() {
        C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new u(null), 2, null);
    }

    /* JADX INFO: renamed from: C2 */
    public final boolean m86772C2() {
        return C21275b0.f103086a.m99167a("kv_ai_alarm_support", false);
    }

    /* JADX INFO: renamed from: C3 */
    public final void m86773C3(int i10) {
        m86956z3(2, i10);
    }

    /* JADX INFO: renamed from: C4 */
    public final InterfaceC20820b2 m86774C4(UricAcidReturn uricAcidReturn) {
        return C20852i.m97865d(this.f90955b, null, null, new f3(uricAcidReturn, null), 3, null);
    }

    /* JADX INFO: renamed from: D1 */
    public final InterfaceC2026d<Integer> m86775D1() {
        return this.f90996r;
    }

    /* JADX INFO: renamed from: D2 */
    public final boolean m86776D2() {
        C21328y0.a aVar = C21328y0.f103277a;
        byte[] bArrM99168c = C21275b0.f103086a.m99168c("function_bytes", new byte[0]);
        bArrM99168c.getClass();
        return aVar.m99412h(bArrM99168c, 78) == 1;
    }

    /* JADX INFO: renamed from: D3 */
    public final void m86777D3(boolean z10) {
        m86956z3(6, z10 ? 1 : 0);
    }

    /* JADX INFO: renamed from: D4 */
    public final void m86778D4(VideoDialInfoReturn videoDialInfoReturn) {
        C20852i.m97865d(this.f90955b, null, null, new g3(videoDialInfoReturn, null), 3, null);
    }

    /* JADX INFO: renamed from: E1 */
    public final InterfaceC2021a0<AbstractC17776y> m86779E1() {
        return this.f91001t0;
    }

    /* JADX INFO: renamed from: E2 */
    public final boolean m86780E2() {
        byte[] bArrM99168c = C21275b0.f103086a.m99168c("function_bytes", new byte[0]);
        C21328y0.a aVar = C21328y0.f103277a;
        bArrM99168c.getClass();
        return aVar.m99412h(bArrM99168c, 76) == 1;
    }

    /* JADX INFO: renamed from: E3 */
    public final void m86781E3(float f10, float f11, String str) {
        int i10 = (int) (100.0f * f11);
        try {
            this.f90982k.command_a2d_send_altitude_air_pressure(f10, i10);
            C15836a.f84054a.m80962q(this.f90952a).mo80953a("[" + str + "] 已发送海拔/气压到设备：altitude=" + ((int) f10) + "m, pressure=" + i10 + "Pa (" + ((int) f11) + "hPa)", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(this.f90952a).mo80955c(e10, "[" + str + "] 发送海拔/气压数据失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: E4 */
    public final void m86782E4(C2276m0 c2276m0) {
        C21275b0 c21275b0 = C21275b0.f103086a;
        c21275b0.m99176q("kv_last_location_lat", c2276m0.m9509b());
        c21275b0.m99176q("kv_last_location_lon", c2276m0.m9510c());
        String strM9508a = c2276m0.m9508a();
        if (strM9508a == null) {
            strM9508a = "";
        }
        c21275b0.m99175p("kv_last_location_address", strM9508a);
        c21275b0.m99175p("kv_last_location_time", Long.valueOf(System.currentTimeMillis()));
    }

    /* JADX INFO: renamed from: F1 */
    public final InterfaceC2041k0<Integer> m86783F1() {
        return this.f90919J0;
    }

    /* JADX INFO: renamed from: F2 */
    public final boolean m86784F2() {
        return this.f90990o.getValue().intValue() == f90897p1;
    }

    /* JADX INFO: renamed from: F3 */
    public final void m86785F3(String str) {
        str.getClass();
        C20852i.m97865d(this.f90955b, null, null, new u1(str, null), 3, null);
    }

    /* JADX INFO: renamed from: F4 */
    public final int m86786F4(byte[] bArr) {
        bArr.getClass();
        return this.f90984l.writeCameraFastData(bArr);
    }

    /* JADX INFO: renamed from: G1 */
    public final InterfaceC2041k0<QRCodeConfigReturn> m86787G1() {
        return this.f91013z0;
    }

    /* JADX INFO: renamed from: G2 */
    public final boolean m86788G2() {
        return this.f90990o.getValue().intValue() == f90894m1;
    }

    /* JADX INFO: renamed from: G3 */
    public final void m86789G3(String str, String str2, String str3) {
        C20852i.m97865d(this.f90955b, null, null, new v1(str, this, str2, str3, null), 3, null);
    }

    /* JADX INFO: renamed from: H1 */
    public final InterfaceC20820b2 m86790H1() {
        return C20852i.m97865d(this.f90955b, null, null, new v(null), 3, null);
    }

    /* JADX INFO: renamed from: H2 */
    public final boolean m86791H2() {
        String str = Build.MANUFACTURER;
        return C19606c0.m93815H(str, "huawei", true) || C19606c0.m93815H(str, "honor", true);
    }

    /* JADX INFO: renamed from: H3 */
    public final void m86792H3(String str, String str2) {
        str.getClass();
        str2.getClass();
        C20852i.m97865d(this.f90955b, null, null, new w1(str, str2, null), 3, null);
    }

    /* JADX INFO: renamed from: I1 */
    public final InterfaceC2021a0<Byte> m86793I1() {
        return this.f90997r0;
    }

    /* JADX INFO: renamed from: I2 */
    public final boolean m86794I2() {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        try {
            Context context = this.f90979j;
            if (context == null) {
                C15526s.m79949m(C11869f.f67397X);
                context = null;
            }
            Object systemService = context.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            return (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasCapability(16)) ? false : true;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(this.f90952a).mo80955c(e10, "isNetworkAvailable error", new Object[0]);
            return false;
        }
    }

    /* JADX INFO: renamed from: I3 */
    public final void m86795I3(List<C16522u> list) {
        list.getClass();
        C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new x1(list, null), 2, null);
    }

    /* JADX INFO: renamed from: J1 */
    public final BluetoothDevice m86796J1() {
        return BTBluetoothManager.getInstance().getDevice();
    }

    /* JADX INFO: renamed from: J2 */
    public final boolean m86797J2() {
        byte[] bArrM99168c = C21275b0.f103086a.m99168c("function_bytes", new byte[0]);
        C21328y0.a aVar = C21328y0.f103277a;
        bArrM99168c.getClass();
        return aVar.m99412h(bArrM99168c, 47) == 1;
    }

    /* JADX INFO: renamed from: J3 */
    public final void m86798J3(String str) {
        str.getClass();
        C20852i.m97865d(this.f90955b, null, null, new y1(str, null), 3, null);
    }

    /* JADX INFO: renamed from: K1 */
    public final InterfaceC2041k0<Integer> m86799K1() {
        return this.f90992p;
    }

    /* JADX INFO: renamed from: K2 */
    public final boolean m86800K2() {
        byte[] bArrM99168c = C21275b0.f103086a.m99168c("function_bytes", new byte[]{0, 0, 0, 0});
        C21328y0.a aVar = C21328y0.f103277a;
        bArrM99168c.getClass();
        return aVar.m99412h(bArrM99168c, 75) == 1;
    }

    /* JADX INFO: renamed from: K3 */
    public final InterfaceC20820b2 m86801K3(String str, WeatherResponse weatherResponse) {
        str.getClass();
        weatherResponse.getClass();
        return C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new z1(weatherResponse, str, null), 2, null);
    }

    /* JADX INFO: renamed from: L1 */
    public final InterfaceC2041k0<Integer> m86802L1() {
        return this.f91004v;
    }

    /* JADX INFO: renamed from: L2 */
    public final int m86803L2(byte[] bArr, int i10) {
        return ((bArr[i10 + 1] & 255) << 8) | (bArr[i10] & 255);
    }

    /* JADX INFO: renamed from: L3 */
    public final void m86804L3(List<C16499b> list) {
        list.getClass();
        C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new a2(list, this, null), 2, null);
    }

    /* JADX INFO: renamed from: M1 */
    public final int m86805M1() {
        return this.f90994q.getValue().intValue();
    }

    /* JADX INFO: renamed from: M2 */
    public final long m86806M2(byte[] bArr, int i10) {
        long j10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            j10 |= (((long) bArr[i10 + i11]) & 255) << (i11 * 8);
        }
        return j10;
    }

    /* JADX INFO: renamed from: M3 */
    public final void m86807M3(boolean z10, int i10) {
        C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new b2(z10, i10, null), 2, null);
    }

    /* JADX INFO: renamed from: N1 */
    public final void m86808N1() {
        C15836a.f84054a.m80962q(this.f90952a).mo80953a("getCurrentLocation() 被调用", new Object[0]);
        C21296i0 c21296i0 = this.f90927N0;
        if (c21296i0 == null) {
            C15526s.m79949m("locationUtil");
            c21296i0 = null;
        }
        c21296i0.m99232l(new w());
    }

    /* JADX INFO: renamed from: N2 */
    public final long m86809N2(byte[] bArr, int i10) {
        long j10 = 0;
        for (int i11 = 0; i11 < 8; i11++) {
            j10 |= (((long) bArr[i10 + i11]) & 255) << (i11 * 8);
        }
        return j10;
    }

    /* JADX INFO: renamed from: N3 */
    public final void m86810N3(boolean z10, int i10) {
        C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new c2(z10, i10, null), 2, null);
    }

    /* JADX INFO: renamed from: O1 */
    public final InterfaceC2021a0<CustomTheme> m86811O1() {
        return this.f90943V0;
    }

    /* JADX INFO: renamed from: O2 */
    public final void m86812O2() {
        this.f90960c1 = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: O3 */
    public final void m86813O3(int i10) {
        Theme theme = new Theme();
        theme.setDialIndex(i10);
        theme.setCount(this.f90966e1);
        this.f90982k.command_a2d_setThemeData(theme);
    }

    /* JADX INFO: renamed from: P1 */
    public final InterfaceC2041k0<Theme> m86814P1() {
        return this.f90906D;
    }

    /* JADX INFO: renamed from: P2 */
    public final void m86815P2() {
        this.f90915H0 = true;
        m86910n4();
    }

    /* JADX INFO: renamed from: P3 */
    public final void m86816P3(int i10) {
        this.f90935R0 = 2;
        this.f90982k.command_a2d_setCustomMassiveDial(i10);
    }

    /* JADX INFO: renamed from: Q1 */
    public final InterfaceC2041k0<MoreDial> m86817Q1() {
        return this.f90922L;
    }

    /* JADX INFO: renamed from: Q2 */
    public final InterfaceC20820b2 m86818Q2(MassiveDialInfo massiveDialInfo) {
        return C20852i.m97865d(this.f90955b, null, null, new g0(massiveDialInfo, null), 3, null);
    }

    /* JADX INFO: renamed from: Q3 */
    public final InterfaceC20820b2 m86819Q3(int i10) {
        return C20852i.m97865d(this.f90955b, null, null, new d2(i10, this, null), 3, null);
    }

    /* JADX INFO: renamed from: R1 */
    public final InterfaceC2041k0<Boolean> m86820R1() {
        return this.f90914H;
    }

    /* JADX INFO: renamed from: R2 */
    public final void m86821R2(boolean z10) {
        C20852i.m97865d(this.f90955b, null, null, new h0(z10, null), 3, null);
    }

    /* JADX INFO: renamed from: R3 */
    public final void m86822R3(NotDisturbModel notDisturbModel) {
        notDisturbModel.getClass();
        C20852i.m97865d(this.f90955b, null, null, new e2(notDisturbModel, null), 3, null);
    }

    /* JADX INFO: renamed from: S0 */
    public final void m86823S0(ArrayList<?> arrayList) {
        C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new d(arrayList, this, null), 2, null);
    }

    /* JADX INFO: renamed from: S1 */
    public final int m86824S1() {
        return this.f90973h;
    }

    /* JADX INFO: renamed from: S2 */
    public final void m86825S2(boolean z10) {
        C20852i.m97865d(this.f90955b, null, null, new i0(z10, null), 3, null);
    }

    /* JADX INFO: renamed from: S3 */
    public final void m86826S3(boolean z10) {
        C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new f2(z10, null), 2, null);
    }

    /* JADX INFO: renamed from: T0 */
    public final void m86827T0(C14661p c14661p) {
        c14661p.getClass();
        this.f90957b1 = c14661p;
    }

    /* JADX INFO: renamed from: T1 */
    public final b m86828T1() {
        return this.f90929O0;
    }

    /* JADX INFO: renamed from: T2 */
    public final void m86829T2(boolean z10) {
        C20852i.m97865d(this.f90955b, null, null, new j0(z10, null), 3, null);
    }

    /* JADX INFO: renamed from: T3 */
    public final void m86830T3(boolean z10, int i10) {
        C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new g2(z10, i10, null), 2, null);
    }

    /* JADX INFO: renamed from: U0 */
    public final void m86831U0(BadgeInfoReturn badgeInfoReturn) {
        C20852i.m97865d(this.f90955b, null, null, new e(badgeInfoReturn, null), 3, null);
    }

    /* JADX INFO: renamed from: U1 */
    public final InterfaceC2021a0<C20221e0> m86832U1() {
        return this.f90942V;
    }

    /* JADX INFO: renamed from: U2 */
    public final void m86833U2(boolean z10) {
        C20852i.m97865d(this.f90955b, null, null, new k0(z10, null), 3, null);
    }

    /* JADX INFO: renamed from: U3 */
    public final void m86834U3(boolean z10) {
        BTCommandManager.getInstance().command_a2d_setSendFileSt(z10 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: V0 */
    public final void m86835V0(BatteryReturn batteryReturn) {
        int battery = batteryReturn.getBattery();
        this.f90994q.setValue(Integer.valueOf(battery));
        C15836a.f84054a.m80962q(this.f90952a).mo80953a("电量返回：" + battery, new Object[0]);
    }

    /* JADX INFO: renamed from: V1 */
    public final InterfaceC2021a0<Boolean> m86836V1() {
        return this.f90974h0;
    }

    /* JADX INFO: renamed from: V2 */
    public final void m86837V2(boolean z10) {
        C20852i.m97865d(this.f90955b, null, null, new l0(z10, null), 3, null);
    }

    /* JADX INFO: renamed from: V3 */
    public final void m86838V3(EnumC2240a0 enumC2240a0) {
        enumC2240a0.getClass();
        BTCommandManager.getInstance().command_a2d_setSendFileType(enumC2240a0.m9360b());
    }

    /* JADX INFO: renamed from: W0 */
    public final InterfaceC20820b2 m86839W0(BloodFatReturn bloodFatReturn) {
        return C20852i.m97865d(this.f90955b, null, null, new f(bloodFatReturn, null), 3, null);
    }

    /* JADX INFO: renamed from: W1 */
    public final InterfaceC2041k0<Boolean> m86840W1() {
        return this.f90913G0;
    }

    /* JADX INFO: renamed from: W2 */
    public final InterfaceC20820b2 m86841W2(MetReturn metReturn) {
        return C20852i.m97865d(this.f90955b, null, null, new m0(metReturn, null), 3, null);
    }

    /* JADX INFO: renamed from: W3 */
    public final void m86842W3(boolean z10) {
        C20852i.m97865d(this.f90955b, null, null, new h2(z10, null), 3, null);
    }

    /* JADX INFO: renamed from: X0 */
    public final void m86843X0(BloodOxygenDetectReturn bloodOxygenDetectReturn) {
        C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new g(bloodOxygenDetectReturn, null), 2, null);
    }

    /* JADX INFO: renamed from: X1 */
    public final InterfaceC2021a0<AbstractC2273l0> m86844X1() {
        return this.f90989n0;
    }

    /* JADX INFO: renamed from: X2 */
    public final InterfaceC20820b2 m86845X2(MoreDial moreDial) {
        return C20852i.m97865d(this.f90955b, null, null, new n0(moreDial, this, null), 3, null);
    }

    /* JADX INFO: renamed from: X3 */
    public final void m86846X3(int i10) {
        C20852i.m97865d(this.f90955b, null, null, new i2(i10, null), 3, null);
    }

    /* JADX INFO: renamed from: Y0 */
    public final void m86847Y0(BloodPressureDetectReturn bloodPressureDetectReturn) {
        C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new h(bloodPressureDetectReturn, null), 2, null);
    }

    /* JADX INFO: renamed from: Y1 */
    public final InterfaceC2021a0<C2276m0> m86848Y1() {
        return this.f90985l0;
    }

    /* JADX INFO: renamed from: Y2 */
    public final void m86849Y2(int i10) {
        C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new o0(i10, null), 2, null);
    }

    /* JADX INFO: renamed from: Y3 */
    public final void m86850Y3(int i10) {
        C20852i.m97865d(this.f90955b, null, null, new j2(i10, null), 3, null);
    }

    /* JADX INFO: renamed from: Z0 */
    public final InterfaceC20820b2 m86851Z0(BloodSugarReturn bloodSugarReturn) {
        return C20852i.m97865d(this.f90955b, null, null, new i(bloodSugarReturn, null), 3, null);
    }

    /* JADX INFO: renamed from: Z1 */
    public final InterfaceC2041k0<MassiveDialInfo> m86852Z1() {
        return this.f90926N;
    }

    /* JADX INFO: renamed from: Z2 */
    public final void m86853Z2(int i10) {
        C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new p0(i10, null), 2, null);
    }

    /* JADX INFO: renamed from: Z3 */
    public final void m86854Z3(boolean z10) {
        C20852i.m97865d(this.f90955b, null, null, new k2(z10, null), 3, null);
    }

    /* JADX INFO: renamed from: a1 */
    public final String m86855a1(int i10) {
        switch (i10) {
            case 10:
                return "BOND_NONE";
            case 11:
                return "BOND_BONDING";
            case 12:
                return "BOND_BONDED";
            default:
                return "UNKNOWN(" + i10 + ")";
        }
    }

    /* JADX INFO: renamed from: a2 */
    public final InterfaceC2021a0<C20232n<Integer, Boolean>> m86856a2() {
        return this.f90939T0;
    }

    /* JADX INFO: renamed from: a3 */
    public final void m86857a3() {
        this.f90999s0.mo8667b(AbstractC17776y.e.f91517a);
    }

    /* JADX INFO: renamed from: a4 */
    public final void m86858a4() {
        C20852i.m97865d(this.f90955b, null, null, new l2(null), 3, null);
    }

    /* JADX INFO: renamed from: b1 */
    public final int m86859b1() {
        if (C21275b0.f103086a.m99171i("device_type", EnumC17471d.WATCH.m85422c()) == EnumC17471d.BAJI.m85422c()) {
            return 2;
        }
        return (m86791H2() || this.f90921K0 > 0) ? 1 : 2;
    }

    /* JADX INFO: renamed from: b2 */
    public final InterfaceC1311g<C2285p0> m86860b2() {
        return this.f90958c;
    }

    /* JADX INFO: renamed from: b3 */
    public final void m86861b3() {
        if (this.f90949Y0) {
            this.f90949Y0 = false;
            C15836a.f84054a.m80962q(this.f90952a).mo80953a("App 回前台，补发挂起的 BT 配对请求", new Object[0]);
            m86887i1();
        }
    }

    /* JADX INFO: renamed from: b4 */
    public final void m86862b4(int i10) {
        C20852i.m97865d(this.f90955b, null, null, new m2(i10, null), 3, null);
    }

    /* JADX INFO: renamed from: c1 */
    public final String m86863c1(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? "AUTO/未知" : "LE";
        }
        return "BREDR";
    }

    /* JADX INFO: renamed from: c2 */
    public final void m86864c2() {
        if (m86800K2()) {
            this.f90982k.command_a2d_getMassiveDialInfo();
        }
    }

    /* JADX INFO: renamed from: c3 */
    public final void m86865c3() {
        this.f90990o.setValue(Integer.valueOf(f90897p1));
    }

    /* JADX INFO: renamed from: c4 */
    public final void m86866c4(SedentaryModel sedentaryModel) {
        sedentaryModel.getClass();
        C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new n2(sedentaryModel, null), 2, null);
    }

    /* JADX INFO: renamed from: d1 */
    public final void m86867d1(boolean z10) {
        this.f90982k.command_a2d_camera(z10 ? 0 : 2);
    }

    /* JADX INFO: renamed from: d2 */
    public final int m86868d2() {
        return this.f90984l.getNegotiatedMtu();
    }

    /* JADX INFO: renamed from: d3 */
    public final void m86869d3(int i10, int i11) {
        this.f90998s.setValue((i11 <= 0 || i10 >= i11) ? null : new C20232n<>(Integer.valueOf(i10), Integer.valueOf(i11)));
    }

    /* JADX INFO: renamed from: d4 */
    public final void m86870d4(int i10) {
        C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new o2(i10, null), 2, null);
    }

    /* JADX INFO: renamed from: e1 */
    public final String m86871e1() {
        return m86780E2() ? "/app/CameraFastActivity" : "/app/CameraActivity";
    }

    /* JADX INFO: renamed from: e2 */
    public final void m86872e2() {
        BTCommandManager.getInstance().command_a2d_getPictureSize();
    }

    /* JADX INFO: renamed from: e3 */
    public final void m86873e3(byte[] bArr) {
        bArr.getClass();
        C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new l1(bArr, this, null), 2, null);
    }

    /* JADX INFO: renamed from: e4 */
    public final void m86874e4() {
        this.f90982k.command_a2d_setLanguage(C21278c0.f103090a.m99183c());
    }

    /* JADX INFO: renamed from: f1 */
    public final void m86875f1() {
        Runnable runnable = this.f90975h1;
        if (runnable != null) {
            this.f90972g1.removeCallbacks(runnable);
        }
        this.f90975h1 = null;
        ConnectivityManager.NetworkCallback networkCallback = this.f90969f1;
        if (networkCallback == null) {
            return;
        }
        this.f90969f1 = null;
        try {
            Context context = this.f90979j;
            if (context == null) {
                C15526s.m79949m(C11869f.f67397X);
                context = null;
            }
            Object systemService = context.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager != null) {
                connectivityManager.unregisterNetworkCallback(networkCallback);
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(this.f90952a).mo80955c(e10, "支付授权：反注册网络回调失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: f2 */
    public final InterfaceC20820b2 m86876f2() {
        return C20852i.m97865d(this.f90955b, null, null, new x(null), 3, null);
    }

    /* JADX INFO: renamed from: f3 */
    public final void m86877f3(int i10, int i11) {
        this.f90935R0 = i10;
        this.f90982k.command_a2d_operateMassiveDial(i10, i11);
    }

    /* JADX INFO: renamed from: f4 */
    public final void m86878f4(boolean z10, int i10) {
        C20852i.m97865d(this.f90955b, null, null, new p2(z10, i10, null), 3, null);
    }

    /* JADX INFO: renamed from: g1 */
    public final void m86879g1(QRCodeConfigReturn qRCodeConfigReturn) {
        this.f91011y0.setValue(qRCodeConfigReturn);
    }

    /* JADX INFO: renamed from: g2 */
    public final InterfaceC2021a0<AbstractC17724c1> m86880g2() {
        return this.f90938T;
    }

    /* JADX INFO: renamed from: g3 */
    public final InterfaceC20820b2 m86881g3(OxygensReturn oxygensReturn) {
        return C20852i.m97865d(this.f90955b, null, null, new m1(oxygensReturn, null), 3, null);
    }

    /* JADX INFO: renamed from: g4 */
    public final void m86882g4(boolean z10) {
        C20852i.m97865d(this.f90955b, null, null, new q2(z10, null), 3, null);
    }

    /* JADX INFO: renamed from: h1 */
    public final void m86883h1() {
        this.f90998s.setValue(null);
    }

    /* JADX INFO: renamed from: h2 */
    public final InterfaceC2021a0<C20221e0> m86884h2() {
        return this.f90934R;
    }

    /* JADX INFO: renamed from: h3 */
    public final void m86885h3(int i10) {
        C15836a.f84054a.m80962q(this.f90952a).mo80953a("来电状态：" + i10, new Object[0]);
        if (i10 == 0) {
            C21328y0.a aVar = C21328y0.f103277a;
            Context context = this.f90979j;
            if (context == null) {
                C15526s.m79949m(C11869f.f67397X);
                context = null;
            }
            aVar.m99408d(context);
        }
    }

    /* JADX INFO: renamed from: h4 */
    public final long m86886h4() {
        long j10 = this.f90960c1;
        if (j10 == 0) {
            return Long.MAX_VALUE;
        }
        return System.currentTimeMillis() - j10;
    }

    /* JADX INFO: renamed from: i1 */
    public final void m86887i1() {
        C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new n(null), 2, null);
    }

    /* JADX INFO: renamed from: i2 */
    public final InterfaceC2021a0<Integer> m86888i2() {
        return this.f90903B0;
    }

    /* JADX INFO: renamed from: i3 */
    public final void m86889i3(PictureSize pictureSize) {
        C21275b0.f103086a.m99177r("device_picture_info", new PictureSizeModel(pictureSize.getAlbumShrinkWide(), pictureSize.getAlbumShrinkHigh(), pictureSize.getAlbumWide(), pictureSize.getAlbumHigh(), pictureSize.getDialWide(), pictureSize.getDialHigh(), pictureSize.getDialShrinkWide(), pictureSize.getDialShrinkHigh(), pictureSize.getMapWide(), pictureSize.getMapHigh(), pictureSize.getPreviewWide(), pictureSize.getPreviewHigh()));
    }

    /* JADX INFO: renamed from: i4 */
    public final InterfaceC20820b2 m86890i4(SleepsReturn sleepsReturn) {
        return C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new r2(sleepsReturn, null), 2, null);
    }

    /* JADX INFO: renamed from: j1 */
    public final void m86891j1(String str) {
        str.getClass();
        if (m86784F2() || m86788G2()) {
            C15836a.f84054a.m80962q(this.f90952a).mo80956h("QX蓝牙已连接或者正在连接中", new Object[0]);
            return;
        }
        int connectionState = this.f90984l.getConnectionState();
        if (connectionState != 1 && connectionState != 2) {
            JLBluetoothHelper.getInstance().destroy();
            C14028w.m73992g().m73995e(str, EnumC14031z.FORCE_LEGACY);
            return;
        }
        C15836a.f84054a.m80962q(this.f90952a).mo80953a("QX蓝牙SDK已连接/连接中(state=" + connectionState + ")，跳过重复连接请求", new Object[0]);
    }

    /* JADX INFO: renamed from: j2 */
    public final InterfaceC2041k0<Integer> m86892j2() {
        return this.f90993p0;
    }

    /* JADX INFO: renamed from: j3 */
    public final void m86893j3(byte[] bArr) {
        if (bArr.length < 24) {
            C15836a.f84054a.m80962q(this.f90952a).mo80959n("0x70 0x0D 帧过短: " + bArr.length, new Object[0]);
            return;
        }
        int i10 = bArr[7] & 255;
        long jM86809N2 = m86809N2(bArr, 8);
        int iM86806M2 = (int) m86806M2(bArr, 16);
        long jM86806M2 = m86806M2(bArr, 20);
        if (iM86806M2 >= 0 && bArr.length == iM86806M2 + 24) {
            C14946d0.m77414x().m77426Q(i10, jM86809N2, jM86806M2, C20792l.m97624k(bArr, 24, bArr.length));
            return;
        }
        C15836a.f84054a.m80962q(this.f90952a).mo80959n("0x70 0x0D 帧长不匹配: size=" + bArr.length + ", blockSize=" + iM86806M2, new Object[0]);
    }

    /* JADX INFO: renamed from: j4 */
    public final void m86894j4(int i10) {
        C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new s2(i10, null), 2, null);
    }

    /* JADX INFO: renamed from: k1 */
    public final void m86895k1(int i10) {
        C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new o(i10, null), 2, null);
    }

    /* JADX INFO: renamed from: k2 */
    public final InterfaceC2021a0<C20221e0> m86896k2() {
        return this.f90950Z;
    }

    /* JADX INFO: renamed from: k3 */
    public final void m86897k3(byte[] bArr) {
        if (bArr.length < 14) {
            C15836a.f84054a.m80962q(this.f90952a).mo80959n("0x70 0x0E 帧过短: " + bArr.length, new Object[0]);
            return;
        }
        int i10 = bArr[7] & 255;
        int i11 = bArr[8] & 255;
        int i12 = bArr[9] & 255;
        int iM86803L2 = m86803L2(bArr, 10);
        int iM86803L3 = m86803L2(bArr, 12);
        C15836a.f84054a.m80962q(this.f90952a).mo80953a("0x70 0x0E 设备图片信息: 预置总数=" + i11 + ", 当前预置=" + i12 + ", 分辨率=" + iM86803L2 + "x" + iM86803L3, new Object[0]);
        C14946d0.m77414x().m77427R(i10, i11, i12, iM86803L2, iM86803L3);
    }

    /* JADX INFO: renamed from: k4 */
    public final InterfaceC20820b2 m86898k4(SportReturn sportReturn) {
        return C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new t2(sportReturn, null), 2, null);
    }

    /* JADX INFO: renamed from: l1 */
    public final void m86899l1(BadgeInfoReturn badgeInfoReturn, BadgeInfoReturn badgeInfoReturn2) {
        badgeInfoReturn2.setSupportParamType(badgeInfoReturn.getSupportParamType());
        badgeInfoReturn2.setSupportParamFlag(badgeInfoReturn.getSupportParamFlag());
        badgeInfoReturn2.setConfigFlag(badgeInfoReturn.getConfigFlag());
        badgeInfoReturn2.setDeviceSeries(badgeInfoReturn.getDeviceSeries());
        badgeInfoReturn2.setVideoQuality(badgeInfoReturn.getVideoQuality());
        badgeInfoReturn2.setVideoFps(badgeInfoReturn.getVideoFps());
        badgeInfoReturn2.setImageQuality(badgeInfoReturn.getImageQuality());
        badgeInfoReturn2.setHasCustomConfig(badgeInfoReturn.isHasCustomConfig());
    }

    /* JADX INFO: renamed from: l2 */
    public final InterfaceC2021a0<AbstractC17727d1> m86900l2() {
        return this.f90946X;
    }

    /* JADX INFO: renamed from: l3 */
    public final void m86901l3(byte[] bArr) {
        if (bArr.length < 35) {
            C15836a.f84054a.m80962q(this.f90952a).mo80959n("0x70 0x0C 帧过短: " + bArr.length, new Object[0]);
            return;
        }
        int i10 = bArr[7] & 255;
        int iM86803L2 = m86803L2(bArr, 8);
        if (bArr.length != iM86803L2 + 36) {
            C15836a.f84054a.m80962q(this.f90952a).mo80959n("0x70 0x0C 帧长不匹配: size=" + bArr.length + ", idLen=" + iM86803L2, new Object[0]);
            return;
        }
        String str = new String(bArr, 10, iM86803L2, C19605c.f98122b);
        long jM86809N2 = m86809N2(bArr, iM86803L2 + 10);
        long jM86809N3 = m86809N2(bArr, iM86803L2 + 18);
        long jM86806M2 = m86806M2(bArr, iM86803L2 + 26);
        long jM86806M3 = m86806M2(bArr, iM86803L2 + 30);
        int iM86803L3 = m86803L2(bArr, iM86803L2 + 34);
        C15836a.f84054a.m80962q(this.f90952a).mo80953a("0x70 0x0C 请求发送图片: contactId=" + str + ", msgSeq=" + jM86809N2 + ", imageId=" + jM86809N3 + ", fileSize=" + jM86806M2 + ", offset=" + jM86806M3 + ", crc=0x" + Integer.toHexString(iM86803L3), new Object[0]);
        C14946d0.m77414x().m77428S(i10, str, jM86809N2, jM86809N3, jM86806M2, jM86806M3, iM86803L3);
    }

    /* JADX INFO: renamed from: l4 */
    public final InterfaceC20820b2 m86902l4() {
        return C20852i.m97865d(this.f90955b, null, null, new u2(null), 3, null);
    }

    /* JADX INFO: renamed from: m1 */
    public final InterfaceC20820b2 m86903m1(CustomTheme customTheme) {
        return C20852i.m97865d(this.f90955b, null, null, new p(customTheme, this, null), 3, null);
    }

    /* JADX INFO: renamed from: m2 */
    public final InterfaceC2041k0<Boolean> m86904m2() {
        return this.f90918J;
    }

    /* JADX INFO: renamed from: m3 */
    public final InterfaceC20820b2 m86905m3(PressuresReturn pressuresReturn) {
        return C20852i.m97865d(this.f90955b, null, null, new n1(pressuresReturn, null), 3, null);
    }

    /* JADX INFO: renamed from: m4 */
    public final InterfaceC20820b2 m86906m4(SportSupportStepsReturn sportSupportStepsReturn) {
        return C20852i.m97865d(this.f90955b, null, null, new v2(sportSupportStepsReturn, null), 3, null);
    }

    /* JADX INFO: renamed from: n1 */
    public final void m86907n1(C14661p c14661p) {
        c14661p.getClass();
        if (this.f90957b1 == c14661p) {
            this.f90957b1 = null;
        }
    }

    /* JADX INFO: renamed from: n2 */
    public final InterfaceC2041k0<C20232n<Integer, Integer>> m86908n2() {
        return this.f91000t;
    }

    /* JADX INFO: renamed from: n3 */
    public final String m86909n3(int i10) {
        if (i10 == 1) {
            return "HFP";
        }
        if (i10 == 2) {
            return "A2DP";
        }
        return "id=" + i10;
    }

    /* JADX INFO: renamed from: n4 */
    public final void m86910n4() {
        C20852i.m97865d(C20881o0.m98017a(C20834e1.m97804b()), null, null, new w2(null), 3, null);
    }

    /* JADX INFO: renamed from: o1 */
    public final InterfaceC20820b2 m86911o1(Theme theme) {
        return C20852i.m97865d(this.f90955b, null, null, new q(theme, null), 3, null);
    }

    /* JADX INFO: renamed from: o2 */
    public final InterfaceC2021a0<Integer> m86912o2() {
        return this.f90902B;
    }

    /* JADX INFO: renamed from: o3 */
    public final void m86913o3(int i10, int i11, String str) {
        str.getClass();
        BTCommandManager.getInstance().command_a2d_bind_qr_code(i10, i11, "", str);
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: o4 */
    public final InterfaceC20820b2 m86914o4(StepsReturn stepsReturn) {
        return C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new x2(stepsReturn, null), 2, null);
    }

    @Override // com.qix.library.sdk.IReceiveListener
    public void onReceiveData(byte b10, Object obj) {
        if (obj == null) {
            C15836a.b bVarM80962q = C15836a.f84054a.m80962q(this.f90952a);
            String string = Integer.toString(b10, C19601a.m93794a(16));
            string.getClass();
            bVarM80962q.mo80959n("onReceiveData: received null data for type: 0x" + string, new Object[0]);
            return;
        }
        if (b10 != 97) {
            if (b10 == 1) {
                if (obj instanceof Integer) {
                    m86894j4(((Number) obj).intValue());
                }
            } else if (b10 == 3) {
                if (obj instanceof ArrayList) {
                    m86823S0((ArrayList) obj);
                }
            } else if (b10 == 4) {
                if (obj instanceof SedentaryReturn) {
                    m86952y3((SedentaryReturn) obj);
                }
            } else if (b10 == 5) {
                if (obj instanceof DisturbReturn) {
                    m86922r1((DisturbReturn) obj);
                }
            } else if (b10 == 7) {
                if (obj instanceof BloodOxygenDetectReturn) {
                    m86843X0((BloodOxygenDetectReturn) obj);
                }
            } else if (b10 == 8) {
                if (obj instanceof Boolean) {
                    C21275b0.f103086a.m99175p("raise_wrist_switch", obj);
                    C15836a.f84054a.m80962q(this.f90952a).mo80953a("抬手亮屏开关：" + obj, new Object[0]);
                }
            } else if (b10 == 11) {
                if (obj instanceof HRDetectReturn) {
                    m86947x2((HRDetectReturn) obj);
                }
            } else if (b10 == 16) {
                if (obj instanceof SportSupportStepsReturn) {
                    m86906m4((SportSupportStepsReturn) obj);
                }
            } else if (b10 == 18) {
                if (obj instanceof BloodPressureDetectReturn) {
                    m86847Y0((BloodPressureDetectReturn) obj);
                }
            } else if (b10 == 19) {
                if (obj instanceof Integer) {
                    C21275b0.f103086a.m99175p("length_unit", obj);
                    C15836a.f84054a.m80962q(this.f90952a).mo80953a("长度单位：" + obj, new Object[0]);
                }
            } else if (b10 == 20) {
                if (obj instanceof Boolean) {
                    m86926s1(((Boolean) obj).booleanValue());
                }
            } else if (b10 == 21) {
                if (obj instanceof Boolean) {
                    C21275b0.f103086a.m99175p("time_mode", obj);
                    C15836a.f84054a.m80962q(this.f90952a).mo80953a("时间制式：" + obj, new Object[0]);
                }
            } else if (b10 == 23) {
                if ((obj instanceof Integer) && C15526s.m79938b(obj, 0)) {
                    m86902l4();
                }
            } else if (b10 == 25) {
                if (obj instanceof Theme) {
                    m86911o1((Theme) obj);
                }
            } else if (b10 == 26) {
                if (obj instanceof CustomTheme) {
                    m86903m1((CustomTheme) obj);
                }
            } else if (b10 == 27) {
                if (obj instanceof Integer) {
                    C21275b0.f103086a.m99175p("screen_time", obj);
                    C15836a.f84054a.m80962q(this.f90952a).mo80953a("亮屏时间：" + obj, new Object[0]);
                }
            } else if (b10 == 28) {
                if (obj instanceof MoreDial) {
                    m86845X2((MoreDial) obj);
                }
            } else if (b10 == 75) {
                if (obj instanceof MassiveDialInfo) {
                    m86818Q2((MassiveDialInfo) obj);
                }
            } else if (b10 == 29) {
                if (obj instanceof TempDetectReturn) {
                    m86949x4((TempDetectReturn) obj);
                }
            } else if (b10 == 34) {
                if (obj instanceof StepsReturn) {
                    m86914o4((StepsReturn) obj);
                }
            } else if (b10 == 35) {
                if (obj instanceof SleepsReturn) {
                    m86890i4((SleepsReturn) obj);
                }
            } else if (b10 == 36) {
                if (obj instanceof HeartRatesReturn) {
                    m86951y2((HeartRatesReturn) obj);
                }
            } else if (b10 == 37) {
                if (obj instanceof PressuresReturn) {
                    m86905m3((PressuresReturn) obj);
                }
            } else if (b10 == 38) {
                if (obj instanceof OxygensReturn) {
                    m86881g3((OxygensReturn) obj);
                }
            } else if (b10 == 39) {
                if (obj instanceof BatteryReturn) {
                    m86835V0((BatteryReturn) obj);
                }
            } else if (b10 == 46) {
                if (obj instanceof SportReturn) {
                    m86898k4((SportReturn) obj);
                }
            } else if (b10 == 50) {
                if (obj instanceof TempsReturn) {
                    m86953y4((TempsReturn) obj);
                }
            } else if (b10 == 54) {
                if (obj instanceof BloodSugarReturn) {
                    m86851Z0((BloodSugarReturn) obj);
                }
            } else if (b10 == 55) {
                if (obj instanceof UricAcidReturn) {
                    m86774C4((UricAcidReturn) obj);
                }
            } else if (b10 == 56) {
                if (obj instanceof BloodFatReturn) {
                    m86839W0((BloodFatReturn) obj);
                }
            } else if (b10 == 58) {
                if (obj instanceof MetReturn) {
                    m86841W2((MetReturn) obj);
                }
            } else if (b10 == 59) {
                if (obj instanceof StressReturn) {
                    m86918p4((StressReturn) obj);
                }
            } else {
                if (b10 == 64 || b10 == 67) {
                    if (obj instanceof Integer) {
                        m86849Y2(((Number) obj).intValue());
                        return;
                    }
                    return;
                }
                if (b10 == 66) {
                    if (obj instanceof Integer) {
                        m86853Z2(((Number) obj).intValue());
                    }
                } else if (b10 == 68) {
                    if (obj instanceof Integer) {
                        m86928s3(((Number) obj).intValue());
                    }
                } else if (b10 == 71) {
                    if (obj instanceof QRCodeConfigReturn) {
                        m86879g1((QRCodeConfigReturn) obj);
                    }
                } else if (b10 == 73) {
                    if (obj instanceof VideoDialInfoReturn) {
                        m86778D4((VideoDialInfoReturn) obj);
                    }
                } else if (b10 == 82) {
                    if (obj instanceof Integer) {
                        m86895k1(((Number) obj).intValue());
                    }
                } else {
                    if (b10 != 112) {
                        if (b10 == 115) {
                            if (!(obj instanceof WCDeviceMsgBean)) {
                                if (obj instanceof WCVoiceStateBean) {
                                    C14946d0.m77414x().m77430U((WCVoiceStateBean) obj, this.f90964e);
                                    return;
                                }
                                return;
                            }
                            WCDeviceMsgBean wCDeviceMsgBean = (WCDeviceMsgBean) obj;
                            wCDeviceMsgBean.setChatAppType(this.f90964e);
                            C15836a.f84054a.m80962q(this.f90952a).mo80953a("设备端发送聊天消息：" + obj, new Object[0]);
                            C14946d0.m77414x().m77429T(wCDeviceMsgBean);
                            return;
                        }
                        if (b10 == -128) {
                            C15836a.f84054a.m80962q(this.f90952a).mo80953a("找手机响铃：" + obj, new Object[0]);
                            if (obj instanceof Byte) {
                                byte bByteValue = ((Number) obj).byteValue();
                                if (bByteValue == 1) {
                                    C21325x.m99392g(C21328y0.f103277a.m99414j()).m99393e();
                                    return;
                                } else {
                                    if (bByteValue == -1) {
                                        C21325x.m99392g(C21328y0.f103277a.m99414j()).m99401n();
                                        return;
                                    }
                                    return;
                                }
                            }
                            return;
                        }
                        if (b10 == -127) {
                            if (obj instanceof Integer) {
                                C15836a.f84054a.m80962q(this.f90952a).mo80953a("拍照状态：" + obj, new Object[0]);
                                m86941v4(((Number) obj).intValue());
                                return;
                            }
                            return;
                        }
                        if (b10 == -125) {
                            if (obj instanceof Integer) {
                                C15836a.f84054a.m80962q(this.f90952a).mo80953a("来电状态：" + obj, new Object[0]);
                                m86885h3(((Number) obj).intValue());
                                return;
                            }
                            return;
                        }
                        if (b10 == -123) {
                            if (obj instanceof Integer) {
                                C20852i.m97865d(this.f90955b, null, null, new d1(obj, null), 3, null);
                                return;
                            }
                            return;
                        }
                        if (b10 == -120) {
                            if (!C15040u2.f81526e.m77836a().m77828i(obj) && (obj instanceof int[])) {
                                int[] iArr = (int[]) obj;
                                if (iArr[0] == 0) {
                                    C17719b.f90458u.m86435a().m86414R(EnumC17729e0.TRANSLATE);
                                }
                                if (iArr.length == 3 && iArr[0] == 1) {
                                    C15836a.f84054a.m80962q(this.f90952a).mo80953a("翻译官配置信息：" + obj, new Object[0]);
                                    C17719b.f90458u.m86435a().m86419X(iArr[1], iArr[2]);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (b10 == -116) {
                            if (obj instanceof RecordEventReturn) {
                                C15836a.f84054a.m80962q(this.f90952a).mo80953a("AI录音事件：" + obj, new Object[0]);
                                RecordEventReturn recordEventReturn = (RecordEventReturn) obj;
                                int i10 = recordEventReturn.type;
                                if (i10 != 0) {
                                    if (i10 == 5) {
                                        C20852i.m97865d(this.f90955b, null, null, new g1(obj, this, null), 3, null);
                                        return;
                                    }
                                    return;
                                }
                                int i11 = recordEventReturn.action;
                                if (i11 != 1) {
                                    if (i11 == 0) {
                                        C20852i.m97865d(this.f90955b, null, null, new f1(null), 3, null);
                                        return;
                                    }
                                    return;
                                } else {
                                    C17719b.a aVar = C17719b.f90458u;
                                    aVar.m86435a().m86414R(EnumC17729e0.AI_RECORD);
                                    aVar.m86435a().m86418W(1);
                                    C20852i.m97865d(this.f90955b, C20834e1.m97805c(), null, new e1(null), 2, null);
                                    return;
                                }
                            }
                            return;
                        }
                        if (b10 == -115) {
                            if (obj instanceof RecordEventReturn) {
                                C15836a.f84054a.m80962q(this.f90952a).mo80953a("AI同声传译事件：" + obj, new Object[0]);
                                RecordEventReturn recordEventReturn2 = (RecordEventReturn) obj;
                                int i12 = recordEventReturn2.type;
                                if (i12 == 0) {
                                    int i13 = recordEventReturn2.action;
                                    if (i13 == 1) {
                                        C17719b.f90458u.m86435a().m86414R(EnumC17729e0.INTERPRETATION);
                                        C20852i.m97865d(this.f90955b, C20834e1.m97805c(), null, new h1(null), 2, null);
                                        return;
                                    } else {
                                        if (i13 == 0) {
                                            C20852i.m97865d(this.f90955b, null, null, new i1(null), 3, null);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                if (i12 == 5) {
                                    int i14 = recordEventReturn2.action;
                                    if (i14 == 1) {
                                        C20852i.m97865d(this.f90955b, null, null, new j1(null), 3, null);
                                        return;
                                    } else {
                                        if (i14 == 0) {
                                            C20852i.m97865d(this.f90955b, null, null, new k1(null), 3, null);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        if (b10 == -114) {
                            if (obj instanceof AIFunctionReturn) {
                                C15836a.f84054a.m80962q(this.f90952a).mo80953a("AI基础配置信息：" + obj, new Object[0]);
                                C21275b0.f103086a.m99177r("ai_function_config", (Parcelable) obj);
                                C20852i.m97865d(this.f90955b, null, null, new r0(null), 3, null);
                                return;
                            }
                            if (obj instanceof AIAudioConfigReturn) {
                                C15836a.f84054a.m80962q(this.f90952a).mo80953a("AI音频配置信息：" + obj, new Object[0]);
                                C21275b0.f103086a.m99177r("ai_audio_config", (Parcelable) obj);
                                return;
                            }
                            return;
                        }
                        if (b10 == -113) {
                            if (obj instanceof ScheduleEventReturn) {
                                ScheduleEventReturn scheduleEventReturn = (ScheduleEventReturn) obj;
                                int i15 = scheduleEventReturn.type;
                                if (i15 != 0) {
                                    if (i15 == 5) {
                                        C20852i.m97865d(this.f90955b, null, null, new u0(obj, this, null), 3, null);
                                        return;
                                    }
                                    return;
                                }
                                int i16 = scheduleEventReturn.action;
                                if (i16 == 1) {
                                    C17719b.f90458u.m86435a().m86414R(EnumC17729e0.AI_SCHEDULE);
                                    C20852i.m97865d(this.f90955b, C20834e1.m97805c(), null, new s0(null), 2, null);
                                    return;
                                } else {
                                    if (i16 == 0) {
                                        C20852i.m97865d(this.f90955b, null, null, new t0(null), 3, null);
                                        return;
                                    }
                                    return;
                                }
                            }
                            return;
                        }
                        if (b10 == -112) {
                            if (obj instanceof NewRecordEventReturn) {
                                C15836a.f84054a.m80962q(this.f90952a).mo80953a("AI录音事件：" + obj, new Object[0]);
                                NewRecordEventReturn newRecordEventReturn = (NewRecordEventReturn) obj;
                                int i17 = newRecordEventReturn.type;
                                if (i17 != 0) {
                                    if (i17 == 5) {
                                        C20852i.m97865d(this.f90955b, null, null, new x0(obj, this, null), 3, null);
                                        return;
                                    }
                                    return;
                                }
                                int i18 = newRecordEventReturn.action;
                                if (i18 != 1) {
                                    if (i18 == 0) {
                                        C20852i.m97865d(this.f90955b, null, null, new w0(null), 3, null);
                                        return;
                                    }
                                    return;
                                } else {
                                    C17719b.a aVar2 = C17719b.f90458u;
                                    aVar2.m86435a().m86414R(EnumC17729e0.AI_RECORD);
                                    aVar2.m86435a().m86418W(2);
                                    C20852i.m97865d(this.f90955b, C20834e1.m97805c(), null, new v0(null), 2, null);
                                    return;
                                }
                            }
                            return;
                        }
                        if (b10 == -57) {
                            if (obj instanceof BadgeInfoReturn) {
                                m86831U0((BadgeInfoReturn) obj);
                                return;
                            }
                            return;
                        }
                        if (b10 == -42) {
                            if (obj instanceof Integer) {
                                this.f90991o0.setValue(obj);
                                return;
                            }
                            return;
                        }
                        if (b10 == -37) {
                            if (obj instanceof PictureSize) {
                                m86889i3((PictureSize) obj);
                                C14381a.m75169c().m75170a(b10, obj);
                                return;
                            }
                            return;
                        }
                        if (b10 == -32) {
                            if (obj instanceof int[]) {
                                int i19 = ((int[]) obj)[0];
                                if (i19 == 1) {
                                    C17719b.f90458u.m86435a().m86414R(EnumC17729e0.CHAT);
                                    return;
                                }
                                if (i19 == 5) {
                                    C17719b.f90458u.m86435a().m86414R(EnumC17729e0.CHAT);
                                    byte[] bArrM99168c = C21275b0.f103086a.m99168c("function_bytes", new byte[0]);
                                    C21328y0.a aVar3 = C21328y0.f103277a;
                                    bArrM99168c.getClass();
                                    if (aVar3.m99412h(bArrM99168c, 71) == 1) {
                                        C20852i.m97865d(this.f90955b, C20834e1.m97805c(), null, new y0(obj, this, null), 2, null);
                                        return;
                                    }
                                    return;
                                }
                                if (i19 == 6) {
                                    byte[] bArrM99168c2 = C21275b0.f103086a.m99168c("function_bytes", new byte[0]);
                                    C21328y0.a aVar4 = C21328y0.f103277a;
                                    bArrM99168c2.getClass();
                                    if (aVar4.m99412h(bArrM99168c2, 71) == 1) {
                                        C20852i.m97865d(this.f90955b, null, null, new z0(null), 3, null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (b10 == -31) {
                            if (obj instanceof Integer) {
                                if (C15526s.m79938b(obj, 0)) {
                                    C15836a.f84054a.m80962q(this.f90952a).mo80956h("结束语音流传输", new Object[0]);
                                    return;
                                }
                                if (C15526s.m79938b(obj, 1)) {
                                    C15836a.f84054a.m80962q(this.f90952a).mo80956h("开始语音流传输", new Object[0]);
                                    return;
                                } else if (C15526s.m79938b(obj, 2)) {
                                    C15836a.f84054a.m80962q(this.f90952a).mo80956h("语音流传输清除", new Object[0]);
                                    return;
                                } else {
                                    if (C15526s.m79938b(obj, 3)) {
                                        C15836a.f84054a.m80962q(this.f90952a).mo80956h("语音流传输失败", new Object[0]);
                                        return;
                                    }
                                    return;
                                }
                            }
                            return;
                        }
                        if (b10 == -24) {
                            if (obj instanceof Integer) {
                                C15836a.f84054a.m80962q(this.f90952a).mo80953a("AI表盘：" + obj, new Object[0]);
                                C20852i.m97865d(this.f90955b, null, null, new a1(obj, null), 3, null);
                                if (C15526s.m79938b(obj, 1)) {
                                    m86872e2();
                                    AIFunctionReturn aIFunctionReturn = (AIFunctionReturn) C21275b0.f103086a.m99172k().m63907f("ai_function_config", AIFunctionReturn.class);
                                    if (aIFunctionReturn == null || aIFunctionReturn.getProvider() != 1) {
                                        C17719b.f90458u.m86435a().m86414R(EnumC17729e0.AI_DIAL);
                                        C19531e.m93722s(C17709h.m86336c("/app/AiDialActivity").m93734v(603979776), null, null, 3, null);
                                    } else {
                                        C17719b.f90458u.m86435a().m86414R(EnumC17729e0.AI_IMAGE);
                                        C19531e.m93722s(C17709h.m86336c("/app/AiCreationActivity").m93734v(603979776), null, null, 3, null);
                                    }
                                } else {
                                    C15526s.m79938b(obj, 0);
                                }
                                C17719b.f90458u.m86435a().m86431w(((Number) obj).intValue());
                                return;
                            }
                            return;
                        }
                        if (b10 == -1 && (obj instanceof ResponseState)) {
                            C20852i.m97865d(this.f90955b, null, null, new b1(obj, null), 3, null);
                            ResponseState responseState = (ResponseState) obj;
                            byte type = responseState.getType();
                            if (type == -124) {
                                C15836a.f84054a.m80962q(this.f90952a).mo80956h("0x84 进升级模式应答：isState=" + responseState.isState(), new Object[0]);
                                if (responseState.isState() && C19545e.f98052a.m93779a()) {
                                    m86945w4();
                                    return;
                                }
                                return;
                            }
                            if (type == -117) {
                                C15836a.f84054a.m80962q(this.f90952a).mo80953a("支付绑定：" + ((int) responseState.getType()), new Object[0]);
                                return;
                            }
                            if (type == -36) {
                                C15836a.f84054a.m80962q(this.f90952a).mo80953a("发送文件的类型：" + ((int) responseState.getType()), new Object[0]);
                                C14381a.m75169c().m75171b(responseState.getType());
                                return;
                            }
                            if (type == -37) {
                                C15836a.f84054a.m80962q(this.f90952a).mo80953a("请求图片尺寸：" + ((int) responseState.getType()), new Object[0]);
                                return;
                            }
                            if (type == 76) {
                                C15836a.f84054a.m80962q(this.f90952a).mo80953a("海量表盘操作应答: operateType=" + this.f90935R0 + ", isState=" + responseState.isState(), new Object[0]);
                                C20852i.m97865d(this.f90955b, null, null, new c1(obj, null), 3, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (obj instanceof WCDeviceReqEvent) {
                        WCDeviceReqEvent wCDeviceReqEvent = (WCDeviceReqEvent) obj;
                        if (wCDeviceReqEvent.getEventType() != 12 && wCDeviceReqEvent.getEventType() != 13 && wCDeviceReqEvent.getEventType() != 14) {
                            wCDeviceReqEvent.setChatAppType(wCDeviceReqEvent.getEventType() == 15 ? this.f90967f : this.f90961d);
                            C15836a.f84054a.m80962q(this.f90952a).mo80953a("设备请求的信息：" + obj, new Object[0]);
                            if (wCDeviceReqEvent.getEventType() != 6) {
                                C14946d0.m77414x().m77425P(wCDeviceReqEvent);
                                return;
                            }
                            String userId = wCDeviceReqEvent.getUserId();
                            long msgSerNum = wCDeviceReqEvent.getMsgSerNum();
                            if (wCDeviceReqEvent.isPlaying()) {
                                C20852i.m97865d(this.f90955b, null, null, new q0(userId, msgSerNum, this, null), 3, null);
                            } else {
                                C21282d1.f103096a.m99195k();
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: p1 */
    public final InterfaceC20820b2 m86915p1(boolean z10) {
        return C20852i.m97865d(this.f90955b, null, null, new r(z10, null), 3, null);
    }

    /* JADX INFO: renamed from: p2 */
    public final InterfaceC2041k0<Integer> m86916p2() {
        return this.f91008x;
    }

    /* JADX INFO: renamed from: p3 */
    public final C2276m0 m86917p3() {
        C21275b0 c21275b0 = C21275b0.f103086a;
        double dM99169e = c21275b0.m99169e("kv_last_location_lat", 0.0d);
        double dM99169e2 = c21275b0.m99169e("kv_last_location_lon", 0.0d);
        long jM99173l = c21275b0.m99173l("kv_last_location_time", 0L);
        if ((dM99169e == 0.0d && dM99169e2 == 0.0d) || !C21281d0.f103095a.m99184a(jM99173l, System.currentTimeMillis(), 86400000L)) {
            return null;
        }
        String strM99174n = c21275b0.m99174n("kv_last_location_address", "");
        return new C2276m0(dM99169e, dM99169e2, (strM99174n == null || strM99174n.length() <= 0) ? null : strM99174n);
    }

    /* JADX INFO: renamed from: p4 */
    public final InterfaceC20820b2 m86918p4(StressReturn stressReturn) {
        return C20852i.m97865d(this.f90955b, null, null, new y2(stressReturn, null), 3, null);
    }

    /* JADX INFO: renamed from: q2 */
    public final void m86919q2() {
        this.f90982k.command_a2d_getThemeData();
    }

    /* JADX INFO: renamed from: q3 */
    public final void m86920q3() {
        if (this.f90945W0) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
        Context context = this.f90979j;
        if (context == null) {
            C15526s.m79949m(C11869f.f67397X);
            context = null;
        }
        context.registerReceiver(this.f90947X0, intentFilter);
        this.f90945W0 = true;
        C15836a.f84054a.m80962q(this.f90952a).mo80953a("已注册BT配对状态广播接收器", new Object[0]);
    }

    /* JADX INFO: renamed from: q4 */
    public final boolean m86921q4() {
        C21275b0 c21275b0 = C21275b0.f103086a;
        byte[] bArrM99161d = C21275b0.m99161d(c21275b0, "function_bytes", null, 2, null);
        if (c21275b0.m99167a("device_is_hid", false)) {
            return true;
        }
        return bArrM99161d != null && bArrM99161d.length >= 4 && C21328y0.f103277a.m99412h(bArrM99161d, 31) == 1;
    }

    /* JADX INFO: renamed from: r1 */
    public final void m86922r1(DisturbReturn disturbReturn) {
        C20852i.m97865d(this.f90955b, null, null, new s(disturbReturn, null), 3, null);
    }

    /* JADX INFO: renamed from: r2 */
    public final InterfaceC2021a0<Theme> m86923r2() {
        return this.f90910F;
    }

    /* JADX INFO: renamed from: r3 */
    public final void m86924r3(boolean z10) {
        this.f90984l.requestCameraFastConnectionPriority(z10);
    }

    /* JADX INFO: renamed from: r4 */
    public final void m86925r4() {
        this.f90982k.command_a2d_getAlarmClock();
    }

    /* JADX INFO: renamed from: s1 */
    public final void m86926s1(boolean z10) {
        C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new t(z10, this, null), 2, null);
    }

    /* JADX INFO: renamed from: s2 */
    public final InterfaceC2041k0<VideoDialInfoReturn> m86927s2() {
        return this.f91005v0;
    }

    /* JADX INFO: renamed from: s3 */
    public final void m86928s3(int i10) {
        C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new o1(i10, this, null), 2, null);
    }

    /* JADX INFO: renamed from: s4 */
    public final InterfaceC20820b2 m86929s4() {
        return C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new z2(null), 2, null);
    }

    /* JADX INFO: renamed from: t1 */
    public final boolean m86930t1(boolean z10) {
        return this.f90984l.enableCameraFastNotification(z10);
    }

    /* JADX INFO: renamed from: t2 */
    public final void m86931t2() {
        BTCommandManager.getInstance().command_a2d_video_info();
    }

    /* JADX INFO: renamed from: t3 */
    public final void m86932t3() {
        this.f90967f = 0;
        this.f90970g = -1;
        this.f90973h = -1;
        this.f90976i = false;
    }

    /* JADX INFO: renamed from: t4 */
    public final void m86933t4() {
        if (m86784F2()) {
            this.f90982k.command_a2d_requestData(2);
        }
    }

    /* JADX INFO: renamed from: u1 */
    public final void m86934u1(boolean z10) {
        C15836a.f84054a.m80962q(this.f90952a).mo80956h("进入 OTA 升级模式：置重连门控，sendCommand=" + z10, new Object[0]);
        this.f90954a1 = false;
        C19545e.f98052a.m93780b(true);
        if (z10) {
            this.f90982k.command_a2d_controlUpgrade(1);
        }
    }

    /* JADX INFO: renamed from: u2 */
    public final int m86935u2() {
        return this.f90970g;
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: u3 */
    public final void m86936u3() {
        if (m86784F2()) {
            C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new p1(null), 2, null);
        } else {
            C15836a.f84054a.m80962q(this.f90952a).mo80959n("BLE 未绑定，跳过 restartJlBluetoothConnection", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: u4 */
    public final InterfaceC20820b2 m86937u4() {
        return C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new a3(null), 2, null);
    }

    /* JADX INFO: renamed from: v1 */
    public final void m86938v1() {
        C15836a.f84054a.m80962q(this.f90952a).mo80956h("退出 OTA 升级模式：恢复自动回连", new Object[0]);
        this.f90954a1 = false;
        C19545e.f98052a.m93780b(false);
    }

    /* JADX INFO: renamed from: v2 */
    public final void m86939v2(int i10, int i11, int i12) {
        C15836a.a aVar = C15836a.f84054a;
        aVar.m80962q(this.f90952a).mo80953a("0x91 上发: type=" + i10 + " action=" + i11 + " extra=" + i12, new Object[0]);
        if (i10 == 0) {
            if (i11 == 0) {
                C20852i.m97865d(this.f90955b, null, null, new z(null), 3, null);
                return;
            } else {
                if (i11 != 1) {
                    return;
                }
                C17719b.f90458u.m86435a().m86414R(EnumC17729e0.AI_ALARM);
                C20852i.m97865d(this.f90955b, C20834e1.m97805c(), null, new y(null), 2, null);
                return;
            }
        }
        if (i10 != 4) {
            if (i10 != 5) {
                return;
            }
            C20852i.m97865d(this.f90955b, null, null, new a0(i11, this, null), 3, null);
        } else if (i11 == 1) {
            this.f90965e0.setValue(Integer.valueOf(i12));
            aVar.m80962q(this.f90952a).mo80956h("AI闹钟 mic 数据方式: " + i12 + " (0x00 数据流/0x01 块/0x02 媒体mic)", new Object[0]);
        }
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: v3 */
    public final void m86940v3() {
        int i10;
        if (!this.f90925M0 && (i10 = this.f90921K0) < this.f90923L0) {
            this.f90925M0 = true;
            this.f90921K0 = i10 + 1;
            C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new q1(null), 2, null);
        } else if (this.f90921K0 >= this.f90923L0) {
            C15836a.f84054a.m80962q(this.f90952a).mo80954b("BT配对已达最大重试次数(" + this.f90923L0 + ")，停止重试", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: v4 */
    public final InterfaceC20820b2 m86941v4(int i10) {
        return C20852i.m97865d(this.f90955b, null, null, new b3(i10, this, null), 3, null);
    }

    /* JADX INFO: renamed from: w1 */
    public final void m86942w1() {
        this.f90982k.command_a2d_findDevice();
    }

    /* JADX INFO: renamed from: w2 */
    public final Object m86943w2(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        C15836a.a aVar = C15836a.f84054a;
        aVar.m80962q(this.f90952a).mo80953a("设备请求海拔和气压值", new Object[0]);
        InterfaceC18153b interfaceC18153b = this.f90988n;
        if (interfaceC18153b == null || !interfaceC18153b.isAvailable()) {
            aVar.m80962q(this.f90952a).mo80959n("百度定位服务未启用，跳过海拔气压请求", new Object[0]);
            return C20221e0.f100007a;
        }
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        this.f90988n.requestLocation(new b0(c20876n));
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A == C2524c.m10689f() ? objM97990A : C20221e0.f100007a;
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: w3 */
    public final void m86944w3() {
        int i10;
        if (this.f90909E0 || (i10 = this.f90905C0) >= this.f90907D0) {
            return;
        }
        this.f90909E0 = true;
        this.f90905C0 = i10 + 1;
        C20852i.m97865d(C20881o0.m98017a(C20834e1.m97804b()), null, null, new r1(null), 3, null);
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: w4 */
    public final void m86945w4() {
        String strM99174n;
        if (this.f90954a1) {
            return;
        }
        this.f90954a1 = true;
        C15836a.f84054a.m80962q(this.f90952a).mo80956h("OTA 升级模式：清理主链路（HID 解绑 / 杰理通道 / 主 BLE）", new Object[0]);
        C21275b0 c21275b0 = C21275b0.f103086a;
        byte[] bArrM99168c = c21275b0.m99168c("function_bytes", new byte[0]);
        boolean z10 = bArrM99168c.length >= 4 && C21328y0.f103277a.m99412h(bArrM99168c, 31) == 1;
        boolean zM99167a = c21275b0.m99167a("device_is_hid", false);
        if ((z10 || zM99167a) && (strM99174n = c21275b0.m99174n("device_mac", "")) != null && strM99174n.length() != 0) {
            Context context = this.f90979j;
            if (context == null) {
                C15526s.m79949m(C11869f.f67397X);
                context = null;
            }
            HIDBondUtils.removePairDevice(context, strM99174n);
        }
        BluetoothDevice connectDevice = JLBluetoothHelper.getInstance().getConnectDevice();
        if (connectDevice != null) {
            JLBluetoothHelper.getInstance().disconnectDevice(connectDevice);
        }
        this.f90984l.disconnect();
    }

    /* JADX INFO: renamed from: x1 */
    public final InterfaceC2021a0<C20221e0> m86946x1() {
        return this.f90962d0;
    }

    /* JADX INFO: renamed from: x2 */
    public final void m86947x2(HRDetectReturn hRDetectReturn) {
        C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new c0(hRDetectReturn, null), 2, null);
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: x3 */
    public final void m86948x3(BluetoothDevice bluetoothDevice) {
        C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new s1(bluetoothDevice, null), 2, null);
    }

    /* JADX INFO: renamed from: x4 */
    public final void m86949x4(TempDetectReturn tempDetectReturn) {
        C20852i.m97865d(this.f90955b, null, null, new c3(tempDetectReturn, null), 3, null);
    }

    /* JADX INFO: renamed from: y1 */
    public final InterfaceC2021a0<AbstractC17731f> m86950y1() {
        return this.f90956b0;
    }

    /* JADX INFO: renamed from: y2 */
    public final InterfaceC20820b2 m86951y2(HeartRatesReturn heartRatesReturn) {
        return C20852i.m97865d(this.f90955b, null, null, new d0(heartRatesReturn, null), 3, null);
    }

    /* JADX INFO: renamed from: y3 */
    public final void m86952y3(SedentaryReturn sedentaryReturn) {
        C20852i.m97865d(this.f90955b, C20834e1.m97804b(), null, new t1(sedentaryReturn, null), 2, null);
    }

    /* JADX INFO: renamed from: y4 */
    public final InterfaceC20820b2 m86953y4(TempsReturn tempsReturn) {
        return C20852i.m97865d(this.f90955b, null, null, new d3(tempsReturn, null), 3, null);
    }

    /* JADX INFO: renamed from: z1 */
    public final InterfaceC2021a0<C20221e0> m86954z1() {
        return this.f90980j0;
    }

    /* JADX INFO: renamed from: z2 */
    public final synchronized void m86955z2(Context context) {
        try {
            context.getClass();
            int i10 = c.f91044a[this.f90929O0.ordinal()];
            if (i10 == 1) {
                C15836a.f84054a.m80962q(this.f90952a).mo80953a("AppBleManager已初始化成功，跳过重复初始化", new Object[0]);
                return;
            }
            if (i10 == 2) {
                C15836a.f84054a.m80962q(this.f90952a).mo80959n("AppBleManager正在初始化中，忽略重复调用", new Object[0]);
                return;
            }
            if (i10 == 3) {
                C15836a.f84054a.m80962q(this.f90952a).mo80956h("AppBleManager上次初始化失败，允许重试", new Object[0]);
            } else if (i10 != 4) {
                throw new C20230l();
            }
            try {
                this.f90929O0 = b.INITIALIZING;
                C15836a.a aVar = C15836a.f84054a;
                aVar.m80962q(this.f90952a).mo80956h("开始初始化AppBleManager", new Object[0]);
                this.f90979j = context;
                this.f90927N0 = C21296i0.f103125g.m99240a(context);
                this.f90984l.registerListener(this.f90978i1);
                this.f90984l.setCameraFastListener(this.f90963d1);
                InterfaceC20820b2 interfaceC20820b2 = this.f90931P0;
                if (interfaceC20820b2 != null) {
                    InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
                }
                this.f90931P0 = C20852i.m97865d(this.f90955b, null, null, new e0(null), 3, null);
                InterfaceC20820b2 interfaceC20820b3 = this.f90933Q0;
                if (interfaceC20820b3 != null) {
                    InterfaceC20820b2.a.m97774a(interfaceC20820b3, null, 1, null);
                }
                this.f90933Q0 = C20852i.m97865d(this.f90955b, null, null, new f0(null), 3, null);
                this.f90929O0 = b.SUCCESS;
                aVar.m80962q(this.f90952a).mo80956h("AppBleManager初始化成功", new Object[0]);
            } catch (Exception e10) {
                this.f90929O0 = b.FAILED;
                C15836a.f84054a.m80962q(this.f90952a).mo80955c(e10, "AppBleManager初始化失败", new Object[0]);
                throw e10;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: z3 */
    public final void m86956z3(int i10, int i11) {
        if (!m86772C2()) {
            C15836a.f84054a.m80962q(this.f90952a).mo80953a("0x91 拦截: 设备未声明支持AI闹钟, type=" + i10 + " value=" + i11, new Object[0]);
            return;
        }
        if (!m86784F2()) {
            C15836a.f84054a.m80962q(this.f90952a).mo80953a("sendAiAlarmCommand skip: not connected, type=" + i10 + " value=" + i11, new Object[0]);
            return;
        }
        this.f90982k.sendCommandData((byte) -111, new byte[]{(byte) i10, (byte) i11}, true, false);
        C15836a.f84054a.m80962q(this.f90952a).mo80953a("0x91 下发: type=" + i10 + " value=" + i11, new Object[0]);
    }

    /* JADX INFO: renamed from: z4 */
    public final void m86957z4() {
        m86875f1();
        if (m86794I2()) {
            C15836a.f84054a.m80962q(this.f90952a).mo80953a("开始支付流程绑定！", new Object[0]);
            this.f90982k.command_a2d_pay_authorize_status();
            return;
        }
        Context context = this.f90979j;
        if (context == null) {
            C15526s.m79949m(C11869f.f67397X);
            context = null;
        }
        Object systemService = context.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (connectivityManager == null) {
            C15836a.f84054a.m80962q(this.f90952a).mo80954b("支付授权：ConnectivityManager 不可用，直接下发", new Object[0]);
            this.f90982k.command_a2d_pay_authorize_status();
            return;
        }
        C15836a.f84054a.m80962q(this.f90952a).mo80959n("支付授权：当前无可用网络，挂回调等待恢复后补发", new Object[0]);
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).build();
        e3 e3Var = new e3();
        try {
            connectivityManager.registerNetworkCallback(networkRequestBuild, e3Var);
            this.f90969f1 = e3Var;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(this.f90952a).mo80955c(e10, "支付授权：注册网络回调失败，直接下发", new Object[0]);
            this.f90982k.command_a2d_pay_authorize_status();
        }
    }

    /* JADX INFO: renamed from: ql.r$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C17762r m86958a() {
            return (C17762r) C17762r.f90893l1.getValue();
        }

        /* JADX INFO: renamed from: b */
        public final int m86959b() {
            return C17762r.f90898q1;
        }

        /* JADX INFO: renamed from: c */
        public final int m86960c() {
            return C17762r.f90897p1;
        }

        /* JADX INFO: renamed from: d */
        public final int m86961d() {
            return C17762r.f90895n1;
        }

        /* JADX INFO: renamed from: e */
        public final int m86962e() {
            return C17762r.f90894m1;
        }

        /* JADX INFO: renamed from: f */
        public final int m86963f() {
            return C17762r.f90896o1;
        }

        /* JADX INFO: renamed from: g */
        public final int m86964g() {
            return C17762r.f90899r1;
        }

        public a() {
        }
    }
}
