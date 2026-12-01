package ml;

import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1196g;
import bo.InterfaceC2014e;
import co.C2524c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.reflect.InterfaceC15538d;
import nl.C16512k;
import no.InterfaceC16567l;
import p406j5.C14758b;
import p406j5.C14766j;
import p406j5.C14767k;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p739xn.C20221e0;
import p765yn.C20803r;

/* JADX INFO: renamed from: ml.b2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16027b2 implements InterfaceC16204w1 {

    /* JADX INFO: renamed from: c */
    public static final b f84794c = new b(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f84795a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16512k> f84796b;

    /* JADX INFO: renamed from: ml.b2$a */
    public static final class a extends AbstractC1196g<C16512k> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR REPLACE INTO `DetailsDial` (`id`,`deviceNum`,`dialNum`,`dialId`,`platform`,`previewUrl`,`binUrl`,`binSize`,`categoryName`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16512k c16512k) {
            interfaceC15635d.getClass();
            c16512k.getClass();
            interfaceC15635d.mo73567i(1, c16512k.m83011g());
            interfaceC15635d.mo73563G(2, c16512k.m83008d());
            interfaceC15635d.mo73563G(3, c16512k.m83010f());
            interfaceC15635d.mo73563G(4, c16512k.m83009e());
            interfaceC15635d.mo73567i(5, c16512k.m83012h());
            interfaceC15635d.mo73563G(6, c16512k.m83013i());
            interfaceC15635d.mo73563G(7, c16512k.m83006b());
            interfaceC15635d.mo73567i(8, c16512k.m83005a());
            interfaceC15635d.mo73563G(9, c16512k.m83007c());
        }
    }

    public C16027b2(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f84795a = abstractC1189c0;
        this.f84796b = new a();
    }

    /* JADX INFO: renamed from: e */
    public static List m81720e(String str, String str2, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "deviceNum");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "dialNum");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "dialId");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "platform");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "previewUrl");
            int iM76545c7 = C14767k.m76545c(interfaceC15635dMo73562t1, "binUrl");
            int iM76545c8 = C14767k.m76545c(interfaceC15635dMo73562t1, "binSize");
            int iM76545c9 = C14767k.m76545c(interfaceC15635dMo73562t1, "categoryName");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16512k((int) interfaceC15635dMo73562t1.getLong(iM76545c), interfaceC15635dMo73562t1.mo73565a1(iM76545c2), interfaceC15635dMo73562t1.mo73565a1(iM76545c3), interfaceC15635dMo73562t1.mo73565a1(iM76545c4), (int) interfaceC15635dMo73562t1.getLong(iM76545c5), interfaceC15635dMo73562t1.mo73565a1(iM76545c6), interfaceC15635dMo73562t1.mo73565a1(iM76545c7), (int) interfaceC15635dMo73562t1.getLong(iM76545c8), interfaceC15635dMo73562t1.mo73565a1(iM76545c9)));
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m81721f(String str, String str2, String str3, int i10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73563G(2, str3);
            interfaceC15635dMo73562t1.mo73567i(3, i10);
            interfaceC15635dMo73562t1.mo73568r1();
            return C14766j.m76542b(interfaceC15633b);
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: g */
    public static C20221e0 m81722g(C16027b2 c16027b2, C16512k c16512k, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16027b2.f84796b.m6499d(interfaceC15633b, c16512k);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: h */
    public static C20221e0 m81723h(C16027b2 c16027b2, List list, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16027b2.f84796b.m6498c(interfaceC15633b, list);
        return C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16204w1
    /* JADX INFO: renamed from: a */
    public Object mo81724a(final List<C16512k> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f84795a, false, true, new InterfaceC16567l() { // from class: ml.z1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16027b2.m81723h(this.f85394a, list, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16204w1
    /* JADX INFO: renamed from: b */
    public Object mo81725b(final String str, final String str2, final int i10, InterfaceC2014e<? super Integer> interfaceC2014e) {
        final String str3 = "DELETE FROM DetailsDial WHERE deviceNum = ? AND dialId = ? AND platform = ?";
        return C14758b.m76510f(this.f84795a, false, true, new InterfaceC16567l() { // from class: ml.a2
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return Integer.valueOf(C16027b2.m81721f(str3, str, str2, i10, (InterfaceC15633b) obj));
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16204w1
    /* JADX INFO: renamed from: c */
    public Object mo81726c(final String str, InterfaceC2014e<? super List<C16512k>> interfaceC2014e) {
        final String str2 = "SELECT * FROM DetailsDial WHERE deviceNum = ?";
        return C14758b.m76510f(this.f84795a, true, false, new InterfaceC16567l() { // from class: ml.x1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16027b2.m81720e(str2, str, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16204w1
    /* JADX INFO: renamed from: d */
    public Object mo81727d(final C16512k c16512k, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f84795a, false, true, new InterfaceC16567l() { // from class: ml.y1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16027b2.m81722g(this.f85370a, c16512k, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: ml.b2$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m81729a() {
            return C20803r.m97725l();
        }

        public b() {
        }
    }
}
