package p446l0;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Map;
import p425k0.C15173z;
import p425k0.InterfaceC15128c0;
import p469m0.AbstractC15843e;
import p469m0.AbstractC15845g;
import p469m0.C15842d;
import p630t1.C18595i;
import p742y.C20286d0;
import p742y.C20299g1;
import p742y.C20303h1;
import p742y.InterfaceC20356x1;

/* JADX INFO: renamed from: l0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C15590c extends C15173z {

    /* JADX INFO: renamed from: n */
    public int f83462n = -1;

    /* JADX INFO: renamed from: o */
    public int f83463o = -1;

    /* JADX INFO: renamed from: p */
    public final C20299g1 f83464p;

    /* JADX INFO: renamed from: q */
    public final C20299g1 f83465q;

    public C15590c(C20299g1 c20299g1, C20299g1 c20299g2) {
        this.f83464p = c20299g1;
        this.f83465q = c20299g2;
    }

    /* JADX INFO: renamed from: u */
    public static float[] m80088u(Size size, Size size2, C20299g1 c20299g1) {
        float[] fArrM81015l = C15842d.m81015l();
        float[] fArrM81015l2 = C15842d.m81015l();
        float[] fArrM81015l3 = C15842d.m81015l();
        Matrix.scaleM(fArrM81015l, 0, size.getWidth() / size2.getWidth(), size.getHeight() / size2.getHeight(), 1.0f);
        Matrix.translateM(fArrM81015l2, 0, c20299g1.m95770c() / c20299g1.m95772e(), c20299g1.m95771d() / c20299g1.m95769b(), LlmConfig.TEMPERATURE_MIN);
        Matrix.multiplyMM(fArrM81015l3, 0, fArrM81015l, 0, fArrM81015l2, 0);
        return fArrM81015l3;
    }

    @Override // p425k0.C15173z
    /* JADX INFO: renamed from: h */
    public AbstractC15843e mo78309h(C20286d0 c20286d0, Map<C15842d.e, InterfaceC15128c0> map) throws Throwable {
        AbstractC15843e abstractC15843eMo78309h = super.mo78309h(c20286d0, map);
        this.f83462n = C15842d.m81019p();
        this.f83463o = C15842d.m81019p();
        return abstractC15843eMo78309h;
    }

    @Override // p425k0.C15173z
    /* JADX INFO: renamed from: k */
    public void mo78312k() {
        super.mo78312k();
        this.f83462n = -1;
        this.f83463o = -1;
    }

    /* JADX INFO: renamed from: t */
    public int m80089t(boolean z10) {
        C15842d.m81012i(this.f81937a, true);
        C15842d.m81011h(this.f81939c);
        return z10 ? this.f83462n : this.f83463o;
    }

    /* JADX INFO: renamed from: v */
    public void m80090v(long j10, Surface surface, InterfaceC20356x1 interfaceC20356x1, SurfaceTexture surfaceTexture, SurfaceTexture surfaceTexture2) {
        C15842d.m81012i(this.f81937a, true);
        C15842d.m81011h(this.f81939c);
        AbstractC15845g abstractC15845gM78307f = m78307f(surface);
        if (abstractC15845gM78307f == C15842d.f84102l) {
            abstractC15845gM78307f = m78304c(surface);
            if (abstractC15845gM78307f == null) {
                return;
            } else {
                this.f81938b.put(surface, abstractC15845gM78307f);
            }
        }
        AbstractC15845g abstractC15845g = abstractC15845gM78307f;
        if (surface != this.f81945i) {
            m78310i(abstractC15845g.mo81001a());
            this.f81945i = surface;
        }
        GLES20.glClearColor(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f);
        GLES20.glClear(16384);
        m80091w(abstractC15845g, interfaceC20356x1, surfaceTexture, this.f83464p, this.f83462n, true);
        m80091w(abstractC15845g, interfaceC20356x1, surfaceTexture2, this.f83465q, this.f83463o, true);
        EGLExt.eglPresentationTimeANDROID(this.f81940d, abstractC15845g.mo81001a(), j10);
        if (EGL14.eglSwapBuffers(this.f81940d, abstractC15845g.mo81001a())) {
            return;
        }
        C20303h1.m95795l("DualOpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        m78314m(surface, false);
    }

    /* JADX INFO: renamed from: w */
    public final void m80091w(AbstractC15845g abstractC15845g, InterfaceC20356x1 interfaceC20356x1, SurfaceTexture surfaceTexture, C20299g1 c20299g1, int i10, boolean z10) {
        m78320s(i10);
        GLES20.glViewport(0, 0, abstractC15845g.mo81003c(), abstractC15845g.mo81002b());
        GLES20.glScissor(0, 0, abstractC15845g.mo81003c(), abstractC15845g.mo81002b());
        float[] fArr = new float[16];
        surfaceTexture.getTransformMatrix(fArr);
        float[] fArr2 = new float[16];
        interfaceC20356x1.mo78257o(fArr2, fArr, z10);
        C15842d.f fVar = (C15842d.f) C18595i.m90007g(this.f81947k);
        if (fVar instanceof C15842d.g) {
            ((C15842d.g) fVar).m81039h(fArr2);
        }
        fVar.m81035e(m80088u(new Size((int) (abstractC15845g.mo81003c() * c20299g1.m95772e()), (int) (abstractC15845g.mo81002b() * c20299g1.m95769b())), new Size(abstractC15845g.mo81003c(), abstractC15845g.mo81002b()), c20299g1));
        fVar.m81034d(c20299g1.m95768a());
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        GLES20.glDrawArrays(5, 0, 4);
        C15842d.m81010g("glDrawArrays");
        GLES20.glDisable(3042);
    }
}
