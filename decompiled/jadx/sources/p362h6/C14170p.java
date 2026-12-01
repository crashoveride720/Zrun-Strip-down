package p362h6;

import androidx.work.C1285b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import p483n.InterfaceC16370a;
import p748y5.AbstractC20542j;
import p748y5.C20534b;
import p748y5.C20550r;
import p748y5.EnumC20533a;
import p748y5.EnumC20546n;

/* JADX INFO: renamed from: h6.p */
/* JADX INFO: loaded from: classes.dex */
public final class C14170p {

    /* JADX INFO: renamed from: s */
    public static final String f78221s = AbstractC20542j.m96938f("WorkSpec");

    /* JADX INFO: renamed from: t */
    public static final InterfaceC16370a<List<c>, List<C20550r>> f78222t = new a();

    /* JADX INFO: renamed from: a */
    public String f78223a;

    /* JADX INFO: renamed from: b */
    public C20550r.a f78224b;

    /* JADX INFO: renamed from: c */
    public String f78225c;

    /* JADX INFO: renamed from: d */
    public String f78226d;

    /* JADX INFO: renamed from: e */
    public C1285b f78227e;

    /* JADX INFO: renamed from: f */
    public C1285b f78228f;

    /* JADX INFO: renamed from: g */
    public long f78229g;

    /* JADX INFO: renamed from: h */
    public long f78230h;

    /* JADX INFO: renamed from: i */
    public long f78231i;

    /* JADX INFO: renamed from: j */
    public C20534b f78232j;

    /* JADX INFO: renamed from: k */
    public int f78233k;

    /* JADX INFO: renamed from: l */
    public EnumC20533a f78234l;

    /* JADX INFO: renamed from: m */
    public long f78235m;

    /* JADX INFO: renamed from: n */
    public long f78236n;

    /* JADX INFO: renamed from: o */
    public long f78237o;

    /* JADX INFO: renamed from: p */
    public long f78238p;

    /* JADX INFO: renamed from: q */
    public boolean f78239q;

    /* JADX INFO: renamed from: r */
    public EnumC20546n f78240r;

    /* JADX INFO: renamed from: h6.p$a */
    public class a implements InterfaceC16370a<List<c>, List<C20550r>> {
        @Override // p483n.InterfaceC16370a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C20550r> apply(List<c> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<c> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().m74566a());
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: h6.p$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public String f78241a;

