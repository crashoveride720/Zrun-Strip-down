package ml;

import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1196g;
import bo.InterfaceC2014e;
import co.C2524c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.reflect.InterfaceC15538d;
import nl.C16521t;
import no.InterfaceC16567l;
import org.bouncycastle.i18n.MessageBundle;
import p035bp.InterfaceC2026d;
import p346g5.C13861k;
import p406j5.C14758b;
import p406j5.C14767k;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p739xn.C20221e0;
import p765yn.C20803r;

/* JADX INFO: renamed from: ml.m4 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16127m4 implements InterfaceC16029b4 {

    /* JADX INFO: renamed from: c */
    public static final b f85071c = new b(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f85072a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16521t> f85073b;

    /* JADX INFO: renamed from: ml.m4$a */
    public static final class a extends AbstractC1196g<C16521t> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR REPLACE INTO `RecordEntity` (`id`,`title`,`dateTime`,`duration`,`filePath`,`recordType`,`audioTranscriptionJson`,`summarizationJson`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16521t c16521t) {
            interfaceC15635d.getClass();
            c16521t.getClass();
            interfaceC15635d.mo73567i(1, c16521t.m83069e());
            interfaceC15635d.mo73563G(2, c16521t.m83072h());
            interfaceC15635d.mo73567i(3, c16521t.m83066b());
            interfaceC15635d.mo73567i(4, c16521t.m83067c());
            interfaceC15635d.mo73563G(5, c16521t.m83068d());
            interfaceC15635d.mo73567i(6, c16521t.m83070f());
            String strM83065a = c16521t.m83065a();
            if (strM83065a == null) {
                interfaceC15635d.mo73569s(7);
            } else {
                interfaceC15635d.mo73563G(7, strM83065a);
            }
            String strM83071g = c16521t.m83071g();
            if (strM83071g == null) {
                interfaceC15635d.mo73569s(8);
            } else {
                interfaceC15635d.mo73563G(8, strM83071g);
            }
        }
    }

    public C16127m4(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f85072a = abstractC1189c0;
        this.f85073b = new a();
    }

    /* JADX INFO: renamed from: k */
    public static C20221e0 m81956k(String str, String str2, String str3, long j10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73563G(2, str3);
            interfaceC15635dMo73562t1.mo73567i(3, j10);
            interfaceC15635dMo73562t1.mo73568r1();
            return C20221e0.f100007a;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: l */
    public static C20221e0 m81957l(String str, long j10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73567i(1, j10);
            interfaceC15635dMo73562t1.mo73568r1();
            return C20221e0.f100007a;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: m */
    public static C20221e0 m81958m(String str, int i10, InterfaceC15633b interfaceC15633b) {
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

    /* JADX INFO: renamed from: n */
    public static C16521t m81959n(String str, long j10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73567i(1, j10);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, MessageBundle.TITLE_ENTRY);
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "dateTime");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "duration");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "filePath");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "recordType");
            int iM76545c7 = C14767k.m76545c(interfaceC15635dMo73562t1, "audioTranscriptionJson");
            int iM76545c8 = C14767k.m76545c(interfaceC15635dMo73562t1, "summarizationJson");
            C16521t c16521t = null;
            if (interfaceC15635dMo73562t1.mo73568r1()) {
                c16521t = new C16521t(interfaceC15635dMo73562t1.getLong(iM76545c), interfaceC15635dMo73562t1.mo73565a1(iM76545c2), interfaceC15635dMo73562t1.getLong(iM76545c3), interfaceC15635dMo73562t1.getLong(iM76545c4), interfaceC15635dMo73562t1.mo73565a1(iM76545c5), (int) interfaceC15635dMo73562t1.getLong(iM76545c6), interfaceC15635dMo73562t1.isNull(iM76545c7) ? null : interfaceC15635dMo73562t1.mo73565a1(iM76545c7), interfaceC15635dMo73562t1.isNull(iM76545c8) ? null : interfaceC15635dMo73562t1.mo73565a1(iM76545c8));
            }
            return c16521t;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: o */
    public static C20221e0 m81960o(String str, String str2, long j10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73568r1();
            return C20221e0.f100007a;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: p */
    public static C20221e0 m81961p(String str, String str2, long j10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73568r1();
            return C20221e0.f100007a;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: q */
    public static List m81962q(String str, int i10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73567i(1, i10);
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(interfaceC15635dMo73562t1.mo73565a1(0));
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: r */
    public static List m81963r(String str, int i10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73567i(1, i10);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, MessageBundle.TITLE_ENTRY);
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "dateTime");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "duration");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "filePath");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "recordType");
            int iM76545c7 = C14767k.m76545c(interfaceC15635dMo73562t1, "audioTranscriptionJson");
            int iM76545c8 = C14767k.m76545c(interfaceC15635dMo73562t1, "summarizationJson");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16521t(interfaceC15635dMo73562t1.getLong(iM76545c), interfaceC15635dMo73562t1.mo73565a1(iM76545c2), interfaceC15635dMo73562t1.getLong(iM76545c3), interfaceC15635dMo73562t1.getLong(iM76545c4), interfaceC15635dMo73562t1.mo73565a1(iM76545c5), (int) interfaceC15635dMo73562t1.getLong(iM76545c6), interfaceC15635dMo73562t1.isNull(iM76545c7) ? null : interfaceC15635dMo73562t1.mo73565a1(iM76545c7), interfaceC15635dMo73562t1.isNull(iM76545c8) ? null : interfaceC15635dMo73562t1.mo73565a1(iM76545c8)));
            }
            return arrayList;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: s */
    public static C20221e0 m81964s(String str, String str2, String str3, long j10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73563G(2, str3);
            interfaceC15635dMo73562t1.mo73567i(3, j10);
            interfaceC15635dMo73562t1.mo73568r1();
            return C20221e0.f100007a;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: t */
    public static long m81965t(C16127m4 c16127m4, C16521t c16521t, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        return c16127m4.f85073b.m6500e(interfaceC15633b, c16521t);
    }

    @Override // ml.InterfaceC16029b4
    /* JADX INFO: renamed from: a */
    public Object mo81739a(final long j10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        final String str = "DELETE FROM RecordEntity WHERE id = ?";
        Object objM76510f = C14758b.m76510f(this.f85072a, false, true, new InterfaceC16567l() { // from class: ml.k4
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16127m4.m81957l(str, j10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16029b4
    /* JADX INFO: renamed from: b */
    public Object mo81740b(final long j10, final String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        final String str2 = "UPDATE RecordEntity SET title = ? WHERE id = ?";
        Object objM76510f = C14758b.m76510f(this.f85072a, false, true, new InterfaceC16567l() { // from class: ml.e4
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16127m4.m81960o(str2, str, j10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16029b4
    /* JADX INFO: renamed from: c */
    public Object mo81741c(final C16521t c16521t, InterfaceC2014e<? super Long> interfaceC2014e) {
        return C14758b.m76510f(this.f85072a, false, true, new InterfaceC16567l() { // from class: ml.h4
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return Long.valueOf(C16127m4.m81965t(this.f84945a, c16521t, (InterfaceC15633b) obj));
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16029b4
    /* JADX INFO: renamed from: d */
    public Object mo81742d(final long j10, final String str, final String str2, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        final String str3 = "UPDATE RecordEntity SET title = ?, filePath = ? WHERE id = ?";
        Object objM76510f = C14758b.m76510f(this.f85072a, false, true, new InterfaceC16567l() { // from class: ml.l4
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16127m4.m81956k(str3, str, str2, j10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16029b4
    /* JADX INFO: renamed from: e */
    public InterfaceC2026d<List<C16521t>> mo81743e(final int i10) {
        final String str = "SELECT * FROM RecordEntity WHERE recordType = ? ORDER BY dateTime DESC";
        return C13861k.m73575a(this.f85072a, false, new String[]{"RecordEntity"}, new InterfaceC16567l() { // from class: ml.g4
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16127m4.m81963r(str, i10, (InterfaceC15633b) obj);
            }
        });
    }

    @Override // ml.InterfaceC16029b4
    /* JADX INFO: renamed from: f */
    public Object mo81744f(final int i10, InterfaceC2014e<? super List<String>> interfaceC2014e) {
        final String str = "SELECT filePath FROM RecordEntity WHERE recordType = ?";
        return C14758b.m76510f(this.f85072a, true, false, new InterfaceC16567l() { // from class: ml.i4
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16127m4.m81962q(str, i10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16029b4
    /* JADX INFO: renamed from: g */
    public Object mo81745g(final long j10, InterfaceC2014e<? super C16521t> interfaceC2014e) {
        final String str = "SELECT * FROM RecordEntity WHERE id = ? LIMIT 1";
        return C14758b.m76510f(this.f85072a, true, false, new InterfaceC16567l() { // from class: ml.f4
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16127m4.m81959n(str, j10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16029b4
    /* JADX INFO: renamed from: h */
    public Object mo81746h(final long j10, final String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        final String str2 = "UPDATE RecordEntity SET summarizationJson = ? WHERE id = ?";
        Object objM76510f = C14758b.m76510f(this.f85072a, false, true, new InterfaceC16567l() { // from class: ml.d4
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16127m4.m81961p(str2, str, j10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16029b4
    /* JADX INFO: renamed from: i */
    public Object mo81747i(final int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        final String str = "DELETE FROM RecordEntity WHERE recordType = ?";
        Object objM76510f = C14758b.m76510f(this.f85072a, false, true, new InterfaceC16567l() { // from class: ml.j4
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16127m4.m81958m(str, i10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16029b4
    /* JADX INFO: renamed from: j */
    public Object mo81748j(final long j10, final String str, final String str2, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        final String str3 = "UPDATE RecordEntity SET audioTranscriptionJson = ?, summarizationJson = ? WHERE id = ?";
        Object objM76510f = C14758b.m76510f(this.f85072a, false, true, new InterfaceC16567l() { // from class: ml.c4
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16127m4.m81964s(str3, str, str2, j10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: ml.m4$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m81967a() {
            return C20803r.m97725l();
        }

        public b() {
        }
    }
}
