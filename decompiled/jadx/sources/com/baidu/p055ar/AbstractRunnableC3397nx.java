package com.baidu.p055ar;

import com.baidu.p055ar.util.SystemInfoUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.URI;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import p490n6.C16412h0;
import p614rp.C18246q0;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.baidu.ar.nx */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractRunnableC3397nx extends AbstractC3391nr implements InterfaceC3392ns, Runnable {

    /* JADX INFO: renamed from: Ic */
    private AbstractC3398ny f15866Ic;

    /* JADX INFO: renamed from: Im */
    protected URI f15867Im;

    /* JADX INFO: renamed from: In */
    private C3394nu f15868In;

    /* JADX INFO: renamed from: Io */
    private Socket f15869Io;

    /* JADX INFO: renamed from: Ip */
    private SocketFactory f15870Ip;

    /* JADX INFO: renamed from: Iq */
    private OutputStream f15871Iq;

    /* JADX INFO: renamed from: Ir */
    private Proxy f15872Ir;

    /* JADX INFO: renamed from: Is */
    private Thread f15873Is;

    /* JADX INFO: renamed from: It */
    private Thread f15874It;

    /* JADX INFO: renamed from: Iu */
    private CountDownLatch f15875Iu;

    /* JADX INFO: renamed from: Iv */
    private CountDownLatch f15876Iv;

    /* JADX INFO: renamed from: Iw */
    private int f15877Iw;

    /* JADX INFO: renamed from: Ix */
    private InterfaceC3396nw f15878Ix;

    /* JADX INFO: renamed from: rU */
    private Map<String, String> f15879rU;

    /* JADX INFO: renamed from: com.baidu.ar.nx$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: Iz */
        private final AbstractRunnableC3397nx f15882Iz;

        public a(AbstractRunnableC3397nx abstractRunnableC3397nx) {
            this.f15882Iz = abstractRunnableC3397nx;
        }

        /* JADX INFO: renamed from: dm */
        private void m14889dm() {
            try {
                if (AbstractRunnableC3397nx.this.f15869Io != null) {
                    AbstractRunnableC3397nx.this.f15869Io.close();
                }
            } catch (IOException e10) {
                AbstractRunnableC3397nx.this.mo14870a((InterfaceC3392ns) this.f15882Iz, (Exception) e10);
            }
        }

        /* JADX INFO: renamed from: ji */
        private void m14890ji() throws IOException {
            while (!Thread.interrupted()) {
                try {
                    ByteBuffer byteBufferTake = AbstractRunnableC3397nx.this.f15868In.f15848HU.take();
                    AbstractRunnableC3397nx.this.f15871Iq.write(byteBufferTake.array(), 0, byteBufferTake.limit());
                    AbstractRunnableC3397nx.this.f15871Iq.flush();
                } catch (InterruptedException unused) {
                    for (ByteBuffer byteBuffer : AbstractRunnableC3397nx.this.f15868In.f15848HU) {
                        AbstractRunnableC3397nx.this.f15871Iq.write(byteBuffer.array(), 0, byteBuffer.limit());
                        AbstractRunnableC3397nx.this.f15871Iq.flush();
                    }
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Thread.currentThread().setName("WebSocketWriteThread-" + Thread.currentThread().getId());
            try {
                try {
                    m14890ji();
                } catch (IOException e10) {
                    AbstractRunnableC3397nx.this.m14880b(e10);
                }
            } finally {
                m14889dm();
                AbstractRunnableC3397nx.this.f15873Is = null;
            }
        }
    }

    public AbstractRunnableC3397nx(URI uri, AbstractC3398ny abstractC3398ny, Map<String, String> map, int i10) {
        this.f15867Im = null;
        this.f15868In = null;
        this.f15869Io = null;
        this.f15870Ip = null;
        this.f15872Ir = Proxy.NO_PROXY;
        this.f15875Iu = new CountDownLatch(1);
        this.f15876Iv = new CountDownLatch(1);
        this.f15877Iw = 0;
        this.f15878Ix = null;
        if (uri == null) {
            C18246q0.m88765a();
            throw null;
        }
        if (abstractC3398ny == null) {
            C16412h0.m82600a("null as draft is permitted for `WebSocketServer` only!");
            throw null;
        }
        this.f15867Im = uri;
        this.f15866Ic = abstractC3398ny;
        this.f15878Ix = new InterfaceC3396nw() { // from class: com.baidu.ar.nx.1
            @Override // com.baidu.p055ar.InterfaceC3396nw
            /* JADX INFO: renamed from: a */
            public InetAddress mo14875a(URI uri2) {
                return InetAddress.getByName(uri2.getHost());
            }
        };
        if (map != null) {
            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            this.f15879rU = treeMap;
            treeMap.putAll(map);
        }
        this.f15877Iw = i10;
        setTcpNoDelay(false);
        m14825aj(false);
        this.f15868In = new C3394nu(this, abstractC3398ny);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m14880b(IOException iOException) {
        if (iOException instanceof SSLException) {
            mo13552b((Exception) iOException);
        }
        this.f15868In.m14859iZ();
    }

    private int getPort() {
        int port = this.f15867Im.getPort();
        if (port != -1) {
            return port;
        }
        String scheme = this.f15867Im.getScheme();
        if ("wss".equals(scheme)) {
            return 443;
        }
        if ("ws".equals(scheme)) {
            return 80;
        }
        C2968b0.m13077a("unknown scheme: ", scheme);
        return 0;
    }

    /* JADX INFO: renamed from: jh */
    private void m14882jh() {
        String rawPath = this.f15867Im.getRawPath();
        String rawQuery = this.f15867Im.getRawQuery();
        if (rawPath == null || rawPath.length() == 0) {
            rawPath = WatchConstant.FAT_FS_ROOT;
        }
        if (rawQuery != null) {
            rawPath = rawPath + '?' + rawQuery;
        }
        int port = getPort();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f15867Im.getHost());
        sb2.append((port == 80 || port == 443) ? "" : SystemInfoUtil.COLON + port);
        String string = sb2.toString();
        C3431pd c3431pd = new C3431pd();
        c3431pd.mo14991cH(rawPath);
        c3431pd.put("Host", string);
        Map<String, String> map = this.f15879rU;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                c3431pd.put(entry.getKey(), entry.getValue());
            }
        }
        this.f15868In.m14847a((InterfaceC3429pb) c3431pd);
    }

    private void reset() {
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread == this.f15873Is || threadCurrentThread == this.f15874It) {
            C18248r0.m88772a("You cannot initialize a reconnect out of the websocket thread. Use reconnect in another thread to insure a successful cleanup.");
            return;
        }
        try {
            m14887jg();
            Thread thread = this.f15873Is;
            if (thread != null) {
                thread.interrupt();
                this.f15873Is = null;
            }
            Thread thread2 = this.f15874It;
            if (thread2 != null) {
                thread2.interrupt();
                this.f15874It = null;
            }
            this.f15866Ic.reset();
            Socket socket = this.f15869Io;
            if (socket != null) {
                socket.close();
                this.f15869Io = null;
            }
            this.f15875Iu = new CountDownLatch(1);
            this.f15876Iv = new CountDownLatch(1);
            this.f15868In = new C3394nu(this, this.f15866Ic);
        } catch (Exception e10) {
            mo13552b(e10);
            this.f15868In.m14858f(1006, e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo13546a(int i10, String str, boolean z10);

    @Override // com.baidu.p055ar.InterfaceC3395nv
    /* JADX INFO: renamed from: a */
    public final void mo14868a(InterfaceC3392ns interfaceC3392ns, int i10, String str, boolean z10) {
        m14826iS();
        Thread thread = this.f15873Is;
        if (thread != null) {
            thread.interrupt();
        }
        mo13546a(i10, str, z10);
        this.f15875Iu.countDown();
        this.f15876Iv.countDown();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo13548a(InterfaceC3435ph interfaceC3435ph);

    /* JADX INFO: renamed from: al */
    public abstract void mo13551al(String str);

    /* JADX INFO: renamed from: b */
    public abstract void mo13552b(Exception exc);

    /* JADX INFO: renamed from: cB */
    public void m14883cB(String str) {
        this.f15868In.m14853cB(str);
    }

    public void close() {
        if (this.f15873Is != null) {
            this.f15868In.m14848ae(1000);
        }
    }

    public void connect() {
        if (this.f15874It != null) {
            C18248r0.m88772a("WebSocketClient objects are not reuseable");
            return;
        }
        Thread thread = new Thread(this);
        this.f15874It = thread;
        thread.setName("WebSocketConnectReadThread-" + this.f15874It.getId());
        this.f15874It.start();
    }

    /* JADX INFO: renamed from: e */
    public void m14884e(int i10, String str, boolean z10) {
    }

    /* JADX INFO: renamed from: g */
    public void m14885g(int i10, String str) {
    }

    @Override // com.baidu.p055ar.AbstractC3391nr
    /* JADX INFO: renamed from: iV */
    public Collection<InterfaceC3392ns> mo14828iV() {
        return Collections.singletonList(this.f15868In);
    }

    public boolean isClosed() {
        return this.f15868In.isClosed();
    }

    public boolean isOpen() {
        return this.f15868In.isOpen();
    }

    /* JADX INFO: renamed from: jb */
    public boolean m14886jb() {
        return this.f15868In.m14861jb();
    }

    /* JADX INFO: renamed from: jg */
    public void m14887jg() throws InterruptedException {
        close();
        this.f15876Iv.await();
    }

    public void reconnect() {
        reset();
        connect();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0044 A[Catch: InternalError -> 0x000e, Exception -> 0x0011, TRY_LEAVE, TryCatch #4 {Exception -> 0x0011, InternalError -> 0x000e, blocks: (B:3:0x0001, B:5:0x0007, B:16:0x002a, B:18:0x0044, B:22:0x0061, B:24:0x006d, B:25:0x008c, B:27:0x0092, B:28:0x009e, B:10:0x0014, B:12:0x0018, B:13:0x0023, B:47:0x00fd, B:48:0x0102), top: B:57:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0092 A[Catch: InternalError -> 0x000e, Exception -> 0x0011, TryCatch #4 {Exception -> 0x0011, InternalError -> 0x000e, blocks: (B:3:0x0001, B:5:0x0007, B:16:0x002a, B:18:0x0044, B:22:0x0061, B:24:0x006d, B:25:0x008c, B:27:0x0092, B:28:0x009e, B:10:0x0014, B:12:0x0018, B:13:0x0023, B:47:0x00fd, B:48:0x0102), top: B:57:0x0001 }] */
    @Override // java.lang.Runnable
    public void run() {
        Exception e10;
        boolean z10;
        Socket socket;
        byte[] bArr;
        int i10;
        try {
            SocketFactory socketFactory = this.f15870Ip;
            if (socketFactory == null) {
                Socket socket2 = this.f15869Io;
                if (socket2 == null) {
                    this.f15869Io = new Socket(this.f15872Ir);
                    z10 = true;
                } else if (socket2.isClosed()) {
                    throw new IOException();
                }
                this.f15869Io.setTcpNoDelay(m14829iX());
                this.f15869Io.setReuseAddress(m14830iY());
                if (!this.f15869Io.isConnected()) {
                    this.f15869Io.connect(new InetSocketAddress(this.f15878Ix.mo14875a(this.f15867Im), getPort()), this.f15877Iw);
                }
                if (z10 && "wss".equals(this.f15867Im.getScheme())) {
                    SSLContext sSLContext = SSLContext.getInstance("TLSv1.2");
                    sSLContext.init(null, null, null);
                    this.f15869Io = sSLContext.getSocketFactory().createSocket(this.f15869Io, this.f15867Im.getHost(), getPort(), true);
                }
                socket = this.f15869Io;
                if (socket instanceof SSLSocket) {
                    SSLSocket sSLSocket = (SSLSocket) socket;
                    SSLParameters sSLParameters = sSLSocket.getSSLParameters();
                    mo13550a(sSLParameters);
                    sSLSocket.setSSLParameters(sSLParameters);
                }
                InputStream inputStream = this.f15869Io.getInputStream();
                this.f15871Iq = this.f15869Io.getOutputStream();
                m14882jh();
                Thread thread = new Thread(new a(this));
                this.f15873Is = thread;
                thread.start();
                bArr = new byte[16384];
                while (!m14886jb() && !isClosed() && (i10 = inputStream.read(bArr)) != -1) {
                    try {
                        this.f15868In.m14851b(ByteBuffer.wrap(bArr, 0, i10));
                    } catch (IOException e11) {
                        m14880b(e11);
                    } catch (RuntimeException e12) {
                        mo13552b(e12);
                        this.f15868In.m14858f(1006, e12.getMessage());
                    }
                }
                this.f15868In.m14859iZ();
                this.f15874It = null;
            }
            this.f15869Io = socketFactory.createSocket();
            z10 = false;
            this.f15869Io.setTcpNoDelay(m14829iX());
            this.f15869Io.setReuseAddress(m14830iY());
            if (!this.f15869Io.isConnected()) {
                this.f15869Io.connect(new InetSocketAddress(this.f15878Ix.mo14875a(this.f15867Im), getPort()), this.f15877Iw);
            }
            if (z10) {
                SSLContext sSLContext2 = SSLContext.getInstance("TLSv1.2");
                sSLContext2.init(null, null, null);
                this.f15869Io = sSLContext2.getSocketFactory().createSocket(this.f15869Io, this.f15867Im.getHost(), getPort(), true);
            }
            socket = this.f15869Io;
            if (socket instanceof SSLSocket) {
                SSLSocket sSLSocket2 = (SSLSocket) socket;
                SSLParameters sSLParameters2 = sSLSocket2.getSSLParameters();
                mo13550a(sSLParameters2);
                sSLSocket2.setSSLParameters(sSLParameters2);
            }
            InputStream inputStream2 = this.f15869Io.getInputStream();
            this.f15871Iq = this.f15869Io.getOutputStream();
            m14882jh();
            Thread thread2 = new Thread(new a(this));
            this.f15873Is = thread2;
            thread2.start();
            bArr = new byte[16384];
            while (!m14886jb()) {
                this.f15868In.m14851b(ByteBuffer.wrap(bArr, 0, i10));
            }
            this.f15868In.m14859iZ();
            this.f15874It = null;
        } catch (Exception e13) {
            e10 = e13;
            mo14870a(this.f15868In, e10);
            this.f15868In.m14858f(-1, e10.getMessage());
        } catch (InternalError e14) {
            if (!(e14.getCause() instanceof InvocationTargetException) || !(e14.getCause().getCause() instanceof IOException)) {
                throw e14;
            }
            e10 = (IOException) e14.getCause().getCause();
            mo14870a(this.f15868In, e10);
            this.f15868In.m14858f(-1, e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: t */
    public void m14888t(byte[] bArr) {
        this.f15868In.m14866t(bArr);
    }

    @Override // com.baidu.p055ar.InterfaceC3395nv
    /* JADX INFO: renamed from: b */
    public final void mo14873b(InterfaceC3392ns interfaceC3392ns) {
    }

    @Override // com.baidu.p055ar.InterfaceC3395nv
    /* JADX INFO: renamed from: b */
    public void mo14874b(InterfaceC3392ns interfaceC3392ns, int i10, String str, boolean z10) {
        m14884e(i10, str, z10);
    }

    @Override // com.baidu.p055ar.InterfaceC3395nv
    /* JADX INFO: renamed from: a */
    public void mo14867a(InterfaceC3392ns interfaceC3392ns, int i10, String str) {
        m14885g(i10, str);
    }

    @Override // com.baidu.p055ar.InterfaceC3395nv
    /* JADX INFO: renamed from: a */
    public final void mo14869a(InterfaceC3392ns interfaceC3392ns, InterfaceC3433pf interfaceC3433pf) {
        m14827iT();
        mo13548a((InterfaceC3435ph) interfaceC3433pf);
        this.f15875Iu.countDown();
    }

    @Override // com.baidu.p055ar.InterfaceC3395nv
    /* JADX INFO: renamed from: a */
    public final void mo14870a(InterfaceC3392ns interfaceC3392ns, Exception exc) {
        mo13552b(exc);
    }

    @Override // com.baidu.p055ar.InterfaceC3395nv
    /* JADX INFO: renamed from: a */
    public final void mo14871a(InterfaceC3392ns interfaceC3392ns, String str) {
        mo13551al(str);
    }

    @Override // com.baidu.p055ar.InterfaceC3395nv
    /* JADX INFO: renamed from: a */
    public final void mo14872a(InterfaceC3392ns interfaceC3392ns, ByteBuffer byteBuffer) {
        mo13549a(byteBuffer);
    }

    @Override // com.baidu.p055ar.InterfaceC3392ns
    /* JADX INFO: renamed from: a */
    public void mo14831a(InterfaceC3422ov interfaceC3422ov) {
        this.f15868In.mo14831a(interfaceC3422ov);
    }

    /* JADX INFO: renamed from: a */
    public void mo13549a(ByteBuffer byteBuffer) {
    }

    /* JADX INFO: renamed from: a */
    public void mo13550a(SSLParameters sSLParameters) {
        sSLParameters.setEndpointIdentificationAlgorithm("HTTPS");
    }

    public AbstractRunnableC3397nx(URI uri, AbstractC3398ny abstractC3398ny) {
        this(uri, abstractC3398ny, null, 0);
    }

    public AbstractRunnableC3397nx(URI uri) {
        this(uri, new C3399nz());
    }
}
