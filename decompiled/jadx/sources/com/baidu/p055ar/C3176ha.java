package com.baidu.p055ar;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.baidu.p055ar.recg.RecognitionResult;

/* JADX INFO: renamed from: com.baidu.ar.ha */
/* JADX INFO: loaded from: classes.dex */
public class C3176ha {
    private static final String TAG = "ha";

    /* JADX INFO: renamed from: vM */
    private static volatile C3176ha f15057vM;

    /* JADX INFO: renamed from: vI */
    private C3170gv f15058vI = C3170gv.m13902eQ();

    /* JADX INFO: renamed from: vJ */
    private InterfaceC3174gz f15059vJ;

    /* JADX INFO: renamed from: vK */
    private HandlerThread f15060vK;

    /* JADX INFO: renamed from: vL */
    private Handler f15061vL;

    /* JADX INFO: renamed from: com.baidu.ar.ha$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1001:
                    C3176ha.this.m13911a((C3180he) message.obj);
                    break;
                case 1002:
                    C3176ha.this.m13912b((C3178hc) message.obj);
                    break;
                case 1003:
                    C3176ha.this.m13907U();
                    break;
            }
            super.handleMessage(message);
        }
    }

    private C3176ha() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public void m13907U() {
        C3170gv c3170gv = this.f15058vI;
        boolean zRelease = c3170gv != null ? c3170gv.release() : false;
        C3264kf.m14459c(TAG, "handleRelease result = " + zRelease);
        InterfaceC3174gz interfaceC3174gz = this.f15059vJ;
        if (interfaceC3174gz != null) {
            interfaceC3174gz.onRelease(zRelease);
            this.f15059vJ = null;
        }
        HandlerThread handlerThread = this.f15060vK;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f15060vK = null;
        }
        this.f15061vL = null;
        releaseInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m13911a(C3180he c3180he) {
        boolean zInit = this.f15058vI.init(c3180he.m13932eV());
        C3264kf.m14459c(TAG, "handleSetup result = " + zInit);
        InterfaceC3174gz interfaceC3174gz = this.f15059vJ;
        if (interfaceC3174gz != null) {
            interfaceC3174gz.onSetup(zInit);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m13912b(C3178hc c3178hc) {
        C3179hd c3179hd;
        C3170gv c3170gv = this.f15058vI;
        if (c3170gv == null || c3178hc == null) {
            c3179hd = null;
        } else {
            RecognitionResult recognitionResultM13903a = c3170gv.m13903a(c3178hc.getData(), c3178hc.getWidth(), c3178hc.getHeight());
            c3179hd = new C3179hd(c3178hc.getTimestamp());
            c3179hd.setFileName(recognitionResultM13903a.fileName);
            c3179hd.m13927D(recognitionResultM13903a.errCode == 1);
            c3179hd.m13926C(recognitionResultM13903a.errCode == 1);
            c3179hd.m13928f(recognitionResultM13903a.time);
            c3179hd.setTimestamp(c3178hc.getTimestamp());
        }
        InterfaceC3174gz interfaceC3174gz = this.f15059vJ;
        if (interfaceC3174gz == null || c3179hd == null) {
            return;
        }
        interfaceC3174gz.mo13906a(c3179hd);
    }

    /* JADX INFO: renamed from: eS */
    public static synchronized C3176ha m13913eS() {
        try {
            if (f15057vM == null) {
                f15057vM = new C3176ha();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f15057vM;
    }

    /* JADX INFO: renamed from: eT */
    private void m13914eT() {
        HandlerThread handlerThread = new HandlerThread(TAG);
        this.f15060vK = handlerThread;
        handlerThread.start();
        this.f15061vL = new a(this.f15060vK.getLooper());
    }

    private static void releaseInstance() {
        f15057vM = null;
    }

    public void release() {
        Handler handler = this.f15061vL;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(1003));
        } else {
            C3264kf.m14458b(TAG, "track mRecgHandler is NULLLL!!!");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m13915a(C3178hc c3178hc) {
        Handler handler = this.f15061vL;
        if (handler == null) {
            C3264kf.m14458b(TAG, "track mRecgHandler is NULLLL!!!");
            return;
        }
        handler.removeMessages(1002);
        Handler handler2 = this.f15061vL;
        handler2.sendMessage(handler2.obtainMessage(1002, c3178hc));
    }

    /* JADX INFO: renamed from: a */
    public void m13916a(C3180he c3180he, InterfaceC3174gz interfaceC3174gz) {
        if (c3180he == null) {
            C3264kf.m14458b(TAG, "setup RecgParams is NULLLL!!!");
            return;
        }
        this.f15059vJ = interfaceC3174gz;
        m13914eT();
        Handler handler = this.f15061vL;
        handler.sendMessage(handler.obtainMessage(1001, c3180he));
    }
}
