package p453l7;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;
import p614rp.C18248r0;
import p676v7.C19226k;
import p697w7.C19677a;
import p697w7.C19679c;

/* JADX INFO: renamed from: l7.d */
/* JADX INFO: loaded from: classes.dex */
public class C15640d extends AbstractC15643g<Float> {
    public C15640d(List<C19677a<Float>> list) {
        super(list);
    }

    /* JADX INFO: renamed from: r */
    public float m80283r() {
        return m80284s(m80251b(), m80253d());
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
    public float m80284s(C19677a<Float> c19677a, float f10) {
        float f11;
        if (c19677a.f98313b == null || c19677a.f98314c == null) {
            C18248r0.m88772a("Missing values for keyframe.");
            return LlmConfig.TEMPERATURE_MIN;
        }
        C19679c<A> c19679c = this.f83649e;
        if (c19679c != 0) {
            f11 = f10;
            Float f12 = (Float) c19679c.m94152b(c19677a.f98318g, c19677a.f98319h.floatValue(), c19677a.f98313b, c19677a.f98314c, f11, m80254e(), m80255f());
            if (f12 != null) {
                return f12.floatValue();
            }
        } else {
            f11 = f10;
        }
        return C19226k.m92837i(c19677a.m94141g(), c19677a.m94138d(), f11);
    }

    @Override // p453l7.AbstractC15637a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Float mo80258i(C19677a<Float> c19677a, float f10) {
        return Float.valueOf(m80284s(c19677a, f10));
    }
}
