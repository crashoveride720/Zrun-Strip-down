package com.artillery.ctc;

import bo.InterfaceC2014e;
import co.C2524c;
import com.artillery.ctc.base.AsrSilkyModel;
import com.artillery.ctc.base.Text2AudioSilkyBody;
import com.artillery.ctc.base.Text2AudioSilkyConfig;
import com.artillery.ctc.base.Text2AudioSilkyData;
import com.artillery.ctc.base.Text2AudioSilkyResult;
import com.artillery.ctc.uitls.Base64Utils;
import com.artillery.ctc.uitls.ConvertUtils;
import com.artillery.ctc.uitls.FileIOUtils;
import com.artillery.ctc.uitls.PathUtils;
import com.baidu.navisdk.p159ui.widget.BNWebViewClient;
import com.baidu.p055ar.constants.HttpConstants;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.jieli.component.audio.AudioConfig;
import com.umeng.analytics.pro.C11807bt;
import java.net.Proxy;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import org.bouncycastle.i18n.TextBundle;
import org.json.JSONObject;
import p020ap.C1314j;
import p020ap.InterfaceC1311g;
import p314eo.AbstractC13442m;
import p614rp.C18248r0;
import p687vo.C19605c;
import p687vo.C19606c0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20234p;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20808w;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: com.artillery.ctc.l */
/* JADX INFO: loaded from: classes.dex */
public final class C2711l {

    /* JADX INFO: renamed from: l */
    public static final b f12678l = new b(null);

    /* JADX INFO: renamed from: a */
    public final InterfaceC20227i f12679a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20227i f12680b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC20227i f12681c;

    /* JADX INFO: renamed from: d */
    public WebSocket f12682d;

    /* JADX INFO: renamed from: e */
    public AsrSilkyModel f12683e;

    /* JADX INFO: renamed from: f */
    public OkHttpClient f12684f;

    /* JADX INFO: renamed from: g */
    public int f12685g;

    /* JADX INFO: renamed from: h */
    public InterfaceC20820b2 f12686h;

    /* JADX INFO: renamed from: i */
    public boolean f12687i;

    /* JADX INFO: renamed from: j */
    public AsrSilkyModel f12688j;

    /* JADX INFO: renamed from: k */
    public WebSocket f12689k;

    /* JADX INFO: renamed from: com.artillery.ctc.l$a */
    public static final class a extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public Object f12690h;

        /* JADX INFO: renamed from: i */
        public int f12691i;

