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
import nl.C16514m;
import no.InterfaceC16567l;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p406j5.C14758b;
import p406j5.C14767k;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20803r;

/* JADX INFO: renamed from: ml.l2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16117l2 implements InterfaceC16081h2 {

    /* JADX INFO: renamed from: d */
    public static final c f85034d = new c(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f85035a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16514m> f85036b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1192e<C16514m> f85037c;

    /* JADX INFO: renamed from: ml.l2$a */
    public static final class a extends AbstractC1196g<C16514m> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR ABORT INTO `DrinkRemindEntity` (`id`,`nameKey`,`hour`,`minute`,`repeat`,`isOpen`) VALUES (?,?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16514m c16514m) {
            interfaceC15635d.getClass();
            c16514m.getClass();
            interfaceC15635d.mo73567i(1, c16514m.m83020b());
            interfaceC15635d.mo73563G(2, c16514m.m83022d());
            interfaceC15635d.mo73567i(3, c16514m.m83019a());
            interfaceC15635d.mo73567i(4, c16514m.m83021c());
            interfaceC15635d.mo73567i(5, c16514m.m83024f());
            interfaceC15635d.mo73567i(6, c16514m.m83025g() ? 1L : 0L);
        }
    }

    /* JADX INFO: renamed from: ml.l2$b */
    public static final class b extends AbstractC1192e<C16514m> {
        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: b */
        public String mo6485b() {
            return "UPDATE OR ABORT `DrinkRemindEntity` SET `id` = ?,`nameKey` = ?,`hour` = ?,`minute` = ?,`repeat` = ?,`isOpen` = ? WHERE `id` = ?";
        }

        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo6484a(InterfaceC15635d interfaceC15635d, C16514m c16514m) {
            interfaceC15635d.getClass();
            c16514m.getClass();
            interfaceC15635d.mo73567i(1, c16514m.m83020b());
            interfaceC15635d.mo73563G(2, c16514m.m83022d());
            interfaceC15635d.mo73567i(3, c16514m.m83019a());
            interfaceC15635d.mo73567i(4, c16514m.m83021c());
            interfaceC15635d.mo73567i(5, c16514m.m83024f());
            interfaceC15635d.mo73567i(6, c16514m.m83025g() ? 1L : 0L);
            interfaceC15635d.mo73567i(7, c16514m.m83020b());
        }
    }

    /* JADX INFO: renamed from: ml.l2$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.db.dao.DrinkRemindDao_Impl$upsertAll$2", m71961f = "DrinkRemindDao_Impl.kt", m71962l = {PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f85038h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ List<C16514m> f85040j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(List<C16514m> list, InterfaceC2014e<? super d> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f85040j = list;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C16117l2.this.new d(this.f85040j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f85038h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C16117l2 c16117l2 = C16117l2.this;
                List<C16514m> list = this.f85040j;
                this.f85038h = 1;
                if (C16117l2.super.mo81861a(list, this) == objM10689f) {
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

    public C16117l2(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f85035a = abstractC1189c0;
        this.f85036b = new a();
        this.f85037c = new b();
    }

    /* JADX INFO: renamed from: f */
    public static List m81915f(String str, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "nameKey");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "hour");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "minute");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "repeat");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "isOpen");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16514m((int) interfaceC15635dMo73562t1.getLong(iM76545c), interfaceC15635dMo73562t1.mo73565a1(iM76545c2), (int) interfaceC15635dMo73562t1.getLong(iM76545c3), (int) interfaceC15635dMo73562t1.getLong(iM76545c4), (int) interfaceC15635dMo73562t1.getLong(iM76545c5), ((int) interfaceC15635dMo73562t1.getLong(iM76545c6)) != 0));
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public static C20221e0 m81916g(C16117l2 c16117l2, C16514m c16514m, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16117l2.f85036b.m6499d(interfaceC15633b, c16514m);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: h */
    public static int m81917h(C16117l2 c16117l2, C16514m c16514m, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        return c16117l2.f85037c.m6486c(interfaceC15633b, c16514m);
    }

    @Override // ml.InterfaceC16081h2
    /* JADX INFO: renamed from: a */
    public Object mo81861a(List<C16514m> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76509e = C14758b.m76509e(this.f85035a, new d(list, null), interfaceC2014e);
        return objM76509e == C2524c.m10689f() ? objM76509e : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16081h2
    /* JADX INFO: renamed from: b */
    public Object mo81862b(InterfaceC2014e<? super List<C16514m>> interfaceC2014e) {
        final String str = "SELECT * FROM DrinkRemindEntity";
        return C14758b.m76510f(this.f85035a, true, false, new InterfaceC16567l() { // from class: ml.k2
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16117l2.m81915f(str, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16081h2
    /* JADX INFO: renamed from: c */
    public Object mo81863c(final C16514m c16514m, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f85035a, false, true, new InterfaceC16567l() { // from class: ml.j2
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16117l2.m81916g(this.f84983a, c16514m, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16081h2
    /* JADX INFO: renamed from: d */
    public Object mo81864d(final C16514m c16514m, InterfaceC2014e<? super Integer> interfaceC2014e) {
        return C14758b.m76510f(this.f85035a, false, true, new InterfaceC16567l() { // from class: ml.i2
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return Integer.valueOf(C16117l2.m81917h(this.f84963a, c16514m, (InterfaceC15633b) obj));
            }
        }, interfaceC2014e);
    }

    /* JADX INFO: renamed from: ml.l2$c */
    public static final class c {
        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m81921a() {
            return C20803r.m97725l();
        }

        public c() {
        }
    }
}
