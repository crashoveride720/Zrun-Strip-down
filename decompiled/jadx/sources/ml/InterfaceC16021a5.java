package ml;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.List;
import nl.C16524w;
import p035bp.InterfaceC2026d;
import p314eo.AbstractC13433d;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: ml.a5 */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16021a5 {

    /* JADX INFO: renamed from: ml.a5$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.db.dao.SportDao", m71961f = "SportDao.kt", m71962l = {23, 27, 29}, m71963m = "smartInsertSport$suspendImpl")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f84776h;

        /* JADX INFO: renamed from: i */
        public Object f84777i;

        /* JADX INFO: renamed from: j */
        public Object f84778j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f84779k;

        /* JADX INFO: renamed from: m */
        public int f84781m;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f84779k = obj;
            this.f84781m |= Integer.MIN_VALUE;
            return InterfaceC16021a5.m81712e(InterfaceC16021a5.this, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a4, code lost:
    
        if (r10.mo81713a(r11, r7) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c2, code lost:
    
        if (r10.mo81717f(r11, r7) == r0) goto L32;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object m81712e(InterfaceC16021a5 interfaceC16021a5, C16524w c16524w, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        a aVar;
        InterfaceC16021a5 interfaceC16021a6;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f84781m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f84781m = i10 - Integer.MIN_VALUE;
            } else {
                aVar = interfaceC16021a5.new a(interfaceC2014e);
            }
        } else {
            aVar = interfaceC16021a5.new a(interfaceC2014e);
        }
        a aVar2 = aVar;
        Object objMo81718g = aVar2.f84779k;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar2.f84781m;
        if (i11 == 0) {
            C20234p.m95621b(objMo81718g);
            String strM83093k = c16524w.m83093k();
            long jM83097o = c16524w.m83097o();
            long jM83091i = c16524w.m83091i();
            aVar2.f84776h = interfaceC16021a5;
            aVar2.f84777i = c16524w;
            aVar2.f84781m = 1;
            objMo81718g = interfaceC16021a5.mo81718g(strM83093k, jM83097o, jM83091i, aVar2);
            if (objMo81718g != objM10689f) {
                interfaceC16021a6 = interfaceC16021a5;
            }
            return objM10689f;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C20234p.m95621b(objMo81718g);
                return C20221e0.f100007a;
            }
            if (i11 != 3) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objMo81718g);
            return C20221e0.f100007a;
        }
        c16524w = (C16524w) aVar2.f84777i;
        interfaceC16021a6 = (InterfaceC16021a5) aVar2.f84776h;
        C20234p.m95621b(objMo81718g);
        C16524w c16524w2 = (C16524w) objMo81718g;
        if (c16524w2 != null) {
            c16524w.m83100r(c16524w2.m83092j());
            aVar2.f84776h = C13441l.m71974a(interfaceC16021a6);
            aVar2.f84777i = C13441l.m71974a(c16524w);
            aVar2.f84778j = C13441l.m71974a(c16524w2);
            aVar2.f84781m = 2;
        } else {
            aVar2.f84776h = C13441l.m71974a(interfaceC16021a6);
            aVar2.f84777i = C13441l.m71974a(c16524w);
            aVar2.f84778j = C13441l.m71974a(c16524w2);
            aVar2.f84781m = 3;
        }
        return objM10689f;
    }

    /* JADX INFO: renamed from: a */
    Object mo81713a(C16524w c16524w, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: b */
    InterfaceC2026d<C16524w> mo81714b(String str, long j10, long j11);

    /* JADX INFO: renamed from: c */
    default Object mo81715c(C16524w c16524w, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return m81712e(this, c16524w, interfaceC2014e);
    }

    /* JADX INFO: renamed from: d */
    Object mo81716d(String str, long j10, long j11, InterfaceC2014e<? super List<C16524w>> interfaceC2014e);

    /* JADX INFO: renamed from: f */
    Object mo81717f(C16524w c16524w, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: g */
    Object mo81718g(String str, long j10, long j11, InterfaceC2014e<? super C16524w> interfaceC2014e);

    /* JADX INFO: renamed from: h */
    Object mo81719h(String str, int i10, long j10, long j11, InterfaceC2014e<? super List<C16524w>> interfaceC2014e);
}
