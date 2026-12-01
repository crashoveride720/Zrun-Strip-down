package com.baidu.p055ar;

import android.opengl.Matrix;
import android.util.Log;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.mx */
/* JADX INFO: loaded from: classes.dex */
public class C3342mx implements InterfaceC3336mr {

    /* JADX INFO: renamed from: Fv */
    private float f15754Fv;

    /* JADX INFO: renamed from: Fw */
    private float f15755Fw;

    /* JADX INFO: renamed from: GD */
    private float[] f15756GD = null;

    /* JADX INFO: renamed from: GE */
    private List<InterfaceC3333mo> f15757GE = new ArrayList();

    /* JADX INFO: renamed from: GF */
    private List<InterfaceC3331mm> f15758GF = new ArrayList();

    /* JADX INFO: renamed from: GG */
    private InterfaceC3331mm f15759GG;

    /* JADX INFO: renamed from: GH */
    private InterfaceC3331mm f15760GH;

    /* JADX INFO: renamed from: GI */
    private InterfaceC3333mo f15761GI;

    /* JADX INFO: renamed from: GJ */
    private C3344mz f15762GJ;

    /* JADX INFO: renamed from: GK */
    private float[] f15763GK;

    /* JADX INFO: renamed from: GL */
    private boolean f15764GL;

    /* JADX INFO: renamed from: GM */
    private InterfaceC3337ms f15765GM;

    /* JADX INFO: renamed from: GN */
    private C3330ml f15766GN;

    public C3342mx() {
        float[] fArr = new float[16];
        this.f15763GK = fArr;
        Matrix.setIdentityM(fArr, 0);
    }

    /* JADX INFO: renamed from: iE */
    private void m14734iE() {
        for (int i10 = 0; i10 < this.f15757GE.size(); i10++) {
            this.f15757GE.get(i10).mo14704p(this.f15763GK);
        }
    }

    /* JADX INFO: renamed from: t */
    private float[] m14735t(float[] fArr) {
        float f10 = fArr[0];
        float f11 = fArr[1];
        float[] fArr2 = {f10, f11};
        float[] fArr3 = {f10, f11 + 1.0f};
        float[] fArr4 = {f10 + 1.0f, f11};
        return new float[]{C3359nn.m14812d(fArr4[0], fArr4[1], fArr2[0], fArr2[1]), C3359nn.m14812d(fArr3[0], fArr3[1], fArr2[0], fArr2[1]), LlmConfig.TEMPERATURE_MIN, 1.0f};
    }

    /* JADX INFO: renamed from: A */
    public float[] m14736A(float[] fArr) {
        return this.f15766GN.m14715s(fArr);
    }

