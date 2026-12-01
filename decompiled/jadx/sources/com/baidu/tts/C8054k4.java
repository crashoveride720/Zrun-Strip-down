package com.baidu.tts;

import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import org.json.JSONArray;
import org.json.JSONObject;
import p614rp.C18241o;

/* JADX INFO: renamed from: com.baidu.tts.k4 */
/* JADX INFO: loaded from: classes3.dex */
public class C8054k4 extends WebSocketListener {

    /* JADX INFO: renamed from: o */
    public static ThreadPoolExecutor f38940o;

    /* JADX INFO: renamed from: p */
    public static volatile int f38941p;

    /* JADX INFO: renamed from: b */
    public C8060l4 f38943b;

    /* JADX INFO: renamed from: c */
    public b f38944c;

    /* JADX INFO: renamed from: f */
    public int f38947f;

    /* JADX INFO: renamed from: h */
    public volatile Timer f38949h;

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC8066m4 f38942a = null;

    /* JADX INFO: renamed from: d */
    public volatile int f38945d = 0;

    /* JADX INFO: renamed from: e */
    public ThreadFactoryC7983a3 f38946e = new ThreadFactoryC7983a3("bdsConnPt");

    /* JADX INFO: renamed from: g */
    public volatile boolean f38948g = true;

    /* JADX INFO: renamed from: i */
    public volatile TimerTask f38950i = new c();

    /* JADX INFO: renamed from: j */
    public JSONObject f38951j = new JSONObject();

    /* JADX INFO: renamed from: k */
    public JSONObject f38952k = new JSONObject();

    /* JADX INFO: renamed from: l */
    public volatile String f38953l = null;

    /* JADX INFO: renamed from: m */
    public volatile boolean f38954m = false;

    /* JADX INFO: renamed from: n */
    public volatile boolean f38955n = false;

    /* JADX INFO: renamed from: com.baidu.tts.k4$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public TtsError f38956a = null;

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TtsError ttsErrorM42860a;
            LoggerProxy.m42870d("ConnectPoint", "CloseTask +++ mState " + C8054k4.this.f38945d);
            if (C8054k4.this.f38945d != 2) {
                LoggerProxy.m42870d("ConnectPoint", "WsConnect stop needless, not opened.");
                return;
            }
            C8054k4.this.f38945d = 3;
            try {
                C8054k4.this.f38952k.put("connect_close", System.currentTimeMillis());
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            LoggerProxy.m42870d("ConnectPoint", "CloseTask +++ mWsClient " + C8054k4.this.f38942a);
            if (C8054k4.this.f38942a != null) {
                C8072n4 c8072n4 = (C8072n4) C8054k4.this.f38942a;
                c8072n4.getClass();
                LoggerProxy.m42870d("OkWsClient", "start disconnect.");
                if (c8072n4.f39042a == null) {
                    ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39326C);
                } else {
                    LoggerProxy.m42872i("OkWsClient", "disconnect websocket+++ .");
                    if (c8072n4.f39042a.close(1000, "Close")) {
                        LoggerProxy.m42872i("OkWsClient", "disconnect websocket---.");
                        ttsErrorM42860a = null;
                    } else {
                        LoggerProxy.m42872i("OkWsClient", "disconnect websocket failed---. ");
                        ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39326C);
                    }
                }
                this.f38956a = ttsErrorM42860a;
                LoggerProxy.m42870d("ConnectPoint", "CloseTask +++ mError " + this.f38956a);
                if (this.f38956a != null) {
                    LoggerProxy.m42870d("ConnectPoint", "WsConnect stop failed, force stop.");
                    C8054k4.this.f38942a = null;
                    C8054k4.this.f38945d = 0;
                }
            }
            LoggerProxy.m42870d("ConnectPoint", "CloseTask ---");
        }
    }

    /* JADX INFO: renamed from: com.baidu.tts.k4$b */
    public interface b {
    }

