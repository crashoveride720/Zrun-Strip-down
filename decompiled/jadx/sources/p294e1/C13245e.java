package p294e1;

import com.baidu.p055ar.util.SystemInfoUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p023b1.C1449c;
import p023b1.C1450d;
import p023b1.C1455i;
import p271d1.C12944a;
import p319f1.AbstractC13485p;
import p319f1.C13472c;
import p319f1.C13475f;
import p319f1.C13481l;
import p319f1.C13483n;
import p614rp.C18227h;

/* JADX INFO: renamed from: e1.e */
/* JADX INFO: loaded from: classes.dex */
public class C13245e {

    /* JADX INFO: renamed from: U0 */
    public static float f74450U0 = 0.5f;

    /* JADX INFO: renamed from: A0 */
    public int f74452A0;

    /* JADX INFO: renamed from: B0 */
    public int f74454B0;

    /* JADX INFO: renamed from: C0 */
    public boolean f74456C0;

    /* JADX INFO: renamed from: D0 */
    public boolean f74458D0;

    /* JADX INFO: renamed from: E0 */
    public boolean f74460E0;

    /* JADX INFO: renamed from: F */
    public boolean f74461F;

    /* JADX INFO: renamed from: F0 */
    public boolean f74462F0;

    /* JADX INFO: renamed from: G */
    public boolean f74463G;

    /* JADX INFO: renamed from: G0 */
    public boolean f74464G0;

    /* JADX INFO: renamed from: H0 */
    public boolean f74466H0;

    /* JADX INFO: renamed from: I0 */
    public boolean f74468I0;

    /* JADX INFO: renamed from: J0 */
    public int f74470J0;

    /* JADX INFO: renamed from: K0 */
    public int f74472K0;

    /* JADX INFO: renamed from: L0 */
    public boolean f74474L0;

    /* JADX INFO: renamed from: M */
    public boolean f74475M;

    /* JADX INFO: renamed from: M0 */
    public boolean f74476M0;

    /* JADX INFO: renamed from: N0 */
    public float[] f74478N0;

    /* JADX INFO: renamed from: O0 */
    public C13245e[] f74480O0;

    /* JADX INFO: renamed from: P0 */
    public C13245e[] f74482P0;

    /* JADX INFO: renamed from: Q0 */
    public C13245e f74484Q0;

    /* JADX INFO: renamed from: R0 */
    public C13245e f74486R0;

    /* JADX INFO: renamed from: S0 */
    public int f74488S0;

    /* JADX INFO: renamed from: T0 */
    public int f74490T0;

    /* JADX INFO: renamed from: X */
    public C13244d f74494X;

    /* JADX INFO: renamed from: Y */
    public C13244d[] f74495Y;

    /* JADX INFO: renamed from: Z */
    public ArrayList<C13244d> f74496Z;

    /* JADX INFO: renamed from: a0 */
    public boolean[] f74498a0;

    /* JADX INFO: renamed from: b0 */
    public b[] f74500b0;

    /* JADX INFO: renamed from: c */
    public C13472c f74501c;

    /* JADX INFO: renamed from: c0 */
    public C13245e f74502c0;

    /* JADX INFO: renamed from: d */
    public C13472c f74503d;

    /* JADX INFO: renamed from: d0 */
    public int f74504d0;

    /* JADX INFO: renamed from: e0 */
    public int f74506e0;

    /* JADX INFO: renamed from: f0 */
    public float f74508f0;

    /* JADX INFO: renamed from: g0 */
    public int f74510g0;

    /* JADX INFO: renamed from: h0 */
    public int f74512h0;

    /* JADX INFO: renamed from: i0 */
    public int f74514i0;

    /* JADX INFO: renamed from: j0 */
    public int f74516j0;

    /* JADX INFO: renamed from: k0 */
    public int f74518k0;

    /* JADX INFO: renamed from: l0 */
    public int f74520l0;

    /* JADX INFO: renamed from: m0 */
    public int f74522m0;

    /* JADX INFO: renamed from: n0 */
    public int f74524n0;

    /* JADX INFO: renamed from: o */
    public String f74525o;

    /* JADX INFO: renamed from: o0 */
    public int f74526o0;

    /* JADX INFO: renamed from: p0 */
    public int f74528p0;

    /* JADX INFO: renamed from: q0 */
    public float f74530q0;

    /* JADX INFO: renamed from: r0 */
    public float f74532r0;

    /* JADX INFO: renamed from: s0 */
    public Object f74534s0;

    /* JADX INFO: renamed from: t0 */
    public int f74536t0;

    /* JADX INFO: renamed from: u0 */
    public int f74538u0;

    /* JADX INFO: renamed from: v0 */
    public boolean f74540v0;

    /* JADX INFO: renamed from: w0 */
    public String f74542w0;

    /* JADX INFO: renamed from: x0 */
    public String f74544x0;

    /* JADX INFO: renamed from: y0 */
    public int f74546y0;

    /* JADX INFO: renamed from: z0 */
    public int f74548z0;

    /* JADX INFO: renamed from: a */
    public boolean f74497a = false;

    /* JADX INFO: renamed from: b */
    public AbstractC13485p[] f74499b = new AbstractC13485p[2];

    /* JADX INFO: renamed from: e */
    public C13481l f74505e = null;

    /* JADX INFO: renamed from: f */
    public C13483n f74507f = null;

    /* JADX INFO: renamed from: g */
    public boolean[] f74509g = {true, true};

    /* JADX INFO: renamed from: h */
    public boolean f74511h = false;

    /* JADX INFO: renamed from: i */
    public boolean f74513i = true;

    /* JADX INFO: renamed from: j */
    public boolean f74515j = false;

    /* JADX INFO: renamed from: k */
    public boolean f74517k = true;

    /* JADX INFO: renamed from: l */
    public int f74519l = -1;

    /* JADX INFO: renamed from: m */
    public int f74521m = -1;

    /* JADX INFO: renamed from: n */
    public C12944a f74523n = new C12944a(this);

    /* JADX INFO: renamed from: p */
    public boolean f74527p = false;

    /* JADX INFO: renamed from: q */
    public boolean f74529q = false;

    /* JADX INFO: renamed from: r */
    public boolean f74531r = false;

    /* JADX INFO: renamed from: s */
    public boolean f74533s = false;

    /* JADX INFO: renamed from: t */
    public int f74535t = -1;

    /* JADX INFO: renamed from: u */
    public int f74537u = -1;

    /* JADX INFO: renamed from: v */
    public int f74539v = 0;

    /* JADX INFO: renamed from: w */
    public int f74541w = 0;

    /* JADX INFO: renamed from: x */
    public int f74543x = 0;

    /* JADX INFO: renamed from: y */
    public int[] f74545y = new int[2];

    /* JADX INFO: renamed from: z */
    public int f74547z = 0;

    /* JADX INFO: renamed from: A */
    public int f74451A = 0;

    /* JADX INFO: renamed from: B */
    public float f74453B = 1.0f;

    /* JADX INFO: renamed from: C */
    public int f74455C = 0;

    /* JADX INFO: renamed from: D */
    public int f74457D = 0;

    /* JADX INFO: renamed from: E */
    public float f74459E = 1.0f;

    /* JADX INFO: renamed from: H */
    public int f74465H = -1;

    /* JADX INFO: renamed from: I */
    public float f74467I = 1.0f;

