package ml;

import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1196g;
import bo.InterfaceC2014e;
import co.C2524c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.reflect.InterfaceC15538d;
import nl.C16497a;
import no.InterfaceC16567l;
import p035bp.InterfaceC2026d;
import p346g5.C13861k;
import p406j5.C14758b;
import p406j5.C14767k;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p739xn.C20221e0;
import p765yn.C20803r;

/* JADX INFO: renamed from: ml.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C16051e implements InterfaceC16015a {

    /* JADX INFO: renamed from: c */
    public static final b f84847c = new b(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f84848a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16497a> f84849b;

    /* JADX INFO: renamed from: ml.e$a */
    public static final class a extends AbstractC1196g<C16497a> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR ABORT INTO `AiDialHistoryEntity` (`id`,`mac`,`time`,`path`,`styleID`) VALUES (nullif(?, 0),?,?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16497a c16497a) {
            interfaceC15635d.getClass();
            c16497a.getClass();
            interfaceC15635d.mo73567i(1, c16497a.m82899a());
            interfaceC15635d.mo73563G(2, c16497a.m82900b());
            interfaceC15635d.mo73567i(3, c16497a.m82903e());
            interfaceC15635d.mo73563G(4, c16497a.m82901c());
            String strM82902d = c16497a.m82902d();
            if (strM82902d == null) {
                interfaceC15635d.mo73569s(5);
            } else {
                interfaceC15635d.mo73563G(5, strM82902d);
            }
        }
    }

    public C16051e(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f84848a = abstractC1189c0;
        this.f84849b = new a();
    }

    /* JADX INFO: renamed from: d */
    public static List m81761d(String str, String str2, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "mac");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "time");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "path");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "styleID");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16497a((int) interfaceC15635dMo73562t1.getLong(iM76545c), interfaceC15635dMo73562t1.mo73565a1(iM76545c2), interfaceC15635dMo73562t1.getLong(iM76545c3), interfaceC15635dMo73562t1.mo73565a1(iM76545c4), interfaceC15635dMo73562t1.isNull(iM76545c5) ? null : interfaceC15635dMo73562t1.mo73565a1(iM76545c5)));
            }
            return arrayList;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: e */
    public static C20221e0 m81762e(C16051e c16051e, C16497a c16497a, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16051e.f84849b.m6499d(interfaceC15633b, c16497a);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: f */
    public static List m81763f(String str, String str2, int i10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, i10);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "mac");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "time");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "path");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "styleID");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16497a((int) interfaceC15635dMo73562t1.getLong(iM76545c), interfaceC15635dMo73562t1.mo73565a1(iM76545c2), interfaceC15635dMo73562t1.getLong(iM76545c3), interfaceC15635dMo73562t1.mo73565a1(iM76545c4), interfaceC15635dMo73562t1.isNull(iM76545c5) ? null : interfaceC15635dMo73562t1.mo73565a1(iM76545c5)));
            }
            return arrayList;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    @Override // ml.InterfaceC16015a
    /* JADX INFO: renamed from: a */
    public InterfaceC2026d<List<C16497a>> mo81685a(final String str, final int i10) {
        str.getClass();
        final String str2 = "SELECT * FROM AiDialHistoryEntity WHERE mac = ? ORDER BY time DESC LIMIT ?";
        return C13861k.m73575a(this.f84848a, false, new String[]{"AiDialHistoryEntity"}, new InterfaceC16567l() { // from class: ml.d
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16051e.m81763f(str2, str, i10, (InterfaceC15633b) obj);
            }
        });
    }

    @Override // ml.InterfaceC16015a
    /* JADX INFO: renamed from: b */
    public InterfaceC2026d<List<C16497a>> mo81686b(final String str) {
        str.getClass();
        final String str2 = "SELECT * FROM AiDialHistoryEntity WHERE mac = ? ORDER BY time DESC";
        return C13861k.m73575a(this.f84848a, false, new String[]{"AiDialHistoryEntity"}, new InterfaceC16567l() { // from class: ml.b
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16051e.m81761d(str2, str, (InterfaceC15633b) obj);
            }
        });
    }

    @Override // ml.InterfaceC16015a
    /* JADX INFO: renamed from: c */
    public Object mo81687c(final C16497a c16497a, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f84848a, false, true, new InterfaceC16567l() { // from class: ml.c
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16051e.m81762e(this.f84806a, c16497a, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: ml.e$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m81765a() {
            return C20803r.m97725l();
        }

        public b() {
        }
    }
}
