package p362h6;

/* JADX INFO: renamed from: h6.d */
/* JADX INFO: loaded from: classes.dex */
public class C14158d {

    /* JADX INFO: renamed from: a */
    public String f78195a;

    /* JADX INFO: renamed from: b */
    public Long f78196b;

    public C14158d(String str, long j10) {
        this.f78195a = str;
        this.f78196b = Long.valueOf(j10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14158d)) {
            return false;
        }
        C14158d c14158d = (C14158d) obj;
        if (!this.f78195a.equals(c14158d.f78195a)) {
            return false;
        }
        Long l10 = this.f78196b;
        Long l11 = c14158d.f78196b;
        if (l10 != null) {
            return l10.equals(l11);
        }
        return l11 == null;
    }

    public int hashCode() {
        int iHashCode = this.f78195a.hashCode() * 31;
        Long l10 = this.f78196b;
        return iHashCode + (l10 != null ? l10.hashCode() : 0);
    }

    public C14158d(String str, boolean z10) {
        this(str, z10 ? 1L : 0L);
    }
}
