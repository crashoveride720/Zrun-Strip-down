package p718x2;

import android.content.Context;
import android.graphics.Gainmap;
import android.graphics.Matrix;
import android.opengl.GLES20;
import android.os.Build;
import androidx.media3.effect.AbstractC1076a;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import kg.AbstractC15407z;
import p567q2.C17564i;
import p567q2.C17581q0;
import p614rp.C18248r0;
import p631t2.C18598a;
import p631t2.C18617j0;
import p631t2.C18630q;
import p631t2.C18632r;

/* JADX INFO: renamed from: x2.t */
/* JADX INFO: loaded from: classes.dex */
public final class C19906t extends AbstractC1076a implements InterfaceC19895q0, InterfaceC19881m2 {

    /* JADX INFO: renamed from: x */
    public static final AbstractC15407z<float[]> f98784x = AbstractC15407z.m79723G(new float[]{-1.0f, -1.0f, LlmConfig.TEMPERATURE_MIN, 1.0f}, new float[]{-1.0f, 1.0f, LlmConfig.TEMPERATURE_MIN, 1.0f}, new float[]{1.0f, 1.0f, LlmConfig.TEMPERATURE_MIN, 1.0f}, new float[]{1.0f, -1.0f, LlmConfig.TEMPERATURE_MIN, 1.0f});

    /* JADX INFO: renamed from: y */
    public static final float[] f98785y = {1.0f, 1.0f, 1.0f, LlmConfig.TEMPERATURE_MIN, -0.1646f, 1.8814f, 1.4746f, -0.5714f, LlmConfig.TEMPERATURE_MIN};

    /* JADX INFO: renamed from: z */
    public static final float[] f98786z = {1.1689f, 1.1689f, 1.1689f, LlmConfig.TEMPERATURE_MIN, -0.1881f, 2.1502f, 1.6853f, -0.653f, LlmConfig.TEMPERATURE_MIN};

    /* JADX INFO: renamed from: h */
    public final C18630q f98787h;

    /* JADX INFO: renamed from: i */
    public final AbstractC15407z<InterfaceC19924x1> f98788i;

    /* JADX INFO: renamed from: j */
    public final AbstractC15407z<InterfaceC19885n2> f98789j;

    /* JADX INFO: renamed from: k */
    public final boolean f98790k;

    /* JADX INFO: renamed from: l */
    public final float[][] f98791l;

    /* JADX INFO: renamed from: m */
    public final float[][] f98792m;

    /* JADX INFO: renamed from: n */
    public final float[] f98793n;

    /* JADX INFO: renamed from: o */
    public final float[] f98794o;

    /* JADX INFO: renamed from: p */
    public final float[] f98795p;

    /* JADX INFO: renamed from: q */
    public final int f98796q;

    /* JADX INFO: renamed from: r */
    public AbstractC15407z<float[]> f98797r;

    /* JADX INFO: renamed from: s */
    public Gainmap f98798s;

    /* JADX INFO: renamed from: t */
    public int f98799t;

    /* JADX INFO: renamed from: u */
    public int f98800u;

    /* JADX INFO: renamed from: v */
    public boolean f98801v;

    /* JADX INFO: renamed from: w */
    public boolean f98802w;