    /* JADX INFO: renamed from: J */
    public int[] f74469J = {Integer.MAX_VALUE, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: K */
    public float f74471K = Float.NaN;

    /* JADX INFO: renamed from: L */
    public boolean f74473L = false;

    /* JADX INFO: renamed from: N */
    public boolean f74477N = false;

    /* JADX INFO: renamed from: O */
    public int f74479O = 0;

    /* JADX INFO: renamed from: P */
    public int f74481P = 0;

    /* JADX INFO: renamed from: Q */
    public C13244d f74483Q = new C13244d(this, C13244d.a.LEFT);

    /* JADX INFO: renamed from: R */
    public C13244d f74485R = new C13244d(this, C13244d.a.TOP);

    /* JADX INFO: renamed from: S */
    public C13244d f74487S = new C13244d(this, C13244d.a.RIGHT);

    /* JADX INFO: renamed from: T */
    public C13244d f74489T = new C13244d(this, C13244d.a.BOTTOM);

    /* JADX INFO: renamed from: U */
    public C13244d f74491U = new C13244d(this, C13244d.a.BASELINE);

    /* JADX INFO: renamed from: V */
    public C13244d f74492V = new C13244d(this, C13244d.a.CENTER_X);

    /* JADX INFO: renamed from: W */
    public C13244d f74493W = new C13244d(this, C13244d.a.CENTER_Y);

    /* JADX INFO: renamed from: e1.e$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f74549a;

        static {
            int[] iArr = new int[C13244d.a.values().length];
            f74549a = iArr;
            try {
                iArr[C13244d.a.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f74549a[C13244d.a.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f74549a[C13244d.a.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f74549a[C13244d.a.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f74549a[C13244d.a.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f74549a[C13244d.a.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f74549a[C13244d.a.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f74549a[C13244d.a.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f74549a[C13244d.a.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: renamed from: e1.e$b */
    public enum b {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public C13245e() {
        C13244d c13244d = new C13244d(this, C13244d.a.CENTER);
        this.f74494X = c13244d;
        this.f74495Y = new C13244d[]{this.f74483Q, this.f74487S, this.f74485R, this.f74489T, this.f74491U, c13244d};
        this.f74496Z = new ArrayList<>();
        this.f74498a0 = new boolean[2];
        b bVar = b.FIXED;
        this.f74500b0 = new b[]{bVar, bVar};
        this.f74502c0 = null;
        this.f74504d0 = 0;
        this.f74506e0 = 0;
        this.f74508f0 = LlmConfig.TEMPERATURE_MIN;
        this.f74510g0 = -1;
        this.f74512h0 = 0;
        this.f74514i0 = 0;
        this.f74516j0 = 0;
        this.f74518k0 = 0;
        this.f74520l0 = 0;
        this.f74522m0 = 0;
        this.f74524n0 = 0;
        float f10 = f74450U0;
        this.f74530q0 = f10;
        this.f74532r0 = f10;
        this.f74536t0 = 0;
        this.f74538u0 = 0;
        this.f74540v0 = false;
        this.f74542w0 = null;
        this.f74544x0 = null;
        this.f74468I0 = false;
        this.f74470J0 = 0;
        this.f74472K0 = 0;
        this.f74478N0 = new float[]{-1.0f, -1.0f};
        this.f74480O0 = new C13245e[]{null, null};
        this.f74482P0 = new C13245e[]{null, null};
        this.f74484Q0 = null;
        this.f74486R0 = null;
        this.f74488S0 = -1;
        this.f74490T0 = -1;
        m71126d();
    }

    /* JADX INFO: renamed from: A */
    public float m71068A() {
        return this.f74530q0;
    }

    /* JADX INFO: renamed from: A0 */
    public final void m71069A0(StringBuilder sb2, String str, float f10, float f11) {
        if (f10 == f11) {
            return;
        }
        sb2.append(str);
        sb2.append(" :   ");
        sb2.append(f10);
        sb2.append(",\n");
    }

    /* JADX INFO: renamed from: B */
    public int m71070B() {
        return this.f74470J0;
    }

    /* JADX INFO: renamed from: B0 */
    public final void m71071B0(StringBuilder sb2, String str, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        sb2.append(str);
        sb2.append(" :   ");
        sb2.append(i10);
        sb2.append(",\n");
    }

    /* JADX INFO: renamed from: C */
    public b m71072C() {
        return this.f74500b0[0];
    }

    /* JADX INFO: renamed from: C0 */
    public final void m71073C0(StringBuilder sb2, String str, String str2, String str3) {
        if (str3.equals(str2)) {
            return;
        }
        sb2.append(str);
        sb2.append(" :   ");
        sb2.append(str2);
        sb2.append(",\n");
    }

    /* JADX INFO: renamed from: D */
    public int m71074D() {
        C13244d c13244d = this.f74483Q;
        int i10 = c13244d != null ? c13244d.f74437g : 0;
        C13244d c13244d2 = this.f74487S;
        return c13244d2 != null ? i10 + c13244d2.f74437g : i10;
    }

    /* JADX INFO: renamed from: D0 */
    public final void m71075D0(StringBuilder sb2, String str, float f10, int i10) {
        if (f10 == LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        sb2.append(str);
        sb2.append(" :  [");
        sb2.append(f10);
        sb2.append(SystemInfoUtil.COMMA);
        sb2.append(i10);
        sb2.append("");
        sb2.append("],\n");
    }

    /* JADX INFO: renamed from: E */
    public int m71076E() {
        return this.f74479O;
    }

    /* JADX INFO: renamed from: E0 */
    public void m71077E0(boolean z10) {
        this.f74540v0 = z10;
    }

    /* JADX INFO: renamed from: F */
    public int m71078F() {
        return this.f74481P;
    }

    /* JADX INFO: renamed from: F0 */
    public void m71079F0(int i10) {
        this.f74524n0 = i10;
        this.f74473L = i10 > 0;
    }

    /* JADX INFO: renamed from: G */
    public int m71080G(int i10) {
        if (i10 == 0) {
            return m71116Y();
        }
        if (i10 == 1) {
            return m71184z();
        }
        return 0;
    }

    /* JADX INFO: renamed from: G0 */
    public void m71081G0(Object obj) {
        this.f74534s0 = obj;
    }

    /* JADX INFO: renamed from: H */
    public int m71082H() {
        return this.f74469J[1];
    }

    /* JADX INFO: renamed from: H0 */
    public void m71083H0(String str) {
        this.f74542w0 = str;
    }

    /* JADX INFO: renamed from: I */
    public int m71084I() {
        return this.f74469J[0];
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0086 A[PHI: r0
      0x0086: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:46:0x0086, B:36:0x007f, B:24:0x0051, B:26:0x0057, B:28:0x0063, B:30:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0086 -> B:40:0x0087). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: I0 */
    public void m71085I0(String str) {
        float fAbs;
        int i10 = 0;
        if (str == null || str.length() == 0) {
            this.f74508f0 = LlmConfig.TEMPERATURE_MIN;
            return;
        }
        int length = str.length();
        int iIndexOf = str.indexOf(44);
        int i11 = 0;
        int i12 = -1;
        if (iIndexOf > 0 && iIndexOf < length - 1) {
            String strSubstring = str.substring(0, iIndexOf);
            if (!strSubstring.equalsIgnoreCase("W")) {
                i11 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
            }
            i12 = i11;
            i11 = iIndexOf + 1;
        }
        int iIndexOf2 = str.indexOf(58);
        try {
            if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                String strSubstring2 = str.substring(i11);
                if (strSubstring2.length() > 0) {
                    fAbs = Float.parseFloat(strSubstring2);
                } else {
                    fAbs = i10;
                }
            } else {
                String strSubstring3 = str.substring(i11, iIndexOf2);
                String strSubstring4 = str.substring(iIndexOf2 + 1);
                if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                    fAbs = i10;
                } else {
                    float f10 = Float.parseFloat(strSubstring3);
                    float f11 = Float.parseFloat(strSubstring4);
                    if (f10 <= LlmConfig.TEMPERATURE_MIN || f11 <= LlmConfig.TEMPERATURE_MIN) {
                        fAbs = i10;
                    } else {
                        fAbs = i12 == 1 ? Math.abs(f11 / f10) : Math.abs(f10 / f11);
                    }
                }
            }
        } catch (NumberFormatException unused) {
        }
        i10 = (fAbs > i10 ? 1 : (fAbs == i10 ? 0 : -1));
        if (i10 > 0) {
            this.f74508f0 = fAbs;
            this.f74510g0 = i12;
        }
    }

    /* JADX INFO: renamed from: J */
    public int m71086J() {
        return this.f74528p0;
    }

    /* JADX INFO: renamed from: J0 */
    public void m71087J0(int i10) {
        if (this.f74473L) {
            int i11 = i10 - this.f74524n0;
            int i12 = this.f74506e0 + i11;
            this.f74514i0 = i11;
            this.f74485R.m71065t(i11);
            this.f74489T.m71065t(i12);
            this.f74491U.m71065t(i10);
            this.f74529q = true;
        }
    }

    /* JADX INFO: renamed from: K */
    public int m71088K() {
        return this.f74526o0;
    }

    /* JADX INFO: renamed from: K0 */
    public void m71089K0(int i10, int i11) {
        if (this.f74527p) {
            return;
        }
        this.f74483Q.m71065t(i10);
        this.f74487S.m71065t(i11);
        this.f74512h0 = i10;
        this.f74504d0 = i11 - i10;
        this.f74527p = true;
    }

    /* JADX INFO: renamed from: L */
    public C13245e m71090L(int i10) {
        C13244d c13244d;
        C13244d c13244d2;
        if (i10 != 0) {
            if (i10 == 1 && (c13244d2 = (c13244d = this.f74489T).f74436f) != null && c13244d2.f74436f == c13244d) {
                return c13244d2.f74434d;
            }
            return null;
        }
        C13244d c13244d3 = this.f74487S;
        C13244d c13244d4 = c13244d3.f74436f;
        if (c13244d4 == null || c13244d4.f74436f != c13244d3) {
            return null;
        }
        return c13244d4.f74434d;
    }

    /* JADX INFO: renamed from: L0 */
    public void m71091L0(int i10) {
        this.f74483Q.m71065t(i10);
        this.f74512h0 = i10;
    }

    /* JADX INFO: renamed from: M */
    public C13245e m71092M() {
        return this.f74502c0;
    }

    /* JADX INFO: renamed from: M0 */
    public void m71093M0(int i10) {
        this.f74485R.m71065t(i10);
        this.f74514i0 = i10;
    }

    /* JADX INFO: renamed from: N */
    public C13245e m71094N(int i10) {
        C13244d c13244d;
        C13244d c13244d2;
        if (i10 != 0) {
            if (i10 == 1 && (c13244d2 = (c13244d = this.f74485R).f74436f) != null && c13244d2.f74436f == c13244d) {
                return c13244d2.f74434d;
            }
            return null;
        }
        C13244d c13244d3 = this.f74483Q;
        C13244d c13244d4 = c13244d3.f74436f;
        if (c13244d4 == null || c13244d4.f74436f != c13244d3) {
            return null;
        }
        return c13244d4.f74434d;
    }

    /* JADX INFO: renamed from: N0 */
    public void m71095N0(int i10, int i11) {
        if (this.f74529q) {
            return;
        }
        this.f74485R.m71065t(i10);
        this.f74489T.m71065t(i11);
        this.f74514i0 = i10;
        this.f74506e0 = i11 - i10;
        if (this.f74473L) {
            this.f74491U.m71065t(i10 + this.f74524n0);
        }
        this.f74529q = true;
    }

    /* JADX INFO: renamed from: O */
    public int m71096O() {
        return m71118Z() + this.f74504d0;
    }

    /* JADX INFO: renamed from: O0 */
    public void m71097O0(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16 = i12 - i10;
        int i17 = i13 - i11;
        this.f74512h0 = i10;
        this.f74514i0 = i11;
        if (this.f74538u0 == 8) {
            this.f74504d0 = 0;
            this.f74506e0 = 0;
            return;
        }
        b[] bVarArr = this.f74500b0;
        b bVar = bVarArr[0];
        b bVar2 = b.FIXED;
        if (bVar == bVar2 && i16 < (i15 = this.f74504d0)) {
            i16 = i15;
        }
        if (bVarArr[1] == bVar2 && i17 < (i14 = this.f74506e0)) {
            i17 = i14;
        }
        this.f74504d0 = i16;
        this.f74506e0 = i17;
        int i18 = this.f74528p0;
        if (i17 < i18) {
            this.f74506e0 = i18;
        }
        int i19 = this.f74526o0;
        if (i16 < i19) {
            this.f74504d0 = i19;
        }
        int i20 = this.f74451A;
        if (i20 > 0 && bVar == b.MATCH_CONSTRAINT) {
            this.f74504d0 = Math.min(this.f74504d0, i20);
        }
        int i21 = this.f74457D;
        if (i21 > 0 && this.f74500b0[1] == b.MATCH_CONSTRAINT) {
            this.f74506e0 = Math.min(this.f74506e0, i21);
        }
        int i22 = this.f74504d0;
        if (i16 != i22) {
            this.f74519l = i22;
        }
        int i23 = this.f74506e0;
        if (i17 != i23) {
            this.f74521m = i23;
        }
    }

    /* JADX INFO: renamed from: P */
    public AbstractC13485p m71098P(int i10) {
        if (i10 == 0) {
            return this.f74505e;
        }
        if (i10 == 1) {
            return this.f74507f;
        }
        return null;
    }

    /* JADX INFO: renamed from: P0 */
    public void m71099P0(boolean z10) {
        this.f74473L = z10;
    }

    /* JADX INFO: renamed from: Q */
    public void mo71100Q(StringBuilder sb2) {
        sb2.append("  " + this.f74525o + ":{\n");
        StringBuilder sb3 = new StringBuilder("    actualWidth:");
        sb3.append(this.f74504d0);
        sb2.append(sb3.toString());
        sb2.append("\n");
        sb2.append("    actualHeight:" + this.f74506e0);
        sb2.append("\n");
        sb2.append("    actualLeft:" + this.f74512h0);
        sb2.append("\n");
        sb2.append("    actualTop:" + this.f74514i0);
        sb2.append("\n");
        m71104S(sb2, "left", this.f74483Q);
        m71104S(sb2, "top", this.f74485R);
        m71104S(sb2, "right", this.f74487S);
        m71104S(sb2, "bottom", this.f74489T);
        m71104S(sb2, "baseline", this.f74491U);
        m71104S(sb2, "centerX", this.f74492V);
        m71104S(sb2, "centerY", this.f74493W);
        m71102R(sb2, "    width", this.f74504d0, this.f74526o0, this.f74469J[0], this.f74519l, this.f74547z, this.f74541w, this.f74453B, this.f74500b0[0], this.f74478N0[0]);
        m71102R(sb2, "    height", this.f74506e0, this.f74528p0, this.f74469J[1], this.f74521m, this.f74455C, this.f74543x, this.f74459E, this.f74500b0[1], this.f74478N0[1]);
        m71075D0(sb2, "    dimensionRatio", this.f74508f0, this.f74510g0);
        m71069A0(sb2, "    horizontalBias", this.f74530q0, f74450U0);
        m71069A0(sb2, "    verticalBias", this.f74532r0, f74450U0);
        m71071B0(sb2, "    horizontalChainStyle", this.f74470J0, 0);
        m71071B0(sb2, "    verticalChainStyle", this.f74472K0, 0);
        sb2.append("  }");
    }

    /* JADX INFO: renamed from: Q0 */
    public void m71101Q0(int i10) {
        this.f74506e0 = i10;
        int i11 = this.f74528p0;
        if (i10 < i11) {
            this.f74506e0 = i11;
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m71102R(StringBuilder sb2, String str, int i10, int i11, int i12, int i13, int i14, int i15, float f10, b bVar, float f11) {
        sb2.append(str);
        sb2.append(" :  {\n");
        m71073C0(sb2, "      behavior", bVar.toString(), b.FIXED.toString());
        m71071B0(sb2, "      size", i10, 0);
        m71071B0(sb2, "      min", i11, 0);
        m71071B0(sb2, "      max", i12, Integer.MAX_VALUE);
        m71071B0(sb2, "      matchMin", i14, 0);
        m71071B0(sb2, "      matchDef", i15, 0);
        m71069A0(sb2, "      matchPercent", f10, 1.0f);
        sb2.append("    },\n");
    }

    /* JADX INFO: renamed from: R0 */
    public void m71103R0(float f10) {
        this.f74530q0 = f10;
    }

    /* JADX INFO: renamed from: S */
    public final void m71104S(StringBuilder sb2, String str, C13244d c13244d) {
        if (c13244d.f74436f == null) {
            return;
        }
        sb2.append("    ");
        sb2.append(str);
        sb2.append(" : [ '");
        sb2.append(c13244d.f74436f);
        sb2.append("'");
        if (c13244d.f74438h != Integer.MIN_VALUE || c13244d.f74437g != 0) {
            sb2.append(SystemInfoUtil.COMMA);
            sb2.append(c13244d.f74437g);
            if (c13244d.f74438h != Integer.MIN_VALUE) {
                sb2.append(SystemInfoUtil.COMMA);
                sb2.append(c13244d.f74438h);
                sb2.append(SystemInfoUtil.COMMA);
            }
        }
        sb2.append(" ] ,\n");
    }

    /* JADX INFO: renamed from: S0 */
    public void m71105S0(int i10) {
        this.f74470J0 = i10;
    }

    /* JADX INFO: renamed from: T */
    public float m71106T() {
        return this.f74532r0;
    }

    /* JADX INFO: renamed from: T0 */
    public void m71107T0(int i10, int i11) {
        this.f74512h0 = i10;
        int i12 = i11 - i10;
        this.f74504d0 = i12;
        int i13 = this.f74526o0;
        if (i12 < i13) {
            this.f74504d0 = i13;
        }
    }

    /* JADX INFO: renamed from: U */
    public int m71108U() {
        return this.f74472K0;
    }

    /* JADX INFO: renamed from: U0 */
    public void m71109U0(b bVar) {
        this.f74500b0[0] = bVar;
    }

    /* JADX INFO: renamed from: V */
    public b m71110V() {
        return this.f74500b0[1];
    }

    /* JADX INFO: renamed from: V0 */
    public void m71111V0(int i10, int i11, int i12, float f10) {
        this.f74541w = i10;
        this.f74547z = i11;
        if (i12 == Integer.MAX_VALUE) {
            i12 = 0;
        }
        this.f74451A = i12;
        this.f74453B = f10;
        if (f10 <= LlmConfig.TEMPERATURE_MIN || f10 >= 1.0f || i10 != 0) {
            return;
        }
        this.f74541w = 2;
    }

    /* JADX INFO: renamed from: W */
    public int m71112W() {
        int i10 = this.f74483Q != null ? this.f74485R.f74437g : 0;
        return this.f74487S != null ? i10 + this.f74489T.f74437g : i10;
    }

    /* JADX INFO: renamed from: W0 */
    public void m71113W0(float f10) {
        this.f74478N0[0] = f10;
    }

    /* JADX INFO: renamed from: X */
    public int m71114X() {
        return this.f74538u0;
    }

    /* JADX INFO: renamed from: X0 */
    public void m71115X0(int i10, boolean z10) {
        this.f74498a0[i10] = z10;
    }

    /* JADX INFO: renamed from: Y */
    public int m71116Y() {
        if (this.f74538u0 == 8) {
            return 0;
        }
        return this.f74504d0;
    }

    /* JADX INFO: renamed from: Y0 */
    public void m71117Y0(boolean z10) {
        this.f74475M = z10;
    }

    /* JADX INFO: renamed from: Z */
    public int m71118Z() {
        C13245e c13245e = this.f74502c0;
        return (c13245e == null || !(c13245e instanceof C13246f)) ? this.f74512h0 : ((C13246f) c13245e).f74561c1 + this.f74512h0;
    }

    /* JADX INFO: renamed from: Z0 */
    public void m71119Z0(boolean z10) {
        this.f74477N = z10;
    }

    /* JADX INFO: renamed from: a0 */
    public int m71120a0() {
        C13245e c13245e = this.f74502c0;
        return (c13245e == null || !(c13245e instanceof C13246f)) ? this.f74514i0 : ((C13246f) c13245e).f74562d1 + this.f74514i0;
    }

    /* JADX INFO: renamed from: a1 */
    public void m71121a1(int i10, int i11) {
        this.f74479O = i10;
        this.f74481P = i11;
        m71128d1(false);
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m71122b0() {
        return this.f74473L;
    }

    /* JADX INFO: renamed from: b1 */
    public void m71123b1(int i10) {
        this.f74469J[1] = i10;
    }

    /* JADX INFO: renamed from: c0 */
    public boolean m71124c0(int i10) {
        if (i10 == 0) {
            return (this.f74483Q.f74436f != null ? 1 : 0) + (this.f74487S.f74436f != null ? 1 : 0) < 2;
        }
        return ((this.f74485R.f74436f != null ? 1 : 0) + (this.f74489T.f74436f != null ? 1 : 0)) + (this.f74491U.f74436f != null ? 1 : 0) < 2;
    }

    /* JADX INFO: renamed from: c1 */
    public void m71125c1(int i10) {
        this.f74469J[0] = i10;
    }

    /* JADX INFO: renamed from: d */
    public final void m71126d() {
        this.f74496Z.add(this.f74483Q);
        this.f74496Z.add(this.f74485R);
        this.f74496Z.add(this.f74487S);
        this.f74496Z.add(this.f74489T);
        this.f74496Z.add(this.f74492V);
        this.f74496Z.add(this.f74493W);
        this.f74496Z.add(this.f74494X);
        this.f74496Z.add(this.f74491U);
    }

    /* JADX INFO: renamed from: d0 */
    public boolean m71127d0() {
        int size = this.f74496Z.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f74496Z.get(i10).m71058m()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d1 */
    public void m71128d1(boolean z10) {
        this.f74513i = z10;
    }

    /* JADX INFO: renamed from: e */
    public void m71129e(C13246f c13246f, C1450d c1450d, HashSet<C13245e> hashSet, int i10, boolean z10) {
        if (z10) {
            if (!hashSet.contains(this)) {
                return;
            }
            C13251k.m71293a(c13246f, c1450d, this);
            hashSet.remove(this);
            mo71034g(c1450d, c13246f.m71212Z1(64));
        }
        if (i10 == 0) {
            HashSet<C13244d> hashSetM71049d = this.f74483Q.m71049d();
            if (hashSetM71049d != null) {
                Iterator<C13244d> it = hashSetM71049d.iterator();
                while (it.hasNext()) {
                    it.next().f74434d.m71129e(c13246f, c1450d, hashSet, i10, true);
                }
            }
            HashSet<C13244d> hashSetM71049d2 = this.f74487S.m71049d();
            if (hashSetM71049d2 != null) {
                Iterator<C13244d> it2 = hashSetM71049d2.iterator();
                while (it2.hasNext()) {
                    it2.next().f74434d.m71129e(c13246f, c1450d, hashSet, i10, true);
                }
                return;
            }
            return;
        }
        HashSet<C13244d> hashSetM71049d3 = this.f74485R.m71049d();
        if (hashSetM71049d3 != null) {
            Iterator<C13244d> it3 = hashSetM71049d3.iterator();
            while (it3.hasNext()) {
                it3.next().f74434d.m71129e(c13246f, c1450d, hashSet, i10, true);
            }
        }
        HashSet<C13244d> hashSetM71049d4 = this.f74489T.m71049d();
        if (hashSetM71049d4 != null) {
            Iterator<C13244d> it4 = hashSetM71049d4.iterator();
            while (it4.hasNext()) {
                it4.next().f74434d.m71129e(c13246f, c1450d, hashSet, i10, true);
            }
        }
        HashSet<C13244d> hashSetM71049d5 = this.f74491U.m71049d();
        if (hashSetM71049d5 != null) {
            Iterator<C13244d> it5 = hashSetM71049d5.iterator();
            while (it5.hasNext()) {
                it5.next().f74434d.m71129e(c13246f, c1450d, hashSet, i10, true);
            }
        }
    }

    /* JADX INFO: renamed from: e0 */
    public boolean m71130e0() {
        return (this.f74519l == -1 && this.f74521m == -1) ? false : true;
    }

    /* JADX INFO: renamed from: e1 */
    public void m71131e1(int i10) {
        if (i10 < 0) {
            this.f74528p0 = 0;
        } else {
            this.f74528p0 = i10;
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m71132f() {
        return (this instanceof C13253m) || (this instanceof C13248h);
    }

    /* JADX INFO: renamed from: f0 */
    public boolean m71133f0(int i10, int i11) {
        C13244d c13244d;
        C13244d c13244d2;
        if (i10 == 0) {
            C13244d c13244d3 = this.f74483Q.f74436f;
            return c13244d3 != null && c13244d3.m71059n() && (c13244d2 = this.f74487S.f74436f) != null && c13244d2.m71059n() && (this.f74487S.f74436f.m71050e() - this.f74487S.m71051f()) - (this.f74483Q.f74436f.m71050e() + this.f74483Q.m71051f()) >= i11;
        }
        C13244d c13244d4 = this.f74485R.f74436f;
        if (c13244d4 != null && c13244d4.m71059n() && (c13244d = this.f74489T.f74436f) != null && c13244d.m71059n() && (this.f74489T.f74436f.m71050e() - this.f74489T.m71051f()) - (this.f74485R.f74436f.m71050e() + this.f74485R.m71051f()) >= i11) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f1 */
    public void m71134f1(int i10) {
        if (i10 < 0) {
            this.f74526o0 = 0;
        } else {
            this.f74526o0 = i10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:185:0x02be  */
    /* JADX WARN: Code duplicated, block: B:187:0x02c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:190:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:193:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:197:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    /* JADX WARN: Code duplicated, block: B:200:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:203:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:205:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:206:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:209:0x030b  */
    /* JADX WARN: Code duplicated, block: B:230:0x036a  */
    /* JADX WARN: Code duplicated, block: B:245:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:261:0x0449  */
    /* JADX WARN: Code duplicated, block: B:264:0x045b  */
    /* JADX WARN: Code duplicated, block: B:265:0x045d  */
    /* JADX WARN: Code duplicated, block: B:267:0x0460  */
    /* JADX WARN: Code duplicated, block: B:289:0x0499  */
    /* JADX WARN: Code duplicated, block: B:291:0x049f  */
    /* JADX WARN: Code duplicated, block: B:293:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:295:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:297:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:298:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:304:0x0537  */
    /* JADX WARN: Code duplicated, block: B:306:0x053e  */
    /* JADX WARN: Code duplicated, block: B:308:0x0547  */
    /* JADX WARN: Code duplicated, block: B:309:0x0554  */
    /* JADX WARN: Code duplicated, block: B:310:0x0557  */
    /* JADX WARN: Code duplicated, block: B:313:0x056d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public void mo71034g(C1450d c1450d, boolean z10) {
        boolean z11;
        boolean z12;
        C13245e c13245e;
        C13245e c13245e2;
        boolean z13;
        boolean z14;
        int i10;
        C1455i c1455i;
        int i11;
        int i12;
        boolean z15;
        int i13;
        boolean z16;
        b bVar;
        b bVar2;
        boolean z17;
        int i14;
        int i15;
        boolean z18;
        C1455i c1455i2;
        C1455i c1455i3;
        C1455i c1455i4;
        int i16;
        int i17;
        char c10;
        int i18;
        int i19;
        C1450d c1450d2;
        int i20;
        float f10;
        C13244d c13244d;
        boolean z19;
        C13483n c13483n;
        C13481l c13481l;
        int i21;
        int i22;
        boolean zM71146k0;
        boolean zM71152m0;
        C13481l c13481l2;
        C13483n c13483n2;
        C1450d c1450d3 = c1450d;
        C1455i c1455iM7710q = c1450d3.m7710q(this.f74483Q);
        C1455i c1455iM7710q2 = c1450d3.m7710q(this.f74487S);
        C1455i c1455iM7710q3 = c1450d3.m7710q(this.f74485R);
        C1455i c1455iM7710q4 = c1450d3.m7710q(this.f74489T);
        C1455i c1455iM7710q5 = c1450d3.m7710q(this.f74491U);
        C13245e c13245e3 = this.f74502c0;
        if (c13245e3 == null) {
            z11 = false;
            z12 = false;
        } else {
            z12 = c13245e3 != null && c13245e3.f74500b0[0] == b.WRAP_CONTENT;
            z11 = c13245e3 != null && c13245e3.f74500b0[1] == b.WRAP_CONTENT;
            int i23 = this.f74539v;
            if (i23 == 1) {
                z11 = false;
            } else if (i23 == 2) {
                z12 = false;
            } else if (i23 == 3) {
                z11 = false;
                z12 = false;
            }
        }
        if (this.f74538u0 == 8 && !this.f74540v0 && !m71127d0()) {
            boolean[] zArr = this.f74498a0;
            if (!zArr[0] && !zArr[1]) {
                return;
            }
        }
        boolean z20 = this.f74527p;
        if (z20 || this.f74529q) {
            if (z20) {
                c1450d3.m7699f(c1455iM7710q, this.f74512h0);
                c1450d3.m7699f(c1455iM7710q2, this.f74512h0 + this.f74504d0);
                if (z12 && (c13245e2 = this.f74502c0) != null) {
                    if (this.f74517k) {
                        C13246f c13246f = (C13246f) c13245e2;
                        c13246f.m71192E1(this.f74483Q);
                        c13246f.m71191D1(this.f74487S);
                    } else {
                        c1450d3.m7701h(c1450d3.m7710q(c13245e2.f74487S), c1455iM7710q2, 0, 5);
                    }
                }
            }
            if (this.f74529q) {
                c1450d3.m7699f(c1455iM7710q3, this.f74514i0);
                c1450d3.m7699f(c1455iM7710q4, this.f74514i0 + this.f74506e0);
                if (this.f74491U.m71058m()) {
                    c1450d3.m7699f(c1455iM7710q5, this.f74514i0 + this.f74524n0);
                }
                if (z11 && (c13245e = this.f74502c0) != null) {
                    if (this.f74517k) {
                        C13246f c13246f2 = (C13246f) c13245e;
                        c13246f2.m71197J1(this.f74485R);
                        c13246f2.m71196I1(this.f74489T);
                    } else {
                        c1450d3.m7701h(c1450d3.m7710q(c13245e.f74489T), c1455iM7710q4, 0, 5);
                    }
                }
            }
            if (this.f74527p && this.f74529q) {
                this.f74527p = false;
                this.f74529q = false;
                return;
            }
        }
        boolean z21 = C1450d.f6643s;
        if (z10 && (c13481l2 = this.f74505e) != null && (c13483n2 = this.f74507f) != null) {
            C13475f c13475f = c13481l2.f75522h;
            if (c13475f.f75472j && c13481l2.f75523i.f75472j && c13483n2.f75522h.f75472j && c13483n2.f75523i.f75472j) {
                c1450d3.m7699f(c1455iM7710q, c13475f.f75469g);
                c1450d3.m7699f(c1455iM7710q2, this.f74505e.f75523i.f75469g);
                c1450d3.m7699f(c1455iM7710q3, this.f74507f.f75522h.f75469g);
                c1450d3.m7699f(c1455iM7710q4, this.f74507f.f75523i.f75469g);
                c1450d3.m7699f(c1455iM7710q5, this.f74507f.f75498k.f75469g);
                if (this.f74502c0 != null) {
                    if (z12 && this.f74509g[0] && !m71146k0()) {
                        c1450d3.m7701h(c1450d3.m7710q(this.f74502c0.f74487S), c1455iM7710q2, 0, 8);
                    }
                    if (z11 && this.f74509g[1] && !m71152m0()) {
                        c1450d3.m7701h(c1450d3.m7710q(this.f74502c0.f74489T), c1455iM7710q4, 0, 8);
                    }
                }
                this.f74527p = false;
                this.f74529q = false;
                return;
            }
        }
        if (this.f74502c0 != null) {
            if (m71137h0(0)) {
                ((C13246f) this.f74502c0).m71188A1(this, 0);
                zM71146k0 = true;
            } else {
                zM71146k0 = m71146k0();
            }
            if (m71137h0(1)) {
                ((C13246f) this.f74502c0).m71188A1(this, 1);
                zM71152m0 = true;
            } else {
                zM71152m0 = m71152m0();
            }
            if (!zM71146k0 && z12 && this.f74538u0 != 8 && this.f74483Q.f74436f == null && this.f74487S.f74436f == null) {
                c1450d3.m7701h(c1450d3.m7710q(this.f74502c0.f74487S), c1455iM7710q2, 0, 1);
            }
            if (!zM71152m0 && z11 && this.f74538u0 != 8 && this.f74485R.f74436f == null && this.f74489T.f74436f == null && this.f74491U == null) {
                c1450d3.m7701h(c1450d3.m7710q(this.f74502c0.f74489T), c1455iM7710q4, 0, 1);
            }
            z13 = zM71146k0;
            z14 = zM71152m0;
        } else {
            z13 = false;
            z14 = false;
        }
        int i24 = this.f74504d0;
        int i25 = this.f74526o0;
        if (i24 >= i25) {
            i25 = i24;
        }
        int i26 = this.f74506e0;
        int i27 = this.f74528p0;
        if (i26 >= i27) {
            i27 = i26;
        }
        b[] bVarArr = this.f74500b0;
        b bVar3 = bVarArr[0];
        b bVar4 = b.MATCH_CONSTRAINT;
        boolean z22 = bVar3 != bVar4;
        b bVar5 = bVarArr[1];
        boolean z23 = bVar5 != bVar4;
        int i28 = this.f74510g0;
        this.f74465H = i28;
        int i29 = i25;
        float f11 = this.f74508f0;
        this.f74467I = f11;
        int i30 = this.f74541w;
        int i31 = this.f74543x;
        if (f11 > LlmConfig.TEMPERATURE_MIN) {
            i10 = i27;
            if (this.f74538u0 != 8) {
                i11 = (bVar3 == bVar4 && i30 == 0) ? 3 : i30;
                int i32 = (bVar5 == bVar4 && i31 == 0) ? 3 : i31;
                if (bVar3 == bVar4 && bVar5 == bVar4) {
                    c1455i = c1455iM7710q2;
                    i22 = 3;
                    if (i11 == 3 && i32 == 3) {
                        m71171t1(z12, z11, z22, z23);
                    }
                    i12 = i32;
                    z15 = true;
                    int[] iArr = this.f74545y;
                    iArr[0] = i11;
                    iArr[1] = i12;
                    this.f74511h = z15;
                    if (z15) {
                        int i33 = this.f74465H;
                        i13 = -1;
                        boolean z24 = i33 != 0 || i33 == -1;
                        if (z15 || !((i21 = this.f74465H) == 1 || i21 == i13)) {
                            z16 = false;
                        } else {
                            z16 = true;
                        }
                        bVar = this.f74500b0[0];
                        bVar2 = b.WRAP_CONTENT;
                        if (bVar == bVar2 || !(this instanceof C13246f)) {
                            z17 = false;
                        } else {
                            z17 = true;
                        }
                        if (z17) {
                            i14 = 0;
                        } else {
                            i14 = i29;
                        }
                        boolean z25 = !this.f74494X.m71060o();
                        boolean[] zArr2 = this.f74498a0;
                        boolean z26 = zArr2[0];
                        boolean z27 = zArr2[1];
                        if (this.f74535t != 2 || this.f74527p) {
                            i15 = i11;
                            z18 = z12;
                        } else {
                            if (z10 && (c13481l = this.f74505e) != null) {
                                C13475f c13475f2 = c13481l.f75522h;
                                if (c13475f2.f75472j && c13481l.f75523i.f75472j) {
                                    if (z10) {
                                        c1450d3.m7699f(c1455iM7710q, c13475f2.f75469g);
                                        C1455i c1455i5 = c1455i;
                                        c1450d3.m7699f(c1455i5, this.f74505e.f75523i.f75469g);
                                        if (this.f74502c0 != null && z12 && this.f74509g[0] && !m71146k0()) {
                                            c1450d3.m7701h(c1450d3.m7710q(this.f74502c0.f74487S), c1455i5, 0, 8);
                                        }
                                        c1455i = c1455i5;
                                    }
                                    i15 = i11;
                                    z18 = z12;
                                }
                            }
                            C1455i c1455i6 = c1455i;
                            C13245e c13245e4 = this.f74502c0;
                            C1455i c1455iM7710q6 = c13245e4 != null ? c1450d3.m7710q(c13245e4.f74487S) : null;
                            C13245e c13245e5 = this.f74502c0;
                            C1455i c1455iM7710q7 = c13245e5 != null ? c1450d3.m7710q(c13245e5.f74483Q) : null;
                            boolean z28 = this.f74509g[0];
                            b[] bVarArr2 = this.f74500b0;
                            c1455i = c1455i6;
                            b bVar6 = bVarArr2[0];
                            C13244d c13244d2 = this.f74483Q;
                            C1455i c1455i7 = c1455iM7710q7;
                            C13244d c13244d3 = this.f74487S;
                            z15 = z15;
                            z18 = z12;
                            int i34 = this.f74512h0;
                            int i35 = this.f74526o0;
                            int i36 = this.f74469J[0];
                            float f12 = this.f74530q0;
                            boolean z29 = bVarArr2[1] == bVar4;
                            c1455iM7710q = c1455iM7710q;
                            boolean z30 = z11;
                            C1455i c1455i8 = c1455iM7710q6;
                            z11 = z30;
                            i15 = i11;
                            bVar2 = bVar2;
                            c1450d3 = c1450d;
                            m71139i(c1450d3, true, z18, z11, z28, c1455i7, c1455i8, bVar6, z17, c13244d2, c13244d3, i34, i14, i35, i36, f12, z24, z29, z13, z14, z26, i15, i12, this.f74547z, this.f74451A, this.f74453B, z25);
                        }
                        if (z10 || (c13483n = this.f74507f) == null) {
                            c1455i2 = r24;
                            c1455i3 = r25;
                            c1455i4 = r26;
                            i16 = 0;
                            i17 = 8;
                            c10 = 1;
                            i18 = 1;
                        } else {
                            C13475f c13475f3 = c13483n.f75522h;
                            if (c13475f3.f75472j && c13483n.f75523i.f75472j) {
                                int i37 = c13475f3.f75469g;
                                c1455i2 = c1455iM7710q3;
                                c1450d3.m7699f(c1455i2, i37);
                                c1455i3 = c1455iM7710q4;
                                c1450d3.m7699f(c1455i3, this.f74507f.f75523i.f75469g);
                                c1455i4 = c1455iM7710q5;
                                c1450d3.m7699f(c1455i4, this.f74507f.f75498k.f75469g);
                                C13245e c13245e6 = this.f74502c0;
                                if (c13245e6 == null || z14 || !z11) {
                                    i16 = 0;
                                    i17 = 8;
                                    c10 = 1;
                                } else {
                                    c10 = 1;
                                    if (this.f74509g[1]) {
                                        i16 = 0;
                                        i17 = 8;
                                        c1450d3.m7701h(c1450d3.m7710q(c13245e6.f74489T), c1455i3, 0, 8);
                                    } else {
                                        i16 = 0;
                                        i17 = 8;
                                    }
                                }
                                i18 = i16;
                            } else {
                                c1455i2 = r24;
                                c1455i3 = r25;
                                c1455i4 = r26;
                                i16 = 0;
                                i17 = 8;
                                c10 = 1;
                                i18 = 1;
                            }
                        }
                        if (this.f74537u == 2) {
                            i19 = i16;
                        } else {
                            i19 = i18;
                        }
                        if (i19 == 0 && !this.f74529q) {
                            boolean z31 = (this.f74500b0[c10] == bVar2 && (this instanceof C13246f)) ? c10 : i16;
                            int i38 = z31 != 0 ? i16 : i10;
                            C13245e c13245e7 = this.f74502c0;
                            C1455i c1455iM7710q8 = c13245e7 != null ? c1450d3.m7710q(c13245e7.f74489T) : null;
                            C13245e c13245e8 = this.f74502c0;
                            C1455i c1455iM7710q9 = c13245e8 != null ? c1450d3.m7710q(c13245e8.f74485R) : null;
                            if (this.f74524n0 <= 0) {
                                z19 = z25;
                                if (this.f74538u0 == i17) {
                                    c13244d = this.f74491U;
                                    if (c13244d.f74436f != null) {
                                        c1450d3.m7698e(c1455i4, c1455i2, m71163r(), i17);
                                        c1450d3.m7698e(c1455i4, c1450d3.m7710q(this.f74491U.f74436f), this.f74491U.m71051f(), i17);
                                        if (z11) {
                                            c1450d3.m7701h(c1455iM7710q8, c1450d3.m7710q(this.f74489T), i16, 5);
                                        }
                                        z19 = i16;
                                    } else if (this.f74538u0 == i17) {
                                        c1450d3.m7698e(c1455i4, c1455i2, c13244d.m71051f(), i17);
                                        z19 = z25;
                                    } else {
                                        c1450d3.m7698e(c1455i4, c1455i2, m71163r(), i17);
                                        z19 = z25;
                                    }
                                }
                            } else {
                                c13244d = this.f74491U;
                                if (c13244d.f74436f != null) {
                                    c1450d3.m7698e(c1455i4, c1455i2, m71163r(), i17);
                                    c1450d3.m7698e(c1455i4, c1450d3.m7710q(this.f74491U.f74436f), this.f74491U.m71051f(), i17);
                                    if (z11) {
                                        c1450d3.m7701h(c1455iM7710q8, c1450d3.m7710q(this.f74489T), i16, 5);
                                    }
                                    z19 = i16;
                                } else if (this.f74538u0 == i17) {
                                    c1450d3.m7698e(c1455i4, c1455i2, c13244d.m71051f(), i17);
                                    z19 = z25;
                                } else {
                                    c1450d3.m7698e(c1455i4, c1455i2, m71163r(), i17);
                                    z19 = z25;
                                }
                            }
                            boolean z32 = this.f74509g[c10];
                            b[] bVarArr3 = this.f74500b0;
                            int i39 = i16;
                            m71139i(c1450d, false, z11, z18, z32, c1455iM7710q9, c1455iM7710q8, bVarArr3[c10], z31, this.f74485R, this.f74489T, this.f74514i0, i38, this.f74528p0, this.f74469J[c10], this.f74532r0, z16, bVarArr3[i39] == bVar4 ? c10 : i39, z14, z13, z27, i12, i15, this.f74455C, this.f74457D, this.f74459E, z19);
                        }
                        if (z15) {
                            i20 = this.f74465H;
                            f10 = this.f74467I;
                            if (i20 == 1) {
                                c1450d.m7704k(c1455i3, c1455i2, c1455i, c1455iM7710q, f10, 8);
                                c1450d2 = c1450d;
                            } else {
                                c1450d.m7704k(c1455i, c1455iM7710q, c1455i3, c1455i2, f10, 8);
                                c1450d2 = c1450d;
                            }
                        } else {
                            c1450d2 = c1450d;
                        }
                        if (this.f74494X.m71060o()) {
                            c1450d2.m7695b(this, this.f74494X.m71055j().m71053h(), (float) Math.toRadians(this.f74471K + 90.0f), this.f74494X.m71051f());
                        }
                        this.f74527p = false;
                        this.f74529q = false;
                    }
                    i13 = -1;
                    if (z15) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    bVar = this.f74500b0[0];
                    bVar2 = b.WRAP_CONTENT;
                    if (bVar == bVar2) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        i14 = 0;
                    } else {
                        i14 = i29;
                    }
                    boolean z210 = !this.f74494X.m71060o();
                    boolean[] zArr3 = this.f74498a0;
                    boolean z211 = zArr3[0];
                    boolean z212 = zArr3[1];
                    if (this.f74535t != 2) {
                        i15 = i11;
                        z18 = z12;
                    } else {
                        i15 = i11;
                        z18 = z12;
                    }
                    if (z10) {
                        c1455i2 = r24;
                        c1455i3 = r25;
                        c1455i4 = r26;
                        i16 = 0;
                        i17 = 8;
                        c10 = 1;
                        i18 = 1;
                    } else {
                        c1455i2 = r24;
                        c1455i3 = r25;
                        c1455i4 = r26;
                        i16 = 0;
                        i17 = 8;
                        c10 = 1;
                        i18 = 1;
                    }
                    if (this.f74537u == 2) {
                        i19 = i16;
                    } else {
                        i19 = i18;
                    }
                    if (i19 == 0) {
                    }
                    if (z15) {
                        i20 = this.f74465H;
                        f10 = this.f74467I;
                        if (i20 == 1) {
                            c1450d.m7704k(c1455i3, c1455i2, c1455i, c1455iM7710q, f10, 8);
                            c1450d2 = c1450d;
                        } else {
                            c1450d.m7704k(c1455i, c1455iM7710q, c1455i3, c1455i2, f10, 8);
                            c1450d2 = c1450d;
                        }
                    } else {
                        c1450d2 = c1450d;
                    }
                    if (this.f74494X.m71060o()) {
                        c1450d2.m7695b(this, this.f74494X.m71055j().m71053h(), (float) Math.toRadians(this.f74471K + 90.0f), this.f74494X.m71051f());
                    }
                    this.f74527p = false;
                    this.f74529q = false;
                }
                c1455i = c1455iM7710q2;
                i22 = 3;
                if (bVar3 == bVar4 && i11 == i22) {
                    this.f74465H = 0;
                    i29 = (int) (i26 * f11);
                    if (bVar5 != bVar4) {
                        i11 = 4;
                        i12 = i32;
                    } else {
                        i12 = i32;
                        z15 = true;
                    }
                    int[] iArr2 = this.f74545y;
                    iArr2[0] = i11;
                    iArr2[1] = i12;
                    this.f74511h = z15;
                    if (z15) {
                        int i310 = this.f74465H;
                        i13 = -1;
                        if (i310 != 0) {
                        }
                        if (z15) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        bVar = this.f74500b0[0];
                        bVar2 = b.WRAP_CONTENT;
                        if (bVar == bVar2) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        if (z17) {
                            i14 = 0;
                        } else {
                            i14 = i29;
                        }
                        boolean z213 = !this.f74494X.m71060o();
                        boolean[] zArr4 = this.f74498a0;
                        boolean z214 = zArr4[0];
                        boolean z215 = zArr4[1];
                        if (this.f74535t != 2) {
                            i15 = i11;
                            z18 = z12;
                        } else {
                            i15 = i11;
                            z18 = z12;
                        }
                        if (z10) {
                            c1455i2 = r24;
                            c1455i3 = r25;
                            c1455i4 = r26;
                            i16 = 0;
                            i17 = 8;
                            c10 = 1;
                            i18 = 1;
                        } else {
                            c1455i2 = r24;
                            c1455i3 = r25;
                            c1455i4 = r26;
                            i16 = 0;
                            i17 = 8;
                            c10 = 1;
                            i18 = 1;
                        }
                        if (this.f74537u == 2) {
                            i19 = i16;
                        } else {
                            i19 = i18;
                        }
                        if (i19 == 0) {
                        }
                        if (z15) {
                            i20 = this.f74465H;
                            f10 = this.f74467I;
                            if (i20 == 1) {
                                c1450d.m7704k(c1455i3, c1455i2, c1455i, c1455iM7710q, f10, 8);
                                c1450d2 = c1450d;
                            } else {
                                c1450d.m7704k(c1455i, c1455iM7710q, c1455i3, c1455i2, f10, 8);
                                c1450d2 = c1450d;
                            }
                        } else {
                            c1450d2 = c1450d;
                        }
                        if (this.f74494X.m71060o()) {
                            c1450d2.m7695b(this, this.f74494X.m71055j().m71053h(), (float) Math.toRadians(this.f74471K + 90.0f), this.f74494X.m71051f());
                        }
                        this.f74527p = false;
                        this.f74529q = false;
                    }
                    i13 = -1;
                    if (z15) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    bVar = this.f74500b0[0];
                    bVar2 = b.WRAP_CONTENT;
                    if (bVar == bVar2) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        i14 = 0;
                    } else {
                        i14 = i29;
                    }
                    boolean z216 = !this.f74494X.m71060o();
                    boolean[] zArr5 = this.f74498a0;
                    boolean z217 = zArr5[0];
                    boolean z218 = zArr5[1];
                    if (this.f74535t != 2) {
                        i15 = i11;
                        z18 = z12;
                    } else {
                        i15 = i11;
                        z18 = z12;
                    }
                    if (z10) {
                        c1455i2 = r24;
                        c1455i3 = r25;
                        c1455i4 = r26;
                        i16 = 0;
                        i17 = 8;
                        c10 = 1;
                        i18 = 1;
                    } else {
                        c1455i2 = r24;
                        c1455i3 = r25;
                        c1455i4 = r26;
                        i16 = 0;
                        i17 = 8;
                        c10 = 1;
                        i18 = 1;
                    }
                    if (this.f74537u == 2) {
                        i19 = i16;
                    } else {
                        i19 = i18;
                    }
                    if (i19 == 0) {
                    }
                    if (z15) {
                        i20 = this.f74465H;
                        f10 = this.f74467I;
                        if (i20 == 1) {
                            c1450d.m7704k(c1455i3, c1455i2, c1455i, c1455iM7710q, f10, 8);
                            c1450d2 = c1450d;
                        } else {
                            c1450d.m7704k(c1455i, c1455iM7710q, c1455i3, c1455i2, f10, 8);
                            c1450d2 = c1450d;
                        }
                    } else {
                        c1450d2 = c1450d;
                    }
                    if (this.f74494X.m71060o()) {
                        c1450d2.m7695b(this, this.f74494X.m71055j().m71053h(), (float) Math.toRadians(this.f74471K + 90.0f), this.f74494X.m71051f());
                    }
                    this.f74527p = false;
                    this.f74529q = false;
                }
                if (bVar5 == bVar4 && i32 == i22) {
                    this.f74465H = 1;
                    if (i28 == -1) {
                        this.f74467I = 1.0f / f11;
                    }
                    i10 = (int) (this.f74467I * i24);
                    if (bVar3 != bVar4) {
                        i12 = 4;
                    }
                    int[] iArr3 = this.f74545y;
                    iArr3[0] = i11;
                    iArr3[1] = i12;
                    this.f74511h = z15;
                    if (z15) {
                        int i311 = this.f74465H;
                        i13 = -1;
                        if (i311 != 0) {
                        }
                        if (z15) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        bVar = this.f74500b0[0];
                        bVar2 = b.WRAP_CONTENT;
                        if (bVar == bVar2) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        if (z17) {
                            i14 = 0;
                        } else {
                            i14 = i29;
                        }
                        boolean z219 = !this.f74494X.m71060o();
                        boolean[] zArr6 = this.f74498a0;
                        boolean z2110 = zArr6[0];
                        boolean z2111 = zArr6[1];
                        if (this.f74535t != 2) {
                            i15 = i11;
                            z18 = z12;
                        } else {
                            i15 = i11;
                            z18 = z12;
                        }
                        if (z10) {
                            c1455i2 = r24;
                            c1455i3 = r25;
                            c1455i4 = r26;
                            i16 = 0;
                            i17 = 8;
                            c10 = 1;
                            i18 = 1;
                        } else {
                            c1455i2 = r24;
                            c1455i3 = r25;
                            c1455i4 = r26;
                            i16 = 0;
                            i17 = 8;
                            c10 = 1;
                            i18 = 1;
                        }
                        if (this.f74537u == 2) {
                            i19 = i16;
                        } else {
                            i19 = i18;
                        }
                        if (i19 == 0) {
                        }
                        if (z15) {
                            i20 = this.f74465H;
                            f10 = this.f74467I;
                            if (i20 == 1) {
                                c1450d.m7704k(c1455i3, c1455i2, c1455i, c1455iM7710q, f10, 8);
                                c1450d2 = c1450d;
                            } else {
                                c1450d.m7704k(c1455i, c1455iM7710q, c1455i3, c1455i2, f10, 8);
                                c1450d2 = c1450d;
                            }
                        } else {
                            c1450d2 = c1450d;
                        }
                        if (this.f74494X.m71060o()) {
                            c1450d2.m7695b(this, this.f74494X.m71055j().m71053h(), (float) Math.toRadians(this.f74471K + 90.0f), this.f74494X.m71051f());
                        }
                        this.f74527p = false;
                        this.f74529q = false;
                    }
                    i13 = -1;
                    if (z15) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    bVar = this.f74500b0[0];
                    bVar2 = b.WRAP_CONTENT;
                    if (bVar == bVar2) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        i14 = 0;
                    } else {
                        i14 = i29;
                    }
                    boolean z2112 = !this.f74494X.m71060o();
                    boolean[] zArr7 = this.f74498a0;
                    boolean z2113 = zArr7[0];
                    boolean z2114 = zArr7[1];
                    if (this.f74535t != 2) {
                        i15 = i11;
                        z18 = z12;
                    } else {
                        i15 = i11;
                        z18 = z12;
                    }
                    if (z10) {
                        c1455i2 = r24;
                        c1455i3 = r25;
                        c1455i4 = r26;
                        i16 = 0;
                        i17 = 8;
                        c10 = 1;
                        i18 = 1;
                    } else {
                        c1455i2 = r24;
                        c1455i3 = r25;
                        c1455i4 = r26;
                        i16 = 0;
                        i17 = 8;
                        c10 = 1;
                        i18 = 1;
                    }
                    if (this.f74537u == 2) {
                        i19 = i16;
                    } else {
                        i19 = i18;
                    }
                    if (i19 == 0) {
                    }
                    if (z15) {
                        i20 = this.f74465H;
                        f10 = this.f74467I;
                        if (i20 == 1) {
                            c1450d.m7704k(c1455i3, c1455i2, c1455i, c1455iM7710q, f10, 8);
                            c1450d2 = c1450d;
                        } else {
                            c1450d.m7704k(c1455i, c1455iM7710q, c1455i3, c1455i2, f10, 8);
                            c1450d2 = c1450d;
                        }
                    } else {
                        c1450d2 = c1450d;
                    }
                    if (this.f74494X.m71060o()) {
                        c1450d2.m7695b(this, this.f74494X.m71055j().m71053h(), (float) Math.toRadians(this.f74471K + 90.0f), this.f74494X.m71051f());
                    }
                    this.f74527p = false;
                    this.f74529q = false;
                }
                i12 = i32;
                z15 = true;
                int[] iArr4 = this.f74545y;
                iArr4[0] = i11;
                iArr4[1] = i12;
                this.f74511h = z15;
                if (z15) {
                    int i312 = this.f74465H;
                    i13 = -1;
                    if (i312 != 0) {
                    }
                    if (z15) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    bVar = this.f74500b0[0];
                    bVar2 = b.WRAP_CONTENT;
                    if (bVar == bVar2) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        i14 = 0;
                    } else {
                        i14 = i29;
                    }
                    boolean z2115 = !this.f74494X.m71060o();
                    boolean[] zArr8 = this.f74498a0;
                    boolean z2116 = zArr8[0];
                    boolean z2117 = zArr8[1];
                    if (this.f74535t != 2) {
                        i15 = i11;
                        z18 = z12;
                    } else {
                        i15 = i11;
                        z18 = z12;
                    }
                    if (z10) {
                        c1455i2 = r24;
                        c1455i3 = r25;
                        c1455i4 = r26;
                        i16 = 0;
                        i17 = 8;
                        c10 = 1;
                        i18 = 1;
                    } else {
                        c1455i2 = r24;
                        c1455i3 = r25;
                        c1455i4 = r26;
                        i16 = 0;
                        i17 = 8;
                        c10 = 1;
                        i18 = 1;
                    }
                    if (this.f74537u == 2) {
                        i19 = i16;
                    } else {
                        i19 = i18;
                    }
                    if (i19 == 0) {
                    }
                    if (z15) {
                        i20 = this.f74465H;
                        f10 = this.f74467I;
                        if (i20 == 1) {
                            c1450d.m7704k(c1455i3, c1455i2, c1455i, c1455iM7710q, f10, 8);
                            c1450d2 = c1450d;
                        } else {
                            c1450d.m7704k(c1455i, c1455iM7710q, c1455i3, c1455i2, f10, 8);
                            c1450d2 = c1450d;
                        }
                    } else {
                        c1450d2 = c1450d;
                    }
                    if (this.f74494X.m71060o()) {
                        c1450d2.m7695b(this, this.f74494X.m71055j().m71053h(), (float) Math.toRadians(this.f74471K + 90.0f), this.f74494X.m71051f());
                    }
                    this.f74527p = false;
                    this.f74529q = false;
                }
                i13 = -1;
                if (z15) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                bVar = this.f74500b0[0];
                bVar2 = b.WRAP_CONTENT;
                if (bVar == bVar2) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (z17) {
                    i14 = 0;
                } else {
                    i14 = i29;
                }
                boolean z2118 = !this.f74494X.m71060o();
                boolean[] zArr9 = this.f74498a0;
                boolean z2119 = zArr9[0];
                boolean z21110 = zArr9[1];
                if (this.f74535t != 2) {
                    i15 = i11;
                    z18 = z12;
                } else {
                    i15 = i11;
                    z18 = z12;
                }
                if (z10) {
                    c1455i2 = r24;
                    c1455i3 = r25;
                    c1455i4 = r26;
                    i16 = 0;
                    i17 = 8;
                    c10 = 1;
                    i18 = 1;
                } else {
                    c1455i2 = r24;
                    c1455i3 = r25;
                    c1455i4 = r26;
                    i16 = 0;
                    i17 = 8;
                    c10 = 1;
                    i18 = 1;
                }
                if (this.f74537u == 2) {
                    i19 = i16;
                } else {
                    i19 = i18;
                }
                if (i19 == 0) {
                }
                if (z15) {
                    i20 = this.f74465H;
                    f10 = this.f74467I;
                    if (i20 == 1) {
                        c1450d.m7704k(c1455i3, c1455i2, c1455i, c1455iM7710q, f10, 8);
                        c1450d2 = c1450d;
                    } else {
                        c1450d.m7704k(c1455i, c1455iM7710q, c1455i3, c1455i2, f10, 8);
                        c1450d2 = c1450d;
                    }
                } else {
                    c1450d2 = c1450d;
                }
                if (this.f74494X.m71060o()) {
                    c1450d2.m7695b(this, this.f74494X.m71055j().m71053h(), (float) Math.toRadians(this.f74471K + 90.0f), this.f74494X.m71051f());
                }
                this.f74527p = false;
                this.f74529q = false;
            }
            z15 = false;
            int[] iArr5 = this.f74545y;
            iArr5[0] = i11;
            iArr5[1] = i12;
            this.f74511h = z15;
            if (z15) {
                int i313 = this.f74465H;
                i13 = -1;
                if (i313 != 0) {
                }
                if (z15) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                bVar = this.f74500b0[0];
                bVar2 = b.WRAP_CONTENT;
                if (bVar == bVar2) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (z17) {
                    i14 = 0;
                } else {
                    i14 = i29;
                }
                boolean z21111 = !this.f74494X.m71060o();
                boolean[] zArr10 = this.f74498a0;
                boolean z21112 = zArr10[0];
                boolean z21113 = zArr10[1];
                if (this.f74535t != 2) {
                    i15 = i11;
                    z18 = z12;
                } else {
                    i15 = i11;
                    z18 = z12;
                }
                if (z10) {
                    c1455i2 = r24;
                    c1455i3 = r25;
                    c1455i4 = r26;
                    i16 = 0;
                    i17 = 8;
                    c10 = 1;
                    i18 = 1;
                } else {
                    c1455i2 = r24;
                    c1455i3 = r25;
                    c1455i4 = r26;
                    i16 = 0;
                    i17 = 8;
                    c10 = 1;
                    i18 = 1;
                }
                if (this.f74537u == 2) {
                    i19 = i16;
                } else {
                    i19 = i18;
                }
                if (i19 == 0) {
                }
                if (z15) {
                    i20 = this.f74465H;
                    f10 = this.f74467I;
                    if (i20 == 1) {
                        c1450d.m7704k(c1455i3, c1455i2, c1455i, c1455iM7710q, f10, 8);
                        c1450d2 = c1450d;
                    } else {
                        c1450d.m7704k(c1455i, c1455iM7710q, c1455i3, c1455i2, f10, 8);
                        c1450d2 = c1450d;
                    }
                } else {
                    c1450d2 = c1450d;
                }
                if (this.f74494X.m71060o()) {
                    c1450d2.m7695b(this, this.f74494X.m71055j().m71053h(), (float) Math.toRadians(this.f74471K + 90.0f), this.f74494X.m71051f());
                }
                this.f74527p = false;
                this.f74529q = false;
            }
            i13 = -1;
            if (z15) {
                z16 = false;
            } else {
                z16 = false;
            }
            bVar = this.f74500b0[0];
            bVar2 = b.WRAP_CONTENT;
            if (bVar == bVar2) {
                z17 = false;
            } else {
                z17 = false;
            }
            if (z17) {
                i14 = 0;
            } else {
                i14 = i29;
            }
            boolean z21114 = !this.f74494X.m71060o();
            boolean[] zArr11 = this.f74498a0;
            boolean z21115 = zArr11[0];
            boolean z21116 = zArr11[1];
            if (this.f74535t != 2) {
                i15 = i11;
                z18 = z12;
            } else {
                i15 = i11;
                z18 = z12;
            }
            if (z10) {
                c1455i2 = r24;
                c1455i3 = r25;
                c1455i4 = r26;
                i16 = 0;
                i17 = 8;
                c10 = 1;
                i18 = 1;
            } else {
                c1455i2 = r24;
                c1455i3 = r25;
                c1455i4 = r26;
                i16 = 0;
                i17 = 8;
                c10 = 1;
                i18 = 1;
            }
            if (this.f74537u == 2) {
                i19 = i16;
            } else {
                i19 = i18;
            }
            if (i19 == 0) {
            }
            if (z15) {
                i20 = this.f74465H;
                f10 = this.f74467I;
                if (i20 == 1) {
                    c1450d.m7704k(c1455i3, c1455i2, c1455i, c1455iM7710q, f10, 8);
                    c1450d2 = c1450d;
                } else {
                    c1450d.m7704k(c1455i, c1455iM7710q, c1455i3, c1455i2, f10, 8);
                    c1450d2 = c1450d;
                }
            } else {
                c1450d2 = c1450d;
            }
            if (this.f74494X.m71060o()) {
                c1450d2.m7695b(this, this.f74494X.m71055j().m71053h(), (float) Math.toRadians(this.f74471K + 90.0f), this.f74494X.m71051f());
            }
            this.f74527p = false;
            this.f74529q = false;
        }
        i10 = i27;
        c1455i = c1455iM7710q2;
        i11 = i30;
        i12 = i31;
        z15 = false;
        int[] iArr6 = this.f74545y;
        iArr6[0] = i11;
        iArr6[1] = i12;
        this.f74511h = z15;
        if (z15) {
            int i314 = this.f74465H;
            i13 = -1;
            if (i314 != 0) {
            }
            if (z15) {
                z16 = false;
            } else {
                z16 = false;
            }
            bVar = this.f74500b0[0];
            bVar2 = b.WRAP_CONTENT;
            if (bVar == bVar2) {
                z17 = false;
            } else {
                z17 = false;
            }
            if (z17) {
                i14 = 0;
            } else {
                i14 = i29;
            }
            boolean z21117 = !this.f74494X.m71060o();
            boolean[] zArr12 = this.f74498a0;
            boolean z21118 = zArr12[0];
            boolean z21119 = zArr12[1];
            if (this.f74535t != 2) {
                i15 = i11;
                z18 = z12;
            } else {
                i15 = i11;
                z18 = z12;
            }
            if (z10) {
                c1455i2 = r24;
                c1455i3 = r25;
                c1455i4 = r26;
                i16 = 0;
                i17 = 8;
                c10 = 1;
                i18 = 1;
            } else {
                c1455i2 = r24;
                c1455i3 = r25;
                c1455i4 = r26;
                i16 = 0;
                i17 = 8;
                c10 = 1;
                i18 = 1;
            }
            if (this.f74537u == 2) {
                i19 = i16;
            } else {
                i19 = i18;
            }
            if (i19 == 0) {
            }
            if (z15) {
                i20 = this.f74465H;
                f10 = this.f74467I;
                if (i20 == 1) {
                    c1450d.m7704k(c1455i3, c1455i2, c1455i, c1455iM7710q, f10, 8);
                    c1450d2 = c1450d;
                } else {
                    c1450d.m7704k(c1455i, c1455iM7710q, c1455i3, c1455i2, f10, 8);
                    c1450d2 = c1450d;
                }
            } else {
                c1450d2 = c1450d;
            }
            if (this.f74494X.m71060o()) {
                c1450d2.m7695b(this, this.f74494X.m71055j().m71053h(), (float) Math.toRadians(this.f74471K + 90.0f), this.f74494X.m71051f());
            }
            this.f74527p = false;
            this.f74529q = false;
        }
        i13 = -1;
        if (z15) {
            z16 = false;
        } else {
            z16 = false;
        }
        bVar = this.f74500b0[0];
        bVar2 = b.WRAP_CONTENT;
        if (bVar == bVar2) {
            z17 = false;
        } else {
            z17 = false;
        }
        if (z17) {
            i14 = 0;
        } else {
            i14 = i29;
        }
        boolean z211110 = !this.f74494X.m71060o();
        boolean[] zArr13 = this.f74498a0;
        boolean z211111 = zArr13[0];
        boolean z211112 = zArr13[1];
        if (this.f74535t != 2) {
            i15 = i11;
            z18 = z12;
        } else {
            i15 = i11;
            z18 = z12;
        }
        if (z10) {
            c1455i2 = r24;
            c1455i3 = r25;
            c1455i4 = r26;
            i16 = 0;
            i17 = 8;
            c10 = 1;
            i18 = 1;
        } else {
            c1455i2 = r24;
            c1455i3 = r25;
            c1455i4 = r26;
            i16 = 0;
            i17 = 8;
            c10 = 1;
            i18 = 1;
        }
        if (this.f74537u == 2) {
            i19 = i16;
        } else {
            i19 = i18;
        }
        if (i19 == 0) {
        }
        if (z15) {
            i20 = this.f74465H;
            f10 = this.f74467I;
            if (i20 == 1) {
                c1450d.m7704k(c1455i3, c1455i2, c1455i, c1455iM7710q, f10, 8);
                c1450d2 = c1450d;
            } else {
                c1450d.m7704k(c1455i, c1455iM7710q, c1455i3, c1455i2, f10, 8);
                c1450d2 = c1450d;
            }
        } else {
            c1450d2 = c1450d;
        }
        if (this.f74494X.m71060o()) {
            c1450d2.m7695b(this, this.f74494X.m71055j().m71053h(), (float) Math.toRadians(this.f74471K + 90.0f), this.f74494X.m71051f());
        }
        this.f74527p = false;
        this.f74529q = false;
    }

    /* JADX INFO: renamed from: g0 */
    public void m71135g0(C13244d.a aVar, C13245e c13245e, C13244d.a aVar2, int i10, int i11) {
        mo71161q(aVar).m71047b(c13245e.mo71161q(aVar2), i10, i11, true);
    }

    /* JADX INFO: renamed from: g1 */
    public void m71136g1(int i10, int i11) {
        this.f74512h0 = i10;
        this.f74514i0 = i11;
    }

    /* JADX INFO: renamed from: h */
    public boolean mo71035h() {
        return this.f74538u0 != 8;
    }

    /* JADX INFO: renamed from: h0 */
    public final boolean m71137h0(int i10) {
        C13244d c13244d;
        C13244d c13244d2;
        int i11 = i10 * 2;
        C13244d[] c13244dArr = this.f74495Y;
        C13244d c13244d3 = c13244dArr[i11];
        C13244d c13244d4 = c13244d3.f74436f;
        return (c13244d4 == null || c13244d4.f74436f == c13244d3 || (c13244d2 = (c13244d = c13244dArr[i11 + 1]).f74436f) == null || c13244d2.f74436f != c13244d) ? false : true;
    }

    /* JADX INFO: renamed from: h1 */
    public void m71138h1(C13245e c13245e) {
        this.f74502c0 = c13245e;
    }

    /* JADX WARN: Code duplicated, block: B:362:0x0582  */
    /* JADX INFO: renamed from: i */
    public final void m71139i(C1450d c1450d, boolean z10, boolean z11, boolean z12, boolean z13, C1455i c1455i, C1455i c1455i2, b bVar, boolean z14, C13244d c13244d, C13244d c13244d2, int i10, int i11, int i12, int i13, float f10, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, int i14, int i15, int i16, int i17, float f11, boolean z20) {
        boolean z21;
        int iMin;
        int i18;
        C1455i c1455i3;
        boolean z22;
        boolean z23;
        int i19;
        int i20;
        C1455i c1455iM7710q;
        C1455i c1455iM7710q2;
        int i21;
        char c10;
        char c11;
        C13244d c13244d3;
        boolean z24;
        C1455i c1455i4;
        boolean z25;
        boolean z26;
        int i22;
        int i23;
        boolean z27;
        boolean z28;
        C1455i c1455i5;
        C13245e c13245e;
        int i24;
        boolean z29;
        int iMin2;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        C13245e c13245e2;
        int i32;
        C13245e c13245e3;
        c1450d = c1450d;
        C1455i c1455iM7710q3 = c1450d.m7710q(c13244d);
        C1455i c1455iM7710q4 = c1450d.m7710q(c13244d2);
        C1455i c1455iM7710q5 = c1450d.m7710q(c13244d.m71055j());
        C1455i c1455iM7710q6 = c1450d.m7710q(c13244d2.m71055j());
        C1450d.m7688x();
        boolean zM71060o = c13244d.m71060o();
        boolean zM71060o2 = c13244d2.m71060o();
        boolean zM71060o3 = this.f74494X.m71060o();
        int i33 = zM71060o2 ? (zM71060o ? 1 : 0) + 1 : zM71060o ? 1 : 0;
        if (zM71060o3) {
            i33++;
        }
        int i34 = z15 ? 3 : i14;
        C1455i c1455i6 = c1455iM7710q6;
        int iOrdinal = bVar.ordinal();
        boolean z30 = (iOrdinal == 0 || iOrdinal == 1 || iOrdinal != 2 || i34 == 4) ? false : true;
        int i35 = this.f74519l;
        if (i35 != -1 && z10) {
            this.f74519l = -1;
            i11 = i35;
            z30 = false;
        }
        int i36 = this.f74521m;
        if (i36 == -1 || z10) {
            i36 = i11;
        } else {
            this.f74521m = -1;
            z30 = false;
        }
        int i37 = i36;
        if (this.f74538u0 == 8) {
            iMin = 0;
            z21 = false;
        } else {
            z21 = z30;
            iMin = i37;
        }
        if (z20) {
            if (!zM71060o && !zM71060o2 && !zM71060o3) {
                c1450d.m7699f(c1455iM7710q3, i10);
            } else if (zM71060o && !zM71060o2) {
                i18 = 8;
                c1450d.m7698e(c1455iM7710q3, c1455iM7710q5, c13244d.m71051f(), 8);
            }
            i18 = 8;
        } else {
            i18 = 8;
        }
        if (z21 == 0) {
            if (z14) {
                c1450d.m7698e(c1455iM7710q4, c1455iM7710q3, 0, 3);
                if (i12 > 0) {
                    c1450d.m7701h(c1455iM7710q4, c1455iM7710q3, i12, 8);
                }
                if (i13 < Integer.MAX_VALUE) {
                    c1450d.m7703j(c1455iM7710q4, c1455iM7710q3, i13, 8);
                }
            } else {
                c1450d.m7698e(c1455iM7710q4, c1455iM7710q3, iMin, i18);
            }
            i20 = i17;
            c1455i3 = c1455iM7710q4;
            i33 = i33 == true ? 1 : 0;
            c1455i6 = c1455i6;
            z22 = z21;
            z23 = z13;
            i19 = i16;
        } else if (i33 == 2 || z15 || !(i34 == 1 || i34 == 0)) {
            int i38 = i16 == -2 ? iMin : i16;
            int i39 = i17 == -2 ? iMin : i17;
            if (iMin > 0 && i34 != 1) {
                iMin = 0;
            }
            if (i38 > 0) {
                c1450d.m7701h(c1455iM7710q4, c1455iM7710q3, i38, 8);
                iMin = Math.max(iMin, i38);
            }
            if (i39 > 0) {
                if (!z11 || i34 != 1) {
                    c1450d.m7703j(c1455iM7710q4, c1455iM7710q3, i39, 8);
                }
                iMin = Math.min(iMin, i39);
            }
            if (i34 == 1) {
                if (z11) {
                    c1450d.m7698e(c1455iM7710q4, c1455iM7710q3, iMin, 8);
                } else if (z17) {
                    c1450d.m7698e(c1455iM7710q4, c1455iM7710q3, iMin, 5);
                    c1450d.m7703j(c1455iM7710q4, c1455iM7710q3, iMin, 8);
                } else {
                    c1450d.m7698e(c1455iM7710q4, c1455iM7710q3, iMin, 5);
                    c1450d.m7703j(c1455iM7710q4, c1455iM7710q3, iMin, 8);
                }
                c1455i3 = c1455iM7710q4;
                c1455i6 = c1455i6;
                z22 = z21;
                z23 = z13;
                i19 = i38;
                i20 = i39;
                i33 = i33 == true ? 1 : 0;
            } else {
                if (i34 == 2) {
                    C13244d.a aVarM71056k = c13244d.m71056k();
                    C13244d.a aVar = C13244d.a.TOP;
                    if (aVarM71056k == aVar || c13244d.m71056k() == C13244d.a.BOTTOM) {
                        c1455iM7710q = c1450d.m7710q(this.f74502c0.mo71161q(aVar));
                        c1455iM7710q2 = c1450d.m7710q(this.f74502c0.mo71161q(C13244d.a.BOTTOM));
                    } else {
                        c1455iM7710q = c1450d.m7710q(this.f74502c0.mo71161q(C13244d.a.LEFT));
                        c1455iM7710q2 = c1450d.m7710q(this.f74502c0.mo71161q(C13244d.a.RIGHT));
                    }
                    C1455i c1455i7 = c1455iM7710q2;
                    c1455i3 = c1455iM7710q4;
                    c1450d.m7697d(c1450d.m7711r().m7671k(c1455i3, c1455iM7710q3, c1455i7, c1455iM7710q, f11));
                    if (z11) {
                        z21 = false;
                    }
                    z23 = z13;
                    z22 = z21;
                } else {
                    c1455i3 = c1455iM7710q4;
                    z22 = z21;
                    z23 = true;
                }
                i19 = i38;
                i20 = i39;
            }
        } else {
            int iMax = Math.max(i16, iMin);
            if (i17 > 0) {
                iMax = Math.min(i17, iMax);
            }
            c1450d.m7698e(c1455iM7710q4, c1455iM7710q3, iMax, 8);
            i19 = i16;
            i20 = i17;
            c1455i3 = c1455iM7710q4;
            i33 = i33 == true ? 1 : 0;
            c1455i6 = c1455i6;
            z22 = false;
            z23 = z13;
        }
        if (!z20) {
            i21 = 8;
            c10 = 1;
            c11 = 2;
        } else {
            if (!z17) {
                if (!zM71060o && !zM71060o2 && !zM71060o3) {
                    i26 = 5;
                    z29 = z11;
                    i32 = i26;
                } else if (!zM71060o || zM71060o2) {
                    if (zM71060o || !zM71060o2) {
                        if (zM71060o && zM71060o2) {
                            C13245e c13245e4 = c13244d.f74436f.f74434d;
                            C13245e c13245e5 = c13244d2.f74436f.f74434d;
                            C13245e c13245eM71092M = m71092M();
                            int i40 = 6;
                            if (!z22) {
                                z24 = true;
                                if (c1455iM7710q5.f6687g && c1455i6.f6687g) {
                                    C1455i c1455i8 = c1455i6;
                                    c1450d.m7696c(c1455iM7710q3, c1455iM7710q5, c13244d.m71051f(), f10, c1455i8, c1455i3, c13244d2.m71051f(), 8);
                                    if (z11 && z23) {
                                        int iM71051f = c13244d2.f74436f != null ? c13244d2.m71051f() : 0;
                                        if (c1455i8 != c1455i2) {
                                            c1450d.m7701h(c1455i2, c1455i3, iM71051f, 5);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                C1455i c1455i9 = c1455i6;
                                c1455iM7710q3 = c1455iM7710q3;
                                c1455i4 = c1455i9;
                                c1450d = c1450d;
                                c1455iM7710q5 = c1455iM7710q5;
                                z25 = true;
                                z26 = true;
                                i40 = 6;
                                i22 = 5;
                                i23 = 4;
                                z27 = false;
                            } else if (i34 == 0) {
                                if (i20 != 0 || i19 != 0) {
                                    i30 = 5;
                                    i31 = 5;
                                    z26 = true;
                                    z27 = false;
                                    z25 = true;
                                } else if (c1455iM7710q5.f6687g && c1455i6.f6687g) {
                                    c1450d.m7698e(c1455iM7710q3, c1455iM7710q5, c13244d.m71051f(), 8);
                                    c1450d.m7698e(c1455i3, c1455i6, -c13244d2.m71051f(), 8);
                                    return;
                                } else {
                                    i30 = 8;
                                    i31 = 8;
                                    z26 = false;
                                    z27 = true;
                                    z25 = false;
                                }
                                if ((c13245e4 instanceof C13241a) || (c13245e5 instanceof C13241a)) {
                                    c1455i4 = c1455i6;
                                    z24 = true;
                                    i23 = 4;
                                } else {
                                    c1455i4 = c1455i6;
                                    i23 = i31;
                                    z24 = true;
                                }
                                i22 = i30;
                                c1455iM7710q5 = c1455iM7710q5;
                                i40 = 6;
                            } else {
                                if (i34 == 2) {
                                    if ((c13245e4 instanceof C13241a) || (c13245e5 instanceof C13241a)) {
                                        c1455i4 = c1455i6;
                                        z24 = true;
                                        i23 = 4;
                                    } else {
                                        c1455i4 = c1455i6;
                                        z24 = true;
                                        i23 = 5;
                                    }
                                    i22 = 5;
                                } else if (i34 == 1) {
                                    C1455i c1455i10 = c1455i6;
                                    c1455iM7710q3 = c1455iM7710q3;
                                    c1455i4 = c1455i10;
                                    c1455iM7710q5 = c1455iM7710q5;
                                    i40 = 6;
                                    z24 = true;
                                    i23 = 4;
                                    i22 = 8;
                                } else if (i34 != 3) {
                                    z24 = true;
                                    C1455i c1455i11 = c1455i6;
                                    c1455iM7710q3 = c1455iM7710q3;
                                    c1455i4 = c1455i11;
                                    c1450d = c1450d;
                                    c1455iM7710q5 = c1455iM7710q5;
                                    i40 = 6;
                                    i23 = 4;
                                    i22 = 5;
                                    z25 = false;
                                    z26 = false;
                                    z27 = false;
                                } else if (this.f74465H == -1) {
                                    if (z18) {
                                        C1455i c1455i12 = c1455i6;
                                        c1455iM7710q3 = c1455iM7710q3;
                                        c1455i4 = c1455i12;
                                        c1450d = c1450d;
                                        c1455iM7710q5 = c1455iM7710q5;
                                        z24 = true;
                                        i40 = z11 ? 5 : 4;
                                    } else {
                                        C1455i c1455i13 = c1455i6;
                                        c1455iM7710q3 = c1455iM7710q3;
                                        c1455i4 = c1455i13;
                                        c1450d = c1450d;
                                        c1455iM7710q5 = c1455iM7710q5;
                                        z24 = true;
                                        i40 = 8;
                                    }
                                    i23 = 5;
                                    i22 = 8;
                                    z25 = true;
                                    z26 = true;
                                    z27 = true;
                                } else {
                                    if (z15) {
                                        if (i15 != 2) {
                                            z24 = true;
                                            if (i15 != 1) {
                                                i28 = 8;
                                                i29 = 5;
                                            }
                                            c1455i4 = c1455i6;
                                            i22 = i28;
                                            i23 = i29;
                                            z25 = z24;
                                            z26 = z25;
                                            z27 = z26;
                                        } else {
                                            z24 = true;
                                        }
                                        i28 = 5;
                                        i29 = 4;
                                        c1455i4 = c1455i6;
                                        i22 = i28;
                                        i23 = i29;
                                        z25 = z24;
                                        z26 = z25;
                                        z27 = z26;
                                    } else {
                                        z24 = true;
                                        if (i20 > 0) {
                                            c1455i4 = c1455i6;
                                            z25 = true;
                                            z26 = true;
                                            z27 = true;
                                            i23 = 5;
                                        } else if (i20 != 0 || i19 != 0) {
                                            c1455i4 = c1455i6;
                                            z25 = true;
                                            z26 = true;
                                            z27 = true;
                                            i23 = 4;
                                        } else if (z18) {
                                            c1455i4 = c1455i6;
                                            i22 = (c13245e4 == c13245eM71092M || c13245e5 == c13245eM71092M) ? 5 : 4;
                                            z25 = true;
                                            z26 = true;
                                            z27 = true;
                                            i23 = 4;
                                        } else {
                                            c1455i4 = c1455i6;
                                            z25 = true;
                                            z26 = true;
                                            z27 = true;
                                            i23 = 8;
                                        }
                                        i22 = 5;
                                    }
                                    c1450d = c1450d;
                                }
                                z25 = true;
                                z26 = true;
                                z27 = false;
                            }
                            if (z25 && c1455iM7710q5 == c1455i4 && c13245e4 != c13245eM71092M) {
                                z25 = false;
                                z28 = false;
                            } else {
                                z28 = z24;
                            }
                            if (z26) {
                                if (z22 || z16 || z18 || c1455iM7710q5 != c1455i || c1455i4 != c1455i2) {
                                    i27 = i40;
                                    z29 = z11;
                                } else {
                                    i27 = 8;
                                    z29 = false;
                                    i22 = 8;
                                    z28 = false;
                                }
                                C1455i c1455i14 = c1455iM7710q3;
                                c13245e = c13245eM71092M;
                                i24 = 8;
                                C1455i c1455i15 = c1455i3;
                                c1450d.m7696c(c1455i14, c1455iM7710q5, c13244d.m71051f(), f10, c1455i4, c1455i15, c13244d2.m71051f(), i27);
                                C1455i c1455i16 = c1455i4;
                                c1455i5 = c1455i14;
                                c1455i6 = c1455i16;
                                c1455i3 = c1455i15;
                            } else {
                                c1455i6 = c1455i4;
                                c1455i5 = c1455iM7710q3;
                                c13245e = c13245eM71092M;
                                z24 = z24;
                                i24 = 8;
                                z29 = z11;
                            }
                            if (this.f74538u0 == i24 && !c13244d2.m71058m()) {
                                return;
                            }
                            if (z25) {
                                int i41 = (!z29 || c1455iM7710q5 == c1455i6 || z22 || !((c13245e4 instanceof C13241a) || (c13245e5 instanceof C13241a))) ? i22 : 6;
                                c1450d.m7701h(c1455i5, c1455iM7710q5, c13244d.m71051f(), i41);
                                c1450d.m7703j(c1455i3, c1455i6, -c13244d2.m71051f(), i41);
                                i22 = i41;
                            }
                            if (!z29 || !z19 || (c13245e4 instanceof C13241a) || (c13245e5 instanceof C13241a) || c13245e5 == c13245e) {
                                iMin2 = i23;
                                i25 = i22;
                                z24 = z28;
                            } else {
                                iMin2 = 6;
                                i25 = 6;
                            }
                            if (z24) {
                                if (z27 && (!z18 || z12)) {
                                    if (c13245e4 != c13245e && c13245e5 != c13245e) {
                                        i40 = iMin2;
                                    }
                                    if ((c13245e4 instanceof C13248h) || (c13245e5 instanceof C13248h)) {
                                        i40 = 5;
                                    }
                                    if ((c13245e4 instanceof C13241a) || (c13245e5 instanceof C13241a)) {
                                        i40 = 5;
                                    }
                                    iMin2 = Math.max(z18 ? 5 : i40, iMin2);
                                }
                                if (z29) {
                                    iMin2 = Math.min(i25, iMin2);
                                    if (z15 && !z18 && (c13245e4 == c13245e || c13245e5 == c13245e)) {
                                        iMin2 = 4;
                                    }
                                }
                                c1450d.m7698e(c1455i5, c1455iM7710q5, c13244d.m71051f(), iMin2);
                                c1450d.m7698e(c1455i3, c1455i6, -c13244d2.m71051f(), iMin2);
                            }
                            if (z29) {
                                int iM71051f2 = c1455i == c1455iM7710q5 ? c13244d.m71051f() : 0;
                                if (c1455iM7710q5 != c1455i) {
                                    c1450d.m7701h(c1455i5, c1455i, iM71051f2, 5);
                                }
                            }
                            if (!z29 || !z22 || i12 != 0 || i19 != 0) {
                                i26 = 5;
                            } else if (z22 && i34 == 3) {
                                c1450d.m7701h(c1455i3, c1455i5, 0, i24);
                                i26 = 5;
                            } else {
                                i26 = 5;
                                c1450d.m7701h(c1455i3, c1455i5, 0, 5);
                            }
                        }
                        i32 = i26;
                    } else {
                        c1450d.m7698e(c1455i3, c1455i6, -c13244d2.m71051f(), 8);
                        if (z11) {
                            if (this.f74515j && c1455iM7710q3.f6687g && (c13245e2 = this.f74502c0) != null) {
                                C13246f c13246f = (C13246f) c13245e2;
                                if (z10) {
                                    c13246f.m71192E1(c13244d);
                                } else {
                                    c13246f.m71197J1(c13244d);
                                }
                            } else {
                                i26 = 5;
                                c1450d.m7701h(c1455iM7710q3, c1455i, 0, 5);
                            }
                        }
                        z29 = z11;
                        i32 = i26;
                    }
                    i26 = 5;
                    z29 = z11;
                    i32 = i26;
                } else {
                    i32 = (z11 && (c13244d.f74436f.f74434d instanceof C13241a)) ? 8 : 5;
                    z29 = z11;
                    c1455i6 = c1455i6;
                }
                if (z29 && z23) {
                    int iM71051f3 = c13244d2.f74436f != null ? c13244d2.m71051f() : 0;
                    if (c1455i6 != c1455i2) {
                        if (!this.f74515j || !c1455i3.f6687g || (c13245e3 = this.f74502c0) == null) {
                            c1450d.m7701h(c1455i2, c1455i3, iM71051f3, i32);
                            return;
                        }
                        C13246f c13246f2 = (C13246f) c13245e3;
                        if (z10) {
                            c13246f2.m71191D1(c13244d2);
                            return;
                        } else {
                            c13246f2.m71196I1(c13244d2);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            c11 = 2;
            i21 = 8;
            c10 = 1;
        }
        if (i33 < c11 && z11 && z23) {
            c1450d.m7701h(c1455iM7710q3, c1455i, 0, i21);
            char c12 = (z10 || this.f74491U.f74436f == null) ? c10 : (char) 0;
            if (!z10 && (c13244d3 = this.f74491U.f74436f) != null) {
                C13245e c13245e6 = c13244d3.f74434d;
                if (c13245e6.f74508f0 != LlmConfig.TEMPERATURE_MIN) {
                    b[] bVarArr = c13245e6.f74500b0;
                    b bVar2 = bVarArr[0];
                    b bVar3 = b.MATCH_CONSTRAINT;
                    if (bVar2 == bVar3 && bVarArr[c10] == bVar3) {
                        c12 = c10;
                    } else {
                        c12 = 0;
                    }
                } else {
                    c12 = 0;
                }
            }
            if (c12 != 0) {
                c1450d.m7701h(c1455i2, c1455i3, 0, i21);
            }
        }
    }

    /* JADX INFO: renamed from: i0 */
    public boolean m71140i0() {
        return this.f74531r;
    }

    /* JADX INFO: renamed from: i1 */
    public void m71141i1(float f10) {
        this.f74532r0 = f10;
    }

    /* JADX INFO: renamed from: j */
    public void m71142j(C13244d.a aVar, C13245e c13245e, C13244d.a aVar2) {
        m71145k(aVar, c13245e, aVar2, 0);
    }

    /* JADX INFO: renamed from: j0 */
    public boolean m71143j0(int i10) {
        return this.f74498a0[i10];
    }

    /* JADX INFO: renamed from: j1 */
    public void m71144j1(int i10) {
        this.f74472K0 = i10;
    }

    /* JADX INFO: renamed from: k */
    public void m71145k(C13244d.a aVar, C13245e c13245e, C13244d.a aVar2, int i10) {
        C13244d.a aVar3;
        C13244d.a aVar4;
        boolean z10;
        C13244d.a aVar5 = C13244d.a.CENTER;
        if (aVar == aVar5) {
            if (aVar2 != aVar5) {
                C13244d.a aVar6 = C13244d.a.LEFT;
                if (aVar2 == aVar6 || aVar2 == C13244d.a.RIGHT) {
                    m71145k(aVar6, c13245e, aVar2, 0);
                    m71145k(C13244d.a.RIGHT, c13245e, aVar2, 0);
                    mo71161q(aVar5).m71046a(c13245e.mo71161q(aVar2), 0);
                    return;
                }
                C13244d.a aVar7 = C13244d.a.TOP;
                if (aVar2 == aVar7 || aVar2 == C13244d.a.BOTTOM) {
                    m71145k(aVar7, c13245e, aVar2, 0);
                    m71145k(C13244d.a.BOTTOM, c13245e, aVar2, 0);
                    mo71161q(aVar5).m71046a(c13245e.mo71161q(aVar2), 0);
                    return;
                }
                return;
            }
            C13244d.a aVar8 = C13244d.a.LEFT;
            C13244d c13244dMo71161q = mo71161q(aVar8);
            C13244d.a aVar9 = C13244d.a.RIGHT;
            C13244d c13244dMo71161q2 = mo71161q(aVar9);
            C13244d.a aVar10 = C13244d.a.TOP;
            C13244d c13244dMo71161q3 = mo71161q(aVar10);
            C13244d.a aVar11 = C13244d.a.BOTTOM;
            C13244d c13244dMo71161q4 = mo71161q(aVar11);
            boolean z11 = true;
            if ((c13244dMo71161q == null || !c13244dMo71161q.m71060o()) && (c13244dMo71161q2 == null || !c13244dMo71161q2.m71060o())) {
                m71145k(aVar8, c13245e, aVar8, 0);
                m71145k(aVar9, c13245e, aVar9, 0);
                z10 = true;
            } else {
                z10 = false;
            }
            if ((c13244dMo71161q3 == null || !c13244dMo71161q3.m71060o()) && (c13244dMo71161q4 == null || !c13244dMo71161q4.m71060o())) {
                m71145k(aVar10, c13245e, aVar10, 0);
                m71145k(aVar11, c13245e, aVar11, 0);
            } else {
                z11 = false;
            }
            if (z10 && z11) {
                mo71161q(aVar5).m71046a(c13245e.mo71161q(aVar5), 0);
                return;
            }
            if (z10) {
                C13244d.a aVar12 = C13244d.a.CENTER_X;
                mo71161q(aVar12).m71046a(c13245e.mo71161q(aVar12), 0);
                return;
            } else {
                if (z11) {
                    C13244d.a aVar13 = C13244d.a.CENTER_Y;
                    mo71161q(aVar13).m71046a(c13245e.mo71161q(aVar13), 0);
                    return;
                }
                return;
            }
        }
        C13244d.a aVar14 = C13244d.a.CENTER_X;
        if (aVar == aVar14 && (aVar2 == (aVar4 = C13244d.a.LEFT) || aVar2 == C13244d.a.RIGHT)) {
            C13244d c13244dMo71161q5 = mo71161q(aVar4);
            C13244d c13244dMo71161q6 = c13245e.mo71161q(aVar2);
            C13244d c13244dMo71161q7 = mo71161q(C13244d.a.RIGHT);
            c13244dMo71161q5.m71046a(c13244dMo71161q6, 0);
            c13244dMo71161q7.m71046a(c13244dMo71161q6, 0);
            mo71161q(aVar14).m71046a(c13244dMo71161q6, 0);
            return;
        }
        C13244d.a aVar15 = C13244d.a.CENTER_Y;
        if (aVar == aVar15 && (aVar2 == (aVar3 = C13244d.a.TOP) || aVar2 == C13244d.a.BOTTOM)) {
            C13244d c13244dMo71161q8 = c13245e.mo71161q(aVar2);
            mo71161q(aVar3).m71046a(c13244dMo71161q8, 0);
            mo71161q(C13244d.a.BOTTOM).m71046a(c13244dMo71161q8, 0);
            mo71161q(aVar15).m71046a(c13244dMo71161q8, 0);
            return;
        }
        if (aVar == aVar14 && aVar2 == aVar14) {
            C13244d.a aVar16 = C13244d.a.LEFT;
            mo71161q(aVar16).m71046a(c13245e.mo71161q(aVar16), 0);
            C13244d.a aVar17 = C13244d.a.RIGHT;
            mo71161q(aVar17).m71046a(c13245e.mo71161q(aVar17), 0);
            mo71161q(aVar14).m71046a(c13245e.mo71161q(aVar2), 0);
            return;
        }
        if (aVar == aVar15 && aVar2 == aVar15) {
            C13244d.a aVar18 = C13244d.a.TOP;
            mo71161q(aVar18).m71046a(c13245e.mo71161q(aVar18), 0);
            C13244d.a aVar19 = C13244d.a.BOTTOM;
            mo71161q(aVar19).m71046a(c13245e.mo71161q(aVar19), 0);
            mo71161q(aVar15).m71046a(c13245e.mo71161q(aVar2), 0);
            return;
        }
        C13244d c13244dMo71161q9 = mo71161q(aVar);
        C13244d c13244dMo71161q10 = c13245e.mo71161q(aVar2);
        if (c13244dMo71161q9.m71061p(c13244dMo71161q10)) {
            C13244d.a aVar20 = C13244d.a.BASELINE;
            if (aVar == aVar20) {
                C13244d c13244dMo71161q11 = mo71161q(C13244d.a.TOP);
                C13244d c13244dMo71161q12 = mo71161q(C13244d.a.BOTTOM);
                if (c13244dMo71161q11 != null) {
                    c13244dMo71161q11.m71062q();
                }
                if (c13244dMo71161q12 != null) {
                    c13244dMo71161q12.m71062q();
                }
            } else if (aVar == C13244d.a.TOP || aVar == C13244d.a.BOTTOM) {
                C13244d c13244dMo71161q13 = mo71161q(aVar20);
                if (c13244dMo71161q13 != null) {
                    c13244dMo71161q13.m71062q();
                }
                C13244d c13244dMo71161q14 = mo71161q(aVar5);
                if (c13244dMo71161q14.m71055j() != c13244dMo71161q10) {
                    c13244dMo71161q14.m71062q();
                }
                C13244d c13244dM71052g = mo71161q(aVar).m71052g();
                C13244d c13244dMo71161q15 = mo71161q(aVar15);
                if (c13244dMo71161q15.m71060o()) {
                    c13244dM71052g.m71062q();
                    c13244dMo71161q15.m71062q();
                }
            } else if (aVar == C13244d.a.LEFT || aVar == C13244d.a.RIGHT) {
                C13244d c13244dMo71161q16 = mo71161q(aVar5);
                if (c13244dMo71161q16.m71055j() != c13244dMo71161q10) {
                    c13244dMo71161q16.m71062q();
                }
                C13244d c13244dM71052g2 = mo71161q(aVar).m71052g();
                C13244d c13244dMo71161q17 = mo71161q(aVar14);
                if (c13244dMo71161q17.m71060o()) {
                    c13244dM71052g2.m71062q();
                    c13244dMo71161q17.m71062q();
                }
            }
            c13244dMo71161q9.m71046a(c13244dMo71161q10, i10);
        }
    }

    /* JADX INFO: renamed from: k0 */
    public boolean m71146k0() {
        C13244d c13244d = this.f74483Q;
        C13244d c13244d2 = c13244d.f74436f;
        if (c13244d2 != null && c13244d2.f74436f == c13244d) {
            return true;
        }
        C13244d c13244d3 = this.f74487S;
        C13244d c13244d4 = c13244d3.f74436f;
        return c13244d4 != null && c13244d4.f74436f == c13244d3;
    }

    /* JADX INFO: renamed from: k1 */
    public void m71147k1(int i10, int i11) {
        this.f74514i0 = i10;
        int i12 = i11 - i10;
        this.f74506e0 = i12;
        int i13 = this.f74528p0;
        if (i12 < i13) {
            this.f74506e0 = i13;
        }
    }

    /* JADX INFO: renamed from: l */
    public void m71148l(C13244d c13244d, C13244d c13244d2, int i10) {
        if (c13244d.m71053h() == this) {
            m71145k(c13244d.m71056k(), c13244d2.m71053h(), c13244d2.m71056k(), i10);
        }
    }

    /* JADX INFO: renamed from: l0 */
    public boolean m71149l0() {
        return this.f74475M;
    }

    /* JADX INFO: renamed from: l1 */
    public void m71150l1(b bVar) {
        this.f74500b0[1] = bVar;
    }

    /* JADX INFO: renamed from: m */
    public void m71151m(C13245e c13245e, float f10, int i10) {
        C13244d.a aVar = C13244d.a.CENTER;
        m71135g0(aVar, c13245e, aVar, i10, 0);
        this.f74471K = f10;
    }

    /* JADX INFO: renamed from: m0 */
    public boolean m71152m0() {
        C13244d c13244d = this.f74485R;
        C13244d c13244d2 = c13244d.f74436f;
        if (c13244d2 != null && c13244d2.f74436f == c13244d) {
            return true;
        }
        C13244d c13244d3 = this.f74489T;
        C13244d c13244d4 = c13244d3.f74436f;
        return c13244d4 != null && c13244d4.f74436f == c13244d3;
    }

    /* JADX INFO: renamed from: m1 */
    public void m71153m1(int i10, int i11, int i12, float f10) {
        this.f74543x = i10;
        this.f74455C = i11;
        if (i12 == Integer.MAX_VALUE) {
            i12 = 0;
        }
        this.f74457D = i12;
        this.f74459E = f10;
        if (f10 <= LlmConfig.TEMPERATURE_MIN || f10 >= 1.0f || i10 != 0) {
            return;
        }
        this.f74543x = 2;
    }

    /* JADX INFO: renamed from: n */
    public void mo71036n(C13245e c13245e, HashMap<C13245e, C13245e> map) {
        this.f74535t = c13245e.f74535t;
        this.f74537u = c13245e.f74537u;
        this.f74541w = c13245e.f74541w;
        this.f74543x = c13245e.f74543x;
        int[] iArr = this.f74545y;
        int[] iArr2 = c13245e.f74545y;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.f74547z = c13245e.f74547z;
        this.f74451A = c13245e.f74451A;
        this.f74455C = c13245e.f74455C;
        this.f74457D = c13245e.f74457D;
        this.f74459E = c13245e.f74459E;
        this.f74461F = c13245e.f74461F;
        this.f74463G = c13245e.f74463G;
        this.f74465H = c13245e.f74465H;
        this.f74467I = c13245e.f74467I;
        int[] iArr3 = c13245e.f74469J;
        this.f74469J = Arrays.copyOf(iArr3, iArr3.length);
        this.f74471K = c13245e.f74471K;
        this.f74473L = c13245e.f74473L;
        this.f74475M = c13245e.f74475M;
        this.f74483Q.m71062q();
        this.f74485R.m71062q();
        this.f74487S.m71062q();
        this.f74489T.m71062q();
        this.f74491U.m71062q();
        this.f74492V.m71062q();
        this.f74493W.m71062q();
        this.f74494X.m71062q();
        this.f74500b0 = (b[]) Arrays.copyOf(this.f74500b0, 2);
        this.f74502c0 = this.f74502c0 == null ? null : map.get(c13245e.f74502c0);
        this.f74504d0 = c13245e.f74504d0;
        this.f74506e0 = c13245e.f74506e0;
        this.f74508f0 = c13245e.f74508f0;
        this.f74510g0 = c13245e.f74510g0;
        this.f74512h0 = c13245e.f74512h0;
        this.f74514i0 = c13245e.f74514i0;
        this.f74516j0 = c13245e.f74516j0;
        this.f74518k0 = c13245e.f74518k0;
        this.f74520l0 = c13245e.f74520l0;
        this.f74522m0 = c13245e.f74522m0;
        this.f74524n0 = c13245e.f74524n0;
        this.f74526o0 = c13245e.f74526o0;
        this.f74528p0 = c13245e.f74528p0;
        this.f74530q0 = c13245e.f74530q0;
        this.f74532r0 = c13245e.f74532r0;
        this.f74534s0 = c13245e.f74534s0;
        this.f74536t0 = c13245e.f74536t0;
        this.f74538u0 = c13245e.f74538u0;
        this.f74540v0 = c13245e.f74540v0;
        this.f74542w0 = c13245e.f74542w0;
        this.f74544x0 = c13245e.f74544x0;
        this.f74546y0 = c13245e.f74546y0;
        this.f74548z0 = c13245e.f74548z0;
        this.f74452A0 = c13245e.f74452A0;
        this.f74454B0 = c13245e.f74454B0;
        this.f74456C0 = c13245e.f74456C0;
        this.f74458D0 = c13245e.f74458D0;
        this.f74460E0 = c13245e.f74460E0;
        this.f74462F0 = c13245e.f74462F0;
        this.f74464G0 = c13245e.f74464G0;
        this.f74466H0 = c13245e.f74466H0;
        this.f74470J0 = c13245e.f74470J0;
        this.f74472K0 = c13245e.f74472K0;
        this.f74474L0 = c13245e.f74474L0;
        this.f74476M0 = c13245e.f74476M0;
        float[] fArr = this.f74478N0;
        float[] fArr2 = c13245e.f74478N0;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        C13245e[] c13245eArr = this.f74480O0;
        C13245e[] c13245eArr2 = c13245e.f74480O0;
        c13245eArr[0] = c13245eArr2[0];
        c13245eArr[1] = c13245eArr2[1];
        C13245e[] c13245eArr3 = this.f74482P0;
        C13245e[] c13245eArr4 = c13245e.f74482P0;
        c13245eArr3[0] = c13245eArr4[0];
        c13245eArr3[1] = c13245eArr4[1];
        C13245e c13245e2 = c13245e.f74484Q0;
        this.f74484Q0 = c13245e2 == null ? null : map.get(c13245e2);
        C13245e c13245e3 = c13245e.f74486R0;
        this.f74486R0 = c13245e3 != null ? map.get(c13245e3) : null;
    }

    /* JADX INFO: renamed from: n0 */
    public boolean m71154n0() {
        return this.f74477N;
    }

    /* JADX INFO: renamed from: n1 */
    public void m71155n1(float f10) {
        this.f74478N0[1] = f10;
    }

    /* JADX INFO: renamed from: o */
    public void m71156o(C1450d c1450d) {
        c1450d.m7710q(this.f74483Q);
        c1450d.m7710q(this.f74485R);
        c1450d.m7710q(this.f74487S);
        c1450d.m7710q(this.f74489T);
        if (this.f74524n0 > 0) {
            c1450d.m7710q(this.f74491U);
        }
    }

    /* JADX INFO: renamed from: o0 */
    public boolean m71157o0() {
        return this.f74513i && this.f74538u0 != 8;
    }

    /* JADX INFO: renamed from: o1 */
    public void m71158o1(int i10) {
        this.f74538u0 = i10;
    }

    /* JADX INFO: renamed from: p */
    public void m71159p() {
        if (this.f74505e == null) {
            this.f74505e = new C13481l(this);
        }
        if (this.f74507f == null) {
            this.f74507f = new C13483n(this);
        }
    }

    /* JADX INFO: renamed from: p0 */
    public boolean mo71037p0() {
        if (this.f74527p) {
            return true;
        }
        return this.f74483Q.m71059n() && this.f74487S.m71059n();
    }

    /* JADX INFO: renamed from: p1 */
    public void m71160p1(int i10) {
        this.f74504d0 = i10;
        int i11 = this.f74526o0;
        if (i10 < i11) {
            this.f74504d0 = i11;
        }
    }

    /* JADX INFO: renamed from: q */
    public C13244d mo71161q(C13244d.a aVar) {
        switch (a.f74549a[aVar.ordinal()]) {
            case 1:
                return this.f74483Q;
            case 2:
                return this.f74485R;
            case 3:
                return this.f74487S;
            case 4:
                return this.f74489T;
            case 5:
                return this.f74491U;
            case 6:
                return this.f74494X;
            case 7:
                return this.f74492V;
            case 8:
                return this.f74493W;
            case 9:
                return null;
            default:
                C18227h.m88594a(aVar.name());
                return null;
        }
    }

    /* JADX INFO: renamed from: q0 */
    public boolean mo71038q0() {
        if (this.f74529q) {
            return true;
        }
        return this.f74485R.m71059n() && this.f74489T.m71059n();
    }

    /* JADX INFO: renamed from: q1 */
    public void m71162q1(int i10) {
        if (i10 < 0 || i10 > 3) {
            return;
        }
        this.f74539v = i10;
    }

    /* JADX INFO: renamed from: r */
    public int m71163r() {
        return this.f74524n0;
    }

    /* JADX INFO: renamed from: r0 */
    public boolean m71164r0() {
        return this.f74533s;
    }

    /* JADX INFO: renamed from: r1 */
    public void m71165r1(int i10) {
        this.f74512h0 = i10;
    }

    /* JADX INFO: renamed from: s */
    public float m71166s(int i10) {
        if (i10 == 0) {
            return this.f74530q0;
        }
        if (i10 == 1) {
            return this.f74532r0;
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: s0 */
    public void m71167s0() {
        this.f74531r = true;
    }

    /* JADX INFO: renamed from: s1 */
    public void m71168s1(int i10) {
        this.f74514i0 = i10;
    }

    /* JADX INFO: renamed from: t */
    public int m71169t() {
        return m71120a0() + this.f74506e0;
    }

    /* JADX INFO: renamed from: t0 */
    public void m71170t0() {
        this.f74533s = true;
    }

    /* JADX INFO: renamed from: t1 */
    public void m71171t1(boolean z10, boolean z11, boolean z12, boolean z13) {
        if (this.f74465H == -1) {
            if (z12 && !z13) {
                this.f74465H = 0;
            } else if (!z12 && z13) {
                this.f74465H = 1;
                if (this.f74510g0 == -1) {
                    this.f74467I = 1.0f / this.f74467I;
                }
            }
        }
        if (this.f74465H == 0 && (!this.f74485R.m71060o() || !this.f74489T.m71060o())) {
            this.f74465H = 1;
        } else if (this.f74465H == 1 && (!this.f74483Q.m71060o() || !this.f74487S.m71060o())) {
            this.f74465H = 0;
        }
        if (this.f74465H == -1 && (!this.f74485R.m71060o() || !this.f74489T.m71060o() || !this.f74483Q.m71060o() || !this.f74487S.m71060o())) {
            if (this.f74485R.m71060o() && this.f74489T.m71060o()) {
                this.f74465H = 0;
            } else if (this.f74483Q.m71060o() && this.f74487S.m71060o()) {
                this.f74467I = 1.0f / this.f74467I;
                this.f74465H = 1;
            }
        }
        if (this.f74465H == -1) {
            int i10 = this.f74547z;
            if (i10 > 0 && this.f74455C == 0) {
                this.f74465H = 0;
            } else {
                if (i10 != 0 || this.f74455C <= 0) {
                    return;
                }
                this.f74467I = 1.0f / this.f74467I;
                this.f74465H = 1;
            }
        }
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        String str2 = "";
        if (this.f74544x0 != null) {
            str = "type: " + this.f74544x0 + " ";
        } else {
            str = "";
        }
        sb2.append(str);
        if (this.f74542w0 != null) {
            str2 = "id: " + this.f74542w0 + " ";
        }
        sb2.append(str2);
        sb2.append("(");
        sb2.append(this.f74512h0);
        sb2.append(", ");
        sb2.append(this.f74514i0);
        sb2.append(") - (");
        sb2.append(this.f74504d0);
        sb2.append(" x ");
        sb2.append(this.f74506e0);
        sb2.append(")");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public Object m71172u() {
        return this.f74534s0;
    }

    /* JADX INFO: renamed from: u0 */
    public boolean m71173u0() {
        b[] bVarArr = this.f74500b0;
        b bVar = bVarArr[0];
        b bVar2 = b.MATCH_CONSTRAINT;
        return bVar == bVar2 && bVarArr[1] == bVar2;
    }

    /* JADX INFO: renamed from: u1 */
    public void mo71174u1(boolean z10, boolean z11) {
        int i10;
        int i11;
        boolean zM72174k = z10 & this.f74505e.m72174k();
        boolean zM72174k2 = z11 & this.f74507f.m72174k();
        C13481l c13481l = this.f74505e;
        int i12 = c13481l.f75522h.f75469g;
        C13483n c13483n = this.f74507f;
        int i13 = c13483n.f75522h.f75469g;
        int i14 = c13481l.f75523i.f75469g;
        int i15 = c13483n.f75523i.f75469g;
        int i16 = i15 - i13;
        if (i14 - i12 < 0 || i16 < 0 || i12 == Integer.MIN_VALUE || i12 == Integer.MAX_VALUE || i13 == Integer.MIN_VALUE || i13 == Integer.MAX_VALUE || i14 == Integer.MIN_VALUE || i14 == Integer.MAX_VALUE || i15 == Integer.MIN_VALUE || i15 == Integer.MAX_VALUE) {
            i14 = 0;
            i12 = 0;
            i15 = 0;
            i13 = 0;
        }
        int i17 = i14 - i12;
        int i18 = i15 - i13;
        if (zM72174k) {
            this.f74512h0 = i12;
        }
        if (zM72174k2) {
            this.f74514i0 = i13;
        }
        if (this.f74538u0 == 8) {
            this.f74504d0 = 0;
            this.f74506e0 = 0;
            return;
        }
        if (zM72174k) {
            if (this.f74500b0[0] == b.FIXED && i17 < (i11 = this.f74504d0)) {
                i17 = i11;
            }
            this.f74504d0 = i17;
            int i19 = this.f74526o0;
            if (i17 < i19) {
                this.f74504d0 = i19;
            }
        }
        if (zM72174k2) {
            if (this.f74500b0[1] == b.FIXED && i18 < (i10 = this.f74506e0)) {
                i18 = i10;
            }
            this.f74506e0 = i18;
            int i20 = this.f74528p0;
            if (i18 < i20) {
                this.f74506e0 = i20;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public String m71175v() {
        return this.f74542w0;
    }

    /* JADX INFO: renamed from: v0 */
    public void mo71176v0() {
        this.f74483Q.m71062q();
        this.f74485R.m71062q();
        this.f74487S.m71062q();
        this.f74489T.m71062q();
        this.f74491U.m71062q();
        this.f74492V.m71062q();
        this.f74493W.m71062q();
        this.f74494X.m71062q();
        this.f74502c0 = null;
        this.f74471K = Float.NaN;
        this.f74504d0 = 0;
        this.f74506e0 = 0;
        this.f74508f0 = LlmConfig.TEMPERATURE_MIN;
        this.f74510g0 = -1;
        this.f74512h0 = 0;
        this.f74514i0 = 0;
        this.f74520l0 = 0;
        this.f74522m0 = 0;
        this.f74524n0 = 0;
        this.f74526o0 = 0;
        this.f74528p0 = 0;
        float f10 = f74450U0;
        this.f74530q0 = f10;
        this.f74532r0 = f10;
        b[] bVarArr = this.f74500b0;
        b bVar = b.FIXED;
        bVarArr[0] = bVar;
        bVarArr[1] = bVar;
        this.f74534s0 = null;
        this.f74536t0 = 0;
        this.f74538u0 = 0;
        this.f74544x0 = null;
        this.f74464G0 = false;
        this.f74466H0 = false;
        this.f74470J0 = 0;
        this.f74472K0 = 0;
        this.f74474L0 = false;
        this.f74476M0 = false;
        float[] fArr = this.f74478N0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f74535t = -1;
        this.f74537u = -1;
        int[] iArr = this.f74469J;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f74541w = 0;
        this.f74543x = 0;
        this.f74453B = 1.0f;
        this.f74459E = 1.0f;
        this.f74451A = Integer.MAX_VALUE;
        this.f74457D = Integer.MAX_VALUE;
        this.f74547z = 0;
        this.f74455C = 0;
        this.f74511h = false;
        this.f74465H = -1;
        this.f74467I = 1.0f;
        this.f74468I0 = false;
        boolean[] zArr = this.f74509g;
        zArr[0] = true;
        zArr[1] = true;
        this.f74477N = false;
        boolean[] zArr2 = this.f74498a0;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f74513i = true;
        int[] iArr2 = this.f74545y;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.f74519l = -1;
        this.f74521m = -1;
    }

    /* JADX INFO: renamed from: v1 */
    public void mo71177v1(C1450d c1450d, boolean z10) {
        C13483n c13483n;
        C13481l c13481l;
        int iM7716y = c1450d.m7716y(this.f74483Q);
        int iM7716y2 = c1450d.m7716y(this.f74485R);
        int iM7716y3 = c1450d.m7716y(this.f74487S);
        int iM7716y4 = c1450d.m7716y(this.f74489T);
        if (z10 && (c13481l = this.f74505e) != null) {
            C13475f c13475f = c13481l.f75522h;
            if (c13475f.f75472j) {
                C13475f c13475f2 = c13481l.f75523i;
                if (c13475f2.f75472j) {
                    iM7716y = c13475f.f75469g;
                    iM7716y3 = c13475f2.f75469g;
                }
            }
        }
        if (z10 && (c13483n = this.f74507f) != null) {
            C13475f c13475f3 = c13483n.f75522h;
            if (c13475f3.f75472j) {
                C13475f c13475f4 = c13483n.f75523i;
                if (c13475f4.f75472j) {
                    iM7716y2 = c13475f3.f75469g;
                    iM7716y4 = c13475f4.f75469g;
                }
            }
        }
        int i10 = iM7716y4 - iM7716y2;
        if (iM7716y3 - iM7716y < 0 || i10 < 0 || iM7716y == Integer.MIN_VALUE || iM7716y == Integer.MAX_VALUE || iM7716y2 == Integer.MIN_VALUE || iM7716y2 == Integer.MAX_VALUE || iM7716y3 == Integer.MIN_VALUE || iM7716y3 == Integer.MAX_VALUE || iM7716y4 == Integer.MIN_VALUE || iM7716y4 == Integer.MAX_VALUE) {
            iM7716y = 0;
            iM7716y4 = 0;
            iM7716y2 = 0;
            iM7716y3 = 0;
        }
        m71097O0(iM7716y, iM7716y2, iM7716y3, iM7716y4);
    }

    /* JADX INFO: renamed from: w */
    public b m71178w(int i10) {
        if (i10 == 0) {
            return m71072C();
        }
        if (i10 == 1) {
            return m71110V();
        }
        return null;
    }

    /* JADX INFO: renamed from: w0 */
    public void m71179w0() {
        m71181x0();
        m71141i1(f74450U0);
        m71103R0(f74450U0);
    }

    /* JADX INFO: renamed from: x */
    public float m71180x() {
        return this.f74508f0;
    }

    /* JADX INFO: renamed from: x0 */
    public void m71181x0() {
        C13245e c13245eM71092M = m71092M();
        if (c13245eM71092M != null && (c13245eM71092M instanceof C13246f) && ((C13246f) m71092M()).m71205R1()) {
            return;
        }
        int size = this.f74496Z.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f74496Z.get(i10).m71062q();
        }
    }

    /* JADX INFO: renamed from: y */
    public int m71182y() {
        return this.f74510g0;
    }

    /* JADX INFO: renamed from: y0 */
    public void m71183y0() {
        this.f74527p = false;
        this.f74529q = false;
        this.f74531r = false;
        this.f74533s = false;
        int size = this.f74496Z.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f74496Z.get(i10).m71063r();
        }
    }

    /* JADX INFO: renamed from: z */
    public int m71184z() {
        if (this.f74538u0 == 8) {
            return 0;
        }
        return this.f74506e0;
    }

    /* JADX INFO: renamed from: z0 */
    public void mo71185z0(C1449c c1449c) {
        this.f74483Q.m71064s(c1449c);
        this.f74485R.m71064s(c1449c);
        this.f74487S.m71064s(c1449c);
        this.f74489T.m71064s(c1449c);
        this.f74491U.m71064s(c1449c);
        this.f74494X.m71064s(c1449c);
        this.f74492V.m71064s(c1449c);
        this.f74493W.m71064s(c1449c);
    }
}
