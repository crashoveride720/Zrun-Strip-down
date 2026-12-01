package p001a0;

import android.graphics.Bitmap;
import android.os.Build;
import java.io.ByteArrayOutputStream;
import java.util.Objects;
import p038c0.C2072f;
import p425k0.AbstractC15126b0;
import p425k0.InterfaceC15124a0;
import p742y.C20355x0;

/* JADX INFO: renamed from: a0.i */
/* JADX INFO: loaded from: classes.dex */
public class C0026i implements InterfaceC15124a0<b, AbstractC15126b0<byte[]>> {

    /* JADX INFO: renamed from: a0.i$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static boolean m94a(Bitmap bitmap) {
            return bitmap.hasGainmap();
        }
    }

    /* JADX INFO: renamed from: a0.i$b */
    public static abstract class b {
        /* JADX INFO: renamed from: c */
        public static b m95c(AbstractC15126b0<Bitmap> abstractC15126b0, int i10) {
            return new C0004a(abstractC15126b0, i10);
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo8a();

        /* JADX INFO: renamed from: b */
        public abstract AbstractC15126b0<Bitmap> mo9b();
    }

    /* JADX INFO: renamed from: b */
    public static int m92b(Bitmap bitmap) {
        return (Build.VERSION.SDK_INT < 34 || !a.m94a(bitmap)) ? 256 : 4101;
    }

    @Override // p425k0.InterfaceC15124a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC15126b0<byte[]> apply(b bVar) throws C20355x0 {
        AbstractC15126b0<Bitmap> abstractC15126b0Mo9b = bVar.mo9b();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        abstractC15126b0Mo9b.mo78203c().compress(Bitmap.CompressFormat.JPEG, bVar.mo8a(), byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C2072f c2072fMo78204d = abstractC15126b0Mo9b.mo78204d();
        Objects.requireNonNull(c2072fMo78204d);
        return AbstractC15126b0.m78212m(byteArray, c2072fMo78204d, m92b(abstractC15126b0Mo9b.mo78203c()), abstractC15126b0Mo9b.mo78208h(), abstractC15126b0Mo9b.mo78202b(), abstractC15126b0Mo9b.mo78206f(), abstractC15126b0Mo9b.mo78207g(), abstractC15126b0Mo9b.mo78201a());
    }
}
