package p687vo;

import kotlin.jvm.internal.C15526s;
import to.C18910f;

/* JADX INFO: renamed from: vo.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C19617i {

    /* JADX INFO: renamed from: a */
    public final String f98181a;

    /* JADX INFO: renamed from: b */
    public final C18910f f98182b;

    public C19617i(String str, C18910f c18910f) {
        str.getClass();
        c18910f.getClass();
        this.f98181a = str;
        this.f98182b = c18910f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19617i)) {
            return false;
        }
        C19617i c19617i = (C19617i) obj;
        return C15526s.m79938b(this.f98181a, c19617i.f98181a) && C15526s.m79938b(this.f98182b, c19617i.f98182b);
    }

    public int hashCode() {
        return (this.f98181a.hashCode() * 31) + this.f98182b.hashCode();
    }

    public String toString() {
        return "MatchGroup(value=" + this.f98181a + ", range=" + this.f98182b + ')';
    }
}
