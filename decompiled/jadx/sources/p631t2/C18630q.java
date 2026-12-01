package p631t2;

import android.content.Context;
import android.opengl.GLES20;
import com.efs.sdk.memleaksdk.monitor.internal.C8375b0;
import java.io.IOException;
import java.nio.Buffer;
import java.util.HashMap;
import java.util.Map;
import p614rp.C18248r0;

/* JADX INFO: renamed from: t2.q */
/* JADX INFO: loaded from: classes.dex */
public final class C18630q {

    /* JADX INFO: renamed from: a */
    public final int f94500a;

    /* JADX INFO: renamed from: b */
    public final a[] f94501b;

    /* JADX INFO: renamed from: c */
    public final b[] f94502c;

    /* JADX INFO: renamed from: d */
    public final Map<String, a> f94503d;

    /* JADX INFO: renamed from: e */
    public final Map<String, b> f94504e;

    /* JADX INFO: renamed from: f */
    public boolean f94505f;

    /* JADX INFO: renamed from: t2.q$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f94506a;

        /* JADX INFO: renamed from: b */
        public final int f94507b;

        /* JADX INFO: renamed from: c */
        public Buffer f94508c;

        /* JADX INFO: renamed from: d */
        public int f94509d;

        public a(String str, int i10) {
            this.f94506a = str;
            this.f94507b = i10;
        }