    @Override // com.baidu.p055ar.InterfaceC3336mr
    /* JADX INFO: renamed from: a */
    public void mo14729a(InterfaceC3335mq interfaceC3335mq) {
        if (interfaceC3335mq instanceof C3341mw) {
            C3341mw c3341mw = (C3341mw) interfaceC3335mq;
            this.f15762GJ = c3341mw.m14695in();
            this.f15754Fv = c3341mw.m14696io();
            this.f15755Fw = c3341mw.m14697ip();
            InterfaceC3337ms interfaceC3337ms = this.f15765GM;
            if (interfaceC3337ms != null) {
                interfaceC3337ms.positioningServiceDidupdateGeoLocation(this.f15762GJ);
                this.f15765GM.positioningServiceDidUpdateGeoHeading(this.f15754Fv, this.f15755Fw);
            }
        }
        if (interfaceC3335mq instanceof C3346na) {
            C3346na c3346na = (C3346na) interfaceC3335mq;
            this.f15763GK = c3346na.mo14703it();
            this.f15754Fv = (float) c3346na.f15785GY;
            this.f15755Fw = c3346na.f15781Fw;
            InterfaceC3337ms interfaceC3337ms2 = this.f15765GM;
            if (interfaceC3337ms2 != null) {
                interfaceC3337ms2.positioningServiceDidupdateGeoLocation(this.f15762GJ);
                this.f15765GM.positioningServiceDidUpdateGeoHeading(this.f15754Fv, this.f15755Fw);
                this.f15765GM.positioningServiceDidUpdateLocalTransform(this.f15763GK);
            }
        }
        if (interfaceC3335mq instanceof C3356nk) {
            float[] fArrMo14703it = ((C3356nk) interfaceC3335mq).mo14703it();
            this.f15763GK = fArrMo14703it;
            InterfaceC3337ms interfaceC3337ms3 = this.f15765GM;
            if (interfaceC3337ms3 != null) {
                interfaceC3337ms3.positioningServiceDidUpdateLocalTransform(fArrMo14703it);
            }
        }
        if (interfaceC3335mq instanceof C3357nl) {
            float[] fArrMo14703it2 = ((C3357nl) interfaceC3335mq).mo14703it();
            this.f15763GK = fArrMo14703it2;
            InterfaceC3337ms interfaceC3337ms4 = this.f15765GM;
            if (interfaceC3337ms4 != null) {
                interfaceC3337ms4.positioningServiceDidUpdateLocalTransform(fArrMo14703it2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m14741b(InterfaceC3333mo interfaceC3333mo) {
        if (!this.f15757GE.contains(interfaceC3333mo) || !interfaceC3333mo.mo14702is()) {
            return false;
        }
        this.f15761GI = interfaceC3333mo;
        this.f15763GK = interfaceC3333mo.mo14703it();
        this.f15764GL = true;
        m14734iE();
        if (interfaceC3333mo instanceof C3327mi) {
            C3330ml c3330ml = new C3330ml();
            this.f15766GN = c3330ml;
            c3330ml.m14713q(((C3327mi) interfaceC3333mo).m14705iu());
            this.f15766GN.f15740FM = true;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m14743c(InterfaceC3333mo interfaceC3333mo) {
        if (!this.f15757GE.contains(interfaceC3333mo) || !interfaceC3333mo.mo14702is()) {
            return false;
        }
        if (this.f15761GI == interfaceC3333mo) {
            return true;
        }
        this.f15761GI = interfaceC3333mo;
        if (interfaceC3333mo instanceof C3327mi) {
            C3327mi c3327mi = (C3327mi) interfaceC3333mo;
            if (this.f15764GL && c3327mi.f15729Fy != null) {
                C3330ml c3330ml = new C3330ml();
                this.f15766GN = c3330ml;
                c3330ml.m14713q(c3327mi.m14705iu());
                this.f15766GN.f15740FM = true;
            }
        }
        return true;
    }

    public void clear() {
        List<InterfaceC3333mo> list = this.f15757GE;
        if (list != null) {
            list.clear();
        }
        List<InterfaceC3331mm> list2 = this.f15758GF;
        if (list2 != null) {
            list2.clear();
        }
        List<InterfaceC3331mm> list3 = this.f15758GF;
        if (list3 != null) {
            list3.clear();
        }
        this.f15760GH = null;
        this.f15759GG = null;
        this.f15761GI = null;
        this.f15763GK = null;
        this.f15764GL = false;
        this.f15766GN = null;
        this.f15762GJ = null;
    }

    /* JADX INFO: renamed from: iC */
    public C3344mz m14744iC() {
        if (this.f15766GN == null) {
            return null;
        }
        float[] fArr = this.f15763GK;
        float[] fArr2 = {fArr[12], fArr[13], fArr[14], 1.0f};
        C3344mz c3344mz = new C3344mz();
        float[] fArrM14715s = this.f15766GN.m14715s(fArr2);
        C3328mj c3328mj = new C3328mj();
        c3328mj.f15733FG = fArrM14715s[1];
        c3328mj.f15734FH = fArrM14715s[0];
        c3344mz.f15774GU = c3328mj;
        return c3344mz;
    }

    /* JADX INFO: renamed from: iD */
    public boolean m14745iD() {
        boolean z10;
        if (m14746iq() && m14747is()) {
            float[] fArr = this.f15763GK;
            float f10 = fArr[12];
            float f11 = fArr[13];
            Log.e("GeoLocalTransformx", "x:" + f10 + ", y:" + f11 + ", z:" + fArr[14]);
            float[] fArr2 = this.f15763GK;
            float[] fArr3 = new float[fArr2.length];
            System.arraycopy(fArr2, 0, fArr3, 0, fArr2.length);
            InterfaceC3333mo interfaceC3333mo = this.f15761GI;
            if (interfaceC3333mo instanceof C3327mi) {
                C3330ml c3330ml = new C3330ml();
                this.f15766GN = c3330ml;
                c3330ml.m14713q(((C3327mi) interfaceC3333mo).m14705iu());
                this.f15766GN.f15740FM = true;
                this.f15766GN.f15741FN = (float) ((C3359nn.m14810b((float) (((C3359nn.m14808I(fArr3) - (((double) ((-this.f15754Fv) / 180.0f)) * 3.141592653589793d)) / 180.0d) * 3.141592653589793d)) / 180.0d) * 3.141592653589793d);
                z10 = true;
            } else {
                C3344mz c3344mz = this.f15762GJ;
                if (c3344mz != null && c3344mz.f15774GU.f15733FG > LlmConfig.TEMPERATURE_MIN) {
                    double dM14808I = C3359nn.m14808I(fArr3);
                    Log.e("GeoLocalTransform", "locYaw:" + Math.toDegrees(dM14808I));
                    double d10 = (((double) (-this.f15754Fv)) / 180.0d) * 3.141592653589793d;
                    StringBuilder sb2 = new StringBuilder("geoYaw:");
                    z10 = true;
                    sb2.append(Math.toDegrees(d10));
                    Log.e("GeoLocalTransform", sb2.toString());
                    double dM14810b = (C3359nn.m14810b((float) (((dM14808I - d10) / 3.141592653589793d) * 180.0d)) / 180.0d) * 3.141592653589793d;
                    Log.e("GeoLocalTransform", "diffYaw:" + Math.toDegrees(dM14810b));
                    float[] fArr4 = new float[16];
                    Matrix.setIdentityM(fArr4, 0);
                    Matrix.rotateM(fArr4, 0, (float) ((dM14810b / 3.141592653589793d) * 180.0d), LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f);
                    Log.e("GeoLocalTransform", "latlng:" + this.f15762GJ.f15774GU.f15734FH + SystemInfoUtil.COMMA + this.f15762GJ.f15774GU.f15733FG + ", mGeoHeading:" + this.f15754Fv + ", transform:" + Arrays.toString(this.f15763GK));
                    float[] fArr5 = {f10, f11, LlmConfig.TEMPERATURE_MIN, 1.0f};
                    StringBuilder sb3 = new StringBuilder("T0: ");
                    sb3.append(Arrays.toString(fArr5));
                    Log.e("GeoLocalTransform", sb3.toString());
                    C3328mj c3328mj = this.f15762GJ.f15774GU;
                    float f12 = c3328mj.f15734FH;
                    float f13 = c3328mj.f15733FG;
                    float[] fArr6 = {f12, f13, LlmConfig.TEMPERATURE_MIN, 1.0f};
                    float[] fArrM14735t = m14735t(new float[]{f12, f13});
                    C3330ml c3330ml2 = new C3330ml();
                    this.f15766GN = c3330ml2;
                    c3330ml2.m14712a(fArr4, fArr5, fArr6, fArrM14735t);
                }
            }
            InterfaceC3337ms interfaceC3337ms = this.f15765GM;
            if (interfaceC3337ms != null) {
                interfaceC3337ms.positioningServiceDidUpdateGeoLocalTransform();
            }
            return z10;
        }
        return false;
    }

    /* JADX INFO: renamed from: iq */
    public boolean m14746iq() {
        InterfaceC3331mm interfaceC3331mm = this.f15760GH;
        if (interfaceC3331mm != null) {
            return interfaceC3331mm.mo14698iq();
        }
        return false;
    }

    /* JADX INFO: renamed from: is */
    public boolean m14747is() {
        InterfaceC3333mo interfaceC3333mo = this.f15761GI;
        if (interfaceC3333mo != null) {
            return interfaceC3333mo.mo14702is();
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public float[] m14748r(float[] fArr) {
        C3330ml c3330ml = this.f15766GN;
        if (c3330ml == null) {
            return null;
        }
        return c3330ml.m14714r(new float[]{fArr[0] * 1.0f, fArr[1] * 1.0f, LlmConfig.TEMPERATURE_MIN, 1.0f});
    }

    /* JADX INFO: renamed from: b */
    public boolean m14740b(InterfaceC3331mm interfaceC3331mm) {
        if (!this.f15758GF.contains(interfaceC3331mm) || (interfaceC3331mm.mo14699ir() & EnumC3343my.GeoLocation.f15773Fr) == 0) {
            return false;
        }
        this.f15759GG = interfaceC3331mm;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m14742c(InterfaceC3331mm interfaceC3331mm) {
        if (!this.f15758GF.contains(interfaceC3331mm) || (interfaceC3331mm.mo14699ir() & EnumC3343my.GeoHeading.f15773Fr) == 0) {
            return false;
        }
        this.f15760GH = interfaceC3331mm;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m14737a(InterfaceC3331mm interfaceC3331mm) {
        this.f15758GF.add(interfaceC3331mm);
    }

    /* JADX INFO: renamed from: a */
    public void m14738a(InterfaceC3337ms interfaceC3337ms) {
        this.f15765GM = interfaceC3337ms;
    }

    /* JADX INFO: renamed from: a */
    public boolean m14739a(InterfaceC3333mo interfaceC3333mo) {
        if (!interfaceC3333mo.mo14702is()) {
            return false;
        }
        if (this.f15757GE.contains(interfaceC3333mo)) {
            return true;
        }
        this.f15757GE.add(interfaceC3333mo);
        if (!this.f15764GL) {
            return true;
        }
        interfaceC3333mo.mo14704p(this.f15763GK);
        return true;
    }
}
