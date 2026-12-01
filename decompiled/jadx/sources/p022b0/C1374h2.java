package p022b0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: b0.h2 */
/* JADX INFO: loaded from: classes.dex */
public class C1374h2 {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC1356d2> f6343a;

    public C1374h2(List<InterfaceC1356d2> list) {
        this.f6343a = new ArrayList(list);
    }

    /* JADX INFO: renamed from: d */
    public static String m7332d(C1374h2 c1374h2) {
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC1356d2> it = c1374h2.f6343a.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getClass().getSimpleName());
        }
        return String.join(" | ", arrayList);
    }

    /* JADX INFO: renamed from: a */
    public boolean m7333a(Class<? extends InterfaceC1356d2> cls) {
        Iterator<InterfaceC1356d2> it = this.f6343a.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(it.next().getClass())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public <T extends InterfaceC1356d2> T m7334b(Class<T> cls) {
        Iterator<InterfaceC1356d2> it = this.f6343a.iterator();
        while (it.hasNext()) {
            T t10 = (T) it.next();
            if (t10.getClass() == cls) {
                return t10;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public <T extends InterfaceC1356d2> List<T> m7335c(Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC1356d2 interfaceC1356d2 : this.f6343a) {
            if (cls.isAssignableFrom(interfaceC1356d2.getClass())) {
                arrayList.add(interfaceC1356d2);
            }
        }
        return arrayList;
    }
}
