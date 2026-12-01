package to;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: to.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C18907c extends C18905a {

    /* JADX INFO: renamed from: e */
    public static final a f96119e = new a(null);

    /* JADX INFO: renamed from: f */
    public static final C18907c f96120f = new C18907c(1, 0);

    public C18907c(char c10, char c11) {
        super(c10, c11, 1);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C18907c)) {
            return false;
        }
        if (isEmpty() && ((C18907c) obj).isEmpty()) {
            return true;
        }
        C18907c c18907c = (C18907c) obj;
        return m91875e() == c18907c.m91875e() && m91876g() == c18907c.m91876g();
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (m91875e() * 31) + m91876g();
    }

    public boolean isEmpty() {
        return C15526s.m79939c(m91875e(), m91876g()) > 0;
    }

    public String toString() {
        return m91875e() + ".." + m91876g();
    }

    /* JADX INFO: renamed from: to.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
