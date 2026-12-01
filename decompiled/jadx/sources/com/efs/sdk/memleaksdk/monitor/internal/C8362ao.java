package com.efs.sdk.memleaksdk.monitor.internal;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ao */
/* JADX INFO: loaded from: classes3.dex */
public final class C8362ao implements InterfaceC8361an {

    /* JADX INFO: renamed from: a */
    private final File f40531a;

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ao$a */
    public static final class a implements InterfaceC8396bu {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ FileChannel f40532a;

        public a(FileChannel fileChannel) {
            this.f40532a = fileChannel;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8396bu
        /* JADX INFO: renamed from: a */
        public long mo44224a(C8443l c8443l, long j10, long j11) {
            c8443l.getClass();
            return this.f40532a.transferTo(j10, j11, c8443l);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f40532a.close();
        }
    }

    public C8362ao(File file) {
        file.getClass();
        this.f40531a = file;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8403ca
    /* JADX INFO: renamed from: a */
    public InterfaceC8445n mo44222a() {
        InterfaceC8445n interfaceC8445nM44692a = C8447p.m44692a(C8447p.m44693a(new FileInputStream(this.f40531a)));
        interfaceC8445nM44692a.getClass();
        return interfaceC8445nM44692a;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8397bv
    /* JADX INFO: renamed from: b */
    public InterfaceC8396bu mo44223b() {
        return new a(new FileInputStream(this.f40531a).getChannel());
    }
}
