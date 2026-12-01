package p016an;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: an.d */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC0359d {

    /* JADX INFO: renamed from: an.d$b */
    public static final class b extends AbstractC0359d {

        /* JADX INFO: renamed from: a */
        public static final b f1174a = new b();

        public b() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return -1976795984;
        }

        public String toString() {
            return "DisConnected";
        }
    }

    /* JADX INFO: renamed from: an.d$c */
    public static final class c extends AbstractC0359d {

        /* JADX INFO: renamed from: a */
        public final String f1175a;

        /* JADX INFO: renamed from: b */
        public final String f1176b;

        /* JADX INFO: renamed from: c */
        public final String f1177c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, String str2, String str3) {
            super(null);
            str.getClass();
            str2.getClass();
            str3.getClass();
            this.f1175a = str;
            this.f1176b = str2;
            this.f1177c = str3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return C15526s.m79938b(this.f1175a, cVar.f1175a) && C15526s.m79938b(this.f1176b, cVar.f1176b) && C15526s.m79938b(this.f1177c, cVar.f1177c);
        }

        public int hashCode() {
            return (((this.f1175a.hashCode() * 31) + this.f1176b.hashCode()) * 31) + this.f1177c.hashCode();
        }

        public String toString() {
            return "NotBound(deviceName=" + this.f1175a + ", deviceMac=" + this.f1176b + ", firmwareVersion=" + this.f1177c + ")";
        }
    }

    public /* synthetic */ AbstractC0359d(C15509j c15509j) {
        this();
    }

    public AbstractC0359d() {
    }

    /* JADX INFO: renamed from: an.d$a */
    public static final class a extends AbstractC0359d {

        /* JADX INFO: renamed from: a */
        public final String f1169a;

        /* JADX INFO: renamed from: b */
        public final String f1170b;

        /* JADX INFO: renamed from: c */
        public final String f1171c;

        /* JADX INFO: renamed from: d */
        public final boolean f1172d;

        /* JADX INFO: renamed from: e */
        public final boolean f1173e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, String str3, boolean z10, boolean z11) {
            super(null);
            str.getClass();
            str2.getClass();
            str3.getClass();
            this.f1169a = str;
            this.f1170b = str2;
            this.f1171c = str3;
            this.f1172d = z10;
            this.f1173e = z11;
        }

        /* JADX INFO: renamed from: a */
        public final String m1285a() {
            return this.f1170b;
        }

        /* JADX INFO: renamed from: b */
        public final String m1286b() {
            return this.f1169a;
        }

        /* JADX INFO: renamed from: c */
        public final String m1287c() {
            return this.f1171c;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m1288d() {
            return this.f1172d;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m1289e() {
            return this.f1173e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C15526s.m79938b(this.f1169a, aVar.f1169a) && C15526s.m79938b(this.f1170b, aVar.f1170b) && C15526s.m79938b(this.f1171c, aVar.f1171c) && this.f1172d == aVar.f1172d && this.f1173e == aVar.f1173e;
        }

        public int hashCode() {
            return (((((((this.f1169a.hashCode() * 31) + this.f1170b.hashCode()) * 31) + this.f1171c.hashCode()) * 31) + Boolean.hashCode(this.f1172d)) * 31) + Boolean.hashCode(this.f1173e);
        }

        public String toString() {
            return "Bound(deviceName=" + this.f1169a + ", deviceMac=" + this.f1170b + ", firmwareVersion=" + this.f1171c + ", isConnected=" + this.f1172d + ", isConnecting=" + this.f1173e + ")";
        }

        public /* synthetic */ a(String str, String str2, String str3, boolean z10, boolean z11, int i10, C15509j c15509j) {
            this(str, str2, str3, z10, (i10 & 16) != 0 ? false : z11);
        }
    }
}
