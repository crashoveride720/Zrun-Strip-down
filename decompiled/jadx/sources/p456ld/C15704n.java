package p456ld;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.GLU;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: ld.n */
/* JADX INFO: loaded from: classes3.dex */
public final class C15704n {

    /* JADX INFO: renamed from: a */
    public static boolean f83837a = false;

    /* JADX INFO: renamed from: b */
    public static final int[] f83838b = {12344};

    /* JADX INFO: renamed from: c */
    public static final int[] f83839c = {12445, 13120, 12344};

    /* JADX INFO: renamed from: d */
    public static final int[] f83840d = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344};

    /* JADX INFO: renamed from: e */
    public static final int[] f83841e = {12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 12325, 0, 12326, 0, 12344};

    /* JADX INFO: renamed from: ld.n$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f83842a;

        /* JADX INFO: renamed from: b */
        public final int f83843b;

        /* JADX INFO: renamed from: c */
        public final int f83844c;

        public a(String str, int i10, int i11) {
            this.f83842a = str;
            this.f83843b = i10;
            this.f83844c = i11;
        }

        /* JADX INFO: renamed from: a */
        public static a m80684a(int i10, int i11) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i10, 35722, iArr, 0);
            int i12 = iArr[0];
            byte[] bArr = new byte[i12];
            GLES20.glGetActiveAttrib(i10, i11, i12, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            String str = new String(bArr, 0, C15704n.m80682o(bArr));
            return new a(str, i11, C15704n.m80678k(i10, str));
        }
    }

    /* JADX INFO: renamed from: ld.n$b */
    public static final class b extends RuntimeException {
        public b(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: ld.n$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f83845a;

        /* JADX INFO: renamed from: b */
        public final a[] f83846b;

        /* JADX INFO: renamed from: c */
        public final d[] f83847c;

        /* JADX INFO: renamed from: d */
        public final Map<String, a> f83848d;

        /* JADX INFO: renamed from: e */
        public final Map<String, d> f83849e;

        public c(String str, String str2) {
            int iGlCreateProgram = GLES20.glCreateProgram();
            this.f83845a = iGlCreateProgram;
            C15704n.m80674g();
            C15704n.m80673f(iGlCreateProgram, 35633, str);
            C15704n.m80673f(iGlCreateProgram, 35632, str2);
            GLES20.glLinkProgram(iGlCreateProgram);
            int[] iArr = {0};
            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
            if (iArr[0] != 1) {
                String strValueOf = String.valueOf(GLES20.glGetProgramInfoLog(iGlCreateProgram));
                C15704n.m80683p(strValueOf.length() != 0 ? "Unable to link shader program: \n".concat(strValueOf) : new String("Unable to link shader program: \n"));
            }
            GLES20.glUseProgram(iGlCreateProgram);
            this.f83848d = new HashMap();
            int[] iArr2 = new int[1];
            GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
            this.f83846b = new a[iArr2[0]];
            for (int i10 = 0; i10 < iArr2[0]; i10++) {
                a aVarM80684a = a.m80684a(this.f83845a, i10);
                this.f83846b[i10] = aVarM80684a;
                this.f83848d.put(aVarM80684a.f83842a, aVarM80684a);
            }
            this.f83849e = new HashMap();
            int[] iArr3 = new int[1];
            GLES20.glGetProgramiv(this.f83845a, 35718, iArr3, 0);
            this.f83847c = new d[iArr3[0]];
            for (int i11 = 0; i11 < iArr3[0]; i11++) {
                d dVarM80688a = d.m80688a(this.f83845a, i11);
                this.f83847c[i11] = dVarM80688a;
                this.f83849e.put(dVarM80688a.f83850a, dVarM80688a);
            }
            C15704n.m80674g();
        }

        /* JADX INFO: renamed from: a */
        public int m80685a(String str) {
            int iM80686b = m80686b(str);
            GLES20.glEnableVertexAttribArray(iM80686b);
            C15704n.m80674g();
            return iM80686b;
        }

        /* JADX INFO: renamed from: b */
        public final int m80686b(String str) {
            return C15704n.m80678k(this.f83845a, str);
        }

        /* JADX INFO: renamed from: c */
        public int m80687c(String str) {
            return C15704n.m80679l(this.f83845a, str);
        }
    }

    /* JADX INFO: renamed from: ld.n$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final String f83850a;

        /* JADX INFO: renamed from: b */
        public final int f83851b;

        /* JADX INFO: renamed from: c */
        public final int f83852c;

        /* JADX INFO: renamed from: d */
        public final float[] f83853d = new float[16];

        public d(String str, int i10, int i11) {
            this.f83850a = str;
            this.f83851b = i10;
            this.f83852c = i11;
        }

        /* JADX INFO: renamed from: a */
        public static d m80688a(int i10, int i11) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i10, 35719, iArr, 0);
            int[] iArr2 = new int[1];
            int i12 = iArr[0];
            byte[] bArr = new byte[i12];
            GLES20.glGetActiveUniform(i10, i11, i12, new int[1], 0, new int[1], 0, iArr2, 0, bArr, 0);
            String str = new String(bArr, 0, C15704n.m80682o(bArr));
            return new d(str, C15704n.m80679l(i10, str), iArr2[0]);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m80673f(int i10, int i11, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i11);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 1) {
            String strGlGetShaderInfoLog = GLES20.glGetShaderInfoLog(iGlCreateShader);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strGlGetShaderInfoLog).length() + 10 + String.valueOf(str).length());
            sb2.append(strGlGetShaderInfoLog);
            sb2.append(", source: ");
            sb2.append(str);
            m80683p(sb2.toString());
        }
        GLES20.glAttachShader(i10, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        m80674g();
    }

    /* JADX INFO: renamed from: g */
    public static void m80674g() {
        int i10 = 0;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            String strValueOf = String.valueOf(GLU.gluErrorString(iGlGetError));
            C15710s.m80711c("GlUtil", strValueOf.length() != 0 ? "glError: ".concat(strValueOf) : new String("glError: "));
            i10 = iGlGetError;
        }
        if (i10 != 0) {
            String strValueOf2 = String.valueOf(GLU.gluErrorString(i10));
            m80683p(strValueOf2.length() != 0 ? "glError: ".concat(strValueOf2) : new String("glError: "));
        }
    }

    /* JADX INFO: renamed from: h */
    public static FloatBuffer m80675h(int i10) {
        return ByteBuffer.allocateDirect(i10 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    /* JADX INFO: renamed from: i */
    public static FloatBuffer m80676i(float[] fArr) {
        return (FloatBuffer) m80675h(fArr.length).put(fArr).flip();
    }

    /* JADX INFO: renamed from: j */
    public static int m80677j() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, IntBuffer.wrap(iArr));
        GLES20.glBindTexture(36197, iArr[0]);
        GLES20.glTexParameteri(36197, 10241, 9729);
        GLES20.glTexParameteri(36197, BmLocated.HALF_RIGHT_BOTTOM, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        m80674g();
        return iArr[0];
    }

    /* JADX INFO: renamed from: k */
    public static int m80678k(int i10, String str) {
        return GLES20.glGetAttribLocation(i10, str);
    }

    /* JADX INFO: renamed from: l */
    public static int m80679l(int i10, String str) {
        return GLES20.glGetUniformLocation(i10, str);
    }

    /* JADX INFO: renamed from: m */
    public static boolean m80680m(Context context) {
        String strEglQueryString;
        int i10 = C15703m0.f83822a;
        if (i10 < 24) {
            return false;
        }
        if (i10 >= 26 || !("samsung".equals(C15703m0.f83824c) || "XT1650".equals(C15703m0.f83825d))) {
            return (i10 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_EXT_protected_content");
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m80681n() {
        String strEglQueryString;
        return C15703m0.f83822a >= 17 && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_KHR_surfaceless_context");
    }

    /* JADX INFO: renamed from: o */
    public static int m80682o(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if (bArr[i10] == 0) {
                return i10;
            }
        }
        return bArr.length;
    }

    /* JADX INFO: renamed from: p */
    public static void m80683p(String str) {
        C15710s.m80711c("GlUtil", str);
        if (f83837a) {
            throw new b(str);
        }
    }
}
