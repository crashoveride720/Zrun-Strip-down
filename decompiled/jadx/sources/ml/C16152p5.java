package ml;

import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1196g;
import bo.InterfaceC2014e;
import co.C2524c;
import com.umeng.analytics.AnalyticsConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.reflect.InterfaceC15538d;
import nl.C16525x;
import no.InterfaceC16567l;
import p406j5.C14758b;
import p406j5.C14767k;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p739xn.C20221e0;
import p765yn.C20803r;

/* JADX INFO: renamed from: ml.p5 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16152p5 implements InterfaceC16093i5 {

    /* JADX INFO: renamed from: c */
    public static final b f85151c = new b(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f85152a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16525x> f85153b;

    /* JADX INFO: renamed from: ml.p5$a */
    public static final class a extends AbstractC1196g<C16525x> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR ABORT INTO `SportRecordEntity` (`id`,`sportType`,`startTime`,`durationSec`,`distanceMeter`,`caloriesKcal`,`trackJson`,`indoor`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16525x c16525x) {
            interfaceC15635d.getClass();
            c16525x.getClass();
            interfaceC15635d.mo73567i(1, c16525x.m83104d());
            interfaceC15635d.mo73567i(2, c16525x.m83106f());
            interfaceC15635d.mo73567i(3, c16525x.m83107g());
            interfaceC15635d.mo73567i(4, c16525x.m83103c());
            interfaceC15635d.mo73567i(5, c16525x.m83102b());
            interfaceC15635d.mo73567i(6, c16525x.m83101a());
            String strM83108h = c16525x.m83108h();
            if (strM83108h == null) {
                interfaceC15635d.mo73569s(7);
            } else {
                interfaceC15635d.mo73563G(7, strM83108h);
            }
            interfaceC15635d.mo73567i(8, c16525x.m83105e() ? 1L : 0L);
        }
    }

    public C16152p5(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f85152a = abstractC1189c0;
        this.f85153b = new a();
    }

    /* JADX INFO: renamed from: g */
    public static List m82006g(String str, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73567i(1, j10);
            interfaceC15635dMo73562t1.mo73567i(2, j11);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "sportType");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, AnalyticsConfig.RTD_START_TIME);
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "durationSec");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "distanceMeter");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "caloriesKcal");
            int iM76545c7 = C14767k.m76545c(interfaceC15635dMo73562t1, "trackJson");
            int iM76545c8 = C14767k.m76545c(interfaceC15635dMo73562t1, "indoor");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                int i10 = iM76545c;
                int i11 = iM76545c2;
                arrayList.add(new C16525x((int) interfaceC15635dMo73562t1.getLong(iM76545c), (int) interfaceC15635dMo73562t1.getLong(iM76545c2), interfaceC15635dMo73562t1.getLong(iM76545c3), (int) interfaceC15635dMo73562t1.getLong(iM76545c4), (int) interfaceC15635dMo73562t1.getLong(iM76545c5), (int) interfaceC15635dMo73562t1.getLong(iM76545c6), interfaceC15635dMo73562t1.isNull(iM76545c7) ? null : interfaceC15635dMo73562t1.mo73565a1(iM76545c7), ((int) interfaceC15635dMo73562t1.getLong(iM76545c8)) != 0));
                iM76545c = i10;
                iM76545c2 = i11;
            }
            return arrayList;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: h */
    public static long m82007h(C16152p5 c16152p5, C16525x c16525x, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        return c16152p5.f85153b.m6500e(interfaceC15633b, c16525x);
    }

    /* JADX INFO: renamed from: i */
    public static C16525x m82008i(String str, int i10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73567i(1, i10);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "sportType");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, AnalyticsConfig.RTD_START_TIME);
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "durationSec");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "distanceMeter");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "caloriesKcal");
            int iM76545c7 = C14767k.m76545c(interfaceC15635dMo73562t1, "trackJson");
            int iM76545c8 = C14767k.m76545c(interfaceC15635dMo73562t1, "indoor");
            C16525x c16525x = null;
            if (interfaceC15635dMo73562t1.mo73568r1()) {
                c16525x = new C16525x((int) interfaceC15635dMo73562t1.getLong(iM76545c), (int) interfaceC15635dMo73562t1.getLong(iM76545c2), interfaceC15635dMo73562t1.getLong(iM76545c3), (int) interfaceC15635dMo73562t1.getLong(iM76545c4), (int) interfaceC15635dMo73562t1.getLong(iM76545c5), (int) interfaceC15635dMo73562t1.getLong(iM76545c6), interfaceC15635dMo73562t1.isNull(iM76545c7) ? null : interfaceC15635dMo73562t1.mo73565a1(iM76545c7), ((int) interfaceC15635dMo73562t1.getLong(iM76545c8)) != 0);
            }
            return c16525x;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: j */
    public static List m82009j(String str, int i10, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73567i(1, i10);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73567i(3, j11);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "sportType");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, AnalyticsConfig.RTD_START_TIME);
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "durationSec");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "distanceMeter");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "caloriesKcal");
            int iM76545c7 = C14767k.m76545c(interfaceC15635dMo73562t1, "trackJson");
            int iM76545c8 = C14767k.m76545c(interfaceC15635dMo73562t1, "indoor");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                int i11 = iM76545c;
                int i12 = iM76545c2;
                arrayList.add(new C16525x((int) interfaceC15635dMo73562t1.getLong(iM76545c), (int) interfaceC15635dMo73562t1.getLong(iM76545c2), interfaceC15635dMo73562t1.getLong(iM76545c3), (int) interfaceC15635dMo73562t1.getLong(iM76545c4), (int) interfaceC15635dMo73562t1.getLong(iM76545c5), (int) interfaceC15635dMo73562t1.getLong(iM76545c6), interfaceC15635dMo73562t1.isNull(iM76545c7) ? null : interfaceC15635dMo73562t1.mo73565a1(iM76545c7), ((int) interfaceC15635dMo73562t1.getLong(iM76545c8)) != 0));
                iM76545c = i11;
                iM76545c2 = i12;
            }
            return arrayList;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: k */
    public static C20221e0 m82010k(String str, int i10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73567i(1, i10);
            interfaceC15635dMo73562t1.mo73568r1();
            return C20221e0.f100007a;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: l */
    public static C16525x m82011l(String str, int i10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73567i(1, i10);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "sportType");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, AnalyticsConfig.RTD_START_TIME);
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "durationSec");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "distanceMeter");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "caloriesKcal");
            int iM76545c7 = C14767k.m76545c(interfaceC15635dMo73562t1, "trackJson");
            int iM76545c8 = C14767k.m76545c(interfaceC15635dMo73562t1, "indoor");
            C16525x c16525x = null;
            if (interfaceC15635dMo73562t1.mo73568r1()) {
                c16525x = new C16525x((int) interfaceC15635dMo73562t1.getLong(iM76545c), (int) interfaceC15635dMo73562t1.getLong(iM76545c2), interfaceC15635dMo73562t1.getLong(iM76545c3), (int) interfaceC15635dMo73562t1.getLong(iM76545c4), (int) interfaceC15635dMo73562t1.getLong(iM76545c5), (int) interfaceC15635dMo73562t1.getLong(iM76545c6), interfaceC15635dMo73562t1.isNull(iM76545c7) ? null : interfaceC15635dMo73562t1.mo73565a1(iM76545c7), ((int) interfaceC15635dMo73562t1.getLong(iM76545c8)) != 0);
            }
            return c16525x;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    @Override // ml.InterfaceC16093i5
    /* JADX INFO: renamed from: a */
    public Object mo81878a(final int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        final String str = "DELETE FROM SportRecordEntity WHERE id = ?";
        Object objM76510f = C14758b.m76510f(this.f85152a, false, true, new InterfaceC16567l() { // from class: ml.n5
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16152p5.m82010k(str, i10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16093i5
    /* JADX INFO: renamed from: b */
    public Object mo81879b(final int i10, InterfaceC2014e<? super C16525x> interfaceC2014e) {
        final String str = "SELECT * FROM SportRecordEntity WHERE id = ?";
        return C14758b.m76510f(this.f85152a, true, false, new InterfaceC16567l() { // from class: ml.m5
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16152p5.m82008i(str, i10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16093i5
    /* JADX INFO: renamed from: c */
    public Object mo81880c(final int i10, InterfaceC2014e<? super C16525x> interfaceC2014e) {
        final String str = "SELECT * FROM SportRecordEntity WHERE sportType = ? ORDER BY startTime DESC LIMIT 1";
        return C14758b.m76510f(this.f85152a, true, false, new InterfaceC16567l() { // from class: ml.k5
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16152p5.m82011l(str, i10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16093i5
    /* JADX INFO: renamed from: d */
    public Object mo81881d(final int i10, final long j10, final long j11, InterfaceC2014e<? super List<C16525x>> interfaceC2014e) {
        final String str = "SELECT * FROM SportRecordEntity WHERE sportType = ? AND startTime BETWEEN ? AND ? ORDER BY startTime DESC";
        return C14758b.m76510f(this.f85152a, true, false, new InterfaceC16567l() { // from class: ml.j5
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16152p5.m82009j(str, i10, j10, j11, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16093i5
    /* JADX INFO: renamed from: e */
    public Object mo81882e(final long j10, final long j11, InterfaceC2014e<? super List<C16525x>> interfaceC2014e) {
        final String str = "SELECT * FROM SportRecordEntity WHERE startTime BETWEEN ? AND ? ORDER BY startTime DESC";
        return C14758b.m76510f(this.f85152a, true, false, new InterfaceC16567l() { // from class: ml.l5
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16152p5.m82006g(str, j10, j11, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16093i5
    /* JADX INFO: renamed from: f */
    public Object mo81883f(final C16525x c16525x, InterfaceC2014e<? super Long> interfaceC2014e) {
        return C14758b.m76510f(this.f85152a, false, true, new InterfaceC16567l() { // from class: ml.o5
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return Long.valueOf(C16152p5.m82007h(this.f85124a, c16525x, (InterfaceC15633b) obj));
            }
        }, interfaceC2014e);
    }

    /* JADX INFO: renamed from: ml.p5$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m82013a() {
            return C20803r.m97725l();
        }

        public b() {
        }
    }
}
