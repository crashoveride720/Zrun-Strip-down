package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.R$styleable;
import androidx.core.widget.C0870g;

/* JADX INFO: renamed from: androidx.appcompat.widget.q */
/* JADX INFO: loaded from: classes.dex */
public class C0633q extends PopupWindow {

    /* JADX INFO: renamed from: b */
    public static final boolean f2703b = false;

    /* JADX INFO: renamed from: a */
    public boolean f2704a;

    public C0633q(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        m2724a(context, attributeSet, i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public final void m2724a(Context context, AttributeSet attributeSet, int i10, int i11) {
        C0646w0 c0646w0M2775v = C0646w0.m2775v(context, attributeSet, R$styleable.PopupWindow, i10, i11);
        if (c0646w0M2775v.m2794s(R$styleable.PopupWindow_overlapAnchor)) {
            m2725b(c0646w0M2775v.m2776a(R$styleable.PopupWindow_overlapAnchor, false));
        }
        setBackgroundDrawable(c0646w0M2775v.m2782g(R$styleable.PopupWindow_android_popupBackground));
        c0646w0M2775v.m2796x();
    }

    /* JADX INFO: renamed from: b */
    public final void m2725b(boolean z10) {
        if (f2703b) {
            this.f2704a = z10;
        } else {
            C0870g.m4407a(this, z10);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i10, int i11) {
        if (f2703b && this.f2704a) {
            i11 -= view.getHeight();
        }
        super.showAsDropDown(view, i10, i11);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i10, int i11, int i12, int i13) {
        if (f2703b && this.f2704a) {
            i11 -= view.getHeight();
        }
        super.update(view, i10, i11, i12, i13);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i10, int i11, int i12) {
        if (f2703b && this.f2704a) {
            i11 -= view.getHeight();
        }
        super.showAsDropDown(view, i10, i11, i12);
    }
}
