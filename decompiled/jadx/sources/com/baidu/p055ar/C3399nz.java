package com.baidu.p055ar;

import com.jieli.jl_audio_decode.constant.ErrorCode;
import com.qix.library.command.CommandCode;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import okhttp3.internal.p524ws.WebSocketProtocol;
import p614rp.C18246q0;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.baidu.ar.nz */
/* JADX INFO: loaded from: classes.dex */
public class C3399nz extends AbstractC3398ny {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    /* JADX INFO: renamed from: HJ */
    private final InterfaceC3444pq f15885HJ;

    /* JADX INFO: renamed from: IB */
    private InterfaceC3416op f15886IB;

    /* JADX INFO: renamed from: IC */
    private List<InterfaceC3416op> f15887IC;

    /* JADX INFO: renamed from: ID */
    private InterfaceC3437pj f15888ID;

    /* JADX INFO: renamed from: IE */
    private List<InterfaceC3437pj> f15889IE;

    /* JADX INFO: renamed from: IF */
    private InterfaceC3422ov f15890IF;

    /* JADX INFO: renamed from: IG */
    private final List<ByteBuffer> f15891IG;

    /* JADX INFO: renamed from: IH */
    private ByteBuffer f15892IH;

    /* JADX INFO: renamed from: II */
    private final Random f15893II;

    /* JADX INFO: renamed from: IJ */
    private int f15894IJ;

    /* JADX INFO: renamed from: com.baidu.ar.nz$a */
    public class a {

        /* JADX INFO: renamed from: IK */
        private int f15895IK;

        /* JADX INFO: renamed from: IL */
        private int f15896IL;

        public a(int i10, int i11) {
            this.f15895IK = i10;
            this.f15896IL = i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: jv */
        public int m14947jv() {
            return this.f15895IK;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: jw */
        public int m14948jw() {
            return this.f15896IL;
        }
    }

    public C3399nz(List<InterfaceC3416op> list, List<InterfaceC3437pj> list2, int i10) {
        this.f15885HJ = C3445pr.m15028a((Class<?>) C3399nz.class);
        this.f15886IB = new C3415oo();
        this.f15893II = new Random();
        if (list == null || list2 == null || i10 < 1) {
            C18246q0.m88765a();
            throw null;
        }
        this.f15887IC = new ArrayList(list.size());
        this.f15889IE = new ArrayList(list2.size());
        this.f15891IG = new ArrayList();
        Iterator<InterfaceC3416op> it = list.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            if (it.next().getClass().equals(C3415oo.class)) {
                z10 = true;
            }
        }
        this.f15887IC.addAll(list);
        if (!z10) {
            List<InterfaceC3416op> list3 = this.f15887IC;
            list3.add(list3.size(), this.f15886IB);
        }
        this.f15889IE.addAll(list2);
        this.f15894IJ = i10;
    }

    /* JADX INFO: renamed from: ag */
    private byte m14919ag(int i10) {
        if (i10 == 1) {
            return CommandCode.COMMAND_SET_NOTIFY;
        }
        if (i10 == 2) {
            return CommandCode.COMMAND_SET_REAL_SYNCH;
        }
        return i10 == 3 ? (byte) 16 : (byte) 0;
    }

    /* JADX INFO: renamed from: ak */
    private byte m14920ak(boolean z10) {
        return z10 ? (byte) -128 : (byte) 0;
    }

