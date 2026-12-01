package com.baidu.p055ar;

import android.text.TextUtils;
import com.baidu.p055ar.arplay.core.engine.ARPScriptEnvironment;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.p055ar.arplay.representation.Matrix;
import com.baidu.p055ar.arplay.representation.Matrixf4x4;
import com.baidu.p055ar.arplay.representation.Quaternion;
import com.baidu.p055ar.arplay.representation.Vector3f;
import com.baidu.p055ar.arrender.IARRenderer;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.ar.lp */
/* JADX INFO: loaded from: classes.dex */
public class C3304lp implements InterfaceC3301lm {

    /* JADX INFO: renamed from: Aw */
    private IARRenderer f15623Aw;

    /* JADX INFO: renamed from: Ej */
    private C3287lb f15624Ej;

    /* JADX INFO: renamed from: Ek */
    private InterfaceC3288lc f15625Ek;

    /* JADX INFO: renamed from: El */
    private InterfaceC3283ky f15626El;

    /* JADX INFO: renamed from: Em */
    private boolean f15627Em = true;

    /* JADX INFO: renamed from: En */
    private int f15628En = 0;

    /* JADX INFO: renamed from: Eo */
    private volatile Runnable f15629Eo;
    private int mPreviewHeight;
    private int mPreviewWidth;

    public C3304lp(IARRenderer iARRenderer, C3287lb c3287lb, InterfaceC3288lc interfaceC3288lc, InterfaceC3283ky interfaceC3283ky) {
        this.f15623Aw = iARRenderer;
        this.f15624Ej = c3287lb;
        this.f15625Ek = interfaceC3288lc;
        this.f15626El = interfaceC3283ky;
    }

    /* JADX INFO: renamed from: hT */
    private boolean m14614hT() {
        if (this.f15628En == 0) {
            this.f15628En = this.f15623Aw.isDriverdByARPVersion() ? 1 : -1;
        }
        return this.f15628En == 1;
    }

    /* JADX INFO: renamed from: k */
    private float[] m14615k(float[] fArr) {
        if (fArr == null || fArr.length != 16) {
            return null;
        }
        Matrixf4x4 matrixf4x4 = new Matrixf4x4();
        Matrixf4x4 matrixf4x5 = new Matrixf4x4();
        Matrix.invertM(matrixf4x4.getMatrix(), 0, fArr, 0);
        matrixf4x5.setMatrixValues(matrixf4x4.getMatrix());
        Quaternion quaternion = new Quaternion();
        quaternion.setAxisAngle(new Vector3f(1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN), -90.0f);
        Matrix.multiplyMM(matrixf4x4.getMatrix(), quaternion.getMatrix4x4().getMatrix(), matrixf4x5.getMatrix());
        Matrixf4x4 matrixf4x6 = new Matrixf4x4();
        Matrix.invertM(matrixf4x6.getMatrix(), 0, matrixf4x4.getMatrix(), 0);
        return matrixf4x6.getMatrix();
    }

