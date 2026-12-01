package ni;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: ni.c */
/* JADX INFO: loaded from: classes2.dex */
public class C16484c {

    /* JADX INFO: renamed from: a */
    public InterfaceC16486e f85962a;

    /* JADX INFO: renamed from: b */
    public File f85963b;

    /* JADX INFO: renamed from: c */
    public int f85964c;

    /* JADX INFO: renamed from: d */
    public int f85965d;

    /* JADX INFO: renamed from: e */
    public boolean f85966e;

    /* JADX INFO: renamed from: f */
    public int f85967f;

    public C16484c(InterfaceC16486e interfaceC16486e, File file, boolean z10, int i10) throws IOException {
        this.f85963b = file;
        this.f85962a = interfaceC16486e;
        this.f85966e = z10;
        this.f85967f = i10 <= 0 ? 80 : i10;
        if (interfaceC16486e.mo82825b() != null && interfaceC16486e.mo82825b().getWidth() > 0 && interfaceC16486e.mo82825b().getHeight() > 0) {
            this.f85964c = interfaceC16486e.mo82825b().getWidth();
            this.f85965d = interfaceC16486e.mo82825b().getHeight();
            return;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inSampleSize = 1;
        BitmapFactory.decodeStream(interfaceC16486e.mo82823a(), null, options);
        this.f85964c = options.outWidth;
        this.f85965d = options.outHeight;
    }

    /* JADX INFO: renamed from: a */
    public File m82820a() throws IOException {
        int orientation;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = m82821b();
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(this.f85962a.mo82823a(), null, options);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (this.f85962a.mo82825b() != null && !this.f85962a.mo82825b().isCut() && EnumC16482a.SINGLE.m82818d(this.f85962a.mo82825b().getMimeType()) && (orientation = this.f85962a.mo82825b().getOrientation()) > 0) {
            boolean z10 = true;
            if (orientation == 3) {
                orientation = 180;
            } else if (orientation == 6) {
                orientation = 90;
            } else if (orientation != 8) {
                z10 = false;
            } else {
                orientation = 270;
            }
            if (z10) {
                bitmapDecodeStream = m82822c(bitmapDecodeStream, orientation);
            }
        }
        if (bitmapDecodeStream != null) {
            int i10 = this.f85967f;
            if (i10 <= 0 || i10 > 100) {
                i10 = 80;
            }
            this.f85967f = i10;
            bitmapDecodeStream.compress(this.f85966e ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, i10, byteArrayOutputStream);
            bitmapDecodeStream.recycle();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(this.f85963b);
        fileOutputStream.write(byteArrayOutputStream.toByteArray());
        fileOutputStream.flush();
        fileOutputStream.close();
        byteArrayOutputStream.close();
        return this.f85963b;
    }

    /* JADX INFO: renamed from: b */
    public final int m82821b() {
        int i10 = this.f85964c;
        if (i10 % 2 == 1) {
            i10++;
        }
        this.f85964c = i10;
        int i11 = this.f85965d;
        if (i11 % 2 == 1) {
            i11++;
        }
        this.f85965d = i11;
        int iMax = Math.max(i10, i11);
        float fMin = Math.min(this.f85964c, this.f85965d) / iMax;
        if (fMin > 1.0f || fMin <= 0.5625d) {
            double d10 = fMin;
            if (d10 > 0.5625d || d10 <= 0.5d) {
                return (int) Math.ceil(((double) iMax) / (1280.0d / d10));
            }
            int i12 = iMax / 1280;
            if (i12 == 0) {
                return 1;
            }
            return i12;
        }
        if (iMax < 1664) {
            return 1;
        }
        if (iMax < 4990) {
            return 2;
        }
        if (iMax <= 4990 || iMax >= 10240) {
            return iMax / 1280;
        }
        return 4;
    }

    /* JADX INFO: renamed from: c */
    public final Bitmap m82822c(Bitmap bitmap, int i10) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i10);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }
}
