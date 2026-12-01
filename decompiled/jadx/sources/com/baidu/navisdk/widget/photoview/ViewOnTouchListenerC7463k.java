package com.baidu.navisdk.widget.photoview;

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

/* JADX INFO: renamed from: com.baidu.navisdk.widget.photoview.k */
/* JADX INFO: loaded from: classes3.dex */
public class ViewOnTouchListenerC7463k implements View.OnTouchListener, View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: E */
    private static float f35696E = 3.0f;

    /* JADX INFO: renamed from: F */
    private static float f35697F = 1.75f;

    /* JADX INFO: renamed from: G */
    private static float f35698G = 1.0f;

    /* JADX INFO: renamed from: H */
    private static int f35699H = 200;

    /* JADX INFO: renamed from: I */
    private static int f35700I = 1;

    /* JADX INFO: renamed from: A */
    private float f35701A;

    /* JADX INFO: renamed from: h */
    private ImageView f35712h;

    /* JADX INFO: renamed from: i */
    private GestureDetector f35713i;

    /* JADX INFO: renamed from: j */
    private C7454b f35714j;

    /* JADX INFO: renamed from: p */
    private InterfaceC7456d f35720p;

    /* JADX INFO: renamed from: q */
    private InterfaceC7458f f35721q;

    /* JADX INFO: renamed from: r */
    private InterfaceC7457e f35722r;

    /* JADX INFO: renamed from: s */
    private InterfaceC7462j f35723s;

    /* JADX INFO: renamed from: t */
    private View.OnClickListener f35724t;

    /* JADX INFO: renamed from: u */
    private View.OnLongClickListener f35725u;

    /* JADX INFO: renamed from: v */
    private InterfaceC7459g f35726v;

    /* JADX INFO: renamed from: w */
    private InterfaceC7460h f35727w;

    /* JADX INFO: renamed from: x */
    private InterfaceC7461i f35728x;

    /* JADX INFO: renamed from: y */
    private f f35729y;

    /* JADX INFO: renamed from: a */
    private Interpolator f35705a = new AccelerateDecelerateInterpolator();

    /* JADX INFO: renamed from: b */
    private int f35706b = f35699H;

    /* JADX INFO: renamed from: c */
    private float f35707c = f35698G;

    /* JADX INFO: renamed from: d */
    private float f35708d = f35697F;

    /* JADX INFO: renamed from: e */
    private float f35709e = f35696E;

    /* JADX INFO: renamed from: f */
    private boolean f35710f = true;

    /* JADX INFO: renamed from: g */
    private boolean f35711g = false;

    /* JADX INFO: renamed from: k */
    private final Matrix f35715k = new Matrix();

    /* JADX INFO: renamed from: l */
    private final Matrix f35716l = new Matrix();

    /* JADX INFO: renamed from: m */
    private final Matrix f35717m = new Matrix();

    /* JADX INFO: renamed from: n */
    private final RectF f35718n = new RectF();

    /* JADX INFO: renamed from: o */
    private final float[] f35719o = new float[9];

    /* JADX INFO: renamed from: z */
    private int f35730z = 2;

    /* JADX INFO: renamed from: B */
    private boolean f35702B = true;

    /* JADX INFO: renamed from: C */
    private ImageView.ScaleType f35703C = ImageView.ScaleType.FIT_CENTER;

    /* JADX INFO: renamed from: D */
    private InterfaceC7455c f35704D = new a();

    /* JADX INFO: renamed from: com.baidu.navisdk.widget.photoview.k$b */
    public class b extends GestureDetector.SimpleOnGestureListener {
        public b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            if (ViewOnTouchListenerC7463k.this.f35727w == null || ViewOnTouchListenerC7463k.this.m39304f() > ViewOnTouchListenerC7463k.f35698G || motionEvent.getPointerCount() > ViewOnTouchListenerC7463k.f35700I || motionEvent.getPointerCount() > ViewOnTouchListenerC7463k.f35700I) {
                return false;
            }
            return ViewOnTouchListenerC7463k.this.f35727w.onFling(motionEvent, motionEvent2, f10, f11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (ViewOnTouchListenerC7463k.this.f35725u != null) {
                ViewOnTouchListenerC7463k.this.f35725u.onLongClick(ViewOnTouchListenerC7463k.this.f35712h);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.widget.photoview.k$c */
    public class c implements GestureDetector.OnDoubleTapListener {
        public c() {
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            try {
                float fM39304f = ViewOnTouchListenerC7463k.this.m39304f();
                float x10 = motionEvent.getX();
                float y10 = motionEvent.getY();
                float fM39300d = ViewOnTouchListenerC7463k.this.m39300d();
                ViewOnTouchListenerC7463k viewOnTouchListenerC7463k = ViewOnTouchListenerC7463k.this;
                if (fM39304f < fM39300d) {
                    viewOnTouchListenerC7463k.m39280a(viewOnTouchListenerC7463k.m39300d(), x10, y10, true);
                } else {
                    viewOnTouchListenerC7463k.m39280a(viewOnTouchListenerC7463k.m39302e(), x10, y10, true);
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
            if (ViewOnTouchListenerC7463k.this.f35724t != null) {
                ViewOnTouchListenerC7463k.this.f35724t.onClick(ViewOnTouchListenerC7463k.this.f35712h);
            }
            RectF rectFM39278a = ViewOnTouchListenerC7463k.this.m39278a();
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            if (ViewOnTouchListenerC7463k.this.f35723s != null) {
                ViewOnTouchListenerC7463k.this.f35723s.m39240a(ViewOnTouchListenerC7463k.this.f35712h, x10, y10);
            }
            if (rectFM39278a == null) {
                return false;
            }
            if (!rectFM39278a.contains(x10, y10)) {
                if (ViewOnTouchListenerC7463k.this.f35722r == null) {
                    return false;
                }
                ViewOnTouchListenerC7463k.this.f35722r.m39236a(ViewOnTouchListenerC7463k.this.f35712h);
                return false;
            }
            float fWidth = (x10 - rectFM39278a.left) / rectFM39278a.width();
            float fHeight = (y10 - rectFM39278a.top) / rectFM39278a.height();
            if (ViewOnTouchListenerC7463k.this.f35721q == null) {
                return true;
            }
            ViewOnTouchListenerC7463k.this.f35721q.m39237a(ViewOnTouchListenerC7463k.this.f35712h, fWidth, fHeight);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.widget.photoview.k$d */
    public static /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f35734a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f35734a = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f35734a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f35734a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f35734a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.widget.photoview.k$e */
    public class e implements Runnable {

        /* JADX INFO: renamed from: a */
        private final float f35735a;

        /* JADX INFO: renamed from: b */
        private final float f35736b;

        /* JADX INFO: renamed from: c */
        private final long f35737c = System.currentTimeMillis();

        /* JADX INFO: renamed from: d */
        private final float f35738d;

        /* JADX INFO: renamed from: e */
        private final float f35739e;

        public e(float f10, float f11, float f12, float f13) {
            this.f35735a = f12;
            this.f35736b = f13;
            this.f35738d = f10;
            this.f35739e = f11;
        }

        /* JADX INFO: renamed from: a */
        private float m39308a() {
            return ViewOnTouchListenerC7463k.this.f35705a.getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.f35737c) * 1.0f) / ViewOnTouchListenerC7463k.this.f35706b));
        }

        @Override // java.lang.Runnable
        public void run() {
            float fM39308a = m39308a();
            float f10 = this.f35738d;
            ViewOnTouchListenerC7463k.this.f35704D.mo39233a((f10 + ((this.f35739e - f10) * fM39308a)) / ViewOnTouchListenerC7463k.this.m39304f(), this.f35735a, this.f35736b);
            if (fM39308a < 1.0f) {
                C7453a.m39223a(ViewOnTouchListenerC7463k.this.f35712h, this);
            }
        }
    }

    public ViewOnTouchListenerC7463k(ImageView imageView) {
        this.f35712h = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (imageView.isInEditMode()) {
            return;
        }
        this.f35701A = LlmConfig.TEMPERATURE_MIN;
        this.f35714j = new C7454b(imageView.getContext(), this.f35704D);
        GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new b());
        this.f35713i = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new c());
    }

    /* JADX INFO: renamed from: a */
    private void m39247a(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        float fM39248b = m39248b(this.f35712h);
        float fM39242a = m39242a(this.f35712h);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.f35715k.reset();
        float f10 = intrinsicWidth;
        float f11 = fM39248b / f10;
        float f12 = intrinsicHeight;
        float f13 = fM39242a / f12;
        ImageView.ScaleType scaleType = this.f35703C;
        if (scaleType == ImageView.ScaleType.CENTER) {
            this.f35715k.postTranslate((fM39248b - f10) / 2.0f, (fM39242a - f12) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            float fMax = Math.max(f11, f13);
            this.f35715k.postScale(fMax, fMax);
            this.f35715k.postTranslate((fM39248b - (f10 * fMax)) / 2.0f, (fM39242a - (f12 * fMax)) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            float fMin = Math.min(1.0f, Math.min(f11, f13));
            this.f35715k.postScale(fMin, fMin);
            this.f35715k.postTranslate((fM39248b - (f10 * fMin)) / 2.0f, (fM39242a - (f12 * fMin)) / 2.0f);
        } else {
            RectF rectF = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, f10, f12);
            RectF rectF2 = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, fM39248b, fM39242a);
            if (((int) this.f35701A) % 180 != 0) {
                rectF = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, f12, f10);
            }
            int i10 = d.f35734a[this.f35703C.ordinal()];
            if (i10 == 1) {
                this.f35715k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            } else if (i10 == 2) {
                this.f35715k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
            } else if (i10 == 3) {
                this.f35715k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
            } else if (i10 == 4) {
                this.f35715k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            }
        }
        m39271o();
    }

    /* JADX INFO: renamed from: b */
    private void m39251b(Matrix matrix) {
        RectF rectFM39244a;
        this.f35712h.setImageMatrix(matrix);
        if (this.f35720p == null || (rectFM39244a = m39244a(matrix)) == null) {
            return;
        }
        this.f35720p.m39235a(rectFM39244a);
    }

    /* JADX INFO: renamed from: k */
    private void m39263k() {
        f fVar = this.f35729y;
        if (fVar != null) {
            fVar.m39309a();
            this.f35729y = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m39265l() {
        if (m39267m()) {
            m39251b(m39269n());
        }
    }

    /* JADX INFO: renamed from: m */
    private boolean m39267m() {
        float f10;
        float f11;
        RectF rectFM39244a = m39244a(m39269n());
        if (rectFM39244a == null) {
            return false;
        }
        float fHeight = rectFM39244a.height();
        float fWidth = rectFM39244a.width();
        float fM39242a = m39242a(this.f35712h);
        float f12 = LlmConfig.TEMPERATURE_MIN;
        if (fHeight <= fM39242a) {
            int i10 = d.f35734a[this.f35703C.ordinal()];
            if (i10 != 2) {
                f11 = (i10 != 3 ? (fM39242a - fHeight) / 2.0f : fM39242a - fHeight) - rectFM39244a.top;
            } else {
                f10 = rectFM39244a.top;
                f11 = -f10;
            }
        } else {
            f10 = rectFM39244a.top;
            if (f10 > LlmConfig.TEMPERATURE_MIN) {
                f11 = -f10;
            } else {
                float f13 = rectFM39244a.bottom;
                f11 = f13 < fM39242a ? fM39242a - f13 : 0.0f;
            }
        }
        float fM39248b = m39248b(this.f35712h);
        if (fWidth <= fM39248b) {
            int i11 = d.f35734a[this.f35703C.ordinal()];
            if (i11 != 2) {
                f12 = (i11 != 3 ? (fM39248b - fWidth) / 2.0f : fM39248b - fWidth) - rectFM39244a.left;
            } else {
                f12 = -rectFM39244a.left;
            }
            this.f35730z = 2;
        } else {
            float f14 = rectFM39244a.left;
            if (f14 > LlmConfig.TEMPERATURE_MIN) {
                this.f35730z = 0;
                f12 = -f14;
            } else {
                float f15 = rectFM39244a.right;
                if (f15 < fM39248b) {
                    f12 = fM39248b - f15;
                    this.f35730z = 1;
                } else {
                    this.f35730z = -1;
                }
            }
        }
        this.f35717m.postTranslate(f12, f11);
        return true;
    }

    /* JADX INFO: renamed from: n */
    private Matrix m39269n() {
        this.f35716l.set(this.f35715k);
        this.f35716l.postConcat(this.f35717m);
        return this.f35716l;
    }

    /* JADX INFO: renamed from: o */
    private void m39271o() {
        this.f35717m.reset();
        m39301d(this.f35701A);
        m39251b(m39269n());
        m39267m();
    }

    /* JADX INFO: renamed from: c */
    public void m39299c(float f10) {
        C7464l.m39312a(f10, this.f35708d, this.f35709e);
        this.f35707c = f10;
    }

    /* JADX INFO: renamed from: d */
    public void m39301d(float f10) {
        this.f35717m.postRotate(f10 % 360.0f);
        m39265l();
    }

    /* JADX INFO: renamed from: e */
    public void m39303e(float f10) {
        this.f35717m.setRotate(f10 % 360.0f);
        m39265l();
    }

    /* JADX INFO: renamed from: f */
    public float m39304f() {
        return (float) Math.sqrt(((float) Math.pow(m39241a(this.f35717m, 0), 2.0d)) + ((float) Math.pow(m39241a(this.f35717m, 3), 2.0d)));
    }

    /* JADX INFO: renamed from: h */
    public void m39307h() {
        if (this.f35702B) {
            m39247a(this.f35712h.getDrawable());
        } else {
            m39271o();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (i10 == i14 && i11 == i15 && i12 == i16 && i13 == i17) {
            return;
        }
        m39247a(this.f35712h.getDrawable());
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00af  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        C7454b c7454b;
        GestureDetector gestureDetector;
        boolean zM39231b;
        boolean zM39229a;
        boolean z11;
        boolean z12;
        RectF rectFM39278a;
        boolean z13 = false;
        if (!this.f35702B || !C7464l.m39314a((ImageView) view)) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                if (m39304f() < this.f35707c) {
                    RectF rectFM39278a2 = m39278a();
                    if (rectFM39278a2 != null) {
                        view.post(new e(m39304f(), this.f35707c, rectFM39278a2.centerX(), rectFM39278a2.centerY()));
                        z10 = true;
                    }
                } else if (m39304f() > this.f35709e && (rectFM39278a = m39278a()) != null) {
                    view.post(new e(m39304f(), this.f35709e, rectFM39278a.centerX(), rectFM39278a.centerY()));
                    z10 = true;
                }
            }
            c7454b = this.f35714j;
            if (c7454b != null) {
                zM39231b = c7454b.m39231b();
                zM39229a = this.f35714j.m39229a();
                boolean zM39230a = this.f35714j.m39230a(motionEvent);
                if (!zM39231b || this.f35714j.m39231b()) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (!zM39229a || this.f35714j.m39229a()) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (z11 && z12) {
                    z13 = true;
                }
                this.f35711g = z13;
                z10 = zM39230a;
            }
            gestureDetector = this.f35713i;
            if (gestureDetector == null && gestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
            return z10;
        }
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        m39263k();
        z10 = false;
        c7454b = this.f35714j;
        if (c7454b != null) {
            zM39231b = c7454b.m39231b();
            zM39229a = this.f35714j.m39229a();
            boolean zM39230a2 = this.f35714j.m39230a(motionEvent);
            if (zM39231b) {
                z11 = false;
            } else {
                z11 = false;
            }
            if (zM39229a) {
                z12 = false;
            } else {
                z12 = false;
            }
            if (z11) {
                z13 = true;
            }
            this.f35711g = z13;
            z10 = zM39230a2;
        }
        gestureDetector = this.f35713i;
        if (gestureDetector == null) {
        }
        return z10;
    }

    /* JADX INFO: renamed from: g */
    public ImageView.ScaleType m39306g() {
        return this.f35703C;
    }

    /* JADX INFO: renamed from: c */
    public float m39298c() {
        return this.f35709e;
    }

    /* JADX INFO: renamed from: d */
    public float m39300d() {
        return this.f35708d;
    }

    /* JADX INFO: renamed from: e */
    public float m39302e() {
        return this.f35707c;
    }

    /* JADX INFO: renamed from: b */
    public void m39296b(float f10) {
        C7464l.m39312a(this.f35707c, f10, this.f35709e);
        this.f35708d = f10;
    }

    /* JADX INFO: renamed from: b */
    public void m39297b(boolean z10) {
        this.f35702B = z10;
        m39307h();
    }

    /* JADX INFO: renamed from: b */
    public Matrix m39295b() {
        return this.f35716l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public int m39248b(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    /* JADX INFO: renamed from: f */
    public void m39305f(float f10) {
        m39281a(f10, false);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.widget.photoview.k$f */
    public class f implements Runnable {

        /* JADX INFO: renamed from: a */
        private final OverScroller f35741a;

        /* JADX INFO: renamed from: b */
        private int f35742b;

        /* JADX INFO: renamed from: c */
        private int f35743c;

        public f(Context context) {
            this.f35741a = new OverScroller(context);
        }

        /* JADX INFO: renamed from: a */
        public void m39310a(int i10, int i11, int i12, int i13) {
            int i14;
            int iRound;
            int i15;
            int iRound2;
            RectF rectFM39278a = ViewOnTouchListenerC7463k.this.m39278a();
            if (rectFM39278a == null) {
                return;
            }
            int iRound3 = Math.round(-rectFM39278a.left);
            float f10 = i10;
            if (f10 < rectFM39278a.width()) {
                iRound = Math.round(rectFM39278a.width() - f10);
                i14 = 0;
            } else {
                i14 = iRound3;
                iRound = i14;
            }
            int iRound4 = Math.round(-rectFM39278a.top);
            float f11 = i11;
            if (f11 < rectFM39278a.height()) {
                iRound2 = Math.round(rectFM39278a.height() - f11);
                i15 = 0;
            } else {
                i15 = iRound4;
                iRound2 = i15;
            }
            this.f35742b = iRound3;
            this.f35743c = iRound4;
            if (iRound3 == iRound && iRound4 == iRound2) {
                return;
            }
            this.f35741a.fling(iRound3, iRound4, i12, i13, i14, iRound, i15, iRound2, 0, 0);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f35741a.isFinished() && this.f35741a.computeScrollOffset()) {
                int currX = this.f35741a.getCurrX();
                int currY = this.f35741a.getCurrY();
                ViewOnTouchListenerC7463k.this.f35717m.postTranslate(this.f35742b - currX, this.f35743c - currY);
                ViewOnTouchListenerC7463k.this.m39265l();
                this.f35742b = currX;
                this.f35743c = currY;
                C7453a.m39223a(ViewOnTouchListenerC7463k.this.f35712h, this);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m39309a() {
            this.f35741a.forceFinished(true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.widget.photoview.k$a */
    public class a implements InterfaceC7455c {
        public a() {
        }

        @Override // com.baidu.navisdk.widget.photoview.InterfaceC7455c
        /* JADX INFO: renamed from: a */
        public void mo39232a(float f10, float f11) {
            if (ViewOnTouchListenerC7463k.this.f35714j.m39231b()) {
                return;
            }
            if (ViewOnTouchListenerC7463k.this.f35728x != null) {
                ViewOnTouchListenerC7463k.this.f35728x.m39239a(f10, f11);
            }
            ViewOnTouchListenerC7463k.this.f35717m.postTranslate(f10, f11);
            ViewOnTouchListenerC7463k.this.m39265l();
            ViewParent parent = ViewOnTouchListenerC7463k.this.f35712h.getParent();
            if (!ViewOnTouchListenerC7463k.this.f35710f || ViewOnTouchListenerC7463k.this.f35714j.m39231b() || ViewOnTouchListenerC7463k.this.f35711g) {
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            } else if ((ViewOnTouchListenerC7463k.this.f35730z == 2 || ((ViewOnTouchListenerC7463k.this.f35730z == 0 && f10 >= 1.0f) || (ViewOnTouchListenerC7463k.this.f35730z == 1 && f10 <= -1.0f))) && parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        }

        @Override // com.baidu.navisdk.widget.photoview.InterfaceC7455c
        /* JADX INFO: renamed from: a */
        public void mo39234a(float f10, float f11, float f12, float f13) {
            ViewOnTouchListenerC7463k viewOnTouchListenerC7463k = ViewOnTouchListenerC7463k.this;
            viewOnTouchListenerC7463k.f35729y = viewOnTouchListenerC7463k.new f(viewOnTouchListenerC7463k.f35712h.getContext());
            f fVar = ViewOnTouchListenerC7463k.this.f35729y;
            ViewOnTouchListenerC7463k viewOnTouchListenerC7463k2 = ViewOnTouchListenerC7463k.this;
            int iM39248b = viewOnTouchListenerC7463k2.m39248b(viewOnTouchListenerC7463k2.f35712h);
            ViewOnTouchListenerC7463k viewOnTouchListenerC7463k3 = ViewOnTouchListenerC7463k.this;
            fVar.m39310a(iM39248b, viewOnTouchListenerC7463k3.m39242a(viewOnTouchListenerC7463k3.f35712h), (int) f12, (int) f13);
            ViewOnTouchListenerC7463k.this.f35712h.post(ViewOnTouchListenerC7463k.this.f35729y);
        }

        @Override // com.baidu.navisdk.widget.photoview.InterfaceC7455c
        /* JADX INFO: renamed from: a */
        public void mo39233a(float f10, float f11, float f12) {
            if (ViewOnTouchListenerC7463k.this.m39304f() < ViewOnTouchListenerC7463k.this.f35709e || f10 < 1.0f) {
                if (ViewOnTouchListenerC7463k.this.m39304f() > ViewOnTouchListenerC7463k.this.f35707c || f10 > 1.0f) {
                    if (ViewOnTouchListenerC7463k.this.f35726v != null) {
                        ViewOnTouchListenerC7463k.this.f35726v.m39238a(f10, f11, f12);
                    }
                    ViewOnTouchListenerC7463k.this.f35717m.postScale(f10, f10, f11, f12);
                    ViewOnTouchListenerC7463k.this.m39265l();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m39283a(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f35713i.setOnDoubleTapListener(onDoubleTapListener);
    }

    /* JADX INFO: renamed from: a */
    public void m39290a(InterfaceC7459g interfaceC7459g) {
        this.f35726v = interfaceC7459g;
    }

    /* JADX INFO: renamed from: a */
    public void m39291a(InterfaceC7460h interfaceC7460h) {
        this.f35727w = interfaceC7460h;
    }

    /* JADX INFO: renamed from: a */
    public RectF m39278a() {
        m39267m();
        return m39244a(m39269n());
    }

    /* JADX INFO: renamed from: a */
    public void m39294a(boolean z10) {
        this.f35710f = z10;
    }

    /* JADX INFO: renamed from: a */
    public void m39279a(float f10) {
        C7464l.m39312a(this.f35707c, this.f35708d, f10);
        this.f35709e = f10;
    }

    /* JADX INFO: renamed from: a */
    public void m39285a(View.OnLongClickListener onLongClickListener) {
        this.f35725u = onLongClickListener;
    }

    /* JADX INFO: renamed from: a */
    public void m39284a(View.OnClickListener onClickListener) {
        this.f35724t = onClickListener;
    }

    /* JADX INFO: renamed from: a */
    public void m39287a(InterfaceC7456d interfaceC7456d) {
        this.f35720p = interfaceC7456d;
    }

    /* JADX INFO: renamed from: a */
    public void m39289a(InterfaceC7458f interfaceC7458f) {
        this.f35721q = interfaceC7458f;
    }

    /* JADX INFO: renamed from: a */
    public void m39288a(InterfaceC7457e interfaceC7457e) {
        this.f35722r = interfaceC7457e;
    }

    /* JADX INFO: renamed from: a */
    public void m39293a(InterfaceC7462j interfaceC7462j) {
        this.f35723s = interfaceC7462j;
    }

    /* JADX INFO: renamed from: a */
    public void m39292a(InterfaceC7461i interfaceC7461i) {
        this.f35728x = interfaceC7461i;
    }

    /* JADX INFO: renamed from: a */
    public void m39281a(float f10, boolean z10) {
        m39280a(f10, this.f35712h.getRight() / 2, this.f35712h.getBottom() / 2, z10);
    }

    /* JADX INFO: renamed from: a */
    public void m39280a(float f10, float f11, float f12, boolean z10) {
        if (f10 < this.f35707c || f10 > this.f35709e) {
            C16412h0.m82600a("Scale must be within the range of minScale and maxScale");
        } else if (z10) {
            this.f35712h.post(new e(m39304f(), f10, f11, f12));
        } else {
            this.f35717m.setScale(f10, f10, f11, f12);
            m39265l();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m39286a(ImageView.ScaleType scaleType) {
        if (!C7464l.m39313a(scaleType) || scaleType == this.f35703C) {
            return;
        }
        this.f35703C = scaleType;
        m39307h();
    }

    /* JADX INFO: renamed from: a */
    public void m39282a(int i10) {
        this.f35706b = i10;
    }

    /* JADX INFO: renamed from: a */
    private float m39241a(Matrix matrix, int i10) {
        matrix.getValues(this.f35719o);
        return this.f35719o[i10];
    }

    /* JADX INFO: renamed from: a */
    private RectF m39244a(Matrix matrix) {
        Drawable drawable = this.f35712h.getDrawable();
        if (drawable == null) {
            return null;
        }
        this.f35718n.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.f35718n);
        return this.f35718n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public int m39242a(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }
}
