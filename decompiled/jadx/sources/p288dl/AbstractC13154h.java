package p288dl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: dl.h */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13154h {

    /* JADX INFO: renamed from: dl.h$a */
    public static final class a extends AbstractC13154h {

        /* JADX INFO: renamed from: a */
        public final String f73964a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(null);
            str.getClass();
            this.f73964a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C15526s.m79938b(this.f73964a, ((a) obj).f73964a);
        }

        public int hashCode() {
            return this.f73964a.hashCode();
        }

        public String toString() {
            return "FullImageReady(filePath=" + this.f73964a + ")";
        }
    }

    /* JADX INFO: renamed from: dl.h$b */
    public static final class b extends AbstractC13154h {

        /* JADX INFO: renamed from: a */
        public final int f73965a;

        /* JADX INFO: renamed from: b */
        public final String f73966b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10, String str) {
            super(null);
            str.getClass();
            this.f73965a = i10;
            this.f73966b = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m70654a() {
            return this.f73966b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f73965a == bVar.f73965a && C15526s.m79938b(this.f73966b, bVar.f73966b);
        }

        public int hashCode() {
            return (Integer.hashCode(this.f73965a) * 31) + this.f73966b.hashCode();
        }

        public String toString() {
            return "GenerateError(code=" + this.f73965a + ", message=" + this.f73966b + ")";
        }
    }

    /* JADX INFO: renamed from: dl.h$c */
    public static final class c extends AbstractC13154h {

        /* JADX INFO: renamed from: a */
        public final String f73967a;

        /* JADX INFO: renamed from: b */
        public final String f73968b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, String str2) {
            super(null);
            str.getClass();
            str2.getClass();
            this.f73967a = str;
            this.f73968b = str2;
        }

        /* JADX INFO: renamed from: a */
        public final String m70655a() {
            return this.f73967a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return C15526s.m79938b(this.f73967a, cVar.f73967a) && C15526s.m79938b(this.f73968b, cVar.f73968b);
        }

        public int hashCode() {
            return (this.f73967a.hashCode() * 31) + this.f73968b.hashCode();
        }

        public String toString() {
            return "GenerateSuccess(filePath=" + this.f73967a + ", sid=" + this.f73968b + ")";
        }
    }

    /* JADX INFO: renamed from: dl.h$d */
    public static final class d extends AbstractC13154h {

        /* JADX INFO: renamed from: a */
        public static final d f73969a = new d();

        public d() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof d);
        }

        public int hashCode() {
            return 1101529132;
        }

        public String toString() {
            return "Generating";
        }
    }

    /* JADX INFO: renamed from: dl.h$e */
    public static final class e extends AbstractC13154h {

        /* JADX INFO: renamed from: a */
        public static final e f73970a = new e();

        public e() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof e);
        }

        public int hashCode() {
            return -287765874;
        }

        public String toString() {
            return "Idle";
        }
    }

    /* JADX INFO: renamed from: dl.h$f */
    public static final class f extends AbstractC13154h {

        /* JADX INFO: renamed from: a */
        public static final f f73971a = new f();

        public f() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof f);
        }

        public int hashCode() {
            return 295912192;
        }

        public String toString() {
            return "ListeningStarted";
        }
    }

    /* JADX INFO: renamed from: dl.h$g */
    public static final class g extends AbstractC13154h {

        /* JADX INFO: renamed from: a */
        public final String f73972a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str) {
            super(null);
            str.getClass();
            this.f73972a = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m70656a() {
            return this.f73972a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof g) && C15526s.m79938b(this.f73972a, ((g) obj).f73972a);
        }

        public int hashCode() {
            return this.f73972a.hashCode();
        }

        public String toString() {
            return "RecognizedFinal(text=" + this.f73972a + ")";
        }
    }

    /* JADX INFO: renamed from: dl.h$h */
    public static final class h extends AbstractC13154h {

        /* JADX INFO: renamed from: a */
        public static final h f73973a = new h();

        public h() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof h);
        }

        public int hashCode() {
            return 107466139;
        }

        public String toString() {
            return "SendComplete";
        }
    }

    /* JADX INFO: renamed from: dl.h$i */
    public static final class i extends AbstractC13154h {

        /* JADX INFO: renamed from: a */
        public final String f73974a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str) {
            super(null);
            str.getClass();
            this.f73974a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof i) && C15526s.m79938b(this.f73974a, ((i) obj).f73974a);
        }

        public int hashCode() {
            return this.f73974a.hashCode();
        }

        public String toString() {
            return "SendError(message=" + this.f73974a + ")";
        }
    }

    /* JADX INFO: renamed from: dl.h$j */
    public static final class j extends AbstractC13154h {

        /* JADX INFO: renamed from: a */
        public final int f73975a;

        public j(int i10) {
            super(null);
            this.f73975a = i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof j) && this.f73975a == ((j) obj).f73975a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f73975a);
        }

        public String toString() {
            return "SendProgress(progress=" + this.f73975a + ")";
        }
    }

    /* JADX INFO: renamed from: dl.h$k */
    public static final class k extends AbstractC13154h {

        /* JADX INFO: renamed from: a */
        public static final k f73976a = new k();

        public k() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof k);
        }

        public int hashCode() {
            return 318395200;
        }

        public String toString() {
            return "SendStart";
        }
    }

    /* JADX INFO: renamed from: dl.h$l */
    public static final class l extends AbstractC13154h {

        /* JADX INFO: renamed from: a */
        public final String f73977a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str) {
            super(null);
            str.getClass();
            this.f73977a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof l) && C15526s.m79938b(this.f73977a, ((l) obj).f73977a);
        }

        public int hashCode() {
            return this.f73977a.hashCode();
        }

        public String toString() {
            return "ThumbnailReady(filePath=" + this.f73977a + ")";
        }
    }

    public /* synthetic */ AbstractC13154h(C15509j c15509j) {
        this();
    }

    public AbstractC13154h() {
    }
}
