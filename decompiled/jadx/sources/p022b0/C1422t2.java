package p022b0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: b0.t2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1422t2 {

    /* JADX INFO: renamed from: a */
    public final List<AbstractC1426u2> f6554a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public static void m7587b(List<int[]> list, int i10, int[] iArr, int i11) {
        if (i11 >= iArr.length) {
            list.add((int[]) iArr.clone());
            return;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = 0;
            while (true) {
                if (i13 >= i11) {
                    iArr[i11] = i12;
                    m7587b(list, i10, iArr, i11 + 1);
                    break;
                } else if (i12 == iArr[i13]) {
                    break;
                } else {
                    i13++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m7588a(AbstractC1426u2 abstractC1426u2) {
        return this.f6554a.add(abstractC1426u2);
    }

    /* JADX INFO: renamed from: c */
    public final List<int[]> m7589c(int i10) {
        ArrayList arrayList = new ArrayList();
        m7587b(arrayList, i10, new int[i10], 0);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:27:0x007e A[RETURN] */
    /* JADX INFO: renamed from: d */
    public List<AbstractC1426u2> m7590d(List<AbstractC1426u2> list) {
        int i10;
        boolean zM7600g;
        if (list.isEmpty()) {
            return new ArrayList();
        }
        if (list.size() != this.f6554a.size()) {
            return null;
        }
        List<int[]> listM7589c = m7589c(this.f6554a.size());
        AbstractC1426u2[] abstractC1426u2Arr = new AbstractC1426u2[list.size()];
        Iterator<int[]> it = listM7589c.iterator();
        do {
            i10 = 0;
            if (it.hasNext()) {
                int[] next = it.next();
                zM7600g = true;
                while (i10 < this.f6554a.size()) {
                    if (next[i10] < list.size()) {
                        zM7600g &= this.f6554a.get(i10).m7600g(list.get(next[i10]));
                        if (!zM7600g) {
                            break;
                        }
                        abstractC1426u2Arr[next[i10]] = this.f6554a.get(i10);
                    }
                    i10++;
                }
            }
            if (i10 != 0) {
                return Arrays.asList(abstractC1426u2Arr);
            }
            return null;
        } while (!zM7600g);
        i10 = 1;
        if (i10 != 0) {
            return Arrays.asList(abstractC1426u2Arr);
        }
        return null;
    }
}
