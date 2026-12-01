package p749y6;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.List;
import java.util.Map;
import p272d2.C12946b;
import p314eo.AbstractC13433d;
import p314eo.InterfaceC13435f;
import p465lo.C15829a;
import p553p6.InterfaceC17392a;
import p614rp.C18230i0;
import p614rp.C18231j;
import p614rp.C18248r0;
import p614rp.InterfaceC18233k;
import p687vo.C19614g0;
import p722x6.C20084n;
import p722x6.C20087q;
import p722x6.InterfaceC20088r;
import p739xn.C20234p;

/* JADX INFO: renamed from: y6.e */
/* JADX INFO: loaded from: classes.dex */
public final class C20558e {

    /* JADX INFO: renamed from: y6.e$a */
    @InterfaceC13435f(m71960c = "coil3.network.internal.UtilsKt", m71961f = "utils.kt", m71962l = {31}, m71963m = "readBuffer")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f101220h;

        /* JADX INFO: renamed from: i */
        public Object f101221i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f101222j;

        /* JADX INFO: renamed from: k */
        public int f101223k;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f101222j = obj;
            this.f101223k |= Integer.MIN_VALUE;
            return C20558e.m96974e(null, this);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m96970a(InterfaceC17392a.b bVar) {
        try {
            bVar.abort();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static final C20084n.a m96971b(C20084n.a aVar, String str) {
        int iM93917l0 = C19614g0.m93917l0(str, ':', 0, false, 6, null);
        if (iM93917l0 != -1) {
            aVar.m95228a(C19614g0.m93920m1(str.substring(0, iM93917l0)).toString(), str.substring(iM93917l0 + 1));
            return aVar;
        }
        C18230i0.m88597a("Unexpected header: ", str);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final void m96972c(AutoCloseable autoCloseable) {
        try {
            C12946b.m69853a(autoCloseable);
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    public static final C20084n m96973d(C20084n c20084n, C20084n c20084n2) {
        C20084n.a aVarM95227d = c20084n.m95227d();
        for (Map.Entry<String, List<String>> entry : c20084n2.m95225b().entrySet()) {
            aVarM95227d.m95231d(entry.getKey(), entry.getValue());
        }
        return aVarM95227d.m95229b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public static final Object m96974e(InterfaceC20088r interfaceC20088r, InterfaceC2014e<? super C18231j> interfaceC2014e) throws Exception {
        a aVar;
        AutoCloseable autoCloseable;
        Throwable th2;
        AutoCloseable autoCloseable2;
        InterfaceC18233k interfaceC18233k;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f101223k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f101223k = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2014e);
            }
        } else {
            aVar = new a(interfaceC2014e);
        }
        Object obj = aVar.f101222j;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f101223k;
        if (i11 != 0) {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            interfaceC18233k = (C18231j) aVar.f101221i;
            autoCloseable = (AutoCloseable) aVar.f101220h;
            try {
                C20234p.m95621b(obj);
                autoCloseable2 = autoCloseable;
                C15829a.m80880a(autoCloseable2, null);
                return interfaceC18233k;
            } catch (Throwable th3) {
                th2 = th3;
                try {
                    throw th2;
                } catch (Throwable th4) {
                    C15829a.m80880a(autoCloseable, th2);
                    throw th4;
                }
            }
        }
        C20234p.m95621b(obj);
        try {
            InterfaceC18233k c18231j = new C18231j();
            aVar.f101220h = interfaceC20088r;
            aVar.f101221i = c18231j;
            aVar.f101223k = 1;
            if (interfaceC20088r.mo95245h(c18231j, aVar) == objM10689f) {
                return objM10689f;
            }
            autoCloseable2 = interfaceC20088r;
            interfaceC18233k = c18231j;
            C15829a.m80880a(autoCloseable2, null);
            return interfaceC18233k;
        } catch (Throwable th5) {
            autoCloseable = interfaceC20088r;
            th2 = th5;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC20088r m96975f(C20087q c20087q) {
        InterfaceC20088r interfaceC20088rM95239c = c20087q.m95239c();
        if (interfaceC20088rM95239c != null) {
            return interfaceC20088rM95239c;
        }
        C18248r0.m88772a("body == null");
        return null;
    }
}
