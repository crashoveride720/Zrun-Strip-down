package p764ym;

import bo.InterfaceC2014e;
import co.C2524c;
import com.zijun.zrun.p266ui.view.DatePickerView;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import ml.InterfaceC16183t4;
import nl.C16523v;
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
import p739xn.C20234p;
import p765yn.C20803r;
import p789zl.C21275b0;

/* JADX INFO: renamed from: ym.j0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20727j0 extends C1637f {

    /* JADX INFO: renamed from: s */
    public final InterfaceC2058w<List<C16523v>> f101843s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2041k0<List<C16523v>> f101844t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC16183t4 f101845u;

    /* JADX INFO: renamed from: v */
    public final DatePickerView.InterfaceC12869b f101846v;

    /* JADX INFO: renamed from: ym.j0$a */
    public static final class a implements DatePickerView.InterfaceC12869b {
        public a() {
        }

        @Override // com.zijun.zrun.p266ui.view.DatePickerView.InterfaceC12869b
        /* JADX INFO: renamed from: a */
        public void mo69610a(Date date, int i10, Date date2, Date date3) {
            date.getClass();
            date2.getClass();
            date3.getClass();
            C15836a.f84054a.m80962q(C20727j0.this.m8338O()).mo80953a("时间选择：" + date, new Object[0]);
            C20727j0.this.m97442W(date2);
        }
    }

    /* JADX INFO: renamed from: ym.j0$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.SleepDayViewModel$queryDayData$1", m71961f = "SleepDayViewModel.kt", m71962l = {47}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f101848h;

        /* JADX INFO: renamed from: i */
        public Object f101849i;

        /* JADX INFO: renamed from: j */
        public long f101850j;

        /* JADX INFO: renamed from: k */
        public long f101851k;

        /* JADX INFO: renamed from: l */
        public int f101852l;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Date f101854n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Date date, InterfaceC2014e<? super b> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f101854n = date;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C20727j0.this.new b(this.f101854n, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            b bVar;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f101852l;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(this.f101854n);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                calendar.add(11, -6);
                long j10 = 1000;
                long timeInMillis = calendar.getTimeInMillis() / j10;
                calendar.add(11, 18);
                long timeInMillis2 = calendar.getTimeInMillis() / j10;
                InterfaceC16183t4 interfaceC16183t4 = C20727j0.this.f101845u;
                strM99174n.getClass();
                this.f101848h = C13441l.m71974a(strM99174n);
                this.f101849i = C13441l.m71974a(calendar);
                this.f101850j = timeInMillis;
                this.f101851k = timeInMillis2;
                this.f101852l = 1;
                bVar = this;
                obj = interfaceC16183t4.mo82060a(strM99174n, timeInMillis, timeInMillis2, bVar);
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
            C20727j0.this.f101843s.setValue((List) obj);
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C20727j0() {
        InterfaceC2058w<List<C16523v>> interfaceC2058wM8759a = C2045m0.m8759a(C20803r.m97725l());
        this.f101843s = interfaceC2058wM8759a;
        this.f101844t = C2030f.m8696b(interfaceC2058wM8759a);
        this.f101845u = C17726d0.f90531a.m86442b().mo66951y();
        m97442W(new Date());
        this.f101846v = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public final void m97442W(Date date) {
        m8339P(new b(date, null));
    }

    /* JADX INFO: renamed from: U */
    public final InterfaceC2041k0<List<C16523v>> m97443U() {
        return this.f101844t;
    }

    /* JADX INFO: renamed from: V */
    public final DatePickerView.InterfaceC12869b m97444V() {
        return this.f101846v;
    }
}
