package p406j5;

import java.util.ArrayList;
import kotlin.jvm.internal.C15526s;
import p451l5.InterfaceC15635d;
import p566q1.C17534d;
import p765yn.C20771a0;

/* JADX INFO: renamed from: j5.l */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C14768l {
    /* JADX INFO: renamed from: a */
    public static final int m76546a(InterfaceC15635d interfaceC15635d, String str) {
        interfaceC15635d.getClass();
        str.getClass();
        if (interfaceC15635d instanceof C14764h) {
            return ((C14764h) interfaceC15635d).getColumnIndex(str);
        }
        int columnCount = interfaceC15635d.getColumnCount();
        for (int i10 = 0; i10 < columnCount; i10++) {
            if (C15526s.m79938b(str, interfaceC15635d.getColumnName(i10))) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public static final int m76547b(InterfaceC15635d interfaceC15635d, String str) {
        interfaceC15635d.getClass();
        str.getClass();
        int iM76543a = C14767k.m76543a(interfaceC15635d, str);
        if (iM76543a >= 0) {
            return iM76543a;
        }
        int columnCount = interfaceC15635d.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i10 = 0; i10 < columnCount; i10++) {
            arrayList.add(interfaceC15635d.getColumnName(i10));
        }
        C17534d.m85571a("Column '", str, "' does not exist. Available columns: [", C20771a0.m97542h0(arrayList, null, null, null, 0, null, null, 63, null), 93);
        return 0;
    }
}
