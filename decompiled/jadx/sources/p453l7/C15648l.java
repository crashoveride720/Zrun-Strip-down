package p453l7;

import java.util.List;
import p614rp.C18248r0;
import p676v7.C19226k;
import p697w7.C19677a;
import p697w7.C19679c;
import p697w7.C19680d;

/* JADX INFO: renamed from: l7.l */
/* JADX INFO: loaded from: classes.dex */
public class C15648l extends AbstractC15643g<C19680d> {

    /* JADX INFO: renamed from: i */
    public final C19680d f83681i;

    public C15648l(List<C19677a<C19680d>> list) {
        super(list);
        this.f83681i = new C19680d();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p453l7.AbstractC15637a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public C19680d mo80258i(C19677a<C19680d> c19677a, float f10) {
        C19680d c19680d;
        float f11;
        C19680d c19680d2 = c19677a.f98313b;
        if (c19680d2 == null || (c19680d = c19677a.f98314c) == null) {
            C18248r0.m88772a("Missing values for keyframe.");
            return null;
        }
        C19680d c19680d3 = c19680d2;
        C19680d c19680d4 = c19680d;
        C19679c<A> c19679c = this.f83649e;
        if (c19679c != 0) {
            f11 = f10;
            C19680d c19680d5 = (C19680d) c19679c.m94152b(c19677a.f98318g, c19677a.f98319h.floatValue(), c19680d3, c19680d4, f11, m80254e(), m80255f());
            if (c19680d5 != null) {
                return c19680d5;
            }
        } else {
            f11 = f10;
        }
        this.f83681i.m94157d(C19226k.m92837i(c19680d3.m94155b(), c19680d4.m94155b(), f11), C19226k.m92837i(c19680d3.m94156c(), c19680d4.m94156c(), f11));
        return this.f83681i;
    }
}
