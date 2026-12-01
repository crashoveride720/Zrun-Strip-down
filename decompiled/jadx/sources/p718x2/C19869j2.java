package p718x2;

import android.opengl.Matrix;
import android.util.Pair;
import com.zijun.voicelib.llm.LlmConfig;
import p567q2.InterfaceC17553c0;
import p631t2.C18598a;
import p631t2.C18617j0;
import p631t2.C18632r;

/* JADX INFO: renamed from: x2.j2 */
/* JADX INFO: loaded from: classes.dex */
public class C19869j2 {

    /* JADX INFO: renamed from: j */
    public C18617j0 f98718j;

    /* JADX INFO: renamed from: b */
    public final float[] f98710b = C18632r.m90297g();

    /* JADX INFO: renamed from: a */
    public final float[] f98709a = C18632r.m90297g();

    /* JADX INFO: renamed from: e */
    public final float[] f98713e = C18632r.m90297g();

    /* JADX INFO: renamed from: f */
    public final float[] f98714f = C18632r.m90297g();

    /* JADX INFO: renamed from: c */
    public final float[] f98711c = C18632r.m90297g();

    /* JADX INFO: renamed from: d */
    public final float[] f98712d = C18632r.m90297g();

    /* JADX INFO: renamed from: g */
    public final float[] f98715g = C18632r.m90297g();

    /* JADX INFO: renamed from: h */
    public final float[] f98716h = C18632r.m90297g();

    /* JADX INFO: renamed from: i */
    public final float[] f98717i = C18632r.m90297g();

    /* JADX INFO: renamed from: a */
    public void m94498a(C18617j0 c18617j0) {
        this.f98718j = c18617j0;
    }

    /* JADX INFO: renamed from: b */
    public float[] m94499b(C18617j0 c18617j0, InterfaceC17553c0 interfaceC17553c0) {
        m94500c();
        Pair<Float, Float> pairM85641e = interfaceC17553c0.m85641e();
        Matrix.translateM(this.f98709a, 0, ((Float) pairM85641e.first).floatValue(), ((Float) pairM85641e.second).floatValue(), LlmConfig.TEMPERATURE_MIN);
        C18598a.m90020i(this.f98718j);
        Matrix.scaleM(this.f98710b, 0, c18617j0.m90172b() / this.f98718j.m90172b(), c18617j0.m90171a() / this.f98718j.m90171a(), 1.0f);
        Pair<Float, Float> scale = interfaceC17553c0.getScale();
        Matrix.scaleM(this.f98711c, 0, ((Float) scale.first).floatValue(), ((Float) scale.second).floatValue(), 1.0f);
        Matrix.invertM(this.f98712d, 0, this.f98711c, 0);
        Pair<Float, Float> pairM85642f = interfaceC17553c0.m85642f();
        Matrix.translateM(this.f98713e, 0, ((Float) pairM85642f.first).floatValue() * (-1.0f), ((Float) pairM85642f.second).floatValue() * (-1.0f), LlmConfig.TEMPERATURE_MIN);
        Matrix.rotateM(this.f98714f, 0, interfaceC17553c0.m85639c(), LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f);
        Matrix.scaleM(this.f98715g, 0, c18617j0.m90171a() / c18617j0.m90172b(), 1.0f, 1.0f);
        Matrix.invertM(this.f98716h, 0, this.f98715g, 0);
        float[] fArr = this.f98717i;
        Matrix.multiplyMM(fArr, 0, fArr, 0, this.f98709a, 0);
        float[] fArr2 = this.f98717i;
        Matrix.multiplyMM(fArr2, 0, fArr2, 0, this.f98710b, 0);
        float[] fArr3 = this.f98717i;
        Matrix.multiplyMM(fArr3, 0, fArr3, 0, this.f98711c, 0);
        float[] fArr4 = this.f98717i;
        Matrix.multiplyMM(fArr4, 0, fArr4, 0, this.f98713e, 0);
        float[] fArr5 = this.f98717i;
        Matrix.multiplyMM(fArr5, 0, fArr5, 0, this.f98712d, 0);
        float[] fArr6 = this.f98717i;
        Matrix.multiplyMM(fArr6, 0, fArr6, 0, this.f98715g, 0);
        float[] fArr7 = this.f98717i;
        Matrix.multiplyMM(fArr7, 0, fArr7, 0, this.f98714f, 0);
        float[] fArr8 = this.f98717i;
        Matrix.multiplyMM(fArr8, 0, fArr8, 0, this.f98716h, 0);
        float[] fArr9 = this.f98717i;
        Matrix.multiplyMM(fArr9, 0, fArr9, 0, this.f98711c, 0);
        return this.f98717i;
    }

    /* JADX INFO: renamed from: c */
    public final void m94500c() {
        C18632r.m90290T(this.f98710b);
        C18632r.m90290T(this.f98709a);
        C18632r.m90290T(this.f98713e);
        C18632r.m90290T(this.f98711c);
        C18632r.m90290T(this.f98712d);
        C18632r.m90290T(this.f98714f);
        C18632r.m90290T(this.f98715g);
        C18632r.m90290T(this.f98716h);
        C18632r.m90290T(this.f98717i);
    }
}
