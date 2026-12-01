package com.artillery.wechat;

import aq.C1333c;
import aq.EnumC1331a;
import com.artillery.wechat.base.Urls;
import com.baidu.tts.client.SpeechSynthesizer;
import com.jieli.jl_rcsp.constant.WatchConstant;
import gq.C14080b;
import gq.C14081c;
import gq.C14082d;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15518n0;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import p036bq.AbstractC2064c;
import p036bq.InterfaceC2062a;
import p379hq.AbstractC14426j;
import p379hq.C14419c;
import p379hq.C14420d;
import p379hq.C14424h;
import p444kq.C15579m;
import p614rp.C18237m;
import p687vo.C19606c0;
import p767yp.C20930c;

/* JADX INFO: renamed from: com.artillery.wechat.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2745c extends AbstractC2743a {

    /* JADX INFO: renamed from: i */
    public static final a f13045i = new a(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC14426j f13046a;

    /* JADX INFO: renamed from: b */
    public long f13047b;

    /* JADX INFO: renamed from: c */
    public long f13048c;

    /* JADX INFO: renamed from: d */
    public long f13049d;

    /* JADX INFO: renamed from: e */
    public InterfaceC2062a f13050e;

    /* JADX INFO: renamed from: f */
    public OkHttpClient f13051f;

    /* JADX INFO: renamed from: g */
    public Request f13052g;

    /* JADX INFO: renamed from: h */
    public OkHttpClient f13053h;

    public AbstractC2745c(AbstractC14426j abstractC14426j) {
        abstractC14426j.getClass();
        this.f13046a = abstractC14426j;
        InterfaceC2062a interfaceC2062aM98094c = C20930c.m98094c();
        interfaceC2062aM98094c.getClass();
        this.f13050e = interfaceC2062aM98094c;
        OkHttpClient okHttpClientM98097f = C20930c.m98097f();
        okHttpClientM98097f.getClass();
        this.f13051f = okHttpClientM98097f;
    }

    /* JADX INFO: renamed from: a */
    public final String m11849a(String str, String str2) {
        if (C19606c0.m93828U(str, SpeechSynthesizer.REQUEST_PROTOCOL_HTTP, false, 2, null)) {
            return str;
        }
        if (C19606c0.m93828U(str, WatchConstant.FAT_FS_ROOT, false, 2, null)) {
            if (C19606c0.m93814G(str2, WatchConstant.FAT_FS_ROOT, false, 2, null)) {
                str = str.substring(1);
            }
            return str2 + str;
        }
        if (C19606c0.m93814G(str2, WatchConstant.FAT_FS_ROOT, false, 2, null)) {
            return str2 + str;
        }
        return str2 + WatchConstant.FAT_FS_ROOT + str;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC2745c m11851b(long j10) {
        this.f13048c = j10;
        return m11859i();
    }

    /* JADX INFO: renamed from: c */
    public final void m11853c() {
        m11847a(Urls.INSTANCE.getBASE_URL());
    }

    /* JADX INFO: renamed from: d */
    public final Request m11854d() {
        if (this.f13052g == null) {
            m11855e();
            this.f13052g = this.f13046a.mo75330g();
        }
        Request request = this.f13052g;
        request.getClass();
        return request;
    }

    /* JADX INFO: renamed from: e */
    public final void m11855e() {
        m11850a(this.f13050e);
        m11853c();
    }

    /* JADX INFO: renamed from: f */
    public final C1333c m11856f() {
        C1333c c1333cMo75332k = this.f13046a.mo75332k();
        c1333cMo75332k.getClass();
        return c1333cMo75332k;
    }

    /* JADX INFO: renamed from: g */
    public final OkHttpClient m11857g() {
        OkHttpClient.Builder builderNewBuilder;
        OkHttpClient okHttpClientBuild;
        OkHttpClient okHttpClient = this.f13053h;
        if (okHttpClient != null) {
            return okHttpClient;
        }
        OkHttpClient okHttpClient2 = this.f13051f;
        if (C15579m.m80053g()) {
            builderNewBuilder = okHttpClient2.newBuilder();
            builderNewBuilder.addInterceptor(new C14081c(okHttpClient2));
        } else {
            builderNewBuilder = null;
        }
        long j10 = this.f13047b;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (j10 != 0) {
            if (builderNewBuilder == null) {
                builderNewBuilder = okHttpClient2.newBuilder();
            }
            builderNewBuilder.connectTimeout(this.f13047b, timeUnit);
        }
        if (this.f13048c != 0) {
            if (builderNewBuilder == null) {
                builderNewBuilder = okHttpClient2.newBuilder();
            }
            builderNewBuilder.readTimeout(this.f13048c, timeUnit);
        }
        if (this.f13049d != 0) {
            if (builderNewBuilder == null) {
                builderNewBuilder = okHttpClient2.newBuilder();
            }
            builderNewBuilder.writeTimeout(this.f13049d, timeUnit);
        }
        if (this.f13046a.getCacheMode() != EnumC1331a.ONLY_NETWORK) {
            if (builderNewBuilder == null) {
                builderNewBuilder = okHttpClient2.newBuilder();
            }
            builderNewBuilder.addInterceptor(new C14080b(m11856f()));
        }
        if (builderNewBuilder != null && (okHttpClientBuild = builderNewBuilder.build()) != null) {
            okHttpClient2 = okHttpClientBuild;
        }
        this.f13053h = okHttpClient2;
        okHttpClient2.getClass();
        return okHttpClient2;
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC14426j m11858h() {
        return this.f13046a;
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC2745c m11859i() {
        return this;
    }

    /* JADX INFO: renamed from: j */
    public final AbstractC2745c m11860j() {
        return m11847a(Urls.INSTANCE.getDYNAMICS_HOST_URL());
    }

    /* JADX INFO: renamed from: k */
    public final AbstractC2745c m11861k() {
        return m11847a(Urls.INSTANCE.getBASE_MLC_DEBUG_URL());
    }

    /* JADX INFO: renamed from: l */
    public final AbstractC2745c m11862l() {
        return m11847a(Urls.INSTANCE.getBASE_MLC_URL());
    }

    @Override // com.artillery.wechat.AbstractC2743a, p792zp.InterfaceC21380a
    public Call newCall() {
        return m11857g().newCall(m11854d());
    }

    /* JADX INFO: renamed from: com.artillery.wechat.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m11863a(String str, Object... objArr) {
            if (objArr.length == 0) {
                return str;
            }
            C15518n0 c15518n0 = C15518n0.f83341a;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            return String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        }

        /* JADX INFO: renamed from: b */
        public final C2760e m11864b(String str, Object... objArr) {
            str.getClass();
            objArr.getClass();
            C14419c c14419cM75358m = AbstractC14426j.m75358m(m11863a(str, Arrays.copyOf(objArr, objArr.length)));
            c14419cM75358m.getClass();
            return new C2760e(c14419cM75358m);
        }

        /* JADX INFO: renamed from: c */
        public final C2765f m11865c(String str, Object... objArr) {
            str.getClass();
            objArr.getClass();
            C14420d c14420dM75359n = AbstractC14426j.m75359n(m11863a(str, Arrays.copyOf(objArr, objArr.length)));
            c14420dM75359n.getClass();
            return new C2765f(c14420dM75359n);
        }

        /* JADX INFO: renamed from: d */
        public final C2766g m11866d(String str, Object... objArr) {
            str.getClass();
            objArr.getClass();
            C14424h c14424hM75360o = AbstractC14426j.m75360o(m11863a(str, Arrays.copyOf(objArr, objArr.length)));
            c14424hM75360o.getClass();
            return new C2766g(c14424hM75360o);
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC2745c m11852c(long j10) {
        this.f13049d = j10;
        return m11859i();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ AbstractC2745c m11844a(AbstractC2745c abstractC2745c, String str, Object obj, boolean z10, int i10, Object obj2) {
        if (obj2 != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: addQuery");
            return null;
        }
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return abstractC2745c.m11848a(str, obj, z10);
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC2745c m11848a(String str, Object obj, boolean z10) {
        str.getClass();
        if (z10) {
            this.f13046a.mo75327c(str, obj);
        }
        return m11859i();
    }

    @Override // com.artillery.wechat.AbstractC2743a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC2745c tag(Class cls, Object obj) {
        cls.getClass();
        this.f13046a.mo75329f(cls, obj);
        if (cls == AbstractC2064c.class) {
            this.f13051f = this.f13051f.newBuilder().addInterceptor(new C14082d()).build();
        }
        return m11859i();
    }

    /* JADX INFO: renamed from: a */
    public final void m11850a(InterfaceC2062a interfaceC2062a) {
        this.f13046a.mo75329f(InterfaceC2062a.class, interfaceC2062a);
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC2745c m11847a(String str) {
        str.getClass();
        String strMo75328e = this.f13046a.mo75328e();
        strMo75328e.getClass();
        this.f13046a.setUrl(m11849a(strMo75328e, str));
        return m11859i();
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC2745c m11845a(long j10) {
        this.f13047b = j10;
        return m11859i();
    }
}
