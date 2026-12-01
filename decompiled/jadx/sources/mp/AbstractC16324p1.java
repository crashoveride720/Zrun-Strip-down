package mp;

import kp.InterfaceC15559f;
import p765yn.C20771a0;

/* JADX INFO: renamed from: mp.p1 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16324p1 extends AbstractC16251a3<String> {
    /* JADX INFO: renamed from: d0 */
    public abstract String mo82382d0(String str, String str2);

    /* JADX INFO: renamed from: e0 */
    public String mo82383e0(InterfaceC15559f interfaceC15559f, int i10) {
        interfaceC15559f.getClass();
        return interfaceC15559f.mo79987f(i10);
    }

    @Override // mp.AbstractC16251a3
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public final String mo82181Y(InterfaceC15559f interfaceC15559f, int i10) {
        interfaceC15559f.getClass();
        return m82385g0(mo82383e0(interfaceC15559f, i10));
    }

    /* JADX INFO: renamed from: g0 */
    public final String m82385g0(String str) {
        str.getClass();
        String strM82180X = m82180X();
        if (strM82180X == null) {
            strM82180X = "";
        }
        return mo82382d0(strM82180X, str);
    }

    /* JADX INFO: renamed from: h0 */
    public final String m82386h0() {
        return m82182Z().isEmpty() ? "$" : C20771a0.m97542h0(m82182Z(), ".", "$.", null, 0, null, null, 60, null);
    }
}