    /* JADX INFO: renamed from: com.baidu.tts.k4$c */
    public class c extends TimerTask {
        public c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            LoggerProxy.m42870d("ConnectPoint", "WsConnect, idle timeout.");
            C7997c3.m42859a().m42860a(EnumC8131x2.f39342K);
            ((C8084p4) C8054k4.this.f38944c).m43009a(null, new Throwable(), 0, null);
            C8054k4.this.m42976e();
        }
    }

    /* JADX INFO: renamed from: com.baidu.tts.k4$d */
    public class d implements Runnable {

        /* JADX INFO: renamed from: a */
        public String f38959a;

        /* JADX INFO: renamed from: b */
        public WebSocketListener f38960b;

        /* JADX INFO: renamed from: c */
        public TtsError f38961c = null;

        public d(String str, String str2, WebSocketListener webSocketListener) {
            this.f38959a = str;
            this.f38960b = webSocketListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            TtsError ttsErrorM42860a;
            LoggerProxy.m42870d("ConnectPoint", "OpenTask +++ mState " + C8054k4.this.f38945d);
            if (C8054k4.this.f38945d != 0) {
                LoggerProxy.m42870d("ConnectPoint", "WsConnect, open dropped, stop previous one first.");
                return;
            }
            LoggerProxy.m42870d("ConnectPoint", "WsConnect, start new one.");
            C8054k4.this.f38945d = 1;
            try {
                C8054k4.this.f38952k.put("connect_open", System.currentTimeMillis());
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            C8072n4 c8072n4 = new C8072n4(C8054k4.this.f38943b);
            this.f38959a = C8054k4.this.f38943b.m42989a();
            LoggerProxy.m42870d("ConnectPoint", "mConnParams mUrl = " + this.f38959a + ",url = " + C8054k4.this.f38943b.f38999a);
            if (C8054k4.this.f38943b.f38999a == null) {
                LoggerProxy.m42870d("ConnectPoint", "WsConnect, dns failed.");
                this.f38961c = C7997c3.m42859a().m42860a(EnumC8131x2.f39405u);
                C8054k4.this.f38945d = 0;
                return;
            }
            String str = this.f38959a + "?sn=" + C8054k4.this.f38953l;
            this.f38959a = str;
            String str2 = C8054k4.this.f38943b.f39002d;
            WebSocketListener webSocketListener = this.f38960b;
            LoggerProxy.m42870d("OkWsClient", "start connect.");
            c8072n4.f39044c = str;
            Request.Builder builder = new Request.Builder();
            builder.url(str);
            if (str2 != null) {
                builder.addHeader("Host", str2);
            }
            try {
                c8072n4.f39042a = C8072n4.f39041d.newWebSocket(builder.build(), webSocketListener);
                if (Thread.currentThread().isInterrupted()) {
                    LoggerProxy.m42870d("OkWsClient", "start cancel.");
                    WebSocket webSocket = c8072n4.f39042a;
                    if (webSocket != null) {
                        webSocket.cancel();
                    }
                }
                ttsErrorM42860a = null;
            } catch (IllegalArgumentException unused) {
                ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39322A);
            }
            this.f38961c = ttsErrorM42860a;
            LoggerProxy.m42870d("ConnectPoint", "request with url " + this.f38959a + " mHasConnectError " + C8054k4.this.f38955n + " mError " + this.f38961c);
            if (this.f38961c != null || C8054k4.this.f38955n) {
                C8054k4.this.f38945d = 0;
                if (this.f38961c != null) {
                    LoggerProxy.m42870d("ConnectPoint", "WsConnect, connection failed " + this.f38961c.getDetailMessage());
                }
            } else {
                LoggerProxy.m42870d("ConnectPoint", "WsConnect, connection ongoing.");
                C8054k4.this.f38942a = c8072n4;
            }
            LoggerProxy.m42870d("ConnectPoint", "OpenTask ---");
        }
    }

    /* JADX INFO: renamed from: com.baidu.tts.k4$e */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LoggerProxy.m42870d("ConnectPoint", "SendOpenTask +++");
            LoggerProxy.m42872i("ConnectPoint", "fake open event.");
            C8054k4 c8054k4 = C8054k4.this;
            ((C8084p4) c8054k4.f38944c).m43014c(c8054k4);
            LoggerProxy.m42870d("ConnectPoint", "SendOpenTask ---");
        }
    }

    public C8054k4(C8060l4 c8060l4, b bVar) {
        this.f38943b = null;
        this.f38944c = null;
        this.f38947f = 0;
        this.f38949h = null;
        int i10 = f38941p;
        f38941p = i10 + 1;
        this.f38947f = i10;
        this.f38949h = new Timer("CPT" + this.f38947f);
        LoggerProxy.m42870d("ConnectPoint", "CPT" + this.f38947f + " created.");
        this.f38943b = c8060l4;
        this.f38944c = bVar;
        if (f38940o == null) {
            f38940o = new ThreadPoolExecutor(1, 2, 60L, TimeUnit.SECONDS, new ArrayBlockingQueue(10), this.f38946e, new ThreadPoolExecutor.AbortPolicy());
        }
        try {
            this.f38951j.put("connect_point_start", System.currentTimeMillis());
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public TtsError m42969a() {
        LoggerProxy.m42870d("ConnectPoint", "attach.mState =  " + this.f38945d);
        if (this.f38945d != 2) {
            if (this.f38945d == 3) {
                LoggerProxy.m42870d("ConnectPoint", "previous connect is closing, please wait.");
                return C7997c3.m42859a().m42860a(EnumC8131x2.f39344L);
            }
            if (this.f38945d == 1) {
                return null;
            }
            this.f38953l = UUID.randomUUID().toString();
            m42972a(true);
            f38940o.execute(new d(this.f38943b.m42989a(), this.f38943b.f39002d, this));
            return null;
        }
        if (this.f38948g) {
            m42975d();
            this.f38948g = false;
            m42972a(true);
            f38940o.execute(new e());
            return null;
        }
        TtsError ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39344L);
        LoggerProxy.m42870d("ConnectPoint", "attach end " + ttsErrorM42860a.getDetailMessage());
        return ttsErrorM42860a;
    }

    /* JADX INFO: renamed from: b */
    public TtsError m42973b() {
        LoggerProxy.m42870d("ConnectPoint", "detach.mState = " + this.f38945d);
        if (this.f38948g) {
            LoggerProxy.m42870d("ConnectPoint", "already idle, no need detach.");
            return null;
        }
        this.f38948g = true;
        m42972a(false);
        if (this.f38945d == 2) {
            m42975d();
            LoggerProxy.m42870d("ConnectPoint", "enter in idle mode.");
            this.f38950i = new c();
            this.f38943b.getClass();
            LoggerProxy.m42870d("ConnectPoint", "WsConnect, in idle mode start timer CPT" + this.f38947f + " trigger after 60000");
            Timer timer = this.f38949h;
            TimerTask timerTask = this.f38950i;
            this.f38943b.getClass();
            timer.schedule(timerTask, 60000);
        }
        LoggerProxy.m42870d("ConnectPoint", "detach end.");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m42974c() {
        LoggerProxy.m42870d("ConnectPoint", "resetConnection ");
        m42975d();
        this.f38948g = false;
        this.f38942a = null;
        this.f38945d = 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m42975d() {
        LoggerProxy.m42870d("ConnectPoint", "resetMonitor ");
        if (this.f38950i != null) {
            this.f38950i.cancel();
            this.f38950i = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m42976e() {
        LoggerProxy.m42870d("ConnectPoint", "stopConnection = ");
        LoggerProxy.m42870d("ConnectPoint", "CPT" + this.f38947f + " cancel.");
        this.f38949h.cancel();
        f38940o.execute(new a());
    }

    @Override // okhttp3.WebSocketListener
    public void onClosed(WebSocket webSocket, int i10, String str) {
        super.onClosed(webSocket, i10, str);
        if (this.f38954m) {
            return;
        }
        LoggerProxy.m42870d("ConnectPoint", "WsConnect, onClosed");
        if (this.f38942a == null || webSocket != ((C8072n4) this.f38942a).f39042a) {
            return;
        }
        this.f38945d = 0;
        try {
            this.f38952k.put("connect_closed", System.currentTimeMillis());
            m42971a(this.f38952k);
            this.f38952k = new JSONObject();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        LoggerProxy.m42870d("ConnectPoint", "stop ws connection, details " + this.f38952k.toString());
        m42974c();
        C8084p4 c8084p4 = (C8084p4) this.f38944c;
        C8047j4 c8047j4M43012b = c8084p4.m43012b(this);
        LoggerProxy.m42870d("WsConnectionService", "onClosed code =" + i10 + " , reason = " + str + " cb = " + c8047j4M43012b);
        if (c8047j4M43012b != null) {
            c8084p4.m43011a(this);
        } else {
            c8084p4.f39089a = null;
        }
    }

    @Override // okhttp3.WebSocketListener
    public void onClosing(WebSocket webSocket, int i10, String str) {
        int i11;
        super.onClosing(webSocket, i10, str);
        LoggerProxy.m42870d("ConnectPoint", "WsConnect, onClosing code=, reason=" + str);
        if (this.f38954m) {
            return;
        }
        LoggerProxy.m42870d("ConnectPoint", "WsConnect, onClosing mWsClient=" + this.f38942a);
        if (this.f38942a == null || webSocket != ((C8072n4) this.f38942a).f39042a) {
            return;
        }
        LoggerProxy.m42870d("ConnectPoint", "WsConnect, onClosing ");
        C8084p4 c8084p4 = (C8084p4) this.f38944c;
        c8084p4.getClass();
        LoggerProxy.m42870d("WsConnectionService", "onClosing code= " + i10 + " reason =" + str);
        C8047j4 c8047j4M43012b = c8084p4.m43012b(this);
        if (c8047j4M43012b != null) {
            C8138y3 c8138y3 = c8047j4M43012b.f38923a;
            c8138y3.getClass();
            LoggerProxy.m42870d(C8138y3.f39467l, "Channel[" + c8138y3.f39473e + "], onClosing");
            if (!c8138y3.f39472d.f39432b.f39433a) {
                C8015f0.b bVar = (C8015f0.b) c8138y3.f39469a;
                synchronized (bVar.f38809p) {
                    LoggerProxy.m42870d(C8015f0.f38788d, "[onClosing]notify");
                    bVar.m42916a(EnumC8131x2.f39415z, null);
                    bVar.f38806m = true;
                    bVar.f38809p.notifyAll();
                }
            }
            c8138y3.f39476h.cancel();
            c8138y3.f39471c.cancel();
            i11 = 0;
        } else {
            i11 = -1;
        }
        LoggerProxy.m42870d("ConnectPoint", "WsConnect, onClosing ret= " + i11);
        if (i11 != 0) {
            m42976e();
        }
    }

    @Override // okhttp3.WebSocketListener
    public void onFailure(WebSocket webSocket, Throwable th2, Response response) {
        super.onFailure(webSocket, th2, response);
        LoggerProxy.m42870d("ConnectPoint", "WsConnect, onFailure " + th2.toString() + " mState " + this.f38945d);
        if (this.f38945d == 1) {
            this.f38955n = true;
        }
        LoggerProxy.m42870d("ConnectPoint", "CPT" + this.f38947f + " cancel.");
        this.f38949h.cancel();
        if (this.f38942a == null || webSocket != ((C8072n4) this.f38942a).f39042a) {
            LoggerProxy.m42870d("ConnectPoint", "WsConnect, mWsClient " + this.f38942a);
            return;
        }
        if (this.f38945d == 1 || this.f38945d == 3) {
            LoggerProxy.m42870d("ConnectPoint", "WsConnect, mState " + this.f38945d);
            this.f38945d = 0;
            this.f38942a = null;
        }
        try {
            this.f38952k.put("connect_failure", System.currentTimeMillis());
            m42971a(this.f38952k);
            this.f38952k = new JSONObject();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        m42974c();
        int iCode = response != null ? response.code() : 0;
        LoggerProxy.m42870d("ConnectPoint", "WsConnect, onFailure ");
        ((C8084p4) this.f38944c).m43009a(this, th2, iCode, null);
    }

    @Override // okhttp3.WebSocketListener
    public void onMessage(WebSocket webSocket, String str) {
        LoggerProxy.m42870d("ConnectPoint", "WsConnect, onMessage String");
        if (this.f38954m || this.f38942a == null || webSocket != ((C8072n4) this.f38942a).f39042a) {
            return;
        }
        ((C8084p4) this.f38944c).m43010a(this, str.getBytes(), true);
    }

    @Override // okhttp3.WebSocketListener
    public void onOpen(WebSocket webSocket, Response response) {
        String string;
        super.onOpen(webSocket, response);
        LoggerProxy.m42870d("ConnectPoint", "WsConnect, onOpen");
        if (this.f38954m) {
            LoggerProxy.m42870d("ConnectPoint", "WsConnect, onOpen but will stop.");
            return;
        }
        if (this.f38942a == null || webSocket != ((C8072n4) this.f38942a).f39042a) {
            if (this.f38942a == null) {
                string = "null";
            } else {
                StringBuilder sb2 = new StringBuilder("");
                sb2.append(!(webSocket == ((C8072n4) this.f38942a).f39042a));
                string = sb2.toString();
            }
            LoggerProxy.m42870d("ConnectPoint", "WsConnect, onOpen mWsClient ".concat(string));
            return;
        }
        if (Thread.currentThread().isInterrupted()) {
            LoggerProxy.m42870d("ConnectPoint", "isInterrupted");
            webSocket.close(100, "");
            m42974c();
            return;
        }
        LoggerProxy.m42870d("ConnectPoint", "onOpen mState " + this.f38945d);
        this.f38945d = 2;
        try {
            this.f38952k.put("connect_opened", System.currentTimeMillis());
            this.f38952k.put("conn_id", this.f38953l);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (((C8084p4) this.f38944c).m43014c(this) != -1) {
            this.f38948g = false;
            return;
        }
        this.f38943b.getClass();
        LoggerProxy.m42870d("ConnectPoint", "WsConnect, onOpen no user, directly to idle mode 60000");
        this.f38948g = true;
        m42975d();
        this.f38943b.getClass();
        LoggerProxy.m42870d("ConnectPoint", "WsConnect, onOpen start timer CPT" + this.f38947f + " trigger after 60000");
        this.f38950i = new c();
        Timer timer = this.f38949h;
        TimerTask timerTask = this.f38950i;
        this.f38943b.getClass();
        timer.schedule(timerTask, 60000);
    }

    @Override // okhttp3.WebSocketListener
    public void onMessage(WebSocket webSocket, C18241o c18241o) {
        LoggerProxy.m42870d("ConnectPoint", "WsConnect, onMessage bytes");
        if (this.f38954m || this.f38942a == null || webSocket != ((C8072n4) this.f38942a).f39042a) {
            return;
        }
        ((C8084p4) this.f38944c).m43010a(this, c18241o.mo88723K(), false);
    }

    /* JADX INFO: renamed from: a */
    public TtsError m42970a(byte[] bArr) {
        LoggerProxy.m42870d("ConnectPoint", "send data.");
        if (this.f38942a != null) {
            C8072n4 c8072n4 = (C8072n4) this.f38942a;
            c8072n4.getClass();
            LoggerProxy.m42870d("OkWsClient", "start send data.");
            if (c8072n4.f39042a == null) {
                return C7997c3.m42859a().m42860a(EnumC8131x2.f39324B);
            }
            LoggerProxy.m42872i("OkWsClient", "[sendData]param=" + bArr);
            if (bArr != null) {
                System.currentTimeMillis();
                if (!c8072n4.f39042a.send(C18241o.m88713y(bArr, 0, bArr.length))) {
                    TtsError ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39324B);
                    LoggerProxy.m42872i("OkWsClient", "send failed.");
                    return ttsErrorM42860a;
                }
            }
            LoggerProxy.m42872i("OkWsClient", "send ok.");
            return null;
        }
        return C7997c3.m42859a().m42860a(EnumC8131x2.f39346M);
    }

    /* JADX INFO: renamed from: a */
    public final void m42971a(JSONObject jSONObject) {
        try {
            if (!this.f38951j.has("connects")) {
                this.f38951j.put("connects", new JSONArray());
            }
            this.f38951j.getJSONArray("connects").put(jSONObject);
            LoggerProxy.m42870d("ConnectPoint", "WsConnect, detail " + jSONObject.toString());
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m42972a(boolean z10) {
        LoggerProxy.m42870d("ConnectPoint", "updateUsageInfo .attachOrDetach " + z10);
        try {
            if (!this.f38951j.has("usage")) {
                this.f38951j.put("usage", new JSONArray());
            }
            JSONArray jSONArray = this.f38951j.getJSONArray("usage");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event", z10 ? "attach" : "detach");
            jSONObject.put("tm", System.currentTimeMillis());
            jSONObject.put("conn_id", this.f38953l);
            jSONArray.put(jSONObject);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
