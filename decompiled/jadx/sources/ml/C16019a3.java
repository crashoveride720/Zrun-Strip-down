package ml;

import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1196g;
import bo.InterfaceC2014e;
import co.C2524c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.reflect.InterfaceC15538d;
import nl.C16516o;
import no.InterfaceC16567l;
import p406j5.C14758b;
import p406j5.C14767k;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p739xn.C20221e0;
import p765yn.C20803r;

/* JADX INFO: renamed from: ml.a3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16019a3 implements InterfaceC16197v2 {

    /* JADX INFO: renamed from: c */
    public static final b f84768c = new b(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f84769a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16516o> f84770b;

    /* JADX INFO: renamed from: ml.a3$a */
    public static final class a extends AbstractC1196g<C16516o> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR ABORT INTO `ImportedTrackEntity` (`id`,`name`,`sourceFormat`,`pointCount`,`pointsJson`,`importTime`) VALUES (nullif(?, 0),?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16516o c16516o) {
            interfaceC15635d.getClass();
            c16516o.getClass();
            interfaceC15635d.mo73567i(1, c16516o.m83035a());
            interfaceC15635d.mo73563G(2, c16516o.m83037c());
            interfaceC15635d.mo73563G(3, c16516o.m83040f());
            interfaceC15635d.mo73567i(4, c16516o.m83038d());
            interfaceC15635d.mo73563G(5, c16516o.m83039e());
            interfaceC15635d.mo73567i(6, c16516o.m83036b());
        }
    }

    public C16019a3(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f84769a = abstractC1189c0;
        this.f84770b = new a();
    }

    /* JADX INFO: renamed from: e */
    public static C20221e0 m81688e(String str, int i10, InterfaceC15633b interfaceC15633b) {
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

    /* JADX INFO: renamed from: f */
    public static long m81689f(C16019a3 c16019a3, C16516o c16516o, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        return c16019a3.f84770b.m6500e(interfaceC15633b, c16516o);
    }

    /* JADX INFO: renamed from: g */
    public static List m81690g(String str, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "name");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "sourceFormat");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "pointCount");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "pointsJson");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "importTime");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16516o((int) interfaceC15635dMo73562t1.getLong(iM76545c), interfaceC15635dMo73562t1.mo73565a1(iM76545c2), interfaceC15635dMo73562t1.mo73565a1(iM76545c3), (int) interfaceC15635dMo73562t1.getLong(iM76545c4), interfaceC15635dMo73562t1.mo73565a1(iM76545c5), interfaceC15635dMo73562t1.getLong(iM76545c6)));
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: h */
    public static C16516o m81691h(String str, int i10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73567i(1, i10);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C16516o((int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "id")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "name")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "sourceFormat")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "pointCount")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "pointsJson")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "importTime"))) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    @Override // ml.InterfaceC16197v2
    /* JADX INFO: renamed from: a */
    public Object mo81692a(final int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        final String str = "DELETE FROM ImportedTrackEntity WHERE id = ?";
        Object objM76510f = C14758b.m76510f(this.f84769a, false, true, new InterfaceC16567l() { // from class: ml.z2
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16019a3.m81688e(str, i10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16197v2
    /* JADX INFO: renamed from: b */
    public Object mo81693b(InterfaceC2014e<? super List<C16516o>> interfaceC2014e) {
        final String str = "SELECT * FROM ImportedTrackEntity ORDER BY importTime DESC";
        return C14758b.m76510f(this.f84769a, true, false, new InterfaceC16567l() { // from class: ml.w2
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16019a3.m81690g(str, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16197v2
    /* JADX INFO: renamed from: c */
    public Object mo81694c(final C16516o c16516o, InterfaceC2014e<? super Long> interfaceC2014e) {
        return C14758b.m76510f(this.f84769a, false, true, new InterfaceC16567l() { // from class: ml.x2
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return Long.valueOf(C16019a3.m81689f(this.f85342a, c16516o, (InterfaceC15633b) obj));
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16197v2
    /* JADX INFO: renamed from: d */
    public Object mo81695d(final int i10, InterfaceC2014e<? super C16516o> interfaceC2014e) {
        final String str = "SELECT * FROM ImportedTrackEntity WHERE id = ?";
        return C14758b.m76510f(this.f84769a, true, false, new InterfaceC16567l() { // from class: ml.y2
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16019a3.m81691h(str, i10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    /* JADX INFO: renamed from: ml.a3$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m81697a() {
            return C20803r.m97725l();
        }

        public b() {
        }
    }
}
