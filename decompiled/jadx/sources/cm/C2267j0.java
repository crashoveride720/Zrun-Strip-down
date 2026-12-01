package cm;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: cm.j0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2267j0 {

    /* JADX INFO: renamed from: a */
    public final long f10171a;

    /* JADX INFO: renamed from: b */
    public String f10172b;

    /* JADX INFO: renamed from: c */
    public final String f10173c;

    /* JADX INFO: renamed from: d */
    public String f10174d;

    public C2267j0(long j10, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f10171a = j10;
        this.f10172b = str;
        this.f10173c = str2;
        this.f10174d = str3;
    }

    /* JADX INFO: renamed from: a */
    public final String m9470a() {
        return this.f10173c;
    }

    /* JADX INFO: renamed from: b */
    public final long m9471b() {
        return this.f10171a;
    }

    /* JADX INFO: renamed from: c */
    public final String m9472c() {
        return this.f10172b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2267j0)) {
            return false;
        }
        C2267j0 c2267j0 = (C2267j0) obj;
        return this.f10171a == c2267j0.f10171a && C15526s.m79938b(this.f10172b, c2267j0.f10172b) && C15526s.m79938b(this.f10173c, c2267j0.f10173c) && C15526s.m79938b(this.f10174d, c2267j0.f10174d);
    }

    public int hashCode() {
        return (((((Long.hashCode(this.f10171a) * 31) + this.f10172b.hashCode()) * 31) + this.f10173c.hashCode()) * 31) + this.f10174d.hashCode();
    }

    public String toString() {
        return "InterpretationHistoryModel(id=" + this.f10171a + ", title=" + this.f10172b + ", createTime=" + this.f10173c + ", content=" + this.f10174d + ")";
    }
}
