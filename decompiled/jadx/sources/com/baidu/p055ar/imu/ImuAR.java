package com.baidu.p055ar.imu;

import com.baidu.p055ar.ARType;
import com.baidu.p055ar.AbstractC3049d;
import com.baidu.p055ar.C2990bk;
import com.baidu.p055ar.C3128fh;
import com.baidu.p055ar.C3132fk;
import com.baidu.p055ar.C3264kf;
import com.baidu.p055ar.EnumC3124fd;
import com.baidu.p055ar.InterfaceC3129fi;
import com.baidu.p055ar.InterfaceC3141ft;
import com.baidu.p055ar.arplay.core.engine.ARPScriptEnvironment;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.p055ar.arplay.representation.Matrix;
import com.baidu.p055ar.arplay.representation.Matrixf4x4;
import com.baidu.p055ar.arplay.representation.Quaternion;
import com.baidu.p055ar.arplay.representation.Vector3f;
import com.baidu.p055ar.arplay.representation.Vector4f;
import com.baidu.p055ar.arrender.IARRenderer;
import com.baidu.p055ar.bean.ARConfig;
import com.baidu.p055ar.statistic.StatisticApi;
import com.baidu.p055ar.statistic.StatisticConstants;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ImuAR extends AbstractC3049d implements InterfaceC3129fi {
    private static final String TAG = "ImuAR";

    /* JADX INFO: renamed from: sB */
    private InterfaceC3141ft f15258sB;

    /* JADX INFO: renamed from: sC */
    private C3132fk f15259sC;

    /* JADX INFO: renamed from: sD */
    private Matrixf4x4 f15260sD = new Matrixf4x4();

    /* JADX INFO: renamed from: sE */
    private Matrixf4x4 f15261sE = new Matrixf4x4();

    /* JADX INFO: renamed from: sF */
    private Matrixf4x4 f15262sF = new Matrixf4x4();

    /* JADX INFO: renamed from: sG */
    private Matrixf4x4 f15263sG = new Matrixf4x4();

    /* JADX INFO: renamed from: sH */
    private boolean f15264sH = true;

    /* JADX INFO: renamed from: sI */
    private float[] f15265sI = new float[16];

    /* JADX INFO: renamed from: sJ */
    private boolean f15266sJ = false;

    /* JADX INFO: renamed from: sK */
    private int f15267sK = 0;

    /* JADX INFO: renamed from: sL */
    private boolean f15268sL = false;

    /* JADX INFO: renamed from: sM */
    private boolean f15269sM = false;

    /* JADX INFO: renamed from: sN */
    private boolean f15270sN = false;

    /* JADX INFO: renamed from: sO */
    private boolean f15271sO = false;

    /* JADX INFO: renamed from: a */
    private Matrixf4x4 m14187a(Matrixf4x4 matrixf4x4, Matrixf4x4 matrixf4x5, Vector3f vector3f) {
        Matrixf4x4 matrixf4x6 = new Matrixf4x4();
        if (this.f15267sK != 1) {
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
        if (this.f15264sH) {
            this.f15264sH = false;
            this.f15261sE.setMatrixValues(matrixf4x4.getMatrix());
            this.f15262sF.loadIndentity();
            Matrix.translateM(this.f15262sF.getMatrix(), 0, vector3f.getX(), vector3f.getY(), vector3f.getZ());
            float[] fArr3 = new float[16];
            Matrix.multiplyMM(fArr3, matrixf4x4.getMatrix(), this.f15262sF.getMatrix());
            float[] fArr4 = new float[16];
            Matrix.invertM(fArr4, 0, fArr3, 0);
            this.f15262sF.setMatrixValues(fArr4);
            matrixf4x6.setMatrixValues(matrixf4x5.getMatrix());
            return matrixf4x6;
        }
        Matrixf4x4 matrixf4x8 = new Matrixf4x4();
        float[] fArr5 = new float[16];
        Matrix.transposeM(fArr5, 0, this.f15261sE.getMatrix(), 0);
        float[] fArr6 = new float[16];
        Matrix.multiplyMM(fArr6, fArr5, matrixf4x4.getMatrix());
        matrixf4x8.setMatrixValues(fArr6);
        Matrix.transposeM(fArr6, 0, matrixf4x8.getMatrix(), 0);
        float[] fArr7 = new float[16];
        Matrix.multiplyMM(fArr7, fArr6, this.f15262sF.getMatrix());
        matrixf4x6.setMatrixValues(fArr7);
        return matrixf4x6;
    }

    /* JADX INFO: renamed from: b */
    private void m14195b(Matrixf4x4 matrixf4x4) {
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
    private Matrixf4x4 m14197c(Matrixf4x4 matrixf4x4) {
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

    /* JADX INFO: renamed from: dS */
    private void m14198dS() {
        if (this.f15258sB == null) {
            this.f15258sB = new InterfaceC3141ft() { // from class: com.baidu.ar.imu.ImuAR.1
                @Override // com.baidu.p055ar.InterfaceC3141ft
                /* JADX INFO: renamed from: a */
                public void mo13283a(int i10, int i11, HashMap<String, Object> map) {
                    boolean z10 = false;
                    if (i10 != 305) {
                        if (i10 == 306 && (map.get("is_mirrored") instanceof Integer)) {
                            ImuAR.this.f15271sO = ((Integer) map.get("is_mirrored")).intValue() == 1;
                            return;
                        }
                        return;
                    }
                    if (map != null && map.containsKey("with_interaction") && ((Integer) map.get("with_interaction")).intValue() != 0) {
                        z10 = true;
                    }
                    ImuAR.this.f15270sN = true;
                    if (z10 || ImuAR.this.m13404t() == null) {
                        return;
                    }
                    ImuAR.this.m13404t().sceneRelocate();
                }

                @Override // com.baidu.p055ar.InterfaceC3141ft
                /* JADX INFO: renamed from: q */
                public List<Integer> mo13284q() {
                    return Arrays.asList(Integer.valueOf(ARPMessageType.MSG_TYPE_IMU_MIRROR_DATA), 305);
                }
            };
        }
        m13388a(this.f15258sB);
    }

    /* JADX INFO: renamed from: dT */
    private void m14199dT() {
        IARRenderer iARRendererM13404t = m13404t();
        if (this.f15266sJ && !this.f15268sL) {
            this.f15268sL = true;
            m13393b(ARPMessageType.MSG_OPEN_OFFSCREEN_UPDATE, (HashMap<String, Object>) null);
            if (iARRendererM13404t != null) {
                this.f15269sM = iARRendererM13404t.isDriverdByARPVersion();
            }
        }
        if (iARRendererM13404t != null) {
            Matrixf4x4 initialTransform = iARRendererM13404t.getInitialTransform();
            Vector3f vector3fM14189a = m14189a(initialTransform);
            Matrixf4x4 matrixf4x4M14187a = m14187a(m14188a(vector3fM14189a), initialTransform, vector3fM14189a);
            if (this.f15271sO) {
                m14195b(matrixf4x4M14187a);
            }
            C3132fk c3132fk = this.f15259sC;
            if (c3132fk != null && c3132fk.m13715dX() == EnumC3124fd.WORLD && this.f15269sM) {
                matrixf4x4M14187a = m14197c(matrixf4x4M14187a);
            }
            C2990bk c2990bk = new C2990bk();
            c2990bk.m14756u("ability_imu");
            c2990bk.setMatrix(matrixf4x4M14187a.getMatrix());
            iARRendererM13404t.setOffScreenGuideWork(true);
            iARRendererM13404t.updateRenderCameraData(c2990bk);
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3129fi
    public void onImuUpdate(C3128fh c3128fh) {
        if (c3128fh != null) {
            m14192a(c3128fh.getMatrix(), c3128fh.m13704dU());
        }
    }

    @Override // com.baidu.p055ar.AbstractC3049d
    public void release() {
        C3264kf.m14459c(TAG, "release()");
        m13386a((InterfaceC3129fi) this);
        HashMap<String, Object> map = new HashMap<>();
        map.put("succeeded", 1);
        m13393b(304, map);
        m13394b(this.f15258sB);
        this.f15259sC = null;
        super.release();
    }

    @Override // com.baidu.p055ar.AbstractC3049d
    public void setup(HashMap<String, Object> map) {
        int iFloatValue;
        super.setup(map);
        if (map != null && map.containsKey("type")) {
            C3264kf.m14459c(TAG, "setup() luaParams = " + map.toString());
            Object obj = map.get("type");
            int iFloatValue2 = 0;
            if (obj instanceof Integer) {
                iFloatValue = ((Integer) obj).intValue();
            } else {
                iFloatValue = obj instanceof Float ? (int) ((Float) obj).floatValue() : 0;
            }
            if (map.containsKey("init_pos")) {
                Object obj2 = map.get("init_pos");
                if (obj2 instanceof Integer) {
                    iFloatValue2 = ((Integer) obj2).intValue();
                } else if (obj2 instanceof Float) {
                    iFloatValue2 = (int) ((Float) obj2).floatValue();
                }
            }
            C3132fk c3132fk = new C3132fk();
            this.f15259sC = c3132fk;
            c3132fk.m13714a(EnumC3124fd.m13695A(iFloatValue));
            this.f15259sC.m13713C(iFloatValue2);
            m13391a(this.f15259sC, this);
            m14198dS();
            IARRenderer iARRendererM13404t = m13404t();
            if (iARRendererM13404t != null) {
                iARRendererM13404t.updateDeviceOrientation();
                if (this.f15259sC.m13715dX() == EnumC3124fd.RELATIVE) {
                    iARRendererM13404t.calibrationTouchAngle();
                }
                iARRendererM13404t.setImuType(this.f15259sC.m13715dX());
            }
            HashMap<String, Object> map2 = new HashMap<>();
            map2.put("succeeded", 1);
            m13393b(302, map2);
        }
        if (ARConfig.getARType() == ARType.IMU.getTypeValue()) {
            StatisticApi.onEvent(StatisticConstants.IMU_SET_SUCCESS);
        }
    }

    /* JADX INFO: renamed from: a */
    private Matrixf4x4 m14188a(Vector3f vector3f) {
        Matrixf4x4 matrixf4x4 = new Matrixf4x4();
        matrixf4x4.setMatrixValues(this.f15260sD.getMatrix());
        matrixf4x4.transpose();
        if (this.f15270sN) {
            m14191a(matrixf4x4, vector3f);
        }
        float[] fArr = new float[16];
        Matrix.multiplyMM(fArr, this.f15263sG.getMatrix(), matrixf4x4.getMatrix());
        matrixf4x4.setMatrixValues(fArr);
        return matrixf4x4;
    }

    /* JADX INFO: renamed from: a */
    private Vector3f m14189a(Matrixf4x4 matrixf4x4) {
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
    private void m14191a(Matrixf4x4 matrixf4x4, Vector3f vector3f) {
        this.f15270sN = false;
        if (this.f15267sK == 1) {
            this.f15261sE.setMatrixValues(matrixf4x4.getMatrix());
            Matrixf4x4 matrixf4x5 = new Matrixf4x4();
            matrixf4x5.setW0(vector3f.m13000x());
            matrixf4x5.setW1(vector3f.m13002y());
            matrixf4x5.setW2(vector3f.m13004z());
            float[] fArr = new float[16];
            Matrix.multiplyMM(fArr, matrixf4x4.getMatrix(), matrixf4x5.getMatrix());
            float[] fArr2 = new float[16];
            Matrix.invertM(fArr2, 0, fArr, 0);
            this.f15262sF.setMatrixValues(fArr2);
            return;
        }
        float[] fArr3 = new float[16];
        Matrix.transposeM(fArr3, 0, matrixf4x4.getMatrix(), 0);
        this.f15263sG.setMatrixValues(fArr3);
    }

    /* JADX INFO: renamed from: a */
    private void m14192a(float[] fArr, int i10) {
        if (fArr == null || fArr.length != 16) {
            return;
        }
        System.arraycopy(fArr, 0, this.f15265sI, 0, 16);
        this.f15260sD.setMatrixValues(this.f15265sI);
        this.f15266sJ = true;
        this.f15267sK = i10;
        System.arraycopy(fArr, 0, this.f15265sI, 0, 16);
        this.f15260sD.setMatrixValues(this.f15265sI);
        IARRenderer iARRendererM13404t = m13404t();
        if (iARRendererM13404t != null) {
            iARRendererM13404t.setEnvironmentDataPipKV(ARPScriptEnvironment.KEY_DATA_PIP_IMU, this.f15260sD);
        }
        this.f15266sJ = true;
        this.f15267sK = i10;
        m14199dT();
    }
}
