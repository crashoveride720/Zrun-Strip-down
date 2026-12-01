package p311el;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: el.i */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13404i {

    /* JADX INFO: renamed from: el.i$a */
    public static final class a extends AbstractC13404i {

        /* JADX INFO: renamed from: a */
        public final int f75312a;

        /* JADX INFO: renamed from: b */
        public final String f75313b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, String str) {
            super(null);
            str.getClass();
            this.f75312a = i10;
            this.f75313b = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m71941a() {
            return this.f75313b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f75312a == aVar.f75312a && C15526s.m79938b(this.f75313b, aVar.f75313b);
        }

        public int hashCode() {
            return (Integer.hashCode(this.f75312a) * 31) + this.f75313b.hashCode();
        }

        public String toString() {
            return "Error(code=" + this.f75312a + ", message=" + this.f75313b + ")";
        }
    }

    /* JADX INFO: renamed from: el.i$b */
    public static final class b extends AbstractC13404i {

        /* JADX INFO: renamed from: a */
        public final String f75314a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(null);
            str.getClass();
            this.f75314a = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m71942a() {
            return this.f75314a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C15526s.m79938b(this.f75314a, ((b) obj).f75314a);
        }

        public int hashCode() {
            return this.f75314a.hashCode();
        }

        public String toString() {
            return "Success(answer=" + this.f75314a + ")";
        }
    }

    public /* synthetic */ AbstractC13404i(C15509j c15509j) {
        this();
    }

    public AbstractC13404i() {
    }
}
