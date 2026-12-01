package com.baidu.p055ar;

import android.os.Handler;
import com.baidu.p055ar.arplay.core.pixel.FramePixels;
import com.baidu.p055ar.arplay.core.pixel.PixelReadListener;
import com.baidu.p055ar.arplay.core.pixel.PixelReadParams;

/* JADX INFO: renamed from: com.baidu.ar.di */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3064di extends AbstractC3057db implements PixelReadListener {

    /* JADX INFO: renamed from: oX */
    private static volatile boolean f14643oX = true;

    /* JADX INFO: renamed from: ap */
    private boolean f14644ap = false;
    private Handler mHandler;

    /* JADX INFO: renamed from: oW */
    protected PixelReadParams f14645oW;

    /* JADX INFO: renamed from: t */
    public static void m13483t(boolean z10) {
        f14643oX = z10;
    }

    @Override // com.baidu.p055ar.AbstractC3057db, com.baidu.p055ar.InterfaceC3068dj
    /* JADX INFO: renamed from: a */
    public final void mo13421a(InterfaceC3061df interfaceC3061df) {
        StringBuilder sb2 = new StringBuilder("setup callback is ");
        sb2.append(interfaceC3061df != null);
        C3264kf.m14459c("FrameDetector", sb2.toString());
        super.mo13421a(interfaceC3061df);
        mo13338cB();
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo13337a(FramePixels framePixels);

    /* JADX INFO: renamed from: cB */
    public abstract void mo13338cB();

    /* JADX INFO: renamed from: cC */
    public abstract void mo13339cC();

    /* JADX INFO: renamed from: cR */
    public boolean m13485cR() {
        return true;
    }

    /* JADX INFO: renamed from: cT */
    public PixelReadParams mo13486cT() {
        return this.f14645oW;
    }

    /* JADX INFO: renamed from: cU */
    public boolean m13487cU() {
        return this.f14644ap;
    }

    @Override // com.baidu.p055ar.arplay.core.pixel.PixelReadListener
    public boolean onPixelRead(final FramePixels framePixels) {
        if (this.f14644ap && !f14643oX) {
            return false;
        }
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.baidu.ar.di.1
                @Override // java.lang.Runnable
                public void run() {
                    AbstractC3064di.this.mo13337a(framePixels);
                }
            });
            return true;
        }
        mo13337a(framePixels);
        return true;
    }

    @Override // com.baidu.p055ar.AbstractC3057db, com.baidu.p055ar.InterfaceC3068dj
    public final void release() {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.mHandler = null;
        }
        mo13339cC();
        super.release();
    }

    /* JADX INFO: renamed from: s */
    public void m13488s(boolean z10) {
        this.f14644ap = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m13484a(Handler handler) {
        this.mHandler = handler;
    }
}
