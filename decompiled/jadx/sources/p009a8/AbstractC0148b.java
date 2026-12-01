package p009a8;

import android.util.Log;
import com.arthenica.ffmpegkit.FFmpegKitConfig;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicLong;
import p046c8.C2150a;

/* JADX INFO: renamed from: a8.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0148b implements InterfaceC0160n {

    /* JADX INFO: renamed from: n */
    public static final AtomicLong f605n = new AtomicLong(1);

    /* JADX INFO: renamed from: b */
    public final InterfaceC0155i f607b;

    /* JADX INFO: renamed from: f */
    public final String[] f611f;

    /* JADX INFO: renamed from: m */
    public final EnumC0156j f618m;

    /* JADX INFO: renamed from: a */
    public final long f606a = f605n.getAndIncrement();

    /* JADX INFO: renamed from: c */
    public final Date f608c = new Date();

    /* JADX INFO: renamed from: d */
    public Date f609d = null;

    /* JADX INFO: renamed from: e */
    public Date f610e = null;

    /* JADX INFO: renamed from: g */
    public final List<C0154h> f612g = new LinkedList();

    /* JADX INFO: renamed from: h */
    public final Object f613h = new Object();

    /* JADX INFO: renamed from: i */
    public Future<?> f614i = null;

    /* JADX INFO: renamed from: j */
    public EnumC0161o f615j = EnumC0161o.CREATED;

    /* JADX INFO: renamed from: k */
    public C0159m f616k = null;

    /* JADX INFO: renamed from: l */
    public String f617l = null;

    public AbstractC0148b(String[] strArr, InterfaceC0155i interfaceC0155i, EnumC0156j enumC0156j) {
        this.f607b = interfaceC0155i;
        this.f611f = strArr;
        this.f618m = enumC0156j;
        FFmpegKitConfig.m10932b(this);
    }

    @Override // p009a8.InterfaceC0160n
    /* JADX INFO: renamed from: a */
    public void mo737a(C0154h c0154h) {
        synchronized (this.f613h) {
            this.f612g.add(c0154h);
        }
    }

    @Override // p009a8.InterfaceC0160n
    /* JADX INFO: renamed from: b */
    public EnumC0156j mo738b() {
        return this.f618m;
    }

    @Override // p009a8.InterfaceC0160n
    /* JADX INFO: renamed from: c */
    public InterfaceC0155i mo739c() {
        return this.f607b;
    }

    /* JADX INFO: renamed from: e */
    public void m740e(C0159m c0159m) {
        this.f616k = c0159m;
        this.f615j = EnumC0161o.COMPLETED;
        this.f610e = new Date();
    }

    /* JADX INFO: renamed from: f */
    public void m741f(Exception exc) {
        this.f617l = C2150a.m9145a(exc);
        this.f615j = EnumC0161o.FAILED;
        this.f610e = new Date();
    }

    /* JADX INFO: renamed from: g */
    public String m742g() {
        return m743h(5000);
    }

    @Override // p009a8.InterfaceC0160n
    public long getSessionId() {
        return this.f606a;
    }

    /* JADX INFO: renamed from: h */
    public String m743h(int i10) {
        m751p(i10);
        if (m750o()) {
            Log.i("ffmpeg-kit", String.format("getAllLogsAsString was called to return all logs but there are still logs being transmitted for session id %d.", Long.valueOf(this.f606a)));
        }
        return m745j();
    }

    /* JADX INFO: renamed from: i */
    public String[] m744i() {
        return this.f611f;
    }

    /* JADX INFO: renamed from: j */
    public String m745j() {
        StringBuilder sb2 = new StringBuilder();
        synchronized (this.f613h) {
            try {
                Iterator<C0154h> it = this.f612g.iterator();
                while (it.hasNext()) {
                    sb2.append(it.next().m763a());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: k */
    public String m746k() {
        return m742g();
    }

    /* JADX INFO: renamed from: l */
    public C0159m m747l() {
        return this.f616k;
    }

    /* JADX INFO: renamed from: m */
    public void m748m(Future<?> future) {
        this.f614i = future;
    }

    /* JADX INFO: renamed from: n */
    public void m749n() {
        this.f615j = EnumC0161o.RUNNING;
        this.f609d = new Date();
    }

    /* JADX INFO: renamed from: o */
    public boolean m750o() {
        return FFmpegKitConfig.messagesInTransmit(this.f606a) != 0;
    }

    /* JADX INFO: renamed from: p */
    public void m751p(int i10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (m750o() && System.currentTimeMillis() < ((long) i10) + jCurrentTimeMillis) {
            synchronized (this) {
                try {
                    wait(100L);
                } catch (InterruptedException unused) {
                }
            }
        }
    }
}
