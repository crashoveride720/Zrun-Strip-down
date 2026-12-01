package p636t7;

import java.io.IOException;
import p652u7.AbstractC18971c;
import p697w7.C19680d;

/* JADX INFO: renamed from: t7.g0 */
/* JADX INFO: loaded from: classes.dex */
public class C18712g0 implements InterfaceC18726n0<C19680d> {

    /* JADX INFO: renamed from: a */
    public static final C18712g0 f95103a = new C18712g0();

    @Override // p636t7.InterfaceC18726n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C19680d mo90784a(AbstractC18971c abstractC18971c, float f10) throws IOException {
        boolean z10 = abstractC18971c.mo92179a0() == AbstractC18971c.b.BEGIN_ARRAY;
        if (z10) {
            abstractC18971c.mo92183g();
        }
        float fMo92175D = (float) abstractC18971c.mo92175D();
        float fMo92175D2 = (float) abstractC18971c.mo92175D();
        while (abstractC18971c.mo92188m()) {
            abstractC18971c.mo92184h0();
        }
        if (z10) {
            abstractC18971c.mo92186k();
        }
        return new C19680d((fMo92175D / 100.0f) * f10, (fMo92175D2 / 100.0f) * f10);
    }
}
