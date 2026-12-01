package to;

import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: to.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C18910f extends C18908d {

    /* JADX INFO: renamed from: e */
    public static final a f96129e = new a(null);

    /* JADX INFO: renamed from: f */
    public static final C18910f f96130f = new C18910f(1, 0);

    public C18910f(int i10, int i11) {
        super(i10, i11, 1);
    }

    @Override // to.C18908d
    public boolean equals(Object obj) {
        if (!(obj instanceof C18910f)) {
            return false;
        }
        if (isEmpty() && ((C18910f) obj).isEmpty()) {
            return true;
        }
        C18910f c18910f = (C18910f) obj;
        return m91879e() == c18910f.m91879e() && m91880g() == c18910f.m91880g();
    }

    @Override // to.C18908d
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (m91879e() * 31) + m91880g();
    }

    @Override // to.C18908d
    public boolean isEmpty() {
        return m91879e() > m91880g();
    }

    /* JADX INFO: renamed from: o */
    public boolean m91885o(int i10) {
        return m91879e() <= i10 && i10 <= m91880g();
    }

    /* JADX INFO: renamed from: q */
    public Integer m91886q() {
        return Integer.valueOf(m91880g());
    }

    /* JADX INFO: renamed from: r */
    public Integer m91887r() {
        return Integer.valueOf(m91879e());
    }

    @Override // to.C18908d
    public String toString() {
        return m91879e() + ".." + m91880g();
    }

    /* JADX INFO: renamed from: to.f$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C18910f m91888a() {
            return C18910f.f96130f;
        }

        public a() {
        }
    }
}
