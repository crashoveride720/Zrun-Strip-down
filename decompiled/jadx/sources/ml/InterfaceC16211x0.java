package ml;

import bo.InterfaceC2014e;
import cm.C2281o;
import co.C2524c;
import java.util.List;
import nl.C16508g;
import p035bp.InterfaceC2026d;
import p314eo.AbstractC13433d;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: ml.x0 */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16211x0 {

    /* JADX INFO: renamed from: ml.x0$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.db.dao.BloodSugarDao", m71961f = "BloodSugarDao.kt", m71962l = {24, 28, 30}, m71963m = "smartInsert$suspendImpl")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f85334h;

        /* JADX INFO: renamed from: i */
        public Object f85335i;

        /* JADX INFO: renamed from: j */
        public Object f85336j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f85337k;

        /* JADX INFO: renamed from: m */
        public int f85339m;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f85337k = obj;
            this.f85339m |= Integer.MIN_VALUE;
            return InterfaceC16211x0.m82110g(InterfaceC16211x0.this, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009b, code lost:
    
        if (r8.mo81811i(r9, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b9, code lost:
    
        if (r8.mo81809f(r9, r0) == r1) goto L30;
     */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object m82110g(InterfaceC16211x0 interfaceC16211x0, C16508g c16508g, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        a aVar;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f85339m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f85339m = i10 - Integer.MIN_VALUE;
            } else {
                aVar = interfaceC16211x0.new a(interfaceC2014e);
            }
        } else {
            aVar = interfaceC16211x0.new a(interfaceC2014e);
        }
        Object objMo81807d = aVar.f85337k;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f85339m;
        if (i11 == 0) {
            C20234p.m95621b(objMo81807d);
            String strM82978c = c16508g.m82978c();
            long jM82979d = c16508g.m82979d();
            aVar.f85334h = interfaceC16211x0;
            aVar.f85335i = c16508g;
            aVar.f85339m = 1;
            objMo81807d = interfaceC16211x0.mo81807d(strM82978c, jM82979d, aVar);
            if (objMo81807d != objM10689f) {
            }
            return objM10689f;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C20234p.m95621b(objMo81807d);
                return C20221e0.f100007a;
            }
            if (i11 != 3) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objMo81807d);
            return C20221e0.f100007a;
        }
        c16508g = (C16508g) aVar.f85335i;
        interfaceC16211x0 = (InterfaceC16211x0) aVar.f85334h;
        C20234p.m95621b(objMo81807d);
        C16508g c16508g2 = (C16508g) objMo81807d;
        if (c16508g2 != null) {
            c16508g.m82980e(c16508g2.m82977b());
            aVar.f85334h = C13441l.m71974a(interfaceC16211x0);
            aVar.f85335i = C13441l.m71974a(c16508g);
            aVar.f85336j = C13441l.m71974a(c16508g2);
            aVar.f85339m = 2;
        } else {
            aVar.f85334h = C13441l.m71974a(interfaceC16211x0);
            aVar.f85335i = C13441l.m71974a(c16508g);
            aVar.f85336j = C13441l.m71974a(c16508g2);
            aVar.f85339m = 3;
        }
        return objM10689f;
    }

    /* JADX INFO: renamed from: a */
    Object mo81804a(String str, long j10, long j11, InterfaceC2014e<? super List<C16508g>> interfaceC2014e);

    /* JADX INFO: renamed from: b */
    InterfaceC2026d<C16508g> mo81805b(String str, long j10, long j11);

    /* JADX INFO: renamed from: c */
    InterfaceC2026d<C16508g> mo81806c(String str);

    /* JADX INFO: renamed from: d */
    Object mo81807d(String str, long j10, InterfaceC2014e<? super C16508g> interfaceC2014e);

    /* JADX INFO: renamed from: e */
    Object mo81808e(String str, long j10, long j11, InterfaceC2014e<? super C2281o> interfaceC2014e);

    /* JADX INFO: renamed from: f */
    Object mo81809f(C16508g c16508g, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: h */
    default Object mo81810h(C16508g c16508g, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return m82110g(this, c16508g, interfaceC2014e);
    }

    /* JADX INFO: renamed from: i */
    Object mo81811i(C16508g c16508g, InterfaceC2014e<? super C20221e0> interfaceC2014e);
}
