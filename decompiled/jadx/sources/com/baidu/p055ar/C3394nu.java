package com.baidu.p055ar;

import com.baidu.p057b.C3582i;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectionKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import p490n6.C16412h0;
import p614rp.C18246q0;

/* JADX INFO: renamed from: com.baidu.ar.nu */
/* JADX INFO: loaded from: classes.dex */
public class C3394nu implements InterfaceC3392ns {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    /* JADX INFO: renamed from: HU */
    public final BlockingQueue<ByteBuffer> f15848HU;

    /* JADX INFO: renamed from: HV */
    public final BlockingQueue<ByteBuffer> f15849HV;

    /* JADX INFO: renamed from: HW */
    private final InterfaceC3395nv f15850HW;

    /* JADX INFO: renamed from: HX */
    private SelectionKey f15851HX;

    /* JADX INFO: renamed from: HY */
    private ByteChannel f15852HY;

    /* JADX INFO: renamed from: Ib */
    private List<AbstractC3398ny> f15855Ib;

    /* JADX INFO: renamed from: Ic */
    private AbstractC3398ny f15856Ic;

    /* JADX INFO: renamed from: Id */
    private EnumC3405oe f15857Id;

    /* JADX INFO: renamed from: HJ */
    private final InterfaceC3444pq f15847HJ = C3445pr.m15028a((Class<?>) C3394nu.class);

    /* JADX INFO: renamed from: HZ */
    private boolean f15853HZ = false;

    /* JADX INFO: renamed from: Ia */
    private volatile EnumC3404od f15854Ia = EnumC3404od.NOT_YET_CONNECTED;

    /* JADX INFO: renamed from: Ie */
    private ByteBuffer f15858Ie = ByteBuffer.allocate(0);

    /* JADX INFO: renamed from: If */
    private InterfaceC3428pa f15859If = null;

    /* JADX INFO: renamed from: Ig */
    private String f15860Ig = null;

    /* JADX INFO: renamed from: Ih */
    private Integer f15861Ih = null;

    /* JADX INFO: renamed from: Ii */
    private Boolean f15862Ii = null;

    /* JADX INFO: renamed from: Ij */
    private String f15863Ij = null;

    /* JADX INFO: renamed from: Ik */
    private long f15864Ik = System.nanoTime();

    /* JADX INFO: renamed from: Il */
    private final Object f15865Il = new Object();

    public C3394nu(InterfaceC3395nv interfaceC3395nv, AbstractC3398ny abstractC3398ny) {
        this.f15856Ic = null;
        if (interfaceC3395nv == null || (abstractC3398ny == null && this.f15857Id == EnumC3405oe.SERVER)) {
            C16412h0.m82600a("parameters must not be null");
            throw null;
        }
        this.f15848HU = new LinkedBlockingQueue();
        this.f15849HV = new LinkedBlockingQueue();
        this.f15850HW = interfaceC3395nv;
        this.f15857Id = EnumC3405oe.CLIENT;
        if (abstractC3398ny != null) {
            this.f15856Ic = abstractC3398ny.mo14913jk();
        }
    }

    /* JADX INFO: renamed from: ad */
    private ByteBuffer m14841ad(int i10) {
        String str = i10 != 404 ? "500 Internal Server Error" : "404 WebSocket Upgrade Failure";
        return ByteBuffer.wrap(C3441pn.m15018cN("HTTP/1.1 " + str + "\r\nContent-Type: text/html\nServer: TooTallNate Java-WebSocket\r\nContent-Length: " + (str.length() + 48) + "\r\n\r\n<html><head></head><body><h1>" + str + "</h1></body></html>"));
    }

