package mp;

import java.util.List;
import kotlin.jvm.internal.C15526s;
import kotlin.reflect.C15548n;
import kotlin.reflect.InterfaceC15538d;
import kotlin.reflect.InterfaceC15539e;
import kotlin.reflect.InterfaceC15546l;
import mo.C16245a;

/* JADX INFO: renamed from: mp.y0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16362y0 implements InterfaceC15546l {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15546l f85592a;

    public C16362y0(InterfaceC15546l interfaceC15546l) {
        interfaceC15546l.getClass();
        this.f85592a = interfaceC15546l;
    }

    @Override // kotlin.reflect.InterfaceC15546l
    /* JADX INFO: renamed from: b */
    public boolean mo79932b() {
        return this.f85592a.mo79932b();
    }

    @Override // kotlin.reflect.InterfaceC15546l
    /* JADX INFO: renamed from: e */
    public InterfaceC15539e mo79933e() {
        return this.f85592a.mo79933e();
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        InterfaceC15546l interfaceC15546l = this.f85592a;
        C16362y0 c16362y0 = obj instanceof C16362y0 ? (C16362y0) obj : null;
        if (!C15526s.m79938b(interfaceC15546l, c16362y0 != null ? c16362y0.f85592a : null)) {
            return false;
        }
        InterfaceC15539e interfaceC15539eMo79933e = mo79933e();
        if (interfaceC15539eMo79933e instanceof InterfaceC15538d) {
            InterfaceC15546l interfaceC15546l2 = obj instanceof InterfaceC15546l ? (InterfaceC15546l) obj : null;
            InterfaceC15539e interfaceC15539eMo79933e2 = interfaceC15546l2 != null ? interfaceC15546l2.mo79933e() : null;
            if (interfaceC15539eMo79933e2 != null && (interfaceC15539eMo79933e2 instanceof InterfaceC15538d)) {
                return C15526s.m79938b(C16245a.m82145a((InterfaceC15538d) interfaceC15539eMo79933e), C16245a.m82145a((InterfaceC15538d) interfaceC15539eMo79933e2));
            }
        }
        return false;
    }

    @Override // kotlin.reflect.InterfaceC15546l
    public List<C15548n> getArguments() {
        return this.f85592a.getArguments();
    }

    public int hashCode() {
        return this.f85592a.hashCode();
    }

    public String toString() {
        return "KTypeWrapper: " + this.f85592a;
    }
}
