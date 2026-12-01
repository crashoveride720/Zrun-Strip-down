package androidx.camera.view;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Rational;
import android.util.Size;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.camera.core.ImageCapture;
import androidx.camera.view.PreviewView;
import androidx.camera.view.internal.compat.quirk.SurfaceViewNotCroppedByParentQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewStretchedQuirk;
import androidx.core.view.C0762c1;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1014a0;
import androidx.room.C1207l0;
import com.baidu.p055ar.C2968b0;
import com.baidu.p055ar.C3091e0;
import java.util.concurrent.atomic.AtomicReference;
import p022b0.InterfaceC1364f0;
import p022b0.InterfaceC1368g0;
import p038c0.C2082p;
import p038c0.C2083q;
import p402j1.C14715a;
import p629t0.AbstractC18564a;
import p629t0.C18570g;
import p629t0.C18574k;
import p629t0.C18577n;
import p645u0.C18919a;
import p669v0.C19172b;
import p690w0.C19642a;
import p742y.AbstractC20315k1;
import p742y.C20303h1;
import p742y.C20308i2;
import p742y.C20316k2;
import p742y.C20332p1;

/* JADX INFO: loaded from: classes.dex */
public final class PreviewView extends FrameLayout {

    /* JADX INFO: renamed from: o */
    public static final EnumC0690c f2943o = EnumC0690c.PERFORMANCE;

    /* JADX INFO: renamed from: a */
    public EnumC0690c f2944a;

    /* JADX INFO: renamed from: b */
    public AbstractC0695c f2945b;

    /* JADX INFO: renamed from: c */
    public final C18577n f2946c;

    /* JADX INFO: renamed from: d */
    public final C0694b f2947d;

    /* JADX INFO: renamed from: e */
    public boolean f2948e;

    /* JADX INFO: renamed from: f */
    public final C1014a0<EnumC0692e> f2949f;

    /* JADX INFO: renamed from: g */
    public final AtomicReference<C0693a> f2950g;

    /* JADX INFO: renamed from: h */
    public C18574k f2951h;

    /* JADX INFO: renamed from: i */
    public final C18919a f2952i;

    /* JADX INFO: renamed from: j */
    public InterfaceC1364f0 f2953j;

    /* JADX INFO: renamed from: k */
    public MotionEvent f2954k;

    /* JADX INFO: renamed from: l */
    public final C0689b f2955l;

    /* JADX INFO: renamed from: m */
    public final View.OnLayoutChangeListener f2956m;

    /* JADX INFO: renamed from: n */
    public final C20332p1.c f2957n;

