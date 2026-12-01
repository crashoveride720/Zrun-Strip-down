package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.baidu.entity.p068pb.PoiResult;
import com.baidu.navisdk.p159ui.routeguide.model.RGLaneInfoModel;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.p259uc.crashsdk.export.ExitType;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p039c1.C2086c;
import p294e1.C13245e;
import p294e1.C13250j;
import p357h1.C14087a;
import p382i1.C14435a;
import p490n6.C16412h0;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.d */
/* JADX INFO: loaded from: classes.dex */
public class C0724d {

    /* JADX INFO: renamed from: i */
    public static final int[] f3454i = {0, 4, 8};

    /* JADX INFO: renamed from: j */
    public static SparseIntArray f3455j = new SparseIntArray();

    /* JADX INFO: renamed from: k */
    public static SparseIntArray f3456k = new SparseIntArray();

    /* JADX INFO: renamed from: a */
    public boolean f3457a;

    /* JADX INFO: renamed from: b */
    public String f3458b;

    /* JADX INFO: renamed from: c */
    public String f3459c = "";

    /* JADX INFO: renamed from: d */
    public String[] f3460d = new String[0];

    /* JADX INFO: renamed from: e */
    public int f3461e = 0;

    /* JADX INFO: renamed from: f */
    public HashMap<String, C0721a> f3462f = new HashMap<>();

    /* JADX INFO: renamed from: g */
    public boolean f3463g = true;

    /* JADX INFO: renamed from: h */
    public HashMap<Integer, a> f3464h = new HashMap<>();

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.d$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f3465a;

        /* JADX INFO: renamed from: b */
        public String f3466b;

        /* JADX INFO: renamed from: c */
        public final d f3467c = new d();

        /* JADX INFO: renamed from: d */
        public final c f3468d = new c();

        /* JADX INFO: renamed from: e */
        public final b f3469e = new b();

        /* JADX INFO: renamed from: f */
        public final e f3470f = new e();

        /* JADX INFO: renamed from: g */
        public HashMap<String, C0721a> f3471g = new HashMap<>();

        /* JADX INFO: renamed from: h */
        public C21411a f3472h;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.d$a$a, reason: collision with other inner class name */
        public static class C21411a {

            /* JADX INFO: renamed from: a */
            public int[] f3473a = new int[10];

            /* JADX INFO: renamed from: b */
            public int[] f3474b = new int[10];

            /* JADX INFO: renamed from: c */
            public int f3475c = 0;

            /* JADX INFO: renamed from: d */
            public int[] f3476d = new int[10];

            /* JADX INFO: renamed from: e */
            public float[] f3477e = new float[10];

            /* JADX INFO: renamed from: f */
            public int f3478f = 0;

            /* JADX INFO: renamed from: g */
            public int[] f3479g = new int[5];

            /* JADX INFO: renamed from: h */
            public String[] f3480h = new String[5];

            /* JADX INFO: renamed from: i */
            public int f3481i = 0;

            /* JADX INFO: renamed from: j */
            public int[] f3482j = new int[4];

            /* JADX INFO: renamed from: k */
            public boolean[] f3483k = new boolean[4];

            /* JADX INFO: renamed from: l */
            public int f3484l = 0;

