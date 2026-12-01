package ml;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.List;
import nl.C16501c;
import p035bp.InterfaceC2026d;
import p314eo.AbstractC13433d;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: ml.p */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16146p {

    /* JADX INFO: renamed from: ml.p$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.db.dao.BODao", m71961f = "BODao.kt", m71962l = {22, 26, 28}, m71963m = "smartInsert$suspendImpl")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f85133h;

        /* JADX INFO: renamed from: i */
        public Object f85134i;

        /* JADX INFO: renamed from: j */
        public Object f85135j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f85136k;

        /* JADX INFO: renamed from: m */
        public int f85138m;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f85136k = obj;
            this.f85138m |= Integer.MIN_VALUE;
            return InterfaceC16146p.m81998e(InterfaceC16146p.this, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009b, code lost:
    
        if (r8.mo82005h(r9, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b9, code lost:
    
        if (r8.mo82003f(r9, r0) == r1) goto L30;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object m81998e(InterfaceC16146p interfaceC16146p, C16501c c16501c, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        a aVar;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f85138m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f85138m = i10 - Integer.MIN_VALUE;
            } else {
                aVar = interfaceC16146p.new a(interfaceC2014e);
            }
        } else {
            aVar = interfaceC16146p.new a(interfaceC2014e);
        }
        Object objMo82002d = aVar.f85136k;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f85138m;
        if (i11 == 0) {
            C20234p.m95621b(objMo82002d);
            String strM82931c = c16501c.m82931c();
            long jM82932d = c16501c.m82932d();
            aVar.f85133h = interfaceC16146p;
            aVar.f85134i = c16501c;
            aVar.f85138m = 1;
            objMo82002d = interfaceC16146p.mo82002d(strM82931c, jM82932d, aVar);
            if (objMo82002d != objM10689f) {
            }
            return objM10689f;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C20234p.m95621b(objMo82002d);
                return C20221e0.f100007a;
            }
            if (i11 != 3) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objMo82002d);
            return C20221e0.f100007a;
        }
        c16501c = (C16501c) aVar.f85134i;
        interfaceC16146p = (InterfaceC16146p) aVar.f85133h;
        C20234p.m95621b(objMo82002d);
        C16501c c16501c2 = (C16501c) objMo82002d;
        if (c16501c2 != null) {
            c16501c.m82933e(c16501c2.m82930b());
            aVar.f85133h = C13441l.m71974a(interfaceC16146p);
            aVar.f85134i = C13441l.m71974a(c16501c);
            aVar.f85135j = C13441l.m71974a(c16501c2);
            aVar.f85138m = 2;
        } else {
            aVar.f85133h = C13441l.m71974a(interfaceC16146p);
            aVar.f85134i = C13441l.m71974a(c16501c);
            aVar.f85135j = C13441l.m71974a(c16501c2);
            aVar.f85138m = 3;
        }
        return objM10689f;
    }

    /* JADX INFO: renamed from: a */
    Object mo81999a(String str, long j10, long j11, InterfaceC2014e<? super List<C16501c>> interfaceC2014e);

    /* JADX INFO: renamed from: b */
    InterfaceC2026d<C16501c> mo82000b(String str, long j10, long j11);

    /* JADX INFO: renamed from: c */
    InterfaceC2026d<C16501c> mo82001c(String str);

    /* JADX INFO: renamed from: d */
    Object mo82002d(String str, long j10, InterfaceC2014e<? super C16501c> interfaceC2014e);

    /* JADX INFO: renamed from: f */
    Object mo82003f(C16501c c16501c, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: g */
    default Object mo82004g(C16501c c16501c, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return m81998e(this, c16501c, interfaceC2014e);
    }

    /* JADX INFO: renamed from: h */
    Object mo82005h(C16501c c16501c, InterfaceC2014e<? super C20221e0> interfaceC2014e);
}
