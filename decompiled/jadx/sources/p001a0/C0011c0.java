package p001a0;

import androidx.camera.core.C0669f;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.InterfaceC0667d;
import java.util.Objects;
import p038c0.C2072f;
import p425k0.AbstractC15126b0;
import p425k0.InterfaceC15124a0;
import p742y.C20287d1;
import p742y.C20355x0;

/* JADX INFO: renamed from: a0.c0 */
/* JADX INFO: loaded from: classes.dex */
public class C0011c0 implements InterfaceC15124a0<AbstractC15126b0<byte[]>, AbstractC15126b0<InterfaceC0667d>> {
    @Override // p425k0.InterfaceC15124a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC15126b0<InterfaceC0667d> apply(AbstractC15126b0<byte[]> abstractC15126b0) throws C20355x0 {
        C0669f c0669f = new C0669f(C20287d1.m95759a(abstractC15126b0.mo78208h().getWidth(), abstractC15126b0.mo78208h().getHeight(), 256, 2));
        InterfaceC0667d interfaceC0667dM3078e = ImageProcessingUtil.m3078e(c0669f, abstractC15126b0.mo78203c());
        c0669f.m3113j();
        Objects.requireNonNull(interfaceC0667dM3078e);
        C2072f c2072fMo78204d = abstractC15126b0.mo78204d();
        Objects.requireNonNull(c2072fMo78204d);
        return AbstractC15126b0.m78210k(interfaceC0667dM3078e, c2072fMo78204d, abstractC15126b0.mo78202b(), abstractC15126b0.mo78206f(), abstractC15126b0.mo78207g(), abstractC15126b0.mo78201a());
    }
}
