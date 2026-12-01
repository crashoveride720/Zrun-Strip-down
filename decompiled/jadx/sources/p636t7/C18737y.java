package p636t7;

import java.io.IOException;
import p572q7.C17625j;
import p652u7.AbstractC18971c;

/* JADX INFO: renamed from: t7.y */
/* JADX INFO: loaded from: classes.dex */
public class C18737y {

    /* JADX INFO: renamed from: a */
    public static final AbstractC18971c.a f95153a = AbstractC18971c.a.m92191a("nm", "mm", "hd");

    /* JADX INFO: renamed from: a */
    public static C17625j m90869a(AbstractC18971c abstractC18971c) throws IOException {
        String strMo92178W = null;
        boolean zMo92189n = false;
        C17625j.a aVarM86072b = null;
        while (abstractC18971c.mo92188m()) {
            int iMo92181e0 = abstractC18971c.mo92181e0(f95153a);
            if (iMo92181e0 == 0) {
                strMo92178W = abstractC18971c.mo92178W();
            } else if (iMo92181e0 == 1) {
                aVarM86072b = C17625j.a.m86072b(abstractC18971c.mo92176F());
            } else if (iMo92181e0 != 2) {
                abstractC18971c.mo92182f0();
                abstractC18971c.mo92184h0();
            } else {
                zMo92189n = abstractC18971c.mo92189n();
            }
        }
        return new C17625j(strMo92178W, aVarM86072b, zMo92189n);
    }
}
