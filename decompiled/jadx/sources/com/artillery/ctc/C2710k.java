package com.artillery.ctc;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.Log;
import bo.InterfaceC2014e;
import ca.C2158a;
import ca.C2159b;
import co.C2524c;
import com.android.mltcode.paycertification.utils.Constant;
import com.artillery.ctc.base.AiGcBody;
import com.artillery.ctc.base.AsrModel;
import com.artillery.ctc.base.AsrSilkyModel;
import com.artillery.ctc.base.Audio2TextBody;
import com.artillery.ctc.base.Audio2TextBodyRaw;
import com.artillery.ctc.base.AzureConfigData;
import com.artillery.ctc.base.AzureConfigResult;
import com.artillery.ctc.base.BaseResult;
import com.artillery.ctc.base.ChatBodyRequest;
import com.artillery.ctc.base.ChatPictureRequestBody;
import com.artillery.ctc.base.ChatRequestBody;
import com.artillery.ctc.base.ChatResponseAnswer;
import com.artillery.ctc.base.ChatResponseResult;
import com.artillery.ctc.base.GPTInternalBody;
import com.artillery.ctc.base.HealthDataBody;
import com.artillery.ctc.base.HealthQABody;
import com.artillery.ctc.base.IflytekData;
import com.artillery.ctc.base.IflytekResponseData;
import com.artillery.ctc.base.IflytekResult;
import com.artillery.ctc.base.KeyResult;
import com.artillery.ctc.base.LanguageResult;
import com.artillery.ctc.base.LargeModel;
import com.artillery.ctc.base.NetChatBody;
import com.artillery.ctc.base.OverseasConfigModel;
import com.artillery.ctc.base.QueryBody;
import com.artillery.ctc.base.Result;
import com.artillery.ctc.base.SmartRecognizeAsrResult;
import com.artillery.ctc.base.StockQueryBody;
import com.artillery.ctc.base.Text2AudioBody;
import com.artillery.ctc.base.Text2AudioSilkyBody;
import com.artillery.ctc.base.Text2AudioSilkyConfig;
import com.artillery.ctc.base.Text2MusicBody;
import com.artillery.ctc.base.TranslateBody;
import com.artillery.ctc.base.TranslateModelResult;
import com.artillery.ctc.base.WrapResult;
import com.artillery.ctc.helper.resultUtils.Decoder;
import com.artillery.ctc.interfaces.IChatPictureCallback;
import com.artillery.ctc.interfaces.IResultCallback;
import com.artillery.ctc.interfaces.ISimpleCallback;
import com.artillery.ctc.uitls.Base64Utils;
import com.artillery.ctc.uitls.DeviceUtils;
import com.artillery.ctc.uitls.MemoryConstants;
import com.artillery.wechat.base.Urls;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.drake.net.exception.ConvertException;
import com.drake.net.exception.NetException;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.jieli.component.utils.SystemUtil;
import com.umeng.analytics.pro.C11807bt;
import java.io.InputStream;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15521p;
import kotlin.jvm.internal.C15526s;
import kotlin.reflect.C15552r;
import la.C15670a;
import ma.AbstractC15934a;
import ma.C15935b;
import ma.C15938e;
import ma.C15939f;
import ma.C15940g;
import ma.EnumC15937d;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import okhttp3.internal.http2.Http2Connection;
import org.bouncycastle.i18n.TextBundle;
import org.json.JSONArray;
import org.json.JSONObject;
import p278d8.AbstractC13027d;
import p278d8.AbstractC13033j;
import p278d8.AbstractC13035l;
import p278d8.C13028e;
import p301e8.C13295b;
import p301e8.C13298e;
import p301e8.C13300g;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p411ja.C14805a;
import p614rp.C18248r0;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20234p;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p765yn.C20802q;
import p765yn.C20803r;
import p765yn.C20804s;
import p766yo.AbstractC20858j0;
import p766yo.AbstractC20875m2;
import p766yo.C20834e1;
import p766yo.C20835e2;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20923y2;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20863k0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: com.artillery.ctc.k */
/* JADX INFO: loaded from: classes.dex */
public final class C2710k {

    /* JADX INFO: renamed from: h */
    public static final f f12397h = new f(null);

    /* JADX INFO: renamed from: i */
    public static final InterfaceC20227i f12398i = C20228j.m95604b(EnumC20229k.SYNCHRONIZED, c.f12430f);

    /* JADX INFO: renamed from: a */
    public final InterfaceC20227i f12399a;

    /* JADX INFO: renamed from: b */
    public Context f12400b;

    /* JADX INFO: renamed from: c */
    public C13295b f12401c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC20227i f12402d;

    /* JADX INFO: renamed from: e */
    public HashMap f12403e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC20227i f12404f;

    /* JADX INFO: renamed from: g */
    public InterfaceC20820b2 f12405g;

    /* JADX INFO: renamed from: com.artillery.ctc.k$a */
    public static final class a implements ISimpleCallback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC16567l f12406a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C2710k f12407b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ GPTInternalBody f12408c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC16567l f12409d;

        public a(InterfaceC16567l interfaceC16567l, C2710k c2710k, GPTInternalBody gPTInternalBody, InterfaceC16567l interfaceC16567l2) {
            this.f12406a = interfaceC16567l;
            this.f12407b = c2710k;
            this.f12408c = gPTInternalBody;
            this.f12409d = interfaceC16567l2;
        }

