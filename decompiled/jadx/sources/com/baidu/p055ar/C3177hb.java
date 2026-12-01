package com.baidu.p055ar;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.baidu.p055ar.arplay.core.pixel.FramePixels;
import com.baidu.p055ar.arplay.core.pixel.PixelReadParams;
import com.baidu.p055ar.arplay.core.pixel.PixelType;
import com.baidu.p055ar.camera.CameraManager;

/* JADX INFO: renamed from: com.baidu.ar.hb */
/* JADX INFO: loaded from: classes.dex */
public class C3177hb extends AbstractC3064di {
    private static final String TAG = "hb";

    /* JADX INFO: renamed from: vO */
    private C3176ha f15063vO;

    /* JADX INFO: renamed from: vP */
    private C3180he f15064vP;

    /* JADX INFO: renamed from: vQ */
    private a f15065vQ;

    /* JADX INFO: renamed from: vR */
    private HandlerThread f15066vR;

    /* JADX INFO: renamed from: com.baidu.ar.hb$a */
    public static final class a extends Handler {
        public a(Looper looper) {
            super(looper);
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

    public C3177hb() {
        PixelReadParams pixelReadParams = new PixelReadParams(PixelType.NV21);
        this.f14645oW = pixelReadParams;
        pixelReadParams.setOutputWidth(1280);
        this.f14645oW.setOutputHeight(CameraManager.DEFAULTHEIGHT);
    }

    /* JADX INFO: renamed from: b */
    private void m13919b(FramePixels framePixels) {
        if (this.f15063vO != null) {
            C3178hc c3178hc = new C3178hc(framePixels.getPixelsAddress(), framePixels.getTimestamp());
            PixelReadParams pixelReadParams = this.f14645oW;
            if (pixelReadParams != null) {
                c3178hc.setWidth(pixelReadParams.getAlgoWidth());
                c3178hc.setHeight(this.f14645oW.getAlgoHeight());
            }
            this.f15063vO.m13915a(c3178hc);
        }
    }

    /* JADX INFO: renamed from: eU */
    private InterfaceC3174gz m13923eU() {
        return new InterfaceC3174gz() { // from class: com.baidu.ar.hb.1
            @Override // com.baidu.p055ar.InterfaceC3174gz
            /* JADX INFO: renamed from: a */
            public void mo13906a(C3179hd c3179hd) {
                if (C3177hb.this.f14606ou == null || c3179hd == null) {
                    return;
                }
                C3177hb.this.f14606ou.mo13426a(new C3181hf(C3177hb.this.getName(), c3179hd));
            }

            @Override // com.baidu.p055ar.InterfaceC3174gz
            public void onRelease(boolean z10) {
                if (C3177hb.this.f14606ou != null) {
                    C3177hb.this.f14606ou.mo13428b(new C3069dk(C3177hb.this.getName(), z10));
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3174gz
            public void onSetup(boolean z10) {
                if (C3177hb.this.f14606ou != null) {
                    C3177hb.this.f14606ou.mo13427a(new C3069dk(C3177hb.this.getName(), z10));
                }
            }
        };
    }

    @Override // com.baidu.p055ar.AbstractC3064di
    /* JADX INFO: renamed from: a */
    public boolean mo13337a(FramePixels framePixels) {
        m13919b(framePixels);
        return true;
    }

    @Override // com.baidu.p055ar.AbstractC3064di
    /* JADX INFO: renamed from: cB */
    public void mo13338cB() {
        if (this.f14645oW == null) {
            C3264kf.m14458b(TAG, "setupFrameDetector mRecgParams is NULLLL");
            return;
        }
        if (this.f15063vO == null) {
            this.f15063vO = C3176ha.m13913eS();
        }
        this.f15063vO.m13916a(this.f15064vP, m13923eU());
        HandlerThread handlerThread = new HandlerThread(TAG);
        this.f15066vR = handlerThread;
        handlerThread.start();
        this.f15065vQ = new a(this.f15066vR.getLooper());
    }

    @Override // com.baidu.p055ar.AbstractC3064di
    /* JADX INFO: renamed from: cC */
    public void mo13339cC() {
        C3176ha c3176ha = this.f15063vO;
        if (c3176ha != null) {
            c3176ha.release();
            this.f15063vO = null;
        }
        this.f15064vP = null;
    }

    @Override // com.baidu.p055ar.InterfaceC3068dj
    public String getName() {
        return TAG;
    }

    /* JADX INFO: renamed from: b */
    public void m13925b(C3180he c3180he) {
        this.f15064vP = c3180he;
    }
}
