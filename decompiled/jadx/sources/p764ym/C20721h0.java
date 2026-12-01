package p764ym;

import bo.InterfaceC2014e;
import co.C2524c;
import com.zijun.zrun.p266ui.view.DatePickerView;
import java.util.Date;
import java.util.List;
import ml.InterfaceC16126m3;
import nl.C16519r;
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

/* JADX INFO: renamed from: ym.h0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20721h0 extends C1637f {

    /* JADX INFO: renamed from: s */
    public final InterfaceC16126m3 f101818s = C17726d0.f90531a.m86442b().mo66947u();

    /* JADX INFO: renamed from: t */
    public final InterfaceC2058w<List<C16519r>> f101819t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2041k0<List<C16519r>> f101820u;

    /* JADX INFO: renamed from: v */
    public final DatePickerView.InterfaceC12869b f101821v;

    /* JADX INFO: renamed from: ym.h0$a */
    public static final class a implements DatePickerView.InterfaceC12869b {
        public a() {
        }

        @Override // com.zijun.zrun.p266ui.view.DatePickerView.InterfaceC12869b
        /* JADX INFO: renamed from: a */
        public void mo69610a(Date date, int i10, Date date2, Date date3) {
            date.getClass();
            date2.getClass();
            date3.getClass();
            C15836a.f84054a.m80962q(C20721h0.this.m8338O()).mo80953a("时间选择：" + date, new Object[0]);
            C20721h0.this.m97428V(date2);
        }
    }

    /* JADX INFO: renamed from: ym.h0$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.MetDetailsViewModel$queryDayData$1", m71961f = "MetDetailsViewModel.kt", m71962l = {36}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f101823h;

        /* JADX INFO: renamed from: i */
        public long f101824i;

        /* JADX INFO: renamed from: j */
        public long f101825j;

        /* JADX INFO: renamed from: k */
        public int f101826k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Date f101827l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C20721h0 f101828m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Date date, C20721h0 c20721h0, InterfaceC2014e<? super b> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f101827l = date;
            this.f101828m = c20721h0;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new b(this.f101827l, this.f101828m, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            b bVar;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f101826k;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                C20232n<Long, Long> c20232nM99347m = C21318t0.f103244a.m99347m(this.f101827l);
                long jLongValue = c20232nM99347m.m95606a().longValue();
                long jLongValue2 = c20232nM99347m.m95607b().longValue();
                InterfaceC16126m3 interfaceC16126m3 = this.f101828m.f101818s;
                strM99174n.getClass();
                this.f101823h = C13441l.m71974a(strM99174n);
                this.f101824i = jLongValue;
                this.f101825j = jLongValue2;
                this.f101826k = 1;
                bVar = this;
                obj = interfaceC16126m3.mo81949a(strM99174n, jLongValue, jLongValue2, bVar);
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
            bVar.f101828m.f101819t.setValue((List) obj);
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C20721h0() {
        InterfaceC2058w<List<C16519r>> interfaceC2058wM8759a = C2045m0.m8759a(C20803r.m97725l());
        this.f101819t = interfaceC2058wM8759a;
        this.f101820u = C2030f.m8696b(interfaceC2058wM8759a);
        m97428V(new Date());
        this.f101821v = new a();
    }

    /* JADX INFO: renamed from: T */
    public final InterfaceC2041k0<List<C16519r>> m97426T() {
        return this.f101820u;
    }

    /* JADX INFO: renamed from: U */
    public final DatePickerView.InterfaceC12869b m97427U() {
        return this.f101821v;
    }

    /* JADX INFO: renamed from: V */
    public final void m97428V(Date date) {
        date.getClass();
        m8339P(new b(date, this, null));
    }
}