            /* JADX INFO: renamed from: a */
            public void m3630a(int i10, float f10) {
                int i11 = this.f3478f;
                int[] iArr = this.f3476d;
                if (i11 >= iArr.length) {
                    this.f3476d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f3477e;
                    this.f3477e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f3476d;
                int i12 = this.f3478f;
                iArr2[i12] = i10;
                float[] fArr2 = this.f3477e;
                this.f3478f = i12 + 1;
                fArr2[i12] = f10;
            }

            /* JADX INFO: renamed from: b */
            public void m3631b(int i10, int i11) {
                int i12 = this.f3475c;
                int[] iArr = this.f3473a;
                if (i12 >= iArr.length) {
                    this.f3473a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f3474b;
                    this.f3474b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f3473a;
                int i13 = this.f3475c;
                iArr3[i13] = i10;
                int[] iArr4 = this.f3474b;
                this.f3475c = i13 + 1;
                iArr4[i13] = i11;
            }

            /* JADX INFO: renamed from: c */
            public void m3632c(int i10, String str) {
                int i11 = this.f3481i;
                int[] iArr = this.f3479g;
                if (i11 >= iArr.length) {
                    this.f3479g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f3480h;
                    this.f3480h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f3479g;
                int i12 = this.f3481i;
                iArr2[i12] = i10;
                String[] strArr2 = this.f3480h;
                this.f3481i = i12 + 1;
                strArr2[i12] = str;
            }

            /* JADX INFO: renamed from: d */
            public void m3633d(int i10, boolean z10) {
                int i11 = this.f3484l;
                int[] iArr = this.f3482j;
                if (i11 >= iArr.length) {
                    this.f3482j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f3483k;
                    this.f3483k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f3482j;
                int i12 = this.f3484l;
                iArr2[i12] = i10;
                boolean[] zArr2 = this.f3483k;
                this.f3484l = i12 + 1;
                zArr2[i12] = z10;
            }

            /* JADX INFO: renamed from: e */
            public void m3634e(a aVar) {
                for (int i10 = 0; i10 < this.f3475c; i10++) {
                    C0724d.m3576Q(aVar, this.f3473a[i10], this.f3474b[i10]);
                }
                for (int i11 = 0; i11 < this.f3478f; i11++) {
                    C0724d.m3575P(aVar, this.f3476d[i11], this.f3477e[i11]);
                }
                for (int i12 = 0; i12 < this.f3481i; i12++) {
                    C0724d.m3577R(aVar, this.f3479g[i12], this.f3480h[i12]);
                }
                for (int i13 = 0; i13 < this.f3484l; i13++) {
                    C0724d.m3578S(aVar, this.f3482j[i13], this.f3483k[i13]);
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public void m3624d(a aVar) {
            C21411a c21411a = this.f3472h;
            if (c21411a != null) {
                c21411a.m3634e(aVar);
            }
        }

        /* JADX INFO: renamed from: e */
        public void m3625e(ConstraintLayout.C0718b c0718b) {
            b bVar = this.f3469e;
            c0718b.f3359e = bVar.f3530j;
            c0718b.f3361f = bVar.f3532k;
            c0718b.f3363g = bVar.f3534l;
            c0718b.f3365h = bVar.f3536m;
            c0718b.f3367i = bVar.f3538n;
            c0718b.f3369j = bVar.f3540o;
            c0718b.f3371k = bVar.f3542p;
            c0718b.f3373l = bVar.f3544q;
            c0718b.f3375m = bVar.f3546r;
            c0718b.f3377n = bVar.f3547s;
            c0718b.f3379o = bVar.f3548t;
            c0718b.f3387s = bVar.f3549u;
            c0718b.f3389t = bVar.f3550v;
            c0718b.f3391u = bVar.f3551w;
            c0718b.f3393v = bVar.f3552x;
            ((ViewGroup.MarginLayoutParams) c0718b).leftMargin = bVar.f3493H;
            ((ViewGroup.MarginLayoutParams) c0718b).rightMargin = bVar.f3494I;
            ((ViewGroup.MarginLayoutParams) c0718b).topMargin = bVar.f3495J;
            ((ViewGroup.MarginLayoutParams) c0718b).bottomMargin = bVar.f3496K;
            c0718b.f3325A = bVar.f3505T;
            c0718b.f3326B = bVar.f3504S;
            c0718b.f3397x = bVar.f3501P;
            c0718b.f3399z = bVar.f3503R;
            c0718b.f3331G = bVar.f3553y;
            c0718b.f3332H = bVar.f3554z;
            c0718b.f3381p = bVar.f3487B;
            c0718b.f3383q = bVar.f3488C;
            c0718b.f3385r = bVar.f3489D;
            c0718b.f3333I = bVar.f3486A;
            c0718b.f3348X = bVar.f3490E;
            c0718b.f3349Y = bVar.f3491F;
            c0718b.f3337M = bVar.f3507V;
            c0718b.f3336L = bVar.f3508W;
            c0718b.f3339O = bVar.f3510Y;
            c0718b.f3338N = bVar.f3509X;
            c0718b.f3352a0 = bVar.f3539n0;
            c0718b.f3354b0 = bVar.f3541o0;
            c0718b.f3340P = bVar.f3511Z;
            c0718b.f3341Q = bVar.f3513a0;
            c0718b.f3344T = bVar.f3515b0;
            c0718b.f3345U = bVar.f3517c0;
            c0718b.f3342R = bVar.f3519d0;
            c0718b.f3343S = bVar.f3521e0;
            c0718b.f3346V = bVar.f3523f0;
            c0718b.f3347W = bVar.f3525g0;
            c0718b.f3350Z = bVar.f3492G;
            c0718b.f3355c = bVar.f3526h;
            c0718b.f3351a = bVar.f3522f;
            c0718b.f3353b = bVar.f3524g;
            ((ViewGroup.MarginLayoutParams) c0718b).width = bVar.f3518d;
            ((ViewGroup.MarginLayoutParams) c0718b).height = bVar.f3520e;
            String str = bVar.f3537m0;
            if (str != null) {
                c0718b.f3356c0 = str;
            }
            c0718b.f3358d0 = bVar.f3545q0;
            c0718b.setMarginStart(bVar.f3498M);
            c0718b.setMarginEnd(this.f3469e.f3497L);
            c0718b.m3529b();
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f3469e.m3635a(this.f3469e);
            aVar.f3468d.m3637a(this.f3468d);
            aVar.f3467c.m3639a(this.f3467c);
            aVar.f3470f.m3641a(this.f3470f);
            aVar.f3465a = this.f3465a;
            aVar.f3472h = this.f3472h;
            return aVar;
        }

        /* JADX INFO: renamed from: g */
        public final void m3627g(int i10, ConstraintLayout.C0718b c0718b) {
            this.f3465a = i10;
            b bVar = this.f3469e;
            bVar.f3530j = c0718b.f3359e;
            bVar.f3532k = c0718b.f3361f;
            bVar.f3534l = c0718b.f3363g;
            bVar.f3536m = c0718b.f3365h;
            bVar.f3538n = c0718b.f3367i;
            bVar.f3540o = c0718b.f3369j;
            bVar.f3542p = c0718b.f3371k;
            bVar.f3544q = c0718b.f3373l;
            bVar.f3546r = c0718b.f3375m;
            bVar.f3547s = c0718b.f3377n;
            bVar.f3548t = c0718b.f3379o;
            bVar.f3549u = c0718b.f3387s;
            bVar.f3550v = c0718b.f3389t;
            bVar.f3551w = c0718b.f3391u;
            bVar.f3552x = c0718b.f3393v;
            bVar.f3553y = c0718b.f3331G;
            bVar.f3554z = c0718b.f3332H;
            bVar.f3486A = c0718b.f3333I;
            bVar.f3487B = c0718b.f3381p;
            bVar.f3488C = c0718b.f3383q;
            bVar.f3489D = c0718b.f3385r;
            bVar.f3490E = c0718b.f3348X;
            bVar.f3491F = c0718b.f3349Y;
            bVar.f3492G = c0718b.f3350Z;
            bVar.f3526h = c0718b.f3355c;
            bVar.f3522f = c0718b.f3351a;
            bVar.f3524g = c0718b.f3353b;
            bVar.f3518d = ((ViewGroup.MarginLayoutParams) c0718b).width;
            bVar.f3520e = ((ViewGroup.MarginLayoutParams) c0718b).height;
            bVar.f3493H = ((ViewGroup.MarginLayoutParams) c0718b).leftMargin;
            bVar.f3494I = ((ViewGroup.MarginLayoutParams) c0718b).rightMargin;
            bVar.f3495J = ((ViewGroup.MarginLayoutParams) c0718b).topMargin;
            bVar.f3496K = ((ViewGroup.MarginLayoutParams) c0718b).bottomMargin;
            bVar.f3499N = c0718b.f3328D;
            bVar.f3507V = c0718b.f3337M;
            bVar.f3508W = c0718b.f3336L;
            bVar.f3510Y = c0718b.f3339O;
            bVar.f3509X = c0718b.f3338N;
            bVar.f3539n0 = c0718b.f3352a0;
            bVar.f3541o0 = c0718b.f3354b0;
            bVar.f3511Z = c0718b.f3340P;
            bVar.f3513a0 = c0718b.f3341Q;
            bVar.f3515b0 = c0718b.f3344T;
            bVar.f3517c0 = c0718b.f3345U;
            bVar.f3519d0 = c0718b.f3342R;
            bVar.f3521e0 = c0718b.f3343S;
            bVar.f3523f0 = c0718b.f3346V;
            bVar.f3525g0 = c0718b.f3347W;
            bVar.f3537m0 = c0718b.f3356c0;
            bVar.f3501P = c0718b.f3397x;
            bVar.f3503R = c0718b.f3399z;
            bVar.f3500O = c0718b.f3395w;
            bVar.f3502Q = c0718b.f3398y;
            bVar.f3505T = c0718b.f3325A;
            bVar.f3504S = c0718b.f3326B;
            bVar.f3506U = c0718b.f3327C;
            bVar.f3545q0 = c0718b.f3358d0;
            bVar.f3497L = c0718b.getMarginEnd();
            this.f3469e.f3498M = c0718b.getMarginStart();
        }

        /* JADX INFO: renamed from: h */
        public final void m3628h(int i10, C0725e.a aVar) {
            m3627g(i10, aVar);
            this.f3467c.f3573d = aVar.f3601x0;
            e eVar = this.f3470f;
            eVar.f3577b = aVar.f3591A0;
            eVar.f3578c = aVar.f3592B0;
            eVar.f3579d = aVar.f3593C0;
            eVar.f3580e = aVar.f3594D0;
            eVar.f3581f = aVar.f3595E0;
            eVar.f3582g = aVar.f3596F0;
            eVar.f3583h = aVar.f3597G0;
            eVar.f3585j = aVar.f3598H0;
            eVar.f3586k = aVar.f3599I0;
            eVar.f3587l = aVar.f3600J0;
            eVar.f3589n = aVar.f3603z0;
            eVar.f3588m = aVar.f3602y0;
        }

        /* JADX INFO: renamed from: i */
        public final void m3629i(AbstractC0722b abstractC0722b, int i10, C0725e.a aVar) {
            m3628h(i10, aVar);
            if (abstractC0722b instanceof Barrier) {
                b bVar = this.f3469e;
                bVar.f3531j0 = 1;
                Barrier barrier = (Barrier) abstractC0722b;
                bVar.f3527h0 = barrier.getType();
                this.f3469e.f3533k0 = barrier.getReferencedIds();
                this.f3469e.f3529i0 = barrier.getMargin();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.d$b */
    public static class b {

        /* JADX INFO: renamed from: r0 */
        public static SparseIntArray f3485r0;

        /* JADX INFO: renamed from: d */
        public int f3518d;

        /* JADX INFO: renamed from: e */
        public int f3520e;

        /* JADX INFO: renamed from: k0 */
        public int[] f3533k0;

        /* JADX INFO: renamed from: l0 */
        public String f3535l0;

        /* JADX INFO: renamed from: m0 */
        public String f3537m0;

        /* JADX INFO: renamed from: a */
        public boolean f3512a = false;

        /* JADX INFO: renamed from: b */
        public boolean f3514b = false;

        /* JADX INFO: renamed from: c */
        public boolean f3516c = false;

        /* JADX INFO: renamed from: f */
        public int f3522f = -1;

        /* JADX INFO: renamed from: g */
        public int f3524g = -1;

        /* JADX INFO: renamed from: h */
        public float f3526h = -1.0f;

        /* JADX INFO: renamed from: i */
        public boolean f3528i = true;

        /* JADX INFO: renamed from: j */
        public int f3530j = -1;

        /* JADX INFO: renamed from: k */
        public int f3532k = -1;

        /* JADX INFO: renamed from: l */
        public int f3534l = -1;

        /* JADX INFO: renamed from: m */
        public int f3536m = -1;

        /* JADX INFO: renamed from: n */
        public int f3538n = -1;

        /* JADX INFO: renamed from: o */
        public int f3540o = -1;

        /* JADX INFO: renamed from: p */
        public int f3542p = -1;

        /* JADX INFO: renamed from: q */
        public int f3544q = -1;

        /* JADX INFO: renamed from: r */
        public int f3546r = -1;

        /* JADX INFO: renamed from: s */
        public int f3547s = -1;

        /* JADX INFO: renamed from: t */
        public int f3548t = -1;

        /* JADX INFO: renamed from: u */
        public int f3549u = -1;

        /* JADX INFO: renamed from: v */
        public int f3550v = -1;

        /* JADX INFO: renamed from: w */
        public int f3551w = -1;

        /* JADX INFO: renamed from: x */
        public int f3552x = -1;

        /* JADX INFO: renamed from: y */
        public float f3553y = 0.5f;

        /* JADX INFO: renamed from: z */
        public float f3554z = 0.5f;

        /* JADX INFO: renamed from: A */
        public String f3486A = null;

        /* JADX INFO: renamed from: B */
        public int f3487B = -1;

        /* JADX INFO: renamed from: C */
        public int f3488C = 0;

        /* JADX INFO: renamed from: D */
        public float f3489D = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: E */
        public int f3490E = -1;

        /* JADX INFO: renamed from: F */
        public int f3491F = -1;

        /* JADX INFO: renamed from: G */
        public int f3492G = -1;

        /* JADX INFO: renamed from: H */
        public int f3493H = 0;

        /* JADX INFO: renamed from: I */
        public int f3494I = 0;

        /* JADX INFO: renamed from: J */
        public int f3495J = 0;

        /* JADX INFO: renamed from: K */
        public int f3496K = 0;

        /* JADX INFO: renamed from: L */
        public int f3497L = 0;

        /* JADX INFO: renamed from: M */
        public int f3498M = 0;

        /* JADX INFO: renamed from: N */
        public int f3499N = 0;

        /* JADX INFO: renamed from: O */
        public int f3500O = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: P */
        public int f3501P = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: Q */
        public int f3502Q = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: R */
        public int f3503R = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: S */
        public int f3504S = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: T */
        public int f3505T = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: U */
        public int f3506U = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: V */
        public float f3507V = -1.0f;

        /* JADX INFO: renamed from: W */
        public float f3508W = -1.0f;

        /* JADX INFO: renamed from: X */
        public int f3509X = 0;

        /* JADX INFO: renamed from: Y */
        public int f3510Y = 0;

        /* JADX INFO: renamed from: Z */
        public int f3511Z = 0;

        /* JADX INFO: renamed from: a0 */
        public int f3513a0 = 0;

        /* JADX INFO: renamed from: b0 */
        public int f3515b0 = 0;

        /* JADX INFO: renamed from: c0 */
        public int f3517c0 = 0;

        /* JADX INFO: renamed from: d0 */
        public int f3519d0 = 0;

        /* JADX INFO: renamed from: e0 */
        public int f3521e0 = 0;

        /* JADX INFO: renamed from: f0 */
        public float f3523f0 = 1.0f;

        /* JADX INFO: renamed from: g0 */
        public float f3525g0 = 1.0f;

        /* JADX INFO: renamed from: h0 */
        public int f3527h0 = -1;

        /* JADX INFO: renamed from: i0 */
        public int f3529i0 = 0;

        /* JADX INFO: renamed from: j0 */
        public int f3531j0 = -1;

        /* JADX INFO: renamed from: n0 */
        public boolean f3539n0 = false;

        /* JADX INFO: renamed from: o0 */
        public boolean f3541o0 = false;

        /* JADX INFO: renamed from: p0 */
        public boolean f3543p0 = true;

        /* JADX INFO: renamed from: q0 */
        public int f3545q0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f3485r0 = sparseIntArray;
            sparseIntArray.append(R$styleable.Layout_layout_constraintLeft_toLeftOf, 24);
            f3485r0.append(R$styleable.Layout_layout_constraintLeft_toRightOf, 25);
            f3485r0.append(R$styleable.Layout_layout_constraintRight_toLeftOf, 28);
            f3485r0.append(R$styleable.Layout_layout_constraintRight_toRightOf, 29);
            f3485r0.append(R$styleable.Layout_layout_constraintTop_toTopOf, 35);
            f3485r0.append(R$styleable.Layout_layout_constraintTop_toBottomOf, 34);
            f3485r0.append(R$styleable.Layout_layout_constraintBottom_toTopOf, 4);
            f3485r0.append(R$styleable.Layout_layout_constraintBottom_toBottomOf, 3);
            f3485r0.append(R$styleable.Layout_layout_constraintBaseline_toBaselineOf, 1);
            f3485r0.append(R$styleable.Layout_layout_editor_absoluteX, 6);
            f3485r0.append(R$styleable.Layout_layout_editor_absoluteY, 7);
            f3485r0.append(R$styleable.Layout_layout_constraintGuide_begin, 17);
            f3485r0.append(R$styleable.Layout_layout_constraintGuide_end, 18);
            f3485r0.append(R$styleable.Layout_layout_constraintGuide_percent, 19);
            f3485r0.append(R$styleable.Layout_guidelineUseRtl, 90);
            f3485r0.append(R$styleable.Layout_android_orientation, 26);
            f3485r0.append(R$styleable.Layout_layout_constraintStart_toEndOf, 31);
            f3485r0.append(R$styleable.Layout_layout_constraintStart_toStartOf, 32);
            f3485r0.append(R$styleable.Layout_layout_constraintEnd_toStartOf, 10);
            f3485r0.append(R$styleable.Layout_layout_constraintEnd_toEndOf, 9);
            f3485r0.append(R$styleable.Layout_layout_goneMarginLeft, 13);
            f3485r0.append(R$styleable.Layout_layout_goneMarginTop, 16);
            f3485r0.append(R$styleable.Layout_layout_goneMarginRight, 14);
            f3485r0.append(R$styleable.Layout_layout_goneMarginBottom, 11);
            f3485r0.append(R$styleable.Layout_layout_goneMarginStart, 15);
            f3485r0.append(R$styleable.Layout_layout_goneMarginEnd, 12);
            f3485r0.append(R$styleable.Layout_layout_constraintVertical_weight, 38);
            f3485r0.append(R$styleable.Layout_layout_constraintHorizontal_weight, 37);
            f3485r0.append(R$styleable.Layout_layout_constraintHorizontal_chainStyle, 39);
            f3485r0.append(R$styleable.Layout_layout_constraintVertical_chainStyle, 40);
            f3485r0.append(R$styleable.Layout_layout_constraintHorizontal_bias, 20);
            f3485r0.append(R$styleable.Layout_layout_constraintVertical_bias, 36);
            f3485r0.append(R$styleable.Layout_layout_constraintDimensionRatio, 5);
            f3485r0.append(R$styleable.Layout_layout_constraintLeft_creator, 91);
            f3485r0.append(R$styleable.Layout_layout_constraintTop_creator, 91);
            f3485r0.append(R$styleable.Layout_layout_constraintRight_creator, 91);
            f3485r0.append(R$styleable.Layout_layout_constraintBottom_creator, 91);
            f3485r0.append(R$styleable.Layout_layout_constraintBaseline_creator, 91);
            f3485r0.append(R$styleable.Layout_android_layout_marginLeft, 23);
            f3485r0.append(R$styleable.Layout_android_layout_marginRight, 27);
            f3485r0.append(R$styleable.Layout_android_layout_marginStart, 30);
            f3485r0.append(R$styleable.Layout_android_layout_marginEnd, 8);
            f3485r0.append(R$styleable.Layout_android_layout_marginTop, 33);
            f3485r0.append(R$styleable.Layout_android_layout_marginBottom, 2);
            f3485r0.append(R$styleable.Layout_android_layout_width, 22);
            f3485r0.append(R$styleable.Layout_android_layout_height, 21);
            f3485r0.append(R$styleable.Layout_layout_constraintWidth, 41);
            f3485r0.append(R$styleable.Layout_layout_constraintHeight, 42);
            f3485r0.append(R$styleable.Layout_layout_constrainedWidth, 87);
            f3485r0.append(R$styleable.Layout_layout_constrainedHeight, 88);
            f3485r0.append(R$styleable.Layout_layout_wrapBehaviorInParent, 76);
            f3485r0.append(R$styleable.Layout_layout_constraintCircle, 61);
            f3485r0.append(R$styleable.Layout_layout_constraintCircleRadius, 62);
            f3485r0.append(R$styleable.Layout_layout_constraintCircleAngle, 63);
            f3485r0.append(R$styleable.Layout_layout_constraintWidth_percent, 69);
            f3485r0.append(R$styleable.Layout_layout_constraintHeight_percent, 70);
            f3485r0.append(R$styleable.Layout_chainUseRtl, 71);
            f3485r0.append(R$styleable.Layout_barrierDirection, 72);
            f3485r0.append(R$styleable.Layout_barrierMargin, 73);
            f3485r0.append(R$styleable.Layout_constraint_referenced_ids, 74);
            f3485r0.append(R$styleable.Layout_barrierAllowsGoneWidgets, 75);
            f3485r0.append(R$styleable.Layout_layout_constraintWidth_max, 84);
            f3485r0.append(R$styleable.Layout_layout_constraintWidth_min, 86);
            f3485r0.append(R$styleable.Layout_layout_constraintWidth_max, 83);
            f3485r0.append(R$styleable.Layout_layout_constraintHeight_min, 85);
            f3485r0.append(R$styleable.Layout_layout_constraintWidth, 87);
            f3485r0.append(R$styleable.Layout_layout_constraintHeight, 88);
            f3485r0.append(R$styleable.ConstraintLayout_Layout_layout_constraintTag, 89);
            f3485r0.append(R$styleable.Layout_guidelineUseRtl, 90);
        }

        /* JADX INFO: renamed from: a */
        public void m3635a(b bVar) {
            this.f3512a = bVar.f3512a;
            this.f3518d = bVar.f3518d;
            this.f3514b = bVar.f3514b;
            this.f3520e = bVar.f3520e;
            this.f3522f = bVar.f3522f;
            this.f3524g = bVar.f3524g;
            this.f3526h = bVar.f3526h;
            this.f3528i = bVar.f3528i;
            this.f3530j = bVar.f3530j;
            this.f3532k = bVar.f3532k;
            this.f3534l = bVar.f3534l;
            this.f3536m = bVar.f3536m;
            this.f3538n = bVar.f3538n;
            this.f3540o = bVar.f3540o;
            this.f3542p = bVar.f3542p;
            this.f3544q = bVar.f3544q;
            this.f3546r = bVar.f3546r;
            this.f3547s = bVar.f3547s;
            this.f3548t = bVar.f3548t;
            this.f3549u = bVar.f3549u;
            this.f3550v = bVar.f3550v;
            this.f3551w = bVar.f3551w;
            this.f3552x = bVar.f3552x;
            this.f3553y = bVar.f3553y;
            this.f3554z = bVar.f3554z;
            this.f3486A = bVar.f3486A;
            this.f3487B = bVar.f3487B;
            this.f3488C = bVar.f3488C;
            this.f3489D = bVar.f3489D;
            this.f3490E = bVar.f3490E;
            this.f3491F = bVar.f3491F;
            this.f3492G = bVar.f3492G;
            this.f3493H = bVar.f3493H;
            this.f3494I = bVar.f3494I;
            this.f3495J = bVar.f3495J;
            this.f3496K = bVar.f3496K;
            this.f3497L = bVar.f3497L;
            this.f3498M = bVar.f3498M;
            this.f3499N = bVar.f3499N;
            this.f3500O = bVar.f3500O;
            this.f3501P = bVar.f3501P;
            this.f3502Q = bVar.f3502Q;
            this.f3503R = bVar.f3503R;
            this.f3504S = bVar.f3504S;
            this.f3505T = bVar.f3505T;
            this.f3506U = bVar.f3506U;
            this.f3507V = bVar.f3507V;
            this.f3508W = bVar.f3508W;
            this.f3509X = bVar.f3509X;
            this.f3510Y = bVar.f3510Y;
            this.f3511Z = bVar.f3511Z;
            this.f3513a0 = bVar.f3513a0;
            this.f3515b0 = bVar.f3515b0;
            this.f3517c0 = bVar.f3517c0;
            this.f3519d0 = bVar.f3519d0;
            this.f3521e0 = bVar.f3521e0;
            this.f3523f0 = bVar.f3523f0;
            this.f3525g0 = bVar.f3525g0;
            this.f3527h0 = bVar.f3527h0;
            this.f3529i0 = bVar.f3529i0;
            this.f3531j0 = bVar.f3531j0;
            this.f3537m0 = bVar.f3537m0;
            int[] iArr = bVar.f3533k0;
            if (iArr == null || bVar.f3535l0 != null) {
                this.f3533k0 = null;
            } else {
                this.f3533k0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.f3535l0 = bVar.f3535l0;
            this.f3539n0 = bVar.f3539n0;
            this.f3541o0 = bVar.f3541o0;
            this.f3543p0 = bVar.f3543p0;
            this.f3545q0 = bVar.f3545q0;
        }

        /* JADX INFO: renamed from: b */
        public void m3636b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Layout);
            this.f3514b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                int i11 = f3485r0.get(index);
                switch (i11) {
                    case 1:
                        this.f3546r = C0724d.m3570G(typedArrayObtainStyledAttributes, index, this.f3546r);
                        break;
                    case 2:
                        this.f3496K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3496K);
                        break;
                    case 3:
                        this.f3544q = C0724d.m3570G(typedArrayObtainStyledAttributes, index, this.f3544q);
                        break;
                    case 4:
                        this.f3542p = C0724d.m3570G(typedArrayObtainStyledAttributes, index, this.f3542p);
                        break;
                    case 5:
                        this.f3486A = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.f3490E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f3490E);
                        break;
                    case 7:
                        this.f3491F = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f3491F);
                        break;
                    case 8:
                        this.f3497L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3497L);
                        break;
                    case 9:
                        this.f3552x = C0724d.m3570G(typedArrayObtainStyledAttributes, index, this.f3552x);
                        break;
                    case 10:
                        this.f3551w = C0724d.m3570G(typedArrayObtainStyledAttributes, index, this.f3551w);
                        break;
                    case 11:
                        this.f3503R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3503R);
                        break;
                    case 12:
                        this.f3504S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3504S);
                        break;
                    case 13:
                        this.f3500O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3500O);
                        break;
                    case 14:
                        this.f3502Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3502Q);
                        break;
                    case 15:
                        this.f3505T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3505T);
                        break;
                    case 16:
                        this.f3501P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3501P);
                        break;
                    case 17:
                        this.f3522f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f3522f);
                        break;
                    case 18:
                        this.f3524g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f3524g);
                        break;
                    case 19:
                        this.f3526h = typedArrayObtainStyledAttributes.getFloat(index, this.f3526h);
                        break;
                    case 20:
                        this.f3553y = typedArrayObtainStyledAttributes.getFloat(index, this.f3553y);
                        break;
                    case 21:
                        this.f3520e = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f3520e);
                        break;
                    case 22:
                        this.f3518d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f3518d);
                        break;
                    case 23:
                        this.f3493H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3493H);
                        break;
                    case 24:
                        this.f3530j = C0724d.m3570G(typedArrayObtainStyledAttributes, index, this.f3530j);
                        break;
                    case 25:
                        this.f3532k = C0724d.m3570G(typedArrayObtainStyledAttributes, index, this.f3532k);
                        break;
                    case 26:
                        this.f3492G = typedArrayObtainStyledAttributes.getInt(index, this.f3492G);
                        break;
                    case 27:
                        this.f3494I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3494I);
                        break;
                    case 28:
                        this.f3534l = C0724d.m3570G(typedArrayObtainStyledAttributes, index, this.f3534l);
                        break;
                    case 29:
                        this.f3536m = C0724d.m3570G(typedArrayObtainStyledAttributes, index, this.f3536m);
                        break;
                    case 30:
                        this.f3498M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3498M);
                        break;
                    case 31:
                        this.f3549u = C0724d.m3570G(typedArrayObtainStyledAttributes, index, this.f3549u);
                        break;
                    case 32:
                        this.f3550v = C0724d.m3570G(typedArrayObtainStyledAttributes, index, this.f3550v);
                        break;
                    case 33:
                        this.f3495J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3495J);
                        break;
                    case 34:
                        this.f3540o = C0724d.m3570G(typedArrayObtainStyledAttributes, index, this.f3540o);
                        break;
                    case 35:
                        this.f3538n = C0724d.m3570G(typedArrayObtainStyledAttributes, index, this.f3538n);
                        break;
                    case 36:
                        this.f3554z = typedArrayObtainStyledAttributes.getFloat(index, this.f3554z);
                        break;
                    case 37:
                        this.f3508W = typedArrayObtainStyledAttributes.getFloat(index, this.f3508W);
                        break;
                    case 38:
                        this.f3507V = typedArrayObtainStyledAttributes.getFloat(index, this.f3507V);
                        break;
                    case 39:
                        this.f3509X = typedArrayObtainStyledAttributes.getInt(index, this.f3509X);
                        break;
                    case 40:
                        this.f3510Y = typedArrayObtainStyledAttributes.getInt(index, this.f3510Y);
                        break;
                    case 41:
                        C0724d.m3571I(this, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        C0724d.m3571I(this, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i11) {
                            case 61:
                                this.f3487B = C0724d.m3570G(typedArrayObtainStyledAttributes, index, this.f3487B);
                                break;
                            case 62:
                                this.f3488C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3488C);
                                break;
                            case 63:
                                this.f3489D = typedArrayObtainStyledAttributes.getFloat(index, this.f3489D);
                                break;
                            default:
                                switch (i11) {
                                    case 69:
                                        this.f3523f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.f3525g0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 71:
                                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                        break;
                                    case PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER /* 72 */:
                                        this.f3527h0 = typedArrayObtainStyledAttributes.getInt(index, this.f3527h0);
                                        break;
                                    case PoiResult.Contents.HEAD_RESULT_MSG_FIELD_NUMBER /* 73 */:
                                        this.f3529i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3529i0);
                                        break;
                                    case PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER /* 74 */:
                                        this.f3535l0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case PoiResult.Contents.BAR_BUTTON_FIELD_NUMBER /* 75 */:
                                        this.f3543p0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f3543p0);
                                        break;
                                    case PoiResult.Contents.TRAVEL_BUTTON_FIELD_NUMBER /* 76 */:
                                        this.f3545q0 = typedArrayObtainStyledAttributes.getInt(index, this.f3545q0);
                                        break;
                                    case PoiResult.Contents.CARD_TYPE_FIELD_NUMBER /* 77 */:
                                        this.f3547s = C0724d.m3570G(typedArrayObtainStyledAttributes, index, this.f3547s);
                                        break;
                                    case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
                                        this.f3548t = C0724d.m3570G(typedArrayObtainStyledAttributes, index, this.f3548t);
                                        break;
                                    case PoiResult.Contents.FOUR_STATE_SWITCH_FIELD_NUMBER /* 79 */:
                                        this.f3506U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3506U);
                                        break;
                                    case PoiResult.Contents.ADS_DATA_FIELD_NUMBER /* 80 */:
                                        this.f3499N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3499N);
                                        break;
                                    case 81:
                                        this.f3511Z = typedArrayObtainStyledAttributes.getInt(index, this.f3511Z);
                                        break;
                                    case PoiResult.Contents.FAV_NUM_FIELD_NUMBER /* 82 */:
                                        this.f3513a0 = typedArrayObtainStyledAttributes.getInt(index, this.f3513a0);
                                        break;
                                    case 83:
                                        this.f3517c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3517c0);
                                        break;
                                    case PoiResult.Contents.FAV_BUBBLE_FIELD_NUMBER /* 84 */:
                                        this.f3515b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3515b0);
                                        break;
                                    case PoiResult.Contents.GUILD_BUTTON_FIELD_NUMBER /* 85 */:
                                        this.f3521e0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3521e0);
                                        break;
                                    case PoiResult.Contents.BOUND_FIELD_NUMBER /* 86 */:
                                        this.f3519d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3519d0);
                                        break;
                                    case 87:
                                        this.f3539n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f3539n0);
                                        break;
                                    case PoiResult.Contents.GROUP_TYPE_FIELD_NUMBER /* 88 */:
                                        this.f3541o0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f3541o0);
                                        break;
                                    case 89:
                                        this.f3537m0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 90:
                                        this.f3528i = typedArrayObtainStyledAttributes.getBoolean(index, this.f3528i);
                                        break;
                                    case 91:
                                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f3485r0.get(index));
                                        break;
                                    default:
                                        Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f3485r0.get(index));
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.d$c */
    public static class c {

        /* JADX INFO: renamed from: o */
        public static SparseIntArray f3555o;

        /* JADX INFO: renamed from: a */
        public boolean f3556a = false;

        /* JADX INFO: renamed from: b */
        public int f3557b = -1;

        /* JADX INFO: renamed from: c */
        public int f3558c = 0;

        /* JADX INFO: renamed from: d */
        public String f3559d = null;

        /* JADX INFO: renamed from: e */
        public int f3560e = -1;

        /* JADX INFO: renamed from: f */
        public int f3561f = 0;

        /* JADX INFO: renamed from: g */
        public float f3562g = Float.NaN;

        /* JADX INFO: renamed from: h */
        public int f3563h = -1;

        /* JADX INFO: renamed from: i */
        public float f3564i = Float.NaN;

        /* JADX INFO: renamed from: j */
        public float f3565j = Float.NaN;

        /* JADX INFO: renamed from: k */
        public int f3566k = -1;

        /* JADX INFO: renamed from: l */
        public String f3567l = null;

        /* JADX INFO: renamed from: m */
        public int f3568m = -3;

        /* JADX INFO: renamed from: n */
        public int f3569n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f3555o = sparseIntArray;
            sparseIntArray.append(R$styleable.Motion_motionPathRotate, 1);
            f3555o.append(R$styleable.Motion_pathMotionArc, 2);
            f3555o.append(R$styleable.Motion_transitionEasing, 3);
            f3555o.append(R$styleable.Motion_drawPath, 4);
            f3555o.append(R$styleable.Motion_animateRelativeTo, 5);
            f3555o.append(R$styleable.Motion_animateCircleAngleTo, 6);
            f3555o.append(R$styleable.Motion_motionStagger, 7);
            f3555o.append(R$styleable.Motion_quantizeMotionSteps, 8);
            f3555o.append(R$styleable.Motion_quantizeMotionPhase, 9);
            f3555o.append(R$styleable.Motion_quantizeMotionInterpolator, 10);
        }

        /* JADX INFO: renamed from: a */
        public void m3637a(c cVar) {
            this.f3556a = cVar.f3556a;
            this.f3557b = cVar.f3557b;
            this.f3559d = cVar.f3559d;
            this.f3560e = cVar.f3560e;
            this.f3561f = cVar.f3561f;
            this.f3564i = cVar.f3564i;
            this.f3562g = cVar.f3562g;
            this.f3563h = cVar.f3563h;
        }

        /* JADX INFO: renamed from: b */
        public void m3638b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Motion);
            this.f3556a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f3555o.get(index)) {
                    case 1:
                        this.f3564i = typedArrayObtainStyledAttributes.getFloat(index, this.f3564i);
                        break;
                    case 2:
                        this.f3560e = typedArrayObtainStyledAttributes.getInt(index, this.f3560e);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f3559d = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f3559d = C2086c.f9582c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f3561f = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f3557b = C0724d.m3570G(typedArrayObtainStyledAttributes, index, this.f3557b);
                        break;
                    case 6:
                        this.f3558c = typedArrayObtainStyledAttributes.getInteger(index, this.f3558c);
                        break;
                    case 7:
                        this.f3562g = typedArrayObtainStyledAttributes.getFloat(index, this.f3562g);
                        break;
                    case 8:
                        this.f3566k = typedArrayObtainStyledAttributes.getInteger(index, this.f3566k);
                        break;
                    case 9:
                        this.f3565j = typedArrayObtainStyledAttributes.getFloat(index, this.f3565j);
                        break;
                    case 10:
                        int i11 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i11 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f3569n = resourceId;
                            if (resourceId != -1) {
                                this.f3568m = -2;
                            }
                        } else if (i11 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.f3567l = string;
                            if (string.indexOf(WatchConstant.FAT_FS_ROOT) > 0) {
                                this.f3569n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.f3568m = -2;
                            } else {
                                this.f3568m = -1;
                            }
                        } else {
                            this.f3568m = typedArrayObtainStyledAttributes.getInteger(index, this.f3569n);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.d$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public boolean f3570a = false;

        /* JADX INFO: renamed from: b */
        public int f3571b = 0;

        /* JADX INFO: renamed from: c */
        public int f3572c = 0;

        /* JADX INFO: renamed from: d */
        public float f3573d = 1.0f;

        /* JADX INFO: renamed from: e */
        public float f3574e = Float.NaN;

        /* JADX INFO: renamed from: a */
        public void m3639a(d dVar) {
            this.f3570a = dVar.f3570a;
            this.f3571b = dVar.f3571b;
            this.f3573d = dVar.f3573d;
            this.f3574e = dVar.f3574e;
            this.f3572c = dVar.f3572c;
        }

        /* JADX INFO: renamed from: b */
        public void m3640b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.PropertySet);
            this.f3570a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.PropertySet_android_alpha) {
                    this.f3573d = typedArrayObtainStyledAttributes.getFloat(index, this.f3573d);
                } else if (index == R$styleable.PropertySet_android_visibility) {
                    this.f3571b = typedArrayObtainStyledAttributes.getInt(index, this.f3571b);
                    this.f3571b = C0724d.f3454i[this.f3571b];
                } else if (index == R$styleable.PropertySet_visibilityMode) {
                    this.f3572c = typedArrayObtainStyledAttributes.getInt(index, this.f3572c);
                } else if (index == R$styleable.PropertySet_motionProgress) {
                    this.f3574e = typedArrayObtainStyledAttributes.getFloat(index, this.f3574e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.d$e */
    public static class e {

        /* JADX INFO: renamed from: o */
        public static SparseIntArray f3575o;

        /* JADX INFO: renamed from: a */
        public boolean f3576a = false;

        /* JADX INFO: renamed from: b */
        public float f3577b = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: c */
        public float f3578c = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: d */
        public float f3579d = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: e */
        public float f3580e = 1.0f;

        /* JADX INFO: renamed from: f */
        public float f3581f = 1.0f;

        /* JADX INFO: renamed from: g */
        public float f3582g = Float.NaN;

        /* JADX INFO: renamed from: h */
        public float f3583h = Float.NaN;

        /* JADX INFO: renamed from: i */
        public int f3584i = -1;

        /* JADX INFO: renamed from: j */
        public float f3585j = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: k */
        public float f3586k = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: l */
        public float f3587l = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: m */
        public boolean f3588m = false;

        /* JADX INFO: renamed from: n */
        public float f3589n = LlmConfig.TEMPERATURE_MIN;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f3575o = sparseIntArray;
            sparseIntArray.append(R$styleable.Transform_android_rotation, 1);
            f3575o.append(R$styleable.Transform_android_rotationX, 2);
            f3575o.append(R$styleable.Transform_android_rotationY, 3);
            f3575o.append(R$styleable.Transform_android_scaleX, 4);
            f3575o.append(R$styleable.Transform_android_scaleY, 5);
            f3575o.append(R$styleable.Transform_android_transformPivotX, 6);
            f3575o.append(R$styleable.Transform_android_transformPivotY, 7);
            f3575o.append(R$styleable.Transform_android_translationX, 8);
            f3575o.append(R$styleable.Transform_android_translationY, 9);
            f3575o.append(R$styleable.Transform_android_translationZ, 10);
            f3575o.append(R$styleable.Transform_android_elevation, 11);
            f3575o.append(R$styleable.Transform_transformPivotTarget, 12);
        }

        /* JADX INFO: renamed from: a */
        public void m3641a(e eVar) {
            this.f3576a = eVar.f3576a;
            this.f3577b = eVar.f3577b;
            this.f3578c = eVar.f3578c;
            this.f3579d = eVar.f3579d;
            this.f3580e = eVar.f3580e;
            this.f3581f = eVar.f3581f;
            this.f3582g = eVar.f3582g;
            this.f3583h = eVar.f3583h;
            this.f3584i = eVar.f3584i;
            this.f3585j = eVar.f3585j;
            this.f3586k = eVar.f3586k;
            this.f3587l = eVar.f3587l;
            this.f3588m = eVar.f3588m;
            this.f3589n = eVar.f3589n;
        }

        /* JADX INFO: renamed from: b */
        public void m3642b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Transform);
            this.f3576a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f3575o.get(index)) {
                    case 1:
                        this.f3577b = typedArrayObtainStyledAttributes.getFloat(index, this.f3577b);
                        break;
                    case 2:
                        this.f3578c = typedArrayObtainStyledAttributes.getFloat(index, this.f3578c);
                        break;
                    case 3:
                        this.f3579d = typedArrayObtainStyledAttributes.getFloat(index, this.f3579d);
                        break;
                    case 4:
                        this.f3580e = typedArrayObtainStyledAttributes.getFloat(index, this.f3580e);
                        break;
                    case 5:
                        this.f3581f = typedArrayObtainStyledAttributes.getFloat(index, this.f3581f);
                        break;
                    case 6:
                        this.f3582g = typedArrayObtainStyledAttributes.getDimension(index, this.f3582g);
                        break;
                    case 7:
                        this.f3583h = typedArrayObtainStyledAttributes.getDimension(index, this.f3583h);
                        break;
                    case 8:
                        this.f3585j = typedArrayObtainStyledAttributes.getDimension(index, this.f3585j);
                        break;
                    case 9:
                        this.f3586k = typedArrayObtainStyledAttributes.getDimension(index, this.f3586k);
                        break;
                    case 10:
                        this.f3587l = typedArrayObtainStyledAttributes.getDimension(index, this.f3587l);
                        break;
                    case 11:
                        this.f3588m = true;
                        this.f3589n = typedArrayObtainStyledAttributes.getDimension(index, this.f3589n);
                        break;
                    case 12:
                        this.f3584i = C0724d.m3570G(typedArrayObtainStyledAttributes, index, this.f3584i);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        f3455j.append(R$styleable.Constraint_layout_constraintLeft_toLeftOf, 25);
        f3455j.append(R$styleable.Constraint_layout_constraintLeft_toRightOf, 26);
        f3455j.append(R$styleable.Constraint_layout_constraintRight_toLeftOf, 29);
        f3455j.append(R$styleable.Constraint_layout_constraintRight_toRightOf, 30);
        f3455j.append(R$styleable.Constraint_layout_constraintTop_toTopOf, 36);
        f3455j.append(R$styleable.Constraint_layout_constraintTop_toBottomOf, 35);
        f3455j.append(R$styleable.Constraint_layout_constraintBottom_toTopOf, 4);
        f3455j.append(R$styleable.Constraint_layout_constraintBottom_toBottomOf, 3);
        f3455j.append(R$styleable.Constraint_layout_constraintBaseline_toBaselineOf, 1);
        f3455j.append(R$styleable.Constraint_layout_constraintBaseline_toTopOf, 91);
        f3455j.append(R$styleable.Constraint_layout_constraintBaseline_toBottomOf, 92);
        f3455j.append(R$styleable.Constraint_layout_editor_absoluteX, 6);
        f3455j.append(R$styleable.Constraint_layout_editor_absoluteY, 7);
        f3455j.append(R$styleable.Constraint_layout_constraintGuide_begin, 17);
        f3455j.append(R$styleable.Constraint_layout_constraintGuide_end, 18);
        f3455j.append(R$styleable.Constraint_layout_constraintGuide_percent, 19);
        f3455j.append(R$styleable.Constraint_guidelineUseRtl, 99);
        f3455j.append(R$styleable.Constraint_android_orientation, 27);
        f3455j.append(R$styleable.Constraint_layout_constraintStart_toEndOf, 32);
        f3455j.append(R$styleable.Constraint_layout_constraintStart_toStartOf, 33);
        f3455j.append(R$styleable.Constraint_layout_constraintEnd_toStartOf, 10);
        f3455j.append(R$styleable.Constraint_layout_constraintEnd_toEndOf, 9);
        f3455j.append(R$styleable.Constraint_layout_goneMarginLeft, 13);
        f3455j.append(R$styleable.Constraint_layout_goneMarginTop, 16);
        f3455j.append(R$styleable.Constraint_layout_goneMarginRight, 14);
        f3455j.append(R$styleable.Constraint_layout_goneMarginBottom, 11);
        f3455j.append(R$styleable.Constraint_layout_goneMarginStart, 15);
        f3455j.append(R$styleable.Constraint_layout_goneMarginEnd, 12);
        f3455j.append(R$styleable.Constraint_layout_constraintVertical_weight, 40);
        f3455j.append(R$styleable.Constraint_layout_constraintHorizontal_weight, 39);
        f3455j.append(R$styleable.Constraint_layout_constraintHorizontal_chainStyle, 41);
        f3455j.append(R$styleable.Constraint_layout_constraintVertical_chainStyle, 42);
        f3455j.append(R$styleable.Constraint_layout_constraintHorizontal_bias, 20);
        f3455j.append(R$styleable.Constraint_layout_constraintVertical_bias, 37);
        f3455j.append(R$styleable.Constraint_layout_constraintDimensionRatio, 5);
        f3455j.append(R$styleable.Constraint_layout_constraintLeft_creator, 87);
        f3455j.append(R$styleable.Constraint_layout_constraintTop_creator, 87);
        f3455j.append(R$styleable.Constraint_layout_constraintRight_creator, 87);
        f3455j.append(R$styleable.Constraint_layout_constraintBottom_creator, 87);
        f3455j.append(R$styleable.Constraint_layout_constraintBaseline_creator, 87);
        f3455j.append(R$styleable.Constraint_android_layout_marginLeft, 24);
        f3455j.append(R$styleable.Constraint_android_layout_marginRight, 28);
        f3455j.append(R$styleable.Constraint_android_layout_marginStart, 31);
        f3455j.append(R$styleable.Constraint_android_layout_marginEnd, 8);
        f3455j.append(R$styleable.Constraint_android_layout_marginTop, 34);
        f3455j.append(R$styleable.Constraint_android_layout_marginBottom, 2);
        f3455j.append(R$styleable.Constraint_android_layout_width, 23);
        f3455j.append(R$styleable.Constraint_android_layout_height, 21);
        f3455j.append(R$styleable.Constraint_layout_constraintWidth, 95);
        f3455j.append(R$styleable.Constraint_layout_constraintHeight, 96);
        f3455j.append(R$styleable.Constraint_android_visibility, 22);
        f3455j.append(R$styleable.Constraint_android_alpha, 43);
        f3455j.append(R$styleable.Constraint_android_elevation, 44);
        f3455j.append(R$styleable.Constraint_android_rotationX, 45);
        f3455j.append(R$styleable.Constraint_android_rotationY, 46);
        f3455j.append(R$styleable.Constraint_android_rotation, 60);
        f3455j.append(R$styleable.Constraint_android_scaleX, 47);
        f3455j.append(R$styleable.Constraint_android_scaleY, 48);
        f3455j.append(R$styleable.Constraint_android_transformPivotX, 49);
        f3455j.append(R$styleable.Constraint_android_transformPivotY, 50);
        f3455j.append(R$styleable.Constraint_android_translationX, 51);
        f3455j.append(R$styleable.Constraint_android_translationY, 52);
        f3455j.append(R$styleable.Constraint_android_translationZ, 53);
        f3455j.append(R$styleable.Constraint_layout_constraintWidth_default, 54);
        f3455j.append(R$styleable.Constraint_layout_constraintHeight_default, 55);
        f3455j.append(R$styleable.Constraint_layout_constraintWidth_max, 56);
        f3455j.append(R$styleable.Constraint_layout_constraintHeight_max, 57);
        f3455j.append(R$styleable.Constraint_layout_constraintWidth_min, 58);
        f3455j.append(R$styleable.Constraint_layout_constraintHeight_min, 59);
        f3455j.append(R$styleable.Constraint_layout_constraintCircle, 61);
        f3455j.append(R$styleable.Constraint_layout_constraintCircleRadius, 62);
        f3455j.append(R$styleable.Constraint_layout_constraintCircleAngle, 63);
        f3455j.append(R$styleable.Constraint_animateRelativeTo, 64);
        f3455j.append(R$styleable.Constraint_transitionEasing, 65);
        f3455j.append(R$styleable.Constraint_drawPath, 66);
        f3455j.append(R$styleable.Constraint_transitionPathRotate, 67);
        f3455j.append(R$styleable.Constraint_motionStagger, 79);
        f3455j.append(R$styleable.Constraint_android_id, 38);
        f3455j.append(R$styleable.Constraint_motionProgress, 68);
        f3455j.append(R$styleable.Constraint_layout_constraintWidth_percent, 69);
        f3455j.append(R$styleable.Constraint_layout_constraintHeight_percent, 70);
        f3455j.append(R$styleable.Constraint_layout_wrapBehaviorInParent, 97);
        f3455j.append(R$styleable.Constraint_chainUseRtl, 71);
        f3455j.append(R$styleable.Constraint_barrierDirection, 72);
        f3455j.append(R$styleable.Constraint_barrierMargin, 73);
        f3455j.append(R$styleable.Constraint_constraint_referenced_ids, 74);
        f3455j.append(R$styleable.Constraint_barrierAllowsGoneWidgets, 75);
        f3455j.append(R$styleable.Constraint_pathMotionArc, 76);
        f3455j.append(R$styleable.Constraint_layout_constraintTag, 77);
        f3455j.append(R$styleable.Constraint_visibilityMode, 78);
        f3455j.append(R$styleable.Constraint_layout_constrainedWidth, 80);
        f3455j.append(R$styleable.Constraint_layout_constrainedHeight, 81);
        f3455j.append(R$styleable.Constraint_polarRelativeTo, 82);
        f3455j.append(R$styleable.Constraint_transformPivotTarget, 83);
        f3455j.append(R$styleable.Constraint_quantizeMotionSteps, 84);
        f3455j.append(R$styleable.Constraint_quantizeMotionPhase, 85);
        f3455j.append(R$styleable.Constraint_quantizeMotionInterpolator, 86);
        f3456k.append(R$styleable.ConstraintOverride_layout_editor_absoluteY, 6);
        f3456k.append(R$styleable.ConstraintOverride_layout_editor_absoluteY, 7);
        f3456k.append(R$styleable.ConstraintOverride_android_orientation, 27);
        f3456k.append(R$styleable.ConstraintOverride_layout_goneMarginLeft, 13);
        f3456k.append(R$styleable.ConstraintOverride_layout_goneMarginTop, 16);
        f3456k.append(R$styleable.ConstraintOverride_layout_goneMarginRight, 14);
        f3456k.append(R$styleable.ConstraintOverride_layout_goneMarginBottom, 11);
        f3456k.append(R$styleable.ConstraintOverride_layout_goneMarginStart, 15);
        f3456k.append(R$styleable.ConstraintOverride_layout_goneMarginEnd, 12);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintVertical_weight, 40);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintHorizontal_weight, 39);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintHorizontal_chainStyle, 41);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintVertical_chainStyle, 42);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintHorizontal_bias, 20);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintVertical_bias, 37);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintDimensionRatio, 5);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintLeft_creator, 87);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintTop_creator, 87);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintRight_creator, 87);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintBottom_creator, 87);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintBaseline_creator, 87);
        f3456k.append(R$styleable.ConstraintOverride_android_layout_marginLeft, 24);
        f3456k.append(R$styleable.ConstraintOverride_android_layout_marginRight, 28);
        f3456k.append(R$styleable.ConstraintOverride_android_layout_marginStart, 31);
        f3456k.append(R$styleable.ConstraintOverride_android_layout_marginEnd, 8);
        f3456k.append(R$styleable.ConstraintOverride_android_layout_marginTop, 34);
        f3456k.append(R$styleable.ConstraintOverride_android_layout_marginBottom, 2);
        f3456k.append(R$styleable.ConstraintOverride_android_layout_width, 23);
        f3456k.append(R$styleable.ConstraintOverride_android_layout_height, 21);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintWidth, 95);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintHeight, 96);
        f3456k.append(R$styleable.ConstraintOverride_android_visibility, 22);
        f3456k.append(R$styleable.ConstraintOverride_android_alpha, 43);
        f3456k.append(R$styleable.ConstraintOverride_android_elevation, 44);
        f3456k.append(R$styleable.ConstraintOverride_android_rotationX, 45);
        f3456k.append(R$styleable.ConstraintOverride_android_rotationY, 46);
        f3456k.append(R$styleable.ConstraintOverride_android_rotation, 60);
        f3456k.append(R$styleable.ConstraintOverride_android_scaleX, 47);
        f3456k.append(R$styleable.ConstraintOverride_android_scaleY, 48);
        f3456k.append(R$styleable.ConstraintOverride_android_transformPivotX, 49);
        f3456k.append(R$styleable.ConstraintOverride_android_transformPivotY, 50);
        f3456k.append(R$styleable.ConstraintOverride_android_translationX, 51);
        f3456k.append(R$styleable.ConstraintOverride_android_translationY, 52);
        f3456k.append(R$styleable.ConstraintOverride_android_translationZ, 53);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintWidth_default, 54);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintHeight_default, 55);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintWidth_max, 56);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintHeight_max, 57);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintWidth_min, 58);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintHeight_min, 59);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintCircleRadius, 62);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintCircleAngle, 63);
        f3456k.append(R$styleable.ConstraintOverride_animateRelativeTo, 64);
        f3456k.append(R$styleable.ConstraintOverride_transitionEasing, 65);
        f3456k.append(R$styleable.ConstraintOverride_drawPath, 66);
        f3456k.append(R$styleable.ConstraintOverride_transitionPathRotate, 67);
        f3456k.append(R$styleable.ConstraintOverride_motionStagger, 79);
        f3456k.append(R$styleable.ConstraintOverride_android_id, 38);
        f3456k.append(R$styleable.ConstraintOverride_motionTarget, 98);
        f3456k.append(R$styleable.ConstraintOverride_motionProgress, 68);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintWidth_percent, 69);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintHeight_percent, 70);
        f3456k.append(R$styleable.ConstraintOverride_chainUseRtl, 71);
        f3456k.append(R$styleable.ConstraintOverride_barrierDirection, 72);
        f3456k.append(R$styleable.ConstraintOverride_barrierMargin, 73);
        f3456k.append(R$styleable.ConstraintOverride_constraint_referenced_ids, 74);
        f3456k.append(R$styleable.ConstraintOverride_barrierAllowsGoneWidgets, 75);
        f3456k.append(R$styleable.ConstraintOverride_pathMotionArc, 76);
        f3456k.append(R$styleable.ConstraintOverride_layout_constraintTag, 77);
        f3456k.append(R$styleable.ConstraintOverride_visibilityMode, 78);
        f3456k.append(R$styleable.ConstraintOverride_layout_constrainedWidth, 80);
        f3456k.append(R$styleable.ConstraintOverride_layout_constrainedHeight, 81);
        f3456k.append(R$styleable.ConstraintOverride_polarRelativeTo, 82);
        f3456k.append(R$styleable.ConstraintOverride_transformPivotTarget, 83);
        f3456k.append(R$styleable.ConstraintOverride_quantizeMotionSteps, 84);
        f3456k.append(R$styleable.ConstraintOverride_quantizeMotionPhase, 85);
        f3456k.append(R$styleable.ConstraintOverride_quantizeMotionInterpolator, 86);
        f3456k.append(R$styleable.ConstraintOverride_layout_wrapBehaviorInParent, 97);
    }

    /* JADX INFO: renamed from: G */
    public static int m3570G(TypedArray typedArray, int i10, int i11) {
        int resourceId = typedArray.getResourceId(i10, i11);
        return resourceId == -1 ? typedArray.getInt(i10, -1) : resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:23:0x0038  */
    /* JADX WARN: Code duplicated, block: B:25:0x003d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0042  */
    /* JADX WARN: Code duplicated, block: B:29:0x0046  */
    /* JADX WARN: Code duplicated, block: B:31:0x004a  */
    /* JADX WARN: Code duplicated, block: B:33:0x004f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0054  */
    /* JADX WARN: Code duplicated, block: B:37:0x0058  */
    /* JADX WARN: Code duplicated, block: B:39:0x005c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0067  */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: I */
    public static void m3571I(Object obj, TypedArray typedArray, int i10, int i11) {
        int dimensionPixelSize;
        boolean z10;
        a.C21411a c21411a;
        b bVar;
        ConstraintLayout.C0718b c0718b;
        if (obj == null) {
            return;
        }
        int i12 = typedArray.peekValue(i10).type;
        if (i12 == 3) {
            m3572J(obj, typedArray.getString(i10), i11);
            return;
        }
        int i13 = 0;
        if (i12 != 5) {
            dimensionPixelSize = typedArray.getInt(i10, 0);
            if (dimensionPixelSize == -4) {
                z10 = true;
                i13 = -2;
            } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                z10 = false;
            }
            if (obj instanceof ConstraintLayout.C0718b) {
                c0718b = (ConstraintLayout.C0718b) obj;
                if (i11 == 0) {
                    ((ViewGroup.MarginLayoutParams) c0718b).width = i13;
                    c0718b.f3352a0 = z10;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) c0718b).height = i13;
                    c0718b.f3354b0 = z10;
                    return;
                }
            }
            if (obj instanceof b) {
                bVar = (b) obj;
                if (i11 == 0) {
                    bVar.f3518d = i13;
                    bVar.f3539n0 = z10;
                    return;
                } else {
                    bVar.f3520e = i13;
                    bVar.f3541o0 = z10;
                    return;
                }
            }
            if (obj instanceof a.C21411a) {
                c21411a = (a.C21411a) obj;
                if (i11 == 0) {
                    c21411a.m3631b(23, i13);
                    c21411a.m3633d(80, z10);
                } else {
                    c21411a.m3631b(21, i13);
                    c21411a.m3633d(81, z10);
                }
            }
        }
        dimensionPixelSize = typedArray.getDimensionPixelSize(i10, 0);
        i13 = dimensionPixelSize;
        z10 = false;
        if (obj instanceof ConstraintLayout.C0718b) {
            c0718b = (ConstraintLayout.C0718b) obj;
            if (i11 == 0) {
                ((ViewGroup.MarginLayoutParams) c0718b).width = i13;
                c0718b.f3352a0 = z10;
                return;
            } else {
                ((ViewGroup.MarginLayoutParams) c0718b).height = i13;
                c0718b.f3354b0 = z10;
                return;
            }
        }
        if (obj instanceof b) {
            bVar = (b) obj;
            if (i11 == 0) {
                bVar.f3518d = i13;
                bVar.f3539n0 = z10;
                return;
            } else {
                bVar.f3520e = i13;
                bVar.f3541o0 = z10;
                return;
            }
        }
        if (obj instanceof a.C21411a) {
            c21411a = (a.C21411a) obj;
            if (i11 == 0) {
                c21411a.m3631b(23, i13);
                c21411a.m3633d(80, z10);
            } else {
                c21411a.m3631b(21, i13);
                c21411a.m3633d(81, z10);
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public static void m3572J(Object obj, String str, int i10) {
        if (str == null) {
            return;
        }
        int iIndexOf = str.indexOf(61);
        int length = str.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if (MapBundleKey.OfflineMapKey.OFFLINE_RATION.equalsIgnoreCase(strTrim)) {
                if (obj instanceof ConstraintLayout.C0718b) {
                    ConstraintLayout.C0718b c0718b = (ConstraintLayout.C0718b) obj;
                    if (i10 == 0) {
                        ((ViewGroup.MarginLayoutParams) c0718b).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) c0718b).height = 0;
                    }
                    m3573K(c0718b, strTrim2);
                    return;
                }
                if (obj instanceof b) {
                    ((b) obj).f3486A = strTrim2;
                    return;
                } else {
                    if (obj instanceof a.C21411a) {
                        ((a.C21411a) obj).m3632c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f10 = Float.parseFloat(strTrim2);
                    if (obj instanceof ConstraintLayout.C0718b) {
                        ConstraintLayout.C0718b c0718b2 = (ConstraintLayout.C0718b) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) c0718b2).width = 0;
                            c0718b2.f3336L = f10;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) c0718b2).height = 0;
                            c0718b2.f3337M = f10;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar = (b) obj;
                        if (i10 == 0) {
                            bVar.f3518d = 0;
                            bVar.f3508W = f10;
                            return;
                        } else {
                            bVar.f3520e = 0;
                            bVar.f3507V = f10;
                            return;
                        }
                    }
                    if (obj instanceof a.C21411a) {
                        a.C21411a c21411a = (a.C21411a) obj;
                        if (i10 == 0) {
                            c21411a.m3631b(23, 0);
                            c21411a.m3630a(39, f10);
                            return;
                        } else {
                            c21411a.m3631b(21, 0);
                            c21411a.m3630a(40, f10);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(LlmConfig.TEMPERATURE_MIN, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ConstraintLayout.C0718b) {
                        ConstraintLayout.C0718b c0718b3 = (ConstraintLayout.C0718b) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) c0718b3).width = 0;
                            c0718b3.f3346V = fMax;
                            c0718b3.f3340P = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) c0718b3).height = 0;
                            c0718b3.f3347W = fMax;
                            c0718b3.f3341Q = 2;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar2 = (b) obj;
                        if (i10 == 0) {
                            bVar2.f3518d = 0;
                            bVar2.f3523f0 = fMax;
                            bVar2.f3511Z = 2;
                            return;
                        } else {
                            bVar2.f3520e = 0;
                            bVar2.f3525g0 = fMax;
                            bVar2.f3513a0 = 2;
                            return;
                        }
                    }
                    if (obj instanceof a.C21411a) {
                        a.C21411a c21411a2 = (a.C21411a) obj;
                        if (i10 == 0) {
                            c21411a2.m3631b(23, 0);
                            c21411a2.m3631b(54, 2);
                        } else {
                            c21411a2.m3631b(21, 0);
                            c21411a2.m3631b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m3573K(ConstraintLayout.C0718b c0718b, String str) {
        float fAbs = Float.NaN;
        int i10 = -1;
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i11 = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    i10 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i10 = 1;
                }
                i11 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i11);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i11, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f10 = Float.parseFloat(strSubstring3);
                        float f11 = Float.parseFloat(strSubstring4);
                        if (f10 > LlmConfig.TEMPERATURE_MIN && f11 > LlmConfig.TEMPERATURE_MIN) {
                            fAbs = i10 == 1 ? Math.abs(f11 / f10) : Math.abs(f10 / f11);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        c0718b.f3333I = str;
        c0718b.f3334J = fAbs;
        c0718b.f3335K = i10;
    }

    /* JADX INFO: renamed from: M */
    public static void m3574M(a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        a.C21411a c21411a = new a.C21411a();
        aVar.f3472h = c21411a;
        aVar.f3468d.f3556a = false;
        aVar.f3469e.f3514b = false;
        aVar.f3467c.f3570a = false;
        aVar.f3470f.f3576a = false;
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            switch (f3456k.get(index)) {
                case 2:
                    c21411a.m3631b(2, typedArray.getDimensionPixelSize(index, aVar.f3469e.f3496K));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case 35:
                case 36:
                case 61:
                case PoiResult.Contents.GROUP_TYPE_FIELD_NUMBER /* 88 */:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f3455j.get(index));
                    break;
                case 5:
                    c21411a.m3632c(5, typedArray.getString(index));
                    break;
                case 6:
                    c21411a.m3631b(6, typedArray.getDimensionPixelOffset(index, aVar.f3469e.f3490E));
                    break;
                case 7:
                    c21411a.m3631b(7, typedArray.getDimensionPixelOffset(index, aVar.f3469e.f3491F));
                    break;
                case 8:
                    c21411a.m3631b(8, typedArray.getDimensionPixelSize(index, aVar.f3469e.f3497L));
                    break;
                case 11:
                    c21411a.m3631b(11, typedArray.getDimensionPixelSize(index, aVar.f3469e.f3503R));
                    break;
                case 12:
                    c21411a.m3631b(12, typedArray.getDimensionPixelSize(index, aVar.f3469e.f3504S));
                    break;
                case 13:
                    c21411a.m3631b(13, typedArray.getDimensionPixelSize(index, aVar.f3469e.f3500O));
                    break;
                case 14:
                    c21411a.m3631b(14, typedArray.getDimensionPixelSize(index, aVar.f3469e.f3502Q));
                    break;
                case 15:
                    c21411a.m3631b(15, typedArray.getDimensionPixelSize(index, aVar.f3469e.f3505T));
                    break;
                case 16:
                    c21411a.m3631b(16, typedArray.getDimensionPixelSize(index, aVar.f3469e.f3501P));
                    break;
                case 17:
                    c21411a.m3631b(17, typedArray.getDimensionPixelOffset(index, aVar.f3469e.f3522f));
                    break;
                case 18:
                    c21411a.m3631b(18, typedArray.getDimensionPixelOffset(index, aVar.f3469e.f3524g));
                    break;
                case 19:
                    c21411a.m3630a(19, typedArray.getFloat(index, aVar.f3469e.f3526h));
                    break;
                case 20:
                    c21411a.m3630a(20, typedArray.getFloat(index, aVar.f3469e.f3553y));
                    break;
                case 21:
                    c21411a.m3631b(21, typedArray.getLayoutDimension(index, aVar.f3469e.f3520e));
                    break;
                case 22:
                    c21411a.m3631b(22, f3454i[typedArray.getInt(index, aVar.f3467c.f3571b)]);
                    break;
                case 23:
                    c21411a.m3631b(23, typedArray.getLayoutDimension(index, aVar.f3469e.f3518d));
                    break;
                case 24:
                    c21411a.m3631b(24, typedArray.getDimensionPixelSize(index, aVar.f3469e.f3493H));
                    break;
                case 27:
                    c21411a.m3631b(27, typedArray.getInt(index, aVar.f3469e.f3492G));
                    break;
                case 28:
                    c21411a.m3631b(28, typedArray.getDimensionPixelSize(index, aVar.f3469e.f3494I));
                    break;
                case 31:
                    c21411a.m3631b(31, typedArray.getDimensionPixelSize(index, aVar.f3469e.f3498M));
                    break;
                case 34:
                    c21411a.m3631b(34, typedArray.getDimensionPixelSize(index, aVar.f3469e.f3495J));
                    break;
                case 37:
                    c21411a.m3630a(37, typedArray.getFloat(index, aVar.f3469e.f3554z));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, aVar.f3465a);
                    aVar.f3465a = resourceId;
                    c21411a.m3631b(38, resourceId);
                    break;
                case 39:
                    c21411a.m3630a(39, typedArray.getFloat(index, aVar.f3469e.f3508W));
                    break;
                case 40:
                    c21411a.m3630a(40, typedArray.getFloat(index, aVar.f3469e.f3507V));
                    break;
                case 41:
                    c21411a.m3631b(41, typedArray.getInt(index, aVar.f3469e.f3509X));
                    break;
                case 42:
                    c21411a.m3631b(42, typedArray.getInt(index, aVar.f3469e.f3510Y));
                    break;
                case 43:
                    c21411a.m3630a(43, typedArray.getFloat(index, aVar.f3467c.f3573d));
                    break;
                case 44:
                    c21411a.m3633d(44, true);
                    c21411a.m3630a(44, typedArray.getDimension(index, aVar.f3470f.f3589n));
                    break;
                case 45:
                    c21411a.m3630a(45, typedArray.getFloat(index, aVar.f3470f.f3578c));
                    break;
                case 46:
                    c21411a.m3630a(46, typedArray.getFloat(index, aVar.f3470f.f3579d));
                    break;
                case 47:
                    c21411a.m3630a(47, typedArray.getFloat(index, aVar.f3470f.f3580e));
                    break;
                case 48:
                    c21411a.m3630a(48, typedArray.getFloat(index, aVar.f3470f.f3581f));
                    break;
                case 49:
                    c21411a.m3630a(49, typedArray.getDimension(index, aVar.f3470f.f3582g));
                    break;
                case 50:
                    c21411a.m3630a(50, typedArray.getDimension(index, aVar.f3470f.f3583h));
                    break;
                case 51:
                    c21411a.m3630a(51, typedArray.getDimension(index, aVar.f3470f.f3585j));
                    break;
                case 52:
                    c21411a.m3630a(52, typedArray.getDimension(index, aVar.f3470f.f3586k));
                    break;
                case 53:
                    c21411a.m3630a(53, typedArray.getDimension(index, aVar.f3470f.f3587l));
                    break;
                case 54:
                    c21411a.m3631b(54, typedArray.getInt(index, aVar.f3469e.f3511Z));
                    break;
                case 55:
                    c21411a.m3631b(55, typedArray.getInt(index, aVar.f3469e.f3513a0));
                    break;
                case 56:
                    c21411a.m3631b(56, typedArray.getDimensionPixelSize(index, aVar.f3469e.f3515b0));
                    break;
                case 57:
                    c21411a.m3631b(57, typedArray.getDimensionPixelSize(index, aVar.f3469e.f3517c0));
                    break;
                case 58:
                    c21411a.m3631b(58, typedArray.getDimensionPixelSize(index, aVar.f3469e.f3519d0));
                    break;
                case 59:
                    c21411a.m3631b(59, typedArray.getDimensionPixelSize(index, aVar.f3469e.f3521e0));
                    break;
                case 60:
                    c21411a.m3630a(60, typedArray.getFloat(index, aVar.f3470f.f3577b));
                    break;
                case 62:
                    c21411a.m3631b(62, typedArray.getDimensionPixelSize(index, aVar.f3469e.f3488C));
                    break;
                case 63:
                    c21411a.m3630a(63, typedArray.getFloat(index, aVar.f3469e.f3489D));
                    break;
                case 64:
                    c21411a.m3631b(64, m3570G(typedArray, index, aVar.f3468d.f3557b));
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        c21411a.m3632c(65, typedArray.getString(index));
                    } else {
                        c21411a.m3632c(65, C2086c.f9582c[typedArray.getInteger(index, 0)]);
                    }
                    break;
                case 66:
                    c21411a.m3631b(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    c21411a.m3630a(67, typedArray.getFloat(index, aVar.f3468d.f3564i));
                    break;
                case 68:
                    c21411a.m3630a(68, typedArray.getFloat(index, aVar.f3467c.f3574e));
                    break;
                case 69:
                    c21411a.m3630a(69, typedArray.getFloat(index, 1.0f));
                    break;
                case 70:
                    c21411a.m3630a(70, typedArray.getFloat(index, 1.0f));
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER /* 72 */:
                    c21411a.m3631b(72, typedArray.getInt(index, aVar.f3469e.f3527h0));
                    break;
                case PoiResult.Contents.HEAD_RESULT_MSG_FIELD_NUMBER /* 73 */:
                    c21411a.m3631b(73, typedArray.getDimensionPixelSize(index, aVar.f3469e.f3529i0));
                    break;
                case PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER /* 74 */:
                    c21411a.m3632c(74, typedArray.getString(index));
                    break;
                case PoiResult.Contents.BAR_BUTTON_FIELD_NUMBER /* 75 */:
                    c21411a.m3633d(75, typedArray.getBoolean(index, aVar.f3469e.f3543p0));
                    break;
                case PoiResult.Contents.TRAVEL_BUTTON_FIELD_NUMBER /* 76 */:
                    c21411a.m3631b(76, typedArray.getInt(index, aVar.f3468d.f3560e));
                    break;
                case PoiResult.Contents.CARD_TYPE_FIELD_NUMBER /* 77 */:
                    c21411a.m3632c(77, typedArray.getString(index));
                    break;
                case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
                    c21411a.m3631b(78, typedArray.getInt(index, aVar.f3467c.f3572c));
                    break;
                case PoiResult.Contents.FOUR_STATE_SWITCH_FIELD_NUMBER /* 79 */:
                    c21411a.m3630a(79, typedArray.getFloat(index, aVar.f3468d.f3562g));
                    break;
                case PoiResult.Contents.ADS_DATA_FIELD_NUMBER /* 80 */:
                    c21411a.m3633d(80, typedArray.getBoolean(index, aVar.f3469e.f3539n0));
                    break;
                case 81:
                    c21411a.m3633d(81, typedArray.getBoolean(index, aVar.f3469e.f3541o0));
                    break;
                case PoiResult.Contents.FAV_NUM_FIELD_NUMBER /* 82 */:
                    c21411a.m3631b(82, typedArray.getInteger(index, aVar.f3468d.f3558c));
                    break;
                case 83:
                    c21411a.m3631b(83, m3570G(typedArray, index, aVar.f3470f.f3584i));
                    break;
                case PoiResult.Contents.FAV_BUBBLE_FIELD_NUMBER /* 84 */:
                    c21411a.m3631b(84, typedArray.getInteger(index, aVar.f3468d.f3566k));
                    break;
                case PoiResult.Contents.GUILD_BUTTON_FIELD_NUMBER /* 85 */:
                    c21411a.m3630a(85, typedArray.getFloat(index, aVar.f3468d.f3565j));
                    break;
                case PoiResult.Contents.BOUND_FIELD_NUMBER /* 86 */:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        aVar.f3468d.f3569n = typedArray.getResourceId(index, -1);
                        c21411a.m3631b(89, aVar.f3468d.f3569n);
                        c cVar = aVar.f3468d;
                        if (cVar.f3569n != -1) {
                            cVar.f3568m = -2;
                            c21411a.m3631b(88, -2);
                        }
                    } else {
                        c cVar2 = aVar.f3468d;
                        if (i11 == 3) {
                            cVar2.f3567l = typedArray.getString(index);
                            c21411a.m3632c(90, aVar.f3468d.f3567l);
                            int iIndexOf = aVar.f3468d.f3567l.indexOf(WatchConstant.FAT_FS_ROOT);
                            c cVar3 = aVar.f3468d;
                            if (iIndexOf > 0) {
                                cVar3.f3569n = typedArray.getResourceId(index, -1);
                                c21411a.m3631b(89, aVar.f3468d.f3569n);
                                aVar.f3468d.f3568m = -2;
                                c21411a.m3631b(88, -2);
                            } else {
                                cVar3.f3568m = -1;
                                c21411a.m3631b(88, -1);
                            }
                        } else {
                            cVar2.f3568m = typedArray.getInteger(index, cVar2.f3569n);
                            c21411a.m3631b(88, aVar.f3468d.f3568m);
                        }
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f3455j.get(index));
                    break;
                case 93:
                    c21411a.m3631b(93, typedArray.getDimensionPixelSize(index, aVar.f3469e.f3499N));
                    break;
                case 94:
                    c21411a.m3631b(94, typedArray.getDimensionPixelSize(index, aVar.f3469e.f3506U));
                    break;
                case 95:
                    m3571I(c21411a, typedArray, index, 0);
                    break;
                case 96:
                    m3571I(c21411a, typedArray, index, 1);
                    break;
                case ExitType.UNEXP_FOREGROUND_CRASH /* 97 */:
                    c21411a.m3631b(97, typedArray.getInt(index, aVar.f3469e.f3545q0));
                    break;
                case ExitType.UNEXP_BACKGROUND_CRASH /* 98 */:
                    if (MotionLayout.f3035Z0) {
                        int resourceId2 = typedArray.getResourceId(index, aVar.f3465a);
                        aVar.f3465a = resourceId2;
                        if (resourceId2 == -1) {
                            aVar.f3466b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        aVar.f3466b = typedArray.getString(index);
                    } else {
                        aVar.f3465a = typedArray.getResourceId(index, aVar.f3465a);
                    }
                    break;
                case RGLaneInfoModel.DEFAULT_ERROR_ID /* 99 */:
                    c21411a.m3633d(99, typedArray.getBoolean(index, aVar.f3469e.f3528i));
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public static void m3575P(a aVar, int i10, float f10) {
        if (i10 == 19) {
            aVar.f3469e.f3526h = f10;
            return;
        }
        if (i10 == 20) {
            aVar.f3469e.f3553y = f10;
            return;
        }
        if (i10 == 37) {
            aVar.f3469e.f3554z = f10;
            return;
        }
        if (i10 == 60) {
            aVar.f3470f.f3577b = f10;
            return;
        }
        if (i10 == 63) {
            aVar.f3469e.f3489D = f10;
            return;
        }
        if (i10 == 79) {
            aVar.f3468d.f3562g = f10;
            return;
        }
        if (i10 == 85) {
            aVar.f3468d.f3565j = f10;
            return;
        }
        if (i10 != 87) {
            if (i10 == 39) {
                aVar.f3469e.f3508W = f10;
                return;
            }
            if (i10 == 40) {
                aVar.f3469e.f3507V = f10;
                return;
            }
            switch (i10) {
                case 43:
                    aVar.f3467c.f3573d = f10;
                    break;
                case 44:
                    e eVar = aVar.f3470f;
                    eVar.f3589n = f10;
                    eVar.f3588m = true;
                    break;
                case 45:
                    aVar.f3470f.f3578c = f10;
                    break;
                case 46:
                    aVar.f3470f.f3579d = f10;
                    break;
                case 47:
                    aVar.f3470f.f3580e = f10;
                    break;
                case 48:
                    aVar.f3470f.f3581f = f10;
                    break;
                case 49:
                    aVar.f3470f.f3582g = f10;
                    break;
                case 50:
                    aVar.f3470f.f3583h = f10;
                    break;
                case 51:
                    aVar.f3470f.f3585j = f10;
                    break;
                case 52:
                    aVar.f3470f.f3586k = f10;
                    break;
                case 53:
                    aVar.f3470f.f3587l = f10;
                    break;
                default:
                    switch (i10) {
                        case 67:
                            aVar.f3468d.f3564i = f10;
                            break;
                        case 68:
                            aVar.f3467c.f3574e = f10;
                            break;
                        case 69:
                            aVar.f3469e.f3523f0 = f10;
                            break;
                        case 70:
                            aVar.f3469e.f3525g0 = f10;
                            break;
                        default:
                            Log.w("ConstraintSet", "Unknown attribute 0x");
                            break;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    public static void m3576Q(a aVar, int i10, int i11) {
        if (i10 == 6) {
            aVar.f3469e.f3490E = i11;
            return;
        }
        if (i10 == 7) {
            aVar.f3469e.f3491F = i11;
            return;
        }
        if (i10 == 8) {
            aVar.f3469e.f3497L = i11;
            return;
        }
        if (i10 == 27) {
            aVar.f3469e.f3492G = i11;
            return;
        }
        if (i10 == 28) {
            aVar.f3469e.f3494I = i11;
            return;
        }
        if (i10 == 41) {
            aVar.f3469e.f3509X = i11;
            return;
        }
        if (i10 == 42) {
            aVar.f3469e.f3510Y = i11;
            return;
        }
        if (i10 == 61) {
            aVar.f3469e.f3487B = i11;
            return;
        }
        if (i10 == 62) {
            aVar.f3469e.f3488C = i11;
            return;
        }
        if (i10 == 72) {
            aVar.f3469e.f3527h0 = i11;
            return;
        }
        if (i10 == 73) {
            aVar.f3469e.f3529i0 = i11;
            return;
        }
        switch (i10) {
            case 2:
                aVar.f3469e.f3496K = i11;
                break;
            case 11:
                aVar.f3469e.f3503R = i11;
                break;
            case 12:
                aVar.f3469e.f3504S = i11;
                break;
            case 13:
                aVar.f3469e.f3500O = i11;
                break;
            case 14:
                aVar.f3469e.f3502Q = i11;
                break;
            case 15:
                aVar.f3469e.f3505T = i11;
                break;
            case 16:
                aVar.f3469e.f3501P = i11;
                break;
            case 17:
                aVar.f3469e.f3522f = i11;
                break;
            case 18:
                aVar.f3469e.f3524g = i11;
                break;
            case 31:
                aVar.f3469e.f3498M = i11;
                break;
            case 34:
                aVar.f3469e.f3495J = i11;
                break;
            case 38:
                aVar.f3465a = i11;
                break;
            case 64:
                aVar.f3468d.f3557b = i11;
                break;
            case 66:
                aVar.f3468d.f3561f = i11;
                break;
            case PoiResult.Contents.TRAVEL_BUTTON_FIELD_NUMBER /* 76 */:
                aVar.f3468d.f3560e = i11;
                break;
            case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
                aVar.f3467c.f3572c = i11;
                break;
            case 93:
                aVar.f3469e.f3499N = i11;
                break;
            case 94:
                aVar.f3469e.f3506U = i11;
                break;
            case ExitType.UNEXP_FOREGROUND_CRASH /* 97 */:
                aVar.f3469e.f3545q0 = i11;
                break;
            default:
                switch (i10) {
                    case 21:
                        aVar.f3469e.f3520e = i11;
                        break;
                    case 22:
                        aVar.f3467c.f3571b = i11;
                        break;
                    case 23:
                        aVar.f3469e.f3518d = i11;
                        break;
                    case 24:
                        aVar.f3469e.f3493H = i11;
                        break;
                    default:
                        switch (i10) {
                            case 54:
                                aVar.f3469e.f3511Z = i11;
                                break;
                            case 55:
                                aVar.f3469e.f3513a0 = i11;
                                break;
                            case 56:
                                aVar.f3469e.f3515b0 = i11;
                                break;
                            case 57:
                                aVar.f3469e.f3517c0 = i11;
                                break;
                            case 58:
                                aVar.f3469e.f3519d0 = i11;
                                break;
                            case 59:
                                aVar.f3469e.f3521e0 = i11;
                                break;
                            default:
                                switch (i10) {
                                    case PoiResult.Contents.FAV_NUM_FIELD_NUMBER /* 82 */:
                                        aVar.f3468d.f3558c = i11;
                                        break;
                                    case 83:
                                        aVar.f3470f.f3584i = i11;
                                        break;
                                    case PoiResult.Contents.FAV_BUBBLE_FIELD_NUMBER /* 84 */:
                                        aVar.f3468d.f3566k = i11;
                                        break;
                                    default:
                                        switch (i10) {
                                            case 87:
                                                break;
                                            case PoiResult.Contents.GROUP_TYPE_FIELD_NUMBER /* 88 */:
                                                aVar.f3468d.f3568m = i11;
                                                break;
                                            case 89:
                                                aVar.f3468d.f3569n = i11;
                                                break;
                                            default:
                                                Log.w("ConstraintSet", "Unknown attribute 0x");
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: R */
    public static void m3577R(a aVar, int i10, String str) {
        if (i10 == 5) {
            aVar.f3469e.f3486A = str;
            return;
        }
        if (i10 == 65) {
            aVar.f3468d.f3559d = str;
            return;
        }
        if (i10 == 74) {
            b bVar = aVar.f3469e;
            bVar.f3535l0 = str;
            bVar.f3533k0 = null;
        } else if (i10 == 77) {
            aVar.f3469e.f3537m0 = str;
        } else if (i10 != 87) {
            if (i10 != 90) {
                Log.w("ConstraintSet", "Unknown attribute 0x");
            } else {
                aVar.f3468d.f3567l = str;
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public static void m3578S(a aVar, int i10, boolean z10) {
        if (i10 == 44) {
            aVar.f3470f.f3588m = z10;
            return;
        }
        if (i10 == 75) {
            aVar.f3469e.f3543p0 = z10;
            return;
        }
        if (i10 != 87) {
            if (i10 == 80) {
                aVar.f3469e.f3539n0 = z10;
            } else if (i10 != 81) {
                Log.w("ConstraintSet", "Unknown attribute 0x");
            } else {
                aVar.f3469e.f3541o0 = z10;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static a m3585m(Context context, XmlPullParser xmlPullParser) {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSetAsAttributeSet, R$styleable.ConstraintOverride);
        m3574M(aVar, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    /* JADX INFO: renamed from: A */
    public String[] m3586A() {
        String[] strArr = this.f3460d;
        return (String[]) Arrays.copyOf(strArr, strArr.length);
    }

    /* JADX INFO: renamed from: B */
    public int m3587B(int i10) {
        return m3616v(i10).f3467c.f3571b;
    }

    /* JADX INFO: renamed from: C */
    public int m3588C(int i10) {
        return m3616v(i10).f3467c.f3572c;
    }

    /* JADX INFO: renamed from: D */
    public int m3589D(int i10) {
        return m3616v(i10).f3469e.f3518d;
    }

    /* JADX INFO: renamed from: E */
    public void m3590E(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    a aVarM3615u = m3615u(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarM3615u.f3469e.f3512a = true;
                    }
                    this.f3464h.put(Integer.valueOf(aVarM3615u.f3465a), aVarM3615u);
                }
            }
        } catch (IOException e10) {
            Log.e("ConstraintSet", "Error parsing resource: " + i10, e10);
        } catch (XmlPullParserException e11) {
            Log.e("ConstraintSet", "Error parsing resource: " + i10, e11);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: F */
    public void m3591F(Context context, XmlPullParser xmlPullParser) {
        try {
            int eventType = xmlPullParser.getEventType();
            a aVarM3615u = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlPullParser.getName();
                } else if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case -2025855158:
                            if (!name.equals("Layout")) {
                                continue;
                            } else {
                                if (aVarM3615u == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarM3615u.f3469e.m3636b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1984451626:
                            if (!name.equals("Motion")) {
                                continue;
                            } else {
                                if (aVarM3615u == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarM3615u.f3468d.m3638b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1962203927:
                            if (!name.equals("ConstraintOverride")) {
                                continue;
                            } else {
                                aVarM3615u = m3615u(context, Xml.asAttributeSet(xmlPullParser), true);
                            }
                            break;
                        case -1269513683:
                            if (!name.equals("PropertySet")) {
                                continue;
                            } else {
                                if (aVarM3615u == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarM3615u.f3467c.m3640b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1238332596:
                            if (!name.equals("Transform")) {
                                continue;
                            } else {
                                if (aVarM3615u == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarM3615u.f3470f.m3642b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -71750448:
                            if (!name.equals("Guideline")) {
                                continue;
                            } else {
                                aVarM3615u = m3615u(context, Xml.asAttributeSet(xmlPullParser), false);
                                b bVar = aVarM3615u.f3469e;
                                bVar.f3512a = true;
                                bVar.f3514b = true;
                            }
                            break;
                        case 366511058:
                            if (!name.equals("CustomMethod")) {
                                continue;
                            }
                            break;
                        case 1331510167:
                            if (!name.equals("Barrier")) {
                                continue;
                            } else {
                                aVarM3615u = m3615u(context, Xml.asAttributeSet(xmlPullParser), false);
                                aVarM3615u.f3469e.f3531j0 = 1;
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                continue;
                            }
                            break;
                        case 1803088381:
                            if (!name.equals("Constraint")) {
                                continue;
                            } else {
                                aVarM3615u = m3615u(context, Xml.asAttributeSet(xmlPullParser), false);
                            }
                            break;
                        default:
                            continue;
                    }
                    if (aVarM3615u == null) {
                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                    }
                    C0721a.m3538i(context, xmlPullParser, aVarM3615u.f3471g);
                } else if (eventType == 3) {
                    String lowerCase = xmlPullParser.getName().toLowerCase(Locale.ROOT);
                    switch (lowerCase.hashCode()) {
                        case -2075718416:
                            if (!lowerCase.equals("guideline")) {
                                break;
                            }
                            break;
                        case -190376483:
                            if (!lowerCase.equals("constraint")) {
                            }
                            break;
                        case 426575017:
                            if (!lowerCase.equals("constraintoverride")) {
                            }
                            break;
                        case 2146106725:
                            if (!lowerCase.equals("constraintset")) {
                                continue;
                            } else {
                                return;
                            }
                            break;
                        default:
                            continue;
                    }
                    this.f3464h.put(Integer.valueOf(aVarM3615u.f3465a), aVarM3615u);
                    aVarM3615u = null;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e10) {
            Log.e("ConstraintSet", "Error parsing XML resource", e10);
        } catch (XmlPullParserException e11) {
            Log.e("ConstraintSet", "Error parsing XML resource", e11);
        }
    }

    /* JADX INFO: renamed from: H */
    public boolean m3592H(String... strArr) {
        for (String str : strArr) {
            for (String str2 : this.f3460d) {
                if (str2.equals(str)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: L */
    public final void m3593L(a aVar, TypedArray typedArray, boolean z10) {
        if (z10) {
            m3574M(aVar, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            if (index != R$styleable.Constraint_android_id && R$styleable.Constraint_android_layout_marginStart != index && R$styleable.Constraint_android_layout_marginEnd != index) {
                aVar.f3468d.f3556a = true;
                aVar.f3469e.f3514b = true;
                aVar.f3467c.f3570a = true;
                aVar.f3470f.f3576a = true;
            }
            switch (f3455j.get(index)) {
                case 1:
                    b bVar = aVar.f3469e;
                    bVar.f3546r = m3570G(typedArray, index, bVar.f3546r);
                    break;
                case 2:
                    b bVar2 = aVar.f3469e;
                    bVar2.f3496K = typedArray.getDimensionPixelSize(index, bVar2.f3496K);
                    break;
                case 3:
                    b bVar3 = aVar.f3469e;
                    bVar3.f3544q = m3570G(typedArray, index, bVar3.f3544q);
                    break;
                case 4:
                    b bVar4 = aVar.f3469e;
                    bVar4.f3542p = m3570G(typedArray, index, bVar4.f3542p);
                    break;
                case 5:
                    aVar.f3469e.f3486A = typedArray.getString(index);
                    break;
                case 6:
                    b bVar5 = aVar.f3469e;
                    bVar5.f3490E = typedArray.getDimensionPixelOffset(index, bVar5.f3490E);
                    break;
                case 7:
                    b bVar6 = aVar.f3469e;
                    bVar6.f3491F = typedArray.getDimensionPixelOffset(index, bVar6.f3491F);
                    break;
                case 8:
                    b bVar7 = aVar.f3469e;
                    bVar7.f3497L = typedArray.getDimensionPixelSize(index, bVar7.f3497L);
                    break;
                case 9:
                    b bVar8 = aVar.f3469e;
                    bVar8.f3552x = m3570G(typedArray, index, bVar8.f3552x);
                    break;
                case 10:
                    b bVar9 = aVar.f3469e;
                    bVar9.f3551w = m3570G(typedArray, index, bVar9.f3551w);
                    break;
                case 11:
                    b bVar10 = aVar.f3469e;
                    bVar10.f3503R = typedArray.getDimensionPixelSize(index, bVar10.f3503R);
                    break;
                case 12:
                    b bVar11 = aVar.f3469e;
                    bVar11.f3504S = typedArray.getDimensionPixelSize(index, bVar11.f3504S);
                    break;
                case 13:
                    b bVar12 = aVar.f3469e;
                    bVar12.f3500O = typedArray.getDimensionPixelSize(index, bVar12.f3500O);
                    break;
                case 14:
                    b bVar13 = aVar.f3469e;
                    bVar13.f3502Q = typedArray.getDimensionPixelSize(index, bVar13.f3502Q);
                    break;
                case 15:
                    b bVar14 = aVar.f3469e;
                    bVar14.f3505T = typedArray.getDimensionPixelSize(index, bVar14.f3505T);
                    break;
                case 16:
                    b bVar15 = aVar.f3469e;
                    bVar15.f3501P = typedArray.getDimensionPixelSize(index, bVar15.f3501P);
                    break;
                case 17:
                    b bVar16 = aVar.f3469e;
                    bVar16.f3522f = typedArray.getDimensionPixelOffset(index, bVar16.f3522f);
                    break;
                case 18:
                    b bVar17 = aVar.f3469e;
                    bVar17.f3524g = typedArray.getDimensionPixelOffset(index, bVar17.f3524g);
                    break;
                case 19:
                    b bVar18 = aVar.f3469e;
                    bVar18.f3526h = typedArray.getFloat(index, bVar18.f3526h);
                    break;
                case 20:
                    b bVar19 = aVar.f3469e;
                    bVar19.f3553y = typedArray.getFloat(index, bVar19.f3553y);
                    break;
                case 21:
                    b bVar20 = aVar.f3469e;
                    bVar20.f3520e = typedArray.getLayoutDimension(index, bVar20.f3520e);
                    break;
                case 22:
                    d dVar = aVar.f3467c;
                    dVar.f3571b = typedArray.getInt(index, dVar.f3571b);
                    d dVar2 = aVar.f3467c;
                    dVar2.f3571b = f3454i[dVar2.f3571b];
                    break;
                case 23:
                    b bVar21 = aVar.f3469e;
                    bVar21.f3518d = typedArray.getLayoutDimension(index, bVar21.f3518d);
                    break;
                case 24:
                    b bVar22 = aVar.f3469e;
                    bVar22.f3493H = typedArray.getDimensionPixelSize(index, bVar22.f3493H);
                    break;
                case 25:
                    b bVar23 = aVar.f3469e;
                    bVar23.f3530j = m3570G(typedArray, index, bVar23.f3530j);
                    break;
                case 26:
                    b bVar24 = aVar.f3469e;
                    bVar24.f3532k = m3570G(typedArray, index, bVar24.f3532k);
                    break;
                case 27:
                    b bVar25 = aVar.f3469e;
                    bVar25.f3492G = typedArray.getInt(index, bVar25.f3492G);
                    break;
                case 28:
                    b bVar26 = aVar.f3469e;
                    bVar26.f3494I = typedArray.getDimensionPixelSize(index, bVar26.f3494I);
                    break;
                case 29:
                    b bVar27 = aVar.f3469e;
                    bVar27.f3534l = m3570G(typedArray, index, bVar27.f3534l);
                    break;
                case 30:
                    b bVar28 = aVar.f3469e;
                    bVar28.f3536m = m3570G(typedArray, index, bVar28.f3536m);
                    break;
                case 31:
                    b bVar29 = aVar.f3469e;
                    bVar29.f3498M = typedArray.getDimensionPixelSize(index, bVar29.f3498M);
                    break;
                case 32:
                    b bVar30 = aVar.f3469e;
                    bVar30.f3549u = m3570G(typedArray, index, bVar30.f3549u);
                    break;
                case 33:
                    b bVar31 = aVar.f3469e;
                    bVar31.f3550v = m3570G(typedArray, index, bVar31.f3550v);
                    break;
                case 34:
                    b bVar32 = aVar.f3469e;
                    bVar32.f3495J = typedArray.getDimensionPixelSize(index, bVar32.f3495J);
                    break;
                case 35:
                    b bVar33 = aVar.f3469e;
                    bVar33.f3540o = m3570G(typedArray, index, bVar33.f3540o);
                    break;
                case 36:
                    b bVar34 = aVar.f3469e;
                    bVar34.f3538n = m3570G(typedArray, index, bVar34.f3538n);
                    break;
                case 37:
                    b bVar35 = aVar.f3469e;
                    bVar35.f3554z = typedArray.getFloat(index, bVar35.f3554z);
                    break;
                case 38:
                    aVar.f3465a = typedArray.getResourceId(index, aVar.f3465a);
                    break;
                case 39:
                    b bVar36 = aVar.f3469e;
                    bVar36.f3508W = typedArray.getFloat(index, bVar36.f3508W);
                    break;
                case 40:
                    b bVar37 = aVar.f3469e;
                    bVar37.f3507V = typedArray.getFloat(index, bVar37.f3507V);
                    break;
                case 41:
                    b bVar38 = aVar.f3469e;
                    bVar38.f3509X = typedArray.getInt(index, bVar38.f3509X);
                    break;
                case 42:
                    b bVar39 = aVar.f3469e;
                    bVar39.f3510Y = typedArray.getInt(index, bVar39.f3510Y);
                    break;
                case 43:
                    d dVar3 = aVar.f3467c;
                    dVar3.f3573d = typedArray.getFloat(index, dVar3.f3573d);
                    break;
                case 44:
                    e eVar = aVar.f3470f;
                    eVar.f3588m = true;
                    eVar.f3589n = typedArray.getDimension(index, eVar.f3589n);
                    break;
                case 45:
                    e eVar2 = aVar.f3470f;
                    eVar2.f3578c = typedArray.getFloat(index, eVar2.f3578c);
                    break;
                case 46:
                    e eVar3 = aVar.f3470f;
                    eVar3.f3579d = typedArray.getFloat(index, eVar3.f3579d);
                    break;
                case 47:
                    e eVar4 = aVar.f3470f;
                    eVar4.f3580e = typedArray.getFloat(index, eVar4.f3580e);
                    break;
                case 48:
                    e eVar5 = aVar.f3470f;
                    eVar5.f3581f = typedArray.getFloat(index, eVar5.f3581f);
                    break;
                case 49:
                    e eVar6 = aVar.f3470f;
                    eVar6.f3582g = typedArray.getDimension(index, eVar6.f3582g);
                    break;
                case 50:
                    e eVar7 = aVar.f3470f;
                    eVar7.f3583h = typedArray.getDimension(index, eVar7.f3583h);
                    break;
                case 51:
                    e eVar8 = aVar.f3470f;
                    eVar8.f3585j = typedArray.getDimension(index, eVar8.f3585j);
                    break;
                case 52:
                    e eVar9 = aVar.f3470f;
                    eVar9.f3586k = typedArray.getDimension(index, eVar9.f3586k);
                    break;
                case 53:
                    e eVar10 = aVar.f3470f;
                    eVar10.f3587l = typedArray.getDimension(index, eVar10.f3587l);
                    break;
                case 54:
                    b bVar40 = aVar.f3469e;
                    bVar40.f3511Z = typedArray.getInt(index, bVar40.f3511Z);
                    break;
                case 55:
                    b bVar41 = aVar.f3469e;
                    bVar41.f3513a0 = typedArray.getInt(index, bVar41.f3513a0);
                    break;
                case 56:
                    b bVar42 = aVar.f3469e;
                    bVar42.f3515b0 = typedArray.getDimensionPixelSize(index, bVar42.f3515b0);
                    break;
                case 57:
                    b bVar43 = aVar.f3469e;
                    bVar43.f3517c0 = typedArray.getDimensionPixelSize(index, bVar43.f3517c0);
                    break;
                case 58:
                    b bVar44 = aVar.f3469e;
                    bVar44.f3519d0 = typedArray.getDimensionPixelSize(index, bVar44.f3519d0);
                    break;
                case 59:
                    b bVar45 = aVar.f3469e;
                    bVar45.f3521e0 = typedArray.getDimensionPixelSize(index, bVar45.f3521e0);
                    break;
                case 60:
                    e eVar11 = aVar.f3470f;
                    eVar11.f3577b = typedArray.getFloat(index, eVar11.f3577b);
                    break;
                case 61:
                    b bVar46 = aVar.f3469e;
                    bVar46.f3487B = m3570G(typedArray, index, bVar46.f3487B);
                    break;
                case 62:
                    b bVar47 = aVar.f3469e;
                    bVar47.f3488C = typedArray.getDimensionPixelSize(index, bVar47.f3488C);
                    break;
                case 63:
                    b bVar48 = aVar.f3469e;
                    bVar48.f3489D = typedArray.getFloat(index, bVar48.f3489D);
                    break;
                case 64:
                    c cVar = aVar.f3468d;
                    cVar.f3557b = m3570G(typedArray, index, cVar.f3557b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f3468d.f3559d = typedArray.getString(index);
                    } else {
                        aVar.f3468d.f3559d = C2086c.f9582c[typedArray.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    aVar.f3468d.f3561f = typedArray.getInt(index, 0);
                    break;
                case 67:
                    c cVar2 = aVar.f3468d;
                    cVar2.f3564i = typedArray.getFloat(index, cVar2.f3564i);
                    break;
                case 68:
                    d dVar4 = aVar.f3467c;
                    dVar4.f3574e = typedArray.getFloat(index, dVar4.f3574e);
                    break;
                case 69:
                    aVar.f3469e.f3523f0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    aVar.f3469e.f3525g0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER /* 72 */:
                    b bVar49 = aVar.f3469e;
                    bVar49.f3527h0 = typedArray.getInt(index, bVar49.f3527h0);
                    break;
                case PoiResult.Contents.HEAD_RESULT_MSG_FIELD_NUMBER /* 73 */:
                    b bVar50 = aVar.f3469e;
                    bVar50.f3529i0 = typedArray.getDimensionPixelSize(index, bVar50.f3529i0);
                    break;
                case PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER /* 74 */:
                    aVar.f3469e.f3535l0 = typedArray.getString(index);
                    break;
                case PoiResult.Contents.BAR_BUTTON_FIELD_NUMBER /* 75 */:
                    b bVar51 = aVar.f3469e;
                    bVar51.f3543p0 = typedArray.getBoolean(index, bVar51.f3543p0);
                    break;
                case PoiResult.Contents.TRAVEL_BUTTON_FIELD_NUMBER /* 76 */:
                    c cVar3 = aVar.f3468d;
                    cVar3.f3560e = typedArray.getInt(index, cVar3.f3560e);
                    break;
                case PoiResult.Contents.CARD_TYPE_FIELD_NUMBER /* 77 */:
                    aVar.f3469e.f3537m0 = typedArray.getString(index);
                    break;
                case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
                    d dVar5 = aVar.f3467c;
                    dVar5.f3572c = typedArray.getInt(index, dVar5.f3572c);
                    break;
                case PoiResult.Contents.FOUR_STATE_SWITCH_FIELD_NUMBER /* 79 */:
                    c cVar4 = aVar.f3468d;
                    cVar4.f3562g = typedArray.getFloat(index, cVar4.f3562g);
                    break;
                case PoiResult.Contents.ADS_DATA_FIELD_NUMBER /* 80 */:
                    b bVar52 = aVar.f3469e;
                    bVar52.f3539n0 = typedArray.getBoolean(index, bVar52.f3539n0);
                    break;
                case 81:
                    b bVar53 = aVar.f3469e;
                    bVar53.f3541o0 = typedArray.getBoolean(index, bVar53.f3541o0);
                    break;
                case PoiResult.Contents.FAV_NUM_FIELD_NUMBER /* 82 */:
                    c cVar5 = aVar.f3468d;
                    cVar5.f3558c = typedArray.getInteger(index, cVar5.f3558c);
                    break;
                case 83:
                    e eVar12 = aVar.f3470f;
                    eVar12.f3584i = m3570G(typedArray, index, eVar12.f3584i);
                    break;
                case PoiResult.Contents.FAV_BUBBLE_FIELD_NUMBER /* 84 */:
                    c cVar6 = aVar.f3468d;
                    cVar6.f3566k = typedArray.getInteger(index, cVar6.f3566k);
                    break;
                case PoiResult.Contents.GUILD_BUTTON_FIELD_NUMBER /* 85 */:
                    c cVar7 = aVar.f3468d;
                    cVar7.f3565j = typedArray.getFloat(index, cVar7.f3565j);
                    break;
                case PoiResult.Contents.BOUND_FIELD_NUMBER /* 86 */:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        aVar.f3468d.f3569n = typedArray.getResourceId(index, -1);
                        c cVar8 = aVar.f3468d;
                        if (cVar8.f3569n != -1) {
                            cVar8.f3568m = -2;
                        }
                    } else if (i11 == 3) {
                        aVar.f3468d.f3567l = typedArray.getString(index);
                        int iIndexOf = aVar.f3468d.f3567l.indexOf(WatchConstant.FAT_FS_ROOT);
                        c cVar9 = aVar.f3468d;
                        if (iIndexOf > 0) {
                            cVar9.f3569n = typedArray.getResourceId(index, -1);
                            aVar.f3468d.f3568m = -2;
                        } else {
                            cVar9.f3568m = -1;
                        }
                    } else {
                        c cVar10 = aVar.f3468d;
                        cVar10.f3568m = typedArray.getInteger(index, cVar10.f3569n);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f3455j.get(index));
                    break;
                case PoiResult.Contents.GROUP_TYPE_FIELD_NUMBER /* 88 */:
                case 89:
                case 90:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f3455j.get(index));
                    break;
                case 91:
                    b bVar54 = aVar.f3469e;
                    bVar54.f3547s = m3570G(typedArray, index, bVar54.f3547s);
                    break;
                case 92:
                    b bVar55 = aVar.f3469e;
                    bVar55.f3548t = m3570G(typedArray, index, bVar55.f3548t);
                    break;
                case 93:
                    b bVar56 = aVar.f3469e;
                    bVar56.f3499N = typedArray.getDimensionPixelSize(index, bVar56.f3499N);
                    break;
                case 94:
                    b bVar57 = aVar.f3469e;
                    bVar57.f3506U = typedArray.getDimensionPixelSize(index, bVar57.f3506U);
                    break;
                case 95:
                    m3571I(aVar.f3469e, typedArray, index, 0);
                    break;
                case 96:
                    m3571I(aVar.f3469e, typedArray, index, 1);
                    break;
                case ExitType.UNEXP_FOREGROUND_CRASH /* 97 */:
                    b bVar58 = aVar.f3469e;
                    bVar58.f3545q0 = typedArray.getInt(index, bVar58.f3545q0);
                    break;
            }
        }
        b bVar59 = aVar.f3469e;
        if (bVar59.f3535l0 != null) {
            bVar59.f3533k0 = null;
        }
    }

    /* JADX INFO: renamed from: N */
    public void m3594N(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.C0718b c0718b = (ConstraintLayout.C0718b) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.f3463g && id2 == -1) {
                C3552j.m15396a("All children of ConstraintLayout must have ids to use ConstraintSet");
                return;
            }
            if (!this.f3464h.containsKey(Integer.valueOf(id2))) {
                this.f3464h.put(Integer.valueOf(id2), new a());
            }
            a aVar = this.f3464h.get(Integer.valueOf(id2));
            if (aVar != null) {
                if (!aVar.f3469e.f3514b) {
                    aVar.m3627g(id2, c0718b);
                    if (childAt instanceof AbstractC0722b) {
                        aVar.f3469e.f3533k0 = ((AbstractC0722b) childAt).getReferencedIds();
                        if (childAt instanceof Barrier) {
                            Barrier barrier = (Barrier) childAt;
                            aVar.f3469e.f3543p0 = barrier.getAllowsGoneWidget();
                            aVar.f3469e.f3527h0 = barrier.getType();
                            aVar.f3469e.f3529i0 = barrier.getMargin();
                        }
                    }
                    aVar.f3469e.f3514b = true;
                }
                d dVar = aVar.f3467c;
                if (!dVar.f3570a) {
                    dVar.f3571b = childAt.getVisibility();
                    aVar.f3467c.f3573d = childAt.getAlpha();
                    aVar.f3467c.f3570a = true;
                }
                e eVar = aVar.f3470f;
                if (!eVar.f3576a) {
                    eVar.f3576a = true;
                    eVar.f3577b = childAt.getRotation();
                    aVar.f3470f.f3578c = childAt.getRotationX();
                    aVar.f3470f.f3579d = childAt.getRotationY();
                    aVar.f3470f.f3580e = childAt.getScaleX();
                    aVar.f3470f.f3581f = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (pivotX != 0.0d || pivotY != 0.0d) {
                        e eVar2 = aVar.f3470f;
                        eVar2.f3582g = pivotX;
                        eVar2.f3583h = pivotY;
                    }
                    aVar.f3470f.f3585j = childAt.getTranslationX();
                    aVar.f3470f.f3586k = childAt.getTranslationY();
                    aVar.f3470f.f3587l = childAt.getTranslationZ();
                    e eVar3 = aVar.f3470f;
                    if (eVar3.f3588m) {
                        eVar3.f3589n = childAt.getElevation();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public void m3595O(C0724d c0724d) {
        for (Integer num : c0724d.f3464h.keySet()) {
            num.intValue();
            a aVar = c0724d.f3464h.get(num);
            if (!this.f3464h.containsKey(num)) {
                this.f3464h.put(num, new a());
            }
            a aVar2 = this.f3464h.get(num);
            if (aVar2 != null) {
                b bVar = aVar2.f3469e;
                if (!bVar.f3514b) {
                    bVar.m3635a(aVar.f3469e);
                }
                d dVar = aVar2.f3467c;
                if (!dVar.f3570a) {
                    dVar.m3639a(aVar.f3467c);
                }
                e eVar = aVar2.f3470f;
                if (!eVar.f3576a) {
                    eVar.m3641a(aVar.f3470f);
                }
                c cVar = aVar2.f3468d;
                if (!cVar.f3556a) {
                    cVar.m3637a(aVar.f3468d);
                }
                for (String str : aVar.f3471g.keySet()) {
                    if (!aVar2.f3471g.containsKey(str)) {
                        aVar2.f3471g.put(str, aVar.f3471g.get(str));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: T */
    public void m3596T(boolean z10) {
        this.f3463g = z10;
    }

    /* JADX INFO: renamed from: U */
    public void m3597U(int i10, int i11, int i12) {
        a aVarM3616v = m3616v(i10);
        switch (i11) {
            case 1:
                aVarM3616v.f3469e.f3493H = i12;
                break;
            case 2:
                aVarM3616v.f3469e.f3494I = i12;
                break;
            case 3:
                aVarM3616v.f3469e.f3495J = i12;
                break;
            case 4:
                aVarM3616v.f3469e.f3496K = i12;
                break;
            case 5:
                aVarM3616v.f3469e.f3499N = i12;
                break;
            case 6:
                aVarM3616v.f3469e.f3498M = i12;
                break;
            case 7:
                aVarM3616v.f3469e.f3497L = i12;
                break;
            default:
                C16412h0.m82600a("unknown constraint");
                break;
        }
    }

    /* JADX INFO: renamed from: V */
    public void m3598V(String str) {
        this.f3460d = str.split(SystemInfoUtil.COMMA);
        int i10 = 0;
        while (true) {
            String[] strArr = this.f3460d;
            if (i10 >= strArr.length) {
                return;
            }
            strArr[i10] = strArr[i10].trim();
            i10++;
        }
    }

    /* JADX INFO: renamed from: W */
    public void m3599W(boolean z10) {
        this.f3457a = z10;
    }

    /* JADX INFO: renamed from: X */
    public void m3600X(int i10, float f10) {
        m3616v(i10).f3469e.f3554z = f10;
    }

    /* JADX INFO: renamed from: Y */
    public final String m3601Y(int i10) {
        switch (i10) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    /* JADX INFO: renamed from: g */
    public void m3602g(ConstraintLayout constraintLayout) {
        a aVar;
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id2 = childAt.getId();
            if (!this.f3464h.containsKey(Integer.valueOf(id2))) {
                Log.w("ConstraintSet", "id unknown " + C14087a.m74077d(childAt));
            } else if (this.f3463g && id2 == -1) {
                C3552j.m15396a("All children of ConstraintLayout must have ids to use ConstraintSet");
                return;
            } else if (this.f3464h.containsKey(Integer.valueOf(id2)) && (aVar = this.f3464h.get(Integer.valueOf(id2))) != null) {
                C0721a.m3539j(childAt, aVar.f3471g);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public void m3603h(C0724d c0724d) {
        for (a aVar : c0724d.f3464h.values()) {
            if (aVar.f3472h != null) {
                if (aVar.f3466b == null) {
                    aVar.f3472h.m3634e(m3617w(aVar.f3465a));
                } else {
                    Iterator<Integer> it = this.f3464h.keySet().iterator();
                    while (it.hasNext()) {
                        a aVarM3617w = m3617w(it.next().intValue());
                        String str = aVarM3617w.f3469e.f3537m0;
                        if (str != null && aVar.f3466b.matches(str)) {
                            aVar.f3472h.m3634e(aVarM3617w);
                            aVarM3617w.f3471g.putAll((HashMap) aVar.f3471g.clone());
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void m3604i(ConstraintLayout constraintLayout) {
        m3606k(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    /* JADX INFO: renamed from: j */
    public void m3605j(AbstractC0722b abstractC0722b, C13245e c13245e, ConstraintLayout.C0718b c0718b, SparseArray<C13245e> sparseArray) {
        a aVar;
        int id2 = abstractC0722b.getId();
        if (this.f3464h.containsKey(Integer.valueOf(id2)) && (aVar = this.f3464h.get(Integer.valueOf(id2))) != null && (c13245e instanceof C13250j)) {
            abstractC0722b.mo3268p(aVar, (C13250j) c13245e, c0718b, sparseArray);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m3606k(ConstraintLayout constraintLayout, boolean z10) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f3464h.keySet());
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id2 = childAt.getId();
            if (!this.f3464h.containsKey(Integer.valueOf(id2))) {
                Log.w("ConstraintSet", "id unknown " + C14087a.m74077d(childAt));
            } else {
                if (this.f3463g && id2 == -1) {
                    C3552j.m15396a("All children of ConstraintLayout must have ids to use ConstraintSet");
                    return;
                }
                if (id2 != -1) {
                    if (this.f3464h.containsKey(Integer.valueOf(id2))) {
                        hashSet.remove(Integer.valueOf(id2));
                        a aVar = this.f3464h.get(Integer.valueOf(id2));
                        if (aVar != null) {
                            if (childAt instanceof Barrier) {
                                aVar.f3469e.f3531j0 = 1;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id2);
                                barrier.setType(aVar.f3469e.f3527h0);
                                barrier.setMargin(aVar.f3469e.f3529i0);
                                barrier.setAllowsGoneWidget(aVar.f3469e.f3543p0);
                                b bVar = aVar.f3469e;
                                int[] iArr = bVar.f3533k0;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str = bVar.f3535l0;
                                    if (str != null) {
                                        bVar.f3533k0 = m3614t(barrier, str);
                                        barrier.setReferencedIds(aVar.f3469e.f3533k0);
                                    }
                                }
                            }
                            ConstraintLayout.C0718b c0718b = (ConstraintLayout.C0718b) childAt.getLayoutParams();
                            c0718b.m3529b();
                            aVar.m3625e(c0718b);
                            if (z10) {
                                C0721a.m3539j(childAt, aVar.f3471g);
                            }
                            childAt.setLayoutParams(c0718b);
                            d dVar = aVar.f3467c;
                            if (dVar.f3572c == 0) {
                                childAt.setVisibility(dVar.f3571b);
                            }
                            childAt.setAlpha(aVar.f3467c.f3573d);
                            childAt.setRotation(aVar.f3470f.f3577b);
                            childAt.setRotationX(aVar.f3470f.f3578c);
                            childAt.setRotationY(aVar.f3470f.f3579d);
                            childAt.setScaleX(aVar.f3470f.f3580e);
                            childAt.setScaleY(aVar.f3470f.f3581f);
                            e eVar = aVar.f3470f;
                            if (eVar.f3584i != -1) {
                                View viewFindViewById = ((View) childAt.getParent()).findViewById(aVar.f3470f.f3584i);
                                if (viewFindViewById != null) {
                                    float top = (viewFindViewById.getTop() + viewFindViewById.getBottom()) / 2.0f;
                                    float left = (viewFindViewById.getLeft() + viewFindViewById.getRight()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        float left2 = left - childAt.getLeft();
                                        float top2 = top - childAt.getTop();
                                        childAt.setPivotX(left2);
                                        childAt.setPivotY(top2);
                                    }
                                }
                            } else {
                                if (!Float.isNaN(eVar.f3582g)) {
                                    childAt.setPivotX(aVar.f3470f.f3582g);
                                }
                                if (!Float.isNaN(aVar.f3470f.f3583h)) {
                                    childAt.setPivotY(aVar.f3470f.f3583h);
                                }
                            }
                            childAt.setTranslationX(aVar.f3470f.f3585j);
                            childAt.setTranslationY(aVar.f3470f.f3586k);
                            childAt.setTranslationZ(aVar.f3470f.f3587l);
                            e eVar2 = aVar.f3470f;
                            if (eVar2.f3588m) {
                                childAt.setElevation(eVar2.f3589n);
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id2);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar2 = this.f3464h.get(num);
            if (aVar2 != null) {
                if (aVar2.f3469e.f3531j0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    b bVar2 = aVar2.f3469e;
                    int[] iArr2 = bVar2.f3533k0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = bVar2.f3535l0;
                        if (str2 != null) {
                            bVar2.f3533k0 = m3614t(barrier2, str2);
                            barrier2.setReferencedIds(aVar2.f3469e.f3533k0);
                        }
                    }
                    barrier2.setType(aVar2.f3469e.f3527h0);
                    barrier2.setMargin(aVar2.f3469e.f3529i0);
                    ConstraintLayout.C0718b c0718bGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.m3562w();
                    aVar2.m3625e(c0718bGenerateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, c0718bGenerateDefaultLayoutParams);
                }
                if (aVar2.f3469e.f3512a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout.C0718b c0718bGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    aVar2.m3625e(c0718bGenerateDefaultLayoutParams2);
                    constraintLayout.addView(guideline, c0718bGenerateDefaultLayoutParams2);
                }
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = constraintLayout.getChildAt(i11);
            if (childAt2 instanceof AbstractC0722b) {
                ((AbstractC0722b) childAt2).mo3535j(constraintLayout);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m3607l(int i10, ConstraintLayout.C0718b c0718b) {
        a aVar;
        if (!this.f3464h.containsKey(Integer.valueOf(i10)) || (aVar = this.f3464h.get(Integer.valueOf(i10))) == null) {
            return;
        }
        aVar.m3625e(c0718b);
    }

    /* JADX INFO: renamed from: n */
    public void m3608n(Context context, int i10) {
        m3609o((ConstraintLayout) LayoutInflater.from(context).inflate(i10, (ViewGroup) null));
    }

    /* JADX INFO: renamed from: o */
    public void m3609o(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f3464h.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.C0718b c0718b = (ConstraintLayout.C0718b) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.f3463g && id2 == -1) {
                C3552j.m15396a("All children of ConstraintLayout must have ids to use ConstraintSet");
                return;
            }
            if (!this.f3464h.containsKey(Integer.valueOf(id2))) {
                this.f3464h.put(Integer.valueOf(id2), new a());
            }
            a aVar = this.f3464h.get(Integer.valueOf(id2));
            if (aVar != null) {
                aVar.f3471g = C0721a.m3537b(this.f3462f, childAt);
                aVar.m3627g(id2, c0718b);
                aVar.f3467c.f3571b = childAt.getVisibility();
                aVar.f3467c.f3573d = childAt.getAlpha();
                aVar.f3470f.f3577b = childAt.getRotation();
                aVar.f3470f.f3578c = childAt.getRotationX();
                aVar.f3470f.f3579d = childAt.getRotationY();
                aVar.f3470f.f3580e = childAt.getScaleX();
                aVar.f3470f.f3581f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    e eVar = aVar.f3470f;
                    eVar.f3582g = pivotX;
                    eVar.f3583h = pivotY;
                }
                aVar.f3470f.f3585j = childAt.getTranslationX();
                aVar.f3470f.f3586k = childAt.getTranslationY();
                aVar.f3470f.f3587l = childAt.getTranslationZ();
                e eVar2 = aVar.f3470f;
                if (eVar2.f3588m) {
                    eVar2.f3589n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    aVar.f3469e.f3543p0 = barrier.getAllowsGoneWidget();
                    aVar.f3469e.f3533k0 = barrier.getReferencedIds();
                    aVar.f3469e.f3527h0 = barrier.getType();
                    aVar.f3469e.f3529i0 = barrier.getMargin();
                }
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public void m3610p(C0724d c0724d) {
        this.f3464h.clear();
        for (Integer num : c0724d.f3464h.keySet()) {
            a aVar = c0724d.f3464h.get(num);
            if (aVar != null) {
                this.f3464h.put(num, aVar.clone());
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public void m3611q(C0725e c0725e) {
        int childCount = c0725e.getChildCount();
        this.f3464h.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = c0725e.getChildAt(i10);
            C0725e.a aVar = (C0725e.a) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.f3463g && id2 == -1) {
                C3552j.m15396a("All children of ConstraintLayout must have ids to use ConstraintSet");
                return;
            }
            if (!this.f3464h.containsKey(Integer.valueOf(id2))) {
                this.f3464h.put(Integer.valueOf(id2), new a());
            }
            a aVar2 = this.f3464h.get(Integer.valueOf(id2));
            if (aVar2 != null) {
                if (childAt instanceof AbstractC0722b) {
                    aVar2.m3629i((AbstractC0722b) childAt, id2, aVar);
                }
                aVar2.m3628h(id2, aVar);
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public void m3612r(int i10, int i11, int i12, int i13) {
        if (!this.f3464h.containsKey(Integer.valueOf(i10))) {
            this.f3464h.put(Integer.valueOf(i10), new a());
        }
        a aVar = this.f3464h.get(Integer.valueOf(i10));
        if (aVar == null) {
            return;
        }
        switch (i11) {
            case 1:
                if (i13 == 1) {
                    b bVar = aVar.f3469e;
                    bVar.f3530j = i12;
                    bVar.f3532k = -1;
                    return;
                } else {
                    if (i13 != 2) {
                        C14435a.m75372a("left to ", m3601Y(i13), " undefined");
                        return;
                    }
                    b bVar2 = aVar.f3469e;
                    bVar2.f3532k = i12;
                    bVar2.f3530j = -1;
                    return;
                }
            case 2:
                if (i13 == 1) {
                    b bVar3 = aVar.f3469e;
                    bVar3.f3534l = i12;
                    bVar3.f3536m = -1;
                    return;
                } else {
                    if (i13 != 2) {
                        C14435a.m75372a("right to ", m3601Y(i13), " undefined");
                        return;
                    }
                    b bVar4 = aVar.f3469e;
                    bVar4.f3536m = i12;
                    bVar4.f3534l = -1;
                    return;
                }
            case 3:
                if (i13 == 3) {
                    b bVar5 = aVar.f3469e;
                    bVar5.f3538n = i12;
                    bVar5.f3540o = -1;
                    bVar5.f3546r = -1;
                    bVar5.f3547s = -1;
                    bVar5.f3548t = -1;
                    return;
                }
                if (i13 != 4) {
                    C14435a.m75372a("right to ", m3601Y(i13), " undefined");
                    return;
                }
                b bVar6 = aVar.f3469e;
                bVar6.f3540o = i12;
                bVar6.f3538n = -1;
                bVar6.f3546r = -1;
                bVar6.f3547s = -1;
                bVar6.f3548t = -1;
                return;
            case 4:
                if (i13 == 4) {
                    b bVar7 = aVar.f3469e;
                    bVar7.f3544q = i12;
                    bVar7.f3542p = -1;
                    bVar7.f3546r = -1;
                    bVar7.f3547s = -1;
                    bVar7.f3548t = -1;
                    return;
                }
                if (i13 != 3) {
                    C14435a.m75372a("right to ", m3601Y(i13), " undefined");
                    return;
                }
                b bVar8 = aVar.f3469e;
                bVar8.f3542p = i12;
                bVar8.f3544q = -1;
                bVar8.f3546r = -1;
                bVar8.f3547s = -1;
                bVar8.f3548t = -1;
                return;
            case 5:
                if (i13 == 5) {
                    b bVar9 = aVar.f3469e;
                    bVar9.f3546r = i12;
                    bVar9.f3544q = -1;
                    bVar9.f3542p = -1;
                    bVar9.f3538n = -1;
                    bVar9.f3540o = -1;
                    return;
                }
                if (i13 == 3) {
                    b bVar10 = aVar.f3469e;
                    bVar10.f3547s = i12;
                    bVar10.f3544q = -1;
                    bVar10.f3542p = -1;
                    bVar10.f3538n = -1;
                    bVar10.f3540o = -1;
                    return;
                }
                if (i13 != 4) {
                    C14435a.m75372a("right to ", m3601Y(i13), " undefined");
                    return;
                }
                b bVar11 = aVar.f3469e;
                bVar11.f3548t = i12;
                bVar11.f3544q = -1;
                bVar11.f3542p = -1;
                bVar11.f3538n = -1;
                bVar11.f3540o = -1;
                return;
            case 6:
                if (i13 == 6) {
                    b bVar12 = aVar.f3469e;
                    bVar12.f3550v = i12;
                    bVar12.f3549u = -1;
                    return;
                } else {
                    if (i13 != 7) {
                        C14435a.m75372a("right to ", m3601Y(i13), " undefined");
                        return;
                    }
                    b bVar13 = aVar.f3469e;
                    bVar13.f3549u = i12;
                    bVar13.f3550v = -1;
                    return;
                }
            case 7:
                if (i13 == 7) {
                    b bVar14 = aVar.f3469e;
                    bVar14.f3552x = i12;
                    bVar14.f3551w = -1;
                    return;
                } else {
                    if (i13 != 6) {
                        C14435a.m75372a("right to ", m3601Y(i13), " undefined");
                        return;
                    }
                    b bVar15 = aVar.f3469e;
                    bVar15.f3551w = i12;
                    bVar15.f3552x = -1;
                    return;
                }
            default:
                throw new IllegalArgumentException(m3601Y(i11) + " to " + m3601Y(i13) + " unknown");
        }
    }

    /* JADX INFO: renamed from: s */
    public void m3613s(int i10, int i11, int i12, float f10) {
        b bVar = m3616v(i10).f3469e;
        bVar.f3487B = i11;
        bVar.f3488C = i12;
        bVar.f3489D = f10;
    }

    /* JADX INFO: renamed from: t */
    public final int[] m3614t(View view, String str) {
        int iIntValue;
        Object designInformation;
        String[] strArrSplit = str.split(SystemInfoUtil.COMMA);
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i10 = 0;
        int i11 = 0;
        while (i10 < strArrSplit.length) {
            String strTrim = strArrSplit[i10].trim();
            try {
                iIntValue = R$id.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) view.getParent()).getDesignInformation(0, strTrim)) != null && (designInformation instanceof Integer)) {
                iIntValue = ((Integer) designInformation).intValue();
            }
            iArr[i11] = iIntValue;
            i10++;
            i11++;
        }
        return i11 != strArrSplit.length ? Arrays.copyOf(iArr, i11) : iArr;
    }

    /* JADX INFO: renamed from: u */
    public final a m3615u(Context context, AttributeSet attributeSet, boolean z10) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z10 ? R$styleable.ConstraintOverride : R$styleable.Constraint);
        m3593L(aVar, typedArrayObtainStyledAttributes, z10);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    /* JADX INFO: renamed from: v */
    public final a m3616v(int i10) {
        if (!this.f3464h.containsKey(Integer.valueOf(i10))) {
            this.f3464h.put(Integer.valueOf(i10), new a());
        }
        return this.f3464h.get(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: w */
    public a m3617w(int i10) {
        if (this.f3464h.containsKey(Integer.valueOf(i10))) {
            return this.f3464h.get(Integer.valueOf(i10));
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    public int m3618x(int i10) {
        return m3616v(i10).f3469e.f3520e;
    }

    /* JADX INFO: renamed from: y */
    public int[] m3619y() {
        Integer[] numArr = (Integer[]) this.f3464h.keySet().toArray(new Integer[0]);
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = numArr[i10].intValue();
        }
        return iArr;
    }

    /* JADX INFO: renamed from: z */
    public a m3620z(int i10) {
        return m3616v(i10);
    }
}
