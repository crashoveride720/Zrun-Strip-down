package com.baidu.tts;

import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import java.lang.reflect.Method;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.baidu.tts.p0 */
/* JADX INFO: loaded from: classes3.dex */
public class C8080p0 extends AbstractC8043j0 {

    /* JADX INFO: renamed from: e */
    public ThreadPoolExecutor f39070e;

    /* JADX INFO: renamed from: f */
    public AbstractC8097s0 f39071f;

    /* JADX INFO: renamed from: g */
    public C8091r0 f39072g;

    /* JADX INFO: renamed from: h */
    public C8062m0 f39073h;

    /* JADX INFO: renamed from: i */
    public C8086q0 f39074i;

    /* JADX INFO: renamed from: j */
    public C8068n0 f39075j;

    /* JADX INFO: renamed from: com.baidu.tts.p0$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public C8133x4 f39076a;

        public a(C8133x4 c8133x4) {
            this.f39076a = c8133x4;
        }

        /* JADX WARN: Code duplicated, block: B:107:0x0113 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:114:0x016c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:60:0x010e A[Catch: all -> 0x001d, TryCatch #3 {all -> 0x001d, blocks: (B:5:0x0013, B:7:0x0019, B:10:0x0020, B:12:0x0024, B:14:0x0030, B:15:0x0033, B:16:0x0039, B:18:0x003e, B:19:0x0048, B:21:0x004c, B:22:0x004f, B:24:0x0057, B:27:0x0065, B:30:0x006f, B:33:0x007b, B:35:0x008b, B:37:0x008f, B:39:0x0093, B:41:0x0097, B:44:0x00aa, B:46:0x00b0, B:48:0x00bd, B:53:0x00de, B:55:0x00ea, B:57:0x00f1, B:58:0x0100, B:60:0x010e, B:61:0x010f, B:73:0x0158, B:74:0x015e, B:75:0x0163, B:78:0x016e, B:79:0x0182, B:52:0x00d4, B:81:0x0184, B:83:0x018d, B:85:0x018f, B:87:0x0193, B:89:0x01a1, B:90:0x01a3, B:92:0x01b1, B:94:0x01b9, B:96:0x01bf, B:98:0x01d3, B:99:0x01d6, B:101:0x01df, B:103:0x01ea, B:102:0x01e3, B:63:0x0113, B:65:0x011a, B:67:0x0139, B:72:0x0155), top: B:112:0x0011, inners: #0, #1 }] */
        @Override // java.lang.Runnable
        public void run() {
            long j10;
            int i10;
            int i11;
            long jCurrentTimeMillis;
            long j11;
            int iWrite;
            Method method;
            AbstractC8097s0 abstractC8097s0 = C8080p0.this.f39071f;
            C8133x4 c8133x4 = this.f39076a;
            C8103t0 c8103t0 = (C8103t0) abstractC8097s0;
            c8103t0.getClass();
            synchronized (C8103t0.class) {
                try {
                    if (c8133x4 != null) {
                        EnumC8076o2 enumC8076o2 = c8133x4.f39435a;
                        if (enumC8076o2 == EnumC8076o2.SYN_START) {
                            c8103t0.m43031a(c8133x4);
                        }
                        if (enumC8076o2 == EnumC8076o2.SYN_DATA) {
                            int i12 = c8133x4.f39445k.f39288a;
                            if (i12 != c8103t0.f39237b.getSampleRate()) {
                                c8103t0.mo43026a(i12);
                            }
                            c8103t0.f39239d.f38844f = c8133x4.f39440f;
                        }
                        byte[] bArr = c8133x4.f39441g;
                        int i13 = 0;
                        if (bArr != null) {
                            C8025g3 c8025g3 = c8103t0.f39239d;
                            c8025g3.f38839a += bArr.length;
                            c8025g3.f38843e = 0;
                        }
                        InterfaceC8029h0 interfaceC8029h0 = c8103t0.f39219a;
                        if (interfaceC8029h0 != null) {
                            interfaceC8029h0.onPlayLipData(c8133x4);
                        }
                        while (c8103t0.f39239d.hasNext()) {
                            C8018f3 next = c8103t0.f39239d.next();
                            int i14 = next.f38815a;
                            int i15 = i13;
                            for (int i16 = next.f38816b; i15 < i16 && c8103t0.f39237b.getPlayState() != 1 && bArr != null; i16 = i11) {
                                int i17 = i16 - i15;
                                int i18 = i15 + i14;
                                C8109u0 c8109u0 = c8103t0.f39244i;
                                if (C8109u0.f39280d) {
                                    if (c8109u0 == null) {
                                        j10 = 0;
                                        c8103t0.f39244i = new C8109u0(System.currentTimeMillis());
                                    } else {
                                        j10 = 0;
                                    }
                                    C8109u0 c8109u1 = c8103t0.f39244i;
                                    if (c8109u1 != null && ((method = c8109u1.f39281a) != null || c8109u1.f39283c != null)) {
                                        try {
                                            method.invoke(c8109u1.f39283c, bArr, Integer.valueOf(i18), Integer.valueOf(i17));
                                        } catch (Exception e10) {
                                            e10.printStackTrace();
                                        }
                                    }
                                } else {
                                    j10 = 0;
                                }
                                int i19 = c8133x4.f39436b;
                                C8038i2 c8038i2M42948a = C8038i2.m42948a();
                                int i20 = c8103t0.f39247l;
                                c8038i2M42948a.getClass();
                                if (i19 == 0) {
                                    i10 = i14;
                                    i11 = i16;
                                    c8038i2M42948a.f38883d += (long) i17;
                                    c8038i2M42948a.f38885f = i20;
                                } else {
                                    i10 = i14;
                                    i11 = i16;
                                    if (i19 == 1) {
                                        c8038i2M42948a.f38884e += (long) i17;
                                        c8038i2M42948a.f38886g = i20;
                                    }
                                    jCurrentTimeMillis = System.currentTimeMillis();
                                    j11 = c8103t0.f39245j;
                                    long j12 = jCurrentTimeMillis - j11;
                                    if (j11 > j10 && j12 > c8103t0.f39246k) {
                                        C8038i2.m42948a().m42950a(c8133x4.f39439e, i19, jCurrentTimeMillis, c8103t0.f39245j);
                                    }
                                    iWrite = c8103t0.f39237b.write(bArr, i18, i17);
                                    c8103t0.f39245j = System.currentTimeMillis();
                                    if (iWrite >= 0) {
                                        LoggerProxy.m42874w("AudioTrackPlayer", "audio track write error, ret=" + iWrite);
                                        return;
                                    }
                                    i15 += iWrite;
                                    while (c8103t0.f39242g) {
                                        try {
                                            try {
                                                c8103t0.f39240e.lock();
                                                LoggerProxy.m42870d("AudioTrackPlayer", "await before" + System.currentTimeMillis());
                                                c8103t0.f39241f.await();
                                                LoggerProxy.m42870d("AudioTrackPlayer", "await after" + System.currentTimeMillis());
                                            } catch (Throwable th2) {
                                                c8103t0.f39240e.unlock();
                                                throw th2;
                                            }
                                        } catch (Exception e11) {
                                            e11.printStackTrace();
                                        }
                                        c8103t0.f39240e.unlock();
                                    }
                                    i14 = i10;
                                }
                                jCurrentTimeMillis = System.currentTimeMillis();
                                j11 = c8103t0.f39245j;
                                long j13 = jCurrentTimeMillis - j11;
                                if (j11 > j10) {
                                    C8038i2.m42948a().m42950a(c8133x4.f39439e, i19, jCurrentTimeMillis, c8103t0.f39245j);
                                }
                                iWrite = c8103t0.f39237b.write(bArr, i18, i17);
                                c8103t0.f39245j = System.currentTimeMillis();
                                if (iWrite >= 0) {
                                    LoggerProxy.m42874w("AudioTrackPlayer", "audio track write error, ret=" + iWrite);
                                    return;
                                }
                                i15 += iWrite;
                                while (c8103t0.f39242g) {
                                    c8103t0.f39240e.lock();
                                    LoggerProxy.m42870d("AudioTrackPlayer", "await before" + System.currentTimeMillis());
                                    c8103t0.f39241f.await();
                                    LoggerProxy.m42870d("AudioTrackPlayer", "await after" + System.currentTimeMillis());
                                    c8103t0.f39240e.unlock();
                                }
                                i14 = i10;
                            }
                            if (c8103t0.f39237b.getPlayState() == 1) {
                                return;
                            }
                            if (next.f38817c) {
                                int iRound = Math.round(c8133x4.f39440f * next.f38818d);
                                if (iRound > c8103t0.f39243h) {
                                    c8103t0.f39243h = iRound;
                                }
                                int i21 = c8103t0.f39243h;
                                C8133x4 c8133x5 = (C8133x4) c8133x4.m42844a();
                                c8133x5.f39440f = i21;
                                InterfaceC8029h0 interfaceC8029h1 = c8103t0.f39219a;
                                if (interfaceC8029h1 != null) {
                                    interfaceC8029h1.onPlayProgressUpdate(c8133x5);
                                }
                            }
                            i13 = 0;
                        }
                        if (enumC8076o2 == EnumC8076o2.SYN_FINISH) {
                            c8103t0.f39245j = 0L;
                            int i22 = c8103t0.f39239d.f38844f;
                            C8133x4 c8133x6 = (C8133x4) c8133x4.m42844a();
                            c8133x6.f39440f = i22;
                            InterfaceC8029h0 interfaceC8029h2 = c8103t0.f39219a;
                            if (interfaceC8029h2 != null) {
                                interfaceC8029h2.onPlayProgressUpdate(c8133x6);
                            }
                            c8103t0.f39239d.getClass();
                            InterfaceC8029h0 interfaceC8029h3 = c8103t0.f39219a;
                            if (interfaceC8029h3 != null) {
                                interfaceC8029h3.onPlayFinished(c8133x4);
                            }
                        }
                    } else {
                        LoggerProxy.m42870d("AudioTrackPlayer", "put responseBag=null");
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public C8080p0() {
        C8091r0 c8091r0 = new C8091r0(this);
        this.f39072g = c8091r0;
        this.f39073h = new C8062m0(this);
        this.f39074i = new C8086q0(this);
        this.f39075j = new C8068n0(this);
        this.f38908d = c8091r0;
        this.f39071f = C8036i0.m42946b().m42947a();
    }

    @Override // com.baidu.tts.AbstractC8032h3
    /* JADX INFO: renamed from: c */
    public boolean mo42931c() {
        return this.f38908d == this.f39075j;
    }

    @Override // com.baidu.tts.AbstractC8032h3
    /* JADX INFO: renamed from: d */
    public boolean mo42932d() {
        return Thread.currentThread().isInterrupted() || this.f38908d == this.f39073h;
    }

    /* JADX INFO: renamed from: k */
    public void m43006k() {
        C8103t0 c8103t0 = (C8103t0) this.f39071f;
        c8103t0.mo43027a();
        try {
            c8103t0.f39245j = 0L;
            if (c8103t0.f39237b != null) {
                c8103t0.f39237b.release();
            }
            c8103t0.f39237b = null;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: l */
    public void m43007l() {
        this.f39071f.mo43027a();
        ThreadPoolExecutor threadPoolExecutor = this.f39070e;
        if (threadPoolExecutor != null) {
            if (!threadPoolExecutor.isShutdown()) {
                this.f39070e.shutdownNow();
            }
            try {
                LoggerProxy.m42870d("PlayQueueMachine", "before await");
                LoggerProxy.m42870d("PlayQueueMachine", "after await isTer=" + this.f39070e.awaitTermination(6000L, TimeUnit.MILLISECONDS));
            } catch (InterruptedException unused) {
                LoggerProxy.m42870d("PlayQueueMachine", "InterruptedException");
            }
            this.f39070e = null;
        }
        this.f39071f.mo43027a();
    }
}
