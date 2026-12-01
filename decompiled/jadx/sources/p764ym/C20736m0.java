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

/* JADX INFO: renamed from: ym.m0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20736m0 extends C1637f {

    /* JADX INFO: renamed from: s */
    public final InterfaceC16183t4 f101872s = C17726d0.f90531a.m86442b().mo66951y();

    /* JADX INFO: renamed from: t */
    public final InterfaceC2058w<List<C2259g1>> f101873t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2041k0<List<C2259g1>> f101874u;

    /* JADX INFO: renamed from: v */
    public final DatePickerView.InterfaceC12869b f101875v;

    /* JADX INFO: renamed from: ym.m0$a */
    public static final class a implements DatePickerView.InterfaceC12869b {
        public a() {
        }

        @Override // com.zijun.zrun.p266ui.view.DatePickerView.InterfaceC12869b
        /* JADX INFO: renamed from: a */
        public void mo69610a(Date date, int i10, Date date2, Date date3) {
            date.getClass();
            date2.getClass();
            date3.getClass();
            C15836a.f84054a.m80962q(C20736m0.this.m8338O()).mo80953a("时间选择：" + date, new Object[0]);
            C20736m0.this.m97464W(date2);
        }
    }

    /* JADX INFO: renamed from: ym.m0$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.SleepMonthViewModel$queryMonthData$1", m71961f = "SleepMonthViewModel.kt", m71962l = {53}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f101877h;

        /* JADX INFO: renamed from: i */
        public Object f101878i;

        /* JADX INFO: renamed from: j */
        public Object f101879j;

        /* JADX INFO: renamed from: k */
        public Object f101880k;

        /* JADX INFO: renamed from: l */
        public int f101881l;

        /* JADX INFO: renamed from: m */
        public int f101882m;

        /* JADX INFO: renamed from: n */
        public long f101883n;

        /* JADX INFO: renamed from: o */
        public long f101884o;

        /* JADX INFO: renamed from: p */
        public int f101885p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ Date f101886q;

        /* JADX INFO: renamed from: r */
        public final /* synthetic */ C20736m0 f101887r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Date date, C20736m0 c20736m0, InterfaceC2014e<? super b> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f101886q = date;
            this.f101887r = c20736m0;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new b(this.f101886q, this.f101887r, interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x005e  */
        /* JADX WARN: Code duplicated, block: B:12:0x00bc A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:15:0x00c8  */
        /* JADX WARN: Code duplicated, block: B:18:0x00d9  */
        /* JADX WARN: Code duplicated, block: B:24:0x00f5 A[LOOP:1: B:22:0x00ef->B:24:0x00f5, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:28:0x0110  */
        /* JADX WARN: Code duplicated, block: B:34:0x012c A[LOOP:3: B:32:0x0126->B:34:0x012c, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:38:0x0147  */
        /* JADX WARN: Code duplicated, block: B:44:0x0164 A[LOOP:5: B:42:0x015e->B:44:0x0164, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:46:0x017c  */
        /* JADX WARN: Code duplicated, block: B:51:0x00e6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:53:0x00d3 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:57:0x011d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:59:0x010a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:63:0x0155 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:65:0x0141 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x00ba -> B:13:0x00bd). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x005e
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 418
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p764ym.C20736m0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C20736m0() {
        InterfaceC2058w<List<C2259g1>> interfaceC2058wM8759a = C2045m0.m8759a(C20803r.m97725l());
        this.f101873t = interfaceC2058wM8759a;
        this.f101874u = C2030f.m8696b(interfaceC2058wM8759a);
        m97464W(C21318t0.f103244a.m99342h(new Date()));
        this.f101875v = new a();
    }

    /* JADX INFO: renamed from: U */
    public final DatePickerView.InterfaceC12869b m97462U() {
        return this.f101875v;
    }

    /* JADX INFO: renamed from: V */
    public final InterfaceC2041k0<List<C2259g1>> m97463V() {
        return this.f101874u;
    }

    /* JADX INFO: renamed from: W */
    public final void m97464W(Date date) {
        m8339P(new b(date, this, null));
    }
}
