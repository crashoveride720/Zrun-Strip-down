package okhttp3.internal.cache2;

import com.baidu.p055ar.C2923a0;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import okhttp3.internal.Util;
import p490n6.C16412h0;
import p614rp.C18231j;
import p614rp.C18241o;
import p614rp.C18248r0;
import p614rp.C18264z0;
import p614rp.InterfaceC18262y0;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes5.dex */
public final class Relay {
    public static final Companion Companion = new Companion(null);
    private static final long FILE_HEADER_SIZE = 32;
    public static final C18241o PREFIX_CLEAN;
    public static final C18241o PREFIX_DIRTY;
    private static final int SOURCE_FILE = 2;
    private static final int SOURCE_UPSTREAM = 1;
    private final C18231j buffer;
    private final long bufferMaxSize;
    private boolean complete;
    private RandomAccessFile file;
    private final C18241o metadata;
    private int sourceCount;
    private InterfaceC18262y0 upstream;
    private final C18231j upstreamBuffer;
    private long upstreamPos;
    private Thread upstreamReader;

    public final class RelaySource implements InterfaceC18262y0 {
        private FileOperator fileOperator;
        private long sourcePos;
        private final C18264z0 timeout = new C18264z0();

        public RelaySource() {
            RandomAccessFile file = Relay.this.getFile();
            file.getClass();
            FileChannel channel = file.getChannel();
            channel.getClass();
            this.fileOperator = new FileOperator(channel);
        }

