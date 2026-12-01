package com.baidu.navisdk.module.routeresult.view.support.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.baidu.navisdk.embed.C4662R;

/* JADX INFO: loaded from: classes2.dex */
public class DrawableAlignTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: a */
    private int f25772a;

    /* JADX INFO: renamed from: b */
    private int f25773b;

    /* JADX INFO: renamed from: c */
    private int f25774c;

    /* JADX INFO: renamed from: d */
    private int f25775d;

    /* JADX INFO: renamed from: e */
    private int f25776e;

    /* JADX INFO: renamed from: f */
    private int f25777f;

    /* JADX INFO: renamed from: g */
    private int f25778g;

    /* JADX INFO: renamed from: h */
    private int f25779h;

    /* JADX INFO: renamed from: i */
    private boolean f25780i;

    /* JADX INFO: renamed from: j */
    private int f25781j;

    public DrawableAlignTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f25780i = true;
        m25117a(context, attributeSet, i10);
    }

    /* JADX INFO: renamed from: a */
    private void m25117a(Context context, AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.TextViewDrawable);
        this.f25772a = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.TextViewDrawable_drawableLeftWidth, 0);
        this.f25776e = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.TextViewDrawable_drawableLeftHeight, 0);
        this.f25773b = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.TextViewDrawable_drawableTopWidth, 0);
        this.f25777f = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.TextViewDrawable_drawableTopHeight, 0);
        this.f25774c = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.TextViewDrawable_drawableRightWidth, 0);
        this.f25778g = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.TextViewDrawable_drawableRightHeight, 0);
        this.f25775d = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.TextViewDrawable_drawableBottomWidth, 0);
        this.f25779h = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.TextViewDrawable_drawableBottomHeight, 0);
        this.f25780i = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.TextViewDrawable_isAliganCenter, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f25781j = i10;
        Drawable[] compoundDrawables = getCompoundDrawables();
        Drawable drawable = compoundDrawables[0];
        Drawable drawable2 = compoundDrawables[1];
        Drawable drawable3 = compoundDrawables[2];
        Drawable drawable4 = compoundDrawables[3];
        if (drawable != null) {
            m25118a(drawable, 0, this.f25772a, this.f25776e);
        }
        if (drawable2 != null) {
            m25118a(drawable2, 1, this.f25773b, this.f25777f);
        }
        if (drawable3 != null) {
            m25118a(drawable3, 2, this.f25774c, this.f25778g);
        }
        if (drawable4 != null) {
            m25118a(drawable4, 3, this.f25775d, this.f25779h);
        }
        setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f25781j = i10;
        Drawable[] compoundDrawables = getCompoundDrawables();
        Drawable drawable = compoundDrawables[0];
        Drawable drawable2 = compoundDrawables[1];
        Drawable drawable3 = compoundDrawables[2];
        Drawable drawable4 = compoundDrawables[3];
        if (drawable != null) {
            m25118a(drawable, 0, this.f25772a, this.f25776e);
        }
        if (drawable2 != null) {
            m25118a(drawable2, 1, this.f25773b, this.f25777f);
        }
        if (drawable3 != null) {
            m25118a(drawable3, 2, this.f25774c, this.f25778g);
        }
        if (drawable4 != null) {
            m25118a(drawable4, 3, this.f25775d, this.f25779h);
        }
        setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    public DrawableAlignTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001c  */
    /* JADX WARN: Code duplicated, block: B:16:0x0020  */
    /* JADX WARN: Code duplicated, block: B:17:0x0022  */
    /* JADX WARN: Code duplicated, block: B:19:0x002e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0032  */
    /* JADX WARN: Code duplicated, block: B:22:0x0034  */
    /* JADX INFO: renamed from: a */
    public void m25118a(Drawable drawable, int i10, int i11, int i12) {
        int lineHeight;
        int i13;
        if (i11 == 0) {
            i11 = drawable.getIntrinsicWidth();
        }
        if (i12 == 0) {
            i12 = drawable.getIntrinsicHeight();
        }
        int i14 = 0;
        if (i10 == 0) {
            if (this.f25780i) {
                lineHeight = 0;
            } else {
                lineHeight = (((-getLineCount()) * getLineHeight()) / 2) + (getLineHeight() / 2);
            }
            i12 += lineHeight;
        } else if (i10 == 1) {
            if (this.f25780i) {
                i13 = 0;
            } else {
                i13 = ((-this.f25781j) / 2) + (i11 / 2);
            }
            i11 += i13;
            i14 = i13;
            lineHeight = 0;
        } else if (i10 == 2) {
            if (this.f25780i) {
                lineHeight = 0;
            } else {
                lineHeight = (((-getLineCount()) * getLineHeight()) / 2) + (getLineHeight() / 2);
            }
            i12 += lineHeight;
        } else if (i10 != 3) {
            lineHeight = 0;
            i11 = 0;
            i12 = 0;
        } else {
            if (this.f25780i) {
                i13 = 0;
            } else {
                i13 = ((-this.f25781j) / 2) + (i11 / 2);
            }
            i11 += i13;
            i14 = i13;
            lineHeight = 0;
        }
        drawable.setBounds(i14, lineHeight, i11, i12);
        requestLayout();
    }
}
