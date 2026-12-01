package p764ym;

import bo.InterfaceC2014e;
import co.C2524c;
import com.zijun.zrun.p266ui.view.DatePickerView;
import java.util.Date;
import java.util.List;
import ml.InterfaceC16224y5;
import nl.C16527z;
import no.InterfaceC16567l;
import p034bl.C1637f;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p585ql.C17726d0;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20234p;
import p765yn.C20803r;
import p789zl.C21275b0;
import p789zl.C21318t0;

/* JADX INFO: renamed from: ym.n1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20740n1 extends C1637f {

    /* JADX INFO: renamed from: s */
    public final InterfaceC16224y5 f101888s = C17726d0.f90531a.m86442b().mo66925C();

    /* JADX INFO: renamed from: t */
    public final InterfaceC2058w<List<C16527z>> f101889t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2041k0<List<C16527z>> f101890u;

    /* JADX INFO: renamed from: v */
    public final DatePickerView.InterfaceC12869b f101891v;

    /* JADX INFO: renamed from: ym.n1$a */
    public static final class a implements DatePickerView.InterfaceC12869b {
        public a() {
        }

        @Override // com.zijun.zrun.p266ui.view.DatePickerView.InterfaceC12869b
        /* JADX INFO: renamed from: a */
        public void mo69610a(Date date, int i10, Date date2, Date date3) {
            date.getClass();
            date2.getClass();
            date3.getClass();
            C15836a.f84054a.m80962q(C20740n1.this.m8338O()).mo80953a("时间选择：" + date, new Object[0]);
            C20740n1.this.m97471V(date2);
        }
    }

    /* JADX INFO: renamed from: ym.n1$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.StressDetailsViewModel$queryDayData$1", m71961f = "StressDetailsViewModel.kt", m71962l = {36}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f101893h;

        /* JADX INFO: renamed from: i */
        public long f101894i;

        /* JADX INFO: renamed from: j */
        public long f101895j;

        /* JADX INFO: renamed from: k */
        public int f101896k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Date f101897l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C20740n1 f101898m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Date date, C20740n1 c20740n1, InterfaceC2014e<? super b> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f101897l = date;
            this.f101898m = c20740n1;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new b(this.f101897l, this.f101898m, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            b bVar;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f101896k;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                C20232n<Long, Long> c20232nM99347m = C21318t0.f103244a.m99347m(this.f101897l);
                long jLongValue = c20232nM99347m.m95606a().longValue();
                long jLongValue2 = c20232nM99347m.m95607b().longValue();
                InterfaceC16224y5 interfaceC16224y5 = this.f101898m.f101888s;
                strM99174n.getClass();
                this.f101893h = C13441l.m71974a(strM99174n);
                this.f101894i = jLongValue;
                this.f101895j = jLongValue2;
                this.f101896k = 1;
                bVar = this;
                obj = interfaceC16224y5.mo81823a(strM99174n, jLongValue, jLongValue2, bVar);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                bVar = this;
            }
            bVar.f101898m.f101889t.setValue((List) obj);
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C20740n1() {
        InterfaceC2058w<List<C16527z>> interfaceC2058wM8759a = C2045m0.m8759a(C20803r.m97725l());
        this.f101889t = interfaceC2058wM8759a;
        this.f101890u = C2030f.m8696b(interfaceC2058wM8759a);
        m97471V(new Date());
        this.f101891v = new a();
    }

    /* JADX INFO: renamed from: T */
    public final DatePickerView.InterfaceC12869b m97469T() {
        return this.f101891v;
    }

    /* JADX INFO: renamed from: U */
    public final InterfaceC2041k0<List<C16527z>> m97470U() {
        return this.f101890u;
    }

    /* JADX INFO: renamed from: V */
    public final void m97471V(Date date) {
        date.getClass();
        m8339P(new b(date, this, null));
    }
}
