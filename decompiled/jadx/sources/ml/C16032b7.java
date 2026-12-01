package ml;

import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1196g;
import bo.InterfaceC2014e;
import co.C2524c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.reflect.InterfaceC15538d;
import nl.C16502c0;
import no.InterfaceC16567l;
import p035bp.InterfaceC2026d;
import p346g5.C13861k;
import p406j5.C14758b;
import p406j5.C14767k;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p739xn.C20221e0;
import p765yn.C20803r;

/* JADX INFO: renamed from: ml.b7 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16032b7 implements InterfaceC16225y6 {

    /* JADX INFO: renamed from: c */
    public static final b f84803c = new b(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f84804a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16502c0> f84805b;

    /* JADX INFO: renamed from: ml.b7$a */
    public static final class a extends AbstractC1196g<C16502c0> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR REPLACE INTO `UserInfoEntity` (`id`,`sex`,`age`,`height`,`weight`,`birthDay`) VALUES (nullif(?, 0),?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16502c0 c16502c0) {
            interfaceC15635d.getClass();
            c16502c0.getClass();
            interfaceC15635d.mo73567i(1, c16502c0.m82937d());
            interfaceC15635d.mo73567i(2, c16502c0.m82938e());
            interfaceC15635d.mo73567i(3, c16502c0.m82934a());
            interfaceC15635d.mo73567i(4, c16502c0.m82936c());
            interfaceC15635d.mo73567i(5, c16502c0.m82939f());
            interfaceC15635d.mo73563G(6, c16502c0.m82935b());
        }
    }

    public C16032b7(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f84804a = abstractC1189c0;
        this.f84805b = new a();
    }

    /* JADX INFO: renamed from: c */
    public static C20221e0 m81749c(C16032b7 c16032b7, C16502c0 c16502c0, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16032b7.f84805b.m6499d(interfaceC15633b, c16502c0);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: d */
    public static List m81750d(String str, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "sex");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "age");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "height");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "weight");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "birthDay");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16502c0((int) interfaceC15635dMo73562t1.getLong(iM76545c), (int) interfaceC15635dMo73562t1.getLong(iM76545c2), (int) interfaceC15635dMo73562t1.getLong(iM76545c3), (int) interfaceC15635dMo73562t1.getLong(iM76545c4), (int) interfaceC15635dMo73562t1.getLong(iM76545c5), interfaceC15635dMo73562t1.mo73565a1(iM76545c6)));
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    @Override // ml.InterfaceC16225y6
    /* JADX INFO: renamed from: a */
    public Object mo81751a(final C16502c0 c16502c0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f84804a, false, true, new InterfaceC16567l() { // from class: ml.a7
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16032b7.m81749c(this.f84786a, c16502c0, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16225y6
    /* JADX INFO: renamed from: b */
    public InterfaceC2026d<List<C16502c0>> mo81752b() {
        final String str = "SELECT * FROM UserInfoEntity";
        return C13861k.m73575a(this.f84804a, false, new String[]{"UserInfoEntity"}, new InterfaceC16567l() { // from class: ml.z6
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16032b7.m81750d(str, (InterfaceC15633b) obj);
            }
        });
    }

    /* JADX INFO: renamed from: ml.b7$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m81754a() {
            return C20803r.m97725l();
        }

        public b() {
        }
    }
}
