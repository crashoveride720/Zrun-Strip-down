package com.baidu.p055ar;

import com.baidu.p055ar.arplay.core.engine.ARPScriptEnvironment;
import com.baidu.p055ar.arplay.representation.Matrix;
import com.baidu.p055ar.arplay.representation.Matrixf4x4;
import com.baidu.p055ar.arplay.representation.Quaternion;
import com.baidu.p055ar.arplay.representation.Vector3f;
import com.baidu.p055ar.arplay.representation.Vector4f;
import com.baidu.p055ar.arrender.IARRenderer;
import com.baidu.p055ar.statistic.StatisticApi;
import com.baidu.p055ar.statistic.StatisticConstants;
import com.baidu.p055ar.track2d.ITrack2DState;
import com.baidu.p055ar.track2d.ITrack2DStateChangedListener;
import com.baidu.p055ar.track2d.Track2DStateMessage;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.ar.jk */
/* JADX INFO: loaded from: classes.dex */
public class C3242jk {

    /* JADX INFO: renamed from: AA */
    private boolean f15354AA;

    /* JADX INFO: renamed from: AB */
    private boolean f15355AB;

    /* JADX INFO: renamed from: Ap */
    private ITrack2DStateChangedListener f15358Ap;

    /* JADX INFO: renamed from: Aw */
    private IARRenderer f15359Aw;

    /* JADX INFO: renamed from: Ax */
    private InterfaceC3240ji f15360Ax;

    /* JADX INFO: renamed from: Ay */
    private C3247jp f15361Ay;

    /* JADX INFO: renamed from: sC */
    private C3132fk f15363sC;

    /* JADX INFO: renamed from: Az */
    private boolean f15362Az = false;

    /* JADX INFO: renamed from: sO */
    private boolean f15374sO = false;

    /* JADX INFO: renamed from: sD */
    private Matrixf4x4 f15364sD = new Matrixf4x4();

    /* JADX INFO: renamed from: sE */
    private Matrixf4x4 f15365sE = new Matrixf4x4();

    /* JADX INFO: renamed from: sF */
    private Matrixf4x4 f15366sF = new Matrixf4x4();

    /* JADX INFO: renamed from: sG */
    private Matrixf4x4 f15367sG = new Matrixf4x4();

    /* JADX INFO: renamed from: sH */
    private boolean f15368sH = true;

    /* JADX INFO: renamed from: sI */
    private float[] f15369sI = new float[16];

    /* JADX INFO: renamed from: sJ */
    private boolean f15370sJ = false;

    /* JADX INFO: renamed from: sK */
    private int f15371sK = 0;

    /* JADX INFO: renamed from: sL */
    private boolean f15372sL = false;

    /* JADX INFO: renamed from: sM */
    private boolean f15373sM = false;

    /* JADX INFO: renamed from: AD */
    private boolean f15357AD = false;

    /* JADX INFO: renamed from: AC */
    private C3243jl f15356AC = new C3243jl();

    public C3242jk(IARRenderer iARRenderer, C3247jp c3247jp, InterfaceC3240ji interfaceC3240ji) {
        this.f15359Aw = iARRenderer;
        this.f15360Ax = interfaceC3240ji;
        this.f15361Ay = c3247jp;
    }

    /* JADX INFO: renamed from: b */
    private void m14257b(Matrixf4x4 matrixf4x4) {
        float[] fArr = new float[16];
        Matrix.invertM(fArr, 0, matrixf4x4.getMatrix(), 0);
        Matrixf4x4 matrixf4x5 = new Matrixf4x4();
        matrixf4x5.setMatrix(fArr);
        matrixf4x5.setW0(LlmConfig.TEMPERATURE_MIN);
        matrixf4x5.setW1(LlmConfig.TEMPERATURE_MIN);
        matrixf4x5.setW2(LlmConfig.TEMPERATURE_MIN);
        matrixf4x5.setW3(1.0f);
        Vector3f vector3f = new Vector3f(-fArr[12], -fArr[13], -fArr[14]);
        Vector4f vector4f = new Vector4f(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f, 1.0f);
        matrixf4x5.multiplyVector4fByMatrix(vector4f);
        Vector3f vector3f2 = new Vector3f(vector4f.m13008x(), vector4f.m13010y(), vector4f.m13012z());
        vector3f2.add(vector3f);
        Vector4f vector4f2 = new Vector4f(LlmConfig.TEMPERATURE_MIN, -1.0f, LlmConfig.TEMPERATURE_MIN, 1.0f);
        matrixf4x5.multiplyVector4fByMatrix(vector4f2);
        Matrixf4x4 matrixf4x4LookAtLH = Matrixf4x4.lookAtLH(vector3f, vector3f2, new Vector3f(vector4f2.m13008x(), vector4f2.m13010y(), vector4f2.m13012z()));
        Matrixf4x4 matrixf4x6 = new Matrixf4x4();
        matrixf4x6.setX0(-1.0f);
        Matrix.multiplyMM(matrixf4x4.getMatrix(), matrixf4x6.getMatrix(), matrixf4x4LookAtLH.getMatrix());
    }

