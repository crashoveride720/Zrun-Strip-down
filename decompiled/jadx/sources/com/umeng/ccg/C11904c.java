package com.umeng.ccg;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.HashMap;

/* JADX INFO: renamed from: com.umeng.ccg.c */
/* JADX INFO: loaded from: classes3.dex */
public class C11904c {

    /* JADX INFO: renamed from: a */
    public static Handler f67849a = null;

    /* JADX INFO: renamed from: b */
    public static final int f67850b = 101;

    /* JADX INFO: renamed from: c */
    public static final int f67851c = 102;

    /* JADX INFO: renamed from: d */
    public static final int f67852d = 103;

    /* JADX INFO: renamed from: e */
    public static final int f67853e = 104;

    /* JADX INFO: renamed from: f */
    public static final int f67854f = 105;

    /* JADX INFO: renamed from: g */
    public static final int f67855g = 106;

    /* JADX INFO: renamed from: h */
    public static final int f67856h = 107;

    /* JADX INFO: renamed from: i */
    public static final int f67857i = 0;

    /* JADX INFO: renamed from: j */
    public static final int f67858j = 1;

    /* JADX INFO: renamed from: k */
    public static final int f67859k = 2;

    /* JADX INFO: renamed from: l */
    public static final int f67860l = 201;

    /* JADX INFO: renamed from: m */
    public static final int f67861m = 202;

    /* JADX INFO: renamed from: n */
    public static final int f67862n = 203;

    /* JADX INFO: renamed from: o */
    public static final int f67863o = 204;

    /* JADX INFO: renamed from: p */
    public static final int f67864p = 301;

    /* JADX INFO: renamed from: q */
    public static final int f67865q = 302;

    /* JADX INFO: renamed from: r */
    public static final int f67866r = 303;

    /* JADX INFO: renamed from: s */
    public static final int f67867s = 304;

    /* JADX INFO: renamed from: t */
    public static final int f67868t = 305;

    /* JADX INFO: renamed from: u */
    private static HandlerThread f67869u = null;

    /* JADX INFO: renamed from: v */
    private static HashMap<Integer, a> f67870v = null;

    /* JADX INFO: renamed from: w */
    private static final int f67871w = 256;

    /* JADX INFO: renamed from: com.umeng.ccg.c$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo65285a(Object obj, int i10);
    }

    private C11904c() {
    }

    /* JADX INFO: renamed from: a */
    public static void m65280a(Context context, int i10, int i11, a aVar, Object obj, long j10) {
        if (context == null || aVar == null) {
            return;
        }
        if (f67870v == null) {
            f67870v = new HashMap<>();
        }
        Integer numValueOf = Integer.valueOf(i11 / 100);
        if (!f67870v.containsKey(numValueOf)) {
            f67870v.put(numValueOf, aVar);
        }
        if (f67869u == null || f67849a == null) {
            m65279a();
        }
        try {
            Handler handler = f67849a;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage();
                messageObtainMessage.what = i10;
                messageObtainMessage.arg1 = i11;
                messageObtainMessage.obj = obj;
                f67849a.sendMessageDelayed(messageObtainMessage, j10);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m65284b(Message message) {
        int i10 = message.arg1;
        Object obj = message.obj;
        Integer numValueOf = Integer.valueOf(i10 / 100);
        HashMap<Integer, a> map = f67870v;
        if (map == null) {
            return;
        }
        a aVar = map.containsKey(numValueOf) ? f67870v.get(numValueOf) : null;
        if (aVar != null) {
            aVar.mo65285a(obj, i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m65281a(Context context, int i10, a aVar, Object obj) {
        m65280a(context, 256, i10, aVar, obj, 0L);
    }

    /* JADX INFO: renamed from: a */
    public static void m65282a(Context context, int i10, a aVar, Object obj, long j10) {
        m65280a(context, 256, i10, aVar, obj, j10);
    }

    /* JADX INFO: renamed from: a */
    private static synchronized void m65279a() {
        try {
            if (f67869u == null) {
                HandlerThread handlerThread = new HandlerThread("ccg_dispatch");
                f67869u = handlerThread;
                handlerThread.start();
                if (f67849a == null) {
                    f67849a = new Handler(f67869u.getLooper()) { // from class: com.umeng.ccg.c.1
                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            if (message.what != 256) {
                                return;
                            }
                            C11904c.m65284b(message);
                        }
                    };
                }
            }
        } catch (Throwable unused) {
        }
    }
}
