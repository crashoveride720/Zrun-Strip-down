package p453l7;

import java.util.List;
import p509o7.C16694b;
import p697w7.C19677a;
import p697w7.C19678b;
import p697w7.C19679c;

/* JADX INFO: renamed from: l7.o */
/* JADX INFO: loaded from: classes.dex */
public class C15651o extends AbstractC15643g<C16694b> {

    /* JADX INFO: renamed from: l7.o$a */
    public class a extends C19679c<C16694b> {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C19678b f83693d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C19679c f83694e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C16694b f83695f;

        public a(C19678b c19678b, C19679c c19679c, C16694b c16694b) {
            this.f83693d = c19678b;
            this.f83694e = c19679c;
            this.f83695f = c16694b;
        }

        @Override // p697w7.C19679c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public C16694b mo80281a(C19678b<C16694b> c19678b) {
            this.f83693d.m94151h(c19678b.m94149f(), c19678b.m94144a(), c19678b.m94150g().f86642a, c19678b.m94145b().f86642a, c19678b.m94147d(), c19678b.m94146c(), c19678b.m94148e());
            String str = (String) this.f83694e.mo80281a(this.f83693d);
            C16694b c16694bM94145b = c19678b.m94146c() == 1.0f ? c19678b.m94145b() : c19678b.m94150g();
            this.f83695f.m83550a(str, c16694bM94145b.f86643b, c16694bM94145b.f86644c, c16694bM94145b.f86645d, c16694bM94145b.f86646e, c16694bM94145b.f86647f, c16694bM94145b.f86648g, c16694bM94145b.f86649h, c16694bM94145b.f86650i, c16694bM94145b.f86651j, c16694bM94145b.f86652k, c16694bM94145b.f86653l, c16694bM94145b.f86654m);
            return this.f83695f;
        }
    }

    public C15651o(List<C19677a<C16694b>> list) {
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
    @Override // p453l7.AbstractC15637a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public C16694b mo80258i(C19677a<C16694b> c19677a, float f10) {
        C16694b c16694b;
        C19679c<A> c19679c = this.f83649e;
        if (c19679c == 0) {
            return (f10 != 1.0f || (c16694b = c19677a.f98314c) == null) ? c19677a.f98313b : c16694b;
        }
        float f11 = c19677a.f98318g;
        Float f12 = c19677a.f98319h;
        float fFloatValue = f12 == null ? Float.MAX_VALUE : f12.floatValue();
        C16694b c16694b2 = c19677a.f98313b;
        C16694b c16694b3 = c16694b2;
        C16694b c16694b4 = c19677a.f98314c;
        return (C16694b) c19679c.m94152b(f11, fFloatValue, c16694b3, c16694b4 == null ? c16694b2 : c16694b4, f10, m80253d(), m80255f());
    }

    /* JADX INFO: renamed from: s */
    public void m80305s(C19679c<String> c19679c) {
        super.m80264o(new a(new C19678b(), c19679c, new C16694b()));
    }
}