    /* JADX INFO: renamed from: c */
    private Matrixf4x4 m14258c(Matrixf4x4 matrixf4x4) {
        if (matrixf4x4 == null) {
            return null;
        }
        Matrixf4x4 matrixf4x5 = new Matrixf4x4();
        Matrixf4x4 matrixf4x6 = new Matrixf4x4();
        Matrix.invertM(matrixf4x5.getMatrix(), 0, matrixf4x4.getMatrix(), 0);
        matrixf4x6.setMatrixValues(matrixf4x5.getMatrix());
        Quaternion quaternion = new Quaternion();
        quaternion.setAxisAngle(new Vector3f(1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN), -90.0f);
        Matrix.multiplyMM(matrixf4x5.getMatrix(), quaternion.getMatrix4x4().getMatrix(), matrixf4x6.getMatrix());
        Matrixf4x4 matrixf4x7 = new Matrixf4x4();
        Matrix.invertM(matrixf4x7.getMatrix(), 0, matrixf4x5.getMatrix(), 0);
        return matrixf4x7;
    }

    /* JADX INFO: renamed from: dT */
    private void m14259dT() {
        IARRenderer iARRenderer = this.f15359Aw;
        if (this.f15370sJ && !this.f15372sL) {
            this.f15372sL = true;
            if (iARRenderer != null) {
                this.f15373sM = iARRenderer.isDriverdByARPVersion();
            }
        }
        if (iARRenderer != null) {
            Matrixf4x4 initialTransform = iARRenderer.getInitialTransform();
            Vector3f vector3fM14253a = m14253a(initialTransform);
            Matrixf4x4 matrixf4x4M14251a = m14251a(m14252a(vector3fM14253a), initialTransform, vector3fM14253a);
            if (this.f15374sO) {
                m14257b(matrixf4x4M14251a);
            }
            C3132fk c3132fk = this.f15363sC;
            if (c3132fk != null && c3132fk.m13715dX() == EnumC3124fd.WORLD && this.f15373sM) {
                matrixf4x4M14251a = m14258c(matrixf4x4M14251a);
            }
            C2990bk c2990bk = new C2990bk();
            c2990bk.m14756u("ability_image_track");
            c2990bk.setMatrix(matrixf4x4M14251a.getMatrix());
            iARRenderer.setOffScreenGuideWork(true);
            iARRenderer.updateRenderCameraData(c2990bk);
        }
    }

    /* JADX INFO: renamed from: R */
    public void m14260R(boolean z10) {
        this.f15374sO = z10;
    }

    /* JADX INFO: renamed from: S */
    public void m14261S(boolean z10) {
        this.f15357AD = z10;
    }

    /* JADX INFO: renamed from: a */
    public void m14264a(C3252ju c3252ju) {
        C3250js c3250jsM14332gB = c3252ju.m14332gB();
        if (this.f15359Aw == null || c3250jsM14332gB == null) {
            return;
        }
        this.f15356AC.f15377AF = c3250jsM14332gB.isTracked();
        StatisticApi.onEventStatus(StatisticConstants.TRACKED, StatisticConstants.UNTRACKED, this.f15356AC.isTrackFound());
        if (c3250jsM14332gB.isTracked()) {
            this.f15362Az = true;
            if (c3250jsM14332gB.m14324gx()) {
                m14265a(Track2DStateMessage.TRACK_FOUND);
                this.f15360Ax.mo14250b(101, null);
                this.f15359Aw.resumeScene();
                this.f15356AC.f15376AE = this.f15359Aw.set3DModelVisible(true);
                m14265a(Track2DStateMessage.TRACK_MODEL_APPEAR);
            }
            C3243jl c3243jl = this.f15356AC;
            if (!c3243jl.f15376AE) {
                c3243jl.f15376AE = this.f15359Aw.set3DModelVisible(true);
                m14265a(Track2DStateMessage.TRACK_MODEL_APPEAR);
            }
            if (c3250jsM14332gB.getMatrix() != null) {
                m14266g(c3250jsM14332gB.getMatrix());
            }
        } else {
            if (c3250jsM14332gB.m14325gy()) {
                m14265a(Track2DStateMessage.TRACK_LOST);
                this.f15360Ax.mo14250b(102, null);
                if (!this.f15354AA && !this.f15355AB && !m14267go()) {
                    this.f15356AC.f15376AE = false;
                    this.f15359Aw.pauseScene();
                    this.f15359Aw.set3DModelVisible(false);
                }
            }
            if (this.f15354AA) {
                if (!this.f15356AC.f15376AE) {
                    this.f15359Aw.set3DModelVisible(true);
                    this.f15356AC.f15376AE = true;
                    m14265a(Track2DStateMessage.TRACK_MODEL_APPEAR);
                }
            } else if (!this.f15362Az && this.f15356AC.f15376AE) {
                this.f15359Aw.set3DModelVisible(false);
                this.f15356AC.f15376AE = false;
            }
        }
        m14255a(c3250jsM14332gB);
    }

