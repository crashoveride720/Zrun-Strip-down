package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$styleable;
import androidx.appcompat.view.menu.C0536e;
import androidx.core.view.C0762c1;
import androidx.core.view.C0792j1;
import com.artillery.ctc.uitls.MemoryConstants;
import p400j.AbstractC14702b;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends AbstractC0596a {

    /* JADX INFO: renamed from: i */
    public CharSequence f2204i;

    /* JADX INFO: renamed from: j */
    public CharSequence f2205j;

    /* JADX INFO: renamed from: k */
    public View f2206k;

    /* JADX INFO: renamed from: l */
    public View f2207l;

    /* JADX INFO: renamed from: m */
    public View f2208m;

    /* JADX INFO: renamed from: n */
    public LinearLayout f2209n;

    /* JADX INFO: renamed from: o */
    public TextView f2210o;

    /* JADX INFO: renamed from: p */
    public TextView f2211p;

    /* JADX INFO: renamed from: q */
    public int f2212q;

    /* JADX INFO: renamed from: r */
    public int f2213r;

    /* JADX INFO: renamed from: s */
    public boolean f2214s;

    /* JADX INFO: renamed from: t */
    public int f2215t;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarContextView$a */
    public class ViewOnClickListenerC0545a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC14702b f2216a;

        public ViewOnClickListenerC0545a(AbstractC14702b abstractC14702b) {
            this.f2216a = abstractC14702b;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f2216a.mo2057c();
        }
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C0646w0 c0646w0M2775v = C0646w0.m2775v(context, attributeSet, R$styleable.ActionMode, i10, 0);
        setBackground(c0646w0M2775v.m2782g(R$styleable.ActionMode_background));
        this.f2212q = c0646w0M2775v.m2789n(R$styleable.ActionMode_titleTextStyle, 0);
        this.f2213r = c0646w0M2775v.m2789n(R$styleable.ActionMode_subtitleTextStyle, 0);
        this.f2483e = c0646w0M2775v.m2788m(R$styleable.ActionMode_height, 0);
        this.f2215t = c0646w0M2775v.m2789n(R$styleable.ActionMode_closeItemLayout, R$layout.abc_action_mode_close_item_material);
        c0646w0M2775v.m2796x();
    }

    @Override // androidx.appcompat.widget.AbstractC0596a
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ C0792j1 mo2251f(int i10, long j10) {
        return super.mo2251f(i10, j10);
    }

    /* JADX INFO: renamed from: g */
    public void m2252g() {
        if (this.f2206k == null) {
            m2256k();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.AbstractC0596a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.AbstractC0596a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f2205j;
    }

    public CharSequence getTitle() {
        return this.f2204i;
    }

    /* JADX INFO: renamed from: h */
    public void m2253h(AbstractC14702b abstractC14702b) {
        View view = this.f2206k;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f2215t, (ViewGroup) this, false);
            this.f2206k = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f2206k);
        }
        View viewFindViewById = this.f2206k.findViewById(R$id.action_mode_close_button);
        this.f2207l = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC0545a(abstractC14702b));
        C0536e c0536e = (C0536e) abstractC14702b.mo2059e();
        ActionMenuPresenter actionMenuPresenter = this.f2482d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m2288A();
        }
        ActionMenuPresenter actionMenuPresenter2 = new ActionMenuPresenter(getContext());
        this.f2482d = actionMenuPresenter2;
        actionMenuPresenter2.m2299L(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        c0536e.m2172c(this.f2482d, this.f2480b);
        ActionMenuView actionMenuView = (ActionMenuView) this.f2482d.mo2103q(this);
        this.f2481c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f2481c, layoutParams);
    }

    /* JADX INFO: renamed from: i */
    public final void m2254i() {
        if (this.f2209n == null) {
            LayoutInflater.from(getContext()).inflate(R$layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f2209n = linearLayout;
            this.f2210o = (TextView) linearLayout.findViewById(R$id.action_bar_title);
            this.f2211p = (TextView) this.f2209n.findViewById(R$id.action_bar_subtitle);
            if (this.f2212q != 0) {
                this.f2210o.setTextAppearance(getContext(), this.f2212q);
            }
            if (this.f2213r != 0) {
                this.f2211p.setTextAppearance(getContext(), this.f2213r);
            }
        }
        this.f2210o.setText(this.f2204i);
        this.f2211p.setText(this.f2205j);
        boolean zIsEmpty = TextUtils.isEmpty(this.f2204i);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f2205j);
        this.f2211p.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f2209n.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f2209n.getParent() == null) {
            addView(this.f2209n);
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m2255j() {
        return this.f2214s;
    }

    /* JADX INFO: renamed from: k */
    public void m2256k() {
        removeAllViews();
        this.f2208m = null;
        this.f2481c = null;
        this.f2482d = null;
        View view = this.f2207l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    /* JADX INFO: renamed from: l */
    public boolean m2257l() {
        ActionMenuPresenter actionMenuPresenter = this.f2482d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.m2300M();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActionMenuPresenter actionMenuPresenter = this.f2482d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m2291D();
            this.f2482d.m2292E();
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0596a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean zM2533b = C0607d1.m2533b(this);
        int paddingRight = zM2533b ? (i12 - i10) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
        View view = this.f2206k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f2206k.getLayoutParams();
            int i14 = zM2533b ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i15 = zM2533b ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iM2472d = AbstractC0596a.m2472d(paddingRight, i14, zM2533b);
            paddingRight = AbstractC0596a.m2472d(iM2472d + m2474e(this.f2206k, iM2472d, paddingTop, paddingTop2, zM2533b), i15, zM2533b);
        }
        int iM2474e = paddingRight;
        LinearLayout linearLayout = this.f2209n;
        if (linearLayout != null && this.f2208m == null && linearLayout.getVisibility() != 8) {
            iM2474e += m2474e(this.f2209n, iM2474e, paddingTop, paddingTop2, zM2533b);
        }
        View view2 = this.f2208m;
        if (view2 != null) {
            m2474e(view2, iM2474e, paddingTop, paddingTop2, zM2533b);
        }
        int paddingLeft = zM2533b ? getPaddingLeft() : (i12 - i10) - getPaddingRight();
        ActionMenuView actionMenuView = this.f2481c;
        if (actionMenuView != null) {
            m2474e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zM2533b);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int i12 = MemoryConstants.f12967GB;
        if (mode != 1073741824) {
            C18248r0.m88772a(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
            return;
        }
        if (View.MeasureSpec.getMode(i11) == 0) {
            C18248r0.m88772a(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
            return;
        }
        int size = View.MeasureSpec.getSize(i10);
        int size2 = this.f2483e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i11);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f2206k;
        if (view != null) {
            int iM2473c = m2473c(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f2206k.getLayoutParams();
            paddingLeft = iM2473c - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f2481c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = m2473c(this.f2481c, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f2209n;
        if (linearLayout != null && this.f2208m == null) {
            if (this.f2214s) {
                this.f2209n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f2209n.getMeasuredWidth();
                boolean z10 = measuredWidth <= paddingLeft;
                if (z10) {
                    paddingLeft -= measuredWidth;
                }
                this.f2209n.setVisibility(z10 ? 0 : 8);
            } else {
                paddingLeft = m2473c(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f2208m;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i13 = layoutParams.width;
            int i14 = i13 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i13 >= 0) {
                paddingLeft = Math.min(i13, paddingLeft);
            }
            int i15 = layoutParams.height;
            if (i15 == -2) {
                i12 = Integer.MIN_VALUE;
            }
            if (i15 >= 0) {
                iMin = Math.min(i15, iMin);
            }
            this.f2208m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i14), View.MeasureSpec.makeMeasureSpec(iMin, i12));
        }
        if (this.f2483e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            int measuredHeight = getChildAt(i17).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i16) {
                i16 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i16);
    }

    @Override // androidx.appcompat.widget.AbstractC0596a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbstractC0596a
    public void setContentHeight(int i10) {
        this.f2483e = i10;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f2208m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f2208m = view;
        if (view != null && (linearLayout = this.f2209n) != null) {
            removeView(linearLayout);
            this.f2209n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f2205j = charSequence;
        m2254i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f2204i = charSequence;
        m2254i();
        C0762c1.m4025r0(this, charSequence);
    }

    public void setTitleOptional(boolean z10) {
        if (z10 != this.f2214s) {
            requestLayout();
        }
        this.f2214s = z10;
    }

    @Override // androidx.appcompat.widget.AbstractC0596a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.actionModeStyle);
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }
}
