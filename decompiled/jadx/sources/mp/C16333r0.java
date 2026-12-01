package mp;

import java.util.Arrays;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;

/* JADX INFO: renamed from: mp.r0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16333r0 extends C16285h2 {

    /* JADX INFO: renamed from: m */
    public final boolean f85547m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16333r0(String str, InterfaceC16308m0<?> interfaceC16308m0) {
        super(str, interfaceC16308m0, 1);
        str.getClass();
        interfaceC16308m0.getClass();
        this.f85547m = true;
    }

    @Override // mp.C16285h2
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16333r0)) {
            return false;
        }
        InterfaceC15559f interfaceC15559f = (InterfaceC15559f) obj;
        if (!C15526s.m79938b(mo79990i(), interfaceC15559f.mo79990i())) {
            return false;
        }
        C16333r0 c16333r0 = (C16333r0) obj;
        if (!c16333r0.isInline() || !Arrays.equals(m82294r(), c16333r0.m82294r()) || mo79986e() != interfaceC15559f.mo79986e()) {
            return false;
        }
        int iMo79986e = mo79986e();
        for (int i10 = 0; i10 < iMo79986e; i10++) {
            if (!C15526s.m79938b(mo79989h(i10).mo79990i(), interfaceC15559f.mo79989h(i10).mo79990i()) || !C15526s.m79938b(mo79989h(i10).mo79985d(), interfaceC15559f.mo79989h(i10).mo79985d())) {
                return false;
            }
        }
        return true;
    }

    @Override // mp.C16285h2
    public int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // mp.C16285h2, kp.InterfaceC15559f
    public boolean isInline() {
        return this.f85547m;
    }
}
