package p288dl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: dl.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13147a {

    /* JADX INFO: renamed from: dl.a$a */
    public static final class a extends AbstractC13147a {

        /* JADX INFO: renamed from: a */
        public final String f73846a;

        /* JADX INFO: renamed from: b */
        public final String f73847b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2) {
            super(null);
            str.getClass();
            this.f73846a = str;
            this.f73847b = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C15526s.m79938b(this.f73846a, aVar.f73846a) && C15526s.m79938b(this.f73847b, aVar.f73847b);
        }

        public int hashCode() {
            int iHashCode = this.f73846a.hashCode() * 31;
            String str = this.f73847b;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "AnswerCompleted(text=" + this.f73846a + ", chatId=" + this.f73847b + ")";
        }
    }

    /* JADX INFO: renamed from: dl.a$b */
    public static final class b extends AbstractC13147a {

        /* JADX INFO: renamed from: a */
        public final String f73848a;

        /* JADX INFO: renamed from: b */
        public final String f73849b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2) {
            super(null);
            str.getClass();
            this.f73848a = str;
            this.f73849b = str2;
        }

        /* JADX INFO: renamed from: a */
        public final String m70587a() {
            return this.f73848a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C15526s.m79938b(this.f73848a, bVar.f73848a) && C15526s.m79938b(this.f73849b, bVar.f73849b);
        }

        public int hashCode() {
            int iHashCode = this.f73848a.hashCode() * 31;
            String str = this.f73849b;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "AnswerStreaming(text=" + this.f73848a + ", chatId=" + this.f73849b + ")";
        }
    }

    /* JADX INFO: renamed from: dl.a$c */
    public static final class c extends AbstractC13147a {

        /* JADX INFO: renamed from: a */
        public final String f73850a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(null);
            str.getClass();
            this.f73850a = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m70588a() {
            return this.f73850a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && C15526s.m79938b(this.f73850a, ((c) obj).f73850a);
        }

        public int hashCode() {
            return this.f73850a.hashCode();
        }

        public String toString() {
            return "Error(message=" + this.f73850a + ")";
        }
    }

    /* JADX INFO: renamed from: dl.a$d */
    public static final class d extends AbstractC13147a {

        /* JADX INFO: renamed from: a */
        public static final d f73851a = new d();

        public d() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof d);
        }

        public int hashCode() {
            return -2003677483;
        }

        public String toString() {
            return "Idle";
        }
    }

    /* JADX INFO: renamed from: dl.a$e */
    public static final class e extends AbstractC13147a {

        /* JADX INFO: renamed from: a */
        public static final e f73852a = new e();

        public e() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof e);
        }

        public int hashCode() {
            return -772975417;
        }

        public String toString() {
            return "ListeningStarted";
        }
    }

    /* JADX INFO: renamed from: dl.a$f */
    public static final class f extends AbstractC13147a {

        /* JADX INFO: renamed from: a */
        public static final f f73853a = new f();

        public f() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof f);
        }

        public int hashCode() {
            return 763118894;
        }

        public String toString() {
            return "PlaybackFinished";
        }
    }

    /* JADX INFO: renamed from: dl.a$g */
    public static final class g extends AbstractC13147a {

        /* JADX INFO: renamed from: a */
        public static final g f73854a = new g();

        public g() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof g);
        }

        public int hashCode() {
            return 2036716941;
        }

        public String toString() {
            return "Playing";
        }
    }

    /* JADX INFO: renamed from: dl.a$h */
    public static final class h extends AbstractC13147a {

        /* JADX INFO: renamed from: a */
        public final String f73855a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str) {
            super(null);
            str.getClass();
            this.f73855a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof h) && C15526s.m79938b(this.f73855a, ((h) obj).f73855a);
        }

        public int hashCode() {
            return this.f73855a.hashCode();
        }

        public String toString() {
            return "RecognizedFinal(text=" + this.f73855a + ")";
        }
    }

    /* JADX INFO: renamed from: dl.a$i */
    public static final class i extends AbstractC13147a {

        /* JADX INFO: renamed from: a */
        public final String f73856a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str) {
            super(null);
            str.getClass();
            this.f73856a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof i) && C15526s.m79938b(this.f73856a, ((i) obj).f73856a);
        }

        public int hashCode() {
            return this.f73856a.hashCode();
        }

        public String toString() {
            return "RecognizingPartial(text=" + this.f73856a + ")";
        }
    }

    /* JADX INFO: renamed from: dl.a$j */
    public static final class j extends AbstractC13147a {

        /* JADX INFO: renamed from: a */
        public static final j f73857a = new j();

        public j() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof j);
        }

        public int hashCode() {
            return 103467112;
        }

        public String toString() {
            return "Synthesizing";
        }
    }

    /* JADX INFO: renamed from: dl.a$k */
    public static final class k extends AbstractC13147a {

        /* JADX INFO: renamed from: a */
        public static final k f73858a = new k();

        public k() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof k);
        }

        public int hashCode() {
            return -1941095375;
        }

        public String toString() {
            return "Thinking";
        }
    }

    public /* synthetic */ AbstractC13147a(C15509j c15509j) {
        this();
    }

    public AbstractC13147a() {
    }
}
