package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0532a implements InterfaceC0540i {

    /* JADX INFO: renamed from: a */
    public Context f2028a;

    /* JADX INFO: renamed from: b */
    public Context f2029b;

    /* JADX INFO: renamed from: c */
    public C0536e f2030c;

    /* JADX INFO: renamed from: d */
    public LayoutInflater f2031d;

    /* JADX INFO: renamed from: e */
    public LayoutInflater f2032e;

    /* JADX INFO: renamed from: f */
    public InterfaceC0540i.a f2033f;

    /* JADX INFO: renamed from: g */
    public int f2034g;

    /* JADX INFO: renamed from: h */
    public int f2035h;

    /* JADX INFO: renamed from: i */
    public InterfaceC0541j f2036i;

    /* JADX INFO: renamed from: j */
    public int f2037j;

    public AbstractC0532a(Context context, int i10, int i11) {
        this.f2028a = context;
        this.f2031d = LayoutInflater.from(context);
        this.f2034g = i10;
        this.f2035h = i11;
    }

    /* JADX INFO: renamed from: a */
    public void m2090a(View view, int i10) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f2036i).addView(view, i10);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: b */
    public void mo2091b(C0536e c0536e, boolean z10) {
        InterfaceC0540i.a aVar = this.f2033f;
        if (aVar != null) {
            aVar.mo1896b(c0536e, z10);
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo2092c(C0538g c0538g, InterfaceC0541j.a aVar);

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: d */
    public boolean mo2093d(C0536e c0536e, C0538g c0538g) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: e */
    public void mo2094e(InterfaceC0540i.a aVar) {
        this.f2033f = aVar;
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
    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: g */
    public boolean mo2095g(SubMenuC0543l subMenuC0543l) {
        InterfaceC0540i.a aVar = this.f2033f;
        C0536e c0536e = subMenuC0543l;
        if (aVar == null) {
            return false;
        }
        if (subMenuC0543l == null) {
            c0536e = this.f2030c;
        }
        return aVar.mo1897c(c0536e);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    public int getId() {
        return this.f2037j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: i */
    public void mo2096i(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) this.f2036i;
        if (viewGroup == null) {
            return;
        }
        C0536e c0536e = this.f2030c;
        int i10 = 0;
        if (c0536e != null) {
            c0536e.m2195t();
            ArrayList<C0538g> arrayListM2148G = this.f2030c.m2148G();
            int size = arrayListM2148G.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                C0538g c0538g = arrayListM2148G.get(i12);
                if (mo2105s(i11, c0538g)) {
                    View childAt = viewGroup.getChildAt(i11);
                    C0538g itemData = childAt instanceof InterfaceC0541j.a ? ((InterfaceC0541j.a) childAt).getItemData() : null;
                    View viewMo2102p = mo2102p(c0538g, childAt, viewGroup);
                    if (c0538g != itemData) {
                        viewMo2102p.setPressed(false);
                        viewMo2102p.jumpDrawablesToCurrentState();
                    }
                    if (viewMo2102p != childAt) {
                        m2090a(viewMo2102p, i11);
                    }
                    i11++;
                }
            }
            i10 = i11;
        }
        while (i10 < viewGroup.getChildCount()) {
            if (!mo2100n(viewGroup, i10)) {
                i10++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: k */
    public boolean mo2097k(C0536e c0536e, C0538g c0538g) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: l */
    public void mo2098l(Context context, C0536e c0536e) {
        this.f2029b = context;
        this.f2032e = LayoutInflater.from(context);
        this.f2030c = c0536e;
    }

    /* JADX INFO: renamed from: m */
    public InterfaceC0541j.a m2099m(ViewGroup viewGroup) {
        return (InterfaceC0541j.a) this.f2031d.inflate(this.f2035h, viewGroup, false);
    }

    /* JADX INFO: renamed from: n */
    public boolean mo2100n(ViewGroup viewGroup, int i10) {
        viewGroup.removeViewAt(i10);
        return true;
    }

    /* JADX INFO: renamed from: o */
    public InterfaceC0540i.a m2101o() {
        return this.f2033f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public View mo2102p(C0538g c0538g, View view, ViewGroup viewGroup) {
        InterfaceC0541j.a aVarM2099m = view instanceof InterfaceC0541j.a ? (InterfaceC0541j.a) view : m2099m(viewGroup);
        mo2092c(c0538g, aVarM2099m);
        return (View) aVarM2099m;
    }

    /* JADX INFO: renamed from: q */
    public InterfaceC0541j mo2103q(ViewGroup viewGroup) {
        if (this.f2036i == null) {
            InterfaceC0541j interfaceC0541j = (InterfaceC0541j) this.f2031d.inflate(this.f2034g, viewGroup, false);
            this.f2036i = interfaceC0541j;
            interfaceC0541j.mo2082a(this.f2030c);
            mo2096i(true);
        }
        return this.f2036i;
    }

    /* JADX INFO: renamed from: r */
    public void m2104r(int i10) {
        this.f2037j = i10;
    }

    /* JADX INFO: renamed from: s */
    public abstract boolean mo2105s(int i10, C0538g c0538g);
}
