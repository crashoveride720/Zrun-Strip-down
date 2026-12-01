package p585ql;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: ql.l1 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC17751l1 {

    /* JADX INFO: renamed from: ql.l1$a */
    public static final class a extends AbstractC17751l1 {

        /* JADX INFO: renamed from: a */
        public final String f90800a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(null);
            str.getClass();
            this.f90800a = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m86611a() {
            return this.f90800a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C15526s.m79938b(this.f90800a, ((a) obj).f90800a);
        }

        public int hashCode() {
            return this.f90800a.hashCode();
        }

        public String toString() {
            return "Error(message=" + this.f90800a + ")";
        }
    }

    /* JADX INFO: renamed from: ql.l1$b */
    public static final class b extends AbstractC17751l1 {

        /* JADX INFO: renamed from: a */
        public static final b f90801a = new b();

        public b() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return 1894641499;
        }

        public String toString() {
            return "ListeningStarted";
        }
    }

    /* JADX INFO: renamed from: ql.l1$c */
    public static final class c extends AbstractC17751l1 {

        /* JADX INFO: renamed from: a */
        public static final c f90802a = new c();

        public c() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return -864231486;
        }

        public String toString() {
            return "PlaybackFinished";
        }
    }

    /* JADX INFO: renamed from: ql.l1$d */
    public static final class d extends AbstractC17751l1 {

        /* JADX INFO: renamed from: a */
        public final String f90803a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(null);
            str.getClass();
            this.f90803a = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m86612a() {
            return this.f90803a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && C15526s.m79938b(this.f90803a, ((d) obj).f90803a);
        }

        public int hashCode() {
            return this.f90803a.hashCode();
        }

        public String toString() {
            return "RecognizedFinal(text=" + this.f90803a + ")";
        }
    }

    /* JADX INFO: renamed from: ql.l1$e */
    public static final class e extends AbstractC17751l1 {

        /* JADX INFO: renamed from: a */
        public final String f90804a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(null);
            str.getClass();
            this.f90804a = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m86613a() {
            return this.f90804a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && C15526s.m79938b(this.f90804a, ((e) obj).f90804a);
        }

        public int hashCode() {
            return this.f90804a.hashCode();
        }

        public String toString() {
            return "RecognizingPartial(text=" + this.f90804a + ")";
        }
    }

    /* JADX INFO: renamed from: ql.l1$f */
    public static final class f extends AbstractC17751l1 {

        /* JADX INFO: renamed from: a */
        public static final f f90805a = new f();

        public f() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof f);
        }

        public int hashCode() {
            return 724028668;
        }

        public String toString() {
            return "Synthesizing";
        }
    }

    public /* synthetic */ AbstractC17751l1(C15509j c15509j) {
        this();
    }

    public AbstractC17751l1() {
    }
}
