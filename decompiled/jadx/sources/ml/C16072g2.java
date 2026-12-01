package ml;

import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1192e;
import androidx.room.AbstractC1196g;
import androidx.room.C1200i;
import bo.InterfaceC2014e;
import co.C2524c;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.reflect.InterfaceC15538d;
import nl.C16513l;
import no.InterfaceC16567l;
import p406j5.C14758b;
import p406j5.C14766j;
import p406j5.C14767k;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p739xn.C20221e0;
import p765yn.C20803r;

/* JADX INFO: renamed from: ml.g2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16072g2 implements InterfaceC16036c2 {

    /* JADX INFO: renamed from: d */
    public static final d f84901d = new d(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f84902a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1192e<C16513l> f84903b;

    /* JADX INFO: renamed from: c */
    public final C1200i<C16513l> f84904c;

    /* JADX INFO: renamed from: ml.g2$a */
    public static final class a extends AbstractC1192e<C16513l> {
        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: b */
        public String mo6485b() {
            return "DELETE FROM `DeviceEntity` WHERE `deviceType` = ?";
        }

        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo6484a(InterfaceC15635d interfaceC15635d, C16513l c16513l) {
            interfaceC15635d.getClass();
            c16513l.getClass();
            interfaceC15635d.mo73567i(1, c16513l.m83014a());
        }
    }

    /* JADX INFO: renamed from: ml.g2$b */
    public static final class b extends AbstractC1196g<C16513l> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT INTO `DeviceEntity` (`deviceType`,`mac`,`shapeType`,`userId`,`lastTime`) VALUES (?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16513l c16513l) {
            interfaceC15635d.getClass();
            c16513l.getClass();
            interfaceC15635d.mo73567i(1, c16513l.m83014a());
            interfaceC15635d.mo73563G(2, c16513l.m83016c());
            interfaceC15635d.mo73567i(3, c16513l.m83017d());
            interfaceC15635d.mo73563G(4, c16513l.m83018e());
            interfaceC15635d.mo73567i(5, c16513l.m83015b());
        }
    }

    /* JADX INFO: renamed from: ml.g2$c */
    public static final class c extends AbstractC1192e<C16513l> {
        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: b */
        public String mo6485b() {
            return "UPDATE `DeviceEntity` SET `deviceType` = ?,`mac` = ?,`shapeType` = ?,`userId` = ?,`lastTime` = ? WHERE `deviceType` = ?";
        }

        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo6484a(InterfaceC15635d interfaceC15635d, C16513l c16513l) {
            interfaceC15635d.getClass();
            c16513l.getClass();
            interfaceC15635d.mo73567i(1, c16513l.m83014a());
            interfaceC15635d.mo73563G(2, c16513l.m83016c());
            interfaceC15635d.mo73567i(3, c16513l.m83017d());
            interfaceC15635d.mo73563G(4, c16513l.m83018e());
            interfaceC15635d.mo73567i(5, c16513l.m83015b());
            interfaceC15635d.mo73567i(6, c16513l.m83014a());
        }
    }

    public C16072g2(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f84902a = abstractC1189c0;
        this.f84903b = new a();
        this.f84904c = new C1200i<>(new b(), new c());
    }

    /* JADX INFO: renamed from: d */
    public static C20221e0 m81838d(C16072g2 c16072g2, C16513l c16513l, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16072g2.f84904c.m6507b(interfaceC15633b, c16513l);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: e */
    public static C16513l m81839e(String str, String str2, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C16513l((int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "deviceType")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "mac")), (int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "shapeType")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "userId")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "lastTime"))) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m81840f(String str, int i10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73567i(1, i10);
            interfaceC15635dMo73562t1.mo73568r1();
            return C14766j.m76542b(interfaceC15633b);
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    @Override // ml.InterfaceC16036c2
    /* JADX INFO: renamed from: a */
    public Object mo81755a(final String str, InterfaceC2014e<? super C16513l> interfaceC2014e) {
        final String str2 = "SELECT * FROM DeviceEntity WHERE mac = ?";
        return C14758b.m76510f(this.f84902a, true, false, new InterfaceC16567l() { // from class: ml.d2
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16072g2.m81839e(str2, str, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16036c2
    /* JADX INFO: renamed from: b */
    public Object mo81756b(final int i10, InterfaceC2014e<? super Integer> interfaceC2014e) {
        final String str = "DELETE FROM DeviceEntity WHERE deviceType = ?";
        return C14758b.m76510f(this.f84902a, false, true, new InterfaceC16567l() { // from class: ml.e2
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return Integer.valueOf(C16072g2.m81840f(str, i10, (InterfaceC15633b) obj));
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16036c2
    /* JADX INFO: renamed from: c */
    public Object mo81757c(final C16513l c16513l, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f84902a, false, true, new InterfaceC16567l() { // from class: ml.f2
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16072g2.m81838d(this.f84880a, c16513l, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: ml.g2$d */
    public static final class d {
        public /* synthetic */ d(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m81844a() {
            return C20803r.m97725l();
        }

        public d() {
        }
    }
}