    /* JADX INFO: renamed from: c */
    private ByteBuffer m14923c(InterfaceC3422ov interfaceC3422ov) {
        int iM14920ak;
        ByteBuffer byteBufferMo14964jE = interfaceC3422ov.mo14964jE();
        int i10 = 0;
        boolean z10 = this.f15884Id == EnumC3405oe.CLIENT;
        int iM14936l = m14936l(byteBufferMo14964jE);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((iM14936l > 1 ? iM14936l + 1 : iM14936l) + 1 + (z10 ? 4 : 0) + byteBufferMo14964jE.remaining());
        byte bM14914a = (byte) (m14914a(interfaceC3422ov.mo14971jJ()) | ((byte) (interfaceC3422ov.mo14967jF() ? ErrorCode.ERR_OUTPUT_EXCEPTION : 0)));
        if (interfaceC3422ov.mo14968jG()) {
            bM14914a = (byte) (bM14914a | m14919ag(1));
        }
        if (interfaceC3422ov.mo14969jH()) {
            bM14914a = (byte) (bM14914a | m14919ag(2));
        }
        if (interfaceC3422ov.mo14970jI()) {
            bM14914a = (byte) (m14919ag(3) | bM14914a);
        }
        byteBufferAllocate.put(bM14914a);
        byte[] bArrM14922b = m14922b(byteBufferMo14964jE.remaining(), iM14936l);
        if (iM14936l == 1) {
            byteBufferAllocate.put((byte) (bArrM14922b[0] | m14920ak(z10)));
        } else {
            if (iM14936l == 2) {
                iM14920ak = m14920ak(z10) | 126;
            } else {
                if (iM14936l != 8) {
                    C18248r0.m88772a("Size representation not supported/specified");
                    return null;
                }
                iM14920ak = m14920ak(z10) | 127;
            }
            byteBufferAllocate.put((byte) iM14920ak);
            byteBufferAllocate.put(bArrM14922b);
        }
        if (z10) {
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
            byteBufferAllocate2.putInt(this.f15893II.nextInt());
            byteBufferAllocate.put(byteBufferAllocate2.array());
            while (byteBufferMo14964jE.hasRemaining()) {
                byteBufferAllocate.put((byte) (byteBufferMo14964jE.get() ^ byteBufferAllocate2.get(i10 % 4)));
                i10++;
            }
        } else {
            byteBufferAllocate.put(byteBufferMo14964jE);
            byteBufferMo14964jE.flip();
        }
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    /* JADX INFO: renamed from: cC */
    private EnumC3402ob m14925cC(String str) {
        for (InterfaceC3437pj interfaceC3437pj : this.f15889IE) {
            if (interfaceC3437pj.mo14999cL(str)) {
                this.f15888ID = interfaceC3437pj;
                this.f15885HJ.mo15024b("acceptHandshake - Matching protocol found: {}", interfaceC3437pj);
                return EnumC3402ob.MATCHED;
            }
        }
        return EnumC3402ob.NOT_MATCHED;
    }

    /* JADX INFO: renamed from: cD */
    private String m14926cD(String str) {
        try {
            return C3439pl.m15012u(MessageDigest.getInstance("SHA1").digest((str.trim() + WebSocketProtocol.ACCEPT_MAGIC).getBytes()));
        } catch (NoSuchAlgorithmException e10) {
            C3007c0.m13286a(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private void m14927d(C3394nu c3394nu, InterfaceC3422ov interfaceC3422ov) throws C3408oh {
        if (this.f15890IF == null) {
            this.f15885HJ.mo15026cP("Protocol error: Previous continuous frame sequence not completed.");
            throw new C3408oh(1002, "Continuous frame sequence was not started.");
        }
        m14937m(interfaceC3422ov.mo14964jE());
        m14932js();
        EnumC3403oc enumC3403ocMo14971jJ = this.f15890IF.mo14971jJ();
        EnumC3403oc enumC3403oc = EnumC3403oc.TEXT;
        InterfaceC3422ov interfaceC3422ov2 = this.f15890IF;
        try {
            if (enumC3403ocMo14971jJ != enumC3403oc) {
                if (interfaceC3422ov2.mo14971jJ() == EnumC3403oc.BINARY) {
                    ((AbstractC3423ow) this.f15890IF).mo14966n(m14933jt());
                    ((AbstractC3423ow) this.f15890IF).mo14963jC();
                    c3394nu.m14865jf().mo14872a(c3394nu, this.f15890IF.mo14964jE());
                }
                this.f15890IF = null;
                m14931jr();
            }
            ((AbstractC3423ow) interfaceC3422ov2).mo14966n(m14933jt());
            ((AbstractC3423ow) this.f15890IF).mo14963jC();
            c3394nu.m14865jf().mo14871a(c3394nu, C3441pn.m15019o(this.f15890IF.mo14964jE()));
        } catch (RuntimeException e10) {
            m14918a(c3394nu, e10);
        }
        this.f15890IF = null;
        m14931jr();
    }

    /* JADX INFO: renamed from: e */
    private void m14929e(C3394nu c3394nu, InterfaceC3422ov interfaceC3422ov) {
        int iM14965jy;
        String message;
        if (interfaceC3422ov instanceof C3418or) {
            C3418or c3418or = (C3418or) interfaceC3422ov;
            iM14965jy = c3418or.m14965jy();
            message = c3418or.getMessage();
        } else {
            iM14965jy = 1005;
            message = "";
        }
        if (c3394nu.m14862jc() == EnumC3404od.CLOSING) {
            c3394nu.m14852c(iM14965jy, message, true);
        } else if (mo14912jj() == EnumC3401oa.TWOWAY) {
            c3394nu.m14849b(iM14965jy, message, true);
        } else {
            c3394nu.m14854d(iM14965jy, message, false);
        }
    }

    /* JADX INFO: renamed from: jq */
    private String m14930jq() {
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat.format(calendar.getTime());
    }

    /* JADX INFO: renamed from: jr */
    private void m14931jr() {
        synchronized (this.f15891IG) {
            this.f15891IG.clear();
        }
    }

    /* JADX INFO: renamed from: js */
    private void m14932js() throws C3412ol {
        long jM14934ju = m14934ju();
        if (jM14934ju <= this.f15894IJ) {
            return;
        }
        m14931jr();
        this.f15885HJ.mo15022a("Payload limit reached. Allowed: {} Current: {}", Integer.valueOf(this.f15894IJ), Long.valueOf(jM14934ju));
        throw new C3412ol(this.f15894IJ);
    }

    /* JADX INFO: renamed from: jt */
    private ByteBuffer m14933jt() {
        ByteBuffer byteBufferAllocate;
        synchronized (this.f15891IG) {
            try {
                Iterator<ByteBuffer> it = this.f15891IG.iterator();
                long jLimit = 0;
                while (it.hasNext()) {
                    jLimit += (long) it.next().limit();
                }
                m14932js();
                byteBufferAllocate = ByteBuffer.allocate((int) jLimit);
                Iterator<ByteBuffer> it2 = this.f15891IG.iterator();
                while (it2.hasNext()) {
                    byteBufferAllocate.put(it2.next());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    /* JADX INFO: renamed from: ju */
    private long m14934ju() {
        long jLimit;
        synchronized (this.f15891IG) {
            try {
                Iterator<ByteBuffer> it = this.f15891IG.iterator();
                jLimit = 0;
                while (it.hasNext()) {
                    jLimit += (long) it.next().limit();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return jLimit;
    }

    /* JADX INFO: renamed from: k */
    private InterfaceC3422ov m14935k(ByteBuffer byteBuffer) throws C3406of, C3410oj, C3412ol {
        C3399nz c3399nz;
        ByteBuffer byteBuffer2;
        int iM14948jw;
        if (byteBuffer == null) {
            C18246q0.m88765a();
            return null;
        }
        int iRemaining = byteBuffer.remaining();
        m14938o(iRemaining, 2);
        byte b10 = byteBuffer.get();
        boolean z10 = (b10 >> 8) != 0;
        boolean z11 = (b10 & CommandCode.COMMAND_SET_NOTIFY) != 0;
        boolean z12 = (b10 & CommandCode.COMMAND_SET_REAL_SYNCH) != 0;
        boolean z13 = (b10 & 16) != 0;
        byte b11 = byteBuffer.get();
        boolean z14 = (b11 & (-128)) != 0;
        int iM14947jv = (byte) (b11 & 127);
        EnumC3403oc enumC3403ocM14916a = m14916a((byte) (b10 & 15));
        if (iM14947jv < 0 || iM14947jv > 125) {
            c3399nz = this;
            byteBuffer2 = byteBuffer;
            a aVarM14915a = c3399nz.m14915a(byteBuffer2, enumC3403ocM14916a, iM14947jv, iRemaining, 2);
            iM14947jv = aVarM14915a.m14947jv();
            iM14948jw = aVarM14915a.m14948jw();
        } else {
            byteBuffer2 = byteBuffer;
            iM14948jw = 2;
            c3399nz = this;
        }
        m14939o(iM14947jv);
        m14938o(iRemaining, iM14948jw + (z14 ? 4 : 0) + iM14947jv);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(m14903af(iM14947jv));
        if (z14) {
            byte[] bArr = new byte[4];
            byteBuffer2.get(bArr);
            for (int i10 = 0; i10 < iM14947jv; i10++) {
                byteBufferAllocate.put((byte) (byteBuffer2.get() ^ bArr[i10 % 4]));
            }
        } else {
            byteBufferAllocate.put(byteBuffer2.array(), byteBuffer2.position(), byteBufferAllocate.limit());
            byteBuffer2.position(byteBuffer2.position() + byteBufferAllocate.limit());
        }
        AbstractC3423ow abstractC3423owM14972b = AbstractC3423ow.m14972b(enumC3403ocM14916a);
        abstractC3423owM14972b.m14973al(z10);
        abstractC3423owM14972b.m14974am(z11);
        abstractC3423owM14972b.m14975an(z12);
        abstractC3423owM14972b.m14976ao(z13);
        byteBufferAllocate.flip();
        abstractC3423owM14972b.mo14966n(byteBufferAllocate);
        m14940jl().mo14956g(abstractC3423owM14972b);
        m14940jl().mo14954e(abstractC3423owM14972b);
        if (c3399nz.f15885HJ.isTraceEnabled()) {
            c3399nz.f15885HJ.mo15022a("afterDecoding({}): {}", Integer.valueOf(abstractC3423owM14972b.mo14964jE().remaining()), abstractC3423owM14972b.mo14964jE().remaining() > 1000 ? "too big to display" : new String(abstractC3423owM14972b.mo14964jE().array()));
        }
        abstractC3423owM14972b.mo14963jC();
        return abstractC3423owM14972b;
    }

    /* JADX INFO: renamed from: l */
    private int m14936l(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() <= 125) {
            return 1;
        }
        return byteBuffer.remaining() <= 65535 ? 2 : 8;
    }

    /* JADX INFO: renamed from: m */
    private void m14937m(ByteBuffer byteBuffer) {
        synchronized (this.f15891IG) {
            this.f15891IG.add(byteBuffer);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m14939o(long j10) throws C3412ol {
        if (j10 > 2147483647L) {
            this.f15885HJ.mo15026cP("Limit exedeed: Payloadsize is to big...");
            throw new C3412ol("Payloadsize is to big...");
        }
        int i10 = this.f15894IJ;
        if (j10 > i10) {
            this.f15885HJ.mo15022a("Payload limit reached. Allowed: {} Current: {}", Integer.valueOf(i10), Long.valueOf(j10));
            throw new C3412ol("Payload limit reached.", this.f15894IJ);
        }
        if (j10 >= 0) {
            return;
        }
        this.f15885HJ.mo15026cP("Limit underflow: Payloadsize is to little...");
        throw new C3412ol("Payloadsize is to little...");
    }

    @Override // com.baidu.p055ar.AbstractC3398ny
    /* JADX INFO: renamed from: a */
    public EnumC3402ob mo14897a(InterfaceC3428pa interfaceC3428pa, InterfaceC3435ph interfaceC3435ph) {
        InterfaceC3444pq interfaceC3444pq;
        String str;
        if (!m14906b(interfaceC3435ph)) {
            interfaceC3444pq = this.f15885HJ;
            str = "acceptHandshakeAsClient - Missing/wrong upgrade or connection in handshake.";
        } else if (interfaceC3428pa.mo14996cK("Sec-WebSocket-Key") && interfaceC3435ph.mo14996cK("Sec-WebSocket-Accept")) {
            if (m14926cD(interfaceC3428pa.mo14995cJ("Sec-WebSocket-Key")).equals(interfaceC3435ph.mo14995cJ("Sec-WebSocket-Accept"))) {
                EnumC3402ob enumC3402ob = EnumC3402ob.NOT_MATCHED;
                String strMo14995cJ = interfaceC3435ph.mo14995cJ("Sec-WebSocket-Extensions");
                for (InterfaceC3416op interfaceC3416op : this.f15887IC) {
                    if (interfaceC3416op.mo14953cF(strMo14995cJ)) {
                        this.f15886IB = interfaceC3416op;
                        enumC3402ob = EnumC3402ob.MATCHED;
                        this.f15885HJ.mo15024b("acceptHandshakeAsClient - Matching extension found: {}", interfaceC3416op);
                        break;
                    }
                }
                EnumC3402ob enumC3402obM14925cC = m14925cC(interfaceC3435ph.mo14995cJ("Sec-WebSocket-Protocol"));
                EnumC3402ob enumC3402ob2 = EnumC3402ob.MATCHED;
                if (enumC3402obM14925cC == enumC3402ob2 && enumC3402ob == enumC3402ob2) {
                    return enumC3402ob2;
                }
                interfaceC3444pq = this.f15885HJ;
                str = "acceptHandshakeAsClient - No matching extension or protocol found.";
            } else {
                interfaceC3444pq = this.f15885HJ;
                str = "acceptHandshakeAsClient - Wrong key for Sec-WebSocket-Key.";
            }
        } else {
            interfaceC3444pq = this.f15885HJ;
            str = "acceptHandshakeAsClient - Missing Sec-WebSocket-Key or Sec-WebSocket-Accept";
        }
        interfaceC3444pq.mo15026cP(str);
        return EnumC3402ob.NOT_MATCHED;
    }

    @Override // com.baidu.p055ar.AbstractC3398ny
    /* JADX INFO: renamed from: b */
    public InterfaceC3429pb mo14904b(InterfaceC3429pb interfaceC3429pb) {
        interfaceC3429pb.put("Upgrade", "websocket");
        interfaceC3429pb.put("Connection", "Upgrade");
        byte[] bArr = new byte[16];
        this.f15893II.nextBytes(bArr);
        interfaceC3429pb.put("Sec-WebSocket-Key", C3439pl.m15012u(bArr));
        interfaceC3429pb.put("Sec-WebSocket-Version", "13");
        StringBuilder sb2 = new StringBuilder();
        for (InterfaceC3416op interfaceC3416op : this.f15887IC) {
            if (interfaceC3416op.mo14959jz() != null && interfaceC3416op.mo14959jz().length() != 0) {
                if (sb2.length() > 0) {
                    sb2.append(", ");
                }
                sb2.append(interfaceC3416op.mo14959jz());
            }
        }
        if (sb2.length() != 0) {
            interfaceC3429pb.put("Sec-WebSocket-Extensions", sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder();
        for (InterfaceC3437pj interfaceC3437pj : this.f15889IE) {
            if (interfaceC3437pj.mo15000jO().length() != 0) {
                if (sb3.length() > 0) {
                    sb3.append(", ");
                }
                sb3.append(interfaceC3437pj.mo15000jO());
            }
        }
        if (sb3.length() != 0) {
            interfaceC3429pb.put("Sec-WebSocket-Protocol", sb3.toString());
        }
        return interfaceC3429pb;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C3399nz c3399nz = (C3399nz) obj;
            if (this.f15894IJ != c3399nz.m14943jo()) {
                return false;
            }
            InterfaceC3416op interfaceC3416op = this.f15886IB;
            if (interfaceC3416op == null ? c3399nz.m14940jl() != null : !interfaceC3416op.equals(c3399nz.m14940jl())) {
                return false;
            }
            InterfaceC3437pj interfaceC3437pj = this.f15888ID;
            InterfaceC3437pj interfaceC3437pjM14942jn = c3399nz.m14942jn();
            if (interfaceC3437pj != null) {
                return interfaceC3437pj.equals(interfaceC3437pjM14942jn);
            }
            if (interfaceC3437pjM14942jn == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        InterfaceC3416op interfaceC3416op = this.f15886IB;
        int iHashCode = (interfaceC3416op != null ? interfaceC3416op.hashCode() : 0) * 31;
        InterfaceC3437pj interfaceC3437pj = this.f15888ID;
        int iHashCode2 = (iHashCode + (interfaceC3437pj != null ? interfaceC3437pj.hashCode() : 0)) * 31;
        int i10 = this.f15894IJ;
        return iHashCode2 + (i10 ^ (i10 >>> 32));
    }

    @Override // com.baidu.p055ar.AbstractC3398ny
    /* JADX INFO: renamed from: i */
    public List<InterfaceC3422ov> mo14910i(ByteBuffer byteBuffer) {
        LinkedList linkedList;
        while (true) {
            linkedList = new LinkedList();
            if (this.f15892IH == null) {
                break;
            }
            try {
                byteBuffer.mark();
                int iRemaining = byteBuffer.remaining();
                int iRemaining2 = this.f15892IH.remaining();
                ByteBuffer byteBuffer2 = this.f15892IH;
                if (iRemaining2 <= iRemaining) {
                    byteBuffer2.put(byteBuffer.array(), byteBuffer.position(), iRemaining2);
                    byteBuffer.position(byteBuffer.position() + iRemaining2);
                    linkedList.add(m14935k((ByteBuffer) this.f15892IH.duplicate().position(0)));
                    this.f15892IH = null;
                    break;
                }
                byteBuffer2.put(byteBuffer.array(), byteBuffer.position(), iRemaining);
                byteBuffer.position(byteBuffer.position() + iRemaining);
                return Collections.EMPTY_LIST;
            } catch (C3406of e10) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(m14903af(e10.m14949jx()));
                this.f15892IH.rewind();
                byteBufferAllocate.put(this.f15892IH);
                this.f15892IH = byteBufferAllocate;
            }
        }
        while (byteBuffer.hasRemaining()) {
            byteBuffer.mark();
            try {
                linkedList.add(m14935k(byteBuffer));
            } catch (C3406of e11) {
                byteBuffer.reset();
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(m14903af(e11.m14949jx()));
                this.f15892IH = byteBufferAllocate2;
                byteBufferAllocate2.put(byteBuffer);
            }
        }
        return linkedList;
    }

    @Override // com.baidu.p055ar.AbstractC3398ny
    /* JADX INFO: renamed from: jj */
    public EnumC3401oa mo14912jj() {
        return EnumC3401oa.TWOWAY;
    }

    @Override // com.baidu.p055ar.AbstractC3398ny
    /* JADX INFO: renamed from: jk */
    public AbstractC3398ny mo14913jk() {
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC3416op> it = m14941jm().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().mo14958jB());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<InterfaceC3437pj> it2 = m14944jp().iterator();
        while (it2.hasNext()) {
            arrayList2.add(it2.next().mo15001jP());
        }
        return new C3399nz(arrayList, arrayList2, this.f15894IJ);
    }

    /* JADX INFO: renamed from: jl */
    public InterfaceC3416op m14940jl() {
        return this.f15886IB;
    }

    /* JADX INFO: renamed from: jm */
    public List<InterfaceC3416op> m14941jm() {
        return this.f15887IC;
    }

    /* JADX INFO: renamed from: jn */
    public InterfaceC3437pj m14942jn() {
        return this.f15888ID;
    }

    /* JADX INFO: renamed from: jo */
    public int m14943jo() {
        return this.f15894IJ;
    }

    /* JADX INFO: renamed from: jp */
    public List<InterfaceC3437pj> m14944jp() {
        return this.f15889IE;
    }

    @Override // com.baidu.p055ar.AbstractC3398ny
    public void reset() {
        this.f15892IH = null;
        InterfaceC3416op interfaceC3416op = this.f15886IB;
        if (interfaceC3416op != null) {
            interfaceC3416op.reset();
        }
        this.f15886IB = new C3415oo();
        this.f15888ID = null;
    }

    @Override // com.baidu.p055ar.AbstractC3398ny
    public String toString() {
        String string = super.toString();
        if (m14940jl() != null) {
            string = string + " extension: " + m14940jl().toString();
        }
        if (m14942jn() != null) {
            string = string + " protocol: " + m14942jn().toString();
        }
        return string + " max frame size: " + this.f15894IJ;
    }

    /* JADX INFO: renamed from: o */
    private void m14938o(int i10, int i11) throws C3406of {
        if (i10 >= i11) {
            return;
        }
        this.f15885HJ.mo15026cP("Incomplete frame: maxpacketsize < realpacketsize");
        throw new C3406of(i11);
    }

    public C3399nz(List<InterfaceC3416op> list) {
        this(list, Collections.singletonList(new C3438pk("")));
    }

    public C3399nz(List<InterfaceC3416op> list, List<InterfaceC3437pj> list2) {
        this(list, list2, Integer.MAX_VALUE);
    }

    public C3399nz() {
        this(Collections.EMPTY_LIST);
    }

    /* JADX INFO: renamed from: a */
    private a m14915a(ByteBuffer byteBuffer, EnumC3403oc enumC3403oc, int i10, int i11, int i12) throws C3406of, C3410oj, C3412ol {
        int i13;
        int iIntValue;
        if (enumC3403oc == EnumC3403oc.PING || enumC3403oc == EnumC3403oc.PONG || enumC3403oc == EnumC3403oc.CLOSING) {
            this.f15885HJ.mo15026cP("Invalid frame: more than 125 octets");
            throw new C3410oj("more than 125 octets");
        }
        if (i10 == 126) {
            i13 = i12 + 2;
            m14938o(i11, i13);
            iIntValue = new BigInteger(new byte[]{0, byteBuffer.get(), byteBuffer.get()}).intValue();
        } else {
            i13 = i12 + 8;
            m14938o(i11, i13);
            byte[] bArr = new byte[8];
            for (int i14 = 0; i14 < 8; i14++) {
                bArr[i14] = byteBuffer.get();
            }
            long jLongValue = new BigInteger(bArr).longValue();
            m14939o(jLongValue);
            iIntValue = (int) jLongValue;
        }
        return new a(iIntValue, i13);
    }

    @Override // com.baidu.p055ar.AbstractC3398ny
    /* JADX INFO: renamed from: a */
    public EnumC3402ob mo14896a(InterfaceC3428pa interfaceC3428pa) {
        InterfaceC3444pq interfaceC3444pq;
        String str;
        if (m14908d(interfaceC3428pa) != 13) {
            interfaceC3444pq = this.f15885HJ;
            str = "acceptHandshakeAsServer - Wrong websocket version.";
        } else {
            EnumC3402ob enumC3402ob = EnumC3402ob.NOT_MATCHED;
            String strMo14995cJ = interfaceC3428pa.mo14995cJ("Sec-WebSocket-Extensions");
            for (InterfaceC3416op interfaceC3416op : this.f15887IC) {
                if (interfaceC3416op.mo14952cE(strMo14995cJ)) {
                    this.f15886IB = interfaceC3416op;
                    enumC3402ob = EnumC3402ob.MATCHED;
                    this.f15885HJ.mo15024b("acceptHandshakeAsServer - Matching extension found: {}", interfaceC3416op);
                    break;
                }
            }
            EnumC3402ob enumC3402obM14925cC = m14925cC(interfaceC3428pa.mo14995cJ("Sec-WebSocket-Protocol"));
            EnumC3402ob enumC3402ob2 = EnumC3402ob.MATCHED;
            if (enumC3402obM14925cC == enumC3402ob2 && enumC3402ob == enumC3402ob2) {
                return enumC3402ob2;
            }
            interfaceC3444pq = this.f15885HJ;
            str = "acceptHandshakeAsServer - No matching extension or protocol found.";
        }
        interfaceC3444pq.mo15026cP(str);
        return EnumC3402ob.NOT_MATCHED;
    }

    /* JADX INFO: renamed from: a */
    private byte m14914a(EnumC3403oc enumC3403oc) {
        if (enumC3403oc == EnumC3403oc.CONTINUOUS) {
            return (byte) 0;
        }
        if (enumC3403oc == EnumC3403oc.TEXT) {
            return (byte) 1;
        }
        if (enumC3403oc == EnumC3403oc.BINARY) {
            return (byte) 2;
        }
        if (enumC3403oc == EnumC3403oc.CLOSING) {
            return (byte) 8;
        }
        if (enumC3403oc == EnumC3403oc.PING) {
            return (byte) 9;
        }
        if (enumC3403oc == EnumC3403oc.PONG) {
            return (byte) 10;
        }
        throw new IllegalArgumentException("Don't know how to handle " + enumC3403oc.toString());
    }

    /* JADX INFO: renamed from: a */
    private EnumC3403oc m14916a(byte b10) throws C3410oj {
        if (b10 == 0) {
            return EnumC3403oc.CONTINUOUS;
        }
        if (b10 == 1) {
            return EnumC3403oc.TEXT;
        }
        if (b10 == 2) {
            return EnumC3403oc.BINARY;
        }
        switch (b10) {
            case 8:
                return EnumC3403oc.CLOSING;
            case 9:
                return EnumC3403oc.PING;
            case 10:
                return EnumC3403oc.PONG;
            default:
                throw new C3410oj("Unknown opcode " + ((int) b10));
        }
    }

    @Override // com.baidu.p055ar.AbstractC3398ny
    /* JADX INFO: renamed from: d */
    public List<InterfaceC3422ov> mo14909d(String str, boolean z10) {
        C3426oz c3426oz = new C3426oz();
        c3426oz.mo14966n(ByteBuffer.wrap(C3441pn.m15017cM(str)));
        c3426oz.m14977ap(z10);
        try {
            c3426oz.mo14963jC();
            return Collections.singletonList(c3426oz);
        } catch (C3408oh e10) {
            throw new C3413om(e10);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m14928d(InterfaceC3422ov interfaceC3422ov) throws C3408oh {
        if (this.f15890IF != null) {
            this.f15885HJ.mo15026cP("Protocol error: Previous continuous frame sequence not completed.");
            throw new C3408oh(1002, "Previous continuous frame sequence not completed.");
        }
        this.f15890IF = interfaceC3422ov;
        m14937m(interfaceC3422ov.mo14964jE());
        m14932js();
    }

    @Override // com.baidu.p055ar.AbstractC3398ny
    /* JADX INFO: renamed from: a */
    public InterfaceC3430pc mo14898a(InterfaceC3428pa interfaceC3428pa, InterfaceC3436pi interfaceC3436pi) throws C3411ok {
        interfaceC3436pi.put("Upgrade", "websocket");
        interfaceC3436pi.put("Connection", interfaceC3428pa.mo14995cJ("Connection"));
        String strMo14995cJ = interfaceC3428pa.mo14995cJ("Sec-WebSocket-Key");
        if (strMo14995cJ == null) {
            throw new C3411ok("missing Sec-WebSocket-Key");
        }
        interfaceC3436pi.put("Sec-WebSocket-Accept", m14926cD(strMo14995cJ));
        if (m14940jl().mo14957jA().length() != 0) {
            interfaceC3436pi.put("Sec-WebSocket-Extensions", m14940jl().mo14957jA());
        }
        if (m14942jn() != null && m14942jn().mo15000jO().length() != 0) {
            interfaceC3436pi.put("Sec-WebSocket-Protocol", m14942jn().mo15000jO());
        }
        interfaceC3436pi.mo14993cI("Web Socket Protocol Handshake");
        interfaceC3436pi.put("Server", "TooTallNate Java-WebSocket");
        interfaceC3436pi.put("Date", m14930jq());
        return interfaceC3436pi;
    }

    @Override // com.baidu.p055ar.AbstractC3398ny
    /* JADX INFO: renamed from: a */
    public List<InterfaceC3422ov> mo14900a(ByteBuffer byteBuffer, boolean z10) {
        C3417oq c3417oq = new C3417oq();
        c3417oq.mo14966n(byteBuffer);
        c3417oq.m14977ap(z10);
        try {
            c3417oq.mo14963jC();
            return Collections.singletonList(c3417oq);
        } catch (C3408oh e10) {
            throw new C3413om(e10);
        }
    }

    @Override // com.baidu.p055ar.AbstractC3398ny
    /* JADX INFO: renamed from: a */
    public void mo14901a(C3394nu c3394nu, InterfaceC3422ov interfaceC3422ov) throws C3408oh {
        EnumC3403oc enumC3403ocMo14971jJ = interfaceC3422ov.mo14971jJ();
        if (enumC3403ocMo14971jJ == EnumC3403oc.CLOSING) {
            m14929e(c3394nu, interfaceC3422ov);
            return;
        }
        if (enumC3403ocMo14971jJ == EnumC3403oc.PING) {
            c3394nu.m14865jf().mo14834a(c3394nu, interfaceC3422ov);
            return;
        }
        if (enumC3403ocMo14971jJ == EnumC3403oc.PONG) {
            c3394nu.m14864je();
            c3394nu.m14865jf().mo14837b(c3394nu, interfaceC3422ov);
            return;
        }
        if (!interfaceC3422ov.mo14967jF() || enumC3403ocMo14971jJ == EnumC3403oc.CONTINUOUS) {
            m14917a(c3394nu, interfaceC3422ov, enumC3403ocMo14971jJ);
            return;
        }
        if (this.f15890IF != null) {
            this.f15885HJ.mo15027cQ("Protocol error: Continuous frame sequence not completed.");
            throw new C3408oh(1002, "Continuous frame sequence not completed.");
        }
        if (enumC3403ocMo14971jJ == EnumC3403oc.TEXT) {
            m14924c(c3394nu, interfaceC3422ov);
        } else if (enumC3403ocMo14971jJ == EnumC3403oc.BINARY) {
            m14921b(c3394nu, interfaceC3422ov);
        } else {
            this.f15885HJ.mo15027cQ("non control or continious frame expected");
            throw new C3408oh(1002, "non control or continious frame expected");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m14917a(C3394nu c3394nu, InterfaceC3422ov interfaceC3422ov, EnumC3403oc enumC3403oc) throws C3408oh {
        EnumC3403oc enumC3403oc2 = EnumC3403oc.CONTINUOUS;
        if (enumC3403oc != enumC3403oc2) {
            m14928d(interfaceC3422ov);
        } else if (interfaceC3422ov.mo14967jF()) {
            m14927d(c3394nu, interfaceC3422ov);
        } else if (this.f15890IF == null) {
            this.f15885HJ.mo15027cQ("Protocol error: Continuous frame sequence was not started.");
            throw new C3408oh(1002, "Continuous frame sequence was not started.");
        }
        if (enumC3403oc == EnumC3403oc.TEXT && !C3441pn.m15020p(interfaceC3422ov.mo14964jE())) {
            this.f15885HJ.mo15027cQ("Protocol error: Payload is not UTF8");
            throw new C3408oh(1007);
        }
        if (enumC3403oc != enumC3403oc2 || this.f15890IF == null) {
            return;
        }
        m14937m(interfaceC3422ov.mo14964jE());
    }

    /* JADX INFO: renamed from: a */
    private void m14918a(C3394nu c3394nu, RuntimeException runtimeException) {
        this.f15885HJ.mo15025b("Runtime exception during onWebsocketMessage", (Throwable) runtimeException);
        c3394nu.m14865jf().mo14870a(c3394nu, runtimeException);
    }

    @Override // com.baidu.p055ar.AbstractC3398ny
    /* JADX INFO: renamed from: b */
    public ByteBuffer mo14905b(InterfaceC3422ov interfaceC3422ov) {
        m14940jl().mo14955f(interfaceC3422ov);
        if (this.f15885HJ.isTraceEnabled()) {
            this.f15885HJ.mo15022a("afterEnconding({}): {}", Integer.valueOf(interfaceC3422ov.mo14964jE().remaining()), interfaceC3422ov.mo14964jE().remaining() > 1000 ? "too big to display" : new String(interfaceC3422ov.mo14964jE().array()));
        }
        return m14923c(interfaceC3422ov);
    }

    /* JADX INFO: renamed from: b */
    private void m14921b(C3394nu c3394nu, InterfaceC3422ov interfaceC3422ov) {
        try {
            c3394nu.m14865jf().mo14872a(c3394nu, interfaceC3422ov.mo14964jE());
        } catch (RuntimeException e10) {
            m14918a(c3394nu, e10);
        }
    }

    /* JADX INFO: renamed from: b */
    private byte[] m14922b(long j10, int i10) {
        byte[] bArr = new byte[i10];
        int i11 = (i10 * 8) - 8;
        for (int i12 = 0; i12 < i10; i12++) {
            bArr[i12] = (byte) (j10 >>> (i11 - (i12 * 8)));
        }
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    private void m14924c(C3394nu c3394nu, InterfaceC3422ov interfaceC3422ov) {
        try {
            c3394nu.m14865jf().mo14871a(c3394nu, C3441pn.m15019o(interfaceC3422ov.mo14964jE()));
        } catch (RuntimeException e10) {
            m14918a(c3394nu, e10);
        }
    }
}
