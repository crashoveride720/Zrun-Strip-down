package p022b0;

import android.util.Range;
import android.util.Size;
import com.baidu.p057b.C3582i;
import p614rp.C18248r0;
import p742y.C20286d0;

/* JADX INFO: renamed from: b0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1379j extends AbstractC1418s2 {

    /* JADX INFO: renamed from: b */
    public final Size f6363b;

    /* JADX INFO: renamed from: c */
    public final C20286d0 f6364c;

    /* JADX INFO: renamed from: d */
    public final Range<Integer> f6365d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC1420t0 f6366e;

    /* JADX INFO: renamed from: f */
    public final boolean f6367f;

    public C1379j(Size size, C20286d0 c20286d0, Range<Integer> range, InterfaceC1420t0 interfaceC1420t0, boolean z10) {
        this.f6363b = size;
        this.f6364c = c20286d0;
        this.f6365d = range;
        this.f6366e = interfaceC1420t0;
        this.f6367f = z10;
    }

    @Override // p022b0.AbstractC1418s2
    /* JADX INFO: renamed from: b */
    public C20286d0 mo7355b() {
        return this.f6364c;
    }

    @Override // p022b0.AbstractC1418s2
    /* JADX INFO: renamed from: c */
    public Range<Integer> mo7356c() {
        return this.f6365d;
    }

    @Override // p022b0.AbstractC1418s2
    /* JADX INFO: renamed from: d */
    public InterfaceC1420t0 mo7357d() {
        return this.f6366e;
    }

    @Override // p022b0.AbstractC1418s2
    /* JADX INFO: renamed from: e */
    public Size mo7358e() {
        return this.f6363b;
    }

    public boolean equals(Object obj) {
        InterfaceC1420t0 interfaceC1420t0;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1418s2) {
            AbstractC1418s2 abstractC1418s2 = (AbstractC1418s2) obj;
            if (this.f6363b.equals(abstractC1418s2.mo7358e()) && this.f6364c.equals(abstractC1418s2.mo7355b()) && this.f6365d.equals(abstractC1418s2.mo7356c()) && ((interfaceC1420t0 = this.f6366e) != null ? interfaceC1420t0.equals(abstractC1418s2.mo7357d()) : abstractC1418s2.mo7357d() == null) && this.f6367f == abstractC1418s2.mo7359f()) {
                return true;
            }
        }
        return false;
    }

    @Override // p022b0.AbstractC1418s2
    /* JADX INFO: renamed from: f */
    public boolean mo7359f() {
        return this.f6367f;
    }

    @Override // p022b0.AbstractC1418s2
    /* JADX INFO: renamed from: g */
    public AbstractC1418s2.a mo7360g() {
        return new b(this);
    }

    public int hashCode() {
        int iHashCode = (((((this.f6363b.hashCode() ^ 1000003) * 1000003) ^ this.f6364c.hashCode()) * 1000003) ^ this.f6365d.hashCode()) * 1000003;
        InterfaceC1420t0 interfaceC1420t0 = this.f6366e;
        return ((iHashCode ^ (interfaceC1420t0 == null ? 0 : interfaceC1420t0.hashCode())) * 1000003) ^ (this.f6367f ? 1231 : 1237);
    }

    public String toString() {
        return "StreamSpec{resolution=" + this.f6363b + ", dynamicRange=" + this.f6364c + ", expectedFrameRateRange=" + this.f6365d + ", implementationOptions=" + this.f6366e + ", zslDisabled=" + this.f6367f + "}";
    }

    /* JADX INFO: renamed from: b0.j$b */
    public static final class b extends AbstractC1418s2.a {

        /* JADX INFO: renamed from: a */
        public Size f6368a;

        /* JADX INFO: renamed from: b */
        public C20286d0 f6369b;

        /* JADX INFO: renamed from: c */
        public Range<Integer> f6370c;

        /* JADX INFO: renamed from: d */
        public InterfaceC1420t0 f6371d;

        /* JADX INFO: renamed from: e */
        public Boolean f6372e;

        public b(AbstractC1418s2 abstractC1418s2) {
            this.f6368a = abstractC1418s2.mo7358e();
            this.f6369b = abstractC1418s2.mo7355b();
            this.f6370c = abstractC1418s2.mo7356c();
            this.f6371d = abstractC1418s2.mo7357d();
            this.f6372e = Boolean.valueOf(abstractC1418s2.mo7359f());
        }

        @Override // p022b0.AbstractC1418s2.a
        /* JADX INFO: renamed from: a */
        public AbstractC1418s2 mo7361a() {
            String strConcat = this.f6368a == null ? " resolution" : "";
            if (this.f6369b == null) {
                strConcat = strConcat.concat(" dynamicRange");
            }
            if (this.f6370c == null) {
                strConcat = strConcat.concat(" expectedFrameRateRange");
            }
            if (this.f6372e == null) {
                strConcat = strConcat.concat(" zslDisabled");
            }
            if (strConcat.isEmpty()) {
                return new C1379j(this.f6368a, this.f6369b, this.f6370c, this.f6371d, this.f6372e.booleanValue());
            }
            C18248r0.m88772a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // p022b0.AbstractC1418s2.a
        /* JADX INFO: renamed from: b */
        public AbstractC1418s2.a mo7362b(C20286d0 c20286d0) {
            if (c20286d0 != null) {
                this.f6369b = c20286d0;
                return this;
            }
            C3582i.m15514a("Null dynamicRange");
            return null;
        }

        @Override // p022b0.AbstractC1418s2.a
        /* JADX INFO: renamed from: c */
        public AbstractC1418s2.a mo7363c(Range<Integer> range) {
            if (range != null) {
                this.f6370c = range;
                return this;
            }
            C3582i.m15514a("Null expectedFrameRateRange");
            return null;
        }

        @Override // p022b0.AbstractC1418s2.a
        /* JADX INFO: renamed from: d */
        public AbstractC1418s2.a mo7364d(InterfaceC1420t0 interfaceC1420t0) {
            this.f6371d = interfaceC1420t0;
            return this;
        }

        @Override // p022b0.AbstractC1418s2.a
        /* JADX INFO: renamed from: e */
        public AbstractC1418s2.a mo7365e(Size size) {
            if (size != null) {
                this.f6368a = size;
                return this;
            }
            C3582i.m15514a("Null resolution");
            return null;
        }

        @Override // p022b0.AbstractC1418s2.a
        /* JADX INFO: renamed from: f */
        public AbstractC1418s2.a mo7366f(boolean z10) {
            this.f6372e = Boolean.valueOf(z10);
            return this;
        }

        public b() {
        }
    }
}
