package p288dl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: dl.g */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13153g {

    /* JADX INFO: renamed from: dl.g$a */
    public static final class a extends AbstractC13153g {

        /* JADX INFO: renamed from: a */
        public final String f73959a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(null);
            str.getClass();
            this.f73959a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C15526s.m79938b(this.f73959a, ((a) obj).f73959a);
        }

        public int hashCode() {
            return this.f73959a.hashCode();
        }

        public String toString() {
            return "Error(msg=" + this.f73959a + ")";
        }
    }

    /* JADX INFO: renamed from: dl.g$b */
    public static final class b extends AbstractC13153g {

        /* JADX INFO: renamed from: a */
        public static final b f73960a = new b();

        public b() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return 225410281;
        }

        public String toString() {
            return "Finish";
        }
    }

    /* JADX INFO: renamed from: dl.g$c */
    public static final class c extends AbstractC13153g {

        /* JADX INFO: renamed from: a */
        public final int f73961a;

        public c(int i10) {
            super(null);
            this.f73961a = i10;
        }

        /* JADX INFO: renamed from: a */
        public final int m70653a() {
            return this.f73961a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && this.f73961a == ((c) obj).f73961a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f73961a);
        }

        public String toString() {
            return "Progress(p=" + this.f73961a + ")";
        }
    }

    /* JADX INFO: renamed from: dl.g$d */
    public static final class d extends AbstractC13153g {

        /* JADX INFO: renamed from: a */
        public static final d f73962a = new d();

        public d() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof d);
        }

        public int hashCode() {
            return -1936130416;
        }

        public String toString() {
            return "StartSendFile";
        }
    }

    /* JADX INFO: renamed from: dl.g$e */
    public static final class e extends AbstractC13153g {

        /* JADX INFO: renamed from: a */
        public static final e f73963a = new e();

        public e() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof e);
        }

        public int hashCode() {
            return -525809530;
        }

        public String toString() {
            return "Thinking";
        }
    }

    public /* synthetic */ AbstractC13153g(C15509j c15509j) {
        this();
    }

    public AbstractC13153g() {
    }
}
