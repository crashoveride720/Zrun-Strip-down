package p585ql;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: ql.k1 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC17748k1 {

    /* JADX INFO: renamed from: ql.k1$a */
    public static final class a extends AbstractC17748k1 {

        /* JADX INFO: renamed from: a */
        public final String f90689a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(null);
            str.getClass();
            this.f90689a = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m86548a() {
            return this.f90689a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C15526s.m79938b(this.f90689a, ((a) obj).f90689a);
        }

        public int hashCode() {
            return this.f90689a.hashCode();
        }

        public String toString() {
            return "Error(message=" + this.f90689a + ")";
        }
    }

    /* JADX INFO: renamed from: ql.k1$b */
    public static final class b extends AbstractC17748k1 {

        /* JADX INFO: renamed from: a */
        public static final b f90690a = new b();

        public b() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return 1374552066;
        }

        public String toString() {
            return "Idle";
        }
    }

    /* JADX INFO: renamed from: ql.k1$c */
    public static final class c extends AbstractC17748k1 {

        /* JADX INFO: renamed from: a */
        public static final c f90691a = new c();

        public c() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return -265221554;
        }

        public String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: renamed from: ql.k1$d */
    public static final class d extends AbstractC17748k1 {

        /* JADX INFO: renamed from: a */
        public final String f90692a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(null);
            str.getClass();
            this.f90692a = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m86549a() {
            return this.f90692a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && C15526s.m79938b(this.f90692a, ((d) obj).f90692a);
        }

        public int hashCode() {
            return this.f90692a.hashCode();
        }

        public String toString() {
            return "Success(content=" + this.f90692a + ")";
        }
    }

    public /* synthetic */ AbstractC17748k1(C15509j c15509j) {
        this();
    }

    public AbstractC17748k1() {
    }
}
