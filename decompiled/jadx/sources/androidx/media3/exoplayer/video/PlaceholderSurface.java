package androidx.media3.exoplayer.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import p631t2.C18598a;
import p631t2.C18632r;
import p631t2.C18642w;
import p631t2.RunnableC18628p;

/* JADX INFO: loaded from: classes.dex */
public final class PlaceholderSurface extends Surface {
    private static final String TAG = "PlaceholderSurface";
    private static int secureMode;
    private static boolean secureModeInitialized;
    public final boolean secure;
    private final HandlerThreadC1099b thread;
    private boolean threadReleased;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.video.PlaceholderSurface$b */
    public static class HandlerThreadC1099b extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: a */
        public RunnableC18628p f5021a;

        /* JADX INFO: renamed from: b */
        public Handler f5022b;

        /* JADX INFO: renamed from: c */
        public Error f5023c;

        /* JADX INFO: renamed from: d */
        public RuntimeException f5024d;

        /* JADX INFO: renamed from: e */
        public PlaceholderSurface f5025e;

        public HandlerThreadC1099b() {
            super("ExoPlayer:PlaceholderSurface");
        }

        /* JADX INFO: renamed from: a */
        public PlaceholderSurface m5778a(int i10) {
            boolean z10;
            start();
            this.f5022b = new Handler(getLooper(), this);
            this.f5021a = new RunnableC18628p(this.f5022b);
            synchronized (this) {
                z10 = false;
                this.f5022b.obtainMessage(1, i10, 0).sendToTarget();
                while (this.f5025e == null && this.f5024d == null && this.f5023c == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z10 = true;
                    }
                }
            }
            if (z10) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.f5024d;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.f5023c;
            if (error == null) {
                return (PlaceholderSurface) C18598a.m90016e(this.f5025e);
            }
            throw error;
        }

        /* JADX INFO: renamed from: b */
        public final void m5779b(int i10) throws C18632r.a {
            C18598a.m90016e(this.f5021a);
            this.f5021a.m90240h(i10);
            this.f5025e = new PlaceholderSurface(this, this.f5021a.m90239g(), i10 != 0);
        }

        /* JADX INFO: renamed from: c */
        public void m5780c() {
            C18598a.m90016e(this.f5022b);
            this.f5022b.sendEmptyMessage(2);
        }

        /* JADX INFO: renamed from: d */
        public final void m5781d() {
            C18598a.m90016e(this.f5021a);
            this.f5021a.m90241i();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            try {
                if (i10 != 1) {
                    if (i10 != 2) {
                        return true;
                    }
                    try {
                        m5781d();
                    } catch (Throwable th2) {
                        try {
                            C18642w.m90340e(PlaceholderSurface.TAG, "Failed to release placeholder surface", th2);
                        } finally {
                            quit();
                        }
                    }
                    return true;
                }
                try {
                    m5779b(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e10) {
                    C18642w.m90340e(PlaceholderSurface.TAG, "Failed to initialize placeholder surface", e10);
                    this.f5023c = e10;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e11) {
                    C18642w.m90340e(PlaceholderSurface.TAG, "Failed to initialize placeholder surface", e11);
                    this.f5024d = e11;
                    synchronized (this) {
                        notify();
                    }
                } catch (C18632r.a e12) {
                    C18642w.m90340e(PlaceholderSurface.TAG, "Failed to initialize placeholder surface", e12);
                    this.f5024d = new IllegalStateException(e12);
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th3) {
                synchronized (this) {
                    notify();
                    throw th3;
                }
            }
        }
    }

    private PlaceholderSurface(HandlerThreadC1099b handlerThreadC1099b, SurfaceTexture surfaceTexture, boolean z10) {
        super(surfaceTexture);
        this.thread = handlerThreadC1099b;
        this.secure = z10;
    }

    private static int getSecureMode(Context context) {
        try {
            if (C18632r.m90286P(context)) {
                return C18632r.m90287Q() ? 1 : 2;
            }
            return 0;
        } catch (C18632r.a e10) {
            C18642w.m90339d(TAG, "Failed to determine secure mode due to GL error: " + e10.getMessage());
            return 0;
        }
    }

    public static synchronized boolean isSecureSupported(Context context) {
        try {
            if (!secureModeInitialized) {
                secureMode = getSecureMode(context);
                secureModeInitialized = true;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return secureMode != 0;
    }

    public static PlaceholderSurface newInstance(Context context, boolean z10) {
        C18598a.m90018g(!z10 || isSecureSupported(context));
        return new HandlerThreadC1099b().m5778a(z10 ? secureMode : 0);
    }

    @Deprecated
    public static PlaceholderSurface newInstanceV17(Context context, boolean z10) {
        return newInstance(context, z10);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.thread) {
            try {
                if (!this.threadReleased) {
                    this.thread.m5780c();
                    this.threadReleased = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
