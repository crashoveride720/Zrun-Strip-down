package ml;

import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1192e;
import androidx.room.AbstractC1196g;
import bo.InterfaceC2014e;
import co.C2524c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.reflect.InterfaceC15538d;
import nl.C16504d0;
import no.InterfaceC16567l;
import p035bp.InterfaceC2026d;
import p346g5.C13861k;
import p406j5.C14758b;
import p406j5.C14767k;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p739xn.C20221e0;
import p765yn.C20803r;

/* JADX INFO: renamed from: ml.g7 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16077g7 implements InterfaceC16041c7 {

    /* JADX INFO: renamed from: d */
    public static final c f84920d = new c(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f84921a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16504d0> f84922b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1192e<C16504d0> f84923c;

    /* JADX INFO: renamed from: ml.g7$a */
    public static final class a extends AbstractC1196g<C16504d0> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR ABORT INTO `VideoDialEntity` (`id`,`mac`,`aviFilePath`,`mp4FilePath`,`time`) VALUES (nullif(?, 0),?,?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16504d0 c16504d0) {
            interfaceC15635d.getClass();
            c16504d0.getClass();
            interfaceC15635d.mo73567i(1, c16504d0.m82952b());
            interfaceC15635d.mo73563G(2, c16504d0.m82953c());
            interfaceC15635d.mo73563G(3, c16504d0.m82951a());
            interfaceC15635d.mo73563G(4, c16504d0.m82954d());
            interfaceC15635d.mo73567i(5, c16504d0.m82955e());
        }
    }

    /* JADX INFO: renamed from: ml.g7$b */
    public static final class b extends AbstractC1192e<C16504d0> {
        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: b */
        public String mo6485b() {
            return "DELETE FROM `VideoDialEntity` WHERE `id` = ?";
        }

        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo6484a(InterfaceC15635d interfaceC15635d, C16504d0 c16504d0) {
            interfaceC15635d.getClass();
            c16504d0.getClass();
            interfaceC15635d.mo73567i(1, c16504d0.m82952b());
        }
    }

    public C16077g7(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f84921a = abstractC1189c0;
        this.f84922b = new a();
        this.f84923c = new b();
    }

    /* JADX INFO: renamed from: d */
    public static List m81854d(String str, String str2, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "mac");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "aviFilePath");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "mp4FilePath");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "time");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16504d0((int) interfaceC15635dMo73562t1.getLong(iM76545c), interfaceC15635dMo73562t1.mo73565a1(iM76545c2), interfaceC15635dMo73562t1.mo73565a1(iM76545c3), interfaceC15635dMo73562t1.mo73565a1(iM76545c4), interfaceC15635dMo73562t1.getLong(iM76545c5)));
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: e */
    public static C20221e0 m81855e(C16077g7 c16077g7, C16504d0 c16504d0, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16077g7.f84923c.m6486c(interfaceC15633b, c16504d0);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: f */
    public static C20221e0 m81856f(C16077g7 c16077g7, C16504d0 c16504d0, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16077g7.f84922b.m6499d(interfaceC15633b, c16504d0);
        return C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16041c7
    /* JADX INFO: renamed from: a */
    public InterfaceC2026d<List<C16504d0>> mo81758a(final String str) {
        str.getClass();
        final String str2 = "SELECT * FROM VideoDialEntity WHERE mac = ? ORDER BY time DESC";
        return C13861k.m73575a(this.f84921a, false, new String[]{"VideoDialEntity"}, new InterfaceC16567l() { // from class: ml.d7
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16077g7.m81854d(str2, str, (InterfaceC15633b) obj);
            }
        });
    }

    @Override // ml.InterfaceC16041c7
    /* JADX INFO: renamed from: b */
    public Object mo81759b(final C16504d0 c16504d0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f84921a, false, true, new InterfaceC16567l() { // from class: ml.f7
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16077g7.m81855e(this.f84894a, c16504d0, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16041c7
    /* JADX INFO: renamed from: c */
    public Object mo81760c(final C16504d0 c16504d0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f84921a, false, true, new InterfaceC16567l() { // from class: ml.e7
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16077g7.m81856f(this.f84871a, c16504d0, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: ml.g7$c */
    public static final class c {
        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m81859a() {
            return C20803r.m97725l();
        }

        public c() {
        }
    }
}
