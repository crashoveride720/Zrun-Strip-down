package p280da;

import android.os.SystemClock;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import p328fa.C13634a;
import p391ia.AbstractC14578c;
import p614rp.AbstractC18255v;
import p614rp.C18219e0;
import p614rp.C18231j;
import p614rp.InterfaceC18235l;
import p614rp.InterfaceC18262y0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: da.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C13050c extends ResponseBody {

    /* JADX INFO: renamed from: c */
    public final ResponseBody f73535c;

    /* JADX INFO: renamed from: d */
    public final ConcurrentLinkedQueue<AbstractC14578c> f73536d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC16556a<C20221e0> f73537e;

    /* JADX INFO: renamed from: f */
    public final C13634a f73538f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC20227i f73539g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f73540h;

    /* JADX INFO: renamed from: da.c$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<InterfaceC18235l> {
        public a() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC18235l invoke() {
            C13050c c13050c = C13050c.this;
            return C18219e0.m88561d(c13050c.m70257n(c13050c.f73535c.source()));
        }
    }

    /* JADX INFO: renamed from: da.c$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<Long> {
        public b() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(C13050c.this.f73535c.contentLength());
        }
    }

    /* JADX INFO: renamed from: da.c$c */
    public static final class c extends AbstractC18255v {

        /* JADX INFO: renamed from: a */
        public long f73543a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C13050c f73544b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC18262y0 interfaceC18262y0, C13050c c13050c) {
            super(interfaceC18262y0);
            this.f73544b = c13050c;
        }

        @Override // p614rp.AbstractC18255v, p614rp.InterfaceC18262y0
        public long read(C18231j c18231j, long j10) throws Exception {
            InterfaceC16556a interfaceC16556a;
            long j11;
            c18231j.getClass();
            try {
                long j12 = super.read(c18231j, j10);
                ConcurrentLinkedQueue concurrentLinkedQueue = this.f73544b.f73536d;
                long j13 = -1;
                if (concurrentLinkedQueue != null && !concurrentLinkedQueue.isEmpty()) {
                    this.f73543a += j12 != -1 ? j12 : 0L;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    ConcurrentLinkedQueue<AbstractC14578c> concurrentLinkedQueue2 = this.f73544b.f73536d;
                    C13050c c13050c = this.f73544b;
                    for (AbstractC14578c abstractC14578c : concurrentLinkedQueue2) {
                        abstractC14578c.m75895f(abstractC14578c.m75893c() + (j12 != -1 ? j12 : 0L));
                        long jM75891a = jElapsedRealtime - abstractC14578c.m75891a();
                        if (c13050c.f73538f.m72707a()) {
                            j11 = j13;
                        } else {
                            j11 = j13;
                            if (this.f73543a == c13050c.m70256m() || j12 == -1 || jM75891a >= abstractC14578c.m75892b()) {
                                if (this.f73543a == c13050c.m70256m() || j12 == -1) {
                                    c13050c.f73538f.m72710d(true);
                                }
                                C13634a c13634a = c13050c.f73538f;
                                c13634a.m72709c(this.f73543a);
                                c13634a.m72713g(c13050c.m70256m());
                                c13634a.m72711e(abstractC14578c.m75893c());
                                c13634a.m72712f(jM75891a);
                                abstractC14578c.mo67912d(c13634a);
                                abstractC14578c.m75894e(jElapsedRealtime);
                                abstractC14578c.m75895f(0L);
                            }
                            j13 = j11;
                        }
                        j13 = j11;
                    }
                }
                if (j12 == j13 && (interfaceC16556a = this.f73544b.f73537e) != null) {
                    interfaceC16556a.invoke();
                }
                return j12;
            } catch (Exception e10) {
                InterfaceC16556a interfaceC16556a2 = this.f73544b.f73537e;
                if (interfaceC16556a2 != null) {
                    interfaceC16556a2.invoke();
                }
                throw e10;
            }
        }
    }

    public C13050c(ResponseBody responseBody, ConcurrentLinkedQueue<AbstractC14578c> concurrentLinkedQueue, InterfaceC16556a<C20221e0> interfaceC16556a) {
        responseBody.getClass();
        this.f73535c = responseBody;
        this.f73536d = concurrentLinkedQueue;
        this.f73537e = interfaceC16556a;
        this.f73538f = new C13634a();
        this.f73539g = C20228j.m95603a(new a());
        this.f73540h = C20228j.m95603a(new b());
    }

    @Override // okhttp3.ResponseBody
    public long contentLength() {
        return m70256m();
    }

    @Override // okhttp3.ResponseBody
    public MediaType contentType() {
        return this.f73535c.contentType();
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC18235l m70255l() {
        return (InterfaceC18235l) this.f73539g.getValue();
    }

    /* JADX INFO: renamed from: m */
    public final long m70256m() {
        return ((Number) this.f73540h.getValue()).longValue();
    }

    /* JADX INFO: renamed from: n */
    public final c m70257n(InterfaceC18262y0 interfaceC18262y0) {
        return new c(interfaceC18262y0, this);
    }

    @Override // okhttp3.ResponseBody
    public InterfaceC18235l source() {
        return m70255l();
    }
}
