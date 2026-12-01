package p333ff;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* JADX INFO: renamed from: ff.g */
/* JADX INFO: loaded from: classes4.dex */
public class C13676g implements TypeEvaluator<Matrix> {

    /* JADX INFO: renamed from: a */
    public final float[] f76483a = new float[9];

    /* JADX INFO: renamed from: b */
    public final float[] f76484b = new float[9];

    /* JADX INFO: renamed from: c */
    public final Matrix f76485c = new Matrix();

    /* JADX INFO: renamed from: a */
    public Matrix mo60571a(float f10, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.f76483a);
        matrix2.getValues(this.f76484b);
        for (int i10 = 0; i10 < 9; i10++) {
            float[] fArr = this.f76484b;
            float f11 = fArr[i10];
            float f12 = this.f76483a[i10];
            fArr[i10] = f12 + ((f11 - f12) * f10);
        }
        this.f76485c.setValues(this.f76484b);
        return this.f76485c;
    }
}
