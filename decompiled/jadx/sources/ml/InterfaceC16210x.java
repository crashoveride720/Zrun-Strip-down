package ml;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.List;
import nl.C16503d;
import p035bp.InterfaceC2026d;
import p314eo.AbstractC13433d;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: ml.x */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16210x {

    /* JADX INFO: renamed from: ml.x$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.db.dao.BPDao", m71961f = "BPDao.kt", m71962l = {23, 27, 29}, m71963m = "smartInsert$suspendImpl")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f85328h;

        /* JADX INFO: renamed from: i */
        public Object f85329i;

        /* JADX INFO: renamed from: j */
        public Object f85330j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f85331k;

        /* JADX INFO: renamed from: m */
        public int f85333m;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f85331k = obj;
            this.f85333m |= Integer.MIN_VALUE;
            return InterfaceC16210x.m82109e(InterfaceC16210x.this, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009b, code lost:
    
        if (r8.mo81777f(r9, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b9, code lost:
    
        if (r8.mo81779h(r9, r0) == r1) goto L30;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object m82109e(InterfaceC16210x interfaceC16210x, C16503d c16503d, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        a aVar;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f85333m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f85333m = i10 - Integer.MIN_VALUE;
            } else {
                aVar = interfaceC16210x.new a(interfaceC2014e);
            }
        } else {
            aVar = interfaceC16210x.new a(interfaceC2014e);
        }
        Object objMo81776d = aVar.f85331k;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f85333m;
        if (i11 == 0) {
            C20234p.m95621b(objMo81776d);
            String strM82947c = c16503d.m82947c();
            long jM82949e = c16503d.m82949e();
            aVar.f85328h = interfaceC16210x;
            aVar.f85329i = c16503d;
            aVar.f85333m = 1;
            objMo81776d = interfaceC16210x.mo81776d(strM82947c, jM82949e, aVar);
            if (objMo81776d != objM10689f) {
            }
            return objM10689f;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C20234p.m95621b(objMo81776d);
                return C20221e0.f100007a;
            }
            if (i11 != 3) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objMo81776d);
            return C20221e0.f100007a;
        }
        c16503d = (C16503d) aVar.f85329i;
        interfaceC16210x = (InterfaceC16210x) aVar.f85328h;
        C20234p.m95621b(objMo81776d);
        C16503d c16503d2 = (C16503d) objMo81776d;
        if (c16503d2 != null) {
            c16503d.m82950f(c16503d2.m82946b());
            aVar.f85328h = C13441l.m71974a(interfaceC16210x);
            aVar.f85329i = C13441l.m71974a(c16503d);
            aVar.f85330j = C13441l.m71974a(c16503d2);
            aVar.f85333m = 2;
        } else {
            aVar.f85328h = C13441l.m71974a(interfaceC16210x);
            aVar.f85329i = C13441l.m71974a(c16503d);
            aVar.f85330j = C13441l.m71974a(c16503d2);
            aVar.f85333m = 3;
        }
        return objM10689f;
    }

    /* JADX INFO: renamed from: a */
    Object mo81773a(String str, long j10, long j11, InterfaceC2014e<? super List<C16503d>> interfaceC2014e);

    /* JADX INFO: renamed from: b */
    InterfaceC2026d<C16503d> mo81774b(String str, long j10, long j11);

    /* JADX INFO: renamed from: c */
    InterfaceC2026d<C16503d> mo81775c(String str);

    /* JADX INFO: renamed from: d */
    Object mo81776d(String str, long j10, InterfaceC2014e<? super C16503d> interfaceC2014e);

    /* JADX INFO: renamed from: f */
    Object mo81777f(C16503d c16503d, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: g */
    default Object mo81778g(C16503d c16503d, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return m82109e(this, c16503d, interfaceC2014e);
    }

    /* JADX INFO: renamed from: h */
    Object mo81779h(C16503d c16503d, InterfaceC2014e<? super C20221e0> interfaceC2014e);
}