        @Override // com.artillery.ctc.interfaces.ISimpleCallback
        public void onSuccess(String str) {
            String answer;
            str.getClass();
            try {
                this.f12406a.invoke(str);
                if (str.length() != 0 && str.length() > 0) {
                    String str2 = ((BaseResult) new Gson().fromJson(str, BaseResult.class)).type;
                    if (C19606c0.m93815H("dcs", str2, true) || !C19606c0.m93815H("response", str2, true)) {
                        return;
                    }
                    ChatResponseResult chatResponseResultM11337c = this.f12407b.m11337c(str);
                    if (chatResponseResultM11337c.getEnded() == 1) {
                        ChatResponseAnswer data = chatResponseResultM11337c.getData();
                        String str3 = "";
                        if (data != null) {
                            answer = data.getAnswer();
                            if (answer == null) {
                                answer = "";
                            }
                        } else {
                            answer = null;
                        }
                        if (answer != null) {
                            str3 = answer;
                        }
                        C2711l c2711lM11505a = C2711l.f12678l.m11505a();
                        GPTInternalBody gPTInternalBody = this.f12408c;
                        Text2AudioSilkyBody text2AudioSilkyBody = gPTInternalBody.tts;
                        Base64Utils.Companion companion = Base64Utils.Companion;
                        byte[] bytes = str3.getBytes(gPTInternalBody.asr.getTtsEncodingByLanguage());
                        bytes.getClass();
                        c2711lM11505a.m11496g(Text2AudioSilkyBody.copy$default(text2AudioSilkyBody, companion.encodeToString(bytes), null, null, 6, null), this.f12409d);
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$a0 */
    public static final class a0 extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12410h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f12411i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ChatRequestBody f12412j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2710k f12413k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ ISimpleCallback f12414l;

        /* JADX INFO: renamed from: com.artillery.ctc.k$a0$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ InterfaceC20877n0 f12415f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ ISimpleCallback f12416g;

            /* JADX INFO: renamed from: com.artillery.ctc.k$a0$a$a, reason: collision with other inner class name */
            public static final class C21496a extends AbstractC13442m implements InterfaceC16571p {

                /* JADX INFO: renamed from: h */
                public int f12417h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ISimpleCallback f12418i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f12419j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21496a(ISimpleCallback iSimpleCallback, String str, InterfaceC2014e interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f12418i = iSimpleCallback;
                    this.f12419j = str;
                }

                @Override // no.InterfaceC16571p
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                    return ((C21496a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                    return new C21496a(this.f12418i, this.f12419j, interfaceC2014e);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    C2524c.m10689f();
                    if (this.f12417h != 0) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    this.f12418i.onSuccess(this.f12419j);
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC20877n0 interfaceC20877n0, ISimpleCallback iSimpleCallback) {
                super(1);
                this.f12415f = interfaceC20877n0;
                this.f12416g = iSimpleCallback;
            }

            /* JADX INFO: renamed from: b */
            public final void m11380b(String str) {
                str.getClass();
                C20852i.m97865d(this.f12415f, C20834e1.m97805c(), null, new C21496a(this.f12416g, str, null), 2, null);
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11380b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.artillery.ctc.k$a0$b */
        public static final class b extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public static final b f12420f = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m11382b(String str) {
                str.getClass();
                Log.d("burialPoint", "chatWithBody: " + str);
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11382b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a0(ChatRequestBody chatRequestBody, C2710k c2710k, ISimpleCallback iSimpleCallback, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12412j = chatRequestBody;
            this.f12413k = c2710k;
            this.f12414l = iSimpleCallback;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((a0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            a0 a0Var = new a0(this.f12412j, this.f12413k, this.f12414l, interfaceC2014e);
            a0Var.f12411i = obj;
            return a0Var;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12410h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f12411i;
                C2714o c2714oM11607a = C2714o.f12754a.m11607a();
                ChatRequestBody chatRequestBody = this.f12412j;
                a aVar = new a(interfaceC20877n0, this.f12414l);
                this.f12410h = 1;
                if (c2714oM11607a.m11600b(chatRequestBody, aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            try {
                this.f12413k.m11317L(C20803r.m97730q(AbstractC2712m.m11519e("chatWithBodyOverseas", this.f12412j.getTid())), b.f12420f);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$a1 */
    public static final class a1 extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ISimpleCallback f12421f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a1(ISimpleCallback iSimpleCallback) {
            super(1);
            this.f12421f = iSimpleCallback;
        }

        /* JADX INFO: renamed from: b */
        public final void m11383b(String str) {
            str.getClass();
            this.f12421f.onSuccess(str);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11383b((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$b */
    public static final class b extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public static final b f12422f = new b();

        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m11384b(String str) {
            str.getClass();
            Log.d("burialPoint", "translateWithBodyOverseas: " + str);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11384b((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$b0 */
    public static final class b0 extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12423h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Text2AudioBody f12424i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2710k f12425j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ISimpleCallback f12426k;

        /* JADX INFO: renamed from: com.artillery.ctc.k$b0$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ ISimpleCallback f12427f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ISimpleCallback iSimpleCallback) {
                super(1);
                this.f12427f = iSimpleCallback;
            }

            /* JADX INFO: renamed from: b */
            public final void m11386b(String str) {
                str.getClass();
                this.f12427f.onSuccess(str);
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11386b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.artillery.ctc.k$b0$b */
        public static final class b extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public static final b f12428f = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m11387b(String str) {
                str.getClass();
                Log.d("burialPoint", "text2Audio: " + str);
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11387b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b0(Text2AudioBody text2AudioBody, C2710k c2710k, ISimpleCallback iSimpleCallback, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12424i = text2AudioBody;
            this.f12425j = c2710k;
            this.f12426k = iSimpleCallback;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((b0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new b0(this.f12424i, this.f12425j, this.f12426k, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            b0 b0Var;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12423h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C2707h c2707hM11257a = C2707h.f12331e.m11257a();
                Text2AudioBody text2AudioBody = this.f12424i;
                a aVar = new a(this.f12426k);
                this.f12423h = 1;
                b0Var = this;
                if (C2707h.m11235e(c2707hM11257a, text2AudioBody, false, aVar, b0Var, 2, null) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                b0Var = this;
            }
            try {
                b0Var.f12425j.m11317L(C20803r.m97730q(AbstractC2712m.m11519e("text2Audio for baidu", b0Var.f12424i.tid)), b.f12428f);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$b1 */
    public static final class b1 extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final b1 f12429f = new b1();

        public b1() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HashMap invoke() {
            return new HashMap();
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final c f12430f = new c();

        public c() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C2710k invoke() {
            return new C2710k(null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$c0 */
    public static final class c0 extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12431h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NetChatBody f12432i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ IResultCallback f12433j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2710k f12434k;

        /* JADX INFO: renamed from: com.artillery.ctc.k$c0$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public static final a f12435f = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m11391b(String str) {
                str.getClass();
                Log.d("burialPoint", "chatWithBody: " + str);
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11391b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c0(NetChatBody netChatBody, IResultCallback iResultCallback, C2710k c2710k, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12432i = netChatBody;
            this.f12433j = iResultCallback;
            this.f12434k = c2710k;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((c0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new c0(this.f12432i, this.f12433j, this.f12434k, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            String str = "";
            C2524c.m10689f();
            if (this.f12431h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            try {
                C2714o.f12754a.m11607a().m11605k(this.f12432i, this.f12433j);
            } catch (Exception e10) {
                e10.printStackTrace();
                IResultCallback iResultCallback = this.f12433j;
                Integer numM71958e = C13431b.m71958e(Constant.RESULT_CODE_90000);
                String message = e10.getMessage();
                if (message == null) {
                    message = "";
                }
                iResultCallback.onFail(numM71958e, message);
            }
            C2710k c2710k = this.f12434k;
            try {
                String str2 = this.f12432i.requestId;
                if (str2 != null) {
                    str = str2;
                }
                c2710k.m11317L(C20803r.m97730q(AbstractC2712m.m11519e("postChatThirdReq", str)), a.f12435f);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$d */
    public static final class d implements ISimpleCallback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC16567l f12436a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C2710k f12437b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ GPTInternalBody f12438c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC16567l f12439d;

        /* JADX INFO: renamed from: com.artillery.ctc.k$d$a */
        public static final class a extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: h */
            public int f12440h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ GPTInternalBody f12441i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f12442j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ C2710k f12443k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC16567l f12444l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(GPTInternalBody gPTInternalBody, String str, C2710k c2710k, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f12441i = gPTInternalBody;
                this.f12442j = str;
                this.f12443k = c2710k;
                this.f12444l = interfaceC16567l;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                return new a(this.f12441i, this.f12442j, this.f12443k, this.f12444l, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                String strOptString;
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f12440h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    ChatRequestBody.Oversea oversea = this.f12441i.gptBody.oversea;
                    if (oversea != null ? C15526s.m79938b(oversea.stream, C13431b.m71954a(true)) : false) {
                        JSONObject jSONObject = new JSONObject(this.f12442j);
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("choices");
                        if (jSONArrayOptJSONArray == null) {
                            return C20221e0.f100007a;
                        }
                        AbstractC2712m.m11518d("openAiChatOverseas => length => " + jSONArrayOptJSONArray.length(), null, 1, null);
                        if (jSONArrayOptJSONArray.length() <= 0) {
                            return C20221e0.f100007a;
                        }
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
                        String strOptString2 = jSONObject.optString("id");
                        if (strOptString2 == null) {
                            strOptString2 = "";
                        }
                        String strOptString3 = jSONObjectOptJSONObject.optString("finish_reason", "");
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("delta");
                        String strOptString4 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("content") : null;
                        if (strOptString4 == null) {
                            strOptString4 = "";
                        }
                        String strM11344g = this.f12443k.m11344g(strOptString2, strOptString4);
                        AbstractC2712m.m11518d("finish_reason => " + strOptString3 + ", result => " + strM11344g, null, 1, null);
                        if (C19606c0.m93815H("stop", strOptString3, true)) {
                            C2715p c2715pM11667a = C2715p.f12832q.m11667a();
                            Text2AudioSilkyConfig text2AudioSilkyConfig = this.f12441i.tts.config;
                            strOptString = text2AudioSilkyConfig != null ? text2AudioSilkyConfig.language : null;
                            c2715pM11667a.m11655m(strOptString != null ? strOptString : "", strM11344g, this.f12444l);
                        }
                    } else {
                        JSONObject jSONObjectOptJSONObject3 = new JSONObject(this.f12442j).optJSONObject("rows");
                        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONObject("data") : null;
                        strOptString = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("answer") : null;
                        String str = strOptString == null ? "" : strOptString;
                        if (str.length() > 0) {
                            C2715p c2715pM11667a2 = C2715p.f12832q.m11667a();
                            Text2AudioSilkyBody text2AudioSilkyBodyCopy$default = Text2AudioSilkyBody.copy$default(this.f12441i.tts, str, null, null, 6, null);
                            InterfaceC16567l interfaceC16567l = this.f12444l;
                            this.f12440h = 1;
                            if (c2715pM11667a2.m11649b(text2AudioSilkyBodyCopy$default, interfaceC16567l, this) == objM10689f) {
                                return objM10689f;
                            }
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

        public d(InterfaceC16567l interfaceC16567l, C2710k c2710k, GPTInternalBody gPTInternalBody, InterfaceC16567l interfaceC16567l2) {
            this.f12436a = interfaceC16567l;
            this.f12437b = c2710k;
            this.f12438c = gPTInternalBody;
            this.f12439d = interfaceC16567l2;
        }

        @Override // com.artillery.ctc.interfaces.ISimpleCallback
        public void onSuccess(String str) {
            str.getClass();
            try {
                this.f12436a.invoke(str);
                if (str.length() == 0) {
                    return;
                }
                AbstractC2712m.m11518d("openAiChatOverseas => json => ".concat(str), null, 1, null);
                C20852i.m97865d(this.f12437b.m11374x0(), null, null, new a(this.f12438c, str, this.f12437b, this.f12439d, null), 3, null);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$d0 */
    public static final class d0 extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12445h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Text2AudioBody f12446i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16567l f12447j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2710k f12448k;

        /* JADX INFO: renamed from: com.artillery.ctc.k$d0$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public static final a f12449f = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m11394b(String str) {
                str.getClass();
                Log.d("burialPoint", "text2AudioAfterPlay: " + str);
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11394b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d0(Text2AudioBody text2AudioBody, InterfaceC16567l interfaceC16567l, C2710k c2710k, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12446i = text2AudioBody;
            this.f12447j = interfaceC16567l;
            this.f12448k = c2710k;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((d0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new d0(this.f12446i, this.f12447j, this.f12448k, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12445h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C2707h c2707hM11257a = C2707h.f12331e.m11257a();
                Text2AudioBody text2AudioBody = this.f12446i;
                InterfaceC16567l interfaceC16567l = this.f12447j;
                this.f12445h = 1;
                if (c2707hM11257a.m11243c(text2AudioBody, interfaceC16567l, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            try {
                this.f12448k.m11317L(C20803r.m97730q(AbstractC2712m.m11519e("text2AudioAfterPlay for baidu", this.f12446i.tid)), a.f12449f);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$e */
    public static final class e extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12450h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ QueryBody f12451i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16567l f12452j;

        /* JADX INFO: renamed from: com.artillery.ctc.k$e$a */
        public static final class a extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: h */
            public int f12453h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC16567l f12454i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f12455j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC16567l interfaceC16567l, String str, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f12454i = interfaceC16567l;
                this.f12455j = str;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                return new a(this.f12454i, this.f12455j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f12453h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f12454i.invoke(this.f12455j);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.artillery.ctc.k$e$b */
        public static final class b extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: h */
            public int f12456h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC16567l f12457i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f12457i = interfaceC16567l;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                return new b(this.f12457i, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f12456h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f12457i.invoke("");
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.artillery.ctc.k$e$c */
        public static final class c extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ QueryBody f12458f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(QueryBody queryBody) {
                super(1);
                this.f12458f = queryBody;
            }

            /* JADX INFO: renamed from: b */
            public final void m11398b(C15935b c15935b) {
                c15935b.getClass();
                String json = new Gson().toJson(this.f12458f);
                json.getClass();
                c15935b.m81407A(AbstractC2712m.m11515a(json));
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11398b((C15935b) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(QueryBody queryBody, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12451i = queryBody;
            this.f12452j = interfaceC16567l;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new e(this.f12451i, this.f12452j, interfaceC2014e);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x007f, code lost:
        
            if (p766yo.C20842g.m97842g(r0, r2, r13) == r1) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00b6, code lost:
        
            if (p766yo.C20842g.m97842g(r14, r0, r13) == r1) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00b8, code lost:
        
            return r1;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12450h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C15935b c15935bM9163f = C2158a.m9163f("/thrid/app/knowledgeable", null, new c(this.f12451i), 2, null);
                    C2159b.f9801a.m9171h();
                    C15938e.m81425d(c15935bM9163f.m81395k(), C15512k0.m79901j(String.class));
                    Response responseExecute = c15935bM9163f.m81394j().newCall(c15935bM9163f.mo81390f()).execute();
                    try {
                        Object objMo73705a = C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79901j(String.class)), responseExecute);
                        if (objMo73705a == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        String str = (String) objMo73705a;
                        AbstractC20875m2 abstractC20875m2M97805c = C20834e1.m97805c();
                        a aVar = new a(this.f12452j, str, null);
                        this.f12450h = 1;
                    } catch (NetException e10) {
                        throw e10;
                    } catch (CancellationException e11) {
                        throw e11;
                    } catch (Throwable th2) {
                        throw new ConvertException(responseExecute, "An unexpected error occurred in the converter", th2, null, 8, null);
                    }
                } else {
                    if (i10 != 1 && i10 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
            } catch (Exception e12) {
                e12.printStackTrace();
                AbstractC20875m2 abstractC20875m2M97805c2 = C20834e1.m97805c();
                b bVar = new b(this.f12452j, null);
                this.f12450h = 2;
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$e0 */
    public static final class e0 extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12459h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NetChatBody f12460i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ IResultCallback f12461j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2710k f12462k;

        /* JADX INFO: renamed from: com.artillery.ctc.k$e0$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public static final a f12463f = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m11400b(String str) {
                str.getClass();
                Log.d("burialPoint", "chatWithBody: " + str);
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11400b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e0(NetChatBody netChatBody, IResultCallback iResultCallback, C2710k c2710k, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12460i = netChatBody;
            this.f12461j = iResultCallback;
            this.f12462k = c2710k;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((e0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new e0(this.f12460i, this.f12461j, this.f12462k, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            String str = "";
            C2524c.m10689f();
            if (this.f12459h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            try {
                C2714o.f12754a.m11607a().m11603i(this.f12460i, this.f12461j);
            } catch (Exception e10) {
                e10.printStackTrace();
                IResultCallback iResultCallback = this.f12461j;
                Integer numM71958e = C13431b.m71958e(Constant.RESULT_CODE_90000);
                String message = e10.getMessage();
                if (message == null) {
                    message = "";
                }
                iResultCallback.onFail(numM71958e, message);
            }
            C2710k c2710k = this.f12462k;
            try {
                String str2 = this.f12460i.requestId;
                if (str2 != null) {
                    str = str2;
                }
                c2710k.m11317L(C20803r.m97730q(AbstractC2712m.m11519e("postChatThirdReq", str)), a.f12463f);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$f0 */
    public static final class f0 extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12464h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Text2AudioBody f12465i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16567l f12466j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2710k f12467k;

        /* JADX INFO: renamed from: com.artillery.ctc.k$f0$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public static final a f12468f = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m11404b(String str) {
                str.getClass();
                Log.d("burialPoint", "text2AudioAfterPlayOverseas: " + str);
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11404b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f0(Text2AudioBody text2AudioBody, InterfaceC16567l interfaceC16567l, C2710k c2710k, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12465i = text2AudioBody;
            this.f12466j = interfaceC16567l;
            this.f12467k = c2710k;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((f0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new f0(this.f12465i, this.f12466j, this.f12467k, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f12464h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C2715p c2715pM11667a = C2715p.f12832q.m11667a();
            Text2AudioBody text2AudioBody = this.f12465i;
            c2715pM11667a.m11663w(text2AudioBody.lan, text2AudioBody.tex, this.f12466j);
            try {
                this.f12467k.m11317L(C20803r.m97730q(AbstractC2712m.m11519e("text2AudioAfterPlayOverseas", this.f12465i.tid)), a.f12468f);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$g */
    public static final class g extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12469h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StockQueryBody f12470i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16567l f12471j;

        /* JADX INFO: renamed from: com.artillery.ctc.k$g$a */
        public static final class a extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: h */
            public int f12472h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC16567l f12473i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f12474j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC16567l interfaceC16567l, String str, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f12473i = interfaceC16567l;
                this.f12474j = str;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                return new a(this.f12473i, this.f12474j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f12472h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC16567l interfaceC16567l = this.f12473i;
                String str = this.f12474j;
                if (str == null) {
                    str = "";
                }
                interfaceC16567l.invoke(str);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(StockQueryBody stockQueryBody, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12470i = stockQueryBody;
            this.f12471j = interfaceC16567l;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new g(this.f12470i, this.f12471j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12469h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM11225a = C2706g.f12322a.m11230a().m11225a(this.f12470i);
                AbstractC20875m2 abstractC20875m2M97805c = C20834e1.m97805c();
                a aVar = new a(this.f12471j, strM11225a, null);
                this.f12469h = 1;
                if (C20842g.m97842g(abstractC20875m2M97805c, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.artillery.ctc.k$g0 */
    public static final class g0 extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12475h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f12476i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ChatBodyRequest f12477j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ISimpleCallback f12478k;

        /* JADX INFO: renamed from: com.artillery.ctc.k$g0$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ InterfaceC20877n0 f12479f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ ISimpleCallback f12480g;

            /* JADX INFO: renamed from: com.artillery.ctc.k$g0$a$a, reason: collision with other inner class name */
            public static final class C21497a extends AbstractC13442m implements InterfaceC16571p {

                /* JADX INFO: renamed from: h */
                public int f12481h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ISimpleCallback f12482i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f12483j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21497a(ISimpleCallback iSimpleCallback, String str, InterfaceC2014e interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f12482i = iSimpleCallback;
                    this.f12483j = str;
                }

                @Override // no.InterfaceC16571p
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                    return ((C21497a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                    return new C21497a(this.f12482i, this.f12483j, interfaceC2014e);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    C2524c.m10689f();
                    if (this.f12481h != 0) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    this.f12482i.onSuccess(this.f12483j);
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC20877n0 interfaceC20877n0, ISimpleCallback iSimpleCallback) {
                super(1);
                this.f12479f = interfaceC20877n0;
                this.f12480g = iSimpleCallback;
            }

            /* JADX INFO: renamed from: b */
            public final void m11408b(String str) {
                str.getClass();
                C20852i.m97865d(this.f12479f, C20834e1.m97805c(), null, new C21497a(this.f12480g, str, null), 2, null);
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11408b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g0(ChatBodyRequest chatBodyRequest, ISimpleCallback iSimpleCallback, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12477j = chatBodyRequest;
            this.f12478k = iSimpleCallback;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((g0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            g0 g0Var = new g0(this.f12477j, this.f12478k, interfaceC2014e);
            g0Var.f12476i = obj;
            return g0Var;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f12475h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C2705f.f12310d.m11218a().m11211d(this.f12477j, new a((InterfaceC20877n0) this.f12476i, this.f12478k));
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$h */
    public static final class h extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public static final h f12484f = new h();

        public h() {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m11410b(String str) {
            str.getClass();
            Log.d("burialPoint", "aiImageWithBody: " + str);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11410b((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$h0 */
    public static final class h0 extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12485h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Text2AudioSilkyBody f12486i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16567l f12487j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h0(Text2AudioSilkyBody text2AudioSilkyBody, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12486i = text2AudioSilkyBody;
            this.f12487j = interfaceC16567l;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((h0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new h0(this.f12486i, this.f12487j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f12485h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C2711l.f12678l.m11505a().m11496g(this.f12486i, this.f12487j);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$i */
    public static final class i extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12488h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ChatPictureRequestBody f12489i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ IChatPictureCallback f12490j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2710k f12491k;

        /* JADX INFO: renamed from: com.artillery.ctc.k$i$a */
        public /* synthetic */ class a extends C15521p implements InterfaceC16571p {
            public a(Object obj) {
                super(2, obj, IChatPictureCallback.class, "onFail", "onFail(ILjava/lang/String;)V", 0);
            }

            /* JADX INFO: renamed from: i */
            public final void m11413i(int i10, String str) {
                str.getClass();
                ((IChatPictureCallback) this.receiver).onFail(i10, str);
            }

            @Override // no.InterfaceC16571p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m11413i(((Number) obj).intValue(), (String) obj2);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.artillery.ctc.k$i$b */
        public /* synthetic */ class b extends C15521p implements InterfaceC16567l {
            public b(Object obj) {
                super(1, obj, IChatPictureCallback.class, "onSuccess", "onSuccess(Ljava/util/List;)V", 0);
            }

            /* JADX INFO: renamed from: i */
            public final void m11414i(List list) {
                list.getClass();
                ((IChatPictureCallback) this.receiver).onSuccess(list);
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11414i((List) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.artillery.ctc.k$i$c */
        public static final class c extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public static final c f12492f = new c();

            public c() {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m11415b(String str) {
                str.getClass();
                Log.d("burialPoint", "aiImageWithBodyOverseas: " + str);
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11415b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(ChatPictureRequestBody chatPictureRequestBody, IChatPictureCallback iChatPictureCallback, C2710k c2710k, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12489i = chatPictureRequestBody;
            this.f12490j = iChatPictureCallback;
            this.f12491k = c2710k;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new i(this.f12489i, this.f12490j, this.f12491k, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12488h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C2714o c2714oM11607a = C2714o.f12754a.m11607a();
                ChatPictureRequestBody chatPictureRequestBody = this.f12489i;
                a aVar = new a(this.f12490j);
                b bVar = new b(this.f12490j);
                this.f12488h = 1;
                if (c2714oM11607a.m11599a(chatPictureRequestBody, aVar, bVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            try {
                this.f12491k.m11317L(C20803r.m97730q(AbstractC2712m.m11519e("aiImageWithBodyOverseas", this.f12489i.tid)), c.f12492f);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$i0 */
    public static final class i0 extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12493h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC16567l f12494i;

        /* JADX INFO: renamed from: com.artillery.ctc.k$i0$a */
        public static final class a extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: h */
            public int f12495h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC16567l f12496i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ List f12497j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC16567l interfaceC16567l, List list, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f12496i = interfaceC16567l;
                this.f12497j = list;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                return new a(this.f12496i, this.f12497j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f12495h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC16567l interfaceC16567l = this.f12496i;
                String json = new Gson().toJson(this.f12497j);
                json.getClass();
                interfaceC16567l.invoke(json);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i0(InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12494i = interfaceC16567l;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((i0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new i0(this.f12494i, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12493h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    List listM93879P0 = C19614g0.m93879P0(C2708i.f12386d.m11281a().m11276f().getSupportLangure(), new String[]{SystemInfoUtil.COMMA}, false, 0, 6, null);
                    ArrayList arrayList = new ArrayList(C20804s.m97735v(listM93879P0, 10));
                    Iterator it = listM93879P0.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new LanguageResult((String) it.next(), null, 2, null));
                    }
                    AbstractC20875m2 abstractC20875m2M97805c = C20834e1.m97805c();
                    a aVar = new a(this.f12494i, arrayList, null);
                    this.f12493h = 1;
                    if (C20842g.m97842g(abstractC20875m2M97805c, aVar, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                this.f12494i.invoke("");
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$j */
    public static final class j extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12498h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StockQueryBody f12499i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16567l f12500j;

        /* JADX INFO: renamed from: com.artillery.ctc.k$j$a */
        public static final class a extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: h */
            public int f12501h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC16567l f12502i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f12503j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC16567l interfaceC16567l, String str, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f12502i = interfaceC16567l;
                this.f12503j = str;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                return new a(this.f12502i, this.f12503j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f12501h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC16567l interfaceC16567l = this.f12502i;
                String str = this.f12503j;
                if (str == null) {
                    str = "";
                }
                interfaceC16567l.invoke(str);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(StockQueryBody stockQueryBody, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12499i = stockQueryBody;
            this.f12500j = interfaceC16567l;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((j) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new j(this.f12499i, this.f12500j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12498h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM11227d = C2706g.f12322a.m11230a().m11227d(this.f12499i);
                AbstractC20875m2 abstractC20875m2M97805c = C20834e1.m97805c();
                a aVar = new a(this.f12500j, strM11227d, null);
                this.f12498h = 1;
                if (C20842g.m97842g(abstractC20875m2M97805c, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.artillery.ctc.k$j0 */
    public static final class j0 extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public static final j0 f12504f = new j0();

        public j0() {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m11420b(String str) {
            str.getClass();
            Log.d("burialPoint", "text2AudioInternal: " + str);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11420b((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$k */
    public static final class k extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12505h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ChatPictureRequestBody f12506i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ IChatPictureCallback f12507j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2710k f12508k;

        /* JADX INFO: renamed from: com.artillery.ctc.k$k$a */
        public /* synthetic */ class a extends C15521p implements InterfaceC16571p {
            public a(Object obj) {
                super(2, obj, IChatPictureCallback.class, "onFail", "onFail(ILjava/lang/String;)V", 0);
            }

            /* JADX INFO: renamed from: i */
            public final void m11422i(int i10, String str) {
                str.getClass();
                ((IChatPictureCallback) this.receiver).onFail(i10, str);
            }

            @Override // no.InterfaceC16571p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m11422i(((Number) obj).intValue(), (String) obj2);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.artillery.ctc.k$k$b */
        public /* synthetic */ class b extends C15521p implements InterfaceC16567l {
            public b(Object obj) {
                super(1, obj, IChatPictureCallback.class, "onSuccess", "onSuccess(Ljava/util/List;)V", 0);
            }

            /* JADX INFO: renamed from: i */
            public final void m11423i(List list) {
                list.getClass();
                ((IChatPictureCallback) this.receiver).onSuccess(list);
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11423i((List) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.artillery.ctc.k$k$c */
        public static final class c extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public static final c f12509f = new c();

            public c() {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m11424b(String str) {
                str.getClass();
                Log.d("burialPoint", "aiImageWithBodyOverseas: " + str);
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11424b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(ChatPictureRequestBody chatPictureRequestBody, IChatPictureCallback iChatPictureCallback, C2710k c2710k, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12506i = chatPictureRequestBody;
            this.f12507j = iChatPictureCallback;
            this.f12508k = c2710k;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((k) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new k(this.f12506i, this.f12507j, this.f12508k, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12505h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C2714o c2714oM11607a = C2714o.f12754a.m11607a();
                ChatPictureRequestBody chatPictureRequestBody = this.f12506i;
                a aVar = new a(this.f12507j);
                b bVar = new b(this.f12507j);
                this.f12505h = 1;
                if (c2714oM11607a.m11604j(chatPictureRequestBody, aVar, bVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            try {
                this.f12508k.m11317L(C20803r.m97730q(AbstractC2712m.m11519e("aiImageWithBodyOverseas", this.f12506i.tid)), c.f12509f);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$k0 */
    public static final class k0 extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12510h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC16567l f12511i;

        /* JADX INFO: renamed from: com.artillery.ctc.k$k0$a */
        public static final class a extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: h */
            public int f12512h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC16567l f12513i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ List f12514j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC16567l interfaceC16567l, List list, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f12513i = interfaceC16567l;
                this.f12514j = list;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                return new a(this.f12513i, this.f12514j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f12512h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC16567l interfaceC16567l = this.f12513i;
                String json = new Gson().toJson(this.f12514j);
                json.getClass();
                interfaceC16567l.invoke(json);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k0(InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12511i = interfaceC16567l;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((k0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new k0(this.f12511i, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12510h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    List<LanguageResult> ttsConfig = C2708i.f12386d.m11281a().m11276f().getTtsConfig();
                    ArrayList arrayList = new ArrayList(C20804s.m97735v(ttsConfig, 10));
                    Iterator<T> it = ttsConfig.iterator();
                    while (it.hasNext()) {
                        arrayList.add(LanguageResult.copy$default((LanguageResult) it.next(), null, null, 3, null));
                    }
                    AbstractC20875m2 abstractC20875m2M97805c = C20834e1.m97805c();
                    a aVar = new a(this.f12511i, arrayList, null);
                    this.f12510h = 1;
                    if (C20842g.m97842g(abstractC20875m2M97805c, aVar, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                this.f12511i.invoke("");
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$l */
    public static final class l extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12515h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StockQueryBody f12516i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16567l f12517j;

        /* JADX INFO: renamed from: com.artillery.ctc.k$l$a */
        public static final class a extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: h */
            public int f12518h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC16567l f12519i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f12520j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC16567l interfaceC16567l, String str, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f12519i = interfaceC16567l;
                this.f12520j = str;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                return new a(this.f12519i, this.f12520j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f12518h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC16567l interfaceC16567l = this.f12519i;
                String str = this.f12520j;
                if (str == null) {
                    str = "";
                }
                interfaceC16567l.invoke(str);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(StockQueryBody stockQueryBody, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12516i = stockQueryBody;
            this.f12517j = interfaceC16567l;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((l) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new l(this.f12516i, this.f12517j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12515h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM11228e = C2706g.f12322a.m11230a().m11228e(this.f12516i);
                AbstractC20875m2 abstractC20875m2M97805c = C20834e1.m97805c();
                a aVar = new a(this.f12517j, strM11228e, null);
                this.f12515h = 1;
                if (C20842g.m97842g(abstractC20875m2M97805c, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.artillery.ctc.k$l0 */
    public static final class l0 extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12521h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Text2AudioSilkyBody f12522i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16567l f12523j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l0(Text2AudioSilkyBody text2AudioSilkyBody, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12522i = text2AudioSilkyBody;
            this.f12523j = interfaceC16567l;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((l0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new l0(this.f12522i, this.f12523j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12521h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C2715p c2715pM11667a = C2715p.f12832q.m11667a();
                Text2AudioSilkyBody text2AudioSilkyBody = this.f12522i;
                InterfaceC16567l interfaceC16567l = this.f12523j;
                this.f12521h = 1;
                if (c2715pM11667a.m11649b(text2AudioSilkyBody, interfaceC16567l, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.artillery.ctc.k$m */
    public static final class m extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12524h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f12525i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16567l f12526j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f12527k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ int f12528l;

        /* JADX INFO: renamed from: com.artillery.ctc.k$m$a */
        public static final class a extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: h */
            public int f12529h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC16567l f12530i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f12531j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC16567l interfaceC16567l, String str, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f12530i = interfaceC16567l;
                this.f12531j = str;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                return new a(this.f12530i, this.f12531j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f12529h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f12530i.invoke(this.f12531j);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.artillery.ctc.k$m$b */
        public static final class b extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ int f12532f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ String f12533g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10, String str) {
                super(1);
                this.f12532f = i10;
                this.f12533g = str;
            }

            /* JADX INFO: renamed from: b */
            public final void m11432b(C15940g c15940g) {
                c15940g.getClass();
                c15940g.m81388c(C11807bt.f67027aK, Integer.valueOf(this.f12532f));
                AbstractC15934a.m81385e(c15940g, "to", this.f12533g, false, 4, null);
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11432b((C15940g) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(InterfaceC16567l interfaceC16567l, String str, int i10, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12526j = interfaceC16567l;
            this.f12527k = str;
            this.f12528l = i10;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((m) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            m mVar = new m(this.f12526j, this.f12527k, this.f12528l, interfaceC2014e);
            mVar.f12525i = obj;
            return mVar;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            String str;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12524h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    String str2 = this.f12527k;
                    if (str2 != null) {
                        Locale locale = Locale.ROOT;
                        String lowerCase = str2.toLowerCase(locale);
                        lowerCase.getClass();
                        String lowerCase2 = "zh-HK".toLowerCase(locale);
                        lowerCase2.getClass();
                        if (C19614g0.m93895a0(lowerCase, lowerCase2, false, 2, null)) {
                            str = "cht";
                            str2 = str;
                        } else {
                            String lowerCase3 = "zh-TW".toLowerCase(locale);
                            lowerCase3.getClass();
                            if (C19614g0.m93895a0(str2, lowerCase3, false, 2, null)) {
                                str = "cht";
                                str2 = str;
                            } else if (C19614g0.m93895a0(str2, "-", false, 2, null)) {
                                str = (String) C20771a0.m97532X(C19614g0.m93879P0(str2, new String[]{"-"}, false, 0, 6, null));
                                str2 = str;
                            }
                        }
                    }
                    C15940g c15940gM9161d = C2158a.m9161d("https://swapi.yueqizhixiang.com/llm/aigcStyles", null, new b(this.f12528l, str2), 2, null);
                    C2159b.f9801a.m9171h();
                    C15938e.m81425d(c15940gM9161d.m81395k(), C15512k0.m79901j(String.class));
                    Response responseExecute = c15940gM9161d.m81394j().newCall(c15940gM9161d.mo81390f()).execute();
                    try {
                        Object objMo73705a = C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79901j(String.class)), responseExecute);
                        if (objMo73705a == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        String str3 = (String) objMo73705a;
                        AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                        a aVar = new a(this.f12526j, str3, null);
                        this.f12524h = 1;
                        if (C20842g.m97842g(abstractC20858j0M97804b, aVar, this) == objM10689f) {
                            return objM10689f;
                        }
                    } catch (NetException e10) {
                        throw e10;
                    } catch (CancellationException e11) {
                        throw e11;
                    } catch (Throwable th2) {
                        throw new ConvertException(responseExecute, "An unexpected error occurred in the converter", th2, null, 8, null);
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
            } catch (Exception e12) {
                e12.printStackTrace();
                InterfaceC16567l interfaceC16567l = this.f12526j;
                String message = e12.getMessage();
                if (message == null) {
                    message = "";
                }
                interfaceC16567l.invoke(message);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$m0 */
    public static final class m0 extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public static final m0 f12534f = new m0();

        public m0() {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m11433b(String str) {
            str.getClass();
            Log.d("burialPoint", "text2AudioInternal: " + str);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11433b((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$n */
    public static final class n implements ISimpleCallback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SmartRecognizeAsrResult f12535a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC16567l f12536b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f12537c;

        public n(SmartRecognizeAsrResult smartRecognizeAsrResult, InterfaceC16567l interfaceC16567l, String str) {
            this.f12535a = smartRecognizeAsrResult;
            this.f12536b = interfaceC16567l;
            this.f12537c = str;
        }

        @Override // com.artillery.ctc.interfaces.ISimpleCallback
        public void onSuccess(String str) {
            str.getClass();
            AbstractC2712m.m11518d("sourceText = " + this.f12535a.getText() + ",data = " + str + ", index = " + this.f12535a.getIndex(), null, 1, null);
            try {
                TranslateModelResult translateModelResult = (TranslateModelResult) AbstractC13035l.m70199c(str, TranslateModelResult.class);
                if (translateModelResult.getData() == null || translateModelResult.getData().isEmpty()) {
                    return;
                }
                String data = ((Result) C20771a0.m97532X(translateModelResult.getData())).getData();
                InterfaceC16567l interfaceC16567l = this.f12536b;
                JsonObject jsonObject = new JsonObject();
                SmartRecognizeAsrResult smartRecognizeAsrResult = this.f12535a;
                String str2 = this.f12537c;
                jsonObject.addProperty("translateText", data);
                jsonObject.addProperty("sourceText", smartRecognizeAsrResult.getText());
                jsonObject.addProperty("index", Integer.valueOf(smartRecognizeAsrResult.getIndex()));
                jsonObject.addProperty("targetLanguage", str2);
                String strM70201e = AbstractC13035l.m70201e(jsonObject);
                strM70201e.getClass();
                interfaceC16567l.invoke(strM70201e);
            } catch (Exception e10) {
                AbstractC2712m.m11518d(e10.getStackTrace().toString(), null, 1, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$n0 */
    public static final class n0 extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ISimpleCallback f12538f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n0(ISimpleCallback iSimpleCallback) {
            super(1);
            this.f12538f = iSimpleCallback;
        }

        /* JADX INFO: renamed from: b */
        public final void m11434b(String str) {
            str.getClass();
            this.f12538f.onSuccess(str);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11434b((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$o */
    public static final class o extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public Object f12539h;

        /* JADX INFO: renamed from: i */
        public int f12540i;

        /* JADX INFO: renamed from: j */
        public int f12541j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f12542k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Map f12543l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C2710k f12544m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ InterfaceC16567l f12545n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ InterfaceC16567l f12546o;

        /* JADX INFO: renamed from: com.artillery.ctc.k$o$a */
        public static final class a extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: h */
            public int f12547h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f12548i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f12549j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object f12550k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC16567l f12551l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Object obj, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f12549j = str;
                this.f12550k = obj;
                this.f12551l = interfaceC16567l;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                a aVar = new a(this.f12549j, this.f12550k, this.f12551l, interfaceC2014e);
                aVar.f12548i = obj;
                return aVar;
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f12547h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f12548i;
                C20835e2.m97812f(interfaceC20877n0.mo5312Z());
                C15940g c15940g = new C15940g();
                String str = this.f12549j;
                Object obj2 = this.f12550k;
                InterfaceC16567l interfaceC16567l = this.f12551l;
                c15940g.m81405u(str);
                c15940g.mo81404t(EnumC15937d.GET);
                c15940g.m81401q(interfaceC20877n0.mo5312Z().mo6504j(InterfaceC20863k0.f102079o1));
                c15940g.m81406v(obj2);
                if (interfaceC16567l != null) {
                    interfaceC16567l.invoke(c15940g);
                }
                C2159b.f9801a.m9171h();
                C15938e.m81425d(c15940g.m81395k(), C15512k0.m79896e(String.class));
                Response responseExecute = c15940g.m81394j().newCall(c15940g.mo81390f()).execute();
                try {
                    return (String) C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79896e(String.class)), responseExecute);
                } catch (NetException e10) {
                    throw e10;
                } catch (CancellationException e11) {
                    throw e11;
                } catch (Throwable th2) {
                    C13028e.m70183a(responseExecute, "An unexpected error occurred in the converter", th2, 8);
                    return null;
                }
            }
        }

        /* JADX INFO: renamed from: com.artillery.ctc.k$o$b */
        public static final class b extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: h */
            public int f12552h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f12553i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f12554j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object f12555k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC16567l f12556l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Object obj, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f12554j = str;
                this.f12555k = obj;
                this.f12556l = interfaceC16567l;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                b bVar = new b(this.f12554j, this.f12555k, this.f12556l, interfaceC2014e);
                bVar.f12553i = obj;
                return bVar;
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f12552h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f12553i;
                C20835e2.m97812f(interfaceC20877n0.mo5312Z());
                C15935b c15935b = new C15935b();
                String str = this.f12554j;
                Object obj2 = this.f12555k;
                InterfaceC16567l interfaceC16567l = this.f12556l;
                c15935b.m81405u(str);
                c15935b.mo81404t(EnumC15937d.POST);
                c15935b.m81401q(interfaceC20877n0.mo5312Z().mo6504j(InterfaceC20863k0.f102079o1));
                c15935b.m81406v(obj2);
                if (interfaceC16567l != null) {
                    interfaceC16567l.invoke(c15935b);
                }
                C2159b.f9801a.m9171h();
                C15938e.m81425d(c15935b.m81395k(), C15512k0.m79896e(String.class));
                Response responseExecute = c15935b.m81394j().newCall(c15935b.mo81390f()).execute();
                try {
                    return (String) C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79896e(String.class)), responseExecute);
                } catch (NetException e10) {
                    throw e10;
                } catch (CancellationException e11) {
                    throw e11;
                } catch (Throwable th2) {
                    C13028e.m70183a(responseExecute, "An unexpected error occurred in the converter", th2, 8);
                    return null;
                }
            }
        }

        /* JADX INFO: renamed from: com.artillery.ctc.k$o$c */
        public static final class c extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ KeyResult f12557f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ C2710k f12558g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(KeyResult keyResult, C2710k c2710k) {
                super(1);
                this.f12557f = keyResult;
                this.f12558g = c2710k;
            }

            /* JADX INFO: renamed from: b */
            public final void m11438b(C15940g c15940g) {
                c15940g.getClass();
                AbstractC15934a.m81385e(c15940g, "ak", this.f12557f.getOverSeaAk(), false, 4, null);
                AbstractC15934a.m81385e(c15940g, "sn", this.f12557f.getDeviceId(), false, 4, null);
                C2710k c2710k = this.f12558g;
                Configuration configuration = Resources.getSystem().getConfiguration();
                configuration.getClass();
                AbstractC15934a.m81385e(c15940g, C11807bt.f67003N, c2710k.m11345h(configuration).getLanguage(), false, 4, null);
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11438b((C15940g) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.artillery.ctc.k$o$d */
        public static final class d extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ Map f12559f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Map map) {
                super(1);
                this.f12559f = map;
            }

            /* JADX INFO: renamed from: b */
            public final void m11439b(C15935b c15935b) {
                c15935b.getClass();
                c15935b.m81407A(new Gson().toJson(this.f12559f));
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11439b((C15935b) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Map map, C2710k c2710k, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12543l = map;
            this.f12544m = c2710k;
            this.f12545n = interfaceC16567l;
            this.f12546o = interfaceC16567l2;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((o) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            o oVar = new o(this.f12543l, this.f12544m, this.f12545n, this.f12546o, interfaceC2014e);
            oVar.f12542k = obj;
            return oVar;
        }

        /* JADX WARN: Code duplicated, block: B:66:0x0287 A[Catch: Exception -> 0x028c, TryCatch #0 {Exception -> 0x028c, blocks: (B:64:0x0267, B:66:0x0287, B:72:0x0292, B:74:0x0298, B:77:0x029f), top: B:102:0x0267, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:69:0x028e  */
        /* JADX WARN: Code duplicated, block: B:71:0x0291  */
        /* JADX WARN: Code duplicated, block: B:74:0x0298 A[Catch: Exception -> 0x028c, TryCatch #0 {Exception -> 0x028c, blocks: (B:64:0x0267, B:66:0x0287, B:72:0x0292, B:74:0x0298, B:77:0x029f), top: B:102:0x0267, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:76:0x029e  */
        /* JADX WARN: Code duplicated, block: B:83:0x0304 A[Catch: Exception -> 0x002b, TryCatch #1 {Exception -> 0x002b, blocks: (B:7:0x0023, B:63:0x0258, B:81:0x02fc, B:83:0x0304, B:84:0x031e, B:79:0x02f8, B:14:0x0039, B:20:0x007d, B:30:0x009a, B:32:0x00b5, B:35:0x00bd, B:37:0x00dd, B:40:0x00e2, B:42:0x00ec, B:44:0x017a, B:47:0x0187, B:49:0x018d, B:52:0x0198, B:55:0x01b4, B:58:0x01bb, B:59:0x021a, B:85:0x0326, B:86:0x032e, B:89:0x0335, B:92:0x033d, B:93:0x0341, B:17:0x0048, B:64:0x0267, B:66:0x0287, B:72:0x0292, B:74:0x0298, B:77:0x029f), top: B:104:0x0013, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:84:0x031e A[Catch: Exception -> 0x002b, TryCatch #1 {Exception -> 0x002b, blocks: (B:7:0x0023, B:63:0x0258, B:81:0x02fc, B:83:0x0304, B:84:0x031e, B:79:0x02f8, B:14:0x0039, B:20:0x007d, B:30:0x009a, B:32:0x00b5, B:35:0x00bd, B:37:0x00dd, B:40:0x00e2, B:42:0x00ec, B:44:0x017a, B:47:0x0187, B:49:0x018d, B:52:0x0198, B:55:0x01b4, B:58:0x01bb, B:59:0x021a, B:85:0x0326, B:86:0x032e, B:89:0x0335, B:92:0x033d, B:93:0x0341, B:17:0x0048, B:64:0x0267, B:66:0x0287, B:72:0x0292, B:74:0x0298, B:77:0x029f), top: B:104:0x0013, inners: #0 }] */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC20877n0 interfaceC20877n0;
            Object objMo76751o0;
            int i10;
            Object objMo76751o1;
            KeyResult keyResult;
            KeyResult keyResult2;
            int i11;
            KeyResult keyResult3;
            AzureConfigData rows;
            String azureApiKey;
            String area;
            Object objM10689f = C2524c.m10689f();
            int i12 = this.f12541j;
            try {
                try {
                    if (i12 == 0) {
                        C20234p.m95621b(obj);
                        interfaceC20877n0 = (InterfaceC20877n0) this.f12542k;
                        C14805a c14805a = new C14805a(C20852i.m97863b(interfaceC20877n0, C20834e1.m97804b().mo6503f1(C20923y2.m98072b(null, 1, null)), null, new b(Constant.API_QUERY_SN, null, new d(this.f12543l), null), 2, null));
                        this.f12542k = interfaceC20877n0;
                        this.f12541j = 1;
                        objMo76751o0 = c14805a.mo76751o0(this);
                        if (objMo76751o0 == objM10689f) {
                        }
                        return objM10689f;
                    }
                    if (i12 == 1) {
                        InterfaceC20877n0 interfaceC20877n1 = (InterfaceC20877n0) this.f12542k;
                        C20234p.m95621b(obj);
                        interfaceC20877n0 = interfaceC20877n1;
                        objMo76751o0 = obj;
                    } else {
                        if (i12 != 2) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i11 = this.f12540i;
                        KeyResult keyResult4 = (KeyResult) this.f12539h;
                        keyResult2 = (KeyResult) this.f12542k;
                        C20234p.m95621b(obj);
                        keyResult = keyResult4;
                        objMo76751o1 = obj;
                    }
                    AzureConfigResult azureConfigResult = (AzureConfigResult) new Gson().fromJson((String) objMo76751o1, AzureConfigResult.class);
                    try {
                        C2708i c2708iM11281a = C2708i.f12386d.m11281a();
                        keyResult.getClass();
                        String uniqueDeviceId = DeviceUtils.getUniqueDeviceId();
                        uniqueDeviceId.getClass();
                        String mac = keyResult2.getMac();
                        String channel = keyResult2.getChannel();
                        rows = azureConfigResult.getRows();
                        if (rows != null) {
                            azureApiKey = rows.getAzureApiKey();
                        } else {
                            azureApiKey = null;
                        }
                        if (azureApiKey == null) {
                            azureApiKey = "";
                        }
                        AzureConfigData rows2 = azureConfigResult.getRows();
                        area = rows2 != null ? rows2.getArea() : null;
                        if (area == null) {
                            area = "";
                        }
                        c2708iM11281a.m11272b(keyResult.copy(((-16385) & 1) != 0 ? keyResult.deviceId : null, ((-16385) & 2) != 0 ? keyResult.appKey : null, ((-16385) & 4) != 0 ? keyResult.secretKey : null, ((-16385) & 8) != 0 ? keyResult.appid : null, ((-16385) & 16) != 0 ? keyResult.clientId : null, ((-16385) & 32) != 0 ? keyResult.clientSecret : null, ((-16385) & 64) != 0 ? keyResult.ttsAppId : null, ((-16385) & 128) != 0 ? keyResult.ttsAppKey : null, ((-16385) & 256) != 0 ? keyResult.ttsAppSecret : null, ((-16385) & 512) != 0 ? keyResult.deviceUnique : uniqueDeviceId, ((-16385) & 1024) != 0 ? keyResult.aiClientId : null, ((-16385) & 2048) != 0 ? keyResult.aiClientSecret : null, ((-16385) & 4096) != 0 ? keyResult.oversea : 0, ((-16385) & 8192) != 0 ? keyResult.overSeaAk : null, ((-16385) & 16384) != 0 ? keyResult.accountResult : null, ((-16385) & 32768) != 0 ? keyResult.accountAiResult : null, ((-16385) & 65536) != 0 ? keyResult.supportLangure : null, ((-16385) & 131072) != 0 ? keyResult.ttsConfig : null, ((-16385) & RouteGuideParams.EnlargeMapHideType.HIDE_FRONT) != 0 ? keyResult.mac : mac, ((-16385) & 524288) != 0 ? keyResult.channel : channel, ((-16385) & 1048576) != 0 ? keyResult.overseasConfig : new OverseasConfigModel(azureApiKey, area), ((-16385) & BmLocated.ALIGN_BOTTOM) != 0 ? keyResult.f12175ak : null, ((-16385) & BmLocated.ALIGN_LEFT) != 0 ? keyResult.functionType : C13431b.m71958e(i11), ((-16385) & BmLocated.ALIGN_RIGHT) != 0 ? keyResult.typeList : null, ((-16385) & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? keyResult.xfAsrAppId : null, ((-16385) & SystemUtil.FLAG_MUTABLE) != 0 ? keyResult.xfAsrAPISecret : null, ((-16385) & 67108864) != 0 ? keyResult.xfAsrAPIKey : null, ((-16385) & 134217728) != 0 ? keyResult.xfTtsAppId : null, ((-16385) & 268435456) != 0 ? keyResult.xfTtsAPISecret : null, ((-16385) & 536870912) != 0 ? keyResult.xfTtsAPIKey : null, ((-16385) & MemoryConstants.f12967GB) != 0 ? keyResult.xfVoiceName : null, ((-16385) & Integer.MIN_VALUE) != 0 ? keyResult.xfVoiceNameList : null, (255 & 1) != 0 ? keyResult.wsExpriceTime : null, (255 & 2) != 0 ? keyResult.xfAsrStdAppId : null, (255 & 4) != 0 ? keyResult.xfAsrStdAPIKey : null, (255 & 8) != 0 ? keyResult.azureApiKey : null, (255 & 16) != 0 ? keyResult.azureArea : null, (255 & 32) != 0 ? keyResult.azureEndpoint : null, (255 & 64) != 0 ? keyResult.aiSystemPrompt : null, (255 & 128) != 0 ? keyResult.extHmData : null));
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                    keyResult3 = keyResult;
                    if (this.f12544m.f12400b != null) {
                        C2710k c2710k = this.f12544m;
                        Context context = c2710k.f12400b;
                        context.getClass();
                        c2710k.m11351l(context);
                        this.f12545n.invoke(C13431b.m71958e(keyResult3.getOversea()));
                    } else {
                        this.f12546o.invoke("context is NULL");
                    }
                    return C20221e0.f100007a;
                    String str = (String) this.f12543l.get("type");
                    if (str == null) {
                        str = "";
                    }
                    if (str.length() == 0) {
                        str = "1";
                    }
                    i10 = Integer.parseInt(str);
                } catch (Exception unused) {
                    i10 = 1;
                }
                String str2 = (String) objMo76751o0;
                AbstractC2712m.m11518d("functionType: " + i10, null, 1, null);
                C2708i.b bVar = C2708i.f12386d;
                KeyResult keyResultM11276f = bVar.m11281a().m11276f();
                if (str2 == null || str2.length() == 0) {
                    this.f12546o.invoke("result is NULL");
                } else {
                    WrapResult wrapResult = (WrapResult) new Gson().fromJson(str2, WrapResult.class);
                    AbstractC2712m.m11518d("queryDevice: " + str2, null, 1, null);
                    if (wrapResult.code == 0) {
                        String str3 = wrapResult.data;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String strM70193a = AbstractC13033j.m70193a(str3);
                        if (strM70193a.length() > 0) {
                            KeyResult keyResult5 = (KeyResult) new Gson().fromJson(strM70193a, KeyResult.class);
                            AbstractC2712m.m11520f("解析->".concat(strM70193a), null, 1, null);
                            AbstractC2712m.m11518d("isOversea => true", null, 1, null);
                            C2708i c2708iM11281a2 = bVar.m11281a();
                            keyResult5.getClass();
                            String uniqueDeviceId2 = DeviceUtils.getUniqueDeviceId();
                            uniqueDeviceId2.getClass();
                            c2708iM11281a2.m11272b(keyResult5.copy(((-16385) & 1) != 0 ? keyResult5.deviceId : null, ((-16385) & 2) != 0 ? keyResult5.appKey : null, ((-16385) & 4) != 0 ? keyResult5.secretKey : null, ((-16385) & 8) != 0 ? keyResult5.appid : null, ((-16385) & 16) != 0 ? keyResult5.clientId : null, ((-16385) & 32) != 0 ? keyResult5.clientSecret : null, ((-16385) & 64) != 0 ? keyResult5.ttsAppId : null, ((-16385) & 128) != 0 ? keyResult5.ttsAppKey : null, ((-16385) & 256) != 0 ? keyResult5.ttsAppSecret : null, ((-16385) & 512) != 0 ? keyResult5.deviceUnique : uniqueDeviceId2, ((-16385) & 1024) != 0 ? keyResult5.aiClientId : null, ((-16385) & 2048) != 0 ? keyResult5.aiClientSecret : null, ((-16385) & 4096) != 0 ? keyResult5.oversea : 0, ((-16385) & 8192) != 0 ? keyResult5.overSeaAk : null, ((-16385) & 16384) != 0 ? keyResult5.accountResult : null, ((-16385) & 32768) != 0 ? keyResult5.accountAiResult : null, ((-16385) & 65536) != 0 ? keyResult5.supportLangure : null, ((-16385) & 131072) != 0 ? keyResult5.ttsConfig : null, ((-16385) & RouteGuideParams.EnlargeMapHideType.HIDE_FRONT) != 0 ? keyResult5.mac : keyResultM11276f.getMac(), ((-16385) & 524288) != 0 ? keyResult5.channel : keyResultM11276f.getChannel(), ((-16385) & 1048576) != 0 ? keyResult5.overseasConfig : null, ((-16385) & BmLocated.ALIGN_BOTTOM) != 0 ? keyResult5.f12175ak : null, ((-16385) & BmLocated.ALIGN_LEFT) != 0 ? keyResult5.functionType : C13431b.m71958e(i10), ((-16385) & BmLocated.ALIGN_RIGHT) != 0 ? keyResult5.typeList : null, ((-16385) & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? keyResult5.xfAsrAppId : null, ((-16385) & SystemUtil.FLAG_MUTABLE) != 0 ? keyResult5.xfAsrAPISecret : null, ((-16385) & 67108864) != 0 ? keyResult5.xfAsrAPIKey : null, ((-16385) & 134217728) != 0 ? keyResult5.xfTtsAppId : null, ((-16385) & 268435456) != 0 ? keyResult5.xfTtsAPISecret : null, ((-16385) & 536870912) != 0 ? keyResult5.xfTtsAPIKey : null, ((-16385) & MemoryConstants.f12967GB) != 0 ? keyResult5.xfVoiceName : null, ((-16385) & Integer.MIN_VALUE) != 0 ? keyResult5.xfVoiceNameList : null, (255 & 1) != 0 ? keyResult5.wsExpriceTime : null, (255 & 2) != 0 ? keyResult5.xfAsrStdAppId : null, (255 & 4) != 0 ? keyResult5.xfAsrStdAPIKey : null, (255 & 8) != 0 ? keyResult5.azureApiKey : null, (255 & 16) != 0 ? keyResult5.azureArea : null, (255 & 32) != 0 ? keyResult5.azureEndpoint : null, (255 & 64) != 0 ? keyResult5.aiSystemPrompt : null, (255 & 128) != 0 ? keyResult5.extHmData : null));
                            if (keyResult5.getAzureApiKey() == null || keyResult5.getAzureApiKey().length() == 0 || keyResult5.getAzureArea() == null || keyResult5.getAzureArea().length() == 0) {
                                int i13 = i10;
                                C14805a c14805a2 = new C14805a(C20852i.m97863b(interfaceC20877n0, C20834e1.m97804b().mo6503f1(C20923y2.m98072b(null, 1, null)), null, new a("https://swapi.yueqizhixiang.com/dmp/llm/getAzureConfig", null, new c(keyResult5, this.f12544m), null), 2, null));
                                this.f12542k = keyResultM11276f;
                                this.f12539h = keyResult5;
                                this.f12540i = i13;
                                this.f12541j = 2;
                                objMo76751o1 = c14805a2.mo76751o0(this);
                                if (objMo76751o1 != objM10689f) {
                                    keyResult = keyResult5;
                                    keyResult2 = keyResultM11276f;
                                    i11 = i13;
                                    AzureConfigResult azureConfigResult2 = (AzureConfigResult) new Gson().fromJson((String) objMo76751o1, AzureConfigResult.class);
                                    C2708i c2708iM11281a3 = C2708i.f12386d.m11281a();
                                    keyResult.getClass();
                                    String uniqueDeviceId3 = DeviceUtils.getUniqueDeviceId();
                                    uniqueDeviceId3.getClass();
                                    String mac2 = keyResult2.getMac();
                                    String channel2 = keyResult2.getChannel();
                                    rows = azureConfigResult2.getRows();
                                    if (rows != null) {
                                        azureApiKey = rows.getAzureApiKey();
                                    } else {
                                        azureApiKey = null;
                                    }
                                    if (azureApiKey == null) {
                                        azureApiKey = "";
                                    }
                                    AzureConfigData rows3 = azureConfigResult2.getRows();
                                    if (rows3 != null) {
                                    }
                                    if (area == null) {
                                        area = "";
                                    }
                                    c2708iM11281a3.m11272b(keyResult.copy(((-16385) & 1) != 0 ? keyResult.deviceId : null, ((-16385) & 2) != 0 ? keyResult.appKey : null, ((-16385) & 4) != 0 ? keyResult.secretKey : null, ((-16385) & 8) != 0 ? keyResult.appid : null, ((-16385) & 16) != 0 ? keyResult.clientId : null, ((-16385) & 32) != 0 ? keyResult.clientSecret : null, ((-16385) & 64) != 0 ? keyResult.ttsAppId : null, ((-16385) & 128) != 0 ? keyResult.ttsAppKey : null, ((-16385) & 256) != 0 ? keyResult.ttsAppSecret : null, ((-16385) & 512) != 0 ? keyResult.deviceUnique : uniqueDeviceId3, ((-16385) & 1024) != 0 ? keyResult.aiClientId : null, ((-16385) & 2048) != 0 ? keyResult.aiClientSecret : null, ((-16385) & 4096) != 0 ? keyResult.oversea : 0, ((-16385) & 8192) != 0 ? keyResult.overSeaAk : null, ((-16385) & 16384) != 0 ? keyResult.accountResult : null, ((-16385) & 32768) != 0 ? keyResult.accountAiResult : null, ((-16385) & 65536) != 0 ? keyResult.supportLangure : null, ((-16385) & 131072) != 0 ? keyResult.ttsConfig : null, ((-16385) & RouteGuideParams.EnlargeMapHideType.HIDE_FRONT) != 0 ? keyResult.mac : mac2, ((-16385) & 524288) != 0 ? keyResult.channel : channel2, ((-16385) & 1048576) != 0 ? keyResult.overseasConfig : new OverseasConfigModel(azureApiKey, area), ((-16385) & BmLocated.ALIGN_BOTTOM) != 0 ? keyResult.f12175ak : null, ((-16385) & BmLocated.ALIGN_LEFT) != 0 ? keyResult.functionType : C13431b.m71958e(i11), ((-16385) & BmLocated.ALIGN_RIGHT) != 0 ? keyResult.typeList : null, ((-16385) & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? keyResult.xfAsrAppId : null, ((-16385) & SystemUtil.FLAG_MUTABLE) != 0 ? keyResult.xfAsrAPISecret : null, ((-16385) & 67108864) != 0 ? keyResult.xfAsrAPIKey : null, ((-16385) & 134217728) != 0 ? keyResult.xfTtsAppId : null, ((-16385) & 268435456) != 0 ? keyResult.xfTtsAPISecret : null, ((-16385) & 536870912) != 0 ? keyResult.xfTtsAPIKey : null, ((-16385) & MemoryConstants.f12967GB) != 0 ? keyResult.xfVoiceName : null, ((-16385) & Integer.MIN_VALUE) != 0 ? keyResult.xfVoiceNameList : null, (255 & 1) != 0 ? keyResult.wsExpriceTime : null, (255 & 2) != 0 ? keyResult.xfAsrStdAppId : null, (255 & 4) != 0 ? keyResult.xfAsrStdAPIKey : null, (255 & 8) != 0 ? keyResult.azureApiKey : null, (255 & 16) != 0 ? keyResult.azureArea : null, (255 & 32) != 0 ? keyResult.azureEndpoint : null, (255 & 64) != 0 ? keyResult.aiSystemPrompt : null, (255 & 128) != 0 ? keyResult.extHmData : null));
                                    keyResult3 = keyResult;
                                }
                                return objM10689f;
                            }
                            C2708i c2708iM11281a4 = bVar.m11281a();
                            String uniqueDeviceId4 = DeviceUtils.getUniqueDeviceId();
                            uniqueDeviceId4.getClass();
                            String mac3 = keyResultM11276f.getMac();
                            String channel3 = keyResultM11276f.getChannel();
                            String azureApiKey2 = keyResult5.getAzureApiKey();
                            if (azureApiKey2 == null) {
                                azureApiKey2 = "";
                            }
                            String azureArea = keyResult5.getAzureArea();
                            if (azureArea == null) {
                                azureArea = "";
                            }
                            c2708iM11281a4.m11272b(keyResult5.copy(((-16385) & 1) != 0 ? keyResult5.deviceId : null, ((-16385) & 2) != 0 ? keyResult5.appKey : null, ((-16385) & 4) != 0 ? keyResult5.secretKey : null, ((-16385) & 8) != 0 ? keyResult5.appid : null, ((-16385) & 16) != 0 ? keyResult5.clientId : null, ((-16385) & 32) != 0 ? keyResult5.clientSecret : null, ((-16385) & 64) != 0 ? keyResult5.ttsAppId : null, ((-16385) & 128) != 0 ? keyResult5.ttsAppKey : null, ((-16385) & 256) != 0 ? keyResult5.ttsAppSecret : null, ((-16385) & 512) != 0 ? keyResult5.deviceUnique : uniqueDeviceId4, ((-16385) & 1024) != 0 ? keyResult5.aiClientId : null, ((-16385) & 2048) != 0 ? keyResult5.aiClientSecret : null, ((-16385) & 4096) != 0 ? keyResult5.oversea : 0, ((-16385) & 8192) != 0 ? keyResult5.overSeaAk : null, ((-16385) & 16384) != 0 ? keyResult5.accountResult : null, ((-16385) & 32768) != 0 ? keyResult5.accountAiResult : null, ((-16385) & 65536) != 0 ? keyResult5.supportLangure : null, ((-16385) & 131072) != 0 ? keyResult5.ttsConfig : null, ((-16385) & RouteGuideParams.EnlargeMapHideType.HIDE_FRONT) != 0 ? keyResult5.mac : mac3, ((-16385) & 524288) != 0 ? keyResult5.channel : channel3, ((-16385) & 1048576) != 0 ? keyResult5.overseasConfig : new OverseasConfigModel(azureApiKey2, azureArea), ((-16385) & BmLocated.ALIGN_BOTTOM) != 0 ? keyResult5.f12175ak : null, ((-16385) & BmLocated.ALIGN_LEFT) != 0 ? keyResult5.functionType : C13431b.m71958e(i10), ((-16385) & BmLocated.ALIGN_RIGHT) != 0 ? keyResult5.typeList : null, ((-16385) & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? keyResult5.xfAsrAppId : null, ((-16385) & SystemUtil.FLAG_MUTABLE) != 0 ? keyResult5.xfAsrAPISecret : null, ((-16385) & 67108864) != 0 ? keyResult5.xfAsrAPIKey : null, ((-16385) & 134217728) != 0 ? keyResult5.xfTtsAppId : null, ((-16385) & 268435456) != 0 ? keyResult5.xfTtsAPISecret : null, ((-16385) & 536870912) != 0 ? keyResult5.xfTtsAPIKey : null, ((-16385) & MemoryConstants.f12967GB) != 0 ? keyResult5.xfVoiceName : null, ((-16385) & Integer.MIN_VALUE) != 0 ? keyResult5.xfVoiceNameList : null, (255 & 1) != 0 ? keyResult5.wsExpriceTime : null, (255 & 2) != 0 ? keyResult5.xfAsrStdAppId : null, (255 & 4) != 0 ? keyResult5.xfAsrStdAPIKey : null, (255 & 8) != 0 ? keyResult5.azureApiKey : null, (255 & 16) != 0 ? keyResult5.azureArea : null, (255 & 32) != 0 ? keyResult5.azureEndpoint : null, (255 & 64) != 0 ? keyResult5.aiSystemPrompt : null, (255 & 128) != 0 ? keyResult5.extHmData : null));
                            keyResult3 = keyResult5;
                            if (this.f12544m.f12400b != null) {
                                C2710k c2710k2 = this.f12544m;
                                Context context2 = c2710k2.f12400b;
                                context2.getClass();
                                c2710k2.m11351l(context2);
                                this.f12545n.invoke(C13431b.m71958e(keyResult3.getOversea()));
                            } else {
                                this.f12546o.invoke("context is NULL");
                            }
                        } else {
                            this.f12546o.invoke("解码失败");
                        }
                    } else {
                        InterfaceC16567l interfaceC16567l = this.f12546o;
                        String str4 = wrapResult.message;
                        if (str4 == null) {
                            str4 = "";
                        }
                        if (str4.length() == 0) {
                            str4 = "初始化失败";
                        }
                        interfaceC16567l.invoke(str4);
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                InterfaceC16567l interfaceC16567l2 = this.f12546o;
                String message = e11.getMessage();
                interfaceC16567l2.invoke(message != null ? message : "");
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$o0 */
    public static final class o0 extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12560h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Text2AudioSilkyBody f12561i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16567l f12562j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o0(Text2AudioSilkyBody text2AudioSilkyBody, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12561i = text2AudioSilkyBody;
            this.f12562j = interfaceC16567l;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((o0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new o0(this.f12561i, this.f12562j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f12560h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C2715p c2715pM11667a = C2715p.f12832q.m11667a();
            Text2AudioSilkyBody text2AudioSilkyBody = this.f12561i;
            Text2AudioSilkyConfig text2AudioSilkyConfig = text2AudioSilkyBody.config;
            String str = text2AudioSilkyConfig != null ? text2AudioSilkyConfig.language : null;
            if (str == null) {
                str = "";
            }
            c2715pM11667a.m11655m(str, text2AudioSilkyBody.text, this.f12562j);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$p */
    public static final class p extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16567l f12563f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C2710k f12564g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ InterfaceC16567l f12565h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC16567l f12566i;

        /* JADX INFO: renamed from: com.artillery.ctc.k$p$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ InterfaceC16567l f12567f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ C2710k f12568g;

            /* JADX INFO: renamed from: h */
            public final /* synthetic */ InterfaceC16567l f12569h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SmartRecognizeAsrResult f12570i;

            /* JADX INFO: renamed from: com.artillery.ctc.k$p$a$a, reason: collision with other inner class name */
            public static final class C21498a extends AbstractC15528u implements InterfaceC16567l {

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC16567l f12571f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ SmartRecognizeAsrResult f12572g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21498a(InterfaceC16567l interfaceC16567l, SmartRecognizeAsrResult smartRecognizeAsrResult) {
                    super(1);
                    this.f12571f = interfaceC16567l;
                    this.f12572g = smartRecognizeAsrResult;
                }

                /* JADX INFO: renamed from: b */
                public final void m11443b(String str) {
                    str.getClass();
                    try {
                        InterfaceC16567l interfaceC16567l = this.f12571f;
                        Object objM70199c = AbstractC13035l.m70199c(str, JsonObject.class);
                        ((JsonObject) objM70199c).addProperty("index", Integer.valueOf(this.f12572g.getIndex()));
                        String strM70201e = AbstractC13035l.m70201e(objM70199c);
                        strM70201e.getClass();
                        interfaceC16567l.invoke(strM70201e);
                    } catch (Exception e10) {
                        AbstractC2712m.m11518d(e10.getStackTrace().toString(), null, 1, null);
                    }
                }

                @Override // no.InterfaceC16567l
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m11443b((String) obj);
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC16567l interfaceC16567l, C2710k c2710k, InterfaceC16567l interfaceC16567l2, SmartRecognizeAsrResult smartRecognizeAsrResult) {
                super(1);
                this.f12567f = interfaceC16567l;
                this.f12568g = c2710k;
                this.f12569h = interfaceC16567l2;
                this.f12570i = smartRecognizeAsrResult;
            }

            /* JADX INFO: renamed from: b */
            public final void m11442b(String str) {
                String strM71569b;
                C13300g c13300gM71567a;
                str.getClass();
                C15518n0 c15518n0 = C15518n0.f83341a;
                this.f12567f.invoke(str);
                JSONObject jSONObject = new JSONObject(str);
                C2710k c2710k = this.f12568g;
                String strOptString = jSONObject.optString("translateText");
                strOptString.getClass();
                C13295b c13295b = this.f12568g.f12401c;
                c13295b.getClass();
                C13298e c13298eM71566a = c13295b.m71566a();
                if (c13298eM71566a == null || (c13300gM71567a = c13298eM71566a.m71567a()) == null || (strM71569b = c13300gM71567a.m71569b()) == null) {
                    strM71569b = "";
                }
                c2710k.m11367t0(new Text2AudioSilkyBody(strOptString, new Text2AudioSilkyConfig(strM71569b, null, 0, null, null, null, null, null, null, null, null, null, 4094, null), null, 4, null), new C21498a(this.f12569h, this.f12570i));
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11442b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(InterfaceC16567l interfaceC16567l, C2710k c2710k, InterfaceC16567l interfaceC16567l2, InterfaceC16567l interfaceC16567l3) {
            super(1);
            this.f12563f = interfaceC16567l;
            this.f12564g = c2710k;
            this.f12565h = interfaceC16567l2;
            this.f12566i = interfaceC16567l3;
        }

        /* JADX INFO: renamed from: b */
        public final void m11441b(String str) {
            str.getClass();
            try {
                this.f12563f.invoke(str);
                SmartRecognizeAsrResult smartRecognizeAsrResult = (SmartRecognizeAsrResult) AbstractC13035l.m70199c(str, SmartRecognizeAsrResult.class);
                if (smartRecognizeAsrResult == null || smartRecognizeAsrResult.getText().length() <= 0) {
                    return;
                }
                C2710k c2710k = this.f12564g;
                C13295b c13295b = c2710k.f12401c;
                c13295b.getClass();
                c2710k.m11377z(smartRecognizeAsrResult, c13295b, new a(this.f12565h, this.f12564g, this.f12566i, smartRecognizeAsrResult));
            } catch (Exception e10) {
                AbstractC2712m.m11518d(e10.getStackTrace().toString(), null, 1, null);
            }
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11441b((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$p0 */
    public static final class p0 extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public static final p0 f12573f = new p0();

        public p0() {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m11444b(String str) {
            str.getClass();
            Log.d("burialPoint", "healthAnalysisWithBody: " + str);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11444b((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$q */
    public static final class q extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12574h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Audio2TextBody f12575i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2710k f12576j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ISimpleCallback f12577k;

        /* JADX INFO: renamed from: com.artillery.ctc.k$q$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ ISimpleCallback f12578f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ISimpleCallback iSimpleCallback) {
                super(1);
                this.f12578f = iSimpleCallback;
            }

            /* JADX INFO: renamed from: b */
            public final void m11446b(String str) {
                str.getClass();
                this.f12578f.onSuccess(str);
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11446b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.artillery.ctc.k$q$b */
        public static final class b extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public static final b f12579f = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m11447b(String str) {
                str.getClass();
                Log.d("burialPoint", "audio2TextJson: " + str);
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11447b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Audio2TextBody audio2TextBody, C2710k c2710k, ISimpleCallback iSimpleCallback, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12575i = audio2TextBody;
            this.f12576j = c2710k;
            this.f12577k = iSimpleCallback;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((q) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new q(this.f12575i, this.f12576j, this.f12577k, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12574h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C2707h c2707hM11257a = C2707h.f12331e.m11257a();
                Audio2TextBody audio2TextBody = this.f12575i;
                a aVar = new a(this.f12577k);
                this.f12574h = 1;
                if (c2707hM11257a.m11241a(audio2TextBody, aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            try {
                this.f12576j.m11317L(C20803r.m97730q(AbstractC2712m.m11519e("audio2TextJson for baidu", this.f12575i.tid)), b.f12579f);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$q0 */
    public static final class q0 extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public static final q0 f12580f = new q0();

        public q0() {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m11448b(String str) {
            str.getClass();
            Log.d("burialPoint", "text2AudioInternalOverseas: " + str);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11448b((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$r */
    public static final class r extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16567l f12581f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C2710k f12582g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ InterfaceC16567l f12583h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC16567l f12584i;

        /* JADX INFO: renamed from: com.artillery.ctc.k$r$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ InterfaceC16567l f12585f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ C2710k f12586g;

            /* JADX INFO: renamed from: h */
            public final /* synthetic */ InterfaceC16567l f12587h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SmartRecognizeAsrResult f12588i;

            /* JADX INFO: renamed from: com.artillery.ctc.k$r$a$a, reason: collision with other inner class name */
            public static final class C21499a extends AbstractC15528u implements InterfaceC16567l {

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC16567l f12589f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ SmartRecognizeAsrResult f12590g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21499a(InterfaceC16567l interfaceC16567l, SmartRecognizeAsrResult smartRecognizeAsrResult) {
                    super(1);
                    this.f12589f = interfaceC16567l;
                    this.f12590g = smartRecognizeAsrResult;
                }

                /* JADX INFO: renamed from: b */
                public final void m11451b(String str) {
                    str.getClass();
                    try {
                        InterfaceC16567l interfaceC16567l = this.f12589f;
                        Object objM70199c = AbstractC13035l.m70199c(str, JsonObject.class);
                        ((JsonObject) objM70199c).addProperty("index", Integer.valueOf(this.f12590g.getIndex()));
                        String strM70201e = AbstractC13035l.m70201e(objM70199c);
                        strM70201e.getClass();
                        interfaceC16567l.invoke(strM70201e);
                    } catch (Exception e10) {
                        AbstractC2712m.m11518d(e10.getStackTrace().toString(), null, 1, null);
                    }
                }

                @Override // no.InterfaceC16567l
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m11451b((String) obj);
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC16567l interfaceC16567l, C2710k c2710k, InterfaceC16567l interfaceC16567l2, SmartRecognizeAsrResult smartRecognizeAsrResult) {
                super(1);
                this.f12585f = interfaceC16567l;
                this.f12586g = c2710k;
                this.f12587h = interfaceC16567l2;
                this.f12588i = smartRecognizeAsrResult;
            }

            /* JADX INFO: renamed from: b */
            public final void m11450b(String str) {
                String strM71569b;
                C13300g c13300gM71567a;
                str.getClass();
                C15518n0 c15518n0 = C15518n0.f83341a;
                this.f12585f.invoke(str);
                JSONObject jSONObject = new JSONObject(str);
                C2710k c2710k = this.f12586g;
                String strOptString = jSONObject.optString("translateText");
                strOptString.getClass();
                C13295b c13295b = this.f12586g.f12401c;
                c13295b.getClass();
                C13298e c13298eM71566a = c13295b.m71566a();
                if (c13298eM71566a == null || (c13300gM71567a = c13298eM71566a.m71567a()) == null || (strM71569b = c13300gM71567a.m71569b()) == null) {
                    strM71569b = "";
                }
                c2710k.m11367t0(new Text2AudioSilkyBody(strOptString, new Text2AudioSilkyConfig(strM71569b, null, 0, null, null, null, null, null, null, null, null, null, 4094, null), null, 4, null), new C21499a(this.f12587h, this.f12588i));
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11450b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(InterfaceC16567l interfaceC16567l, C2710k c2710k, InterfaceC16567l interfaceC16567l2, InterfaceC16567l interfaceC16567l3) {
            super(1);
            this.f12581f = interfaceC16567l;
            this.f12582g = c2710k;
            this.f12583h = interfaceC16567l2;
            this.f12584i = interfaceC16567l3;
        }

        /* JADX INFO: renamed from: b */
        public final void m11449b(String str) {
            str.getClass();
            try {
                SmartRecognizeAsrResult smartRecognizeAsrResult = (SmartRecognizeAsrResult) AbstractC13035l.m70199c(str, SmartRecognizeAsrResult.class);
                if (C15526s.m79938b(smartRecognizeAsrResult.getStatus(), "0")) {
                    this.f12581f.invoke(str);
                    if (smartRecognizeAsrResult.getText().length() > 0) {
                        C2710k c2710k = this.f12582g;
                        C13295b c13295b = c2710k.f12401c;
                        c13295b.getClass();
                        c2710k.m11377z(smartRecognizeAsrResult, c13295b, new a(this.f12583h, this.f12582g, this.f12584i, smartRecognizeAsrResult));
                    }
                }
            } catch (Exception e10) {
                AbstractC2712m.m11518d(e10.getStackTrace().toString(), null, 1, null);
            }
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11449b((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$r0 */
    public static final class r0 extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ISimpleCallback f12591f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r0(ISimpleCallback iSimpleCallback) {
            super(1);
            this.f12591f = iSimpleCallback;
        }

        /* JADX INFO: renamed from: b */
        public final void m11452b(String str) {
            str.getClass();
            this.f12591f.onSuccess(str);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11452b((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$s */
    public static final class s extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12592h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Audio2TextBodyRaw f12593i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2710k f12594j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ISimpleCallback f12595k;

        /* JADX INFO: renamed from: com.artillery.ctc.k$s$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ ISimpleCallback f12596f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ISimpleCallback iSimpleCallback) {
                super(1);
                this.f12596f = iSimpleCallback;
            }

            /* JADX INFO: renamed from: b */
            public final void m11454b(String str) {
                str.getClass();
                this.f12596f.onSuccess(str);
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11454b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.artillery.ctc.k$s$b */
        public static final class b extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public static final b f12597f = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m11455b(String str) {
                str.getClass();
                Log.d("burialPoint", "audio2TextRaw: " + str);
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11455b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(Audio2TextBodyRaw audio2TextBodyRaw, C2710k c2710k, ISimpleCallback iSimpleCallback, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12593i = audio2TextBodyRaw;
            this.f12594j = c2710k;
            this.f12595k = iSimpleCallback;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((s) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new s(this.f12593i, this.f12594j, this.f12595k, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12592h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C2707h c2707hM11257a = C2707h.f12331e.m11257a();
                Audio2TextBodyRaw audio2TextBodyRaw = this.f12593i;
                a aVar = new a(this.f12595k);
                this.f12592h = 1;
                if (c2707hM11257a.m11242b(audio2TextBodyRaw, aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            try {
                this.f12594j.m11317L(C20803r.m97730q(AbstractC2712m.m11519e("audio2TextRaw for baidu", this.f12593i.tid)), b.f12597f);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$s0 */
    public static final class s0 extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12598h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Text2MusicBody f12599i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16567l f12600j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s0(Text2MusicBody text2MusicBody, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12599i = text2MusicBody;
            this.f12600j = interfaceC16567l;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((s0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new s0(this.f12599i, this.f12600j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f12598h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C2715p.f12832q.m11667a().m11653h(this.f12599i, this.f12600j);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$t */
    public static final class t extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12601h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AiGcBody f12602i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16567l f12603j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2710k f12604k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ IChatPictureCallback f12605l;

        /* JADX INFO: renamed from: com.artillery.ctc.k$t$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ InterfaceC16567l f12606f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ C2710k f12607g;

            /* JADX INFO: renamed from: h */
            public final /* synthetic */ AiGcBody f12608h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ IChatPictureCallback f12609i;

            /* JADX INFO: renamed from: com.artillery.ctc.k$t$a$a, reason: collision with other inner class name */
            public static final class C21500a implements ISimpleCallback {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ AiGcBody f12610a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C2710k f12611b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ IChatPictureCallback f12612c;

                public C21500a(AiGcBody aiGcBody, C2710k c2710k, IChatPictureCallback iChatPictureCallback) {
                    this.f12610a = aiGcBody;
                    this.f12611b = c2710k;
                    this.f12612c = iChatPictureCallback;
                }

                @Override // com.artillery.ctc.interfaces.ISimpleCallback
                public void onSuccess(String str) {
                    TranslateModelResult translateModelResult;
                    List<Result> data;
                    Result result;
                    String data2;
                    str.getClass();
                    if (str.length() == 0 || (translateModelResult = (TranslateModelResult) new Gson().fromJson(str, TranslateModelResult.class)) == null) {
                        return;
                    }
                    if ((translateModelResult.getCode() != 0 && !translateModelResult.getSuccess()) || (data = translateModelResult.getData()) == null || data.isEmpty() || (result = (Result) C20771a0.m97534Z(translateModelResult.getData())) == null || (data2 = result.getData()) == null || data2.length() == 0) {
                        return;
                    }
                    AiGcBody aiGcBody = this.f12610a;
                    StringBuilder sb2 = new StringBuilder();
                    ChatPictureRequestBody.ChatPictureParams chatPictureParams = aiGcBody.picture.params;
                    String str2 = chatPictureParams != null ? chatPictureParams.tag : null;
                    if (str2 != null && str2.length() != 0) {
                        ChatPictureRequestBody.ChatPictureParams chatPictureParams2 = aiGcBody.picture.params;
                        sb2.append(chatPictureParams2 != null ? chatPictureParams2.tag : null);
                        sb2.append(' ');
                    }
                    sb2.append(result.getData());
                    String string = sb2.toString();
                    AiGcBody aiGcBody2 = this.f12610a;
                    ChatPictureRequestBody chatPictureRequestBody = aiGcBody2.picture;
                    ChatPictureRequestBody.ChatPictureParams chatPictureParams3 = chatPictureRequestBody.params;
                    this.f12611b.m11366t(AiGcBody.copy$default(aiGcBody2, ChatPictureRequestBody.copy$default(chatPictureRequestBody, null, chatPictureParams3 != null ? ChatPictureRequestBody.ChatPictureParams.copy$default(chatPictureParams3, string, null, 0, 0, 0, null, 30, null) : null, null, null, null, 29, null), null, 2, null).picture, this.f12612c);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC16567l interfaceC16567l, C2710k c2710k, AiGcBody aiGcBody, IChatPictureCallback iChatPictureCallback) {
                super(1);
                this.f12606f = interfaceC16567l;
                this.f12607g = c2710k;
                this.f12608h = aiGcBody;
                this.f12609i = iChatPictureCallback;
            }

            /* JADX INFO: renamed from: b */
            public final void m11458b(String str) {
                IflytekData data;
                str.getClass();
                this.f12606f.invoke(str);
                try {
                    if (str.length() > 0) {
                        IflytekResponseData iflytekResponseData = (IflytekResponseData) new Gson().fromJson(str, IflytekResponseData.class);
                        if (iflytekResponseData.getCode() != 0 || (data = iflytekResponseData.getData()) == null) {
                            return;
                        }
                        C2710k c2710k = this.f12607g;
                        AiGcBody aiGcBody = this.f12608h;
                        IChatPictureCallback iChatPictureCallback = this.f12609i;
                        IflytekResult result = data.getResult();
                        if (result != null) {
                            try {
                                c2710k.m11303C0().decode(result.getText());
                            } catch (Exception e10) {
                                e10.printStackTrace();
                            }
                        }
                        if (data.getStatus() == 2) {
                            String resultString = c2710k.m11303C0().toResultString();
                            c2710k.m11303C0().discard();
                            C2711l.f12678l.m11505a().m11502u();
                            if (AbstractC13027d.m70181a(aiGcBody.asr.language)) {
                                ChatPictureRequestBody chatPictureRequestBody = aiGcBody.picture;
                                ChatPictureRequestBody.ChatPictureParams chatPictureParams = chatPictureRequestBody.params;
                                c2710k.m11366t(AiGcBody.copy$default(aiGcBody, ChatPictureRequestBody.copy$default(chatPictureRequestBody, null, chatPictureParams != null ? ChatPictureRequestBody.ChatPictureParams.copy$default(chatPictureParams, resultString, null, 0, 0, 0, null, 62, null) : null, null, null, null, 29, null), null, 2, null).picture, iChatPictureCallback);
                            } else {
                                List listM97718e = C20802q.m97718e(new TranslateBody(resultString, AbstractC13027d.m70182b(aiGcBody.asr.language), "en", 0, null, 24, null));
                                String uniqueDeviceId = DeviceUtils.getUniqueDeviceId();
                                uniqueDeviceId.getClass();
                                c2710k.m11363r0(new QueryBody(listM97718e, uniqueDeviceId), new C21500a(aiGcBody, c2710k, iChatPictureCallback));
                            }
                        }
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11458b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(AiGcBody aiGcBody, InterfaceC16567l interfaceC16567l, C2710k c2710k, IChatPictureCallback iChatPictureCallback, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12602i = aiGcBody;
            this.f12603j = interfaceC16567l;
            this.f12604k = c2710k;
            this.f12605l = iChatPictureCallback;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((t) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new t(this.f12602i, this.f12603j, this.f12604k, this.f12605l, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f12601h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C2711l c2711lM11505a = C2711l.f12678l.m11505a();
            AiGcBody aiGcBody = this.f12602i;
            c2711lM11505a.m11494e(aiGcBody.asr, new a(this.f12603j, this.f12604k, aiGcBody, this.f12605l));
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$t0 */
    public static final class t0 extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public static final t0 f12613f = new t0();

        public t0() {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m11459b(String str) {
            str.getClass();
            Log.d("burialPoint", "healthQAWithBody: " + str);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11459b((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$u */
    public static final class u extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12614h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Audio2TextBodyRaw f12615i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2710k f12616j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ISimpleCallback f12617k;

        /* JADX INFO: renamed from: com.artillery.ctc.k$u$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ ISimpleCallback f12618f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ISimpleCallback iSimpleCallback) {
                super(1);
                this.f12618f = iSimpleCallback;
            }

            /* JADX INFO: renamed from: b */
            public final void m11461b(String str) {
                str.getClass();
                this.f12618f.onSuccess(str);
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11461b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.artillery.ctc.k$u$b */
        public static final class b extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public static final b f12619f = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m11462b(String str) {
                str.getClass();
                Log.d("burialPoint", "audio2TextRawOverseas: " + str);
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11462b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(Audio2TextBodyRaw audio2TextBodyRaw, C2710k c2710k, ISimpleCallback iSimpleCallback, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12615i = audio2TextBodyRaw;
            this.f12616j = c2710k;
            this.f12617k = iSimpleCallback;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((u) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new u(this.f12615i, this.f12616j, this.f12617k, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12614h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C2715p c2715pM11667a = C2715p.f12832q.m11667a();
                Audio2TextBodyRaw audio2TextBodyRaw = this.f12615i;
                a aVar = new a(this.f12617k);
                this.f12614h = 1;
                if (c2715pM11667a.m11648a(audio2TextBodyRaw, aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            try {
                this.f12616j.m11317L(C20803r.m97730q(AbstractC2712m.m11519e("audio2TextRawOverseas", this.f12615i.tid)), b.f12619f);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$u0 */
    public static final class u0 extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public static final u0 f12620f = new u0();

        public u0() {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m11463b(String str) {
            str.getClass();
            Log.d("burialPoint", "text2Music: " + str);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11463b((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$v */
    public static final class v extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12621h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AiGcBody f12622i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16567l f12623j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2710k f12624k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ IChatPictureCallback f12625l;

        /* JADX INFO: renamed from: com.artillery.ctc.k$v$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ InterfaceC16567l f12626f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ C2710k f12627g;

            /* JADX INFO: renamed from: h */
            public final /* synthetic */ AiGcBody f12628h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ IChatPictureCallback f12629i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC16567l interfaceC16567l, C2710k c2710k, AiGcBody aiGcBody, IChatPictureCallback iChatPictureCallback) {
                super(1);
                this.f12626f = interfaceC16567l;
                this.f12627g = c2710k;
                this.f12628h = aiGcBody;
                this.f12629i = iChatPictureCallback;
            }

            /* JADX INFO: renamed from: b */
            public final void m11465b(String str) {
                String strOptString;
                ChatPictureRequestBody.ChatOverseasPictureParams chatOverseasPictureParamsCopy;
                str.getClass();
                this.f12626f.invoke(str);
                try {
                    if (str.length() > 0) {
                        JSONObject jSONObject = new JSONObject(str);
                        if (C15526s.m79938b(jSONObject.optString("reason", ""), "RecognizedSpeech") && (strOptString = jSONObject.optString(TextBundle.TEXT_ENTRY, "")) != null && strOptString.length() != 0) {
                            C2710k c2710k = this.f12627g;
                            ChatPictureRequestBody chatPictureRequestBody = this.f12628h.picture;
                            ChatPictureRequestBody.ChatOverseasPictureParams chatOverseasPictureParams = chatPictureRequestBody.overseas;
                            if (chatOverseasPictureParams != null) {
                                strOptString.getClass();
                                chatOverseasPictureParamsCopy = chatOverseasPictureParams.copy((16382 & 1) != 0 ? chatOverseasPictureParams.prompt : strOptString, (16382 & 2) != 0 ? chatOverseasPictureParams.resizeWidth : null, (16382 & 4) != 0 ? chatOverseasPictureParams.resizeHeight : null, (16382 & 8) != 0 ? chatOverseasPictureParams.width : null, (16382 & 16) != 0 ? chatOverseasPictureParams.height : null, (16382 & 32) != 0 ? chatOverseasPictureParams.image_num : null, (16382 & 64) != 0 ? chatOverseasPictureParams.image : null, (16382 & 128) != 0 ? chatOverseasPictureParams.style : null, (16382 & 256) != 0 ? chatOverseasPictureParams.url : null, (16382 & 512) != 0 ? chatOverseasPictureParams.pdf_file : null, (16382 & 1024) != 0 ? chatOverseasPictureParams.pdf_file_num : null, (16382 & 2048) != 0 ? chatOverseasPictureParams.change_degree : null, (16382 & 4096) != 0 ? chatOverseasPictureParams.language : null, (16382 & 8192) != 0 ? chatOverseasPictureParams.oversea : null);
                            } else {
                                chatOverseasPictureParamsCopy = null;
                            }
                            c2710k.m11333Y(ChatPictureRequestBody.copy$default(chatPictureRequestBody, chatOverseasPictureParamsCopy, null, null, null, null, 30, null), this.f12629i);
                        }
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11465b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(AiGcBody aiGcBody, InterfaceC16567l interfaceC16567l, C2710k c2710k, IChatPictureCallback iChatPictureCallback, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12622i = aiGcBody;
            this.f12623j = interfaceC16567l;
            this.f12624k = c2710k;
            this.f12625l = iChatPictureCallback;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((v) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new v(this.f12622i, this.f12623j, this.f12624k, this.f12625l, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f12621h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C2715p c2715pM11667a = C2715p.f12832q.m11667a();
            AiGcBody aiGcBody = this.f12622i;
            c2715pM11667a.m11664x(aiGcBody.asr.language, new a(this.f12623j, this.f12624k, aiGcBody, this.f12625l));
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$v0 */
    public static final class v0 extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public static final v0 f12630f = new v0();

        public v0() {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m11466b(OkHttpClient.Builder builder) {
            builder.getClass();
            TimeUnit timeUnit = TimeUnit.MINUTES;
            builder.connectTimeout(5L, timeUnit);
            builder.readTimeout(5L, timeUnit);
            builder.writeTimeout(5L, timeUnit);
            C15670a.m80375c(builder, false, null, 2, null);
            builder.proxy(Proxy.NO_PROXY);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11466b((OkHttpClient.Builder) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$w */
    public static final class w extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12631h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f12632i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16567l f12633j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ List f12634k;

        /* JADX INFO: renamed from: com.artillery.ctc.k$w$a */
        public static final class a extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: h */
            public int f12635h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f12636i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f12637j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object f12638k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC16567l f12639l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Object obj, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f12637j = str;
                this.f12638k = obj;
                this.f12639l = interfaceC16567l;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                a aVar = new a(this.f12637j, this.f12638k, this.f12639l, interfaceC2014e);
                aVar.f12636i = obj;
                return aVar;
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f12635h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f12636i;
                C20835e2.m97812f(interfaceC20877n0.mo5312Z());
                C15935b c15935b = new C15935b();
                String str = this.f12637j;
                Object obj2 = this.f12638k;
                InterfaceC16567l interfaceC16567l = this.f12639l;
                c15935b.m81405u(str);
                c15935b.mo81404t(EnumC15937d.POST);
                c15935b.m81401q(interfaceC20877n0.mo5312Z().mo6504j(InterfaceC20863k0.f102079o1));
                c15935b.m81406v(obj2);
                if (interfaceC16567l != null) {
                    interfaceC16567l.invoke(c15935b);
                }
                C2159b.f9801a.m9171h();
                C15938e.m81425d(c15935b.m81395k(), C15512k0.m79896e(String.class));
                Response responseExecute = c15935b.m81394j().newCall(c15935b.mo81390f()).execute();
                try {
                    return (String) C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79896e(String.class)), responseExecute);
                } catch (NetException e10) {
                    throw e10;
                } catch (CancellationException e11) {
                    throw e11;
                } catch (Throwable th2) {
                    C13028e.m70183a(responseExecute, "An unexpected error occurred in the converter", th2, 8);
                    return null;
                }
            }
        }

        /* JADX INFO: renamed from: com.artillery.ctc.k$w$b */
        public static final class b extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ List f12640f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(List list) {
                super(1);
                this.f12640f = list;
            }

            /* JADX INFO: renamed from: b */
            public final void m11469b(C15935b c15935b) {
                c15935b.getClass();
                c15935b.m81407A(new Gson().toJson(this.f12640f));
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11469b((C15935b) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(InterfaceC16567l interfaceC16567l, List list, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12633j = interfaceC16567l;
            this.f12634k = list;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((w) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            w wVar = new w(this.f12633j, this.f12634k, interfaceC2014e);
            wVar.f12632i = obj;
            return wVar;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12631h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f12632i;
                    C14805a c14805a = new C14805a(C20852i.m97863b(interfaceC20877n0, C20834e1.m97804b().mo6503f1(C20923y2.m98072b(null, 1, null)), null, new a("/data/upload/hm", null, new b(this.f12634k), null), 2, null));
                    this.f12631h = 1;
                    obj = c14805a.mo76751o0(this);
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
                String str = (String) obj;
                InterfaceC16567l interfaceC16567l = this.f12633j;
                if (str == null) {
                    str = "";
                }
                interfaceC16567l.invoke(str);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$w0 */
    public static final class w0 extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ISimpleCallback f12641f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w0(ISimpleCallback iSimpleCallback) {
            super(1);
            this.f12641f = iSimpleCallback;
        }

        /* JADX INFO: renamed from: b */
        public final void m11470b(String str) {
            str.getClass();
            this.f12641f.onSuccess(str);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11470b((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$x */
    public static final class x extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12642h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC16567l f12643i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ GPTInternalBody f12644j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2710k f12645k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ InterfaceC16567l f12646l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ InterfaceC16567l f12647m;

        /* JADX INFO: renamed from: com.artillery.ctc.k$x$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ InterfaceC16567l f12648f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ C2710k f12649g;

            /* JADX INFO: renamed from: h */
            public final /* synthetic */ GPTInternalBody f12650h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC16567l f12651i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC16567l f12652j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC16567l interfaceC16567l, C2710k c2710k, GPTInternalBody gPTInternalBody, InterfaceC16567l interfaceC16567l2, InterfaceC16567l interfaceC16567l3) {
                super(1);
                this.f12648f = interfaceC16567l;
                this.f12649g = c2710k;
                this.f12650h = gPTInternalBody;
                this.f12651i = interfaceC16567l2;
                this.f12652j = interfaceC16567l3;
            }

            /* JADX INFO: renamed from: b */
            public final void m11472b(String str) {
                IflytekData data;
                str.getClass();
                this.f12648f.invoke(str);
                try {
                    if (str.length() > 0) {
                        IflytekResponseData iflytekResponseData = (IflytekResponseData) new Gson().fromJson(str, IflytekResponseData.class);
                        if (iflytekResponseData.getCode() != 0 || (data = iflytekResponseData.getData()) == null) {
                            return;
                        }
                        C2710k c2710k = this.f12649g;
                        GPTInternalBody gPTInternalBody = this.f12650h;
                        InterfaceC16567l interfaceC16567l = this.f12651i;
                        InterfaceC16567l interfaceC16567l2 = this.f12652j;
                        IflytekResult result = data.getResult();
                        if (result != null) {
                            try {
                                c2710k.m11303C0().decode(result.getText());
                            } catch (Exception e10) {
                                e10.printStackTrace();
                            }
                        }
                        if (data.getStatus() == 2) {
                            String resultString = c2710k.m11303C0().toResultString();
                            c2710k.m11303C0().discard();
                            C2711l.f12678l.m11505a().m11502u();
                            ChatRequestBody chatRequestBody = gPTInternalBody.gptBody;
                            ChatRequestBody.Data data2 = chatRequestBody.data;
                            c2710k.m11361q0(GPTInternalBody.copy$default(gPTInternalBody, ChatRequestBody.copy$default(chatRequestBody, null, data2 != null ? ChatRequestBody.Data.copy$default(data2, resultString, false, 0, null, 14, null) : null, null, null, null, null, null, null, 253, null), null, null, 6, null), interfaceC16567l, interfaceC16567l2);
                        }
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11472b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(InterfaceC16567l interfaceC16567l, GPTInternalBody gPTInternalBody, C2710k c2710k, InterfaceC16567l interfaceC16567l2, InterfaceC16567l interfaceC16567l3, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12643i = interfaceC16567l;
            this.f12644j = gPTInternalBody;
            this.f12645k = c2710k;
            this.f12646l = interfaceC16567l2;
            this.f12647m = interfaceC16567l3;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((x) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new x(this.f12643i, this.f12644j, this.f12645k, this.f12646l, this.f12647m, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f12642h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            if (this.f12643i != null) {
                C2711l c2711lM11505a = C2711l.f12678l.m11505a();
                GPTInternalBody gPTInternalBody = this.f12644j;
                c2711lM11505a.m11494e(gPTInternalBody.asr, new a(this.f12643i, this.f12645k, gPTInternalBody, this.f12646l, this.f12647m));
            } else {
                try {
                    this.f12645k.m11361q0(this.f12644j, this.f12646l, this.f12647m);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$x0 */
    public static final class x0 extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final x0 f12653f = new x0();

        public x0() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC20877n0 invoke() {
            return C20881o0.m98018b();
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$y */
    public static final class y extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12654h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f12655i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ChatRequestBody f12656j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2710k f12657k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ ISimpleCallback f12658l;

        /* JADX INFO: renamed from: com.artillery.ctc.k$y$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ InterfaceC20877n0 f12659f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ ISimpleCallback f12660g;

            /* JADX INFO: renamed from: com.artillery.ctc.k$y$a$a, reason: collision with other inner class name */
            public static final class C21501a extends AbstractC13442m implements InterfaceC16571p {

                /* JADX INFO: renamed from: h */
                public int f12661h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ISimpleCallback f12662i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f12663j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21501a(ISimpleCallback iSimpleCallback, String str, InterfaceC2014e interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f12662i = iSimpleCallback;
                    this.f12663j = str;
                }

                @Override // no.InterfaceC16571p
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                    return ((C21501a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                    return new C21501a(this.f12662i, this.f12663j, interfaceC2014e);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    C2524c.m10689f();
                    if (this.f12661h != 0) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    this.f12662i.onSuccess(this.f12663j);
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC20877n0 interfaceC20877n0, ISimpleCallback iSimpleCallback) {
                super(1);
                this.f12659f = interfaceC20877n0;
                this.f12660g = iSimpleCallback;
            }

            /* JADX INFO: renamed from: b */
            public final void m11475b(String str) {
                str.getClass();
                C20852i.m97865d(this.f12659f, C20834e1.m97805c(), null, new C21501a(this.f12660g, str, null), 2, null);
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11475b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.artillery.ctc.k$y$b */
        public static final class b extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public static final b f12664f = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m11477b(String str) {
                str.getClass();
                Log.d("burialPoint", "chatWithBody: " + str);
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11477b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(ChatRequestBody chatRequestBody, C2710k c2710k, ISimpleCallback iSimpleCallback, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12656j = chatRequestBody;
            this.f12657k = c2710k;
            this.f12658l = iSimpleCallback;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((y) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            y yVar = new y(this.f12656j, this.f12657k, this.f12658l, interfaceC2014e);
            yVar.f12655i = obj;
            return yVar;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f12654h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C2705f.f12310d.m11218a().m11212e(this.f12656j, new a((InterfaceC20877n0) this.f12655i, this.f12658l));
            try {
                this.f12657k.m11317L(C20803r.m97730q(AbstractC2712m.m11519e("chatWithBody", this.f12656j.getTid())), b.f12664f);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$y0 */
    public static final class y0 extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public static final y0 f12665f = new y0();

        public y0() {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m11478b(String str) {
            str.getClass();
            Log.d("burialPoint", "translateWithBody: " + str);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11478b((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$z */
    public static final class z extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12666h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC16567l f12667i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ GPTInternalBody f12668j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2710k f12669k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ InterfaceC16567l f12670l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ InterfaceC16567l f12671m;

        /* JADX INFO: renamed from: com.artillery.ctc.k$z$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ InterfaceC16567l f12672f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ C2710k f12673g;

            /* JADX INFO: renamed from: h */
            public final /* synthetic */ GPTInternalBody f12674h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC16567l f12675i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC16567l f12676j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC16567l interfaceC16567l, C2710k c2710k, GPTInternalBody gPTInternalBody, InterfaceC16567l interfaceC16567l2, InterfaceC16567l interfaceC16567l3) {
                super(1);
                this.f12672f = interfaceC16567l;
                this.f12673g = c2710k;
                this.f12674h = gPTInternalBody;
                this.f12675i = interfaceC16567l2;
                this.f12676j = interfaceC16567l3;
            }

            /* JADX INFO: renamed from: b */
            public final void m11480b(String str) {
                str.getClass();
                this.f12672f.invoke(str);
                try {
                    if (str.length() > 0) {
                        JSONObject jSONObject = new JSONObject(str);
                        if (C15526s.m79938b(jSONObject.optString("reason", ""), "RecognizedSpeech")) {
                            String strOptString = jSONObject.optString(TextBundle.TEXT_ENTRY, "");
                            strOptString.getClass();
                            if (strOptString.length() > 0) {
                                C2710k c2710k = this.f12673g;
                                GPTInternalBody gPTInternalBody = this.f12674h;
                                ChatRequestBody chatRequestBody = gPTInternalBody.gptBody;
                                ChatRequestBody.Oversea oversea = chatRequestBody.oversea;
                                c2710k.m11376y0(GPTInternalBody.copy$default(gPTInternalBody, ChatRequestBody.copy$default(chatRequestBody, oversea != null ? ChatRequestBody.Oversea.copy$default(oversea, null, strOptString, null, null, null, null, null, null, null, null, 1021, null) : null, null, null, null, null, null, null, null, 254, null), null, null, 6, null), this.f12675i, this.f12676j);
                            }
                        }
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11480b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(InterfaceC16567l interfaceC16567l, GPTInternalBody gPTInternalBody, C2710k c2710k, InterfaceC16567l interfaceC16567l2, InterfaceC16567l interfaceC16567l3, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12667i = interfaceC16567l;
            this.f12668j = gPTInternalBody;
            this.f12669k = c2710k;
            this.f12670l = interfaceC16567l2;
            this.f12671m = interfaceC16567l3;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((z) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new z(this.f12667i, this.f12668j, this.f12669k, this.f12670l, this.f12671m, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f12666h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            if (this.f12667i != null) {
                C2715p c2715pM11667a = C2715p.f12832q.m11667a();
                GPTInternalBody gPTInternalBody = this.f12668j;
                c2715pM11667a.m11664x(gPTInternalBody.asr.language, new a(this.f12667i, this.f12669k, gPTInternalBody, this.f12670l, this.f12671m));
            } else {
                try {
                    this.f12669k.m11376y0(this.f12668j, this.f12670l, this.f12671m);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$z0 */
    public static final class z0 extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final z0 f12677f = new z0();

        public z0() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Decoder invoke() {
            return new Decoder();
        }
    }

    public C2710k() {
        EnumC20229k enumC20229k = EnumC20229k.NONE;
        this.f12399a = C20228j.m95604b(enumC20229k, x0.f12653f);
        C2717r.m11696i(C2717r.f12925a, 0L, 1, null);
        this.f12402d = C20228j.m95604b(enumC20229k, z0.f12677f);
        this.f12403e = new HashMap();
        this.f12404f = C20228j.m95604b(enumC20229k, b1.f12429f);
    }

    /* JADX INFO: renamed from: A */
    public final void m11298A(StockQueryBody stockQueryBody, InterfaceC16567l interfaceC16567l) {
        stockQueryBody.getClass();
        interfaceC16567l.getClass();
        C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new g(stockQueryBody, interfaceC16567l, null), 2, null);
    }

    /* JADX INFO: renamed from: A0 */
    public final void m11299A0(String str) {
        str.getClass();
        InterfaceC20820b2 interfaceC20820b2 = (InterfaceC20820b2) this.f12403e.remove(str);
        if (interfaceC20820b2 == null || !interfaceC20820b2.isActive()) {
            return;
        }
        InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
    }

    /* JADX INFO: renamed from: B */
    public final void m11300B(Text2AudioBody text2AudioBody, ISimpleCallback iSimpleCallback) {
        text2AudioBody.getClass();
        iSimpleCallback.getClass();
        C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new b0(text2AudioBody, this, iSimpleCallback, null), 2, null);
    }

    /* JADX INFO: renamed from: B0 */
    public final void m11301B0(byte[] bArr, boolean z10) {
        bArr.getClass();
        C2704e.f12246u.m11192a().m11185w(bArr, z10);
    }

    /* JADX INFO: renamed from: C */
    public final void m11302C(Text2AudioBody text2AudioBody, InterfaceC16567l interfaceC16567l) {
        text2AudioBody.getClass();
        interfaceC16567l.getClass();
        C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new d0(text2AudioBody, interfaceC16567l, this, null), 2, null);
    }

    /* JADX INFO: renamed from: C0 */
    public final Decoder m11303C0() {
        return (Decoder) this.f12402d.getValue();
    }

    /* JADX INFO: renamed from: D */
    public final void m11304D(Text2AudioSilkyBody text2AudioSilkyBody, InterfaceC16567l interfaceC16567l) {
        text2AudioSilkyBody.getClass();
        interfaceC16567l.getClass();
        C20852i.m97865d(m11374x0(), null, null, new h0(text2AudioSilkyBody, interfaceC16567l, null), 3, null);
        try {
            m11317L(C20803r.m97730q(AbstractC2712m.m11519e("text2AudioInternal for iflyte", text2AudioSilkyBody.tid)), j0.f12504f);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final void m11305D0(String str) {
        str.getClass();
        InterfaceC20820b2 interfaceC20820b2 = (InterfaceC20820b2) this.f12403e.remove(str);
        if (interfaceC20820b2 == null || !interfaceC20820b2.isActive()) {
            return;
        }
        InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
    }

    /* JADX INFO: renamed from: E */
    public final void m11306E(Text2MusicBody text2MusicBody, InterfaceC16567l interfaceC16567l) {
        text2MusicBody.getClass();
        interfaceC16567l.getClass();
        C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new s0(text2MusicBody, interfaceC16567l, null), 2, null);
        try {
            String string = UUID.randomUUID().toString();
            string.getClass();
            m11317L(C20803r.m97730q(AbstractC2712m.m11519e("text2Music", string)), u0.f12620f);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final void m11307E0(byte[] bArr, boolean z10) {
        bArr.getClass();
        C2704e.f12246u.m11192a().m11165G(bArr, z10);
    }

    /* JADX INFO: renamed from: F0 */
    public final HashMap m11308F0() {
        return (HashMap) this.f12404f.getValue();
    }

    /* JADX INFO: renamed from: G0 */
    public final boolean m11309G0() {
        return C2708i.f12386d.m11281a().m11278h();
    }

    /* JADX INFO: renamed from: H0 */
    public final boolean m11310H0() {
        return C2708i.f12386d.m11281a().m11276f().isOversea();
    }

    /* JADX INFO: renamed from: I */
    public final void m11311I(C13295b c13295b) {
        c13295b.getClass();
        this.f12401c = c13295b;
        C2704e.f12246u.m11192a().m11181r(c13295b);
    }

    /* JADX INFO: renamed from: I0 */
    public final void m11312I0() {
        C2704e.f12246u.m11192a().m11172U();
    }

    /* JADX INFO: renamed from: J */
    public final void m11313J(C13295b c13295b, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC16567l interfaceC16567l3) {
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        interfaceC16567l3.getClass();
        this.f12401c = c13295b;
        C2704e.f12246u.m11192a().m11183t(c13295b, new p(interfaceC16567l, this, interfaceC16567l2, interfaceC16567l3));
    }

    /* JADX INFO: renamed from: J0 */
    public final List m11314J0() {
        List<LargeModel> typeList = C2708i.f12386d.m11281a().m11276f().getTypeList();
        return typeList == null ? C20803r.m97725l() : typeList;
    }

    /* JADX INFO: renamed from: K */
    public final void m11315K(InputStream inputStream, InterfaceC16567l interfaceC16567l) {
        inputStream.getClass();
        interfaceC16567l.getClass();
        C2707h.f12331e.m11257a().m11248m(inputStream, interfaceC16567l);
    }

    /* JADX INFO: renamed from: K0 */
    public final void m11316K0() {
        C2711l.f12678l.m11505a().m11502u();
    }

    /* JADX INFO: renamed from: L */
    public final void m11317L(List list, InterfaceC16567l interfaceC16567l) {
        list.getClass();
        interfaceC16567l.getClass();
        C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new w(interfaceC16567l, list, null), 2, null);
    }

    /* JADX INFO: renamed from: L0 */
    public final void m11318L0() {
        C2715p.f12832q.m11667a().m11647P();
    }

    /* JADX INFO: renamed from: M */
    public final void m11319M(Map map, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new o(map, this, interfaceC16567l, interfaceC16567l2, null), 2, null);
    }

    /* JADX INFO: renamed from: M0 */
    public final void m11320M0() {
        try {
            C2707h.f12331e.m11257a().m11255u();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        try {
            C2702c.f12194k.m11120a().m11118w();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m11321N(InterfaceC16556a interfaceC16556a, InterfaceC16556a interfaceC16556a2, InterfaceC16567l interfaceC16567l) {
        interfaceC16556a.getClass();
        interfaceC16556a2.getClass();
        interfaceC16567l.getClass();
        C2702c.f12194k.m11120a().m11109i(interfaceC16556a, interfaceC16556a2, interfaceC16567l);
    }

    /* JADX INFO: renamed from: N0 */
    public final void m11322N0() {
        C2704e.f12246u.m11192a().m11173W();
    }

    /* JADX INFO: renamed from: O */
    public final void m11323O(InterfaceC16567l interfaceC16567l) {
        interfaceC16567l.getClass();
        C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new i0(interfaceC16567l, null), 2, null);
    }

    /* JADX INFO: renamed from: O0 */
    public final void m11324O0() {
        C2715p.f12832q.m11667a().m11646O();
    }

    /* JADX INFO: renamed from: P */
    public final void m11325P(boolean z10) {
        C2708i.f12386d.m11281a().m11273c(z10);
    }

    /* JADX INFO: renamed from: Q */
    public final void m11326Q(byte[] bArr, boolean z10) {
        bArr.getClass();
        C2711l.f12678l.m11505a().m11497m(bArr, z10);
    }

    /* JADX INFO: renamed from: R */
    public final String m11327R(AiGcBody aiGcBody, InterfaceC16567l interfaceC16567l, IChatPictureCallback iChatPictureCallback) {
        aiGcBody.getClass();
        interfaceC16567l.getClass();
        iChatPictureCallback.getClass();
        InterfaceC20820b2 interfaceC20820b2M97865d = C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new v(aiGcBody, interfaceC16567l, this, iChatPictureCallback, null), 2, null);
        String string = UUID.randomUUID().toString();
        string.getClass();
        this.f12403e.put(string, interfaceC20820b2M97865d);
        return string;
    }

    /* JADX INFO: renamed from: S */
    public final String m11328S(GPTInternalBody gPTInternalBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC16567l interfaceC16567l3) {
        gPTInternalBody.getClass();
        interfaceC16567l2.getClass();
        interfaceC16567l3.getClass();
        InterfaceC20820b2 interfaceC20820b2M97865d = C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new z(interfaceC16567l, gPTInternalBody, this, interfaceC16567l2, interfaceC16567l3, null), 2, null);
        String string = UUID.randomUUID().toString();
        string.getClass();
        this.f12403e.put(string, interfaceC20820b2M97865d);
        return string;
    }

    /* JADX INFO: renamed from: U */
    public final void m11329U() {
        try {
            C2715p.f12832q.m11667a().m11651f();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m11330V(AsrSilkyModel asrSilkyModel) {
        asrSilkyModel.getClass();
        C2715p.f12832q.m11667a().m11662v(asrSilkyModel);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016 A[PHI: r4
      0x0016: PHI (r4v4 java.lang.String) = (r4v3 java.lang.String), (r4v5 java.lang.String) binds: [B:9:0x0026, B:5:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: W */
    public final void m11331W(AsrSilkyModel asrSilkyModel, InterfaceC16567l interfaceC16567l) {
        String str;
        interfaceC16567l.getClass();
        C2715p.b bVar = C2715p.f12832q;
        C2715p c2715pM11667a = bVar.m11667a();
        String str2 = "zh-CN";
        if (asrSilkyModel != null) {
            str = asrSilkyModel.language;
            if (str.length() != 0) {
                str2 = str;
            }
        } else {
            str = bVar.m11667a().m11660s().language;
            if (str.length() != 0) {
                str2 = str;
            }
        }
        c2715pM11667a.m11664x(str2, interfaceC16567l);
    }

    /* JADX INFO: renamed from: X */
    public final void m11332X(Audio2TextBodyRaw audio2TextBodyRaw, ISimpleCallback iSimpleCallback) {
        audio2TextBodyRaw.getClass();
        iSimpleCallback.getClass();
        C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new u(audio2TextBodyRaw, this, iSimpleCallback, null), 2, null);
    }

    /* JADX INFO: renamed from: Y */
    public final void m11333Y(ChatPictureRequestBody chatPictureRequestBody, IChatPictureCallback iChatPictureCallback) {
        chatPictureRequestBody.getClass();
        iChatPictureCallback.getClass();
        C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new i(chatPictureRequestBody, iChatPictureCallback, this, null), 2, null);
    }

    /* JADX INFO: renamed from: Z */
    public final void m11334Z(ChatRequestBody chatRequestBody, ISimpleCallback iSimpleCallback) {
        chatRequestBody.getClass();
        iSimpleCallback.getClass();
        C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new a0(chatRequestBody, this, iSimpleCallback, null), 2, null);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m11335a0(GPTInternalBody gPTInternalBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        m11334Z(gPTInternalBody.gptBody, new d(interfaceC16567l, this, gPTInternalBody, interfaceC16567l2));
    }

    /* JADX INFO: renamed from: b0 */
    public final void m11336b0(NetChatBody netChatBody, IResultCallback iResultCallback) {
        netChatBody.getClass();
        iResultCallback.getClass();
        InterfaceC20820b2 interfaceC20820b2 = this.f12405g;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f12405g = C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new e0(netChatBody, iResultCallback, this, null), 2, null);
    }

    /* JADX INFO: renamed from: c */
    public final ChatResponseResult m11337c(String str) {
        Object objFromJson = new Gson().fromJson(str, (Class<Object>) ChatResponseResult.class);
        objFromJson.getClass();
        return (ChatResponseResult) objFromJson;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m11338c0(QueryBody queryBody, ISimpleCallback iSimpleCallback) {
        queryBody.getClass();
        iSimpleCallback.getClass();
        m11375y(queryBody, new r0(iSimpleCallback));
        try {
            m11317L(C20803r.m97730q(AbstractC2712m.m11519e("healthQAWithBody", ((HealthQABody) C20771a0.m97532X(queryBody.query)).tid)), t0.f12613f);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m11339d(AiGcBody aiGcBody, InterfaceC16567l interfaceC16567l, IChatPictureCallback iChatPictureCallback) {
        aiGcBody.getClass();
        interfaceC16567l.getClass();
        iChatPictureCallback.getClass();
        InterfaceC20820b2 interfaceC20820b2M97865d = C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new t(aiGcBody, interfaceC16567l, this, iChatPictureCallback, null), 2, null);
        String string = UUID.randomUUID().toString();
        string.getClass();
        this.f12403e.put(string, interfaceC20820b2M97865d);
        return string;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m11340d0(StockQueryBody stockQueryBody, InterfaceC16567l interfaceC16567l) {
        stockQueryBody.getClass();
        interfaceC16567l.getClass();
        C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new j(stockQueryBody, interfaceC16567l, null), 2, null);
    }

    /* JADX INFO: renamed from: e */
    public final String m11341e(GPTInternalBody gPTInternalBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC16567l interfaceC16567l3) {
        gPTInternalBody.getClass();
        interfaceC16567l2.getClass();
        interfaceC16567l3.getClass();
        InterfaceC20820b2 interfaceC20820b2M97865d = C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new x(interfaceC16567l, gPTInternalBody, this, interfaceC16567l2, interfaceC16567l3, null), 2, null);
        String string = UUID.randomUUID().toString();
        string.getClass();
        this.f12403e.put(string, interfaceC20820b2M97865d);
        return string;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m11342e0(Text2AudioBody text2AudioBody, InterfaceC16567l interfaceC16567l) {
        text2AudioBody.getClass();
        interfaceC16567l.getClass();
        C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new f0(text2AudioBody, interfaceC16567l, this, null), 2, null);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m11343f0(Text2AudioSilkyBody text2AudioSilkyBody, InterfaceC16567l interfaceC16567l) {
        text2AudioSilkyBody.getClass();
        interfaceC16567l.getClass();
        C20852i.m97865d(m11374x0(), null, null, new l0(text2AudioSilkyBody, interfaceC16567l, null), 3, null);
        try {
            m11317L(C20803r.m97730q(AbstractC2712m.m11519e("text2AudioInternal for iflyte", text2AudioSilkyBody.tid)), m0.f12534f);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: g */
    public final String m11344g(String str, String str2) {
        String str3 = (String) m11308F0().get(str);
        if (str3 == null) {
            str3 = "";
        }
        String str4 = str3 + str2;
        m11308F0().put(str, str4);
        return str4;
    }

    /* JADX INFO: renamed from: h */
    public final Locale m11345h(Configuration configuration) {
        Locale locale = configuration.getLocales().get(0);
        locale.getClass();
        return locale;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m11346h0(C13295b c13295b, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC16567l interfaceC16567l3) {
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        interfaceC16567l3.getClass();
        this.f12401c = c13295b;
        C2704e.f12246u.m11192a().m11163E(c13295b, new r(interfaceC16567l, this, interfaceC16567l2, interfaceC16567l3));
    }

    /* JADX INFO: renamed from: i0 */
    public final void m11347i0(String str) {
        str.getClass();
        InterfaceC20820b2 interfaceC20820b2 = (InterfaceC20820b2) this.f12403e.remove(str);
        if (interfaceC20820b2 == null || !interfaceC20820b2.isActive()) {
            return;
        }
        InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
    }

    /* JADX INFO: renamed from: j0 */
    public final void m11348j0(InterfaceC16567l interfaceC16567l) {
        interfaceC16567l.getClass();
        C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new k0(interfaceC16567l, null), 2, null);
    }

    /* JADX INFO: renamed from: k */
    public final void m11349k(int i10, String str, InterfaceC16567l interfaceC16567l) {
        interfaceC16567l.getClass();
        C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new m(interfaceC16567l, str, i10, null), 2, null);
    }

    /* JADX INFO: renamed from: k0 */
    public final void m11350k0(boolean z10) {
        C2708i.f12386d.m11281a().m11275e(z10);
    }

    /* JADX INFO: renamed from: l */
    public final void m11351l(Context context) {
        C2705f.f12310d.m11218a().m11210c(context);
    }

    /* JADX INFO: renamed from: l0 */
    public final void m11352l0(byte[] bArr, boolean z10) {
        bArr.getClass();
        C2715p.f12832q.m11667a().m11658p(bArr, z10);
    }

    /* JADX INFO: renamed from: m */
    public final void m11353m(Context context, Map map, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        context.getClass();
        map.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        try {
            this.f12400b = context;
            C2159b.f9801a.m9174k(m11355n0(), context, v0.f12630f);
            m11319M(map, interfaceC16567l, interfaceC16567l2);
        } catch (Exception e10) {
            e10.printStackTrace();
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            interfaceC16567l2.invoke(message);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m11354n(AsrModel asrModel) {
        asrModel.getClass();
        C2707h.f12331e.m11257a().m11247k(asrModel);
        C2702c.f12194k.m11120a().m11107c(asrModel);
    }

    /* JADX INFO: renamed from: n0 */
    public final String m11355n0() {
        if (m11309G0()) {
            AbstractC2712m.m11521g("debug url", "ChatApi");
            return "http://test-api.lizheng.design";
        }
        AbstractC2712m.m11521g("product url", "ChatApi");
        return Urls.MLC_RELEASE_HTTPS_URL;
    }

    /* JADX INFO: renamed from: o */
    public final void m11356o(AsrSilkyModel asrSilkyModel) {
        asrSilkyModel.getClass();
        C2711l.f12678l.m11505a().m11499p(asrSilkyModel);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016 A[PHI: r4
      0x0016: PHI (r4v4 java.lang.String) = (r4v3 java.lang.String), (r4v5 java.lang.String) binds: [B:9:0x0026, B:5:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: o0 */
    public final void m11357o0(AsrSilkyModel asrSilkyModel, InterfaceC16567l interfaceC16567l) {
        String str;
        interfaceC16567l.getClass();
        C2715p.b bVar = C2715p.f12832q;
        C2715p c2715pM11667a = bVar.m11667a();
        String str2 = "zh-CN";
        if (asrSilkyModel != null) {
            str = asrSilkyModel.language;
            if (str.length() != 0) {
                str2 = str;
            }
        } else {
            str = bVar.m11667a().m11660s().language;
            if (str.length() != 0) {
                str2 = str;
            }
        }
        c2715pM11667a.m11656n(str2, interfaceC16567l);
    }

    /* JADX INFO: renamed from: p */
    public final void m11358p(AsrSilkyModel asrSilkyModel, InterfaceC16567l interfaceC16567l) {
        interfaceC16567l.getClass();
        C2711l.f12678l.m11505a().m11494e(asrSilkyModel, interfaceC16567l);
    }

    /* JADX INFO: renamed from: p0 */
    public final void m11359p0(ChatPictureRequestBody chatPictureRequestBody, IChatPictureCallback iChatPictureCallback) {
        chatPictureRequestBody.getClass();
        iChatPictureCallback.getClass();
        C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new k(chatPictureRequestBody, iChatPictureCallback, this, null), 2, null);
    }

    /* JADX INFO: renamed from: q */
    public final void m11360q(Audio2TextBody audio2TextBody, ISimpleCallback iSimpleCallback) {
        audio2TextBody.getClass();
        iSimpleCallback.getClass();
        C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new q(audio2TextBody, this, iSimpleCallback, null), 2, null);
    }

    /* JADX INFO: renamed from: q0 */
    public final void m11361q0(GPTInternalBody gPTInternalBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        m11370v(gPTInternalBody, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: r */
    public final void m11362r(Audio2TextBodyRaw audio2TextBodyRaw, ISimpleCallback iSimpleCallback) {
        audio2TextBodyRaw.getClass();
        iSimpleCallback.getClass();
        C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new s(audio2TextBodyRaw, this, iSimpleCallback, null), 2, null);
    }

    /* JADX INFO: renamed from: r0 */
    public final void m11363r0(QueryBody queryBody, ISimpleCallback iSimpleCallback) {
        queryBody.getClass();
        iSimpleCallback.getClass();
        m11375y(queryBody, new w0(iSimpleCallback));
        try {
            m11317L(C20803r.m97730q(AbstractC2712m.m11519e("translateWithBody", ((TranslateBody) C20771a0.m97532X(queryBody.query)).getTid())), y0.f12665f);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m11364s(ChatBodyRequest chatBodyRequest, ISimpleCallback iSimpleCallback) {
        chatBodyRequest.getClass();
        iSimpleCallback.getClass();
        C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new g0(chatBodyRequest, iSimpleCallback, null), 2, null);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m11365s0(StockQueryBody stockQueryBody, InterfaceC16567l interfaceC16567l) {
        stockQueryBody.getClass();
        interfaceC16567l.getClass();
        C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new l(stockQueryBody, interfaceC16567l, null), 2, null);
    }

    /* JADX INFO: renamed from: t */
    public final void m11366t(ChatPictureRequestBody chatPictureRequestBody, IChatPictureCallback iChatPictureCallback) {
        chatPictureRequestBody.getClass();
        iChatPictureCallback.getClass();
        ChatPictureRequestBody.ChatPictureParams chatPictureParams = chatPictureRequestBody.params;
        if (chatPictureParams == null) {
            chatPictureParams = new ChatPictureRequestBody.ChatPictureParams(null, null, 0, 0, 0, null, 63, null);
        }
        String str = chatPictureParams.query;
        if (str.length() == 0) {
            ChatPictureRequestBody.ChatOverseasPictureParams chatOverseasPictureParams = chatPictureRequestBody.overseas;
            str = chatOverseasPictureParams != null ? chatOverseasPictureParams.prompt : null;
            if (str == null) {
                str = "";
            }
        }
        String str2 = str;
        int i10 = chatPictureParams.height;
        m11359p0(ChatPictureRequestBody.copy$default(chatPictureRequestBody, new ChatPictureRequestBody.ChatOverseasPictureParams(str2, null, null, Integer.valueOf(chatPictureParams.width), Integer.valueOf(i10), Integer.valueOf(chatPictureParams.batchSize), null, chatPictureParams.style, null, null, null, null, null, null, 16198, null), null, null, null, null, 30, null), iChatPictureCallback);
        try {
            m11317L(C20803r.m97730q(AbstractC2712m.m11519e("aiImageWithBody", chatPictureRequestBody.tid)), h.f12484f);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m11367t0(Text2AudioSilkyBody text2AudioSilkyBody, InterfaceC16567l interfaceC16567l) {
        text2AudioSilkyBody.getClass();
        interfaceC16567l.getClass();
        C20852i.m97865d(m11374x0(), null, null, new o0(text2AudioSilkyBody, interfaceC16567l, null), 3, null);
        try {
            m11317L(C20803r.m97730q(AbstractC2712m.m11519e("text2AudioOverseas", text2AudioSilkyBody.tid)), q0.f12580f);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m11368u(ChatRequestBody chatRequestBody, ISimpleCallback iSimpleCallback) {
        chatRequestBody.getClass();
        iSimpleCallback.getClass();
        C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new y(chatRequestBody, this, iSimpleCallback, null), 2, null);
    }

    /* JADX INFO: renamed from: u0 */
    public final void m11369u0(String str) {
        str.getClass();
        InterfaceC20820b2 interfaceC20820b2 = (InterfaceC20820b2) this.f12403e.remove(str);
        if (interfaceC20820b2 == null || !interfaceC20820b2.isActive()) {
            return;
        }
        InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
    }

    /* JADX INFO: renamed from: v */
    public final void m11370v(GPTInternalBody gPTInternalBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        m11368u(gPTInternalBody.gptBody, new a(interfaceC16567l, this, gPTInternalBody, interfaceC16567l2));
    }

    /* JADX INFO: renamed from: v0 */
    public final void m11371v0(byte[] bArr, boolean z10) {
        bArr.getClass();
        C2702c.f12194k.m11120a().m11113m(bArr, z10);
    }

    /* JADX INFO: renamed from: w */
    public final void m11372w(NetChatBody netChatBody, IResultCallback iResultCallback) {
        netChatBody.getClass();
        iResultCallback.getClass();
        InterfaceC20820b2 interfaceC20820b2 = this.f12405g;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        if (C15526s.m79938b(netChatBody.param.enableSearch, Boolean.TRUE)) {
            m11336b0(NetChatBody.copy$default(netChatBody, null, 2, null, 5, null), iResultCallback);
        } else {
            this.f12405g = C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new c0(netChatBody, iResultCallback, this, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m11373x(QueryBody queryBody, ISimpleCallback iSimpleCallback) {
        queryBody.getClass();
        iSimpleCallback.getClass();
        m11375y(queryBody, new n0(iSimpleCallback));
        try {
            m11317L(C20803r.m97730q(AbstractC2712m.m11519e("healthAnalysisWithBody", ((HealthDataBody) C20771a0.m97532X(queryBody.query)).tid)), p0.f12573f);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final InterfaceC20877n0 m11374x0() {
        return (InterfaceC20877n0) this.f12399a.getValue();
    }

    /* JADX INFO: renamed from: y */
    public final void m11375y(QueryBody queryBody, InterfaceC16567l interfaceC16567l) {
        C20852i.m97865d(m11374x0(), C20834e1.m97804b(), null, new e(queryBody, interfaceC16567l, null), 2, null);
    }

    /* JADX INFO: renamed from: y0 */
    public final void m11376y0(GPTInternalBody gPTInternalBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        m11335a0(gPTInternalBody, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: z */
    public final void m11377z(SmartRecognizeAsrResult smartRecognizeAsrResult, C13295b c13295b, InterfaceC16567l interfaceC16567l) {
        String language;
        if (C15526s.m79938b(smartRecognizeAsrResult.getStatus(), "0")) {
            C13295b c13295b2 = this.f12401c;
            c13295b2.getClass();
            C13298e c13298eM71566a = c13295b2.m71566a();
            c13298eM71566a.getClass();
            C13300g c13300gM71567a = c13298eM71566a.m71567a();
            c13300gM71567a.getClass();
            String str = (String) C19614g0.m93879P0(c13300gM71567a.m71568a(), new String[]{"-"}, false, 0, 6, null).get(0);
            Locale locale = Locale.ROOT;
            String lowerCase = str.toLowerCase(locale);
            lowerCase.getClass();
            String lowerCase2 = ((String) C19614g0.m93879P0(c13300gM71567a.m71569b(), new String[]{"-"}, false, 0, 6, null).get(0)).toLowerCase(locale);
            lowerCase2.getClass();
            String str2 = (!C15526s.m79938b(smartRecognizeAsrResult.getLanguage(), lowerCase) && C15526s.m79938b(smartRecognizeAsrResult.getLanguage(), lowerCase2)) ? lowerCase : lowerCase2;
            if (C15526s.m79938b(smartRecognizeAsrResult.getLanguage(), str2)) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("translateText", smartRecognizeAsrResult.getText());
                jsonObject.addProperty("sourceText", smartRecognizeAsrResult.getText());
                jsonObject.addProperty("index", Integer.valueOf(smartRecognizeAsrResult.getIndex()));
                jsonObject.addProperty("targetLanguage", str2);
                String strM70201e = AbstractC13035l.m70201e(jsonObject);
                strM70201e.getClass();
                interfaceC16567l.invoke(strM70201e);
                return;
            }
            String text = smartRecognizeAsrResult.getText();
            if (smartRecognizeAsrResult.getLanguage().length() == 0) {
                C13295b c13295b3 = this.f12401c;
                c13295b3.getClass();
                C13298e c13298eM71566a2 = c13295b3.m71566a();
                c13298eM71566a2.getClass();
                C13300g c13300gM71567a2 = c13298eM71566a2.m71567a();
                c13300gM71567a2.getClass();
                language = ((String) C19614g0.m93879P0(c13300gM71567a2.m71568a(), new String[]{"-"}, false, 0, 6, null).get(0)).toLowerCase(locale);
                language.getClass();
            } else {
                language = smartRecognizeAsrResult.getLanguage();
            }
            List listM97718e = C20802q.m97718e(new TranslateBody(text, language, str2, 2, ""));
            String string = UUID.randomUUID().toString();
            string.getClass();
            m11363r0(new QueryBody(listM97718e, string), new n(smartRecognizeAsrResult, interfaceC16567l, str2));
        }
    }

    /* JADX INFO: renamed from: z0 */
    public final void m11378z0(QueryBody queryBody, ISimpleCallback iSimpleCallback) {
        queryBody.getClass();
        iSimpleCallback.getClass();
        TranslateBody translateBody = (TranslateBody) C20771a0.m97532X(queryBody.query);
        C2715p.f12832q.m11667a().m11654i(translateBody, new a1(iSimpleCallback));
        try {
            m11317L(C20803r.m97730q(AbstractC2712m.m11519e("translateWithBodyOverseas", translateBody.getTid())), b.f12422f);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.k$f */
    public static final class f {
        public f() {
        }

        /* JADX INFO: renamed from: a */
        public final C2710k m11401a() {
            return m11402b();
        }

        /* JADX INFO: renamed from: b */
        public final C2710k m11402b() {
            return (C2710k) C2710k.f12398i.getValue();
        }

        public /* synthetic */ f(C15509j c15509j) {
            this();
        }
    }

    public /* synthetic */ C2710k(C15509j c15509j) {
        this();
    }
}