        @Override // p614rp.InterfaceC18262y0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.fileOperator == null) {
                return;
            }
            RandomAccessFile randomAccessFile = null;
            this.fileOperator = null;
            Relay relay = Relay.this;
            synchronized (relay) {
                try {
                    relay.setSourceCount(relay.getSourceCount() - 1);
                    if (relay.getSourceCount() == 0) {
                        RandomAccessFile file = relay.getFile();
                        relay.setFile(null);
                        randomAccessFile = file;
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (randomAccessFile != null) {
                Util.closeQuietly(randomAccessFile);
            }
        }

        @Override // p614rp.InterfaceC18262y0
        public long read(C18231j c18231j, long j10) throws IOException {
            char c10;
            c18231j.getClass();
            if (this.fileOperator == null) {
                C18248r0.m88772a("Check failed.");
                return 0L;
            }
            Relay relay = Relay.this;
            synchronized (relay) {
                while (true) {
                    try {
                        if (this.sourcePos != relay.getUpstreamPos()) {
                            long upstreamPos = relay.getUpstreamPos() - relay.getBuffer().size();
                            if (this.sourcePos < upstreamPos) {
                                c10 = 2;
                                break;
                            }
                            long jMin = Math.min(j10, relay.getUpstreamPos() - this.sourcePos);
                            relay.getBuffer().m88651m(c18231j, this.sourcePos - upstreamPos, jMin);
                            this.sourcePos += jMin;
                            return jMin;
                        }
                        if (!relay.getComplete()) {
                            if (relay.getUpstreamReader() == null) {
                                relay.setUpstreamReader(Thread.currentThread());
                                c10 = 1;
                                break;
                            }
                            this.timeout.waitUntilNotified(relay);
                        } else {
                            return -1L;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                Relay relay2 = Relay.this;
                if (c10 == 2) {
                    long jMin2 = Math.min(j10, relay2.getUpstreamPos() - this.sourcePos);
                    FileOperator fileOperator = this.fileOperator;
                    fileOperator.getClass();
                    fileOperator.read(this.sourcePos + 32, c18231j, jMin2);
                    this.sourcePos += jMin2;
                    return jMin2;
                }
                try {
                    InterfaceC18262y0 upstream = relay2.getUpstream();
                    upstream.getClass();
                    long j11 = upstream.read(Relay.this.getUpstreamBuffer(), Relay.this.getBufferMaxSize());
                    if (j11 == -1) {
                        Relay relay3 = Relay.this;
                        relay3.commit(relay3.getUpstreamPos());
                        Relay relay4 = Relay.this;
                        synchronized (relay4) {
                            relay4.setUpstreamReader(null);
                            relay4.notifyAll();
                            C20221e0 c20221e0 = C20221e0.f100007a;
                        }
                        return -1L;
                    }
                    long jMin3 = Math.min(j11, j10);
                    Relay.this.getUpstreamBuffer().m88651m(c18231j, 0L, jMin3);
                    this.sourcePos += jMin3;
                    FileOperator fileOperator2 = this.fileOperator;
                    fileOperator2.getClass();
                    fileOperator2.write(Relay.this.getUpstreamPos() + 32, Relay.this.getUpstreamBuffer().clone(), j11);
                    Relay relay5 = Relay.this;
                    synchronized (relay5) {
                        try {
                            relay5.getBuffer().write(relay5.getUpstreamBuffer(), j11);
                            if (relay5.getBuffer().size() > relay5.getBufferMaxSize()) {
                                relay5.getBuffer().skip(relay5.getBuffer().size() - relay5.getBufferMaxSize());
                            }
                            relay5.setUpstreamPos(relay5.getUpstreamPos() + j11);
                            C20221e0 c20221e1 = C20221e0.f100007a;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    Relay relay6 = Relay.this;
                    synchronized (relay6) {
                        relay6.setUpstreamReader(null);
                        relay6.notifyAll();
                    }
                    return jMin3;
                } catch (Throwable th4) {
                    Relay relay7 = Relay.this;
                    synchronized (relay7) {
                        relay7.setUpstreamReader(null);
                        relay7.notifyAll();
                        C20221e0 c20221e2 = C20221e0.f100007a;
                        throw th4;
                    }
                }
            }
        }

        @Override // p614rp.InterfaceC18262y0
        public C18264z0 timeout() {
            return this.timeout;
        }
    }

    static {
        C18241o.a aVar = C18241o.f93358d;
        PREFIX_CLEAN = aVar.m88748d("OkHttp cache v1\n");
        PREFIX_DIRTY = aVar.m88748d("OkHttp DIRTY :(\n");
    }

    private Relay(RandomAccessFile randomAccessFile, InterfaceC18262y0 interfaceC18262y0, long j10, C18241o c18241o, long j11) {
        this.file = randomAccessFile;
        this.upstream = interfaceC18262y0;
        this.upstreamPos = j10;
        this.metadata = c18241o;
        this.bufferMaxSize = j11;
        this.upstreamBuffer = new C18231j();
        this.complete = this.upstream == null;
        this.buffer = new C18231j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeHeader(C18241o c18241o, long j10, long j11) throws IOException {
        C18231j c18231j = new C18231j();
        c18231j.mo88627Y(c18241o);
        c18231j.m88670z1(j10);
        c18231j.m88670z1(j11);
        if (c18231j.size() != 32) {
            C16412h0.m82600a("Failed requirement.");
            return;
        }
        RandomAccessFile randomAccessFile = this.file;
        randomAccessFile.getClass();
        FileChannel channel = randomAccessFile.getChannel();
        channel.getClass();
        new FileOperator(channel).write(0L, c18231j, 32L);
    }

    private final void writeMetadata(long j10) throws IOException {
        C18231j c18231j = new C18231j();
        c18231j.mo88627Y(this.metadata);
        RandomAccessFile randomAccessFile = this.file;
        randomAccessFile.getClass();
        FileChannel channel = randomAccessFile.getChannel();
        channel.getClass();
        new FileOperator(channel).write(32 + j10, c18231j, this.metadata.m88719F());
    }

    public final void commit(long j10) throws IOException {
        writeMetadata(j10);
        RandomAccessFile randomAccessFile = this.file;
        randomAccessFile.getClass();
        randomAccessFile.getChannel().force(false);
        writeHeader(PREFIX_CLEAN, j10, this.metadata.m88719F());
        RandomAccessFile randomAccessFile2 = this.file;
        randomAccessFile2.getClass();
        randomAccessFile2.getChannel().force(false);
        synchronized (this) {
            this.complete = true;
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
        InterfaceC18262y0 interfaceC18262y0 = this.upstream;
        if (interfaceC18262y0 != null) {
            Util.closeQuietly(interfaceC18262y0);
        }
        this.upstream = null;
    }

    public final C18231j getBuffer() {
        return this.buffer;
    }

    public final long getBufferMaxSize() {
        return this.bufferMaxSize;
    }

    public final boolean getComplete() {
        return this.complete;
    }

    public final RandomAccessFile getFile() {
        return this.file;
    }

    public final int getSourceCount() {
        return this.sourceCount;
    }

    public final InterfaceC18262y0 getUpstream() {
        return this.upstream;
    }

    public final C18231j getUpstreamBuffer() {
        return this.upstreamBuffer;
    }

    public final long getUpstreamPos() {
        return this.upstreamPos;
    }

    public final Thread getUpstreamReader() {
        return this.upstreamReader;
    }

    public final boolean isClosed() {
        return this.file == null;
    }

    public final C18241o metadata() {
        return this.metadata;
    }

    public final InterfaceC18262y0 newSource() {
        synchronized (this) {
            if (this.file == null) {
                return null;
            }
            this.sourceCount++;
            return new RelaySource();
        }
    }

    public final void setComplete(boolean z10) {
        this.complete = z10;
    }

    public final void setFile(RandomAccessFile randomAccessFile) {
        this.file = randomAccessFile;
    }

    public final void setSourceCount(int i10) {
        this.sourceCount = i10;
    }

    public final void setUpstream(InterfaceC18262y0 interfaceC18262y0) {
        this.upstream = interfaceC18262y0;
    }

    public final void setUpstreamPos(long j10) {
        this.upstreamPos = j10;
    }

    public final void setUpstreamReader(Thread thread) {
        this.upstreamReader = thread;
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        public final Relay edit(File file, InterfaceC18262y0 interfaceC18262y0, C18241o c18241o, long j10) throws IOException {
            file.getClass();
            interfaceC18262y0.getClass();
            c18241o.getClass();
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            Relay relay = new Relay(randomAccessFile, interfaceC18262y0, 0L, c18241o, j10, null);
            randomAccessFile.setLength(0L);
            relay.writeHeader(Relay.PREFIX_DIRTY, -1L, -1L);
            return relay;
        }

        public final Relay read(File file) throws IOException {
            file.getClass();
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            FileChannel channel = randomAccessFile.getChannel();
            channel.getClass();
            FileOperator fileOperator = new FileOperator(channel);
            C18231j c18231j = new C18231j();
            fileOperator.read(0L, c18231j, 32L);
            C18241o c18241o = Relay.PREFIX_CLEAN;
            if (!C15526s.m79938b(c18231j.mo88603B0(c18241o.m88719F()), c18241o)) {
                C2923a0.m12816a("unreadable cache file");
                return null;
            }
            long j10 = c18231j.readLong();
            long j11 = c18231j.readLong();
            C18231j c18231j2 = new C18231j();
            fileOperator.read(32 + j10, c18231j2, j11);
            return new Relay(randomAccessFile, null, j10, c18231j2.mo88633c1(), 0L, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ Relay(RandomAccessFile randomAccessFile, InterfaceC18262y0 interfaceC18262y0, long j10, C18241o c18241o, long j11, C15509j c15509j) {
        this(randomAccessFile, interfaceC18262y0, j10, c18241o, j11);
    }
}
