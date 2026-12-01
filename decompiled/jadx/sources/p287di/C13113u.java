package p287di;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import java.io.ByteArrayOutputStream;
import p580qg.C17679n;
import p580qg.C17685t;

/* JADX INFO: renamed from: di.u */
/* JADX INFO: loaded from: classes4.dex */
public class C13113u {

    /* JADX INFO: renamed from: a */
    public C13109q f73806a;

    /* JADX INFO: renamed from: b */
    public int f73807b;

    /* JADX INFO: renamed from: c */
    public int f73808c;

    /* JADX INFO: renamed from: d */
    public Rect f73809d;

    /* JADX INFO: renamed from: e */
    public int f73810e = 1;

    /* JADX INFO: renamed from: f */
    public boolean f73811f;

    public C13113u(byte[] bArr, int i10, int i11, int i12, int i13) {
        this.f73806a = new C13109q(bArr, i10, i11);
        this.f73808c = i13;
        this.f73807b = i12;
        if (i10 * i11 <= bArr.length) {
            return;
        }
        throw new IllegalArgumentException("Image data does not match the resolution. " + i10 + "x" + i11 + " > " + bArr.length);
    }

    /* JADX INFO: renamed from: a */
    public C17679n m70478a() {
        C13109q c13109qM70463a = this.f73806a.m70467h(this.f73808c).m70463a(this.f73809d, this.f73810e);
        return new C17679n(c13109qM70463a.m70464b(), c13109qM70463a.m70466d(), c13109qM70463a.m70465c(), 0, 0, c13109qM70463a.m70466d(), c13109qM70463a.m70465c(), false);
    }

    /* JADX INFO: renamed from: b */
    public Bitmap m70479b(Rect rect, int i10) {
        if (rect == null) {
            rect = new Rect(0, 0, this.f73806a.m70466d(), this.f73806a.m70465c());
        } else if (m70480c()) {
            rect = new Rect(rect.top, rect.left, rect.bottom, rect.right);
        }
        YuvImage yuvImage = new YuvImage(this.f73806a.m70464b(), this.f73807b, this.f73806a.m70466d(), this.f73806a.m70465c(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(rect, 90, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = i10;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
        if (this.f73808c == 0) {
            return bitmapDecodeByteArray;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(this.f73808c);
        return Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
    }

    /* JADX INFO: renamed from: c */
    public boolean m70480c() {
        return this.f73808c % 180 != 0;
    }

    /* JADX INFO: renamed from: d */
    public void m70481d(Rect rect) {
        this.f73809d = rect;
    }

    /* JADX INFO: renamed from: e */
    public void m70482e(boolean z10) {
        this.f73811f = z10;
    }

    /* JADX INFO: renamed from: f */
    public C17685t m70483f(C17685t c17685t) {
        float fM86265c = (c17685t.m86265c() * this.f73810e) + this.f73809d.left;
        float fM86266d = (c17685t.m86266d() * this.f73810e) + this.f73809d.top;
        if (this.f73811f) {
            fM86265c = this.f73806a.m70466d() - fM86265c;
        }
        return new C17685t(fM86265c, fM86266d);
    }
}
