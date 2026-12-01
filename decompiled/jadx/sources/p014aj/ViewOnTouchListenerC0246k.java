package p014aj;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import com.zijun.voicelib.llm.LlmConfig;
import p490n6.C16412h0;

/* JADX INFO: renamed from: aj.k */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnTouchListenerC0246k implements View.OnTouchListener, View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: A */
    public static float f958A = 1.75f;

    /* JADX INFO: renamed from: B */
    public static float f959B = 1.0f;

    /* JADX INFO: renamed from: C */
    public static int f960C = 200;

    /* JADX INFO: renamed from: z */
    public static float f961z = 3.0f;

    /* JADX INFO: renamed from: h */
    public ImageView f969h;

    /* JADX INFO: renamed from: i */
    public GestureDetector f970i;

    /* JADX INFO: renamed from: j */
    public C0237b f971j;

    /* JADX INFO: renamed from: p */
    public InterfaceC0245j f977p;

    /* JADX INFO: renamed from: q */
    public View.OnClickListener f978q;

    /* JADX INFO: renamed from: r */
    public View.OnLongClickListener f979r;

    /* JADX INFO: renamed from: s */
    public f f980s;

    /* JADX INFO: renamed from: v */
    public float f983v;

    /* JADX INFO: renamed from: a */
    public Interpolator f962a = new AccelerateDecelerateInterpolator();

    /* JADX INFO: renamed from: b */
    public int f963b = f960C;

    /* JADX INFO: renamed from: c */
    public float f964c = f959B;

    /* JADX INFO: renamed from: d */
    public float f965d = f958A;

    /* JADX INFO: renamed from: e */
    public float f966e = f961z;

    /* JADX INFO: renamed from: f */
    public boolean f967f = true;

    /* JADX INFO: renamed from: g */
    public boolean f968g = false;

    /* JADX INFO: renamed from: k */
    public final Matrix f972k = new Matrix();

    /* JADX INFO: renamed from: l */
    public final Matrix f973l = new Matrix();

    /* JADX INFO: renamed from: m */
    public final Matrix f974m = new Matrix();

    /* JADX INFO: renamed from: n */
    public final RectF f975n = new RectF();

    /* JADX INFO: renamed from: o */
    public final float[] f976o = new float[9];

    /* JADX INFO: renamed from: t */
    public int f981t = 2;

    /* JADX INFO: renamed from: u */
    public int f982u = 2;

    /* JADX INFO: renamed from: w */
    public boolean f984w = true;

    /* JADX INFO: renamed from: x */
    public ImageView.ScaleType f985x = ImageView.ScaleType.FIT_CENTER;

    /* JADX INFO: renamed from: y */
    public InterfaceC0238c f986y = new a();

    /* JADX INFO: renamed from: aj.k$a */
    public class a implements InterfaceC0238c {
        public a() {
        }

        @Override // p014aj.InterfaceC0238c
        /* JADX INFO: renamed from: a */
        public void mo1163a(float f10, float f11) {
            if (ViewOnTouchListenerC0246k.this.f971j.m1160e()) {
                return;
            }
            ViewOnTouchListenerC0246k.m1176j(ViewOnTouchListenerC0246k.this);
            ViewOnTouchListenerC0246k.this.f974m.postTranslate(f10, f11);
            ViewOnTouchListenerC0246k.this.m1234z();
            ViewParent parent = ViewOnTouchListenerC0246k.this.f969h.getParent();
            if (!ViewOnTouchListenerC0246k.this.f967f || ViewOnTouchListenerC0246k.this.f971j.m1160e() || ViewOnTouchListenerC0246k.this.f968g) {
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            } else if ((ViewOnTouchListenerC0246k.this.f981t == 2 || ((ViewOnTouchListenerC0246k.this.f981t == 0 && f10 >= 1.0f) || ((ViewOnTouchListenerC0246k.this.f981t == 1 && f10 <= -1.0f) || ((ViewOnTouchListenerC0246k.this.f982u == 0 && f11 >= 1.0f) || (ViewOnTouchListenerC0246k.this.f982u == 1 && f11 <= -1.0f))))) && parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        }

        @Override // p014aj.InterfaceC0238c
        /* JADX INFO: renamed from: b */
        public void mo1164b(float f10, float f11, float f12) {
            if (ViewOnTouchListenerC0246k.this.m1202M() < ViewOnTouchListenerC0246k.this.f966e || f10 < 1.0f) {
                ViewOnTouchListenerC0246k.m1179m(ViewOnTouchListenerC0246k.this);
                ViewOnTouchListenerC0246k.this.f974m.postScale(f10, f10, f11, f12);
                ViewOnTouchListenerC0246k.this.m1234z();
            }
        }

        @Override // p014aj.InterfaceC0238c
        /* JADX INFO: renamed from: c */
        public void mo1165c(float f10, float f11, float f12, float f13) {
            ViewOnTouchListenerC0246k viewOnTouchListenerC0246k = ViewOnTouchListenerC0246k.this;
            viewOnTouchListenerC0246k.f980s = viewOnTouchListenerC0246k.new f(viewOnTouchListenerC0246k.f969h.getContext());
            f fVar = ViewOnTouchListenerC0246k.this.f980s;
            ViewOnTouchListenerC0246k viewOnTouchListenerC0246k2 = ViewOnTouchListenerC0246k.this;
            int iM1198H = viewOnTouchListenerC0246k2.m1198H(viewOnTouchListenerC0246k2.f969h);
            ViewOnTouchListenerC0246k viewOnTouchListenerC0246k3 = ViewOnTouchListenerC0246k.this;
            fVar.m1237b(iM1198H, viewOnTouchListenerC0246k3.m1197G(viewOnTouchListenerC0246k3.f969h), (int) f12, (int) f13);
            ViewOnTouchListenerC0246k.this.f969h.post(ViewOnTouchListenerC0246k.this.f980s);
        }
    }

    /* JADX INFO: renamed from: aj.k$b */
    public class b extends GestureDetector.SimpleOnGestureListener {
        public b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            ViewOnTouchListenerC0246k.m1181o(ViewOnTouchListenerC0246k.this);
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (ViewOnTouchListenerC0246k.this.f979r != null) {
                ViewOnTouchListenerC0246k.this.f979r.onLongClick(ViewOnTouchListenerC0246k.this.f969h);
            }
        }
    }

    /* JADX INFO: renamed from: aj.k$c */
    public class c implements GestureDetector.OnDoubleTapListener {
        public c() {
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            try {
                float fM1202M = ViewOnTouchListenerC0246k.this.m1202M();
                float x10 = motionEvent.getX();
                float y10 = motionEvent.getY();
                float fM1200J = ViewOnTouchListenerC0246k.this.m1200J();
                ViewOnTouchListenerC0246k viewOnTouchListenerC0246k = ViewOnTouchListenerC0246k.this;
                if (fM1202M < fM1200J) {
                    viewOnTouchListenerC0246k.m1226k0(viewOnTouchListenerC0246k.m1200J(), x10, y10, true);
                } else if (fM1202M < viewOnTouchListenerC0246k.m1200J() || fM1202M >= ViewOnTouchListenerC0246k.this.m1199I()) {
                    ViewOnTouchListenerC0246k viewOnTouchListenerC0246k2 = ViewOnTouchListenerC0246k.this;
                    viewOnTouchListenerC0246k2.m1226k0(viewOnTouchListenerC0246k2.m1201K(), x10, y10, true);
                } else {
                    ViewOnTouchListenerC0246k viewOnTouchListenerC0246k3 = ViewOnTouchListenerC0246k.this;
                    viewOnTouchListenerC0246k3.m1226k0(viewOnTouchListenerC0246k3.m1199I(), x10, y10, true);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (ViewOnTouchListenerC0246k.this.f978q != null) {
                ViewOnTouchListenerC0246k.this.f978q.onClick(ViewOnTouchListenerC0246k.this.f969h);
            }
            RectF rectFM1193C = ViewOnTouchListenerC0246k.this.m1193C();
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            if (ViewOnTouchListenerC0246k.this.f977p != null) {
                ViewOnTouchListenerC0246k.this.f977p.mo1166a(ViewOnTouchListenerC0246k.this.f969h, x10, y10);
            }
            if (rectFM1193C == null) {
                return false;
            }
            if (!rectFM1193C.contains(x10, y10)) {
                ViewOnTouchListenerC0246k.m1177k(ViewOnTouchListenerC0246k.this);
                return false;
            }
            rectFM1193C.width();
            rectFM1193C.height();
            ViewOnTouchListenerC0246k.m1178l(ViewOnTouchListenerC0246k.this);
            return true;
        }
    }

    /* JADX INFO: renamed from: aj.k$d */
    public static /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f990a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f990a = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f990a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f990a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f990a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: aj.k$e */
    public class e implements Runnable {

        /* JADX INFO: renamed from: a */
        public final float f991a;

        /* JADX INFO: renamed from: b */
        public final float f992b;

        /* JADX INFO: renamed from: c */
        public final long f993c = System.currentTimeMillis();

        /* JADX INFO: renamed from: d */
        public final float f994d;

        /* JADX INFO: renamed from: e */
        public final float f995e;

        public e(float f10, float f11, float f12, float f13) {
            this.f991a = f12;
            this.f992b = f13;
            this.f994d = f10;
            this.f995e = f11;
        }

        /* JADX INFO: renamed from: a */
        public final float m1235a() {
            return ViewOnTouchListenerC0246k.this.f962a.getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.f993c) * 1.0f) / ViewOnTouchListenerC0246k.this.f963b));
        }

        @Override // java.lang.Runnable
        public void run() {
            float fM1235a = m1235a();
            float f10 = this.f994d;
            ViewOnTouchListenerC0246k.this.f986y.mo1164b((f10 + ((this.f995e - f10) * fM1235a)) / ViewOnTouchListenerC0246k.this.m1202M(), this.f991a, this.f992b);
            if (fM1235a < 1.0f) {
                C0236a.m1154a(ViewOnTouchListenerC0246k.this.f969h, this);
            }
        }
    }

    /* JADX INFO: renamed from: aj.k$f */
    public class f implements Runnable {

        /* JADX INFO: renamed from: a */
        public final OverScroller f997a;

        /* JADX INFO: renamed from: b */
        public int f998b;

        /* JADX INFO: renamed from: c */
        public int f999c;

        public f(Context context) {
            this.f997a = new OverScroller(context);
        }

        /* JADX INFO: renamed from: a */
        public void m1236a() {
            this.f997a.forceFinished(true);
        }

        /* JADX INFO: renamed from: b */
        public void m1237b(int i10, int i11, int i12, int i13) {
            int i14;
            int iRound;
            int i15;
            int iRound2;
            RectF rectFM1193C = ViewOnTouchListenerC0246k.this.m1193C();
            if (rectFM1193C == null) {
                return;
            }
            int iRound3 = Math.round(-rectFM1193C.left);
            float f10 = i10;
            if (f10 < rectFM1193C.width()) {
                iRound = Math.round(rectFM1193C.width() - f10);
                i14 = 0;
            } else {
                i14 = iRound3;
                iRound = i14;
            }
            int iRound4 = Math.round(-rectFM1193C.top);
            float f11 = i11;
            if (f11 < rectFM1193C.height()) {
                iRound2 = Math.round(rectFM1193C.height() - f11);
                i15 = 0;
            } else {
                i15 = iRound4;
                iRound2 = i15;
            }
            this.f998b = iRound3;
            this.f999c = iRound4;
            if (iRound3 == iRound && iRound4 == iRound2) {
                return;
            }
            this.f997a.fling(iRound3, iRound4, i12, i13, i14, iRound, i15, iRound2, 0, 0);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f997a.isFinished() && this.f997a.computeScrollOffset()) {
                int currX = this.f997a.getCurrX();
                int currY = this.f997a.getCurrY();
                ViewOnTouchListenerC0246k.this.f974m.postTranslate(this.f998b - currX, this.f999c - currY);
                ViewOnTouchListenerC0246k.this.m1234z();
                this.f998b = currX;
                this.f999c = currY;
                C0236a.m1154a(ViewOnTouchListenerC0246k.this.f969h, this);
            }
        }
    }

    public ViewOnTouchListenerC0246k(ImageView imageView) {
        this.f969h = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (imageView.isInEditMode()) {
            return;
        }
        this.f983v = LlmConfig.TEMPERATURE_MIN;
        this.f971j = new C0237b(imageView.getContext(), this.f986y);
        GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new b());
        this.f970i = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new c());
    }

    /* JADX INFO: renamed from: j */
    public static /* bridge */ /* synthetic */ InterfaceC0244i m1176j(ViewOnTouchListenerC0246k viewOnTouchListenerC0246k) {
        viewOnTouchListenerC0246k.getClass();
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static /* bridge */ /* synthetic */ InterfaceC0240e m1177k(ViewOnTouchListenerC0246k viewOnTouchListenerC0246k) {
        viewOnTouchListenerC0246k.getClass();
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static /* bridge */ /* synthetic */ InterfaceC0241f m1178l(ViewOnTouchListenerC0246k viewOnTouchListenerC0246k) {
        viewOnTouchListenerC0246k.getClass();
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static /* bridge */ /* synthetic */ InterfaceC0242g m1179m(ViewOnTouchListenerC0246k viewOnTouchListenerC0246k) {
        viewOnTouchListenerC0246k.getClass();
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static /* bridge */ /* synthetic */ InterfaceC0243h m1181o(ViewOnTouchListenerC0246k viewOnTouchListenerC0246k) {
        viewOnTouchListenerC0246k.getClass();
        return null;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m1191A() {
        float f10;
        RectF rectFM1194D = m1194D(m1195E());
        if (rectFM1194D == null) {
            return false;
        }
        float fHeight = rectFM1194D.height();
        float fWidth = rectFM1194D.width();
        float fM1197G = m1197G(this.f969h);
        float f11 = LlmConfig.TEMPERATURE_MIN;
        if (fHeight <= fM1197G) {
            int i10 = d.f990a[this.f985x.ordinal()];
            if (i10 != 2) {
                f10 = (i10 != 3 ? (fM1197G - fHeight) / 2.0f : fM1197G - fHeight) - rectFM1194D.top;
            } else {
                f10 = -rectFM1194D.top;
            }
            this.f982u = 2;
        } else {
            float f12 = rectFM1194D.top;
            if (f12 > LlmConfig.TEMPERATURE_MIN) {
                this.f982u = 0;
                f10 = -f12;
            } else {
                float f13 = rectFM1194D.bottom;
                if (f13 < fM1197G) {
                    this.f982u = 1;
                    f10 = fM1197G - f13;
                } else {
                    this.f982u = -1;
                    f10 = 0.0f;
                }
            }
        }
        float fM1198H = m1198H(this.f969h);
        if (fWidth <= fM1198H) {
            int i11 = d.f990a[this.f985x.ordinal()];
            if (i11 != 2) {
                f11 = (i11 != 3 ? (fM1198H - fWidth) / 2.0f : fM1198H - fWidth) - rectFM1194D.left;
            } else {
                f11 = -rectFM1194D.left;
            }
            this.f981t = 2;
        } else {
            float f14 = rectFM1194D.left;
            if (f14 > LlmConfig.TEMPERATURE_MIN) {
                this.f981t = 0;
                f11 = -f14;
            } else {
                float f15 = rectFM1194D.right;
                if (f15 < fM1198H) {
                    f11 = fM1198H - f15;
                    this.f981t = 1;
                } else {
                    this.f981t = -1;
                }
            }
        }
        this.f974m.postTranslate(f11, f10);
        return true;
    }

    /* JADX INFO: renamed from: B */
    public void m1192B(Matrix matrix) {
        matrix.set(m1195E());
    }

    /* JADX INFO: renamed from: C */
    public RectF m1193C() {
        m1191A();
        return m1194D(m1195E());
    }

    /* JADX INFO: renamed from: D */
    public final RectF m1194D(Matrix matrix) {
        Drawable drawable = this.f969h.getDrawable();
        if (drawable == null) {
            return null;
        }
        this.f975n.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.f975n);
        return this.f975n;
    }

    /* JADX INFO: renamed from: E */
    public final Matrix m1195E() {
        this.f973l.set(this.f972k);
        this.f973l.postConcat(this.f974m);
        return this.f973l;
    }

    /* JADX INFO: renamed from: F */
    public Matrix m1196F() {
        return this.f973l;
    }

    /* JADX INFO: renamed from: G */
    public final int m1197G(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    /* JADX INFO: renamed from: H */
    public final int m1198H(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    /* JADX INFO: renamed from: I */
    public float m1199I() {
        return this.f966e;
    }

    /* JADX INFO: renamed from: J */
    public float m1200J() {
        return this.f965d;
    }

    /* JADX INFO: renamed from: K */
    public float m1201K() {
        return this.f964c;
    }

    /* JADX INFO: renamed from: M */
    public float m1202M() {
        return (float) Math.sqrt(((float) Math.pow(m1205P(this.f974m, 0), 2.0d)) + ((float) Math.pow(m1205P(this.f974m, 3), 2.0d)));
    }

    /* JADX INFO: renamed from: N */
    public ImageView.ScaleType m1203N() {
        return this.f985x;
    }

    /* JADX INFO: renamed from: O */
    public void m1204O(Matrix matrix) {
        matrix.set(this.f974m);
    }

    /* JADX INFO: renamed from: P */
    public final float m1205P(Matrix matrix, int i10) {
        matrix.getValues(this.f976o);
        return this.f976o[i10];
    }

    /* JADX INFO: renamed from: Q */
    public final void m1206Q() {
        this.f974m.reset();
        m1223h0(this.f983v);
        m1209T(m1195E());
        m1191A();
    }

    /* JADX INFO: renamed from: R */
    public void m1207R(boolean z10) {
        this.f967f = z10;
    }

    /* JADX INFO: renamed from: S */
    public boolean m1208S(Matrix matrix) {
        if (matrix == null) {
            C16412h0.m82600a("Matrix cannot be null");
            return false;
        }
        if (this.f969h.getDrawable() == null) {
            return false;
        }
        this.f974m.set(matrix);
        m1234z();
        return true;
    }

    /* JADX INFO: renamed from: T */
    public final void m1209T(Matrix matrix) {
        this.f969h.setImageMatrix(matrix);
    }

    /* JADX INFO: renamed from: U */
    public void m1210U(float f10) {
        C0247l.m1238a(this.f964c, this.f965d, f10);
        this.f966e = f10;
    }

    /* JADX INFO: renamed from: V */
    public void m1211V(float f10) {
        C0247l.m1238a(this.f964c, f10, this.f966e);
        this.f965d = f10;
    }

    /* JADX INFO: renamed from: W */
    public void m1212W(float f10) {
        C0247l.m1238a(f10, this.f965d, this.f966e);
        this.f964c = f10;
    }

    /* JADX INFO: renamed from: X */
    public void m1213X(View.OnClickListener onClickListener) {
        this.f978q = onClickListener;
    }

    /* JADX INFO: renamed from: Y */
    public void m1214Y(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f970i.setOnDoubleTapListener(onDoubleTapListener);
    }

    /* JADX INFO: renamed from: Z */
    public void m1215Z(View.OnLongClickListener onLongClickListener) {
        this.f979r = onLongClickListener;
    }

    /* JADX INFO: renamed from: a0 */
    public void m1216a0(InterfaceC0239d interfaceC0239d) {
    }

    /* JADX INFO: renamed from: b0 */
    public void m1217b0(InterfaceC0240e interfaceC0240e) {
    }

    /* JADX INFO: renamed from: c0 */
    public void m1218c0(InterfaceC0241f interfaceC0241f) {
    }

    /* JADX INFO: renamed from: d0 */
    public void m1219d0(InterfaceC0242g interfaceC0242g) {
    }

    /* JADX INFO: renamed from: e0 */
    public void m1220e0(InterfaceC0243h interfaceC0243h) {
    }

    /* JADX INFO: renamed from: f0 */
    public void m1221f0(InterfaceC0244i interfaceC0244i) {
    }

    /* JADX INFO: renamed from: g0 */
    public void m1222g0(InterfaceC0245j interfaceC0245j) {
        this.f977p = interfaceC0245j;
    }

    /* JADX INFO: renamed from: h0 */
    public void m1223h0(float f10) {
        this.f974m.postRotate(f10 % 360.0f);
        m1234z();
    }

    /* JADX INFO: renamed from: i0 */
    public void m1224i0(float f10) {
        this.f974m.setRotate(f10 % 360.0f);
        m1234z();
    }

    /* JADX INFO: renamed from: j0 */
    public void m1225j0(float f10) {
        m1227l0(f10, false);
    }

    /* JADX INFO: renamed from: k0 */
    public void m1226k0(float f10, float f11, float f12, boolean z10) {
        if (f10 < this.f964c || f10 > this.f966e) {
            C16412h0.m82600a("Scale must be within the range of minScale and maxScale");
        } else if (z10) {
            this.f969h.post(new e(m1202M(), f10, f11, f12));
        } else {
            this.f974m.setScale(f10, f10, f11, f12);
            m1234z();
        }
    }

    /* JADX INFO: renamed from: l0 */
    public void m1227l0(float f10, boolean z10) {
        m1226k0(f10, this.f969h.getRight() / 2, this.f969h.getBottom() / 2, z10);
    }

    /* JADX INFO: renamed from: m0 */
    public void m1228m0(ImageView.ScaleType scaleType) {
        if (!C0247l.m1241d(scaleType) || scaleType == this.f985x) {
            return;
        }
        this.f985x = scaleType;
        m1231p0();
    }

    /* JADX INFO: renamed from: n0 */
    public void m1229n0(int i10) {
        this.f963b = i10;
    }

    /* JADX INFO: renamed from: o0 */
    public void m1230o0(boolean z10) {
        this.f984w = z10;
        m1231p0();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (i10 == i14 && i11 == i15 && i12 == i16 && i13 == i17) {
            return;
        }
        m1232q0(this.f969h.getDrawable());
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00af  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        C0237b c0237b;
        GestureDetector gestureDetector;
        boolean zM1160e;
        boolean zM1159d;
        boolean z11;
        boolean z12;
        RectF rectFM1193C;
        boolean z13 = false;
        if (!this.f984w || !C0247l.m1240c((ImageView) view)) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                if (m1202M() < this.f964c) {
                    RectF rectFM1193C2 = m1193C();
                    if (rectFM1193C2 != null) {
                        view.post(new e(m1202M(), this.f964c, rectFM1193C2.centerX(), rectFM1193C2.centerY()));
                        z10 = true;
                    }
                } else if (m1202M() > this.f966e && (rectFM1193C = m1193C()) != null) {
                    view.post(new e(m1202M(), this.f966e, rectFM1193C.centerX(), rectFM1193C.centerY()));
                    z10 = true;
                }
            }
            c0237b = this.f971j;
            if (c0237b != null) {
                zM1160e = c0237b.m1160e();
                zM1159d = this.f971j.m1159d();
                boolean zM1161f = this.f971j.m1161f(motionEvent);
                if (!zM1160e || this.f971j.m1160e()) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (!zM1159d || this.f971j.m1159d()) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (z11 && z12) {
                    z13 = true;
                }
                this.f968g = z13;
                z10 = zM1161f;
            }
            gestureDetector = this.f970i;
            if (gestureDetector == null && gestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
            return z10;
        }
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        m1233y();
        z10 = false;
        c0237b = this.f971j;
        if (c0237b != null) {
            zM1160e = c0237b.m1160e();
            zM1159d = this.f971j.m1159d();
            boolean zM1161f2 = this.f971j.m1161f(motionEvent);
            if (zM1160e) {
                z11 = false;
            } else {
                z11 = false;
            }
            if (zM1159d) {
                z12 = false;
            } else {
                z12 = false;
            }
            if (z11) {
                z13 = true;
            }
            this.f968g = z13;
            z10 = zM1161f2;
        }
        gestureDetector = this.f970i;
        if (gestureDetector == null) {
        }
        return z10;
    }

    /* JADX INFO: renamed from: p0 */
    public void m1231p0() {
        if (this.f984w) {
            m1232q0(this.f969h.getDrawable());
        } else {
            m1206Q();
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final void m1232q0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        float fM1198H = m1198H(this.f969h);
        float fM1197G = m1197G(this.f969h);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.f972k.reset();
        float f10 = intrinsicWidth;
        float f11 = fM1198H / f10;
        float f12 = intrinsicHeight;
        float f13 = fM1197G / f12;
        ImageView.ScaleType scaleType = this.f985x;
        if (scaleType == ImageView.ScaleType.CENTER) {
            this.f972k.postTranslate((fM1198H - f10) / 2.0f, (fM1197G - f12) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            float fMax = Math.max(f11, f13);
            this.f972k.postScale(fMax, fMax);
            this.f972k.postTranslate((fM1198H - (f10 * fMax)) / 2.0f, (fM1197G - (f12 * fMax)) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            float fMin = Math.min(1.0f, Math.min(f11, f13));
            this.f972k.postScale(fMin, fMin);
            this.f972k.postTranslate((fM1198H - (f10 * fMin)) / 2.0f, (fM1197G - (f12 * fMin)) / 2.0f);
        } else {
            RectF rectF = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, f10, f12);
            RectF rectF2 = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, fM1198H, fM1197G);
            if (((int) this.f983v) % 180 != 0) {
                rectF = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, f12, f10);
            }
            int i10 = d.f990a[this.f985x.ordinal()];
            if (i10 == 1) {
                this.f972k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            } else if (i10 == 2) {
                this.f972k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
            } else if (i10 == 3) {
                this.f972k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
            } else if (i10 == 4) {
                this.f972k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            }
        }
        m1206Q();
    }

    /* JADX INFO: renamed from: y */
    public final void m1233y() {
        f fVar = this.f980s;
        if (fVar != null) {
            fVar.m1236a();
            this.f980s = null;
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m1234z() {
        if (m1191A()) {
            m1209T(m1195E());
        }
    }
}
