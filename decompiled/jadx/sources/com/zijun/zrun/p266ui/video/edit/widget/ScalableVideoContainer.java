package com.zijun.zrun.p266ui.video.edit.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.FrameLayout;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.p266ui.video.edit.widget.ScalableVideoContainer;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16572q;
import p467lq.C15836a;
import p739xn.C20221e0;
import p739xn.C20232n;
import to.C18912h;

/* JADX INFO: loaded from: classes5.dex */
public final class ScalableVideoContainer extends FrameLayout {

    /* JADX INFO: renamed from: o */
    public static final C12863a f72645o = new C12863a(null);

    /* JADX INFO: renamed from: a */
    public float f72646a;

    /* JADX INFO: renamed from: b */
    public float f72647b;

    /* JADX INFO: renamed from: c */
    public float f72648c;

    /* JADX INFO: renamed from: d */
    public float f72649d;

    /* JADX INFO: renamed from: e */
    public float f72650e;

    /* JADX INFO: renamed from: f */
    public float f72651f;

    /* JADX INFO: renamed from: g */
    public float f72652g;

    /* JADX INFO: renamed from: h */
    public float f72653h;

    /* JADX INFO: renamed from: i */
    public int f72654i;

    /* JADX INFO: renamed from: j */
    public int f72655j;

    /* JADX INFO: renamed from: k */
    public boolean f72656k;

    /* JADX INFO: renamed from: l */
    public final ScaleGestureDetector f72657l;

    /* JADX INFO: renamed from: m */
    public final GestureDetector f72658m;

    /* JADX INFO: renamed from: n */
    public InterfaceC16572q<? super Float, ? super Float, ? super Float, C20221e0> f72659n;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.widget.ScalableVideoContainer$b */
    public static final class C12864b extends GestureDetector.SimpleOnGestureListener {
        public C12864b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            motionEvent2.getClass();
            ScalableVideoContainer.this.f72647b -= f10;
            ScalableVideoContainer.this.f72648c -= f11;
            ScalableVideoContainer.this.m69575m();
            ScalableVideoContainer.this.m69574l();
            InterfaceC16572q<Float, Float, Float, C20221e0> onTransformChangedListener = ScalableVideoContainer.this.getOnTransformChangedListener();
            if (onTransformChangedListener == null) {
                return true;
            }
            onTransformChangedListener.invoke(Float.valueOf(ScalableVideoContainer.this.f72646a), Float.valueOf(ScalableVideoContainer.this.f72647b), Float.valueOf(ScalableVideoContainer.this.f72648c));
            return true;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.widget.ScalableVideoContainer$c */
    public static final class C12865c extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public C12865c() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            scaleGestureDetector.getClass();
            float fM91899k = C18912h.m91899k(ScalableVideoContainer.this.f72646a * scaleGestureDetector.getScaleFactor(), ScalableVideoContainer.this.f72649d, ScalableVideoContainer.this.f72650e);
            if (fM91899k == ScalableVideoContainer.this.f72646a) {
                return true;
            }
            ScalableVideoContainer.this.f72646a = fM91899k;
            ScalableVideoContainer.this.m69575m();
            ScalableVideoContainer.this.m69574l();
            InterfaceC16572q<Float, Float, Float, C20221e0> onTransformChangedListener = ScalableVideoContainer.this.getOnTransformChangedListener();
            if (onTransformChangedListener == null) {
                return true;
            }
            onTransformChangedListener.invoke(Float.valueOf(ScalableVideoContainer.this.f72646a), Float.valueOf(ScalableVideoContainer.this.f72647b), Float.valueOf(ScalableVideoContainer.this.f72648c));
            return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScalableVideoContainer(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        this.f72646a = 1.0f;
        this.f72649d = 1.0f;
        this.f72650e = 5.0f;
        this.f72656k = true;
        this.f72657l = new ScaleGestureDetector(context, new C12865c());
        this.f72658m = new GestureDetector(context, new C12864b());
        setClickable(true);
    }

