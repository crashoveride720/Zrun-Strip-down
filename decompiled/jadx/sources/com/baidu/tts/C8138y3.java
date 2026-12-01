package com.baidu.tts;

import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.emstatistics.TtsStatsUploadBag;
import java.lang.ref.WeakReference;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ExecutionException;
import javax.net.ssl.SSLException;

/* JADX INFO: renamed from: com.baidu.tts.y3 */
/* JADX INFO: loaded from: classes3.dex */
public class C8138y3 {

    /* JADX INFO: renamed from: l */
    public static final String f39467l = "y3";

    /* JADX INFO: renamed from: m */
    public static volatile int f39468m;

    /* JADX INFO: renamed from: a */
    public InterfaceC8144z3 f39469a;

    /* JADX INFO: renamed from: d */
    public C8132x3 f39472d;

    /* JADX INFO: renamed from: e */
    public int f39473e;

    /* JADX INFO: renamed from: h */
    public volatile TimerTask f39476h;

    /* JADX INFO: renamed from: j */
    public String f39478j;

    /* JADX INFO: renamed from: b */
    public C8047j4 f39470b = null;

    /* JADX INFO: renamed from: c */
    public Timer f39471c = new Timer();

    /* JADX INFO: renamed from: f */
    public volatile boolean f39474f = false;

    /* JADX INFO: renamed from: g */
    public int f39475g = 0;

    /* JADX INFO: renamed from: i */
    public volatile long f39477i = 0;

    /* JADX INFO: renamed from: k */
    public volatile boolean f39479k = false;

