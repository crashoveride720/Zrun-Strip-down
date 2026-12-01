package ml;

import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1196g;
import bo.InterfaceC2014e;
import co.C2524c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.reflect.InterfaceC15538d;
import nl.C16511j;
import no.InterfaceC16567l;
import org.bouncycastle.i18n.TextBundle;
import p035bp.InterfaceC2026d;
import p346g5.C13861k;
import p406j5.C14758b;
import p406j5.C14767k;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p739xn.C20221e0;
import p765yn.C20803r;

/* JADX INFO: renamed from: ml.v1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16196v1 implements InterfaceC16172s1 {

    /* JADX INFO: renamed from: c */
    public static final b f85290c = new b(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f85291a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16511j> f85292b;

    /* JADX INFO: renamed from: ml.v1$a */
    public static final class a extends AbstractC1196g<C16511j> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR REPLACE INTO `danmaku_history` (`id`,`mac`,`text`,`duration`,`fontSize`,`fontColor`,`backgroundColor`,`previewPath`,`pushPath`,`time`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16511j c16511j) {
            interfaceC15635d.getClass();
            c16511j.getClass();
            interfaceC15635d.mo73567i(1, c16511j.m82999e());
            interfaceC15635d.mo73563G(2, c16511j.m83000f());
            interfaceC15635d.mo73563G(3, c16511j.m83003i());
            interfaceC15635d.mo73567i(4, c16511j.m82996b());
            interfaceC15635d.mo73567i(5, c16511j.m82998d());
            interfaceC15635d.mo73567i(6, c16511j.m82997c());
            interfaceC15635d.mo73567i(7, c16511j.m82995a());
            interfaceC15635d.mo73563G(8, c16511j.m83001g());
            interfaceC15635d.mo73563G(9, c16511j.m83002h());
            interfaceC15635d.mo73567i(10, c16511j.m83004j());
        }
    }

    public C16196v1(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f85291a = abstractC1189c0;
        this.f85292b = new a();
    }

    /* JADX INFO: renamed from: c */
    public static List m82078c(String str, String str2, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "mac");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, TextBundle.TEXT_ENTRY);
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "duration");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "fontSize");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "fontColor");
            int iM76545c7 = C14767k.m76545c(interfaceC15635dMo73562t1, "backgroundColor");
            int iM76545c8 = C14767k.m76545c(interfaceC15635dMo73562t1, "previewPath");
            int iM76545c9 = C14767k.m76545c(interfaceC15635dMo73562t1, "pushPath");
            int iM76545c10 = C14767k.m76545c(interfaceC15635dMo73562t1, "time");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                int i10 = iM76545c2;
                int i11 = iM76545c3;
                arrayList.add(new C16511j(interfaceC15635dMo73562t1.getLong(iM76545c), interfaceC15635dMo73562t1.mo73565a1(iM76545c2), interfaceC15635dMo73562t1.mo73565a1(iM76545c3), (int) interfaceC15635dMo73562t1.getLong(iM76545c4), (int) interfaceC15635dMo73562t1.getLong(iM76545c5), (int) interfaceC15635dMo73562t1.getLong(iM76545c6), (int) interfaceC15635dMo73562t1.getLong(iM76545c7), interfaceC15635dMo73562t1.mo73565a1(iM76545c8), interfaceC15635dMo73562t1.mo73565a1(iM76545c9), interfaceC15635dMo73562t1.getLong(iM76545c10)));
                iM76545c2 = i10;
                iM76545c3 = i11;
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public static C20221e0 m82079d(String str, long j10, InterfaceC15633b interfaceC15633b) {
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

    @Override // ml.InterfaceC16172s1
    /* JADX INFO: renamed from: a */
    public Object mo82038a(final long j10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        final String str = "DELETE FROM danmaku_history WHERE id = ?";
        Object objM76510f = C14758b.m76510f(this.f85291a, false, true, new InterfaceC16567l() { // from class: ml.u1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16196v1.m82079d(str, j10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16172s1
    /* JADX INFO: renamed from: b */
    public InterfaceC2026d<List<C16511j>> mo82039b(final String str) {
        str.getClass();
        final String str2 = "SELECT * FROM danmaku_history WHERE mac = ? ORDER BY time DESC";
        return C13861k.m73575a(this.f85291a, false, new String[]{"danmaku_history"}, new InterfaceC16567l() { // from class: ml.t1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16196v1.m82078c(str2, str, (InterfaceC15633b) obj);
            }
        });
    }

    /* JADX INFO: renamed from: ml.v1$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m82081a() {
            return C20803r.m97725l();
        }

        public b() {
        }
    }
}
