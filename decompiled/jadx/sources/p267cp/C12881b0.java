package p267cp;

import p020ap.EnumC1304a;
import p035bp.C2023b0;
import p035bp.InterfaceC2041k0;

/* JADX INFO: renamed from: cp.b0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C12881b0 extends C2023b0<Integer> implements InterfaceC2041k0<Integer> {
    public C12881b0(int i10) {
        super(1, Integer.MAX_VALUE, EnumC1304a.DROP_OLDEST);
        mo8667b(Integer.valueOf(i10));
    }

    @Override // p035bp.InterfaceC2041k0
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public Integer getValue() {
        Integer numValueOf;
        synchronized (this) {
            numValueOf = Integer.valueOf(m8654M().intValue());
        }
        return numValueOf;
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m69715a0(int i10) {
        boolean zMo8667b;
        synchronized (this) {
            zMo8667b = mo8667b(Integer.valueOf(m8654M().intValue() + i10));
        }
        return zMo8667b;
    }
}
