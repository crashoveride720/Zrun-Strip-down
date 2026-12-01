package com.zijun.oboelib.oboe;

import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.NoiseSuppressor;
import bo.InterfaceC2014e;
import java.io.Closeable;
import java.util.concurrent.atomic.AtomicReference;
import p467lq.C15836a;
import p739xn.C20221e0;
import p766yo.C20881o0;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import sk.EnumC18513h;

/* JADX INFO: loaded from: classes5.dex */
public final class OboeRecorder implements Closeable {

    /* JADX INFO: renamed from: a */
    public final InterfaceC20877n0 f69434a;

    /* JADX INFO: renamed from: b */
    public final AtomicReference<EnumC18513h> f69435b;

    /* JADX INFO: renamed from: c */
    public volatile long f69436c;

    /* JADX INFO: renamed from: d */
    public volatile InterfaceC20820b2 f69437d;

    /* JADX INFO: renamed from: e */
    public volatile NoiseSuppressor f69438e;

    /* JADX INFO: renamed from: f */
    public volatile AcousticEchoCanceler f69439f;

    /* JADX INFO: renamed from: g */
    public int f69440g;

    /* JADX INFO: renamed from: h */
    public volatile byte[] f69441h;

    private final native long nativeCreateRecorder(int i10, int i11, int i12);

    private final native int nativeDestroyRecorder(long j10);

    private final native int nativeGetAudioSessionId(long j10);

    private final native int nativeReadAudioData(long j10, byte[] bArr);

    private final native int nativeStartRecorder(long j10);

    private final native int nativeStopRecorder(long j10);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C15836a.a aVar = C15836a.f84054a;
        aVar.mo80956h("Closing OboeRecorder...", new Object[0]);
        this.f69435b.set(EnumC18513h.CLOSED);
        C20881o0.m98020d(this.f69434a, null, 1, null);
        m66807g();
        aVar.mo80956h("OboeRecorder closed", new Object[0]);
    }

    /* JADX INFO: renamed from: g */
    public final void m66807g() {
        try {
            NoiseSuppressor noiseSuppressor = this.f69438e;
            if (noiseSuppressor != null) {
                noiseSuppressor.release();
            }
            this.f69438e = null;
            AcousticEchoCanceler acousticEchoCanceler = this.f69439f;
            if (acousticEchoCanceler != null) {
                acousticEchoCanceler.release();
            }
            this.f69439f = null;
            if (this.f69436c != 0) {
                nativeStopRecorder(this.f69436c);
                nativeDestroyRecorder(this.f69436c);
                this.f69436c = 0L;
            }
            this.f69441h = null;
            this.f69440g = 0;
            C15836a.f84054a.mo80953a("Oboe recorder cleaned up", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.mo80955c(e10, "Error during recorder cleanup", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m66808j() {
        return this.f69435b.get() == EnumC18513h.RUNNING;
    }

    /* JADX INFO: renamed from: k */
    public final Object m66809k(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        if (!m66808j()) {
            C15836a.f84054a.mo80953a("Recording is not active", new Object[0]);
            return C20221e0.f100007a;
        }
        C15836a.a aVar = C15836a.f84054a;
        aVar.mo80956h("Stopping audio recording...", new Object[0]);
        InterfaceC20820b2 interfaceC20820b2 = this.f69437d;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f69437d = null;
        m66807g();
        this.f69435b.set(EnumC18513h.IDLE);
        aVar.mo80956h("Audio recording stopped", new Object[0]);
        return C20221e0.f100007a;
    }
}
