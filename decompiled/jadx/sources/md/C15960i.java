package md;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import p456ld.C15678a;
import p456ld.C15704n;
import p701wb.C19696k;

/* JADX INFO: renamed from: md.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C15960i extends GLSurfaceView implements InterfaceC15961j {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f84567b = 0;

    /* JADX INFO: renamed from: a */
    public final a f84568a;

    /* JADX INFO: renamed from: md.i$a */
    public static final class a implements GLSurfaceView.Renderer {

        /* JADX INFO: renamed from: k */
        public static final float[] f84569k = {1.164f, 1.164f, 1.164f, LlmConfig.TEMPERATURE_MIN, -0.392f, 2.017f, 1.596f, -0.813f, LlmConfig.TEMPERATURE_MIN};

        /* JADX INFO: renamed from: l */
        public static final float[] f84570l = {1.164f, 1.164f, 1.164f, LlmConfig.TEMPERATURE_MIN, -0.213f, 2.112f, 1.793f, -0.533f, LlmConfig.TEMPERATURE_MIN};

        /* JADX INFO: renamed from: m */
        public static final float[] f84571m = {1.168f, 1.168f, 1.168f, LlmConfig.TEMPERATURE_MIN, -0.188f, 2.148f, 1.683f, -0.652f, LlmConfig.TEMPERATURE_MIN};

        /* JADX INFO: renamed from: n */
        public static final String[] f84572n = {"y_tex", "u_tex", "v_tex"};

        /* JADX INFO: renamed from: o */
        public static final FloatBuffer f84573o = C15704n.m80676i(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

        /* JADX INFO: renamed from: a */
        public final GLSurfaceView f84574a;

        /* JADX INFO: renamed from: b */
        public final int[] f84575b = new int[3];

        /* JADX INFO: renamed from: c */
        public final int[] f84576c = new int[3];

        /* JADX INFO: renamed from: d */
        public final int[] f84577d = new int[3];

        /* JADX INFO: renamed from: e */
        public final int[] f84578e = new int[3];

        /* JADX INFO: renamed from: f */
        public final AtomicReference<C19696k> f84579f = new AtomicReference<>();

        /* JADX INFO: renamed from: g */
        public final FloatBuffer[] f84580g = new FloatBuffer[3];

        /* JADX INFO: renamed from: h */
        public C15704n.c f84581h;

        /* JADX INFO: renamed from: i */
        public int f84582i;

        /* JADX INFO: renamed from: j */
        public C19696k f84583j;

        public a(GLSurfaceView gLSurfaceView) {
            this.f84574a = gLSurfaceView;
            for (int i10 = 0; i10 < 3; i10++) {
                int[] iArr = this.f84577d;
                this.f84578e[i10] = -1;
                iArr[i10] = -1;
            }
        }

        /* JADX INFO: renamed from: a */
        public void m81528a(C19696k c19696k) {
            C19696k andSet = this.f84579f.getAndSet(c19696k);
            if (andSet != null) {
                andSet.mo94194r();
            }
            this.f84574a.requestRender();
        }

        /* JADX INFO: renamed from: b */
        public final void m81529b() {
            GLES20.glGenTextures(3, this.f84575b, 0);
            for (int i10 = 0; i10 < 3; i10++) {
                GLES20.glUniform1i(this.f84581h.m80687c(f84572n[i10]), i10);
                GLES20.glActiveTexture(33984 + i10);
                GLES20.glBindTexture(3553, this.f84575b[i10]);
                GLES20.glTexParameterf(3553, 10241, 9729.0f);
                GLES20.glTexParameterf(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729.0f);
                GLES20.glTexParameterf(3553, 10242, 33071.0f);
                GLES20.glTexParameterf(3553, 10243, 33071.0f);
            }
            C15704n.m80674g();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            C19696k andSet = this.f84579f.getAndSet(null);
            if (andSet == null && this.f84583j == null) {
                return;
            }
            if (andSet != null) {
                C19696k c19696k = this.f84583j;
                if (c19696k != null) {
                    c19696k.mo94194r();
                }
                this.f84583j = andSet;
            }
            C19696k c19696k2 = (C19696k) C15678a.m80393e(this.f84583j);
            float[] fArr = f84570l;
            int i10 = c19696k2.f98404h;
            if (i10 == 1) {
                fArr = f84569k;
            } else if (i10 == 3) {
                fArr = f84571m;
            }
            GLES20.glUniformMatrix3fv(this.f84582i, 1, false, fArr, 0);
            int[] iArr = (int[]) C15678a.m80393e(c19696k2.f98403g);
            ByteBuffer[] byteBufferArr = (ByteBuffer[]) C15678a.m80393e(c19696k2.f98402f);
            for (int i11 = 0; i11 < 3; i11++) {
                int i12 = c19696k2.f98401e;
                if (i11 != 0) {
                    i12 = (i12 + 1) / 2;
                }
                int i13 = i12;
                GLES20.glActiveTexture(33984 + i11);
                GLES20.glBindTexture(3553, this.f84575b[i11]);
                GLES20.glPixelStorei(3317, 1);
                GLES20.glTexImage2D(3553, 0, 6409, iArr[i11], i13, 0, 6409, 5121, byteBufferArr[i11]);
            }
            int i14 = c19696k2.f98400d;
            int i15 = (i14 + 1) / 2;
            int[] iArr2 = {i14, i15, i15};
            for (int i16 = 0; i16 < 3; i16++) {
                if (this.f84577d[i16] != iArr2[i16] || this.f84578e[i16] != iArr[i16]) {
                    C15678a.m80394f(iArr[i16] != 0);
                    float f10 = iArr2[i16] / iArr[i16];
                    this.f84580g[i16] = C15704n.m80676i(new float[]{LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f, f10, LlmConfig.TEMPERATURE_MIN, f10, 1.0f});
                    GLES20.glVertexAttribPointer(this.f84576c[i16], 2, 5126, false, 0, (Buffer) this.f84580g[i16]);
                    this.f84577d[i16] = iArr2[i16];
                    this.f84578e[i16] = iArr[i16];
                }
            }
            GLES20.glClear(16384);
            GLES20.glDrawArrays(5, 0, 4);
            C15704n.m80674g();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
            GLES20.glViewport(0, 0, i10, i11);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            C15704n.c cVar = new C15704n.c("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
            this.f84581h = cVar;
            GLES20.glVertexAttribPointer(cVar.m80685a("in_pos"), 2, 5126, false, 0, (Buffer) f84573o);
            this.f84576c[0] = this.f84581h.m80685a("in_tc_y");
            this.f84576c[1] = this.f84581h.m80685a("in_tc_u");
            this.f84576c[2] = this.f84581h.m80685a("in_tc_v");
            this.f84582i = this.f84581h.m80687c("mColorConversion");
            C15704n.m80674g();
            m81529b();
            C15704n.m80674g();
        }
    }

    public C15960i(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar = new a(this);
        this.f84568a = aVar;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setRenderMode(0);
    }

    @Deprecated
    public InterfaceC15961j getVideoDecoderOutputBufferRenderer() {
        return this;
    }

    public void setOutputBuffer(C19696k c19696k) {
        this.f84568a.m81528a(c19696k);
    }

    public C15960i(Context context) {
        this(context, null);
    }
}
