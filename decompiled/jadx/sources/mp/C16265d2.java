package mp;

import java.util.ArrayList;
import kp.InterfaceC15559f;
import p399ip.C14676c;

/* JADX INFO: renamed from: mp.d2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16265d2 {
    /* JADX INFO: renamed from: a */
    public static final void m82246a(int i10, int i11, InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        ArrayList arrayList = new ArrayList();
        int i12 = (~i10) & i11;
        for (int i13 = 0; i13 < 32; i13++) {
            if ((i12 & 1) != 0) {
                arrayList.add(interfaceC15559f.mo79987f(i13));
            }
            i12 >>>= 1;
        }
        throw new C14676c(arrayList, interfaceC15559f.mo79990i());
    }
}
