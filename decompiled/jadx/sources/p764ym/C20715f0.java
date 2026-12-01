package p764ym;

import bo.InterfaceC2014e;
import co.C2524c;
import com.zijun.zrun.p266ui.view.DatePickerView;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import ml.InterfaceC16125m2;
import nl.C16515n;
import no.InterfaceC16572q;
import p034bl.C1637f;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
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
import p766yo.C20834e1;
import p789zl.C21275b0;
import p789zl.C21318t0;

/* JADX INFO: renamed from: ym.f0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20715f0 extends C1637f {

    /* JADX INFO: renamed from: s */
    public final InterfaceC16125m2 f101772s;

    /* JADX INFO: renamed from: t */
    public final String f101773t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2058w<Date> f101774u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2026d<List<C16515n>> f101775v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2026d<C16515n> f101776w;

    /* JADX INFO: renamed from: x */
    public final DatePickerView.InterfaceC12869b f101777x;

    /* JADX INFO: renamed from: ym.f0$a */
    public static final class a implements DatePickerView.InterfaceC12869b {
        public a() {
        }

        @Override // com.zijun.zrun.p266ui.view.DatePickerView.InterfaceC12869b
        /* JADX INFO: renamed from: a */
        public void mo69610a(Date date, int i10, Date date2, Date date3) {
            date.getClass();
            date2.getClass();
            date3.getClass();
            C15836a.f84054a.m80962q(C20715f0.this.m8338O()).mo80953a("时间选择：" + date, new Object[0]);
            C20715f0.this.f101774u.setValue(date2);
        }
    }

    /* JADX INFO: renamed from: ym.f0$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.HeartRateDetailViewModel$special$$inlined$flatMapLatest$1", m71961f = "HeartRateDetailViewModel.kt", m71962l = {189}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super List<? extends C16515n>>, Date, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f101779h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f101780i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f101781j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C20715f0 f101782k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC2014e interfaceC2014e, C20715f0 c20715f0) {
            super(3, interfaceC2014e);
            this.f101782k = c20715f0;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f101779h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2028e interfaceC2028e = (InterfaceC2028e) this.f101780i;
                Object obj2 = this.f101781j;
                C20232n<Long, Long> c20232nM99347m = C21318t0.f103244a.m99347m((Date) obj2);
                InterfaceC2026d<List<C16515n>> interfaceC2026dMo81944e = this.f101782k.f101772s.mo81944e(this.f101782k.f101773t, c20232nM99347m.m95606a().longValue(), c20232nM99347m.m95607b().longValue());
                this.f101780i = C13441l.m71974a(interfaceC2028e);
                this.f101781j = C13441l.m71974a(obj2);
                this.f101779h = 1;
                if (C2030f.m8710p(interfaceC2028e, interfaceC2026dMo81944e, this) == objM10689f) {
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

        @Override // no.InterfaceC16572q
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2028e<? super List<? extends C16515n>> interfaceC2028e, Date date, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            b bVar = new b(interfaceC2014e, this.f101782k);
            bVar.f101780i = interfaceC2028e;
            bVar.f101781j = date;
            return bVar.invokeSuspend(C20221e0.f100007a);
        }
    }

    public C20715f0() {
        InterfaceC16125m2 interfaceC16125m2Mo66944r = C17726d0.f90531a.m86442b().mo66944r();
        this.f101772s = interfaceC16125m2Mo66944r;
        String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
        String str = strM99174n != null ? strM99174n : "";
        this.f101773t = str;
        InterfaceC2058w<Date> interfaceC2058wM8759a = C2045m0.m8759a(new Date());
        this.f101774u = interfaceC2058wM8759a;
        this.f101775v = C2030f.m8719y(C2030f.m8694H(interfaceC2058wM8759a, new b(null, this)), C20834e1.m97804b());
        this.f101776w = interfaceC16125m2Mo66944r.mo81942c(str);
        this.f101777x = new a();
    }

    /* JADX INFO: renamed from: U */
    public final int m97399U(List<C16515n> list) {
        list.getClass();
        int iM83030a = 0;
        if (list.isEmpty()) {
            return 0;
        }
        Iterator<C16515n> it = list.iterator();
        while (it.hasNext()) {
            iM83030a += it.next().m83030a();
        }
        return (int) (iM83030a / list.size());
    }

    /* JADX INFO: renamed from: V */
    public final int m97400V(List<C16515n> list) {
        list.getClass();
        if (list.isEmpty()) {
            return 0;
        }
        int iM83030a = list.get(0).m83030a();
        for (C16515n c16515n : list) {
            if (c16515n.m83030a() > iM83030a) {
                iM83030a = c16515n.m83030a();
            }
        }
        return iM83030a;
    }

    /* JADX INFO: renamed from: W */
    public final int m97401W(List<C16515n> list) {
        list.getClass();
        if (list.isEmpty()) {
            return 0;
        }
        int iM83030a = list.get(0).m83030a();
        for (C16515n c16515n : list) {
            if (c16515n.m83030a() < iM83030a) {
                iM83030a = c16515n.m83030a();
            }
        }
        return iM83030a;
    }

    /* JADX INFO: renamed from: X */
    public final InterfaceC2026d<List<C16515n>> m97402X() {
        return this.f101775v;
    }

    /* JADX INFO: renamed from: Y */
    public final InterfaceC2026d<C16515n> m97403Y() {
        return this.f101776w;
    }

    /* JADX INFO: renamed from: Z */
    public final DatePickerView.InterfaceC12869b m97404Z() {
        return this.f101777x;
    }
}
