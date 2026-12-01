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
import nl.C16523v;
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

/* JADX INFO: renamed from: ml.z4 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16231z4 implements InterfaceC16183t4 {

    /* JADX INFO: renamed from: d */
    public static final c f85399d = new c(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f85400a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16523v> f85401b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1192e<C16523v> f85402c;

    /* JADX INFO: renamed from: ml.z4$a */
    public static final class a extends AbstractC1196g<C16523v> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR ABORT INTO `SleepEntity` (`id`,`type`,`duration`,`time`,`mac`) VALUES (nullif(?, 0),?,?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16523v c16523v) {
            interfaceC15635d.getClass();
            c16523v.getClass();
            interfaceC15635d.mo73567i(1, c16523v.m83078b());
            interfaceC15635d.mo73567i(2, c16523v.m83081e());
            interfaceC15635d.mo73567i(3, c16523v.m83077a());
            interfaceC15635d.mo73567i(4, c16523v.m83080d());
            interfaceC15635d.mo73563G(5, c16523v.m83079c());
        }
    }

    /* JADX INFO: renamed from: ml.z4$b */
    public static final class b extends AbstractC1192e<C16523v> {
        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: b */
        public String mo6485b() {
            return "UPDATE OR ABORT `SleepEntity` SET `id` = ?,`type` = ?,`duration` = ?,`time` = ?,`mac` = ? WHERE `id` = ?";
        }

        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo6484a(InterfaceC15635d interfaceC15635d, C16523v c16523v) {
            interfaceC15635d.getClass();
            c16523v.getClass();
            interfaceC15635d.mo73567i(1, c16523v.m83078b());
            interfaceC15635d.mo73567i(2, c16523v.m83081e());
            interfaceC15635d.mo73567i(3, c16523v.m83077a());
            interfaceC15635d.mo73567i(4, c16523v.m83080d());
            interfaceC15635d.mo73563G(5, c16523v.m83079c());
            interfaceC15635d.mo73567i(6, c16523v.m83078b());
        }
    }

    /* JADX INFO: renamed from: ml.z4$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.db.dao.SleepDao_Impl$smartInsert$2", m71961f = "SleepDao_Impl.kt", m71962l = {70}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f85403h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C16523v f85405j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C16523v c16523v, InterfaceC2014e<? super d> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f85405j = c16523v;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C16231z4.this.new d(this.f85405j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f85403h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C16231z4 c16231z4 = C16231z4.this;
                C16523v c16523v = this.f85405j;
                this.f85403h = 1;
                if (C16231z4.super.mo82065g(c16523v, this) == objM10689f) {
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

    public C16231z4(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f85400a = abstractC1189c0;
        this.f85401b = new a();
        this.f85402c = new b();
    }

    /* JADX INFO: renamed from: h */
    public static List m82135h(String str, String str2, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73567i(3, j11);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "type");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "duration");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "time");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "mac");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16523v((int) interfaceC15635dMo73562t1.getLong(iM76545c), (int) interfaceC15635dMo73562t1.getLong(iM76545c2), (int) interfaceC15635dMo73562t1.getLong(iM76545c3), interfaceC15635dMo73562t1.getLong(iM76545c4), interfaceC15635dMo73562t1.mo73565a1(iM76545c5)));
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: i */
    public static C20221e0 m82136i(C16231z4 c16231z4, C16523v c16523v, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16231z4.f85402c.m6486c(interfaceC15633b, c16523v);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: j */
    public static C16523v m82137j(String str, String str2, long j10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C16523v((int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "id")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "type")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "duration")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "time")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "mac"))) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: k */
    public static List m82138k(String str, String str2, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73567i(3, j11);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "type");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "duration");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "time");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "mac");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16523v((int) interfaceC15635dMo73562t1.getLong(iM76545c), (int) interfaceC15635dMo73562t1.getLong(iM76545c2), (int) interfaceC15635dMo73562t1.getLong(iM76545c3), interfaceC15635dMo73562t1.getLong(iM76545c4), interfaceC15635dMo73562t1.mo73565a1(iM76545c5)));
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: l */
    public static C20221e0 m82139l(C16231z4 c16231z4, C16523v c16523v, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16231z4.f85401b.m6499d(interfaceC15633b, c16523v);
        return C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16183t4
    /* JADX INFO: renamed from: a */
    public Object mo82060a(final String str, final long j10, final long j11, InterfaceC2014e<? super List<C16523v>> interfaceC2014e) {
        final String str2 = "SELECT * FROM SleepEntity WHERE mac = ? AND time BETWEEN ? AND ? ORDER BY time ASC";
        return C14758b.m76510f(this.f85400a, true, false, new InterfaceC16567l() { // from class: ml.v4
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16231z4.m82138k(str2, str, j10, j11, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16183t4
    /* JADX INFO: renamed from: b */
    public Object mo82061b(final C16523v c16523v, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f85400a, false, true, new InterfaceC16567l() { // from class: ml.x4
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16231z4.m82139l(this.f85346a, c16523v, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16183t4
    /* JADX INFO: renamed from: c */
    public Object mo82062c(final C16523v c16523v, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f85400a, false, true, new InterfaceC16567l() { // from class: ml.w4
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16231z4.m82136i(this.f85320a, c16523v, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16183t4
    /* JADX INFO: renamed from: d */
    public Object mo82063d(final String str, final long j10, InterfaceC2014e<? super C16523v> interfaceC2014e) {
        final String str2 = "SELECT * FROM SleepEntity WHERE mac = ? AND time = ?";
        return C14758b.m76510f(this.f85400a, true, false, new InterfaceC16567l() { // from class: ml.y4
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16231z4.m82137j(str2, str, j10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16183t4
    /* JADX INFO: renamed from: e */
    public InterfaceC2026d<List<C16523v>> mo82064e(final String str, final long j10, final long j11) {
        str.getClass();
        final String str2 = "SELECT * FROM SleepEntity WHERE mac = ? AND time BETWEEN ? AND ? ORDER BY time ASC";
        return C13861k.m73575a(this.f85400a, false, new String[]{"SleepEntity"}, new InterfaceC16567l() { // from class: ml.u4
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16231z4.m82135h(str2, str, j10, j11, (InterfaceC15633b) obj);
            }
        });
    }

    @Override // ml.InterfaceC16183t4
    /* JADX INFO: renamed from: g */
    public Object mo82065g(C16523v c16523v, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76509e = C14758b.m76509e(this.f85400a, new d(c16523v, null), interfaceC2014e);
        return objM76509e == C2524c.m10689f() ? objM76509e : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: ml.z4$c */
    public static final class c {
        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m82143a() {
            return C20803r.m97725l();
        }

        public c() {
        }
    }
}
