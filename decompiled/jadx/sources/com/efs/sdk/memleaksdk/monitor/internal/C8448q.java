package com.efs.sdk.memleaksdk.monitor.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import aq.C1332b;
import com.baidu.p055ar.C3050d0;
import com.baidu.p057b.C3582i;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import p490n6.C16412h0;
import p614rp.C18221f;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.q */
/* JADX INFO: loaded from: classes3.dex */
final class C8448q implements InterfaceC8445n {

    /* JADX INFO: renamed from: a */
    public final C8443l f41142a = new C8443l();

    /* JADX INFO: renamed from: b */
    public final InterfaceC8453v f41143b;

    /* JADX INFO: renamed from: c */
    boolean f41144c;

    public C8448q(InterfaceC8453v interfaceC8453v) {
        if (interfaceC8453v != null) {
            this.f41143b = interfaceC8453v;
        } else {
            C3582i.m15514a("source == null");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public long m44696a(byte b10, long j10, long j11) throws IOException {
        if (this.f41144c) {
            C18248r0.m88772a("closed");
            return 0L;
        }
        if (j10 < 0 || j11 < j10) {
            C3050d0.m13405a("fromIndex=%s toIndex=%s", new Object[]{Long.valueOf(j10), Long.valueOf(j11)});
            return 0L;
        }
        long jMax = j10;
        while (jMax < j11) {
            byte b11 = b10;
            long j12 = j11;
            long jM44662a = this.f41142a.m44662a(b11, jMax, j12);
            if (jM44662a != -1) {
                return jM44662a;
            }
            C8443l c8443l = this.f41142a;
            long j13 = c8443l.f41133b;
            if (j13 >= j12 || this.f41143b.mo44668b(c8443l, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                break;
            }
            jMax = Math.max(jMax, j13);
            b10 = b11;
            j11 = j12;
        }
        return -1L;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8453v
    /* JADX INFO: renamed from: b */
    public long mo44668b(C8443l c8443l, long j10) throws IOException {
        if (c8443l == null) {
            C16412h0.m82600a("sink == null");
            return 0L;
        }
        if (j10 < 0) {
            C1332b.m7157a("byteCount < 0: ", j10);
            return 0L;
        }
        if (this.f41144c) {
            C18248r0.m88772a("closed");
            return 0L;
        }
        C8443l c8443l2 = this.f41142a;
        if (c8443l2.f41133b == 0 && this.f41143b.mo44668b(c8443l2, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1L;
        }
        return this.f41142a.mo44668b(c8443l, Math.min(j10, this.f41142a.f41133b));
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8445n
    /* JADX INFO: renamed from: c */
    public void mo44673c(long j10) throws IOException {
        if (this.f41144c) {
            C18248r0.m88772a("closed");
            return;
        }
        while (j10 > 0) {
            C8443l c8443l = this.f41142a;
            if (c8443l.f41133b == 0 && this.f41143b.mo44668b(c8443l, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                C18221f.m88573a();
                return;
            } else {
                long jMin = Math.min(j10, this.f41142a.m44660a());
                this.f41142a.mo44673c(jMin);
                j10 -= jMin;
            }
        }
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8453v, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() throws IOException {
        if (this.f41144c) {
            return;
        }
        this.f41144c = true;
        this.f41143b.close();
        this.f41142a.m44677g();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8445n
    /* JADX INFO: renamed from: d */
    public short mo44674d() throws IOException {
        m44697d(2L);
        return this.f41142a.mo44674d();
    }

    /* JADX INFO: renamed from: e */
    public boolean m44698e(long j10) throws IOException {
        C8443l c8443l;
        if (j10 < 0) {
            C1332b.m7157a("byteCount < 0: ", j10);
            return false;
        }
        if (this.f41144c) {
            C18248r0.m88772a("closed");
            return false;
        }
        do {
            c8443l = this.f41142a;
            if (c8443l.f41133b >= j10) {
                return true;
            }
        } while (this.f41143b.mo44668b(c8443l, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1);
        return false;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8445n
    /* JADX INFO: renamed from: f */
    public long mo44676f() throws IOException {
        m44697d(8L);
        return this.f41142a.mo44676f();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f41144c;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        C8443l c8443l = this.f41142a;
        if (c8443l.f41133b == 0 && this.f41143b.mo44668b(c8443l, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return this.f41142a.read(byteBuffer);
    }

    public String toString() {
        return "buffer(" + this.f41143b + ")";
    }

    /* JADX INFO: renamed from: d */
    public void m44697d(long j10) throws IOException {
        if (m44698e(j10)) {
            return;
        }
        C18221f.m88573a();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8445n
    /* JADX INFO: renamed from: e */
    public int mo44675e() throws IOException {
        m44697d(4L);
        return this.f41142a.mo44675e();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8445n
    /* JADX INFO: renamed from: c */
    public byte mo44672c() throws IOException {
        m44697d(1L);
        return this.f41142a.mo44672c();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8445n
    /* JADX INFO: renamed from: b */
    public boolean mo44670b() throws IOException {
        if (!this.f41144c) {
            return this.f41142a.mo44670b() && this.f41143b.mo44668b(this.f41142a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
        }
        C18248r0.m88772a("closed");
        return false;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8445n
    /* JADX INFO: renamed from: b */
    public byte[] mo44671b(long j10) throws IOException {
        m44697d(j10);
        return this.f41142a.mo44671b(j10);
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8445n
    /* JADX INFO: renamed from: a */
    public String mo44665a(long j10, Charset charset) throws IOException {
        m44697d(j10);
        if (charset != null) {
            return this.f41142a.mo44665a(j10, charset);
        }
        C16412h0.m82600a("charset == null");
        return null;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8445n
    /* JADX INFO: renamed from: a */
    public long mo44661a(byte b10) throws IOException {
        return m44696a(b10, 0L, Long.MAX_VALUE);
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8445n
    /* JADX INFO: renamed from: a */
    public String mo44664a(long j10) throws IOException {
        m44697d(j10);
        return this.f41142a.mo44664a(j10);
    }
}
