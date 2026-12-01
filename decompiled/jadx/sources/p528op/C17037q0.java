package p528op;

import kotlin.jvm.internal.C15526s;
import kp.AbstractC15557d;
import kp.AbstractC15558e;
import kp.AbstractC15565l;
import kp.AbstractC15566m;
import kp.C15555b;
import kp.InterfaceC15559f;
import np.AbstractC16581b;
import p563pp.AbstractC17522c;

/* JADX INFO: renamed from: op.q0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C17037q0 {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC15559f m84612a(InterfaceC15559f interfaceC15559f, AbstractC17522c abstractC17522c) {
        InterfaceC15559f interfaceC15559fM84612a;
        interfaceC15559f.getClass();
        abstractC17522c.getClass();
        if (!C15526s.m79938b(interfaceC15559f.mo79985d(), AbstractC15565l.a.f83416a)) {
            return interfaceC15559f.isInline() ? m84612a(interfaceC15559f.mo79989h(0), abstractC17522c) : interfaceC15559f;
        }
        InterfaceC15559f interfaceC15559fM79981b = C15555b.m79981b(abstractC17522c, interfaceC15559f);
        return (interfaceC15559fM79981b == null || (interfaceC15559fM84612a = m84612a(interfaceC15559fM79981b, abstractC17522c)) == null) ? interfaceC15559f : interfaceC15559fM84612a;
    }

    /* JADX INFO: renamed from: b */
    public static final EnumC17035p0 m84613b(AbstractC16581b abstractC16581b, InterfaceC15559f interfaceC15559f) {
        abstractC16581b.getClass();
        interfaceC15559f.getClass();
        AbstractC15565l abstractC15565lMo79985d = interfaceC15559f.mo79985d();
        if (abstractC15565lMo79985d instanceof AbstractC15557d) {
            return EnumC17035p0.POLY_OBJ;
        }
        if (C15526s.m79938b(abstractC15565lMo79985d, AbstractC15566m.b.f83419a)) {
            return EnumC17035p0.LIST;
        }
        if (!C15526s.m79938b(abstractC15565lMo79985d, AbstractC15566m.c.f83420a)) {
            return EnumC17035p0.OBJ;
        }
        InterfaceC15559f interfaceC15559fM84612a = m84612a(interfaceC15559f.mo79989h(0), abstractC16581b.m83166d());
        AbstractC15565l abstractC15565lMo79985d2 = interfaceC15559fM84612a.mo79985d();
        if ((abstractC15565lMo79985d2 instanceof AbstractC15558e) || C15526s.m79938b(abstractC15565lMo79985d2, AbstractC15565l.b.f83417a)) {
            return EnumC17035p0.MAP;
        }
        if (abstractC16581b.m83165c().m83201c()) {
            return EnumC17035p0.LIST;
        }
        throw C17041u.m84622c(interfaceC15559fM84612a);
    }
}
