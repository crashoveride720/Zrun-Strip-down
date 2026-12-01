package p288dl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: dl.t */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13166t {

    /* JADX INFO: renamed from: dl.t$a */
    public static final class a extends AbstractC13166t {

        /* JADX INFO: renamed from: a */
        public final String f74173a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(null);
            str.getClass();
            this.f74173a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C15526s.m79938b(this.f74173a, ((a) obj).f74173a);
        }

        public int hashCode() {
            return this.f74173a.hashCode();
        }

        public String toString() {
            return "TextRecognized(text=" + this.f74173a + ")";
        }
    }

    /* JADX INFO: renamed from: dl.t$b */
    public static final class b extends AbstractC13166t {

        /* JADX INFO: renamed from: a */
        public final String f74174a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(null);
            str.getClass();
            this.f74174a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C15526s.m79938b(this.f74174a, ((b) obj).f74174a);
        }

        public int hashCode() {
            return this.f74174a.hashCode();
        }

        public String toString() {
            return "TranslateError(message=" + this.f74174a + ")";
        }
    }

    /* JADX INFO: renamed from: dl.t$c */
    public static final class c extends AbstractC13166t {

        /* JADX INFO: renamed from: a */
        public final String f74175a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(null);
            str.getClass();
            this.f74175a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && C15526s.m79938b(this.f74175a, ((c) obj).f74175a);
        }

        public int hashCode() {
            return this.f74175a.hashCode();
        }

        public String toString() {
            return "TranslateSuccess(translatedText=" + this.f74175a + ")";
        }
    }

    public /* synthetic */ AbstractC13166t(C15509j c15509j) {
        this();
    }

    public AbstractC13166t() {
    }
}
