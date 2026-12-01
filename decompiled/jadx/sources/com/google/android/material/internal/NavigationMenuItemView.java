package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.R$attr;
import androidx.appcompat.view.menu.C0538g;
import androidx.appcompat.view.menu.InterfaceC0541j;
import androidx.appcompat.widget.C0601b1;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.C0750a;
import androidx.core.view.C0762c1;
import androidx.core.widget.C0872i;
import com.google.android.material.R$dimen;
import com.google.android.material.R$drawable;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import p426k1.C15182h;
import p470m1.C15846a;
import p646u1.C18939t;

/* JADX INFO: loaded from: classes4.dex */
public class NavigationMenuItemView extends C10396g implements InterfaceC0541j.a {

    /* JADX INFO: renamed from: G */
    public static final int[] f63042G = {R.attr.state_checked};

    /* JADX INFO: renamed from: A */
    public FrameLayout f63043A;

    /* JADX INFO: renamed from: B */
    public C0538g f63044B;

    /* JADX INFO: renamed from: C */
    public ColorStateList f63045C;

    /* JADX INFO: renamed from: D */
    public boolean f63046D;

    /* JADX INFO: renamed from: E */
    public Drawable f63047E;

    /* JADX INFO: renamed from: F */
    public final C0750a f63048F;

    /* JADX INFO: renamed from: v */
    public int f63049v;

    /* JADX INFO: renamed from: w */
    public boolean f63050w;

    /* JADX INFO: renamed from: x */
    public boolean f63051x;

    /* JADX INFO: renamed from: y */
    public boolean f63052y;

    /* JADX INFO: renamed from: z */
    public final CheckedTextView f63053z;

    /* JADX INFO: renamed from: com.google.android.material.internal.NavigationMenuItemView$a */
    public class C10386a extends C0750a {
        public C10386a() {
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: g */
        public void mo3809g(View view, C18939t c18939t) {
            super.mo3809g(view, c18939t);
            c18939t.m91982e0(NavigationMenuItemView.this.f63051x);
        }
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f63052y = true;
        C10386a c10386a = new C10386a();
        this.f63048F = c10386a;
        setOrientation(0);
        LayoutInflater.from(context).inflate(R$layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(R$dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(R$id.design_menu_item_text);
        this.f63053z = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        C0762c1.m4019o0(checkedTextView, c10386a);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f63043A == null) {
                this.f63043A = (FrameLayout) ((ViewStub) findViewById(R$id.design_menu_item_action_area_stub)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.f63043A.removeAllViews();
            this.f63043A.addView(view);
        }
    }

    /* JADX INFO: renamed from: A */
    public final StateListDrawable m60579A() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(R$attr.colorControlHighlight, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f63042G, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    /* JADX INFO: renamed from: B */
    public void m60580B(C0538g c0538g, boolean z10) {
        this.f63052y = z10;
        mo2075d(c0538g, 0);
    }

    /* JADX INFO: renamed from: C */
    public void m60581C() {
        FrameLayout frameLayout = this.f63043A;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.f63053z.setCompoundDrawables(null, null, null, null);
    }

    /* JADX INFO: renamed from: D */
    public final boolean m60582D() {
        return this.f63044B.getTitle() == null && this.f63044B.getIcon() == null && this.f63044B.getActionView() != null;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0541j.a
    /* JADX INFO: renamed from: d */
    public void mo2075d(C0538g c0538g, int i10) {
        this.f63044B = c0538g;
        if (c0538g.getItemId() > 0) {
            setId(c0538g.getItemId());
        }
        setVisibility(c0538g.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            C0762c1.m4027s0(this, m60579A());
        }
        setCheckable(c0538g.isCheckable());
        setChecked(c0538g.isChecked());
        setEnabled(c0538g.isEnabled());
        setTitle(c0538g.getTitle());
        setIcon(c0538g.getIcon());
        setActionView(c0538g.getActionView());
        setContentDescription(c0538g.getContentDescription());
        C0601b1.m2515a(this, c0538g.getTooltipText());
        m60583z();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0541j.a
    /* JADX INFO: renamed from: e */
    public boolean mo2076e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0541j.a
    public C0538g getItemData() {
        return this.f63044B;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        C0538g c0538g = this.f63044B;
        if (c0538g != null && c0538g.isCheckable() && this.f63044B.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f63042G);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
        if (this.f63051x != z10) {
            this.f63051x = z10;
            this.f63048F.mo3814l(this.f63053z, 2048);
        }
    }

    public void setChecked(boolean z10) {
        refreshDrawableState();
        this.f63053z.setChecked(z10);
        CheckedTextView checkedTextView = this.f63053z;
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z10 && this.f63052y) ? 1 : 0);
    }

    public void setHorizontalPadding(int i10) {
        setPadding(i10, getPaddingTop(), i10, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f63046D) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = C15846a.m81062r(drawable).mutate();
                C15846a.m81059o(drawable, this.f63045C);
            }
            int i10 = this.f63049v;
            drawable.setBounds(0, 0, i10, i10);
        } else if (this.f63050w) {
            if (this.f63047E == null) {
                Drawable drawableM78401f = C15182h.m78401f(getResources(), R$drawable.navigation_empty_icon, getContext().getTheme());
                this.f63047E = drawableM78401f;
                if (drawableM78401f != null) {
                    int i11 = this.f63049v;
                    drawableM78401f.setBounds(0, 0, i11, i11);
                }
            }
            drawable = this.f63047E;
        }
        C0872i.m4429j(this.f63053z, drawable, null, null, null);
    }

    public void setIconPadding(int i10) {
        this.f63053z.setCompoundDrawablePadding(i10);
    }

    public void setIconSize(int i10) {
        this.f63049v = i10;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f63045C = colorStateList;
        this.f63046D = colorStateList != null;
        C0538g c0538g = this.f63044B;
        if (c0538g != null) {
            setIcon(c0538g.getIcon());
        }
    }

    public void setMaxLines(int i10) {
        this.f63053z.setMaxLines(i10);
    }

    public void setNeedsEmptyIcon(boolean z10) {
        this.f63050w = z10;
    }

    public void setTextAppearance(int i10) {
        C0872i.m4435p(this.f63053z, i10);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f63053z.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f63053z.setText(charSequence);
    }

    /* JADX INFO: renamed from: z */
    public final void m60583z() {
        boolean zM60582D = m60582D();
        CheckedTextView checkedTextView = this.f63053z;
        if (zM60582D) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.f63043A;
            if (frameLayout != null) {
                LinearLayoutCompat.C0577a c0577a = (LinearLayoutCompat.C0577a) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) c0577a).width = -1;
                this.f63043A.setLayoutParams(c0577a);
                return;
            }
            return;
        }
        checkedTextView.setVisibility(0);
        FrameLayout frameLayout2 = this.f63043A;
        if (frameLayout2 != null) {
            LinearLayoutCompat.C0577a c0577a2 = (LinearLayoutCompat.C0577a) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) c0577a2).width = -2;
            this.f63043A.setLayoutParams(c0577a2);
        }
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