    /* JADX INFO: renamed from: a */
    public static void m69563a(ScalableVideoContainer scalableVideoContainer) {
        scalableVideoContainer.m69576n();
    }

    private final C20232n<Float, Float> getVideoBaseDisplaySize() {
        int i10;
        int i11;
        float width = getWidth();
        float height = getHeight();
        Float fValueOf = Float.valueOf(LlmConfig.TEMPERATURE_MIN);
        if (width <= LlmConfig.TEMPERATURE_MIN || height <= LlmConfig.TEMPERATURE_MIN || (i10 = this.f72654i) <= 0 || (i11 = this.f72655j) <= 0) {
            return new C20232n<>(fValueOf, fValueOf);
        }
        float f10 = i10 / i11;
        if (f10 > width / height) {
            float f11 = width / f10;
            C15836a.f84054a.m80962q("ScalableVideoContainer").mo80953a("横屏视频: container=" + width + "x" + height + ", display=" + width + "x" + f11, new Object[0]);
            return new C20232n<>(Float.valueOf(width), Float.valueOf(f11));
        }
        float f12 = f10 * height;
        C15836a.f84054a.m80962q("ScalableVideoContainer").mo80953a("竖屏视频: container=" + width + "x" + height + ", display=" + f12 + "x" + height, new Object[0]);
        return new C20232n<>(Float.valueOf(f12), Float.valueOf(height));
    }

    public final InterfaceC16572q<Float, Float, Float, C20221e0> getOnTransformChangedListener() {
        return this.f72659n;
    }

