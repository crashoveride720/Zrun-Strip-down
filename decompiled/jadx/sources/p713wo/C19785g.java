package p713wo;

import java.io.Serializable;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p490n6.C16412h0;

/* JADX INFO: renamed from: wo.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C19785g implements Comparable<C19785g>, Serializable {

    /* JADX INFO: renamed from: c */
    public static final a f98560c = new a(null);

    /* JADX INFO: renamed from: d */
    public static final C19785g f98561d = new C19785g(-31557014167219200L, 0);

    /* JADX INFO: renamed from: e */
    public static final C19785g f98562e = new C19785g(31556889864403199L, 999999999);

    /* JADX INFO: renamed from: a */
    public final long f98563a;

    /* JADX INFO: renamed from: b */
    public final int f98564b;

    public C19785g(long j10, int i10) {
        this.f98563a = j10;
        this.f98564b = i10;
        if (-31557014167219200L > j10 || j10 >= 31556889864403200L) {
            C16412h0.m82600a("Instant exceeds minimum or maximum instant");
            throw null;
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(C19785g c19785g) {
        c19785g.getClass();
        int iM79940d = C15526s.m79940d(this.f98563a, c19785g.f98563a);
        return iM79940d != 0 ? iM79940d : C15526s.m79939c(this.f98564b, c19785g.f98564b);
    }

    /* JADX INFO: renamed from: d */
    public final long m94395d() {
        return this.f98563a;
    }

    /* JADX INFO: renamed from: e */
    public final int m94396e() {
        return this.f98564b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19785g)) {
            return false;
        }
        C19785g c19785g = (C19785g) obj;
        return this.f98563a == c19785g.f98563a && this.f98564b == c19785g.f98564b;
    }

    public int hashCode() {
        return Long.hashCode(this.f98563a) + (this.f98564b * 51);
    }

    public String toString() {
        return C19793o.m94411j(this);
    }

    /* JADX INFO: renamed from: wo.g$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C19785g m94397a(long j10, int i10) {
            return m94398b(j10, i10);
        }

        /* JADX INFO: renamed from: b */
        public final C19785g m94398b(long j10, long j11) {
            long j12 = j11 / 1000000000;
            if ((j11 ^ 1000000000) < 0 && j12 * 1000000000 != j11) {
                j12--;
            }
            long j13 = j10 + j12;
            if ((j10 ^ j13) < 0 && (j12 ^ j10) >= 0) {
                return j10 > 0 ? C19785g.f98560c.m94399c() : C19785g.f98560c.m94400d();
            }
            if (j13 < -31557014167219200L) {
                return m94400d();
            }
            if (j13 > 31556889864403199L) {
                return m94399c();
            }
            long j14 = j11 % 1000000000;
            return new C19785g(j13, (int) (j14 + ((((j14 ^ 1000000000) & ((-j14) | j14)) >> 63) & 1000000000)));
        }

        /* JADX INFO: renamed from: c */
        public final C19785g m94399c() {
            return C19785g.f98562e;
        }

        /* JADX INFO: renamed from: d */
        public final C19785g m94400d() {
            return C19785g.f98561d;
        }

        /* JADX INFO: renamed from: e */
        public final C19785g m94401e(CharSequence charSequence) {
            charSequence.getClass();
            return C19793o.m94415n(charSequence).toInstant();
        }

        public a() {
        }
    }
}
