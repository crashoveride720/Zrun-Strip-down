package p300e7;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import p045c7.EnumC2141f;
import p508o6.C16668i;

/* JADX INFO: renamed from: e7.d */
/* JADX INFO: loaded from: classes.dex */
public final class C13293d {
    /* JADX INFO: renamed from: a */
    public static final Paint m71559a(Bitmap bitmap, int i10, int i11) {
        Matrix matrix = new Matrix();
        float fM83509d = (float) C16668i.m83509d(bitmap.getWidth(), bitmap.getHeight(), i10, i11, EnumC2141f.FILL);
        float f10 = 2;
        matrix.setTranslate((i10 - (bitmap.getWidth() * fM83509d)) / f10, (i11 - (bitmap.getHeight() * fM83509d)) / f10);
        matrix.preScale(fM83509d, fM83509d);
        Paint paint = new Paint(3);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        return paint;
    }
}
