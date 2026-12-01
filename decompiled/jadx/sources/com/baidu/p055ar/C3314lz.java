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

/* JADX INFO: renamed from: com.baidu.ar.lz */
/* JADX INFO: loaded from: classes.dex */
public class C3314lz extends AbstractC3064di {

    /* JADX INFO: renamed from: Fg */
    private a f15674Fg;

    /* JADX INFO: renamed from: Fh */
    private InterfaceC3312lx f15675Fh;

    /* JADX INFO: renamed from: vR */
    private HandlerThread f15676vR;

    /* JADX INFO: renamed from: com.baidu.ar.lz$a */
    public static final class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        /* JADX INFO: renamed from: a */
        public void m14676a(int i10, Runnable runnable) {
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
    }

    public C3314lz(InterfaceC3312lx interfaceC3312lx) {
        this.f15675Fh = interfaceC3312lx;
        PixelReadParams pixelReadParams = new PixelReadParams(PixelType.NV21);
        this.f14645oW = pixelReadParams;
        pixelReadParams.setOutputWidth(1280);
        this.f14645oW.setOutputHeight(CameraManager.DEFAULTHEIGHT);
    }

    @Override // com.baidu.p055ar.AbstractC3064di
    /* JADX INFO: renamed from: a */
    public boolean mo13337a(FramePixels framePixels) {
        this.f15675Fh.mo14662a(framePixels, new ICallbackWith<C3316ma>() { // from class: com.baidu.ar.lz.2
            @Override // com.baidu.p055ar.callback.ICallbackWith
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void run(C3316ma c3316ma) {
                c3316ma.m13429Z(C3314lz.this.getName());
                C3314lz.this.f14606ou.mo13426a(c3316ma);
            }
        });
        return false;
    }

    @Override // com.baidu.p055ar.AbstractC3064di
    /* JADX INFO: renamed from: cB */
    public void mo13338cB() {
        HandlerThread handlerThread = new HandlerThread("VpasDetector");
        this.f15676vR = handlerThread;
        handlerThread.start();
        a aVar = new a(this.f15676vR.getLooper());
        this.f15674Fg = aVar;
        aVar.m14676a(1001, new Runnable() { // from class: com.baidu.ar.lz.1
            @Override // java.lang.Runnable
            public void run() {
                C3314lz.this.f15675Fh.init();
            }
        });
    }

    @Override // com.baidu.p055ar.AbstractC3064di
    /* JADX INFO: renamed from: cC */
    public void mo13339cC() {
    }

    @Override // com.baidu.p055ar.AbstractC3064di
    /* JADX INFO: renamed from: cT */
    public PixelReadParams mo13486cT() {
        return super.mo13486cT();
    }

    @Override // com.baidu.p055ar.InterfaceC3068dj
    public String getName() {
        return "VpasDetector";
    }
}
