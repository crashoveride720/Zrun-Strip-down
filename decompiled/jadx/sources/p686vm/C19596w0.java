package p686vm;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: vm.w0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C19596w0 {

    /* JADX INFO: renamed from: a */
    public final String f98111a;

    /* JADX INFO: renamed from: b */
    public final String f98112b;

    /* JADX INFO: renamed from: c */
    public final String f98113c;

    public C19596w0(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.f98111a = str;
        this.f98112b = str2;
        this.f98113c = str3;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C19596w0 m93788b(C19596w0 c19596w0, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = c19596w0.f98111a;
        }
        if ((i10 & 2) != 0) {
            str2 = c19596w0.f98112b;
        }
        if ((i10 & 4) != 0) {
            str3 = c19596w0.f98113c;
        }
        return c19596w0.m93789a(str, str2, str3);
    }

    /* JADX INFO: renamed from: a */
    public final C19596w0 m93789a(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        return new C19596w0(str, str2, str3);
    }

    /* JADX INFO: renamed from: c */
    public final String m93790c() {
        return this.f98112b;
    }

    /* JADX INFO: renamed from: d */
    public final String m93791d() {
        return this.f98111a;
    }

    /* JADX INFO: renamed from: e */
    public final String m93792e() {
        return this.f98113c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19596w0)) {
            return false;
        }
        C19596w0 c19596w0 = (C19596w0) obj;
        return C15526s.m79938b(this.f98111a, c19596w0.f98111a) && C15526s.m79938b(this.f98112b, c19596w0.f98112b) && C15526s.m79938b(this.f98113c, c19596w0.f98113c);
    }

    public int hashCode() {
        int iHashCode = ((this.f98111a.hashCode() * 31) + this.f98112b.hashCode()) * 31;
        String str = this.f98113c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "TranslatedTranscription(speaker=" + this.f98111a + ", originalText=" + this.f98112b + ", translatedText=" + this.f98113c + ")";
    }
}