    /* JADX INFO: renamed from: androidx.camera.view.PreviewView$a */
    public class C0688a implements C20332p1.c {
        public C0688a() {
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m3184c(C0688a c0688a, C0693a c0693a, InterfaceC1368g0 interfaceC1368g0) {
            if (C18570g.m89983a(PreviewView.this.f2950g, c0693a, null)) {
                c0693a.m3202i(EnumC0692e.IDLE);
            }
            c0693a.m3199f();
            interfaceC1368g0.mo7301n().mo7555b(c0693a);
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ void m3185d(C0688a c0688a, InterfaceC1368g0 interfaceC1368g0, C20308i2 c20308i2, C20308i2.h hVar) {
            PreviewView previewView;
            AbstractC0695c abstractC0695c;
            c0688a.getClass();
            C20303h1.m95784a("PreviewView", "Preview transformation info updated. " + hVar);
            PreviewView.this.f2947d.m3222r(hVar, c20308i2.m95813o(), interfaceC1368g0.mo7299k().mo7283d() == 0);
            if (hVar.mo95832d() == -1 || ((abstractC0695c = (previewView = PreviewView.this).f2945b) != null && (abstractC0695c instanceof C0696d))) {
                PreviewView.this.f2948e = true;
            } else {
                previewView.f2948e = false;
            }
            PreviewView.this.m3179c();
        }

        @Override // p742y.C20332p1.c
        /* JADX INFO: renamed from: a */
        public void mo3186a(final C20308i2 c20308i2) {
            if (!C2082p.m8935c()) {
                C14715a.m76426g(PreviewView.this.getContext()).execute(new Runnable() { // from class: t0.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        PreviewView.this.f2957n.mo3186a(c20308i2);
                    }
                });
                return;
            }
            C20303h1.m95784a("PreviewView", "Surface requested by Preview.");
            final InterfaceC1368g0 interfaceC1368g0M95810l = c20308i2.m95810l();
            PreviewView.this.f2953j = interfaceC1368g0M95810l.mo7299k();
            PreviewView.this.f2951h.m89985c(interfaceC1368g0M95810l.mo7293e().mo7203d());
            c20308i2.m95818t(C14715a.m76426g(PreviewView.this.getContext()), new C20308i2.i() { // from class: t0.i
                @Override // p742y.C20308i2.i
                /* JADX INFO: renamed from: a */
                public final void mo78248a(C20308i2.h hVar) {
                    PreviewView.C0688a.m3185d(this.f94378a, interfaceC1368g0M95810l, c20308i2, hVar);
                }
            });
            PreviewView previewView = PreviewView.this;
            if (!PreviewView.m3176d(previewView.f2945b, c20308i2, previewView.f2944a)) {
                PreviewView previewView2 = PreviewView.this;
                boolean zM3177e = PreviewView.m3177e(c20308i2, previewView2.f2944a);
                PreviewView previewView3 = PreviewView.this;
                previewView2.f2945b = zM3177e ? new C0697e(previewView3, previewView3.f2947d) : new C0696d(previewView3, previewView3.f2947d);
            }
            InterfaceC1364f0 interfaceC1364f0Mo7299k = interfaceC1368g0M95810l.mo7299k();
            PreviewView previewView4 = PreviewView.this;
            final C0693a c0693a = new C0693a(interfaceC1364f0Mo7299k, previewView4.f2949f, previewView4.f2945b);
            PreviewView.this.f2950g.set(c0693a);
            interfaceC1368g0M95810l.mo7301n().mo7554a(C14715a.m76426g(PreviewView.this.getContext()), c0693a);
            PreviewView.this.f2945b.mo3230g(c20308i2, new AbstractC0695c.a() { // from class: t0.j
                @Override // androidx.camera.view.AbstractC0695c.a
                /* JADX INFO: renamed from: a */
                public final void mo3233a() {
                    PreviewView.C0688a.m3184c(this.f94381a, c0693a, interfaceC1368g0M95810l);
                }
            });
            PreviewView previewView5 = PreviewView.this;
            if (previewView5.indexOfChild(previewView5.f2946c) == -1) {
                PreviewView previewView6 = PreviewView.this;
                previewView6.addView(previewView6.f2946c);
            }
            PreviewView.this.getClass();
        }
    }

    /* JADX INFO: renamed from: androidx.camera.view.PreviewView$b */
    public class C0689b implements DisplayManager.DisplayListener {
        public C0689b() {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i10) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i10) {
            Display display = PreviewView.this.getDisplay();
            if (display == null || display.getDisplayId() != i10) {
                return;
            }
            PreviewView.this.m3179c();
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i10) {
        }
    }

    /* JADX INFO: renamed from: androidx.camera.view.PreviewView$c */
    public enum EnumC0690c {
        PERFORMANCE(0),
        COMPATIBLE(1);


        /* JADX INFO: renamed from: a */
        public final int f2963a;

        EnumC0690c(int i10) {
            this.f2963a = i10;
        }

        /* JADX INFO: renamed from: b */
        public static EnumC0690c m3188b(int i10) {
            for (EnumC0690c enumC0690c : values()) {
                if (enumC0690c.f2963a == i10) {
                    return enumC0690c;
                }
            }
            C3091e0.m13616a("Unknown implementation mode id ", i10);
            return null;
        }

        /* JADX INFO: renamed from: c */
        public int m3189c() {
            return this.f2963a;
        }
    }

    /* JADX INFO: renamed from: androidx.camera.view.PreviewView$d */
    public enum EnumC0691d {
        FILL_START(0),
        FILL_CENTER(1),
        FILL_END(2),
        FIT_START(3),
        FIT_CENTER(4),
        FIT_END(5);


        /* JADX INFO: renamed from: a */
        public final int f2971a;

        EnumC0691d(int i10) {
            this.f2971a = i10;
        }

        /* JADX INFO: renamed from: b */
        public static EnumC0691d m3191b(int i10) {
            for (EnumC0691d enumC0691d : values()) {
                if (enumC0691d.f2971a == i10) {
                    return enumC0691d;
                }
            }
            C3091e0.m13616a("Unknown scale type id ", i10);
            return null;
        }

        /* JADX INFO: renamed from: c */
        public int m3192c() {
            return this.f2971a;
        }
    }

    /* JADX INFO: renamed from: androidx.camera.view.PreviewView$e */
    public enum EnumC0692e {
        IDLE,
        STREAMING
    }

