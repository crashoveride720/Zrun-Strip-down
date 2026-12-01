package to;

import kotlin.jvm.internal.C15509j;
import p354go.C14074c;
import p490n6.C16412h0;
import p527oo.InterfaceC16999a;
import p765yn.AbstractC20800p;

/* JADX INFO: renamed from: to.a */
/* JADX INFO: loaded from: classes5.dex */
public class C18905a implements Iterable<Character>, InterfaceC16999a {

    /* JADX INFO: renamed from: d */
    public static final a f96111d = new a(null);

    /* JADX INFO: renamed from: a */
    public final char f96112a;

    /* JADX INFO: renamed from: b */
    public final char f96113b;

    /* JADX INFO: renamed from: c */
    public final int f96114c;

    public C18905a(char c10, char c11, int i10) {
        if (i10 == 0) {
            C16412h0.m82600a("Step must be non-zero.");
            throw null;
        }
        if (i10 == Integer.MIN_VALUE) {
            C16412h0.m82600a("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.f96112a = c10;
        this.f96113b = (char) C14074c.m74042b(c10, c11, i10);
        this.f96114c = i10;
    }

    /* JADX INFO: renamed from: e */
    public final char m91875e() {
        return this.f96112a;
    }

    /* JADX INFO: renamed from: g */
    public final char m91876g() {
        return this.f96113b;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public AbstractC20800p iterator() {
        return new C18906b(this.f96112a, this.f96113b, this.f96114c);
    }

    /* JADX INFO: renamed from: to.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
