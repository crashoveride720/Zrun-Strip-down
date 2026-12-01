package com.google.android.material.appbar;

import ag.C0214h;
import ag.C0215i;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.C0536e;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.C0762c1;
import com.artillery.ctc.uitls.MemoryConstants;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.C10409t;
import com.google.android.material.internal.C10410u;
import eg.C13368a;
import p470m1.C15846a;
import p579qf.C17664d;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialToolbar extends Toolbar {

    /* JADX INFO: renamed from: c0 */
    public static final int f62285c0 = R$style.Widget_MaterialComponents_Toolbar;

    /* JADX INFO: renamed from: d0 */
    public static final ImageView.ScaleType[] f62286d0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* JADX INFO: renamed from: U */
    public Integer f62287U;

    /* JADX INFO: renamed from: V */
    public boolean f62288V;

    /* JADX INFO: renamed from: W */
    public boolean f62289W;

    /* JADX INFO: renamed from: a0 */
    public ImageView.ScaleType f62290a0;

    /* JADX INFO: renamed from: b0 */
    public Boolean f62291b0;

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialToolbar(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f62285c0;
        super(C13368a.m71801c(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayM60772i = C10409t.m60772i(context2, attributeSet, R$styleable.MaterialToolbar, i10, i11, new int[0]);
        if (typedArrayM60772i.hasValue(R$styleable.MaterialToolbar_navigationIconTint)) {
            setNavigationIconTint(typedArrayM60772i.getColor(R$styleable.MaterialToolbar_navigationIconTint, -1));
        }
        this.f62288V = typedArrayM60772i.getBoolean(R$styleable.MaterialToolbar_titleCentered, false);
        this.f62289W = typedArrayM60772i.getBoolean(R$styleable.MaterialToolbar_subtitleCentered, false);
        int i12 = typedArrayM60772i.getInt(R$styleable.MaterialToolbar_logoScaleType, -1);
        if (i12 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f62286d0;
            if (i12 < scaleTypeArr.length) {
                this.f62290a0 = scaleTypeArr[i12];
            }
        }
        if (typedArrayM60772i.hasValue(R$styleable.MaterialToolbar_logoAdjustViewBounds)) {
            this.f62291b0 = Boolean.valueOf(typedArrayM60772i.getBoolean(R$styleable.MaterialToolbar_logoAdjustViewBounds, false));
        }
        typedArrayM60772i.recycle();
        m59597T(context2);
    }

    /* JADX INFO: renamed from: S */
    public final Pair<Integer, Integer> m59596S(TextView textView, TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i10 = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i10 && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i10 && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair<>(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    /* JADX INFO: renamed from: T */
    public final void m59597T(Context context) {
        Drawable background = getBackground();
        ColorStateList colorStateListValueOf = background == null ? ColorStateList.valueOf(0) : C17664d.m86213f(background);
        if (colorStateListValueOf != null) {
            C0214h c0214h = new C0214h();
            c0214h.m966b0(colorStateListValueOf);
            c0214h.m956Q(context);
            c0214h.m965a0(C0762c1.m4032v(this));
            C0762c1.m4027s0(this, c0214h);
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m59598U(View view, Pair<Integer, Integer> pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i10 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i11 = measuredWidth2 + i10;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i10, 0), Math.max(i11 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i10 += iMax;
            i11 -= iMax;
            view.measure(View.MeasureSpec.makeMeasureSpec(i11 - i10, MemoryConstants.f12967GB), view.getMeasuredHeightAndState());
        }
        view.layout(i10, view.getTop(), i11, view.getBottom());
    }

    /* JADX INFO: renamed from: V */
    public final void m59599V() {
        if (this.f62288V || this.f62289W) {
            TextView textViewM60780g = C10410u.m60780g(this);
            TextView textViewM60778e = C10410u.m60778e(this);
            if (textViewM60780g == null && textViewM60778e == null) {
                return;
            }
            Pair<Integer, Integer> pairM59596S = m59596S(textViewM60780g, textViewM60778e);
            if (this.f62288V && textViewM60780g != null) {
                m59598U(textViewM60780g, pairM59596S);
            }
            if (!this.f62289W || textViewM60778e == null) {
                return;
            }
            m59598U(textViewM60778e, pairM59596S);
        }
    }

    /* JADX INFO: renamed from: W */
    public final Drawable m59600W(Drawable drawable) {
        if (drawable == null || this.f62287U == null) {
            return drawable;
        }
        Drawable drawableM81062r = C15846a.m81062r(drawable.mutate());
        C15846a.m81058n(drawableM81062r, this.f62287U.intValue());
        return drawableM81062r;
    }

    /* JADX INFO: renamed from: X */
    public final void m59601X() {
        ImageView imageViewM60776c = C10410u.m60776c(this);
        if (imageViewM60776c != null) {
            Boolean bool = this.f62291b0;
            if (bool != null) {
                imageViewM60776c.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f62290a0;
            if (scaleType != null) {
                imageViewM60776c.setScaleType(scaleType);
            }
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f62290a0;
    }

    public Integer getNavigationIconTint() {
        return this.f62287U;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0215i.m1006e(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        m59599V();
        m59601X();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        C0215i.m1005d(this, f10);
    }

    public void setLogoAdjustViewBounds(boolean z10) {
        Boolean bool = this.f62291b0;
        if (bool == null || bool.booleanValue() != z10) {
            this.f62291b0 = Boolean.valueOf(z10);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.f62290a0 != scaleType) {
            this.f62290a0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(m59600W(drawable));
    }

    public void setNavigationIconTint(int i10) {
        this.f62287U = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z10) {
        if (this.f62289W != z10) {
            this.f62289W = z10;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z10) {
        if (this.f62288V != z10) {
            this.f62288V = z10;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    /* JADX INFO: renamed from: x */
    public void mo2458x(int i10) {
        Menu menu = getMenu();
        boolean z10 = menu instanceof C0536e;
        if (z10) {
            ((C0536e) menu).m2185i0();
        }
        super.mo2458x(i10);
        if (z10) {
            ((C0536e) menu).m2183h0();
        }
    }

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.toolbarStyle);
    }
}
