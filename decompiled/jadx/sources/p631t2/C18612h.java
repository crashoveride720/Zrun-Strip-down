package p631t2;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kg.AbstractC15407z;
import p416jg.InterfaceC14884g;

/* JADX INFO: renamed from: t2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C18612h {
    /* JADX INFO: renamed from: a */
    public static <T> AbstractC15407z<T> m90056a(InterfaceC14884g<Bundle, T> interfaceC14884g, List<Bundle> list) {
        AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
        for (int i10 = 0; i10 < list.size(); i10++) {
            aVarM79731s.mo79454a(interfaceC14884g.apply((Bundle) C18598a.m90016e(list.get(i10))));
        }
        return aVarM79731s.m79747m();
    }

    /* JADX INFO: renamed from: b */
    public static <T> ArrayList<Bundle> m90057b(Collection<T> collection, InterfaceC14884g<T, Bundle> interfaceC14884g) {
        ArrayList<Bundle> arrayList = new ArrayList<>(collection.size());
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(interfaceC14884g.apply(it.next()));
        }
        return arrayList;
    }
}
