package com.baidu.p055ar;

import android.content.Context;
import com.baidu.p055ar.arplay.core.pixel.FramePixels;
import com.baidu.p055ar.arplay.core.pixel.PixelReadParams;
import com.baidu.p055ar.arplay.core.pixel.PixelType;
import com.baidu.p055ar.bean.ARConfig;
import com.baidu.p055ar.marker.IMarkerLocationTimeCallBack;
import com.baidu.p055ar.marker.IMarkerStateListener;
import com.baidu.p055ar.marker.MarkerFrameInfo;
import com.baidu.p055ar.marker.OnTrackerSessionCallback;
import com.baidu.p055ar.marker.TrackerType;
import com.baidu.p055ar.vps.marker.VisualManager;

/* JADX INFO: renamed from: com.baidu.ar.nh */
/* JADX INFO: loaded from: classes.dex */
public class C3353nh extends AbstractC3064di {

    /* JADX INFO: renamed from: Hp */
    private VisualManager f15801Hp;

    /* JADX INFO: renamed from: Hq */
    private float[] f15802Hq = new float[16];

    /* JADX INFO: renamed from: Hr */
    private float[] f15803Hr = null;

    /* JADX INFO: renamed from: Hs */
    private long f15804Hs;
    private int mInputHeight;
    private int mInputWidth;

    public C3353nh(Context context, int i10, int i11, IMarkerStateListener iMarkerStateListener, InterfaceC3347nb interfaceC3347nb) {
        if (ARConfig.isQAMockOpen) {
            this.mInputHeight = C3278kt.f15574Dv;
            this.mInputWidth = C3278kt.f15573Du;
        } else {
            this.mInputWidth = i10;
            this.mInputHeight = i11;
        }
        PixelReadParams pixelReadParams = new PixelReadParams(PixelType.NV21);
        this.f14645oW = pixelReadParams;
        pixelReadParams.setOutputWidth(i10);
        this.f14645oW.setOutputHeight(i11);
        VisualManager visualManager = new VisualManager(context, i10, i11, 1);
        this.f15801Hp = visualManager;
        visualManager.setMarkerStateListener(iMarkerStateListener);
        this.f15801Hp.setVisualLocatingServiceLocatingListener(interfaceC3347nb);
    }

    /* JADX INFO: renamed from: a */
    public void m14782a(MarkerFrameInfo markerFrameInfo) {
        if (this.f15801Hp == null) {
            return;
        }
        this.f15802Hq = markerFrameInfo.getPoseMat();
        this.f15801Hp.setCameraParams(markerFrameInfo.getIntrinsics(), markerFrameInfo.getDistort(), markerFrameInfo.getTrackingState(), markerFrameInfo.getMagnet());
    }

    @Override // com.baidu.p055ar.AbstractC3064di
    /* JADX INFO: renamed from: cB */
    public void mo13338cB() {
    }

    @Override // com.baidu.p055ar.AbstractC3064di
    /* JADX INFO: renamed from: cC */
    public void mo13339cC() {
        VisualManager visualManager = this.f15801Hp;
        if (visualManager != null) {
            visualManager.setMarkerStateListener(null);
            this.f15801Hp.release();
            this.f15801Hp = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m14785d(float[] fArr, float[] fArr2) {
        VisualManager visualManager = this.f15801Hp;
        if (visualManager == null) {
            return;
        }
        this.f15802Hq = fArr;
        if (fArr2 != null) {
            visualManager.updateGrative(fArr2);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m14786e(float f10, float f11, float f12) {
        if (this.f15801Hp == null) {
            return;
        }
        this.f15803Hr = new float[]{f10, f11, f12};
    }

    @Override // com.baidu.p055ar.InterfaceC3068dj
    public String getName() {
        return "MarkerDetector";
    }

    /* JADX INFO: renamed from: iP */
    public VisualManager m14787iP() {
        return this.f15801Hp;
    }

    public void pause() {
        VisualManager visualManager = this.f15801Hp;
        if (visualManager == null) {
            return;
        }
        visualManager.onPause();
    }

    public void resume() {
        VisualManager visualManager = this.f15801Hp;
        if (visualManager == null) {
            return;
        }
        visualManager.onResume();
    }

    /* JADX INFO: renamed from: a */
    public void m14781a(IMarkerLocationTimeCallBack iMarkerLocationTimeCallBack) {
        VisualManager visualManager = this.f15801Hp;
        if (visualManager != null) {
            visualManager.setMarkerLocationTimeCallBack(iMarkerLocationTimeCallBack);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m14780a(InterfaceC3145fx interfaceC3145fx) {
        VisualManager visualManager = this.f15801Hp;
        if (visualManager != null) {
            visualManager.setiMarkerPositionCallback(interfaceC3145fx);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m14783a(OnTrackerSessionCallback onTrackerSessionCallback) {
        VisualManager visualManager = this.f15801Hp;
        if (visualManager != null) {
            visualManager.setTrackerSessionCallback(onTrackerSessionCallback);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m14784a(TrackerType trackerType) {
        VisualManager visualManager = this.f15801Hp;
        if (visualManager != null) {
            visualManager.loadMarkerSO(trackerType);
        }
    }

    @Override // com.baidu.p055ar.AbstractC3064di
    /* JADX INFO: renamed from: a */
    public boolean mo13337a(FramePixels framePixels) {
        VisualManager visualManager = this.f15801Hp;
        if (visualManager != null && this.f15802Hq != null) {
            this.f15804Hs++;
            visualManager.setYUVFile(framePixels.getPixelData(), this.mInputWidth, this.mInputHeight, this.f15802Hq, this.f15803Hr);
        }
        return false;
    }
}
