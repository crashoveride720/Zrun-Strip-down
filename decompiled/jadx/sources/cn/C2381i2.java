package cn;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.zijun.voicelib.llm.LlmConfig;
import fo.C13782b;
import fo.InterfaceC13781a;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p467lq.C15836a;
import p739xn.C20221e0;

/* JADX INFO: renamed from: cn.i2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2381i2 extends AppCompatImageView {

    /* JADX INFO: renamed from: s */
    public static final a f10942s = new a(null);

    /* JADX INFO: renamed from: c */
    public d f10943c;

    /* JADX INFO: renamed from: d */
    public final PointF f10944d;

    /* JADX INFO: renamed from: e */
    public final PointF f10945e;

    /* JADX INFO: renamed from: f */
    public Runnable f10946f;

    /* JADX INFO: renamed from: g */
    public final long f10947g;

    /* JADX INFO: renamed from: h */
    public InterfaceC16556a<C20221e0> f10948h;

    /* JADX INFO: renamed from: i */
    public boolean f10949i;

    /* JADX INFO: renamed from: j */
    public final Matrix f10950j;

    /* JADX INFO: renamed from: k */
    public final Matrix f10951k;

    /* JADX INFO: renamed from: l */
    public float f10952l;

    /* JADX INFO: renamed from: m */
    public boolean f10953m;

    /* JADX INFO: renamed from: n */
    public final ScaleGestureDetector f10954n;

    /* JADX INFO: renamed from: o */
    public InterfaceC16571p<? super Float, ? super Float, Boolean> f10955o;

    /* JADX INFO: renamed from: p */
    public InterfaceC16556a<C20221e0> f10956p;

    /* JADX INFO: renamed from: q */
    public InterfaceC16556a<C20221e0> f10957q;

    /* JADX INFO: renamed from: r */
    public boolean f10958r;

    /* JADX INFO: renamed from: cn.i2$b */
    public final class b extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public b() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            scaleGestureDetector.getClass();
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            C2381i2.this.f10950j.set(C2381i2.this.f10951k);
            C2381i2.this.f10950j.postScale(scaleFactor, scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
            float currentScale = C2381i2.this.getCurrentScale();
            float f10 = C2381i2.this.f10952l * 0.3f;
            float f11 = C2381i2.this.f10952l * 3.0f;
            if (currentScale < f10 || currentScale > f11 || !C2381i2.this.m10064p()) {
                return true;
            }
            C2381i2 c2381i2 = C2381i2.this;
            c2381i2.setImageMatrix(c2381i2.f10950j);
            InterfaceC16556a<C20221e0> onStickerMoved = C2381i2.this.getOnStickerMoved();
            if (onStickerMoved == null) {
                return true;
            }
            onStickerMoved.invoke();
            return true;
        }
    }

    /* JADX INFO: renamed from: cn.i2$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final float f10960a;

        /* JADX INFO: renamed from: b */
        public final float f10961b;

        /* JADX INFO: renamed from: c */
        public final float f10962c;

        /* JADX INFO: renamed from: d */
        public final float f10963d;

        public c(float f10, float f11, float f12, float f13) {
            this.f10960a = f10;
            this.f10961b = f11;
            this.f10962c = f12;
            this.f10963d = f13;
        }

        /* JADX INFO: renamed from: a */
        public final float m10066a() {
            return this.f10962c;
        }

        /* JADX INFO: renamed from: b */
        public final float m10067b() {
            return this.f10963d;
        }

        /* JADX INFO: renamed from: c */
        public final float m10068c() {
            return this.f10960a;
        }

        /* JADX INFO: renamed from: d */
        public final float m10069d() {
            return this.f10961b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Float.compare(this.f10960a, cVar.f10960a) == 0 && Float.compare(this.f10961b, cVar.f10961b) == 0 && Float.compare(this.f10962c, cVar.f10962c) == 0 && Float.compare(this.f10963d, cVar.f10963d) == 0;
        }

        public int hashCode() {
            return (((((Float.hashCode(this.f10960a) * 31) + Float.hashCode(this.f10961b)) * 31) + Float.hashCode(this.f10962c)) * 31) + Float.hashCode(this.f10963d);
        }

        public String toString() {
            return "StickerTransform(translateX=" + this.f10960a + ", translateY=" + this.f10961b + ", scaleX=" + this.f10962c + ", scaleY=" + this.f10963d + ")";
        }
    }

    /* JADX INFO: renamed from: cn.i2$d */
    public enum d {
        NONE,
        DRAG,
        ZOOM;


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC13781a f10968e = C13782b.m73170a(m10070a());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2381i2(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        this.f10943c = d.NONE;
        this.f10944d = new PointF();
        this.f10945e = new PointF();
        this.f10947g = 1500L;
        this.f10950j = new Matrix();
        this.f10951k = new Matrix();
        this.f10952l = 1.0f;
        this.f10954n = new ScaleGestureDetector(context, new b());
        setScaleType(ImageView.ScaleType.MATRIX);
        setElevation(4.0f);
        setAlpha(0.8f);
        setClickable(true);
        setFocusable(true);
    }

    /* JADX INFO: renamed from: a */
    public static void m10051a(final C2381i2 c2381i2) {
        C15836a.f84054a.m80962q("DraggableStickerView").mo80953a("长按1.5秒触发删除", new Object[0]);
        c2381i2.post(new Runnable() { // from class: cn.h2
            @Override // java.lang.Runnable
            public final void run() {
                C2381i2.m10052d(this.f10933a);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public static void m10052d(C2381i2 c2381i2) {
        InterfaceC16556a<C20221e0> interfaceC16556a = c2381i2.f10948h;
        if (interfaceC16556a != null) {
            interfaceC16556a.invoke();
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m10053e(C2381i2 c2381i2) {
        c2381i2.m10062n();
    }

    /* JADX INFO: renamed from: f */
    public static void m10054f(C2381i2 c2381i2) {
        c2381i2.m10062n();
    }

    /* JADX INFO: renamed from: g */
    public static void m10055g(C2381i2 c2381i2) {
        c2381i2.m10062n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getCurrentScale() {
        float[] fArr = new float[9];
        this.f10950j.getValues(fArr);
        return Math.max(fArr[0], fArr[4]);
    }

    public final InterfaceC16571p<Float, Float, Boolean> getBoundaryChecker() {
        return this.f10955o;
    }

    public final InterfaceC16556a<C20221e0> getOnStickerMoved() {
        return this.f10957q;
    }

    public final InterfaceC16556a<C20221e0> getOnStickerSelected() {
        return this.f10956p;
    }

    public final c getStickerTransform() {
        float[] fArr = new float[9];
        this.f10950j.getValues(fArr);
        return new c(getX(), getY(), fArr[0], fArr[4]);
    }

    /* JADX INFO: renamed from: m */
    public final void m10061m() {
        Runnable runnable = this.f10946f;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f10946f = null;
            if (this.f10949i) {
                animate().alpha(this.f10958r ? 1.0f : 0.8f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                this.f10949i = false;
            }
            C15836a.f84054a.m80962q("DraggableStickerView").mo80953a("取消长按删除计时器", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m10062n() {
        Drawable drawable;
        if (this.f10953m || (drawable = getDrawable()) == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        float f10 = intrinsicWidth > 0 ? intrinsicWidth : width;
        float f11 = intrinsicHeight > 0 ? intrinsicHeight : height;
        if (f10 <= LlmConfig.TEMPERATURE_MIN || f11 <= LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        float f12 = width;
        float f13 = height;
        float fMin = Math.min(f12 / f10, f13 / f11);
        float f14 = (f12 - (f10 * fMin)) / 2.0f;
        float f15 = (f13 - (f11 * fMin)) / 2.0f;
        this.f10950j.reset();
        this.f10950j.postScale(fMin, fMin);
        this.f10950j.postTranslate(f14, f15);
        setImageMatrix(this.f10950j);
        this.f10951k.set(this.f10950j);
        this.f10952l = fMin;
        this.f10953m = true;
        C15836a.f84054a.m80962q("DraggableStickerView").mo80953a("初始化贴纸矩阵: vw=" + width + " vh=" + height + " dw=" + f10 + " dh=" + f11 + " scale=" + fMin + " tx=" + f14 + " ty=" + f15, new Object[0]);
    }

    /* JADX INFO: renamed from: o */
    public final void m10063o() {
        this.f10953m = false;
        m10062n();
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        post(new Runnable() { // from class: cn.f2
            @Override // java.lang.Runnable
            public final void run() {
                C2381i2.m10053e(this.f10738a);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:40:0x011a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0127  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        motionEvent.getClass();
        ViewParent parent2 = getParent();
        if (parent2 != null) {
            parent2.requestDisallowInterceptTouchEvent(true);
        }
        this.f10954n.onTouchEvent(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            ViewParent parent3 = getParent();
            if (parent3 != null) {
                parent3.requestDisallowInterceptTouchEvent(true);
            }
            this.f10945e.set(motionEvent.getX(), motionEvent.getY());
            this.f10944d.set(motionEvent.getRawX(), motionEvent.getRawY());
            this.f10943c = d.DRAG;
            setStickerSelected(true);
            InterfaceC16556a<C20221e0> interfaceC16556a = this.f10956p;
            if (interfaceC16556a != null) {
                interfaceC16556a.invoke();
            }
            m10065q();
            C15836a.f84054a.m80962q("DraggableStickerView").mo80953a("ACTION_DOWN at view(" + motionEvent.getX() + ", " + motionEvent.getY() + "), screen(" + motionEvent.getRawX() + ", " + motionEvent.getRawY() + ")", new Object[0]);
        } else if (action == 1) {
            m10061m();
            this.f10943c = d.NONE;
            parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            C15836a.f84054a.m80962q("DraggableStickerView").mo80953a("ACTION_UP - 触摸结束，最终位置: (" + getX() + ", " + getY() + ")", new Object[0]);
        } else if (action == 2) {
            d dVar = this.f10943c;
            if (dVar == d.DRAG) {
                ViewParent parent4 = getParent();
                if (parent4 != null) {
                    parent4.requestDisallowInterceptTouchEvent(true);
                }
                float rawX = motionEvent.getRawX() - this.f10944d.x;
                float rawY = motionEvent.getRawY() - this.f10944d.y;
                if (((float) Math.sqrt((rawX * rawX) + (rawY * rawY))) > 10.0f) {
                    m10061m();
                }
                float x10 = getX() + rawX;
                float y10 = getY() + rawY;
                float x11 = getX();
                float y11 = getY();
                setX(x10);
                setY(y10);
                if (m10064p()) {
                    this.f10944d.set(motionEvent.getRawX(), motionEvent.getRawY());
                    InterfaceC16556a<C20221e0> interfaceC16556a2 = this.f10957q;
                    if (interfaceC16556a2 != null) {
                        interfaceC16556a2.invoke();
                    }
                    C15836a.f84054a.m80962q("DraggableStickerView").mo80953a("移动到新位置: (" + x10 + ", " + y10 + ")", new Object[0]);
                } else {
                    setX(x11);
                    setY(y11);
                    C15836a.f84054a.m80962q("DraggableStickerView").mo80953a("位置超出边界，回退到: (" + x11 + ", " + y11 + ")", new Object[0]);
                }
            } else if (dVar == d.ZOOM) {
                if (!m10064p()) {
                    setImageMatrix(this.f10951k);
                }
                m10061m();
            }
        } else if (action == 5) {
            this.f10951k.set(this.f10950j);
            this.f10943c = d.ZOOM;
            ViewParent parent5 = getParent();
            if (parent5 != null) {
                parent5.requestDisallowInterceptTouchEvent(true);
            }
            C15836a.f84054a.m80962q("DraggableStickerView").mo80953a("ACTION_POINTER_DOWN - 进入缩放模式", new Object[0]);
        } else if (action == 6) {
            m10061m();
            this.f10943c = d.NONE;
            parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            C15836a.f84054a.m80962q("DraggableStickerView").mo80953a("ACTION_UP - 触摸结束，最终位置: (" + getX() + ", " + getY() + ")", new Object[0]);
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m10064p() {
        float x10 = getX() + (getWidth() / 2.0f);
        float y10 = getY() + (getHeight() / 2.0f);
        InterfaceC16571p<? super Float, ? super Float, Boolean> interfaceC16571p = this.f10955o;
        boolean zBooleanValue = interfaceC16571p != null ? interfaceC16571p.invoke(Float.valueOf(x10), Float.valueOf(y10)).booleanValue() : true;
        C15836a.f84054a.m80962q("DraggableStickerView").mo80953a("边界检测: 贴纸中心位置=(" + x10 + ", " + y10 + "), 贴纸View位置=(" + getX() + ", " + getY() + "), 尺寸=" + getWidth() + "x" + getHeight() + ", 结果=" + zBooleanValue, new Object[0]);
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: q */
    public final void m10065q() {
        m10061m();
        this.f10949i = true;
        animate().alpha(0.5f).scaleX(0.9f).scaleY(0.9f).setDuration(200L).start();
        Runnable runnable = new Runnable() { // from class: cn.g2
            @Override // java.lang.Runnable
            public final void run() {
                C2381i2.m10051a(this.f10752a);
            }
        };
        this.f10946f = runnable;
        postDelayed(runnable, this.f10947g);
        C15836a.f84054a.m80962q("DraggableStickerView").mo80953a("启动长按删除计时器，1.5秒后删除", new Object[0]);
    }

    public final void setBoundaryChecker(InterfaceC16571p<? super Float, ? super Float, Boolean> interfaceC16571p) {
        this.f10955o = interfaceC16571p;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        this.f10953m = false;
        post(new Runnable() { // from class: cn.e2
            @Override // java.lang.Runnable
            public final void run() {
                C2381i2.m10054f(this.f10728a);
            }
        });
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        super.setImageResource(i10);
        this.f10953m = false;
        post(new Runnable() { // from class: cn.d2
            @Override // java.lang.Runnable
            public final void run() {
                C2381i2.m10055g(this.f10717a);
            }
        });
    }

    public final void setOnLongPressDelete(InterfaceC16556a<C20221e0> interfaceC16556a) {
        interfaceC16556a.getClass();
        this.f10948h = interfaceC16556a;
    }

    public final void setOnStickerMoved(InterfaceC16556a<C20221e0> interfaceC16556a) {
        this.f10957q = interfaceC16556a;
    }

    public final void setOnStickerSelected(InterfaceC16556a<C20221e0> interfaceC16556a) {
        this.f10956p = interfaceC16556a;
    }

    public final void setStickerSelected(boolean z10) {
        this.f10958r = z10;
        setAlpha(z10 ? 1.0f : 0.8f);
        setElevation(z10 ? 8.0f : 4.0f);
    }

    /* JADX INFO: renamed from: cn.i2$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    public /* synthetic */ C2381i2(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
