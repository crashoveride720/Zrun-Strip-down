package com.umeng.analytics.pro;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.HashMap;

/* JADX INFO: renamed from: com.umeng.analytics.pro.az */
/* JADX INFO: loaded from: classes3.dex */
public class C11785az {

    /* JADX INFO: renamed from: a */
    public static Handler f66892a = null;

    /* JADX INFO: renamed from: b */
    public static final int f66893b = 101;

    /* JADX INFO: renamed from: c */
    private static HandlerThread f66894c = null;

    /* JADX INFO: renamed from: d */
    private static HashMap<Integer, a> f66895d = null;

    /* JADX INFO: renamed from: e */
    private static final int f66896e = 256;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.az$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo64632a(Object obj, int i10);
    }

    private C11785az() {
    }

    /* JADX INFO: renamed from: a */
    public static void m64627a(Context context, int i10, int i11, a aVar, Object obj, long j10) {
        if (context == null || aVar == null) {
            return;
        }
        if (f66895d == null) {
            f66895d = new HashMap<>();
        }
        Integer numValueOf = Integer.valueOf(i11 / 100);
        if (!f66895d.containsKey(numValueOf)) {
            f66895d.put(numValueOf, aVar);
        }
        if (f66894c == null || f66892a == null) {
            m64626a();
        }
        try {
            Handler handler = f66892a;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage();
                messageObtainMessage.what = i10;
                messageObtainMessage.arg1 = i11;
                messageObtainMessage.obj = obj;
                f66892a.sendMessageDelayed(messageObtainMessage, j10);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m64631b(Message message) {
        int i10 = message.arg1;
        Object obj = message.obj;
        Integer numValueOf = Integer.valueOf(i10 / 100);
        HashMap<Integer, a> map = f66895d;
        if (map == null) {
            return;
        }
        a aVar = map.containsKey(numValueOf) ? f66895d.get(numValueOf) : null;
        if (aVar != null) {
            aVar.mo64632a(obj, i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m64628a(Context context, int i10, a aVar, Object obj) {
        m64627a(context, 256, i10, aVar, obj, 0L);
    }

    /* JADX INFO: renamed from: a */
    public static void m64629a(Context context, int i10, a aVar, Object obj, long j10) {
        m64627a(context, 256, i10, aVar, obj, j10);
    }

    /* JADX INFO: renamed from: a */
    private static synchronized void m64626a() {
        try {
            if (f66894c == null) {
                HandlerThread handlerThread = new HandlerThread("ck_dispatch");
                f66894c = handlerThread;
                handlerThread.start();
                if (f66892a == null) {
                    f66892a = new Handler(f66894c.getLooper()) { // from class: com.umeng.analytics.pro.az.1
                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            if (message.what != 256) {
                                return;
                            }
                            C11785az.m64631b(message);
                        }
                    };
                }
            }
        } catch (Throwable unused) {
        }
    }
}
