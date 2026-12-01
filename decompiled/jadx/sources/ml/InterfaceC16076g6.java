package ml;

import bo.InterfaceC2014e;
import cm.C2265i1;
import co.C2524c;
import java.util.List;
import nl.C16498a0;
import p035bp.InterfaceC2026d;
import p314eo.AbstractC13433d;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: ml.g6 */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16076g6 {

    /* JADX INFO: renamed from: ml.g6$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.db.dao.TempDao", m71961f = "TempDao.kt", m71962l = {23, 27, 29}, m71963m = "smartInsert$suspendImpl")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f84914h;

        /* JADX INFO: renamed from: i */
        public Object f84915i;

        /* JADX INFO: renamed from: j */
        public Object f84916j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f84917k;

        /* JADX INFO: renamed from: m */
        public int f84919m;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f84917k = obj;
            this.f84919m |= Integer.MIN_VALUE;
            return InterfaceC16076g6.m81845f(InterfaceC16076g6.this, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009b, code lost:
    
        if (r8.mo81853i(r9, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b9, code lost:
    
        if (r8.mo81851g(r9, r0) == r1) goto L30;
     */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object m81845f(InterfaceC16076g6 interfaceC16076g6, C16498a0 c16498a0, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        a aVar;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f84919m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f84919m = i10 - Integer.MIN_VALUE;
            } else {
                aVar = interfaceC16076g6.new a(interfaceC2014e);
            }
        } else {
            aVar = interfaceC16076g6.new a(interfaceC2014e);
        }
        Object objMo81849d = aVar.f84917k;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f84919m;
        if (i11 == 0) {
            C20234p.m95621b(objMo81849d);
            String strM82906c = c16498a0.m82906c();
            long jM82908e = c16498a0.m82908e();
            aVar.f84914h = interfaceC16076g6;
            aVar.f84915i = c16498a0;
            aVar.f84919m = 1;
            objMo81849d = interfaceC16076g6.mo81849d(strM82906c, jM82908e, aVar);
            if (objMo81849d != objM10689f) {
            }
            return objM10689f;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C20234p.m95621b(objMo81849d);
                return C20221e0.f100007a;
            }
            if (i11 != 3) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objMo81849d);
            return C20221e0.f100007a;
        }
        c16498a0 = (C16498a0) aVar.f84915i;
        interfaceC16076g6 = (InterfaceC16076g6) aVar.f84914h;
        C20234p.m95621b(objMo81849d);
        C16498a0 c16498a1 = (C16498a0) objMo81849d;
        if (c16498a1 != null) {
            c16498a0.m82909f(c16498a1.m82905b());
            aVar.f84914h = C13441l.m71974a(interfaceC16076g6);
            aVar.f84915i = C13441l.m71974a(c16498a0);
            aVar.f84916j = C13441l.m71974a(c16498a1);
            aVar.f84919m = 2;
        } else {
            aVar.f84914h = C13441l.m71974a(interfaceC16076g6);
            aVar.f84915i = C13441l.m71974a(c16498a0);
            aVar.f84916j = C13441l.m71974a(c16498a1);
            aVar.f84919m = 3;
        }
        return objM10689f;
    }

    /* JADX INFO: renamed from: a */
    Object mo81846a(String str, long j10, long j11, InterfaceC2014e<? super List<C16498a0>> interfaceC2014e);

    /* JADX INFO: renamed from: b */
    InterfaceC2026d<C16498a0> mo81847b(String str, long j10, long j11);

    /* JADX INFO: renamed from: c */
    InterfaceC2026d<C16498a0> mo81848c(String str);

    /* JADX INFO: renamed from: d */
    Object mo81849d(String str, long j10, InterfaceC2014e<? super C16498a0> interfaceC2014e);

    /* JADX INFO: renamed from: e */
    Object mo81850e(String str, long j10, long j11, InterfaceC2014e<? super C2265i1> interfaceC2014e);

    /* JADX INFO: renamed from: g */
    Object mo81851g(C16498a0 c16498a0, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: h */
    default Object mo81852h(C16498a0 c16498a0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return m81845f(this, c16498a0, interfaceC2014e);
    }

    /* JADX INFO: renamed from: i */
    Object mo81853i(C16498a0 c16498a0, InterfaceC2014e<? super C20221e0> interfaceC2014e);
}
