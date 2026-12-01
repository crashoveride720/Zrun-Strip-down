package p280da;

import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.internal.Util;
import p328fa.C13634a;
import p391ia.AbstractC14578c;
import p614rp.AbstractC18253u;
import p614rp.C18219e0;
import p614rp.C18231j;
import p614rp.InterfaceC18233k;
import p614rp.InterfaceC18258w0;
import p687vo.C19614g0;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: da.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C13049b extends RequestBody {

    /* JADX INFO: renamed from: a */
    public final RequestBody f73528a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentLinkedQueue<AbstractC14578c> f73529b;

    /* JADX INFO: renamed from: c */
    public final C13634a f73530c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC20227i f73531d;

    /* JADX INFO: renamed from: da.b$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<Long> {
        public a() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(C13049b.this.f73528a.contentLength());
        }
    }

    /* JADX INFO: renamed from: da.b$b */
    public static final class b extends AbstractC18253u {

        /* JADX INFO: renamed from: a */
        public long f73533a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C13049b f73534b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC18258w0 interfaceC18258w0, C13049b c13049b) {
            super(interfaceC18258w0);
            this.f73534b = c13049b;
        }

        @Override // p614rp.AbstractC18253u, p614rp.InterfaceC18258w0
        public void write(C18231j c18231j, long j10) throws IOException {
            c18231j.getClass();
            super.write(c18231j, j10);
            ConcurrentLinkedQueue concurrentLinkedQueue = this.f73534b.f73529b;
            if (concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty()) {
                return;
            }
            this.f73533a += j10;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ConcurrentLinkedQueue<AbstractC14578c> concurrentLinkedQueue2 = this.f73534b.f73529b;
            C13049b c13049b = this.f73534b;
            for (AbstractC14578c abstractC14578c : concurrentLinkedQueue2) {
                abstractC14578c.m75895f(abstractC14578c.m75893c() + j10);
                long jM75891a = jElapsedRealtime - abstractC14578c.m75891a();
                if (!c13049b.f73530c.m72707a() && (this.f73533a == c13049b.m70246e() || jM75891a >= abstractC14578c.m75892b())) {
                    if (this.f73533a == c13049b.m70246e()) {
                        c13049b.f73530c.m72710d(true);
                    }
                    C13634a c13634a = c13049b.f73530c;
                    c13634a.m72709c(this.f73533a);
                    c13634a.m72713g(c13049b.m70246e());
                    c13634a.m72711e(abstractC14578c.m75893c());
                    c13634a.m72712f(jM75891a);
                    abstractC14578c.mo67912d(c13634a);
                    abstractC14578c.m75894e(jElapsedRealtime);
                    abstractC14578c.m75895f(0L);
                }
            }
        }
    }

    public C13049b(RequestBody requestBody, ConcurrentLinkedQueue<AbstractC14578c> concurrentLinkedQueue) {
        requestBody.getClass();
        this.f73528a = requestBody;
        this.f73529b = concurrentLinkedQueue;
        this.f73530c = new C13634a();
        this.f73531d = C20228j.m95603a(new a());
    }

    @Override // okhttp3.RequestBody
    public long contentLength() throws IOException {
        return m70246e();
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        return this.f73528a.contentType();
    }

    /* JADX INFO: renamed from: e */
    public final long m70246e() {
        return ((Number) this.f73531d.getValue()).longValue();
    }

    /* JADX INFO: renamed from: f */
    public final b m70247f(InterfaceC18258w0 interfaceC18258w0) {
        return new b(interfaceC18258w0, this);
    }

    @Override // okhttp3.RequestBody
    public void writeTo(InterfaceC18233k interfaceC18233k) throws IOException {
        ConcurrentLinkedQueue<AbstractC14578c> concurrentLinkedQueue;
        interfaceC18233k.getClass();
        if ((interfaceC18233k instanceof C18231j) || C19614g0.m93895a0(interfaceC18233k.toString(), "com.android.tools.profiler.support.network.HttpTracker$OutputStreamTracker", false, 2, null)) {
            this.f73528a.writeTo(interfaceC18233k);
            return;
        }
        InterfaceC18233k interfaceC18233kM88560c = C18219e0.m88560c(m70247f(interfaceC18233k));
        this.f73528a.writeTo(interfaceC18233kM88560c);
        Util.closeQuietly(interfaceC18233kM88560c);
        if (m70246e() != -1 || (concurrentLinkedQueue = this.f73529b) == null) {
            return;
        }
        for (AbstractC14578c abstractC14578c : concurrentLinkedQueue) {
            C13634a c13634a = this.f73530c;
            c13634a.m72710d(true);
            abstractC14578c.mo67912d(c13634a);
        }
    }
}
