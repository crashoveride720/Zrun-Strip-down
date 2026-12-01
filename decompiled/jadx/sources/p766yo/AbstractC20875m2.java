package p766yo;

import p290dp.C13200m;

/* JADX INFO: renamed from: yo.m2 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC20875m2 extends AbstractC20858j0 {
    @Override // p766yo.AbstractC20858j0
    /* JADX INFO: renamed from: A1 */
    public AbstractC20858j0 mo70888A1(int i10, String str) {
        C13200m.m70901a(i10);
        return C13200m.m70902b(this, str);
    }

    /* JADX INFO: renamed from: C1 */
    public abstract AbstractC20875m2 mo97983C1();

    /* JADX INFO: renamed from: D1 */
    public final String m97984D1() {
        AbstractC20875m2 abstractC20875m2Mo97983C1;
        AbstractC20875m2 abstractC20875m2M97805c = C20834e1.m97805c();
        if (this == abstractC20875m2M97805c) {
            return "Dispatchers.Main";
        }
        try {
            abstractC20875m2Mo97983C1 = abstractC20875m2M97805c.mo97983C1();
        } catch (UnsupportedOperationException unused) {
            abstractC20875m2Mo97983C1 = null;
        }
        if (this == abstractC20875m2Mo97983C1) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // p766yo.AbstractC20858j0
    public String toString() {
        String strM97984D1 = m97984D1();
        if (strM97984D1 != null) {
            return strM97984D1;
        }
        return C20893r0.m98038a(this) + '@' + C20893r0.m98039b(this);
    }
}