        /* JADX INFO: renamed from: com.artillery.ctc.l$a$a, reason: collision with other inner class name */
        public static final class C21502a extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: h */
            public int f12693h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ byte[] f12694i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C2711l f12695j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21502a(byte[] bArr, C2711l c2711l, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f12694i = bArr;
                this.f12695j = c2711l;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((C21502a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                return new C21502a(this.f12694i, this.f12695j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f12693h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                byte[] bArr = this.f12694i;
                if (bArr == null) {
                    C2711l c2711l = this.f12695j;
                    c2711l.m11500q(c2711l.f12688j, new byte[0]);
                } else {
                    boolean z10 = bArr.length == 0;
                    C2711l c2711l2 = this.f12695j;
                    if (z10) {
                        c2711l2.m11493d(c2711l2.f12688j);
                    } else {
                        c2711l2.m11495f(c2711l2.f12688j, this.f12694i);
                    }
                }
                return C20221e0.f100007a;
            }
        }

        public a(InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return C2711l.this.new a(interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0032 A[PHI: r1
          0x0032: PHI (r1v3 ap.i) = (r1v8 ap.i), (r1v9 ap.i), (r1v10 ap.i) binds: [B:10:0x0025, B:17:0x005f, B:6:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:14:0x003d A[PHI: r1 r9
          0x003d: PHI (r1v2 ap.i) = (r1v11 ap.i), (r1v12 ap.i) binds: [B:12:0x003a, B:9:0x001d] A[DONT_GENERATE, DONT_INLINE]
          0x003d: PHI (r9v3 java.lang.Object) = (r9v10 java.lang.Object), (r9v0 java.lang.Object) binds: [B:12:0x003a, B:9:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:16:0x0045  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005f -> B:11:0x0032). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = co.C2524c.m10689f()
                int r1 = r8.f12691i
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L25
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L16
                java.lang.Object r1 = r8.f12690h
                ap.i r1 = (p020ap.InterfaceC1313i) r1
                p739xn.C20234p.m95621b(r9)
                goto L32
            L16:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                p614rp.C18248r0.m88772a(r9)
                r9 = 0
                return r9
            L1d:
                java.lang.Object r1 = r8.f12690h
                ap.i r1 = (p020ap.InterfaceC1313i) r1
                p739xn.C20234p.m95621b(r9)
                goto L3d
            L25:
                p739xn.C20234p.m95621b(r9)
                com.artillery.ctc.l r9 = com.artillery.ctc.C2711l.this
                ap.g r9 = com.artillery.ctc.C2711l.m11482b(r9)
                ap.i r1 = r9.iterator()
            L32:
                r8.f12690h = r1
                r8.f12691i = r3
                java.lang.Object r9 = r1.mo7060b(r8)
                if (r9 != r0) goto L3d
                goto L61
            L3d:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 == 0) goto L62
                java.lang.Object r9 = r1.next()
                byte[] r9 = (byte[]) r9
                yo.j0 r4 = p766yo.C20834e1.m97804b()
                com.artillery.ctc.l$a$a r5 = new com.artillery.ctc.l$a$a
                com.artillery.ctc.l r6 = com.artillery.ctc.C2711l.this
                r7 = 0
                r5.<init>(r9, r6, r7)
                r8.f12690h = r1
                r8.f12691i = r2
                java.lang.Object r9 = p766yo.C20842g.m97842g(r4, r5, r8)
                if (r9 != r0) goto L32
            L61:
                return r0
            L62:
                xn.e0 r9 = p739xn.C20221e0.f100007a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.artillery.ctc.C2711l.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.l$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public static final c f12696a = new c();

        /* JADX INFO: renamed from: b */
        public static final C2711l f12697b = new C2711l(null);

        /* JADX INFO: renamed from: a */
        public final C2711l m11506a() {
            return f12697b;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.l$d */
    public final class d extends WebSocketListener {

        /* JADX INFO: renamed from: q */
        public final AsrSilkyModel f12698q;

        /* JADX INFO: renamed from: r */
        public final InterfaceC16567l f12699r;

        /* JADX INFO: renamed from: s */
        public final /* synthetic */ C2711l f12700s;

        /* JADX INFO: renamed from: com.artillery.ctc.l$d$a */
        public static final class a extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: h */
            public int f12701h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2711l f12702i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ d f12703j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2711l c2711l, d dVar, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f12702i = c2711l;
                this.f12703j = dVar;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                return new a(this.f12702i, this.f12703j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f12701h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    this.f12702i.f12688j = this.f12703j.m11507f();
                    this.f12702i.f12685g = 0;
                    InterfaceC1311g interfaceC1311gM11491a = this.f12702i.m11491a();
                    this.f12701h = 1;
                    if (interfaceC1311gM11491a.mo7048t(null, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                this.f12702i.f12687i = true;
                return C20221e0.f100007a;
            }
        }

        public d(C2711l c2711l, AsrSilkyModel asrSilkyModel, InterfaceC16567l interfaceC16567l) {
            asrSilkyModel.getClass();
            interfaceC16567l.getClass();
            this.f12700s = c2711l;
            this.f12698q = asrSilkyModel;
            this.f12699r = interfaceC16567l;
        }

        /* JADX INFO: renamed from: f */
        public final AsrSilkyModel m11507f() {
            return this.f12698q;
        }

        @Override // okhttp3.WebSocketListener
        public void onClosing(WebSocket webSocket, int i10, String str) {
            webSocket.getClass();
            str.getClass();
            super.onClosing(webSocket, i10, str);
            AbstractC2712m.m11518d("实时语音关闭->", null, 1, null);
        }

        @Override // okhttp3.WebSocketListener
        public void onFailure(WebSocket webSocket, Throwable th2, Response response) {
            webSocket.getClass();
            th2.getClass();
            super.onFailure(webSocket, th2, response);
            AbstractC2712m.m11518d("实时语音发生错误->", null, 1, null);
            InterfaceC16567l interfaceC16567l = this.f12699r;
            String string = response != null ? response.toString() : null;
            if (string == null) {
                string = "";
            }
            interfaceC16567l.invoke(string);
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, String str) {
            webSocket.getClass();
            str.getClass();
            super.onMessage(webSocket, str);
            String strM11516b = AbstractC2712m.m11516b(str, C2708i.f12386d.m11281a().m11274d());
            AbstractC2712m.m11518d("实时识别的结果-> " + strM11516b, null, 1, null);
            this.f12699r.invoke(strM11516b);
        }

        @Override // okhttp3.WebSocketListener
        public void onOpen(WebSocket webSocket, Response response) {
            webSocket.getClass();
            response.getClass();
            super.onOpen(webSocket, response);
            C2711l c2711l = this.f12700s;
            c2711l.f12686h = C20852i.m97865d(c2711l.m11501r(), null, null, new a(this.f12700s, this, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.l$e */
    public final class e extends WebSocketListener {

        /* JADX INFO: renamed from: q */
        public final Text2AudioSilkyBody f12704q;

        /* JADX INFO: renamed from: r */
        public final InterfaceC16567l f12705r;

        /* JADX INFO: renamed from: s */
        public String f12706s;

        /* JADX INFO: renamed from: t */
        public final /* synthetic */ C2711l f12707t;

        /* JADX INFO: renamed from: com.artillery.ctc.l$e$a */
        public static final class a extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: h */
            public int f12708h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ WebSocket f12709i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ e f12710j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(WebSocket webSocket, e eVar, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f12709i = webSocket;
                this.f12710j = eVar;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                return new a(this.f12709i, this.f12710j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f12708h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                JSONObject jSONObject = new JSONObject();
                e eVar = this.f12710j;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(HttpConstants.HTTP_APP_ID, "407cd7ce");
                C20221e0 c20221e0 = C20221e0.f100007a;
                jSONObject.put("common", jSONObject2);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("status", 2);
                jSONObject3.put(TextBundle.TEXT_ENTRY, eVar.m11509f().text);
                jSONObject.put("data", jSONObject3);
                if (eVar.m11509f().config == null) {
                    jSONObject.put("business", new JSONObject(new Gson().toJson(new Text2AudioSilkyConfig("", null, 0, null, null, null, null, null, null, null, null, null, 4094, null))));
                } else {
                    jSONObject.put("business", new JSONObject(new Gson().toJson(eVar.m11509f().config)));
                }
                WebSocket webSocket = this.f12709i;
                String string = jSONObject.toString();
                string.getClass();
                webSocket.send(string);
                return C20221e0.f100007a;
            }
        }

        public e(C2711l c2711l, Text2AudioSilkyBody text2AudioSilkyBody, InterfaceC16567l interfaceC16567l) {
            text2AudioSilkyBody.getClass();
            interfaceC16567l.getClass();
            this.f12707t = c2711l;
            this.f12704q = text2AudioSilkyBody;
            this.f12705r = interfaceC16567l;
            String strJoin = PathUtils.join(PathUtils.getInternalAppCachePath(), String.valueOf(System.currentTimeMillis()));
            strJoin.getClass();
            this.f12706s = strJoin;
        }

        /* JADX INFO: renamed from: f */
        public final Text2AudioSilkyBody m11509f() {
            return this.f12704q;
        }

        @Override // okhttp3.WebSocketListener
        public void onClosing(WebSocket webSocket, int i10, String str) {
            webSocket.getClass();
            str.getClass();
            super.onClosing(webSocket, i10, str);
        }

        @Override // okhttp3.WebSocketListener
        public void onFailure(WebSocket webSocket, Throwable th2, Response response) {
            webSocket.getClass();
            th2.getClass();
            super.onFailure(webSocket, th2, response);
            InterfaceC16567l interfaceC16567l = this.f12705r;
            String string = response != null ? response.toString() : null;
            if (string == null) {
                string = "";
            }
            interfaceC16567l.invoke(string);
            webSocket.close(1000, "");
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, String str) {
            webSocket.getClass();
            str.getClass();
            super.onMessage(webSocket, str);
            try {
                Text2AudioSilkyResult text2AudioSilkyResult = (Text2AudioSilkyResult) new Gson().fromJson(str, Text2AudioSilkyResult.class);
                if (text2AudioSilkyResult.getCode() != 0) {
                    this.f12705r.invoke(str);
                }
                if (text2AudioSilkyResult.getData() != null) {
                    FileIOUtils.writeFileFromBytesByStream(this.f12706s, Base64Utils.Companion.decodeByString(text2AudioSilkyResult.getData().getAudio()), true);
                    if (text2AudioSilkyResult.getData().getStatus() == 2) {
                        InterfaceC16567l interfaceC16567l = this.f12705r;
                        String json = new Gson().toJson(Text2AudioSilkyResult.copy$default(text2AudioSilkyResult, 0, null, Text2AudioSilkyData.copy$default(text2AudioSilkyResult.getData(), 0, this.f12706s, null, 5, null), null, C2708i.f12386d.m11281a().m11274d(), 11, null));
                        json.getClass();
                        interfaceC16567l.invoke(json);
                        webSocket.close(1000, "");
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }

        @Override // okhttp3.WebSocketListener
        public void onOpen(WebSocket webSocket, Response response) {
            webSocket.getClass();
            response.getClass();
            super.onOpen(webSocket, response);
            C2711l c2711l = this.f12707t;
            c2711l.f12686h = C20852i.m97865d(c2711l.m11501r(), null, null, new a(webSocket, this, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.l$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final f f12711f = new f();

        public f() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1311g invoke() {
            return C1314j.m7104b(Integer.MAX_VALUE, null, null, 6, null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.l$g */
    public static final class g extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final g f12712f = new g();

        public g() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke() {
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.l$h */
    public static final class h extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final h f12713f = new h();

        public h() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC20877n0 invoke() {
            return C20881o0.m98017a(C20834e1.m97804b());
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.l$i */
    public static final class i extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12714h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ byte[] f12716j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f12717k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(byte[] bArr, boolean z10, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12716j = bArr;
            this.f12717k = z10;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return C2711l.this.new i(this.f12716j, this.f12717k, interfaceC2014e);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
        
            if (r6.f12715i.m11491a().mo7048t(new byte[0], r6) == r0) goto L29;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12714h;
            if (i10 != 0 && i10 != 1) {
                if (i10 == 2) {
                    C20234p.m95621b(obj);
                } else {
                    if (i10 != 3) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
            C20234p.m95621b(obj);
            while (!C2711l.this.m11498n().isEmpty()) {
                byte[] bArr = (byte[]) C20808w.m97747H(C2711l.this.m11498n());
                InterfaceC1311g interfaceC1311gM11491a = C2711l.this.m11491a();
                this.f12714h = 1;
                if (interfaceC1311gM11491a.mo7048t(bArr, this) == objM10689f) {
                    return objM10689f;
                }
            }
            if (!(this.f12716j.length == 0)) {
                InterfaceC1311g interfaceC1311gM11491a2 = C2711l.this.m11491a();
                byte[] bArr2 = this.f12716j;
                this.f12714h = 2;
                if (interfaceC1311gM11491a2.mo7048t(bArr2, this) != objM10689f) {
                }
                return objM10689f;
            }
            if (this.f12717k) {
                this.f12714h = 3;
            }
            return C20221e0.f100007a;
        }
    }

    public C2711l() {
        EnumC20229k enumC20229k = EnumC20229k.NONE;
        this.f12679a = C20228j.m95604b(enumC20229k, h.f12713f);
        this.f12680b = C20228j.m95604b(enumC20229k, f.f12711f);
        this.f12681c = C20228j.m95604b(enumC20229k, g.f12712f);
        this.f12683e = new AsrSilkyModel(null, null, null, 0, null, null, null, 0, 255, null);
        C20852i.m97865d(m11501r(), null, null, new a(null), 3, null);
        this.f12688j = new AsrSilkyModel(null, null, null, 0, null, null, null, 0, 255, null);
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC1311g m11491a() {
        return (InterfaceC1311g) this.f12680b.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final String m11492c(String str, String str2, String str3) throws NoSuchAlgorithmException, InvalidKeyException {
        URL url = new URL(str);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        String str4 = simpleDateFormat.format(new Date());
        str4.getClass();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("host: " + url.getHost());
        sb2.append('\n');
        sb2.append("date: " + str4);
        sb2.append('\n');
        sb2.append("GET " + url.getPath() + " HTTP/1.1");
        String string = sb2.toString();
        Mac mac = Mac.getInstance("hmacsha256");
        mac.getClass();
        Charset charset = C19605c.f98122b;
        byte[] bytes = str3.getBytes(charset);
        bytes.getClass();
        mac.init(new SecretKeySpec(bytes, "hmacsha256"));
        byte[] bytes2 = string.getBytes(charset);
        bytes2.getClass();
        byte[] bArrDoFinal = mac.doFinal(bytes2);
        bArrDoFinal.getClass();
        Base64Utils.Companion companion = Base64Utils.Companion;
        String str5 = "api_key=\"" + str2 + "\", algorithm=\"hmac-sha256\", headers=\"host date request-line\", signature=\"" + companion.encodeToString(bArrDoFinal) + '\"';
        HttpUrl.Builder builderNewBuilder = HttpUrl.Companion.get(BNWebViewClient.URL_HTTPS_PREFIX + url.getHost() + url.getPath()).newBuilder();
        byte[] bytes3 = str5.getBytes(charset);
        bytes3.getClass();
        return C19606c0.m93824Q(C19606c0.m93824Q(builderNewBuilder.addQueryParameter("authorization", companion.encodeToString(bytes3)).addQueryParameter("date", str4).addQueryParameter("host", url.getHost()).build().toString(), BNWebViewClient.URL_HTTP_PREFIX, "ws://", false, 4, null), BNWebViewClient.URL_HTTPS_PREFIX, "wss://", false, 4, null);
    }

    /* JADX INFO: renamed from: d */
    public final void m11493d(AsrSilkyModel asrSilkyModel) {
        asrSilkyModel.getClass();
        WebSocket webSocket = this.f12682d;
        if (webSocket != null) {
            JsonObject jsonObject = new JsonObject();
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("status", (Number) 2);
            jsonObject2.addProperty(AudioConfig.DIR_AUDIO, "");
            jsonObject2.addProperty("format", asrSilkyModel.format);
            jsonObject2.addProperty("encoding", asrSilkyModel.encoding);
            jsonObject.add("data", jsonObject2);
            AbstractC2712m.m11518d("实时语音发送结束帧->" + jsonObject, null, 1, null);
            String string = jsonObject.toString();
            string.getClass();
            webSocket.send(string);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m11494e(AsrSilkyModel asrSilkyModel, InterfaceC16567l interfaceC16567l) {
        interfaceC16567l.getClass();
        if (asrSilkyModel == null) {
            asrSilkyModel = this.f12683e;
        }
        this.f12688j = asrSilkyModel;
        AbstractC2712m.m11518d("开始实时语音参数 ->" + new Gson().toJson(asrSilkyModel), null, 1, null);
        String strM11492c = m11492c(asrSilkyModel.getHostUrl(), "74b97079090a537ced5a40d713c8a4dc", "MmE1NWZjOTNiM2ZmNzU2NDUyYWZkMWVj");
        this.f12684f = new OkHttpClient.Builder().proxy(Proxy.NO_PROXY).connectTimeout(2000L, TimeUnit.MILLISECONDS).build();
        Request requestBuild = new Request.Builder().url(strM11492c).build();
        OkHttpClient okHttpClient = this.f12684f;
        if (okHttpClient != null) {
            this.f12685g = 0;
            this.f12687i = false;
            this.f12682d = okHttpClient.newWebSocket(requestBuild, new d(this, asrSilkyModel, interfaceC16567l));
            okHttpClient.dispatcher().executorService().shutdown();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m11495f(AsrSilkyModel asrSilkyModel, byte[] bArr) {
        asrSilkyModel.getClass();
        bArr.getClass();
        WebSocket webSocket = this.f12682d;
        if (webSocket != null) {
            JsonObject jsonObject = new JsonObject();
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("status", (Number) 1);
            jsonObject2.addProperty("format", asrSilkyModel.format);
            jsonObject2.addProperty("encoding", asrSilkyModel.encoding);
            jsonObject2.addProperty(AudioConfig.DIR_AUDIO, Base64Utils.Companion.encodeToString(bArr));
            jsonObject.add("data", jsonObject2);
            AbstractC2712m.m11518d("实时语音发送第二帧" + System.currentTimeMillis() + "->" + jsonObject, null, 1, null);
            String string = jsonObject.toString();
            string.getClass();
            webSocket.send(string);
            AbstractC2712m.m11518d("发送数据 sendMiddleFrame:" + ConvertUtils.bytes2HexString(bArr), null, 1, null);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m11496g(Text2AudioSilkyBody text2AudioSilkyBody, InterfaceC16567l interfaceC16567l) {
        text2AudioSilkyBody.getClass();
        interfaceC16567l.getClass();
        AbstractC2712m.m11518d("Tts" + new Gson().toJson(text2AudioSilkyBody), null, 1, null);
        String strM11492c = m11492c("https://tts-api.xfyun.cn/v2/tts", "74b97079090a537ced5a40d713c8a4dc", "MmE1NWZjOTNiM2ZmNzU2NDUyYWZkMWVj");
        this.f12684f = new OkHttpClient.Builder().proxy(Proxy.NO_PROXY).connectTimeout(2000L, TimeUnit.MILLISECONDS).build();
        Request requestBuild = new Request.Builder().url(strM11492c).build();
        OkHttpClient okHttpClient = this.f12684f;
        if (okHttpClient != null) {
            this.f12689k = okHttpClient.newWebSocket(requestBuild, new e(this, text2AudioSilkyBody, interfaceC16567l));
            okHttpClient.dispatcher().executorService().shutdown();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m11497m(byte[] bArr, boolean z10) {
        bArr.getClass();
        AbstractC2712m.m11518d("标志->" + z10 + ",写入数据:" + ConvertUtils.bytes2HexString(bArr), null, 1, null);
        if (this.f12687i) {
            C20852i.m97865d(m11501r(), null, null, new i(bArr, z10, null), 3, null);
        } else {
            m11498n().add(bArr);
        }
    }

    /* JADX INFO: renamed from: n */
    public final List m11498n() {
        return (List) this.f12681c.getValue();
    }

    /* JADX INFO: renamed from: p */
    public final void m11499p(AsrSilkyModel asrSilkyModel) {
        asrSilkyModel.getClass();
        this.f12683e = asrSilkyModel;
    }

    /* JADX INFO: renamed from: q */
    public final void m11500q(AsrSilkyModel asrSilkyModel, byte[] bArr) {
        WebSocket webSocket = this.f12682d;
        if (webSocket != null) {
            JsonObject jsonObject = new JsonObject();
            JsonObject jsonObject2 = new JsonObject();
            JsonObject jsonObject3 = new JsonObject();
            JsonObject jsonObject4 = new JsonObject();
            jsonObject3.addProperty(HttpConstants.HTTP_APP_ID, "407cd7ce");
            jsonObject2.addProperty(C11807bt.f67003N, asrSilkyModel.language);
            jsonObject2.addProperty("domain", asrSilkyModel.domain);
            jsonObject2.addProperty("accent", asrSilkyModel.accent);
            jsonObject2.addProperty("ptt", (Number) 0);
            jsonObject2.addProperty("dwa", asrSilkyModel.dwa);
            jsonObject4.addProperty("status", (Number) 0);
            jsonObject4.addProperty("format", asrSilkyModel.format);
            jsonObject4.addProperty("encoding", asrSilkyModel.encoding);
            jsonObject4.addProperty(AudioConfig.DIR_AUDIO, Base64Utils.Companion.encodeToString(bArr));
            jsonObject.add("common", jsonObject3);
            jsonObject.add("business", jsonObject2);
            jsonObject.add("data", jsonObject4);
            AbstractC2712m.m11518d("实时语音发送第一帧->" + jsonObject, null, 1, null);
            AbstractC2712m.m11518d("发送数据:" + ConvertUtils.bytes2HexString(bArr), null, 1, null);
            String string = jsonObject.toString();
            string.getClass();
            webSocket.send(string);
            this.f12685g = 1;
        }
    }

    /* JADX INFO: renamed from: r */
    public final InterfaceC20877n0 m11501r() {
        return (InterfaceC20877n0) this.f12679a.getValue();
    }

    /* JADX INFO: renamed from: u */
    public final void m11502u() {
        AbstractC2712m.m11518d("主动结束->stopRealAsr", null, 1, null);
        m11497m(new byte[0], true);
    }

    /* JADX INFO: renamed from: com.artillery.ctc.l$b */
    public static final class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final C2711l m11505a() {
            return c.f12696a.m11506a();
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }

    public /* synthetic */ C2711l(C15509j c15509j) {
        this();
    }
}
