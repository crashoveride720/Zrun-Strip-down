package p737xl;

import android.content.Context;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jo.C15108l;
import p467lq.C15836a;
import p610rk.C18163l;
import p687vo.C19602a0;
import p687vo.C19604b0;
import p687vo.C19614g0;
import p765yn.C20803r;
import p789zl.C21275b0;

/* JADX INFO: renamed from: xl.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C20206a {

    /* JADX INFO: renamed from: a */
    public static final C20206a f99975a = new C20206a();

    /* JADX INFO: renamed from: xl.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f99976a;

        /* JADX INFO: renamed from: b */
        public final long f99977b;

        /* JADX INFO: renamed from: c */
        public final long f99978c;

        /* JADX INFO: renamed from: d */
        public final double f99979d;

        /* JADX INFO: renamed from: e */
        public final int f99980e;

        /* JADX INFO: renamed from: f */
        public final int f99981f;

        /* JADX INFO: renamed from: g */
        public final boolean f99982g;

        /* JADX INFO: renamed from: h */
        public final int f99983h;

        /* JADX INFO: renamed from: i */
        public final long f99984i;

        public a(int i10, long j10, long j11, double d10, int i11, int i12, boolean z10, int i13, long j12) {
            this.f99976a = i10;
            this.f99977b = j10;
            this.f99978c = j11;
            this.f99979d = d10;
            this.f99980e = i11;
            this.f99981f = i12;
            this.f99982g = z10;
            this.f99983h = i13;
            this.f99984i = j12;
        }

        /* JADX INFO: renamed from: a */
        public final int m95554a() {
            return this.f99980e;
        }

        /* JADX INFO: renamed from: b */
        public final double m95555b() {
            return this.f99979d;
        }

        /* JADX INFO: renamed from: c */
        public final long m95556c() {
            return this.f99978c;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m95557d() {
            return this.f99982g;
        }

        /* JADX INFO: renamed from: e */
        public final int m95558e() {
            return this.f99983h;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f99976a == aVar.f99976a && this.f99977b == aVar.f99977b && this.f99978c == aVar.f99978c && Double.compare(this.f99979d, aVar.f99979d) == 0 && this.f99980e == aVar.f99980e && this.f99981f == aVar.f99981f && this.f99982g == aVar.f99982g && this.f99983h == aVar.f99983h && this.f99984i == aVar.f99984i;
        }

        /* JADX INFO: renamed from: f */
        public final long m95559f() {
            return this.f99984i;
        }

        /* JADX INFO: renamed from: g */
        public final int m95560g() {
            return this.f99976a;
        }

        /* JADX INFO: renamed from: h */
        public final long m95561h() {
            return this.f99977b;
        }

        public int hashCode() {
            return (((((((((((((((Integer.hashCode(this.f99976a) * 31) + Long.hashCode(this.f99977b)) * 31) + Long.hashCode(this.f99978c)) * 31) + Double.hashCode(this.f99979d)) * 31) + Integer.hashCode(this.f99980e)) * 31) + Integer.hashCode(this.f99981f)) * 31) + Boolean.hashCode(this.f99982g)) * 31) + Integer.hashCode(this.f99983h)) * 31) + Long.hashCode(this.f99984i);
        }

        /* JADX INFO: renamed from: i */
        public final int m95562i() {
            return this.f99981f;
        }

        public String toString() {
            return "Snapshot(sportTypeValue=" + this.f99976a + ", startTime=" + this.f99977b + ", durationSec=" + this.f99978c + ", distanceMeter=" + this.f99979d + ", caloriesKcal=" + this.f99980e + ", weightKg=" + this.f99981f + ", indoor=" + this.f99982g + ", referenceTrackId=" + this.f99983h + ", savedAt=" + this.f99984i + ")";
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m95548a(Context context, C18163l c18163l) {
        context.getClass();
        c18163l.getClass();
        try {
            C15108l.m78113e(m95552e(context), c18163l.m88476a() + SystemInfoUtil.COMMA + c18163l.m88477b() + SystemInfoUtil.COMMA + c18163l.m88478c() + "\n", null, 2, null);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("SportSnapshotStore").mo80960o(e10, "快照轨迹点追加失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m95549b(Context context) {
        context.getClass();
        C21275b0 c21275b0 = C21275b0.f103086a;
        c21275b0.m99178s("sport_snap_active");
        c21275b0.m99178s("sport_snap_type");
        c21275b0.m99178s("sport_snap_start_time");
        c21275b0.m99178s("sport_snap_duration");
        c21275b0.m99178s("sport_snap_distance");
        c21275b0.m99178s("sport_snap_calories");
        c21275b0.m99178s("sport_snap_weight");
        c21275b0.m99178s("sport_snap_track_id");
        c21275b0.m99178s("sport_snap_saved_at");
        try {
            m95552e(context).delete();
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("SportSnapshotStore").mo80960o(e10, "快照轨迹文件删除失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: c */
    public final a m95550c() {
        C21275b0 c21275b0 = C21275b0.f103086a;
        if (!C21275b0.m99160b(c21275b0, "sport_snap_active", false, 2, null)) {
            return null;
        }
        long jM99165m = C21275b0.m99165m(c21275b0, "sport_snap_saved_at", 0L, 2, null);
        if (System.currentTimeMillis() - jM99165m <= 43200000) {
            return new a(C21275b0.m99164j(c21275b0, "sport_snap_type", 0, 2, null), C21275b0.m99165m(c21275b0, "sport_snap_start_time", 0L, 2, null), C21275b0.m99165m(c21275b0, "sport_snap_duration", 0L, 2, null), C21275b0.m99162f(c21275b0, "sport_snap_distance", 0.0d, 2, null), C21275b0.m99164j(c21275b0, "sport_snap_calories", 0, 2, null), c21275b0.m99171i("sport_snap_weight", 60), C21275b0.m99160b(c21275b0, "sport_snap_indoor", false, 2, null), C21275b0.m99164j(c21275b0, "sport_snap_track_id", 0, 2, null), jM99165m);
        }
        C15836a.f84054a.m80962q("SportSnapshotStore").mo80953a("快照已过期（>12h），丢弃", new Object[0]);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0046  */
    /* JADX INFO: renamed from: d */
    public final List<C18163l> m95551d(Context context) {
        C18163l c18163l;
        context.getClass();
        File fileM95552e = m95552e(context);
        if (!fileM95552e.exists()) {
            return C20803r.m97725l();
        }
        try {
            List listM78119k = C15108l.m78119k(fileM95552e, null, 1, null);
            ArrayList arrayList = new ArrayList();
            Iterator it = listM78119k.iterator();
            while (it.hasNext()) {
                List listM93878O0 = C19614g0.m93878O0((String) it.next(), new char[]{','}, false, 0, 6, null);
                if (listM93878O0.size() < 3) {
                    c18163l = null;
                } else {
                    Double dM93798s = C19602a0.m93798s((String) listM93878O0.get(0));
                    Double dM93798s2 = C19602a0.m93798s((String) listM93878O0.get(1));
                    Long lM93804x = C19604b0.m93804x((String) listM93878O0.get(2));
                    if (dM93798s == null || dM93798s2 == null || lM93804x == null) {
                        c18163l = null;
                    } else {
                        c18163l = new C18163l(dM93798s.doubleValue(), dM93798s2.doubleValue(), lM93804x.longValue());
                    }
                }
                if (c18163l != null) {
                    arrayList.add(c18163l);
                }
            }
            return arrayList;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("SportSnapshotStore").mo80955c(e10, "快照轨迹点读取失败", new Object[0]);
            return C20803r.m97725l();
        }
    }

    /* JADX INFO: renamed from: e */
    public final File m95552e(Context context) {
        return new File(context.getApplicationContext().getCacheDir(), "sport_track_snapshot.csv");
    }

    /* JADX INFO: renamed from: f */
    public final void m95553f(a aVar) {
        aVar.getClass();
        C21275b0 c21275b0 = C21275b0.f103086a;
        c21275b0.m99175p("sport_snap_active", Boolean.TRUE);
        c21275b0.m99175p("sport_snap_type", Integer.valueOf(aVar.m95560g()));
        c21275b0.m99175p("sport_snap_start_time", Long.valueOf(aVar.m95561h()));
        c21275b0.m99175p("sport_snap_duration", Long.valueOf(aVar.m95556c()));
        c21275b0.m99176q("sport_snap_distance", aVar.m95555b());
        c21275b0.m99175p("sport_snap_calories", Integer.valueOf(aVar.m95554a()));
        c21275b0.m99175p("sport_snap_weight", Integer.valueOf(aVar.m95562i()));
        c21275b0.m99175p("sport_snap_indoor", Boolean.valueOf(aVar.m95557d()));
        c21275b0.m99175p("sport_snap_track_id", Integer.valueOf(aVar.m95558e()));
        c21275b0.m99175p("sport_snap_saved_at", Long.valueOf(aVar.m95559f()));
    }
}
