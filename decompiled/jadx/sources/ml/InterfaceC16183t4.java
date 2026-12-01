package ml;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.List;
import nl.C16523v;
import p035bp.InterfaceC2026d;
import p314eo.AbstractC13433d;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: ml.t4 */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16183t4 {

    /* JADX INFO: renamed from: ml.t4$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.db.dao.SleepDao", m71961f = "SleepDao.kt", m71962l = {23, 27, 29}, m71963m = "smartInsert$suspendImpl")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f85253h;

        /* JADX INFO: renamed from: i */
        public Object f85254i;

        /* JADX INFO: renamed from: j */
        public Object f85255j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f85256k;

        /* JADX INFO: renamed from: m */
        public int f85258m;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f85256k = obj;
            this.f85258m |= Integer.MIN_VALUE;
            return InterfaceC16183t4.m82059f(InterfaceC16183t4.this, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009b, code lost:
    
        if (r8.mo82062c(r9, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b9, code lost:
    
        if (r8.mo82061b(r9, r0) == r1) goto L30;
     */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object m82059f(InterfaceC16183t4 interfaceC16183t4, C16523v c16523v, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        a aVar;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f85258m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f85258m = i10 - Integer.MIN_VALUE;
            } else {
                aVar = interfaceC16183t4.new a(interfaceC2014e);
            }
        } else {
            aVar = interfaceC16183t4.new a(interfaceC2014e);
        }
        Object objMo82063d = aVar.f85256k;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f85258m;
        if (i11 == 0) {
            C20234p.m95621b(objMo82063d);
            String strM83079c = c16523v.m83079c();
            long jM83080d = c16523v.m83080d();
            aVar.f85253h = interfaceC16183t4;
            aVar.f85254i = c16523v;
            aVar.f85258m = 1;
            objMo82063d = interfaceC16183t4.mo82063d(strM83079c, jM83080d, aVar);
            if (objMo82063d != objM10689f) {
            }
            return objM10689f;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C20234p.m95621b(objMo82063d);
                return C20221e0.f100007a;
            }
            if (i11 != 3) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objMo82063d);
            return C20221e0.f100007a;
        }
        c16523v = (C16523v) aVar.f85254i;
        interfaceC16183t4 = (InterfaceC16183t4) aVar.f85253h;
        C20234p.m95621b(objMo82063d);
        C16523v c16523v2 = (C16523v) objMo82063d;
        if (c16523v2 != null) {
            c16523v.m83082f(c16523v2.m83078b());
            aVar.f85253h = C13441l.m71974a(interfaceC16183t4);
            aVar.f85254i = C13441l.m71974a(c16523v);
            aVar.f85255j = C13441l.m71974a(c16523v2);
            aVar.f85258m = 2;
        } else {
            aVar.f85253h = C13441l.m71974a(interfaceC16183t4);
            aVar.f85254i = C13441l.m71974a(c16523v);
            aVar.f85255j = C13441l.m71974a(c16523v2);
            aVar.f85258m = 3;
        }
        return objM10689f;
    }

    /* JADX INFO: renamed from: a */
    Object mo82060a(String str, long j10, long j11, InterfaceC2014e<? super List<C16523v>> interfaceC2014e);

    /* JADX INFO: renamed from: b */
    Object mo82061b(C16523v c16523v, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: c */
    Object mo82062c(C16523v c16523v, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: d */
    Object mo82063d(String str, long j10, InterfaceC2014e<? super C16523v> interfaceC2014e);

    /* JADX INFO: renamed from: e */
    InterfaceC2026d<List<C16523v>> mo82064e(String str, long j10, long j11);

    /* JADX INFO: renamed from: g */
    default Object mo82065g(C16523v c16523v, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return m82059f(this, c16523v, interfaceC2014e);
    }
}
