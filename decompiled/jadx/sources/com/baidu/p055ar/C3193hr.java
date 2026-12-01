package com.baidu.p055ar;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.baidu.p055ar.record.EncoderParams;

/* JADX INFO: renamed from: com.baidu.ar.hr */
/* JADX INFO: loaded from: classes.dex */
public class C3193hr {
    private static final String TAG = "hr";

    /* JADX INFO: renamed from: wF */
    private volatile boolean f15139wF = false;

    /* JADX INFO: renamed from: wS */
    private C3197hv f15140wS;

    /* JADX INFO: renamed from: xn */
    private HandlerThread f15141xn;

    /* JADX INFO: renamed from: xo */
    private Handler f15142xo;

    /* JADX INFO: renamed from: xp */
    private C3199hx f15143xp;

    /* JADX INFO: renamed from: com.baidu.ar.hr$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1001:
                    C3193hr.this.m14043a((EncoderParams) message.obj);
                    break;
                case 1002:
                    C3193hr.this.m14050fy();
                    break;
                case 1003:
                    C3193hr.this.m14051k((((long) message.arg1) << 32) | (((long) message.arg2) & 4294967295L));
                    break;
                case 1004:
                    C3193hr.this.m14048fC();
                    break;
                case 1005:
                    C3193hr.this.m14049fD();
                    break;
                case 1006:
                    C3193hr.this.m14046cb();
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m14042a(C3197hv c3197hv, InterfaceC3196hu interfaceC3196hu) {
        HandlerThread handlerThread = new HandlerThread("VideoRecorderThread");
        this.f15141xn = handlerThread;
        handlerThread.start();
        this.f15142xo = new a(this.f15141xn.getLooper());
        C3199hx c3199hx = new C3199hx();
        this.f15143xp = c3199hx;
        c3199hx.mo14056a(interfaceC3196hu);
        this.f15140wS = c3197hv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cb */
    public void m14046cb() {
        Handler handler = this.f15142xo;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f15142xo = null;
        }
        HandlerThread handlerThread = this.f15141xn;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f15141xn = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fC */
    public void m14048fC() {
        this.f15143xp.mo14055N(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fD */
    public void m14049fD() {
        this.f15143xp.mo14061fG();
        this.f15143xp.mo14060fF();
        this.f15143xp = null;
        this.f15140wS = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fy */
    public void m14050fy() {
        this.f15143xp.mo14062fH();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m14051k(long j10) {
        this.f15143xp.mo14055N(false);
    }

    /* JADX INFO: renamed from: fx */
    public void m14053fx() {
        Handler handler = this.f15142xo;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            Handler handler2 = this.f15142xo;
            handler2.sendMessage(handler2.obtainMessage(1005));
            Handler handler3 = this.f15142xo;
            handler3.sendMessage(handler3.obtainMessage(1006));
        }
    }

    public boolean isRunning() {
        HandlerThread handlerThread = this.f15141xn;
        return handlerThread != null && handlerThread.isAlive();
    }

    /* JADX INFO: renamed from: j */
    public void m14054j(long j10) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) j10;
        if (this.f15142xo == null || !this.f15139wF) {
            return;
        }
        Handler handler = this.f15142xo;
        handler.sendMessage(handler.obtainMessage(1003, i10, i11));
    }

    public void startRecording() {
        Handler handler = this.f15142xo;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(1002));
        }
    }

    public void stopRecording() {
        if (this.f15142xo == null || !this.f15139wF) {
            return;
        }
        this.f15139wF = false;
        Handler handler = this.f15142xo;
        handler.sendMessage(handler.obtainMessage(1004));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m14043a(EncoderParams encoderParams) {
        this.f15143xp.m14078a(encoderParams, this.f15140wS);
    }

    /* JADX INFO: renamed from: a */
    public boolean m14052a(EncoderParams encoderParams, C3197hv c3197hv, InterfaceC3196hu interfaceC3196hu) {
        if (isRunning()) {
            C3264kf.m14458b(TAG, "setupRecorder error! As last video recorder thread is alive!");
            return false;
        }
        m14042a(c3197hv, interfaceC3196hu);
        Handler handler = this.f15142xo;
        handler.sendMessage(handler.obtainMessage(1001, encoderParams));
        this.f15139wF = true;
        return true;
    }
}
