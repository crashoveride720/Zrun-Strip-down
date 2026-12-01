package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import com.zijun.voicelib.llm.LlmConfig;
import p294e1.C13253m;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0730j extends AbstractC0722b {

    /* JADX INFO: renamed from: j */
    public boolean f3623j;

    /* JADX INFO: renamed from: k */
    public boolean f3624k;

    public AbstractC0730j(Context context, AttributeSet attributeSet) {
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
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.ConstraintLayout_Layout_android_visibility) {
                    this.f3623j = true;
                } else if (index == R$styleable.ConstraintLayout_Layout_android_elevation) {
                    this.f3624k = true;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.AbstractC0722b, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f3623j || this.f3624k) {
            ViewParent parent = getParent();
            if (parent instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) parent;
                int visibility = getVisibility();
                float elevation = getElevation();
                for (int i10 = 0; i10 < this.f3430b; i10++) {
                    View viewById = constraintLayout.getViewById(this.f3429a[i10]);
                    if (viewById != null) {
                        if (this.f3623j) {
                            viewById.setVisibility(visibility);
                        }
                        if (this.f3624k && elevation > LlmConfig.TEMPERATURE_MIN) {
                            viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                        }
                    }
                }
            }
        }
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

    /* JADX INFO: renamed from: x */
    public void mo3270x(C13253m c13253m, int i10, int i11) {
    }
}
