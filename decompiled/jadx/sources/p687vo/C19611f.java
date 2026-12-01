package p687vo;

import com.baidu.p055ar.util.SystemInfoUtil;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: vo.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C19611f {

    /* JADX INFO: renamed from: d */
    public static final b f98146d = new b(null);

    /* JADX INFO: renamed from: e */
    public static final C19611f f98147e;

    /* JADX INFO: renamed from: f */
    public static final C19611f f98148f;

    /* JADX INFO: renamed from: a */
    public final boolean f98149a;

    /* JADX INFO: renamed from: b */
    public final a f98150b;

    /* JADX INFO: renamed from: c */
    public final c f98151c;

    static {
        a.C21785a c21785a = a.f98152j;
        a aVarM93853a = c21785a.m93853a();
        c.a aVar = c.f98163h;
        f98147e = new C19611f(false, aVarM93853a, aVar.m93861a());
        f98148f = new C19611f(true, c21785a.m93853a(), aVar.m93861a());
    }

    public C19611f(boolean z10, a aVar, c cVar) {
        aVar.getClass();
        cVar.getClass();
        this.f98149a = z10;
        this.f98150b = aVar;
        this.f98151c = cVar;
    }

    /* JADX INFO: renamed from: b */
    public final c m93850b() {
        return this.f98151c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("HexFormat(\n    upperCase = ");
        sb2.append(this.f98149a);
        sb2.append(",\n    bytes = BytesHexFormat(\n");
        this.f98150b.m93852b(sb2, "        ").append('\n');
        sb2.append("    ),");
        sb2.append('\n');
        sb2.append("    number = NumberHexFormat(");
        sb2.append('\n');
        this.f98151c.m93856b(sb2, "        ").append('\n');
        sb2.append("    )");
        sb2.append('\n');
        sb2.append(")");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: vo.f$a */
    public static final class a {

        /* JADX INFO: renamed from: j */
        public static final C21785a f98152j = new C21785a(null);

        /* JADX INFO: renamed from: k */
        public static final a f98153k = new a(Integer.MAX_VALUE, Integer.MAX_VALUE, "  ", "", "", "");

        /* JADX INFO: renamed from: a */
        public final int f98154a;

        /* JADX INFO: renamed from: b */
        public final int f98155b;

        /* JADX INFO: renamed from: c */
        public final String f98156c;

        /* JADX INFO: renamed from: d */
        public final String f98157d;

        /* JADX INFO: renamed from: e */
        public final String f98158e;

        /* JADX INFO: renamed from: f */
        public final String f98159f;

        /* JADX INFO: renamed from: g */
        public final boolean f98160g;

        /* JADX INFO: renamed from: h */
        public final boolean f98161h;

        /* JADX INFO: renamed from: i */
        public final boolean f98162i;

        public a(int i10, int i11, String str, String str2, String str3, String str4) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            str4.getClass();
            this.f98154a = i10;
            this.f98155b = i11;
            this.f98156c = str;
            this.f98157d = str2;
            this.f98158e = str3;
            this.f98159f = str4;
            this.f98160g = i10 == Integer.MAX_VALUE && i11 == Integer.MAX_VALUE;
            this.f98161h = str3.length() == 0 && str4.length() == 0 && str2.length() <= 1;
            this.f98162i = C19613g.m93863b(str) || C19613g.m93863b(str2) || C19613g.m93863b(str3) || C19613g.m93863b(str4);
        }

        /* JADX INFO: renamed from: b */
        public final StringBuilder m93852b(StringBuilder sb2, String str) {
            sb2.getClass();
            str.getClass();
            sb2.append(str);
            sb2.append("bytesPerLine = ");
            sb2.append(this.f98154a);
            sb2.append(SystemInfoUtil.COMMA);
            sb2.append('\n');
            sb2.append(str);
            sb2.append("bytesPerGroup = ");
            sb2.append(this.f98155b);
            sb2.append(SystemInfoUtil.COMMA);
            sb2.append('\n');
            sb2.append(str);
            sb2.append("groupSeparator = \"");
            sb2.append(this.f98156c);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("byteSeparator = \"");
            sb2.append(this.f98157d);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("bytePrefix = \"");
            sb2.append(this.f98158e);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("byteSuffix = \"");
            sb2.append(this.f98159f);
            sb2.append("\"");
            return sb2;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("BytesHexFormat(\n");
            m93852b(sb2, "    ").append('\n');
            sb2.append(")");
            return sb2.toString();
        }

        /* JADX INFO: renamed from: vo.f$a$a, reason: collision with other inner class name */
        public static final class C21785a {
            public /* synthetic */ C21785a(C15509j c15509j) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final a m93853a() {
                return a.f98153k;
            }

            public C21785a() {
            }
        }
    }

    /* JADX INFO: renamed from: vo.f$c */
    public static final class c {

        /* JADX INFO: renamed from: h */
        public static final a f98163h = new a(null);

        /* JADX INFO: renamed from: i */
        public static final c f98164i = new c("", "", false, 1);

        /* JADX INFO: renamed from: a */
        public final String f98165a;

        /* JADX INFO: renamed from: b */
        public final String f98166b;

        /* JADX INFO: renamed from: c */
        public final boolean f98167c;

        /* JADX INFO: renamed from: d */
        public final int f98168d;

        /* JADX INFO: renamed from: e */
        public final boolean f98169e;

        /* JADX INFO: renamed from: f */
        public final boolean f98170f;

        /* JADX INFO: renamed from: g */
        public final boolean f98171g;

        public c(String str, String str2, boolean z10, int i10) {
            str.getClass();
            str2.getClass();
            this.f98165a = str;
            this.f98166b = str2;
            this.f98167c = z10;
            this.f98168d = i10;
            boolean z11 = str.length() == 0 && str2.length() == 0;
            this.f98169e = z11;
            this.f98170f = z11 && i10 == 1;
            this.f98171g = C19613g.m93863b(str) || C19613g.m93863b(str2);
        }

        /* JADX INFO: renamed from: b */
        public final StringBuilder m93856b(StringBuilder sb2, String str) {
            sb2.getClass();
            str.getClass();
            sb2.append(str);
            sb2.append("prefix = \"");
            sb2.append(this.f98165a);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("suffix = \"");
            sb2.append(this.f98166b);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("removeLeadingZeros = ");
            sb2.append(this.f98167c);
            sb2.append(',');
            sb2.append('\n');
            sb2.append(str);
            sb2.append("minLength = ");
            sb2.append(this.f98168d);
            return sb2;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m93857c() {
            return this.f98171g;
        }

        /* JADX INFO: renamed from: d */
        public final String m93858d() {
            return this.f98165a;
        }

        /* JADX INFO: renamed from: e */
        public final String m93859e() {
            return this.f98166b;
        }

        /* JADX INFO: renamed from: f */
        public final boolean m93860f() {
            return this.f98169e;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("NumberHexFormat(\n");
            m93856b(sb2, "    ").append('\n');
            sb2.append(")");
            return sb2.toString();
        }

        /* JADX INFO: renamed from: vo.f$c$a */
        public static final class a {
            public /* synthetic */ a(C15509j c15509j) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final c m93861a() {
                return c.f98164i;
            }

            public a() {
            }
        }
    }

    /* JADX INFO: renamed from: vo.f$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C19611f m93854a() {
            return C19611f.f98147e;
        }

        public b() {
        }
    }
}
