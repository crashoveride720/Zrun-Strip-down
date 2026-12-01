package nl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.u */
/* JADX INFO: loaded from: classes5.dex */
public final class C16522u {

    /* JADX INFO: renamed from: a */
    public final long f86175a;

    /* JADX INFO: renamed from: b */
    public final String f86176b;

    /* JADX INFO: renamed from: c */
    public final long f86177c;

    /* JADX INFO: renamed from: d */
    public final String f86178d;

    public /* synthetic */ C16522u(long j10, String str, long j11, String str2, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? 0L : j10, str, j11, (i10 & 8) != 0 ? null : str2);
    }

    /* JADX INFO: renamed from: a */
    public final long m83073a() {
        return this.f86177c;
    }

    /* JADX INFO: renamed from: b */
    public final long m83074b() {
        return this.f86175a;
    }

    /* JADX INFO: renamed from: c */
    public final String m83075c() {
        return this.f86178d;
    }

    /* JADX INFO: renamed from: d */
    public final String m83076d() {
        return this.f86176b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16522u)) {
            return false;
        }
        C16522u c16522u = (C16522u) obj;
        return this.f86175a == c16522u.f86175a && C15526s.m79938b(this.f86176b, c16522u.f86176b) && this.f86177c == c16522u.f86177c && C15526s.m79938b(this.f86178d, c16522u.f86178d);
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.f86175a) * 31) + this.f86176b.hashCode()) * 31) + Long.hashCode(this.f86177c)) * 31;
        String str = this.f86178d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ScheduleReminderEntity(id=" + this.f86175a + ", title=" + this.f86176b + ", dateTime=" + this.f86177c + ", location=" + this.f86178d + ")";
    }

    public C16522u(long j10, String str, long j11, String str2) {
        str.getClass();
        this.f86175a = j10;
        this.f86176b = str;
        this.f86177c = j11;
        this.f86178d = str2;
    }
}
