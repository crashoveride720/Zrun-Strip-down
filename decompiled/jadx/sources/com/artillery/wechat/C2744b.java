package com.artillery.wechat;

import bo.InterfaceC2014e;
import co.C2524c;
import com.artillery.wechat.C2744b;
import com.artillery.wechat.base.Urls;
import com.artillery.wechat.diagnostics.C2749c;
import com.artillery.wechat.diagnostics.C2759m;
import com.artillery.wechat.exts.AbstractC2763b;
import com.artillery.wechat.exts.SerializationExtsKt;
import com.artillery.wechat.helper.AbstractC2799q;
import com.artillery.wechat.helper.AbstractC2806t0;
import com.artillery.wechat.helper.C2767a;
import com.artillery.wechat.helper.C2770b0;
import com.artillery.wechat.helper.C2772c0;
import com.artillery.wechat.helper.C2773d;
import com.artillery.wechat.helper.C2788k0;
import com.artillery.wechat.helper.C2790l0;
import com.artillery.wechat.helper.C2797p;
import com.artillery.wechat.helper.C2802r0;
import com.artillery.wechat.helper.C2811w;
import com.artillery.wechat.model.AudioFile2TextBody;
import com.artillery.wechat.model.AudioJson2TextBody;
import com.artillery.wechat.model.ChatRoomInfoDetailBody;
import com.artillery.wechat.model.ContractDetailBody;
import com.artillery.wechat.model.DownloadImageCDNBody;
import com.artillery.wechat.model.DownloadVideoBody;
import com.artillery.wechat.model.DownloadVoiceBody;
import com.artillery.wechat.model.ErrorCode;
import com.artillery.wechat.model.InitBody;
import com.artillery.wechat.model.MessageBody;
import com.artillery.wechat.model.MessageImageBody;
import com.artillery.wechat.model.MessageVoiceBody;
import com.artillery.wechat.model.ProxyResult;
import com.artillery.wechat.model.ResultKt;
import com.artillery.wechat.model.WrapResult;
import com.artillery.wechat.model.WxAccountState;
import com.artillery.wechat.model.WxAccountStatus;
import com.artillery.wechat.model.WxImageMessage;
import com.artillery.wechat.model.WxMessage;
import com.artillery.wechat.model.WxVoiceMessage;
import com.artillery.wechat.utils.AbstractC2864a;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.p259uc.crashsdk.export.CrashStatKey;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import jo.C15099c;
import jp.C15114a;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15510j0;
import kotlin.jvm.internal.C15526s;
import mp.C16272f;
import mp.C16360x2;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import np.AbstractC16581b;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p490n6.C16412h0;
import p614rp.C18248r0;
import p614rp.C18264z0;
import p687vo.C19605c;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20233o;
import p739xn.C20234p;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20796n;
import p765yn.C20803r;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: com.artillery.wechat.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2744b {

    /* JADX INFO: renamed from: j */
    public static final a f13014j = new a(null);

    /* JADX INFO: renamed from: k */
    public static final InterfaceC20227i f13015k = C20228j.m95603a(new InterfaceC16556a() { // from class: f8.l0
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C2744b.m11787g();
        }
    });

    /* JADX INFO: renamed from: a */
    public final InterfaceC20227i f13016a;

    /* JADX INFO: renamed from: b */
    public String f13017b;

    /* JADX INFO: renamed from: c */
    public String f13018c;

    /* JADX INFO: renamed from: d */
    public final C2797p f13019d;

    /* JADX INFO: renamed from: e */
    public d f13020e;

    /* JADX INFO: renamed from: f */
    public final AtomicLong f13021f;

    /* JADX INFO: renamed from: g */
    public final AtomicLong f13022g;

    /* JADX INFO: renamed from: h */
    public Call f13023h;

    /* JADX INFO: renamed from: i */
    public f f13024i;

    /* JADX INFO: renamed from: com.artillery.wechat.b$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final b f13025a = new b();

        /* JADX INFO: renamed from: b */
        public static final C2744b f13026b = new C2744b(null);

        /* JADX INFO: renamed from: a */
        public final C2744b m11830a() {
            return f13026b;
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.b$c */
    public static final class c extends Exception {

        /* JADX INFO: renamed from: a */
        public final Integer f13027a;

        public c(Integer num, String str) {
            super(str);
            this.f13027a = num;
        }

        /* JADX INFO: renamed from: a */
        public final Integer m11831a() {
            return this.f13027a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.b$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final InitBody f13028a;

        /* JADX INFO: renamed from: b */
        public final boolean f13029b;

        public d(InitBody initBody, boolean z10) {
            initBody.getClass();
            this.f13028a = initBody;
            this.f13029b = z10;
        }

        /* JADX INFO: renamed from: a */
        public final InitBody m11832a() {
            return this.f13028a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m11833b() {
            return this.f13029b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return C15526s.m79938b(this.f13028a, dVar.f13028a) && this.f13029b == dVar.f13029b;
        }

        public int hashCode() {
            return (this.f13028a.hashCode() * 31) + Boolean.hashCode(this.f13029b);
        }

        public String toString() {
            return "InitRequest(body=" + this.f13028a + ", debug=" + this.f13029b + ")";
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.b$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final ProxyResult f13030a;

        /* JADX INFO: renamed from: b */
        public final String f13031b;

        public e(ProxyResult proxyResult, String str) {
            proxyResult.getClass();
            str.getClass();
            this.f13030a = proxyResult;
            this.f13031b = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m11834a() {
            return this.f13031b;
        }

        /* JADX INFO: renamed from: b */
        public final ProxyResult m11835b() {
            return this.f13030a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return C15526s.m79938b(this.f13030a, eVar.f13030a) && C15526s.m79938b(this.f13031b, eVar.f13031b);
        }

        public int hashCode() {
            return (this.f13030a.hashCode() * 31) + this.f13031b.hashCode();
        }

        public String toString() {
            return "QueryDeviceConfig(proxy=" + this.f13030a + ", endpoint=" + this.f13031b + ")";
        }
    }

    public C2744b() {
        this.f13016a = C20228j.m95604b(EnumC20229k.NONE, new InterfaceC16556a() { // from class: f8.m0
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C2744b.m11788j();
            }
        });
        this.f13019d = new C2797p();
        this.f13021f = new AtomicLong();
        this.f13022g = new AtomicLong();
    }

    /* JADX INFO: renamed from: g */
    public static final C2744b m11787g() {
        return b.f13025a.m11830a();
    }

    /* JADX INFO: renamed from: j */
    public static final InterfaceC20877n0 m11788j() {
        return C20881o0.m98017a(C20834e1.m97804b());
    }

    /* JADX INFO: renamed from: a */
    public final e m11789a(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, c {
        String string;
        AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
        defaultJson.m83166d();
        WrapResult wrapResult = (WrapResult) defaultJson.m83163a(WrapResult.Companion.serializer(), str);
        if (wrapResult.code != 0 || C15526s.m79938b(wrapResult.success, Boolean.FALSE)) {
            int i10 = wrapResult.code;
            throw new c(i10 != 0 ? Integer.valueOf(i10) : null, wrapResult.message);
        }
        String str2 = wrapResult.data;
        if (str2 == null) {
            str2 = "";
        }
        String strM12558a = AbstractC2864a.m12558a(str2);
        AbstractC16581b defaultJson2 = SerializationExtsKt.getDefaultJson();
        defaultJson2.m83166d();
        ProxyResult proxyResult = (ProxyResult) defaultJson2.m83163a(ProxyResult.Companion.serializer(), strM12558a);
        String wxPrefixUrl = proxyResult.getWxPrefixUrl();
        String strM93922n1 = (wxPrefixUrl == null || (string = C19614g0.m93920m1(wxPrefixUrl).toString()) == null) ? null : C19614g0.m93922n1(string, '/');
        if (strM93922n1 != null && !C19614g0.m93923o0(strM93922n1) && HttpUrl.Companion.parse(strM93922n1) != null) {
            return new e(proxyResult, strM93922n1);
        }
        C16412h0.m82600a("初始化返回的服务地址无效");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final String m11812b(d dVar) throws NoSuchAlgorithmException {
        String string;
        String string2;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        String strValueOf = String.valueOf(dVar.m11833b());
        C2802r0 c2802r0M12431a = AbstractC2806t0.m12431a(dVar.m11832a());
        if (c2802r0M12431a == null || (string = c2802r0M12431a.m12413b()) == null) {
            String str = dVar.m11832a().mac;
            if (str == null) {
                str = "";
            }
            string = C19614g0.m93920m1(str).toString();
        }
        C2802r0 c2802r0M12431a2 = AbstractC2806t0.m12431a(dVar.m11832a());
        if (c2802r0M12431a2 == null || (string2 = c2802r0M12431a2.m12412a()) == null) {
            String str2 = dVar.m11832a().channle;
            string2 = C19614g0.m93920m1(str2 != null ? str2 : "").toString();
        }
        List listM97728o = C20803r.m97728o(strValueOf, string, string2, dVar.m11832a().type);
        AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
        defaultJson.m83166d();
        byte[] bytes = defaultJson.m83164b(C15114a.m78173t(new C16272f(C15114a.m78173t(C16360x2.f85588a))), listM97728o).getBytes(C19605c.f98122b);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        return C20796n.m97684Z(bArrDigest, "", null, null, 0, null, new InterfaceC16567l() { // from class: f8.i0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C2744b.m11770a(((Byte) obj).byteValue());
            }
        }, 30, null);
    }

    /* JADX INFO: renamed from: c */
    public final void m11821c(InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2773d.f13165r.m12168a().m12142c(interfaceC16567l, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC20877n0 m11825f() {
        return (InterfaceC20877n0) this.f13016a.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final List m11826h() {
        return AbstractC2799q.m12388f();
    }

    /* JADX INFO: renamed from: i */
    public final void m11827i() {
        InterfaceC16556a interfaceC16556aM12363a;
        C2767a c2767a = C2767a.f13136a;
        synchronized (c2767a.m12000d()) {
            try {
                this.f13022g.incrementAndGet();
                Call call = this.f13023h;
                if (call != null) {
                    call.cancel();
                }
                this.f13023h = null;
                m11813b();
                interfaceC16556aM12363a = this.f13019d.m12363a(new c(Integer.valueOf(ErrorCode.ERROR_CODE_INIT_9103), "初始化已取消：SDK 已释放"));
                c2767a.m12002f();
                C2773d.f13165r.m12168a().m12146d();
                C2790l0.f13408e.m12319a().m12317f();
                if (!C19614g0.m93923o0(AbstractC2799q.m12384d())) {
                    c2767a.m11994a(WxAccountStatus.UNKNOWN);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        interfaceC16556aM12363a.invoke();
    }

    /* JADX INFO: renamed from: com.artillery.wechat.b$f */
    public static final class f {

        /* JADX INFO: renamed from: a */
        public final String f13032a;

        /* JADX INFO: renamed from: b */
        public Call f13033b;

        public f(String str) {
            str.getClass();
            this.f13032a = str;
        }

        /* JADX INFO: renamed from: a */
        public final Call m11836a() {
            return this.f13033b;
        }

        /* JADX INFO: renamed from: b */
        public final String m11838b() {
            return this.f13032a;
        }

        /* JADX INFO: renamed from: a */
        public final void m11837a(Call call) {
            this.f13033b = call;
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2744b m11828a() {
            return m11829b();
        }

        /* JADX INFO: renamed from: b */
        public final C2744b m11829b() {
            return (C2744b) C2744b.f13015k.getValue();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m11823d(String str) {
        this.f13017b = str;
    }

    /* JADX INFO: renamed from: e */
    public final String m11824e() {
        return this.f13017b;
    }

    /* JADX INFO: renamed from: d */
    public final String m11822d() {
        return this.f13018c;
    }

    /* JADX INFO: renamed from: c */
    public final void m11820c(String str) {
        this.f13018c = str;
    }

    /* JADX INFO: renamed from: c */
    public final void m11819c() {
        C2773d.f13165r.m12168a().m12133b();
    }

    /* JADX INFO: renamed from: com.artillery.wechat.b$h */
    public static final class h extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f13041a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ d f13043c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ f f13044d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(d dVar, f fVar, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f13043c = dVar;
            this.f13044d = fVar;
        }

        /* JADX INFO: renamed from: a */
        public static final boolean m11842a(C2744b c2744b, f fVar, d dVar) {
            return c2744b.f13024i == fVar && C2773d.f13165r.m12168a().m12156i() == dVar.m11833b();
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return C2744b.this.new h(this.f13043c, this.f13044d, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM12000d;
            String strString;
            C2524c.m10689f();
            if (this.f13041a != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            try {
                try {
                    C2767a c2767a = C2767a.f13136a;
                    Object objM12000d2 = c2767a.m12000d();
                    C2744b c2744b = C2744b.this;
                    d dVar = this.f13043c;
                    f fVar = this.f13044d;
                    synchronized (objM12000d2) {
                        if (!m11842a(c2744b, fVar, dVar)) {
                            C20221e0 c20221e0 = C20221e0.f100007a;
                            Object objM12000d3 = c2767a.m12000d();
                            C2744b c2744b2 = C2744b.this;
                            f fVar2 = this.f13044d;
                            synchronized (objM12000d3) {
                                if (c2744b2.f13024i == fVar2) {
                                    c2744b2.f13024i = null;
                                }
                            }
                            return c20221e0;
                        }
                        Call callM11790a = c2744b.m11790a(dVar);
                        fVar.m11837a(callM11790a);
                        Response responseExecute = callM11790a.execute();
                        try {
                            if (!responseExecute.isSuccessful()) {
                                throw new IOException("HTTP " + responseExecute.code());
                            }
                            ResponseBody responseBodyBody = responseExecute.body();
                            if (responseBodyBody == null || (strString = responseBodyBody.string()) == null) {
                                throw new IOException("设备授权响应体为空");
                            }
                            C15099c.m78093a(responseExecute, null);
                            e eVarM11789a = C2744b.this.m11789a(strString);
                            Object objM12000d4 = c2767a.m12000d();
                            d dVar2 = this.f13043c;
                            C2744b c2744b3 = C2744b.this;
                            f fVar3 = this.f13044d;
                            synchronized (objM12000d4) {
                                if (m11842a(c2744b3, fVar3, dVar2) && !C2773d.f13165r.m12168a().m12157j()) {
                                    AbstractC2806t0.m12432a().m12423a(dVar2.m11832a(), strString, dVar2.m11833b());
                                    c2744b3.m11792a(eVarM11789a);
                                    C20221e0 c20221e1 = C20221e0.f100007a;
                                    AbstractC2763b.m11968a("[WeChatInit] queryDeviceRefresh=success", null, 1, null);
                                    objM12000d = c2767a.m12000d();
                                    C2744b c2744b4 = C2744b.this;
                                    f fVar4 = this.f13044d;
                                    synchronized (objM12000d) {
                                        if (c2744b4.f13024i == fVar4) {
                                            c2744b4.f13024i = null;
                                        }
                                        return C20221e0.f100007a;
                                    }
                                }
                                C20221e0 c20221e2 = C20221e0.f100007a;
                                Object objM12000d5 = c2767a.m12000d();
                                C2744b c2744b5 = C2744b.this;
                                f fVar5 = this.f13044d;
                                synchronized (objM12000d5) {
                                    if (c2744b5.f13024i == fVar5) {
                                        c2744b5.f13024i = null;
                                    }
                                }
                                return c20221e2;
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                C15099c.m78093a(responseExecute, th2);
                                throw th3;
                            }
                        }
                    }
                } catch (Exception e10) {
                    C2767a c2767a2 = C2767a.f13136a;
                    Object objM12000d6 = c2767a2.m12000d();
                    C2744b c2744b6 = C2744b.this;
                    f fVar6 = this.f13044d;
                    d dVar3 = this.f13043c;
                    synchronized (objM12000d6) {
                        try {
                            if (m11842a(c2744b6, fVar6, dVar3)) {
                                AbstractC2763b.m11968a("[WeChatInit] queryDeviceRefresh=failed exception=".concat(e10.getClass().getSimpleName()), null, 1, null);
                            }
                            C20221e0 c20221e3 = C20221e0.f100007a;
                            objM12000d = c2767a2.m12000d();
                            C2744b c2744b7 = C2744b.this;
                            f fVar7 = this.f13044d;
                            synchronized (objM12000d) {
                                if (c2744b7.f13024i == fVar7) {
                                    c2744b7.f13024i = null;
                                }
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
            } catch (Throwable th5) {
                Object objM12000d7 = C2767a.f13136a.m12000d();
                C2744b c2744b8 = C2744b.this;
                f fVar8 = this.f13044d;
                synchronized (objM12000d7) {
                    try {
                        if (c2744b8.f13024i == fVar8) {
                            c2744b8.f13024i = null;
                        }
                        C20221e0 c20221e4 = C20221e0.f100007a;
                        throw th5;
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            }
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public /* synthetic */ C2744b(C15509j c15509j) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static final CharSequence m11770a(byte b10) {
        return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
    }

    /* JADX INFO: renamed from: a */
    public final Call m11790a(d dVar) {
        Call callM12101a = C2773d.f13165r.m12168a().m12101a(dVar.m11832a(), dVar.m11833b());
        C18264z0 c18264z0Timeout = callM12101a.timeout();
        if (c18264z0Timeout.timeoutNanos() != 0 && c18264z0Timeout.timeoutNanos() <= 30000000000L) {
            return callM12101a;
        }
        c18264z0Timeout.timeout(30L, TimeUnit.SECONDS);
        return callM12101a;
    }

    /* JADX INFO: renamed from: a */
    public final void m11792a(e eVar) {
        ProxyResult proxyResultM11835b = eVar.m11835b();
        C2788k0.f13403b.m12301a().m12298a(proxyResultM11835b);
        AbstractC2799q.m12379b(proxyResultM11835b);
        Urls urls = Urls.INSTANCE;
        boolean zM79938b = C15526s.m79938b(urls.getDYNAMICS_HOST_URL(), eVar.m11834a());
        urls.updateDynamicsHost(eVar.m11834a());
        if (zM79938b || C19614g0.m93923o0(AbstractC2799q.m12384d())) {
            return;
        }
        C2767a.f13136a.m11994a(WxAccountStatus.UNKNOWN);
    }

    /* JADX INFO: renamed from: a */
    public final void m11791a(d dVar, f fVar) {
        C20852i.m97865d(m11825f(), null, null, new h(dVar, fVar, null), 3, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m11800a(InitBody initBody, final InterfaceC16571p interfaceC16571p, final InterfaceC16556a interfaceC16556a) {
        initBody.getClass();
        interfaceC16571p.getClass();
        interfaceC16556a.getClass();
        final long j10 = this.f13022g.get();
        final d dVar = new d(InitBody.copy$default(initBody, null, null, ResultKt.QUERY_DEVICE_TYPE, 3, null), C2773d.f13165r.m12168a().m12156i());
        C2759m.f13121a.m11959f();
        this.f13019d.m12364a(dVar, new InterfaceC16567l() { // from class: f8.j0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C2744b.m11773a(interfaceC16556a, interfaceC16571p, (C20233o) obj);
            }
        }, new InterfaceC16567l() { // from class: f8.k0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C2744b.m11772a(dVar, this, j10, (InterfaceC16567l) obj);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m11813b() {
        Call callM11836a;
        f fVar = this.f13024i;
        if (fVar != null && (callM11836a = fVar.m11836a()) != null) {
            callM11836a.cancel();
        }
        this.f13024i = null;
    }

    /* JADX INFO: renamed from: b */
    public final void m11815b(String str) {
        C2767a c2767a = C2767a.f13136a;
        synchronized (c2767a.m12000d()) {
            try {
                C2773d.b bVar = C2773d.f13165r;
                if (!bVar.m12168a().m12157j()) {
                    if (!C2811w.f13482a.m12474a(str) && (((WxAccountState) c2767a.m12001e().getValue()).getStatus() != WxAccountStatus.ONLINE || (str != null && (C19614g0.m93923o0(str) || !C15526s.m79938b(C19614g0.m93920m1(str).toString(), AbstractC2799q.m12396j()))))) {
                        c2767a.m12002f();
                        bVar.m12168a().m12146d();
                        AbstractC2799q.m12402m(str);
                        c2767a.m11994a(C19614g0.m93923o0(AbstractC2799q.m12384d()) ? WxAccountStatus.IDLE : WxAccountStatus.UNKNOWN);
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } else {
                    throw new IllegalStateException("账号正在退出，请稍后登录");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C20221e0 m11773a(InterfaceC16556a interfaceC16556a, InterfaceC16571p interfaceC16571p, C20233o c20233o) {
        Integer numM11831a;
        Object objM95619j = c20233o.m95619j();
        Throwable thM95614e = C20233o.m95614e(objM95619j);
        if (thM95614e == null) {
            interfaceC16556a.invoke();
        } else {
            c cVar = thM95614e instanceof c ? (c) thM95614e : null;
            Integer numValueOf = Integer.valueOf((cVar == null || (numM11831a = cVar.m11831a()) == null) ? ErrorCode.ERROR_CODE_INIT_9103 : numM11831a.intValue());
            String message = thM95614e.getMessage();
            if (message == null) {
                message = "初始化失败";
            }
            interfaceC16571p.invoke(numValueOf, message);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: a */
    public static final C20221e0 m11772a(d dVar, C2744b c2744b, long j10, InterfaceC16567l interfaceC16567l) {
        interfaceC16567l.getClass();
        C2749c c2749cM11952a = C2759m.f13121a.m11952a("authorization", dVar.m11833b());
        if (c2749cM11952a != null) {
            c2749cM11952a.m11890c(dVar.m11832a().mac, dVar.m11832a().channle);
        } else {
            c2749cM11952a = null;
        }
        C20852i.m97865d(c2744b.m11825f(), null, null, c2744b.new g(dVar, c2749cM11952a, interfaceC16567l, j10, null), 3, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: a */
    public final void m11810a(InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC16556a interfaceC16556a, InterfaceC16567l interfaceC16567l3, InterfaceC16556a interfaceC16556a2) {
        Integer numValueOf = Integer.valueOf(ErrorCode.ERROR_CODE_QR_FAIL_9104);
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        interfaceC16556a.getClass();
        interfaceC16567l3.getClass();
        interfaceC16556a2.getClass();
        ProxyResult proxyResultM12300d = C2788k0.f13403b.m12301a().m12300d();
        if (proxyResultM12300d == null) {
            C2759m.f13121a.m11955a("login", C2773d.f13165r.m12168a().m12156i(), "prepare", numValueOf, "代理配置信息为空，尚未初始化");
            AbstractC2763b.m11968a("代理配置信息为空", null, 1, null);
            interfaceC16567l3.invoke(numValueOf);
            return;
        }
        C2790l0.f13408e.m12319a().m12312a(proxyResultM12300d, interfaceC16567l, interfaceC16567l2, interfaceC16556a, interfaceC16567l3, interfaceC16556a2);
    }

    /* JADX INFO: renamed from: b */
    public final void m11817b(InterfaceC16567l interfaceC16567l) {
        interfaceC16567l.getClass();
        C2773d.f13165r.m12168a().m12136b(interfaceC16567l);
    }

    /* JADX INFO: renamed from: a */
    public final void m11808a(InterfaceC16567l interfaceC16567l) {
        interfaceC16567l.getClass();
        C2773d.f13165r.m12168a().m12123a(interfaceC16567l);
    }

    /* JADX INFO: renamed from: b */
    public final void m11816b(InterfaceC16556a interfaceC16556a) {
        interfaceC16556a.getClass();
        C2773d.f13165r.m12168a().m12135b(interfaceC16556a);
    }

    /* JADX INFO: renamed from: a */
    public final void m11807a(InterfaceC16556a interfaceC16556a) {
        interfaceC16556a.getClass();
        C2773d.f13165r.m12168a().m12122a(interfaceC16556a);
    }

    /* JADX INFO: renamed from: b */
    public final void m11818b(InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2773d.f13165r.m12168a().m12137b(interfaceC16567l, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: a */
    public final void m11809a(InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2773d.f13165r.m12168a().m12124a(interfaceC16567l, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: b */
    public final void m11814b(ChatRoomInfoDetailBody chatRoomInfoDetailBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        chatRoomInfoDetailBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2773d.f13165r.m12168a().m12134b(chatRoomInfoDetailBody, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: a */
    public final void m11796a(ContractDetailBody contractDetailBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        contractDetailBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2773d.f13165r.m12168a().m12110a(contractDetailBody, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: a */
    public final void m11801a(MessageBody messageBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        messageBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2773d.f13165r.m12168a().m12114a(messageBody, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: a */
    public final void m11803a(MessageVoiceBody messageVoiceBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        messageVoiceBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2773d.f13165r.m12168a().m12118a(messageVoiceBody, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: a */
    public final void m11806a(WxVoiceMessage wxVoiceMessage, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        wxVoiceMessage.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2773d.f13165r.m12168a().m12121a(wxVoiceMessage, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: a */
    public final void m11802a(MessageImageBody messageImageBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        messageImageBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2773d.f13165r.m12168a().m12115a(messageImageBody, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: a */
    public final void m11804a(WxImageMessage wxImageMessage, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        wxImageMessage.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2773d.f13165r.m12168a().m12119a(wxImageMessage, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: a */
    public final void m11797a(DownloadImageCDNBody downloadImageCDNBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        downloadImageCDNBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2773d.f13165r.m12168a().m12111a(downloadImageCDNBody, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: a */
    public final void m11799a(DownloadVoiceBody downloadVoiceBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        downloadVoiceBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2773d.f13165r.m12168a().m12113a(downloadVoiceBody, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: a */
    public final void m11805a(WxMessage wxMessage, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        wxMessage.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2773d.f13165r.m12168a().m12120a(wxMessage, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: com.artillery.wechat.b$g */
    public static final class g extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f13034a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f13035b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ d f13037d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C2749c f13038e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16567l f13039f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ long f13040g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(d dVar, C2749c c2749c, InterfaceC16567l interfaceC16567l, long j10, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f13037d = dVar;
            this.f13038e = c2749c;
            this.f13039f = interfaceC16567l;
            this.f13040g = j10;
        }

        /* JADX INFO: renamed from: a */
        public static final void m11840a(C15510j0 c15510j0, C2749c c2749c, long j10, C2744b c2744b, String str, d dVar, e eVar) {
            String strM12367a;
            String strM93824Q;
            c15510j0.f83335a = "apply-config";
            if (c2749c != null) {
                C2749c.m11873a(c2749c, "apply_config", (String) null, false, 6, (Object) null);
            }
            if (j10 != c2744b.f13022g.get()) {
                C18248r0.m88772a("初始化已取消");
                return;
            }
            C2773d.b bVar = C2773d.f13165r;
            if (bVar.m12168a().m12157j()) {
                C18248r0.m88772a("账号正在退出，请稍后重新初始化");
                return;
            }
            d dVar2 = c2744b.f13020e;
            String upperCase = null;
            if (dVar2 == null || (strM12367a = c2744b.m11812b(dVar2)) == null) {
                strM12367a = AbstractC2799q.m12367a("init_configuration_fingerprint", null, 2, null);
                if (C19614g0.m93923o0(strM12367a)) {
                    strM12367a = null;
                }
            }
            f fVar = c2744b.f13024i;
            if (!C15526s.m79938b(fVar != null ? fVar.m11838b() : null, str)) {
                c2744b.m11813b();
            }
            if (strM12367a != null && !C15526s.m79938b(strM12367a, str)) {
                C2773d.m12067a(bVar.m12168a(), false, 1, (Object) null);
            }
            c2744b.m11792a(eVar);
            String str2 = dVar.m11832a().mac;
            if (str2 != null && (strM93824Q = C19606c0.m93824Q(str2, SystemInfoUtil.COLON, "", false, 4, null)) != null) {
                upperCase = strM93824Q.toUpperCase(Locale.ROOT);
                upperCase.getClass();
            }
            c2744b.m11823d(upperCase);
            c2744b.m11820c(dVar.m11832a().channle);
            c2744b.f13020e = dVar;
            C2759m.f13121a.m11954a(dVar.m11832a().mac, dVar.m11832a().channle);
            AbstractC2799q.m12377b().m76686i("init_configuration_fingerprint", str);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            g gVar = C2744b.this.new g(this.f13037d, this.f13038e, this.f13039f, this.f13040g, interfaceC2014e);
            gVar.f13035b = obj;
            return gVar;
        }

        /* JADX WARN: Code duplicated, block: B:200:0x0387 A[Catch: all -> 0x01af, TryCatch #15 {all -> 0x01af, blocks: (B:79:0x0197, B:81:0x019d, B:87:0x01b5, B:88:0x01bf, B:101:0x0221, B:110:0x0231, B:111:0x023d, B:115:0x024c, B:133:0x0287, B:134:0x0288, B:136:0x028c, B:137:0x0291, B:139:0x02c8, B:152:0x02ea, B:153:0x02eb, B:103:0x0223, B:104:0x0224, B:172:0x0315, B:174:0x0325, B:177:0x032a, B:181:0x0332, B:188:0x0359, B:190:0x035d, B:192:0x0361, B:195:0x0368, B:197:0x036e, B:199:0x0375, B:203:0x0390, B:183:0x0345, B:187:0x0354, B:200:0x0387, B:202:0x038b, B:158:0x02f7, B:159:0x02f8, B:162:0x02fe, B:163:0x02ff, B:170:0x0313, B:171:0x0314), top: B:245:0x0038 }] */
        /* JADX WARN: Code duplicated, block: B:202:0x038b A[Catch: all -> 0x01af, TryCatch #15 {all -> 0x01af, blocks: (B:79:0x0197, B:81:0x019d, B:87:0x01b5, B:88:0x01bf, B:101:0x0221, B:110:0x0231, B:111:0x023d, B:115:0x024c, B:133:0x0287, B:134:0x0288, B:136:0x028c, B:137:0x0291, B:139:0x02c8, B:152:0x02ea, B:153:0x02eb, B:103:0x0223, B:104:0x0224, B:172:0x0315, B:174:0x0325, B:177:0x032a, B:181:0x0332, B:188:0x0359, B:190:0x035d, B:192:0x0361, B:195:0x0368, B:197:0x036e, B:199:0x0375, B:203:0x0390, B:183:0x0345, B:187:0x0354, B:200:0x0387, B:202:0x038b, B:158:0x02f7, B:159:0x02f8, B:162:0x02fe, B:163:0x02ff, B:170:0x0313, B:171:0x0314), top: B:245:0x0038 }] */
        /* JADX WARN: Code duplicated, block: B:207:0x03ea A[Catch: all -> 0x0225, TryCatch #9 {all -> 0x0225, blocks: (B:77:0x018b, B:205:0x03b0, B:207:0x03ea, B:209:0x041a, B:208:0x03ed), top: B:254:0x0038 }] */
        /* JADX WARN: Code duplicated, block: B:208:0x03ed A[Catch: all -> 0x0225, TryCatch #9 {all -> 0x0225, blocks: (B:77:0x018b, B:205:0x03b0, B:207:0x03ea, B:209:0x041a, B:208:0x03ed), top: B:254:0x0038 }] */
        /* JADX WARN: Code duplicated, block: B:214:0x043c A[Catch: all -> 0x0441, TryCatch #2 {all -> 0x0441, blocks: (B:212:0x0432, B:214:0x043c, B:217:0x0443), top: B:241:0x0432 }] */
        /* JADX WARN: Code duplicated, block: B:227:0x045c A[Catch: all -> 0x0461, TryCatch #3 {all -> 0x0461, blocks: (B:225:0x0454, B:227:0x045c, B:230:0x0463), top: B:243:0x0454 }] */
        /* JADX WARN: Code duplicated, block: B:241:0x0432 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:243:0x0454 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:208:0x03ed, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Not initialized variable reg: 19, insn: 0x0226: MOVE (r6 I:??[OBJECT, ARRAY]) = (r19 I:??[OBJECT, ARRAY]), block:B:106:0x0226 */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object obj2;
            C15510j0 c15510j0;
            Object objM12000d;
            C2744b c2744b;
            long j10;
            Object obj3;
            C2749c c2749c;
            C15510j0 c15510j1;
            c cVar;
            Object objM12000d2;
            C2744b c2744b2;
            Integer numM11831a;
            C2767a.b bVarM11993a;
            Object objM95611b;
            e eVar;
            C15510j0 c15510j2;
            f fVar;
            Object objM95611b2;
            String str = "[WeChatInit] id=";
            C2524c.m10689f();
            if (this.f13034a != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            long jIncrementAndGet = C2744b.this.f13021f.incrementAndGet();
            long jNanoTime = System.nanoTime();
            C15510j0 c15510j3 = new C15510j0();
            c15510j3.f83335a = "prepare";
            C15510j0 c15510j4 = new C15510j0();
            try {
                try {
                    try {
                        try {
                            C2767a c2767a = C2767a.f13136a;
                            Object objM12000d3 = c2767a.m12000d();
                            long j11 = this.f13040g;
                            C2744b c2744b3 = C2744b.this;
                            try {
                                synchronized (objM12000d3) {
                                    try {
                                        if (j11 == c2744b3.f13022g.get()) {
                                            C2790l0.f13408e.m12319a().m12314b();
                                            C20221e0 c20221e0 = C20221e0.f100007a;
                                            C2770b0.f13153b.m12026a().m12025c();
                                            Object objM12000d4 = c2767a.m12000d();
                                            C2749c c2749c2 = this.f13038e;
                                            synchronized (objM12000d4) {
                                                try {
                                                    bVarM11993a = c2767a.m11993a();
                                                    C2767a.a aVarM11999c = c2767a.m11999c();
                                                    if (c2749c2 != null) {
                                                        c2749c2.m11880a(aVarM11999c != null ? aVarM11999c.m12007b() : null, aVarM11999c != null ? aVarM11999c.m12006a() : null);
                                                    } else {
                                                        c2767a = c2767a;
                                                    }
                                                } catch (Throwable th2) {
                                                    throw th2;
                                                }
                                            }
                                            String strM11812b = C2744b.this.m11812b(this.f13037d);
                                            Object objM12000d5 = c2767a.m12000d();
                                            long j12 = this.f13040g;
                                            String str2 = strM11812b;
                                            C2744b c2744b4 = C2744b.this;
                                            j10 = jNanoTime;
                                            try {
                                                d dVar = this.f13037d;
                                                C2749c c2749c3 = this.f13038e;
                                                synchronized (objM12000d5) {
                                                    if (j12 == c2744b4.f13022g.get()) {
                                                        String strM12420a = AbstractC2806t0.m12432a().m12420a(dVar.m11832a(), dVar.m11833b());
                                                        if (strM12420a != null) {
                                                            try {
                                                                c15510j3.f83335a = "decode-cached-config";
                                                                try {
                                                                    C20233o.a aVar = C20233o.f100018b;
                                                                    objM95611b = C20233o.m95611b(c2744b4.m11789a(strM12420a));
                                                                } catch (Throwable th3) {
                                                                    C20233o.a aVar2 = C20233o.f100018b;
                                                                    objM95611b = C20233o.m95611b(C20234p.m95620a(th3));
                                                                }
                                                                if (C20233o.m95614e(objM95611b) != null) {
                                                                    AbstractC2806t0.m12432a().m12422a();
                                                                    try {
                                                                        AbstractC2763b.m11968a("[WeChatInit] id=" + jIncrementAndGet + " queryDeviceCache=invalid fallback=network", null, 1, null);
                                                                        objM95611b = null;
                                                                    } catch (Throwable th4) {
                                                                        th = th4;
                                                                    }
                                                                }
                                                                e eVar2 = (e) objM95611b;
                                                                if (eVar2 != null) {
                                                                    if (c2749c3 != null) {
                                                                        c2749c3.m11879a("cache");
                                                                        C20221e0 c20221e1 = C20221e0.f100007a;
                                                                    }
                                                                    AbstractC2763b.m11968a("[WeChatInit] id=" + jIncrementAndGet + " queryDeviceCache=hit", null, 1, null);
                                                                    m11840a(c15510j3, c2749c3, j12, c2744b4, str2, dVar, eVar2);
                                                                }
                                                                eVar = eVar2;
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                            }
                                                        } else {
                                                            str2 = str2;
                                                            eVar = null;
                                                        }
                                                        if (eVar == null) {
                                                            C2749c c2749c4 = this.f13038e;
                                                            C2744b c2744b5 = C2744b.this;
                                                            d dVar2 = this.f13037d;
                                                            long j13 = this.f13040g;
                                                            if (c2749c4 != null) {
                                                                c2749c4.m11879a("network");
                                                                C20221e0 c20221e2 = C20221e0.f100007a;
                                                            }
                                                            try {
                                                                String strM11839a = m11839a(c15510j3, c2744b5, dVar2, c2749c4, j13, c15510j4, bVarM11993a);
                                                                c15510j2 = c15510j4;
                                                                c15510j3.f83335a = "decode-config";
                                                                if (c2749c4 != null) {
                                                                    C2749c.m11873a(c2749c4, "decode_config", (String) null, false, 6, (Object) null);
                                                                    C20221e0 c20221e3 = C20221e0.f100007a;
                                                                }
                                                                e eVarM11789a = c2744b5.m11789a(strM11839a);
                                                                synchronized (C2767a.f13136a.m12000d()) {
                                                                    String str3 = str2;
                                                                    try {
                                                                        m11840a(c15510j3, c2749c4, j13, c2744b5, str3, dVar2, eVarM11789a);
                                                                        str2 = str3;
                                                                        c2744b5.m11813b();
                                                                        try {
                                                                            C20233o.a aVar3 = C20233o.f100018b;
                                                                            AbstractC2806t0.m12432a().m12423a(dVar2.m11832a(), strM11839a, dVar2.m11833b());
                                                                            objM95611b2 = C20233o.m95611b(C20221e0.f100007a);
                                                                        } catch (Throwable th6) {
                                                                            C20233o.a aVar4 = C20233o.f100018b;
                                                                            objM95611b2 = C20233o.m95611b(C20234p.m95620a(th6));
                                                                        }
                                                                        Throwable thM95614e = C20233o.m95614e(objM95611b2);
                                                                        if (thM95614e != null) {
                                                                            AbstractC2763b.m11968a("[WeChatInit] id=" + jIncrementAndGet + " queryDeviceCache=write-failed exception=" + thM95614e.getClass().getSimpleName(), null, 1, null);
                                                                        }
                                                                        C20221e0 c20221e4 = C20221e0.f100007a;
                                                                    } catch (Throwable th7) {
                                                                        throw th7;
                                                                    }
                                                                }
                                                            } catch (Exception e10) {
                                                                e = e10;
                                                                obj3 = c15510j4;
                                                                if (this.f13040g == C2744b.this.f13022g.get() || (e instanceof CancellationException)) {
                                                                    c2749c = this.f13038e;
                                                                    if (c2749c != null) {
                                                                        c2749c.m11875a();
                                                                        C20221e0 c20221e5 = C20221e0.f100007a;
                                                                    }
                                                                } else {
                                                                    boolean z10 = e instanceof c;
                                                                    C2749c c2749c5 = this.f13038e;
                                                                    if (z10) {
                                                                        if (c2749c5 != null) {
                                                                            c2749c5.m11877a(((c) e).m11831a(), e.getMessage());
                                                                            C20221e0 c20221e6 = C20221e0.f100007a;
                                                                        }
                                                                    } else if (c2749c5 != null) {
                                                                        c2749c5.m11884a(e, C15526s.m79938b(c15510j3.f83335a, "decode-config") ? "PARSE" : "LOCAL");
                                                                        C20221e0 c20221e7 = C20221e0.f100007a;
                                                                    }
                                                                    C2749c c2749c6 = this.f13038e;
                                                                    if (c2749c6 != null) {
                                                                        c cVar2 = e instanceof c ? (c) e : null;
                                                                        C2749c.m11872a(c2749c6, C13431b.m71958e((cVar2 == null || (numM11831a = cVar2.m11831a()) == null) ? ErrorCode.ERROR_CODE_INIT_9103 : numM11831a.intValue()), "初始化失败", (String) null, 4, (Object) null);
                                                                        C20221e0 c20221e8 = C20221e0.f100007a;
                                                                    }
                                                                }
                                                                Object obj4 = c15510j3.f83335a;
                                                                String simpleName = e.getClass().getSimpleName();
                                                                String strM12044a = C2772c0.m12044a(C2772c0.f13164a, e, null, 2, null);
                                                                c15510j1 = obj3;
                                                                AbstractC2763b.m11968a("[WeChatInit] id=" + jIncrementAndGet + " stage=" + obj4 + " failure=" + simpleName + " " + strM12044a + " elapsedMs=" + ((System.nanoTime() - j10) / ((long) CrashStatKey.STATS_REPORT_FINISHED)), null, 1, null);
                                                                InterfaceC16567l interfaceC16567l = this.f13039f;
                                                                C20233o.a aVar5 = C20233o.f100018b;
                                                                if (e instanceof c) {
                                                                    cVar = (c) e;
                                                                } else {
                                                                    cVar = new c(C13431b.m71958e(ErrorCode.ERROR_CODE_INIT_9103), "初始化失败（" + c15510j3.f83335a + WatchConstant.FAT_FS_ROOT + e.getClass().getSimpleName() + "）");
                                                                }
                                                                interfaceC16567l.invoke(C20233o.m95610a(C20233o.m95611b(C20234p.m95620a(cVar))));
                                                                objM12000d2 = C2767a.f13136a.m12000d();
                                                                c2744b2 = C2744b.this;
                                                                synchronized (objM12000d2) {
                                                                    try {
                                                                        if (c2744b2.f13023h == c15510j1.f83335a) {
                                                                            c2744b2.f13023h = null;
                                                                        }
                                                                        C20221e0 c20221e9 = C20221e0.f100007a;
                                                                    } catch (Throwable th8) {
                                                                        throw th8;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            c15510j2 = c15510j4;
                                                        }
                                                        C2767a c2767a2 = C2767a.f13136a;
                                                        Object objM12000d6 = c2767a2.m12000d();
                                                        long j14 = this.f13040g;
                                                        C2744b c2744b6 = C2744b.this;
                                                        d dVar3 = this.f13037d;
                                                        synchronized (objM12000d6) {
                                                            if (j14 != c2744b6.f13022g.get()) {
                                                                C20221e0 c20221e10 = C20221e0.f100007a;
                                                                Object objM12000d7 = c2767a2.m12000d();
                                                                C2744b c2744b7 = C2744b.this;
                                                                synchronized (objM12000d7) {
                                                                    if (c2744b7.f13023h == c15510j2.f83335a) {
                                                                        c2744b7.f13023h = null;
                                                                    }
                                                                }
                                                                return c20221e10;
                                                            }
                                                            if (eVar != null && c2744b6.f13024i == null && C2773d.f13165r.m12168a().m12156i() == dVar3.m11833b()) {
                                                                fVar = new f(str2);
                                                                c2744b6.f13024i = fVar;
                                                            } else {
                                                                fVar = null;
                                                            }
                                                            C2749c c2749c7 = this.f13038e;
                                                            if (c2749c7 != null) {
                                                                c2749c7.m11889c();
                                                                C20221e0 c20221e11 = C20221e0.f100007a;
                                                            }
                                                            AbstractC2763b.m11968a("[WeChatInit] id=" + jIncrementAndGet + " result=success elapsedMs=" + ((System.nanoTime() - j10) / ((long) CrashStatKey.STATS_REPORT_FINISHED)), null, 1, null);
                                                            InterfaceC16567l interfaceC16567l2 = this.f13039f;
                                                            C20233o.a aVar6 = C20233o.f100018b;
                                                            interfaceC16567l2.invoke(C20233o.m95610a(C20233o.m95611b(C20221e0.f100007a)));
                                                            if (fVar != null) {
                                                                C2744b.this.m11791a(this.f13037d, fVar);
                                                            }
                                                            Object objM12000d8 = c2767a2.m12000d();
                                                            C2744b c2744b8 = C2744b.this;
                                                            synchronized (objM12000d8) {
                                                                if (c2744b8.f13023h == c15510j2.f83335a) {
                                                                    c2744b8.f13023h = null;
                                                                }
                                                            }
                                                            return C20221e0.f100007a;
                                                        }
                                                    }
                                                    try {
                                                        throw new IllegalStateException("初始化已取消");
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                    }
                                                    throw th;
                                                }
                                            } catch (Exception e11) {
                                                e = e11;
                                                obj3 = c15510j4;
                                                if (this.f13040g == C2744b.this.f13022g.get()) {
                                                    c2749c = this.f13038e;
                                                    if (c2749c != null) {
                                                        c2749c.m11875a();
                                                        C20221e0 c20221e12 = C20221e0.f100007a;
                                                    }
                                                } else {
                                                    c2749c = this.f13038e;
                                                    if (c2749c != null) {
                                                        c2749c.m11875a();
                                                        C20221e0 c20221e13 = C20221e0.f100007a;
                                                    }
                                                }
                                                Object obj5 = c15510j3.f83335a;
                                                String simpleName2 = e.getClass().getSimpleName();
                                                String strM12044a2 = C2772c0.m12044a(C2772c0.f13164a, e, null, 2, null);
                                                c15510j1 = obj3;
                                                AbstractC2763b.m11968a("[WeChatInit] id=" + jIncrementAndGet + " stage=" + obj5 + " failure=" + simpleName2 + " " + strM12044a2 + " elapsedMs=" + ((System.nanoTime() - j10) / ((long) CrashStatKey.STATS_REPORT_FINISHED)), null, 1, null);
                                                InterfaceC16567l interfaceC16567l3 = this.f13039f;
                                                C20233o.a aVar7 = C20233o.f100018b;
                                                if (e instanceof c) {
                                                    cVar = (c) e;
                                                } else {
                                                    cVar = new c(C13431b.m71958e(ErrorCode.ERROR_CODE_INIT_9103), "初始化失败（" + c15510j3.f83335a + WatchConstant.FAT_FS_ROOT + e.getClass().getSimpleName() + "）");
                                                }
                                                interfaceC16567l3.invoke(C20233o.m95610a(C20233o.m95611b(C20234p.m95620a(cVar))));
                                                objM12000d2 = C2767a.f13136a.m12000d();
                                                c2744b2 = C2744b.this;
                                                synchronized (objM12000d2) {
                                                    if (c2744b2.f13023h == c15510j1.f83335a) {
                                                        c2744b2.f13023h = null;
                                                    }
                                                    C20221e0 c20221e14 = C20221e0.f100007a;
                                                    return C20221e0.f100007a;
                                                }
                                            }
                                        }
                                        try {
                                            throw new IllegalStateException("初始化已取消");
                                        } catch (Throwable th10) {
                                            th = th10;
                                        }
                                    } catch (Throwable th11) {
                                        th = th11;
                                    }
                                    throw th;
                                }
                            } catch (Exception e12) {
                                e = e12;
                                obj3 = str;
                            }
                        } catch (Throwable th12) {
                            th = th12;
                            c15510j0 = c15510j4;
                            objM12000d = C2767a.f13136a.m12000d();
                            c2744b = C2744b.this;
                            synchronized (objM12000d) {
                                try {
                                    if (c2744b.f13023h == c15510j0.f83335a) {
                                        c2744b.f13023h = null;
                                    }
                                    C20221e0 c20221e15 = C20221e0.f100007a;
                                } catch (Throwable th13) {
                                    throw th13;
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th14) {
                        th = th14;
                        c15510j0 = str;
                        objM12000d = C2767a.f13136a.m12000d();
                        c2744b = C2744b.this;
                        synchronized (objM12000d) {
                            if (c2744b.f13023h == c15510j0.f83335a) {
                                c2744b.f13023h = null;
                            }
                            C20221e0 c20221e16 = C20221e0.f100007a;
                            throw th;
                        }
                    }
                } catch (Exception e13) {
                    e = e13;
                    j10 = jNanoTime;
                }
            } catch (Throwable th15) {
                th = th15;
                c15510j0 = obj2;
            }
        }

        /* JADX WARN: Type inference failed for: r4v1, types: [T, okhttp3.Call] */
        /* JADX INFO: renamed from: a */
        public static final String m11839a(C15510j0 c15510j0, C2744b c2744b, d dVar, C2749c c2749c, long j10, C15510j0 c15510j1, C2767a.b bVar) throws IllegalAccessException, IOException, InvocationTargetException {
            String strString;
            c15510j0.f83335a = "authorization";
            ?? M11790a = c2744b.m11790a(dVar);
            if (c2749c != null) {
                c2749c.m11883a("query_device", M11790a.request(), C20803r.m97728o("mac", "channle", "type"));
            }
            C2767a c2767a = C2767a.f13136a;
            synchronized (c2767a.m12000d()) {
                if (j10 == c2744b.f13022g.get()) {
                    c15510j1.f83335a = M11790a;
                    c2744b.f13023h = M11790a;
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } else {
                    throw new IllegalStateException("初始化已取消");
                }
            }
            Response responseExecute = M11790a.execute();
            if (c2749c != null) {
                try {
                    c2749c.m11886b(responseExecute.code());
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C15099c.m78093a(responseExecute, th2);
                        throw th3;
                    }
                }
            }
            if (!responseExecute.isSuccessful()) {
                throw new IOException("HTTP " + responseExecute.code());
            }
            ResponseBody responseBodyBody = responseExecute.body();
            if (responseBodyBody != null && (strString = responseBodyBody.string()) != null) {
                C15099c.m78093a(responseExecute, null);
                synchronized (c2767a.m12000d()) {
                    if (j10 == c2744b.f13022g.get()) {
                        C2773d.f13165r.m12168a().m12106a(bVar, strString);
                    } else {
                        throw new IllegalStateException("初始化已取消");
                    }
                }
                return strString;
            }
            throw new IOException("初始化响应体为空");
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m11798a(DownloadVideoBody downloadVideoBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        downloadVideoBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2773d.f13165r.m12168a().m12112a(downloadVideoBody, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: a */
    public final void m11795a(ChatRoomInfoDetailBody chatRoomInfoDetailBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        chatRoomInfoDetailBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2773d.f13165r.m12168a().m12109a(chatRoomInfoDetailBody, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: a */
    public final void m11793a(AudioFile2TextBody audioFile2TextBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        audioFile2TextBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2773d.f13165r.m12168a().m12107a(audioFile2TextBody, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: a */
    public final void m11794a(AudioJson2TextBody audioJson2TextBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        audioJson2TextBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2773d.f13165r.m12168a().m12108a(audioJson2TextBody, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: a */
    public final void m11811a(boolean z10) {
        synchronized (C2767a.f13136a.m12000d()) {
            try {
                C2773d.b bVar = C2773d.f13165r;
                if (bVar.m12168a().m12156i() != z10) {
                    m11813b();
                }
                bVar.m12168a().m12138b(z10);
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
