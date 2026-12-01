package om;

import bo.InterfaceC2014e;
import cm.C2239a;
import co.C2524c;
import com.artillery.ctc.CtHelper;
import com.artillery.ctc.interfaces.ISimpleCallback;
import java.util.List;
import ml.InterfaceC16015a;
import nl.C16497a;
import no.InterfaceC16567l;
import p034bl.C1637f;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p288dl.AbstractC13153g;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p585ql.C17719b;
import p585ql.C17726d0;
import p585ql.C17762r;
import p585ql.EnumC17729e0;
import p614rp.C18248r0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p789zl.C21275b0;

/* JADX INFO: renamed from: om.x */
/* JADX INFO: loaded from: classes5.dex */
public final class C16987x extends C1637f {

    /* JADX INFO: renamed from: s */
    public final InterfaceC16015a f87477s = C17726d0.f90531a.m86442b().mo66931e();

    /* JADX INFO: renamed from: t */
    public final C17719b f87478t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2021a0<AbstractC13153g> f87479u;

    /* JADX INFO: renamed from: om.x$a */
    public static final class a implements ISimpleCallback {
        public a() {
        }

        @Override // com.artillery.ctc.interfaces.ISimpleCallback
        public void onSuccess(String str) {
            str.getClass();
            C15836a.f84054a.m80962q(C16987x.this.m8338O()).mo80953a("设置AI SDK版本成功：" + str, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: om.x$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.AiDialViewModel$2", m71961f = "AiDialViewModel.kt", m71962l = {41}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f87481h;

        /* JADX INFO: renamed from: om.x$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C16987x f87483a;

            public a(C16987x c16987x) {
                this.f87483a = c16987x;
            }

            /* JADX INFO: renamed from: a */
            public final Object m84400a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f87483a.f87478t.m86431w(i10);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m84400a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C16987x.this.new b(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f87481h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<Integer> interfaceC2021a0M86763A1 = C17762r.f90892k1.m86958a().m86763A1();
                a aVar = new a(C16987x.this);
                this.f87481h = 1;
                if (interfaceC2021a0M86763A1.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C16987x() {
        C17719b c17719bM86435a = C17719b.f90458u.m86435a();
        this.f87478t = c17719bM86435a;
        this.f87479u = c17719bM86435a.m86426r();
        c17719bM86435a.m86414R(EnumC17729e0.AI_DIAL);
        CtHelper.Companion.get().aiStyle(3, null, new a());
        m8339P(new b(null));
    }

    /* JADX INFO: renamed from: S */
    public final List<C2239a> m84393S() {
        return this.f87478t.m86425q();
    }

    /* JADX INFO: renamed from: T */
    public final InterfaceC2026d<List<C16497a>> m84394T() {
        String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
        InterfaceC16015a interfaceC16015a = this.f87477s;
        strM99174n.getClass();
        return interfaceC16015a.mo81686b(strM99174n);
    }

    /* JADX INFO: renamed from: U */
    public final InterfaceC2021a0<AbstractC13153g> m84395U() {
        return this.f87479u;
    }

    /* JADX INFO: renamed from: V */
    public final void m84396V() {
        this.f87478t.m86401E();
    }

    /* JADX INFO: renamed from: W */
    public final void m84397W() {
        this.f87478t.m86402F();
    }

    /* JADX INFO: renamed from: X */
    public final void m84398X(String str) {
        str.getClass();
        this.f87478t.m86413Q(str);
    }
}
