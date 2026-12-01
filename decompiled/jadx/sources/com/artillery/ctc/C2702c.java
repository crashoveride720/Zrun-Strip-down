package com.artillery.ctc;

import bo.InterfaceC2014e;
import co.C2524c;
import com.artillery.ctc.base.AsrModel;
import com.artillery.ctc.base.KeyResult;
import com.artillery.ctc.uitls.DeviceUtils;
import com.baidu.tts.emstatistics.TtsStatsUploadBag;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import org.json.JSONException;
import org.json.JSONObject;
import p020ap.C1314j;
import p020ap.InterfaceC1311g;
import p314eo.AbstractC13442m;
import p614rp.C18241o;
import p614rp.C18248r0;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20234p;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20808w;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: com.artillery.ctc.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2702c {

    /* JADX INFO: renamed from: k */
    public static final b f12194k = new b(null);

    /* JADX INFO: renamed from: a */
    public OkHttpClient f12195a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20227i f12196b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC20227i f12197c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC20227i f12198d;

    /* JADX INFO: renamed from: e */
    public WebSocket f12199e;

    /* JADX INFO: renamed from: f */
    public InterfaceC16567l f12200f;

    /* JADX INFO: renamed from: g */
    public InterfaceC16556a f12201g;

    /* JADX INFO: renamed from: h */
    public InterfaceC16556a f12202h;

    /* JADX INFO: renamed from: i */
    public boolean f12203i;

    /* JADX INFO: renamed from: j */
    public AsrModel f12204j;

    /* JADX INFO: renamed from: com.artillery.ctc.c$a */
    public static final class a extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public Object f12205h;

        /* JADX INFO: renamed from: i */
        public int f12206i;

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
            return C2702c.this.new a(interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0032 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x003b  */
        /* JADX WARN: Code duplicated, block: B:16:0x0046  */
        /* JADX WARN: Code duplicated, block: B:17:0x004e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0030 -> B:12:0x0033). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:14:0x003b
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = co.C2524c.m10689f()
                int r1 = r5.f12206i
                r2 = 1
                if (r1 == 0) goto L1a
                if (r1 != r2) goto L13
                java.lang.Object r1 = r5.f12205h
                ap.i r1 = (p020ap.InterfaceC1313i) r1
                p739xn.C20234p.m95621b(r6)
                goto L33
            L13:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                p614rp.C18248r0.m88772a(r6)
                r6 = 0
                return r6
            L1a:
                p739xn.C20234p.m95621b(r6)
                com.artillery.ctc.c r6 = com.artillery.ctc.C2702c.this
                ap.g r6 = com.artillery.ctc.C2702c.m11098o(r6)
                ap.i r6 = r6.iterator()
                r1 = r6
            L28:
                r5.f12205h = r1
                r5.f12206i = r2
                java.lang.Object r6 = r1.mo7060b(r5)
                if (r6 != r0) goto L33
                return r0
            L33:
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                if (r6 == 0) goto L52
                java.lang.Object r6 = r1.next()
                byte[] r6 = (byte[]) r6
                int r3 = r6.length
                com.artillery.ctc.c r4 = com.artillery.ctc.C2702c.this
                if (r3 != 0) goto L4e
                java.lang.String r6 = com.artillery.ctc.C2702c.m11093b(r4)
                com.artillery.ctc.C2702c.m11094d(r4, r6)
                goto L28
            L4e:
                com.artillery.ctc.C2702c.m11097g(r4, r6)
                goto L28
            L52:
                xn.e0 r6 = p739xn.C20221e0.f100007a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.artillery.ctc.C2702c.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.c$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public static final c f12208a = new c();

        /* JADX INFO: renamed from: b */
        public static final C2702c f12209b = new C2702c(null);

        /* JADX INFO: renamed from: a */
        public final C2702c m11121a() {
            return f12209b;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.c$d */
    public final class d extends WebSocketListener {

        /* JADX INFO: renamed from: com.artillery.ctc.c$d$a */
        public static final class a extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: h */
            public int f12211h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2702c f12212i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ WebSocket f12213j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2702c c2702c, WebSocket webSocket, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f12212i = c2702c;
                this.f12213j = webSocket;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                return new a(this.f12212i, this.f12213j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f12211h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f12212i.m11115q(this.f12213j);
                return C20221e0.f100007a;
            }
        }

        public d() {
        }

        @Override // okhttp3.WebSocketListener
        public void onClosed(WebSocket webSocket, int i10, String str) {
            webSocket.getClass();
            str.getClass();
            super.onClosed(webSocket, i10, str);
        }

        @Override // okhttp3.WebSocketListener
        public void onClosing(WebSocket webSocket, int i10, String str) {
            webSocket.getClass();
            str.getClass();
            super.onClosing(webSocket, i10, str);
            webSocket.close(1000, "");
            InterfaceC16556a interfaceC16556a = C2702c.this.f12201g;
            if (interfaceC16556a != null) {
                interfaceC16556a.invoke();
            }
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, String str) {
            InterfaceC16567l interfaceC16567l;
            webSocket.getClass();
            str.getClass();
            super.onMessage(webSocket, str);
            if (C19614g0.m93895a0(str, "\"TYPE_HEARTBEAT\"", false, 2, null) || (interfaceC16567l = C2702c.this.f12200f) == null) {
                return;
            }
            interfaceC16567l.invoke(AbstractC2712m.m11516b(str, C2708i.f12386d.m11281a().m11274d()));
        }

        @Override // okhttp3.WebSocketListener
        public void onOpen(WebSocket webSocket, Response response) {
            webSocket.getClass();
            response.getClass();
            super.onOpen(webSocket, response);
            C20852i.m97865d(C2702c.this.m11117u(), null, null, new a(C2702c.this, webSocket, null), 3, null);
            C2702c.this.f12203i = true;
            InterfaceC16556a interfaceC16556a = C2702c.this.f12202h;
            if (interfaceC16556a != null) {
                interfaceC16556a.invoke();
            }
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.c$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final e f12214f = new e();

        public e() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1311g invoke() {
            return C1314j.m7104b(0, null, null, 7, null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.c$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final f f12215f = new f();

        public f() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke() {
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.c$g */
    public static final class g extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final g f12216f = new g();

        public g() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC20877n0 invoke() {
            return C20881o0.m98017a(C20834e1.m97804b());
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.c$h */
    public static final class h extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12217h;

        public h(InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return C2702c.this.new h(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f12217h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            WebSocket webSocket = C2702c.this.f12199e;
            if (webSocket != null) {
                C2702c.this.m11110j(webSocket);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.c$i */
    public static final class i extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12219h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ byte[] f12221j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f12222k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(byte[] bArr, boolean z10, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12221j = bArr;
            this.f12222k = z10;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return C2702c.this.new i(this.f12221j, this.f12222k, interfaceC2014e);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
        
            if (r5.f12220i.m11114n().mo7048t(new byte[0], r5) == r0) goto L24;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            byte[] bArr;
            InterfaceC1311g interfaceC1311gM11114n;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12219h;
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
            do {
                boolean zIsEmpty = C2702c.this.m11116r().isEmpty();
                C2702c c2702c = C2702c.this;
                if (zIsEmpty) {
                    InterfaceC1311g interfaceC1311gM11114n2 = c2702c.m11114n();
                    byte[] bArr2 = this.f12221j;
                    this.f12219h = 2;
                    if (interfaceC1311gM11114n2.mo7048t(bArr2, this) == objM10689f) {
                        break;
                    }
                } else {
                    bArr = (byte[]) C20808w.m97747H(c2702c.m11116r());
                    interfaceC1311gM11114n = C2702c.this.m11114n();
                    this.f12219h = 1;
                }
            } while (interfaceC1311gM11114n.mo7048t(bArr, this) != objM10689f);
            return objM10689f;
            if (this.f12222k) {
                this.f12219h = 3;
            }
            return C20221e0.f100007a;
        }
    }

    public C2702c() {
        EnumC20229k enumC20229k = EnumC20229k.NONE;
        this.f12196b = C20228j.m95604b(enumC20229k, g.f12216f);
        this.f12197c = C20228j.m95604b(enumC20229k, e.f12214f);
        this.f12198d = C20228j.m95604b(enumC20229k, f.f12215f);
        this.f12204j = new AsrModel(null, 1, null);
        C20852i.m97865d(m11117u(), null, null, new a(null), 3, null);
    }

    /* JADX INFO: renamed from: a */
    public final String m11106a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "FINISH");
        String string = jSONObject.toString();
        string.getClass();
        return string;
    }

    /* JADX INFO: renamed from: c */
    public final void m11107c(AsrModel asrModel) {
        asrModel.getClass();
        this.f12204j = asrModel;
    }

    /* JADX INFO: renamed from: h */
    public final void m11108h(String str) {
        WebSocket webSocket = this.f12199e;
        if (webSocket != null) {
            webSocket.send(str);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m11109i(InterfaceC16556a interfaceC16556a, InterfaceC16556a interfaceC16556a2, InterfaceC16567l interfaceC16567l) {
        interfaceC16556a.getClass();
        interfaceC16556a2.getClass();
        interfaceC16567l.getClass();
        this.f12200f = interfaceC16567l;
        this.f12201g = interfaceC16556a;
        this.f12202h = interfaceC16556a2;
        this.f12195a = new OkHttpClient.Builder().proxy(Proxy.NO_PROXY).connectTimeout(2000L, TimeUnit.MILLISECONDS).build();
        Request requestBuild = new Request.Builder().url("wss://vop.baidu.com/realtime_asr?sn=" + DeviceUtils.getUniqueDeviceId()).build();
        OkHttpClient okHttpClient = this.f12195a;
        if (okHttpClient != null) {
            this.f12203i = false;
            this.f12199e = okHttpClient.newWebSocket(requestBuild, new d());
            okHttpClient.dispatcher().executorService().shutdown();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m11110j(WebSocket webSocket) {
        webSocket.send(m11106a());
    }

    /* JADX INFO: renamed from: k */
    public final void m11111k(C18241o c18241o) {
        WebSocket webSocket = this.f12199e;
        if (webSocket != null) {
            webSocket.send(c18241o);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m11112l(byte[] bArr) {
        m11111k(C18241o.a.m88744f(C18241o.f93358d, bArr, 0, 0, 3, null));
    }

    /* JADX INFO: renamed from: m */
    public final void m11113m(byte[] bArr, boolean z10) {
        bArr.getClass();
        if (this.f12203i) {
            C20852i.m97865d(m11117u(), null, null, new i(bArr, z10, null), 3, null);
        } else {
            m11116r().add(bArr);
        }
    }

    /* JADX INFO: renamed from: n */
    public final InterfaceC1311g m11114n() {
        return (InterfaceC1311g) this.f12197c.getValue();
    }

    /* JADX INFO: renamed from: q */
    public final void m11115q(WebSocket webSocket) throws JSONException {
        KeyResult keyResultM11276f = C2708i.f12386d.m11281a().m11276f();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "START");
        JSONObject jSONObject2 = new JSONObject();
        String ttsAppId = keyResultM11276f.getTtsAppId();
        if (ttsAppId.length() == 0) {
            ttsAppId = "0";
        }
        jSONObject2.put(TtsStatsUploadBag.KEY_APP_ID, Integer.parseInt(ttsAppId));
        jSONObject2.put("appkey", keyResultM11276f.getTtsAppKey());
        jSONObject2.put("dev_pid", this.f12204j.dev_pid.getCode());
        jSONObject2.put("cuid", DeviceUtils.getUniqueDeviceId());
        jSONObject2.put("format", "pcm");
        jSONObject2.put("sample", 16000);
        C20221e0 c20221e0 = C20221e0.f100007a;
        jSONObject.put("data", jSONObject2);
        String string = jSONObject.toString();
        string.getClass();
        webSocket.send(string);
    }

    /* JADX INFO: renamed from: r */
    public final List m11116r() {
        return (List) this.f12198d.getValue();
    }

    /* JADX INFO: renamed from: u */
    public final InterfaceC20877n0 m11117u() {
        return (InterfaceC20877n0) this.f12196b.getValue();
    }

    /* JADX INFO: renamed from: w */
    public final void m11118w() {
        C20852i.m97865d(m11117u(), null, null, new h(null), 3, null);
    }

    /* JADX INFO: renamed from: com.artillery.ctc.c$b */
    public static final class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final C2702c m11120a() {
            return c.f12208a.m11121a();
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }

    public /* synthetic */ C2702c(C15509j c15509j) {
        this();
    }
}
