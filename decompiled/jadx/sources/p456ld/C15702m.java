package p456ld;

import android.util.SparseBooleanArray;

/* JADX INFO: renamed from: ld.m */
/* JADX INFO: loaded from: classes3.dex */
public final class C15702m {

    /* JADX INFO: renamed from: a */
    public final SparseBooleanArray f83819a;

    /* JADX INFO: renamed from: ld.m$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final SparseBooleanArray f83820a = new SparseBooleanArray();

        /* JADX INFO: renamed from: b */
        public boolean f83821b;

        /* JADX INFO: renamed from: a */
        public b m80570a(int i10) {
            C15678a.m80394f(!this.f83821b);
            this.f83820a.append(i10, true);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m80571b(C15702m c15702m) {
            for (int i10 = 0; i10 < c15702m.m80569d(); i10++) {
                m80570a(c15702m.m80568c(i10));
            }
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m80572c(int... iArr) {
            for (int i10 : iArr) {
                m80570a(i10);
            }
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m80573d(int i10, boolean z10) {
            return z10 ? m80570a(i10) : this;
        }

        /* JADX INFO: renamed from: e */
        public C15702m m80574e() {
            C15678a.m80394f(!this.f83821b);
            this.f83821b = true;
            return new C15702m(this.f83820a);
        }
    }

    public C15702m(SparseBooleanArray sparseBooleanArray) {
        this.f83819a = sparseBooleanArray;
    }

    /* JADX INFO: renamed from: a */
    public boolean m80566a(int i10) {
        return this.f83819a.get(i10);
    }

    /* JADX INFO: renamed from: b */
    public boolean m80567b(int... iArr) {
        for (int i10 : iArr) {
            if (m80566a(i10)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public int m80568c(int i10) {
        C15678a.m80391c(i10, 0, m80569d());
        return this.f83819a.keyAt(i10);
    }

    /* JADX INFO: renamed from: d */
    public int m80569d() {
        return this.f83819a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15702m)) {
            return false;
        }
        C15702m c15702m = (C15702m) obj;
        if (C15703m0.f83822a >= 24) {
            return this.f83819a.equals(c15702m.f83819a);
        }
        if (m80569d() != c15702m.m80569d()) {
            return false;
        }
        for (int i10 = 0; i10 < m80569d(); i10++) {
            if (m80568c(i10) != c15702m.m80568c(i10)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (C15703m0.f83822a >= 24) {
            return this.f83819a.hashCode();
        }
        int iM80569d = m80569d();
        for (int i10 = 0; i10 < m80569d(); i10++) {
            iM80569d = (iM80569d * 31) + m80568c(i10);
        }
        return iM80569d;
    }
}
