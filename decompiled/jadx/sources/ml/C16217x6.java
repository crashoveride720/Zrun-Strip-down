package ml;

import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1192e;
import androidx.room.AbstractC1196g;
import bo.InterfaceC2014e;
import cm.C2274l1;
import co.C2524c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.reflect.InterfaceC15538d;
import nl.C16500b0;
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

/* JADX INFO: renamed from: ml.x6 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16217x6 implements InterfaceC16153p6 {

    /* JADX INFO: renamed from: d */
    public static final c f85355d = new c(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f85356a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16500b0> f85357b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1192e<C16500b0> f85358c;

    /* JADX INFO: renamed from: ml.x6$a */
    public static final class a extends AbstractC1196g<C16500b0> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR ABORT INTO `UricAcidEntity` (`id`,`uacValue`,`time`,`mac`) VALUES (nullif(?, 0),?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16500b0 c16500b0) {
            interfaceC15635d.getClass();
            c16500b0.getClass();
            interfaceC15635d.mo73567i(1, c16500b0.m82924a());
            interfaceC15635d.mo73567i(2, c16500b0.m82927d());
            interfaceC15635d.mo73567i(3, c16500b0.m82926c());
            interfaceC15635d.mo73563G(4, c16500b0.m82925b());
        }
    }

    /* JADX INFO: renamed from: ml.x6$b */
    public static final class b extends AbstractC1192e<C16500b0> {
        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: b */
        public String mo6485b() {
            return "UPDATE OR ABORT `UricAcidEntity` SET `id` = ?,`uacValue` = ?,`time` = ?,`mac` = ? WHERE `id` = ?";
        }

        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo6484a(InterfaceC15635d interfaceC15635d, C16500b0 c16500b0) {
            interfaceC15635d.getClass();
            c16500b0.getClass();
            interfaceC15635d.mo73567i(1, c16500b0.m82924a());
            interfaceC15635d.mo73567i(2, c16500b0.m82927d());
            interfaceC15635d.mo73567i(3, c16500b0.m82926c());
            interfaceC15635d.mo73563G(4, c16500b0.m82925b());
            interfaceC15635d.mo73567i(5, c16500b0.m82924a());
        }
    }

    /* JADX INFO: renamed from: ml.x6$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.db.dao.UricAcidDao_Impl$smartInsert$2", m71961f = "UricAcidDao_Impl.kt", m71962l = {69}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f85359h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C16500b0 f85361j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C16500b0 c16500b0, InterfaceC2014e<? super d> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f85361j = c16500b0;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C16217x6.this.new d(this.f85361j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f85359h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C16217x6 c16217x6 = C16217x6.this;
                C16500b0 c16500b0 = this.f85361j;
                this.f85359h = 1;
                if (C16217x6.super.mo82020f(c16500b0, this) == objM10689f) {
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

    public C16217x6(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f85356a = abstractC1189c0;
        this.f85357b = new a();
        this.f85358c = new b();
    }

    /* JADX INFO: renamed from: j */
    public static C2274l1 m82122j(String str, long j10, long j11, String str2, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73567i(1, j10);
            interfaceC15635dMo73562t1.mo73567i(2, j11);
            interfaceC15635dMo73562t1.mo73563G(3, str2);
            C2274l1 c2274l1 = null;
            Integer numValueOf = null;
            if (interfaceC15635dMo73562t1.mo73568r1()) {
                Integer numValueOf2 = interfaceC15635dMo73562t1.isNull(0) ? null : Integer.valueOf((int) interfaceC15635dMo73562t1.getLong(0));
                if (!interfaceC15635dMo73562t1.isNull(1)) {
                    numValueOf = Integer.valueOf((int) interfaceC15635dMo73562t1.getLong(1));
                }
                c2274l1 = new C2274l1(numValueOf2, numValueOf);
            }
            return c2274l1;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: k */
    public static C20221e0 m82123k(C16217x6 c16217x6, C16500b0 c16500b0, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16217x6.f85358c.m6486c(interfaceC15633b, c16500b0);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: l */
    public static C16500b0 m82124l(String str, String str2, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73567i(3, j11);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C16500b0((int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "id")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "uacValue")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "time")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "mac"))) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: m */
    public static C20221e0 m82125m(C16217x6 c16217x6, C16500b0 c16500b0, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16217x6.f85357b.m6499d(interfaceC15633b, c16500b0);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: n */
    public static C16500b0 m82126n(String str, String str2, long j10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C16500b0((int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "id")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "uacValue")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "time")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "mac"))) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: o */
    public static C16500b0 m82127o(String str, String str2, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C16500b0((int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "id")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "uacValue")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "time")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "mac"))) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: p */
    public static List m82128p(String str, String str2, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73567i(3, j11);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "uacValue");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "time");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "mac");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16500b0((int) interfaceC15635dMo73562t1.getLong(iM76545c), (int) interfaceC15635dMo73562t1.getLong(iM76545c2), interfaceC15635dMo73562t1.getLong(iM76545c3), interfaceC15635dMo73562t1.mo73565a1(iM76545c4)));
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    @Override // ml.InterfaceC16153p6
    /* JADX INFO: renamed from: a */
    public Object mo82015a(final String str, final long j10, final long j11, InterfaceC2014e<? super List<C16500b0>> interfaceC2014e) {
        final String str2 = "SELECT * FROM UricAcidEntity WHERE mac = ? AND time BETWEEN ? AND ? ORDER BY time ASC";
        return C14758b.m76510f(this.f85356a, true, false, new InterfaceC16567l() { // from class: ml.q6
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16217x6.m82128p(str2, str, j10, j11, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16153p6
    /* JADX INFO: renamed from: b */
    public InterfaceC2026d<C16500b0> mo82016b(final String str, final long j10, final long j11) {
        str.getClass();
        final String str2 = "SELECT * FROM UricAcidEntity WHERE mac = ? AND time BETWEEN ? AND ? ORDER BY time DESC LIMIT 1";
        return C13861k.m73575a(this.f85356a, false, new String[]{"UricAcidEntity"}, new InterfaceC16567l() { // from class: ml.s6
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16217x6.m82124l(str2, str, j10, j11, (InterfaceC15633b) obj);
            }
        });
    }

    @Override // ml.InterfaceC16153p6
    /* JADX INFO: renamed from: c */
    public InterfaceC2026d<C16500b0> mo82017c(final String str) {
        str.getClass();
        final String str2 = "SELECT * FROM UricAcidEntity WHERE mac = ? ORDER BY time DESC LIMIT 1";
        return C13861k.m73575a(this.f85356a, false, new String[]{"UricAcidEntity"}, new InterfaceC16567l() { // from class: ml.t6
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16217x6.m82127o(str2, str, (InterfaceC15633b) obj);
            }
        });
    }

    @Override // ml.InterfaceC16153p6
    /* JADX INFO: renamed from: d */
    public Object mo82018d(final String str, final long j10, InterfaceC2014e<? super C16500b0> interfaceC2014e) {
        final String str2 = "SELECT * FROM UricAcidEntity WHERE mac = ? AND time = ?";
        return C14758b.m76510f(this.f85356a, true, false, new InterfaceC16567l() { // from class: ml.u6
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16217x6.m82126n(str2, str, j10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16153p6
    /* JADX INFO: renamed from: e */
    public Object mo82019e(final String str, final long j10, final long j11, InterfaceC2014e<? super C2274l1> interfaceC2014e) {
        final String str2 = "\n        SELECT\n            MAX(uacValue) as maxUricAcid,\n            MIN(uacValue) as minUricAcid \n        FROM UricAcidEntity \n        WHERE time BETWEEN ? AND ? AND mac = ?\n    ";
        return C14758b.m76510f(this.f85356a, true, false, new InterfaceC16567l() { // from class: ml.r6
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16217x6.m82122j(str2, j10, j11, str, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16153p6
    /* JADX INFO: renamed from: f */
    public Object mo82020f(C16500b0 c16500b0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76509e = C14758b.m76509e(this.f85356a, new d(c16500b0, null), interfaceC2014e);
        return objM76509e == C2524c.m10689f() ? objM76509e : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16153p6
    /* JADX INFO: renamed from: g */
    public Object mo82021g(final C16500b0 c16500b0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f85356a, false, true, new InterfaceC16567l() { // from class: ml.w6
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16217x6.m82125m(this.f85326a, c16500b0, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16153p6
    /* JADX INFO: renamed from: h */
    public Object mo82022h(final C16500b0 c16500b0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f85356a, false, true, new InterfaceC16567l() { // from class: ml.v6
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16217x6.m82123k(this.f85301a, c16500b0, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: ml.x6$c */
    public static final class c {
        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m82132a() {
            return C20803r.m97725l();
        }

        public c() {
        }
    }
}
