package p008a7;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p314eo.AbstractC13433d;
import p314eo.InterfaceC13435f;
import p614rp.C18231j;
import p614rp.C18241o;
import p614rp.C18248r0;
import p614rp.InterfaceC18235l;
import p722x6.C20080j;
import p722x6.C20084n;
import p722x6.C20085o;
import p722x6.C20087q;
import p722x6.InterfaceC20086p;
import p739xn.C20232n;
import p739xn.C20234p;

/* JADX INFO: renamed from: a7.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0146e {

    /* JADX INFO: renamed from: a7.e$a */
    @InterfaceC13435f(m71960c = "coil3.network.okhttp.internal.UtilsKt", m71961f = "utils.kt", m71962l = {39}, m71963m = "readByteString")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f587h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f588i;

        /* JADX INFO: renamed from: j */
        public int f589j;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f588i = obj;
            this.f589j |= Integer.MIN_VALUE;
            return C0146e.m730d(null, this);
        }
    }

    /* JADX INFO: renamed from: a7.e$b */
    @InterfaceC13435f(m71960c = "coil3.network.okhttp.internal.UtilsKt", m71961f = "utils.kt", m71962l = {32}, m71963m = "toRequest")
    public static final class b extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f590h;

        /* JADX INFO: renamed from: i */
        public Object f591i;

        /* JADX INFO: renamed from: j */
        public Object f592j;

        /* JADX INFO: renamed from: k */
        public Object f593k;

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f594l;

        /* JADX INFO: renamed from: m */
        public int f595m;

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f594l = obj;
            this.f595m |= Integer.MIN_VALUE;
            return C0146e.m734h(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m730d(InterfaceC20086p interfaceC20086p, InterfaceC2014e<? super C18241o> interfaceC2014e) throws Throwable {
        a aVar;
        C18231j c18231j;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f589j;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f589j = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2014e);
            }
        } else {
            aVar = new a(interfaceC2014e);
        }
        Object obj = aVar.f588i;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f589j;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            C18231j c18231j2 = new C18231j();
            aVar.f587h = c18231j2;
            aVar.f589j = 1;
            if (interfaceC20086p.m95236h(c18231j2, aVar) == objM10689f) {
                return objM10689f;
            }
            c18231j = c18231j2;
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c18231j = (C18231j) aVar.f587h;
            C20234p.m95621b(obj);
        }
        return c18231j.mo88633c1();
    }

    /* JADX INFO: renamed from: e */
    public static final Headers m731e(C20084n c20084n) {
        Headers.Builder builder = new Headers.Builder();
        for (Map.Entry<String, List<String>> entry : c20084n.m95225b().entrySet()) {
            String key = entry.getKey();
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                builder.addUnsafeNonAscii(key, it.next());
            }
        }
        return builder.build();
    }

    /* JADX INFO: renamed from: f */
    public static final C20084n m732f(Headers headers) {
        C20084n.a aVar = new C20084n.a();
        for (C20232n<? extends String, ? extends String> c20232n : headers) {
            aVar.m95228a(c20232n.m95606a(), c20232n.m95607b());
        }
        return aVar.m95229b();
    }

    /* JADX INFO: renamed from: g */
    public static final C20087q m733g(Response response) {
        InterfaceC18235l interfaceC18235lSource;
        int iCode = response.code();
        long jSentRequestAtMillis = response.sentRequestAtMillis();
        long jReceivedResponseAtMillis = response.receivedResponseAtMillis();
        C20084n c20084nM732f = m732f(response.headers());
        ResponseBody responseBodyBody = response.body();
        return new C20087q(iCode, jSentRequestAtMillis, jReceivedResponseAtMillis, c20084nM732f, (responseBodyBody == null || (interfaceC18235lSource = responseBodyBody.source()) == null) ? null : C20080j.m95198a(interfaceC18235lSource), response);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public static final Object m734h(C20085o c20085o, InterfaceC2014e<? super Request> interfaceC2014e) throws Throwable {
        b bVar;
        Request.Builder builder;
        String str;
        Request.Builder builder2;
        Request.Builder builder3;
        C20085o c20085o2;
        String str2;
        if (interfaceC2014e instanceof b) {
            bVar = (b) interfaceC2014e;
            int i10 = bVar.f595m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f595m = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC2014e);
            }
        } else {
            bVar = new b(interfaceC2014e);
        }
        Object obj = bVar.f594l;
        Object objM10689f = C2524c.m10689f();
        int i11 = bVar.f595m;
        RequestBody requestBodyCreate$default = null;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            builder = new Request.Builder();
            builder.url(c20085o.m95235d());
            String strM95234c = c20085o.m95234c();
            InterfaceC20086p interfaceC20086pM95232a = c20085o.m95232a();
            if (interfaceC20086pM95232a != null) {
                bVar.f590h = c20085o;
                bVar.f591i = builder;
                bVar.f592j = builder;
                bVar.f593k = strM95234c;
                bVar.f595m = 1;
                Object objM730d = m730d(interfaceC20086pM95232a, bVar);
                if (objM730d == objM10689f) {
                    return objM10689f;
                }
                builder3 = builder;
                obj = objM730d;
                c20085o2 = c20085o;
                str2 = strM95234c;
                builder2 = builder3;
            } else {
                str = strM95234c;
                builder2 = builder;
            }
            String str3 = str;
            c20085o2 = c20085o;
            str2 = str3;
            builder3 = builder;
            builder3.method(str2, requestBodyCreate$default);
            builder2.headers(m731e(c20085o2.m95233b()));
            return builder2.build();
        }
        if (i11 != 1) {
            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str2 = (String) bVar.f593k;
        builder3 = (Request.Builder) bVar.f592j;
        builder2 = (Request.Builder) bVar.f591i;
        c20085o2 = (C20085o) bVar.f590h;
        C20234p.m95621b(obj);
        C18241o c18241o = (C18241o) obj;
        if (c18241o != null) {
            requestBodyCreate$default = RequestBody.Companion.create$default(RequestBody.Companion, c18241o, (MediaType) null, 1, (Object) null);
        } else {
            C20085o c20085o3 = c20085o2;
            str = str2;
            c20085o = c20085o3;
            builder = builder3;
            String str4 = str;
            c20085o2 = c20085o;
            str2 = str4;
            builder3 = builder;
        }
        builder3.method(str2, requestBodyCreate$default);
        builder2.headers(m731e(c20085o2.m95233b()));
        return builder2.build();
    }
}
