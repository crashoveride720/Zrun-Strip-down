package p001a0;

import android.graphics.Bitmap;
import androidx.camera.core.C0669f;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.InterfaceC0667d;
import java.nio.ByteBuffer;
import p401j0.C14711b;
import p425k0.AbstractC15126b0;
import p425k0.InterfaceC15124a0;
import p742y.C20287d1;
import p742y.C20355x0;

/* JADX INFO: renamed from: a0.w */
/* JADX INFO: loaded from: classes.dex */
public class C0054w implements InterfaceC15124a0<AbstractC15126b0<InterfaceC0667d>, Bitmap> {
    @Override // p425k0.InterfaceC15124a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Bitmap apply(AbstractC15126b0<InterfaceC0667d> abstractC15126b0) throws Throwable {
        Bitmap bitmapM76410l;
        C0669f c0669f = null;
        try {
            try {
                if (abstractC15126b0.mo78205e() == 35) {
                    InterfaceC0667d interfaceC0667dMo78203c = abstractC15126b0.mo78203c();
                    boolean z10 = abstractC15126b0.mo78206f() % 180 != 0;
                    C0669f c0669f2 = new C0669f(C20287d1.m95759a(z10 ? interfaceC0667dMo78203c.getHeight() : interfaceC0667dMo78203c.getWidth(), z10 ? interfaceC0667dMo78203c.getWidth() : interfaceC0667dMo78203c.getHeight(), 1, 2));
                    try {
                        InterfaceC0667d interfaceC0667dM3080g = ImageProcessingUtil.m3080g(interfaceC0667dMo78203c, c0669f2, ByteBuffer.allocateDirect(interfaceC0667dMo78203c.getWidth() * interfaceC0667dMo78203c.getHeight() * 4), abstractC15126b0.mo78206f(), false);
                        interfaceC0667dMo78203c.close();
                        if (interfaceC0667dM3080g == null) {
                            throw new C20355x0(0, "Can't covert YUV to RGB", null);
                        }
                        bitmapM76410l = C14711b.m76400b(interfaceC0667dM3080g);
                        interfaceC0667dM3080g.close();
                        c0669f = c0669f2;
                    } catch (UnsupportedOperationException e10) {
                        e = e10;
                        throw new C20355x0(0, "Can't convert " + (abstractC15126b0.mo78205e() == 35 ? "YUV" : "JPEG") + " to bitmap", e);
                    } catch (Throwable th2) {
                        th = th2;
                        c0669f = c0669f2;
                        if (c0669f != null) {
                            c0669f.close();
                        }
                        throw th;
                    }
                } else {
                    if (abstractC15126b0.mo78205e() != 256) {
                        throw new IllegalArgumentException("Invalid postview image format : " + abstractC15126b0.mo78205e());
                    }
                    InterfaceC0667d interfaceC0667dMo78203c2 = abstractC15126b0.mo78203c();
                    Bitmap bitmapM76400b = C14711b.m76400b(interfaceC0667dMo78203c2);
                    interfaceC0667dMo78203c2.close();
                    bitmapM76410l = C14711b.m76410l(bitmapM76400b, abstractC15126b0.mo78206f());
                }
                if (c0669f != null) {
                    c0669f.close();
                }
                return bitmapM76410l;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (UnsupportedOperationException e11) {
            e = e11;
        }
    }
}
