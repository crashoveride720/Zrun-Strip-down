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
import nl.C16505e;
import no.InterfaceC16567l;
import p035bp.InterfaceC2026d;
import p346g5.C13861k;
import p406j5.C14758b;
import p406j5.C14767k;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p739xn.C20221e0;
import p765yn.C20803r;

/* JADX INFO: renamed from: ml.j0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16097j0 implements InterfaceC16061f0 {

    /* JADX INFO: renamed from: d */
    public static final c f84976d = new c(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f84977a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16505e> f84978b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1192e<C16505e> f84979c;

    /* JADX INFO: renamed from: ml.j0$a */
    public static final class a extends AbstractC1196g<C16505e> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR ABORT INTO `BadgeMediaEntity` (`id`,`mac`,`mediaType`,`previewPath`,`pushPath`,`time`) VALUES (nullif(?, 0),?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16505e c16505e) {
            interfaceC15635d.getClass();
            c16505e.getClass();
            interfaceC15635d.mo73567i(1, c16505e.m82956a());
            interfaceC15635d.mo73563G(2, c16505e.m82957b());
            interfaceC15635d.mo73567i(3, c16505e.m82958c());
            interfaceC15635d.mo73563G(4, c16505e.m82959d());
            interfaceC15635d.mo73563G(5, c16505e.m82960e());
            interfaceC15635d.mo73567i(6, c16505e.m82961f());
        }
    }

    /* JADX INFO: renamed from: ml.j0$b */
    public static final class b extends AbstractC1192e<C16505e> {
        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: b */
        public String mo6485b() {
            return "DELETE FROM `BadgeMediaEntity` WHERE `id` = ?";
        }

        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo6484a(InterfaceC15635d interfaceC15635d, C16505e c16505e) {
            interfaceC15635d.getClass();
            c16505e.getClass();
            interfaceC15635d.mo73567i(1, c16505e.m82956a());
        }
    }

    public C16097j0(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f84977a = abstractC1189c0;
        this.f84978b = new a();
        this.f84979c = new b();
    }

    /* JADX INFO: renamed from: d */
    public static C20221e0 m81884d(C16097j0 c16097j0, C16505e c16505e, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16097j0.f84978b.m6499d(interfaceC15633b, c16505e);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: e */
    public static C20221e0 m81885e(String str, int i10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73567i(1, i10);
            interfaceC15635dMo73562t1.mo73568r1();
            return C20221e0.f100007a;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: f */
    public static List m81886f(String str, String str2, int i10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, i10);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "mac");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "mediaType");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "previewPath");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "pushPath");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "time");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16505e((int) interfaceC15635dMo73562t1.getLong(iM76545c), interfaceC15635dMo73562t1.mo73565a1(iM76545c2), (int) interfaceC15635dMo73562t1.getLong(iM76545c3), interfaceC15635dMo73562t1.mo73565a1(iM76545c4), interfaceC15635dMo73562t1.mo73565a1(iM76545c5), interfaceC15635dMo73562t1.getLong(iM76545c6)));
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    @Override // ml.InterfaceC16061f0
    /* JADX INFO: renamed from: a */
    public Object mo81793a(final int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        final String str = "DELETE FROM BadgeMediaEntity WHERE id = ?";
        Object objM76510f = C14758b.m76510f(this.f84977a, false, true, new InterfaceC16567l() { // from class: ml.h0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16097j0.m81885e(str, i10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16061f0
    /* JADX INFO: renamed from: b */
    public Object mo81794b(final C16505e c16505e, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f84977a, false, true, new InterfaceC16567l() { // from class: ml.i0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16097j0.m81884d(this.f84959a, c16505e, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16061f0
    /* JADX INFO: renamed from: c */
    public InterfaceC2026d<List<C16505e>> mo81795c(final String str, final int i10) {
        str.getClass();
        final String str2 = "SELECT * FROM BadgeMediaEntity WHERE mac = ? AND mediaType = ? ORDER BY time DESC";
        return C13861k.m73575a(this.f84977a, false, new String[]{"BadgeMediaEntity"}, new InterfaceC16567l() { // from class: ml.g0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16097j0.m81886f(str2, str, i10, (InterfaceC15633b) obj);
            }
        });
    }

    /* JADX INFO: renamed from: ml.j0$c */
    public static final class c {
        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m81889a() {
            return C20803r.m97725l();
        }

        public c() {
        }
    }
}
