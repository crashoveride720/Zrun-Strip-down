package p302e9;

import p477m8.InterfaceC15924f;
import p510o8.AbstractC16711j;

/* JADX INFO: renamed from: e9.i */
/* JADX INFO: loaded from: classes3.dex */
public class C13318i extends AbstractC13310a<C13318i> {

    /* JADX INFO: renamed from: A */
    public static C13318i f75014A;

    /* JADX INFO: renamed from: B */
    public static C13318i f75015B;

    /* JADX INFO: renamed from: r0 */
    public static C13318i m71665r0(Class<?> cls) {
        return new C13318i().m71611f(cls);
    }

    /* JADX INFO: renamed from: s0 */
    public static C13318i m71666s0(AbstractC16711j abstractC16711j) {
        return new C13318i().m71613g(abstractC16711j);
    }

    /* JADX INFO: renamed from: t0 */
    public static C13318i m71667t0(InterfaceC15924f interfaceC15924f) {
        return new C13318i().m71616h0(interfaceC15924f);
    }

    /* JADX INFO: renamed from: u0 */
    public static C13318i m71668u0(boolean z10) {
        if (z10) {
            if (f75014A == null) {
                f75014A = new C13318i().m71620j0(true).m71605b();
            }
            return f75014A;
        }
        if (f75015B == null) {
            f75015B = new C13318i().m71620j0(false).m71605b();
        }
        return f75015B;
    }

    @Override // p302e9.AbstractC13310a
    public boolean equals(Object obj) {
        return (obj instanceof C13318i) && super.equals(obj);
    }

    @Override // p302e9.AbstractC13310a
    public int hashCode() {
        return super.hashCode();
    }
}
