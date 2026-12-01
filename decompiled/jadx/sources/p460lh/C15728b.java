package p460lh;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kh.C15409a;

/* JADX INFO: renamed from: lh.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C15728b {

    /* JADX INFO: renamed from: a */
    public final Map<Integer, Integer> f83937a = new HashMap();

    /* JADX INFO: renamed from: a */
    public int[] m80788a() {
        ArrayList arrayList = new ArrayList();
        int iIntValue = -1;
        for (Map.Entry<Integer, Integer> entry : this.f83937a.entrySet()) {
            if (entry.getValue().intValue() > iIntValue) {
                iIntValue = entry.getValue().intValue();
                arrayList.clear();
                arrayList.add(entry.getKey());
            } else if (entry.getValue().intValue() == iIntValue) {
                arrayList.add(entry.getKey());
            }
        }
        return C15409a.m79760b(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public void m80789b(int i10) {
        Integer num = this.f83937a.get(Integer.valueOf(i10));
        if (num == null) {
            num = 0;
        }
        this.f83937a.put(Integer.valueOf(i10), Integer.valueOf(num.intValue() + 1));
    }
}
