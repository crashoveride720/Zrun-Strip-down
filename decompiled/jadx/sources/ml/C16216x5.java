package ml;

import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1192e;
import androidx.room.AbstractC1196g;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.entity.p068pb.PoiResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.reflect.InterfaceC15538d;
import nl.C16526y;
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

/* JADX INFO: renamed from: ml.x5 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16216x5 implements InterfaceC16160q5 {

    /* JADX INFO: renamed from: d */
    public static final c f85348d = new c(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f85349a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16526y> f85350b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1192e<C16526y> f85351c;

    /* JADX INFO: renamed from: ml.x5$a */
    public static final class a extends AbstractC1196g<C16526y> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR ABORT INTO `StepEntity` (`id`,`step`,`distance`,`cal`,`time`,`sportTime`,`mac`,`model`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16526y c16526y) {
            interfaceC15635d.getClass();
            c16526y.getClass();
            interfaceC15635d.mo73567i(1, c16526y.m83111c());
            interfaceC15635d.mo73567i(2, c16526y.m83115g());
            interfaceC15635d.mo73567i(3, c16526y.m83110b());
            interfaceC15635d.mo73567i(4, c16526y.m83109a());
            interfaceC15635d.mo73567i(5, c16526y.m83116h());
            interfaceC15635d.mo73567i(6, c16526y.m83114f());
            interfaceC15635d.mo73563G(7, c16526y.m83112d());
            interfaceC15635d.mo73567i(8, c16526y.m83113e());
        }
    }

    /* JADX INFO: renamed from: ml.x5$b */
    public static final class b extends AbstractC1192e<C16526y> {
        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: b */
        public String mo6485b() {
            return "UPDATE OR ABORT `StepEntity` SET `id` = ?,`step` = ?,`distance` = ?,`cal` = ?,`time` = ?,`sportTime` = ?,`mac` = ?,`model` = ? WHERE `id` = ?";
        }

        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo6484a(InterfaceC15635d interfaceC15635d, C16526y c16526y) {
            interfaceC15635d.getClass();
            c16526y.getClass();
            interfaceC15635d.mo73567i(1, c16526y.m83111c());
            interfaceC15635d.mo73567i(2, c16526y.m83115g());
            interfaceC15635d.mo73567i(3, c16526y.m83110b());
            interfaceC15635d.mo73567i(4, c16526y.m83109a());
            interfaceC15635d.mo73567i(5, c16526y.m83116h());
            interfaceC15635d.mo73567i(6, c16526y.m83114f());
            interfaceC15635d.mo73563G(7, c16526y.m83112d());
            interfaceC15635d.mo73567i(8, c16526y.m83113e());
            interfaceC15635d.mo73567i(9, c16526y.m83111c());
        }
    }

    /* JADX INFO: renamed from: ml.x5$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.db.dao.StepDao_Impl$smartInsert$2", m71961f = "StepDao_Impl.kt", m71962l = {PoiResult.Contents.CARD_TYPE_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f85352h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C16526y f85354j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C16526y c16526y, InterfaceC2014e<? super d> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f85354j = c16526y;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C16216x5.this.new d(this.f85354j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f85352h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C16216x5 c16216x5 = C16216x5.this;
                C16526y c16526y = this.f85354j;
                this.f85352h = 1;
                if (C16216x5.super.mo82025b(c16526y, this) == objM10689f) {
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

    public C16216x5(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f85349a = abstractC1189c0;
        this.f85350b = new a();
        this.f85351c = new b();
    }

    /* JADX INFO: renamed from: i */
    public static C16526y m82111i(String str, String str2, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73567i(3, j11);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C16526y((int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "id")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "step")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "distance")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "cal")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "time")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "sportTime")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "mac")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "model"))) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: j */
    public static C16526y m82112j(String str, String str2, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73567i(3, j11);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C16526y((int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "id")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "step")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "distance")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "cal")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "time")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "sportTime")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "mac")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "model"))) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: k */
    public static C20221e0 m82113k(C16216x5 c16216x5, C16526y c16526y, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16216x5.f85351c.m6486c(interfaceC15633b, c16526y);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: l */
    public static C16526y m82114l(String str, String str2, long j10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C16526y((int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "id")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "step")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "distance")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "cal")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "time")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "sportTime")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "mac")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "model"))) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: m */
    public static List m82115m(String str, String str2, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73567i(3, j11);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "step");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "distance");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "cal");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "time");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "sportTime");
            int iM76545c7 = C14767k.m76545c(interfaceC15635dMo73562t1, "mac");
            int iM76545c8 = C14767k.m76545c(interfaceC15635dMo73562t1, "model");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                int i10 = iM76545c2;
                int i11 = iM76545c3;
                arrayList.add(new C16526y((int) interfaceC15635dMo73562t1.getLong(iM76545c), (int) interfaceC15635dMo73562t1.getLong(iM76545c2), (int) interfaceC15635dMo73562t1.getLong(iM76545c3), (int) interfaceC15635dMo73562t1.getLong(iM76545c4), interfaceC15635dMo73562t1.getLong(iM76545c5), (int) interfaceC15635dMo73562t1.getLong(iM76545c6), interfaceC15635dMo73562t1.mo73565a1(iM76545c7), (int) interfaceC15635dMo73562t1.getLong(iM76545c8)));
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

    /* JADX INFO: renamed from: n */
    public static C20221e0 m82116n(C16216x5 c16216x5, C16526y c16526y, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16216x5.f85350b.m6499d(interfaceC15633b, c16526y);
        return C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16160q5
    /* JADX INFO: renamed from: a */
    public Object mo82024a(final String str, final long j10, final long j11, InterfaceC2014e<? super List<C16526y>> interfaceC2014e) {
        final String str2 = "SELECT * FROM StepEntity WHERE mac = ? AND time BETWEEN ? AND ? ORDER BY time ASC";
        return C14758b.m76510f(this.f85349a, true, false, new InterfaceC16567l() { // from class: ml.w5
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16216x5.m82115m(str2, str, j10, j11, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16160q5
    /* JADX INFO: renamed from: b */
    public Object mo82025b(C16526y c16526y, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76509e = C14758b.m76509e(this.f85349a, new d(c16526y, null), interfaceC2014e);
        return objM76509e == C2524c.m10689f() ? objM76509e : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16160q5
    /* JADX INFO: renamed from: d */
    public Object mo82026d(final String str, final long j10, InterfaceC2014e<? super C16526y> interfaceC2014e) {
        final String str2 = "SELECT * FROM StepEntity WHERE mac = ? AND time = ?";
        return C14758b.m76510f(this.f85349a, true, false, new InterfaceC16567l() { // from class: ml.v5
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16216x5.m82114l(str2, str, j10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16160q5
    /* JADX INFO: renamed from: e */
    public Object mo82027e(final C16526y c16526y, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f85349a, false, true, new InterfaceC16567l() { // from class: ml.u5
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16216x5.m82113k(this.f85281a, c16526y, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16160q5
    /* JADX INFO: renamed from: f */
    public C16526y mo82028f(final String str, final long j10, final long j11) {
        str.getClass();
        final String str2 = "SELECT * FROM StepEntity WHERE mac = ? AND model = 1 AND time BETWEEN ? AND ? ORDER BY time DESC LIMIT 1";
        return (C16526y) C14758b.m76508d(this.f85349a, true, false, new InterfaceC16567l() { // from class: ml.s5
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16216x5.m82111i(str2, str, j10, j11, (InterfaceC15633b) obj);
            }
        });
    }

    @Override // ml.InterfaceC16160q5
    /* JADX INFO: renamed from: g */
    public Object mo82029g(final C16526y c16526y, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f85349a, false, true, new InterfaceC16567l() { // from class: ml.t5
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16216x5.m82116n(this.f85259a, c16526y, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16160q5
    /* JADX INFO: renamed from: h */
    public InterfaceC2026d<C16526y> mo82030h(final String str, final long j10, final long j11) {
        str.getClass();
        final String str2 = "SELECT * FROM StepEntity WHERE mac = ? AND model = 1 AND time BETWEEN ? AND ? ORDER BY time DESC LIMIT 1";
        return C13861k.m73575a(this.f85349a, false, new String[]{"StepEntity"}, new InterfaceC16567l() { // from class: ml.r5
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16216x5.m82112j(str2, str, j10, j11, (InterfaceC15633b) obj);
            }
        });
    }

    /* JADX INFO: renamed from: ml.x5$c */
    public static final class c {
        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m82120a() {
            return C20803r.m97725l();
        }

        public c() {
        }
    }
}
