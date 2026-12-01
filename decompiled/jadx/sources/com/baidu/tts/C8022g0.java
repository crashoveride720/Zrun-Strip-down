package com.baidu.tts;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.tts.tools.Utility;
import java.net.URL;

/* JADX INFO: renamed from: com.baidu.tts.g0 */
/* JADX INFO: loaded from: classes3.dex */
public class C8022g0 implements Handler.Callback {

    /* JADX INFO: renamed from: e */
    public static final String f38826e = "g0";

    /* JADX INFO: renamed from: f */
    public static String f38827f = null;

    /* JADX INFO: renamed from: g */
    public static String f38828g = null;

    /* JADX INFO: renamed from: h */
    public static boolean f38829h = false;

    /* JADX INFO: renamed from: a */
    public HandlerThread f38830a;

    /* JADX INFO: renamed from: b */
    public Handler f38831b;

    /* JADX INFO: renamed from: c */
    public Runnable f38832c;

    /* JADX INFO: renamed from: d */
    public int f38833d = 3000;

    /* JADX INFO: renamed from: com.baidu.tts.g0$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = C8022g0.f38827f;
            String str2 = C8022g0.f38828g;
            if (str2 == null || str2.isEmpty()) {
                str2 = "wss://tts.baidu.com/ws/sdktts";
            }
            String strReplace = str2.replace("ws", SpeechSynthesizer.REQUEST_PROTOCOL_HTTP);
            C7998c4 c7998c4M42861a = C7998c4.m42861a();
            c7998c4M42861a.f38569a = str;
            String strM42862a = null;
            try {
                String host = new URL(strReplace).getHost();
                Utility.getNetType(Utility.getContext());
                strM42862a = c7998c4M42861a.m42862a(host);
                String strReplace2 = !strM42862a.isEmpty() ? strReplace.replace(host, strM42862a) : "";
                if (TextUtils.isEmpty(strReplace2) || strReplace == null) {
                    LoggerProxy.m42870d(C8022g0.f38826e, "getDNSIP: IP" + strReplace2);
                } else {
                    LoggerProxy.m42870d(C8022g0.f38826e, "getDNSIP: newUrl:" + strReplace + ", ipUrl:" + strReplace2);
                    C7998c4.m42861a().m42865a(strReplace, strReplace2);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            boolean zIsEmpty = TextUtils.isEmpty(strM42862a);
            C8022g0 c8022g0 = C8022g0.this;
            if (zIsEmpty) {
                c8022g0.f38833d = 3000;
            } else {
                c8022g0.f38833d = 240000;
            }
            C8022g0 c8022g1 = C8022g0.this;
            c8022g1.f38831b.postDelayed(c8022g1.f38832c, c8022g1.f38833d);
        }
    }

    /* JADX INFO: renamed from: com.baidu.tts.g0$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final C8022g0 f38835a = new C8022g0();
    }

    public C8022g0() {
        this.f38832c = null;
        HandlerThread handlerThread = new HandlerThread("HandlerThread");
        this.f38830a = handlerThread;
        handlerThread.start();
        this.f38831b = new Handler(this.f38830a.getLooper(), this);
        f38829h = false;
        this.f38832c = new a();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        return true;
    }
}
