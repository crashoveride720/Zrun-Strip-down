package p311el;

import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p739xn.C20232n;

/* JADX INFO: renamed from: el.n */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13409n {

    /* JADX INFO: renamed from: el.n$a */
    public static final class a extends AbstractC13409n {

        /* JADX INFO: renamed from: a */
        public final int f75315a;

        /* JADX INFO: renamed from: b */
        public final String f75316b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, String str) {
            super(null);
            str.getClass();
            this.f75315a = i10;
            this.f75316b = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m71946a() {
            return this.f75316b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f75315a == aVar.f75315a && C15526s.m79938b(this.f75316b, aVar.f75316b);
        }

        public int hashCode() {
            return (Integer.hashCode(this.f75315a) * 31) + this.f75316b.hashCode();
        }

        public String toString() {
            return "Error(code=" + this.f75315a + ", message=" + this.f75316b + ")";
        }
    }

    /* JADX INFO: renamed from: el.n$b */
    public static final class b extends AbstractC13409n {

        /* JADX INFO: renamed from: a */
        public final List<C20232n<String, String>> f75317a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<C20232n<String, String>> list) {
            super(null);
            list.getClass();
            this.f75317a = list;
        }

        /* JADX INFO: renamed from: a */
        public final List<C20232n<String, String>> m71947a() {
            return this.f75317a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C15526s.m79938b(this.f75317a, ((b) obj).f75317a);
        }

        public int hashCode() {
            return this.f75317a.hashCode();
        }

        public String toString() {
            return "Success(imagePaths=" + this.f75317a + ")";
        }
    }

    public /* synthetic */ AbstractC13409n(C15509j c15509j) {
        this();
    }

    public AbstractC13409n() {
    }
}
