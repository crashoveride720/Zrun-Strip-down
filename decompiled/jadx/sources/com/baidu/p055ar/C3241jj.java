package com.baidu.p055ar;

import android.graphics.Bitmap;
import com.baidu.p055ar.track2d.ITrack2D;
import com.baidu.p055ar.track2d.ITrack2DStateChangedListener;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.baidu.ar.jj */
/* JADX INFO: loaded from: classes.dex */
public class C3241jj extends AbstractC3090e implements ITrack2D {

    /* JADX INFO: renamed from: Ap */
    private ITrack2DStateChangedListener f15352Ap;

    /* JADX INFO: renamed from: nz */
    private WeakReference<ITrack2D> f15353nz;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.p055ar.AbstractC3090e
    /* JADX INFO: renamed from: a */
    public void mo13331a(AbstractC3049d abstractC3049d) {
        if (abstractC3049d instanceof ITrack2D) {
            ITrack2D iTrack2D = (ITrack2D) abstractC3049d;
            this.f15353nz = new WeakReference<>(iTrack2D);
            ITrack2DStateChangedListener iTrack2DStateChangedListener = this.f15352Ap;
            if (iTrack2DStateChangedListener != null) {
                iTrack2D.setStateChangedListener(iTrack2DStateChangedListener);
            }
        }
    }

    @Override // com.baidu.p055ar.track2d.ITrack2D
    public Bitmap getTargetBitmap() {
        WeakReference<ITrack2D> weakReference = this.f15353nz;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.f15353nz.get().getTargetBitmap();
    }

    @Override // com.baidu.p055ar.track2d.ITrack2D
    public void haltTrack() {
        WeakReference<ITrack2D> weakReference = this.f15353nz;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f15353nz.get().haltTrack();
    }

    @Override // com.baidu.p055ar.AbstractC3090e
    public void release() {
        WeakReference<ITrack2D> weakReference = this.f15353nz;
        if (weakReference != null) {
            weakReference.clear();
            this.f15353nz = null;
        }
        this.f15352Ap = null;
    }

    @Override // com.baidu.p055ar.track2d.ITrack2D
    public void resumeTrack() {
        WeakReference<ITrack2D> weakReference = this.f15353nz;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f15353nz.get().resumeTrack();
    }

    @Override // com.baidu.p055ar.track2d.ITrack2D
    public void setStateChangedListener(ITrack2DStateChangedListener iTrack2DStateChangedListener) {
        WeakReference<ITrack2D> weakReference;
        this.f15352Ap = iTrack2DStateChangedListener;
        if (iTrack2DStateChangedListener == null || (weakReference = this.f15353nz) == null || weakReference.get() == null) {
            return;
        }
        this.f15353nz.get().setStateChangedListener(this.f15352Ap);
    }
}
