package androidx.constraintlayout.widget;

import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public class Group extends AbstractC0722b {
    public Group(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.AbstractC0722b
    /* JADX INFO: renamed from: j */
    public void mo3535j(ConstraintLayout constraintLayout) {
        m3553i(constraintLayout);
    }

    @Override // androidx.constraintlayout.widget.AbstractC0722b
    /* JADX INFO: renamed from: o */
    public void mo3267o(AttributeSet attributeSet) {
        super.mo3267o(attributeSet);
        this.f3433e = false;
    }

    @Override // androidx.constraintlayout.widget.AbstractC0722b, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m3552h();
    }

    @Override // androidx.constraintlayout.widget.AbstractC0722b
    /* JADX INFO: renamed from: r */
    public void mo3536r(ConstraintLayout constraintLayout) {
        ConstraintLayout.C0718b c0718b = (ConstraintLayout.C0718b) getLayoutParams();
        c0718b.f3394v0.m71160p1(0);
        c0718b.f3394v0.m71101Q0(0);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        m3552h();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        m3552h();
    }
}
