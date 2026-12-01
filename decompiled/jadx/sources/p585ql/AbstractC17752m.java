package p585ql;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: ql.m */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC17752m {

    /* JADX INFO: renamed from: ql.m$a */
    public static final class a extends AbstractC17752m {

        /* JADX INFO: renamed from: a */
        public final String f90806a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(null);
            str.getClass();
            this.f90806a = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m86614a() {
            return this.f90806a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C15526s.m79938b(this.f90806a, ((a) obj).f90806a);
        }

        public int hashCode() {
            return this.f90806a.hashCode();
        }

        public String toString() {
            return "Error(message=" + this.f90806a + ")";
        }
    }

    /* JADX INFO: renamed from: ql.m$b */
    public static final class b extends AbstractC17752m {

        /* JADX INFO: renamed from: a */
        public static final b f90807a = new b();

        public b() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return 462294272;
        }

        public String toString() {
            return "Idle";
        }
    }

    /* JADX INFO: renamed from: ql.m$c */
    public static final class c extends AbstractC17752m {

        /* JADX INFO: renamed from: a */
        public static final c f90808a = new c();

        public c() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return 1215886480;
        }

        public String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: renamed from: ql.m$d */
    public static final class d extends AbstractC17752m {

        /* JADX INFO: renamed from: a */
        public final String f90809a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(null);
            str.getClass();
            this.f90809a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && C15526s.m79938b(this.f90809a, ((d) obj).f90809a);
        }

        public int hashCode() {
            return this.f90809a.hashCode();
        }

        public String toString() {
            return "Success(content=" + this.f90809a + ")";
        }
    }

    public /* synthetic */ AbstractC17752m(C15509j c15509j) {
        this();
    }

    public AbstractC17752m() {
    }
}
