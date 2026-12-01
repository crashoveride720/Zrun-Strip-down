package com.baidu.p055ar;

import android.app.Activity;
import android.util.Log;
import com.baidu.p055ar.arrender.Texture;
import com.huawei.hiar.ARCameraIntrinsics;
import com.huawei.hiar.ARConfigBase;
import com.huawei.hiar.ARFrame;
import com.huawei.hiar.ARPose;
import com.huawei.hiar.ARSession;
import com.huawei.hiar.ARTrackable;
import com.huawei.hiar.ARWorldTrackingConfig;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.baidu.ar.me */
/* JADX INFO: loaded from: classes.dex */
public class C3323me extends AbstractC3321mc {

    /* JADX INFO: renamed from: Fm */
    private Activity f15711Fm;

    /* JADX INFO: renamed from: Fo */
    private ARSession f15712Fo;

    /* JADX INFO: renamed from: du */
    private boolean f15716du;

    /* JADX INFO: renamed from: Fp */
    private float[] f15713Fp = {1095.9f, LlmConfig.TEMPERATURE_MIN, 719.122f, LlmConfig.TEMPERATURE_MIN, 1095.8f, 548.474f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f};

    /* JADX INFO: renamed from: dm */
    private boolean f15715dm = true;

    /* JADX INFO: renamed from: Fq */
    LinkedList<ARFrame> f15714Fq = new LinkedList<>();

    public C3323me(Activity activity) {
        this.f15711Fm = activity;
    }

    /* JADX INFO: renamed from: o */
    private boolean m14692o(float[] fArr) {
        for (float f10 : fArr) {
            if (f10 == LlmConfig.TEMPERATURE_MIN) {
                return false;
            }
        }
        return true;
    }

    @Override // com.baidu.p055ar.AbstractC3321mc
    /* JADX INFO: renamed from: ah */
    public boolean mo14687ah(boolean z10) {
        try {
            this.f15716du = z10;
            this.f15712Fo = new ARSession(this.f15711Fm);
            ARWorldTrackingConfig aRWorldTrackingConfig = new ARWorldTrackingConfig(this.f15712Fo);
            aRWorldTrackingConfig.setFocusMode(z10 ? ARConfigBase.FocusMode.FIXED_FOCUS : ARConfigBase.FocusMode.AUTO_FOCUS);
            aRWorldTrackingConfig.setSemanticMode(1);
            this.f15712Fo.configure(aRWorldTrackingConfig);
            return true;
        } catch (Exception e10) {
            Log.e("AREngineAbility", "create ARSession error!!!");
            e10.printStackTrace();
            ARSession aRSession = this.f15712Fo;
            if (aRSession == null) {
                return false;
            }
            aRSession.stop();
            this.f15712Fo = null;
            return false;
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3338mt
    /* JADX INFO: renamed from: b */
    public void mo14691b(Texture texture) {
        ARSession aRSession = this.f15712Fo;
        if (aRSession != null) {
            aRSession.setCameraTextureName(texture.getId());
        }
    }

    @Override // com.baidu.p055ar.AbstractC3321mc
    /* JADX INFO: renamed from: ij */
    public boolean mo14688ij() {
        if (!this.f15715dm) {
            mo14687ah(this.f15716du);
            this.f15715dm = true;
        }
        ARSession aRSession = this.f15712Fo;
        if (aRSession == null) {
            return super.mo14688ij();
        }
        aRSession.resume();
        return true;
    }

    @Override // com.baidu.p055ar.AbstractC3321mc
    /* JADX INFO: renamed from: ik */
    public void mo14689ik() {
        float[] fArr;
        double d10;
        double d11;
        super.mo14689ik();
        ARSession aRSession = this.f15712Fo;
        if (aRSession == null) {
            return;
        }
        ARFrame aRFrameUpdate = aRSession.update();
        ARPose pose = aRFrameUpdate.getCamera().getPose();
        ARCameraIntrinsics cameraImageIntrinsics = aRFrameUpdate.getCamera().getCameraImageIntrinsics();
        float[] principalPoint = cameraImageIntrinsics.getPrincipalPoint();
        float[] focalLength = cameraImageIntrinsics.getFocalLength();
        if (m14692o(focalLength)) {
            fArr = new float[]{focalLength[1], LlmConfig.TEMPERATURE_MIN, principalPoint[1], LlmConfig.TEMPERATURE_MIN, focalLength[0], principalPoint[0], LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f};
        } else {
            fArr = this.f15716du ? this.f15713Fp : null;
        }
        float[] fArr2 = fArr;
        if (fArr2 != null) {
            d10 = 180.0d;
            d11 = fArr2[2] / fArr2[0];
        } else {
            d10 = 180.0d;
            float[] fArr3 = this.f15713Fp;
            d11 = fArr3[2] / fArr3[0];
        }
        double dAtan = ((Math.atan(d11) * 2.0d) / 3.141592653589793d) * d10;
        Log.e("AREngineAbility", "fov:" + dAtan);
        int i10 = aRFrameUpdate.getTrackingState() == ARTrackable.TrackingState.TRACKING ? 0 : 1;
        float[] fArr4 = new float[16];
        pose.toMatrix(fArr4, 0);
        float[] fArr5 = {fArr4[0], fArr4[4], fArr4[8], fArr4[1], fArr4[5], fArr4[9], fArr4[2], fArr4[6], fArr4[10], fArr4[12], fArr4[13], fArr4[14]};
        AbstractC3321mc.a aVar = this.f15708Fl;
        if (aVar != null) {
            aVar.mo12810a(i10, fArr2, (float) dAtan, fArr5, fArr4);
        }
    }

    @Override // com.baidu.p055ar.AbstractC3321mc
    public boolean pause() {
        try {
            this.f15715dm = false;
            this.f15712Fo.pause();
            this.f15712Fo.stop();
            this.f15712Fo = null;
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return super.pause();
        }
    }

    @Override // com.baidu.p055ar.AbstractC3321mc
    public void release() {
        ARSession aRSession = this.f15712Fo;
        if (aRSession != null) {
            aRSession.stop();
            this.f15712Fo = null;
        }
    }
}
