package p038c0;

import java.util.ArrayList;
import p022b0.InterfaceC1406p2;

/* JADX INFO: renamed from: c0.o */
/* JADX INFO: loaded from: classes.dex */
public final class C2081o {
    /* JADX INFO: renamed from: a */
    public static boolean m8932a(InterfaceC1406p2 interfaceC1406p2, int... iArr) {
        if (interfaceC1406p2 == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i10 : iArr) {
            arrayList.add(Integer.valueOf(i10));
        }
        return interfaceC1406p2.m7498e().containsAll(arrayList);
    }
}
