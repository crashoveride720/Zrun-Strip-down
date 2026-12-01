package cm;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: cm.p0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2285p0 {

    /* JADX INFO: renamed from: a */
    public final String f10237a;

    /* JADX INFO: renamed from: b */
    public final String f10238b;

    /* JADX INFO: renamed from: c */
    public final String f10239c;

    public C2285p0(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f10237a = str;
        this.f10238b = str2;
        this.f10239c = str3;
    }

    /* JADX INFO: renamed from: a */
    public final String m9532a() {
        return this.f10239c;
    }

    /* JADX INFO: renamed from: b */
    public final String m9533b() {
        return this.f10237a;
    }

    /* JADX INFO: renamed from: c */
    public final String m9534c() {
        return this.f10238b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2285p0)) {
            return false;
        }
        C2285p0 c2285p0 = (C2285p0) obj;
        return C15526s.m79938b(this.f10237a, c2285p0.f10237a) && C15526s.m79938b(this.f10238b, c2285p0.f10238b) && C15526s.m79938b(this.f10239c, c2285p0.f10239c);
    }

    public int hashCode() {
        return (((this.f10237a.hashCode() * 31) + this.f10238b.hashCode()) * 31) + this.f10239c.hashCode();
    }

    public String toString() {
        return "MessageModel(pck=" + this.f10237a + ", title=" + this.f10238b + ", content=" + this.f10239c + ")";
    }
}
