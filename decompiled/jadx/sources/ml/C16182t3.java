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
import nl.C16519r;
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

/* JADX INFO: renamed from: ml.t3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16182t3 implements InterfaceC16126m3 {

    /* JADX INFO: renamed from: d */
    public static final c f85246d = new c(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f85247a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16519r> f85248b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1192e<C16519r> f85249c;

    /* JADX INFO: renamed from: ml.t3$a */
    public static final class a extends AbstractC1196g<C16519r> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR ABORT INTO `MetEntity` (`id`,`metValue`,`time`,`mac`) VALUES (nullif(?, 0),?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16519r c16519r) {
            interfaceC15635d.getClass();
            c16519r.getClass();
            interfaceC15635d.mo73567i(1, c16519r.m83054a());
            interfaceC15635d.mo73566b(2, c16519r.m83056c());
            interfaceC15635d.mo73567i(3, c16519r.m83057d());
            interfaceC15635d.mo73563G(4, c16519r.m83055b());
        }
    }

    /* JADX INFO: renamed from: ml.t3$b */
    public static final class b extends AbstractC1192e<C16519r> {
        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: b */
        public String mo6485b() {
            return "UPDATE OR ABORT `MetEntity` SET `id` = ?,`metValue` = ?,`time` = ?,`mac` = ? WHERE `id` = ?";
        }

        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo6484a(InterfaceC15635d interfaceC15635d, C16519r c16519r) {
            interfaceC15635d.getClass();
            c16519r.getClass();
            interfaceC15635d.mo73567i(1, c16519r.m83054a());
            interfaceC15635d.mo73566b(2, c16519r.m83056c());
            interfaceC15635d.mo73567i(3, c16519r.m83057d());
            interfaceC15635d.mo73563G(4, c16519r.m83055b());
            interfaceC15635d.mo73567i(5, c16519r.m83054a());
        }
    }

    /* JADX INFO: renamed from: ml.t3$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.db.dao.MetDao_Impl$smartInsert$2", m71961f = "MetDao_Impl.kt", m71962l = {69}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f85250h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C16519r f85252j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C16519r c16519r, InterfaceC2014e<? super d> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f85252j = c16519r;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C16182t3.this.new d(this.f85252j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f85250h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C16182t3 c16182t3 = C16182t3.this;
                C16519r c16519r = this.f85252j;
                this.f85250h = 1;
                if (C16182t3.super.mo81955g(c16519r, this) == objM10689f) {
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

    public C16182t3(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f85247a = abstractC1189c0;
        this.f85248b = new a();
        this.f85249c = new b();
    }

    /* JADX INFO: renamed from: i */
    public static C20221e0 m82048i(C16182t3 c16182t3, C16519r c16519r, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16182t3.f85248b.m6499d(interfaceC15633b, c16519r);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: j */
    public static C16519r m82049j(String str, String str2, long j10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C16519r((int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "id")), (float) interfaceC15635dMo73562t1.getDouble(C14767k.m76545c(interfaceC15635dMo73562t1, "metValue")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "time")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "mac"))) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: k */
    public static List m82050k(String str, String str2, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73567i(3, j11);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "metValue");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "time");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "mac");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16519r((int) interfaceC15635dMo73562t1.getLong(iM76545c), (float) interfaceC15635dMo73562t1.getDouble(iM76545c2), interfaceC15635dMo73562t1.getLong(iM76545c3), interfaceC15635dMo73562t1.mo73565a1(iM76545c4)));
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: l */
    public static C16519r m82051l(String str, String str2, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C16519r((int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "id")), (float) interfaceC15635dMo73562t1.getDouble(C14767k.m76545c(interfaceC15635dMo73562t1, "metValue")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "time")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "mac"))) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: m */
    public static C16519r m82052m(String str, String str2, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73567i(3, j11);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C16519r((int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "id")), (float) interfaceC15635dMo73562t1.getDouble(C14767k.m76545c(interfaceC15635dMo73562t1, "metValue")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "time")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "mac"))) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: n */
    public static C20221e0 m82053n(C16182t3 c16182t3, C16519r c16519r, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16182t3.f85249c.m6486c(interfaceC15633b, c16519r);
        return C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16126m3
    /* JADX INFO: renamed from: a */
    public Object mo81949a(final String str, final long j10, final long j11, InterfaceC2014e<? super List<C16519r>> interfaceC2014e) {
        final String str2 = "SELECT * FROM MetEntity WHERE mac = ? AND time BETWEEN ? AND ? ORDER BY time ASC";
        return C14758b.m76510f(this.f85247a, true, false, new InterfaceC16567l() { // from class: ml.o3
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16182t3.m82050k(str2, str, j10, j11, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16126m3
    /* JADX INFO: renamed from: b */
    public InterfaceC2026d<C16519r> mo81950b(final String str, final long j10, final long j11) {
        str.getClass();
        final String str2 = "SELECT * FROM MetEntity WHERE mac = ? AND time BETWEEN ? AND ? ORDER BY time DESC LIMIT 1";
        return C13861k.m73575a(this.f85247a, false, new String[]{"MetEntity"}, new InterfaceC16567l() { // from class: ml.n3
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16182t3.m82052m(str2, str, j10, j11, (InterfaceC15633b) obj);
            }
        });
    }

    @Override // ml.InterfaceC16126m3
    /* JADX INFO: renamed from: c */
    public InterfaceC2026d<C16519r> mo81951c(final String str) {
        str.getClass();
        final String str2 = "SELECT * FROM MetEntity WHERE mac = ? ORDER BY time DESC LIMIT 1";
        return C13861k.m73575a(this.f85247a, false, new String[]{"MetEntity"}, new InterfaceC16567l() { // from class: ml.p3
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16182t3.m82051l(str2, str, (InterfaceC15633b) obj);
            }
        });
    }

    @Override // ml.InterfaceC16126m3
    /* JADX INFO: renamed from: d */
    public Object mo81952d(final String str, final long j10, InterfaceC2014e<? super C16519r> interfaceC2014e) {
        final String str2 = "SELECT * FROM MetEntity WHERE mac = ? AND time = ?";
        return C14758b.m76510f(this.f85247a, true, false, new InterfaceC16567l() { // from class: ml.r3
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16182t3.m82049j(str2, str, j10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16126m3
    /* JADX INFO: renamed from: e */
    public Object mo81953e(final C16519r c16519r, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f85247a, false, true, new InterfaceC16567l() { // from class: ml.s3
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16182t3.m82048i(this.f85220a, c16519r, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16126m3
    /* JADX INFO: renamed from: f */
    public Object mo81954f(final C16519r c16519r, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f85247a, false, true, new InterfaceC16567l() { // from class: ml.q3
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16182t3.m82053n(this.f85172a, c16519r, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16126m3
    /* JADX INFO: renamed from: g */
    public Object mo81955g(C16519r c16519r, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76509e = C14758b.m76509e(this.f85247a, new d(c16519r, null), interfaceC2014e);
        return objM76509e == C2524c.m10689f() ? objM76509e : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: ml.t3$c */
    public static final class c {
        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m82057a() {
            return C20803r.m97725l();
        }

        public c() {
        }
    }
}
