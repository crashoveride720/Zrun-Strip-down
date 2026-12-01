package ml;

import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1192e;
import androidx.room.AbstractC1196g;
import bo.InterfaceC2014e;
import cm.C2281o;
import co.C2524c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.reflect.InterfaceC15538d;
import nl.C16508g;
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

/* JADX INFO: renamed from: ml.f1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16062f1 implements InterfaceC16211x0 {

    /* JADX INFO: renamed from: d */
    public static final c f84873d = new c(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f84874a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16508g> f84875b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1192e<C16508g> f84876c;

    /* JADX INFO: renamed from: ml.f1$a */
    public static final class a extends AbstractC1196g<C16508g> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR ABORT INTO `BloodSugarEntity` (`id`,`bsValue`,`time`,`mac`) VALUES (nullif(?, 0),?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16508g c16508g) {
            interfaceC15635d.getClass();
            c16508g.getClass();
            interfaceC15635d.mo73567i(1, c16508g.m82977b());
            interfaceC15635d.mo73566b(2, c16508g.m82976a());
            interfaceC15635d.mo73567i(3, c16508g.m82979d());
            interfaceC15635d.mo73563G(4, c16508g.m82978c());
        }
    }

    /* JADX INFO: renamed from: ml.f1$b */
    public static final class b extends AbstractC1192e<C16508g> {
        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: b */
        public String mo6485b() {
            return "UPDATE OR ABORT `BloodSugarEntity` SET `id` = ?,`bsValue` = ?,`time` = ?,`mac` = ? WHERE `id` = ?";
        }

        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo6484a(InterfaceC15635d interfaceC15635d, C16508g c16508g) {
            interfaceC15635d.getClass();
            c16508g.getClass();
            interfaceC15635d.mo73567i(1, c16508g.m82977b());
            interfaceC15635d.mo73566b(2, c16508g.m82976a());
            interfaceC15635d.mo73567i(3, c16508g.m82979d());
            interfaceC15635d.mo73563G(4, c16508g.m82978c());
            interfaceC15635d.mo73567i(5, c16508g.m82977b());
        }
    }

    /* JADX INFO: renamed from: ml.f1$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.db.dao.BloodSugarDao_Impl$smartInsert$2", m71961f = "BloodSugarDao_Impl.kt", m71962l = {70}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f84877h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C16508g f84879j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C16508g c16508g, InterfaceC2014e<? super d> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f84879j = c16508g;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C16062f1.this.new d(this.f84879j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f84877h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C16062f1 c16062f1 = C16062f1.this;
                C16508g c16508g = this.f84879j;
                this.f84877h = 1;
                if (C16062f1.super.mo81810h(c16508g, this) == objM10689f) {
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

    public C16062f1(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f84874a = abstractC1189c0;
        this.f84875b = new a();
        this.f84876c = new b();
    }

    /* JADX INFO: renamed from: j */
    public static List m81796j(String str, String str2, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73567i(3, j11);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "bsValue");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "time");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "mac");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16508g((int) interfaceC15635dMo73562t1.getLong(iM76545c), (float) interfaceC15635dMo73562t1.getDouble(iM76545c2), interfaceC15635dMo73562t1.getLong(iM76545c3), interfaceC15635dMo73562t1.mo73565a1(iM76545c4)));
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: k */
    public static C2281o m81797k(String str, long j10, long j11, String str2, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73567i(1, j10);
            interfaceC15635dMo73562t1.mo73567i(2, j11);
            interfaceC15635dMo73562t1.mo73563G(3, str2);
            C2281o c2281o = null;
            Float fValueOf = null;
            if (interfaceC15635dMo73562t1.mo73568r1()) {
                Float fValueOf2 = interfaceC15635dMo73562t1.isNull(0) ? null : Float.valueOf((float) interfaceC15635dMo73562t1.getDouble(0));
                if (!interfaceC15635dMo73562t1.isNull(1)) {
                    fValueOf = Float.valueOf((float) interfaceC15635dMo73562t1.getDouble(1));
                }
                c2281o = new C2281o(fValueOf2, fValueOf);
            }
            return c2281o;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: l */
    public static C20221e0 m81798l(C16062f1 c16062f1, C16508g c16508g, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16062f1.f84875b.m6499d(interfaceC15633b, c16508g);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: m */
    public static C16508g m81799m(String str, String str2, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73567i(3, j11);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C16508g((int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "id")), (float) interfaceC15635dMo73562t1.getDouble(C14767k.m76545c(interfaceC15635dMo73562t1, "bsValue")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "time")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "mac"))) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: n */
    public static C16508g m81800n(String str, String str2, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C16508g((int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "id")), (float) interfaceC15635dMo73562t1.getDouble(C14767k.m76545c(interfaceC15635dMo73562t1, "bsValue")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "time")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "mac"))) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: o */
    public static C20221e0 m81801o(C16062f1 c16062f1, C16508g c16508g, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16062f1.f84876c.m6486c(interfaceC15633b, c16508g);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: p */
    public static C16508g m81802p(String str, String str2, long j10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C16508g((int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "id")), (float) interfaceC15635dMo73562t1.getDouble(C14767k.m76545c(interfaceC15635dMo73562t1, "bsValue")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "time")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "mac"))) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    @Override // ml.InterfaceC16211x0
    /* JADX INFO: renamed from: a */
    public Object mo81804a(final String str, final long j10, final long j11, InterfaceC2014e<? super List<C16508g>> interfaceC2014e) {
        final String str2 = "SELECT * FROM BloodSugarEntity WHERE mac = ? AND time BETWEEN ? AND ? ORDER BY time ASC";
        return C14758b.m76510f(this.f84874a, true, false, new InterfaceC16567l() { // from class: ml.y0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16062f1.m81796j(str2, str, j10, j11, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16211x0
    /* JADX INFO: renamed from: b */
    public InterfaceC2026d<C16508g> mo81805b(final String str, final long j10, final long j11) {
        str.getClass();
        final String str2 = "SELECT * FROM BloodSugarEntity WHERE mac = ? AND time BETWEEN ? AND ? ORDER BY time DESC LIMIT 1";
        return C13861k.m73575a(this.f84874a, false, new String[]{"BloodSugarEntity"}, new InterfaceC16567l() { // from class: ml.a1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16062f1.m81799m(str2, str, j10, j11, (InterfaceC15633b) obj);
            }
        });
    }

    @Override // ml.InterfaceC16211x0
    /* JADX INFO: renamed from: c */
    public InterfaceC2026d<C16508g> mo81806c(final String str) {
        str.getClass();
        final String str2 = "SELECT * FROM BloodSugarEntity WHERE mac = ? ORDER BY time DESC LIMIT 1";
        return C13861k.m73575a(this.f84874a, false, new String[]{"BloodSugarEntity"}, new InterfaceC16567l() { // from class: ml.b1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16062f1.m81800n(str2, str, (InterfaceC15633b) obj);
            }
        });
    }

    @Override // ml.InterfaceC16211x0
    /* JADX INFO: renamed from: d */
    public Object mo81807d(final String str, final long j10, InterfaceC2014e<? super C16508g> interfaceC2014e) {
        final String str2 = "SELECT * FROM BloodSugarEntity WHERE mac = ? AND time = ?";
        return C14758b.m76510f(this.f84874a, true, false, new InterfaceC16567l() { // from class: ml.e1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16062f1.m81802p(str2, str, j10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16211x0
    /* JADX INFO: renamed from: e */
    public Object mo81808e(final String str, final long j10, final long j11, InterfaceC2014e<? super C2281o> interfaceC2014e) {
        final String str2 = "\n        SELECT\n            MAX(bsValue) as maxBloodSugar,\n            MIN(bsValue) as minBloodSugar \n        FROM BloodSugarEntity \n        WHERE time BETWEEN ? AND ? AND mac = ?\n    ";
        return C14758b.m76510f(this.f84874a, true, false, new InterfaceC16567l() { // from class: ml.z0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16062f1.m81797k(str2, j10, j11, str, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16211x0
    /* JADX INFO: renamed from: f */
    public Object mo81809f(final C16508g c16508g, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f84874a, false, true, new InterfaceC16567l() { // from class: ml.d1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16062f1.m81798l(this.f84829a, c16508g, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16211x0
    /* JADX INFO: renamed from: h */
    public Object mo81810h(C16508g c16508g, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76509e = C14758b.m76509e(this.f84874a, new d(c16508g, null), interfaceC2014e);
        return objM76509e == C2524c.m10689f() ? objM76509e : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16211x0
    /* JADX INFO: renamed from: i */
    public Object mo81811i(final C16508g c16508g, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f84874a, false, true, new InterfaceC16567l() { // from class: ml.c1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16062f1.m81801o(this.f84810a, c16508g, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: ml.f1$c */
    public static final class c {
        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m81814a() {
            return C20803r.m97725l();
        }

        public c() {
        }
    }
}