    /* JADX INFO: renamed from: c */
    private boolean m14843c(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        if (this.f15858Ie.capacity() == 0) {
            byteBuffer2 = byteBuffer;
        } else {
            if (this.f15858Ie.remaining() < byteBuffer.remaining()) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.f15858Ie.capacity() + byteBuffer.remaining());
                this.f15858Ie.flip();
                byteBufferAllocate.put(this.f15858Ie);
                this.f15858Ie = byteBufferAllocate;
            }
            this.f15858Ie.put(byteBuffer);
            this.f15858Ie.flip();
            byteBuffer2 = this.f15858Ie;
        }
        byteBuffer2.mark();
        try {
            try {
                EnumC3405oe enumC3405oe = this.f15857Id;
                if (enumC3405oe != EnumC3405oe.SERVER) {
                    if (enumC3405oe == EnumC3405oe.CLIENT) {
                        this.f15856Ic.m14902a(enumC3405oe);
                        InterfaceC3433pf interfaceC3433pfM14911j = this.f15856Ic.m14911j(byteBuffer2);
                        if (!(interfaceC3433pfM14911j instanceof InterfaceC3435ph)) {
                            this.f15847HJ.mo15026cP("Closing due to protocol error: wrong http function");
                            m14854d(1002, "wrong http function", false);
                            return false;
                        }
                        InterfaceC3435ph interfaceC3435ph = (InterfaceC3435ph) interfaceC3433pfM14911j;
                        if (this.f15856Ic.mo14897a(this.f15859If, interfaceC3435ph) == EnumC3402ob.MATCHED) {
                            try {
                                this.f15850HW.mo14836a(this, this.f15859If, interfaceC3435ph);
                                m14839a(interfaceC3435ph);
                                return true;
                            } catch (C3408oh e10) {
                                this.f15847HJ.mo15023a("Closing due to invalid data exception. Possible handshake rejection", e10);
                                m14854d(e10.m14951jy(), e10.getMessage(), false);
                                return false;
                            } catch (RuntimeException e11) {
                                this.f15847HJ.mo15025b("Closing since client was never connected", (Throwable) e11);
                                this.f15850HW.mo14870a(this, e11);
                                m14854d(-1, e11.getMessage(), false);
                                return false;
                            }
                        }
                        this.f15847HJ.mo15024b("Closing due to protocol error: draft {} refuses handshake", this.f15856Ic);
                        m14855e(1002, "draft " + this.f15856Ic + " refuses handshake");
                    }
                    return false;
                }
                AbstractC3398ny abstractC3398ny = this.f15856Ic;
                if (abstractC3398ny != null) {
                    InterfaceC3433pf interfaceC3433pfM14911j2 = abstractC3398ny.m14911j(byteBuffer2);
                    if (!(interfaceC3433pfM14911j2 instanceof InterfaceC3428pa)) {
                        this.f15847HJ.mo15026cP("Closing due to protocol error: wrong http function");
                        m14854d(1002, "wrong http function", false);
                        return false;
                    }
                    InterfaceC3428pa interfaceC3428pa = (InterfaceC3428pa) interfaceC3433pfM14911j2;
                    if (this.f15856Ic.mo14896a(interfaceC3428pa) == EnumC3402ob.MATCHED) {
                        m14839a(interfaceC3428pa);
                        return true;
                    }
                    this.f15847HJ.mo15026cP("Closing due to protocol error: the handshake did finally not match");
                    m14855e(1002, "the handshake did finally not match");
                    return false;
                }
                Iterator<AbstractC3398ny> it = this.f15855Ib.iterator();
                while (it.hasNext()) {
                    AbstractC3398ny abstractC3398nyMo14913jk = it.next().mo14913jk();
                    try {
                        abstractC3398nyMo14913jk.m14902a(this.f15857Id);
                        byteBuffer2.reset();
                        InterfaceC3433pf interfaceC3433pfM14911j3 = abstractC3398nyMo14913jk.m14911j(byteBuffer2);
                        if (!(interfaceC3433pfM14911j3 instanceof InterfaceC3428pa)) {
                            this.f15847HJ.mo15026cP("Closing due to wrong handshake");
                            m14838a(new C3408oh(1002, "wrong http function"));
                            return false;
                        }
                        InterfaceC3428pa interfaceC3428pa2 = (InterfaceC3428pa) interfaceC3433pfM14911j3;
                        if (abstractC3398nyMo14913jk.mo14896a(interfaceC3428pa2) == EnumC3402ob.MATCHED) {
                            this.f15863Ij = interfaceC3428pa2.mo14990jK();
                            try {
                                m14846m(abstractC3398nyMo14913jk.m14907c(abstractC3398nyMo14913jk.mo14898a(interfaceC3428pa2, this.f15850HW.mo14833a(this, abstractC3398nyMo14913jk, interfaceC3428pa2))));
                                this.f15856Ic = abstractC3398nyMo14913jk;
                                m14839a(interfaceC3428pa2);
                                return true;
                            } catch (C3408oh e12) {
                                this.f15847HJ.mo15023a("Closing due to wrong handshake. Possible handshake rejection", e12);
                                m14838a(e12);
                                return false;
                            } catch (RuntimeException e13) {
                                this.f15847HJ.mo15025b("Closing due to internal server error", (Throwable) e13);
                                this.f15850HW.mo14870a(this, e13);
                                m14840a(e13);
                                return false;
                            }
                        }
                    } catch (C3411ok unused) {
                    }
                }
                if (this.f15856Ic == null) {
                    this.f15847HJ.mo15026cP("Closing due to protocol error: no draft matches");
                    m14838a(new C3408oh(1002, "no draft matches"));
                }
                return false;
            } catch (C3407og e14) {
                if (this.f15858Ie.capacity() == 0) {
                    byteBuffer2.reset();
                    int iM14950jx = e14.m14950jx();
                    if (iM14950jx == 0) {
                        iM14950jx = byteBuffer2.capacity() + 16;
                    }
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(iM14950jx);
                    this.f15858Ie = byteBufferAllocate2;
                    byteBufferAllocate2.put(byteBuffer);
                } else {
                    ByteBuffer byteBuffer3 = this.f15858Ie;
                    byteBuffer3.position(byteBuffer3.limit());
                    ByteBuffer byteBuffer4 = this.f15858Ie;
                    byteBuffer4.limit(byteBuffer4.capacity());
                }
            }
        } catch (C3411ok e15) {
            this.f15847HJ.mo15023a("Closing due to invalid handshake", e15);
            m14850b(e15);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: d */
    private void m14844d(ByteBuffer byteBuffer) {
        String str;
        C3408oh c3408oh;
        InterfaceC3444pq interfaceC3444pq;
        C3408oh c3408oh2;
        try {
            for (InterfaceC3422ov interfaceC3422ov : this.f15856Ic.mo14910i(byteBuffer)) {
                this.f15847HJ.mo15024b("matched frame: {}", interfaceC3422ov);
                this.f15856Ic.mo14901a(this, interfaceC3422ov);
            }
        } catch (C3412ol e10) {
            int limit = e10.getLimit();
            c3408oh2 = e10;
            if (limit == Integer.MAX_VALUE) {
                str = "Closing due to invalid size of frame";
                interfaceC3444pq = this.f15847HJ;
                c3408oh = e10;
                interfaceC3444pq.mo15025b(str, (Throwable) c3408oh);
                this.f15850HW.mo14870a(this, c3408oh);
                c3408oh2 = c3408oh;
            }
            m14850b(c3408oh2);
        } catch (C3408oh e11) {
            str = "Closing due to invalid data in frame";
            interfaceC3444pq = this.f15847HJ;
            c3408oh = e11;
            interfaceC3444pq.mo15025b(str, (Throwable) c3408oh);
            this.f15850HW.mo14870a(this, c3408oh);
            c3408oh2 = c3408oh;
            m14850b(c3408oh2);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m14845f(ByteBuffer byteBuffer) {
        this.f15847HJ.mo15022a("write({}): {}", Integer.valueOf(byteBuffer.remaining()), byteBuffer.remaining() > 1000 ? "too big to display" : new String(byteBuffer.array()));
        this.f15848HU.add(byteBuffer);
        this.f15850HW.mo14873b(this);
    }

    /* JADX INFO: renamed from: m */
    private void m14846m(List<ByteBuffer> list) {
        synchronized (this.f15865Il) {
            try {
                Iterator<ByteBuffer> it = list.iterator();
                while (it.hasNext()) {
                    m14845f(it.next());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m14847a(InterfaceC3429pb interfaceC3429pb) {
        this.f15859If = this.f15856Ic.mo14904b(interfaceC3429pb);
        this.f15863Ij = interfaceC3429pb.mo14990jK();
        try {
            this.f15850HW.mo14835a((InterfaceC3392ns) this, this.f15859If);
            m14846m(this.f15856Ic.m14907c(this.f15859If));
        } catch (C3408oh unused) {
            throw new C3411ok("Handshake data rejected by client.");
        } catch (RuntimeException e10) {
            this.f15847HJ.mo15025b("Exception in startHandshake", (Throwable) e10);
            this.f15850HW.mo14870a(this, e10);
            throw new C3411ok("rejected because of " + e10);
        }
    }

    /* JADX INFO: renamed from: ae */
    public void m14848ae(int i10) {
        m14849b(i10, "", false);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0041 A[Catch: all -> 0x001f, oh -> 0x0033, TRY_LEAVE, TryCatch #1 {oh -> 0x0033, blocks: (B:19:0x002d, B:25:0x003b, B:27:0x0041, B:24:0x0036), top: B:44:0x002d, outer: #2 }] */
    /* JADX INFO: renamed from: b */
    public synchronized void m14849b(int i10, String str, boolean z10) {
        EnumC3404od enumC3404od = this.f15854Ia;
        EnumC3404od enumC3404od2 = EnumC3404od.CLOSING;
        if (enumC3404od == enumC3404od2 || this.f15854Ia == EnumC3404od.CLOSED) {
            return;
        }
        if (this.f15854Ia != EnumC3404od.OPEN) {
            if (i10 == -3) {
                m14854d(-3, str, true);
            } else if (i10 != 1002) {
                m14854d(-1, str, false);
            }
            this.f15854Ia = EnumC3404od.CLOSING;
            this.f15858Ie = null;
        }
        if (i10 == 1006) {
            this.f15854Ia = enumC3404od2;
            m14854d(i10, str, false);
            return;
        }
        if (this.f15856Ic.mo14912jj() != EnumC3401oa.NONE) {
            if (!z10) {
                try {
                    try {
                        this.f15850HW.mo14867a(this, i10, str);
                    } catch (RuntimeException e10) {
                        this.f15850HW.mo14870a(this, e10);
                    }
                    if (isOpen()) {
                        C3418or c3418or = new C3418or();
                        c3418or.m14962cG(str);
                        c3418or.setCode(i10);
                        c3418or.mo14963jC();
                        mo14831a(c3418or);
                    }
                } catch (C3408oh e11) {
                    this.f15847HJ.mo15025b("generated frame is invalid", (Throwable) e11);
                    this.f15850HW.mo14870a(this, e11);
                    m14854d(1006, "generated frame is invalid", false);
                }
            } else if (isOpen()) {
                C3418or c3418or2 = new C3418or();
                c3418or2.m14962cG(str);
                c3418or2.setCode(i10);
                c3418or2.mo14963jC();
                mo14831a(c3418or2);
            }
            this.f15854Ia = EnumC3404od.CLOSING;
            this.f15858Ie = null;
        }
        m14854d(i10, str, z10);
        this.f15854Ia = EnumC3404od.CLOSING;
        this.f15858Ie = null;
    }

    /* JADX INFO: renamed from: cB */
    public void m14853cB(String str) {
        if (str != null) {
            m14842b(this.f15856Ic.mo14909d(str, this.f15857Id == EnumC3405oe.CLIENT));
        } else {
            C16412h0.m82600a("Cannot send 'null' data to a WebSocketImpl.");
        }
    }

    /* JADX INFO: renamed from: e */
    public void m14857e(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            m14842b(this.f15856Ic.mo14900a(byteBuffer, this.f15857Id == EnumC3405oe.CLIENT));
        } else {
            C16412h0.m82600a("Cannot send 'null' data to a WebSocketImpl.");
        }
    }

    /* JADX INFO: renamed from: iZ */
    public void m14859iZ() {
        if (this.f15854Ia == EnumC3404od.NOT_YET_CONNECTED) {
            m14856e(-1, true);
            return;
        }
        if (this.f15853HZ) {
            m14852c(this.f15861Ih.intValue(), this.f15860Ig, this.f15862Ii.booleanValue());
        } else if (this.f15856Ic.mo14912jj() != EnumC3401oa.NONE && (this.f15856Ic.mo14912jj() != EnumC3401oa.ONEWAY || this.f15857Id == EnumC3405oe.SERVER)) {
            m14856e(1006, true);
        } else {
            m14856e(1000, true);
        }
    }

    public boolean isClosed() {
        return this.f15854Ia == EnumC3404od.CLOSED;
    }

    public boolean isOpen() {
        return this.f15854Ia == EnumC3404od.OPEN;
    }

    /* JADX INFO: renamed from: ja */
    public void m14860ja() {
        C3424ox c3424oxMo14832a = this.f15850HW.mo14832a(this);
        if (c3424oxMo14832a != null) {
            mo14831a(c3424oxMo14832a);
        } else {
            C3582i.m15514a("onPreparePing(WebSocket) returned null. PingFrame to sent can't be null.");
        }
    }

    /* JADX INFO: renamed from: jb */
    public boolean m14861jb() {
        return this.f15854Ia == EnumC3404od.CLOSING;
    }

    /* JADX INFO: renamed from: jc */
    public EnumC3404od m14862jc() {
        return this.f15854Ia;
    }

    /* JADX INFO: renamed from: jd */
    public long m14863jd() {
        return this.f15864Ik;
    }

    /* JADX INFO: renamed from: je */
    public void m14864je() {
        this.f15864Ik = System.nanoTime();
    }

    /* JADX INFO: renamed from: jf */
    public InterfaceC3395nv m14865jf() {
        return this.f15850HW;
    }

    /* JADX INFO: renamed from: t */
    public void m14866t(byte[] bArr) {
        m14857e(ByteBuffer.wrap(bArr));
    }

    public String toString() {
        return super.toString();
    }

    /* JADX INFO: renamed from: e */
    public void m14856e(int i10, boolean z10) {
        m14852c(i10, "", z10);
    }

    /* JADX INFO: renamed from: e */
    public void m14855e(int i10, String str) {
        m14849b(i10, str, false);
    }

    /* JADX INFO: renamed from: f */
    public void m14858f(int i10, String str) {
        m14852c(i10, str, false);
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m14854d(int i10, String str, boolean z10) {
        if (this.f15853HZ) {
            return;
        }
        this.f15861Ih = Integer.valueOf(i10);
        this.f15860Ig = str;
        this.f15862Ii = Boolean.valueOf(z10);
        this.f15853HZ = true;
        this.f15850HW.mo14873b(this);
        try {
            this.f15850HW.mo14874b(this, i10, str, z10);
        } catch (RuntimeException e10) {
            this.f15847HJ.mo15025b("Exception in onWebsocketClosing", (Throwable) e10);
            this.f15850HW.mo14870a(this, e10);
        }
        AbstractC3398ny abstractC3398ny = this.f15856Ic;
        if (abstractC3398ny != null) {
            abstractC3398ny.reset();
        }
        this.f15859If = null;
    }

    @Override // com.baidu.p055ar.InterfaceC3392ns
    /* JADX INFO: renamed from: a */
    public void mo14831a(InterfaceC3422ov interfaceC3422ov) {
        m14842b(Collections.singletonList(interfaceC3422ov));
    }

    /* JADX INFO: renamed from: a */
    private void m14838a(C3408oh c3408oh) {
        m14845f(m14841ad(404));
        m14854d(c3408oh.m14951jy(), c3408oh.getMessage(), false);
    }

    /* JADX INFO: renamed from: a */
    private void m14839a(InterfaceC3433pf interfaceC3433pf) {
        this.f15847HJ.mo15024b("open using draft: {}", this.f15856Ic);
        this.f15854Ia = EnumC3404od.OPEN;
        try {
            this.f15850HW.mo14869a(this, interfaceC3433pf);
        } catch (RuntimeException e10) {
            this.f15850HW.mo14870a(this, e10);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m14840a(RuntimeException runtimeException) {
        m14845f(m14841ad(500));
        m14854d(-1, runtimeException.getMessage(), false);
    }

    /* JADX INFO: renamed from: b */
    public void m14850b(C3408oh c3408oh) {
        m14849b(c3408oh.m14951jy(), c3408oh.getMessage(), false);
    }

    /* JADX INFO: renamed from: b */
    public void m14851b(ByteBuffer byteBuffer) {
        this.f15847HJ.mo15022a("process({}): ({})", Integer.valueOf(byteBuffer.remaining()), byteBuffer.remaining() > 1000 ? "too big to display" : new String(byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining()));
        if (this.f15854Ia != EnumC3404od.NOT_YET_CONNECTED) {
            if (this.f15854Ia != EnumC3404od.OPEN) {
                return;
            }
        } else {
            if (!m14843c(byteBuffer) || m14861jb() || isClosed()) {
                return;
            }
            if (!byteBuffer.hasRemaining()) {
                if (this.f15858Ie.hasRemaining()) {
                    m14844d(this.f15858Ie);
                    return;
                }
                return;
            }
        }
        m14844d(byteBuffer);
    }

    /* JADX INFO: renamed from: b */
    private void m14842b(Collection<InterfaceC3422ov> collection) {
        if (!isOpen()) {
            throw new C3414on();
        }
        if (collection == null) {
            C18246q0.m88765a();
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (InterfaceC3422ov interfaceC3422ov : collection) {
            this.f15847HJ.mo15024b("send frame: {}", interfaceC3422ov);
            arrayList.add(this.f15856Ic.mo14905b(interfaceC3422ov));
        }
        m14846m(arrayList);
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m14852c(int i10, String str, boolean z10) {
        try {
            if (this.f15854Ia == EnumC3404od.CLOSED) {
                return;
            }
            if (this.f15854Ia == EnumC3404od.OPEN && i10 == 1006) {
                this.f15854Ia = EnumC3404od.CLOSING;
            }
            SelectionKey selectionKey = this.f15851HX;
            if (selectionKey != null) {
                selectionKey.cancel();
            }
            ByteChannel byteChannel = this.f15852HY;
            if (byteChannel != null) {
                try {
                    byteChannel.close();
                } catch (IOException e10) {
                    if (e10.getMessage() == null || !e10.getMessage().equals("Broken pipe")) {
                        this.f15847HJ.mo15025b("Exception during channel.close()", (Throwable) e10);
                        this.f15850HW.mo14870a(this, e10);
                    } else {
                        this.f15847HJ.mo15023a("Caught IOException: Broken pipe during closeConnection()", e10);
                    }
                }
            }
            try {
                this.f15850HW.mo14868a(this, i10, str, z10);
            } catch (RuntimeException e11) {
                this.f15850HW.mo14870a(this, e11);
            }
            AbstractC3398ny abstractC3398ny = this.f15856Ic;
            if (abstractC3398ny != null) {
                abstractC3398ny.reset();
            }
            this.f15859If = null;
            this.f15854Ia = EnumC3404od.CLOSED;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
