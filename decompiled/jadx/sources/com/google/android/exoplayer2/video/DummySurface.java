package com.google.android.exoplayer2.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import p456ld.C15678a;
import p456ld.C15704n;
import p456ld.C15710s;
import p456ld.RunnableC15696j;

/* JADX INFO: loaded from: classes3.dex */
public final class DummySurface extends Surface {
    private static final String TAG = "DummySurface";
    private static int secureMode;
    private static boolean secureModeInitialized;
    public final boolean secure;
    private final HandlerThreadC8601b thread;
    private boolean threadReleased;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.video.DummySurface$b */
    public static class HandlerThreadC8601b extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: a */
        public RunnableC15696j f42152a;

        /* JADX INFO: renamed from: b */
        public Handler f42153b;

        /* JADX INFO: renamed from: c */
        public Error f42154c;

        /* JADX INFO: renamed from: d */
        public RuntimeException f42155d;

        /* JADX INFO: renamed from: e */
        public DummySurface f42156e;

        public HandlerThreadC8601b() {
            super("ExoPlayer:DummySurface");
        }

        /* JADX INFO: renamed from: a */
        public DummySurface m45537a(int i10) {
            boolean z10;
            start();
            this.f42153b = new Handler(getLooper(), this);
            this.f42152a = new RunnableC15696j(this.f42153b);
            synchronized (this) {
                z10 = false;
                this.f42153b.obtainMessage(1, i10, 0).sendToTarget();
                while (this.f42156e == null && this.f42155d == null && this.f42154c == null) {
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
            RuntimeException runtimeException = this.f42155d;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.f42154c;
            if (error == null) {
                return (DummySurface) C15678a.m80393e(this.f42156e);
            }
            throw error;
        }

        /* JADX INFO: renamed from: b */
        public final void m45538b(int i10) {
            C15678a.m80393e(this.f42152a);
            this.f42152a.m80549h(i10);
            this.f42156e = new DummySurface(this, this.f42152a.m80548g(), i10 != 0);
        }

        /* JADX INFO: renamed from: c */
        public void m45539c() {
            C15678a.m80393e(this.f42153b);
            this.f42153b.sendEmptyMessage(2);
        }

        /* JADX INFO: renamed from: d */
        public final void m45540d() {
            C15678a.m80393e(this.f42152a);
            this.f42152a.m80550i();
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
                        m45540d();
                    } catch (Throwable th2) {
                        try {
                            C15710s.m80712d(DummySurface.TAG, "Failed to release dummy surface", th2);
                        } finally {
                            quit();
                        }
                    }
                    return true;
                }
                try {
                    m45538b(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e10) {
                    C15710s.m80712d(DummySurface.TAG, "Failed to initialize dummy surface", e10);
                    this.f42154c = e10;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e11) {
                    C15710s.m80712d(DummySurface.TAG, "Failed to initialize dummy surface", e11);
                    this.f42155d = e11;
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

    private DummySurface(HandlerThreadC8601b handlerThreadC8601b, SurfaceTexture surfaceTexture, boolean z10) {
        super(surfaceTexture);
        this.thread = handlerThreadC8601b;
        this.secure = z10;
    }

    private static int getSecureMode(Context context) {
        if (C15704n.m80680m(context)) {
            return C15704n.m80681n() ? 1 : 2;
        }
        return 0;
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

    public static DummySurface newInstanceV17(Context context, boolean z10) {
        C15678a.m80394f(!z10 || isSecureSupported(context));
        return new HandlerThreadC8601b().m45537a(z10 ? secureMode : 0);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.thread) {
            try {
                if (!this.threadReleased) {
                    this.thread.m45539c();
                    this.threadReleased = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
