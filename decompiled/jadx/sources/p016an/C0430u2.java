package p016an;

import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import co.C2524c;
import com.zijun.zrun.p266ui.sport.EnumC12842b;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import ml.InterfaceC16093i5;
import nl.C16525x;
import no.InterfaceC16571p;
import p034bl.C1637f;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p585ql.C17726d0;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: an.u2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C0430u2 extends C1637f {

    /* JADX INFO: renamed from: s */
    public final InterfaceC2058w<a> f1627s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2041k0<a> f1628t;

    /* JADX INFO: renamed from: an.u2$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.SportViewModel$refresh$1", m71961f = "SportViewModel.kt", m71962l = {31, 32}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f1631h;

        /* JADX INFO: renamed from: i */
        public Object f1632i;

        /* JADX INFO: renamed from: j */
        public int f1633j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ EnumC12842b f1634k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C0430u2 f1635l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(EnumC12842b enumC12842b, C0430u2 c0430u2, InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f1634k = enumC12842b;
            this.f1635l = c0430u2;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new b(this.f1634k, this.f1635l, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x007b  */
        /* JADX WARN: Code duplicated, block: B:21:0x0080  */
        /* JADX WARN: Code duplicated, block: B:25:0x0094 A[LOOP:0: B:23:0x008e->B:25:0x0094, LOOP_END] */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC16093i5 interfaceC16093i5Mo66923A;
            b bVar;
            C16525x c16525x;
            int iM83102b;
            int iM83102b2;
            Iterator it;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1633j;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                interfaceC16093i5Mo66923A = C17726d0.f90531a.m86442b().mo66923A();
                int iM69391g = this.f1634k.m69391g();
                this.f1631h = interfaceC16093i5Mo66923A;
                this.f1633j = 1;
                obj = interfaceC16093i5Mo66923A.mo81880c(iM69391g, this);
                if (obj == objM10689f) {
                }
                return objM10689f;
            }
            if (i10 == 1) {
                interfaceC16093i5Mo66923A = (InterfaceC16093i5) this.f1631h;
                C20234p.m95621b(obj);
            } else {
                if (i10 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c16525x = (C16525x) this.f1632i;
                C20234p.m95621b(obj);
                bVar = this;
            }
            List list = (List) obj;
            InterfaceC2058w interfaceC2058w = bVar.f1635l.f1627s;
            iM83102b = 0;
            if (c16525x != null) {
                iM83102b2 = c16525x.m83102b();
            } else {
                iM83102b2 = 0;
            }
            double d10 = ((double) iM83102b2) / 1000.0d;
            it = list.iterator();
            while (it.hasNext()) {
                iM83102b += ((C16525x) it.next()).m83102b();
            }
            interfaceC2058w.setValue(new a(d10, ((double) iM83102b) / 1000.0d));
            return C20221e0.f100007a;
            InterfaceC16093i5 interfaceC16093i5 = interfaceC16093i5Mo66923A;
            C16525x c16525x2 = (C16525x) obj;
            int iM69391g2 = this.f1634k.m69391g();
            long jM1614U = this.f1635l.m1614U();
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f1631h = C13441l.m71974a(interfaceC16093i5);
            this.f1632i = c16525x2;
            this.f1633j = 2;
            bVar = this;
            Object objMo81881d = interfaceC16093i5.mo81881d(iM69391g2, jM1614U, jCurrentTimeMillis, bVar);
            if (objMo81881d != objM10689f) {
                c16525x = c16525x2;
                obj = objMo81881d;
                List list2 = (List) obj;
                InterfaceC2058w interfaceC2058w2 = bVar.f1635l.f1627s;
                iM83102b = 0;
                if (c16525x != null) {
                    iM83102b2 = c16525x.m83102b();
                } else {
                    iM83102b2 = 0;
                }
                double d11 = ((double) iM83102b2) / 1000.0d;
                it = list2.iterator();
                while (it.hasNext()) {
                    iM83102b += ((C16525x) it.next()).m83102b();
                }
                interfaceC2058w2.setValue(new a(d11, ((double) iM83102b) / 1000.0d));
                return C20221e0.f100007a;
            }
            return objM10689f;
        }
    }

    public C0430u2() {
        InterfaceC2058w<a> interfaceC2058wM8759a = C2045m0.m8759a(new a(0.0d, 0.0d, 3, null));
        this.f1627s = interfaceC2058wM8759a;
        this.f1628t = C2030f.m8696b(interfaceC2058wM8759a);
    }

    /* JADX INFO: renamed from: T */
    public final InterfaceC2041k0<a> m1613T() {
        return this.f1628t;
    }

    /* JADX INFO: renamed from: U */
    public final long m1614U() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    /* JADX INFO: renamed from: V */
    public final void m1615V(EnumC12842b enumC12842b) {
        enumC12842b.getClass();
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new b(enumC12842b, this, null), 3, null);
    }

    /* JADX INFO: renamed from: an.u2$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final double f1629a;

        /* JADX INFO: renamed from: b */
        public final double f1630b;

        public /* synthetic */ a(double d10, double d11, int i10, C15509j c15509j) {
            this((i10 & 1) != 0 ? 0.0d : d10, (i10 & 2) != 0 ? 0.0d : d11);
        }

        /* JADX INFO: renamed from: a */
        public final double m1616a() {
            return this.f1629a;
        }

        /* JADX INFO: renamed from: b */
        public final double m1617b() {
            return this.f1630b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Double.compare(this.f1629a, aVar.f1629a) == 0 && Double.compare(this.f1630b, aVar.f1630b) == 0;
        }

        public int hashCode() {
            return (Double.hashCode(this.f1629a) * 31) + Double.hashCode(this.f1630b);
        }

        public String toString() {
            return "HomeStat(lastDistanceKm=" + this.f1629a + ", monthTotalKm=" + this.f1630b + ")";
        }

        public a(double d10, double d11) {
            this.f1629a = d10;
            this.f1630b = d11;
        }

        public a() {
            this(0.0d, 0.0d, 3, null);
        }
    }
}
