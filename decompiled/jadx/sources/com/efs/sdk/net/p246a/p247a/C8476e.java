package com.efs.sdk.net.p246a.p247a;

import com.baidu.p057b.p065d.C3573d;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.zip.GZIPInputStream;

/* JADX INFO: renamed from: com.efs.sdk.net.a.a.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C8476e extends FilterOutputStream {

    /* JADX INFO: renamed from: b */
    private static final ExecutorService f41271b = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: a */
    private final Future<Void> f41272a;

    /* JADX INFO: renamed from: com.efs.sdk.net.a.a.e$a */
    public static class a implements Callable<Void> {

        /* JADX INFO: renamed from: a */
        private final InputStream f41273a;

        /* JADX INFO: renamed from: b */
        private final OutputStream f41274b;

        public a(InputStream inputStream, OutputStream outputStream) {
            this.f41273a = inputStream;
            this.f41274b = outputStream;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws IOException {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(this.f41273a);
            try {
                C8480i.m44781a(gZIPInputStream, this.f41274b, new byte[1024]);
                return null;
            } finally {
                gZIPInputStream.close();
                this.f41274b.close();
            }
        }
    }

    private C8476e(OutputStream outputStream, Future<Void> future) {
        super(outputStream);
        this.f41272a = future;
    }

    /* JADX INFO: renamed from: a */
    private static <T> T m44771a(Future<T> future) throws Throwable {
        while (true) {
            try {
                return future.get();
            } catch (InterruptedException unused) {
            } catch (ExecutionException e10) {
                Throwable cause = e10.getCause();
                C8475d.m44769a(cause, IOException.class);
                C8475d.m44769a(cause, Error.class);
                C8475d.m44769a(cause, RuntimeException.class);
                C3573d.m15456a(cause);
                return null;
            }
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        try {
            super.close();
            m44771a(this.f41272a);
        } catch (Throwable th2) {
            try {
                m44771a(this.f41272a);
            } catch (IOException unused) {
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C8476e m44770a(OutputStream outputStream) {
        PipedInputStream pipedInputStream = new PipedInputStream();
        return new C8476e(new PipedOutputStream(pipedInputStream), f41271b.submit(new a(pipedInputStream, outputStream)));
    }
}
