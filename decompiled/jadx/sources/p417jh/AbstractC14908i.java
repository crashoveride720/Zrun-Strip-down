package p417jh;

import com.baidu.platform.comapi.basestruct.ComplexPt;
import p732xg.C20164a;

/* JADX INFO: renamed from: jh.i */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC14908i extends AbstractC14907h {
    public AbstractC14908i(C20164a c20164a) {
        super(c20164a);
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo77324h(StringBuilder sb2, int i10);

    /* JADX INFO: renamed from: i */
    public abstract int mo77325i(int i10);

    /* JADX INFO: renamed from: j */
    public final void m77331j(StringBuilder sb2, int i10, int i11) {
        int iM77364f = m77333b().m77364f(i10, i11);
        mo77324h(sb2, iM77364f);
        int iMo77325i = mo77325i(iM77364f);
        int i12 = ComplexPt.TEN_THOUSAND;
        for (int i13 = 0; i13 < 5; i13++) {
            if (iMo77325i / i12 == 0) {
                sb2.append('0');
            }
            i12 /= 10;
        }
        sb2.append(iMo77325i);
    }
}
