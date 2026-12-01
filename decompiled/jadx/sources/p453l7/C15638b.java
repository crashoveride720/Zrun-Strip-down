package p453l7;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;
import p614rp.C18248r0;
import p676v7.C19218c;
import p676v7.C19226k;
import p697w7.C19677a;
import p697w7.C19679c;

/* JADX INFO: renamed from: l7.b */
/* JADX INFO: loaded from: classes.dex */
public class C15638b extends AbstractC15643g<Integer> {
    public C15638b(List<C19677a<Integer>> list) {
        super(list);
    }

    /* JADX INFO: renamed from: r */
    public int m80272r() {
        return m80273s(m80251b(), m80253d());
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
    /* JADX INFO: renamed from: s */
    public int m80273s(C19677a<Integer> c19677a, float f10) {
        float f11;
        Float f12;
        if (c19677a.f98313b == null || c19677a.f98314c == null) {
            C18248r0.m88772a("Missing values for keyframe.");
            return 0;
        }
        C19679c<A> c19679c = this.f83649e;
        if (c19679c == 0 || (f12 = c19677a.f98319h) == null) {
            f11 = f10;
        } else {
            f11 = f10;
            Integer num = (Integer) c19679c.m94152b(c19677a.f98318g, f12.floatValue(), c19677a.f98313b, c19677a.f98314c, f11, m80254e(), m80255f());
            if (num != null) {
                return num.intValue();
            }
        }
        return C19218c.m92794c(C19226k.m92830b(f11, LlmConfig.TEMPERATURE_MIN, 1.0f), c19677a.f98313b.intValue(), c19677a.f98314c.intValue());
    }

    @Override // p453l7.AbstractC15637a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Integer mo80258i(C19677a<Integer> c19677a, float f10) {
        return Integer.valueOf(m80273s(c19677a, f10));
    }
}
