package ml;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.List;
import nl.C16527z;
import p035bp.InterfaceC2026d;
import p314eo.AbstractC13433d;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: ml.y5 */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16224y5 {

    /* JADX INFO: renamed from: ml.y5$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.db.dao.StressDao", m71961f = "StressDao.kt", m71962l = {22, 26, 28}, m71963m = "smartInsert$suspendImpl")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f85380h;

        /* JADX INFO: renamed from: i */
        public Object f85381i;

        /* JADX INFO: renamed from: j */
        public Object f85382j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f85383k;

        /* JADX INFO: renamed from: m */
        public int f85385m;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f85383k = obj;
            this.f85385m |= Integer.MIN_VALUE;
            return InterfaceC16224y5.m82134f(InterfaceC16224y5.this, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009b, code lost:
    
        if (r8.mo81829h(r9, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b9, code lost:
    
        if (r8.mo81828g(r9, r0) == r1) goto L30;
     */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object m82134f(InterfaceC16224y5 interfaceC16224y5, C16527z c16527z, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        a aVar;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f85385m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f85385m = i10 - Integer.MIN_VALUE;
            } else {
                aVar = interfaceC16224y5.new a(interfaceC2014e);
            }
        } else {
            aVar = interfaceC16224y5.new a(interfaceC2014e);
        }
        Object objMo81826d = aVar.f85383k;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f85385m;
        if (i11 == 0) {
            C20234p.m95621b(objMo81826d);
            String strM83123b = c16527z.m83123b();
            long jM83125d = c16527z.m83125d();
            aVar.f85380h = interfaceC16224y5;
            aVar.f85381i = c16527z;
            aVar.f85385m = 1;
            objMo81826d = interfaceC16224y5.mo81826d(strM83123b, jM83125d, aVar);
            if (objMo81826d != objM10689f) {
            }
            return objM10689f;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C20234p.m95621b(objMo81826d);
                return C20221e0.f100007a;
            }
            if (i11 != 3) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objMo81826d);
            return C20221e0.f100007a;
        }
        c16527z = (C16527z) aVar.f85381i;
        interfaceC16224y5 = (InterfaceC16224y5) aVar.f85380h;
        C20234p.m95621b(objMo81826d);
        C16527z c16527z2 = (C16527z) objMo81826d;
        if (c16527z2 != null) {
            c16527z.m83126e(c16527z2.m83122a());
            aVar.f85380h = C13441l.m71974a(interfaceC16224y5);
            aVar.f85381i = C13441l.m71974a(c16527z);
            aVar.f85382j = C13441l.m71974a(c16527z2);
            aVar.f85385m = 2;
        } else {
            aVar.f85380h = C13441l.m71974a(interfaceC16224y5);
            aVar.f85381i = C13441l.m71974a(c16527z);
            aVar.f85382j = C13441l.m71974a(c16527z2);
            aVar.f85385m = 3;
        }
        return objM10689f;
    }

    /* JADX INFO: renamed from: a */
    Object mo81823a(String str, long j10, long j11, InterfaceC2014e<? super List<C16527z>> interfaceC2014e);

    /* JADX INFO: renamed from: b */
    InterfaceC2026d<C16527z> mo81824b(String str, long j10, long j11);

    /* JADX INFO: renamed from: c */
    InterfaceC2026d<C16527z> mo81825c(String str);

    /* JADX INFO: renamed from: d */
    Object mo81826d(String str, long j10, InterfaceC2014e<? super C16527z> interfaceC2014e);

    /* JADX INFO: renamed from: e */
    default Object mo81827e(C16527z c16527z, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return m82134f(this, c16527z, interfaceC2014e);
    }

    /* JADX INFO: renamed from: g */
    Object mo81828g(C16527z c16527z, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: h */
    Object mo81829h(C16527z c16527z, InterfaceC2014e<? super C20221e0> interfaceC2014e);
}
