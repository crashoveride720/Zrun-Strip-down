package p011aa;

import com.baidu.p057b.C3582i;
import kotlin.jvm.internal.C15526s;
import kotlin.reflect.InterfaceC15538d;
import kotlin.reflect.InterfaceC15539e;
import kotlin.reflect.InterfaceC15546l;
import mo.C16245a;

/* JADX INFO: renamed from: aa.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C0172b {
    /* JADX INFO: renamed from: a */
    public static final boolean m795a(InterfaceC15546l interfaceC15546l, Object obj) {
        interfaceC15546l.getClass();
        obj.getClass();
        InterfaceC15539e interfaceC15539eMo79933e = interfaceC15546l.mo79933e();
        if (interfaceC15539eMo79933e == null) {
            C3582i.m15514a("null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            return false;
        }
        Class clsM82146b = C16245a.m82146b((InterfaceC15538d) interfaceC15539eMo79933e);
        if (obj instanceof C0171a) {
            return C15526s.m79938b(clsM82146b, obj.getClass()) && C15526s.m79938b(interfaceC15546l.getArguments(), ((C0171a) obj).m794g().getArguments());
        }
        return C15526s.m79938b(clsM82146b, obj.getClass());
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m796b(InterfaceC15546l interfaceC15546l, Object obj) {
        interfaceC15546l.getClass();
        obj.getClass();
        InterfaceC15539e interfaceC15539eMo79933e = interfaceC15546l.mo79933e();
        if (interfaceC15539eMo79933e == null) {
            C3582i.m15514a("null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            return false;
        }
        Class clsM82146b = C16245a.m82146b((InterfaceC15538d) interfaceC15539eMo79933e);
        if (obj instanceof C0171a) {
            return clsM82146b.isInstance(obj) && C15526s.m79938b(interfaceC15546l.getArguments(), ((C0171a) obj).m794g().getArguments());
        }
        return clsM82146b.isInstance(obj);
    }
}
