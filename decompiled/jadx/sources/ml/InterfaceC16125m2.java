package ml;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.List;
import nl.C16515n;
import p035bp.InterfaceC2026d;
import p314eo.AbstractC13433d;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: ml.m2 */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16125m2 {

    /* JADX INFO: renamed from: ml.m2$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.db.dao.HeartRateDao", m71961f = "HeartRateDao.kt", m71962l = {25, 29, 31}, m71963m = "smartInsert$suspendImpl")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f85059h;

        /* JADX INFO: renamed from: i */
        public Object f85060i;

        /* JADX INFO: renamed from: j */
        public Object f85061j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f85062k;

        /* JADX INFO: renamed from: m */
        public int f85064m;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f85062k = obj;
            this.f85064m |= Integer.MIN_VALUE;
            return InterfaceC16125m2.m81939f(InterfaceC16125m2.this, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009b, code lost:
    
        if (r8.mo81946h(r9, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b9, code lost:
    
        if (r8.mo81947i(r9, r0) == r1) goto L30;
     */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object m81939f(InterfaceC16125m2 interfaceC16125m2, C16515n c16515n, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        a aVar;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f85064m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f85064m = i10 - Integer.MIN_VALUE;
            } else {
                aVar = interfaceC16125m2.new a(interfaceC2014e);
            }
        } else {
            aVar = interfaceC16125m2.new a(interfaceC2014e);
        }
        Object objMo81943d = aVar.f85062k;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f85064m;
        if (i11 == 0) {
            C20234p.m95621b(objMo81943d);
            String strM83032c = c16515n.m83032c();
            long jM83033d = c16515n.m83033d();
            aVar.f85059h = interfaceC16125m2;
            aVar.f85060i = c16515n;
            aVar.f85064m = 1;
            objMo81943d = interfaceC16125m2.mo81943d(strM83032c, jM83033d, aVar);
            if (objMo81943d != objM10689f) {
            }
            return objM10689f;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C20234p.m95621b(objMo81943d);
                return C20221e0.f100007a;
            }
            if (i11 != 3) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objMo81943d);
            return C20221e0.f100007a;
        }
        c16515n = (C16515n) aVar.f85060i;
        interfaceC16125m2 = (InterfaceC16125m2) aVar.f85059h;
        C20234p.m95621b(objMo81943d);
        C16515n c16515n2 = (C16515n) objMo81943d;
        if (c16515n2 != null) {
            c16515n.m83034e(c16515n2.m83031b());
            aVar.f85059h = C13441l.m71974a(interfaceC16125m2);
            aVar.f85060i = C13441l.m71974a(c16515n);
            aVar.f85061j = C13441l.m71974a(c16515n2);
            aVar.f85064m = 2;
        } else {
            aVar.f85059h = C13441l.m71974a(interfaceC16125m2);
            aVar.f85060i = C13441l.m71974a(c16515n);
            aVar.f85061j = C13441l.m71974a(c16515n2);
            aVar.f85064m = 3;
        }
        return objM10689f;
    }

    /* JADX INFO: renamed from: a */
    Object mo81940a(String str, long j10, long j11, InterfaceC2014e<? super List<C16515n>> interfaceC2014e);

    /* JADX INFO: renamed from: b */
    InterfaceC2026d<C16515n> mo81941b(String str, long j10, long j11);

    /* JADX INFO: renamed from: c */
    InterfaceC2026d<C16515n> mo81942c(String str);

    /* JADX INFO: renamed from: d */
    Object mo81943d(String str, long j10, InterfaceC2014e<? super C16515n> interfaceC2014e);

    /* JADX INFO: renamed from: e */
    InterfaceC2026d<List<C16515n>> mo81944e(String str, long j10, long j11);

    /* JADX INFO: renamed from: g */
    default Object mo81945g(C16515n c16515n, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return m81939f(this, c16515n, interfaceC2014e);
    }

    /* JADX INFO: renamed from: h */
    Object mo81946h(C16515n c16515n, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: i */
    Object mo81947i(C16515n c16515n, InterfaceC2014e<? super C20221e0> interfaceC2014e);
}