    /* JADX INFO: renamed from: l */
    public final void m69574l() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            childAt.setScaleX(this.f72646a);
            childAt.setScaleY(this.f72646a);
            childAt.setTranslationX(this.f72647b);
            childAt.setTranslationY(this.f72648c);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m69575m() {
        if (this.f72651f <= LlmConfig.TEMPERATURE_MIN || this.f72654i <= 0 || this.f72655j <= 0 || getWidth() <= 0) {
            return;
        }
        C20232n<Float, Float> videoBaseDisplaySize = getVideoBaseDisplaySize();
        float fFloatValue = videoBaseDisplaySize.m95608c().floatValue();
        float fFloatValue2 = videoBaseDisplaySize.m95609d().floatValue();
        if (fFloatValue <= LlmConfig.TEMPERATURE_MIN || fFloatValue2 <= LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float f10 = this.f72646a;
        float f11 = fFloatValue * f10;
        float f12 = fFloatValue2 * f10;
        float f13 = 2;
        float f14 = f11 / f13;
        float f15 = this.f72647b;
        float f16 = (width - f14) + f15;
        float f17 = width + f14 + f15;
        float f18 = f12 / f13;
        float f19 = this.f72648c;
        float f20 = (height - f18) + f19;
        float f21 = height + f18 + f19;
        float f22 = this.f72652g;
        float f23 = this.f72651f;
        float f24 = f22 - f23;
        float f25 = f22 + f23;
        float f26 = this.f72653h;
        float f27 = f26 - f23;
        float f28 = f26 + f23;
        if (f16 > f24) {
            this.f72647b = f15 - (f16 - f24);
        }
        if (f17 < f25) {
            this.f72647b += f25 - f17;
        }
        if (f20 > f27) {
            this.f72648c = f19 - (f20 - f27);
        }
        if (f21 < f28) {
            this.f72648c += f28 - f21;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m69576n() {
        if (this.f72651f <= LlmConfig.TEMPERATURE_MIN || this.f72654i <= 0 || this.f72655j <= 0 || getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        C20232n<Float, Float> videoBaseDisplaySize = getVideoBaseDisplaySize();
        float fFloatValue = videoBaseDisplaySize.m95608c().floatValue();
        float fFloatValue2 = videoBaseDisplaySize.m95609d().floatValue();
        if (fFloatValue <= LlmConfig.TEMPERATURE_MIN || fFloatValue2 <= LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        float f10 = this.f72651f * 2;
        boolean z10 = this.f72655j > this.f72654i;
        float f11 = z10 ? fFloatValue : fFloatValue2;
        float fM91891c = C18912h.m91891c(f10 / C18912h.m91891c(f11, 1.0f), 0.1f);
        this.f72649d = fM91891c;
        this.f72650e = Math.max(fM91891c, 1.0f) * 5.0f;
        C15836a.f84054a.m80962q("ScalableVideoContainer").mo80953a("计算最小缩放: baseDisplay=" + fFloatValue + "x" + fFloatValue2 + ", circleDiameter=" + f10 + ", isPortrait=" + z10 + ", targetEdge=" + f11 + ", minScale=" + fM91891c, new Object[0]);
        if (this.f72656k) {
            this.f72646a = this.f72649d;
            this.f72656k = false;
        } else {
            float f12 = this.f72646a;
            float f13 = this.f72649d;
            if (f12 < f13) {
                this.f72646a = f13;
            } else {
                float f14 = this.f72650e;
                if (f12 > f14) {
                    this.f72646a = f14;
                }
            }
        }
        m69575m();
        m69574l();
        InterfaceC16572q<? super Float, ? super Float, ? super Float, C20221e0> interfaceC16572q = this.f72659n;
        if (interfaceC16572q != null) {
            interfaceC16572q.invoke(Float.valueOf(this.f72646a), Float.valueOf(this.f72647b), Float.valueOf(this.f72648c));
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m69577o(float f10, float f11, float f12) {
        this.f72652g = f10;
        this.f72653h = f11;
        this.f72651f = f12;
        m69576n();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        return true;
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 <= 0 || i11 <= 0) {
            return;
        }
        m69576n();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        boolean zOnTouchEvent = this.f72657l.onTouchEvent(motionEvent);
        if (!this.f72657l.isInProgress()) {
            zOnTouchEvent = this.f72658m.onTouchEvent(motionEvent) || zOnTouchEvent;
        }
        return zOnTouchEvent || super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: p */
    public final void m69578p(int i10, int i11) {
        this.f72654i = i10;
        this.f72655j = i11;
        C15836a.f84054a.m80962q("ScalableVideoContainer").mo80953a("设置视频原始尺寸: " + i10 + "x" + i11, new Object[0]);
        post(new Runnable() { // from class: qn.a
            @Override // java.lang.Runnable
            public final void run() {
                ScalableVideoContainer.m69563a(this.f91560a);
            }
        });
    }

    public final void setMinScale(float f10) {
        this.f72649d = f10;
        float f11 = 5.0f * f10;
        this.f72650e = f11;
        float f12 = this.f72646a;
        if (f12 < f10) {
            this.f72646a = f10;
            m69575m();
            m69574l();
            InterfaceC16572q<? super Float, ? super Float, ? super Float, C20221e0> interfaceC16572q = this.f72659n;
            if (interfaceC16572q != null) {
                interfaceC16572q.invoke(Float.valueOf(this.f72646a), Float.valueOf(this.f72647b), Float.valueOf(this.f72648c));
                return;
            }
            return;
        }
        if (f12 > f11) {
            this.f72646a = f11;
            m69575m();
            m69574l();
            InterfaceC16572q<? super Float, ? super Float, ? super Float, C20221e0> interfaceC16572q2 = this.f72659n;
            if (interfaceC16572q2 != null) {
                interfaceC16572q2.invoke(Float.valueOf(this.f72646a), Float.valueOf(this.f72647b), Float.valueOf(this.f72648c));
            }
        }
    }

    public final void setOnTransformChangedListener(InterfaceC16572q<? super Float, ? super Float, ? super Float, C20221e0> interfaceC16572q) {
        this.f72659n = interfaceC16572q;
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.widget.ScalableVideoContainer$a */
    public static final class C12863a {
        public /* synthetic */ C12863a(C15509j c15509j) {
            this();
        }

        public C12863a() {
        }
    }

    public /* synthetic */ ScalableVideoContainer(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScalableVideoContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }
}
