package p001a0;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.InterfaceC0667d;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Objects;
import p022b0.C1374h2;
import p038c0.C2072f;
import p038c0.C2083q;
import p381i0.C14432d;
import p401j0.C14711b;
import p425k0.AbstractC15126b0;
import p425k0.InterfaceC15124a0;
import p742y.C20355x0;

/* JADX INFO: renamed from: a0.x */
/* JADX INFO: loaded from: classes.dex */
public final class C0056x implements InterfaceC15124a0<a, AbstractC15126b0<byte[]>> {

    /* JADX INFO: renamed from: a */
    public final C14432d f137a;

    /* JADX INFO: renamed from: a0.x$a */
    public static abstract class a {
        /* JADX INFO: renamed from: c */
        public static a m204c(AbstractC15126b0<InterfaceC0667d> abstractC15126b0, int i10) {
            return new C0010c(abstractC15126b0, i10);
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo39a();

        /* JADX INFO: renamed from: b */
        public abstract AbstractC15126b0<InterfaceC0667d> mo40b();
    }

    public C0056x(C1374h2 c1374h2) {
        this.f137a = new C14432d(c1374h2);
    }

    /* JADX INFO: renamed from: b */
    public static C2072f m200b(byte[] bArr) throws C20355x0 {
        try {
            return C2072f.m8862k(new ByteArrayInputStream(bArr));
        } catch (IOException e10) {
            throw new C20355x0(0, "Failed to extract Exif from YUV-generated JPEG", e10);
        }
    }

    @Override // p425k0.InterfaceC15124a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC15126b0<byte[]> apply(a aVar) throws C20355x0 {
        AbstractC15126b0<byte[]> abstractC15126b0M203d;
        try {
            int iMo78205e = aVar.mo40b().mo78205e();
            if (iMo78205e != 35) {
                if (iMo78205e != 256 && iMo78205e != 4101) {
                    throw new IllegalArgumentException("Unexpected format: " + iMo78205e);
                }
                abstractC15126b0M203d = m202c(aVar, iMo78205e);
            } else {
                abstractC15126b0M203d = m203d(aVar);
            }
            aVar.mo40b().mo78203c().close();
            return abstractC15126b0M203d;
        } catch (Throwable th2) {
            aVar.mo40b().mo78203c().close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC15126b0<byte[]> m202c(a aVar, int i10) {
        AbstractC15126b0<InterfaceC0667d> abstractC15126b0Mo40b = aVar.mo40b();
        byte[] bArrM75368a = this.f137a.m75368a(abstractC15126b0Mo40b.mo78203c());
        C2072f c2072fMo78204d = abstractC15126b0Mo40b.mo78204d();
        Objects.requireNonNull(c2072fMo78204d);
        return AbstractC15126b0.m78212m(bArrM75368a, c2072fMo78204d, i10, abstractC15126b0Mo40b.mo78208h(), abstractC15126b0Mo40b.mo78202b(), abstractC15126b0Mo40b.mo78206f(), abstractC15126b0Mo40b.mo78207g(), abstractC15126b0Mo40b.mo78201a());
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC15126b0<byte[]> m203d(a aVar) throws C20355x0 {
        AbstractC15126b0<InterfaceC0667d> abstractC15126b0Mo40b = aVar.mo40b();
        InterfaceC0667d interfaceC0667dMo78203c = abstractC15126b0Mo40b.mo78203c();
        Rect rectMo78202b = abstractC15126b0Mo40b.mo78202b();
        try {
            byte[] bArrM76411m = C14711b.m76411m(interfaceC0667dMo78203c, rectMo78202b, aVar.mo39a(), abstractC15126b0Mo40b.mo78206f());
            return AbstractC15126b0.m78212m(bArrM76411m, m200b(bArrM76411m), 256, new Size(rectMo78202b.width(), rectMo78202b.height()), new Rect(0, 0, rectMo78202b.width(), rectMo78202b.height()), abstractC15126b0Mo40b.mo78206f(), C2083q.m8956t(abstractC15126b0Mo40b.mo78207g(), rectMo78202b), abstractC15126b0Mo40b.mo78201a());
        } catch (C14711b.a e10) {
            throw new C20355x0(1, "Failed to encode the image to JPEG.", e10);
        }
    }
}
