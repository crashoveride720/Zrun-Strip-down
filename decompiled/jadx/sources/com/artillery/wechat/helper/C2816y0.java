package com.artillery.wechat.helper;

import com.artillery.wechat.exts.AbstractC2763b;
import com.artillery.wechat.helper.C2816y0;
import com.artillery.wechat.model.ProxyResult;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import p614rp.C18241o;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.artillery.wechat.helper.y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2816y0 {

    /* JADX INFO: renamed from: c */
    public static final a f13532c = new a(null);

    /* JADX INFO: renamed from: d */
    public static final InterfaceC20227i f13533d = C20228j.m95604b(EnumC20229k.NONE, new InterfaceC16556a() { // from class: i8.a1
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C2816y0.m12542c();
        }
    });

    /* JADX INFO: renamed from: a */
    public OkHttpClient f13534a;

    /* JADX INFO: renamed from: b */
    public WebSocket f13535b;

    /* JADX INFO: renamed from: com.artillery.wechat.helper.y0$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final b f13536a = new b();

        /* JADX INFO: renamed from: b */
        public static final C2816y0 f13537b = new C2816y0(null);

        /* JADX INFO: renamed from: a */
        public final C2816y0 m12548a() {
            return f13537b;
        }
    }

    public /* synthetic */ C2816y0(C15509j c15509j) {
        this();
    }

    /* JADX INFO: renamed from: c */
    public static final C2816y0 m12542c() {
        return b.f13536a.m12548a();
    }

    /* JADX INFO: renamed from: a */
    public final void m12543a(InterfaceC16556a interfaceC16556a, InterfaceC16556a interfaceC16556a2, InterfaceC16567l interfaceC16567l, InterfaceC16556a interfaceC16556a3) {
        interfaceC16556a.getClass();
        interfaceC16556a2.getClass();
        interfaceC16567l.getClass();
        interfaceC16556a3.getClass();
        m12545b(interfaceC16556a, interfaceC16556a2, interfaceC16567l, interfaceC16556a3);
    }

    /* JADX INFO: renamed from: b */
    public final void m12545b(InterfaceC16556a interfaceC16556a, InterfaceC16556a interfaceC16556a2, InterfaceC16567l interfaceC16567l, InterfaceC16556a interfaceC16556a3) {
        AbstractC2763b.m11970b("链接: " + m12544b(), null, 1, null);
        this.f13534a = new OkHttpClient.Builder().connectTimeout(2000L, TimeUnit.MILLISECONDS).build();
        Request requestBuild = new Request.Builder().url(m12544b()).build();
        OkHttpClient okHttpClient = this.f13534a;
        if (okHttpClient != null) {
            AbstractC2763b.m11968a("准备发起链接", null, 1, null);
            this.f13535b = okHttpClient.newWebSocket(requestBuild, new c(this, interfaceC16556a, interfaceC16556a2, interfaceC16567l, interfaceC16556a3));
            okHttpClient.dispatcher().executorService().shutdown();
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.y0$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2816y0 m12546a() {
            return m12547b();
        }

        /* JADX INFO: renamed from: b */
        public final C2816y0 m12547b() {
            return (C2816y0) C2816y0.f13533d.getValue();
        }

        public a() {
        }
    }

    public C2816y0() {
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.y0$c */
    public final class c extends WebSocketListener {

        /* JADX INFO: renamed from: a */
        public final InterfaceC16556a f13538a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC16556a f13539b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC16567l f13540c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC16556a f13541d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C2816y0 f13542e;

        public c(C2816y0 c2816y0, InterfaceC16556a interfaceC16556a, InterfaceC16556a interfaceC16556a2, InterfaceC16567l interfaceC16567l, InterfaceC16556a interfaceC16556a3) {
            interfaceC16556a.getClass();
            interfaceC16556a2.getClass();
            interfaceC16567l.getClass();
            interfaceC16556a3.getClass();
            this.f13542e = c2816y0;
            this.f13538a = interfaceC16556a;
            this.f13539b = interfaceC16556a2;
            this.f13540c = interfaceC16567l;
            this.f13541d = interfaceC16556a3;
        }

        @Override // okhttp3.WebSocketListener
        public void onClosing(WebSocket webSocket, int i10, String str) {
            webSocket.getClass();
            str.getClass();
            super.onClosing(webSocket, i10, str);
            AbstractC2763b.m11970b("onClosing:code = " + i10 + ", reason = " + str, null, 1, null);
            this.f13538a.invoke();
        }

        @Override // okhttp3.WebSocketListener
        public void onFailure(WebSocket webSocket, Throwable th2, Response response) {
            webSocket.getClass();
            th2.getClass();
            super.onFailure(webSocket, th2, response);
            String message = th2.getMessage();
            if (message == null) {
                message = "";
            }
            String strMessage = response != null ? response.message() : null;
            AbstractC2763b.m11970b("onFailure = Throwable = " + message + SystemInfoUtil.COMMA + (strMessage != null ? strMessage : ""), null, 1, null);
            this.f13539b.invoke();
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, C18241o c18241o) {
            webSocket.getClass();
            c18241o.getClass();
            super.onMessage(webSocket, c18241o);
            AbstractC2763b.m11970b("onMessage:ByteString= " + c18241o, null, 1, null);
            this.f13540c.invoke(c18241o.toString());
        }

        @Override // okhttp3.WebSocketListener
        public void onOpen(WebSocket webSocket, Response response) {
            webSocket.getClass();
            response.getClass();
            super.onOpen(webSocket, response);
            AbstractC2763b.m11970b("onOpen: " + response.code() + ", " + response.message(), null, 1, null);
            this.f13541d.invoke();
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, String str) {
            webSocket.getClass();
            str.getClass();
            super.onMessage(webSocket, str);
            AbstractC2763b.m11970b("onMessage:text= " + str, null, 1, null);
            this.f13540c.invoke(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m12544b() {
        ProxyResult proxyResultM12300d = C2788k0.f13403b.m12301a().m12300d();
        return "ws://b.lizheng.design:85/?userId=" + (proxyResultM12300d != null ? proxyResultM12300d.getDeviceId() : null) + "&x-proxy-type=socket&x-proxy-ip=" + (proxyResultM12300d != null ? proxyResultM12300d.getFrpServerHost() : null) + "&x-proxy-port=" + (proxyResultM12300d != null ? proxyResultM12300d.getFrpRemotePort() : null);
    }
}
