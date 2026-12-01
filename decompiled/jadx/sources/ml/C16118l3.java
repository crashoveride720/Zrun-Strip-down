package ml;

import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1196g;
import bo.InterfaceC2014e;
import co.C2524c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.reflect.InterfaceC15538d;
import nl.C16517p;
import nl.C16518q;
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

/* JADX INFO: renamed from: ml.l3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16118l3 implements InterfaceC16028b3 {

    /* JADX INFO: renamed from: d */
    public static final c f85041d = new c(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f85042a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16517p> f85043b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1196g<C16518q> f85044c;

    /* JADX INFO: renamed from: ml.l3$a */
    public static final class a extends AbstractC1196g<C16517p> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR ABORT INTO `interpretation_history` (`id`,`title`,`createTime`,`duration`,`audioFilePath`,`sourceLanguage`,`targetLanguage`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16517p c16517p) {
            interfaceC15635d.getClass();
            c16517p.getClass();
            interfaceC15635d.mo73567i(1, c16517p.m83044d());
            interfaceC15635d.mo73563G(2, c16517p.m83047g());
            interfaceC15635d.mo73567i(3, c16517p.m83042b());
            interfaceC15635d.mo73567i(4, c16517p.m83043c());
            interfaceC15635d.mo73563G(5, c16517p.m83041a());
            interfaceC15635d.mo73563G(6, c16517p.m83045e());
            interfaceC15635d.mo73563G(7, c16517p.m83046f());
        }
    }

    /* JADX INFO: renamed from: ml.l3$b */
    public static final class b extends AbstractC1196g<C16518q> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR ABORT INTO `interpretation_subtitle` (`id`,`historyId`,`timestamp`,`sourceText`,`translationText`,`sequenceNumber`) VALUES (nullif(?, 0),?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16518q c16518q) {
            interfaceC15635d.getClass();
            c16518q.getClass();
            interfaceC15635d.mo73567i(1, c16518q.m83049b());
            interfaceC15635d.mo73567i(2, c16518q.m83048a());
            interfaceC15635d.mo73567i(3, c16518q.m83052e());
            interfaceC15635d.mo73563G(4, c16518q.m83051d());
            interfaceC15635d.mo73563G(5, c16518q.m83053f());
            interfaceC15635d.mo73567i(6, c16518q.m83050c());
        }
    }

    public C16118l3(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f85042a = abstractC1189c0;
        this.f85043b = new a();
        this.f85044c = new b();
    }

    /* JADX INFO: renamed from: a */
    public static C20221e0 m81923a(String str, long j10, InterfaceC15633b interfaceC15633b) {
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

    /* JADX INFO: renamed from: k */
    public static C20221e0 m81924k(String str, String str2, long j10, InterfaceC15633b interfaceC15633b) {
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

    /* JADX INFO: renamed from: l */
    public static C20221e0 m81925l(C16118l3 c16118l3, List list, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16118l3.f85044c.m6498c(interfaceC15633b, list);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: m */
    public static C20221e0 m81926m(String str, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73568r1();
            return C20221e0.f100007a;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: n */
    public static List m81927n(String str, long j10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73567i(1, j10);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "historyId");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "timestamp");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "sourceText");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "translationText");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "sequenceNumber");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16518q(interfaceC15635dMo73562t1.getLong(iM76545c), interfaceC15635dMo73562t1.getLong(iM76545c2), interfaceC15635dMo73562t1.getLong(iM76545c3), interfaceC15635dMo73562t1.mo73565a1(iM76545c4), interfaceC15635dMo73562t1.mo73565a1(iM76545c5), (int) interfaceC15635dMo73562t1.getLong(iM76545c6)));
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: o */
    public static C16517p m81928o(String str, long j10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73567i(1, j10);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C16517p(interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "id")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, MessageBundle.TITLE_ENTRY)), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "createTime")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "duration")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "audioFilePath")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "sourceLanguage")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "targetLanguage"))) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: p */
    public static int m81929p(String str, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            return interfaceC15635dMo73562t1.mo73568r1() ? (int) interfaceC15635dMo73562t1.getLong(0) : 0;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: q */
    public static long m81930q(C16118l3 c16118l3, C16517p c16517p, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        return c16118l3.f85043b.m6500e(interfaceC15633b, c16517p);
    }

    /* JADX INFO: renamed from: r */
    public static List m81931r(String str, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, MessageBundle.TITLE_ENTRY);
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "createTime");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "duration");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "audioFilePath");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "sourceLanguage");
            int iM76545c7 = C14767k.m76545c(interfaceC15635dMo73562t1, "targetLanguage");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16517p(interfaceC15635dMo73562t1.getLong(iM76545c), interfaceC15635dMo73562t1.mo73565a1(iM76545c2), interfaceC15635dMo73562t1.getLong(iM76545c3), interfaceC15635dMo73562t1.getLong(iM76545c4), interfaceC15635dMo73562t1.mo73565a1(iM76545c5), interfaceC15635dMo73562t1.mo73565a1(iM76545c6), interfaceC15635dMo73562t1.mo73565a1(iM76545c7)));
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    @Override // ml.InterfaceC16028b3
    /* JADX INFO: renamed from: b */
    public Object mo81730b(final long j10, final String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        final String str2 = "UPDATE interpretation_history SET title = ? WHERE id = ?";
        Object objM76510f = C14758b.m76510f(this.f85042a, false, true, new InterfaceC16567l() { // from class: ml.j3
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16118l3.m81924k(str2, str, j10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16028b3
    /* JADX INFO: renamed from: c */
    public InterfaceC2026d<List<C16517p>> mo81731c() {
        final String str = "SELECT * FROM interpretation_history ORDER BY createTime DESC";
        return C13861k.m73575a(this.f85042a, false, new String[]{"interpretation_history"}, new InterfaceC16567l() { // from class: ml.c3
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16118l3.m81931r(str, (InterfaceC15633b) obj);
            }
        });
    }

    @Override // ml.InterfaceC16028b3
    /* JADX INFO: renamed from: d */
    public Object mo81732d(final long j10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        final String str = "DELETE FROM interpretation_history WHERE id = ?";
        Object objM76510f = C14758b.m76510f(this.f85042a, false, true, new InterfaceC16567l() { // from class: ml.k3
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16118l3.m81923a(str, j10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16028b3
    /* JADX INFO: renamed from: e */
    public Object mo81733e(InterfaceC2014e<? super Integer> interfaceC2014e) {
        final String str = "SELECT COUNT(*) FROM interpretation_history";
        return C14758b.m76510f(this.f85042a, true, false, new InterfaceC16567l() { // from class: ml.f3
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return Integer.valueOf(C16118l3.m81929p(str, (InterfaceC15633b) obj));
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16028b3
    /* JADX INFO: renamed from: f */
    public Object mo81734f(final long j10, InterfaceC2014e<? super C16517p> interfaceC2014e) {
        final String str = "SELECT * FROM interpretation_history WHERE id = ?";
        return C14758b.m76510f(this.f85042a, true, false, new InterfaceC16567l() { // from class: ml.h3
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16118l3.m81928o(str, j10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16028b3
    /* JADX INFO: renamed from: g */
    public Object mo81735g(final C16517p c16517p, InterfaceC2014e<? super Long> interfaceC2014e) {
        return C14758b.m76510f(this.f85042a, false, true, new InterfaceC16567l() { // from class: ml.e3
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return Long.valueOf(C16118l3.m81930q(this.f84862a, c16517p, (InterfaceC15633b) obj));
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16028b3
    /* JADX INFO: renamed from: h */
    public Object mo81736h(final long j10, InterfaceC2014e<? super List<C16518q>> interfaceC2014e) {
        final String str = "SELECT * FROM interpretation_subtitle WHERE historyId = ? ORDER BY sequenceNumber ASC";
        return C14758b.m76510f(this.f85042a, true, false, new InterfaceC16567l() { // from class: ml.g3
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16118l3.m81927n(str, j10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16028b3
    /* JADX INFO: renamed from: i */
    public Object mo81737i(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        final String str = "DELETE FROM interpretation_history";
        Object objM76510f = C14758b.m76510f(this.f85042a, false, true, new InterfaceC16567l() { // from class: ml.i3
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16118l3.m81926m(str, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16028b3
    /* JADX INFO: renamed from: j */
    public Object mo81738j(final List<C16518q> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f85042a, false, true, new InterfaceC16567l() { // from class: ml.d3
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16118l3.m81925l(this.f84833a, list, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: ml.l3$c */
    public static final class c {
        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m81934a() {
            return C20803r.m97725l();
        }

        public c() {
        }
    }
}
