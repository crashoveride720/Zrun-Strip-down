package com.google.android.material.floatingactionbutton;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0762c1;
import com.baidu.navisdk.util.jar.style.DimenAttr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.C10392c;
import java.util.List;
import p333ff.C13677h;

/* JADX INFO: loaded from: classes4.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.InterfaceC0733b {

    /* JADX INFO: renamed from: C */
    public static final int f62925C = R$style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon;

    /* JADX INFO: renamed from: D */
    public static final Property<View, Float> f62926D = new C10374a(Float.class, "width");

    /* JADX INFO: renamed from: E */
    public static final Property<View, Float> f62927E = new C10375b(Float.class, "height");

    /* JADX INFO: renamed from: F */
    public static final Property<View, Float> f62928F = new C10376c(Float.class, DimenAttr.DIMEN_PADDING_START);

    /* JADX INFO: renamed from: G */
    public static final Property<View, Float> f62929G = new C10377d(Float.class, DimenAttr.DIMEN_PADDING_END);

    /* JADX INFO: renamed from: A */
    public boolean f62930A;

    /* JADX INFO: renamed from: B */
    public ColorStateList f62931B;

    /* JADX INFO: renamed from: u */
    public final int f62932u;

    /* JADX INFO: renamed from: v */
    public int f62933v;

    /* JADX INFO: renamed from: w */
    public int f62934w;

    /* JADX INFO: renamed from: x */
    public final CoordinatorLayout.AbstractC0734c<ExtendedFloatingActionButton> f62935x;

    /* JADX INFO: renamed from: y */
    public boolean f62936y;

    /* JADX INFO: renamed from: z */
    public boolean f62937z;

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$a */
    public class C10374a extends Property<View, Float> {
        public C10374a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(view.getLayoutParams().width);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f10) {
            view.getLayoutParams().width = f10.intValue();
            view.requestLayout();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$b */
    public class C10375b extends Property<View, Float> {
        public C10375b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(view.getLayoutParams().height);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f10) {
            view.getLayoutParams().height = f10.intValue();
            view.requestLayout();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$c */
    public class C10376c extends Property<View, Float> {
        public C10376c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(C0762c1.m3962F(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f10) {
            C0762c1.m3957C0(view, f10.intValue(), view.getPaddingTop(), C0762c1.m3960E(view), view.getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$d */
    public class C10377d extends Property<View, Float> {
        public C10377d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(C0762c1.m3960E(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f10) {
            C0762c1.m3957C0(view, C0762c1.m3962F(view), view.getPaddingTop(), f10.intValue(), view.getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$e */
    public static abstract class AbstractC10378e {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC0733b
    public CoordinatorLayout.AbstractC0734c<ExtendedFloatingActionButton> getBehavior() {
        return this.f62935x;
    }

    public int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    public int getCollapsedSize() {
        int i10 = this.f62932u;
        return i10 < 0 ? (Math.min(C0762c1.m3962F(this), C0762c1.m3960E(this)) * 2) + getIconSize() : i10;
    }

    public C13677h getExtendMotionSpec() {
        throw null;
    }

    public C13677h getHideMotionSpec() {
        throw null;
    }

    public C13677h getShowMotionSpec() {
        throw null;
    }

    public C13677h getShrinkMotionSpec() {
        throw null;
    }

    /* JADX INFO: renamed from: k */
    public final void m60459k(int i10, AbstractC10378e abstractC10378e) {
        if (i10 == 0 || i10 == 1 || i10 == 2 || i10 == 3) {
            throw null;
        }
        throw new IllegalStateException("Unknown strategy type: " + i10);
    }

    /* JADX INFO: renamed from: l */
    public final void m60460l() {
        this.f62931B = getTextColors();
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f62936y && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.f62936y = false;
            throw null;
        }
    }

    public void setAnimateShowBeforeLayout(boolean z10) {
        this.f62930A = z10;
    }

    public void setExtendMotionSpec(C13677h c13677h) {
        throw null;
    }

    public void setExtendMotionSpecResource(int i10) {
        setExtendMotionSpec(C13677h.m73000c(getContext(), i10));
    }

    public void setExtended(boolean z10) {
        if (this.f62936y != z10) {
            throw null;
        }
    }

    public void setHideMotionSpec(C13677h c13677h) {
        throw null;
    }

    public void setHideMotionSpecResource(int i10) {
        setHideMotionSpec(C13677h.m73000c(getContext(), i10));
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        super.setPadding(i10, i11, i12, i13);
        if (!this.f62936y || this.f62937z) {
            return;
        }
        this.f62933v = C0762c1.m3962F(this);
        this.f62934w = C0762c1.m3960E(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void setPaddingRelative(int i10, int i11, int i12, int i13) {
        super.setPaddingRelative(i10, i11, i12, i13);
        if (!this.f62936y || this.f62937z) {
            return;
        }
        this.f62933v = i10;
        this.f62934w = i12;
    }

    public void setShowMotionSpec(C13677h c13677h) {
        throw null;
    }

    public void setShowMotionSpecResource(int i10) {
        setShowMotionSpec(C13677h.m73000c(getContext(), i10));
    }

    public void setShrinkMotionSpec(C13677h c13677h) {
        throw null;
    }

    public void setShrinkMotionSpecResource(int i10) {
        setShrinkMotionSpec(C13677h.m73000c(getContext(), i10));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i10) {
        super.setTextColor(i10);
        m60460l();
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        m60460l();
    }

    public static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.AbstractC0734c<T> {

        /* JADX INFO: renamed from: a */
        public Rect f62938a;

        /* JADX INFO: renamed from: b */
        public boolean f62939b;

        /* JADX INFO: renamed from: c */
        public boolean f62940c;

        public ExtendedFloatingActionButtonBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ExtendedFloatingActionButton_Behavior_Layout);
            this.f62939b = typedArrayObtainStyledAttributes.getBoolean(R$styleable.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoHide, false);
            this.f62940c = typedArrayObtainStyledAttributes.getBoolean(R$styleable.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoShrink, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: K */
        public static boolean m60461K(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0737f) {
                return ((CoordinatorLayout.C0737f) layoutParams).m3738f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        /* JADX INFO: renamed from: I */
        public void m60462I(ExtendedFloatingActionButton extendedFloatingActionButton) {
            extendedFloatingActionButton.m60459k(this.f62940c ? 3 : 0, null);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public boolean mo3712f(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, Rect rect) {
            return super.mo3712f(coordinatorLayout, extendedFloatingActionButton, rect);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public boolean mo3718l(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m60468P(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton);
                return false;
            }
            if (!m60461K(view)) {
                return false;
            }
            m60469Q(view, extendedFloatingActionButton);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public boolean mo3722p(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, int i10) {
            List<View> dependencies = coordinatorLayout.getDependencies(extendedFloatingActionButton);
            int size = dependencies.size();
            for (int i11 = 0; i11 < size; i11++) {
                View view = dependencies.get(i11);
                if (!(view instanceof AppBarLayout)) {
                    if (m60461K(view) && m60469Q(view, extendedFloatingActionButton)) {
                        break;
                    }
                } else {
                    if (m60468P(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.m3664C(extendedFloatingActionButton, i10);
            return true;
        }

        /* JADX INFO: renamed from: N */
        public final boolean m60466N(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            return (this.f62939b || this.f62940c) && ((CoordinatorLayout.C0737f) extendedFloatingActionButton.getLayoutParams()).m3737e() == view.getId();
        }

        /* JADX INFO: renamed from: O */
        public void m60467O(ExtendedFloatingActionButton extendedFloatingActionButton) {
            extendedFloatingActionButton.m60459k(this.f62940c ? 2 : 1, null);
        }

        /* JADX INFO: renamed from: P */
        public final boolean m60468P(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!m60466N(appBarLayout, extendedFloatingActionButton)) {
                return false;
            }
            if (this.f62938a == null) {
                this.f62938a = new Rect();
            }
            Rect rect = this.f62938a;
            C10392c.m60655a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                m60467O(extendedFloatingActionButton);
                return true;
            }
            m60462I(extendedFloatingActionButton);
            return true;
        }

        /* JADX INFO: renamed from: Q */
        public final boolean m60469Q(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!m60466N(view, extendedFloatingActionButton)) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0737f) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                m60467O(extendedFloatingActionButton);
                return true;
            }
            m60462I(extendedFloatingActionButton);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: k */
        public void mo3717k(CoordinatorLayout.C0737f c0737f) {
            if (c0737f.f3658h == 0) {
                c0737f.f3658h = 80;
            }
        }

        public ExtendedFloatingActionButtonBehavior() {
            this.f62939b = false;
            this.f62940c = true;
        }
    }
}