    /* JADX INFO: renamed from: g */
    public void m14266g(float[] fArr) {
        if (this.f15359Aw == null || fArr == null || fArr.length < 12) {
            return;
        }
        float[] fArr2 = {fArr[0], fArr[3], fArr[6], LlmConfig.TEMPERATURE_MIN, fArr[1], fArr[4], fArr[7], LlmConfig.TEMPERATURE_MIN, fArr[2], fArr[5], fArr[8], LlmConfig.TEMPERATURE_MIN, fArr[9], fArr[10], fArr[11], 1.0f};
        Matrixf4x4 matrixf4x4 = new Matrixf4x4();
        matrixf4x4.setMatrix(fArr2);
        Vector4f vector4f = new Vector4f(fArr[0], fArr[1], fArr[2], fArr[9]);
        Vector4f vector4f2 = new Vector4f(fArr[3], fArr[4], fArr[5], fArr[10]);
        Vector4f vector4f3 = new Vector4f(fArr[6], fArr[7], fArr[8], fArr[11]);
        Vector4f vector4f4 = new Vector4f(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f);
        Vector4f vector4f5 = new Vector4f(1.0f, 1.0f, 1.0f, 1.0f);
        if (new Vector4f(Math.abs(vector4f.dotProduct(vector4f5)), Math.abs(vector4f2.dotProduct(vector4f5)), Math.abs(vector4f3.dotProduct(vector4f5)), Math.abs(vector4f4.dotProduct(vector4f5))).dotProduct(vector4f5) > 0.001f) {
            this.f15359Aw.setEnvironmentDataPipKV(ARPScriptEnvironment.KEY_DATA_PIP_TRACK, matrixf4x4);
            this.f15359Aw.setOffScreenGuideWork(true);
        }
        C2990bk c2990bk = new C2990bk();
        c2990bk.m14756u("ability_image_track");
        c2990bk.setMatrix(matrixf4x4.getMatrix());
        this.f15359Aw.updateRenderCameraData(c2990bk);
    }

    /* JADX INFO: renamed from: go */
    public boolean m14267go() {
        IARRenderer iARRenderer = this.f15359Aw;
        if (iARRenderer == null || iARRenderer.getLuaApplicationState() == null) {
            return false;
        }
        return this.f15359Aw.getLuaApplicationState().mo13740Y();
    }

    public boolean isTracked() {
        return this.f15356AC.isTrackFound();
    }

    public void release() {
        this.f15359Aw = null;
        this.f15358Ap = null;
        this.f15360Ax = null;
    }

    public void resume() {
        IARRenderer iARRenderer;
        if (this.f15356AC.f15376AE || (iARRenderer = this.f15359Aw) == null) {
            return;
        }
        iARRenderer.pauseScene();
    }

    /* JADX INFO: renamed from: s */
    public void m14268s(HashMap<String, Object> map) {
        int iIntValue;
        int iIntValue2;
        if (map != null) {
            iIntValue2 = map.containsKey("show_immediately") ? ((Integer) map.get("show_immediately")).intValue() : 0;
            iIntValue = map.containsKey("imu_relay_ctrl_when_track_lost") ? ((Integer) map.get("imu_relay_ctrl_when_track_lost")).intValue() : 0;
        } else {
            iIntValue = 0;
            iIntValue2 = 0;
        }
        boolean z10 = iIntValue2 == 1;
        this.f15354AA = z10;
        this.f15356AC.f15375AA = z10;
        this.f15355AB = iIntValue == 1;
        if (this.f15359Aw != null) {
            if (z10) {
                this.f15360Ax.mo14250b(101, null);
                this.f15359Aw.resumeScene();
                this.f15356AC.f15376AE = this.f15359Aw.set3DModelVisible(true);
                m14265a(Track2DStateMessage.TRACK_MODEL_APPEAR);
            } else {
                m14265a(Track2DStateMessage.MODEL_CAN_DISAPPEARING);
                this.f15360Ax.mo14250b(102, null);
                this.f15359Aw.pauseScene();
                this.f15359Aw.set3DModelVisible(false);
                this.f15356AC.f15376AE = false;
            }
        }
        m14265a(Track2DStateMessage.MODEL_LOADED);
    }

