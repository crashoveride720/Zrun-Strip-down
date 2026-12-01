package com.baidu.p055ar;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.baidu.p055ar.record.EncoderParams;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.baidu.ar.hq */
/* JADX INFO: loaded from: classes.dex */
public class C3192hq {
    private static final String TAG = "hq";

    /* JADX INFO: renamed from: wF */
    private volatile boolean f15129wF = false;

    /* JADX INFO: renamed from: wS */
    private C3197hv f15130wS;

    /* JADX INFO: renamed from: xg */
    private HandlerThread f15131xg;

    /* JADX INFO: renamed from: xh */
    private Handler f15132xh;

    /* JADX INFO: renamed from: xi */
    private C3194hs f15133xi;

    /* JADX INFO: renamed from: com.baidu.ar.hq$a */
    public class a {

        /* JADX INFO: renamed from: xj */
        ByteBuffer f15134xj;

        /* JADX INFO: renamed from: xk */
        int f15135xk;

        /* JADX INFO: renamed from: xl */
        long f15136xl;

        public a(ByteBuffer byteBuffer, int i10, long j10) {
            this.f15134xj = byteBuffer;
            this.f15135xk = i10;
            this.f15136xl = j10;
        }
    }

    /* JADX INFO: renamed from: com.baidu.ar.hq$b */
    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1001:
                    C3192hq.this.m14027a((EncoderParams) message.obj);
                    break;
                case 1002:
                    C3192hq.this.m14034fy();
                    break;
                case 1003:
                    a aVar = (a) message.obj;
                    C3192hq.this.m14029b(aVar.f15134xj, aVar.f15135xk, aVar.f15136xl);
                    break;
                case 1004:
                    C3192hq.this.m14035fz();
                    break;
                case 1005:
                    C3192hq.this.m14032fA();
                    break;
                case 1006:
                    C3192hq.this.m14033fB();
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m14026a(C3197hv c3197hv, InterfaceC3196hu interfaceC3196hu) {
        HandlerThread handlerThread = new HandlerThread("AudioRecorderThread");
        this.f15131xg = handlerThread;
        handlerThread.start();
        this.f15132xh = new b(this.f15131xg.getLooper());
        C3194hs c3194hs = new C3194hs();
        this.f15133xi = c3194hs;
        this.f15130wS = c3197hv;
        c3194hs.mo14056a(interfaceC3196hu);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m14029b(ByteBuffer byteBuffer, int i10, long j10) {
        this.f15133xi.mo14058a(false, byteBuffer, i10, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fA */
    public void m14032fA() {
        this.f15133xi.mo14061fG();
        this.f15133xi.mo14060fF();
        this.f15133xi = null;
        this.f15130wS = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fB */
    public void m14033fB() {
        Handler handler = this.f15132xh;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f15132xh = null;
        }
        HandlerThread handlerThread = this.f15131xg;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f15131xg = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fy */
    public void m14034fy() {
        this.f15133xi.mo14062fH();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fz */
    public void m14035fz() {
        this.f15133xi.mo14058a(true, (ByteBuffer) null, 0, 0L);
    }

    /* JADX INFO: renamed from: fx */
    public void m14038fx() {
        Handler handler = this.f15132xh;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            Handler handler2 = this.f15132xh;
            handler2.sendMessage(handler2.obtainMessage(1005));
            Handler handler3 = this.f15132xh;
            handler3.sendMessage(handler3.obtainMessage(1006));
        }
    }

    public boolean isRunning() {
        HandlerThread handlerThread = this.f15131xg;
        return handlerThread != null && handlerThread.isAlive();
    }

    public void startRecording() {
        Handler handler = this.f15132xh;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(1002));
        }
    }

    public void stopRecording() {
        if (this.f15132xh == null || !this.f15129wF) {
            return;
        }
        this.f15129wF = false;
        Handler handler = this.f15132xh;
        handler.sendMessage(handler.obtainMessage(1004));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m14027a(EncoderParams encoderParams) {
        this.f15133xi.m14057a(encoderParams, this.f15130wS);
    }

    /* JADX INFO: renamed from: a */
    public void m14036a(ByteBuffer byteBuffer, int i10, long j10) {
        if (byteBuffer == null || i10 <= 0) {
            return;
        }
        a aVar = new a(byteBuffer, i10, j10);
        if (this.f15132xh == null || !this.f15129wF) {
            return;
        }
        Handler handler = this.f15132xh;
        handler.sendMessage(handler.obtainMessage(1003, aVar));
    }

    /* JADX INFO: renamed from: a */
    public boolean m14037a(EncoderParams encoderParams, C3197hv c3197hv, InterfaceC3196hu interfaceC3196hu) {
        if (isRunning()) {
            C3264kf.m14458b(TAG, "setupRecorder error! As last audio recorder thread is alive!");
            return false;
        }
        m14026a(c3197hv, interfaceC3196hu);
        Handler handler = this.f15132xh;
        handler.sendMessage(handler.obtainMessage(1001, encoderParams));
        this.f15129wF = true;
        return true;
    }
}
