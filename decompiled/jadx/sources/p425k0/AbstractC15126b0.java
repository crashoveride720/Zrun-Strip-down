package p425k0;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.InterfaceC0667d;
import p022b0.InterfaceC1431w;
import p038c0.C2072f;
import p038c0.C2083q;
import p401j0.C14711b;
import p630t1.C18595i;

/* JADX INFO: renamed from: k0.b0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC15126b0<T> {
    /* JADX INFO: renamed from: j */
    public static AbstractC15126b0<Bitmap> m78209j(Bitmap bitmap, C2072f c2072f, Rect rect, int i10, Matrix matrix, InterfaceC1431w interfaceC1431w) {
        return new C15125b(bitmap, c2072f, 42, new Size(bitmap.getWidth(), bitmap.getHeight()), rect, i10, matrix, interfaceC1431w);
    }

    /* JADX INFO: renamed from: k */
    public static AbstractC15126b0<InterfaceC0667d> m78210k(InterfaceC0667d interfaceC0667d, C2072f c2072f, Rect rect, int i10, Matrix matrix, InterfaceC1431w interfaceC1431w) {
        return m78211l(interfaceC0667d, c2072f, new Size(interfaceC0667d.getWidth(), interfaceC0667d.getHeight()), rect, i10, matrix, interfaceC1431w);
    }

    /* JADX INFO: renamed from: l */
    public static AbstractC15126b0<InterfaceC0667d> m78211l(InterfaceC0667d interfaceC0667d, C2072f c2072f, Size size, Rect rect, int i10, Matrix matrix, InterfaceC1431w interfaceC1431w) {
        if (C14711b.m76408j(interfaceC0667d.getFormat())) {
            C18595i.m90008h(c2072f, "JPEG image must have Exif.");
        }
        return new C15125b(interfaceC0667d, c2072f, interfaceC0667d.getFormat(), size, rect, i10, matrix, interfaceC1431w);
    }

    /* JADX INFO: renamed from: m */
    public static AbstractC15126b0<byte[]> m78212m(byte[] bArr, C2072f c2072f, int i10, Size size, Rect rect, int i11, Matrix matrix, InterfaceC1431w interfaceC1431w) {
        return new C15125b(bArr, c2072f, i10, size, rect, i11, matrix, interfaceC1431w);
    }

    /* JADX INFO: renamed from: a */
    public abstract InterfaceC1431w mo78201a();

    /* JADX INFO: renamed from: b */
    public abstract Rect mo78202b();

    /* JADX INFO: renamed from: c */
    public abstract T mo78203c();

    /* JADX INFO: renamed from: d */
    public abstract C2072f mo78204d();

    /* JADX INFO: renamed from: e */
    public abstract int mo78205e();

    /* JADX INFO: renamed from: f */
    public abstract int mo78206f();

    /* JADX INFO: renamed from: g */
    public abstract Matrix mo78207g();

    /* JADX INFO: renamed from: h */
    public abstract Size mo78208h();

    /* JADX INFO: renamed from: i */
    public boolean m78213i() {
        return C2083q.m8944h(mo78202b(), mo78208h());
    }
}
