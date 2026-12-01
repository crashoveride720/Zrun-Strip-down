package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0758b2;
import androidx.core.view.C0762c1;
import androidx.core.view.C0830t;
import com.artillery.ctc.uitls.MemoryConstants;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;
import p503o1.C16638a;

/* JADX INFO: renamed from: com.google.android.material.appbar.b */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10275b extends C10276c<View> {

    /* JADX INFO: renamed from: d */
    public final Rect f62302d;

    /* JADX INFO: renamed from: e */
    public final Rect f62303e;

    /* JADX INFO: renamed from: f */
    public int f62304f;

    /* JADX INFO: renamed from: g */
    public int f62305g;

    public AbstractC10275b() {
        this.f62302d = new Rect();
        this.f62303e = new Rect();
        this.f62304f = 0;
    }

    /* JADX INFO: renamed from: R */
    private static int m59606R(int i10) {
        if (i10 == 0) {
            return 8388659;
        }
        return i10;
    }

    @Override // com.google.android.material.appbar.C10276c
    /* JADX INFO: renamed from: J */
    public void mo59607J(CoordinatorLayout coordinatorLayout, View view, int i10) {
        View viewMo59580L = mo59580L(coordinatorLayout.getDependencies(view));
        if (viewMo59580L == null) {
            super.mo59607J(coordinatorLayout, view, i10);
            this.f62304f = 0;
            return;
        }
        CoordinatorLayout.C0737f c0737f = (CoordinatorLayout.C0737f) view.getLayoutParams();
        Rect rect = this.f62302d;
        rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0737f).leftMargin, viewMo59580L.getBottom() + ((ViewGroup.MarginLayoutParams) c0737f).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c0737f).rightMargin, ((coordinatorLayout.getHeight() + viewMo59580L.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c0737f).bottomMargin);
        C0758b2 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null && C0762c1.m4036x(coordinatorLayout) && !C0762c1.m4036x(view)) {
            rect.left += lastWindowInsets.m3870j();
            rect.right -= lastWindowInsets.m3871k();
        }
        Rect rect2 = this.f62303e;
        C0830t.m4299a(m59606R(c0737f.f3653c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i10);
        int iM59608M = m59608M(viewMo59580L);
        view.layout(rect2.left, rect2.top - iM59608M, rect2.right, rect2.bottom - iM59608M);
        this.f62304f = rect2.top - viewMo59580L.getBottom();
    }

    /* JADX INFO: renamed from: L */
    public abstract View mo59580L(List<View> list);

    /* JADX INFO: renamed from: M */
    public final int m59608M(View view) {
        if (this.f62305g == 0) {
            return 0;
        }
        float fMo59581N = mo59581N(view);
        int i10 = this.f62305g;
        return C16638a.m83414b((int) (fMo59581N * i10), 0, i10);
    }

    /* JADX INFO: renamed from: N */
    public float mo59581N(View view) {
        return 1.0f;
    }

    /* JADX INFO: renamed from: O */
    public final int m59609O() {
        return this.f62305g;
    }

    /* JADX INFO: renamed from: P */
    public int mo59582P(View view) {
        return view.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: Q */
    public final int m59610Q() {
        return this.f62304f;
    }

    /* JADX INFO: renamed from: S */
    public final void m59611S(int i10) {
        this.f62305g = i10;
    }

    /* JADX INFO: renamed from: T */
    public boolean mo59612T() {
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: q */
    public boolean mo3723q(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
        View viewMo59580L;
        C0758b2 lastWindowInsets;
        int i14 = view.getLayoutParams().height;
        if ((i14 != -1 && i14 != -2) || (viewMo59580L = mo59580L(coordinatorLayout.getDependencies(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i12);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (C0762c1.m4036x(viewMo59580L) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.m3872l() + lastWindowInsets.m3869i();
        }
        int iMo59582P = size + mo59582P(viewMo59580L);
        int measuredHeight = viewMo59580L.getMeasuredHeight();
        if (mo59612T()) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(LlmConfig.TEMPERATURE_MIN);
            iMo59582P -= measuredHeight;
        }
        coordinatorLayout.m3665D(view, i10, i11, View.MeasureSpec.makeMeasureSpec(iMo59582P, i14 == -1 ? MemoryConstants.f12967GB : Integer.MIN_VALUE), i13);
        return true;
    }

    public AbstractC10275b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f62302d = new Rect();
        this.f62303e = new Rect();
        this.f62304f = 0;
    }
}
