package com.artillery.ctc;

import android.content.Context;
import ca.C2158a;
import ca.C2159b;
import com.artillery.ctc.base.AccountTokenResult;
import com.artillery.ctc.base.ChatBodyRequest;
import com.artillery.ctc.base.ChatRequestBody;
import com.artillery.ctc.base.KeyResult;
import com.artillery.ctc.uitls.MemoryConstants;
import com.artillery.ctc.uitls.ResourceUtils;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.drake.net.exception.ConvertException;
import com.drake.net.exception.NetException;
import com.google.gson.Gson;
import com.jieli.component.utils.SystemUtil;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.concurrent.CancellationException;
import jo.C15099c;
import jo.C15113q;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15526s;
import kotlin.reflect.C15552r;
import ma.C15935b;
import ma.C15938e;
import ma.C15939f;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http2.Http2Connection;
import org.json.JSONObject;
import p278d8.AbstractC13035l;
import p278d8.C13028e;
import p278d8.C13029f;
import p278d8.C13031h;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p766yo.C20881o0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: com.artillery.ctc.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2705f {

    /* JADX INFO: renamed from: d */
    public static final b f12310d = new b(null);

    /* JADX INFO: renamed from: e */
    public static final InterfaceC20227i f12311e = C20228j.m95604b(EnumC20229k.SYNCHRONIZED, a.f12315f);

    /* JADX INFO: renamed from: a */
    public Context f12312a;

    /* JADX INFO: renamed from: b */
    public String f12313b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC20227i f12314c;

    /* JADX INFO: renamed from: com.artillery.ctc.f$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final a f12315f = new a();

        public a() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C2705f invoke() {
            return new C2705f(null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.f$c */
    public static final class c extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16567l f12316f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ChatBodyRequest f12317g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC16567l interfaceC16567l, ChatBodyRequest chatBodyRequest) {
            super(1);
            this.f12316f = interfaceC16567l;
            this.f12317g = chatBodyRequest;
        }

        /* JADX INFO: renamed from: b */
        public final void m11220b(String str) {
            str.getClass();
            String string = C19606c0.m93828U(str, "data:", false, 2, null) ? C19614g0.m93920m1(C19606c0.m93824Q(str, "data:", "", false, 4, null)).toString() : C19614g0.m93920m1(str).toString();
            AbstractC2712m.m11518d("chatWithBodyV2A->结果:" + string, null, 1, null);
            int length = string.length();
            InterfaceC16567l interfaceC16567l = this.f12316f;
            if (length <= 0) {
                interfaceC16567l.invoke(string);
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(string);
                String str2 = this.f12317g.qid;
                if (str2 == null) {
                    str2 = "";
                }
                jSONObject.put(MapBundleKey.MapObjKey.OBJ_QID, str2);
                String string2 = jSONObject.toString();
                string2.getClass();
                interfaceC16567l.invoke(string2);
            } catch (Exception e10) {
                e10.printStackTrace();
                this.f12316f.invoke(string);
            }
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11220b((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.f$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final d f12318f = new d();

        public d() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC20877n0 invoke() {
            return C20881o0.m98018b();
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.f$e */
    public static final class e extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16567l f12319f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ChatRequestBody f12320g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC16567l interfaceC16567l, ChatRequestBody chatRequestBody) {
            super(1);
            this.f12319f = interfaceC16567l;
            this.f12320g = chatRequestBody;
        }

        /* JADX INFO: renamed from: b */
        public final void m11222b(String str) {
            str.getClass();
            String string = C19606c0.m93828U(str, "data:", false, 2, null) ? C19614g0.m93920m1(C19606c0.m93824Q(str, "data:", "", false, 4, null)).toString() : C19614g0.m93920m1(str).toString();
            AbstractC2712m.m11518d("postChatA->结果:" + string, null, 1, null);
            if (string.length() > 0) {
                try {
                    InterfaceC16567l interfaceC16567l = this.f12319f;
                    JSONObject jSONObject = new JSONObject(string);
                    String str2 = this.f12320g.qid;
                    if (str2 == null) {
                        str2 = "";
                    }
                    jSONObject.put(MapBundleKey.MapObjKey.OBJ_QID, str2);
                    String string2 = jSONObject.toString();
                    string2.getClass();
                    interfaceC16567l.invoke(string2);
                } catch (Exception e10) {
                    e10.printStackTrace();
                    this.f12319f.invoke(string);
                }
            }
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11222b((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.f$f */
    public static final class f extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public static final f f12321f = new f();

        public f() {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m11223b(C15935b c15935b) {
            c15935b.getClass();
            c15935b.m81407A("");
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11223b((C15935b) obj);
            return C20221e0.f100007a;
        }
    }

    public C2705f() {
        this.f12313b = "";
        this.f12314c = C20228j.m95604b(EnumC20229k.NONE, d.f12318f);
    }

    /* JADX INFO: renamed from: c */
    public final void m11210c(Context context) {
        context.getClass();
        this.f12312a = context;
    }

    /* JADX INFO: renamed from: d */
    public final void m11211d(ChatBodyRequest chatBodyRequest, InterfaceC16567l interfaceC16567l) {
        C20221e0 c20221e0;
        ResponseBody responseBodyBody;
        chatBodyRequest.getClass();
        interfaceC16567l.getClass();
        try {
            AbstractC2712m.m11518d("chatWithBodyV2->参数:" + new Gson().toJson(chatBodyRequest), null, 1, null);
            if (!C15526s.m79938b(chatBodyRequest.stream, Boolean.TRUE)) {
                C15935b c15935bM9163f = C2158a.m9163f("https://swapi.yueqizhixiang.com/llm/gpt", null, new C13031h(m11213f(), chatBodyRequest), 2, null);
                C2159b.f9801a.m9171h();
                C15938e.m81425d(c15935bM9163f.m81395k(), C15512k0.m79896e(String.class));
                Response responseExecute = c15935bM9163f.m81394j().newCall(c15935bM9163f.mo81390f()).execute();
                try {
                    try {
                        String str = (String) C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79896e(String.class)), responseExecute);
                        String str2 = str == null ? "" : str;
                        String string = C19606c0.m93828U(str2, "data:", false, 2, null) ? C19614g0.m93920m1(C19606c0.m93824Q(str2, "data:", "", false, 4, null)).toString() : C19614g0.m93920m1(str2).toString();
                        AbstractC2712m.m11518d("chatWithBodyV2B->结果:" + string, null, 1, null);
                        interfaceC16567l.invoke(string);
                        return;
                    } catch (NetException e10) {
                        throw e10;
                    }
                } catch (CancellationException e11) {
                    throw e11;
                } catch (Throwable th2) {
                    throw new ConvertException(responseExecute, "An unexpected error occurred in the converter", th2, null, 8, null);
                }
            }
            C15935b c15935bM9163f2 = C2158a.m9163f("https://swapi.yueqizhixiang.com/llm/gpt", null, new C13031h(m11213f(), chatBodyRequest), 2, null);
            C2159b.f9801a.m9171h();
            C15938e.m81425d(c15935bM9163f2.m81395k(), C15512k0.m79896e(Response.class));
            Response responseExecute2 = c15935bM9163f2.m81394j().newCall(c15935bM9163f2.mo81390f()).execute();
            try {
                Response response = (Response) C15939f.m81427a(responseExecute2.request()).mo73705a(C15552r.m79966f(C15512k0.m79896e(Response.class)), responseExecute2);
                if (response == null || (responseBodyBody = response.body()) == null) {
                    c20221e0 = null;
                } else {
                    InputStream inputStreamByteStream = responseBodyBody.byteStream();
                    try {
                        C15113q.m78140c(new BufferedReader(new InputStreamReader(inputStreamByteStream)), new c(interfaceC16567l, chatBodyRequest));
                        C20221e0 c20221e1 = C20221e0.f100007a;
                        C15099c.m78093a(inputStreamByteStream, null);
                        c20221e0 = C20221e0.f100007a;
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            C15099c.m78093a(inputStreamByteStream, th3);
                            throw th4;
                        }
                    }
                }
                if (c20221e0 == null) {
                    AbstractC2712m.m11518d("GPT body is NULL", null, 1, null);
                    interfaceC16567l.invoke("");
                    return;
                }
                return;
            } catch (NetException e12) {
                throw e12;
            } catch (CancellationException e13) {
                throw e13;
            } catch (Throwable th5) {
                throw new ConvertException(responseExecute2, "An unexpected error occurred in the converter", th5, null, 8, null);
            }
        } catch (Exception e14) {
            e14.printStackTrace();
            AbstractC2712m.m11518d("chatWithBodyV2C->catch " + e14.getMessage(), null, 1, null);
            interfaceC16567l.invoke("");
        }
        e14.printStackTrace();
        AbstractC2712m.m11518d("chatWithBodyV2C->catch " + e14.getMessage(), null, 1, null);
        interfaceC16567l.invoke("");
    }

    /* JADX INFO: renamed from: e */
    public final void m11212e(ChatRequestBody chatRequestBody, InterfaceC16567l interfaceC16567l) {
        boolean z10;
        C20221e0 c20221e0;
        ResponseBody responseBodyBody;
        Boolean bool;
        chatRequestBody.getClass();
        interfaceC16567l.getClass();
        try {
            AbstractC2712m.m11518d("postChat->参数:" + AbstractC13035l.m70201e(chatRequestBody), null, 1, null);
            ChatRequestBody.Data data = chatRequestBody.data;
            if (!(data != null ? data.stream : false)) {
                ChatRequestBody.Oversea oversea = chatRequestBody.oversea;
                z10 = (oversea == null || (bool = oversea.stream) == null) ? false : bool.booleanValue();
            }
            AbstractC2712m.m11518d("GPT body isSteam = " + z10, null, 1, null);
            if (!z10) {
                C15935b c15935bM9163f = C2158a.m9163f("https://duer-kids.baidu.com/botwatch/api/operation/aigc/stream/dcschat", null, new C13029f(m11213f(), chatRequestBody, this), 2, null);
                C2159b.f9801a.m9171h();
                C15938e.m81425d(c15935bM9163f.m81395k(), C15512k0.m79896e(String.class));
                Response responseExecute = c15935bM9163f.m81394j().newCall(c15935bM9163f.mo81390f()).execute();
                try {
                    String str = (String) C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79896e(String.class)), responseExecute);
                    String str2 = str == null ? "" : str;
                    String string = C19606c0.m93828U(str2, "data:", false, 2, null) ? C19614g0.m93920m1(C19606c0.m93824Q(str2, "data:", "", false, 4, null)).toString() : C19614g0.m93920m1(str2).toString();
                    AbstractC2712m.m11518d("postChatB->结果:" + string, null, 1, null);
                    interfaceC16567l.invoke(string);
                    return;
                } catch (NetException e10) {
                    throw e10;
                } catch (CancellationException e11) {
                    throw e11;
                } catch (Throwable th2) {
                    throw new ConvertException(responseExecute, "An unexpected error occurred in the converter", th2, null, 8, null);
                }
            }
            C15935b c15935bM9163f2 = C2158a.m9163f("https://duer-kids.baidu.com/botwatch/api/operation/aigc/stream/dcschat", null, new C13029f(m11213f(), chatRequestBody, this), 2, null);
            C2159b.f9801a.m9171h();
            C15938e.m81425d(c15935bM9163f2.m81395k(), C15512k0.m79896e(Response.class));
            Response responseExecute2 = c15935bM9163f2.m81394j().newCall(c15935bM9163f2.mo81390f()).execute();
            try {
                try {
                    Response response = (Response) C15939f.m81427a(responseExecute2.request()).mo73705a(C15552r.m79966f(C15512k0.m79896e(Response.class)), responseExecute2);
                    if (response == null || (responseBodyBody = response.body()) == null) {
                        c20221e0 = null;
                    } else {
                        InputStream inputStreamByteStream = responseBodyBody.byteStream();
                        try {
                            C15113q.m78140c(new BufferedReader(new InputStreamReader(inputStreamByteStream)), new e(interfaceC16567l, chatRequestBody));
                            C20221e0 c20221e1 = C20221e0.f100007a;
                            C15099c.m78093a(inputStreamByteStream, null);
                            c20221e0 = C20221e0.f100007a;
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                C15099c.m78093a(inputStreamByteStream, th3);
                                throw th4;
                            }
                        }
                    }
                    if (c20221e0 == null) {
                        AbstractC2712m.m11518d("GPT body is NULL", null, 1, null);
                        interfaceC16567l.invoke("");
                        return;
                    }
                    return;
                } catch (CancellationException e12) {
                    throw e12;
                }
            } catch (NetException e13) {
                throw e13;
            } catch (Throwable th5) {
                throw new ConvertException(responseExecute2, "An unexpected error occurred in the converter", th5, null, 8, null);
            }
        } catch (Exception e14) {
            e14.printStackTrace();
            interfaceC16567l.invoke("");
        }
        e14.printStackTrace();
        interfaceC16567l.invoke("");
    }

    /* JADX INFO: renamed from: f */
    public final KeyResult m11213f() throws IOException {
        if (!m11215h()) {
            return C2708i.f12386d.m11281a().m11276f();
        }
        AccountTokenResult accountTokenResultM11216i = m11216i();
        C2708i.b bVar = C2708i.f12386d;
        KeyResult keyResultM11276f = bVar.m11281a().m11276f();
        KeyResult keyResultCopy = keyResultM11276f.copy(((-16385) & 1) != 0 ? keyResultM11276f.deviceId : null, ((-16385) & 2) != 0 ? keyResultM11276f.appKey : null, ((-16385) & 4) != 0 ? keyResultM11276f.secretKey : null, ((-16385) & 8) != 0 ? keyResultM11276f.appid : null, ((-16385) & 16) != 0 ? keyResultM11276f.clientId : null, ((-16385) & 32) != 0 ? keyResultM11276f.clientSecret : null, ((-16385) & 64) != 0 ? keyResultM11276f.ttsAppId : null, ((-16385) & 128) != 0 ? keyResultM11276f.ttsAppKey : null, ((-16385) & 256) != 0 ? keyResultM11276f.ttsAppSecret : null, ((-16385) & 512) != 0 ? keyResultM11276f.deviceUnique : null, ((-16385) & 1024) != 0 ? keyResultM11276f.aiClientId : null, ((-16385) & 2048) != 0 ? keyResultM11276f.aiClientSecret : null, ((-16385) & 4096) != 0 ? keyResultM11276f.oversea : 0, ((-16385) & 8192) != 0 ? keyResultM11276f.overSeaAk : null, ((-16385) & 16384) != 0 ? keyResultM11276f.accountResult : null, ((-16385) & 32768) != 0 ? keyResultM11276f.accountAiResult : accountTokenResultM11216i, ((-16385) & 65536) != 0 ? keyResultM11276f.supportLangure : null, ((-16385) & 131072) != 0 ? keyResultM11276f.ttsConfig : null, ((-16385) & RouteGuideParams.EnlargeMapHideType.HIDE_FRONT) != 0 ? keyResultM11276f.mac : null, ((-16385) & 524288) != 0 ? keyResultM11276f.channel : null, ((-16385) & 1048576) != 0 ? keyResultM11276f.overseasConfig : null, ((-16385) & BmLocated.ALIGN_BOTTOM) != 0 ? keyResultM11276f.f12175ak : null, ((-16385) & BmLocated.ALIGN_LEFT) != 0 ? keyResultM11276f.functionType : null, ((-16385) & BmLocated.ALIGN_RIGHT) != 0 ? keyResultM11276f.typeList : null, ((-16385) & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? keyResultM11276f.xfAsrAppId : null, ((-16385) & SystemUtil.FLAG_MUTABLE) != 0 ? keyResultM11276f.xfAsrAPISecret : null, ((-16385) & 67108864) != 0 ? keyResultM11276f.xfAsrAPIKey : null, ((-16385) & 134217728) != 0 ? keyResultM11276f.xfTtsAppId : null, ((-16385) & 268435456) != 0 ? keyResultM11276f.xfTtsAPISecret : null, ((-16385) & 536870912) != 0 ? keyResultM11276f.xfTtsAPIKey : null, ((-16385) & MemoryConstants.f12967GB) != 0 ? keyResultM11276f.xfVoiceName : null, ((-16385) & Integer.MIN_VALUE) != 0 ? keyResultM11276f.xfVoiceNameList : null, (255 & 1) != 0 ? keyResultM11276f.wsExpriceTime : null, (255 & 2) != 0 ? keyResultM11276f.xfAsrStdAppId : null, (255 & 4) != 0 ? keyResultM11276f.xfAsrStdAPIKey : null, (255 & 8) != 0 ? keyResultM11276f.azureApiKey : null, (255 & 16) != 0 ? keyResultM11276f.azureArea : null, (255 & 32) != 0 ? keyResultM11276f.azureEndpoint : null, (255 & 64) != 0 ? keyResultM11276f.aiSystemPrompt : null, (255 & 128) != 0 ? keyResultM11276f.extHmData : null);
        bVar.m11281a().m11272b(keyResultCopy);
        return keyResultCopy;
    }

    /* JADX INFO: renamed from: g */
    public final String m11214g() {
        if (this.f12313b.length() == 0) {
            String assets2String = ResourceUtils.readAssets2String("events.json");
            assets2String.getClass();
            this.f12313b = assets2String;
        }
        return this.f12313b;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m11215h() {
        return System.currentTimeMillis() >= C2708i.f12386d.m11281a().m11276f().getAccountAiResult().getExpires_time();
    }

    /* JADX INFO: renamed from: i */
    public final AccountTokenResult m11216i() throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb2 = new StringBuilder("https://openapi.baidu.com/oauth/2.0/token?grant_type=client_credentials&client_id=");
        C2708i.b bVar = C2708i.f12386d;
        sb2.append(bVar.m11281a().m11276f().getClientId());
        sb2.append("&client_secret=");
        sb2.append(bVar.m11281a().m11276f().getClientSecret());
        C15935b c15935bM9163f = C2158a.m9163f(sb2.toString(), null, f.f12321f, 2, null);
        C2159b.f9801a.m9171h();
        C15938e.m81425d(c15935bM9163f.m81395k(), C15512k0.m79901j(String.class));
        Response responseExecute = c15935bM9163f.m81394j().newCall(c15935bM9163f.mo81390f()).execute();
        try {
            Object objMo73705a = C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79901j(String.class)), responseExecute);
            if (objMo73705a == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            AccountTokenResult accountTokenResult = (AccountTokenResult) new Gson().fromJson((String) objMo73705a, AccountTokenResult.class);
            accountTokenResult.getClass();
            return AccountTokenResult.copy$default(accountTokenResult, null, 0, null, null, null, null, jCurrentTimeMillis + (((long) accountTokenResult.getExpires_in()) * 1000), 63, null);
        } catch (NetException e10) {
            throw e10;
        } catch (CancellationException e11) {
            throw e11;
        } catch (Throwable th2) {
            C13028e.m70183a(responseExecute, "An unexpected error occurred in the converter", th2, 8);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.f$b */
    public static final class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final C2705f m11218a() {
            return m11219b();
        }

        /* JADX INFO: renamed from: b */
        public final C2705f m11219b() {
            return (C2705f) C2705f.f12311e.getValue();
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }

    public /* synthetic */ C2705f(C15509j c15509j) {
        this();
    }
}
