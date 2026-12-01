package ml;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.List;
import nl.C16522u;
import p035bp.InterfaceC2026d;
import p314eo.AbstractC13433d;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: ml.n4 */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16135n4 {

    /* JADX INFO: renamed from: ml.n4$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.db.dao.ScheduleReminderDao", m71961f = "ScheduleReminderDao.kt", m71962l = {46, 48}, m71963m = "replaceAll$suspendImpl")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f85094h;

        /* JADX INFO: renamed from: i */
        public Object f85095i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f85096j;

        /* JADX INFO: renamed from: l */
        public int f85098l;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f85096j = obj;
            this.f85098l |= Integer.MIN_VALUE;
            return InterfaceC16135n4.m81968c(InterfaceC16135n4.this, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0073, code lost:
    
        if (r5.mo81969a(r6, r0) == r1) goto L23;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object m81968c(InterfaceC16135n4 interfaceC16135n4, List<C16522u> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        a aVar;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f85098l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f85098l = i10 - Integer.MIN_VALUE;
            } else {
                aVar = interfaceC16135n4.new a(interfaceC2014e);
            }
        } else {
            aVar = interfaceC16135n4.new a(interfaceC2014e);
        }
        Object obj = aVar.f85096j;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f85098l;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            aVar.f85094h = interfaceC16135n4;
            aVar.f85095i = list;
            aVar.f85098l = 1;
            if (interfaceC16135n4.mo81970b(aVar) != objM10689f) {
            }
            return objM10689f;
        }
        if (i11 == 1) {
            list = (List) aVar.f85095i;
            interfaceC16135n4 = (InterfaceC16135n4) aVar.f85094h;
            C20234p.m95621b(obj);
        } else {
            if (i11 != 2) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
        }
        return C20221e0.f100007a;
        if (list.isEmpty()) {
            return C20221e0.f100007a;
        }
        aVar.f85094h = C13441l.m71974a(interfaceC16135n4);
        aVar.f85095i = C13441l.m71974a(list);
        aVar.f85098l = 2;
    }

    /* JADX INFO: renamed from: a */
    Object mo81969a(List<C16522u> list, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: b */
    Object mo81970b(InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: d */
    InterfaceC2026d<List<C16522u>> mo81971d(long j10, int i10);

    /* JADX INFO: renamed from: e */
    default Object mo81972e(List<C16522u> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return m81968c(this, list, interfaceC2014e);
    }

    /* JADX INFO: renamed from: f */
    InterfaceC2026d<List<C16522u>> mo81973f();
}
