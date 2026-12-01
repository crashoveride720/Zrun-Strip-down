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

/* JADX INFO: renamed from: com.baidu.ar.lg */
/* JADX INFO: loaded from: classes.dex */
public class C3292lg extends AbstractC3064di {
    private static final String TAG = "lg";

    /* JADX INFO: renamed from: Eb */
    private a f15603Eb;

    /* JADX INFO: renamed from: Ec */
    private InterfaceC3289ld f15604Ec;

    /* JADX INFO: renamed from: vR */
    private HandlerThread f15605vR;

    /* JADX INFO: renamed from: com.baidu.ar.lg$a */
    public static final class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        /* JADX INFO: renamed from: a */
        public void m14595a(int i10, Runnable runnable) {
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

    public C3292lg(C3287lb c3287lb, InterfaceC3289ld interfaceC3289ld) {
        this.f15604Ec = interfaceC3289ld;
        PixelReadParams pixelReadParams = new PixelReadParams(PixelType.NV21);
        this.f14645oW = pixelReadParams;
        pixelReadParams.setOutputWidth(1280);
        this.f14645oW.setOutputHeight(CameraManager.DEFAULTHEIGHT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m14592b(FramePixels framePixels) {
        InterfaceC3289ld interfaceC3289ld = this.f15604Ec;
        if (interfaceC3289ld != null) {
            interfaceC3289ld.mo14585a(framePixels, new ICallbackWith<C3293lh>() { // from class: com.baidu.ar.lg.3
                @Override // com.baidu.p055ar.callback.ICallbackWith
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void run(C3293lh c3293lh) {
                    if (C3292lg.this.f14606ou == null || C3292lg.this.f15604Ec == null) {
                        return;
                    }
                    if (c3293lh != null) {
                        c3293lh.m13429Z(C3292lg.this.getName());
                    }
                    C3292lg.this.f14606ou.mo13426a(c3293lh);
                }
            });
        }
    }

    @Override // com.baidu.p055ar.AbstractC3064di
    /* JADX INFO: renamed from: a */
    public boolean mo13337a(final FramePixels framePixels) {
        if (this.f15604Ec == null) {
            return true;
        }
        this.f15603Eb.m14595a(1002, new Runnable() { // from class: com.baidu.ar.lg.2
            @Override // java.lang.Runnable
            public void run() {
                C3292lg.this.m14592b(framePixels);
            }
        });
        return true;
    }

    @Override // com.baidu.p055ar.AbstractC3064di
    /* JADX INFO: renamed from: cB */
    public void mo13338cB() {
        HandlerThread handlerThread = new HandlerThread(TAG);
        this.f15605vR = handlerThread;
        handlerThread.start();
        a aVar = new a(this.f15605vR.getLooper());
        this.f15603Eb = aVar;
        aVar.m14595a(1001, new Runnable() { // from class: com.baidu.ar.lg.1
            @Override // java.lang.Runnable
            public void run() {
                C3292lg.this.f15604Ec.init();
            }
        });
    }

    @Override // com.baidu.p055ar.AbstractC3064di
    /* JADX INFO: renamed from: cC */
    public void mo13339cC() {
        a aVar = this.f15603Eb;
        if (aVar != null) {
            aVar.release();
            this.f15603Eb = null;
        }
        if (this.f15604Ec != null) {
            this.f15604Ec = null;
        }
        HandlerThread handlerThread = this.f15605vR;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f15605vR = null;
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3068dj
    public String getName() {
        return TAG;
    }
}
