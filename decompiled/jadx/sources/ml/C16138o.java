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
import nl.C16499b;
import no.InterfaceC16567l;
import p035bp.InterfaceC2026d;
import p346g5.C13861k;
import p406j5.C14758b;
import p406j5.C14766j;
import p406j5.C14767k;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p739xn.C20221e0;
import p765yn.C20803r;

/* JADX INFO: renamed from: ml.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C16138o implements InterfaceC16060f {

    /* JADX INFO: renamed from: e */
    public static final d f85103e = new d(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f85104a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16499b> f85105b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1192e<C16499b> f85106c;

    /* JADX INFO: renamed from: d */
    public final AbstractC1192e<C16499b> f85107d;

    /* JADX INFO: renamed from: ml.o$a */
    public static final class a extends AbstractC1196g<C16499b> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR ABORT INTO `AlarmClockEntity` (`id`,`type`,`hour`,`minute`,`repeat`,`isOpen`,`ringSwitch`,`ringTone`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16499b c16499b) {
            interfaceC15635d.getClass();
            c16499b.getClass();
            interfaceC15635d.mo73567i(1, c16499b.m82911b());
            interfaceC15635d.mo73567i(2, c16499b.m82916g());
            interfaceC15635d.mo73567i(3, c16499b.m82910a());
            interfaceC15635d.mo73567i(4, c16499b.m82912c());
            interfaceC15635d.mo73567i(5, c16499b.m82913d());
            interfaceC15635d.mo73567i(6, c16499b.m82917h() ? 1L : 0L);
            interfaceC15635d.mo73567i(7, c16499b.m82914e() ? 1L : 0L);
            interfaceC15635d.mo73567i(8, c16499b.m82915f());
        }
    }

    /* JADX INFO: renamed from: ml.o$b */
    public static final class b extends AbstractC1192e<C16499b> {
        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: b */
        public String mo6485b() {
            return "DELETE FROM `AlarmClockEntity` WHERE `id` = ?";
        }

        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo6484a(InterfaceC15635d interfaceC15635d, C16499b c16499b) {
            interfaceC15635d.getClass();
            c16499b.getClass();
            interfaceC15635d.mo73567i(1, c16499b.m82911b());
        }
    }

    /* JADX INFO: renamed from: ml.o$c */
    public static final class c extends AbstractC1192e<C16499b> {
        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: b */
        public String mo6485b() {
            return "UPDATE OR ABORT `AlarmClockEntity` SET `id` = ?,`type` = ?,`hour` = ?,`minute` = ?,`repeat` = ?,`isOpen` = ?,`ringSwitch` = ?,`ringTone` = ? WHERE `id` = ?";
        }

        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo6484a(InterfaceC15635d interfaceC15635d, C16499b c16499b) {
            interfaceC15635d.getClass();
            c16499b.getClass();
            interfaceC15635d.mo73567i(1, c16499b.m82911b());
            interfaceC15635d.mo73567i(2, c16499b.m82916g());
            interfaceC15635d.mo73567i(3, c16499b.m82910a());
            interfaceC15635d.mo73567i(4, c16499b.m82912c());
            interfaceC15635d.mo73567i(5, c16499b.m82913d());
            interfaceC15635d.mo73567i(6, c16499b.m82917h() ? 1L : 0L);
            interfaceC15635d.mo73567i(7, c16499b.m82914e() ? 1L : 0L);
            interfaceC15635d.mo73567i(8, c16499b.m82915f());
            interfaceC15635d.mo73567i(9, c16499b.m82911b());
        }
    }

    public C16138o(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f85104a = abstractC1189c0;
        this.f85105b = new a();
        this.f85106c = new b();
        this.f85107d = new c();
    }

    /* JADX INFO: renamed from: a */
    public static C20221e0 m81974a(C16138o c16138o, List list, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16138o.f85105b.m6498c(interfaceC15633b, list);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: k */
    public static C20221e0 m81975k(C16138o c16138o, C16499b c16499b, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16138o.f85107d.m6486c(interfaceC15633b, c16499b);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: l */
    public static C20221e0 m81976l(C16138o c16138o, List list, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16138o.f85107d.m6487d(interfaceC15633b, list);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: m */
    public static C20221e0 m81977m(C16138o c16138o, C16499b c16499b, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16138o.f85106c.m6486c(interfaceC15633b, c16499b);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: n */
    public static List m81978n(String str, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "type");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "hour");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "minute");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "repeat");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "isOpen");
            int iM76545c7 = C14767k.m76545c(interfaceC15635dMo73562t1, "ringSwitch");
            int iM76545c8 = C14767k.m76545c(interfaceC15635dMo73562t1, "ringTone");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                int i10 = (int) interfaceC15635dMo73562t1.getLong(iM76545c);
                int i11 = (int) interfaceC15635dMo73562t1.getLong(iM76545c2);
                int i12 = iM76545c2;
                int i13 = iM76545c3;
                int i14 = iM76545c4;
                arrayList.add(new C16499b(i10, i11, (int) interfaceC15635dMo73562t1.getLong(iM76545c3), (int) interfaceC15635dMo73562t1.getLong(iM76545c4), (int) interfaceC15635dMo73562t1.getLong(iM76545c5), ((int) interfaceC15635dMo73562t1.getLong(iM76545c6)) != 0, ((int) interfaceC15635dMo73562t1.getLong(iM76545c7)) != 0, (int) interfaceC15635dMo73562t1.getLong(iM76545c8)));
                iM76545c3 = i13;
                iM76545c4 = i14;
                iM76545c2 = i12;
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: o */
    public static int m81979o(String str, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73568r1();
            return C14766j.m76542b(interfaceC15633b);
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: p */
    public static List m81980p(String str, int i10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73567i(1, i10);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "type");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "hour");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "minute");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "repeat");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "isOpen");
            int iM76545c7 = C14767k.m76545c(interfaceC15635dMo73562t1, "ringSwitch");
            int iM76545c8 = C14767k.m76545c(interfaceC15635dMo73562t1, "ringTone");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                int i11 = iM76545c;
                int i12 = iM76545c2;
                int i13 = iM76545c3;
                arrayList.add(new C16499b((int) interfaceC15635dMo73562t1.getLong(iM76545c), (int) interfaceC15635dMo73562t1.getLong(iM76545c2), (int) interfaceC15635dMo73562t1.getLong(iM76545c3), (int) interfaceC15635dMo73562t1.getLong(iM76545c4), (int) interfaceC15635dMo73562t1.getLong(iM76545c5), ((int) interfaceC15635dMo73562t1.getLong(iM76545c6)) != 0, ((int) interfaceC15635dMo73562t1.getLong(iM76545c7)) != 0, (int) interfaceC15635dMo73562t1.getLong(iM76545c8)));
                iM76545c = i11;
                iM76545c2 = i12;
                iM76545c3 = i13;
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: q */
    public static C20221e0 m81981q(C16138o c16138o, C16499b c16499b, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16138o.f85105b.m6499d(interfaceC15633b, c16499b);
        return C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16060f
    /* JADX INFO: renamed from: b */
    public Object mo81785b(InterfaceC2014e<? super Integer> interfaceC2014e) {
        final String str = "DELETE FROM AlarmClockEntity";
        return C14758b.m76510f(this.f85104a, false, true, new InterfaceC16567l() { // from class: ml.j
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return Integer.valueOf(C16138o.m81979o(str, (InterfaceC15633b) obj));
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16060f
    /* JADX INFO: renamed from: d */
    public Object mo81786d(final List<C16499b> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f85104a, false, true, new InterfaceC16567l() { // from class: ml.g
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16138o.m81976l(this.f84896a, list, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16060f
    /* JADX INFO: renamed from: e */
    public Object mo81787e(final C16499b c16499b, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f85104a, false, true, new InterfaceC16567l() { // from class: ml.m
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16138o.m81981q(this.f85055a, c16499b, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16060f
    /* JADX INFO: renamed from: f */
    public Object mo81788f(final List<C16499b> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f85104a, false, true, new InterfaceC16567l() { // from class: ml.n
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16138o.m81974a(this.f85078a, list, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16060f
    /* JADX INFO: renamed from: g */
    public InterfaceC2026d<List<C16499b>> mo81789g(final int i10) {
        final String str = "SELECT * FROM AlarmClockEntity where type = ?";
        return C13861k.m73575a(this.f85104a, false, new String[]{"AlarmClockEntity"}, new InterfaceC16567l() { // from class: ml.h
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16138o.m81980p(str, i10, (InterfaceC15633b) obj);
            }
        });
    }

    @Override // ml.InterfaceC16060f
    /* JADX INFO: renamed from: h */
    public Object mo81790h(InterfaceC2014e<? super List<C16499b>> interfaceC2014e) {
        final String str = "SELECT * FROM AlarmClockEntity WHERE type = 0";
        return C14758b.m76510f(this.f85104a, true, false, new InterfaceC16567l() { // from class: ml.i
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16138o.m81978n(str, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16060f
    /* JADX INFO: renamed from: i */
    public Object mo81791i(final C16499b c16499b, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f85104a, false, true, new InterfaceC16567l() { // from class: ml.l
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16138o.m81977m(this.f85024a, c16499b, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16060f
    /* JADX INFO: renamed from: j */
    public Object mo81792j(final C16499b c16499b, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f85104a, false, true, new InterfaceC16567l() { // from class: ml.k
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16138o.m81975k(this.f85000a, c16499b, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: ml.o$d */
    public static final class d {
        public /* synthetic */ d(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m81985a() {
            return C20803r.m97725l();
        }

        public d() {
        }
    }
}
