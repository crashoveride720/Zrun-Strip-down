package p718x2;

import android.content.Context;
import android.opengl.GLES20;
import androidx.media3.effect.AbstractC1076a;
import java.io.IOException;
import p567q2.C17581q0;
import p631t2.C18617j0;
import p631t2.C18630q;
import p631t2.C18632r;

/* JADX INFO: renamed from: x2.j1 */
/* JADX INFO: loaded from: classes.dex */
public class C19868j1 extends AbstractC1076a {

    /* JADX INFO: renamed from: h */
    public final C18630q f98708h;

    public C19868j1(Context context, int i10, boolean z10) throws C17581q0 {
        super(z10, i10);
        try {
            C18630q c18630q = new C18630q(context, "shaders/vertex_shader_transformation_es2.glsl", "shaders/fragment_shader_transformation_es2.glsl");
            this.f98708h = c18630q;
            float[] fArrM90297g = C18632r.m90297g();
            c18630q.m90255m("uTexTransformationMatrix", fArrM90297g);
            c18630q.m90255m("uTransformationMatrix", fArrM90297g);
            c18630q.m90255m("uRgbMatrix", fArrM90297g);
            c18630q.m90252j("aFramePosition", C18632r.m90281K(), 4);
        } catch (IOException | C18632r.a e10) {
            throw C17581q0.m85838a(e10);
        }
    }

    @Override // androidx.media3.effect.AbstractC1076a
    /* JADX INFO: renamed from: d */
    public C18617j0 mo5577d(int i10, int i11) {
        return new C18617j0(i10, i11);
    }

    @Override // androidx.media3.effect.AbstractC1076a
    /* JADX INFO: renamed from: k */
    public void mo5582k(int i10, long j10) throws C17581q0 {
        try {
            this.f98708h.m90260r();
            this.f98708h.m90258p("uTexSampler", i10, 0);
            this.f98708h.m90250e();
            GLES20.glDrawArrays(5, 0, 4);
        } catch (C18632r.a e10) {
            throw C17581q0.m85838a(e10);
        }
    }

    @Override // androidx.media3.effect.AbstractC1076a, androidx.media3.effect.InterfaceC1084i
    public void release() throws C17581q0 {
        super.release();
        try {
            this.f98708h.m90251f();
        } catch (C18632r.a e10) {
            throw new C17581q0(e10);
        }
    }
}
