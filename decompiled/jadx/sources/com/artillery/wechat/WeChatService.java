package com.artillery.wechat;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.Binder;
import android.os.IBinder;
import android.os.PowerManager;
import android.os.SystemClock;
import androidx.annotation.Keep;
import bo.InterfaceC2014e;
import co.C2524c;
import com.artillery.wechat.WeChatService;
import com.artillery.wechat.diagnostics.C2749c;
import com.artillery.wechat.diagnostics.C2759m;
import com.artillery.wechat.exts.AbstractC2763b;
import com.artillery.wechat.exts.SerializationExtsKt;
import com.artillery.wechat.helper.AbstractC2768a0;
import com.artillery.wechat.helper.AbstractC2778f0;
import com.artillery.wechat.helper.AbstractC2789l;
import com.artillery.wechat.helper.AbstractC2799q;
import com.artillery.wechat.helper.C2767a;
import com.artillery.wechat.helper.C2773d;
import com.artillery.wechat.helper.C2776e0;
import com.artillery.wechat.helper.C2792m0;
import com.artillery.wechat.helper.C2796o0;
import com.artillery.wechat.helper.C2809v;
import com.artillery.wechat.helper.C2811w;
import com.artillery.wechat.helper.C2813x;
import com.artillery.wechat.model.BWrapResult;
import com.artillery.wechat.model.CacheInfoResult;
import com.artillery.wechat.model.CheckOnlineLoginInfo;
import com.artillery.wechat.model.CheckQRResult;
import com.artillery.wechat.model.ErrorCode;
import com.artillery.wechat.model.LoginCheckBody;
import com.artillery.wechat.model.LoginCheckData;
import com.artillery.wechat.model.LoginCheckResult;
import com.artillery.wechat.model.LoopEvent;
import com.artillery.wechat.model.MessageSyncBody;
import com.artillery.wechat.model.MessageSyncResult;
import com.artillery.wechat.model.ProxyBody;
import com.artillery.wechat.model.ProxyResult;
import com.artillery.wechat.model.QRResult;
import com.artillery.wechat.model.QueryQRResult;
import com.artillery.wechat.model.SetProxyBody;
import com.artillery.wechat.model.UserWxInfo;
import com.artillery.wechat.model.WxAccountStatus;
import com.artillery.wechat.model.WxLoginRecord;
import com.artillery.wechat.utils.AbstractC2865b;
import com.artillery.wechat.verification.C2872d;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.zijun.baidu.location.BaiduLocationProvider;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.CancellationException;
import jp.C15114a;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15510j0;
import kotlin.jvm.internal.C15521p;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import np.AbstractC16581b;
import p314eo.AbstractC13442m;
import p382i1.C14448n;
import p409j8.C14801w;
import p508o6.C16666h;
import p614rp.C18248r0;
import p687vo.C19614g0;
import p713wo.C19779a;
import p713wo.C19781c;
import p713wo.EnumC19782d;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20234p;
import p766yo.C20847h;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class WeChatService extends Service {
    public static final String CHANNEL_ID = "WeChatServiceLifecycleChannel";
    public static final C2728a Companion = new C2728a(null);
    public static final int NOTIFICATION_ID = 2;
    private C14801w.e<String> mHearJob;
    private C14801w.e<String> mJobTakeQR;
    private C14801w.e<String> mReLoggedJob;
    private C14801w.e<String> mSyncJob;
    private PowerManager.WakeLock wakeLock;
    private WifiManager.WifiLock wifiLock;
    private final C2813x loginSessionGuard = new C2813x();
    private final BinderC2729b binder = new BinderC2729b();
    private final Random mGenerator = new Random();
    private volatile boolean cycleCheckQR = true;
    private int mCountSyncMsg = 1;

    /* JADX INFO: renamed from: com.artillery.wechat.WeChatService$b */
    public final class BinderC2729b extends Binder {
        public BinderC2729b() {
        }

        /* JADX INFO: renamed from: a */
        public final WeChatService m11753a() {
            return WeChatService.this;
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.WeChatService$c */
    public static final class C2730c extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f12979a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f12981c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ long f12982d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2730c(long j10, long j11, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12981c = j10;
            this.f12982d = j11;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((C2730c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return WeChatService.this.new C2730c(this.f12981c, this.f12982d, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12979a;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    return obj;
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C2813x c2813x = WeChatService.this.loginSessionGuard;
            long j10 = this.f12981c;
            long j11 = this.f12982d;
            this.f12979a = 1;
            Object objM12502a = c2813x.m12502a(j10, j11, this);
            return objM12502a == objM10689f ? objM10689f : objM12502a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.WeChatService$d */
    public static final class C2731d extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f12983a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f12985c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C2809v f12986d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2731d(long j10, C2809v c2809v, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12985c = j10;
            this.f12986d = c2809v;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((C2731d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return WeChatService.this.new C2731d(this.f12985c, this.f12986d, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12983a;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C2813x c2813x = WeChatService.this.loginSessionGuard;
                long j10 = this.f12985c;
                long jMin = Math.min(5000L, this.f12986d.m12450e(SystemClock.elapsedRealtime()));
                this.f12983a = 1;
                if (c2813x.m12506b(j10, jMin, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.artillery.wechat.WeChatService$e */
    public static final class C2732e extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f12987a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C2792m0 f12988b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ WeChatService f12989c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ long f12990d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C15510j0 f12991e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2732e(C2792m0 c2792m0, WeChatService weChatService, long j10, C15510j0 c15510j0, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12988b = c2792m0;
            this.f12989c = weChatService;
            this.f12990d = j10;
            this.f12991e = c15510j0;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((C2732e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new C2732e(this.f12988b, this.f12989c, this.f12990d, this.f12991e, interfaceC2014e);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12987a;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    return obj;
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C2792m0 c2792m0 = this.f12988b;
            C2813x c2813x = this.f12989c.loginSessionGuard;
            long j10 = this.f12990d;
            C2796o0 c2796o0 = (C2796o0) this.f12991e.f83335a;
            this.f12987a = 1;
            Object objM12347a = c2792m0.m12347a(c2813x, j10, c2796o0, this);
            return objM12347a == objM10689f ? objM10689f : objM12347a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.WeChatService$f */
    public /* synthetic */ class C2733f extends C15521p implements InterfaceC16556a {
        public C2733f(Object obj) {
            super(0, obj, WeChatService.class, "stopCycleCheckQR", "stopCycleCheckQR()V", 0);
        }

        /* JADX INFO: renamed from: a */
        public final void m11757a() {
            ((WeChatService) this.receiver).stopCycleCheckQR();
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ Object invoke() {
            m11757a();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.WeChatService$g */
    public /* synthetic */ class C2734g extends C15521p implements InterfaceC16556a {
        public C2734g(Object obj) {
            super(0, obj, WeChatService.class, "cancelQrRequest", "cancelQrRequest()V", 0);
        }

        /* JADX INFO: renamed from: a */
        public final void m11758a() {
            ((WeChatService) this.receiver).cancelQrRequest();
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ Object invoke() {
            m11758a();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.WeChatService$h */
    public /* synthetic */ class C2735h extends C15521p implements InterfaceC16556a {
        public C2735h(Object obj) {
            super(0, obj, WeChatService.class, "stopHeart", "stopHeart()V", 0);
        }

        /* JADX INFO: renamed from: a */
        public final void m11759a() {
            ((WeChatService) this.receiver).stopHeart();
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ Object invoke() {
            m11759a();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.WeChatService$i */
    public /* synthetic */ class C2736i extends C15521p implements InterfaceC16556a {
        public C2736i(Object obj) {
            super(0, obj, WeChatService.class, "stopMessageSync", "stopMessageSync()V", 0);
        }

        /* JADX INFO: renamed from: a */
        public final void m11760a() {
            ((WeChatService) this.receiver).stopMessageSync();
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ Object invoke() {
            m11760a();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.WeChatService$j */
    public /* synthetic */ class C2737j extends C15521p implements InterfaceC16556a {
        public C2737j(Object obj) {
            super(0, obj, WeChatService.class, "resetCount", "resetCount()V", 0);
        }

        /* JADX INFO: renamed from: a */
        public final void m11761a() {
            ((WeChatService) this.receiver).resetCount();
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ Object invoke() {
            m11761a();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.WeChatService$k */
    public /* synthetic */ class C2738k extends C15521p implements InterfaceC16556a {
        public C2738k(Object obj) {
            super(0, obj, C2872d.class, "finishLogin", "finishLogin()V", 0);
        }

        /* JADX INFO: renamed from: a */
        public final void m11762a() {
            ((C2872d) this.receiver).m12602e();
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ Object invoke() {
            m11762a();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.WeChatService$n */
    public static final class C2741n extends C14801w.e {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f12999b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ProxyResult f13000c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC16567l f13001d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC16567l f13002e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f13003f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC16567l f13004g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ InterfaceC16556a f13005h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C2749c f13006i;

        public C2741n(long j10, ProxyResult proxyResult, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC16556a interfaceC16556a, InterfaceC16567l interfaceC16567l3, InterfaceC16556a interfaceC16556a2, C2749c c2749c) {
            this.f12999b = j10;
            this.f13000c = proxyResult;
            this.f13001d = interfaceC16567l;
            this.f13002e = interfaceC16567l2;
            this.f13003f = interfaceC16556a;
            this.f13004g = interfaceC16567l3;
            this.f13005h = interfaceC16556a2;
            this.f13006i = c2749c;
        }

        /* JADX INFO: renamed from: a */
        public static final C20221e0 m11763a(C2749c c2749c, Exception exc, InterfaceC16567l interfaceC16567l) {
            Integer numValueOf = Integer.valueOf(ErrorCode.ERROR_CODE_QR_FAIL_9104);
            if (c2749c != null) {
                C2749c.m11874a(c2749c, exc, null, 2, null);
            }
            if (c2749c != null) {
                C2749c.m11872a(c2749c, numValueOf, "登录流程失败", (String) null, 4, (Object) null);
            }
            interfaceC16567l.invoke(numValueOf);
            return C20221e0.f100007a;
        }

        @Override // p409j8.C14801w.f
        public String doInBackground() {
            try {
                WeChatService.this.loopStartQueryQR(this.f12999b, this.f13000c, this.f13001d, this.f13002e, this.f13003f, this.f13004g, this.f13005h, this.f13006i);
                return null;
            } catch (Exception e10) {
                C2813x c2813x = WeChatService.this.loginSessionGuard;
                long j10 = this.f12999b;
                final C2749c c2749c = this.f13006i;
                final InterfaceC16567l interfaceC16567l = this.f13004g;
                c2813x.m12504a(j10, new InterfaceC16556a() { // from class: f8.h0
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return WeChatService.C2741n.m11763a(c2749c, e10, interfaceC16567l);
                    }
                });
                return null;
            }
        }

        @Override // p409j8.C14801w.f
        public void onSuccess(String str) {
            AbstractC2763b.m11968a("Ws 二维码任务结束", null, 1, null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.WeChatService$o */
    public static final class C2742o extends C14801w.e {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f13007a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ProxyResult f13008b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ WeChatService f13009c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ long f13010d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC16567l f13011e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f13012f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC16567l f13013g;

        public C2742o(String str, ProxyResult proxyResult, WeChatService weChatService, long j10, InterfaceC16567l interfaceC16567l, InterfaceC16556a interfaceC16556a, InterfaceC16567l interfaceC16567l2) {
            this.f13007a = str;
            this.f13008b = proxyResult;
            this.f13009c = weChatService;
            this.f13010d = j10;
            this.f13011e = interfaceC16567l;
            this.f13012f = interfaceC16556a;
            this.f13013g = interfaceC16567l2;
        }

        @Override // p409j8.C14801w.f
        public String doInBackground() throws InterruptedException {
            CheckQRResult checkQRResult;
            Integer wechatUserRemote;
            ProxyResult proxyResultM12394i = AbstractC2799q.m12394i();
            String strM12091a = (proxyResultM12394i == null || (wechatUserRemote = proxyResultM12394i.getWechatUserRemote()) == null || wechatUserRemote.intValue() != 1) ? C2773d.f13165r.m12168a().m12091a(new SetProxyBody(new ProxyBody(this.f13008b.getFrpProxyIp(), this.f13008b.getFrpPluginPasswd(), this.f13008b.getFrpPluginUser()), this.f13007a)) : C2773d.f13165r.m12168a().m12091a(new SetProxyBody(new ProxyBody(proxyResultM12394i.getWechatProxyHost(), proxyResultM12394i.getWechatProxyPassword(), proxyResultM12394i.getWechatProxyUser()), this.f13007a));
            if (!isCanceled() && this.f13009c.loginSessionGuard.m12507b(this.f13010d) && this.f13009c.hasCachedIdentity()) {
                AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
                defaultJson.m83166d();
                if (((BWrapResult) defaultJson.m83163a(BWrapResult.Companion.serializer(), strM12091a)).isSucceed(1)) {
                    AbstractC2763b.m11968a("Ws startReLogged 开始二次登入", null, 1, null);
                    int i10 = 1;
                    while (4 > i10) {
                        String strM12154h = C2773d.f13165r.m12168a().m12154h(this.f13007a);
                        if (isCanceled() || !this.f13009c.loginSessionGuard.m12507b(this.f13010d) || !this.f13009c.hasCachedIdentity()) {
                            break;
                        }
                        AbstractC2763b.m11968a("Ws startReLogged =>" + strM12154h, null, 1, null);
                        try {
                            AbstractC16581b defaultJson2 = SerializationExtsKt.getDefaultJson();
                            defaultJson2.m83166d();
                            checkQRResult = (CheckQRResult) defaultJson2.m83163a(CheckQRResult.Companion.serializer(), strM12154h);
                        } catch (Exception e10) {
                            AbstractC2763b.m11968a("Ws 发生错误: " + strM12154h, null, 1, null);
                            e10.printStackTrace();
                            checkQRResult = null;
                        }
                        i10++;
                        AbstractC2763b.m11968a("Ws index = " + i10 + ", maxCount = 4", null, 1, null);
                        if ((checkQRResult != null && checkQRResult.isSucceedByCode()) || i10 == 4) {
                            if (checkQRResult != null) {
                                if (checkQRResult.isSucceedByCode() && checkQRResult.isSucceedByAcctSectResp()) {
                                    String strM12152g = C2773d.f13165r.m12168a().m12152g(this.f13007a);
                                    if (isCanceled() || !this.f13009c.loginSessionGuard.m12507b(this.f13010d) || !this.f13009c.hasCachedIdentity()) {
                                        return null;
                                    }
                                    AbstractC16581b defaultJson3 = SerializationExtsKt.getDefaultJson();
                                    defaultJson3.m83166d();
                                    CacheInfoResult cacheInfoResult = (CacheInfoResult) defaultJson3.m83163a(CacheInfoResult.Companion.serializer(), strM12152g);
                                    InterfaceC16567l interfaceC16567l = this.f13013g;
                                    try {
                                        if (cacheInfoResult.isNickNameOrHeadUrlNotEmptyByData()) {
                                            UserWxInfo userWxInfoConveryData2UserWxUser = cacheInfoResult.converyData2UserWxUser();
                                            AbstractC16581b defaultJson4 = SerializationExtsKt.getDefaultJson();
                                            defaultJson4.m83166d();
                                            interfaceC16567l.invoke(defaultJson4.m83164b(C15114a.m78173t(UserWxInfo.Companion.serializer()), userWxInfoConveryData2UserWxUser));
                                        }
                                    } catch (Exception e11) {
                                        e11.printStackTrace();
                                    }
                                    C2767a.f13136a.m11994a(WxAccountStatus.ONLINE);
                                    this.f13012f.invoke();
                                    break;
                                }
                                this.f13011e.invoke(3);
                            } else {
                                this.f13011e.invoke(4);
                                break;
                            }
                        } else {
                            Thread.sleep(C19779a.m94350r(C19781c.m94383s(2, EnumC19782d.SECONDS)));
                        }
                    }
                } else {
                    this.f13011e.invoke(5);
                }
            }
            return null;
        }

        @Override // p409j8.C14801w.f
        public void onSuccess(String str) {
            AbstractC2763b.m11968a("Ws startReLogged onSuccess", null, 1, null);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m11737a(WeChatService weChatService, long j10) {
        return weChatService.loginSessionGuard.m12507b(j10);
    }

    private final void addCount(int i10) {
        this.mCountSyncMsg += i10;
    }

    public static /* synthetic */ void addCount$default(WeChatService weChatService, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 1;
        }
        weChatService.addCount(i10);
    }

    /* JADX INFO: renamed from: b */
    public static C20221e0 m11738b(final C2749c c2749c, QueryQRResult queryQRResult, final InterfaceC16567l interfaceC16567l, final WeChatService weChatService, final long j10, final ProxyResult proxyResult, final InterfaceC16567l interfaceC16567l2, final InterfaceC16556a interfaceC16556a, final InterfaceC16567l interfaceC16567l3, final InterfaceC16556a interfaceC16556a2) {
        if (c2749c != null) {
            c2749c.m11887b(queryQRResult.queryAppId());
        }
        String strQueryAppId = queryQRResult.queryAppId();
        if (strQueryAppId.length() <= 0) {
            strQueryAppId = null;
        }
        if (strQueryAppId != null) {
            AbstractC2799q.m12391g(strQueryAppId);
        }
        try {
            QRResult qRResultTransformQRResult = queryQRResult.transformQRResult();
            AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
            defaultJson.m83166d();
            interfaceC16567l.invoke(defaultJson.m83164b(C15114a.m78173t(QRResult.Companion.serializer()), qRResultTransformQRResult));
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (!weChatService.loginSessionGuard.m12507b(j10)) {
            return C20221e0.f100007a;
        }
        C2872d.f13555a.m12595a(new InterfaceC16556a() { // from class: f8.y
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return WeChatService.m11752p(this.f76168a, j10, c2749c, proxyResult, interfaceC16567l, interfaceC16567l2, interfaceC16556a, interfaceC16567l3, interfaceC16556a2);
            }
        });
        weChatService.startCycleCheckQR();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: c */
    public static C20221e0 m11739c() {
        C2773d.f13165r.m12168a().m12158l();
        return C20221e0.f100007a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelQrRequest() {
        C2767a c2767a = C2767a.f13136a;
        synchronized (c2767a.m12000d()) {
            c2767a.m12003g();
            this.loginSessionGuard.m12508c();
            C14801w.m76705d(this.mJobTakeQR);
            this.mJobTakeQR = null;
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    private final Notification createNotification() {
        createNotificationChannel();
        Notification notificationM75453b = new C14448n.e(this, CHANNEL_ID).m75460j("服务运行中").m75459i("正在保持微信消息连接").m75471u(C2726R.drawable.outline_electrical_services_24).m75469s(-1).m75453b();
        notificationM75453b.getClass();
        return notificationM75453b;
    }

    private final void createNotificationChannel() {
        NotificationChannel notificationChannel = new NotificationChannel(CHANNEL_ID, "Foreground Service Channel", 2);
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        if (notificationManager != null) {
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }

    /* JADX INFO: renamed from: d */
    public static C20221e0 m11740d(WeChatService weChatService) {
        C14801w.m76705d(weChatService.mReLoggedJob);
        weChatService.mReLoggedJob = null;
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: e */
    public static C20221e0 m11741e(WeChatService weChatService, C2749c c2749c, InterfaceC16567l interfaceC16567l) {
        Integer numValueOf = Integer.valueOf(ErrorCode.ERROR_CODE_QR_FAIL_9104);
        weChatService.stopCycleCheckQR();
        C2872d.f13555a.m12602e();
        if (c2749c != null) {
            C2749c.m11872a(c2749c, numValueOf, "登录流程失败", (String) null, 4, (Object) null);
        }
        interfaceC16567l.invoke(numValueOf);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: f */
    public static C20221e0 m11742f(String str, C2776e0 c2776e0, WeChatService weChatService, C2749c c2749c, InterfaceC16556a interfaceC16556a, long j10, InterfaceC16567l interfaceC16567l) {
        Object next;
        WxLoginRecord wxLoginRecord;
        WxLoginRecord wxLoginRecord2;
        AbstractC2799q.m12387e(str);
        UserWxInfo userWxInfoM12237a = AbstractC2778f0.m12237a(str, c2776e0.m12229a());
        String strM12398k = AbstractC2799q.m12398k(str);
        if (strM12398k.length() == 0) {
            strM12398k = AbstractC2799q.m12396j();
        }
        Iterator it = AbstractC2799q.m12388f().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            wxLoginRecord2 = (WxLoginRecord) next;
            if (C15526s.m79938b(wxLoginRecord2.appId, str)) {
                break;
            }
        } while (!C15526s.m79938b(wxLoginRecord2.wxid, strM12398k));
        WxLoginRecord wxLoginRecord3 = (WxLoginRecord) next;
        if (!C19614g0.m93923o0(strM12398k)) {
            AbstractC2799q.m12395i(strM12398k);
            AbstractC2799q.m12375a(str, strM12398k);
            if (wxLoginRecord3 == null || (wxLoginRecord = WxLoginRecord.copy$default(wxLoginRecord3, null, null, null, null, true, 15, null)) == null) {
                wxLoginRecord = new WxLoginRecord(strM12398k, str, (String) null, (String) null, true, 12, (C15509j) null);
            }
            AbstractC2799q.m12374a(wxLoginRecord);
        }
        weChatService.stopCycleCheckQR();
        try {
            C2767a c2767a = C2767a.f13136a;
            c2767a.m11994a(WxAccountStatus.ONLINE);
            if (c2749c != null) {
                c2749c.m11889c();
            }
            C2767a.b bVarM11998b = c2767a.m11998b();
            interfaceC16556a.invoke();
            if (C2767a.m11991a(c2767a, bVarM11998b, false, 2, null) && userWxInfoM12237a != null && !userWxInfoM12237a.isEmpty()) {
                try {
                    AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
                    defaultJson.m83166d();
                    interfaceC16567l.invoke(defaultJson.m83164b(C15114a.m78173t(UserWxInfo.Companion.serializer()), userWxInfoM12237a));
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                if (weChatService.loginSessionGuard.m12507b(j10)) {
                    weChatService.startMessageSync(new MessageSyncBody(str, (Integer) null, (String) null, 6, (C15509j) null), j10);
                    weChatService.loadContactsAfterLogin();
                    weChatService.startHeart(j10);
                    weChatService.startAutoHeart();
                }
            } else if (weChatService.loginSessionGuard.m12507b(j10) && C2767a.m11991a(C2767a.f13136a, bVarM11998b, false, 2, null)) {
                weChatService.startMessageSync(new MessageSyncBody(str, (Integer) null, (String) null, 6, (C15509j) null), j10);
                weChatService.loadContactsAfterLogin();
                weChatService.startHeart(j10);
                weChatService.startAutoHeart();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: g */
    public static C20221e0 m11743g(boolean z10, CheckOnlineLoginInfo checkOnlineLoginInfo, LoginCheckResult loginCheckResult, String str, WeChatService weChatService, C2749c c2749c, InterfaceC16556a interfaceC16556a, long j10, InterfaceC16567l interfaceC16567l) {
        String strQueryUserName;
        UserWxInfo userWxInfo;
        if (z10) {
            strQueryUserName = checkOnlineLoginInfo != null ? checkOnlineLoginInfo.getWxid() : null;
            if (strQueryUserName == null) {
                strQueryUserName = "";
            }
        } else {
            strQueryUserName = loginCheckResult.queryUserName();
        }
        String strM12368a = AbstractC2799q.m12368a(strQueryUserName, AbstractC2799q.m12398k(str), z10 ? "" : AbstractC2799q.m12396j());
        if (z10) {
            AbstractC2799q.m12387e(str);
        } else {
            AbstractC2799q.m12385d(str);
        }
        AbstractC2799q.m12395i(strM12368a);
        AbstractC2799q.m12375a(str, strM12368a);
        if (!z10) {
            userWxInfo = loginCheckResult.toUserWxInfo();
        } else if (checkOnlineLoginInfo == null || (userWxInfo = checkOnlineLoginInfo.toUserWxInfo$WeChat_release()) == null) {
            userWxInfo = new UserWxInfo((String) null, (String) null, 3, (C15509j) null);
        }
        UserWxInfo userWxInfoM12238a = AbstractC2778f0.m12238a(str, strM12368a, userWxInfo);
        C2767a c2767a = C2767a.f13136a;
        C2767a.b bVarM11998b = c2767a.m11998b();
        AbstractC2763b.m11968a("Ws 登入成功", null, 1, null);
        C2872d.f13555a.m12602e();
        weChatService.stopCycleCheckQR();
        try {
            c2767a.m11994a(WxAccountStatus.ONLINE);
            if (c2749c != null) {
                c2749c.m11889c();
            }
            interfaceC16556a.invoke();
            if (weChatService.loginSessionGuard.m12507b(j10)) {
                weChatService.startMessageSync(new MessageSyncBody(str, (Integer) null, (String) null, 6, (C15509j) null), j10);
                weChatService.loadContactsAfterLogin();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        try {
            if (C2767a.m11991a(C2767a.f13136a, bVarM11998b, false, 2, null) && !userWxInfoM12238a.isEmpty()) {
                AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
                defaultJson.m83166d();
                interfaceC16567l.invoke(defaultJson.m83164b(C15114a.m78173t(UserWxInfo.Companion.serializer()), userWxInfoM12238a));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: h */
    public static C20221e0 m11744h(Throwable th2) {
        th2.getClass();
        AbstractC2763b.m11968a("Ws 登录成功后拉取通讯录失败: " + th2.getMessage(), null, 1, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasCachedIdentity() {
        return AbstractC2799q.m12386e().length() > 0 || AbstractC2799q.m12396j().length() > 0;
    }

    /* JADX INFO: renamed from: i */
    public static C20221e0 m11745i(C2749c c2749c, WeChatService weChatService, ProxyResult proxyResult, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC16556a interfaceC16556a, InterfaceC16567l interfaceC16567l3, InterfaceC16556a interfaceC16556a2) {
        if (C2773d.f13165r.m12168a().m12157j()) {
            return C20221e0.f100007a;
        }
        if (c2749c != null) {
            c2749c.m11875a();
        }
        AbstractC2763b.m11968a("Ws 手动关闭滑块验证，重新获取二维码", null, 1, null);
        startQueryQR$default(weChatService, proxyResult, interfaceC16567l, interfaceC16567l2, interfaceC16556a, interfaceC16567l3, interfaceC16556a2, null, 64, null);
        return C20221e0.f100007a;
    }

    private final boolean isSyncFailGreaterThanMax(int i10) {
        return this.mCountSyncMsg > i10;
    }

    public static /* synthetic */ boolean isSyncFailGreaterThanMax$default(WeChatService weChatService, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 10;
        }
        return weChatService.isSyncFailGreaterThanMax(i10);
    }

    /* JADX INFO: renamed from: j */
    public static C20221e0 m11746j(final WeChatService weChatService, final long j10, final String str, final C2776e0 c2776e0, final C2749c c2749c, final InterfaceC16556a interfaceC16556a, final InterfaceC16567l interfaceC16567l) {
        weChatService.loginSessionGuard.m12504a(j10, new InterfaceC16556a() { // from class: f8.v
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return WeChatService.m11742f(str, c2776e0, weChatService, c2749c, interfaceC16556a, j10, interfaceC16567l);
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: k */
    public static C20221e0 m11747k(WeChatService weChatService, long j10, C2809v c2809v, C2749c c2749c, InterfaceC16567l interfaceC16567l) {
        Integer numValueOf = Integer.valueOf(ErrorCode.ERROR_CODE_LOGIN_UNCONFIRMED);
        weChatService.stopCycleCheckQR();
        C2872d.f13555a.m12602e();
        AbstractC2763b.m11968a("[LoginPoll] session=" + j10 + " 核实达到上限 unknownRounds=" + c2809v.m12443a() + "，结束本轮，允许重试", null, 1, null);
        if (c2749c != null) {
            C2749c.m11872a(c2749c, numValueOf, "登录结果暂无法确认，请重试", (String) null, 4, (Object) null);
        }
        interfaceC16567l.invoke(numValueOf);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: l */
    public static C20221e0 m11748l(String str) {
        str.getClass();
        AbstractC2763b.m11968a("Ws 登录成功后通讯录拉取完成: " + str.length() + " bytes", null, 1, null);
        return C20221e0.f100007a;
    }

    private final void loadContactsAfterLogin() {
        C2773d.f13165r.m12168a().m12137b(new InterfaceC16567l() { // from class: f8.z
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return WeChatService.m11744h((Throwable) obj);
            }
        }, new InterfaceC16567l() { // from class: f8.a0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return WeChatService.m11748l((String) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:100:0x021d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0220  */
    /* JADX WARN: Code duplicated, block: B:103:0x0225  */
    /* JADX WARN: Code duplicated, block: B:105:0x0228  */
    /* JADX WARN: Code duplicated, block: B:109:0x0231  */
    /* JADX WARN: Code duplicated, block: B:112:0x0238  */
    /* JADX WARN: Code duplicated, block: B:117:0x0245  */
    /* JADX WARN: Code duplicated, block: B:119:0x024a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:122:0x0260  */
    /* JADX WARN: Code duplicated, block: B:124:0x0266  */
    /* JADX WARN: Code duplicated, block: B:125:0x026b  */
    /* JADX WARN: Code duplicated, block: B:127:0x026e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0277  */
    /* JADX WARN: Code duplicated, block: B:130:0x027a  */
    /* JADX WARN: Code duplicated, block: B:131:0x0289  */
    /* JADX WARN: Code duplicated, block: B:133:0x028e  */
    /* JADX WARN: Code duplicated, block: B:134:0x0299  */
    /* JADX WARN: Code duplicated, block: B:136:0x029c  */
    /* JADX WARN: Code duplicated, block: B:138:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:141:0x0308  */
    /* JADX WARN: Code duplicated, block: B:142:0x030f  */
    /* JADX WARN: Code duplicated, block: B:144:0x0313  */
    /* JADX WARN: Code duplicated, block: B:147:0x031b  */
    /* JADX WARN: Code duplicated, block: B:149:0x031e  */
    /* JADX WARN: Code duplicated, block: B:152:0x032a  */
    /* JADX WARN: Code duplicated, block: B:154:0x032d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:158:0x0349  */
    /* JADX WARN: Code duplicated, block: B:160:0x034f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:166:0x0361  */
    /* JADX WARN: Code duplicated, block: B:168:0x0364  */
    /* JADX WARN: Code duplicated, block: B:169:0x0366 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:174:0x0375  */
    /* JADX WARN: Code duplicated, block: B:175:0x037a  */
    /* JADX WARN: Code duplicated, block: B:177:0x037d  */
    /* JADX WARN: Code duplicated, block: B:178:0x039b  */
    /* JADX WARN: Code duplicated, block: B:179:0x039d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:184:0x03be  */
    /* JADX WARN: Code duplicated, block: B:186:0x03d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:189:0x03de  */
    /* JADX WARN: Code duplicated, block: B:191:0x03e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:196:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:198:0x03ee A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:201:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:204:0x040e  */
    /* JADX WARN: Code duplicated, block: B:213:0x0453  */
    /* JADX WARN: Code duplicated, block: B:217:0x0464  */
    /* JADX WARN: Code duplicated, block: B:219:0x0468  */
    /* JADX WARN: Code duplicated, block: B:222:0x0473  */
    /* JADX WARN: Code duplicated, block: B:224:0x0476  */
    /* JADX WARN: Code duplicated, block: B:225:0x047b  */
    /* JADX WARN: Code duplicated, block: B:227:0x047e  */
    /* JADX WARN: Code duplicated, block: B:228:0x0484  */
    /* JADX WARN: Code duplicated, block: B:231:0x048d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:233:0x0491  */
    /* JADX WARN: Code duplicated, block: B:235:0x0494  */
    /* JADX WARN: Code duplicated, block: B:237:0x04af  */
    /* JADX WARN: Code duplicated, block: B:240:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:243:0x04c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:247:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:249:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:250:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:256:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:261:0x0508  */
    /* JADX WARN: Code duplicated, block: B:274:0x0577 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:275:0x0579 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:278:0x0580  */
    /* JADX WARN: Code duplicated, block: B:280:0x05aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:281:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:282:0x05af  */
    /* JADX WARN: Code duplicated, block: B:283:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:286:0x05bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:287:0x05be  */
    /* JADX WARN: Code duplicated, block: B:288:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:290:0x05d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:293:0x05e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:294:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:296:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:301:0x061c  */
    /* JADX WARN: Code duplicated, block: B:304:0x062b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:305:0x062d  */
    /* JADX WARN: Code duplicated, block: B:316:0x0655  */
    /* JADX WARN: Code duplicated, block: B:321:0x0681  */
    /* JADX WARN: Code duplicated, block: B:325:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:328:0x06c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:329:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:331:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:332:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:336:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:339:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:340:0x070a  */
    /* JADX WARN: Code duplicated, block: B:342:0x0712  */
    /* JADX WARN: Code duplicated, block: B:343:0x0721  */
    /* JADX WARN: Code duplicated, block: B:345:0x0729  */
    /* JADX WARN: Code duplicated, block: B:348:0x0732  */
    /* JADX WARN: Code duplicated, block: B:349:0x073b  */
    /* JADX WARN: Code duplicated, block: B:355:0x01b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:0x073f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:0x0740 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x0461 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:0x056d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:374:0x04dc A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:377:0x0506 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:379:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:380:0x06f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:381:0x0740 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:383:0x055f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:395:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0102  */
    /* JADX WARN: Code duplicated, block: B:48:0x013e A[Catch: Exception -> 0x0147, TRY_LEAVE, TryCatch #2 {Exception -> 0x0147, blocks: (B:46:0x012e, B:48:0x013e), top: B:357:0x012e }] */
    /* JADX WARN: Code duplicated, block: B:73:0x017c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x017e  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:88:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:95:0x0211  */
    /* JADX WARN: Code duplicated, block: B:97:0x0214  */
    /* JADX WARN: Instruction removed from duplicated block: B:177:0x037d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:184:0x03be, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:235:0x0494, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:278:0x0580, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private final void loopCheckQR(long j10, ProxyResult proxyResult, QueryQRResult queryQRResult, C2796o0 c2796o0, InterfaceC16567l<? super String, C20221e0> interfaceC16567l, final InterfaceC16567l<? super String, C20221e0> interfaceC16567l2, final InterfaceC16556a<C20221e0> interfaceC16556a, InterfaceC16567l<? super Integer, C20221e0> interfaceC16567l3, InterfaceC16556a<C20221e0> interfaceC16556a2, C2749c c2749c) throws Exception {
        C2809v c2809v;
        boolean z10;
        boolean z11;
        long j11;
        boolean z12;
        boolean z13;
        boolean zM12603g;
        boolean z14;
        boolean z15;
        long j12;
        Long l10;
        String strM12089a;
        LoginCheckResult loginCheckResult;
        boolean z16;
        boolean z17;
        String strSliderUrl;
        boolean z18;
        LoginCheckResult loginCheckResult2;
        boolean z19;
        Integer numResultCode;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Long lExpiredTimeSeconds;
        long jElapsedRealtime;
        Long lExpiredTimeSeconds2;
        boolean z20;
        boolean z21;
        long j13;
        C2796o0 c2796o1;
        boolean z22;
        T t10;
        boolean z23;
        boolean z24;
        boolean z25;
        C2767a c2767a;
        C2767a.b bVarM11998b;
        boolean z26;
        C2749c c2749c2;
        C2776e0 c2776e0M12129b;
        C2796o0 c2796o2;
        boolean z27;
        Boolean boolM12230b;
        CheckOnlineLoginInfo checkOnlineLoginInfoM12229a;
        final boolean zM79938b;
        boolean z28;
        boolean z29;
        long j14;
        final InterfaceC16567l<? super Integer, C20221e0> interfaceC16567l4;
        C2809v c2809v2;
        WeChatService weChatService;
        final LoginCheckResult loginCheckResult3;
        String strQueryAppId;
        C2813x c2813x;
        InterfaceC16556a interfaceC16556a3;
        final C2749c c2749c3;
        Object obj;
        C2809v c2809v3;
        C2809v c2809v4;
        C2796o0 c2796o0M12357a;
        String strQueryAppId2;
        WeChatService weChatService2 = this;
        long j15 = j10;
        String str = " result=unknown";
        C15510j0 c15510j0 = new C15510j0();
        c15510j0.f83335a = c2796o0;
        C2809v c2809v5 = new C2809v();
        C2792m0 c2792m0 = new C2792m0();
        boolean z30 = false;
        while (weChatService2.loginSessionGuard.m12507b(j15) && weChatService2.cycleCheckQR) {
            if (!z30 && c2792m0.m12348a()) {
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                long j16 = j15;
                WeChatService weChatService3 = weChatService2;
                C2792m0 c2792m1 = c2792m0;
                C2732e c2732e = new C2732e(c2792m1, weChatService3, j16, c15510j0, null);
                c2792m0 = c2792m1;
                j15 = j16;
                c15510j0 = c15510j0;
                boolean zBooleanValue = ((Boolean) C20847h.m97847b(null, c2732e, 1, null)).booleanValue();
                if (weChatService3.loginSessionGuard.m12507b(j15)) {
                    if (!weChatService3.cycleCheckQR) {
                        return;
                    }
                    if (!zBooleanValue) {
                        AbstractC2763b.m11968a("[LoginPoll] session=" + j15 + " 等待联网达到上限", null, 1, null);
                        loopCheckQR$finishUnconfirmed(weChatService3, j15, queryQRResult, c2809v5, c2749c, interfaceC16567l3);
                        return;
                    }
                    c2809v = c2809v5;
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                    boolean zM12358a = ((C2796o0) c15510j0.f83335a).m12358a(jElapsedRealtime3);
                    if (!zM12358a) {
                        c2809v.m12447b(jElapsedRealtime3 - jElapsedRealtime2);
                    }
                    AbstractC2763b.m11968a("[LoginPoll] session=" + j15 + " 网络恢复，核实原二维码 extraCheck=" + zM12358a, null, 1, null);
                    z10 = zM12358a;
                    z11 = true;
                }
                return;
            }
            c15510j0 = c15510j0;
            c2809v = c2809v5;
            z10 = z30;
            z11 = false;
            long jElapsedRealtime4 = SystemClock.elapsedRealtime();
            if (!z10 && c2809v.m12448c(jElapsedRealtime4)) {
                loopCheckQR$finishUnconfirmed(this, j15, queryQRResult, c2809v, c2749c, interfaceC16567l3);
                return;
            }
            c2792m0 = c2792m0;
            C2809v c2809v6 = c2809v;
            long jM12501a = this.loginSessionGuard.m12501a(j15);
            Long lValueOf = z10 ? Long.valueOf(jElapsedRealtime4) : null;
            try {
                try {
                    try {
                        try {
                            if (z10) {
                                j11 = jElapsedRealtime4;
                            } else {
                                j11 = jElapsedRealtime4;
                                if (!((C2796o0) c15510j0.f83335a).m12358a(j11)) {
                                    z12 = false;
                                }
                                if (z12) {
                                    c2809v6.m12445a(j11);
                                }
                                z13 = z12;
                                AbstractC2763b.m11968a("[LoginPoll] session=" + j15 + " request=checkLogin finalCheck=" + z12 + " extraCheck=" + z10, null, 1, null);
                                zM12603g = C2872d.f13555a.m12603g();
                                C2773d c2773dM12168a = C2773d.f13165r.m12168a();
                                strQueryAppId2 = queryQRResult.queryAppId();
                                if (strQueryAppId2.length() == 0) {
                                    strQueryAppId2 = AbstractC2799q.m12386e();
                                }
                                String str2 = strQueryAppId2;
                                z14 = z10;
                                z15 = z11;
                                j12 = j11;
                                l10 = lValueOf;
                                strM12089a = c2773dM12168a.m12089a(new LoginCheckBody(str2, queryQRResult.queryUUID(), zM12603g, ""), c2749c, c2809v6.m12444a(SystemClock.elapsedRealtime(), l10));
                                if (!this.loginSessionGuard.m12507b(j15)) {
                                    return;
                                }
                                if (strM12089a == null) {
                                    loginCheckResult = null;
                                } else {
                                    try {
                                        AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
                                        defaultJson.m83166d();
                                        loginCheckResult = (LoginCheckResult) defaultJson.m83163a(LoginCheckResult.Companion.serializer(), strM12089a);
                                    } catch (Exception e10) {
                                        if (c2749c != null) {
                                            c2749c.m11884a(e10, "PARSE");
                                            C20221e0 c20221e0 = C20221e0.f100007a;
                                        }
                                        AbstractC2763b.m11968a("[LoginPoll] session=" + j15 + " parseFailed=" + e10.getClass().getSimpleName() + str, null, 1, null);
                                        loginCheckResult = null;
                                    }
                                }
                                if (loginCheckResult == null && loginCheckResult.shouldAcceptLoginResponse() && (loginCheckResult.isCanceled() || loginCheckResult.hasLoginInfo())) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                if (loginCheckResult == null && loginCheckResult.requiresSliderVerification(zM12603g)) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                if (loginCheckResult != null) {
                                    strSliderUrl = loginCheckResult.sliderUrl();
                                } else {
                                    strSliderUrl = null;
                                }
                                if (strSliderUrl != null || C19614g0.m93923o0(strSliderUrl)) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                                loginCheckResult2 = loginCheckResult;
                                boolean z31 = !z18;
                                if (loginCheckResult2 == null && (loginCheckResult2.shouldAcceptLoginResponse() || z17)) {
                                    z19 = false;
                                } else {
                                    z19 = true;
                                }
                                if (!z19 && loginCheckResult2 != null && c2749c != null) {
                                    c2749c.m11877a(loginCheckResult2.resultCode(), loginCheckResult2.getMsg());
                                    C20221e0 c20221e1 = C20221e0.f100007a;
                                }
                                if (loginCheckResult2 != null) {
                                    numResultCode = loginCheckResult2.resultCode();
                                } else {
                                    numResultCode = null;
                                }
                                if (loginCheckResult2 != null) {
                                    boolValueOf = Boolean.valueOf(loginCheckResult2.isScanning());
                                } else {
                                    boolValueOf = null;
                                }
                                if (loginCheckResult2 != null) {
                                    boolValueOf2 = Boolean.valueOf(loginCheckResult2.isCanceled());
                                } else {
                                    boolValueOf2 = null;
                                }
                                if (loginCheckResult2 != null) {
                                    boolValueOf3 = Boolean.valueOf(loginCheckResult2.hasLoginInfo());
                                } else {
                                    boolValueOf3 = null;
                                }
                                if (loginCheckResult2 != null) {
                                    lExpiredTimeSeconds = loginCheckResult2.expiredTimeSeconds();
                                } else {
                                    lExpiredTimeSeconds = null;
                                }
                                StringBuilder sb2 = new StringBuilder("[LoginPoll] session=");
                                sb2.append(j15);
                                Long l11 = l10;
                                sb2.append(" resultCode=");
                                sb2.append(numResultCode);
                                sb2.append(" scanned=");
                                sb2.append(boolValueOf);
                                sb2.append(" canceled=");
                                sb2.append(boolValueOf2);
                                sb2.append(" loginInfo=");
                                sb2.append(boolValueOf3);
                                sb2.append(" slider=");
                                sb2.append(z17);
                                sb2.append(" hasSliderUrl=");
                                sb2.append(z31);
                                sb2.append(" autoSliding=");
                                sb2.append(zM12603g);
                                sb2.append(" remainingSeconds=");
                                sb2.append(lExpiredTimeSeconds);
                                sb2.append(" resultUnknown=");
                                sb2.append(z19);
                                AbstractC2763b.m11968a(sb2.toString(), null, 1, null);
                                jElapsedRealtime = SystemClock.elapsedRealtime();
                                if (loginCheckResult2 != null) {
                                    lExpiredTimeSeconds2 = loginCheckResult2.expiredTimeSeconds();
                                } else {
                                    lExpiredTimeSeconds2 = null;
                                }
                                if (loginCheckResult2 == null && loginCheckResult2.isScanning()) {
                                    z20 = true;
                                } else {
                                    z20 = false;
                                }
                                if (z13 && ((C2796o0) c15510j0.f83335a).m12358a(jElapsedRealtime)) {
                                    z21 = true;
                                } else {
                                    z21 = false;
                                }
                                if (z15 || z16 || !z17 || z18) {
                                    j13 = jElapsedRealtime;
                                    c2796o1 = null;
                                } else {
                                    C2796o0 c2796o3 = (C2796o0) c15510j0.f83335a;
                                    C2796o0 c2796o0M12355a = c2796o3.m12355a(jElapsedRealtime, c2792m0.m12346a(c2796o3, jElapsedRealtime), lExpiredTimeSeconds2);
                                    j13 = jElapsedRealtime;
                                    c2796o1 = c2796o0M12355a;
                                }
                                if (c2796o1 == null || z19 || z16 != 0 || !z21 || ((C2796o0) c15510j0.f83335a).m12359a(z20, lExpiredTimeSeconds2)) {
                                    z22 = false;
                                } else {
                                    z22 = true;
                                }
                                if (c2796o1 == null) {
                                    if (!z19 || z13 || z22) {
                                        c2796o0M12357a = (C2796o0) c15510j0.f83335a;
                                    } else {
                                        c2796o0M12357a = ((C2796o0) c15510j0.f83335a).m12357a(lExpiredTimeSeconds2, j13, z20);
                                    }
                                    t10 = c2796o0M12357a;
                                } else {
                                    t10 = c2796o1;
                                }
                                if (c2796o1 != null) {
                                    AbstractC2763b.m11968a("[LoginPoll] session=" + j15 + " 恢复联网后继续原人工滑块 timeoutMillis=" + c2796o1.m12360b(), null, 1, null);
                                } else if (!z19 && z16 == 0 && z21 && !z22) {
                                    AbstractC2763b.m11968a("[LoginPoll] session=" + j15 + " 跨过等待扫码期限，采用首次扫码确认期限 remainingSeconds=" + lExpiredTimeSeconds2, null, 1, null);
                                }
                                if (lExpiredTimeSeconds2 != 0) {
                                    AbstractC2763b.m11968a("Ws 服务端返回二维码剩余有效期为 " + lExpiredTimeSeconds2 + " 秒", null, 1, null);
                                }
                                if (!z13 && z16 == 0 && c2796o1 == null) {
                                    z23 = true;
                                } else {
                                    z23 = false;
                                }
                                if (z15 || z13 || z22 || z16 != 0 || z17) {
                                    z24 = false;
                                } else {
                                    z24 = true;
                                }
                                if (!z23 || z24) {
                                    z25 = true;
                                } else {
                                    z25 = false;
                                }
                                c2767a = C2767a.f13136a;
                                bVarM11998b = c2767a.m11998b();
                                z26 = z25;
                                boolean z32 = z19;
                                long jM12444a = c2809v6.m12444a(SystemClock.elapsedRealtime(), l11);
                                if (z26 || jM12444a <= 0 || c2792m0.m12348a()) {
                                    c2749c2 = c2749c;
                                    c2776e0M12129b = null;
                                } else {
                                    AbstractC2763b.m11968a("[LoginPoll] session=" + j15 + " checkLogin未确认成功，开始checkOnline复核", null, 1, null);
                                    C2773d c2773dM12168a2 = C2773d.f13165r.m12168a();
                                    String strQueryAppId3 = queryQRResult.queryAppId();
                                    if (strQueryAppId3.length() == 0) {
                                        strQueryAppId3 = AbstractC2799q.m12386e();
                                    }
                                    c2749c2 = c2749c;
                                    c2776e0M12129b = c2773dM12168a2.m12129b(strQueryAppId3, c2749c2, Long.valueOf(jM12444a));
                                }
                                if (!this.loginSessionGuard.m12507b(j15)) {
                                    return;
                                }
                                c2796o2 = c2796o1;
                                if (z26) {
                                    z27 = false;
                                    if (!C2767a.m11991a(c2767a, bVarM11998b, false, 2, null)) {
                                    }
                                    return;
                                }
                                z27 = false;
                                if (c2776e0M12129b != null) {
                                    boolM12230b = c2776e0M12129b.m12230b();
                                } else {
                                    boolM12230b = null;
                                }
                                if (c2776e0M12129b != null) {
                                    checkOnlineLoginInfoM12229a = c2776e0M12129b.m12229a();
                                } else {
                                    checkOnlineLoginInfoM12229a = null;
                                }
                                zM79938b = C15526s.m79938b(boolM12230b, Boolean.TRUE);
                                if (z23 == 0 && boolM12230b == null) {
                                    z28 = true;
                                } else {
                                    z28 = z27;
                                }
                                if (z26) {
                                    AbstractC2763b.m11968a("[LoginPoll] session=" + j15 + " checkOnline=" + boolM12230b, null, 1, null);
                                }
                                if (z23 != 0 && C15526s.m79938b(boolM12230b, Boolean.FALSE)) {
                                    if (c2749c2 != null) {
                                        c2749c2.m11876a(ErrorCode.ERROR_CODE_QR_FAIL_9104);
                                        C20221e0 c20221e2 = C20221e0.f100007a;
                                    }
                                    AbstractC2763b.m11968a("登录期限已到，checkOnline确认离线，结束本次登录", null, 1, null);
                                }
                                if (!zM79938b || ((!z32 || z23) && !z28)) {
                                    z29 = false;
                                } else {
                                    z29 = true;
                                }
                                if (!z29) {
                                    j14 = j10;
                                    interfaceC16567l4 = interfaceC16567l3;
                                    c2809v2 = c2809v6;
                                    weChatService = this;
                                    if ((z13 && !z22) || c2796o2 != null) {
                                        c2809v2.m12446b();
                                    }
                                } else if (z14 && c2792m0.m12348a()) {
                                    j15 = j10;
                                    c2809v5 = c2809v6;
                                    z30 = z14;
                                    weChatService2 = this;
                                } else {
                                    c2809v6.m12449d(j12);
                                    long jElapsedRealtime5 = SystemClock.elapsedRealtime();
                                    if (!z14 || c2809v6.m12448c(jElapsedRealtime5)) {
                                        if (z14 && c2809v6.m12450e(jElapsedRealtime5) == 0 && ((C2796o0) c15510j0.f83335a).m12358a(jElapsedRealtime5)) {
                                            j15 = j10;
                                            if (((Boolean) C20847h.m97847b(null, new C2730c(j15, jM12501a, null), 1, null)).booleanValue()) {
                                                AbstractC2763b.m11968a("[LoginPoll] session=" + j15 + " 回前台后补做一次登录核实", null, 1, null);
                                                weChatService2 = this;
                                                c2809v5 = c2809v6;
                                                z30 = true;
                                            } else {
                                                c2809v4 = c2809v6;
                                            }
                                        } else {
                                            j15 = j10;
                                            c2809v4 = c2809v6;
                                        }
                                        loopCheckQR$finishUnconfirmed(this, j15, queryQRResult, c2809v4, c2749c2, interfaceC16567l3);
                                        return;
                                    }
                                    j14 = j10;
                                    interfaceC16567l4 = interfaceC16567l3;
                                    c2809v2 = c2809v6;
                                    weChatService = this;
                                }
                                if (z29) {
                                    AbstractC2763b.m11968a("[LoginPoll] session=" + j14 + " 保留登录会话，等待下一次核实 unknownRounds=" + c2809v2.m12443a() + "/3", null, 1, null);
                                    obj = LoopEvent.Continue.INSTANCE;
                                } else if (z22) {
                                    obj = LoopEvent.Continue.INSTANCE;
                                } else if (z23 == 0 && C15526s.m79938b(boolM12230b, Boolean.FALSE)) {
                                    obj = LoopEvent.FAIL.INSTANCE;
                                } else {
                                    if (loginCheckResult2 == null) {
                                        loginCheckResult3 = new LoginCheckResult((Integer) null, (Integer) null, (String) null, (String) null, (LoginCheckData) null, 31, (C15509j) null);
                                    } else {
                                        loginCheckResult3 = loginCheckResult2;
                                    }
                                    if (zM79938b && z16 == 0 && z17) {
                                        C2872d.f13555a.m12600c(loginCheckResult3.sliderUrl());
                                        obj = LoopEvent.Continue.INSTANCE;
                                    } else if (zM79938b && !loginCheckResult3.shouldAcceptLoginResponse()) {
                                        if (c2749c2 != null) {
                                            c2749c2.m11877a(loginCheckResult3.resultCode(), loginCheckResult3.getMsg());
                                            C20221e0 c20221e3 = C20221e0.f100007a;
                                        }
                                        AbstractC2763b.m11968a("Ws checkLoginResult= " + strM12089a, null, 1, null);
                                        obj = LoopEvent.Continue.INSTANCE;
                                    } else if (zM79938b && loginCheckResult3.isCanceled()) {
                                        AbstractC2763b.m11968a("Ws 用户取消登录", null, 1, null);
                                        obj = LoopEvent.LoginCanceled.INSTANCE;
                                    } else {
                                        if (!zM79938b || loginCheckResult3.hasLoginInfo()) {
                                            if (!zM79938b && !loginCheckResult3.isApiOk()) {
                                                AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                            }
                                            strQueryAppId = queryQRResult.queryAppId();
                                            if (strQueryAppId.length() == 0) {
                                                strQueryAppId = AbstractC2799q.m12386e();
                                            }
                                            final String str3 = strQueryAppId;
                                            c2813x = weChatService.loginSessionGuard;
                                            final long j17 = j14;
                                            c2749c3 = c2749c2;
                                            final CheckOnlineLoginInfo checkOnlineLoginInfo = checkOnlineLoginInfoM12229a;
                                            interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                                @Override // no.InterfaceC16556a
                                                public final Object invoke() {
                                                    return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo, loginCheckResult3, str3, this, c2749c3, interfaceC16556a, j17, interfaceC16567l2);
                                                }
                                            };
                                            j15 = j17;
                                            if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                                return;
                                            } else {
                                                obj = LoopEvent.End.INSTANCE;
                                            }
                                        } else if (loginCheckResult3.isScanning()) {
                                            AbstractC2763b.m11968a("Ws 正在扫描,手机确认中...", null, 1, null);
                                            if (c2749c2 != null) {
                                                c2749c2.m11885b();
                                                C20221e0 c20221e4 = C20221e0.f100007a;
                                            }
                                            interfaceC16556a2.invoke();
                                            obj = LoopEvent.Continue.INSTANCE;
                                        } else {
                                            obj = LoopEvent.Continue.INSTANCE;
                                        }
                                        AbstractC2763b.m11968a("Ws event = " + obj, null, 1, null);
                                        if (C15526s.m79938b(obj, LoopEvent.Continue.INSTANCE)) {
                                            if (C15526s.m79938b(obj, LoopEvent.FAIL.INSTANCE)) {
                                                AbstractC2789l.m12304a(this.loginSessionGuard, j15, queryQRResult.queryAppId(), new InterfaceC16556a() { // from class: f8.g0
                                                    @Override // no.InterfaceC16556a
                                                    public final Object invoke() {
                                                        return WeChatService.m11741e(this.f76118a, c2749c3, interfaceC16567l4);
                                                    }
                                                });
                                                return;
                                            }
                                            if (C15526s.m79938b(obj, LoopEvent.LoginCanceled.INSTANCE)) {
                                                AbstractC2789l.m12304a(this.loginSessionGuard, j15, queryQRResult.queryAppId(), new InterfaceC16556a() { // from class: f8.s
                                                    @Override // no.InterfaceC16556a
                                                    public final Object invoke() {
                                                        return WeChatService.m11751o(this.f76137a, c2749c3, interfaceC16567l4);
                                                    }
                                                });
                                                return;
                                            }
                                            if (C15526s.m79938b(obj, LoopEvent.End.INSTANCE)) {
                                                C16666h.m83504a();
                                                return;
                                            } else {
                                                if (this.loginSessionGuard.m12507b(j15)) {
                                                    startHeart(j10);
                                                    startAutoHeart();
                                                    C20221e0 c20221e5 = C20221e0.f100007a;
                                                    return;
                                                }
                                                return;
                                            }
                                        }
                                        if (c2796o2 != null) {
                                            z14 = false;
                                        }
                                        if (z22) {
                                            weChatService2 = this;
                                            c2809v3 = c2809v2;
                                        } else {
                                            weChatService2 = this;
                                            C2809v c2809v7 = c2809v2;
                                            c2809v3 = c2809v7;
                                            C20847h.m97847b(null, weChatService2.new C2731d(j15, c2809v7, null), 1, null);
                                        }
                                        if (!weChatService2.loginSessionGuard.m12507b(j15)) {
                                            return;
                                        }
                                        c15510j0.f83335a = t10;
                                        c2809v5 = c2809v3;
                                        z30 = z14;
                                    }
                                }
                                j15 = j14;
                                c2749c3 = c2749c2;
                                AbstractC2763b.m11968a("Ws event = " + obj, null, 1, null);
                                if (C15526s.m79938b(obj, LoopEvent.Continue.INSTANCE)) {
                                    if (C15526s.m79938b(obj, LoopEvent.FAIL.INSTANCE)) {
                                        AbstractC2789l.m12304a(this.loginSessionGuard, j15, queryQRResult.queryAppId(), new InterfaceC16556a() { // from class: f8.g0
                                            @Override // no.InterfaceC16556a
                                            public final Object invoke() {
                                                return WeChatService.m11741e(this.f76118a, c2749c3, interfaceC16567l4);
                                            }
                                        });
                                        return;
                                    }
                                    if (C15526s.m79938b(obj, LoopEvent.LoginCanceled.INSTANCE)) {
                                        AbstractC2789l.m12304a(this.loginSessionGuard, j15, queryQRResult.queryAppId(), new InterfaceC16556a() { // from class: f8.s
                                            @Override // no.InterfaceC16556a
                                            public final Object invoke() {
                                                return WeChatService.m11751o(this.f76137a, c2749c3, interfaceC16567l4);
                                            }
                                        });
                                        return;
                                    }
                                    if (C15526s.m79938b(obj, LoopEvent.End.INSTANCE)) {
                                        C16666h.m83504a();
                                        return;
                                    } else {
                                        if (this.loginSessionGuard.m12507b(j15)) {
                                            return;
                                        }
                                        startHeart(j10);
                                        startAutoHeart();
                                        C20221e0 c20221e6 = C20221e0.f100007a;
                                        return;
                                    }
                                }
                                if (c2796o2 != null) {
                                    z14 = false;
                                }
                                if (z22) {
                                    weChatService2 = this;
                                    C2809v c2809v8 = c2809v2;
                                    c2809v3 = c2809v8;
                                    C20847h.m97847b(null, weChatService2.new C2731d(j15, c2809v8, null), 1, null);
                                } else {
                                    weChatService2 = this;
                                    c2809v3 = c2809v2;
                                }
                                if (!weChatService2.loginSessionGuard.m12507b(j15)) {
                                    return;
                                }
                                c15510j0.f83335a = t10;
                                c2809v5 = c2809v3;
                                z30 = z14;
                            }
                            strM12089a = c2773dM12168a.m12089a(new LoginCheckBody(str2, queryQRResult.queryUUID(), zM12603g, ""), c2749c, c2809v6.m12444a(SystemClock.elapsedRealtime(), l10));
                        } catch (Exception e11) {
                            e = e11;
                            if (e instanceof CancellationException) {
                                throw e;
                            }
                            if (c2749c != null) {
                                C2749c.m11874a(c2749c, e, null, 2, null);
                                C20221e0 c20221e7 = C20221e0.f100007a;
                            }
                            AbstractC2763b.m11968a("[LoginPoll] session=" + j15 + " requestFailed=" + e.getClass().getSimpleName() + str, null, 1, null);
                            strM12089a = null;
                        }
                        l10 = lValueOf;
                    } catch (Exception e12) {
                        e = e12;
                        l10 = lValueOf;
                        if (e instanceof CancellationException) {
                            throw e;
                        }
                        if (c2749c != null) {
                            C2749c.m11874a(c2749c, e, null, 2, null);
                            C20221e0 c20221e8 = C20221e0.f100007a;
                        }
                        AbstractC2763b.m11968a("[LoginPoll] session=" + j15 + " requestFailed=" + e.getClass().getSimpleName() + str, null, 1, null);
                        strM12089a = null;
                        if (!this.loginSessionGuard.m12507b(j15)) {
                            return;
                        }
                        if (strM12089a == null) {
                            loginCheckResult = null;
                        } else {
                            AbstractC16581b defaultJson2 = SerializationExtsKt.getDefaultJson();
                            defaultJson2.m83166d();
                            loginCheckResult = (LoginCheckResult) defaultJson2.m83163a(LoginCheckResult.Companion.serializer(), strM12089a);
                        }
                        if (loginCheckResult == null) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (loginCheckResult == null) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        if (loginCheckResult != null) {
                            strSliderUrl = loginCheckResult.sliderUrl();
                        } else {
                            strSliderUrl = null;
                        }
                        if (strSliderUrl != null) {
                            z18 = true;
                        } else {
                            z18 = true;
                        }
                        loginCheckResult2 = loginCheckResult;
                        boolean z33 = !z18;
                        if (loginCheckResult2 == null) {
                            z19 = true;
                        } else {
                            z19 = true;
                        }
                        if (!z19) {
                        }
                        if (loginCheckResult2 != null) {
                            numResultCode = loginCheckResult2.resultCode();
                        } else {
                            numResultCode = null;
                        }
                        if (loginCheckResult2 != null) {
                            boolValueOf = Boolean.valueOf(loginCheckResult2.isScanning());
                        } else {
                            boolValueOf = null;
                        }
                        if (loginCheckResult2 != null) {
                            boolValueOf2 = Boolean.valueOf(loginCheckResult2.isCanceled());
                        } else {
                            boolValueOf2 = null;
                        }
                        if (loginCheckResult2 != null) {
                            boolValueOf3 = Boolean.valueOf(loginCheckResult2.hasLoginInfo());
                        } else {
                            boolValueOf3 = null;
                        }
                        if (loginCheckResult2 != null) {
                            lExpiredTimeSeconds = loginCheckResult2.expiredTimeSeconds();
                        } else {
                            lExpiredTimeSeconds = null;
                        }
                        StringBuilder sb3 = new StringBuilder("[LoginPoll] session=");
                        sb3.append(j15);
                        Long l12 = l10;
                        sb3.append(" resultCode=");
                        sb3.append(numResultCode);
                        sb3.append(" scanned=");
                        sb3.append(boolValueOf);
                        sb3.append(" canceled=");
                        sb3.append(boolValueOf2);
                        sb3.append(" loginInfo=");
                        sb3.append(boolValueOf3);
                        sb3.append(" slider=");
                        sb3.append(z17);
                        sb3.append(" hasSliderUrl=");
                        sb3.append(z33);
                        sb3.append(" autoSliding=");
                        sb3.append(zM12603g);
                        sb3.append(" remainingSeconds=");
                        sb3.append(lExpiredTimeSeconds);
                        sb3.append(" resultUnknown=");
                        sb3.append(z19);
                        AbstractC2763b.m11968a(sb3.toString(), null, 1, null);
                        jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (loginCheckResult2 != null) {
                            lExpiredTimeSeconds2 = loginCheckResult2.expiredTimeSeconds();
                        } else {
                            lExpiredTimeSeconds2 = null;
                        }
                        if (loginCheckResult2 == null) {
                            z20 = false;
                        } else {
                            z20 = false;
                        }
                        if (z13) {
                            z21 = false;
                        } else {
                            z21 = false;
                        }
                        if (z15) {
                            j13 = jElapsedRealtime;
                            c2796o1 = null;
                        } else {
                            j13 = jElapsedRealtime;
                            c2796o1 = null;
                        }
                        if (c2796o1 == null) {
                            z22 = false;
                        } else {
                            z22 = false;
                        }
                        if (c2796o1 == null) {
                            if (z19) {
                                c2796o0M12357a = (C2796o0) c15510j0.f83335a;
                            } else {
                                c2796o0M12357a = (C2796o0) c15510j0.f83335a;
                            }
                            t10 = c2796o0M12357a;
                        } else {
                            t10 = c2796o1;
                        }
                        if (c2796o1 != null) {
                            AbstractC2763b.m11968a("[LoginPoll] session=" + j15 + " 恢复联网后继续原人工滑块 timeoutMillis=" + c2796o1.m12360b(), null, 1, null);
                        } else if (!z19) {
                            AbstractC2763b.m11968a("[LoginPoll] session=" + j15 + " 跨过等待扫码期限，采用首次扫码确认期限 remainingSeconds=" + lExpiredTimeSeconds2, null, 1, null);
                        }
                        if (lExpiredTimeSeconds2 != 0) {
                            AbstractC2763b.m11968a("Ws 服务端返回二维码剩余有效期为 " + lExpiredTimeSeconds2 + " 秒", null, 1, null);
                        }
                        if (!z13) {
                            z23 = false;
                        } else {
                            z23 = false;
                        }
                        if (z15) {
                            z24 = false;
                        } else {
                            z24 = false;
                        }
                        if (z23) {
                            z25 = true;
                        } else {
                            z25 = true;
                        }
                        c2767a = C2767a.f13136a;
                        bVarM11998b = c2767a.m11998b();
                        z26 = z25;
                        boolean z34 = z19;
                        long jM12444a2 = c2809v6.m12444a(SystemClock.elapsedRealtime(), l12);
                        if (z26) {
                            c2749c2 = c2749c;
                            c2776e0M12129b = null;
                        } else {
                            c2749c2 = c2749c;
                            c2776e0M12129b = null;
                        }
                        if (!this.loginSessionGuard.m12507b(j15)) {
                            return;
                        }
                        c2796o2 = c2796o1;
                        if (z26) {
                            z27 = false;
                            if (!C2767a.m11991a(c2767a, bVarM11998b, false, 2, null)) {
                            }
                            return;
                        }
                        z27 = false;
                        if (c2776e0M12129b != null) {
                            boolM12230b = c2776e0M12129b.m12230b();
                        } else {
                            boolM12230b = null;
                        }
                        if (c2776e0M12129b != null) {
                            checkOnlineLoginInfoM12229a = c2776e0M12129b.m12229a();
                        } else {
                            checkOnlineLoginInfoM12229a = null;
                        }
                        zM79938b = C15526s.m79938b(boolM12230b, Boolean.TRUE);
                        if (z23 == 0) {
                            z28 = z27;
                        } else {
                            z28 = z27;
                        }
                        if (z26) {
                            AbstractC2763b.m11968a("[LoginPoll] session=" + j15 + " checkOnline=" + boolM12230b, null, 1, null);
                        }
                        if (z23 != 0) {
                            if (c2749c2 != null) {
                                c2749c2.m11876a(ErrorCode.ERROR_CODE_QR_FAIL_9104);
                                C20221e0 c20221e9 = C20221e0.f100007a;
                            }
                            AbstractC2763b.m11968a("登录期限已到，checkOnline确认离线，结束本次登录", null, 1, null);
                        }
                        if (zM79938b) {
                            z29 = false;
                        } else {
                            z29 = false;
                        }
                        if (!z29) {
                            if (z14) {
                            }
                            c2809v6.m12449d(j12);
                            long jElapsedRealtime6 = SystemClock.elapsedRealtime();
                            if (z14) {
                            }
                            if (z14) {
                            }
                            j15 = j10;
                            c2809v4 = c2809v6;
                            loopCheckQR$finishUnconfirmed(this, j15, queryQRResult, c2809v4, c2749c2, interfaceC16567l3);
                            return;
                        }
                        j14 = j10;
                        interfaceC16567l4 = interfaceC16567l3;
                        c2809v2 = c2809v6;
                        weChatService = this;
                        if (z13) {
                            c2809v2.m12446b();
                        } else {
                            c2809v2.m12446b();
                        }
                        if (z29) {
                            AbstractC2763b.m11968a("[LoginPoll] session=" + j14 + " 保留登录会话，等待下一次核实 unknownRounds=" + c2809v2.m12443a() + "/3", null, 1, null);
                            obj = LoopEvent.Continue.INSTANCE;
                        } else if (z22) {
                            obj = LoopEvent.Continue.INSTANCE;
                        } else {
                            if (z23 == 0) {
                                if (loginCheckResult2 == null) {
                                    loginCheckResult3 = new LoginCheckResult((Integer) null, (Integer) null, (String) null, (String) null, (LoginCheckData) null, 31, (C15509j) null);
                                } else {
                                    loginCheckResult3 = loginCheckResult2;
                                }
                                if (zM79938b) {
                                    if (zM79938b) {
                                        if (zM79938b) {
                                            if (zM79938b) {
                                            }
                                            if (!zM79938b) {
                                                AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                            }
                                            strQueryAppId = queryQRResult.queryAppId();
                                            if (strQueryAppId.length() == 0) {
                                                strQueryAppId = AbstractC2799q.m12386e();
                                            }
                                            final String str4 = strQueryAppId;
                                            c2813x = weChatService.loginSessionGuard;
                                            final long j18 = j14;
                                            c2749c3 = c2749c2;
                                            final CheckOnlineLoginInfo checkOnlineLoginInfo2 = checkOnlineLoginInfoM12229a;
                                            interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                                @Override // no.InterfaceC16556a
                                                public final Object invoke() {
                                                    return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo2, loginCheckResult3, str4, this, c2749c3, interfaceC16556a, j18, interfaceC16567l2);
                                                }
                                            };
                                            j15 = j18;
                                            if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                                return;
                                            } else {
                                                obj = LoopEvent.End.INSTANCE;
                                            }
                                        } else {
                                            if (zM79938b) {
                                            }
                                            if (!zM79938b) {
                                                AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                            }
                                            strQueryAppId = queryQRResult.queryAppId();
                                            if (strQueryAppId.length() == 0) {
                                                strQueryAppId = AbstractC2799q.m12386e();
                                            }
                                            final String str5 = strQueryAppId;
                                            c2813x = weChatService.loginSessionGuard;
                                            final long j19 = j14;
                                            c2749c3 = c2749c2;
                                            final CheckOnlineLoginInfo checkOnlineLoginInfo3 = checkOnlineLoginInfoM12229a;
                                            interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                                @Override // no.InterfaceC16556a
                                                public final Object invoke() {
                                                    return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo3, loginCheckResult3, str5, this, c2749c3, interfaceC16556a, j19, interfaceC16567l2);
                                                }
                                            };
                                            j15 = j19;
                                            if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                                return;
                                            } else {
                                                obj = LoopEvent.End.INSTANCE;
                                            }
                                        }
                                    } else if (zM79938b) {
                                        if (zM79938b) {
                                        }
                                        if (!zM79938b) {
                                            AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                        }
                                        strQueryAppId = queryQRResult.queryAppId();
                                        if (strQueryAppId.length() == 0) {
                                            strQueryAppId = AbstractC2799q.m12386e();
                                        }
                                        final String str6 = strQueryAppId;
                                        c2813x = weChatService.loginSessionGuard;
                                        final long j110 = j14;
                                        c2749c3 = c2749c2;
                                        final CheckOnlineLoginInfo checkOnlineLoginInfo4 = checkOnlineLoginInfoM12229a;
                                        interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                            @Override // no.InterfaceC16556a
                                            public final Object invoke() {
                                                return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo4, loginCheckResult3, str6, this, c2749c3, interfaceC16556a, j110, interfaceC16567l2);
                                            }
                                        };
                                        j15 = j110;
                                        if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                            return;
                                        } else {
                                            obj = LoopEvent.End.INSTANCE;
                                        }
                                    } else {
                                        if (zM79938b) {
                                        }
                                        if (!zM79938b) {
                                            AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                        }
                                        strQueryAppId = queryQRResult.queryAppId();
                                        if (strQueryAppId.length() == 0) {
                                            strQueryAppId = AbstractC2799q.m12386e();
                                        }
                                        final String str7 = strQueryAppId;
                                        c2813x = weChatService.loginSessionGuard;
                                        final long j111 = j14;
                                        c2749c3 = c2749c2;
                                        final CheckOnlineLoginInfo checkOnlineLoginInfo5 = checkOnlineLoginInfoM12229a;
                                        interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                            @Override // no.InterfaceC16556a
                                            public final Object invoke() {
                                                return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo5, loginCheckResult3, str7, this, c2749c3, interfaceC16556a, j111, interfaceC16567l2);
                                            }
                                        };
                                        j15 = j111;
                                        if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                            return;
                                        } else {
                                            obj = LoopEvent.End.INSTANCE;
                                        }
                                    }
                                } else if (zM79938b) {
                                    if (zM79938b) {
                                        if (zM79938b) {
                                        }
                                        if (!zM79938b) {
                                            AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                        }
                                        strQueryAppId = queryQRResult.queryAppId();
                                        if (strQueryAppId.length() == 0) {
                                            strQueryAppId = AbstractC2799q.m12386e();
                                        }
                                        final String str8 = strQueryAppId;
                                        c2813x = weChatService.loginSessionGuard;
                                        final long j112 = j14;
                                        c2749c3 = c2749c2;
                                        final CheckOnlineLoginInfo checkOnlineLoginInfo6 = checkOnlineLoginInfoM12229a;
                                        interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                            @Override // no.InterfaceC16556a
                                            public final Object invoke() {
                                                return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo6, loginCheckResult3, str8, this, c2749c3, interfaceC16556a, j112, interfaceC16567l2);
                                            }
                                        };
                                        j15 = j112;
                                        if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                            return;
                                        } else {
                                            obj = LoopEvent.End.INSTANCE;
                                        }
                                    } else {
                                        if (zM79938b) {
                                        }
                                        if (!zM79938b) {
                                            AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                        }
                                        strQueryAppId = queryQRResult.queryAppId();
                                        if (strQueryAppId.length() == 0) {
                                            strQueryAppId = AbstractC2799q.m12386e();
                                        }
                                        final String str9 = strQueryAppId;
                                        c2813x = weChatService.loginSessionGuard;
                                        final long j113 = j14;
                                        c2749c3 = c2749c2;
                                        final CheckOnlineLoginInfo checkOnlineLoginInfo7 = checkOnlineLoginInfoM12229a;
                                        interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                            @Override // no.InterfaceC16556a
                                            public final Object invoke() {
                                                return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo7, loginCheckResult3, str9, this, c2749c3, interfaceC16556a, j113, interfaceC16567l2);
                                            }
                                        };
                                        j15 = j113;
                                        if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                            return;
                                        } else {
                                            obj = LoopEvent.End.INSTANCE;
                                        }
                                    }
                                } else if (zM79938b) {
                                    if (zM79938b) {
                                    }
                                    if (!zM79938b) {
                                        AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                    }
                                    strQueryAppId = queryQRResult.queryAppId();
                                    if (strQueryAppId.length() == 0) {
                                        strQueryAppId = AbstractC2799q.m12386e();
                                    }
                                    final String str10 = strQueryAppId;
                                    c2813x = weChatService.loginSessionGuard;
                                    final long j114 = j14;
                                    c2749c3 = c2749c2;
                                    final CheckOnlineLoginInfo checkOnlineLoginInfo8 = checkOnlineLoginInfoM12229a;
                                    interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                        @Override // no.InterfaceC16556a
                                        public final Object invoke() {
                                            return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo8, loginCheckResult3, str10, this, c2749c3, interfaceC16556a, j114, interfaceC16567l2);
                                        }
                                    };
                                    j15 = j114;
                                    if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                        return;
                                    } else {
                                        obj = LoopEvent.End.INSTANCE;
                                    }
                                } else {
                                    if (zM79938b) {
                                    }
                                    if (!zM79938b) {
                                        AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                    }
                                    strQueryAppId = queryQRResult.queryAppId();
                                    if (strQueryAppId.length() == 0) {
                                        strQueryAppId = AbstractC2799q.m12386e();
                                    }
                                    final String str11 = strQueryAppId;
                                    c2813x = weChatService.loginSessionGuard;
                                    final long j115 = j14;
                                    c2749c3 = c2749c2;
                                    final CheckOnlineLoginInfo checkOnlineLoginInfo9 = checkOnlineLoginInfoM12229a;
                                    interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                        @Override // no.InterfaceC16556a
                                        public final Object invoke() {
                                            return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo9, loginCheckResult3, str11, this, c2749c3, interfaceC16556a, j115, interfaceC16567l2);
                                        }
                                    };
                                    j15 = j115;
                                    if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                        return;
                                    } else {
                                        obj = LoopEvent.End.INSTANCE;
                                    }
                                }
                            } else {
                                if (loginCheckResult2 == null) {
                                    loginCheckResult3 = new LoginCheckResult((Integer) null, (Integer) null, (String) null, (String) null, (LoginCheckData) null, 31, (C15509j) null);
                                } else {
                                    loginCheckResult3 = loginCheckResult2;
                                }
                                if (zM79938b) {
                                    if (zM79938b) {
                                        if (zM79938b) {
                                            if (zM79938b) {
                                            }
                                            if (!zM79938b) {
                                                AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                            }
                                            strQueryAppId = queryQRResult.queryAppId();
                                            if (strQueryAppId.length() == 0) {
                                                strQueryAppId = AbstractC2799q.m12386e();
                                            }
                                            final String str12 = strQueryAppId;
                                            c2813x = weChatService.loginSessionGuard;
                                            final long j116 = j14;
                                            c2749c3 = c2749c2;
                                            final CheckOnlineLoginInfo checkOnlineLoginInfo10 = checkOnlineLoginInfoM12229a;
                                            interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                                @Override // no.InterfaceC16556a
                                                public final Object invoke() {
                                                    return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo10, loginCheckResult3, str12, this, c2749c3, interfaceC16556a, j116, interfaceC16567l2);
                                                }
                                            };
                                            j15 = j116;
                                            if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                                return;
                                            } else {
                                                obj = LoopEvent.End.INSTANCE;
                                            }
                                        } else {
                                            if (zM79938b) {
                                            }
                                            if (!zM79938b) {
                                                AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                            }
                                            strQueryAppId = queryQRResult.queryAppId();
                                            if (strQueryAppId.length() == 0) {
                                                strQueryAppId = AbstractC2799q.m12386e();
                                            }
                                            final String str13 = strQueryAppId;
                                            c2813x = weChatService.loginSessionGuard;
                                            final long j117 = j14;
                                            c2749c3 = c2749c2;
                                            final CheckOnlineLoginInfo checkOnlineLoginInfo11 = checkOnlineLoginInfoM12229a;
                                            interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                                @Override // no.InterfaceC16556a
                                                public final Object invoke() {
                                                    return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo11, loginCheckResult3, str13, this, c2749c3, interfaceC16556a, j117, interfaceC16567l2);
                                                }
                                            };
                                            j15 = j117;
                                            if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                                return;
                                            } else {
                                                obj = LoopEvent.End.INSTANCE;
                                            }
                                        }
                                    } else if (zM79938b) {
                                        if (zM79938b) {
                                        }
                                        if (!zM79938b) {
                                            AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                        }
                                        strQueryAppId = queryQRResult.queryAppId();
                                        if (strQueryAppId.length() == 0) {
                                            strQueryAppId = AbstractC2799q.m12386e();
                                        }
                                        final String str14 = strQueryAppId;
                                        c2813x = weChatService.loginSessionGuard;
                                        final long j118 = j14;
                                        c2749c3 = c2749c2;
                                        final CheckOnlineLoginInfo checkOnlineLoginInfo12 = checkOnlineLoginInfoM12229a;
                                        interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                            @Override // no.InterfaceC16556a
                                            public final Object invoke() {
                                                return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo12, loginCheckResult3, str14, this, c2749c3, interfaceC16556a, j118, interfaceC16567l2);
                                            }
                                        };
                                        j15 = j118;
                                        if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                            return;
                                        } else {
                                            obj = LoopEvent.End.INSTANCE;
                                        }
                                    } else {
                                        if (zM79938b) {
                                        }
                                        if (!zM79938b) {
                                            AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                        }
                                        strQueryAppId = queryQRResult.queryAppId();
                                        if (strQueryAppId.length() == 0) {
                                            strQueryAppId = AbstractC2799q.m12386e();
                                        }
                                        final String str15 = strQueryAppId;
                                        c2813x = weChatService.loginSessionGuard;
                                        final long j119 = j14;
                                        c2749c3 = c2749c2;
                                        final CheckOnlineLoginInfo checkOnlineLoginInfo13 = checkOnlineLoginInfoM12229a;
                                        interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                            @Override // no.InterfaceC16556a
                                            public final Object invoke() {
                                                return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo13, loginCheckResult3, str15, this, c2749c3, interfaceC16556a, j119, interfaceC16567l2);
                                            }
                                        };
                                        j15 = j119;
                                        if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                            return;
                                        } else {
                                            obj = LoopEvent.End.INSTANCE;
                                        }
                                    }
                                } else if (zM79938b) {
                                    if (zM79938b) {
                                        if (zM79938b) {
                                        }
                                        if (!zM79938b) {
                                            AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                        }
                                        strQueryAppId = queryQRResult.queryAppId();
                                        if (strQueryAppId.length() == 0) {
                                            strQueryAppId = AbstractC2799q.m12386e();
                                        }
                                        final String str16 = strQueryAppId;
                                        c2813x = weChatService.loginSessionGuard;
                                        final long j1110 = j14;
                                        c2749c3 = c2749c2;
                                        final CheckOnlineLoginInfo checkOnlineLoginInfo14 = checkOnlineLoginInfoM12229a;
                                        interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                            @Override // no.InterfaceC16556a
                                            public final Object invoke() {
                                                return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo14, loginCheckResult3, str16, this, c2749c3, interfaceC16556a, j1110, interfaceC16567l2);
                                            }
                                        };
                                        j15 = j1110;
                                        if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                            return;
                                        } else {
                                            obj = LoopEvent.End.INSTANCE;
                                        }
                                    } else {
                                        if (zM79938b) {
                                        }
                                        if (!zM79938b) {
                                            AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                        }
                                        strQueryAppId = queryQRResult.queryAppId();
                                        if (strQueryAppId.length() == 0) {
                                            strQueryAppId = AbstractC2799q.m12386e();
                                        }
                                        final String str17 = strQueryAppId;
                                        c2813x = weChatService.loginSessionGuard;
                                        final long j1111 = j14;
                                        c2749c3 = c2749c2;
                                        final CheckOnlineLoginInfo checkOnlineLoginInfo15 = checkOnlineLoginInfoM12229a;
                                        interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                            @Override // no.InterfaceC16556a
                                            public final Object invoke() {
                                                return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo15, loginCheckResult3, str17, this, c2749c3, interfaceC16556a, j1111, interfaceC16567l2);
                                            }
                                        };
                                        j15 = j1111;
                                        if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                            return;
                                        } else {
                                            obj = LoopEvent.End.INSTANCE;
                                        }
                                    }
                                } else if (zM79938b) {
                                    if (zM79938b) {
                                    }
                                    if (!zM79938b) {
                                        AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                    }
                                    strQueryAppId = queryQRResult.queryAppId();
                                    if (strQueryAppId.length() == 0) {
                                        strQueryAppId = AbstractC2799q.m12386e();
                                    }
                                    final String str18 = strQueryAppId;
                                    c2813x = weChatService.loginSessionGuard;
                                    final long j1112 = j14;
                                    c2749c3 = c2749c2;
                                    final CheckOnlineLoginInfo checkOnlineLoginInfo16 = checkOnlineLoginInfoM12229a;
                                    interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                        @Override // no.InterfaceC16556a
                                        public final Object invoke() {
                                            return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo16, loginCheckResult3, str18, this, c2749c3, interfaceC16556a, j1112, interfaceC16567l2);
                                        }
                                    };
                                    j15 = j1112;
                                    if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                        return;
                                    } else {
                                        obj = LoopEvent.End.INSTANCE;
                                    }
                                } else {
                                    if (zM79938b) {
                                    }
                                    if (!zM79938b) {
                                        AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                    }
                                    strQueryAppId = queryQRResult.queryAppId();
                                    if (strQueryAppId.length() == 0) {
                                        strQueryAppId = AbstractC2799q.m12386e();
                                    }
                                    final String str19 = strQueryAppId;
                                    c2813x = weChatService.loginSessionGuard;
                                    final long j1113 = j14;
                                    c2749c3 = c2749c2;
                                    final CheckOnlineLoginInfo checkOnlineLoginInfo17 = checkOnlineLoginInfoM12229a;
                                    interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                        @Override // no.InterfaceC16556a
                                        public final Object invoke() {
                                            return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo17, loginCheckResult3, str19, this, c2749c3, interfaceC16556a, j1113, interfaceC16567l2);
                                        }
                                    };
                                    j15 = j1113;
                                    if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                        return;
                                    } else {
                                        obj = LoopEvent.End.INSTANCE;
                                    }
                                }
                            }
                            AbstractC2763b.m11968a("Ws event = " + obj, null, 1, null);
                            if (C15526s.m79938b(obj, LoopEvent.Continue.INSTANCE)) {
                                if (C15526s.m79938b(obj, LoopEvent.FAIL.INSTANCE)) {
                                    AbstractC2789l.m12304a(this.loginSessionGuard, j15, queryQRResult.queryAppId(), new InterfaceC16556a() { // from class: f8.g0
                                        @Override // no.InterfaceC16556a
                                        public final Object invoke() {
                                            return WeChatService.m11741e(this.f76118a, c2749c3, interfaceC16567l4);
                                        }
                                    });
                                    return;
                                }
                                if (C15526s.m79938b(obj, LoopEvent.LoginCanceled.INSTANCE)) {
                                    AbstractC2789l.m12304a(this.loginSessionGuard, j15, queryQRResult.queryAppId(), new InterfaceC16556a() { // from class: f8.s
                                        @Override // no.InterfaceC16556a
                                        public final Object invoke() {
                                            return WeChatService.m11751o(this.f76137a, c2749c3, interfaceC16567l4);
                                        }
                                    });
                                    return;
                                }
                                if (C15526s.m79938b(obj, LoopEvent.End.INSTANCE)) {
                                    C16666h.m83504a();
                                    return;
                                } else {
                                    if (this.loginSessionGuard.m12507b(j15)) {
                                        return;
                                    }
                                    startHeart(j10);
                                    startAutoHeart();
                                    C20221e0 c20221e10 = C20221e0.f100007a;
                                    return;
                                }
                            }
                            if (c2796o2 != null) {
                                z14 = false;
                            }
                            if (z22) {
                                weChatService2 = this;
                                C2809v c2809v9 = c2809v2;
                                c2809v3 = c2809v9;
                                C20847h.m97847b(null, weChatService2.new C2731d(j15, c2809v9, null), 1, null);
                            } else {
                                weChatService2 = this;
                                c2809v3 = c2809v2;
                            }
                            if (!weChatService2.loginSessionGuard.m12507b(j15)) {
                                return;
                            }
                            c15510j0.f83335a = t10;
                            c2809v5 = c2809v3;
                            z30 = z14;
                        }
                        j15 = j14;
                        c2749c3 = c2749c2;
                        AbstractC2763b.m11968a("Ws event = " + obj, null, 1, null);
                        if (C15526s.m79938b(obj, LoopEvent.Continue.INSTANCE)) {
                            if (C15526s.m79938b(obj, LoopEvent.FAIL.INSTANCE)) {
                                AbstractC2789l.m12304a(this.loginSessionGuard, j15, queryQRResult.queryAppId(), new InterfaceC16556a() { // from class: f8.g0
                                    @Override // no.InterfaceC16556a
                                    public final Object invoke() {
                                        return WeChatService.m11741e(this.f76118a, c2749c3, interfaceC16567l4);
                                    }
                                });
                                return;
                            }
                            if (C15526s.m79938b(obj, LoopEvent.LoginCanceled.INSTANCE)) {
                                AbstractC2789l.m12304a(this.loginSessionGuard, j15, queryQRResult.queryAppId(), new InterfaceC16556a() { // from class: f8.s
                                    @Override // no.InterfaceC16556a
                                    public final Object invoke() {
                                        return WeChatService.m11751o(this.f76137a, c2749c3, interfaceC16567l4);
                                    }
                                });
                                return;
                            }
                            if (C15526s.m79938b(obj, LoopEvent.End.INSTANCE)) {
                                C16666h.m83504a();
                                return;
                            } else {
                                if (this.loginSessionGuard.m12507b(j15)) {
                                    return;
                                }
                                startHeart(j10);
                                startAutoHeart();
                                C20221e0 c20221e11 = C20221e0.f100007a;
                                return;
                            }
                        }
                        if (c2796o2 != null) {
                            z14 = false;
                        }
                        if (z22) {
                            weChatService2 = this;
                            C2809v c2809v10 = c2809v2;
                            c2809v3 = c2809v10;
                            C20847h.m97847b(null, weChatService2.new C2731d(j15, c2809v10, null), 1, null);
                        } else {
                            weChatService2 = this;
                            c2809v3 = c2809v2;
                        }
                        if (!weChatService2.loginSessionGuard.m12507b(j15)) {
                            return;
                        }
                        c15510j0.f83335a = t10;
                        c2809v5 = c2809v3;
                        z30 = z14;
                    }
                    z15 = z11;
                    j12 = j11;
                } catch (Exception e13) {
                    e = e13;
                    z15 = z11;
                    j12 = j11;
                    l10 = lValueOf;
                    if (e instanceof CancellationException) {
                        throw e;
                    }
                    if (c2749c != null) {
                        C2749c.m11874a(c2749c, e, null, 2, null);
                        C20221e0 c20221e12 = C20221e0.f100007a;
                    }
                    AbstractC2763b.m11968a("[LoginPoll] session=" + j15 + " requestFailed=" + e.getClass().getSimpleName() + str, null, 1, null);
                    strM12089a = null;
                    if (!this.loginSessionGuard.m12507b(j15)) {
                        return;
                    }
                    if (strM12089a == null) {
                        loginCheckResult = null;
                    } else {
                        AbstractC16581b defaultJson3 = SerializationExtsKt.getDefaultJson();
                        defaultJson3.m83166d();
                        loginCheckResult = (LoginCheckResult) defaultJson3.m83163a(LoginCheckResult.Companion.serializer(), strM12089a);
                    }
                    if (loginCheckResult == null) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    if (loginCheckResult == null) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (loginCheckResult != null) {
                        strSliderUrl = loginCheckResult.sliderUrl();
                    } else {
                        strSliderUrl = null;
                    }
                    if (strSliderUrl != null) {
                        z18 = true;
                    } else {
                        z18 = true;
                    }
                    loginCheckResult2 = loginCheckResult;
                    boolean z35 = !z18;
                    if (loginCheckResult2 == null) {
                        z19 = true;
                    } else {
                        z19 = true;
                    }
                    if (!z19) {
                    }
                    if (loginCheckResult2 != null) {
                        numResultCode = loginCheckResult2.resultCode();
                    } else {
                        numResultCode = null;
                    }
                    if (loginCheckResult2 != null) {
                        boolValueOf = Boolean.valueOf(loginCheckResult2.isScanning());
                    } else {
                        boolValueOf = null;
                    }
                    if (loginCheckResult2 != null) {
                        boolValueOf2 = Boolean.valueOf(loginCheckResult2.isCanceled());
                    } else {
                        boolValueOf2 = null;
                    }
                    if (loginCheckResult2 != null) {
                        boolValueOf3 = Boolean.valueOf(loginCheckResult2.hasLoginInfo());
                    } else {
                        boolValueOf3 = null;
                    }
                    if (loginCheckResult2 != null) {
                        lExpiredTimeSeconds = loginCheckResult2.expiredTimeSeconds();
                    } else {
                        lExpiredTimeSeconds = null;
                    }
                    StringBuilder sb4 = new StringBuilder("[LoginPoll] session=");
                    sb4.append(j15);
                    Long l13 = l10;
                    sb4.append(" resultCode=");
                    sb4.append(numResultCode);
                    sb4.append(" scanned=");
                    sb4.append(boolValueOf);
                    sb4.append(" canceled=");
                    sb4.append(boolValueOf2);
                    sb4.append(" loginInfo=");
                    sb4.append(boolValueOf3);
                    sb4.append(" slider=");
                    sb4.append(z17);
                    sb4.append(" hasSliderUrl=");
                    sb4.append(z35);
                    sb4.append(" autoSliding=");
                    sb4.append(zM12603g);
                    sb4.append(" remainingSeconds=");
                    sb4.append(lExpiredTimeSeconds);
                    sb4.append(" resultUnknown=");
                    sb4.append(z19);
                    AbstractC2763b.m11968a(sb4.toString(), null, 1, null);
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (loginCheckResult2 != null) {
                        lExpiredTimeSeconds2 = loginCheckResult2.expiredTimeSeconds();
                    } else {
                        lExpiredTimeSeconds2 = null;
                    }
                    if (loginCheckResult2 == null) {
                        z20 = false;
                    } else {
                        z20 = false;
                    }
                    if (z13) {
                        z21 = false;
                    } else {
                        z21 = false;
                    }
                    if (z15) {
                        j13 = jElapsedRealtime;
                        c2796o1 = null;
                    } else {
                        j13 = jElapsedRealtime;
                        c2796o1 = null;
                    }
                    if (c2796o1 == null) {
                        z22 = false;
                    } else {
                        z22 = false;
                    }
                    if (c2796o1 == null) {
                        if (z19) {
                            c2796o0M12357a = (C2796o0) c15510j0.f83335a;
                        } else {
                            c2796o0M12357a = (C2796o0) c15510j0.f83335a;
                        }
                        t10 = c2796o0M12357a;
                    } else {
                        t10 = c2796o1;
                    }
                    if (c2796o1 != null) {
                        AbstractC2763b.m11968a("[LoginPoll] session=" + j15 + " 恢复联网后继续原人工滑块 timeoutMillis=" + c2796o1.m12360b(), null, 1, null);
                    } else if (!z19) {
                        AbstractC2763b.m11968a("[LoginPoll] session=" + j15 + " 跨过等待扫码期限，采用首次扫码确认期限 remainingSeconds=" + lExpiredTimeSeconds2, null, 1, null);
                    }
                    if (lExpiredTimeSeconds2 != 0) {
                        AbstractC2763b.m11968a("Ws 服务端返回二维码剩余有效期为 " + lExpiredTimeSeconds2 + " 秒", null, 1, null);
                    }
                    if (!z13) {
                        z23 = false;
                    } else {
                        z23 = false;
                    }
                    if (z15) {
                        z24 = false;
                    } else {
                        z24 = false;
                    }
                    if (z23) {
                        z25 = true;
                    } else {
                        z25 = true;
                    }
                    c2767a = C2767a.f13136a;
                    bVarM11998b = c2767a.m11998b();
                    z26 = z25;
                    boolean z36 = z19;
                    long jM12444a3 = c2809v6.m12444a(SystemClock.elapsedRealtime(), l13);
                    if (z26) {
                        c2749c2 = c2749c;
                        c2776e0M12129b = null;
                    } else {
                        c2749c2 = c2749c;
                        c2776e0M12129b = null;
                    }
                    if (!this.loginSessionGuard.m12507b(j15)) {
                        return;
                    }
                    c2796o2 = c2796o1;
                    if (z26) {
                        z27 = false;
                        if (!C2767a.m11991a(c2767a, bVarM11998b, false, 2, null)) {
                        }
                        return;
                    }
                    z27 = false;
                    if (c2776e0M12129b != null) {
                        boolM12230b = c2776e0M12129b.m12230b();
                    } else {
                        boolM12230b = null;
                    }
                    if (c2776e0M12129b != null) {
                        checkOnlineLoginInfoM12229a = c2776e0M12129b.m12229a();
                    } else {
                        checkOnlineLoginInfoM12229a = null;
                    }
                    zM79938b = C15526s.m79938b(boolM12230b, Boolean.TRUE);
                    if (z23 == 0) {
                        z28 = z27;
                    } else {
                        z28 = z27;
                    }
                    if (z26) {
                        AbstractC2763b.m11968a("[LoginPoll] session=" + j15 + " checkOnline=" + boolM12230b, null, 1, null);
                    }
                    if (z23 != 0) {
                        if (c2749c2 != null) {
                            c2749c2.m11876a(ErrorCode.ERROR_CODE_QR_FAIL_9104);
                            C20221e0 c20221e13 = C20221e0.f100007a;
                        }
                        AbstractC2763b.m11968a("登录期限已到，checkOnline确认离线，结束本次登录", null, 1, null);
                    }
                    if (zM79938b) {
                        z29 = false;
                    } else {
                        z29 = false;
                    }
                    if (!z29) {
                        if (z14) {
                        }
                        c2809v6.m12449d(j12);
                        long jElapsedRealtime7 = SystemClock.elapsedRealtime();
                        if (z14) {
                        }
                        if (z14) {
                        }
                        j15 = j10;
                        c2809v4 = c2809v6;
                        loopCheckQR$finishUnconfirmed(this, j15, queryQRResult, c2809v4, c2749c2, interfaceC16567l3);
                        return;
                    }
                    j14 = j10;
                    interfaceC16567l4 = interfaceC16567l3;
                    c2809v2 = c2809v6;
                    weChatService = this;
                    if (z13) {
                        c2809v2.m12446b();
                    } else {
                        c2809v2.m12446b();
                    }
                    if (z29) {
                        AbstractC2763b.m11968a("[LoginPoll] session=" + j14 + " 保留登录会话，等待下一次核实 unknownRounds=" + c2809v2.m12443a() + "/3", null, 1, null);
                        obj = LoopEvent.Continue.INSTANCE;
                    } else if (z22) {
                        obj = LoopEvent.Continue.INSTANCE;
                    } else {
                        if (z23 == 0) {
                            if (loginCheckResult2 == null) {
                                loginCheckResult3 = new LoginCheckResult((Integer) null, (Integer) null, (String) null, (String) null, (LoginCheckData) null, 31, (C15509j) null);
                            } else {
                                loginCheckResult3 = loginCheckResult2;
                            }
                            if (zM79938b) {
                                if (zM79938b) {
                                    if (zM79938b) {
                                        if (zM79938b) {
                                        }
                                        if (!zM79938b) {
                                            AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                        }
                                        strQueryAppId = queryQRResult.queryAppId();
                                        if (strQueryAppId.length() == 0) {
                                            strQueryAppId = AbstractC2799q.m12386e();
                                        }
                                        final String str110 = strQueryAppId;
                                        c2813x = weChatService.loginSessionGuard;
                                        final long j1114 = j14;
                                        c2749c3 = c2749c2;
                                        final CheckOnlineLoginInfo checkOnlineLoginInfo18 = checkOnlineLoginInfoM12229a;
                                        interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                            @Override // no.InterfaceC16556a
                                            public final Object invoke() {
                                                return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo18, loginCheckResult3, str110, this, c2749c3, interfaceC16556a, j1114, interfaceC16567l2);
                                            }
                                        };
                                        j15 = j1114;
                                        if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                            return;
                                        } else {
                                            obj = LoopEvent.End.INSTANCE;
                                        }
                                    } else {
                                        if (zM79938b) {
                                        }
                                        if (!zM79938b) {
                                            AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                        }
                                        strQueryAppId = queryQRResult.queryAppId();
                                        if (strQueryAppId.length() == 0) {
                                            strQueryAppId = AbstractC2799q.m12386e();
                                        }
                                        final String str111 = strQueryAppId;
                                        c2813x = weChatService.loginSessionGuard;
                                        final long j1115 = j14;
                                        c2749c3 = c2749c2;
                                        final CheckOnlineLoginInfo checkOnlineLoginInfo19 = checkOnlineLoginInfoM12229a;
                                        interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                            @Override // no.InterfaceC16556a
                                            public final Object invoke() {
                                                return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo19, loginCheckResult3, str111, this, c2749c3, interfaceC16556a, j1115, interfaceC16567l2);
                                            }
                                        };
                                        j15 = j1115;
                                        if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                            return;
                                        } else {
                                            obj = LoopEvent.End.INSTANCE;
                                        }
                                    }
                                } else if (zM79938b) {
                                    if (zM79938b) {
                                    }
                                    if (!zM79938b) {
                                        AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                    }
                                    strQueryAppId = queryQRResult.queryAppId();
                                    if (strQueryAppId.length() == 0) {
                                        strQueryAppId = AbstractC2799q.m12386e();
                                    }
                                    final String str112 = strQueryAppId;
                                    c2813x = weChatService.loginSessionGuard;
                                    final long j1116 = j14;
                                    c2749c3 = c2749c2;
                                    final CheckOnlineLoginInfo checkOnlineLoginInfo110 = checkOnlineLoginInfoM12229a;
                                    interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                        @Override // no.InterfaceC16556a
                                        public final Object invoke() {
                                            return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo110, loginCheckResult3, str112, this, c2749c3, interfaceC16556a, j1116, interfaceC16567l2);
                                        }
                                    };
                                    j15 = j1116;
                                    if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                        return;
                                    } else {
                                        obj = LoopEvent.End.INSTANCE;
                                    }
                                } else {
                                    if (zM79938b) {
                                    }
                                    if (!zM79938b) {
                                        AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                    }
                                    strQueryAppId = queryQRResult.queryAppId();
                                    if (strQueryAppId.length() == 0) {
                                        strQueryAppId = AbstractC2799q.m12386e();
                                    }
                                    final String str113 = strQueryAppId;
                                    c2813x = weChatService.loginSessionGuard;
                                    final long j1117 = j14;
                                    c2749c3 = c2749c2;
                                    final CheckOnlineLoginInfo checkOnlineLoginInfo111 = checkOnlineLoginInfoM12229a;
                                    interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                        @Override // no.InterfaceC16556a
                                        public final Object invoke() {
                                            return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo111, loginCheckResult3, str113, this, c2749c3, interfaceC16556a, j1117, interfaceC16567l2);
                                        }
                                    };
                                    j15 = j1117;
                                    if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                        return;
                                    } else {
                                        obj = LoopEvent.End.INSTANCE;
                                    }
                                }
                            } else if (zM79938b) {
                                if (zM79938b) {
                                    if (zM79938b) {
                                    }
                                    if (!zM79938b) {
                                        AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                    }
                                    strQueryAppId = queryQRResult.queryAppId();
                                    if (strQueryAppId.length() == 0) {
                                        strQueryAppId = AbstractC2799q.m12386e();
                                    }
                                    final String str114 = strQueryAppId;
                                    c2813x = weChatService.loginSessionGuard;
                                    final long j1118 = j14;
                                    c2749c3 = c2749c2;
                                    final CheckOnlineLoginInfo checkOnlineLoginInfo112 = checkOnlineLoginInfoM12229a;
                                    interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                        @Override // no.InterfaceC16556a
                                        public final Object invoke() {
                                            return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo112, loginCheckResult3, str114, this, c2749c3, interfaceC16556a, j1118, interfaceC16567l2);
                                        }
                                    };
                                    j15 = j1118;
                                    if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                        return;
                                    } else {
                                        obj = LoopEvent.End.INSTANCE;
                                    }
                                } else {
                                    if (zM79938b) {
                                    }
                                    if (!zM79938b) {
                                        AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                    }
                                    strQueryAppId = queryQRResult.queryAppId();
                                    if (strQueryAppId.length() == 0) {
                                        strQueryAppId = AbstractC2799q.m12386e();
                                    }
                                    final String str115 = strQueryAppId;
                                    c2813x = weChatService.loginSessionGuard;
                                    final long j1119 = j14;
                                    c2749c3 = c2749c2;
                                    final CheckOnlineLoginInfo checkOnlineLoginInfo113 = checkOnlineLoginInfoM12229a;
                                    interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                        @Override // no.InterfaceC16556a
                                        public final Object invoke() {
                                            return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo113, loginCheckResult3, str115, this, c2749c3, interfaceC16556a, j1119, interfaceC16567l2);
                                        }
                                    };
                                    j15 = j1119;
                                    if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                        return;
                                    } else {
                                        obj = LoopEvent.End.INSTANCE;
                                    }
                                }
                            } else if (zM79938b) {
                                if (zM79938b) {
                                }
                                if (!zM79938b) {
                                    AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                }
                                strQueryAppId = queryQRResult.queryAppId();
                                if (strQueryAppId.length() == 0) {
                                    strQueryAppId = AbstractC2799q.m12386e();
                                }
                                final String str116 = strQueryAppId;
                                c2813x = weChatService.loginSessionGuard;
                                final long j11110 = j14;
                                c2749c3 = c2749c2;
                                final CheckOnlineLoginInfo checkOnlineLoginInfo114 = checkOnlineLoginInfoM12229a;
                                interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                    @Override // no.InterfaceC16556a
                                    public final Object invoke() {
                                        return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo114, loginCheckResult3, str116, this, c2749c3, interfaceC16556a, j11110, interfaceC16567l2);
                                    }
                                };
                                j15 = j11110;
                                if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                    return;
                                } else {
                                    obj = LoopEvent.End.INSTANCE;
                                }
                            } else {
                                if (zM79938b) {
                                }
                                if (!zM79938b) {
                                    AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                }
                                strQueryAppId = queryQRResult.queryAppId();
                                if (strQueryAppId.length() == 0) {
                                    strQueryAppId = AbstractC2799q.m12386e();
                                }
                                final String str117 = strQueryAppId;
                                c2813x = weChatService.loginSessionGuard;
                                final long j11111 = j14;
                                c2749c3 = c2749c2;
                                final CheckOnlineLoginInfo checkOnlineLoginInfo115 = checkOnlineLoginInfoM12229a;
                                interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                    @Override // no.InterfaceC16556a
                                    public final Object invoke() {
                                        return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo115, loginCheckResult3, str117, this, c2749c3, interfaceC16556a, j11111, interfaceC16567l2);
                                    }
                                };
                                j15 = j11111;
                                if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                    return;
                                } else {
                                    obj = LoopEvent.End.INSTANCE;
                                }
                            }
                        } else {
                            if (loginCheckResult2 == null) {
                                loginCheckResult3 = new LoginCheckResult((Integer) null, (Integer) null, (String) null, (String) null, (LoginCheckData) null, 31, (C15509j) null);
                            } else {
                                loginCheckResult3 = loginCheckResult2;
                            }
                            if (zM79938b) {
                                if (zM79938b) {
                                    if (zM79938b) {
                                        if (zM79938b) {
                                        }
                                        if (!zM79938b) {
                                            AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                        }
                                        strQueryAppId = queryQRResult.queryAppId();
                                        if (strQueryAppId.length() == 0) {
                                            strQueryAppId = AbstractC2799q.m12386e();
                                        }
                                        final String str118 = strQueryAppId;
                                        c2813x = weChatService.loginSessionGuard;
                                        final long j11112 = j14;
                                        c2749c3 = c2749c2;
                                        final CheckOnlineLoginInfo checkOnlineLoginInfo116 = checkOnlineLoginInfoM12229a;
                                        interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                            @Override // no.InterfaceC16556a
                                            public final Object invoke() {
                                                return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo116, loginCheckResult3, str118, this, c2749c3, interfaceC16556a, j11112, interfaceC16567l2);
                                            }
                                        };
                                        j15 = j11112;
                                        if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                            return;
                                        } else {
                                            obj = LoopEvent.End.INSTANCE;
                                        }
                                    } else {
                                        if (zM79938b) {
                                        }
                                        if (!zM79938b) {
                                            AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                        }
                                        strQueryAppId = queryQRResult.queryAppId();
                                        if (strQueryAppId.length() == 0) {
                                            strQueryAppId = AbstractC2799q.m12386e();
                                        }
                                        final String str119 = strQueryAppId;
                                        c2813x = weChatService.loginSessionGuard;
                                        final long j11113 = j14;
                                        c2749c3 = c2749c2;
                                        final CheckOnlineLoginInfo checkOnlineLoginInfo117 = checkOnlineLoginInfoM12229a;
                                        interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                            @Override // no.InterfaceC16556a
                                            public final Object invoke() {
                                                return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo117, loginCheckResult3, str119, this, c2749c3, interfaceC16556a, j11113, interfaceC16567l2);
                                            }
                                        };
                                        j15 = j11113;
                                        if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                            return;
                                        } else {
                                            obj = LoopEvent.End.INSTANCE;
                                        }
                                    }
                                } else if (zM79938b) {
                                    if (zM79938b) {
                                    }
                                    if (!zM79938b) {
                                        AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                    }
                                    strQueryAppId = queryQRResult.queryAppId();
                                    if (strQueryAppId.length() == 0) {
                                        strQueryAppId = AbstractC2799q.m12386e();
                                    }
                                    final String str1110 = strQueryAppId;
                                    c2813x = weChatService.loginSessionGuard;
                                    final long j11114 = j14;
                                    c2749c3 = c2749c2;
                                    final CheckOnlineLoginInfo checkOnlineLoginInfo118 = checkOnlineLoginInfoM12229a;
                                    interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                        @Override // no.InterfaceC16556a
                                        public final Object invoke() {
                                            return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo118, loginCheckResult3, str1110, this, c2749c3, interfaceC16556a, j11114, interfaceC16567l2);
                                        }
                                    };
                                    j15 = j11114;
                                    if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                        return;
                                    } else {
                                        obj = LoopEvent.End.INSTANCE;
                                    }
                                } else {
                                    if (zM79938b) {
                                    }
                                    if (!zM79938b) {
                                        AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                    }
                                    strQueryAppId = queryQRResult.queryAppId();
                                    if (strQueryAppId.length() == 0) {
                                        strQueryAppId = AbstractC2799q.m12386e();
                                    }
                                    final String str1111 = strQueryAppId;
                                    c2813x = weChatService.loginSessionGuard;
                                    final long j11115 = j14;
                                    c2749c3 = c2749c2;
                                    final CheckOnlineLoginInfo checkOnlineLoginInfo119 = checkOnlineLoginInfoM12229a;
                                    interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                        @Override // no.InterfaceC16556a
                                        public final Object invoke() {
                                            return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo119, loginCheckResult3, str1111, this, c2749c3, interfaceC16556a, j11115, interfaceC16567l2);
                                        }
                                    };
                                    j15 = j11115;
                                    if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                        return;
                                    } else {
                                        obj = LoopEvent.End.INSTANCE;
                                    }
                                }
                            } else if (zM79938b) {
                                if (zM79938b) {
                                    if (zM79938b) {
                                    }
                                    if (!zM79938b) {
                                        AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                    }
                                    strQueryAppId = queryQRResult.queryAppId();
                                    if (strQueryAppId.length() == 0) {
                                        strQueryAppId = AbstractC2799q.m12386e();
                                    }
                                    final String str1112 = strQueryAppId;
                                    c2813x = weChatService.loginSessionGuard;
                                    final long j11116 = j14;
                                    c2749c3 = c2749c2;
                                    final CheckOnlineLoginInfo checkOnlineLoginInfo1110 = checkOnlineLoginInfoM12229a;
                                    interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                        @Override // no.InterfaceC16556a
                                        public final Object invoke() {
                                            return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo1110, loginCheckResult3, str1112, this, c2749c3, interfaceC16556a, j11116, interfaceC16567l2);
                                        }
                                    };
                                    j15 = j11116;
                                    if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                        return;
                                    } else {
                                        obj = LoopEvent.End.INSTANCE;
                                    }
                                } else {
                                    if (zM79938b) {
                                    }
                                    if (!zM79938b) {
                                        AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                    }
                                    strQueryAppId = queryQRResult.queryAppId();
                                    if (strQueryAppId.length() == 0) {
                                        strQueryAppId = AbstractC2799q.m12386e();
                                    }
                                    final String str1113 = strQueryAppId;
                                    c2813x = weChatService.loginSessionGuard;
                                    final long j11117 = j14;
                                    c2749c3 = c2749c2;
                                    final CheckOnlineLoginInfo checkOnlineLoginInfo1111 = checkOnlineLoginInfoM12229a;
                                    interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                        @Override // no.InterfaceC16556a
                                        public final Object invoke() {
                                            return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo1111, loginCheckResult3, str1113, this, c2749c3, interfaceC16556a, j11117, interfaceC16567l2);
                                        }
                                    };
                                    j15 = j11117;
                                    if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                        return;
                                    } else {
                                        obj = LoopEvent.End.INSTANCE;
                                    }
                                }
                            } else if (zM79938b) {
                                if (zM79938b) {
                                }
                                if (!zM79938b) {
                                    AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                }
                                strQueryAppId = queryQRResult.queryAppId();
                                if (strQueryAppId.length() == 0) {
                                    strQueryAppId = AbstractC2799q.m12386e();
                                }
                                final String str1114 = strQueryAppId;
                                c2813x = weChatService.loginSessionGuard;
                                final long j11118 = j14;
                                c2749c3 = c2749c2;
                                final CheckOnlineLoginInfo checkOnlineLoginInfo1112 = checkOnlineLoginInfoM12229a;
                                interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                    @Override // no.InterfaceC16556a
                                    public final Object invoke() {
                                        return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo1112, loginCheckResult3, str1114, this, c2749c3, interfaceC16556a, j11118, interfaceC16567l2);
                                    }
                                };
                                j15 = j11118;
                                if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                    return;
                                } else {
                                    obj = LoopEvent.End.INSTANCE;
                                }
                            } else {
                                if (zM79938b) {
                                }
                                if (!zM79938b) {
                                    AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                }
                                strQueryAppId = queryQRResult.queryAppId();
                                if (strQueryAppId.length() == 0) {
                                    strQueryAppId = AbstractC2799q.m12386e();
                                }
                                final String str1115 = strQueryAppId;
                                c2813x = weChatService.loginSessionGuard;
                                final long j11119 = j14;
                                c2749c3 = c2749c2;
                                final CheckOnlineLoginInfo checkOnlineLoginInfo1113 = checkOnlineLoginInfoM12229a;
                                interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                    @Override // no.InterfaceC16556a
                                    public final Object invoke() {
                                        return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo1113, loginCheckResult3, str1115, this, c2749c3, interfaceC16556a, j11119, interfaceC16567l2);
                                    }
                                };
                                j15 = j11119;
                                if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                    return;
                                } else {
                                    obj = LoopEvent.End.INSTANCE;
                                }
                            }
                        }
                        AbstractC2763b.m11968a("Ws event = " + obj, null, 1, null);
                        if (C15526s.m79938b(obj, LoopEvent.Continue.INSTANCE)) {
                            if (C15526s.m79938b(obj, LoopEvent.FAIL.INSTANCE)) {
                                AbstractC2789l.m12304a(this.loginSessionGuard, j15, queryQRResult.queryAppId(), new InterfaceC16556a() { // from class: f8.g0
                                    @Override // no.InterfaceC16556a
                                    public final Object invoke() {
                                        return WeChatService.m11741e(this.f76118a, c2749c3, interfaceC16567l4);
                                    }
                                });
                                return;
                            }
                            if (C15526s.m79938b(obj, LoopEvent.LoginCanceled.INSTANCE)) {
                                AbstractC2789l.m12304a(this.loginSessionGuard, j15, queryQRResult.queryAppId(), new InterfaceC16556a() { // from class: f8.s
                                    @Override // no.InterfaceC16556a
                                    public final Object invoke() {
                                        return WeChatService.m11751o(this.f76137a, c2749c3, interfaceC16567l4);
                                    }
                                });
                                return;
                            }
                            if (C15526s.m79938b(obj, LoopEvent.End.INSTANCE)) {
                                C16666h.m83504a();
                                return;
                            } else {
                                if (this.loginSessionGuard.m12507b(j15)) {
                                    return;
                                }
                                startHeart(j10);
                                startAutoHeart();
                                C20221e0 c20221e14 = C20221e0.f100007a;
                                return;
                            }
                        }
                        if (c2796o2 != null) {
                            z14 = false;
                        }
                        if (z22) {
                            weChatService2 = this;
                            C2809v c2809v11 = c2809v2;
                            c2809v3 = c2809v11;
                            C20847h.m97847b(null, weChatService2.new C2731d(j15, c2809v11, null), 1, null);
                        } else {
                            weChatService2 = this;
                            c2809v3 = c2809v2;
                        }
                        if (!weChatService2.loginSessionGuard.m12507b(j15)) {
                            return;
                        }
                        c15510j0.f83335a = t10;
                        c2809v5 = c2809v3;
                        z30 = z14;
                    }
                    j15 = j14;
                    c2749c3 = c2749c2;
                    AbstractC2763b.m11968a("Ws event = " + obj, null, 1, null);
                    if (C15526s.m79938b(obj, LoopEvent.Continue.INSTANCE)) {
                        if (C15526s.m79938b(obj, LoopEvent.FAIL.INSTANCE)) {
                            AbstractC2789l.m12304a(this.loginSessionGuard, j15, queryQRResult.queryAppId(), new InterfaceC16556a() { // from class: f8.g0
                                @Override // no.InterfaceC16556a
                                public final Object invoke() {
                                    return WeChatService.m11741e(this.f76118a, c2749c3, interfaceC16567l4);
                                }
                            });
                            return;
                        }
                        if (C15526s.m79938b(obj, LoopEvent.LoginCanceled.INSTANCE)) {
                            AbstractC2789l.m12304a(this.loginSessionGuard, j15, queryQRResult.queryAppId(), new InterfaceC16556a() { // from class: f8.s
                                @Override // no.InterfaceC16556a
                                public final Object invoke() {
                                    return WeChatService.m11751o(this.f76137a, c2749c3, interfaceC16567l4);
                                }
                            });
                            return;
                        }
                        if (C15526s.m79938b(obj, LoopEvent.End.INSTANCE)) {
                            C16666h.m83504a();
                            return;
                        } else {
                            if (this.loginSessionGuard.m12507b(j15)) {
                                return;
                            }
                            startHeart(j10);
                            startAutoHeart();
                            C20221e0 c20221e15 = C20221e0.f100007a;
                            return;
                        }
                    }
                    if (c2796o2 != null) {
                        z14 = false;
                    }
                    if (z22) {
                        weChatService2 = this;
                        C2809v c2809v12 = c2809v2;
                        c2809v3 = c2809v12;
                        C20847h.m97847b(null, weChatService2.new C2731d(j15, c2809v12, null), 1, null);
                    } else {
                        weChatService2 = this;
                        c2809v3 = c2809v2;
                    }
                    if (!weChatService2.loginSessionGuard.m12507b(j15)) {
                        return;
                    }
                    c15510j0.f83335a = t10;
                    c2809v5 = c2809v3;
                    z30 = z14;
                }
                C2773d c2773dM12168a3 = C2773d.f13165r.m12168a();
                strQueryAppId2 = queryQRResult.queryAppId();
                if (strQueryAppId2.length() == 0) {
                    strQueryAppId2 = AbstractC2799q.m12386e();
                }
                String str20 = strQueryAppId2;
                z14 = z10;
            } catch (Exception e14) {
                e = e14;
                z14 = z10;
            }
            z12 = true;
            if (z12) {
                c2809v6.m12445a(j11);
            }
            z13 = z12;
            AbstractC2763b.m11968a("[LoginPoll] session=" + j15 + " request=checkLogin finalCheck=" + z12 + " extraCheck=" + z10, null, 1, null);
            zM12603g = C2872d.f13555a.m12603g();
            if (!this.loginSessionGuard.m12507b(j15)) {
                return;
            }
            if (strM12089a == null) {
                loginCheckResult = null;
            } else {
                AbstractC16581b defaultJson4 = SerializationExtsKt.getDefaultJson();
                defaultJson4.m83166d();
                loginCheckResult = (LoginCheckResult) defaultJson4.m83163a(LoginCheckResult.Companion.serializer(), strM12089a);
            }
            if (loginCheckResult == null) {
                z16 = false;
            } else {
                z16 = false;
            }
            if (loginCheckResult == null) {
                z17 = false;
            } else {
                z17 = false;
            }
            if (loginCheckResult != null) {
                strSliderUrl = loginCheckResult.sliderUrl();
            } else {
                strSliderUrl = null;
            }
            if (strSliderUrl != null) {
                z18 = true;
            } else {
                z18 = true;
            }
            loginCheckResult2 = loginCheckResult;
            boolean z37 = !z18;
            if (loginCheckResult2 == null) {
                z19 = true;
            } else {
                z19 = true;
            }
            if (!z19) {
            }
            if (loginCheckResult2 != null) {
                numResultCode = loginCheckResult2.resultCode();
            } else {
                numResultCode = null;
            }
            if (loginCheckResult2 != null) {
                boolValueOf = Boolean.valueOf(loginCheckResult2.isScanning());
            } else {
                boolValueOf = null;
            }
            if (loginCheckResult2 != null) {
                boolValueOf2 = Boolean.valueOf(loginCheckResult2.isCanceled());
            } else {
                boolValueOf2 = null;
            }
            if (loginCheckResult2 != null) {
                boolValueOf3 = Boolean.valueOf(loginCheckResult2.hasLoginInfo());
            } else {
                boolValueOf3 = null;
            }
            if (loginCheckResult2 != null) {
                lExpiredTimeSeconds = loginCheckResult2.expiredTimeSeconds();
            } else {
                lExpiredTimeSeconds = null;
            }
            StringBuilder sb5 = new StringBuilder("[LoginPoll] session=");
            sb5.append(j15);
            Long l14 = l10;
            sb5.append(" resultCode=");
            sb5.append(numResultCode);
            sb5.append(" scanned=");
            sb5.append(boolValueOf);
            sb5.append(" canceled=");
            sb5.append(boolValueOf2);
            sb5.append(" loginInfo=");
            sb5.append(boolValueOf3);
            sb5.append(" slider=");
            sb5.append(z17);
            sb5.append(" hasSliderUrl=");
            sb5.append(z37);
            sb5.append(" autoSliding=");
            sb5.append(zM12603g);
            sb5.append(" remainingSeconds=");
            sb5.append(lExpiredTimeSeconds);
            sb5.append(" resultUnknown=");
            sb5.append(z19);
            AbstractC2763b.m11968a(sb5.toString(), null, 1, null);
            jElapsedRealtime = SystemClock.elapsedRealtime();
            if (loginCheckResult2 != null) {
                lExpiredTimeSeconds2 = loginCheckResult2.expiredTimeSeconds();
            } else {
                lExpiredTimeSeconds2 = null;
            }
            if (loginCheckResult2 == null) {
                z20 = false;
            } else {
                z20 = false;
            }
            if (z13) {
                z21 = false;
            } else {
                z21 = false;
            }
            if (z15) {
                j13 = jElapsedRealtime;
                c2796o1 = null;
            } else {
                j13 = jElapsedRealtime;
                c2796o1 = null;
            }
            if (c2796o1 == null) {
                z22 = false;
            } else {
                z22 = false;
            }
            if (c2796o1 == null) {
                if (z19) {
                    c2796o0M12357a = (C2796o0) c15510j0.f83335a;
                } else {
                    c2796o0M12357a = (C2796o0) c15510j0.f83335a;
                }
                t10 = c2796o0M12357a;
            } else {
                t10 = c2796o1;
            }
            if (c2796o1 != null) {
                AbstractC2763b.m11968a("[LoginPoll] session=" + j15 + " 恢复联网后继续原人工滑块 timeoutMillis=" + c2796o1.m12360b(), null, 1, null);
            } else if (!z19) {
                AbstractC2763b.m11968a("[LoginPoll] session=" + j15 + " 跨过等待扫码期限，采用首次扫码确认期限 remainingSeconds=" + lExpiredTimeSeconds2, null, 1, null);
            }
            if (lExpiredTimeSeconds2 != 0) {
                AbstractC2763b.m11968a("Ws 服务端返回二维码剩余有效期为 " + lExpiredTimeSeconds2 + " 秒", null, 1, null);
            }
            if (!z13) {
                z23 = false;
            } else {
                z23 = false;
            }
            if (z15) {
                z24 = false;
            } else {
                z24 = false;
            }
            if (z23) {
                z25 = true;
            } else {
                z25 = true;
            }
            c2767a = C2767a.f13136a;
            bVarM11998b = c2767a.m11998b();
            z26 = z25;
            boolean z38 = z19;
            long jM12444a4 = c2809v6.m12444a(SystemClock.elapsedRealtime(), l14);
            if (z26) {
                c2749c2 = c2749c;
                c2776e0M12129b = null;
            } else {
                c2749c2 = c2749c;
                c2776e0M12129b = null;
            }
            if (!this.loginSessionGuard.m12507b(j15)) {
                return;
            }
            c2796o2 = c2796o1;
            if (z26) {
                z27 = false;
                if (!C2767a.m11991a(c2767a, bVarM11998b, false, 2, null)) {
                }
                return;
            }
            z27 = false;
            if (c2776e0M12129b != null) {
                boolM12230b = c2776e0M12129b.m12230b();
            } else {
                boolM12230b = null;
            }
            if (c2776e0M12129b != null) {
                checkOnlineLoginInfoM12229a = c2776e0M12129b.m12229a();
            } else {
                checkOnlineLoginInfoM12229a = null;
            }
            zM79938b = C15526s.m79938b(boolM12230b, Boolean.TRUE);
            if (z23 == 0) {
                z28 = z27;
            } else {
                z28 = z27;
            }
            if (z26) {
                AbstractC2763b.m11968a("[LoginPoll] session=" + j15 + " checkOnline=" + boolM12230b, null, 1, null);
            }
            if (z23 != 0) {
                if (c2749c2 != null) {
                    c2749c2.m11876a(ErrorCode.ERROR_CODE_QR_FAIL_9104);
                    C20221e0 c20221e16 = C20221e0.f100007a;
                }
                AbstractC2763b.m11968a("登录期限已到，checkOnline确认离线，结束本次登录", null, 1, null);
            }
            if (zM79938b) {
                z29 = false;
            } else {
                z29 = false;
            }
            if (!z29) {
                if (z14) {
                }
                c2809v6.m12449d(j12);
                long jElapsedRealtime8 = SystemClock.elapsedRealtime();
                if (z14) {
                }
                if (z14) {
                }
                j15 = j10;
                c2809v4 = c2809v6;
                loopCheckQR$finishUnconfirmed(this, j15, queryQRResult, c2809v4, c2749c2, interfaceC16567l3);
                return;
            }
            j14 = j10;
            interfaceC16567l4 = interfaceC16567l3;
            c2809v2 = c2809v6;
            weChatService = this;
            if (z13) {
                c2809v2.m12446b();
            } else {
                c2809v2.m12446b();
            }
            if (z29) {
                AbstractC2763b.m11968a("[LoginPoll] session=" + j14 + " 保留登录会话，等待下一次核实 unknownRounds=" + c2809v2.m12443a() + "/3", null, 1, null);
                obj = LoopEvent.Continue.INSTANCE;
            } else if (z22) {
                obj = LoopEvent.Continue.INSTANCE;
            } else {
                if (z23 == 0) {
                    if (loginCheckResult2 == null) {
                        loginCheckResult3 = new LoginCheckResult((Integer) null, (Integer) null, (String) null, (String) null, (LoginCheckData) null, 31, (C15509j) null);
                    } else {
                        loginCheckResult3 = loginCheckResult2;
                    }
                    if (zM79938b) {
                        if (zM79938b) {
                            if (zM79938b) {
                                if (zM79938b) {
                                }
                                if (!zM79938b) {
                                    AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                }
                                strQueryAppId = queryQRResult.queryAppId();
                                if (strQueryAppId.length() == 0) {
                                    strQueryAppId = AbstractC2799q.m12386e();
                                }
                                final String str1116 = strQueryAppId;
                                c2813x = weChatService.loginSessionGuard;
                                final long j111110 = j14;
                                c2749c3 = c2749c2;
                                final CheckOnlineLoginInfo checkOnlineLoginInfo1114 = checkOnlineLoginInfoM12229a;
                                interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                    @Override // no.InterfaceC16556a
                                    public final Object invoke() {
                                        return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo1114, loginCheckResult3, str1116, this, c2749c3, interfaceC16556a, j111110, interfaceC16567l2);
                                    }
                                };
                                j15 = j111110;
                                if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                    return;
                                } else {
                                    obj = LoopEvent.End.INSTANCE;
                                }
                            } else {
                                if (zM79938b) {
                                }
                                if (!zM79938b) {
                                    AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                }
                                strQueryAppId = queryQRResult.queryAppId();
                                if (strQueryAppId.length() == 0) {
                                    strQueryAppId = AbstractC2799q.m12386e();
                                }
                                final String str1117 = strQueryAppId;
                                c2813x = weChatService.loginSessionGuard;
                                final long j111111 = j14;
                                c2749c3 = c2749c2;
                                final CheckOnlineLoginInfo checkOnlineLoginInfo1115 = checkOnlineLoginInfoM12229a;
                                interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                    @Override // no.InterfaceC16556a
                                    public final Object invoke() {
                                        return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo1115, loginCheckResult3, str1117, this, c2749c3, interfaceC16556a, j111111, interfaceC16567l2);
                                    }
                                };
                                j15 = j111111;
                                if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                    return;
                                } else {
                                    obj = LoopEvent.End.INSTANCE;
                                }
                            }
                        } else if (zM79938b) {
                            if (zM79938b) {
                            }
                            if (!zM79938b) {
                                AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                            }
                            strQueryAppId = queryQRResult.queryAppId();
                            if (strQueryAppId.length() == 0) {
                                strQueryAppId = AbstractC2799q.m12386e();
                            }
                            final String str1118 = strQueryAppId;
                            c2813x = weChatService.loginSessionGuard;
                            final long j111112 = j14;
                            c2749c3 = c2749c2;
                            final CheckOnlineLoginInfo checkOnlineLoginInfo1116 = checkOnlineLoginInfoM12229a;
                            interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                @Override // no.InterfaceC16556a
                                public final Object invoke() {
                                    return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo1116, loginCheckResult3, str1118, this, c2749c3, interfaceC16556a, j111112, interfaceC16567l2);
                                }
                            };
                            j15 = j111112;
                            if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                return;
                            } else {
                                obj = LoopEvent.End.INSTANCE;
                            }
                        } else {
                            if (zM79938b) {
                            }
                            if (!zM79938b) {
                                AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                            }
                            strQueryAppId = queryQRResult.queryAppId();
                            if (strQueryAppId.length() == 0) {
                                strQueryAppId = AbstractC2799q.m12386e();
                            }
                            final String str1119 = strQueryAppId;
                            c2813x = weChatService.loginSessionGuard;
                            final long j111113 = j14;
                            c2749c3 = c2749c2;
                            final CheckOnlineLoginInfo checkOnlineLoginInfo1117 = checkOnlineLoginInfoM12229a;
                            interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                @Override // no.InterfaceC16556a
                                public final Object invoke() {
                                    return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo1117, loginCheckResult3, str1119, this, c2749c3, interfaceC16556a, j111113, interfaceC16567l2);
                                }
                            };
                            j15 = j111113;
                            if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                return;
                            } else {
                                obj = LoopEvent.End.INSTANCE;
                            }
                        }
                    } else if (zM79938b) {
                        if (zM79938b) {
                            if (zM79938b) {
                            }
                            if (!zM79938b) {
                                AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                            }
                            strQueryAppId = queryQRResult.queryAppId();
                            if (strQueryAppId.length() == 0) {
                                strQueryAppId = AbstractC2799q.m12386e();
                            }
                            final String str11110 = strQueryAppId;
                            c2813x = weChatService.loginSessionGuard;
                            final long j111114 = j14;
                            c2749c3 = c2749c2;
                            final CheckOnlineLoginInfo checkOnlineLoginInfo1118 = checkOnlineLoginInfoM12229a;
                            interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                @Override // no.InterfaceC16556a
                                public final Object invoke() {
                                    return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo1118, loginCheckResult3, str11110, this, c2749c3, interfaceC16556a, j111114, interfaceC16567l2);
                                }
                            };
                            j15 = j111114;
                            if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                return;
                            } else {
                                obj = LoopEvent.End.INSTANCE;
                            }
                        } else {
                            if (zM79938b) {
                            }
                            if (!zM79938b) {
                                AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                            }
                            strQueryAppId = queryQRResult.queryAppId();
                            if (strQueryAppId.length() == 0) {
                                strQueryAppId = AbstractC2799q.m12386e();
                            }
                            final String str11111 = strQueryAppId;
                            c2813x = weChatService.loginSessionGuard;
                            final long j111115 = j14;
                            c2749c3 = c2749c2;
                            final CheckOnlineLoginInfo checkOnlineLoginInfo1119 = checkOnlineLoginInfoM12229a;
                            interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                @Override // no.InterfaceC16556a
                                public final Object invoke() {
                                    return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo1119, loginCheckResult3, str11111, this, c2749c3, interfaceC16556a, j111115, interfaceC16567l2);
                                }
                            };
                            j15 = j111115;
                            if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                return;
                            } else {
                                obj = LoopEvent.End.INSTANCE;
                            }
                        }
                    } else if (zM79938b) {
                        if (zM79938b) {
                        }
                        if (!zM79938b) {
                            AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                        }
                        strQueryAppId = queryQRResult.queryAppId();
                        if (strQueryAppId.length() == 0) {
                            strQueryAppId = AbstractC2799q.m12386e();
                        }
                        final String str11112 = strQueryAppId;
                        c2813x = weChatService.loginSessionGuard;
                        final long j111116 = j14;
                        c2749c3 = c2749c2;
                        final CheckOnlineLoginInfo checkOnlineLoginInfo11110 = checkOnlineLoginInfoM12229a;
                        interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                            @Override // no.InterfaceC16556a
                            public final Object invoke() {
                                return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo11110, loginCheckResult3, str11112, this, c2749c3, interfaceC16556a, j111116, interfaceC16567l2);
                            }
                        };
                        j15 = j111116;
                        if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                            return;
                        } else {
                            obj = LoopEvent.End.INSTANCE;
                        }
                    } else {
                        if (zM79938b) {
                        }
                        if (!zM79938b) {
                            AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                        }
                        strQueryAppId = queryQRResult.queryAppId();
                        if (strQueryAppId.length() == 0) {
                            strQueryAppId = AbstractC2799q.m12386e();
                        }
                        final String str11113 = strQueryAppId;
                        c2813x = weChatService.loginSessionGuard;
                        final long j111117 = j14;
                        c2749c3 = c2749c2;
                        final CheckOnlineLoginInfo checkOnlineLoginInfo11111 = checkOnlineLoginInfoM12229a;
                        interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                            @Override // no.InterfaceC16556a
                            public final Object invoke() {
                                return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo11111, loginCheckResult3, str11113, this, c2749c3, interfaceC16556a, j111117, interfaceC16567l2);
                            }
                        };
                        j15 = j111117;
                        if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                            return;
                        } else {
                            obj = LoopEvent.End.INSTANCE;
                        }
                    }
                } else {
                    if (loginCheckResult2 == null) {
                        loginCheckResult3 = new LoginCheckResult((Integer) null, (Integer) null, (String) null, (String) null, (LoginCheckData) null, 31, (C15509j) null);
                    } else {
                        loginCheckResult3 = loginCheckResult2;
                    }
                    if (zM79938b) {
                        if (zM79938b) {
                            if (zM79938b) {
                                if (zM79938b) {
                                }
                                if (!zM79938b) {
                                    AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                }
                                strQueryAppId = queryQRResult.queryAppId();
                                if (strQueryAppId.length() == 0) {
                                    strQueryAppId = AbstractC2799q.m12386e();
                                }
                                final String str11114 = strQueryAppId;
                                c2813x = weChatService.loginSessionGuard;
                                final long j111118 = j14;
                                c2749c3 = c2749c2;
                                final CheckOnlineLoginInfo checkOnlineLoginInfo11112 = checkOnlineLoginInfoM12229a;
                                interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                    @Override // no.InterfaceC16556a
                                    public final Object invoke() {
                                        return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo11112, loginCheckResult3, str11114, this, c2749c3, interfaceC16556a, j111118, interfaceC16567l2);
                                    }
                                };
                                j15 = j111118;
                                if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                    return;
                                } else {
                                    obj = LoopEvent.End.INSTANCE;
                                }
                            } else {
                                if (zM79938b) {
                                }
                                if (!zM79938b) {
                                    AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                                }
                                strQueryAppId = queryQRResult.queryAppId();
                                if (strQueryAppId.length() == 0) {
                                    strQueryAppId = AbstractC2799q.m12386e();
                                }
                                final String str11115 = strQueryAppId;
                                c2813x = weChatService.loginSessionGuard;
                                final long j111119 = j14;
                                c2749c3 = c2749c2;
                                final CheckOnlineLoginInfo checkOnlineLoginInfo11113 = checkOnlineLoginInfoM12229a;
                                interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                    @Override // no.InterfaceC16556a
                                    public final Object invoke() {
                                        return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo11113, loginCheckResult3, str11115, this, c2749c3, interfaceC16556a, j111119, interfaceC16567l2);
                                    }
                                };
                                j15 = j111119;
                                if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                    return;
                                } else {
                                    obj = LoopEvent.End.INSTANCE;
                                }
                            }
                        } else if (zM79938b) {
                            if (zM79938b) {
                            }
                            if (!zM79938b) {
                                AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                            }
                            strQueryAppId = queryQRResult.queryAppId();
                            if (strQueryAppId.length() == 0) {
                                strQueryAppId = AbstractC2799q.m12386e();
                            }
                            final String str11116 = strQueryAppId;
                            c2813x = weChatService.loginSessionGuard;
                            final long j1111110 = j14;
                            c2749c3 = c2749c2;
                            final CheckOnlineLoginInfo checkOnlineLoginInfo11114 = checkOnlineLoginInfoM12229a;
                            interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                @Override // no.InterfaceC16556a
                                public final Object invoke() {
                                    return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo11114, loginCheckResult3, str11116, this, c2749c3, interfaceC16556a, j1111110, interfaceC16567l2);
                                }
                            };
                            j15 = j1111110;
                            if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                return;
                            } else {
                                obj = LoopEvent.End.INSTANCE;
                            }
                        } else {
                            if (zM79938b) {
                            }
                            if (!zM79938b) {
                                AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                            }
                            strQueryAppId = queryQRResult.queryAppId();
                            if (strQueryAppId.length() == 0) {
                                strQueryAppId = AbstractC2799q.m12386e();
                            }
                            final String str11117 = strQueryAppId;
                            c2813x = weChatService.loginSessionGuard;
                            final long j1111111 = j14;
                            c2749c3 = c2749c2;
                            final CheckOnlineLoginInfo checkOnlineLoginInfo11115 = checkOnlineLoginInfoM12229a;
                            interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                @Override // no.InterfaceC16556a
                                public final Object invoke() {
                                    return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo11115, loginCheckResult3, str11117, this, c2749c3, interfaceC16556a, j1111111, interfaceC16567l2);
                                }
                            };
                            j15 = j1111111;
                            if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                return;
                            } else {
                                obj = LoopEvent.End.INSTANCE;
                            }
                        }
                    } else if (zM79938b) {
                        if (zM79938b) {
                            if (zM79938b) {
                            }
                            if (!zM79938b) {
                                AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                            }
                            strQueryAppId = queryQRResult.queryAppId();
                            if (strQueryAppId.length() == 0) {
                                strQueryAppId = AbstractC2799q.m12386e();
                            }
                            final String str11118 = strQueryAppId;
                            c2813x = weChatService.loginSessionGuard;
                            final long j1111112 = j14;
                            c2749c3 = c2749c2;
                            final CheckOnlineLoginInfo checkOnlineLoginInfo11116 = checkOnlineLoginInfoM12229a;
                            interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                @Override // no.InterfaceC16556a
                                public final Object invoke() {
                                    return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo11116, loginCheckResult3, str11118, this, c2749c3, interfaceC16556a, j1111112, interfaceC16567l2);
                                }
                            };
                            j15 = j1111112;
                            if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                return;
                            } else {
                                obj = LoopEvent.End.INSTANCE;
                            }
                        } else {
                            if (zM79938b) {
                            }
                            if (!zM79938b) {
                                AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                            }
                            strQueryAppId = queryQRResult.queryAppId();
                            if (strQueryAppId.length() == 0) {
                                strQueryAppId = AbstractC2799q.m12386e();
                            }
                            final String str11119 = strQueryAppId;
                            c2813x = weChatService.loginSessionGuard;
                            final long j1111113 = j14;
                            c2749c3 = c2749c2;
                            final CheckOnlineLoginInfo checkOnlineLoginInfo11117 = checkOnlineLoginInfoM12229a;
                            interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                                @Override // no.InterfaceC16556a
                                public final Object invoke() {
                                    return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo11117, loginCheckResult3, str11119, this, c2749c3, interfaceC16556a, j1111113, interfaceC16567l2);
                                }
                            };
                            j15 = j1111113;
                            if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                                return;
                            } else {
                                obj = LoopEvent.End.INSTANCE;
                            }
                        }
                    } else if (zM79938b) {
                        if (zM79938b) {
                        }
                        if (!zM79938b) {
                            AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                        }
                        strQueryAppId = queryQRResult.queryAppId();
                        if (strQueryAppId.length() == 0) {
                            strQueryAppId = AbstractC2799q.m12386e();
                        }
                        final String str111110 = strQueryAppId;
                        c2813x = weChatService.loginSessionGuard;
                        final long j1111114 = j14;
                        c2749c3 = c2749c2;
                        final CheckOnlineLoginInfo checkOnlineLoginInfo11118 = checkOnlineLoginInfoM12229a;
                        interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                            @Override // no.InterfaceC16556a
                            public final Object invoke() {
                                return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo11118, loginCheckResult3, str111110, this, c2749c3, interfaceC16556a, j1111114, interfaceC16567l2);
                            }
                        };
                        j15 = j1111114;
                        if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                            return;
                        } else {
                            obj = LoopEvent.End.INSTANCE;
                        }
                    } else {
                        if (zM79938b) {
                        }
                        if (!zM79938b) {
                            AbstractC2763b.m11968a("Ws checkLogin 顶层返回 " + loginCheckResult3.resultCode() + "，但内层 status=2 且登录身份完整，按登录成功处理", null, 1, null);
                        }
                        strQueryAppId = queryQRResult.queryAppId();
                        if (strQueryAppId.length() == 0) {
                            strQueryAppId = AbstractC2799q.m12386e();
                        }
                        final String str111111 = strQueryAppId;
                        c2813x = weChatService.loginSessionGuard;
                        final long j1111115 = j14;
                        c2749c3 = c2749c2;
                        final CheckOnlineLoginInfo checkOnlineLoginInfo11119 = checkOnlineLoginInfoM12229a;
                        interfaceC16556a3 = new InterfaceC16556a() { // from class: f8.f0
                            @Override // no.InterfaceC16556a
                            public final Object invoke() {
                                return WeChatService.m11743g(zM79938b, checkOnlineLoginInfo11119, loginCheckResult3, str111111, this, c2749c3, interfaceC16556a, j1111115, interfaceC16567l2);
                            }
                        };
                        j15 = j1111115;
                        if (!c2813x.m12504a(j15, interfaceC16556a3)) {
                            return;
                        } else {
                            obj = LoopEvent.End.INSTANCE;
                        }
                    }
                }
                AbstractC2763b.m11968a("Ws event = " + obj, null, 1, null);
                if (C15526s.m79938b(obj, LoopEvent.Continue.INSTANCE)) {
                    if (C15526s.m79938b(obj, LoopEvent.FAIL.INSTANCE)) {
                        AbstractC2789l.m12304a(this.loginSessionGuard, j15, queryQRResult.queryAppId(), new InterfaceC16556a() { // from class: f8.g0
                            @Override // no.InterfaceC16556a
                            public final Object invoke() {
                                return WeChatService.m11741e(this.f76118a, c2749c3, interfaceC16567l4);
                            }
                        });
                        return;
                    }
                    if (C15526s.m79938b(obj, LoopEvent.LoginCanceled.INSTANCE)) {
                        AbstractC2789l.m12304a(this.loginSessionGuard, j15, queryQRResult.queryAppId(), new InterfaceC16556a() { // from class: f8.s
                            @Override // no.InterfaceC16556a
                            public final Object invoke() {
                                return WeChatService.m11751o(this.f76137a, c2749c3, interfaceC16567l4);
                            }
                        });
                        return;
                    }
                    if (C15526s.m79938b(obj, LoopEvent.End.INSTANCE)) {
                        C16666h.m83504a();
                        return;
                    } else {
                        if (this.loginSessionGuard.m12507b(j15)) {
                            return;
                        }
                        startHeart(j10);
                        startAutoHeart();
                        C20221e0 c20221e17 = C20221e0.f100007a;
                        return;
                    }
                }
                if (c2796o2 != null) {
                    z14 = false;
                }
                if (z22) {
                    weChatService2 = this;
                    C2809v c2809v13 = c2809v2;
                    c2809v3 = c2809v13;
                    C20847h.m97847b(null, weChatService2.new C2731d(j15, c2809v13, null), 1, null);
                } else {
                    weChatService2 = this;
                    c2809v3 = c2809v2;
                }
                if (!weChatService2.loginSessionGuard.m12507b(j15)) {
                    return;
                }
                c15510j0.f83335a = t10;
                c2809v5 = c2809v3;
                z30 = z14;
            }
            j15 = j14;
            c2749c3 = c2749c2;
            AbstractC2763b.m11968a("Ws event = " + obj, null, 1, null);
            if (C15526s.m79938b(obj, LoopEvent.Continue.INSTANCE)) {
                if (C15526s.m79938b(obj, LoopEvent.FAIL.INSTANCE)) {
                    AbstractC2789l.m12304a(this.loginSessionGuard, j15, queryQRResult.queryAppId(), new InterfaceC16556a() { // from class: f8.g0
                        @Override // no.InterfaceC16556a
                        public final Object invoke() {
                            return WeChatService.m11741e(this.f76118a, c2749c3, interfaceC16567l4);
                        }
                    });
                    return;
                }
                if (C15526s.m79938b(obj, LoopEvent.LoginCanceled.INSTANCE)) {
                    AbstractC2789l.m12304a(this.loginSessionGuard, j15, queryQRResult.queryAppId(), new InterfaceC16556a() { // from class: f8.s
                        @Override // no.InterfaceC16556a
                        public final Object invoke() {
                            return WeChatService.m11751o(this.f76137a, c2749c3, interfaceC16567l4);
                        }
                    });
                    return;
                }
                if (C15526s.m79938b(obj, LoopEvent.End.INSTANCE)) {
                    C16666h.m83504a();
                    return;
                } else {
                    if (this.loginSessionGuard.m12507b(j15)) {
                        return;
                    }
                    startHeart(j10);
                    startAutoHeart();
                    C20221e0 c20221e18 = C20221e0.f100007a;
                    return;
                }
            }
            if (c2796o2 != null) {
                z14 = false;
            }
            if (z22) {
                weChatService2 = this;
                C2809v c2809v14 = c2809v2;
                c2809v3 = c2809v14;
                C20847h.m97847b(null, weChatService2.new C2731d(j15, c2809v14, null), 1, null);
            } else {
                weChatService2 = this;
                c2809v3 = c2809v2;
            }
            if (!weChatService2.loginSessionGuard.m12507b(j15)) {
                return;
            }
            c15510j0.f83335a = t10;
            c2809v5 = c2809v3;
            z30 = z14;
        }
    }

    private static final void loopCheckQR$finishUnconfirmed(final WeChatService weChatService, final long j10, QueryQRResult queryQRResult, final C2809v c2809v, final C2749c c2749c, final InterfaceC16567l<? super Integer, C20221e0> interfaceC16567l) {
        AbstractC2789l.m12306b(weChatService.loginSessionGuard, j10, queryQRResult.queryAppId(), new InterfaceC16556a() { // from class: f8.c0
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return WeChatService.m11747k(this.f76103a, j10, c2809v, c2749c, interfaceC16567l);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loopStartQueryQR(final long j10, final ProxyResult proxyResult, final InterfaceC16567l<? super String, C20221e0> interfaceC16567l, final InterfaceC16567l<? super String, C20221e0> interfaceC16567l2, final InterfaceC16556a<C20221e0> interfaceC16556a, final InterfaceC16567l<? super Integer, C20221e0> interfaceC16567l3, final InterfaceC16556a<C20221e0> interfaceC16556a2, final C2749c c2749c) throws Exception {
        CacheInfoResult cacheInfoResult;
        ProxyResult proxyResultCopy$default;
        Integer num;
        C2749c c2749c2 = c2749c;
        Integer numValueOf = Integer.valueOf(ErrorCode.ERROR_CODE_QR_FAILED);
        Integer numValueOf2 = Integer.valueOf(ErrorCode.ERROR_CODE_QR_FAIL_9104);
        if (this.loginSessionGuard.m12507b(j10)) {
            final String strM12392h = AbstractC2799q.m12392h();
            if (strM12392h.length() > 0) {
                C2767a c2767a = C2767a.f13136a;
                C2767a.b bVarM11993a = c2767a.m11993a();
                if (c2749c2 != null) {
                    c2749c2.m11880a(bVarM11993a.m12015f(), strM12392h);
                }
                C2773d.b bVar = C2773d.f13165r;
                final C2776e0 c2776e0M12129b = bVar.m12168a().m12129b(strM12392h, c2749c2, Long.valueOf(BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS));
                Boolean boolM12230b = c2776e0M12129b.m12230b();
                if (!this.loginSessionGuard.m12507b(j10)) {
                    return;
                }
                if (boolM12230b == null) {
                    C2773d.m12065a(bVar.m12168a(), bVarM11993a, (Boolean) null, false, 4, (Object) null);
                    int i10 = AbstractC2799q.m12376a(strM12392h) ? ErrorCode.ERROR_CODE_LOGIN_UNCONFIRMED : ErrorCode.ERROR_CODE_QR_FAIL_9104;
                    if (c2749c2 != null) {
                        C2749c.m11872a(c2749c2, Integer.valueOf(i10), "登录结果暂无法确认，请重试", (String) null, 4, (Object) null);
                    }
                    interfaceC16567l3.invoke(Integer.valueOf(i10));
                    return;
                }
                if (!boolM12230b.booleanValue()) {
                    if (c2749c2 != null) {
                        c2749c2.m11877a((Integer) null, "已有登录身份已离线");
                    }
                    bVar.m12168a().m12105a(bVarM11993a, Boolean.FALSE, true);
                    if (c2749c2 != null) {
                        C2749c.m11872a(c2749c2, numValueOf2, "登录流程失败", (String) null, 4, (Object) null);
                    }
                    interfaceC16567l3.invoke(numValueOf2);
                    return;
                }
                if (boolM12230b.booleanValue()) {
                    C2767a.m11992a(c2767a, bVarM11993a, false, new InterfaceC16556a() { // from class: f8.w
                        @Override // no.InterfaceC16556a
                        public final Object invoke() {
                            return WeChatService.m11746j(this.f76151a, j10, strM12392h, c2776e0M12129b, c2749c, interfaceC16556a, interfaceC16567l2);
                        }
                    }, 2, null);
                    return;
                }
                c2749c2 = c2749c;
            }
            String strM12396j = AbstractC2799q.m12396j();
            if (c2749c2 != null) {
                c2749c2.m11880a(strM12396j, strM12392h);
            }
            if (strM12396j.length() > 0) {
                String strM12152g = C2773d.f13165r.m12168a().m12152g(strM12396j);
                if (!this.loginSessionGuard.m12507b(j10)) {
                    return;
                }
                AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
                defaultJson.m83166d();
                cacheInfoResult = (CacheInfoResult) defaultJson.m83163a(CacheInfoResult.Companion.serializer(), strM12152g);
            } else {
                cacheInfoResult = null;
            }
            String strM12560a = AbstractC2865b.f13549a.m12560a(C2744b.f13014j.m11828a().m11824e());
            C20232n<String, String> c20232nQueryDeviceInfoByMap = cacheInfoResult != null ? cacheInfoResult.queryDeviceInfoByMap() : null;
            if (c20232nQueryDeviceInfoByMap == null) {
                proxyResultCopy$default = ProxyResult.copy$default(proxyResult, null, strM12560a, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 8388605, null);
            } else {
                proxyResultCopy$default = ProxyResult.copy$default(proxyResult, null, c20232nQueryDeviceInfoByMap.m95609d(), null, null, null, null, c20232nQueryDeviceInfoByMap.m95608c(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 8388541, null);
            }
            ProxyResult proxyResult2 = proxyResultCopy$default;
            C2773d.b bVar2 = C2773d.f13165r;
            final QueryQRResult queryQRResultM12085a = bVar2.m12168a().m12085a(proxyResult2, c2749c2);
            if (this.loginSessionGuard.m12507b(j10)) {
                if (AbstractC2768a0.m12018a(queryQRResultM12085a)) {
                    AbstractC2763b.m11968a("Ws 获取二维码返回 9104，清理已失效的本地身份", null, 1, null);
                    bVar2.m12168a().m12127a(true);
                    if (c2749c2 != null) {
                        C2749c.m11872a(c2749c2, numValueOf2, "登录流程失败", (String) null, 4, (Object) null);
                    }
                    interfaceC16567l3.invoke(numValueOf2);
                    return;
                }
                if (queryQRResultM12085a.isSucceed()) {
                    if (this.loginSessionGuard.m12504a(j10, new InterfaceC16556a() { // from class: f8.x
                        @Override // no.InterfaceC16556a
                        public final Object invoke() {
                            return WeChatService.m11738b(c2749c, queryQRResultM12085a, interfaceC16567l, this, j10, proxyResult, interfaceC16567l2, interfaceC16556a, interfaceC16567l3, interfaceC16556a2);
                        }
                    }) && this.loginSessionGuard.m12507b(j10)) {
                        loopCheckQR(j10, proxyResult2, queryQRResultM12085a, new C2796o0(SystemClock.elapsedRealtime(), 0L, false, false, 14, null), interfaceC16567l, interfaceC16567l2, interfaceC16556a, interfaceC16567l3, interfaceC16556a2, c2749c);
                        return;
                    }
                    return;
                }
                Thread.sleep(C19779a.m94350r(C19781c.m94383s(1, EnumC19782d.SECONDS)));
                if (this.loginSessionGuard.m12507b(j10)) {
                    if (c2749c != null) {
                        C2749c.m11872a(c2749c, numValueOf, "登录流程失败", (String) null, 4, (Object) null);
                        num = numValueOf;
                    } else {
                        num = numValueOf;
                    }
                    interfaceC16567l3.invoke(num);
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static C20221e0 m11749m(WeChatService weChatService, long j10, boolean z10) {
        weChatService.loginSessionGuard.m12503a(j10, z10);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: n */
    public static C20221e0 m11750n(WeChatService weChatService, ProxyResult proxyResult, C2811w.b bVar) {
        bVar.getClass();
        weChatService.queryQRServiceOnce(proxyResult, bVar.m12494b(), bVar.m12497e(), bVar.m12496d(), bVar.m12493a(), bVar.m12495c());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: o */
    public static C20221e0 m11751o(WeChatService weChatService, C2749c c2749c, InterfaceC16567l interfaceC16567l) {
        weChatService.stopCycleCheckQR();
        C2872d.f13555a.m12602e();
        if (c2749c != null) {
            c2749c.m11875a();
        }
        interfaceC16567l.invoke(101);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: p */
    public static C20221e0 m11752p(final WeChatService weChatService, long j10, final C2749c c2749c, final ProxyResult proxyResult, final InterfaceC16567l interfaceC16567l, final InterfaceC16567l interfaceC16567l2, final InterfaceC16556a interfaceC16556a, final InterfaceC16567l interfaceC16567l3, final InterfaceC16556a interfaceC16556a2) {
        weChatService.loginSessionGuard.m12504a(j10, new InterfaceC16556a() { // from class: f8.r
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return WeChatService.m11745i(c2749c, weChatService, proxyResult, interfaceC16567l, interfaceC16567l2, interfaceC16556a, interfaceC16567l3, interfaceC16556a2);
            }
        });
        return C20221e0.f100007a;
    }

    private final void queryQRServiceOnce(ProxyResult proxyResult, InterfaceC16567l<? super String, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2, InterfaceC16556a<C20221e0> interfaceC16556a, InterfaceC16567l<? super Integer, C20221e0> interfaceC16567l3, InterfaceC16556a<C20221e0> interfaceC16556a2) {
        String strM12386e = AbstractC2799q.m12386e();
        String strM12396j = AbstractC2799q.m12396j();
        AbstractC2763b.m11968a("Ws 是否存在缓存:appId = " + strM12386e + ", WxID = " + strM12396j, null, 1, null);
        if (AbstractC2789l.m12305a(strM12386e, strM12396j, new C2733f(this), new C2734g(this), new InterfaceC16556a() { // from class: f8.d0
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return WeChatService.m11740d(this.f76108a);
            }
        }, new C2735h(this), new C2736i(this), new C2737j(this), new InterfaceC16556a() { // from class: f8.e0
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return WeChatService.m11739c();
            }
        }, new C2738k(C2872d.f13555a))) {
            AbstractC2763b.m11968a("Ws appId 和 WxID 均为空，已重置旧登录运行态", null, 1, null);
        } else {
            C2773d.f13165r.m12168a().m12158l();
        }
        startQueryQR$default(this, proxyResult, interfaceC16567l, interfaceC16567l2, interfaceC16556a, interfaceC16567l3, interfaceC16556a2, null, 64, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetCount() {
        this.mCountSyncMsg = 1;
    }

    private final void startHeart(long j10) {
        synchronized (C2767a.f13136a.m12000d()) {
            if (this.loginSessionGuard.m12507b(j10)) {
                stopHeart();
                C2739l c2739l = new C2739l(AbstractC2799q.m12384d(), this, j10);
                this.mHearJob = c2739l;
                C14801w.m76708g(c2739l, 4);
                C20221e0 c20221e0 = C20221e0.f100007a;
            }
        }
    }

    public static /* synthetic */ void startMessageSync$default(WeChatService weChatService, MessageSyncBody messageSyncBody, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = weChatService.loginSessionGuard.m12505b();
        }
        weChatService.startMessageSync(messageSyncBody, j10);
    }

    private final void startQueryQR(ProxyResult proxyResult, InterfaceC16567l<? super String, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2, InterfaceC16556a<C20221e0> interfaceC16556a, InterfaceC16567l<? super Integer, C20221e0> interfaceC16567l3, InterfaceC16556a<C20221e0> interfaceC16556a2, C2749c c2749c) {
        cancelQrRequest();
        C2811w c2811w = C2811w.f13482a;
        c2811w.m12475b();
        C14801w.m76705d(this.mReLoggedJob);
        this.mReLoggedJob = null;
        stopHeart();
        stopMessageSync();
        final long jM12500a = this.loginSessionGuard.m12500a();
        c2811w.m12472a(new InterfaceC16567l() { // from class: f8.t
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return WeChatService.m11749m(this.f76140a, jM12500a, ((Boolean) obj).booleanValue());
            }
        }, new InterfaceC16556a() { // from class: f8.u
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return Boolean.valueOf(WeChatService.m11737a(this.f76142a, jM12500a));
            }
        });
        C2741n c2741n = new C2741n(jM12500a, proxyResult, interfaceC16567l, interfaceC16567l2, interfaceC16556a, interfaceC16567l3, interfaceC16556a2, c2749c);
        this.mJobTakeQR = c2741n;
        C14801w.m76708g(c2741n, 1);
    }

    public static /* synthetic */ void startQueryQR$default(WeChatService weChatService, ProxyResult proxyResult, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC16556a interfaceC16556a, InterfaceC16567l interfaceC16567l3, InterfaceC16556a interfaceC16556a2, C2749c c2749c, int i10, Object obj) {
        weChatService.startQueryQR(proxyResult, interfaceC16567l, interfaceC16567l2, interfaceC16556a, interfaceC16567l3, interfaceC16556a2, (i10 & 64) != 0 ? C2759m.f13121a.m11952a("login", C2773d.f13165r.m12168a().m12156i()) : c2749c);
    }

    private final void startReLogged(ProxyResult proxyResult, String str, InterfaceC16567l<? super String, C20221e0> interfaceC16567l, InterfaceC16556a<C20221e0> interfaceC16556a, InterfaceC16567l<? super Integer, C20221e0> interfaceC16567l2) {
        AbstractC2763b.m11968a("Ws 进入 startReLogged", null, 1, null);
        C14801w.m76705d(this.mReLoggedJob);
        C2742o c2742o = new C2742o(str, proxyResult, this, this.loginSessionGuard.m12505b(), interfaceC16567l2, interfaceC16556a, interfaceC16567l);
        this.mReLoggedJob = c2742o;
        C14801w.m76708g(c2742o, 1);
    }

    public final int getRandomNumber() {
        return this.mGenerator.nextInt(100);
    }

    public final boolean hasAccountSession$WeChat_release() {
        boolean z10;
        synchronized (C2767a.f13136a.m12000d()) {
            z10 = (this.mHearJob == null && this.mSyncJob == null) ? false : true;
        }
        return z10;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        intent.getClass();
        return this.binder;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        AbstractC2763b.m11968a("WeChatServiceLifecycle onCreate", null, 1, null);
        startForeground(2, createNotification());
        Object systemService = getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI);
        systemService.getClass();
        WifiManager.WifiLock wifiLockCreateWifiLock = ((WifiManager) systemService).createWifiLock(3, "Shell:WifiLock");
        this.wifiLock = wifiLockCreateWifiLock;
        if (wifiLockCreateWifiLock != null) {
            wifiLockCreateWifiLock.acquire();
        }
        Object systemService2 = getSystemService("power");
        systemService2.getClass();
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService2).newWakeLock(1, getPackageName() + ":ShellWakeLock");
        wakeLockNewWakeLock.acquire();
        this.wakeLock = wakeLockNewWakeLock;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        AbstractC2763b.m11968a("WeChatServiceLifecycle onDestroy", null, 1, null);
        WifiManager.WifiLock wifiLock = this.wifiLock;
        if (wifiLock != null) {
            wifiLock.release();
        }
        PowerManager.WakeLock wakeLock = this.wakeLock;
        if (wakeLock != null) {
            wakeLock.release();
        }
        stopAll();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        return 2;
    }

    public final void pauseAccountSession() {
        C2767a c2767a = C2767a.f13136a;
        synchronized (c2767a.m12000d()) {
            c2767a.m12003g();
            this.loginSessionGuard.m12508c();
            stopCycleCheckQR();
            C14801w.m76705d(this.mJobTakeQR);
            this.mJobTakeQR = null;
            C14801w.m76705d(this.mReLoggedJob);
            this.mReLoggedJob = null;
            stopHeart();
            stopMessageSync();
            resetCount();
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    public final void queryQRService(final ProxyResult proxyResult, InterfaceC16567l<? super String, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2, InterfaceC16556a<C20221e0> interfaceC16556a, InterfaceC16567l<? super Integer, C20221e0> interfaceC16567l3, InterfaceC16556a<C20221e0> interfaceC16556a2) {
        proxyResult.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        interfaceC16556a.getClass();
        interfaceC16567l3.getClass();
        interfaceC16556a2.getClass();
        C2811w.f13482a.m12471a(new C2811w.b(interfaceC16567l, interfaceC16567l2, interfaceC16556a, interfaceC16567l3, interfaceC16556a2), hasAccountSession$WeChat_release(), new InterfaceC16567l() { // from class: f8.b0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return WeChatService.m11750n(this.f76101a, proxyResult, (C2811w.b) obj);
            }
        });
    }

    public final void resumeAccountSession(String str) {
        str.getClass();
        if (C19614g0.m93923o0(str)) {
            return;
        }
        long jM12500a = this.loginSessionGuard.m12500a();
        startMessageSync(new MessageSyncBody(str, (Integer) null, (String) null, 6, (C15509j) null), jM12500a);
        startHeart(jM12500a);
    }

    public final void startAutoHeart() {
    }

    public final void startCycleCheckQR() {
        this.cycleCheckQR = true;
    }

    public final void startMessageSync(MessageSyncBody messageSyncBody, long j10) {
        messageSyncBody.getClass();
        synchronized (C2767a.f13136a.m12000d()) {
            if (this.loginSessionGuard.m12507b(j10)) {
                stopMessageSync();
                C2740m c2740m = new C2740m(j10, messageSyncBody);
                this.mSyncJob = c2740m;
                C14801w.m76708g(c2740m, 1);
                C20221e0 c20221e0 = C20221e0.f100007a;
            }
        }
    }

    public final void stopAll() {
        pauseAccountSession();
    }

    public final void stopCycleCheckQR() {
        this.cycleCheckQR = false;
    }

    public final void stopHeart() {
        synchronized (C2767a.f13136a.m12000d()) {
            try {
                C14801w.e<String> eVar = this.mHearJob;
                if (eVar != null) {
                    eVar.cancel();
                }
                C14801w.m76705d(this.mHearJob);
                this.mHearJob = null;
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void stopMessageSync() {
        synchronized (C2767a.f13136a.m12000d()) {
            try {
                C14801w.e<String> eVar = this.mSyncJob;
                if (eVar != null) {
                    eVar.cancel();
                }
                C14801w.m76705d(this.mSyncJob);
                this.mSyncJob = null;
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.WeChatService$a */
    public static final class C2728a {
        public /* synthetic */ C2728a(C15509j c15509j) {
            this();
        }

        public C2728a() {
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.WeChatService$l */
    public static final class C2739l extends C14801w.e {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f12992a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ WeChatService f12993b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f12994c;

        public C2739l(String str, WeChatService weChatService, long j10) {
            this.f12992a = str;
            this.f12993b = weChatService;
            this.f12994c = j10;
        }

        @Override // p409j8.C14801w.f
        public String doInBackground() throws InterruptedException {
            if (C19614g0.m93923o0(this.f12992a)) {
                return null;
            }
            while (!isCanceled() && this.f12993b.loginSessionGuard.m12507b(this.f12994c) && this.f12993b.hasCachedIdentity()) {
                C2767a.b bVarM11993a = C2767a.f13136a.m11993a();
                if (!C15526s.m79938b(bVarM11993a.m12010a(), this.f12992a)) {
                    return null;
                }
                C2773d.b bVar = C2773d.f13165r;
                C2776e0 c2776e0M12069b = C2773d.m12069b(bVar.m12168a(), this.f12992a, null, null, 6, null);
                if (isCanceled() || !this.f12993b.loginSessionGuard.m12507b(this.f12994c)) {
                    break;
                }
                C2773d.m12064a(bVar.m12168a(), bVarM11993a, c2776e0M12069b, false, 4, (Object) null);
                Thread.sleep(C19779a.m94350r(C19781c.m94383s(2, EnumC19782d.MINUTES)));
            }
            return null;
        }

        @Override // p409j8.C14801w.f
        public void onSuccess(String str) {
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.WeChatService$m */
    public static final class C2740m extends C14801w.e {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f12996b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MessageSyncBody f12997c;

        public C2740m(long j10, MessageSyncBody messageSyncBody) {
            this.f12996b = j10;
            this.f12997c = messageSyncBody;
        }

        @Override // p409j8.C14801w.f
        public String doInBackground() throws InterruptedException {
            while (!isCanceled() && WeChatService.this.loginSessionGuard.m12507b(this.f12996b) && WeChatService.this.hasCachedIdentity()) {
                C2767a.b bVarM11993a = C2767a.f13136a.m11993a();
                if (!C15526s.m79938b(bVarM11993a.m12010a(), this.f12997c.getWxid())) {
                    return null;
                }
                C2773d.b bVar = C2773d.f13165r;
                MessageSyncResult messageSyncResultM12084a = bVar.m12168a().m12084a(this.f12997c);
                if (isCanceled() || !WeChatService.this.loginSessionGuard.m12507b(this.f12996b)) {
                    break;
                }
                bVar.m12168a().m12104a(bVarM11993a, messageSyncResultM12084a);
                if (messageSyncResultM12084a != null && messageSyncResultM12084a.isSucceed()) {
                    bVar.m12168a().m12117a(messageSyncResultM12084a, this.f12997c.getWxid(), bVarM11993a);
                }
                Thread.sleep(AbstractC2768a0.m12016a());
            }
            return null;
        }

        @Override // p409j8.C14801w.f
        public void onSuccess(String str) {
        }
    }

    public final void startHeart() {
        startHeart(this.loginSessionGuard.m12505b());
    }
}
