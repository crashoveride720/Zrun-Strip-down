package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.SortedSet;
import retrofit2.C18109a0;

/* JADX INFO: loaded from: classes4.dex */
public final class zp5 {

    /* JADX INFO: renamed from: a */
    public final C9539ut f61201a;

    /* JADX INFO: renamed from: b */
    public m94 f61202b = m94.m52735r();

    /* JADX INFO: renamed from: c */
    public p94 f61203c = p94.m54186a();

    /* JADX INFO: renamed from: d */
    public iy5 f61204d;

    /* JADX INFO: renamed from: e */
    public iy5 f61205e;

    /* JADX INFO: renamed from: f */
    public iy5 f61206f;

    public zp5(C9539ut c9539ut) {
        this.f61201a = c9539ut;
    }

    /* JADX INFO: renamed from: l */
    public static iy5 m58765l(InterfaceC9425rr interfaceC9425rr, m94 m94Var, iy5 iy5Var, C9539ut c9539ut) {
        AbstractC9653xv abstractC9653xvMo52883N0 = interfaceC9425rr.mo52883N0();
        int iMo52917l = interfaceC9425rr.mo52917l();
        Object objMo47406f = abstractC9653xvMo52883N0.m57992g() ? null : abstractC9653xvMo52883N0.mo47406f(iMo52917l);
        int iM56698f = -1;
        if (!interfaceC9425rr.mo52891R0() && !abstractC9653xvMo52883N0.m57992g()) {
            iM56698f = abstractC9653xvMo52883N0.mo47404d(iMo52917l, c9539ut, false).m56698f(m93.m52699T(interfaceC9425rr.mo52919m()));
        }
        int i10 = iM56698f;
        for (int i11 = 0; i11 < m94Var.size(); i11++) {
            iy5 iy5Var2 = (iy5) m94Var.get(i11);
            if (m58766m(iy5Var2, objMo47406f, interfaceC9425rr.mo52891R0(), interfaceC9425rr.mo52926t(), interfaceC9425rr.mo52923q(), i10)) {
                return iy5Var2;
            }
        }
        if (m94Var.isEmpty() && iy5Var != null && m58766m(iy5Var, objMo47406f, interfaceC9425rr.mo52891R0(), interfaceC9425rr.mo52926t(), interfaceC9425rr.mo52923q(), i10)) {
            return iy5Var;
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m58766m(iy5 iy5Var, Object obj, boolean z10, int i10, int i11, int i12) {
        if (!iy5Var.f50140a.equals(obj)) {
            return false;
        }
        int i13 = iy5Var.f50141b;
        if (z10) {
            return i13 == i10 && iy5Var.f50142c == i11;
        }
        return i13 == -1 && iy5Var.f50144e == i12;
    }

    /* JADX INFO: renamed from: a */
    public final iy5 m58767a() {
        return this.f61204d;
    }

    /* JADX INFO: renamed from: b */
    public final iy5 m58768b() {
        return this.f61205e;
    }

    /* JADX INFO: renamed from: c */
    public final iy5 m58769c() {
        return this.f61206f;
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
    /* JADX INFO: renamed from: d */
    public final iy5 m58770d() {
        Object next;
        Object objLast;
        if (this.f61202b.isEmpty()) {
            return null;
        }
        List list = this.f61202b;
        if (list != null) {
            if (list.isEmpty()) {
                C18109a0.m88300a();
                return null;
            }
            objLast = list.get(list.size() - 1);
        } else if (list instanceof SortedSet) {
            objLast = ((SortedSet) list).last();
        } else {
            Iterator it = list.iterator();
            do {
                next = it.next();
            } while (it.hasNext());
            objLast = next;
        }
        return (iy5) objLast;
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC9653xv m58771e(iy5 iy5Var) {
        return (AbstractC9653xv) this.f61203c.get(iy5Var);
    }

    /* JADX INFO: renamed from: f */
    public final void m58772f(InterfaceC9425rr interfaceC9425rr) {
        this.f61204d = m58765l(interfaceC9425rr, this.f61202b, this.f61205e, this.f61201a);
    }

    /* JADX INFO: renamed from: g */
    public final void m58773g(InterfaceC9425rr interfaceC9425rr) {
        this.f61204d = m58765l(interfaceC9425rr, this.f61202b, this.f61205e, this.f61201a);
        m58776j(interfaceC9425rr.mo52883N0());
    }

    /* JADX INFO: renamed from: h */
    public final void m58774h(List list, iy5 iy5Var, InterfaceC9425rr interfaceC9425rr) {
        this.f61202b = m94.m52742y(list);
        if (!list.isEmpty()) {
            this.f61205e = (iy5) list.get(0);
            iy5Var.getClass();
            this.f61206f = iy5Var;
        }
        if (this.f61204d == null) {
            this.f61204d = m58765l(interfaceC9425rr, this.f61202b, this.f61205e, this.f61201a);
        }
        m58776j(interfaceC9425rr.mo52883N0());
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ m94 m58775i() {
        return this.f61202b;
    }

    /* JADX INFO: renamed from: j */
    public final void m58776j(AbstractC9653xv abstractC9653xv) {
        m94 m94Var;
        o94 o94Var = new o94();
        if (this.f61202b.isEmpty()) {
            m58777k(o94Var, this.f61205e, abstractC9653xv);
            if (!Objects.equals(this.f61206f, this.f61205e)) {
                m58777k(o94Var, this.f61206f, abstractC9653xv);
            }
            if (!Objects.equals(this.f61204d, this.f61205e) && !Objects.equals(this.f61204d, this.f61206f)) {
                m58777k(o94Var, this.f61204d, abstractC9653xv);
            }
        } else {
            int i10 = 0;
            while (true) {
                int size = this.f61202b.size();
                m94Var = this.f61202b;
                if (i10 >= size) {
                    break;
                }
                m58777k(o94Var, (iy5) m94Var.get(i10), abstractC9653xv);
                i10++;
            }
            if (!m94Var.contains(this.f61204d)) {
                m58777k(o94Var, this.f61204d, abstractC9653xv);
            }
        }
        this.f61203c = o94Var.m53769c();
    }

    /* JADX INFO: renamed from: k */
    public final void m58777k(o94 o94Var, iy5 iy5Var, AbstractC9653xv abstractC9653xv) {
        if (iy5Var == null) {
            return;
        }
        if (abstractC9653xv.mo47405e(iy5Var.f50140a) != -1) {
            o94Var.m53767a(iy5Var, abstractC9653xv);
            return;
        }
        AbstractC9653xv abstractC9653xv2 = (AbstractC9653xv) this.f61203c.get(iy5Var);
        if (abstractC9653xv2 != null) {
            o94Var.m53767a(iy5Var, abstractC9653xv2);
        }
    }
}