    public void setStateChangedListener(ITrack2DStateChangedListener iTrack2DStateChangedListener) {
        this.f15358Ap = iTrack2DStateChangedListener;
    }

    /* JADX INFO: renamed from: a */
    private Matrixf4x4 m14252a(Vector3f vector3f) {
        Matrixf4x4 matrixf4x4 = new Matrixf4x4();
        matrixf4x4.setMatrixValues(this.f15364sD.getMatrix());
        matrixf4x4.transpose();
        if (this.f15357AD) {
            m14254a(matrixf4x4, vector3f);
        }
        float[] fArr = new float[16];
        Matrix.multiplyMM(fArr, this.f15367sG.getMatrix(), matrixf4x4.getMatrix());
        matrixf4x4.setMatrixValues(fArr);
        return matrixf4x4;
    }

    /* JADX INFO: renamed from: a */
    private Vector3f m14253a(Matrixf4x4 matrixf4x4) {
        float[] matrix = matrixf4x4.getMatrix();
        Vector3f vector3f = new Vector3f(matrix[12], matrix[13], matrix[14]);
        Matrixf4x4 matrixf4x5 = new Matrixf4x4();
        matrix[14] = 0.0f;
        matrix[13] = 0.0f;
        matrix[12] = 0.0f;
        matrixf4x5.setMatrixValues(matrix);
        Matrixf4x4 matrixf4x6 = new Matrixf4x4();
        Matrix.invertM(matrixf4x6.getMatrix(), 0, matrixf4x5.getMatrix(), 0);
        Vector4f vector4f = new Vector4f();
        Matrix.multiplyMV3(vector4f.toArray(), matrixf4x6.getMatrix(), vector3f.toArray(), 1.0f);
        vector3f.setXYZ(vector4f.m13008x(), vector4f.m13010y(), vector4f.m13012z());
        return vector3f;
    }

    /* JADX INFO: renamed from: a */
    private void m14254a(Matrixf4x4 matrixf4x4, Vector3f vector3f) {
        this.f15357AD = false;
        if (this.f15371sK == 1) {
            this.f15365sE.setMatrixValues(matrixf4x4.getMatrix());
            Matrixf4x4 matrixf4x5 = new Matrixf4x4();
            matrixf4x5.setW0(vector3f.m13000x());
            matrixf4x5.setW1(vector3f.m13002y());
            matrixf4x5.setW2(vector3f.m13004z());
            float[] fArr = new float[16];
            Matrix.multiplyMM(fArr, matrixf4x4.getMatrix(), matrixf4x5.getMatrix());
            float[] fArr2 = new float[16];
            Matrix.invertM(fArr2, 0, fArr, 0);
            this.f15366sF.setMatrixValues(fArr2);
            return;
        }
        float[] fArr3 = new float[16];
        Matrix.transposeM(fArr3, 0, matrixf4x4.getMatrix(), 0);
        this.f15367sG.setMatrixValues(fArr3);
    }

    /* JADX INFO: renamed from: a */
    public void m14262a(C3128fh c3128fh) {
        if (this.f15356AC.isTrackFound() || c3128fh == null) {
            return;
        }
        m14256a(c3128fh.getMatrix(), c3128fh.m13704dU());
    }

    /* JADX INFO: renamed from: a */
    public void m14263a(C3132fk c3132fk) {
        this.f15363sC = c3132fk;
    }

