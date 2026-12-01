package p453l7;

import java.util.List;
import p614rp.C18248r0;
import p676v7.C19226k;
import p697w7.C19677a;
import p697w7.C19679c;

/* JADX INFO: renamed from: l7.f */
/* JADX INFO: loaded from: classes.dex */
public class C15642f extends AbstractC15643g<Integer> {
    public C15642f(List<C19677a<Integer>> list) {
        super(list);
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
    /* JADX INFO: renamed from: r */
    public int m80287r(C19677a<Integer> c19677a, float f10) {
        float f11;
        if (c19677a.f98313b == null) {
            C18248r0.m88772a("Missing values for keyframe.");
            return 0;
        }
        int iM94142h = c19677a.f98314c == null ? c19677a.m94142h() : c19677a.m94139e();
        C19679c<A> c19679c = this.f83649e;
        if (c19679c != 0) {
            f11 = f10;
            Integer num = (Integer) c19679c.m94152b(c19677a.f98318g, c19677a.f98319h.floatValue(), c19677a.f98313b, Integer.valueOf(iM94142h), f11, m80254e(), m80255f());
            if (num != null) {
                return num.intValue();
            }
        } else {
            f11 = f10;
        }
        return C19226k.m92838j(c19677a.m94142h(), iM94142h, f11);
    }

    @Override // p453l7.AbstractC15637a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public Integer mo80258i(C19677a<Integer> c19677a, float f10) {
        return Integer.valueOf(m80287r(c19677a, f10));
    }
}
