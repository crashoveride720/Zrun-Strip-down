package ml;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.List;
import nl.C16519r;
import p035bp.InterfaceC2026d;
import p314eo.AbstractC13433d;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: ml.m3 */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16126m3 {

    /* JADX INFO: renamed from: ml.m3$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.db.dao.MetDao", m71961f = "MetDao.kt", m71962l = {22, 26, 28}, m71963m = "smartInsert$suspendImpl")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f85065h;

        /* JADX INFO: renamed from: i */
        public Object f85066i;

        /* JADX INFO: renamed from: j */
        public Object f85067j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f85068k;

        /* JADX INFO: renamed from: m */
        public int f85070m;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f85068k = obj;
            this.f85070m |= Integer.MIN_VALUE;
            return InterfaceC16126m3.m81948h(InterfaceC16126m3.this, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009b, code lost:
    
        if (r8.mo81954f(r9, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b9, code lost:
    
        if (r8.mo81953e(r9, r0) == r1) goto L30;
     */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object m81948h(InterfaceC16126m3 interfaceC16126m3, C16519r c16519r, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        a aVar;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f85070m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f85070m = i10 - Integer.MIN_VALUE;
            } else {
                aVar = interfaceC16126m3.new a(interfaceC2014e);
            }
        } else {
            aVar = interfaceC16126m3.new a(interfaceC2014e);
        }
        Object objMo81952d = aVar.f85068k;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f85070m;
        if (i11 == 0) {
            C20234p.m95621b(objMo81952d);
            String strM83055b = c16519r.m83055b();
            long jM83057d = c16519r.m83057d();
            aVar.f85065h = interfaceC16126m3;
            aVar.f85066i = c16519r;
            aVar.f85070m = 1;
            objMo81952d = interfaceC16126m3.mo81952d(strM83055b, jM83057d, aVar);
            if (objMo81952d != objM10689f) {
            }
            return objM10689f;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C20234p.m95621b(objMo81952d);
                return C20221e0.f100007a;
            }
            if (i11 != 3) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objMo81952d);
            return C20221e0.f100007a;
        }
        c16519r = (C16519r) aVar.f85066i;
        interfaceC16126m3 = (InterfaceC16126m3) aVar.f85065h;
        C20234p.m95621b(objMo81952d);
        C16519r c16519r2 = (C16519r) objMo81952d;
        if (c16519r2 != null) {
            c16519r.m83058e(c16519r2.m83054a());
            aVar.f85065h = C13441l.m71974a(interfaceC16126m3);
            aVar.f85066i = C13441l.m71974a(c16519r);
            aVar.f85067j = C13441l.m71974a(c16519r2);
            aVar.f85070m = 2;
        } else {
            aVar.f85065h = C13441l.m71974a(interfaceC16126m3);
            aVar.f85066i = C13441l.m71974a(c16519r);
            aVar.f85067j = C13441l.m71974a(c16519r2);
            aVar.f85070m = 3;
        }
        return objM10689f;
    }

    /* JADX INFO: renamed from: a */
    Object mo81949a(String str, long j10, long j11, InterfaceC2014e<? super List<C16519r>> interfaceC2014e);

    /* JADX INFO: renamed from: b */
    InterfaceC2026d<C16519r> mo81950b(String str, long j10, long j11);

    /* JADX INFO: renamed from: c */
    InterfaceC2026d<C16519r> mo81951c(String str);

    /* JADX INFO: renamed from: d */
    Object mo81952d(String str, long j10, InterfaceC2014e<? super C16519r> interfaceC2014e);

    /* JADX INFO: renamed from: e */
    Object mo81953e(C16519r c16519r, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: f */
    Object mo81954f(C16519r c16519r, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: g */
    default Object mo81955g(C16519r c16519r, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return m81948h(this, c16519r, interfaceC2014e);
    }
}
