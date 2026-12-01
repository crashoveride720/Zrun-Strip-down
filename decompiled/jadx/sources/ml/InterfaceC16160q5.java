package ml;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.List;
import nl.C16526y;
import p035bp.InterfaceC2026d;
import p314eo.AbstractC13433d;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: ml.q5 */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16160q5 {

    /* JADX INFO: renamed from: ml.q5$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.db.dao.StepDao", m71961f = "StepDao.kt", m71962l = {22, 26, 28}, m71963m = "smartInsert$suspendImpl")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f85176h;

        /* JADX INFO: renamed from: i */
        public Object f85177i;

        /* JADX INFO: renamed from: j */
        public Object f85178j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f85179k;

        /* JADX INFO: renamed from: m */
        public int f85181m;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f85179k = obj;
            this.f85181m |= Integer.MIN_VALUE;
            return InterfaceC16160q5.m82023c(InterfaceC16160q5.this, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009b, code lost:
    
        if (r8.mo82027e(r9, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b9, code lost:
    
        if (r8.mo82029g(r9, r0) == r1) goto L30;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object m82023c(InterfaceC16160q5 interfaceC16160q5, C16526y c16526y, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        a aVar;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f85181m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f85181m = i10 - Integer.MIN_VALUE;
            } else {
                aVar = interfaceC16160q5.new a(interfaceC2014e);
            }
        } else {
            aVar = interfaceC16160q5.new a(interfaceC2014e);
        }
        Object objMo82026d = aVar.f85179k;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f85181m;
        if (i11 == 0) {
            C20234p.m95621b(objMo82026d);
            String strM83112d = c16526y.m83112d();
            long jM83116h = c16526y.m83116h();
            aVar.f85176h = interfaceC16160q5;
            aVar.f85177i = c16526y;
            aVar.f85181m = 1;
            objMo82026d = interfaceC16160q5.mo82026d(strM83112d, jM83116h, aVar);
            if (objMo82026d != objM10689f) {
            }
            return objM10689f;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C20234p.m95621b(objMo82026d);
                return C20221e0.f100007a;
            }
            if (i11 != 3) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objMo82026d);
            return C20221e0.f100007a;
        }
        c16526y = (C16526y) aVar.f85177i;
        interfaceC16160q5 = (InterfaceC16160q5) aVar.f85176h;
        C20234p.m95621b(objMo82026d);
        C16526y c16526y2 = (C16526y) objMo82026d;
        if (c16526y2 != null) {
            c16526y.m83119k(c16526y2.m83111c());
            aVar.f85176h = C13441l.m71974a(interfaceC16160q5);
            aVar.f85177i = C13441l.m71974a(c16526y);
            aVar.f85178j = C13441l.m71974a(c16526y2);
            aVar.f85181m = 2;
        } else {
            aVar.f85176h = C13441l.m71974a(interfaceC16160q5);
            aVar.f85177i = C13441l.m71974a(c16526y);
            aVar.f85178j = C13441l.m71974a(c16526y2);
            aVar.f85181m = 3;
        }
        return objM10689f;
    }

    /* JADX INFO: renamed from: a */
    Object mo82024a(String str, long j10, long j11, InterfaceC2014e<? super List<C16526y>> interfaceC2014e);

    /* JADX INFO: renamed from: b */
    default Object mo82025b(C16526y c16526y, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return m82023c(this, c16526y, interfaceC2014e);
    }

    /* JADX INFO: renamed from: d */
    Object mo82026d(String str, long j10, InterfaceC2014e<? super C16526y> interfaceC2014e);

    /* JADX INFO: renamed from: e */
    Object mo82027e(C16526y c16526y, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: f */
    C16526y mo82028f(String str, long j10, long j11);

    /* JADX INFO: renamed from: g */
    Object mo82029g(C16526y c16526y, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: h */
    InterfaceC2026d<C16526y> mo82030h(String str, long j10, long j11);
}
