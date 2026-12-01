package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.baidu.p055ar.C3007c0;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import p629t0.C18570g;

/* JADX INFO: loaded from: classes4.dex */
public final class vv5 implements iw5 {

    /* JADX INFO: renamed from: g */
    public static final ArrayDeque f58777g = new ArrayDeque();

    /* JADX INFO: renamed from: h */
    public static final Object f58778h = new Object();

    /* JADX INFO: renamed from: a */
    public final MediaCodec f58779a;

    /* JADX INFO: renamed from: b */
    public final HandlerThread f58780b;

    /* JADX INFO: renamed from: c */
    public Handler f58781c;

    /* JADX INFO: renamed from: d */
    public final AtomicReference f58782d = new AtomicReference();

    /* JADX INFO: renamed from: e */
    public final du1 f58783e;

    /* JADX INFO: renamed from: f */
    public boolean f58784f;

    public vv5(MediaCodec mediaCodec, HandlerThread handlerThread, du1 du1Var, boolean z10) {
        this.f58779a = mediaCodec;
        this.f58780b = handlerThread;
        this.f58783e = du1Var;
    }

    /* JADX INFO: renamed from: f */
    public static uv5 m57176f() {
        ArrayDeque arrayDeque = f58777g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new uv5();
                }
                return (uv5) arrayDeque.removeFirst();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static int[] m57177g(int[] iArr, int[] iArr2) {
        int length;
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < (length = iArr.length)) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, length);
        return iArr2;
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m57178h(byte[] bArr, byte[] bArr2) {
        int length;
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < (length = bArr.length)) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    @Override // com.google.android.gms.internal.ads.iw5
    /* JADX INFO: renamed from: G0 */
    public final void mo50084G0() {
        if (this.f58784f) {
            mo50089i();
            this.f58780b.quit();
        }
        this.f58784f = false;
    }

    @Override // com.google.android.gms.internal.ads.iw5
    /* JADX INFO: renamed from: a */
    public final void mo50085a(int i10, int i11, si5 si5Var, long j10, int i12) {
        mo50088e();
        uv5 uv5VarM57176f = m57176f();
        uv5VarM57176f.m56737a(i10, 0, 0, j10, i12);
        MediaCodec.CryptoInfo cryptoInfo = uv5VarM57176f.f58140d;
        cryptoInfo.numSubSamples = si5Var.f56470f;
        cryptoInfo.numBytesOfClearData = m57177g(si5Var.f56468d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = m57177g(si5Var.f56469e, cryptoInfo.numBytesOfEncryptedData);
        byte[] bArrM57178h = m57178h(si5Var.f56466b, cryptoInfo.key);
        bArrM57178h.getClass();
        cryptoInfo.key = bArrM57178h;
        byte[] bArrM57178h2 = m57178h(si5Var.f56465a, cryptoInfo.iv);
        bArrM57178h2.getClass();
        cryptoInfo.iv = bArrM57178h2;
        cryptoInfo.mode = si5Var.f56467c;
        cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(si5Var.f56471g, si5Var.f56472h));
        Handler handler = this.f58781c;
        String str = m93.f52494a;
        handler.obtainMessage(2, uv5VarM57176f).sendToTarget();
    }

    @Override // com.google.android.gms.internal.ads.iw5
    /* JADX INFO: renamed from: b */
    public final void mo50086b(int i10, int i11, int i12, long j10, int i13) {
        mo50088e();
        uv5 uv5VarM57176f = m57176f();
        uv5VarM57176f.m56737a(i10, 0, i12, j10, i13);
        Handler handler = this.f58781c;
        String str = m93.f52494a;
        handler.obtainMessage(1, uv5VarM57176f).sendToTarget();
    }

    @Override // com.google.android.gms.internal.ads.iw5
    /* JADX INFO: renamed from: c */
    public final void mo50087c(Bundle bundle) {
        mo50088e();
        Handler handler = this.f58781c;
        String str = m93.f52494a;
        handler.obtainMessage(4, bundle).sendToTarget();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x008d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0085 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m57179d(Message message) {
        uv5 uv5Var;
        ArrayDeque arrayDeque;
        int i10 = message.what;
        uv5 uv5Var2 = null;
        if (i10 != 1) {
            if (i10 == 2) {
                uv5Var = (uv5) message.obj;
                int i11 = uv5Var.f58137a;
                MediaCodec.CryptoInfo cryptoInfo = uv5Var.f58140d;
                long j10 = uv5Var.f58141e;
                int i12 = uv5Var.f58142f;
                try {
                    if (Build.VERSION.SDK_INT >= 31) {
                        this.f58779a.queueSecureInputBuffer(i11, 0, cryptoInfo, j10, i12);
                    } else {
                        synchronized (f58778h) {
                            this.f58779a.queueSecureInputBuffer(i11, 0, cryptoInfo, j10, i12);
                        }
                    }
                } catch (RuntimeException e10) {
                    C18570g.m89983a(this.f58782d, null, e10);
                }
            } else if (i10 == 3) {
                this.f58783e.m48363a();
            } else if (i10 != 4) {
                C18570g.m89983a(this.f58782d, null, new IllegalStateException(String.valueOf(i10)));
            } else {
                try {
                    this.f58779a.setParameters((Bundle) message.obj);
                } catch (RuntimeException e11) {
                    C18570g.m89983a(this.f58782d, null, e11);
                }
            }
            if (uv5Var2 != null) {
                arrayDeque = f58777g;
                synchronized (arrayDeque) {
                    arrayDeque.add(uv5Var2);
                }
            }
        }
        uv5Var = (uv5) message.obj;
        try {
            this.f58779a.queueInputBuffer(uv5Var.f58137a, 0, uv5Var.f58139c, uv5Var.f58141e, uv5Var.f58142f);
        } catch (RuntimeException e12) {
            C18570g.m89983a(this.f58782d, null, e12);
        }
        uv5Var2 = uv5Var;
        if (uv5Var2 != null) {
            arrayDeque = f58777g;
            synchronized (arrayDeque) {
                arrayDeque.add(uv5Var2);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.iw5
    /* JADX INFO: renamed from: e */
    public final void mo50088e() {
        RuntimeException runtimeException = (RuntimeException) this.f58782d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // com.google.android.gms.internal.ads.iw5
    /* JADX INFO: renamed from: i */
    public final void mo50089i() {
        if (this.f58784f) {
            try {
                Handler handler = this.f58781c;
                if (handler == null) {
                    throw null;
                }
                handler.removeCallbacksAndMessages(null);
                du1 du1Var = this.f58783e;
                du1Var.m48364b();
                Handler handler2 = this.f58781c;
                if (handler2 == null) {
                    throw null;
                }
                handler2.obtainMessage(3).sendToTarget();
                du1Var.m48365c();
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                C3007c0.m13286a(e10);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.iw5
    /* JADX INFO: renamed from: k */
    public final void mo50090k() {
        if (this.f58784f) {
            return;
        }
        HandlerThread handlerThread = this.f58780b;
        handlerThread.start();
        this.f58781c = new tv5(this, handlerThread.getLooper());
        this.f58784f = true;
    }
}
