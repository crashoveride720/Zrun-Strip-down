package p001a0;

import android.graphics.Bitmap;
import androidx.camera.core.InterfaceC0667d;
import java.util.Objects;
import p038c0.C2072f;
import p401j0.C14711b;
import p425k0.AbstractC15126b0;
import p425k0.C15165v;
import p425k0.C15171y;
import p425k0.InterfaceC15124a0;
import p742y.C20355x0;

/* JADX INFO: renamed from: a0.j */
/* JADX INFO: loaded from: classes.dex */
public class C0028j implements InterfaceC15124a0<AbstractC15126b0<Bitmap>, AbstractC15126b0<Bitmap>> {

    /* JADX INFO: renamed from: a */
    public final C15171y f50a;

    public C0028j(C15171y c15171y) {
        this.f50a = c15171y;
    }

    @Override // p425k0.InterfaceC15124a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC15126b0<Bitmap> apply(AbstractC15126b0<Bitmap> abstractC15126b0) throws C20355x0 {
        InterfaceC0667d interfaceC0667dM95747a = this.f50a.m78299c(new C15165v(new C0051u0(abstractC15126b0), 1)).m95747a();
        Objects.requireNonNull(interfaceC0667dM95747a);
        Bitmap bitmapM76402d = C14711b.m76402d(interfaceC0667dM95747a.mo162z0(), interfaceC0667dM95747a.getWidth(), interfaceC0667dM95747a.getHeight());
        C2072f c2072fMo78204d = abstractC15126b0.mo78204d();
        Objects.requireNonNull(c2072fMo78204d);
        return AbstractC15126b0.m78209j(bitmapM76402d, c2072fMo78204d, abstractC15126b0.mo78202b(), abstractC15126b0.mo78206f(), abstractC15126b0.mo78207g(), abstractC15126b0.mo78201a());
    }
}
