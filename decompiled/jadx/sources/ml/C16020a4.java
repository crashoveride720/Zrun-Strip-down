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
import nl.C16520s;
import no.InterfaceC16567l;
import p035bp.InterfaceC2026d;
import p346g5.C13861k;
import p406j5.C14758b;
import p406j5.C14767k;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p739xn.C20221e0;
import p765yn.C20803r;

/* JADX INFO: renamed from: ml.a4 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16020a4 implements InterfaceC16190u3 {

    /* JADX INFO: renamed from: e */
    public static final d f84771e = new d(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f84772a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16520s> f84773b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1196g<C16520s> f84774c;

    /* JADX INFO: renamed from: d */
    public final AbstractC1192e<C16520s> f84775d;

    /* JADX INFO: renamed from: ml.a4$a */
    public static final class a extends AbstractC1196g<C16520s> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR REPLACE INTO `MusicEntity` (`id`,`songTitle`,`filePath`,`time`,`isUploaded`,`sourceType`) VALUES (nullif(?, 0),?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16520s c16520s) {
            interfaceC15635d.getClass();
            c16520s.getClass();
            interfaceC15635d.mo73567i(1, c16520s.m83060b());
            interfaceC15635d.mo73563G(2, c16520s.m83061c());
            interfaceC15635d.mo73563G(3, c16520s.m83059a());
            interfaceC15635d.mo73567i(4, c16520s.m83063e());
            interfaceC15635d.mo73567i(5, c16520s.m83064f() ? 1L : 0L);
            interfaceC15635d.mo73567i(6, c16520s.m83062d());
        }
    }

    /* JADX INFO: renamed from: ml.a4$b */
    public static final class b extends AbstractC1196g<C16520s> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR IGNORE INTO `MusicEntity` (`id`,`songTitle`,`filePath`,`time`,`isUploaded`,`sourceType`) VALUES (nullif(?, 0),?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16520s c16520s) {
            interfaceC15635d.getClass();
            c16520s.getClass();
            interfaceC15635d.mo73567i(1, c16520s.m83060b());
            interfaceC15635d.mo73563G(2, c16520s.m83061c());
            interfaceC15635d.mo73563G(3, c16520s.m83059a());
            interfaceC15635d.mo73567i(4, c16520s.m83063e());
            interfaceC15635d.mo73567i(5, c16520s.m83064f() ? 1L : 0L);
            interfaceC15635d.mo73567i(6, c16520s.m83062d());
        }
    }

    /* JADX INFO: renamed from: ml.a4$c */
    public static final class c extends AbstractC1192e<C16520s> {
        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: b */
        public String mo6485b() {
            return "DELETE FROM `MusicEntity` WHERE `id` = ?";
        }

        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo6484a(InterfaceC15635d interfaceC15635d, C16520s c16520s) {
            interfaceC15635d.getClass();
            c16520s.getClass();
            interfaceC15635d.mo73567i(1, c16520s.m83060b());
        }
    }

    public C16020a4(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f84772a = abstractC1189c0;
        this.f84773b = new a();
        this.f84774c = new b();
        this.f84775d = new c();
    }

    /* JADX INFO: renamed from: f */
    public static C20221e0 m81698f(C16020a4 c16020a4, C16520s c16520s, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16020a4.f84775d.m6486c(interfaceC15633b, c16520s);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: g */
    public static List m81699g(String str, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "songTitle");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "filePath");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "time");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "isUploaded");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "sourceType");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16520s((int) interfaceC15635dMo73562t1.getLong(iM76545c), interfaceC15635dMo73562t1.mo73565a1(iM76545c2), interfaceC15635dMo73562t1.mo73565a1(iM76545c3), interfaceC15635dMo73562t1.getLong(iM76545c4), ((int) interfaceC15635dMo73562t1.getLong(iM76545c5)) != 0, (int) interfaceC15635dMo73562t1.getLong(iM76545c6)));
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: h */
    public static C16520s m81700h(String str, String str2, int i10, InterfaceC15633b interfaceC15633b) {
        C16520s c16520s;
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, i10);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "songTitle");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "filePath");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "time");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "isUploaded");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "sourceType");
            if (interfaceC15635dMo73562t1.mo73568r1()) {
                c16520s = new C16520s((int) interfaceC15635dMo73562t1.getLong(iM76545c), interfaceC15635dMo73562t1.mo73565a1(iM76545c2), interfaceC15635dMo73562t1.mo73565a1(iM76545c3), interfaceC15635dMo73562t1.getLong(iM76545c4), ((int) interfaceC15635dMo73562t1.getLong(iM76545c5)) != 0, (int) interfaceC15635dMo73562t1.getLong(iM76545c6));
            } else {
                c16520s = null;
            }
            return c16520s;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: i */
    public static C20221e0 m81701i(C16020a4 c16020a4, C16520s c16520s, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16020a4.f84773b.m6499d(interfaceC15633b, c16520s);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: j */
    public static List m81702j(String str, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "songTitle");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "filePath");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "time");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "isUploaded");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "sourceType");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16520s((int) interfaceC15635dMo73562t1.getLong(iM76545c), interfaceC15635dMo73562t1.mo73565a1(iM76545c2), interfaceC15635dMo73562t1.mo73565a1(iM76545c3), interfaceC15635dMo73562t1.getLong(iM76545c4), ((int) interfaceC15635dMo73562t1.getLong(iM76545c5)) != 0, (int) interfaceC15635dMo73562t1.getLong(iM76545c6)));
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    @Override // ml.InterfaceC16190u3
    /* JADX INFO: renamed from: a */
    public Object mo81703a(final String str, final int i10, InterfaceC2014e<? super C16520s> interfaceC2014e) {
        final String str2 = "SELECT * FROM MusicEntity WHERE songTitle = ? AND sourceType = ? LIMIT 1";
        return C14758b.m76510f(this.f84772a, true, false, new InterfaceC16567l() { // from class: ml.y3
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16020a4.m81700h(str2, str, i10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16190u3
    /* JADX INFO: renamed from: b */
    public Object mo81704b(InterfaceC2014e<? super List<C16520s>> interfaceC2014e) {
        final String str = "SELECT * FROM MusicEntity ORDER BY time DESC";
        return C14758b.m76510f(this.f84772a, true, false, new InterfaceC16567l() { // from class: ml.z3
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16020a4.m81699g(str, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16190u3
    /* JADX INFO: renamed from: c */
    public Object mo81705c(final C16520s c16520s, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f84772a, false, true, new InterfaceC16567l() { // from class: ml.x3
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16020a4.m81698f(this.f85344a, c16520s, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16190u3
    /* JADX INFO: renamed from: d */
    public InterfaceC2026d<List<C16520s>> mo81706d() {
        final String str = "SELECT * FROM MusicEntity ORDER BY time DESC";
        return C13861k.m73575a(this.f84772a, false, new String[]{"MusicEntity"}, new InterfaceC16567l() { // from class: ml.v3
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16020a4.m81702j(str, (InterfaceC15633b) obj);
            }
        });
    }

    @Override // ml.InterfaceC16190u3
    /* JADX INFO: renamed from: e */
    public Object mo81707e(final C16520s c16520s, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f84772a, false, true, new InterfaceC16567l() { // from class: ml.w3
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16020a4.m81701i(this.f85318a, c16520s, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: ml.a4$d */
    public static final class d {
        public /* synthetic */ d(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m81711a() {
            return C20803r.m97725l();
        }

        public d() {
        }
    }
}
