package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.e */
/* JADX INFO: loaded from: classes.dex */
public class C0725e extends ViewGroup {

    /* JADX INFO: renamed from: a */
    public C0724d f3590a;

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.C0718b(layoutParams);
    }

    public C0724d getConstraintSet() {
        if (this.f3590a == null) {
            this.f3590a = new C0724d();
        }
        this.f3590a.m3611q(this);
        return this.f3590a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.e$a */
    public static class a extends ConstraintLayout.C0718b {

        /* JADX INFO: renamed from: A0 */
        public float f3591A0;

        /* JADX INFO: renamed from: B0 */
        public float f3592B0;

        /* JADX INFO: renamed from: C0 */
        public float f3593C0;

        /* JADX INFO: renamed from: D0 */
        public float f3594D0;

        /* JADX INFO: renamed from: E0 */
        public float f3595E0;

        /* JADX INFO: renamed from: F0 */
        public float f3596F0;

        /* JADX INFO: renamed from: G0 */
        public float f3597G0;

        /* JADX INFO: renamed from: H0 */
        public float f3598H0;

        /* JADX INFO: renamed from: I0 */
        public float f3599I0;

        /* JADX INFO: renamed from: J0 */
        public float f3600J0;

        /* JADX INFO: renamed from: x0 */
        public float f3601x0;

        /* JADX INFO: renamed from: y0 */
        public boolean f3602y0;

        /* JADX INFO: renamed from: z0 */
        public float f3603z0;

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3601x0 = 1.0f;
            this.f3602y0 = false;
            this.f3603z0 = LlmConfig.TEMPERATURE_MIN;
            this.f3591A0 = LlmConfig.TEMPERATURE_MIN;
            this.f3592B0 = LlmConfig.TEMPERATURE_MIN;
            this.f3593C0 = LlmConfig.TEMPERATURE_MIN;
            this.f3594D0 = 1.0f;
            this.f3595E0 = 1.0f;
            this.f3596F0 = LlmConfig.TEMPERATURE_MIN;
            this.f3597G0 = LlmConfig.TEMPERATURE_MIN;
            this.f3598H0 = LlmConfig.TEMPERATURE_MIN;
            this.f3599I0 = LlmConfig.TEMPERATURE_MIN;
            this.f3600J0 = LlmConfig.TEMPERATURE_MIN;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ConstraintSet);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.ConstraintSet_android_alpha) {
                    this.f3601x0 = typedArrayObtainStyledAttributes.getFloat(index, this.f3601x0);
                } else if (index == R$styleable.ConstraintSet_android_elevation) {
                    this.f3603z0 = typedArrayObtainStyledAttributes.getFloat(index, this.f3603z0);
                    this.f3602y0 = true;
                } else if (index == R$styleable.ConstraintSet_android_rotationX) {
                    this.f3592B0 = typedArrayObtainStyledAttributes.getFloat(index, this.f3592B0);
                } else if (index == R$styleable.ConstraintSet_android_rotationY) {
                    this.f3593C0 = typedArrayObtainStyledAttributes.getFloat(index, this.f3593C0);
                } else if (index == R$styleable.ConstraintSet_android_rotation) {
                    this.f3591A0 = typedArrayObtainStyledAttributes.getFloat(index, this.f3591A0);
                } else if (index == R$styleable.ConstraintSet_android_scaleX) {
                    this.f3594D0 = typedArrayObtainStyledAttributes.getFloat(index, this.f3594D0);
                } else if (index == R$styleable.ConstraintSet_android_scaleY) {
                    this.f3595E0 = typedArrayObtainStyledAttributes.getFloat(index, this.f3595E0);
                } else if (index == R$styleable.ConstraintSet_android_transformPivotX) {
                    this.f3596F0 = typedArrayObtainStyledAttributes.getFloat(index, this.f3596F0);
                } else if (index == R$styleable.ConstraintSet_android_transformPivotY) {
                    this.f3597G0 = typedArrayObtainStyledAttributes.getFloat(index, this.f3597G0);
                } else if (index == R$styleable.ConstraintSet_android_translationX) {
                    this.f3598H0 = typedArrayObtainStyledAttributes.getFloat(index, this.f3598H0);
                } else if (index == R$styleable.ConstraintSet_android_translationY) {
                    this.f3599I0 = typedArrayObtainStyledAttributes.getFloat(index, this.f3599I0);
                } else if (index == R$styleable.ConstraintSet_android_translationZ) {
                    this.f3600J0 = typedArrayObtainStyledAttributes.getFloat(index, this.f3600J0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public a(int i10, int i11) {
            super(i10, i11);
            this.f3601x0 = 1.0f;
            this.f3602y0 = false;
            this.f3603z0 = LlmConfig.TEMPERATURE_MIN;
            this.f3591A0 = LlmConfig.TEMPERATURE_MIN;
            this.f3592B0 = LlmConfig.TEMPERATURE_MIN;
            this.f3593C0 = LlmConfig.TEMPERATURE_MIN;
            this.f3594D0 = 1.0f;
            this.f3595E0 = 1.0f;
            this.f3596F0 = LlmConfig.TEMPERATURE_MIN;
            this.f3597G0 = LlmConfig.TEMPERATURE_MIN;
            this.f3598H0 = LlmConfig.TEMPERATURE_MIN;
            this.f3599I0 = LlmConfig.TEMPERATURE_MIN;
            this.f3600J0 = LlmConfig.TEMPERATURE_MIN;
        }
    }
}
