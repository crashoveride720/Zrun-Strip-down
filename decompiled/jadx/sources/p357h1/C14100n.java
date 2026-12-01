package p357h1;

import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.AbstractC0722b;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R$styleable;
import java.util.HashMap;

/* JADX INFO: renamed from: h1.n */
/* JADX INFO: loaded from: classes.dex */
public class C14100n extends AbstractC0722b implements MotionLayout.InterfaceC0708j {

    /* JADX INFO: renamed from: j */
    public boolean f77869j;

    /* JADX INFO: renamed from: k */
    public boolean f77870k;

    /* JADX INFO: renamed from: l */
    public float f77871l;

    /* JADX INFO: renamed from: m */
    public View[] f77872m;

    /* JADX INFO: renamed from: A */
    public void m74266A(MotionLayout motionLayout) {
    }

    /* JADX INFO: renamed from: B */
    public void m74267B(Canvas canvas) {
    }

    /* JADX INFO: renamed from: C */
    public void m74268C(Canvas canvas) {
    }

    /* JADX INFO: renamed from: D */
    public void m74269D(MotionLayout motionLayout, HashMap<View, C14099m> map) {
    }

    /* JADX INFO: renamed from: E */
    public void m74270E(View view, float f10) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC0708j
    /* JADX INFO: renamed from: a */
    public void mo3369a(MotionLayout motionLayout, int i10, int i11, float f10) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC0708j
    /* JADX INFO: renamed from: b */
    public void mo3370b(MotionLayout motionLayout, int i10) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC0708j
    /* JADX INFO: renamed from: c */
    public void mo3371c(MotionLayout motionLayout, int i10, int i11) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC0708j
    /* JADX INFO: renamed from: d */
    public void mo3372d(MotionLayout motionLayout, int i10, boolean z10, float f10) {
    }

    public float getProgress() {
        return this.f77871l;
    }

    @Override // androidx.constraintlayout.widget.AbstractC0722b
    /* JADX INFO: renamed from: o */
    public void mo3267o(AttributeSet attributeSet) {
        super.mo3267o(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.MotionHelper);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.MotionHelper_onShow) {
                    this.f77869j = typedArrayObtainStyledAttributes.getBoolean(index, this.f77869j);
                } else if (index == R$styleable.MotionHelper_onHide) {
                    this.f77870k = typedArrayObtainStyledAttributes.getBoolean(index, this.f77870k);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setProgress(float f10) {
        this.f77871l = f10;
        int i10 = 0;
        if (this.f3430b > 0) {
            this.f77872m = m3557n((ConstraintLayout) getParent());
            while (i10 < this.f3430b) {
                m74270E(this.f77872m[i10], f10);
                i10++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i10 < childCount) {
            View childAt = viewGroup.getChildAt(i10);
            if (!(childAt instanceof C14100n)) {
                m74270E(childAt, f10);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: x */
    public boolean m74271x() {
        return false;
    }

    /* JADX INFO: renamed from: y */
    public boolean m74272y() {
        return this.f77870k;
    }

    /* JADX INFO: renamed from: z */
    public boolean m74273z() {
        return this.f77869j;
    }
}
