package ml;

import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1192e;
import androidx.room.AbstractC1196g;
import bo.InterfaceC2014e;
import cm.C2278n;
import co.C2524c;
import com.baidu.entity.p068pb.PoiResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.reflect.InterfaceC15538d;
import nl.C16507f;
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

/* JADX INFO: renamed from: ml.w0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16203w0 implements InterfaceC16106k0 {

    /* JADX INFO: renamed from: d */
    public static final c f85310d = new c(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f85311a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16507f> f85312b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1192e<C16507f> f85313c;

    /* JADX INFO: renamed from: ml.w0$a */
    public static final class a extends AbstractC1196g<C16507f> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR ABORT INTO `BloodFatEntity` (`id`,`totalCholesterol`,`highCholesterol`,`lowCholesterol`,`triglycerides`,`time`,`mac`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16507f c16507f) {
            interfaceC15635d.getClass();
            c16507f.getClass();
            interfaceC15635d.mo73567i(1, c16507f.m82969b());
            interfaceC15635d.mo73566b(2, c16507f.m82973f());
            interfaceC15635d.mo73566b(3, c16507f.m82968a());
            interfaceC15635d.mo73566b(4, c16507f.m82970c());
            interfaceC15635d.mo73566b(5, c16507f.m82974g());
            interfaceC15635d.mo73567i(6, c16507f.m82972e());
            interfaceC15635d.mo73563G(7, c16507f.m82971d());
        }
    }

    /* JADX INFO: renamed from: ml.w0$b */
    public static final class b extends AbstractC1192e<C16507f> {
        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: b */
        public String mo6485b() {
            return "UPDATE OR ABORT `BloodFatEntity` SET `id` = ?,`totalCholesterol` = ?,`highCholesterol` = ?,`lowCholesterol` = ?,`triglycerides` = ?,`time` = ?,`mac` = ? WHERE `id` = ?";
        }

        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo6484a(InterfaceC15635d interfaceC15635d, C16507f c16507f) {
            interfaceC15635d.getClass();
            c16507f.getClass();
            interfaceC15635d.mo73567i(1, c16507f.m82969b());
            interfaceC15635d.mo73566b(2, c16507f.m82973f());
            interfaceC15635d.mo73566b(3, c16507f.m82968a());
            interfaceC15635d.mo73566b(4, c16507f.m82970c());
            interfaceC15635d.mo73566b(5, c16507f.m82974g());
            interfaceC15635d.mo73567i(6, c16507f.m82972e());
            interfaceC15635d.mo73563G(7, c16507f.m82971d());
            interfaceC15635d.mo73567i(8, c16507f.m82969b());
        }
    }

    /* JADX INFO: renamed from: ml.w0$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.db.dao.BloodFatDao_Impl$smartInsert$2", m71961f = "BloodFatDao_Impl.kt", m71962l = {PoiResult.Contents.TRAVEL_BUTTON_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f85314h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C16507f f85316j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C16507f c16507f, InterfaceC2014e<? super d> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f85316j = c16507f;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C16203w0.this.new d(this.f85316j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f85314h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C16203w0 c16203w0 = C16203w0.this;
                C16507f c16507f = this.f85316j;
                this.f85314h = 1;
                if (C16203w0.super.mo81899i(c16507f, this) == objM10689f) {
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

    public C16203w0(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f85311a = abstractC1189c0;
        this.f85312b = new a();
        this.f85313c = new b();
    }

    /* JADX INFO: renamed from: n */
    public static Float m82093n(String str, String str2, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73567i(3, j11);
            Float fValueOf = null;
            if (interfaceC15635dMo73562t1.mo73568r1() && !interfaceC15635dMo73562t1.isNull(0)) {
                fValueOf = Float.valueOf((float) interfaceC15635dMo73562t1.getDouble(0));
            }
            return fValueOf;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: o */
    public static List m82094o(String str, String str2, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73567i(3, j11);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "totalCholesterol");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "highCholesterol");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "lowCholesterol");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "triglycerides");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "time");
            int iM76545c7 = C14767k.m76545c(interfaceC15635dMo73562t1, "mac");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16507f((int) interfaceC15635dMo73562t1.getLong(iM76545c), (float) interfaceC15635dMo73562t1.getDouble(iM76545c2), (float) interfaceC15635dMo73562t1.getDouble(iM76545c3), (float) interfaceC15635dMo73562t1.getDouble(iM76545c4), (float) interfaceC15635dMo73562t1.getDouble(iM76545c5), interfaceC15635dMo73562t1.getLong(iM76545c6), interfaceC15635dMo73562t1.mo73565a1(iM76545c7)));
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: p */
    public static C16507f m82095p(String str, String str2, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C16507f((int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "id")), (float) interfaceC15635dMo73562t1.getDouble(C14767k.m76545c(interfaceC15635dMo73562t1, "totalCholesterol")), (float) interfaceC15635dMo73562t1.getDouble(C14767k.m76545c(interfaceC15635dMo73562t1, "highCholesterol")), (float) interfaceC15635dMo73562t1.getDouble(C14767k.m76545c(interfaceC15635dMo73562t1, "lowCholesterol")), (float) interfaceC15635dMo73562t1.getDouble(C14767k.m76545c(interfaceC15635dMo73562t1, "triglycerides")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "time")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "mac"))) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: q */
    public static Float m82096q(String str, String str2, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73567i(3, j11);
            Float fValueOf = null;
            if (interfaceC15635dMo73562t1.mo73568r1() && !interfaceC15635dMo73562t1.isNull(0)) {
                fValueOf = Float.valueOf((float) interfaceC15635dMo73562t1.getDouble(0));
            }
            return fValueOf;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: r */
    public static Float m82097r(String str, String str2, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73567i(3, j11);
            Float fValueOf = null;
            if (interfaceC15635dMo73562t1.mo73568r1() && !interfaceC15635dMo73562t1.isNull(0)) {
                fValueOf = Float.valueOf((float) interfaceC15635dMo73562t1.getDouble(0));
            }
            return fValueOf;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: s */
    public static C16507f m82098s(String str, String str2, long j10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C16507f((int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "id")), (float) interfaceC15635dMo73562t1.getDouble(C14767k.m76545c(interfaceC15635dMo73562t1, "totalCholesterol")), (float) interfaceC15635dMo73562t1.getDouble(C14767k.m76545c(interfaceC15635dMo73562t1, "highCholesterol")), (float) interfaceC15635dMo73562t1.getDouble(C14767k.m76545c(interfaceC15635dMo73562t1, "lowCholesterol")), (float) interfaceC15635dMo73562t1.getDouble(C14767k.m76545c(interfaceC15635dMo73562t1, "triglycerides")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "time")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "mac"))) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: t */
    public static C20221e0 m82099t(C16203w0 c16203w0, C16507f c16507f, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16203w0.f85312b.m6499d(interfaceC15633b, c16507f);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: u */
    public static C20221e0 m82100u(C16203w0 c16203w0, C16507f c16507f, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16203w0.f85313c.m6486c(interfaceC15633b, c16507f);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: v */
    public static C16507f m82101v(String str, String str2, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73567i(3, j11);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C16507f((int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "id")), (float) interfaceC15635dMo73562t1.getDouble(C14767k.m76545c(interfaceC15635dMo73562t1, "totalCholesterol")), (float) interfaceC15635dMo73562t1.getDouble(C14767k.m76545c(interfaceC15635dMo73562t1, "highCholesterol")), (float) interfaceC15635dMo73562t1.getDouble(C14767k.m76545c(interfaceC15635dMo73562t1, "lowCholesterol")), (float) interfaceC15635dMo73562t1.getDouble(C14767k.m76545c(interfaceC15635dMo73562t1, "triglycerides")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "time")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "mac"))) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: w */
    public static C2278n m82102w(String str, long j10, long j11, String str2, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73567i(1, j10);
            interfaceC15635dMo73562t1.mo73567i(2, j11);
            interfaceC15635dMo73562t1.mo73563G(3, str2);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C2278n((float) interfaceC15635dMo73562t1.getDouble(0), (float) interfaceC15635dMo73562t1.getDouble(1), (float) interfaceC15635dMo73562t1.getDouble(2), (float) interfaceC15635dMo73562t1.getDouble(3), (float) interfaceC15635dMo73562t1.getDouble(4), (float) interfaceC15635dMo73562t1.getDouble(5), (float) interfaceC15635dMo73562t1.getDouble(6), (float) interfaceC15635dMo73562t1.getDouble(7)) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: x */
    public static Float m82103x(String str, String str2, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73567i(3, j11);
            Float fValueOf = null;
            if (interfaceC15635dMo73562t1.mo73568r1() && !interfaceC15635dMo73562t1.isNull(0)) {
                fValueOf = Float.valueOf((float) interfaceC15635dMo73562t1.getDouble(0));
            }
            return fValueOf;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    @Override // ml.InterfaceC16106k0
    /* JADX INFO: renamed from: a */
    public Object mo81891a(final String str, final long j10, final long j11, InterfaceC2014e<? super List<C16507f>> interfaceC2014e) {
        final String str2 = "SELECT * FROM BloodFatEntity WHERE mac = ? AND time BETWEEN ? AND ? ORDER BY time ASC";
        return C14758b.m76510f(this.f85311a, true, false, new InterfaceC16567l() { // from class: ml.q0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16203w0.m82094o(str2, str, j10, j11, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16106k0
    /* JADX INFO: renamed from: b */
    public InterfaceC2026d<C16507f> mo81892b(final String str, final long j10, final long j11) {
        str.getClass();
        final String str2 = "SELECT * FROM BloodFatEntity WHERE mac = ? AND time BETWEEN ? AND ? ORDER BY time DESC LIMIT 1";
        return C13861k.m73575a(this.f85311a, false, new String[]{"BloodFatEntity"}, new InterfaceC16567l() { // from class: ml.l0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16203w0.m82101v(str2, str, j10, j11, (InterfaceC15633b) obj);
            }
        });
    }

    @Override // ml.InterfaceC16106k0
    /* JADX INFO: renamed from: c */
    public InterfaceC2026d<C16507f> mo81893c(final String str) {
        str.getClass();
        final String str2 = "SELECT * FROM BloodFatEntity WHERE mac = ? ORDER BY time DESC LIMIT 1";
        return C13861k.m73575a(this.f85311a, false, new String[]{"BloodFatEntity"}, new InterfaceC16567l() { // from class: ml.t0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16203w0.m82095p(str2, str, (InterfaceC15633b) obj);
            }
        });
    }

    @Override // ml.InterfaceC16106k0
    /* JADX INFO: renamed from: d */
    public Object mo81894d(final String str, final long j10, InterfaceC2014e<? super C16507f> interfaceC2014e) {
        final String str2 = "SELECT * FROM BloodFatEntity WHERE mac = ? AND time = ?";
        return C14758b.m76510f(this.f85311a, true, false, new InterfaceC16567l() { // from class: ml.u0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16203w0.m82098s(str2, str, j10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16106k0
    /* JADX INFO: renamed from: e */
    public Object mo81895e(final String str, final long j10, final long j11, InterfaceC2014e<? super C2278n> interfaceC2014e) {
        final String str2 = "\n        SELECT\n            MAX(totalCholesterol) as maxTotalCholesterol,\n            MIN(totalCholesterol) as minTotalCholesterol,\n            MAX(triglycerides) as maxTriglycerides,\n            MIN(triglycerides) as minTriglycerides,\n            MAX(highCholesterol) as maxHdlCholesterol,\n            MIN(highCholesterol) as minHdlCholesterol,\n            MAX(lowCholesterol) as maxLdlCholesterol,\n            MIN(lowCholesterol) as minLdlCholesterol\n        FROM BloodFatEntity \n        WHERE time BETWEEN ? AND ? AND mac = ?\n    ";
        return C14758b.m76510f(this.f85311a, true, false, new InterfaceC16567l() { // from class: ml.p0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16203w0.m82102w(str2, j10, j11, str, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16106k0
    /* JADX INFO: renamed from: f */
    public Object mo81896f(final C16507f c16507f, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f85311a, false, true, new InterfaceC16567l() { // from class: ml.m0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16203w0.m82099t(this.f85057a, c16507f, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16106k0
    /* JADX INFO: renamed from: g */
    public Object mo81897g(final String str, final long j10, final long j11, InterfaceC2014e<? super Float> interfaceC2014e) {
        final String str2 = "SELECT AVG(highCholesterol) FROM BloodFatEntity WHERE mac = ? AND time BETWEEN ? AND ?";
        return C14758b.m76510f(this.f85311a, true, false, new InterfaceC16567l() { // from class: ml.n0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16203w0.m82093n(str2, str, j10, j11, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16106k0
    /* JADX INFO: renamed from: h */
    public Object mo81898h(final C16507f c16507f, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f85311a, false, true, new InterfaceC16567l() { // from class: ml.v0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16203w0.m82100u(this.f85288a, c16507f, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16106k0
    /* JADX INFO: renamed from: i */
    public Object mo81899i(C16507f c16507f, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76509e = C14758b.m76509e(this.f85311a, new d(c16507f, null), interfaceC2014e);
        return objM76509e == C2524c.m10689f() ? objM76509e : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16106k0
    /* JADX INFO: renamed from: k */
    public Object mo81900k(final String str, final long j10, final long j11, InterfaceC2014e<? super Float> interfaceC2014e) {
        final String str2 = "SELECT AVG(triglycerides) FROM BloodFatEntity WHERE mac = ? AND time BETWEEN ? AND ?";
        return C14758b.m76510f(this.f85311a, true, false, new InterfaceC16567l() { // from class: ml.r0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16203w0.m82103x(str2, str, j10, j11, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16106k0
    /* JADX INFO: renamed from: l */
    public Object mo81901l(final String str, final long j10, final long j11, InterfaceC2014e<? super Float> interfaceC2014e) {
        final String str2 = "SELECT AVG(totalCholesterol) FROM BloodFatEntity WHERE mac = ? AND time BETWEEN ? AND ?";
        return C14758b.m76510f(this.f85311a, true, false, new InterfaceC16567l() { // from class: ml.o0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16203w0.m82097r(str2, str, j10, j11, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16106k0
    /* JADX INFO: renamed from: m */
    public Object mo81902m(final String str, final long j10, final long j11, InterfaceC2014e<? super Float> interfaceC2014e) {
        final String str2 = "SELECT AVG(lowCholesterol) FROM BloodFatEntity WHERE mac = ? AND time BETWEEN ? AND ?";
        return C14758b.m76510f(this.f85311a, true, false, new InterfaceC16567l() { // from class: ml.s0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16203w0.m82096q(str2, str, j10, j11, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    /* JADX INFO: renamed from: ml.w0$c */
    public static final class c {
        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m82107a() {
            return C20803r.m97725l();
        }

        public c() {
        }
    }
}