    /* JADX INFO: renamed from: a */
    private void m14255a(C3250js c3250js) {
        C3247jp c3247jp;
        Track2DStateMessage track2DStateMessage;
        if (c3250js == null || !c3250js.isTracked() || (c3247jp = this.f15361Ay) == null || c3247jp.m14307gu() == null) {
            this.f15356AC.f15378AG = ITrack2DState.DistanceState.UNKNOWN;
            return;
        }
        ITrack2DState.DistanceState distanceState = this.f15356AC.f15378AG;
        float distance = c3250js.getDistance();
        C3246jo c3246joM14307gu = this.f15361Ay.m14307gu();
        if (Float.isNaN(c3246joM14307gu.m14301gq()) || Float.isNaN(c3246joM14307gu.m14302gr())) {
            C3264kf.m14461cj("Far or Near Threshold is NaN");
            track2DStateMessage = null;
        } else if (distance > c3246joM14307gu.m14301gq()) {
            this.f15356AC.f15378AG = ITrack2DState.DistanceState.TOO_FAR;
            track2DStateMessage = Track2DStateMessage.TRACK_DISTANCE_TOO_FAR;
            m14265a(track2DStateMessage);
        } else {
            float fM14302gr = c3246joM14307gu.m14302gr();
            C3243jl c3243jl = this.f15356AC;
            if (distance < fM14302gr) {
                c3243jl.f15378AG = ITrack2DState.DistanceState.TOO_NEAR;
                track2DStateMessage = Track2DStateMessage.TRACK_DISTANCE_TOO_NEAR;
            } else {
                c3243jl.f15378AG = ITrack2DState.DistanceState.NORMAL;
                track2DStateMessage = Track2DStateMessage.TRACK_DISTANCE_NORMAL;
            }
        }
        if (distanceState != this.f15356AC.f15378AG) {
            m14265a(track2DStateMessage);
        }
    }

    /* JADX INFO: renamed from: a */
    private Matrixf4x4 m14251a(Matrixf4x4 matrixf4x4, Matrixf4x4 matrixf4x5, Vector3f vector3f) {
        Matrixf4x4 matrixf4x6 = new Matrixf4x4();
        if (this.f15371sK != 1) {
            Matrixf4x4 matrixf4x7 = new Matrixf4x4();
            matrixf4x7.setW0(vector3f.m13000x());
            matrixf4x7.setW1(vector3f.m13002y());
            matrixf4x7.setW2(vector3f.m13004z());
            float[] fArr = new float[16];
            Matrix.multiplyMM(fArr, matrixf4x7.getMatrix(), matrixf4x4.getMatrix());
            float[] fArr2 = new float[16];
            Matrix.invertM(fArr2, 0, fArr, 0);
            matrixf4x6.setMatrixValues(fArr2);
            return matrixf4x6;
        }
        if (this.f15368sH) {
            this.f15368sH = false;
            this.f15365sE.setMatrixValues(matrixf4x4.getMatrix());
            this.f15366sF.loadIndentity();
            Matrix.translateM(this.f15366sF.getMatrix(), 0, vector3f.getX(), vector3f.getY(), vector3f.getZ());
            float[] fArr3 = new float[16];
            Matrix.multiplyMM(fArr3, matrixf4x4.getMatrix(), this.f15366sF.getMatrix());
            float[] fArr4 = new float[16];
            Matrix.invertM(fArr4, 0, fArr3, 0);
            this.f15366sF.setMatrixValues(fArr4);
            matrixf4x6.setMatrixValues(matrixf4x5.getMatrix());
            return matrixf4x6;
        }
        Matrixf4x4 matrixf4x8 = new Matrixf4x4();
        float[] fArr5 = new float[16];
        Matrix.transposeM(fArr5, 0, this.f15365sE.getMatrix(), 0);
        float[] fArr6 = new float[16];
        Matrix.multiplyMM(fArr6, fArr5, matrixf4x4.getMatrix());
        matrixf4x8.setMatrixValues(fArr6);
        Matrix.transposeM(fArr6, 0, matrixf4x8.getMatrix(), 0);
        float[] fArr7 = new float[16];
        Matrix.multiplyMM(fArr7, fArr6, this.f15366sF.getMatrix());
        matrixf4x6.setMatrixValues(fArr7);
        return matrixf4x6;
    }

    /* JADX INFO: renamed from: a */
    public void m14265a(Track2DStateMessage track2DStateMessage) {
        ITrack2DStateChangedListener iTrack2DStateChangedListener = this.f15358Ap;
        if (iTrack2DStateChangedListener != null) {
            iTrack2DStateChangedListener.onStateChanged(track2DStateMessage, this.f15356AC);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m14256a(float[] fArr, int i10) {
        if (fArr == null || fArr.length != 16) {
            return;
        }
        System.arraycopy(fArr, 0, this.f15369sI, 0, 16);
        this.f15364sD.setMatrixValues(this.f15369sI);
        this.f15370sJ = true;
        this.f15371sK = i10;
        System.arraycopy(fArr, 0, this.f15369sI, 0, 16);
        this.f15364sD.setMatrixValues(this.f15369sI);
        IARRenderer iARRenderer = this.f15359Aw;
        if (iARRenderer != null) {
            iARRenderer.setEnvironmentDataPipKV(ARPScriptEnvironment.KEY_DATA_PIP_IMU, this.f15364sD);
        }
        this.f15370sJ = true;
        this.f15371sK = i10;
        m14259dT();
    }
}
