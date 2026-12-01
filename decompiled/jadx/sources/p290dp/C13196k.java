package p290dp;

import java.util.ArrayList;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: dp.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C13196k<E> {
    /* JADX INFO: renamed from: a */
    public static <E> Object m70880a(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m70881b(Object obj, int i10, C15509j c15509j) {
        if ((i10 & 1) != 0) {
            obj = null;
        }
        return m70880a(obj);
    }

    /* JADX INFO: renamed from: c */
    public static final Object m70882c(Object obj, E e10) {
        if (obj == null) {
            return m70880a(e10);
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(e10);
            return m70880a(obj);
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(e10);
        return m70880a(arrayList);
    }
}
