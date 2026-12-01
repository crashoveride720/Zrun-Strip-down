package p636t7;

import android.graphics.Color;
import java.io.IOException;
import p652u7.AbstractC18971c;

/* JADX INFO: renamed from: t7.g */
/* JADX INFO: loaded from: classes.dex */
public class C18711g implements InterfaceC18726n0<Integer> {

    /* JADX INFO: renamed from: a */
    public static final C18711g f95102a = new C18711g();

    @Override // p636t7.InterfaceC18726n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer mo90784a(AbstractC18971c abstractC18971c, float f10) throws IOException {
        boolean z10 = abstractC18971c.mo92179a0() == AbstractC18971c.b.BEGIN_ARRAY;
        if (z10) {
            abstractC18971c.mo92183g();
        }
        double dMo92175D = abstractC18971c.mo92175D();
        double dMo92175D2 = abstractC18971c.mo92175D();
        double dMo92175D3 = abstractC18971c.mo92175D();
        double dMo92175D4 = abstractC18971c.mo92179a0() == AbstractC18971c.b.NUMBER ? abstractC18971c.mo92175D() : 1.0d;
        if (z10) {
            abstractC18971c.mo92186k();
        }
        if (dMo92175D <= 1.0d && dMo92175D2 <= 1.0d && dMo92175D3 <= 1.0d) {
            dMo92175D *= 255.0d;
            dMo92175D2 *= 255.0d;
            dMo92175D3 *= 255.0d;
            if (dMo92175D4 <= 1.0d) {
                dMo92175D4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dMo92175D4, (int) dMo92175D, (int) dMo92175D2, (int) dMo92175D3));
    }
}
