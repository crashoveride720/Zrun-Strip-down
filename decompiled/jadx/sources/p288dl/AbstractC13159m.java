package p288dl;

import java.util.Arrays;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: dl.m */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13159m {

    /* JADX INFO: renamed from: dl.m$a */
    public static final class a extends AbstractC13159m {

        /* JADX INFO: renamed from: a */
        public final byte[] f74077a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.f74077a = bArr;
        }

        /* JADX INFO: renamed from: a */
        public final byte[] m70701a() {
            return this.f74077a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C15526s.m79938b(this.f74077a, ((a) obj).f74077a);
        }

        public int hashCode() {
            return Arrays.hashCode(this.f74077a);
        }

        public String toString() {
            return "AudioDataReady(audioData=" + Arrays.toString(this.f74077a) + ")";
        }
    }

    /* JADX INFO: renamed from: dl.m$b */
    public static final class b extends AbstractC13159m {

        /* JADX INFO: renamed from: a */
        public final String f74078a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(null);
            str.getClass();
            this.f74078a = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m70702a() {
            return this.f74078a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C15526s.m79938b(this.f74078a, ((b) obj).f74078a);
        }

        public int hashCode() {
            return this.f74078a.hashCode();
        }

        public String toString() {
            return "Error(message=" + this.f74078a + ")";
        }
    }

    /* JADX INFO: renamed from: dl.m$c */
    public static final class c extends AbstractC13159m {

        /* JADX INFO: renamed from: a */
        public static final c f74079a = new c();

        public c() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return -1767521633;
        }

        public String toString() {
            return "PlaybackCompleted";
        }
    }

    /* JADX INFO: renamed from: dl.m$d */
    public static final class d extends AbstractC13159m {

        /* JADX INFO: renamed from: a */
        public static final d f74080a = new d();

        public d() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof d);
        }

        public int hashCode() {
            return -1495330347;
        }

        public String toString() {
            return "PlaybackStarted";
        }
    }

    /* JADX INFO: renamed from: dl.m$e */
    public static final class e extends AbstractC13159m {

        /* JADX INFO: renamed from: a */
        public static final e f74081a = new e();

        public e() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof e);
        }

        public int hashCode() {
            return 959689584;
        }

        public String toString() {
            return "Started";
        }
    }

    /* JADX INFO: renamed from: dl.m$f */
    public static final class f extends AbstractC13159m {

        /* JADX INFO: renamed from: a */
        public static final f f74082a = new f();

        public f() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof f);
        }

        public int hashCode() {
            return 972555452;
        }

        public String toString() {
            return "Stopped";
        }
    }

    /* JADX INFO: renamed from: dl.m$g */
    public static final class g extends AbstractC13159m {

        /* JADX INFO: renamed from: a */
        public final String f74083a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str) {
            super(null);
            str.getClass();
            this.f74083a = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m70703a() {
            return this.f74083a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof g) && C15526s.m79938b(this.f74083a, ((g) obj).f74083a);
        }

        public int hashCode() {
            return this.f74083a.hashCode();
        }

        public String toString() {
            return "SynthesisStarted(text=" + this.f74083a + ")";
        }
    }

    /* JADX INFO: renamed from: dl.m$h */
    public static final class h extends AbstractC13159m {

        /* JADX INFO: renamed from: a */
        public final String f74084a;

        /* JADX INFO: renamed from: b */
        public final String f74085b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, String str2) {
            super(null);
            str.getClass();
            this.f74084a = str;
            this.f74085b = str2;
        }

        /* JADX INFO: renamed from: a */
        public final String m70704a() {
            return this.f74084a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return C15526s.m79938b(this.f74084a, hVar.f74084a) && C15526s.m79938b(this.f74085b, hVar.f74085b);
        }

        public int hashCode() {
            int iHashCode = this.f74084a.hashCode() * 31;
            String str = this.f74085b;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "TranscribedSentence(text=" + this.f74084a + ", sid=" + this.f74085b + ")";
        }
    }

    /* JADX INFO: renamed from: dl.m$i */
    public static final class i extends AbstractC13159m {

        /* JADX INFO: renamed from: a */
        public final String f74086a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str) {
            super(null);
            str.getClass();
            this.f74086a = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m70705a() {
            return this.f74086a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof i) && C15526s.m79938b(this.f74086a, ((i) obj).f74086a);
        }

        public int hashCode() {
            return this.f74086a.hashCode();
        }

        public String toString() {
            return "TranscribingPartial(text=" + this.f74086a + ")";
        }
    }

    /* JADX INFO: renamed from: dl.m$j */
    public static final class j extends AbstractC13159m {

        /* JADX INFO: renamed from: a */
        public final String f74087a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str) {
            super(null);
            str.getClass();
            this.f74087a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof j) && C15526s.m79938b(this.f74087a, ((j) obj).f74087a);
        }

        public int hashCode() {
            return this.f74087a.hashCode();
        }

        public String toString() {
            return "TranslationCompleted(translatedText=" + this.f74087a + ")";
        }
    }

    /* JADX INFO: renamed from: dl.m$k */
    public static final class k extends AbstractC13159m {

        /* JADX INFO: renamed from: a */
        public final String f74088a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str) {
            super(null);
            str.getClass();
            this.f74088a = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m70706a() {
            return this.f74088a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof k) && C15526s.m79938b(this.f74088a, ((k) obj).f74088a);
        }

        public int hashCode() {
            return this.f74088a.hashCode();
        }

        public String toString() {
            return "TranslationStarted(sourceText=" + this.f74088a + ")";
        }
    }

    public /* synthetic */ AbstractC13159m(C15509j c15509j) {
        this();
    }

    public AbstractC13159m() {
    }
}