    /* JADX INFO: renamed from: com.baidu.tts.y3$a */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            long jCurrentTimeMillis = System.currentTimeMillis() - C8138y3.this.f39477i;
            LoggerProxy.m42872i(C8138y3.f39467l, "Channel[" + C8138y3.this.f39473e + "], connect timeout, cost " + jCurrentTimeMillis + "ms");
            C8138y3.this.m43057a(new SocketTimeoutException("MonitorResponseTimeout"), 0);
            cancel();
        }
    }

    /* JADX INFO: renamed from: com.baidu.tts.y3$b */
    public class b extends TimerTask {
        public b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            LoggerProxy.m42872i(C8138y3.f39467l, "Channel[" + C8138y3.this.f39473e + "], read timeout.");
            C8138y3.this.m43057a(new SocketTimeoutException("ReadTimeout"), 0);
            cancel();
        }
    }

    public C8138y3(InterfaceC8144z3 interfaceC8144z3, String str) {
        this.f39472d = null;
        this.f39473e = 0;
        this.f39476h = null;
        this.f39469a = interfaceC8144z3;
        this.f39473e = m43054a();
        this.f39476h = new a();
        this.f39472d = new C8132x3(this.f39469a);
        this.f39478j = str;
    }

    /* JADX INFO: renamed from: a */
    public void m43057a(Throwable th2, int i10) {
        C8138y3 c8138y3;
        LoggerProxy.m42870d(f39467l, "Channel[" + this.f39473e + "], onError = " + th2 + "code= " + i10 + " mConnected = " + this.f39474f);
        C8047j4 c8047j4 = this.f39470b;
        c8047j4.getClass();
        String str = C8047j4.f38922h;
        StringBuilder sb2 = new StringBuilder("bridge[");
        sb2.append(c8047j4.f38926d);
        sb2.append("] need no more data.");
        LoggerProxy.m42870d(str, sb2.toString());
        c8047j4.f38929g = false;
        C8015f0.b bVar = (C8015f0.b) this.f39469a;
        bVar.getClass();
        String str2 = C8015f0.f38788d;
        LoggerProxy.m42872i(str2, "onError " + th2.toString());
        C8139y4 c8139y4 = bVar.f38794a;
        C8047j4 c8047j5 = bVar.f38796c.f39470b;
        c8139y4.m43059a("url", c8047j5 != null ? c8047j5.f38927e : null);
        if (bVar.f38805l != 0) {
            bVar.f38794a.m43059a(TtsStatsUploadBag.KEY_HTTP_STATUS_CODE, Integer.valueOf(i10));
            bVar.f38805l = i10;
        }
        if (!(th2 instanceof ExecutionException)) {
            if (th2 instanceof SocketTimeoutException) {
                LoggerProxy.m42870d(str2, "receive exception");
                bVar.m42916a(EnumC8131x2.f39399r, th2);
                if (th2.toString().indexOf("MonitorResponseTimeout") != -1) {
                    LoggerProxy.m42870d(str2, "The timer is forced to shutdown");
                    C8138y3 c8138y4 = bVar.f38796c;
                    if (c8138y4 != null) {
                        c8138y4.m43055a(true);
                        ((C8015f0.b) c8138y4.f39469a).m42919b();
                    }
                }
            } else if (th2 instanceof UnknownHostException) {
                bVar.m42916a(EnumC8131x2.f39405u, th2);
            } else if (th2 instanceof SSLException) {
                bVar.m42916a(EnumC8131x2.f39407v, th2);
            } else if (th2 instanceof ConnectException) {
                bVar.m42916a(EnumC8131x2.f39409w, th2);
            } else if (th2 instanceof SocketException) {
                LoggerProxy.m42870d(str2, "SocketException");
                th2.printStackTrace();
                if (!bVar.f38802i) {
                    if (!bVar.f38803j || (c8138y3 = bVar.f38796c) == null) {
                        bVar.m42916a(EnumC8131x2.f39411x, th2);
                        int iIndexOf = th2.toString().indexOf("Socket closed");
                        int iIndexOf2 = th2.toString().indexOf("Socket is closed");
                        if (iIndexOf != -1 || iIndexOf2 != -1) {
                            bVar.m42920c();
                        }
                    } else {
                        c8138y3.m43055a(false);
                        bVar.f38803j = false;
                    }
                }
            } else {
                bVar.m42916a(EnumC8131x2.f39338I, th2);
            }
            this.f39476h.cancel();
            this.f39471c.cancel();
        }
        th2.printStackTrace();
        bVar.m42916a(EnumC8131x2.f39397q, th2.getCause());
        bVar.m42920c();
        this.f39476h.cancel();
        this.f39471c.cancel();
    }

    /* JADX INFO: renamed from: a */
    public TtsError m43055a(boolean z10) {
        TtsError ttsErrorM42860a;
        String str = f39467l;
        LoggerProxy.m42870d(str, "Channel[" + this.f39473e + "], will close");
        if (this.f39474f && z10) {
            this.f39470b.m42966a(this.f39472d.m43047a(14, this.f39473e, new byte[0]));
        }
        this.f39479k = true;
        C8047j4 c8047j4 = this.f39470b;
        c8047j4.getClass();
        C8084p4 c8084p4M43008a = C8084p4.m43008a();
        WeakReference<C8047j4> weakReference = c8047j4.f38924b;
        c8084p4M43008a.getClass();
        LoggerProxy.m42870d("WsConnectionService", "detachConnection ");
        C8047j4 c8047j4M43012b = c8084p4M43008a.m43012b(c8084p4M43008a.f39089a);
        synchronized (c8084p4M43008a) {
            try {
                if (c8047j4M43012b == weakReference.get()) {
                    c8084p4M43008a.f39089a.m42973b();
                    c8084p4M43008a.f39090b.remove(c8084p4M43008a.f39089a);
                    StringBuilder sb2 = new StringBuilder("bridge ");
                    c8047j4M43012b.getClass();
                    sb2.append("idx " + c8047j4M43012b.f38926d + ", sn " + c8047j4M43012b.f38928f);
                    sb2.append("detached.");
                    LoggerProxy.m42870d("WsConnectionService", sb2.toString());
                    ttsErrorM42860a = null;
                } else {
                    ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39344L);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f39476h.cancel();
        this.f39471c.cancel();
        LoggerProxy.m42870d(str, "Channel[" + this.f39473e + "], closed");
        return ttsErrorM42860a;
    }

    /* JADX INFO: renamed from: a */
    public final int m43054a() {
        int i10;
        synchronized (C8138y3.class) {
            int i11 = f39468m;
            f39468m++;
            f39468m %= 15;
            i10 = i11 + 1;
        }
        return i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m43056a(int i10) {
        this.f39476h.cancel();
        if (this.f39479k) {
            return;
        }
        this.f39476h = new b();
        if (this.f39476h != null) {
            try {
                LoggerProxy.m42870d(f39467l, "Channel[" + this.f39473e + "], new timer after " + i10);
                this.f39471c.schedule(this.f39476h, (long) i10);
            } catch (IllegalStateException e10) {
                e10.printStackTrace();
            }
        }
    }
}
