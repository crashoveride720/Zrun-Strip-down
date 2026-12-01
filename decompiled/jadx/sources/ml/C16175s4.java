package ml;

import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1196g;
import bo.InterfaceC2014e;
import co.C2524c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.reflect.InterfaceC15538d;
import nl.C16522u;
import no.InterfaceC16567l;
import org.bouncycastle.i18n.MessageBundle;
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

/* JADX INFO: renamed from: ml.s4 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16175s4 implements InterfaceC16135n4 {

    /* JADX INFO: renamed from: c */
    public static final b f85222c = new b(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f85223a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16522u> f85224b;

    /* JADX INFO: renamed from: ml.s4$a */
    public static final class a extends AbstractC1196g<C16522u> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR REPLACE INTO `ScheduleReminderEntity` (`id`,`title`,`dateTime`,`location`) VALUES (nullif(?, 0),?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16522u c16522u) {
            interfaceC15635d.getClass();
            c16522u.getClass();
            interfaceC15635d.mo73567i(1, c16522u.m83074b());
            interfaceC15635d.mo73563G(2, c16522u.m83076d());
            interfaceC15635d.mo73567i(3, c16522u.m83073a());
            String strM83075c = c16522u.m83075c();
            if (strM83075c == null) {
                interfaceC15635d.mo73569s(4);
            } else {
                interfaceC15635d.mo73563G(4, strM83075c);
            }
        }
    }

    /* JADX INFO: renamed from: ml.s4$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.db.dao.ScheduleReminderDao_Impl$replaceAll$2", m71961f = "ScheduleReminderDao_Impl.kt", m71962l = {60}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f85225h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ List<C16522u> f85227j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List<C16522u> list, InterfaceC2014e<? super c> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f85227j = list;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C16175s4.this.new c(this.f85227j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f85225h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C16175s4 c16175s4 = C16175s4.this;
                List<C16522u> list = this.f85227j;
                this.f85225h = 1;
                if (C16175s4.super.mo81972e(list, this) == objM10689f) {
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
            return ((c) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C16175s4(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f85223a = abstractC1189c0;
        this.f85224b = new a();
    }

    /* JADX INFO: renamed from: g */
    public static List m82040g(String str, long j10, int i10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73567i(1, j10);
            interfaceC15635dMo73562t1.mo73567i(2, i10);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, MessageBundle.TITLE_ENTRY);
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "dateTime");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "location");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16522u(interfaceC15635dMo73562t1.getLong(iM76545c), interfaceC15635dMo73562t1.mo73565a1(iM76545c2), interfaceC15635dMo73562t1.getLong(iM76545c3), interfaceC15635dMo73562t1.isNull(iM76545c4) ? null : interfaceC15635dMo73562t1.mo73565a1(iM76545c4)));
            }
            return arrayList;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: h */
    public static C20221e0 m82041h(String str, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73568r1();
            return C20221e0.f100007a;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: i */
    public static List m82042i(String str, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, MessageBundle.TITLE_ENTRY);
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "dateTime");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "location");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16522u(interfaceC15635dMo73562t1.getLong(iM76545c), interfaceC15635dMo73562t1.mo73565a1(iM76545c2), interfaceC15635dMo73562t1.getLong(iM76545c3), interfaceC15635dMo73562t1.isNull(iM76545c4) ? null : interfaceC15635dMo73562t1.mo73565a1(iM76545c4)));
            }
            return arrayList;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: j */
    public static C20221e0 m82043j(C16175s4 c16175s4, List list, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16175s4.f85224b.m6498c(interfaceC15633b, list);
        return C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16135n4
    /* JADX INFO: renamed from: a */
    public Object mo81969a(final List<C16522u> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f85223a, false, true, new InterfaceC16567l() { // from class: ml.q4
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16175s4.m82043j(this.f85174a, list, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16135n4
    /* JADX INFO: renamed from: b */
    public Object mo81970b(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        final String str = "DELETE FROM ScheduleReminderEntity";
        Object objM76510f = C14758b.m76510f(this.f85223a, false, true, new InterfaceC16567l() { // from class: ml.r4
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16175s4.m82041h(str, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16135n4
    /* JADX INFO: renamed from: d */
    public InterfaceC2026d<List<C16522u>> mo81971d(final long j10, final int i10) {
        final String str = "SELECT * FROM ScheduleReminderEntity WHERE dateTime >= ? ORDER BY dateTime ASC LIMIT ?";
        return C13861k.m73575a(this.f85223a, false, new String[]{"ScheduleReminderEntity"}, new InterfaceC16567l() { // from class: ml.o4
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16175s4.m82040g(str, j10, i10, (InterfaceC15633b) obj);
            }
        });
    }

    @Override // ml.InterfaceC16135n4
    /* JADX INFO: renamed from: e */
    public Object mo81972e(List<C16522u> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76509e = C14758b.m76509e(this.f85223a, new c(list, null), interfaceC2014e);
        return objM76509e == C2524c.m10689f() ? objM76509e : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16135n4
    /* JADX INFO: renamed from: f */
    public InterfaceC2026d<List<C16522u>> mo81973f() {
        final String str = "SELECT * FROM ScheduleReminderEntity ORDER BY dateTime ASC";
        return C13861k.m73575a(this.f85223a, false, new String[]{"ScheduleReminderEntity"}, new InterfaceC16567l() { // from class: ml.p4
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16175s4.m82042i(str, (InterfaceC15633b) obj);
            }
        });
    }

    /* JADX INFO: renamed from: ml.s4$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m82046a() {
            return C20803r.m97725l();
        }

        public b() {
        }
    }
}
