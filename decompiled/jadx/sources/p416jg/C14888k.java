package p416jg;

import java.util.Arrays;

/* JADX INFO: renamed from: jg.k */
/* JADX INFO: loaded from: classes4.dex */
public final class C14888k extends AbstractC14883f {
    /* JADX INFO: renamed from: a */
    public static boolean m77276a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static int m77277b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }
}
