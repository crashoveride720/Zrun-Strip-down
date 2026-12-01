package p333ff;

import android.graphics.Matrix;
import android.util.Property;
import android.widget.ImageView;

/* JADX INFO: renamed from: ff.f */
/* JADX INFO: loaded from: classes4.dex */
public class C13675f extends Property<ImageView, Matrix> {

    /* JADX INFO: renamed from: a */
    public final Matrix f76482a;

    public C13675f() {
        super(Matrix.class, "imageMatrixProperty");
        this.f76482a = new Matrix();
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Matrix get(ImageView imageView) {
        this.f76482a.set(imageView.getImageMatrix());
        return this.f76482a;
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void set(ImageView imageView, Matrix matrix) {
        imageView.setImageMatrix(matrix);
    }
}
