package com.baidu.p055ar;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.baidu.p055ar.arplay.core.pixel.FramePixels;
import com.baidu.p055ar.arplay.core.pixel.PixelReadParams;
import com.baidu.p055ar.arplay.core.pixel.PixelType;
import com.baidu.p055ar.callback.ICallbackWith;
import com.baidu.p055ar.camera.CameraManager;

/* JADX INFO: renamed from: com.baidu.ar.jv */
/* JADX INFO: loaded from: classes.dex */
public class C3253jv extends AbstractC3064di {
    private static final String TAG = "jv";

    /* JADX INFO: renamed from: Bm */
    private C3251jt f15431Bm;

    /* JADX INFO: renamed from: Bv */
    private a f15432Bv;

    /* JADX INFO: renamed from: Bw */
    private C3249jr f15433Bw;

    /* JADX INFO: renamed from: Bx */
    private volatile boolean f15434Bx = false;

    /* JADX INFO: renamed from: vR */
    private HandlerThread f15435vR;

    /* JADX INFO: renamed from: com.baidu.ar.jv$a */
    public static final class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        /* JADX INFO: renamed from: a */
        public void m14341a(int i10, Runnable runnable) {
            removeMessages(i10);
            Message messageObtain = Message.obtain();
            messageObtain.what = i10;
            messageObtain.obj = runnable;
            sendMessage(messageObtain);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            Runnable runnable = (Runnable) message.obj;
            if (runnable != null) {
                runnable.run();
            }
        }

        public void release() {
            removeMessages(1001);
            removeMessages(1002);
            Thread.currentThread().interrupt();
        }
    }

    public C3253jv(C3251jt c3251jt) {
        PixelReadParams pixelReadParams = new PixelReadParams(PixelType.NV21);
        this.f14645oW = pixelReadParams;
        pixelReadParams.setOutputWidth(1280);
        this.f14645oW.setOutputHeight(CameraManager.DEFAULTHEIGHT);
        this.f15431Bm = c3251jt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m14336b(FramePixels framePixels) {
        if (this.f15433Bw == null || this.f15434Bx) {
            return;
        }
        this.f15433Bw.m14315a(framePixels, new ICallbackWith<C3252ju>() { // from class: com.baidu.ar.jv.3
            @Override // com.baidu.p055ar.callback.ICallbackWith
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void run(C3252ju c3252ju) {
                if (C3253jv.this.f14606ou == null || C3253jv.this.f15433Bw == null) {
                    return;
                }
                if (c3252ju != null) {
                    c3252ju.m13429Z(C3253jv.this.getName());
                }
                C3253jv.this.f14606ou.mo13426a(c3252ju);
            }
        });
    }

    /* JADX INFO: renamed from: W */
    public void m14339W(boolean z10) {
        this.f15434Bx = z10;
    }

    @Override // com.baidu.p055ar.AbstractC3064di
    /* JADX INFO: renamed from: a */
    public boolean mo13337a(final FramePixels framePixels) {
        if (this.f15433Bw == null || this.f15434Bx) {
            return true;
        }
        this.f15432Bv.m14341a(1002, new Runnable() { // from class: com.baidu.ar.jv.2
            @Override // java.lang.Runnable
            public void run() {
                C3253jv.this.m14336b(framePixels);
            }
        });
        return true;
    }

    @Override // com.baidu.p055ar.AbstractC3064di
    /* JADX INFO: renamed from: cB */
    public void mo13338cB() {
        if (this.f15431Bm != null) {
            C3264kf.m14459c(TAG, "setupFrameDetector modelPath: " + this.f15431Bm.m14330gp());
        }
        this.f15433Bw = new C3249jr();
        HandlerThread handlerThread = new HandlerThread(TAG);
        this.f15435vR = handlerThread;
        handlerThread.start();
        a aVar = new a(this.f15435vR.getLooper());
        this.f15432Bv = aVar;
        aVar.m14341a(1001, new Runnable() { // from class: com.baidu.ar.jv.1
            @Override // java.lang.Runnable
            public void run() {
                C3253jv.this.f15433Bw.m14316a(C3253jv.this.f15431Bm);
            }
        });
    }

    @Override // com.baidu.p055ar.AbstractC3064di
    /* JADX INFO: renamed from: cC */
    public void mo13339cC() {
        a aVar = this.f15432Bv;
        if (aVar != null) {
            aVar.release();
            this.f15432Bv = null;
        }
        C3249jr c3249jr = this.f15433Bw;
        if (c3249jr != null) {
            c3249jr.release();
            this.f15433Bw = null;
        }
        HandlerThread handlerThread = this.f15435vR;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f15435vR = null;
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3068dj
    public String getName() {
        return TAG;
    }
}
