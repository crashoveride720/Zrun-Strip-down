package p585ql;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: ql.p0 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC17759p0 {

    /* JADX INFO: renamed from: ql.p0$a */
    public static final class a extends AbstractC17759p0 {

        /* JADX INFO: renamed from: a */
        public final String f90845a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(null);
            str.getClass();
            this.f90845a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C15526s.m79938b(this.f90845a, ((a) obj).f90845a);
        }

        public int hashCode() {
            return this.f90845a.hashCode();
        }

        public String toString() {
            return "CheckFailed(errorMsg=" + this.f90845a + ")";
        }
    }

    /* JADX INFO: renamed from: ql.p0$b */
    public static final class b extends AbstractC17759p0 {

        /* JADX INFO: renamed from: a */
        public static final b f90846a = new b();

        public b() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: ql.p0$d */
    public static final class d extends AbstractC17759p0 {

        /* JADX INFO: renamed from: a */
        public static final d f90855a = new d();

        public d() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: ql.p0$e */
    public static final class e extends AbstractC17759p0 {

        /* JADX INFO: renamed from: a */
        public static final e f90856a = new e();

        public e() {
            super(null);
        }
    }

    public /* synthetic */ AbstractC17759p0(C15509j c15509j) {
        this();
    }

    public AbstractC17759p0() {
    }

    /* JADX INFO: renamed from: ql.p0$c */
    public static final class c extends AbstractC17759p0 {

        /* JADX INFO: renamed from: a */
        public final String f90847a;

        /* JADX INFO: renamed from: b */
        public final String f90848b;

        /* JADX INFO: renamed from: c */
        public final int f90849c;

        /* JADX INFO: renamed from: d */
        public final String f90850d;

        /* JADX INFO: renamed from: e */
        public final String f90851e;

        /* JADX INFO: renamed from: f */
        public final String f90852f;

        /* JADX INFO: renamed from: g */
        public final String f90853g;

        /* JADX INFO: renamed from: h */
        public final long f90854h;

        public /* synthetic */ c(String str, String str2, int i10, String str3, String str4, String str5, String str6, long j10, int i11, C15509j c15509j) {
            this(str, str2, (i11 & 4) != 0 ? 1 : i10, (i11 & 8) != 0 ? "OTA" : str3, (i11 & 16) != 0 ? "" : str4, (i11 & 32) != 0 ? "" : str5, (i11 & 64) != 0 ? "1" : str6, (i11 & 128) != 0 ? System.nanoTime() : j10);
        }

        /* JADX INFO: renamed from: a */
        public final String m86651a() {
            return this.f90851e;
        }

        /* JADX INFO: renamed from: b */
        public final String m86652b() {
            return this.f90847a;
        }

        /* JADX INFO: renamed from: c */
        public final int m86653c() {
            return this.f90849c;
        }

        /* JADX INFO: renamed from: d */
        public final String m86654d() {
            return this.f90850d;
        }

        /* JADX INFO: renamed from: e */
        public final String m86655e() {
            return this.f90852f;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return C15526s.m79938b(this.f90847a, cVar.f90847a) && C15526s.m79938b(this.f90848b, cVar.f90848b) && this.f90849c == cVar.f90849c && C15526s.m79938b(this.f90850d, cVar.f90850d) && C15526s.m79938b(this.f90851e, cVar.f90851e) && C15526s.m79938b(this.f90852f, cVar.f90852f) && C15526s.m79938b(this.f90853g, cVar.f90853g) && this.f90854h == cVar.f90854h;
        }

        /* JADX INFO: renamed from: f */
        public final String m86656f() {
            return this.f90853g;
        }

        /* JADX INFO: renamed from: g */
        public final String m86657g() {
            return this.f90848b;
        }

        public int hashCode() {
            return (((((((((((((this.f90847a.hashCode() * 31) + this.f90848b.hashCode()) * 31) + Integer.hashCode(this.f90849c)) * 31) + this.f90850d.hashCode()) * 31) + this.f90851e.hashCode()) * 31) + this.f90852f.hashCode()) * 31) + this.f90853g.hashCode()) * 31) + Long.hashCode(this.f90854h);
        }

        public String toString() {
            return "HasNewVersion(downloadUrl=" + this.f90847a + ", versionInfo=" + this.f90848b + ", homePopStyle=" + this.f90849c + ", otaType=" + this.f90850d + ", deviceMac=" + this.f90851e + ", upgradeContent=" + this.f90852f + ", upgradeTitle=" + this.f90853g + ", popupNonce=" + this.f90854h + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, String str2, int i10, String str3, String str4, String str5, String str6, long j10) {
            super(null);
            str.getClass();
            str2.getClass();
            str3.getClass();
            str4.getClass();
            str5.getClass();
            str6.getClass();
            this.f90847a = str;
            this.f90848b = str2;
            this.f90849c = i10;
            this.f90850d = str3;
            this.f90851e = str4;
            this.f90852f = str5;
            this.f90853g = str6;
            this.f90854h = j10;
        }
    }
}
