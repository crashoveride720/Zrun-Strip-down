package com.artillery.ctc.stream;

import androidx.annotation.Keep;
import java.io.IOException;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.nio.charset.Charset;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p687vo.C19605c;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class ConversionStream extends PipedInputStream {
    private boolean isClosed;
    private boolean isStarted;
    private InterfaceC16556a<C20221e0> mClose;
    private InterfaceC16556a<C20221e0> mStart;
    private PipedOutputStream output;

    public ConversionStream(int i10) throws IOException {
        super(i10);
        PipedOutputStream pipedOutputStream = new PipedOutputStream();
        this.output = pipedOutputStream;
        connect(pipedOutputStream);
    }

    private final void start() {
        this.isStarted = true;
        InterfaceC16556a<C20221e0> interfaceC16556a = this.mStart;
        if (interfaceC16556a != null) {
            interfaceC16556a.invoke();
        }
    }

    public static /* synthetic */ void write$default(ConversionStream conversionStream, String str, Charset charset, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            charset = C19605c.f98122b;
        }
        conversionStream.write(str, charset);
    }

    @Override // java.io.PipedInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        this.isStarted = false;
        this.isClosed = true;
        this.output.close();
        InterfaceC16556a<C20221e0> interfaceC16556a = this.mClose;
        if (interfaceC16556a != null) {
            interfaceC16556a.invoke();
        }
    }

    public final ConversionStream onEventChange(InterfaceC16556a<C20221e0> interfaceC16556a, InterfaceC16556a<C20221e0> interfaceC16556a2) {
        interfaceC16556a.getClass();
        interfaceC16556a2.getClass();
        this.mStart = interfaceC16556a;
        this.mClose = interfaceC16556a2;
        return this;
    }

    @Override // java.io.PipedInputStream, java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        if (!this.isStarted && !this.isClosed) {
            start();
            this.isStarted = true;
        }
        return super.read(bArr, i10, i11);
    }

    public final void write(String str, Charset charset) throws IOException {
        str.getClass();
        charset.getClass();
        PipedOutputStream pipedOutputStream = this.output;
        byte[] bytes = str.getBytes(charset);
        bytes.getClass();
        pipedOutputStream.write(bytes);
    }

    public ConversionStream() {
        this(0, 1, null);
    }

    public /* synthetic */ ConversionStream(int i10, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 1024 : i10);
    }

    public final void write(byte[] bArr) throws IOException {
        bArr.getClass();
        this.output.write(bArr);
    }
}
