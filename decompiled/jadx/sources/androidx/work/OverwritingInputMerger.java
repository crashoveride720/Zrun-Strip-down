package androidx.work;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p748y5.AbstractC20540h;

/* JADX INFO: loaded from: classes.dex */
public final class OverwritingInputMerger extends AbstractC20540h {
    @Override // p748y5.AbstractC20540h
    /* JADX INFO: renamed from: b */
    public C1285b mo6794b(List<C1285b> list) {
        C1285b.a aVar = new C1285b.a();
        HashMap map = new HashMap();
        Iterator<C1285b> it = list.iterator();
        while (it.hasNext()) {
            map.putAll(it.next().m6841h());
        }
        aVar.m6846c(map);
        return aVar.m6844a();
    }
}
