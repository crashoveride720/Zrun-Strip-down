package p784zg;

import java.util.ArrayList;
import java.util.List;
import p490n6.C16412h0;

/* JADX INFO: renamed from: zg.d */
/* JADX INFO: loaded from: classes4.dex */
public final class C21251d {

    /* JADX INFO: renamed from: a */
    public final C21248a f103004a;

    /* JADX INFO: renamed from: b */
    public final List<C21249b> f103005b;

    public C21251d(C21248a c21248a) {
        this.f103004a = c21248a;
        ArrayList arrayList = new ArrayList();
        this.f103005b = arrayList;
        arrayList.add(new C21249b(c21248a, new int[]{1}));
    }

    /* JADX INFO: renamed from: a */
    public final C21249b m99091a(int i10) {
        if (i10 >= this.f103005b.size()) {
            List<C21249b> list = this.f103005b;
            C21249b c21249bM99085i = list.get(list.size() - 1);
            for (int size = this.f103005b.size(); size <= i10; size++) {
                C21248a c21248a = this.f103004a;
                c21249bM99085i = c21249bM99085i.m99085i(new C21249b(c21248a, new int[]{1, c21248a.m99069c((size - 1) + c21248a.m99070d())}));
                this.f103005b.add(c21249bM99085i);
            }
        }
        return this.f103005b.get(i10);
    }

    /* JADX INFO: renamed from: b */
    public void m99092b(int[] iArr, int i10) {
        if (i10 == 0) {
            C16412h0.m82600a("No error correction bytes");
            return;
        }
        int length = iArr.length - i10;
        if (length <= 0) {
            C16412h0.m82600a("No data bytes provided");
            return;
        }
        C21249b c21249bM99091a = m99091a(i10);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        int[] iArrM99081e = new C21249b(this.f103004a, iArr2).m99086j(i10, 1).m99078b(c21249bM99091a)[1].m99081e();
        int length2 = i10 - iArrM99081e.length;
        for (int i11 = 0; i11 < length2; i11++) {
            iArr[length + i11] = 0;
        }
        System.arraycopy(iArrM99081e, 0, iArr, length + length2, iArrM99081e.length);
    }
}
