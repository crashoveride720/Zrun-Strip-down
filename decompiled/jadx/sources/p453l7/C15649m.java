package p453l7;

import android.graphics.Path;
import java.util.List;
import p432k7.InterfaceC15263s;
import p572q7.C17630o;
import p676v7.C19226k;
import p697w7.C19677a;
import p697w7.C19679c;

/* JADX INFO: renamed from: l7.m */
/* JADX INFO: loaded from: classes.dex */
public class C15649m extends AbstractC15637a<C17630o, Path> {

    /* JADX INFO: renamed from: i */
    public final C17630o f83682i;

    /* JADX INFO: renamed from: j */
    public final Path f83683j;

    /* JADX INFO: renamed from: k */
    public Path f83684k;

    /* JADX INFO: renamed from: l */
    public Path f83685l;

    /* JADX INFO: renamed from: m */
    public List<InterfaceC15263s> f83686m;

    public C15649m(List<C19677a<C17630o>> list) {
        super(list);
        this.f83682i = new C17630o();
        this.f83683j = new Path();
    }

    @Override // p453l7.AbstractC15637a
    /* JADX INFO: renamed from: p */
    public boolean mo80265p() {
        List<InterfaceC15263s> list = this.f83686m;
        return (list == null || list.isEmpty()) ? false : true;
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
    public Path mo80258i(C19677a<C17630o> c19677a, float f10) {
        C17630o c17630o = c19677a.f98313b;
        C17630o c17630o2 = c19677a.f98314c;
        this.f83682i.m86100c(c17630o, c17630o2 == null ? c17630o : c17630o2, f10);
        C17630o c17630oMo78930f = this.f83682i;
        List<InterfaceC15263s> list = this.f83686m;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                c17630oMo78930f = this.f83686m.get(size).mo78930f(c17630oMo78930f);
            }
        }
        C19226k.m92836h(c17630oMo78930f, this.f83683j);
        if (this.f83649e == null) {
            return this.f83683j;
        }
        if (this.f83684k == null) {
            this.f83684k = new Path();
            this.f83685l = new Path();
        }
        C19226k.m92836h(c17630o, this.f83684k);
        if (c17630o2 != null) {
            C19226k.m92836h(c17630o2, this.f83685l);
        }
        C19679c<A> c19679c = this.f83649e;
        float f11 = c19677a.f98318g;
        float fFloatValue = c19677a.f98319h.floatValue();
        Path path = this.f83684k;
        return (Path) c19679c.m94152b(f11, fFloatValue, path, c17630o2 == null ? path : this.f83685l, f10, m80254e(), m80255f());
    }

    /* JADX INFO: renamed from: s */
    public void m80299s(List<InterfaceC15263s> list) {
        this.f83686m = list;
    }
}
