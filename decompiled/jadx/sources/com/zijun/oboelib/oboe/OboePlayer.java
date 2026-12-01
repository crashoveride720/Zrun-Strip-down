package com.zijun.oboelib.oboe;

import bo.InterfaceC2014e;
import java.io.Closeable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.C15509j;
import p035bp.InterfaceC2057v;
import p467lq.C15836a;
import p739xn.C20221e0;
import p766yo.C20881o0;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import sk.EnumC18513h;

/* JADX INFO: loaded from: classes5.dex */
public final class OboePlayer implements Closeable {

    /* JADX INFO: renamed from: a */
    public final InterfaceC20877n0 f69426a;

    /* JADX INFO: renamed from: b */
    public final AtomicReference<EnumC18513h> f69427b;

    /* JADX INFO: renamed from: c */
    public volatile long f69428c;

    /* JADX INFO: renamed from: d */
    public volatile InterfaceC20820b2 f69429d;

    /* JADX INFO: renamed from: e */
    public final ConcurrentLinkedQueue<Object> f69430e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f69431f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC2057v<AbstractC12264a> f69432g;

    private final native long nativeCreatePlayer(int i10, int i11, int i12);

    private final native int nativeDestroyPlayer(long j10);

    private final native float nativeGetBufferUsage(long j10);

    private final native int nativePausePlayer(long j10);

    private final native int nativeResumePlayer(long j10);

    private final native int nativeStartPlayer(long j10);

    private final native int nativeStopPlayer(long j10);

    private final native int nativeWriteAudioData(long j10, byte[] bArr);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C15836a.a aVar = C15836a.f84054a;
        aVar.mo80956h("Closing OboePlayer...", new Object[0]);
        this.f69427b.set(EnumC18513h.CLOSED);
        C20881o0.m98020d(this.f69426a, null, 1, null);
        this.f69430e.clear();
        m66804g();
        aVar.mo80956h("OboePlayer closed", new Object[0]);
    }

    /* JADX INFO: renamed from: g */
    public final void m66804g() {
        try {
            if (this.f69428c != 0) {
                nativeStopPlayer(this.f69428c);
                nativeDestroyPlayer(this.f69428c);
                this.f69428c = 0L;
            }
            C15836a.f84054a.mo80953a("Oboe player cleaned up", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.mo80955c(e10, "Error during player cleanup", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m66805j() {
        return this.f69427b.get() == EnumC18513h.RUNNING;
    }

    /* JADX INFO: renamed from: k */
    public final Object m66806k(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        if (!m66805j()) {
            C15836a.f84054a.mo80953a("Playback is not active", new Object[0]);
            return C20221e0.f100007a;
        }
        C15836a.a aVar = C15836a.f84054a;
        aVar.mo80956h("Stopping audio playback...", new Object[0]);
        this.f69430e.clear();
        this.f69431f = false;
        InterfaceC20820b2 interfaceC20820b2 = this.f69429d;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f69429d = null;
        m66804g();
        this.f69427b.set(EnumC18513h.IDLE);
        this.f69432g.mo8667b(AbstractC12264a.a.f69433a);
        aVar.mo80956h("Audio playback stopped", new Object[0]);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: com.zijun.oboelib.oboe.OboePlayer$a */
    public static abstract class AbstractC12264a {

        /* JADX INFO: renamed from: com.zijun.oboelib.oboe.OboePlayer$a$a */
        public static final class a extends AbstractC12264a {

            /* JADX INFO: renamed from: a */
            public static final a f69433a = new a();

            public a() {
                super(null);
            }
        }

        public /* synthetic */ AbstractC12264a(C15509j c15509j) {
            this();
        }

        public AbstractC12264a() {
        }
    }
}
