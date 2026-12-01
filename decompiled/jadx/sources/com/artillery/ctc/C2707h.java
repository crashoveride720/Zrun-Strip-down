package com.artillery.ctc;

import bo.InterfaceC2014e;
import ca.C2158a;
import ca.C2159b;
import co.C2524c;
import com.artillery.ctc.base.AccountTokenResult;
import com.artillery.ctc.base.AsrModel;
import com.artillery.ctc.base.Audio2TextBody;
import com.artillery.ctc.base.Audio2TextBodyRaw;
import com.artillery.ctc.base.KeyResult;
import com.artillery.ctc.base.Text2AudioBody;
import com.artillery.ctc.uitls.DeviceUtils;
import com.artillery.ctc.uitls.FileIOUtils;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.tts.emstatistics.TtsStatsUploadBag;
import com.drake.net.exception.ConvertException;
import com.drake.net.exception.NetException;
import com.google.gson.Gson;
import com.jieli.component.utils.SystemUtil;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.Proxy;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import jo.C15099c;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.reflect.C15552r;
import ma.C15935b;
import ma.C15938e;
import ma.C15939f;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okhttp3.internal.http2.Http2Connection;
import org.json.JSONException;
import org.json.JSONObject;
import p278d8.AbstractC13033j;
import p278d8.AbstractC13034k;
import p278d8.C13028e;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p614rp.C18248r0;
import p687vo.C19605c;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20234p;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20803r;
import p766yo.AbstractC20875m2;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: com.artillery.ctc.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2707h {

    /* JADX INFO: renamed from: e */
    public static final b f12331e = new b(null);

    /* JADX INFO: renamed from: f */
    public static final InterfaceC20227i f12332f = C20228j.m95604b(EnumC20229k.SYNCHRONIZED, a.f12337f);

    /* JADX INFO: renamed from: a */
    public AsrModel f12333a;

    /* JADX INFO: renamed from: b */
    public OkHttpClient f12334b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC20227i f12335c;

    /* JADX INFO: renamed from: d */
    public WebSocket f12336d;

    /* JADX INFO: renamed from: com.artillery.ctc.h$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final a f12337f = new a();

        public a() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C2707h invoke() {
            return new C2707h(null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.h$c */
    public final class c extends WebSocketListener {

        /* JADX INFO: renamed from: q */
        public final InputStream f12338q;

        /* JADX INFO: renamed from: r */
        public final InterfaceC16567l f12339r;

        /* JADX INFO: renamed from: s */
        public final /* synthetic */ C2707h f12340s;

        /* JADX INFO: renamed from: com.artillery.ctc.h$c$a */
        public static final class a extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: h */
            public int f12341h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2707h f12342i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ WebSocket f12343j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ c f12344k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2707h c2707h, WebSocket webSocket, c cVar, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f12342i = c2707h;
                this.f12343j = webSocket;
                this.f12344k = cVar;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                return new a(this.f12342i, this.f12343j, this.f12344k, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f12341h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    this.f12342i.m11251q(this.f12343j);
                    C2707h c2707h = this.f12342i;
                    WebSocket webSocket = this.f12343j;
                    InputStream inputStreamM11259f = this.f12344k.m11259f();
                    this.f12341h = 1;
                    if (c2707h.m11245g(webSocket, inputStreamM11259f, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                this.f12342i.m11249n(this.f12343j);
                return C20221e0.f100007a;
            }
        }

        public c(C2707h c2707h, InputStream inputStream, InterfaceC16567l interfaceC16567l) {
            inputStream.getClass();
            interfaceC16567l.getClass();
            this.f12340s = c2707h;
            this.f12338q = inputStream;
            this.f12339r = interfaceC16567l;
        }

        /* JADX INFO: renamed from: f */
        public final InputStream m11259f() {
            return this.f12338q;
        }

        @Override // okhttp3.WebSocketListener
        public void onClosing(WebSocket webSocket, int i10, String str) throws IOException {
            webSocket.getClass();
            str.getClass();
            super.onClosing(webSocket, i10, str);
            webSocket.close(1000, "");
            this.f12338q.close();
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, String str) {
            webSocket.getClass();
            str.getClass();
            super.onMessage(webSocket, str);
            if (C19614g0.m93895a0(str, "\"TYPE_HEARTBEAT\"", false, 2, null)) {
                return;
            }
            this.f12339r.invoke(AbstractC2712m.m11516b(str, C2708i.f12386d.m11281a().m11274d()));
        }

        @Override // okhttp3.WebSocketListener
        public void onOpen(WebSocket webSocket, Response response) {
            webSocket.getClass();
            response.getClass();
            super.onOpen(webSocket, response);
            C20852i.m97865d(this.f12340s.m11252r(), C20834e1.m97804b(), null, new a(this.f12340s, webSocket, this, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.h$d */
    public static final class d extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f12345h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f12346i;

        /* JADX INFO: renamed from: k */
        public int f12348k;

        public d(InterfaceC2014e interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f12346i = obj;
            this.f12348k |= Integer.MIN_VALUE;
            return C2707h.this.m11241a(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.h$e */
    public static final class e extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12349h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC16567l f12350i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f12351j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC16567l interfaceC16567l, String str, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12350i = interfaceC16567l;
            this.f12351j = str;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new e(this.f12350i, this.f12351j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f12349h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            this.f12350i.invoke(this.f12351j);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.h$f */
    public static final class f extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Audio2TextBody f12352f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ KeyResult f12353g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Audio2TextBody audio2TextBody, KeyResult keyResult) {
            super(1);
            this.f12352f = audio2TextBody;
            this.f12353g = keyResult;
        }

        /* JADX INFO: renamed from: b */
        public final void m11262b(C15935b c15935b) {
            c15935b.getClass();
            String json = new Gson().toJson(Audio2TextBody.copy$default(this.f12352f, null, 0L, null, 0, 0, null, null, null, null, this.f12353g.getAccountResult().getAccess_token(), null, 1535, null));
            json.getClass();
            c15935b.m81407A(AbstractC2712m.m11515a(json));
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11262b((C15935b) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.h$g */
    public static final class g extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f12354h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f12355i;

        /* JADX INFO: renamed from: k */
        public int f12357k;

        public g(InterfaceC2014e interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f12355i = obj;
            this.f12357k |= Integer.MIN_VALUE;
            return C2707h.this.m11242b(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.h$h */
    public static final class h extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12358h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC16567l f12359i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f12360j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC16567l interfaceC16567l, String str, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12359i = interfaceC16567l;
            this.f12360j = str;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new h(this.f12359i, this.f12360j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f12358h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            this.f12359i.invoke(this.f12360j);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.h$i */
    public static final class i extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Audio2TextBodyRaw f12361f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Audio2TextBodyRaw audio2TextBodyRaw) {
            super(1);
            this.f12361f = audio2TextBodyRaw;
        }

        /* JADX INFO: renamed from: b */
        public final void m11264b(C15935b c15935b) {
            c15935b.getClass();
            c15935b.m81402r("Content-Type", "audio/pcm;rate=16000");
            c15935b.m81413G(AbstractC13034k.m70196b(this.f12361f.rawFile, null, 1, null));
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11264b((C15935b) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.h$j */
    public static final class j extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final j f12362f = new j();

        public j() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC20877n0 invoke() {
            return C20881o0.m98018b();
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.h$k */
    public static final class k extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public static final k f12363f = new k();

        public k() {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m11266b(C15935b c15935b) {
            c15935b.getClass();
            c15935b.m81407A("");
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11266b((C15935b) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.h$l */
    public static final class l extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f12364h;

        /* JADX INFO: renamed from: i */
        public Object f12365i;

        /* JADX INFO: renamed from: j */
        public Object f12366j;

        /* JADX INFO: renamed from: k */
        public long f12367k;

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f12368l;

        /* JADX INFO: renamed from: n */
        public int f12370n;

        public l(InterfaceC2014e interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f12368l = obj;
            this.f12370n |= Integer.MIN_VALUE;
            return C2707h.this.m11245g(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.h$m */
    public static final class m extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12371h;

        public m(InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((m) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return C2707h.this.new m(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f12371h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            WebSocket webSocket = C2707h.this.f12336d;
            if (webSocket != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "CANCEL");
                String string = jSONObject.toString();
                string.getClass();
                webSocket.send(string);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.h$n */
    public static final class n extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f12373h;

        /* JADX INFO: renamed from: i */
        public Object f12374i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f12375j;

        /* JADX INFO: renamed from: l */
        public int f12377l;

        public n(InterfaceC2014e interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f12375j = obj;
            this.f12377l |= Integer.MIN_VALUE;
            return C2707h.this.m11244d(null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.h$o */
    public static final class o extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12378h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ byte[] f12379i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16567l f12380j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(byte[] bArr, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12379i = bArr;
            this.f12380j = interfaceC16567l;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((o) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new o(this.f12379i, this.f12380j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f12378h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            String str = new String(this.f12379i, C19605c.f98122b);
            AbstractC2712m.m11521g("result = ".concat(str), "text2Audio");
            this.f12380j.invoke(str);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.h$p */
    public static final class p extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12381h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ File f12382i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16567l f12383j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(File file, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12382i = file;
            this.f12383j = interfaceC16567l;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((p) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new p(this.f12382i, this.f12383j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f12381h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            String absolutePath = this.f12382i.getAbsolutePath();
            absolutePath.getClass();
            AbstractC2712m.m11521g(absolutePath, "text2Audio");
            InterfaceC16567l interfaceC16567l = this.f12383j;
            String absolutePath2 = this.f12382i.getAbsolutePath();
            absolutePath2.getClass();
            interfaceC16567l.invoke(absolutePath2);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.h$q */
    public static final class q extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Text2AudioBody f12384f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ KeyResult f12385g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Text2AudioBody text2AudioBody, KeyResult keyResult) {
            super(1);
            this.f12384f = text2AudioBody;
            this.f12385g = keyResult;
        }

        /* JADX INFO: renamed from: b */
        public final void m11270b(C15935b c15935b) {
            c15935b.getClass();
            Text2AudioBody text2AudioBodyCopy$default = Text2AudioBody.copy$default(this.f12384f, null, null, null, null, 0, 0, 0, 0, 0, this.f12385g.getAccountResult().getAccess_token(), null, 1535, null);
            c15935b.m81412F("tex", text2AudioBodyCopy$default.tex);
            c15935b.m81412F("lan", text2AudioBodyCopy$default.lan);
            c15935b.m81412F("cuid", text2AudioBodyCopy$default.cuid);
            c15935b.m81412F("ctp", text2AudioBodyCopy$default.ctp);
            c15935b.m81411E("spd", Integer.valueOf(text2AudioBodyCopy$default.spd));
            c15935b.m81411E("pit", Integer.valueOf(text2AudioBodyCopy$default.pit));
            c15935b.m81411E("vol", Integer.valueOf(text2AudioBodyCopy$default.vol));
            c15935b.m81411E("per", Integer.valueOf(text2AudioBodyCopy$default.per));
            c15935b.m81411E("aue", Integer.valueOf(text2AudioBodyCopy$default.aue));
            c15935b.m81412F("tok", text2AudioBodyCopy$default.tok);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11270b((C15935b) obj);
            return C20221e0.f100007a;
        }
    }

    public C2707h() {
        this.f12333a = new AsrModel(null, 1, null);
        this.f12335c = C20228j.m95604b(EnumC20229k.NONE, j.f12362f);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Object m11235e(C2707h c2707h, Text2AudioBody text2AudioBody, boolean z10, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return c2707h.m11244d(text2AudioBody, z10, interfaceC16567l, interfaceC2014e);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: a */
    public final Object m11241a(Audio2TextBody audio2TextBody, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) throws Throwable {
        d dVar;
        if (interfaceC2014e instanceof d) {
            dVar = (d) interfaceC2014e;
            int i10 = dVar.f12348k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f12348k = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC2014e);
            }
        } else {
            dVar = new d(interfaceC2014e);
        }
        Object obj = dVar.f12346i;
        Object objM10689f = C2524c.m10689f();
        int i11 = dVar.f12348k;
        try {
            if (i11 == 0) {
                C20234p.m95621b(obj);
                C15935b c15935bM9163f = C2158a.m9163f("http://vop.baidu.com/server_api", null, new f(audio2TextBody, m11250o()), 2, null);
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
                    e eVar = new e(interfaceC16567l, str, null);
                    dVar.f12345h = interfaceC16567l;
                    dVar.f12348k = 1;
                    if (C20842g.m97842g(abstractC20875m2M97805c, eVar, dVar) == objM10689f) {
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
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
        } catch (Exception e12) {
            e12.printStackTrace();
            String message = e12.getMessage();
            if (message == null) {
                message = "";
            }
            interfaceC16567l.invoke(message);
        }
        return C20221e0.f100007a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX INFO: renamed from: b */
    public final Object m11242b(Audio2TextBodyRaw audio2TextBodyRaw, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) throws Throwable {
        g gVar;
        C2707h c2707h;
        if (interfaceC2014e instanceof g) {
            gVar = (g) interfaceC2014e;
            int i10 = gVar.f12357k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f12357k = i10 - Integer.MIN_VALUE;
                c2707h = this;
            } else {
                c2707h = this;
                gVar = c2707h.new g(interfaceC2014e);
            }
        } else {
            c2707h = this;
            gVar = c2707h.new g(interfaceC2014e);
        }
        Object obj = gVar.f12355i;
        Object objM10689f = C2524c.m10689f();
        int i11 = gVar.f12357k;
        try {
            if (i11 == 0) {
                C20234p.m95621b(obj);
                Audio2TextBodyRaw audio2TextBodyRawCopy$default = Audio2TextBodyRaw.copy$default(audio2TextBodyRaw, null, null, null, c2707h.m11250o().getAccountResult().getAccess_token(), null, null, 55, null);
                C15935b c15935bM9163f = C2158a.m9163f("http://vop.baidu.com/server_api?cuid=" + audio2TextBodyRawCopy$default.cuid + "&token=" + audio2TextBodyRawCopy$default.token + "&dev_pid=" + audio2TextBodyRawCopy$default.dev_pid, null, new i(audio2TextBodyRawCopy$default), 2, null);
                C2159b.f9801a.m9171h();
                C15938e.m81425d(c15935bM9163f.m81395k(), C15512k0.m79901j(String.class));
                Response responseExecute = c15935bM9163f.m81394j().newCall(c15935bM9163f.mo81390f()).execute();
                try {
                    try {
                        Object objMo73705a = C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79901j(String.class)), responseExecute);
                        if (objMo73705a == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        String str = (String) objMo73705a;
                        AbstractC20875m2 abstractC20875m2M97805c = C20834e1.m97805c();
                        h hVar = new h(interfaceC16567l, str, null);
                        gVar.f12354h = interfaceC16567l;
                        gVar.f12357k = 1;
                        if (C20842g.m97842g(abstractC20875m2M97805c, hVar, gVar) == objM10689f) {
                            return objM10689f;
                        }
                    } catch (Throwable th2) {
                        throw new ConvertException(responseExecute, "An unexpected error occurred in the converter", th2, null, 8, null);
                    }
                } catch (NetException e10) {
                    throw e10;
                } catch (CancellationException e11) {
                    throw e11;
                }
            } else {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
        } catch (Exception e12) {
            e12.printStackTrace();
            String message = e12.getMessage();
            if (message == null) {
                message = "";
            }
            interfaceC16567l.invoke(message);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: c */
    public final Object m11243c(Text2AudioBody text2AudioBody, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) throws Throwable {
        Object objM11244d = m11244d(text2AudioBody, true, interfaceC16567l, interfaceC2014e);
        return objM11244d == C2524c.m10689f() ? objM11244d : C20221e0.f100007a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0130, code lost:
    
        if (p766yo.C20842g.m97842g(r3, r4, r6) == r7) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.io.InputStream, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m11244d(Text2AudioBody text2AudioBody, boolean z10, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) throws Throwable {
        n nVar;
        ?? ByteStream;
        ?? r10;
        Throwable th2;
        Throwable th3;
        InterfaceC16567l interfaceC16567l2 = interfaceC16567l;
        if (interfaceC2014e instanceof n) {
            nVar = (n) interfaceC2014e;
            int i10 = nVar.f12377l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                nVar.f12377l = i10 - Integer.MIN_VALUE;
            } else {
                nVar = new n(interfaceC2014e);
            }
        } else {
            nVar = new n(interfaceC2014e);
        }
        Object obj = nVar.f12375j;
        Object objM10689f = C2524c.m10689f();
        int i11 = nVar.f12377l;
        try {
            if (i11 == 0) {
                C20234p.m95621b(obj);
                C15935b c15935bM9163f = C2158a.m9163f("https://tsn.baidu.com/text2audio", null, new q(text2AudioBody, m11250o()), 2, null);
                C2159b.f9801a.m9171h();
                C15938e.m81425d(c15935bM9163f.m81395k(), C15512k0.m79901j(Response.class));
                Response responseExecute = c15935bM9163f.m81394j().newCall(c15935bM9163f.mo81390f()).execute();
                try {
                    try {
                        try {
                            Object objMo73705a = C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79901j(Response.class)), responseExecute);
                            if (objMo73705a == null) {
                                throw new NullPointerException("null cannot be cast to non-null type okhttp3.Response");
                            }
                            Response response = (Response) objMo73705a;
                            if (response.code() != 200) {
                                ResponseBody responseBodyBody = response.body();
                                if (responseBodyBody != null) {
                                    ByteStream = responseBodyBody.byteStream();
                                    try {
                                        byte[] bArrM70194b = AbstractC13033j.m70194b(ByteStream);
                                        AbstractC20875m2 abstractC20875m2M97805c = C20834e1.m97805c();
                                        o oVar = new o(bArrM70194b, interfaceC16567l2, null);
                                        nVar.f12373h = interfaceC16567l2;
                                        nVar.f12374i = ByteStream;
                                        nVar.f12377l = 1;
                                        ByteStream = ByteStream;
                                        if (C20842g.m97842g(abstractC20875m2M97805c, oVar, nVar) == objM10689f) {
                                            return objM10689f;
                                        }
                                        C20221e0 c20221e0 = C20221e0.f100007a;
                                        C15099c.m78093a(ByteStream, null);
                                    } catch (Throwable th4) {
                                        th2 = th4;
                                        r10 = ByteStream;
                                        th3 = th2;
                                        throw th3;
                                    }
                                }
                            } else {
                                ResponseBody responseBodyBody2 = response.body();
                                if (responseBodyBody2 != null) {
                                    File fileCreateTempFile = File.createTempFile("tts", "." + m11246h(text2AudioBody.aue));
                                    FileIOUtils.writeFileFromIS(fileCreateTempFile, responseBodyBody2.byteStream());
                                    if (z10) {
                                        C2709j c2709jM11284a = C2709j.f12392c.m11284a();
                                        String absolutePath = fileCreateTempFile.getAbsolutePath();
                                        absolutePath.getClass();
                                        c2709jM11284a.m11283a(absolutePath);
                                    } else {
                                        AbstractC20875m2 abstractC20875m2M97805c2 = C20834e1.m97805c();
                                        p pVar = new p(fileCreateTempFile, interfaceC16567l2, null);
                                        nVar.f12373h = interfaceC16567l2;
                                        nVar.f12377l = 2;
                                    }
                                }
                            }
                        } catch (Throwable th5) {
                            throw new ConvertException(responseExecute, "An unexpected error occurred in the converter", th5, null, 8, null);
                        }
                    } catch (CancellationException e10) {
                        throw e10;
                    }
                } catch (NetException e11) {
                    throw e11;
                }
            } else if (i11 == 1) {
                Closeable closeable = (Closeable) nVar.f12374i;
                InterfaceC16567l interfaceC16567l3 = (InterfaceC16567l) nVar.f12373h;
                try {
                    C20234p.m95621b(obj);
                    ByteStream = closeable;
                    interfaceC16567l2 = interfaceC16567l3;
                    C20221e0 c20221e1 = C20221e0.f100007a;
                    C15099c.m78093a(ByteStream, null);
                } catch (Throwable th6) {
                    th2 = th6;
                    r10 = closeable;
                    interfaceC16567l2 = interfaceC16567l3;
                    th3 = th2;
                    try {
                        throw th3;
                    } catch (Throwable th7) {
                        C15099c.m78093a(r10, th3);
                        throw th7;
                    }
                }
            } else {
                if (i11 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
        } catch (Exception e12) {
            e12.printStackTrace();
            String message = e12.getMessage();
            if (message == null) {
                message = "";
            }
            AbstractC2712m.m11521g(message, "text2Audio");
            String message2 = e12.getMessage();
            interfaceC16567l2.invoke(message2 != null ? message2 : "");
        }
        return C20221e0.f100007a;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0073  */
    /* JADX WARN: Code duplicated, block: B:24:0x0088  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0068 -> B:26:0x006b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:24:0x0088
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: g */
    public final java.lang.Object m11245g(okhttp3.WebSocket r12, java.io.InputStream r13, bo.InterfaceC2014e r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof com.artillery.ctc.C2707h.l
            if (r0 == 0) goto L13
            r0 = r14
            com.artillery.ctc.h$l r0 = (com.artillery.ctc.C2707h.l) r0
            int r1 = r0.f12370n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12370n = r1
            goto L18
        L13:
            com.artillery.ctc.h$l r0 = new com.artillery.ctc.h$l
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.f12368l
            java.lang.Object r1 = co.C2524c.m10689f()
            int r2 = r0.f12370n
            r3 = 1
            if (r2 == 0) goto L43
            if (r2 != r3) goto L3c
            long r12 = r0.f12367k
            java.lang.Object r2 = r0.f12366j
            byte[] r2 = (byte[]) r2
            java.lang.Object r4 = r0.f12365i
            java.io.InputStream r4 = (java.io.InputStream) r4
            java.lang.Object r5 = r0.f12364h
            okhttp3.WebSocket r5 = (okhttp3.WebSocket) r5
            p739xn.C20234p.m95621b(r14)
            r14 = r2
            r2 = r0
            r0 = r4
            r4 = r14
            r14 = r5
            goto L6b
        L3c:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            p614rp.C18248r0.m88772a(r12)
            r12 = 0
            return r12
        L43:
            p739xn.C20234p.m95621b(r14)
            r14 = 5120(0x1400, float:7.175E-42)
            byte[] r14 = new byte[r14]
            long r4 = java.lang.System.currentTimeMillis()
            r2 = r0
            r0 = r13
            r10 = r14
            r14 = r12
            r12 = r4
            r4 = r10
        L54:
            long r5 = java.lang.System.currentTimeMillis()
            long r5 = r12 - r5
            r2.f12364h = r14
            r2.f12365i = r0
            r2.f12366j = r4
            r2.f12367k = r12
            r2.f12370n = r3
            java.lang.Object r5 = p766yo.C20917x0.m98062a(r5, r2)
            if (r5 != r1) goto L6b
            return r1
        L6b:
            int r5 = r0.read(r4)     // Catch: java.lang.Throwable -> L70
            goto L71
        L70:
            r5 = -2
        L71:
            if (r5 <= 0) goto L86
            rp.o$a r12 = p614rp.C18241o.f93358d
            r13 = 0
            rp.o r12 = r12.m88749e(r4, r13, r5)
            long r6 = java.lang.System.currentTimeMillis()
            int r13 = r5 / 32
            long r8 = (long) r13
            long r6 = r6 + r8
            r14.send(r12)
            r12 = r6
        L86:
            if (r5 >= 0) goto L54
            xn.e0 r12 = p739xn.C20221e0.f100007a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artillery.ctc.C2707h.m11245g(okhttp3.WebSocket, java.io.InputStream, bo.e):java.lang.Object");
    }

    /* JADX INFO: renamed from: h */
    public final String m11246h(int i10) {
        return (String) C20803r.m97728o("mp3", "pcm", "pcm", "wav").get(i10 - 3);
    }

    /* JADX INFO: renamed from: k */
    public final void m11247k(AsrModel asrModel) {
        asrModel.getClass();
        this.f12333a = asrModel;
    }

    /* JADX INFO: renamed from: m */
    public final void m11248m(InputStream inputStream, InterfaceC16567l interfaceC16567l) {
        inputStream.getClass();
        interfaceC16567l.getClass();
        this.f12334b = new OkHttpClient.Builder().proxy(Proxy.NO_PROXY).connectTimeout(2000L, TimeUnit.MILLISECONDS).build();
        Request requestBuild = new Request.Builder().url("wss://vop.baidu.com/realtime_asr?sn=" + DeviceUtils.getUniqueDeviceId()).build();
        OkHttpClient okHttpClient = this.f12334b;
        if (okHttpClient != null) {
            this.f12336d = okHttpClient.newWebSocket(requestBuild, new c(this, inputStream, interfaceC16567l));
            okHttpClient.dispatcher().executorService().shutdown();
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m11249n(WebSocket webSocket) throws JSONException {
        webSocket.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "FINISH");
        String string = jSONObject.toString();
        string.getClass();
        webSocket.send(string);
    }

    /* JADX INFO: renamed from: o */
    public final KeyResult m11250o() throws IOException {
        if (!m11253s()) {
            return C2708i.f12386d.m11281a().m11276f();
        }
        AccountTokenResult accountTokenResultM11254t = m11254t();
        C2708i.b bVar = C2708i.f12386d;
        KeyResult keyResultM11276f = bVar.m11281a().m11276f();
        KeyResult keyResultCopy = keyResultM11276f.copy(((-16385) & 1) != 0 ? keyResultM11276f.deviceId : null, ((-16385) & 2) != 0 ? keyResultM11276f.appKey : null, ((-16385) & 4) != 0 ? keyResultM11276f.secretKey : null, ((-16385) & 8) != 0 ? keyResultM11276f.appid : null, ((-16385) & 16) != 0 ? keyResultM11276f.clientId : null, ((-16385) & 32) != 0 ? keyResultM11276f.clientSecret : null, ((-16385) & 64) != 0 ? keyResultM11276f.ttsAppId : null, ((-16385) & 128) != 0 ? keyResultM11276f.ttsAppKey : null, ((-16385) & 256) != 0 ? keyResultM11276f.ttsAppSecret : null, ((-16385) & 512) != 0 ? keyResultM11276f.deviceUnique : null, ((-16385) & 1024) != 0 ? keyResultM11276f.aiClientId : null, ((-16385) & 2048) != 0 ? keyResultM11276f.aiClientSecret : null, ((-16385) & 4096) != 0 ? keyResultM11276f.oversea : 0, ((-16385) & 8192) != 0 ? keyResultM11276f.overSeaAk : null, ((-16385) & 16384) != 0 ? keyResultM11276f.accountResult : accountTokenResultM11254t, ((-16385) & 32768) != 0 ? keyResultM11276f.accountAiResult : null, ((-16385) & 65536) != 0 ? keyResultM11276f.supportLangure : null, ((-16385) & 131072) != 0 ? keyResultM11276f.ttsConfig : null, ((-16385) & RouteGuideParams.EnlargeMapHideType.HIDE_FRONT) != 0 ? keyResultM11276f.mac : null, ((-16385) & 524288) != 0 ? keyResultM11276f.channel : null, ((-16385) & 1048576) != 0 ? keyResultM11276f.overseasConfig : null, ((-16385) & BmLocated.ALIGN_BOTTOM) != 0 ? keyResultM11276f.f12175ak : null, ((-16385) & BmLocated.ALIGN_LEFT) != 0 ? keyResultM11276f.functionType : null, ((-16385) & BmLocated.ALIGN_RIGHT) != 0 ? keyResultM11276f.typeList : null, ((-16385) & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? keyResultM11276f.xfAsrAppId : null, ((-16385) & SystemUtil.FLAG_MUTABLE) != 0 ? keyResultM11276f.xfAsrAPISecret : null, ((-16385) & 67108864) != 0 ? keyResultM11276f.xfAsrAPIKey : null, ((-16385) & 134217728) != 0 ? keyResultM11276f.xfTtsAppId : null, ((-16385) & 268435456) != 0 ? keyResultM11276f.xfTtsAPISecret : null, ((-16385) & 536870912) != 0 ? keyResultM11276f.xfTtsAPIKey : null, ((-16385) & MemoryConstants.f12967GB) != 0 ? keyResultM11276f.xfVoiceName : null, ((-16385) & Integer.MIN_VALUE) != 0 ? keyResultM11276f.xfVoiceNameList : null, (255 & 1) != 0 ? keyResultM11276f.wsExpriceTime : null, (255 & 2) != 0 ? keyResultM11276f.xfAsrStdAppId : null, (255 & 4) != 0 ? keyResultM11276f.xfAsrStdAPIKey : null, (255 & 8) != 0 ? keyResultM11276f.azureApiKey : null, (255 & 16) != 0 ? keyResultM11276f.azureArea : null, (255 & 32) != 0 ? keyResultM11276f.azureEndpoint : null, (255 & 64) != 0 ? keyResultM11276f.aiSystemPrompt : null, (255 & 128) != 0 ? keyResultM11276f.extHmData : null);
        bVar.m11281a().m11272b(keyResultCopy);
        return keyResultCopy;
    }

    /* JADX INFO: renamed from: q */
    public final void m11251q(WebSocket webSocket) throws JSONException {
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
        jSONObject2.put("dev_pid", this.f12333a.dev_pid.getCode());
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
    public final InterfaceC20877n0 m11252r() {
        return (InterfaceC20877n0) this.f12335c.getValue();
    }

    /* JADX INFO: renamed from: s */
    public final boolean m11253s() {
        return System.currentTimeMillis() >= C2708i.f12386d.m11281a().m11276f().getAccountResult().getExpires_time();
    }

    /* JADX INFO: renamed from: t */
    public final AccountTokenResult m11254t() throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb2 = new StringBuilder("https://aip.baidubce.com/oauth/2.0/token?client_id=");
        C2708i.b bVar = C2708i.f12386d;
        sb2.append(bVar.m11281a().m11276f().getTtsAppKey());
        sb2.append("&client_secret=");
        sb2.append(bVar.m11281a().m11276f().getTtsAppSecret());
        sb2.append("&grant_type=client_credentials");
        C15935b c15935bM9163f = C2158a.m9163f(sb2.toString(), null, k.f12363f, 2, null);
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

    /* JADX INFO: renamed from: u */
    public final void m11255u() {
        C20852i.m97865d(m11252r(), C20834e1.m97804b(), null, new m(null), 2, null);
    }

    /* JADX INFO: renamed from: com.artillery.ctc.h$b */
    public static final class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final C2707h m11257a() {
            return m11258b();
        }

        /* JADX INFO: renamed from: b */
        public final C2707h m11258b() {
            return (C2707h) C2707h.f12332f.getValue();
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }

    public /* synthetic */ C2707h(C15509j c15509j) {
        this();
    }
}
