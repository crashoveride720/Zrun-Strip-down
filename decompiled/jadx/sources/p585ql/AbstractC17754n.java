package p585ql;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: ql.n */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC17754n {

    /* JADX INFO: renamed from: ql.n$a */
    public static final class a extends AbstractC17754n {

        /* JADX INFO: renamed from: a */
        public final String f90810a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(null);
            str.getClass();
            this.f90810a = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m86615a() {
            return this.f90810a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C15526s.m79938b(this.f90810a, ((a) obj).f90810a);
        }

        public int hashCode() {
            return this.f90810a.hashCode();
        }

        public String toString() {
            return "Error(message=" + this.f90810a + ")";
        }
    }

    /* JADX INFO: renamed from: ql.n$b */
    public static final class b extends AbstractC17754n {

        /* JADX INFO: renamed from: a */
        public static final b f90811a = new b();

        public b() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return -89801187;
        }

        public String toString() {
            return "ListeningStarted";
        }
    }

    /* JADX INFO: renamed from: ql.n$c */
    public static final class c extends AbstractC17754n {

        /* JADX INFO: renamed from: a */
        public static final c f90812a = new c();

        public c() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return 1446293124;
        }

        public String toString() {
            return "PlaybackFinished";
        }
    }

    /* JADX INFO: renamed from: ql.n$d */
    public static final class d extends AbstractC17754n {

        /* JADX INFO: renamed from: a */
        public final String f90813a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(null);
            str.getClass();
            this.f90813a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && C15526s.m79938b(this.f90813a, ((d) obj).f90813a);
        }

        public int hashCode() {
            return this.f90813a.hashCode();
        }

        public String toString() {
            return "RecognizedFinal(text=" + this.f90813a + ")";
        }
    }

    /* JADX INFO: renamed from: ql.n$e */
    public static final class e extends AbstractC17754n {

        /* JADX INFO: renamed from: a */
        public final String f90814a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(null);
            str.getClass();
            this.f90814a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && C15526s.m79938b(this.f90814a, ((e) obj).f90814a);
        }

        public int hashCode() {
            return this.f90814a.hashCode();
        }

        public String toString() {
            return "RecognizingPartial(text=" + this.f90814a + ")";
        }
    }

    /* JADX INFO: renamed from: ql.n$f */
    public static final class f extends AbstractC17754n {

        /* JADX INFO: renamed from: a */
        public static final f f90815a = new f();

        public f() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof f);
        }

        public int hashCode() {
            return -2062988098;
        }

        public String toString() {
            return "Synthesizing";
        }
    }

    public /* synthetic */ AbstractC17754n(C15509j c15509j) {
        this();
    }

    public AbstractC17754n() {
    }
}
