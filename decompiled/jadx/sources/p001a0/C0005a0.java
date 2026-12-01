package p001a0;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import java.io.IOException;
import java.util.Objects;
import p038c0.C2072f;
import p038c0.C2083q;
import p425k0.AbstractC15126b0;
import p425k0.InterfaceC15124a0;
import p742y.C20355x0;

/* JADX INFO: renamed from: a0.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0005a0 implements InterfaceC15124a0<AbstractC15126b0<byte[]>, AbstractC15126b0<Bitmap>> {
    @Override // p425k0.InterfaceC15124a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC15126b0<Bitmap> apply(AbstractC15126b0<byte[]> abstractC15126b0) throws C20355x0 {
        Rect rectMo78202b = abstractC15126b0.mo78202b();
        Bitmap bitmapM11b = m11b(abstractC15126b0.mo78203c(), rectMo78202b);
        C2072f c2072fMo78204d = abstractC15126b0.mo78204d();
        Objects.requireNonNull(c2072fMo78204d);
        return AbstractC15126b0.m78209j(bitmapM11b, c2072fMo78204d, new Rect(0, 0, bitmapM11b.getWidth(), bitmapM11b.getHeight()), abstractC15126b0.mo78206f(), C2083q.m8956t(abstractC15126b0.mo78207g(), rectMo78202b), abstractC15126b0.mo78201a());
    }

    /* JADX INFO: renamed from: b */
    public final Bitmap m11b(byte[] bArr, Rect rect) throws C20355x0 {
        try {
            return BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false).decodeRegion(rect, new BitmapFactory.Options());
        } catch (IOException e10) {
            throw new C20355x0(1, "Failed to decode JPEG.", e10);
        }
    }
}
