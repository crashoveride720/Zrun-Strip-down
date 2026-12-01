package p636t7;

import com.airbnb.lottie.C2547j;
import java.io.IOException;
import java.util.ArrayList;
import p572q7.C17632q;
import p572q7.InterfaceC17618c;
import p652u7.AbstractC18971c;

/* JADX INFO: renamed from: t7.j0 */
/* JADX INFO: loaded from: classes.dex */
public class C18718j0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC18971c.a f95115a = AbstractC18971c.a.m92191a("nm", "hd", "it");

    /* JADX INFO: renamed from: a */
    public static C17632q m90826a(AbstractC18971c abstractC18971c, C2547j c2547j) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strMo92178W = null;
        boolean zMo92189n = false;
        while (abstractC18971c.mo92188m()) {
            int iMo92181e0 = abstractC18971c.mo92181e0(f95115a);
            if (iMo92181e0 == 0) {
                strMo92178W = abstractC18971c.mo92178W();
            } else if (iMo92181e0 == 1) {
                zMo92189n = abstractC18971c.mo92189n();
            } else if (iMo92181e0 != 2) {
                abstractC18971c.mo92184h0();
            } else {
                abstractC18971c.mo92183g();
                while (abstractC18971c.mo92188m()) {
                    InterfaceC17618c interfaceC17618cM90817a = C18713h.m90817a(abstractC18971c, c2547j);
                    if (interfaceC17618cM90817a != null) {
                        arrayList.add(interfaceC17618cM90817a);
                    }
                }
                abstractC18971c.mo92186k();
            }
        }
        return new C17632q(strMo92178W, arrayList, zMo92189n);
    }
}
