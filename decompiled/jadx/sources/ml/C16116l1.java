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
import nl.C16509h;
import no.InterfaceC16567l;
import org.bouncycastle.i18n.TextBundle;
import p035bp.InterfaceC2026d;
import p346g5.C13861k;
import p406j5.C14758b;
import p406j5.C14766j;
import p406j5.C14767k;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p739xn.C20221e0;
import p765yn.C20803r;

/* JADX INFO: renamed from: ml.l1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16116l1 implements InterfaceC16071g1 {

    /* JADX INFO: renamed from: d */
    public static final c f85030d = new c(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f85031a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16509h> f85032b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1192e<C16509h> f85033c;

    /* JADX INFO: renamed from: ml.l1$a */
    public static final class a extends AbstractC1196g<C16509h> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR REPLACE INTO `ChatMessageEntity` (`id`,`text`,`sender`,`timestamp`,`msgType`,`userID`,`filePath`,`chatId`,`aiType`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16509h c16509h) {
            interfaceC15635d.getClass();
            c16509h.getClass();
            interfaceC15635d.mo73567i(1, c16509h.m82986f());
            interfaceC15635d.mo73563G(2, c16509h.m82989i());
            interfaceC15635d.mo73567i(3, c16509h.m82988h());
            interfaceC15635d.mo73567i(4, c16509h.m82990j());
            interfaceC15635d.mo73567i(5, c16509h.m82987g());
            String strM82991k = c16509h.m82991k();
            if (strM82991k == null) {
                interfaceC15635d.mo73569s(6);
            } else {
                interfaceC15635d.mo73563G(6, strM82991k);
            }
            String strM82985e = c16509h.m82985e();
            if (strM82985e == null) {
                interfaceC15635d.mo73569s(7);
            } else {
                interfaceC15635d.mo73563G(7, strM82985e);
            }
            String strM82984d = c16509h.m82984d();
            if (strM82984d == null) {
                interfaceC15635d.mo73569s(8);
            } else {
                interfaceC15635d.mo73563G(8, strM82984d);
            }
            interfaceC15635d.mo73567i(9, c16509h.m82983c());
        }
    }

    /* JADX INFO: renamed from: ml.l1$b */
    public static final class b extends AbstractC1192e<C16509h> {
        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: b */
        public String mo6485b() {
            return "DELETE FROM `ChatMessageEntity` WHERE `id` = ?";
        }

        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo6484a(InterfaceC15635d interfaceC15635d, C16509h c16509h) {
            interfaceC15635d.getClass();
            c16509h.getClass();
            interfaceC15635d.mo73567i(1, c16509h.m82986f());
        }
    }

    public C16116l1(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f85031a = abstractC1189c0;
        this.f85032b = new a();
        this.f85033c = new b();
    }

    /* JADX INFO: renamed from: e */
    public static C20221e0 m81908e(C16116l1 c16116l1, C16509h c16509h, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16116l1.f85032b.m6499d(interfaceC15633b, c16509h);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: f */
    public static int m81909f(String str, String str2, String str3, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73563G(2, str3);
            interfaceC15635dMo73562t1.mo73568r1();
            return C14766j.m76542b(interfaceC15633b);
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: g */
    public static List m81910g(String str, String str2, int i10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, i10);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, TextBundle.TEXT_ENTRY);
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "sender");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "timestamp");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "msgType");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "userID");
            int iM76545c7 = C14767k.m76545c(interfaceC15635dMo73562t1, "filePath");
            int iM76545c8 = C14767k.m76545c(interfaceC15635dMo73562t1, "chatId");
            int iM76545c9 = C14767k.m76545c(interfaceC15635dMo73562t1, "aiType");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                int i11 = iM76545c2;
                int i12 = iM76545c3;
                arrayList.add(new C16509h((int) interfaceC15635dMo73562t1.getLong(iM76545c), interfaceC15635dMo73562t1.mo73565a1(iM76545c2), (int) interfaceC15635dMo73562t1.getLong(iM76545c3), interfaceC15635dMo73562t1.getLong(iM76545c4), (int) interfaceC15635dMo73562t1.getLong(iM76545c5), interfaceC15635dMo73562t1.isNull(iM76545c6) ? null : interfaceC15635dMo73562t1.mo73565a1(iM76545c6), interfaceC15635dMo73562t1.isNull(iM76545c7) ? null : interfaceC15635dMo73562t1.mo73565a1(iM76545c7), interfaceC15635dMo73562t1.isNull(iM76545c8) ? null : interfaceC15635dMo73562t1.mo73565a1(iM76545c8), (int) interfaceC15635dMo73562t1.getLong(iM76545c9)));
                iM76545c2 = i11;
                iM76545c3 = i12;
            }
            return arrayList;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: h */
    public static int m81911h(String str, int i10, String str2, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73567i(1, i10);
            if (str2 == null) {
                interfaceC15635dMo73562t1.mo73569s(2);
            } else {
                interfaceC15635dMo73562t1.mo73563G(2, str2);
            }
            interfaceC15635dMo73562t1.mo73568r1();
            return C14766j.m76542b(interfaceC15633b);
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    @Override // ml.InterfaceC16071g1
    /* JADX INFO: renamed from: a */
    public Object mo81834a(final C16509h c16509h, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f85031a, false, true, new InterfaceC16567l() { // from class: ml.i1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16116l1.m81908e(this.f84961a, c16509h, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16071g1
    /* JADX INFO: renamed from: b */
    public Object mo81835b(final int i10, final String str, InterfaceC2014e<? super Integer> interfaceC2014e) {
        final String str2 = "DELETE FROM ChatMessageEntity WHERE sender = ? AND chatId = ?";
        return C14758b.m76510f(this.f85031a, false, true, new InterfaceC16567l() { // from class: ml.k1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return Integer.valueOf(C16116l1.m81911h(str2, i10, str, (InterfaceC15633b) obj));
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16071g1
    /* JADX INFO: renamed from: c */
    public InterfaceC2026d<List<C16509h>> mo81836c(final String str, final int i10) {
        str.getClass();
        final String str2 = "SELECT * FROM ChatMessageEntity WHERE userID = ? AND aiType = ? ORDER BY timestamp DESC";
        return C13861k.m73575a(this.f85031a, false, new String[]{"ChatMessageEntity"}, new InterfaceC16567l() { // from class: ml.h1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16116l1.m81910g(str2, str, i10, (InterfaceC15633b) obj);
            }
        });
    }

    @Override // ml.InterfaceC16071g1
    /* JADX INFO: renamed from: d */
    public Object mo81837d(final String str, final String str2, InterfaceC2014e<? super Integer> interfaceC2014e) {
        final String str3 = "UPDATE ChatMessageEntity \n        SET chatId = ? \n        WHERE id = (SELECT id FROM ChatMessageEntity \n                    WHERE userID = ? AND sender = 1 \n                    ORDER BY timestamp DESC LIMIT 1)";
        return C14758b.m76510f(this.f85031a, false, true, new InterfaceC16567l() { // from class: ml.j1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return Integer.valueOf(C16116l1.m81909f(str3, str2, str, (InterfaceC15633b) obj));
            }
        }, interfaceC2014e);
    }

    /* JADX INFO: renamed from: ml.l1$c */
    public static final class c {
        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m81914a() {
            return C20803r.m97725l();
        }

        public c() {
        }
    }
}
