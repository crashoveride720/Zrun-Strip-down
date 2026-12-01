package com.baidu.p055ar;

import android.graphics.Bitmap;
import com.baidu.p055ar.callback.ICallbackWith;
import com.baidu.p055ar.capture.ICapture;
import com.baidu.p055ar.capture.ICaptureAbilityListener;
import com.baidu.p055ar.capture.ICaptureResult;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.baidu.ar.ck */
/* JADX INFO: loaded from: classes.dex */
public class C3032ck extends AbstractC3090e implements ICapture {

    /* JADX INFO: renamed from: nl */
    private WeakReference<ICapture> f14507nl;

    /* JADX INFO: renamed from: nm */
    private ICaptureAbilityListener f14508nm;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.p055ar.AbstractC3090e
    /* JADX INFO: renamed from: a */
    public void mo13331a(AbstractC3049d abstractC3049d) {
        if (abstractC3049d == 0) {
            WeakReference<ICapture> weakReference = this.f14507nl;
            if (weakReference != null) {
                weakReference.clear();
                this.f14507nl = null;
                return;
            }
            return;
        }
        if (abstractC3049d instanceof ICapture) {
            WeakReference<ICapture> weakReference2 = new WeakReference<>((ICapture) abstractC3049d);
            this.f14507nl = weakReference2;
            if (this.f14508nm != null) {
                weakReference2.get().setAbilityListener(this.f14508nm);
            }
        }
    }

    @Override // com.baidu.p055ar.capture.ICapture
    public void capture(ICallbackWith<ICaptureResult> iCallbackWith) {
        WeakReference<ICapture> weakReference = this.f14507nl;
        if (weakReference == null || weakReference.get() == null || iCallbackWith == null) {
            return;
        }
        this.f14507nl.get().capture(iCallbackWith);
    }

    @Override // com.baidu.p055ar.AbstractC3090e
    public void release() {
        this.f14508nm = null;
        WeakReference<ICapture> weakReference = this.f14507nl;
        if (weakReference != null) {
            weakReference.clear();
            this.f14507nl = null;
        }
    }

    @Override // com.baidu.p055ar.capture.ICapture
    public void sendBase64ImageToLua(String... strArr) {
        WeakReference<ICapture> weakReference = this.f14507nl;
        if (weakReference == null || weakReference.get() == null || strArr == null || strArr.length <= 0) {
            return;
        }
        this.f14507nl.get().sendBase64ImageToLua(strArr);
    }

    @Override // com.baidu.p055ar.capture.ICapture
    public void sendImageToLua(Bitmap... bitmapArr) {
        WeakReference<ICapture> weakReference = this.f14507nl;
        if (weakReference == null || weakReference.get() == null || bitmapArr == null || bitmapArr.length <= 0) {
            return;
        }
        this.f14507nl.get().sendImageToLua(bitmapArr);
    }

    @Override // com.baidu.p055ar.capture.ICapture
    public void setAbilityListener(ICaptureAbilityListener iCaptureAbilityListener) {
        WeakReference<ICapture> weakReference = this.f14507nl;
        if (weakReference == null || weakReference.get() == null) {
            this.f14508nm = iCaptureAbilityListener;
        } else {
            this.f14507nl.get().setAbilityListener(iCaptureAbilityListener);
        }
    }

    @Override // com.baidu.p055ar.capture.ICapture
    public void setCaptureCallback(ICallbackWith<ICaptureResult> iCallbackWith) {
        WeakReference<ICapture> weakReference = this.f14507nl;
        if (weakReference == null || weakReference.get() == null || iCallbackWith == null) {
            return;
        }
        this.f14507nl.get().setCaptureCallback(iCallbackWith);
    }
}
