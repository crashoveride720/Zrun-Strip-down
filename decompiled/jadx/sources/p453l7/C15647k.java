package p453l7;

import android.graphics.PointF;
import java.util.List;
import p614rp.C18248r0;
import p697w7.C19677a;
import p697w7.C19679c;

/* JADX INFO: renamed from: l7.k */
/* JADX INFO: loaded from: classes.dex */
public class C15647k extends AbstractC15643g<PointF> {

    /* JADX INFO: renamed from: i */
    public final PointF f83680i;

    public C15647k(List<C19677a<PointF>> list) {
        super(list);
        this.f83680i = new PointF();
    }

    @Override // p453l7.AbstractC15637a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public PointF mo80258i(C19677a<PointF> c19677a, float f10) {
        return mo80259j(c19677a, f10, f10, f10);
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
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public PointF mo80259j(C19677a<PointF> c19677a, float f10, float f11, float f12) {
        PointF pointF;
        PointF pointF2;
        PointF pointF3 = c19677a.f98313b;
        if (pointF3 == null || (pointF = c19677a.f98314c) == null) {
            C18248r0.m88772a("Missing values for keyframe.");
            return null;
        }
        PointF pointF4 = pointF3;
        PointF pointF5 = pointF;
        C19679c<A> c19679c = this.f83649e;
        if (c19679c != 0 && (pointF2 = (PointF) c19679c.m94152b(c19677a.f98318g, c19677a.f98319h.floatValue(), pointF4, pointF5, f10, m80254e(), m80255f())) != null) {
            return pointF2;
        }
        PointF pointF6 = this.f83680i;
        float f13 = pointF4.x;
        float f14 = f13 + (f11 * (pointF5.x - f13));
        float f15 = pointF4.y;
        pointF6.set(f14, f15 + (f12 * (pointF5.y - f15)));
        return this.f83680i;
    }
}
