package p302e9;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.request.target.InterfaceC8237j;
import com.bumptech.glide.request.target.Target;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p327f9.InterfaceC13632f;
import p365h9.C14197l;
import p477m8.EnumC15919a;
import p510o8.C16718q;
import p614rp.C18227h;

/* JADX INFO: renamed from: e9.g */
/* JADX INFO: loaded from: classes3.dex */
public class C13316g<R> implements InterfaceFutureC13313d<R>, InterfaceC13317h<R> {

    /* JADX INFO: renamed from: k */
    public static final a f75003k = new a();

    /* JADX INFO: renamed from: a */
    public final int f75004a;

    /* JADX INFO: renamed from: b */
    public final int f75005b;

    /* JADX INFO: renamed from: c */
    public final boolean f75006c;

    /* JADX INFO: renamed from: d */
    public final a f75007d;

    /* JADX INFO: renamed from: e */
    public R f75008e;

    /* JADX INFO: renamed from: f */
    public InterfaceC13314e f75009f;

    /* JADX INFO: renamed from: g */
    public boolean f75010g;

    /* JADX INFO: renamed from: h */
    public boolean f75011h;

    /* JADX INFO: renamed from: i */
    public boolean f75012i;

    /* JADX INFO: renamed from: j */
    public C16718q f75013j;

    /* JADX INFO: renamed from: e9.g$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public void m71663a(Object obj) {
            obj.notifyAll();
        }

        /* JADX INFO: renamed from: b */
        public void m71664b(Object obj, long j10) throws InterruptedException {
            obj.wait(j10);
        }
    }

    public C13316g(int i10, int i11, boolean z10, a aVar) {
        this.f75004a = i10;
        this.f75005b = i11;
        this.f75006c = z10;
        this.f75007d = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized R m71662a(Long l10) throws ExecutionException, InterruptedException, TimeoutException {
        try {
            if (this.f75006c && !isDone()) {
                C14197l.m74658a();
            }
            if (this.f75010g) {
                throw new CancellationException();
            }
            if (this.f75012i) {
                throw new ExecutionException(this.f75013j);
            }
            if (this.f75011h) {
                return this.f75008e;
            }
            if (l10 == null) {
                this.f75007d.m71664b(this, 0L);
            } else if (l10.longValue() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jLongValue = l10.longValue() + jCurrentTimeMillis;
                while (!isDone() && jCurrentTimeMillis < jLongValue) {
                    this.f75007d.m71664b(this, jLongValue - jCurrentTimeMillis);
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            if (this.f75012i) {
                throw new ExecutionException(this.f75013j);
            }
            if (this.f75010g) {
                throw new CancellationException();
            }
            if (!this.f75011h) {
                throw new TimeoutException();
            }
            return this.f75008e;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.f75010g = true;
                this.f75007d.m71663a(this);
                InterfaceC13314e interfaceC13314e = null;
                if (z10) {
                    InterfaceC13314e interfaceC13314e2 = this.f75009f;
                    this.f75009f = null;
                    interfaceC13314e = interfaceC13314e2;
                }
                if (interfaceC13314e != null) {
                    interfaceC13314e.clear();
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public R get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return m71662a(Long.valueOf(timeUnit.toMillis(j10)));
    }

    @Override // com.bumptech.glide.request.target.Target
    public synchronized InterfaceC13314e getRequest() {
        return this.f75009f;
    }

    @Override // com.bumptech.glide.request.target.Target
    public void getSize(InterfaceC8237j interfaceC8237j) {
        interfaceC8237j.mo43734e(this.f75004a, this.f75005b);
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.f75010g;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        return this.f75010g || this.f75011h || this.f75012i;
    }

    @Override // p031b9.InterfaceC1562l
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void onLoadCleared(Drawable drawable) {
    }

    @Override // p302e9.InterfaceC13317h
    public synchronized boolean onLoadFailed(C16718q c16718q, Object obj, Target<R> target, boolean z10) {
        this.f75012i = true;
        this.f75013j = c16718q;
        this.f75007d.m71663a(this);
        return false;
    }

    @Override // com.bumptech.glide.request.target.Target
    public void onLoadStarted(Drawable drawable) {
    }

    @Override // p302e9.InterfaceC13317h
    public synchronized boolean onResourceReady(R r10, Object obj, Target<R> target, EnumC15919a enumC15919a, boolean z10) {
        this.f75011h = true;
        this.f75008e = r10;
        this.f75007d.m71663a(this);
        return false;
    }

    @Override // p031b9.InterfaceC1562l
    public void onStart() {
    }

    @Override // p031b9.InterfaceC1562l
    public void onStop() {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void removeCallback(InterfaceC8237j interfaceC8237j) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public synchronized void setRequest(InterfaceC13314e interfaceC13314e) {
        this.f75009f = interfaceC13314e;
    }

    public String toString() {
        InterfaceC13314e interfaceC13314e;
        String str;
        String str2 = super.toString() + "[status=";
        synchronized (this) {
            try {
                interfaceC13314e = null;
                if (this.f75010g) {
                    str = "CANCELLED";
                } else if (this.f75012i) {
                    str = "FAILURE";
                } else if (this.f75011h) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    interfaceC13314e = this.f75009f;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (interfaceC13314e == null) {
            return str2 + str + "]";
        }
        return str2 + str + ", request=[" + interfaceC13314e + "]]";
    }

    public C13316g(int i10, int i11) {
        this(i10, i11, true, f75003k);
    }

    @Override // java.util.concurrent.Future
    public R get() throws ExecutionException, InterruptedException {
        try {
            return m71662a(null);
        } catch (TimeoutException e10) {
            C18227h.m88594a(e10);
            return null;
        }
    }

    @Override // com.bumptech.glide.request.target.Target
    public synchronized void onLoadFailed(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public synchronized void onResourceReady(R r10, InterfaceC13632f<? super R> interfaceC13632f) {
    }
}
