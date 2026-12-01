package ml;

import bo.InterfaceC2014e;
import cm.C2274l1;
import co.C2524c;
import java.util.List;
import nl.C16500b0;
import p035bp.InterfaceC2026d;
import p314eo.AbstractC13433d;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: ml.p6 */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16153p6 {

    /* JADX INFO: renamed from: ml.p6$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.db.dao.UricAcidDao", m71961f = "UricAcidDao.kt", m71962l = {23, 27, 29}, m71963m = "smartInsert$suspendImpl")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f85154h;

        /* JADX INFO: renamed from: i */
        public Object f85155i;

        /* JADX INFO: renamed from: j */
        public Object f85156j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f85157k;

        /* JADX INFO: renamed from: m */
        public int f85159m;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f85157k = obj;
            this.f85159m |= Integer.MIN_VALUE;
            return InterfaceC16153p6.m82014i(InterfaceC16153p6.this, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009b, code lost:
    
        if (r8.mo82022h(r9, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b9, code lost:
    
        if (r8.mo82021g(r9, r0) == r1) goto L30;
     */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object m82014i(InterfaceC16153p6 interfaceC16153p6, C16500b0 c16500b0, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        a aVar;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f85159m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f85159m = i10 - Integer.MIN_VALUE;
            } else {
                aVar = interfaceC16153p6.new a(interfaceC2014e);
            }
        } else {
            aVar = interfaceC16153p6.new a(interfaceC2014e);
        }
        Object objMo82018d = aVar.f85157k;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f85159m;
        if (i11 == 0) {
            C20234p.m95621b(objMo82018d);
            String strM82925b = c16500b0.m82925b();
            long jM82926c = c16500b0.m82926c();
            aVar.f85154h = interfaceC16153p6;
            aVar.f85155i = c16500b0;
            aVar.f85159m = 1;
            objMo82018d = interfaceC16153p6.mo82018d(strM82925b, jM82926c, aVar);
            if (objMo82018d != objM10689f) {
            }
            return objM10689f;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C20234p.m95621b(objMo82018d);
                return C20221e0.f100007a;
            }
            if (i11 != 3) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objMo82018d);
            return C20221e0.f100007a;
        }
        c16500b0 = (C16500b0) aVar.f85155i;
        interfaceC16153p6 = (InterfaceC16153p6) aVar.f85154h;
        C20234p.m95621b(objMo82018d);
        C16500b0 c16500b1 = (C16500b0) objMo82018d;
        if (c16500b1 != null) {
            c16500b0.m82928e(c16500b1.m82924a());
            aVar.f85154h = C13441l.m71974a(interfaceC16153p6);
            aVar.f85155i = C13441l.m71974a(c16500b0);
            aVar.f85156j = C13441l.m71974a(c16500b1);
            aVar.f85159m = 2;
        } else {
            aVar.f85154h = C13441l.m71974a(interfaceC16153p6);
            aVar.f85155i = C13441l.m71974a(c16500b0);
            aVar.f85156j = C13441l.m71974a(c16500b1);
            aVar.f85159m = 3;
        }
        return objM10689f;
    }

    /* JADX INFO: renamed from: a */
    Object mo82015a(String str, long j10, long j11, InterfaceC2014e<? super List<C16500b0>> interfaceC2014e);

    /* JADX INFO: renamed from: b */
    InterfaceC2026d<C16500b0> mo82016b(String str, long j10, long j11);

    /* JADX INFO: renamed from: c */
    InterfaceC2026d<C16500b0> mo82017c(String str);

    /* JADX INFO: renamed from: d */
    Object mo82018d(String str, long j10, InterfaceC2014e<? super C16500b0> interfaceC2014e);

    /* JADX INFO: renamed from: e */
    Object mo82019e(String str, long j10, long j11, InterfaceC2014e<? super C2274l1> interfaceC2014e);

    /* JADX INFO: renamed from: f */
    default Object mo82020f(C16500b0 c16500b0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return m82014i(this, c16500b0, interfaceC2014e);
    }

    /* JADX INFO: renamed from: g */
    Object mo82021g(C16500b0 c16500b0, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: h */
    Object mo82022h(C16500b0 c16500b0, InterfaceC2014e<? super C20221e0> interfaceC2014e);
}