    public C19906t(C18630q c18630q, AbstractC15407z<InterfaceC19924x1> abstractC15407z, AbstractC15407z<InterfaceC19885n2> abstractC15407z2, int i10, boolean z10) {
        super(z10, 1);
        this.f98787h = c18630q;
        this.f98800u = i10;
        this.f98788i = abstractC15407z;
        this.f98789j = abstractC15407z2;
        this.f98790k = z10;
        int[] iArr = {abstractC15407z.size(), 16};
        Class cls = Float.TYPE;
        this.f98791l = (float[][]) Array.newInstance((Class<?>) cls, iArr);
        this.f98792m = (float[][]) Array.newInstance((Class<?>) cls, abstractC15407z2.size(), 16);
        this.f98793n = C18632r.m90297g();
        this.f98794o = C18632r.m90297g();
        this.f98795p = new float[16];
        this.f98797r = f98784x;
        this.f98799t = -1;
        int iMax = 9729;
        for (int i11 = 0; i11 < abstractC15407z.size(); i11++) {
            iMax = Math.max(iMax, abstractC15407z.get(i11).mo94503c());
        }
        this.f98796q = iMax;
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ Matrix m94526p(long j10) {
        Matrix matrix = new Matrix();
        matrix.setScale(1.0f, -1.0f);
        return matrix;
    }

    /* JADX INFO: renamed from: q */
    public static C19906t m94527q(Context context, List<InterfaceC19924x1> list, List<InterfaceC19885n2> list2, boolean z10) throws C17581q0 {
        return new C19906t(m94529s(context, "shaders/vertex_shader_transformation_es2.glsl", list2.isEmpty() ? "shaders/fragment_shader_copy_es2.glsl" : "shaders/fragment_shader_transformation_es2.glsl"), AbstractC15407z.m79735w(list), AbstractC15407z.m79735w(list2), 1, z10);
    }

    /* JADX INFO: renamed from: r */
    public static C19906t m94528r(Context context, List<InterfaceC19924x1> list, List<InterfaceC19885n2> list2, C17564i c17564i, int i10) throws C17581q0 {
        String str;
        boolean zM85714i = C17564i.m85714i(c17564i);
        boolean z10 = i10 == 2;
        String str2 = zM85714i ? "shaders/vertex_shader_transformation_es3.glsl" : "shaders/vertex_shader_transformation_es2.glsl";
        if (zM85714i) {
            str = "shaders/fragment_shader_oetf_es3.glsl";
        } else if (z10) {
            str = "shaders/fragment_shader_transformation_sdr_oetf_es2.glsl";
        } else {
            str = list2.isEmpty() ? "shaders/fragment_shader_copy_es2.glsl" : "shaders/fragment_shader_transformation_es2.glsl";
        }
        C18630q c18630qM94529s = m94529s(context, str2, str);
        int i11 = c17564i.f89489c;
        if (zM85714i) {
            C18598a.m90012a(i11 == 7 || i11 == 6);
            c18630qM94529s.m90257o("uOutputColorTransfer", i11);
        } else if (z10) {
            C18598a.m90012a(i11 == 3 || i11 == 10);
            c18630qM94529s.m90257o("uOutputColorTransfer", i11);
        }
        return new C19906t(c18630qM94529s, AbstractC15407z.m79735w(list), AbstractC15407z.m79735w(list2), c17564i.f89489c, zM85714i);
    }

    /* JADX INFO: renamed from: s */
    public static C18630q m94529s(Context context, String str, String str2) throws C17581q0 {
        try {
            C18630q c18630q = new C18630q(context, str, str2);
            c18630q.m90255m("uTexTransformationMatrix", C18632r.m90297g());
            return c18630q;
        } catch (IOException | C18632r.a e10) {
            throw new C17581q0(e10);
        }
    }

    /* JADX INFO: renamed from: t */
    public static C19906t m94530t(Context context, C17564i c17564i, C17564i c17564i2, int i10, boolean z10) throws C17581q0 {
        boolean zM85714i = C17564i.m85714i(c17564i);
        C18630q c18630qM94529s = m94529s(context, zM85714i ? "shaders/vertex_shader_transformation_es3.glsl" : "shaders/vertex_shader_transformation_es2.glsl", zM85714i ? "shaders/fragment_shader_transformation_external_yuv_es3.glsl" : "shaders/fragment_shader_transformation_sdr_external_es2.glsl");
        if (zM85714i) {
            if (!C18632r.m90288R()) {
                throw new C17581q0("The EXT_YUV_target extension is required for HDR editing input.");
            }
            c18630qM94529s.m90255m("uYuvToRgbColorTransform", c17564i.f89488b == 1 ? f98785y : f98786z);
            c18630qM94529s.m90257o("uInputColorTransfer", c17564i.f89489c);
            c18630qM94529s.m90257o("uApplyHdrToSdrToneMapping", c17564i2.f89487a == 6 ? 0 : 1);
        }
        c18630qM94529s.m90253k(z10);
        return m94532v(c18630qM94529s, c17564i, c17564i2, i10, AbstractC15407z.m79719C());
    }

    /* JADX INFO: renamed from: u */
    public static C19906t m94531u(Context context, C17564i c17564i, C17564i c17564i2, int i10, int i11) throws C17581q0 {
        String str;
        int i12;
        C18598a.m90018g(c17564i.f89489c != 2 || i11 == 2);
        boolean zM85714i = C17564i.m85714i(c17564i);
        boolean z10 = i11 == 2 && c17564i2.f89487a == 6;
        String str2 = (zM85714i || z10) ? "shaders/vertex_shader_transformation_es3.glsl" : "shaders/vertex_shader_transformation_es2.glsl";
        if (z10) {
            str = "shaders/fragment_shader_transformation_ultra_hdr_es3.glsl";
        } else {
            str = zM85714i ? "shaders/fragment_shader_transformation_hdr_internal_es3.glsl" : "shaders/fragment_shader_transformation_sdr_internal_es2.glsl";
        }
        C18630q c18630qM94529s = m94529s(context, str2, str);
        if (!z10) {
            C18598a.m90012a(zM85714i || (i12 = c17564i.f89489c) == 2 || i12 == 3);
            c18630qM94529s.m90257o("uInputColorTransfer", c17564i.f89489c);
        }
        if (zM85714i) {
            c18630qM94529s.m90257o("uApplyHdrToSdrToneMapping", c17564i2.f89487a == 6 ? 0 : 1);
        }
        AbstractC15407z abstractC15407zM79719C = AbstractC15407z.m79719C();
        if (i11 == 2) {
            abstractC15407zM79719C = AbstractC15407z.m79720D(new InterfaceC19928y1() { // from class: x2.s
                @Override // p718x2.InterfaceC19928y1
                /* JADX INFO: renamed from: h */
                public final Matrix mo5746h(long j10) {
                    return C19906t.m94526p(j10);
                }
            });
        }
        return m94532v(c18630qM94529s, c17564i, c17564i2, i10, abstractC15407zM79719C);
    }

    /* JADX INFO: renamed from: v */
    public static C19906t m94532v(C18630q c18630q, C17564i c17564i, C17564i c17564i2, int i10, AbstractC15407z<InterfaceC19924x1> abstractC15407z) {
        boolean zM85714i = C17564i.m85714i(c17564i);
        int i11 = c17564i.f89487a;
        boolean z10 = (i11 == 1 || i11 == 2) && c17564i2.f89487a == 6;
        int i12 = c17564i2.f89489c;
        if (zM85714i) {
            if (i12 == 3) {
                i12 = 10;
            }
            C18598a.m90012a(i12 == 1 || i12 == 10 || i12 == 6 || i12 == 7);
            c18630q.m90257o("uOutputColorTransfer", i12);
        } else if (z10) {
            C18598a.m90012a(i12 == 1 || i12 == 6 || i12 == 7);
            c18630q.m90257o("uOutputColorTransfer", i12);
        } else {
            c18630q.m90257o("uSdrWorkingColorSpace", i10);
            C18598a.m90012a(i12 == 3 || i12 == 1);
            c18630q.m90257o("uOutputColorTransfer", i12);
        }
        return new C19906t(c18630q, abstractC15407z, AbstractC15407z.m79719C(), c17564i2.f89489c, zM85714i || z10);
    }

    /* JADX INFO: renamed from: z */
    public static boolean m94533z(float[][] fArr, float[][] fArr2) {
        boolean z10 = false;
        for (int i10 = 0; i10 < fArr.length; i10++) {
            float[] fArr3 = fArr[i10];
            float[] fArr4 = fArr2[i10];
            if (!Arrays.equals(fArr3, fArr4)) {
                C18598a.m90019h(fArr4.length == 16, "A 4x4 transformation matrix must have 16 elements");
                System.arraycopy(fArr4, 0, fArr3, 0, fArr4.length);
                z10 = true;
            }
        }
        return z10;
    }

    @Override // p718x2.InterfaceC19877l2
    /* JADX INFO: renamed from: a */
    public void mo94515a() {
        C18598a.m90018g(this.f4824a.m94545a() == 1);
        this.f98801v = true;
        this.f98802w = false;
    }

    @Override // androidx.media3.effect.AbstractC1076a
    /* JADX INFO: renamed from: d */
    public C18617j0 mo5577d(int i10, int i11) {
        return C19932z1.m94560c(i10, i11, this.f98788i);
    }

    @Override // p718x2.InterfaceC19884n1
    /* JADX INFO: renamed from: e */
    public void mo94517e(Gainmap gainmap) throws C18632r.a {
        if (this.f98790k) {
            Gainmap gainmap2 = this.f98798s;
            if (gainmap2 == null || !C19916v1.m94541c(gainmap2, gainmap)) {
                this.f98802w = false;
                this.f98798s = gainmap;
                int i10 = this.f98799t;
                if (i10 == -1) {
                    this.f98799t = C18632r.m90309s(gainmap.getGainmapContents());
                } else {
                    C18632r.m90289S(i10, gainmap.getGainmapContents());
                }
            }
        }
    }

    @Override // p718x2.InterfaceC19895q0
    /* JADX INFO: renamed from: f */
    public void mo94521f(float[] fArr) {
        this.f98787h.m90255m("uTexTransformationMatrix", fArr);
    }

    @Override // androidx.media3.effect.AbstractC1076a
    /* JADX INFO: renamed from: k */
    public void mo5582k(int i10, long j10) throws C17581q0 {
        boolean z10 = m94535x(j10) || m94536y(j10);
        if (this.f98797r.size() < 3) {
            return;
        }
        if (this.f98801v && !z10 && this.f98802w) {
            return;
        }
        try {
            this.f98787h.m90260r();
            m94534w();
            this.f98787h.m90259q("uTexSampler", i10, 0, this.f98796q);
            this.f98787h.m90255m("uTransformationMatrix", this.f98793n);
            this.f98787h.m90256n("uRgbMatrix", this.f98794o);
            this.f98787h.m90252j("aFramePosition", C18632r.m90311u(this.f98797r), 4);
            this.f98787h.m90250e();
            GLES20.glDrawArrays(6, 0, this.f98797r.size());
            C18632r.m90294d();
            this.f98802w = true;
        } catch (C18632r.a e10) {
            throw new C17581q0(e10, j10);
        }
    }

    @Override // androidx.media3.effect.AbstractC1076a
    /* JADX INFO: renamed from: o */
    public boolean mo5586o() {
        return (this.f98802w && this.f98801v) ? false : true;
    }

    @Override // androidx.media3.effect.AbstractC1076a, androidx.media3.effect.InterfaceC1084i
    public void release() throws C17581q0 {
        super.release();
        try {
            this.f98787h.m90251f();
            int i10 = this.f98799t;
            if (i10 != -1) {
                C18632r.m90316z(i10);
            }
        } catch (C18632r.a e10) {
            throw new C17581q0(e10);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m94534w() throws C18632r.a {
        if (this.f98798s == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 34) {
            C18248r0.m88772a("Gainmaps not supported under API 34.");
        } else {
            this.f98787h.m90258p("uGainmapTexSampler", this.f98799t, 1);
            C19916v1.m94543e(this.f98787h, this.f98798s, -1);
        }
    }

    /* JADX INFO: renamed from: x */
    public final boolean m94535x(long j10) {
        float[][] fArr = (float[][]) Array.newInstance((Class<?>) Float.TYPE, this.f98789j.size(), 16);
        for (int i10 = 0; i10 < this.f98789j.size(); i10++) {
            fArr[i10] = this.f98789j.get(i10).m94518f(j10, this.f98790k);
        }
        if (!m94533z(this.f98792m, fArr)) {
            return false;
        }
        C18632r.m90290T(this.f98794o);
        for (int i11 = 0; i11 < this.f98789j.size(); i11++) {
            android.opengl.Matrix.multiplyMM(this.f98795p, 0, this.f98789j.get(i11).m94518f(j10, this.f98790k), 0, this.f98794o, 0);
            float[] fArr2 = this.f98795p;
            System.arraycopy(fArr2, 0, this.f98794o, 0, fArr2.length);
        }
        return true;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m94536y(long j10) {
        float[][] fArr = (float[][]) Array.newInstance((Class<?>) Float.TYPE, this.f98788i.size(), 16);
        for (int i10 = 0; i10 < this.f98788i.size(); i10++) {
            fArr[i10] = this.f98788i.get(i10).mo94544b(j10);
        }
        if (!m94533z(this.f98791l, fArr)) {
            return false;
        }
        C18632r.m90290T(this.f98793n);
        this.f98797r = f98784x;
        for (float[] fArr2 : this.f98791l) {
            android.opengl.Matrix.multiplyMM(this.f98795p, 0, fArr2, 0, this.f98793n, 0);
            float[] fArr3 = this.f98795p;
            System.arraycopy(fArr3, 0, this.f98793n, 0, fArr3.length);
            AbstractC15407z<float[]> abstractC15407zM94558a = C19932z1.m94558a(C19932z1.m94564g(fArr2, this.f98797r));
            this.f98797r = abstractC15407zM94558a;
            if (abstractC15407zM94558a.size() < 3) {
                return true;
            }
        }
        android.opengl.Matrix.invertM(this.f98795p, 0, this.f98793n, 0);
        this.f98797r = C19932z1.m94564g(this.f98795p, this.f98797r);
        return true;
    }
}
