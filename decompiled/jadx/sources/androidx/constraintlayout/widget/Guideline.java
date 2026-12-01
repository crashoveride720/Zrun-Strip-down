package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class Guideline extends View {

    /* JADX INFO: renamed from: a */
    public boolean f3409a;

    public Guideline(Context context) {
        super(context);
        this.f3409a = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z10) {
        this.f3409a = z10;
    }

    public void setGuidelineBegin(int i10) {
        ConstraintLayout.C0718b c0718b = (ConstraintLayout.C0718b) getLayoutParams();
        if (this.f3409a && c0718b.f3351a == i10) {
            return;
        }
        c0718b.f3351a = i10;
        setLayoutParams(c0718b);
    }

    public void setGuidelineEnd(int i10) {
        ConstraintLayout.C0718b c0718b = (ConstraintLayout.C0718b) getLayoutParams();
        if (this.f3409a && c0718b.f3353b == i10) {
            return;
        }
        c0718b.f3353b = i10;
        setLayoutParams(c0718b);
    }

    public void setGuidelinePercent(float f10) {
        ConstraintLayout.C0718b c0718b = (ConstraintLayout.C0718b) getLayoutParams();
        if (this.f3409a && c0718b.f3355c == f10) {
            return;
        }
        c0718b.f3355c = f10;
        setLayoutParams(c0718b);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
    }

    public Guideline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3409a = true;
        super.setVisibility(8);
    }
}
