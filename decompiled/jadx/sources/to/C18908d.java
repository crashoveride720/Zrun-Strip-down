package to;

import kotlin.jvm.internal.C15509j;
import p354go.C14074c;
import p490n6.C16412h0;
import p527oo.InterfaceC16999a;
import p765yn.AbstractC20787i0;

/* JADX INFO: renamed from: to.d */
/* JADX INFO: loaded from: classes5.dex */
public class C18908d implements Iterable<Integer>, InterfaceC16999a {

    /* JADX INFO: renamed from: d */
    public static final a f96121d = new a(null);

    /* JADX INFO: renamed from: a */
    public final int f96122a;

    /* JADX INFO: renamed from: b */
    public final int f96123b;

    /* JADX INFO: renamed from: c */
    public final int f96124c;

    public C18908d(int i10, int i11, int i12) {
        if (i12 == 0) {
            C16412h0.m82600a("Step must be non-zero.");
            throw null;
        }
        if (i12 == Integer.MIN_VALUE) {
            C16412h0.m82600a("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.f96122a = i10;
        this.f96123b = C14074c.m74042b(i10, i11, i12);
        this.f96124c = i12;
    }

    /* JADX INFO: renamed from: e */
    public final int m91879e() {
        return this.f96122a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C18908d)) {
            return false;
        }
        if (isEmpty() && ((C18908d) obj).isEmpty()) {
            return true;
        }
        C18908d c18908d = (C18908d) obj;
        return this.f96122a == c18908d.f96122a && this.f96123b == c18908d.f96123b && this.f96124c == c18908d.f96124c;
    }

    /* JADX INFO: renamed from: g */
    public final int m91880g() {
        return this.f96123b;
    }

    /* JADX INFO: renamed from: h */
    public final int m91881h() {
        return this.f96124c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f96122a * 31) + this.f96123b) * 31) + this.f96124c;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public AbstractC20787i0 iterator() {
        return new C18909e(this.f96122a, this.f96123b, this.f96124c);
    }

    public boolean isEmpty() {
        int i10 = this.f96124c;
        int i11 = this.f96122a;
        if (i10 > 0) {
            return i11 > this.f96123b;
        }
        return i11 < this.f96123b;
    }

    public String toString() {
        StringBuilder sb2;
        int i10;
        int i11 = this.f96124c;
        int i12 = this.f96122a;
        if (i11 > 0) {
            sb2 = new StringBuilder();
            sb2.append(i12);
            sb2.append("..");
            sb2.append(this.f96123b);
            sb2.append(" step ");
            i10 = this.f96124c;
        } else {
            sb2 = new StringBuilder();
            sb2.append(i12);
            sb2.append(" downTo ");
            sb2.append(this.f96123b);
            sb2.append(" step ");
            i10 = -this.f96124c;
        }
        sb2.append(i10);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: to.d$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C18908d m91883a(int i10, int i11, int i12) {
            return new C18908d(i10, i11, i12);
        }

        public a() {
        }
    }
}
