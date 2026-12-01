package p613rn;

import android.animation.TypeEvaluator;

/* JADX INFO: renamed from: rn.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C18192b implements TypeEvaluator<Float> {
    /* JADX INFO: renamed from: a */
    public Float m88495a(float f10, float f11, float f12) {
        return Float.valueOf(f11 + (f10 * (f12 - f11)));
    }

    @Override // android.animation.TypeEvaluator
    public /* bridge */ /* synthetic */ Float evaluate(float f10, Float f11, Float f12) {
        return m88495a(f10, f11.floatValue(), f12.floatValue());
    }
}
