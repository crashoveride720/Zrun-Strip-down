package p359h3;

import android.graphics.Point;
import java.util.Arrays;
import java.util.List;
import kg.AbstractC15407z;
import p321f3.C13527j1;
import p567q2.C17571l0;
import p567q2.C17577o0;
import p631t2.C18643w0;

/* JADX INFO: renamed from: h3.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C14119d0 {
    /* JADX INFO: renamed from: a */
    public static C17577o0 m74363a(AbstractC14115b0.a aVar, InterfaceC14117c0[] interfaceC14117c0Arr) {
        List[] listArr = new List[interfaceC14117c0Arr.length];
        for (int i10 = 0; i10 < interfaceC14117c0Arr.length; i10++) {
            InterfaceC14117c0 interfaceC14117c0 = interfaceC14117c0Arr[i10];
            listArr[i10] = interfaceC14117c0 != null ? AbstractC15407z.m79720D(interfaceC14117c0) : AbstractC15407z.m79719C();
        }
        return m74364b(aVar, listArr);
    }

    /* JADX INFO: renamed from: b */
    public static C17577o0 m74364b(AbstractC14115b0.a aVar, List<? extends InterfaceC14117c0>[] listArr) {
        boolean z10;
        AbstractC15407z.a aVar2 = new AbstractC15407z.a();
        for (int i10 = 0; i10 < aVar.m74357d(); i10++) {
            C13527j1 c13527j1M74359f = aVar.m74359f(i10);
            List<? extends InterfaceC14117c0> list = listArr[i10];
            for (int i11 = 0; i11 < c13527j1M74359f.f75720a; i11++) {
                C17571l0 c17571l0M72396b = c13527j1M74359f.m72396b(i11);
                boolean z11 = aVar.m74354a(i10, i11, false) != 0;
                int i12 = c17571l0M72396b.f89556a;
                int[] iArr = new int[i12];
                boolean[] zArr = new boolean[i12];
                for (int i13 = 0; i13 < c17571l0M72396b.f89556a; i13++) {
                    iArr[i13] = aVar.m74360g(i10, i11, i13);
                    int i14 = 0;
                    while (true) {
                        if (i14 >= list.size()) {
                            z10 = false;
                            break;
                        }
                        InterfaceC14117c0 interfaceC14117c0 = list.get(i14);
                        if (interfaceC14117c0.mo72415h().equals(c17571l0M72396b) && interfaceC14117c0.mo74342c(i13) != -1) {
                            z10 = true;
                            break;
                        }
                        i14++;
                    }
                    zArr[i13] = z10;
                }
                aVar2.mo79454a(new C17577o0.a(c17571l0M72396b, z11, iArr, zArr));
            }
        }
        C13527j1 c13527j1M74361h = aVar.m74361h();
        for (int i15 = 0; i15 < c13527j1M74361h.f75720a; i15++) {
            C17571l0 c17571l0M72396b2 = c13527j1M74361h.m72396b(i15);
            int[] iArr2 = new int[c17571l0M72396b2.f89556a];
            Arrays.fill(iArr2, 0);
            aVar2.mo79454a(new C17577o0.a(c17571l0M72396b2, false, iArr2, new boolean[c17571l0M72396b2.f89556a]));
        }
        return new C17577o0(aVar2.m79747m());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x000f  */
    /* JADX INFO: renamed from: c */
    public static Point m74365c(boolean z10, int i10, int i11, int i12, int i13) {
        if (z10) {
            if ((i12 > i13) == (i10 > i11)) {
                i11 = i10;
                i10 = i11;
            }
        } else {
            i11 = i10;
            i10 = i11;
        }
        int i14 = i12 * i10;
        int i15 = i13 * i11;
        return i14 >= i15 ? new Point(i11, C18643w0.m90428j(i15, i12)) : new Point(C18643w0.m90428j(i14, i13), i10);
    }
}
