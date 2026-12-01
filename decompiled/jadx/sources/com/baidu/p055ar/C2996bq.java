package com.baidu.p055ar;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.baidu.p055ar.audio.AudioParams;
import com.baidu.p055ar.audio.VolumeListener;

/* JADX INFO: renamed from: com.baidu.ar.bq */
/* JADX INFO: loaded from: classes.dex */
public class C2996bq {
    private static final String TAG = "bq";

    /* JADX INFO: renamed from: kH */
    private static volatile C2996bq f14327kH;

    /* JADX INFO: renamed from: kE */
    private C2997br f14328kE;

    /* JADX INFO: renamed from: kF */
    private HandlerThread f14329kF;

    /* JADX INFO: renamed from: kG */
    private Handler f14330kG;

    /* JADX INFO: renamed from: com.baidu.ar.bq$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1001:
                    C2996bq.this.m13182a((AudioParams) message.obj);
                    break;
                case 1002:
                    C2996bq.this.m13188bY();
                    break;
                case 1003:
                    C2996bq.this.m13189bZ();
                    break;
                case 1004:
                    C2996bq.this.m13191ca();
                    break;
                case 1005:
                    C2996bq.this.m13192cb();
                    break;
            }
        }
    }

    private C2996bq() {
    }

    /* JADX INFO: renamed from: bT */
    public static C2996bq m13186bT() {
        if (f14327kH == null) {
            synchronized (C2996bq.class) {
                try {
                    if (f14327kH == null) {
                        f14327kH = new C2996bq();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f14327kH;
    }

    /* JADX INFO: renamed from: bU */
    private void m13187bU() {
        HandlerThread handlerThread = new HandlerThread("AudioHandlerThread");
        this.f14329kF = handlerThread;
        handlerThread.start();
        this.f14330kG = new a(this.f14329kF.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bY */
    public void m13188bY() {
        C2997br c2997br = this.f14328kE;
        if (c2997br != null) {
            c2997br.m13206cc();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bZ */
    public void m13189bZ() {
        C2997br c2997br = this.f14328kE;
        if (c2997br != null) {
            c2997br.m13207cd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ca */
    public void m13191ca() {
        C2997br c2997br = this.f14328kE;
        if (c2997br != null) {
            c2997br.m13208ce();
        }
        this.f14328kE = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cb */
    public void m13192cb() {
        releaseInstance();
        Handler handler = this.f14330kG;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f14330kG = null;
        }
        HandlerThread handlerThread = this.f14329kF;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f14329kF = null;
        }
    }

    private static void releaseInstance() {
        f14327kH = null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m13194a(AudioParams audioParams, InterfaceC2995bp interfaceC2995bp) {
        if (isRunning()) {
            C3264kf.m14458b(TAG, "setupAudio error! As last audio thread is alive!");
            return false;
        }
        if (this.f14328kE == null) {
            this.f14328kE = new C2997br();
        }
        this.f14328kE.m13203a(interfaceC2995bp);
        m13187bU();
        Handler handler = this.f14330kG;
        handler.sendMessage(handler.obtainMessage(1001, audioParams));
        return true;
    }

    /* JADX INFO: renamed from: bV */
    public void m13195bV() {
        m13189bZ();
    }

    /* JADX INFO: renamed from: bW */
    public void m13196bW() {
        Handler handler = this.f14330kG;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            Handler handler2 = this.f14330kG;
            handler2.sendMessage(handler2.obtainMessage(1004));
            Handler handler3 = this.f14330kG;
            handler3.sendMessage(handler3.obtainMessage(1005));
        }
    }

    /* JADX INFO: renamed from: bX */
    public AudioParams m13197bX() {
        C2997br c2997br = this.f14328kE;
        if (c2997br != null) {
            return c2997br.m13205bX();
        }
        return null;
    }

    public boolean isRunning() {
        HandlerThread handlerThread = this.f14329kF;
        return handlerThread != null && handlerThread.isAlive();
    }

    public void setVolumeListener(VolumeListener volumeListener) {
        if (volumeListener != null) {
            if (this.f14328kE == null) {
                this.f14328kE = new C2997br();
            }
            this.f14328kE.setVolumeListener(volumeListener);
        }
    }

    public void startAudio() {
        Handler handler = this.f14330kG;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(1002));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m13182a(AudioParams audioParams) {
        C2997br c2997br = this.f14328kE;
        if (c2997br != null) {
            c2997br.m13204b(audioParams);
        }
    }
}
