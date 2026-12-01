package p742y;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: y.g0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C20298g0 {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ List m95767a(Object[] objArr) {
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        return Collections.unmodifiableList(arrayList);
    }
}