        /* JADX INFO: renamed from: b */
        public C20550r.a f78242b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f78242b != bVar.f78242b) {
                return false;
            }
            return this.f78241a.equals(bVar.f78241a);
        }

        public int hashCode() {
            return (this.f78241a.hashCode() * 31) + this.f78242b.hashCode();
        }
    }

    /* JADX INFO: renamed from: h6.p$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public String f78243a;

        /* JADX INFO: renamed from: b */
        public C20550r.a f78244b;

        /* JADX INFO: renamed from: c */
        public C1285b f78245c;

        /* JADX INFO: renamed from: d */
        public int f78246d;

        /* JADX INFO: renamed from: e */
        public List<String> f78247e;

        /* JADX INFO: renamed from: f */
        public List<C1285b> f78248f;

        /* JADX INFO: renamed from: a */
        public C20550r m74566a() {
            List<C1285b> list = this.f78248f;
            return new C20550r(UUID.fromString(this.f78243a), this.f78244b, this.f78245c, this.f78247e, (list == null || list.isEmpty()) ? C1285b.f6023c : this.f78248f.get(0), this.f78246d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f78246d != cVar.f78246d) {
                return false;
            }
            String str = this.f78243a;
            String str2 = cVar.f78243a;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            if (this.f78244b != cVar.f78244b) {
                return false;
            }
            C1285b c1285b = this.f78245c;
            C1285b c1285b2 = cVar.f78245c;
            if (c1285b == null ? c1285b2 != null : !c1285b.equals(c1285b2)) {
                return false;
            }
            List<String> list = this.f78247e;
            List<String> list2 = cVar.f78247e;
            if (list == null ? list2 != null : !list.equals(list2)) {
                return false;
            }
            List<C1285b> list3 = this.f78248f;
            List<C1285b> list4 = cVar.f78248f;
            if (list3 != null) {
                return list3.equals(list4);
            }
            return list4 == null;
        }

        public int hashCode() {
            String str = this.f78243a;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            C20550r.a aVar = this.f78244b;
            int iHashCode2 = (iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31;
            C1285b c1285b = this.f78245c;
            int iHashCode3 = (((iHashCode2 + (c1285b != null ? c1285b.hashCode() : 0)) * 31) + this.f78246d) * 31;
            List<String> list = this.f78247e;
            int iHashCode4 = (iHashCode3 + (list != null ? list.hashCode() : 0)) * 31;
            List<C1285b> list2 = this.f78248f;
            return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
        }
    }

    public C14170p(C14170p c14170p) {
        this.f78224b = C20550r.a.ENQUEUED;
        C1285b c1285b = C1285b.f6023c;
        this.f78227e = c1285b;
        this.f78228f = c1285b;
        this.f78232j = C20534b.f101150i;
        this.f78234l = EnumC20533a.EXPONENTIAL;
        this.f78235m = 30000L;
        this.f78238p = -1L;
        this.f78240r = EnumC20546n.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.f78223a = c14170p.f78223a;
        this.f78225c = c14170p.f78225c;
        this.f78224b = c14170p.f78224b;
        this.f78226d = c14170p.f78226d;
        this.f78227e = new C1285b(c14170p.f78227e);
        this.f78228f = new C1285b(c14170p.f78228f);
        this.f78229g = c14170p.f78229g;
        this.f78230h = c14170p.f78230h;
        this.f78231i = c14170p.f78231i;
        this.f78232j = new C20534b(c14170p.f78232j);
        this.f78233k = c14170p.f78233k;
        this.f78234l = c14170p.f78234l;
        this.f78235m = c14170p.f78235m;
        this.f78236n = c14170p.f78236n;
        this.f78237o = c14170p.f78237o;
        this.f78238p = c14170p.f78238p;
        this.f78239q = c14170p.f78239q;
        this.f78240r = c14170p.f78240r;
    }

    /* JADX INFO: renamed from: a */
    public long m74561a() {
        if (m74563c()) {
            EnumC20533a enumC20533a = this.f78234l;
            EnumC20533a enumC20533a2 = EnumC20533a.LINEAR;
            long j10 = this.f78235m;
            return this.f78236n + Math.min(18000000L, enumC20533a == enumC20533a2 ? j10 * ((long) this.f78233k) : (long) Math.scalb(j10, this.f78233k - 1));
        }
        if (!m74564d()) {
            long jCurrentTimeMillis = this.f78236n;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return jCurrentTimeMillis + this.f78229g;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j11 = this.f78236n;
        long j12 = j11 == 0 ? jCurrentTimeMillis2 + this.f78229g : j11;
        long j13 = this.f78231i;
        long j14 = this.f78230h;
        if (j13 != j14) {
            return j12 + j14 + (j11 == 0 ? j13 * (-1) : 0L);
        }
        return j12 + (j11 != 0 ? j14 : 0L);
    }

    /* JADX INFO: renamed from: b */
    public boolean m74562b() {
        return !C20534b.f101150i.equals(this.f78232j);
    }

    /* JADX INFO: renamed from: c */
    public boolean m74563c() {
        return this.f78224b == C20550r.a.ENQUEUED && this.f78233k > 0;
    }

    /* JADX INFO: renamed from: d */
    public boolean m74564d() {
        return this.f78230h != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C14170p.class == obj.getClass()) {
            C14170p c14170p = (C14170p) obj;
            if (this.f78229g != c14170p.f78229g || this.f78230h != c14170p.f78230h || this.f78231i != c14170p.f78231i || this.f78233k != c14170p.f78233k || this.f78235m != c14170p.f78235m || this.f78236n != c14170p.f78236n || this.f78237o != c14170p.f78237o || this.f78238p != c14170p.f78238p || this.f78239q != c14170p.f78239q || !this.f78223a.equals(c14170p.f78223a) || this.f78224b != c14170p.f78224b || !this.f78225c.equals(c14170p.f78225c)) {
                return false;
            }
            String str = this.f78226d;
            String str2 = c14170p.f78226d;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            if (this.f78227e.equals(c14170p.f78227e) && this.f78228f.equals(c14170p.f78228f) && this.f78232j.equals(c14170p.f78232j) && this.f78234l == c14170p.f78234l && this.f78240r == c14170p.f78240r) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((((this.f78223a.hashCode() * 31) + this.f78224b.hashCode()) * 31) + this.f78225c.hashCode()) * 31;
        String str = this.f78226d;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f78227e.hashCode()) * 31) + this.f78228f.hashCode()) * 31;
        long j10 = this.f78229g;
        int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f78230h;
        int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f78231i;
        int iHashCode3 = (((((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + this.f78232j.hashCode()) * 31) + this.f78233k) * 31) + this.f78234l.hashCode()) * 31;
        long j13 = this.f78235m;
        int i12 = (iHashCode3 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
        long j14 = this.f78236n;
        int i13 = (i12 + ((int) (j14 ^ (j14 >>> 32)))) * 31;
        long j15 = this.f78237o;
        int i14 = (i13 + ((int) (j15 ^ (j15 >>> 32)))) * 31;
        long j16 = this.f78238p;
        return ((((i14 + ((int) (j16 ^ (j16 >>> 32)))) * 31) + (this.f78239q ? 1 : 0)) * 31) + this.f78240r.hashCode();
    }

    public String toString() {
        return "{WorkSpec: " + this.f78223a + "}";
    }

    public C14170p(String str, String str2) {
        this.f78224b = C20550r.a.ENQUEUED;
        C1285b c1285b = C1285b.f6023c;
        this.f78227e = c1285b;
        this.f78228f = c1285b;
        this.f78232j = C20534b.f101150i;
        this.f78234l = EnumC20533a.EXPONENTIAL;
        this.f78235m = 30000L;
        this.f78238p = -1L;
        this.f78240r = EnumC20546n.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.f78223a = str;
        this.f78225c = str2;
    }
}
