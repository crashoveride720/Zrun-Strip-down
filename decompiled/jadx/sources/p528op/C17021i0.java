package p528op;

import kotlin.jvm.internal.C15526s;
import kp.AbstractC15565l;
import kp.AbstractC15566m;
import kp.InterfaceC15559f;
import mp.AbstractC16252b;
import np.AbstractC16581b;
import np.C16593h;
import np.EnumC16579a;
import np.InterfaceC16610u;
import okhttp3.C16879c;
import p399ip.C14681h;
import p399ip.InterfaceC14685l;
import p466lp.AbstractC15831b;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15835f;
import p508o6.C16666h;
import p563pp.AbstractC17522c;

/* JADX INFO: renamed from: op.i0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C17021i0 extends AbstractC15831b implements InterfaceC16610u {

    /* JADX INFO: renamed from: a */
    public final C17018h f87633a;

    /* JADX INFO: renamed from: b */
    public final AbstractC16581b f87634b;

    /* JADX INFO: renamed from: c */
    public final EnumC17035p0 f87635c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC16610u[] f87636d;

    /* JADX INFO: renamed from: e */
    public final AbstractC17522c f87637e;

    /* JADX INFO: renamed from: f */
    public final C16593h f87638f;

    /* JADX INFO: renamed from: g */
    public boolean f87639g;

    /* JADX INFO: renamed from: h */
    public String f87640h;

    /* JADX INFO: renamed from: i */
    public String f87641i;

    /* JADX INFO: renamed from: op.i0$a */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f87642a;

        static {
            int[] iArr = new int[EnumC17035p0.values().length];
            try {
                iArr[EnumC17035p0.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC17035p0.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC17035p0.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f87642a = iArr;
        }
    }

    public C17021i0(C17018h c17018h, AbstractC16581b abstractC16581b, EnumC17035p0 enumC17035p0, InterfaceC16610u[] interfaceC16610uArr) {
        c17018h.getClass();
        abstractC16581b.getClass();
        enumC17035p0.getClass();
        this.f87633a = c17018h;
        this.f87634b = abstractC16581b;
        this.f87635c = enumC17035p0;
        this.f87636d = interfaceC16610uArr;
        this.f87637e = mo83262d().m83166d();
        this.f87638f = mo83262d().m83165c();
        int iOrdinal = enumC17035p0.ordinal();
        if (interfaceC16610uArr != null) {
            InterfaceC16610u interfaceC16610u = interfaceC16610uArr[iOrdinal];
            if (interfaceC16610u == null && interfaceC16610u == this) {
                return;
            }
            interfaceC16610uArr[iOrdinal] = this;
        }
    }

    @Override // p466lp.AbstractC15831b, p466lp.InterfaceC15833d
    /* JADX INFO: renamed from: B */
    public <T> void mo80914B(InterfaceC15559f interfaceC15559f, int i10, InterfaceC14685l<? super T> interfaceC14685l, T t10) {
        interfaceC15559f.getClass();
        interfaceC14685l.getClass();
        if (t10 != null || this.f87638f.m83208j()) {
            super.mo80914B(interfaceC15559f, i10, interfaceC14685l, t10);
        }
    }

    @Override // p466lp.AbstractC15831b, p466lp.InterfaceC15835f
    /* JADX INFO: renamed from: D */
    public void mo80916D(int i10) {
        if (this.f87639g) {
            mo80918G(String.valueOf(i10));
        } else {
            this.f87633a.mo84576i(i10);
        }
    }

    @Override // p466lp.InterfaceC15835f
    /* JADX INFO: renamed from: E */
    public void mo80946E(InterfaceC15559f interfaceC15559f, int i10) {
        interfaceC15559f.getClass();
        mo80918G(interfaceC15559f.mo79987f(i10));
    }

    @Override // p466lp.AbstractC15831b, p466lp.InterfaceC15835f
    /* JADX INFO: renamed from: G */
    public void mo80918G(String str) {
        str.getClass();
        this.f87633a.mo84581n(str);
    }

    @Override // p466lp.AbstractC15831b
    /* JADX INFO: renamed from: H */
    public boolean mo80919H(InterfaceC15559f interfaceC15559f, int i10) {
        interfaceC15559f.getClass();
        int i11 = a.f87642a[this.f87635c.ordinal()];
        if (i11 != 1) {
            boolean z10 = false;
            if (i11 != 2) {
                if (i11 != 3) {
                    if (!this.f87633a.m84568a()) {
                        this.f87633a.m84573f(',');
                    }
                    this.f87633a.mo84570c();
                    mo80918G(C17043w.m84637g(interfaceC15559f, mo83262d(), i10));
                    this.f87633a.m84573f(':');
                    this.f87633a.mo84583p();
                } else {
                    if (i10 == 0) {
                        this.f87639g = true;
                    }
                    if (i10 == 1) {
                        this.f87633a.m84573f(',');
                        this.f87633a.mo84583p();
                        this.f87639g = false;
                    }
                }
            } else if (this.f87633a.m84568a()) {
                this.f87639g = true;
                this.f87633a.mo84570c();
            } else {
                int i12 = i10 % 2;
                C17018h c17018h = this.f87633a;
                if (i12 == 0) {
                    c17018h.m84573f(',');
                    this.f87633a.mo84570c();
                    z10 = true;
                } else {
                    c17018h.m84573f(':');
                    this.f87633a.mo84583p();
                }
                this.f87639g = z10;
            }
        } else {
            if (!this.f87633a.m84568a()) {
                this.f87633a.m84573f(',');
            }
            this.f87633a.mo84570c();
        }
        return true;
    }

    /* JADX INFO: renamed from: I */
    public final void m84594I(String str, String str2) {
        this.f87633a.mo84570c();
        mo80918G(str);
        this.f87633a.m84573f(':');
        this.f87633a.mo84583p();
        mo80918G(str2);
    }

    @Override // p466lp.AbstractC15831b, p466lp.InterfaceC15833d
    /* JADX INFO: renamed from: a */
    public void mo80920a(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        if (this.f87635c.f87660b != 0) {
            this.f87633a.mo84584q();
            this.f87633a.mo84571d();
            this.f87633a.m84573f(this.f87635c.f87660b);
        }
    }

    @Override // p466lp.InterfaceC15835f
    /* JADX INFO: renamed from: b */
    public AbstractC17522c mo80947b() {
        return this.f87637e;
    }

    @Override // p466lp.AbstractC15831b, p466lp.InterfaceC15835f
    /* JADX INFO: renamed from: c */
    public InterfaceC15833d mo80921c(InterfaceC15559f interfaceC15559f) {
        InterfaceC16610u interfaceC16610u;
        interfaceC15559f.getClass();
        EnumC17035p0 enumC17035p0M84613b = C17037q0.m84613b(mo83262d(), interfaceC15559f);
        char c10 = enumC17035p0M84613b.f87659a;
        if (c10 != 0) {
            this.f87633a.m84573f(c10);
            this.f87633a.mo84569b();
        }
        String str = this.f87640h;
        if (str != null) {
            String strMo79990i = this.f87641i;
            if (strMo79990i == null) {
                strMo79990i = interfaceC15559f.mo79990i();
            }
            m84594I(str, strMo79990i);
            this.f87640h = null;
            this.f87641i = null;
        }
        if (this.f87635c == enumC17035p0M84613b) {
            return this;
        }
        InterfaceC16610u[] interfaceC16610uArr = this.f87636d;
        return (interfaceC16610uArr == null || (interfaceC16610u = interfaceC16610uArr[enumC17035p0M84613b.ordinal()]) == null) ? new C17021i0(this.f87633a, mo83262d(), enumC17035p0M84613b, this.f87636d) : interfaceC16610u;
    }

    @Override // np.InterfaceC16610u
    /* JADX INFO: renamed from: d */
    public AbstractC16581b mo83262d() {
        return this.f87634b;
    }

    @Override // p466lp.AbstractC15831b, p466lp.InterfaceC15835f
    /* JADX INFO: renamed from: e */
    public void mo80922e(double d10) {
        if (this.f87639g) {
            mo80918G(String.valueOf(d10));
        } else {
            this.f87633a.m84574g(d10);
        }
        if (!this.f87638f.m83200b() && Math.abs(d10) > Double.MAX_VALUE) {
            throw C17041u.m84621b(Double.valueOf(d10), this.f87633a.f87620a.toString());
        }
    }

    @Override // p466lp.AbstractC15831b, p466lp.InterfaceC15835f
    /* JADX INFO: renamed from: g */
    public void mo80924g(byte b10) {
        if (this.f87639g) {
            mo80918G(String.valueOf((int) b10));
        } else {
            this.f87633a.mo84572e(b10);
        }
    }

    @Override // p466lp.AbstractC15831b, p466lp.InterfaceC15833d
    /* JADX INFO: renamed from: i */
    public boolean mo80926i(InterfaceC15559f interfaceC15559f, int i10) {
        interfaceC15559f.getClass();
        return this.f87638f.m83207i();
    }

    @Override // p466lp.AbstractC15831b, p466lp.InterfaceC15835f
    /* JADX INFO: renamed from: n */
    public void mo80931n(long j10) {
        if (this.f87639g) {
            mo80918G(String.valueOf(j10));
        } else {
            this.f87633a.mo84577j(j10);
        }
    }

    @Override // p466lp.InterfaceC15835f
    /* JADX INFO: renamed from: p */
    public void mo80948p() {
        this.f87633a.m84578k("null");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p466lp.AbstractC15831b, p466lp.InterfaceC15835f
    /* JADX INFO: renamed from: q */
    public <T> void mo80933q(InterfaceC14685l<? super T> interfaceC14685l, T t10) {
        String strM84566c;
        interfaceC14685l.getClass();
        if (mo83262d().m83165c().m83214p()) {
            interfaceC14685l.serialize(this, t10);
            return;
        }
        boolean z10 = interfaceC14685l instanceof AbstractC16252b;
        if (!z10) {
            int i10 = C17017g0.a.f87619a[mo83262d().m83165c().m83204f().ordinal()];
            if (i10 != 1 && i10 != 2) {
                if (i10 != 3) {
                    C16666h.m83504a();
                    return;
                } else {
                    AbstractC15565l abstractC15565lMo79985d = interfaceC14685l.getDescriptor().mo79985d();
                    strM84566c = (C15526s.m79938b(abstractC15565lMo79985d, AbstractC15566m.a.f83418a) || C15526s.m79938b(abstractC15565lMo79985d, AbstractC15566m.d.f83421a)) ? C17017g0.m84566c(interfaceC14685l.getDescriptor(), mo83262d()) : null;
                }
            }
        } else if (mo83262d().m83165c().m83204f() != EnumC16579a.NONE) {
        }
        if (z10) {
            AbstractC16252b abstractC16252b = (AbstractC16252b) interfaceC14685l;
            if (t10 == 0) {
                C16879c.m84289a("Value for serializer ", abstractC16252b.getDescriptor(), " should always be non-null. Please report issue to the kotlinx.serialization tracker.");
                return;
            }
            InterfaceC14685l<? super T> interfaceC14685lM76321b = C14681h.m76321b(abstractC16252b, this, t10);
            if (strM84566c != null) {
                C17017g0.m84567d(interfaceC14685l, interfaceC14685lM76321b, strM84566c);
                C17017g0.m84565b(interfaceC14685lM76321b.getDescriptor().mo79985d());
            }
            interfaceC14685lM76321b.getClass();
            interfaceC14685l = interfaceC14685lM76321b;
        }
        if (strM84566c != null) {
            String strMo79990i = interfaceC14685l.getDescriptor().mo79990i();
            this.f87640h = strM84566c;
            this.f87641i = strMo79990i;
        }
        interfaceC14685l.serialize(this, t10);
    }

    @Override // p466lp.AbstractC15831b, p466lp.InterfaceC15835f
    /* JADX INFO: renamed from: r */
    public void mo80934r(short s10) {
        if (this.f87639g) {
            mo80918G(String.valueOf((int) s10));
        } else {
            this.f87633a.mo84579l(s10);
        }
    }

    @Override // p466lp.AbstractC15831b, p466lp.InterfaceC15835f
    /* JADX INFO: renamed from: t */
    public void mo80936t(boolean z10) {
        if (this.f87639g) {
            mo80918G(String.valueOf(z10));
        } else {
            this.f87633a.m84580m(z10);
        }
    }

    @Override // p466lp.AbstractC15831b, p466lp.InterfaceC15835f
    /* JADX INFO: renamed from: u */
    public InterfaceC15835f mo80937u(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        if (C17023j0.m84596b(interfaceC15559f)) {
            C17018h c17022j = this.f87633a;
            if (!(c17022j instanceof C17022j)) {
                c17022j = new C17022j(c17022j.f87620a, this.f87639g);
            }
            return new C17021i0(c17022j, mo83262d(), this.f87635c, (InterfaceC16610u[]) null);
        }
        if (C17023j0.m84595a(interfaceC15559f)) {
            C17018h c17020i = this.f87633a;
            if (!(c17020i instanceof C17020i)) {
                c17020i = new C17020i(c17020i.f87620a, this.f87639g);
            }
            return new C17021i0(c17020i, mo83262d(), this.f87635c, (InterfaceC16610u[]) null);
        }
        if (this.f87640h == null) {
            return super.mo80937u(interfaceC15559f);
        }
        this.f87641i = interfaceC15559f.mo79990i();
        return this;
    }

    @Override // p466lp.AbstractC15831b, p466lp.InterfaceC15835f
    /* JADX INFO: renamed from: v */
    public void mo80938v(float f10) {
        if (this.f87639g) {
            mo80918G(String.valueOf(f10));
        } else {
            this.f87633a.m84575h(f10);
        }
        if (!this.f87638f.m83200b() && Math.abs(f10) > Float.MAX_VALUE) {
            throw C17041u.m84621b(Float.valueOf(f10), this.f87633a.f87620a.toString());
        }
    }

    @Override // p466lp.AbstractC15831b, p466lp.InterfaceC15835f
    /* JADX INFO: renamed from: y */
    public void mo80941y(char c10) {
        mo80918G(String.valueOf(c10));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C17021i0(InterfaceC17032o interfaceC17032o, AbstractC16581b abstractC16581b, EnumC17035p0 enumC17035p0, InterfaceC16610u[] interfaceC16610uArr) {
        this(C17026l.m84598a(interfaceC17032o, abstractC16581b), abstractC16581b, enumC17035p0, interfaceC16610uArr);
        interfaceC17032o.getClass();
        abstractC16581b.getClass();
        enumC17035p0.getClass();
        interfaceC16610uArr.getClass();
    }
}
