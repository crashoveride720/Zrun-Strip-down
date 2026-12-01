package p745y2;

import android.util.Pair;
import p321f3.InterfaceC13503b1;
import p567q2.AbstractC17569k0;
import p631t2.C18598a;

/* JADX INFO: renamed from: y2.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC20380a extends AbstractC17569k0 {

    /* JADX INFO: renamed from: e */
    public final int f100451e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC13503b1 f100452f;

    /* JADX INFO: renamed from: g */
    public final boolean f100453g;

    public AbstractC20380a(boolean z10, InterfaceC13503b1 interfaceC13503b1) {
        this.f100453g = z10;
        this.f100452f = interfaceC13503b1;
        this.f100451e = interfaceC13503b1.getLength();
    }

    /* JADX INFO: renamed from: v */
    public static Object m96156v(Object obj) {
        return ((Pair) obj).second;
    }

    /* JADX INFO: renamed from: w */
    public static Object m96157w(Object obj) {
        return ((Pair) obj).first;
    }

    /* JADX INFO: renamed from: y */
    public static Object m96158y(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    /* JADX INFO: renamed from: A */
    public abstract int mo96159A(int i10);

    /* JADX INFO: renamed from: B */
    public final int m96160B(int i10, boolean z10) {
        if (z10) {
            return this.f100452f.mo72268c(i10);
        }
        if (i10 < this.f100451e - 1) {
            return i10 + 1;
        }
        return -1;
    }

    /* JADX INFO: renamed from: C */
    public final int m96161C(int i10, boolean z10) {
        if (z10) {
            return this.f100452f.mo72267b(i10);
        }
        if (i10 > 0) {
            return i10 - 1;
        }
        return -1;
    }

    /* JADX INFO: renamed from: D */
    public abstract AbstractC17569k0 mo96162D(int i10);

    @Override // p567q2.AbstractC17569k0
    /* JADX INFO: renamed from: a */
    public int mo72525a(boolean z10) {
        if (this.f100451e == 0) {
            return -1;
        }
        if (this.f100453g) {
            z10 = false;
        }
        int iMo72271f = z10 ? this.f100452f.mo72271f() : 0;
        while (mo96162D(iMo72271f).m85736q()) {
            iMo72271f = m96160B(iMo72271f, z10);
            if (iMo72271f == -1) {
                return -1;
            }
        }
        return mo96159A(iMo72271f) + mo96162D(iMo72271f).mo72525a(z10);
    }

    @Override // p567q2.AbstractC17569k0
    /* JADX INFO: renamed from: b */
    public final int mo72297b(Object obj) {
        int iMo72297b;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object objM96157w = m96157w(obj);
        Object objM96156v = m96156v(obj);
        int iMo96163s = mo96163s(objM96157w);
        if (iMo96163s == -1 || (iMo72297b = mo96162D(iMo96163s).mo72297b(objM96156v)) == -1) {
            return -1;
        }
        return mo96167z(iMo96163s) + iMo72297b;
    }

    @Override // p567q2.AbstractC17569k0
    /* JADX INFO: renamed from: c */
    public int mo72526c(boolean z10) {
        int i10 = this.f100451e;
        if (i10 == 0) {
            return -1;
        }
        if (this.f100453g) {
            z10 = false;
        }
        int iMo72269d = z10 ? this.f100452f.mo72269d() : i10 - 1;
        while (mo96162D(iMo72269d).m85736q()) {
            iMo72269d = m96161C(iMo72269d, z10);
            if (iMo72269d == -1) {
                return -1;
            }
        }
        return mo96159A(iMo72269d) + mo96162D(iMo72269d).mo72526c(z10);
    }

    @Override // p567q2.AbstractC17569k0
    /* JADX INFO: renamed from: e */
    public int mo72527e(int i10, int i11, boolean z10) {
        if (this.f100453g) {
            if (i11 == 1) {
                i11 = 2;
            }
            z10 = false;
        }
        int iMo96165u = mo96165u(i10);
        int iMo96159A = mo96159A(iMo96165u);
        int iMo72527e = mo96162D(iMo96165u).mo72527e(i10 - iMo96159A, i11 != 2 ? i11 : 0, z10);
        if (iMo72527e != -1) {
            return iMo96159A + iMo72527e;
        }
        int iM96160B = m96160B(iMo96165u, z10);
        while (iM96160B != -1 && mo96162D(iM96160B).m85736q()) {
            iM96160B = m96160B(iM96160B, z10);
        }
        if (iM96160B != -1) {
            return mo96159A(iM96160B) + mo96162D(iM96160B).mo72525a(z10);
        }
        if (i11 == 2) {
            return mo72525a(z10);
        }
        return -1;
    }

    @Override // p567q2.AbstractC17569k0
    /* JADX INFO: renamed from: g */
    public final AbstractC17569k0.b mo72298g(int i10, AbstractC17569k0.b bVar, boolean z10) {
        int iMo96164t = mo96164t(i10);
        int iMo96159A = mo96159A(iMo96164t);
        mo96162D(iMo96164t).mo72298g(i10 - mo96167z(iMo96164t), bVar, z10);
        bVar.f89516c += iMo96159A;
        if (z10) {
            bVar.f89515b = m96158y(mo96166x(iMo96164t), C18598a.m90016e(bVar.f89515b));
        }
        return bVar;
    }

    @Override // p567q2.AbstractC17569k0
    /* JADX INFO: renamed from: h */
    public final AbstractC17569k0.b mo72528h(Object obj, AbstractC17569k0.b bVar) {
        Object objM96157w = m96157w(obj);
        Object objM96156v = m96156v(obj);
        int iMo96163s = mo96163s(objM96157w);
        int iMo96159A = mo96159A(iMo96163s);
        mo96162D(iMo96163s).mo72528h(objM96156v, bVar);
        bVar.f89516c += iMo96159A;
        bVar.f89515b = obj;
        return bVar;
    }

    @Override // p567q2.AbstractC17569k0
    /* JADX INFO: renamed from: l */
    public int mo72529l(int i10, int i11, boolean z10) {
        if (this.f100453g) {
            if (i11 == 1) {
                i11 = 2;
            }
            z10 = false;
        }
        int iMo96165u = mo96165u(i10);
        int iMo96159A = mo96159A(iMo96165u);
        int iMo72529l = mo96162D(iMo96165u).mo72529l(i10 - iMo96159A, i11 != 2 ? i11 : 0, z10);
        if (iMo72529l != -1) {
            return iMo96159A + iMo72529l;
        }
        int iM96161C = m96161C(iMo96165u, z10);
        while (iM96161C != -1 && mo96162D(iM96161C).m85736q()) {
            iM96161C = m96161C(iM96161C, z10);
        }
        if (iM96161C != -1) {
            return mo96159A(iM96161C) + mo96162D(iM96161C).mo72526c(z10);
        }
        if (i11 == 2) {
            return mo72526c(z10);
        }
        return -1;
    }

    @Override // p567q2.AbstractC17569k0
    /* JADX INFO: renamed from: m */
    public final Object mo72300m(int i10) {
        int iMo96164t = mo96164t(i10);
        return m96158y(mo96166x(iMo96164t), mo96162D(iMo96164t).mo72300m(i10 - mo96167z(iMo96164t)));
    }

    @Override // p567q2.AbstractC17569k0
    /* JADX INFO: renamed from: o */
    public final AbstractC17569k0.c mo72301o(int i10, AbstractC17569k0.c cVar, long j10) {
        int iMo96165u = mo96165u(i10);
        int iMo96159A = mo96159A(iMo96165u);
        int iMo96167z = mo96167z(iMo96165u);
        mo96162D(iMo96165u).mo72301o(i10 - iMo96159A, cVar, j10);
        Object objMo96166x = mo96166x(iMo96165u);
        if (!AbstractC17569k0.c.f89527q.equals(cVar.f89537a)) {
            objMo96166x = m96158y(objMo96166x, cVar.f89537a);
        }
        cVar.f89537a = objMo96166x;
        cVar.f89550n += iMo96167z;
        cVar.f89551o += iMo96167z;
        return cVar;
    }

    /* JADX INFO: renamed from: s */
    public abstract int mo96163s(Object obj);

    /* JADX INFO: renamed from: t */
    public abstract int mo96164t(int i10);

    /* JADX INFO: renamed from: u */
    public abstract int mo96165u(int i10);

    /* JADX INFO: renamed from: x */
    public abstract Object mo96166x(int i10);

    /* JADX INFO: renamed from: z */
    public abstract int mo96167z(int i10);
}
