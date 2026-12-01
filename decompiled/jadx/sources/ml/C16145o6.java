package ml;

import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1192e;
import androidx.room.AbstractC1196g;
import bo.InterfaceC2014e;
import cm.C2265i1;
import co.C2524c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.reflect.InterfaceC15538d;
import nl.C16498a0;
import no.InterfaceC16567l;
import p035bp.InterfaceC2026d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p346g5.C13861k;
import p406j5.C14758b;
import p406j5.C14767k;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20803r;

/* JADX INFO: renamed from: ml.o6 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16145o6 implements InterfaceC16076g6 {

    /* JADX INFO: renamed from: d */
    public static final c f85126d = new c(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f85127a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16498a0> f85128b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1192e<C16498a0> f85129c;

    /* JADX INFO: renamed from: ml.o6$a */
    public static final class a extends AbstractC1196g<C16498a0> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR ABORT INTO `TempEntity` (`id`,`surfaceTemp`,`bodyTemp`,`time`,`mac`) VALUES (nullif(?, 0),?,?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16498a0 c16498a0) {
            interfaceC15635d.getClass();
            c16498a0.getClass();
            interfaceC15635d.mo73567i(1, c16498a0.m82905b());
            interfaceC15635d.mo73567i(2, c16498a0.m82907d());
            interfaceC15635d.mo73567i(3, c16498a0.m82904a());
            interfaceC15635d.mo73567i(4, c16498a0.m82908e());
            interfaceC15635d.mo73563G(5, c16498a0.m82906c());
        }
    }

    /* JADX INFO: renamed from: ml.o6$b */
    public static final class b extends AbstractC1192e<C16498a0> {
        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: b */
        public String mo6485b() {
            return "UPDATE OR ABORT `TempEntity` SET `id` = ?,`surfaceTemp` = ?,`bodyTemp` = ?,`time` = ?,`mac` = ? WHERE `id` = ?";
        }

        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo6484a(InterfaceC15635d interfaceC15635d, C16498a0 c16498a0) {
            interfaceC15635d.getClass();
            c16498a0.getClass();
            interfaceC15635d.mo73567i(1, c16498a0.m82905b());
            interfaceC15635d.mo73567i(2, c16498a0.m82907d());
            interfaceC15635d.mo73567i(3, c16498a0.m82904a());
            interfaceC15635d.mo73567i(4, c16498a0.m82908e());
            interfaceC15635d.mo73563G(5, c16498a0.m82906c());
            interfaceC15635d.mo73567i(6, c16498a0.m82905b());
        }
    }

    /* JADX INFO: renamed from: ml.o6$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.db.dao.TempDao_Impl$smartInsert$2", m71961f = "TempDao_Impl.kt", m71962l = {71}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f85130h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C16498a0 f85132j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C16498a0 c16498a0, InterfaceC2014e<? super d> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f85132j = c16498a0;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C16145o6.this.new d(this.f85132j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f85130h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C16145o6 c16145o6 = C16145o6.this;
                C16498a0 c16498a0 = this.f85132j;
                this.f85130h = 1;
                if (C16145o6.super.mo81852h(c16498a0, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C16145o6(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f85127a = abstractC1189c0;
        this.f85128b = new a();
        this.f85129c = new b();
    }

    /* JADX INFO: renamed from: j */
    public static C16498a0 m81986j(String str, String str2, long j10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C16498a0((int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "id")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "surfaceTemp")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "bodyTemp")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "time")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "mac"))) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: k */
    public static C20221e0 m81987k(C16145o6 c16145o6, C16498a0 c16498a0, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16145o6.f85129c.m6486c(interfaceC15633b, c16498a0);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: l */
    public static List m81988l(String str, String str2, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73567i(3, j11);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "surfaceTemp");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "bodyTemp");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "time");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "mac");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16498a0((int) interfaceC15635dMo73562t1.getLong(iM76545c), (int) interfaceC15635dMo73562t1.getLong(iM76545c2), (int) interfaceC15635dMo73562t1.getLong(iM76545c3), interfaceC15635dMo73562t1.getLong(iM76545c4), interfaceC15635dMo73562t1.mo73565a1(iM76545c5)));
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: m */
    public static C16498a0 m81989m(String str, String str2, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C16498a0((int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "id")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "surfaceTemp")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "bodyTemp")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "time")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "mac"))) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: n */
    public static C16498a0 m81990n(String str, String str2, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73567i(3, j11);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C16498a0((int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "id")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "surfaceTemp")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "bodyTemp")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "time")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "mac"))) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: o */
    public static C20221e0 m81991o(C16145o6 c16145o6, C16498a0 c16498a0, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16145o6.f85128b.m6499d(interfaceC15633b, c16498a0);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: p */
    public static C2265i1 m81992p(String str, long j10, long j11, String str2, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73567i(1, j10);
            interfaceC15635dMo73562t1.mo73567i(2, j11);
            interfaceC15635dMo73562t1.mo73563G(3, str2);
            C2265i1 c2265i1 = null;
            Integer numValueOf = null;
            if (interfaceC15635dMo73562t1.mo73568r1()) {
                Integer numValueOf2 = interfaceC15635dMo73562t1.isNull(0) ? null : Integer.valueOf((int) interfaceC15635dMo73562t1.getLong(0));
                if (!interfaceC15635dMo73562t1.isNull(1)) {
                    numValueOf = Integer.valueOf((int) interfaceC15635dMo73562t1.getLong(1));
                }
                c2265i1 = new C2265i1(numValueOf2, numValueOf);
            }
            return c2265i1;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    @Override // ml.InterfaceC16076g6
    /* JADX INFO: renamed from: a */
    public Object mo81846a(final String str, final long j10, final long j11, InterfaceC2014e<? super List<C16498a0>> interfaceC2014e) {
        final String str2 = "SELECT * FROM TempEntity WHERE mac = ? AND time BETWEEN ? AND ? ORDER BY time ASC";
        return C14758b.m76510f(this.f85127a, true, false, new InterfaceC16567l() { // from class: ml.h6
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16145o6.m81988l(str2, str, j10, j11, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16076g6
    /* JADX INFO: renamed from: b */
    public InterfaceC2026d<C16498a0> mo81847b(final String str, final long j10, final long j11) {
        str.getClass();
        final String str2 = "SELECT * FROM TempEntity WHERE mac = ? AND time BETWEEN ? AND ? ORDER BY time DESC LIMIT 1";
        return C13861k.m73575a(this.f85127a, false, new String[]{"TempEntity"}, new InterfaceC16567l() { // from class: ml.i6
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16145o6.m81990n(str2, str, j10, j11, (InterfaceC15633b) obj);
            }
        });
    }

    @Override // ml.InterfaceC16076g6
    /* JADX INFO: renamed from: c */
    public InterfaceC2026d<C16498a0> mo81848c(final String str) {
        str.getClass();
        final String str2 = "SELECT * FROM TempEntity WHERE mac = ? ORDER BY time DESC LIMIT 1";
        return C13861k.m73575a(this.f85127a, false, new String[]{"TempEntity"}, new InterfaceC16567l() { // from class: ml.k6
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16145o6.m81989m(str2, str, (InterfaceC15633b) obj);
            }
        });
    }

    @Override // ml.InterfaceC16076g6
    /* JADX INFO: renamed from: d */
    public Object mo81849d(final String str, final long j10, InterfaceC2014e<? super C16498a0> interfaceC2014e) {
        final String str2 = "SELECT * FROM TempEntity WHERE mac = ? AND time = ?";
        return C14758b.m76510f(this.f85127a, true, false, new InterfaceC16567l() { // from class: ml.l6
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16145o6.m81986j(str2, str, j10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16076g6
    /* JADX INFO: renamed from: e */
    public Object mo81850e(final String str, final long j10, final long j11, InterfaceC2014e<? super C2265i1> interfaceC2014e) {
        final String str2 = "\n        SELECT\n            MAX(bodyTemp) as maxBodyTemp,\n            MIN(bodyTemp) as minBodyTemp \n        FROM TempEntity \n        WHERE time BETWEEN ? AND ? AND mac = ?\n    ";
        return C14758b.m76510f(this.f85127a, true, false, new InterfaceC16567l() { // from class: ml.j6
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16145o6.m81992p(str2, j10, j11, str, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16076g6
    /* JADX INFO: renamed from: g */
    public Object mo81851g(final C16498a0 c16498a0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f85127a, false, true, new InterfaceC16567l() { // from class: ml.m6
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16145o6.m81991o(this.f85076a, c16498a0, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16076g6
    /* JADX INFO: renamed from: h */
    public Object mo81852h(C16498a0 c16498a0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76509e = C14758b.m76509e(this.f85127a, new d(c16498a0, null), interfaceC2014e);
        return objM76509e == C2524c.m10689f() ? objM76509e : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16076g6
    /* JADX INFO: renamed from: i */
    public Object mo81853i(final C16498a0 c16498a0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f85127a, false, true, new InterfaceC16567l() { // from class: ml.n6
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16145o6.m81987k(this.f85101a, c16498a0, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: ml.o6$c */
    public static final class c {
        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m81996a() {
            return C20803r.m97725l();
        }

        public c() {
        }
    }
}
