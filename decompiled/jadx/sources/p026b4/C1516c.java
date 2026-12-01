package p026b4;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import kg.AbstractC15387p;
import p567q2.C17593z;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: b4.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1516c implements C17593z.a {

    /* JADX INFO: renamed from: a */
    public final List<a> f6990a;

    /* JADX INFO: renamed from: b4.c$a */
    public static final class a {

        /* JADX INFO: renamed from: d */
        public static final Comparator<a> f6991d = new Comparator() { // from class: b4.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                C1516c.a aVar = (C1516c.a) obj;
                C1516c.a aVar2 = (C1516c.a) obj2;
                return AbstractC15387p.m79655j().mo79657e(aVar.f6992a, aVar2.f6992a).mo79657e(aVar.f6993b, aVar2.f6993b).mo79656d(aVar.f6994c, aVar2.f6994c).mo79661i();
            }
        };

        /* JADX INFO: renamed from: a */
        public final long f6992a;

        /* JADX INFO: renamed from: b */
        public final long f6993b;

        /* JADX INFO: renamed from: c */
        public final int f6994c;

        public a(long j10, long j11, int i10) {
            C18598a.m90012a(j10 < j11);
            this.f6992a = j10;
            this.f6993b = j11;
            this.f6994c = i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f6992a == aVar.f6992a && this.f6993b == aVar.f6993b && this.f6994c == aVar.f6994c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Long.valueOf(this.f6992a), Long.valueOf(this.f6993b), Integer.valueOf(this.f6994c));
        }

        public String toString() {
            return C18643w0.m90358E("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.f6992a), Long.valueOf(this.f6993b), Integer.valueOf(this.f6994c));
        }
    }

    public C1516c(List<a> list) {
        this.f6990a = list;
        C18598a.m90012a(!m7979b(list));
    }

    /* JADX INFO: renamed from: b */
    public static boolean m7979b(List<a> list) {
        if (list.isEmpty()) {
            return false;
        }
        long j10 = list.get(0).f6993b;
        for (int i10 = 1; i10 < list.size(); i10++) {
            if (list.get(i10).f6992a < j10) {
                return true;
            }
            j10 = list.get(i10).f6993b;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1516c.class != obj.getClass()) {
            return false;
        }
        return this.f6990a.equals(((C1516c) obj).f6990a);
    }

    public int hashCode() {
        return this.f6990a.hashCode();
    }

    public String toString() {
        return "SlowMotion: segments=" + this.f6990a;
    }
}
