package p008a7;

import bo.InterfaceC2014e;
import co.C2524c;
import java.io.Closeable;
import jo.C15099c;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import okhttp3.Call;
import okhttp3.Request;
import okhttp3.Response;
import p314eo.AbstractC13433d;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p722x6.C20085o;
import p722x6.C20087q;
import p722x6.InterfaceC20079i;
import p739xn.C20234p;

/* JADX INFO: renamed from: a7.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0142a implements InterfaceC20079i {

    /* JADX INFO: renamed from: a */
    public final Call.Factory f580a;

    /* JADX INFO: renamed from: a7.a$a */
    @InterfaceC13435f(m71960c = "coil3.network.okhttp.internal.CallFactoryNetworkClient", m71961f = "utils.kt", m71962l = {24, 24, 25}, m71963m = "executeRequest-impl")
    public static final class a<T> extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f581h;

        /* JADX INFO: renamed from: i */
        public Object f582i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f583j;

        /* JADX INFO: renamed from: k */
        public int f584k;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f583j = obj;
            this.f584k |= Integer.MIN_VALUE;
            return C0142a.m717e(null, null, null, this);
        }
    }

    public /* synthetic */ C0142a(Call.Factory factory) {
        this.f580a = factory;
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ C0142a m714b(Call.Factory factory) {
        return new C0142a(factory);
    }

    /* JADX INFO: renamed from: c */
    public static Call.Factory m715c(Call.Factory factory) {
        return factory;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m716d(Call.Factory factory, Object obj) {
        return (obj instanceof C0142a) && C15526s.m79938b(factory, ((C0142a) obj).m721h());
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public static <T> Object m717e(Call.Factory factory, C20085o c20085o, InterfaceC16571p<? super C20087q, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super T> interfaceC2014e) throws Throwable {
        a aVar;
        InterfaceC16571p<? super C20087q, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p2;
        Closeable closeable;
        Throwable th2;
        Closeable closeable2;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f584k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f584k = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2014e);
            }
        } else {
            aVar = new a(interfaceC2014e);
        }
        Object objM734h = aVar.f583j;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f584k;
        if (i11 == 0) {
            C20234p.m95621b(objM734h);
            aVar.f581h = interfaceC16571p;
            aVar.f582i = factory;
            aVar.f584k = 1;
            objM734h = C0146e.m734h(c20085o, aVar);
            if (objM734h != objM10689f) {
            }
            return objM10689f;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                closeable2 = (Closeable) aVar.f581h;
                try {
                    C20234p.m95621b(objM734h);
                    C15099c.m78093a(closeable2, null);
                    return objM734h;
                } catch (Throwable th3) {
                    th2 = th3;
                    try {
                        throw th2;
                    } catch (Throwable th4) {
                        C15099c.m78093a(closeable2, th2);
                        throw th4;
                    }
                }
            }
            interfaceC16571p2 = (InterfaceC16571p) aVar.f581h;
            C20234p.m95621b(objM734h);
            closeable = (Closeable) objM734h;
            try {
                C20087q c20087qM733g = C0146e.m733g((Response) closeable);
                aVar.f581h = closeable;
                aVar.f584k = 3;
                objM734h = interfaceC16571p2.invoke(c20087qM733g, aVar);
                if (objM734h != objM10689f) {
                    closeable2 = closeable;
                    C15099c.m78093a(closeable2, null);
                    return objM734h;
                }
                return objM10689f;
            } catch (Throwable th5) {
                th2 = th5;
                closeable2 = closeable;
                throw th2;
            }
        }
        factory = (Call.Factory) aVar.f582i;
        interfaceC16571p = (InterfaceC16571p) aVar.f581h;
        C20234p.m95621b(objM734h);
        Call callNewCall = factory.newCall((Request) objM734h);
        aVar.f581h = interfaceC16571p;
        aVar.f582i = null;
        aVar.f584k = 2;
        objM734h = C0143b.m722a(callNewCall, aVar);
        if (objM734h != objM10689f) {
            interfaceC16571p2 = interfaceC16571p;
            closeable = (Closeable) objM734h;
            C20087q c20087qM733g2 = C0146e.m733g((Response) closeable);
            aVar.f581h = closeable;
            aVar.f584k = 3;
            objM734h = interfaceC16571p2.invoke(c20087qM733g2, aVar);
            if (objM734h != objM10689f) {
                closeable2 = closeable;
                C15099c.m78093a(closeable2, null);
                return objM734h;
            }
        }
        return objM10689f;
    }

    /* JADX INFO: renamed from: f */
    public static int m718f(Call.Factory factory) {
        return factory.hashCode();
    }

    /* JADX INFO: renamed from: g */
    public static String m719g(Call.Factory factory) {
        return "CallFactoryNetworkClient(callFactory=" + factory + ')';
    }

    @Override // p722x6.InterfaceC20079i
    /* JADX INFO: renamed from: a */
    public <T> Object mo720a(C20085o c20085o, InterfaceC16571p<? super C20087q, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super T> interfaceC2014e) {
        return m717e(this.f580a, c20085o, interfaceC16571p, interfaceC2014e);
    }

    public boolean equals(Object obj) {
        return m716d(this.f580a, obj);
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Call.Factory m721h() {
        return this.f580a;
    }

    public int hashCode() {
        return m718f(this.f580a);
    }

    public String toString() {
        return m719g(this.f580a);
    }
}
