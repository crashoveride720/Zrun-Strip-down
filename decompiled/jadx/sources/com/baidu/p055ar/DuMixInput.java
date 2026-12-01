package com.baidu.p055ar;

import android.graphics.SurfaceTexture;
import com.baidu.p055ar.arrender.Texture;
import com.baidu.p055ar.bean.MirriorType;
import com.baidu.p055ar.bean.RotationType;

/* JADX INFO: loaded from: classes.dex */
public class DuMixInput {

    /* JADX INFO: renamed from: bL */
    private SurfaceTexture f13759bL;

    /* JADX INFO: renamed from: bM */
    private Texture f13760bM;

    /* JADX INFO: renamed from: bN */
    private boolean f13761bN;

    /* JADX INFO: renamed from: bO */
    private boolean f13762bO;

    /* JADX INFO: renamed from: bP */
    private MirriorType f13763bP;

    /* JADX INFO: renamed from: bQ */
    private boolean f13764bQ;

    /* JADX INFO: renamed from: bR */
    private boolean f13765bR;
    private boolean mFrontCamera;
    private int mInputHeight;
    private int mInputWidth;
    private RotationType mRotationType;

    public DuMixInput(SurfaceTexture surfaceTexture, int i10, int i11) {
        this.mInputWidth = 0;
        this.mInputHeight = 0;
        this.f13761bN = true;
        this.mFrontCamera = true;
        this.f13762bO = true;
        this.mRotationType = RotationType.ROTATE_90;
        this.f13763bP = MirriorType.NO_MIRRIOR;
        this.f13764bQ = false;
        this.f13765bR = false;
        this.f13759bL = surfaceTexture;
        this.mInputWidth = i10;
        this.mInputHeight = i11;
    }

    public int getInputDegree() {
        return this.mRotationType.getDegree();
    }

    public int getInputHeight() {
        return this.mInputHeight;
    }

    public SurfaceTexture getInputSurface() {
        return this.f13759bL;
    }

    public Texture getInputTexture() {
        return this.f13760bM;
    }

    public int getInputWidth() {
        return this.mInputWidth;
    }

    public MirriorType getMirriorType() {
        return this.f13763bP;
    }

    public RotationType getRotationType() {
        return this.mRotationType;
    }

    public boolean isCameraInput() {
        return this.f13761bN;
    }

    public boolean isFitCameraAuto() {
        return this.f13762bO;
    }

    public boolean isFrontCamera() {
        return this.mFrontCamera;
    }

    public boolean isSingleFrame() {
        return this.f13765bR;
    }

    public boolean isSyncInputContent() {
        return this.f13764bQ;
    }

    public void setCameraInput(boolean z10) {
        this.f13761bN = z10;
    }

    public void setFitCameraAuto(boolean z10) {
        this.f13762bO = z10;
    }

    public void setFrontCamera(boolean z10) {
        this.mFrontCamera = z10;
    }

    public void setInputDegree(int i10) {
        RotationType rotationType;
        if (i10 == 0) {
            rotationType = RotationType.ROTATE_0;
        } else if (i10 == 90) {
            rotationType = RotationType.ROTATE_90;
        } else if (i10 == 180) {
            rotationType = RotationType.ROTATE_180;
        } else if (i10 != 270) {
            return;
        } else {
            rotationType = RotationType.ROTATE_270;
        }
        this.mRotationType = rotationType;
    }

    public void setInputHeight(int i10) {
        this.mInputHeight = i10;
    }

    public void setInputSurface(SurfaceTexture surfaceTexture) {
        this.f13759bL = surfaceTexture;
    }

    public void setInputTexture(Texture texture) {
        this.f13760bM = texture;
    }

    public void setInputWidth(int i10) {
        this.mInputWidth = i10;
    }

    public void setMirriorType(MirriorType mirriorType) {
        this.f13763bP = mirriorType;
    }

    public void setRotationType(RotationType rotationType) {
        this.mRotationType = rotationType;
    }

    public void setSingleFrame(boolean z10) {
        this.f13765bR = z10;
        if (z10) {
            this.f13764bQ = true;
            this.f13761bN = false;
            this.mFrontCamera = false;
        }
    }

    public void setSyncInputContent(boolean z10) {
        this.f13764bQ = z10;
    }

    public DuMixInput(int i10, int i11) {
        this.mInputWidth = 0;
        this.mInputHeight = 0;
        this.f13761bN = true;
        this.mFrontCamera = true;
        this.f13762bO = true;
        this.mRotationType = RotationType.ROTATE_90;
        this.f13763bP = MirriorType.NO_MIRRIOR;
        this.f13764bQ = false;
        this.f13765bR = false;
        this.mInputWidth = i10;
        this.mInputHeight = i11;
    }

    public DuMixInput() {
        this.mInputWidth = 0;
        this.mInputHeight = 0;
        this.f13761bN = true;
        this.mFrontCamera = true;
        this.f13762bO = true;
        this.mRotationType = RotationType.ROTATE_90;
        this.f13763bP = MirriorType.NO_MIRRIOR;
        this.f13764bQ = false;
        this.f13765bR = false;
    }

    public DuMixInput(Texture texture, int i10, int i11) {
        this.mInputWidth = 0;
        this.mInputHeight = 0;
        this.f13761bN = true;
        this.mFrontCamera = true;
        this.f13762bO = true;
        this.mRotationType = RotationType.ROTATE_90;
        this.f13763bP = MirriorType.NO_MIRRIOR;
        this.f13764bQ = false;
        this.f13765bR = false;
        this.f13760bM = texture;
        this.mInputWidth = i10;
        this.mInputHeight = i11;
    }
}