    public PreviewView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        EnumC0690c enumC0690c = f2943o;
        this.f2944a = enumC0690c;
        C0694b c0694b = new C0694b();
        this.f2947d = c0694b;
        this.f2948e = true;
        this.f2949f = new C1014a0<>(EnumC0692e.IDLE);
        this.f2950g = new AtomicReference<>();
        this.f2951h = new C18574k(c0694b);
        this.f2955l = new C0689b();
        this.f2956m = new View.OnLayoutChangeListener() { // from class: t0.e
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
                PreviewView.m3175a(this.f94374a, view, i12, i13, i14, i15, i16, i17, i18, i19);
            }
        };
        this.f2957n = new C0688a();
        C2082p.m8933a();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.PreviewView, i10, i11);
        C0762c1.m4015m0(this, context, R$styleable.PreviewView, attributeSet, typedArrayObtainStyledAttributes, i10, i11);
        try {
            setScaleType(EnumC0691d.m3191b(typedArrayObtainStyledAttributes.getInteger(R$styleable.PreviewView_scaleType, c0694b.m3212g().m3192c())));
            setImplementationMode(EnumC0690c.m3188b(typedArrayObtainStyledAttributes.getInteger(R$styleable.PreviewView_implementationMode, enumC0690c.m3189c())));
            typedArrayObtainStyledAttributes.recycle();
            this.f2952i = new C18919a(context, new C18919a.b() { // from class: t0.f
            });
            if (getBackground() == null) {
                setBackgroundColor(C14715a.m76421b(getContext(), R.color.black));
            }
            C18577n c18577n = new C18577n(context);
            this.f2946c = c18577n;
            c18577n.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m3175a(PreviewView previewView, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        previewView.getClass();
        if (i12 - i10 == i16 - i14 && i13 - i11 == i17 - i15) {
            return;
        }
        previewView.m3179c();
        previewView.m3178b(true);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m3176d(AbstractC0695c abstractC0695c, C20308i2 c20308i2, EnumC0690c enumC0690c) {
        return (abstractC0695c instanceof C0696d) && !m3177e(c20308i2, enumC0690c);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m3177e(C20308i2 c20308i2, EnumC0690c enumC0690c) {
        boolean zEquals = c20308i2.m95810l().mo7299k().mo7285i().equals("androidx.camera.camera2.legacy");
        boolean z10 = (C19172b.m92668b(SurfaceViewStretchedQuirk.class) == null && C19172b.m92668b(SurfaceViewNotCroppedByParentQuirk.class) == null) ? false : true;
        if (zEquals || z10) {
            return true;
        }
        int iOrdinal = enumC0690c.ordinal();
        if (iOrdinal == 0) {
            return false;
        }
        if (iOrdinal == 1) {
            return true;
        }
        C2968b0.m13077a("Invalid implementation mode: ", enumC0690c);
        return false;
    }

    private DisplayManager getDisplayManager() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return (DisplayManager) context.getApplicationContext().getSystemService("display");
    }

    private ImageCapture.InterfaceC0661g getScreenFlashInternal() {
        return this.f2946c.getScreenFlash();
    }

    private int getViewPortScaleType() {
        int iOrdinal = getScaleType().ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i10 = 1;
        if (iOrdinal != 1) {
            i10 = 2;
            if (iOrdinal != 2) {
                i10 = 3;
                if (iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                    C1207l0.m6522a("Unexpected scale type: ", getScaleType());
                    return 0;
                }
            }
        }
        return i10;
    }

    private void setScreenFlashUiInfo(ImageCapture.InterfaceC0661g interfaceC0661g) {
        C20303h1.m95784a("PreviewView", "setScreenFlashUiInfo: mCameraController is null!");
    }

    /* JADX INFO: renamed from: b */
    public final void m3178b(boolean z10) {
        C2082p.m8933a();
        getViewPort();
    }

    /* JADX INFO: renamed from: c */
    public void m3179c() {
        C2082p.m8933a();
        if (this.f2945b != null) {
            m3182h();
            this.f2945b.m3231h();
        }
        this.f2951h.m89984b(new Size(getWidth(), getHeight()), getLayoutDirection());
    }

    /* JADX INFO: renamed from: f */
    public final void m3180f() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.registerDisplayListener(this.f2955l, new Handler(Looper.getMainLooper()));
    }

    /* JADX INFO: renamed from: g */
    public final void m3181g() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.unregisterDisplayListener(this.f2955l);
    }

    public Bitmap getBitmap() {
        C2082p.m8933a();
        AbstractC0695c abstractC0695c = this.f2945b;
        if (abstractC0695c == null) {
            return null;
        }
        return abstractC0695c.m3224a();
    }

    public AbstractC18564a getController() {
        C2082p.m8933a();
        return null;
    }

    public EnumC0690c getImplementationMode() {
        C2082p.m8933a();
        return this.f2944a;
    }

    public AbstractC20315k1 getMeteringPointFactory() {
        C2082p.m8933a();
        return this.f2951h;
    }

    public C19642a getOutputTransform() {
        Matrix matrixM3215j;
        C2082p.m8933a();
        try {
            matrixM3215j = this.f2947d.m3215j(new Size(getWidth(), getHeight()), getLayoutDirection());
        } catch (IllegalStateException unused) {
            matrixM3215j = null;
        }
        Rect rectM3214i = this.f2947d.m3214i();
        if (matrixM3215j == null || rectM3214i == null) {
            C20303h1.m95784a("PreviewView", "Transform info is not ready");
            return null;
        }
        matrixM3215j.preConcat(C2083q.m8938b(rectM3214i));
        if (this.f2945b instanceof C0697e) {
            matrixM3215j.postConcat(getMatrix());
        } else if (!getMatrix().isIdentity()) {
            C20303h1.m95795l("PreviewView", "PreviewView needs to be in COMPATIBLE mode for the transform to work correctly.");
        }
        return new C19642a(matrixM3215j, new Size(rectM3214i.width(), rectM3214i.height()));
    }

    public AbstractC1063x<EnumC0692e> getPreviewStreamState() {
        return this.f2949f;
    }

    public EnumC0691d getScaleType() {
        C2082p.m8933a();
        return this.f2947d.m3212g();
    }

    public ImageCapture.InterfaceC0661g getScreenFlash() {
        return getScreenFlashInternal();
    }

    public Matrix getSensorToViewTransform() {
        C2082p.m8933a();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        return this.f2947d.m3213h(new Size(getWidth(), getHeight()), getLayoutDirection());
    }

    public C20332p1.c getSurfaceProvider() {
        C2082p.m8933a();
        return this.f2957n;
    }

    @SuppressLint({"WrongConstant"})
    public C20316k2 getViewPort(int i10) {
        C2082p.m8933a();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        return new C20316k2.a(new Rational(getWidth(), getHeight()), i10).m95882c(getViewPortScaleType()).m95881b(getLayoutDirection()).m95880a();
    }

    /* JADX INFO: renamed from: h */
    public void m3182h() {
        Display display;
        InterfaceC1364f0 interfaceC1364f0;
        if (!this.f2948e || (display = getDisplay()) == null || (interfaceC1364f0 = this.f2953j) == null) {
            return;
        }
        this.f2947d.m3220o(interfaceC1364f0.mo7286j(display.getRotation()), display.getRotation());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m3180f();
        addOnLayoutChangeListener(this.f2956m);
        AbstractC0695c abstractC0695c = this.f2945b;
        if (abstractC0695c != null) {
            abstractC0695c.mo3227d();
        }
        m3178b(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.f2956m);
        AbstractC0695c abstractC0695c = this.f2945b;
        if (abstractC0695c != null) {
            abstractC0695c.mo3228e();
        }
        m3181g();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean performClick() {
        this.f2954k = null;
        return super.performClick();
    }

    public void setController(AbstractC18564a abstractC18564a) {
        C2082p.m8933a();
        m3178b(false);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public void setImplementationMode(EnumC0690c enumC0690c) {
        C2082p.m8933a();
        this.f2944a = enumC0690c;
        EnumC0690c enumC0690c2 = EnumC0690c.PERFORMANCE;
    }

    public void setScaleType(EnumC0691d enumC0691d) {
        C2082p.m8933a();
        this.f2947d.m3221q(enumC0691d);
        m3179c();
        m3178b(false);
    }

    public void setScreenFlashOverlayColor(int i10) {
        this.f2946c.setBackgroundColor(i10);
    }

    public void setScreenFlashWindow(Window window) {
        C2082p.m8933a();
        this.f2946c.setScreenFlashWindow(window);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public C20316k2 getViewPort() {
        C2082p.m8933a();
        if (getDisplay() == null) {
            return null;
        }
        return getViewPort(getDisplay().getRotation());
    }

    public PreviewView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PreviewView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public PreviewView(Context context) {
        this(context, null);
    }
}
