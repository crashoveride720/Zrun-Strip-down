package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.cardview.R$attr;
import androidx.cardview.R$color;
import androidx.cardview.R$style;
import androidx.cardview.R$styleable;
import com.zijun.voicelib.llm.LlmConfig;
import p716x0.C19817a;
import p716x0.InterfaceC19818b;
import p716x0.InterfaceC19819c;

/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* JADX INFO: renamed from: h */
    public static final int[] f3023h = {R.attr.colorBackground};

    /* JADX INFO: renamed from: i */
    public static final InterfaceC19819c f3024i;

    /* JADX INFO: renamed from: a */
    public boolean f3025a;

    /* JADX INFO: renamed from: b */
    public boolean f3026b;

    /* JADX INFO: renamed from: c */
    public int f3027c;

    /* JADX INFO: renamed from: d */
    public int f3028d;

    /* JADX INFO: renamed from: e */
    public final Rect f3029e;

    /* JADX INFO: renamed from: f */
    public final Rect f3030f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC19818b f3031g;

    /* JADX INFO: renamed from: androidx.cardview.widget.CardView$a */
    public class C0698a implements InterfaceC19818b {

        /* JADX INFO: renamed from: a */
        public Drawable f3032a;

        public C0698a() {
        }

        @Override // p716x0.InterfaceC19818b
        /* JADX INFO: renamed from: a */
        public void mo3261a(int i10, int i11, int i12, int i13) {
            CardView.this.f3030f.set(i10, i11, i12, i13);
            CardView cardView = CardView.this;
            Rect rect = cardView.f3029e;
            CardView.super.setPadding(i10 + rect.left, i11 + rect.top, i12 + rect.right, i13 + rect.bottom);
        }

        @Override // p716x0.InterfaceC19818b
        /* JADX INFO: renamed from: b */
        public void mo3262b(Drawable drawable) {
            this.f3032a = drawable;
            CardView.this.setBackgroundDrawable(drawable);
        }

        @Override // p716x0.InterfaceC19818b
        /* JADX INFO: renamed from: c */
        public boolean mo3263c() {
            return CardView.this.getUseCompatPadding();
        }

        @Override // p716x0.InterfaceC19818b
        /* JADX INFO: renamed from: d */
        public Drawable mo3264d() {
            return this.f3032a;
        }

        @Override // p716x0.InterfaceC19818b
        /* JADX INFO: renamed from: e */
        public boolean mo3265e() {
            return CardView.this.getPreventCornerOverlap();
        }

        @Override // p716x0.InterfaceC19818b
        /* JADX INFO: renamed from: f */
        public View mo3266f() {
            return CardView.this;
        }
    }

    static {
        C19817a c19817a = new C19817a();
        f3024i = c19817a;
        c19817a.mo94474l();
    }

    public CardView(Context context, AttributeSet attributeSet, int i10) {
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i10);
        Rect rect = new Rect();
        this.f3029e = rect;
        this.f3030f = new Rect();
        C0698a c0698a = new C0698a();
        this.f3031g = c0698a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CardView, i10, R$style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.CardView_cardBackgroundColor)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.CardView_cardBackgroundColor);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f3023h);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(R$color.cardview_light_background) : getResources().getColor(R$color.cardview_dark_background));
        }
        ColorStateList colorStateList = colorStateListValueOf;
        float dimension = typedArrayObtainStyledAttributes.getDimension(R$styleable.CardView_cardCornerRadius, LlmConfig.TEMPERATURE_MIN);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(R$styleable.CardView_cardElevation, LlmConfig.TEMPERATURE_MIN);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(R$styleable.CardView_cardMaxElevation, LlmConfig.TEMPERATURE_MIN);
        this.f3025a = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CardView_cardUseCompatPadding, false);
        this.f3026b = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CardView_cardPreventCornerOverlap, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_contentPadding, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_contentPaddingLeft, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_contentPaddingTop, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_contentPaddingRight, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_contentPaddingBottom, dimensionPixelSize);
        float f10 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f3027c = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_android_minWidth, 0);
        this.f3028d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_android_minHeight, 0);
        typedArrayObtainStyledAttributes.recycle();
        f3024i.mo94475m(c0698a, context, colorStateList, dimension, dimension2, f10);
    }

    /* JADX INFO: renamed from: d */
    public void m3260d(int i10, int i11, int i12, int i13) {
        this.f3029e.set(i10, i11, i12, i13);
        f3024i.mo94477o(this.f3031g);
    }

    public ColorStateList getCardBackgroundColor() {
        return f3024i.mo94467e(this.f3031g);
    }

    public float getCardElevation() {
        return f3024i.mo94468f(this.f3031g);
    }

    public int getContentPaddingBottom() {
        return this.f3029e.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f3029e.left;
    }

    public int getContentPaddingRight() {
        return this.f3029e.right;
    }

    public int getContentPaddingTop() {
        return this.f3029e.top;
    }

    public float getMaxCardElevation() {
        return f3024i.mo94471i(this.f3031g);
    }

    public boolean getPreventCornerOverlap() {
        return this.f3026b;
    }

    public float getRadius() {
        return f3024i.mo94469g(this.f3031g);
    }

    public boolean getUseCompatPadding() {
        return this.f3025a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        InterfaceC19819c interfaceC19819c = f3024i;
        if (interfaceC19819c instanceof C19817a) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(interfaceC19819c.mo94472j(this.f3031g)), View.MeasureSpec.getSize(i10)), mode);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(interfaceC19819c.mo94464b(this.f3031g)), View.MeasureSpec.getSize(i11)), mode2);
        }
        super.onMeasure(i10, i11);
    }

    public void setCardBackgroundColor(int i10) {
        f3024i.mo94463a(this.f3031g, ColorStateList.valueOf(i10));
    }

    public void setCardElevation(float f10) {
        f3024i.mo94470h(this.f3031g, f10);
    }

    public void setMaxCardElevation(float f10) {
        f3024i.mo94466d(this.f3031g, f10);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i10) {
        this.f3028d = i10;
        super.setMinimumHeight(i10);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i10) {
        this.f3027c = i10;
        super.setMinimumWidth(i10);
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i10, int i11, int i12, int i13) {
    }

    public void setPreventCornerOverlap(boolean z10) {
        if (z10 != this.f3026b) {
            this.f3026b = z10;
            f3024i.mo94465c(this.f3031g);
        }
    }

    public void setRadius(float f10) {
        f3024i.mo94473k(this.f3031g, f10);
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.f3025a != z10) {
            this.f3025a = z10;
            f3024i.mo94476n(this.f3031g);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        f3024i.mo94463a(this.f3031g, colorStateList);
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.cardViewStyle);
    }
}
