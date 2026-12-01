package p448l2;

import androidx.lifecycle.AbstractC1062w0;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1068z0;
import kotlin.reflect.InterfaceC15538d;
import p471m2.C15857g;

/* JADX INFO: renamed from: l2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C15625c {

    /* JADX INFO: renamed from: a */
    public final C1015a1 f83572a;

    /* JADX INFO: renamed from: b */
    public final C1068z0.c f83573b;

    /* JADX INFO: renamed from: c */
    public final AbstractC15623a f83574c;

    public C15625c(C1015a1 c1015a1, C1068z0.c cVar, AbstractC15623a abstractC15623a) {
        c1015a1.getClass();
        cVar.getClass();
        abstractC15623a.getClass();
        this.f83572a = c1015a1;
        this.f83573b = cVar;
        this.f83574c = abstractC15623a;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ AbstractC1062w0 m80215b(C15625c c15625c, InterfaceC15538d interfaceC15538d, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = C15857g.f84134a.m81097c(interfaceC15538d);
        }
        return c15625c.m80216a(interfaceC15538d, str);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    public final <T extends AbstractC1062w0> T m80216a(InterfaceC15538d<T> interfaceC15538d, String str) {
        interfaceC15538d.getClass();
        str.getClass();
        T t10 = (T) this.f83572a.m5249b(str);
        if (!interfaceC15538d.mo79882f(t10)) {
            C15624b c15624b = new C15624b(this.f83574c);
            c15624b.m80214c(C15857g.a.f84135a, str);
            T t11 = (T) C15626d.m80217a(this.f83573b, interfaceC15538d, c15624b);
            this.f83572a.m5251d(str, t11);
            return t11;
        }
        Object obj = this.f83573b;
        if (obj instanceof C1068z0.e) {
            t10.getClass();
            ((C1068z0.e) obj).mo5331a(t10);
        }
        t10.getClass();
        return t10;
    }
}
