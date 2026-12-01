package p567q2;

import android.util.SparseBooleanArray;
import p631t2.C18598a;

/* JADX INFO: renamed from: q2.p */
/* JADX INFO: loaded from: classes.dex */
public final class C17578p {

    /* JADX INFO: renamed from: a */
    public final SparseBooleanArray f89698a;

    /* JADX INFO: renamed from: q2.p$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final SparseBooleanArray f89699a = new SparseBooleanArray();

        /* JADX INFO: renamed from: b */
        public boolean f89700b;

        /* JADX INFO: renamed from: a */
        public b m85831a(int i10) {
            C18598a.m90018g(!this.f89700b);
            this.f89699a.append(i10, true);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m85832b(C17578p c17578p) {
            for (int i10 = 0; i10 < c17578p.m85830c(); i10++) {
                m85831a(c17578p.m85829b(i10));
            }
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m85833c(int... iArr) {
            for (int i10 : iArr) {
                m85831a(i10);
            }
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m85834d(int i10, boolean z10) {
            return z10 ? m85831a(i10) : this;
        }

        /* JADX INFO: renamed from: e */
        public C17578p m85835e() {
            C18598a.m90018g(!this.f89700b);
            this.f89700b = true;
            return new C17578p(this.f89699a);
        }
    }

    public C17578p(SparseBooleanArray sparseBooleanArray) {
        this.f89698a = sparseBooleanArray;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85828a(int i10) {
        return this.f89698a.get(i10);
    }

    /* JADX INFO: renamed from: b */
    public int m85829b(int i10) {
        C18598a.m90014c(i10, 0, m85830c());
        return this.f89698a.keyAt(i10);
    }

    /* JADX INFO: renamed from: c */
    public int m85830c() {
        return this.f89698a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17578p) {
            return this.f89698a.equals(((C17578p) obj).f89698a);
        }
        return false;
    }

    public int hashCode() {
        return this.f89698a.hashCode();
    }
}