        /* JADX INFO: renamed from: b */
        public static a m90261b(int i10, int i11) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i10, 35722, iArr, 0);
            int i12 = iArr[0];
            byte[] bArr = new byte[i12];
            GLES20.glGetActiveAttrib(i10, i11, i12, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            String str = new String(bArr, 0, C18630q.m90248h(bArr));
            return new a(str, C18630q.m90247g(i10, str));
        }

        /* JADX INFO: renamed from: a */
        public void m90262a() throws C18632r.a {
            Buffer buffer = (Buffer) C18598a.m90017f(this.f94508c, "call setBuffer before bind");
            GLES20.glBindBuffer(34962, 0);
            GLES20.glVertexAttribPointer(this.f94507b, this.f94509d, 5126, false, 0, buffer);
            GLES20.glEnableVertexAttribArray(this.f94507b);
            C18632r.m90294d();
        }

        /* JADX INFO: renamed from: c */
        public void m90263c(float[] fArr, int i10) {
            this.f94508c = C18632r.m90299i(fArr);
            this.f94509d = i10;
        }
    }

    /* JADX INFO: renamed from: t2.q$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f94510a;

        /* JADX INFO: renamed from: b */
        public final int f94511b;

        /* JADX INFO: renamed from: c */
        public final int f94512c;

        /* JADX INFO: renamed from: f */
        public int f94515f;

        /* JADX INFO: renamed from: g */
        public int f94516g;

        /* JADX INFO: renamed from: d */
        public final float[] f94513d = new float[16];

        /* JADX INFO: renamed from: e */
        public final int[] f94514e = new int[4];

        /* JADX INFO: renamed from: h */
        public int f94517h = 9729;

        public b(String str, int i10, int i11) {
            this.f94510a = str;
            this.f94511b = i10;
            this.f94512c = i11;
        }

        /* JADX INFO: renamed from: b */
        public static b m90264b(int i10, int i11) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i10, 35719, iArr, 0);
            int[] iArr2 = new int[1];
            int i12 = iArr[0];
            byte[] bArr = new byte[i12];
            GLES20.glGetActiveUniform(i10, i11, i12, new int[1], 0, new int[1], 0, iArr2, 0, bArr, 0);
            String str = new String(bArr, 0, C18630q.m90248h(bArr));
            return new b(str, C18630q.m90249i(i10, str), iArr2[0]);
        }

        /* JADX INFO: renamed from: a */
        public void m90265a(boolean z10) throws C18632r.a {
            int i10 = this.f94512c;
            if (i10 == 5124) {
                GLES20.glUniform1iv(this.f94511b, 1, this.f94514e, 0);
                C18632r.m90294d();
                return;
            }
            if (i10 == 5126) {
                GLES20.glUniform1fv(this.f94511b, 1, this.f94513d, 0);
                C18632r.m90294d();
                return;
            }
            if (i10 == 35678 || i10 == 35815 || i10 == 36198) {
                if (this.f94515f == 0) {
                    C18248r0.m88772a("No call to setSamplerTexId() before bind.");
                    return;
                }
                GLES20.glActiveTexture(this.f94516g + 33984);
                C18632r.m90294d();
                int i11 = this.f94512c;
                C18632r.m90292b(i11 == 35678 ? 3553 : 36197, this.f94515f, (i11 == 35678 || !z10) ? 9729 : 9728);
                if (this.f94512c == 35678) {
                    if (this.f94517h == 9987) {
                        GLES20.glGenerateMipmap(3553);
                        C18632r.m90294d();
                    }
                    GLES20.glTexParameteri(3553, 10241, this.f94517h);
                    C18632r.m90294d();
                }
                GLES20.glUniform1i(this.f94511b, this.f94516g);
                C18632r.m90294d();
                return;
            }
            switch (i10) {
                case 35664:
                    GLES20.glUniform2fv(this.f94511b, 1, this.f94513d, 0);
                    C18632r.m90294d();
                    break;
                case 35665:
                    GLES20.glUniform3fv(this.f94511b, 1, this.f94513d, 0);
                    C18632r.m90294d();
                    break;
                case 35666:
                    GLES20.glUniform4fv(this.f94511b, 1, this.f94513d, 0);
                    C18632r.m90294d();
                    break;
                case 35667:
                    GLES20.glUniform2iv(this.f94511b, 1, this.f94514e, 0);
                    C18632r.m90294d();
                    break;
                case 35668:
                    GLES20.glUniform3iv(this.f94511b, 1, this.f94514e, 0);
                    C18632r.m90294d();
                    break;
                case 35669:
                    GLES20.glUniform4iv(this.f94511b, 1, this.f94514e, 0);
                    C18632r.m90294d();
                    break;
                default:
                    switch (i10) {
                        case 35675:
                            GLES20.glUniformMatrix3fv(this.f94511b, 1, false, this.f94513d, 0);
                            C18632r.m90294d();
                            break;
                        case 35676:
                            GLES20.glUniformMatrix4fv(this.f94511b, 1, false, this.f94513d, 0);
                            C18632r.m90294d();
                            break;
                        default:
                            C8375b0.m44340a("Unexpected uniform type: ", this.f94512c);
                            break;
                    }
                    break;
            }
        }

        /* JADX INFO: renamed from: c */
        public void m90266c(float f10) {
            this.f94513d[0] = f10;
        }

        /* JADX INFO: renamed from: d */
        public void m90267d(float[] fArr) {
            System.arraycopy(fArr, 0, this.f94513d, 0, fArr.length);
        }

        /* JADX INFO: renamed from: e */
        public void m90268e(int i10) {
            this.f94514e[0] = i10;
        }

        /* JADX INFO: renamed from: f */
        public void m90269f(int i10, int i11) {
            this.f94515f = i10;
            this.f94516g = i11;
        }

        /* JADX INFO: renamed from: g */
        public void m90270g(int i10) {
            this.f94517h = i10;
        }
    }

    public C18630q(String str, String str2) throws C18632r.a {
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.f94500a = iGlCreateProgram;
        C18632r.m90294d();
        m90246d(iGlCreateProgram, 35633, str);
        m90246d(iGlCreateProgram, 35632, str2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        C18632r.m90295e(iArr[0] == 1, "Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glUseProgram(iGlCreateProgram);
        this.f94503d = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.f94501b = new a[iArr2[0]];
        for (int i10 = 0; i10 < iArr2[0]; i10++) {
            a aVarM90261b = a.m90261b(this.f94500a, i10);
            this.f94501b[i10] = aVarM90261b;
            this.f94503d.put(aVarM90261b.f94506a, aVarM90261b);
        }
        this.f94504e = new HashMap();
        int[] iArr3 = new int[1];
        GLES20.glGetProgramiv(this.f94500a, 35718, iArr3, 0);
        this.f94502c = new b[iArr3[0]];
        for (int i11 = 0; i11 < iArr3[0]; i11++) {
            b bVarM90264b = b.m90264b(this.f94500a, i11);
            this.f94502c[i11] = bVarM90264b;
            this.f94504e.put(bVarM90264b.f94510a, bVarM90264b);
        }
        C18632r.m90294d();
    }

    /* JADX INFO: renamed from: d */
    public static void m90246d(int i10, int i11, String str) throws C18632r.a {
        int iGlCreateShader = GLES20.glCreateShader(i11);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        C18632r.m90295e(iArr[0] == 1, GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: \n" + str);
        GLES20.glAttachShader(i10, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        C18632r.m90294d();
    }

    /* JADX INFO: renamed from: g */
    public static int m90247g(int i10, String str) {
        return GLES20.glGetAttribLocation(i10, str);
    }

    /* JADX INFO: renamed from: h */
    public static int m90248h(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if (bArr[i10] == 0) {
                return i10;
            }
        }
        return bArr.length;
    }

    /* JADX INFO: renamed from: i */
    public static int m90249i(int i10, String str) {
        return GLES20.glGetUniformLocation(i10, str);
    }

    /* JADX INFO: renamed from: e */
    public void m90250e() throws C18632r.a {
        for (a aVar : this.f94501b) {
            aVar.m90262a();
        }
        for (b bVar : this.f94502c) {
            bVar.m90265a(this.f94505f);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m90251f() throws C18632r.a {
        GLES20.glDeleteProgram(this.f94500a);
        C18632r.m90294d();
    }

    /* JADX INFO: renamed from: j */
    public void m90252j(String str, float[] fArr, int i10) {
        ((a) C18598a.m90016e(this.f94503d.get(str))).m90263c(fArr, i10);
    }

    /* JADX INFO: renamed from: k */
    public void m90253k(boolean z10) {
        this.f94505f = z10;
    }

    /* JADX INFO: renamed from: l */
    public void m90254l(String str, float f10) {
        ((b) C18598a.m90016e(this.f94504e.get(str))).m90266c(f10);
    }

    /* JADX INFO: renamed from: m */
    public void m90255m(String str, float[] fArr) {
        ((b) C18598a.m90016e(this.f94504e.get(str))).m90267d(fArr);
    }

    /* JADX INFO: renamed from: n */
    public void m90256n(String str, float[] fArr) {
        b bVar = this.f94504e.get(str);
        if (bVar == null) {
            return;
        }
        bVar.m90267d(fArr);
    }

    /* JADX INFO: renamed from: o */
    public void m90257o(String str, int i10) {
        ((b) C18598a.m90016e(this.f94504e.get(str))).m90268e(i10);
    }

    /* JADX INFO: renamed from: p */
    public void m90258p(String str, int i10, int i11) {
        ((b) C18598a.m90016e(this.f94504e.get(str))).m90269f(i10, i11);
    }

    /* JADX INFO: renamed from: q */
    public void m90259q(String str, int i10, int i11, int i12) {
        b bVar = (b) C18598a.m90016e(this.f94504e.get(str));
        bVar.m90269f(i10, i11);
        bVar.m90270g(i12);
    }

    /* JADX INFO: renamed from: r */
    public void m90260r() throws C18632r.a {
        GLES20.glUseProgram(this.f94500a);
        C18632r.m90294d();
    }

    public C18630q(Context context, String str, String str2) throws C18632r.a, IOException {
        this(C18643w0.m90361F0(context, str), C18643w0.m90361F0(context, str2));
    }
}
