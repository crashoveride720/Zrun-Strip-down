package p764ym;

import bo.InterfaceC2014e;
import cm.C2259g1;
import com.zijun.zrun.p266ui.view.DatePickerView;
import java.util.Date;
import java.util.List;
import ml.InterfaceC16183t4;
import no.InterfaceC16567l;
import p034bl.C1637f;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p585ql.C17726d0;
import p739xn.C20221e0;
import p765yn.C20803r;
import p789zl.C21318t0;

/* JADX INFO: renamed from: ym.p0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20745p0 extends C1637f {

    /* JADX INFO: renamed from: s */
    public final InterfaceC16183t4 f101903s = C17726d0.f90531a.m86442b().mo66951y();

    /* JADX INFO: renamed from: t */
    public final InterfaceC2058w<List<C2259g1>> f101904t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2041k0<List<C2259g1>> f101905u;

    /* JADX INFO: renamed from: v */
    public final DatePickerView.InterfaceC12869b f101906v;

    /* JADX INFO: renamed from: ym.p0$a */
    public static final class a implements DatePickerView.InterfaceC12869b {
        public a() {
        }

        @Override // com.zijun.zrun.p266ui.view.DatePickerView.InterfaceC12869b
        /* JADX INFO: renamed from: a */
        public void mo69610a(Date date, int i10, Date date2, Date date3) {
            date.getClass();
            date2.getClass();
            date3.getClass();
            C15836a.f84054a.m80962q(C20745p0.this.m8338O()).mo80953a("时间选择：" + date, new Object[0]);
            C20745p0.this.m97480W(date2);
        }
    }

    /* JADX INFO: renamed from: ym.p0$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.SleepWeekViewModel$queryWeekData$1", m71961f = "SleepWeekViewModel.kt", m71962l = {57}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f101908h;

        /* JADX INFO: renamed from: i */
        public Object f101909i;

        /* JADX INFO: renamed from: j */
        public Object f101910j;

        /* JADX INFO: renamed from: k */
        public Object f101911k;

        /* JADX INFO: renamed from: l */
        public int f101912l;

        /* JADX INFO: renamed from: m */
        public long f101913m;

        /* JADX INFO: renamed from: n */
        public long f101914n;

        /* JADX INFO: renamed from: o */
        public int f101915o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ Date f101916p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ C20745p0 f101917q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Date date, C20745p0 c20745p0, InterfaceC2014e<? super b> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f101916p = date;
            this.f101917q = c20745p0;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new b(this.f101916p, this.f101917q, interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0048  */
        /* JADX WARN: Code duplicated, block: B:13:0x00b2 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:16:0x00be  */
        /* JADX WARN: Code duplicated, block: B:19:0x00cf  */
        /* JADX WARN: Code duplicated, block: B:25:0x00eb A[LOOP:1: B:23:0x00e5->B:25:0x00eb, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:29:0x0106  */
        /* JADX WARN: Code duplicated, block: B:35:0x0122 A[LOOP:3: B:33:0x011c->B:35:0x0122, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:39:0x013d  */
        /* JADX WARN: Code duplicated, block: B:45:0x015a A[LOOP:5: B:43:0x0154->B:45:0x015a, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:47:0x0172  */
        /* JADX WARN: Code duplicated, block: B:52:0x00dc A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:54:0x00c9 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:58:0x0113 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:60:0x0100 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:64:0x014b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:66:0x0137 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x00b0 -> B:14:0x00b3). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:29:0x0106
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 407
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p764ym.C20745p0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C20745p0() {
        InterfaceC2058w<List<C2259g1>> interfaceC2058wM8759a = C2045m0.m8759a(C20803r.m97725l());
        this.f101904t = interfaceC2058wM8759a;
        this.f101905u = C2030f.m8696b(interfaceC2058wM8759a);
        m97480W(C21318t0.f103244a.m99344j(new Date()));
        this.f101906v = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public final void m97480W(Date date) {
        m8339P(new b(date, this, null));
    }

    /* JADX INFO: renamed from: T */
    public final InterfaceC16183t4 m97481T() {
        return this.f101903s;
    }

    /* JADX INFO: renamed from: U */
    public final DatePickerView.InterfaceC12869b m97482U() {
        return this.f101906v;
    }

    /* JADX INFO: renamed from: V */
    public final InterfaceC2041k0<List<C2259g1>> m97483V() {
        return this.f101905u;
    }
}
