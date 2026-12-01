package p508o6;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import com.zijun.voicelib.llm.LlmConfig;
import p348g7.C13873b;
import p383i2.C14461a;
import p614rp.InterfaceC18235l;

/* JADX INFO: renamed from: o6.q */
/* JADX INFO: loaded from: classes.dex */
public final class C16683q {

    /* JADX INFO: renamed from: a */
    public static final C16683q f86620a = new C16683q();

    /* JADX INFO: renamed from: b */
    public static final Paint f86621b = new Paint(3);

    /* JADX INFO: renamed from: a */
    public final C16672k m83525a(String str, InterfaceC18235l interfaceC18235l, InterfaceC16682p interfaceC16682p) {
        if (!interfaceC16682p.mo83518d(str, interfaceC18235l)) {
            return C16672k.f86609d;
        }
        C14461a c14461a = new C14461a(new C16674l(interfaceC18235l.peek().mo88662u1()));
        return new C16672k(c14461a.m75606H(), c14461a.m75656w());
    }

    /* JADX INFO: renamed from: b */
    public final Bitmap m83526b(Bitmap bitmap, C16672k c16672k) {
        if (!c16672k.m83514b() && !C16684r.m83527a(c16672k)) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width = bitmap.getWidth() / 2.0f;
        float height = bitmap.getHeight() / 2.0f;
        if (c16672k.m83514b()) {
            matrix.postScale(-1.0f, 1.0f, width, height);
        }
        if (C16684r.m83527a(c16672k)) {
            matrix.postRotate(c16672k.m83513a(), width, height);
        }
        RectF rectF = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, bitmap.getWidth(), bitmap.getHeight());
        matrix.mapRect(rectF);
        float f10 = rectF.left;
        if (f10 != LlmConfig.TEMPERATURE_MIN || rectF.top != LlmConfig.TEMPERATURE_MIN) {
            matrix.postTranslate(-f10, -rectF.top);
        }
        Bitmap bitmapCreateBitmap = C16684r.m83528b(c16672k) ? Bitmap.createBitmap(bitmap.getHeight(), bitmap.getWidth(), C13873b.m73615c(bitmap)) : Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), C13873b.m73615c(bitmap));
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, matrix, f86621b);
        bitmap.recycle();
        return bitmapCreateBitmap;
    }
}
