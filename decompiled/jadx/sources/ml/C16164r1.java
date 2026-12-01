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
import nl.C16510i;
import no.InterfaceC16567l;
import p035bp.InterfaceC2026d;
import p346g5.C13861k;
import p406j5.C14758b;
import p406j5.C14767k;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p739xn.C20221e0;
import p765yn.C20803r;

/* JADX INFO: renamed from: ml.r1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16164r1 implements InterfaceC16124m1 {

    /* JADX INFO: renamed from: d */
    public static final c f85192d = new c(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f85193a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16510i> f85194b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1192e<C16510i> f85195c;

    /* JADX INFO: renamed from: ml.r1$a */
    public static final class a extends AbstractC1196g<C16510i> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR ABORT INTO `ContactEntity` (`id`,`name`,`phone`) VALUES (nullif(?, 0),?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16510i c16510i) {
            interfaceC15635d.getClass();
            c16510i.getClass();
            interfaceC15635d.mo73567i(1, c16510i.m82992a());
            interfaceC15635d.mo73563G(2, c16510i.m82993b());
            interfaceC15635d.mo73563G(3, c16510i.m82994c());
        }
    }

    /* JADX INFO: renamed from: ml.r1$b */
    public static final class b extends AbstractC1192e<C16510i> {
        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: b */
        public String mo6485b() {
            return "DELETE FROM `ContactEntity` WHERE `id` = ?";
        }

        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo6484a(InterfaceC15635d interfaceC15635d, C16510i c16510i) {
            interfaceC15635d.getClass();
            c16510i.getClass();
            interfaceC15635d.mo73567i(1, c16510i.m82992a());
        }
    }

    public C16164r1(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f85193a = abstractC1189c0;
        this.f85194b = new a();
        this.f85195c = new b();
    }

    /* JADX INFO: renamed from: e */
    public static List m82031e(String str, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "name");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "phone");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16510i((int) interfaceC15635dMo73562t1.getLong(iM76545c), interfaceC15635dMo73562t1.mo73565a1(iM76545c2), interfaceC15635dMo73562t1.mo73565a1(iM76545c3)));
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public static List m82032f(String str, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "name");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "phone");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16510i((int) interfaceC15635dMo73562t1.getLong(iM76545c), interfaceC15635dMo73562t1.mo73565a1(iM76545c2), interfaceC15635dMo73562t1.mo73565a1(iM76545c3)));
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public static C20221e0 m82033g(C16164r1 c16164r1, C16510i c16510i, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16164r1.f85195c.m6486c(interfaceC15633b, c16510i);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: h */
    public static C20221e0 m82034h(C16164r1 c16164r1, List list, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16164r1.f85194b.m6498c(interfaceC15633b, list);
        return C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16124m1
    /* JADX INFO: renamed from: a */
    public Object mo81935a(final List<C16510i> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f85193a, false, true, new InterfaceC16567l() { // from class: ml.n1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16164r1.m82034h(this.f85084a, list, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16124m1
    /* JADX INFO: renamed from: b */
    public InterfaceC2026d<List<C16510i>> mo81936b() {
        final String str = "SELECT * FROM ContactEntity";
        return C13861k.m73575a(this.f85193a, false, new String[]{"ContactEntity"}, new InterfaceC16567l() { // from class: ml.o1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16164r1.m82032f(str, (InterfaceC15633b) obj);
            }
        });
    }

    @Override // ml.InterfaceC16124m1
    /* JADX INFO: renamed from: c */
    public Object mo81937c(final C16510i c16510i, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f85193a, false, true, new InterfaceC16567l() { // from class: ml.q1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16164r1.m82033g(this.f85168a, c16510i, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16124m1
    /* JADX INFO: renamed from: d */
    public Object mo81938d(InterfaceC2014e<? super List<C16510i>> interfaceC2014e) {
        final String str = "SELECT * FROM ContactEntity";
        return C14758b.m76510f(this.f85193a, true, false, new InterfaceC16567l() { // from class: ml.p1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16164r1.m82031e(str, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    /* JADX INFO: renamed from: ml.r1$c */
    public static final class c {
        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m82037a() {
            return C20803r.m97725l();
        }

        public c() {
        }
    }
}
