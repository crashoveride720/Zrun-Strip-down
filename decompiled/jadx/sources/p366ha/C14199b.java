package p366ha;

import ca.C2159b;
import com.drake.net.exception.HttpFailureException;
import com.drake.net.exception.NetConnectException;
import com.drake.net.exception.NetException;
import com.drake.net.exception.NetSocketTimeoutException;
import com.drake.net.exception.NetUnknownHostException;
import com.drake.net.exception.NoCacheException;
import java.lang.ref.WeakReference;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p280da.C13048a;
import p303ea.C13323b;
import p303ea.EnumC13322a;
import p739xn.C20221e0;
import pa.C17439h;
import pa.C17443l;

/* JADX INFO: renamed from: ha.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C14199b implements Interceptor {

    /* JADX INFO: renamed from: a */
    public static final C14199b f78328a = new C14199b();

    /* JADX INFO: renamed from: ha.b$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f78329a;

        static {
            int[] iArr = new int[EnumC13322a.values().length];
            try {
                iArr[EnumC13322a.READ.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC13322a.READ_THEN_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC13322a.REQUEST_THEN_READ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC13322a.WRITE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f78329a = iArr;
        }
    }

    /* JADX INFO: renamed from: ha.b$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C20221e0> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Interceptor.Chain f78330f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Interceptor.Chain chain) {
            super(0);
            this.f78330f = chain;
        }

        /* JADX INFO: renamed from: b */
        public final void m74689b() {
            C14199b.f78328a.m74688c(this.f78330f);
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ C20221e0 invoke() {
            m74689b();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m74687b(Interceptor.Chain chain) {
        C2159b.f9801a.m9172i().add(new WeakReference<>(chain.call()));
    }

    /* JADX INFO: renamed from: c */
    public final void m74688c(Interceptor.Chain chain) {
        Iterator<WeakReference<Call>> it = C2159b.f9801a.m9172i().iterator();
        it.getClass();
        while (it.hasNext()) {
            Call call = it.next().get();
            if (call == null) {
                it.remove();
            } else if (C15526s.m79938b(call, chain.call())) {
                it.remove();
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2, types: [okhttp3.RequestBody, okhttp3.Response] */
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        ConnectException connectException;
        Throwable th2;
        Response responseProceed;
        chain.getClass();
        Request request = chain.request();
        RequestBody requestBodyBody = request.body();
        ?? M70239f = requestBodyBody != null ? C13048a.m70239f(requestBodyBody, (ConcurrentLinkedQueue) request.tag(C17443l.class)) : 0;
        C13323b c13323bM9168e = (C13323b) request.tag(C13323b.class);
        if (c13323bM9168e == null) {
            c13323bM9168e = C2159b.f9801a.m9168e();
        }
        EnumC13322a enumC13322a = (EnumC13322a) request.tag(EnumC13322a.class);
        Request.Builder builderNewBuilder = request.newBuilder();
        if (c13323bM9168e != null && enumC13322a != null) {
            builderNewBuilder.cacheControl(new CacheControl.Builder().noCache().noStore().build());
        }
        Request requestBuild = builderNewBuilder.method(request.method(), M70239f).build();
        try {
            try {
                try {
                    m74687b(chain);
                    if (c13323bM9168e != null) {
                        int i10 = enumC13322a == null ? -1 : a.f78329a[enumC13322a.ordinal()];
                        if (i10 == 1) {
                            responseProceed = c13323bM9168e.m71698d(requestBuild);
                            if (responseProceed == null) {
                                throw new NoCacheException(requestBuild, null, null, 6, null);
                            }
                        } else if (i10 == 2) {
                            responseProceed = c13323bM9168e.m71698d(requestBuild);
                            if (responseProceed == null) {
                                responseProceed = c13323bM9168e.m71701k(chain.proceed(requestBuild));
                            }
                        } else if (i10 != 3) {
                            responseProceed = i10 != 4 ? chain.proceed(requestBuild) : c13323bM9168e.m71701k(chain.proceed(requestBuild));
                        } else {
                            try {
                                responseProceed = c13323bM9168e.m71701k(chain.proceed(requestBuild));
                            } catch (Exception unused) {
                                responseProceed = c13323bM9168e.m71698d(requestBuild);
                                if (responseProceed == null) {
                                    throw new NoCacheException(requestBuild, null, null, 6, null);
                                }
                            }
                        }
                    } else {
                        responseProceed = chain.proceed(requestBuild);
                    }
                    Response response = responseProceed;
                    try {
                        ResponseBody responseBodyBody = response.body();
                        Response responseBuild = response.newBuilder().body(responseBodyBody != null ? C13048a.m70240g(responseBodyBody, (ConcurrentLinkedQueue) requestBuild.tag(C17439h.class), new b(chain)) : null).build();
                        if ((responseBuild != null ? responseBuild.body() : null) == null) {
                            m74688c(chain);
                        }
                        return responseBuild;
                    } catch (NetException e10) {
                        throw e10;
                    } catch (ConnectException e11) {
                        connectException = e11;
                        throw new NetConnectException(requestBuild, null, connectException, 2, null);
                    } catch (SocketTimeoutException e12) {
                        e = e12;
                        throw new NetSocketTimeoutException(requestBuild, e.getMessage(), e);
                    } catch (UnknownHostException e13) {
                        e = e13;
                        throw new NetUnknownHostException(requestBuild, e.getMessage(), null, 4, null);
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw new HttpFailureException(requestBuild, null, th2, 2, null);
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (NetException e14) {
                throw e14;
            } catch (ConnectException e15) {
                connectException = e15;
            } catch (SocketTimeoutException e16) {
                e = e16;
            } catch (UnknownHostException e17) {
                e = e17;
            }
        } catch (Throwable th5) {
            if ((M70239f != 0 ? M70239f.body() : null) == null) {
                m74688c(chain);
            }
            throw th5;
        }
    }
}
