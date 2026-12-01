package com.zijun.zrun.p266ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.artillery.ctc.uitls.MemoryConstants;
import com.zijun.zrun.R;
import fo.C13782b;
import fo.InterfaceC13781a;
import kotlin.jvm.internal.C15509j;
import p029b7.C1525f;
import p029b7.C1527h;
import p029b7.C1530k;
import p029b7.EnumC1522c;
import p300e7.C13290a;
import p300e7.C13291b;
import p355h.C14083a;
import p490n6.C16402c0;
import p490n6.InterfaceC16424r;
import p508o6.C16666h;
import p789zl.C21307o;

/* JADX INFO: loaded from: classes5.dex */
public final class DialShapeImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: i */
    public static final C12870a f72750i = new C12870a(null);

    /* JADX INFO: renamed from: c */
    public EnumC12871b f72751c;

    /* JADX INFO: renamed from: d */
    public boolean f72752d;

    /* JADX INFO: renamed from: e */
    public float f72753e;

    /* JADX INFO: renamed from: f */
    public int f72754f;

    /* JADX INFO: renamed from: g */
    public int f72755g;

    /* JADX INFO: renamed from: h */
    public Object f72756h;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.view.DialShapeImageView$b */
    public enum EnumC12871b {
        CIRCLE,
        RECTANGLE;


        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ InterfaceC13781a f72760d = C13782b.m73170a(m69614a());
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.view.DialShapeImageView$c */
    public static final /* synthetic */ class C12872c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f72761a;

        static {
            int[] iArr = new int[EnumC12871b.values().length];
            try {
                iArr[EnumC12871b.CIRCLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC12871b.RECTANGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f72761a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialShapeImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        EnumC12871b enumC12871b = EnumC12871b.RECTANGLE;
        this.f72751c = enumC12871b;
        this.f72753e = C21307o.m99311b(24.0f);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.DialShapeImageView);
            try {
                setShape(typedArrayObtainStyledAttributes.getInt(R.styleable.DialShapeImageView_dialShape, 1) == 0 ? EnumC12871b.CIRCLE : enumC12871b);
                setDialSelected(typedArrayObtainStyledAttributes.getBoolean(R.styleable.DialShapeImageView_dialSelected, false));
                setCornerRadius(typedArrayObtainStyledAttributes.getDimension(R.styleable.DialShapeImageView_dialCornerRadius, C21307o.m99311b(24.0f)));
                this.f72754f = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DialShapeImageView_dialWidth, 0);
                this.f72755g = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DialShapeImageView_dialHeight, 0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
        setScaleType(ImageView.ScaleType.CENTER_CROP);
    }

    /* JADX INFO: renamed from: a */
    public final void m69611a(Object obj) {
        obj.getClass();
        this.f72756h = obj;
        InterfaceC16424r interfaceC16424rM82562a = C16402c0.m82562a(getContext());
        C1525f.a aVarM8114r = C1530k.m8114r(new C1525f.a(getContext()).m8040b(obj), this);
        int i10 = C12872c.f72761a[this.f72751c.ordinal()];
        if (i10 == 1) {
            C1527h.m8096i(aVarM8114r, new C13290a());
        } else {
            if (i10 != 2) {
                C16666h.m83504a();
                return;
            }
            C1527h.m8096i(aVarM8114r, new C13291b(this.f72753e));
        }
        EnumC1522c enumC1522c = EnumC1522c.ENABLED;
        aVarM8114r.m8047i(enumC1522c);
        aVarM8114r.m8042d(enumC1522c);
        C1527h.m8089b(aVarM8114r, true);
        interfaceC16424rM82562a.mo82643d(aVarM8114r.m8039a());
    }

    /* JADX INFO: renamed from: d */
    public final void m69612d() {
        Object obj = this.f72756h;
        if (obj != null) {
            m69611a(obj);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m69613e() {
        Drawable drawableM74069b;
        if (this.f72752d) {
            int i10 = C12872c.f72761a[this.f72751c.ordinal()];
            if (i10 == 1) {
                drawableM74069b = C14083a.m74069b(getContext(), R.drawable.image_border_circle);
                if (drawableM74069b == null) {
                    drawableM74069b = C14083a.m74069b(getContext(), R.drawable.image_border);
                }
            } else {
                if (i10 != 2) {
                    C16666h.m83504a();
                    return;
                }
                drawableM74069b = C14083a.m74069b(getContext(), R.drawable.image_border);
            }
        } else {
            drawableM74069b = null;
        }
        setBackground(drawableM74069b);
    }

    public final float getCornerRadius() {
        return this.f72753e;
    }

    public final EnumC12871b getShape() {
        return this.f72751c;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f72756h = null;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i10, int i11) {
        int i12 = this.f72754f;
        if (i12 > 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(i12, MemoryConstants.f12967GB);
        }
        int i13 = this.f72755g;
        if (i13 > 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(i13, MemoryConstants.f12967GB);
        }
        super.onMeasure(i10, i11);
    }

    public final void setCornerRadius(float f10) {
        if (this.f72753e == f10) {
            return;
        }
        this.f72753e = f10;
        if (this.f72751c == EnumC12871b.RECTANGLE) {
            m69612d();
        }
    }

    public final void setDialHeightDp(int i10) {
        this.f72755g = (int) C21307o.m99311b(i10);
        requestLayout();
    }

    public final void setDialHeightPx(int i10) {
        this.f72755g = i10;
        requestLayout();
    }

    public final void setDialSelected(boolean z10) {
        if (this.f72752d != z10) {
            this.f72752d = z10;
            m69613e();
        }
    }

    public final void setDialWidthDp(int i10) {
        this.f72754f = (int) C21307o.m99311b(i10);
        requestLayout();
    }

    public final void setDialWidthPx(int i10) {
        this.f72754f = i10;
        requestLayout();
    }

    public final void setShape(EnumC12871b enumC12871b) {
        enumC12871b.getClass();
        if (this.f72751c != enumC12871b) {
            this.f72751c = enumC12871b;
            m69612d();
            m69613e();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.view.DialShapeImageView$a */
    public static final class C12870a {
        public /* synthetic */ C12870a(C15509j c15509j) {
            this();
        }

        public C12870a() {
        }
    }

    public /* synthetic */ DialShapeImageView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DialShapeImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }
}