    /* JADX INFO: renamed from: n */
    private void m14616n(int i10, int i11) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("id", 4101);
        map.put("guideDirection", Integer.valueOf(i11));
        map.put("switchGuide", Integer.valueOf(i10));
        this.f15626El.mo14558d(map);
    }

    @Override // com.baidu.p055ar.InterfaceC3301lm
    /* JADX INFO: renamed from: a */
    public void mo14603a(C3299lk c3299lk) {
        float f10;
        C3304lp c3304lp;
        Runnable runnable;
        if (c3299lk == null) {
            return;
        }
        boolean z10 = c3299lk.f15617Ei;
        float f11 = c3299lk.f15618x;
        if (z10) {
            int[] iArrMo14605a = mo14605a(f11, c3299lk.f15619y);
            f11 = iArrMo14605a[0];
            f10 = iArrMo14605a[1];
        } else {
            f10 = c3299lk.f15619y;
        }
        String strMo14602a = mo14602a(this.f15624Ej);
        int i10 = c3299lk.type;
        if (i10 == 3) {
            this.f15625Ek.mo14584hM();
            c3304lp = this;
            c3304lp.mo14604a(strMo14602a, (int) f11, (int) f10, null, (int) c3299lk.f15616Eh);
            runnable = new Runnable() { // from class: com.baidu.ar.lp.1
                @Override // java.lang.Runnable
                public void run() {
                    if (C3304lp.this.f15623Aw != null) {
                        C3304lp.this.f15623Aw.sceneRotateToCamera();
                    }
                }
            };
        } else {
            c3304lp = this;
            if (i10 != 2) {
                return;
            }
            c3304lp.f15625Ek.mo14584hM();
            c3304lp.mo14604a(strMo14602a, (int) f11, (int) f10, null, (int) c3299lk.f15616Eh);
            runnable = new Runnable() { // from class: com.baidu.ar.lp.2
                @Override // java.lang.Runnable
                public void run() {
                    if (C3304lp.this.f15623Aw != null) {
                        C3304lp.this.f15623Aw.sceneWorldPositionToOrigin();
                    }
                }
            };
        }
        c3304lp.f15629Eo = runnable;
    }

    @Override // com.baidu.p055ar.InterfaceC3301lm
    /* JADX INFO: renamed from: hP */
    public void mo14606hP() {
        m14616n(1, 0);
    }

    @Override // com.baidu.p055ar.InterfaceC3301lm
    /* JADX INFO: renamed from: hQ */
    public void mo14607hQ() {
        m14616n(1, 1);
    }

    @Override // com.baidu.p055ar.InterfaceC3301lm
    /* JADX INFO: renamed from: hR */
    public void mo14608hR() {
        m14616n(0, 1);
    }

    @Override // com.baidu.p055ar.InterfaceC3301lm
    /* JADX INFO: renamed from: hS */
    public void mo14609hS() {
        this.f15623Aw.setOffScreenGuideWork(true);
    }

    @Override // com.baidu.p055ar.InterfaceC3301lm
    /* JADX INFO: renamed from: j */
    public void mo14610j(float[] fArr) {
        if (this.f15623Aw == null || fArr == null || fArr.length != 16) {
            return;
        }
        if (this.f15629Eo != null) {
            this.f15629Eo.run();
            this.f15629Eo = null;
        }
        this.f15623Aw.setEnvironmentDataPipKV(ARPScriptEnvironment.KEY_DATA_PIP_SLAM, fArr);
        if (this.f15627Em) {
            this.f15627Em = false;
            this.f15626El.mo14557b(ARPMessageType.MSG_OPEN_OFFSCREEN_UPDATE, null);
        }
        if (m14614hT()) {
            fArr = m14615k(fArr);
        }
        C2990bk c2990bk = new C2990bk();
        c2990bk.m14756u("ability_vo");
        c2990bk.setMatrix(fArr);
        this.f15623Aw.updateRenderCameraData(c2990bk);
    }

    @Override // com.baidu.p055ar.InterfaceC3301lm
    public void release() {
        this.f15625Ek = null;
        this.f15629Eo = null;
        this.f15623Aw = null;
        this.f15626El = null;
    }

    public void setPreviewSize(int i10, int i11) {
        this.mPreviewWidth = i10;
        this.mPreviewHeight = i11;
    }

    @Override // com.baidu.p055ar.InterfaceC3301lm
    /* JADX INFO: renamed from: a */
    public String mo14602a(C3287lb c3287lb) {
        return (c3287lb == null || TextUtils.isEmpty(c3287lb.getId())) ? "slam_model_1" : c3287lb.getId();
    }

    @Override // com.baidu.p055ar.InterfaceC3301lm
    /* JADX INFO: renamed from: a */
    public void mo14604a(String str, int i10, int i11, float[] fArr, float f10) {
        InterfaceC3288lc interfaceC3288lc = this.f15625Ek;
        if (interfaceC3288lc != null) {
            interfaceC3288lc.insertModel(str, i10, i11, fArr, f10);
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3301lm
    /* JADX INFO: renamed from: a */
    public int[] mo14605a(float f10, float f11) {
        int[] iArr = new int[2];
        if (this.mPreviewWidth != 0) {
            iArr[1] = this.mPreviewHeight - ((int) (f10 * 720.0f));
            iArr[0] = (int) (f11 * 1280.0f);
            return iArr;
        }
        iArr[1] = 640;
        iArr[0] = 360;
        return iArr;
    }
}
