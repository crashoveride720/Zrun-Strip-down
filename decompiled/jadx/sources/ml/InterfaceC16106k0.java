package ml;

import bo.InterfaceC2014e;
import cm.C2278n;
import co.C2524c;
import java.util.List;
import nl.C16507f;
import p035bp.InterfaceC2026d;
import p314eo.AbstractC13433d;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: ml.k0 */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16106k0 {

    /* JADX INFO: renamed from: ml.k0$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.db.dao.BloodFatDao", m71961f = "BloodFatDao.kt", m71962l = {23, 27, 29}, m71963m = "smartInsert$suspendImpl")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f85002h;

        /* JADX INFO: renamed from: i */
        public Object f85003i;

        /* JADX INFO: renamed from: j */
        public Object f85004j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f85005k;

        /* JADX INFO: renamed from: m */
        public int f85007m;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f85005k = obj;
            this.f85007m |= Integer.MIN_VALUE;
            return InterfaceC16106k0.m81890j(InterfaceC16106k0.this, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009b, code lost:
    
        if (r8.mo81898h(r9, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b9, code lost:
    
        if (r8.mo81896f(r9, r0) == r1) goto L30;
     */
    /* JADX INFO: renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object m81890j(InterfaceC16106k0 interfaceC16106k0, C16507f c16507f, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        a aVar;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f85007m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f85007m = i10 - Integer.MIN_VALUE;
            } else {
                aVar = interfaceC16106k0.new a(interfaceC2014e);
            }
        } else {
            aVar = interfaceC16106k0.new a(interfaceC2014e);
        }
        Object objMo81894d = aVar.f85005k;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f85007m;
        if (i11 == 0) {
            C20234p.m95621b(objMo81894d);
            String strM82971d = c16507f.m82971d();
            long jM82972e = c16507f.m82972e();
            aVar.f85002h = interfaceC16106k0;
            aVar.f85003i = c16507f;
            aVar.f85007m = 1;
            objMo81894d = interfaceC16106k0.mo81894d(strM82971d, jM82972e, aVar);
            if (objMo81894d != objM10689f) {
            }
            return objM10689f;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C20234p.m95621b(objMo81894d);
                return C20221e0.f100007a;
            }
            if (i11 != 3) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objMo81894d);
            return C20221e0.f100007a;
        }
        c16507f = (C16507f) aVar.f85003i;
        interfaceC16106k0 = (InterfaceC16106k0) aVar.f85002h;
        C20234p.m95621b(objMo81894d);
        C16507f c16507f2 = (C16507f) objMo81894d;
        if (c16507f2 != null) {
            c16507f.m82975h(c16507f2.m82969b());
            aVar.f85002h = C13441l.m71974a(interfaceC16106k0);
            aVar.f85003i = C13441l.m71974a(c16507f);
            aVar.f85004j = C13441l.m71974a(c16507f2);
            aVar.f85007m = 2;
        } else {
            aVar.f85002h = C13441l.m71974a(interfaceC16106k0);
            aVar.f85003i = C13441l.m71974a(c16507f);
            aVar.f85004j = C13441l.m71974a(c16507f2);
            aVar.f85007m = 3;
        }
        return objM10689f;
    }

    /* JADX INFO: renamed from: a */
    Object mo81891a(String str, long j10, long j11, InterfaceC2014e<? super List<C16507f>> interfaceC2014e);

    /* JADX INFO: renamed from: b */
    InterfaceC2026d<C16507f> mo81892b(String str, long j10, long j11);

    /* JADX INFO: renamed from: c */
    InterfaceC2026d<C16507f> mo81893c(String str);

    /* JADX INFO: renamed from: d */
    Object mo81894d(String str, long j10, InterfaceC2014e<? super C16507f> interfaceC2014e);

    /* JADX INFO: renamed from: e */
    Object mo81895e(String str, long j10, long j11, InterfaceC2014e<? super C2278n> interfaceC2014e);

    /* JADX INFO: renamed from: f */
    Object mo81896f(C16507f c16507f, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: g */
    Object mo81897g(String str, long j10, long j11, InterfaceC2014e<? super Float> interfaceC2014e);

    /* JADX INFO: renamed from: h */
    Object mo81898h(C16507f c16507f, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: i */
    default Object mo81899i(C16507f c16507f, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return m81890j(this, c16507f, interfaceC2014e);
    }

    /* JADX INFO: renamed from: k */
    Object mo81900k(String str, long j10, long j11, InterfaceC2014e<? super Float> interfaceC2014e);

    /* JADX INFO: renamed from: l */
    Object mo81901l(String str, long j10, long j11, InterfaceC2014e<? super Float> interfaceC2014e);

    /* JADX INFO: renamed from: m */
    Object mo81902m(String str, long j10, long j11, InterfaceC2014e<? super Float> interfaceC2014e);
}
