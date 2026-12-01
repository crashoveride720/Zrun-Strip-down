package p311el;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: el.o */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13410o {

    /* JADX INFO: renamed from: el.o$a */
    public static final class a extends AbstractC13410o {

        /* JADX INFO: renamed from: a */
        public final int f75318a;

        /* JADX INFO: renamed from: b */
        public final String f75319b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, String str) {
            super(null);
            str.getClass();
            this.f75318a = i10;
            this.f75319b = str;
        }

        /* JADX INFO: renamed from: a */
        public final int m71948a() {
            return this.f75318a;
        }

        /* JADX INFO: renamed from: b */
        public final String m71949b() {
            return this.f75319b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f75318a == aVar.f75318a && C15526s.m79938b(this.f75319b, aVar.f75319b);
        }

        public int hashCode() {
            return (Integer.hashCode(this.f75318a) * 31) + this.f75319b.hashCode();
        }

        public String toString() {
            return "Error(code=" + this.f75318a + ", message=" + this.f75319b + ")";
        }
    }

    /* JADX INFO: renamed from: el.o$b */
    public static final class b extends AbstractC13410o {

        /* JADX INFO: renamed from: a */
        public final String f75320a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(null);
            str.getClass();
            this.f75320a = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m71950a() {
            return this.f75320a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C15526s.m79938b(this.f75320a, ((b) obj).f75320a);
        }

        public int hashCode() {
            return this.f75320a.hashCode();
        }

        public String toString() {
            return "Success(translatedText=" + this.f75320a + ")";
        }
    }

    public /* synthetic */ AbstractC13410o(C15509j c15509j) {
        this();
    }

    public AbstractC13410o() {
    }
}
