package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class yg5 implements InterfaceC9419rl {

    /* JADX INFO: renamed from: h */
    public static final jh5 f60245h = jh5.m51366b(yg5.class);

    /* JADX INFO: renamed from: a */
    public final String f60246a;

    /* JADX INFO: renamed from: d */
    public ByteBuffer f60249d;

    /* JADX INFO: renamed from: e */
    public long f60250e;

    /* JADX INFO: renamed from: g */
    public dh5 f60252g;

    /* JADX INFO: renamed from: f */
    public long f60251f = -1;

    /* JADX INFO: renamed from: c */
    public boolean f60248c = true;

    /* JADX INFO: renamed from: b */
    public boolean f60247b = true;

    public yg5(String str) {
        this.f60246a = str;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m58221a() {
        try {
            if (this.f60248c) {
                return;
            }
            try {
                jh5 jh5Var = f60245h;
                String str = this.f60246a;
                jh5Var.mo48732a(str.length() != 0 ? "mem mapping ".concat(str) : new String("mem mapping "));
                this.f60249d = this.f60252g.mo48226a(this.f60250e, this.f60251f);
                this.f60248c = true;
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo46996b(ByteBuffer byteBuffer);

    @Override // com.google.android.gms.internal.ads.InterfaceC9419rl
    /* JADX INFO: renamed from: c */
    public final void mo55143c(dh5 dh5Var, ByteBuffer byteBuffer, long j10, InterfaceC9307ol interfaceC9307ol) throws IOException {
        this.f60250e = dh5Var.zzc();
        byteBuffer.remaining();
        this.f60251f = j10;
        this.f60252g = dh5Var;
        dh5Var.mo48227f(dh5Var.zzc() + j10);
        this.f60248c = false;
        this.f60247b = false;
        m58222d();
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m58222d() {
        try {
            m58221a();
            jh5 jh5Var = f60245h;
            String str = this.f60246a;
            jh5Var.mo48732a(str.length() != 0 ? "parsing details of ".concat(str) : new String("parsing details of "));
            ByteBuffer byteBuffer = this.f60249d;
            if (byteBuffer != null) {
                this.f60247b = true;
                byteBuffer.rewind();
                mo46996b(byteBuffer);
                if (byteBuffer.remaining() > 0) {
                    byteBuffer.slice();
                }
                this.f60249d = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9419rl
    /* JADX INFO: renamed from: k */
    public final String mo55144k() {
        return this.f60246a;
    }
}
