package p495nd;

import android.opengl.GLES20;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import p456ld.C15704n;

/* JADX INFO: renamed from: nd.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C16456g {

    /* JADX INFO: renamed from: j */
    public static final float[] f85876j = {1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, -1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f, 1.0f};

    /* JADX INFO: renamed from: k */
    public static final float[] f85877k = {1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, -0.5f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0.5f, 1.0f};

    /* JADX INFO: renamed from: l */
    public static final float[] f85878l = {1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, -0.5f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f, 1.0f};

    /* JADX INFO: renamed from: m */
    public static final float[] f85879m = {0.5f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, -1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f, 1.0f};

    /* JADX INFO: renamed from: n */
    public static final float[] f85880n = {0.5f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, -1.0f, LlmConfig.TEMPERATURE_MIN, 0.5f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: a */
    public int f85881a;

    /* JADX INFO: renamed from: b */
    public a f85882b;

    /* JADX INFO: renamed from: c */
    public a f85883c;

    /* JADX INFO: renamed from: d */
    public C15704n.c f85884d;

    /* JADX INFO: renamed from: e */
    public int f85885e;

    /* JADX INFO: renamed from: f */
    public int f85886f;

    /* JADX INFO: renamed from: g */
    public int f85887g;

    /* JADX INFO: renamed from: h */
    public int f85888h;

    /* JADX INFO: renamed from: i */
    public int f85889i;

    /* JADX INFO: renamed from: nd.g$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f85890a;

        /* JADX INFO: renamed from: b */
        public final FloatBuffer f85891b;

        /* JADX INFO: renamed from: c */
        public final FloatBuffer f85892c;

        /* JADX INFO: renamed from: d */
        public final int f85893d;

        public a(C16454e.b bVar) {
            this.f85890a = bVar.m82730a();
            this.f85891b = C15704n.m80676i(bVar.f85874c);
            this.f85892c = C15704n.m80676i(bVar.f85875d);
            int i10 = bVar.f85873b;
            if (i10 == 1) {
                this.f85893d = 5;
            } else if (i10 != 2) {
                this.f85893d = 4;
            } else {
                this.f85893d = 6;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m82738c(C16454e c16454e) {
        C16454e.a aVar = c16454e.f85867a;
        C16454e.a aVar2 = c16454e.f85868b;
        return aVar.m82729b() == 1 && aVar.m82728a(0).f85872a == 0 && aVar2.m82729b() == 1 && aVar2.m82728a(0).f85872a == 0;
    }

    /* JADX INFO: renamed from: a */
    public void m82739a(int i10, float[] fArr, boolean z10) {
        float[] fArr2;
        a aVar = z10 ? this.f85883c : this.f85882b;
        if (aVar == null) {
            return;
        }
        int i11 = this.f85881a;
        if (i11 == 1) {
            fArr2 = z10 ? f85878l : f85877k;
        } else if (i11 == 2) {
            fArr2 = z10 ? f85880n : f85879m;
        } else {
            fArr2 = f85876j;
        }
        GLES20.glUniformMatrix3fv(this.f85886f, 1, false, fArr2, 0);
        GLES20.glUniformMatrix4fv(this.f85885e, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i10);
        GLES20.glUniform1i(this.f85889i, 0);
        C15704n.m80674g();
        GLES20.glVertexAttribPointer(this.f85887g, 3, 5126, false, 12, (Buffer) aVar.f85891b);
        C15704n.m80674g();
        GLES20.glVertexAttribPointer(this.f85888h, 2, 5126, false, 8, (Buffer) aVar.f85892c);
        C15704n.m80674g();
        GLES20.glDrawArrays(aVar.f85893d, 0, aVar.f85890a);
        C15704n.m80674g();
    }

    /* JADX INFO: renamed from: b */
    public void m82740b() {
        C15704n.c cVar = new C15704n.c("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
        this.f85884d = cVar;
        this.f85885e = cVar.m80687c("uMvpMatrix");
        this.f85886f = this.f85884d.m80687c("uTexMatrix");
        this.f85887g = this.f85884d.m80685a("aPosition");
        this.f85888h = this.f85884d.m80685a("aTexCoords");
        this.f85889i = this.f85884d.m80687c("uTexture");
    }

    /* JADX INFO: renamed from: d */
    public void m82741d(C16454e c16454e) {
        if (m82738c(c16454e)) {
            this.f85881a = c16454e.f85869c;
            a aVar = new a(c16454e.f85867a.m82728a(0));
            this.f85882b = aVar;
            if (!c16454e.f85870d) {
                aVar = new a(c16454e.f85868b.m82728a(0));
            }
            this.f85883c = aVar;
        }
    }
}
