package com.baidu.p055ar;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.ar.ny */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3398ny {

    /* JADX INFO: renamed from: Id */
    protected EnumC3405oe f15884Id = null;

    /* JADX INFO: renamed from: IA */
    protected EnumC3403oc f15883IA = null;

    /* JADX INFO: renamed from: a */
    public static InterfaceC3430pc m14891a(ByteBuffer byteBuffer, EnumC3405oe enumC3405oe) throws C3411ok {
        String strM14895h;
        String strM14895h2 = m14895h(byteBuffer);
        if (strM14895h2 == null) {
            throw new C3407og(byteBuffer.capacity() + 128);
        }
        String[] strArrSplit = strM14895h2.split(" ", 3);
        if (strArrSplit.length != 3) {
            throw new C3411ok();
        }
        InterfaceC3430pc interfaceC3430pcM14893b = enumC3405oe == EnumC3405oe.CLIENT ? m14893b(strArrSplit, strM14895h2) : m14892a(strArrSplit, strM14895h2);
        while (true) {
            strM14895h = m14895h(byteBuffer);
            if (strM14895h == null || strM14895h.length() <= 0) {
                break;
            }
            String[] strArrSplit2 = strM14895h.split(SystemInfoUtil.COLON, 2);
            if (strArrSplit2.length != 2) {
                throw new C3411ok("not an http header");
            }
            if (interfaceC3430pcM14893b.mo14996cK(strArrSplit2[0])) {
                interfaceC3430pcM14893b.put(strArrSplit2[0], interfaceC3430pcM14893b.mo14995cJ(strArrSplit2[0]) + "; " + strArrSplit2[1].replaceFirst("^ +", ""));
            } else {
                interfaceC3430pcM14893b.put(strArrSplit2[0], strArrSplit2[1].replaceFirst("^ +", ""));
            }
        }
        if (strM14895h != null) {
            return interfaceC3430pcM14893b;
        }
        throw new C3407og();
    }

    /* JADX INFO: renamed from: b */
    private static InterfaceC3430pc m14893b(String[] strArr, String str) throws C3411ok {
        if (!"101".equals(strArr[1])) {
            throw new C3411ok(String.format("Invalid status code received: %s Status line: %s", strArr[1], str));
        }
        if (!"HTTP/1.1".equalsIgnoreCase(strArr[0])) {
            throw new C3411ok(String.format("Invalid status line received: %s Status line: %s", strArr[0], str));
        }
        C3432pe c3432pe = new C3432pe();
        c3432pe.mo14992a(Short.parseShort(strArr[1]));
        c3432pe.mo14993cI(strArr[2]);
        return c3432pe;
    }

    /* JADX INFO: renamed from: g */
    public static ByteBuffer m14894g(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        byte b10 = 48;
        while (byteBuffer.hasRemaining()) {
            byte b11 = byteBuffer.get();
            byteBufferAllocate.put(b11);
            if (b10 == 13 && b11 == 10) {
                byteBufferAllocate.limit(byteBufferAllocate.position() - 2);
                byteBufferAllocate.position(0);
                return byteBufferAllocate;
            }
            b10 = b11;
        }
        byteBuffer.position(byteBuffer.position() - byteBufferAllocate.position());
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static String m14895h(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferM14894g = m14894g(byteBuffer);
        if (byteBufferM14894g == null) {
            return null;
        }
        return C3441pn.m15015b(byteBufferM14894g.array(), 0, byteBufferM14894g.limit());
    }

    /* JADX INFO: renamed from: a */
    public abstract EnumC3402ob mo14896a(InterfaceC3428pa interfaceC3428pa);

    /* JADX INFO: renamed from: a */
    public abstract EnumC3402ob mo14897a(InterfaceC3428pa interfaceC3428pa, InterfaceC3435ph interfaceC3435ph);

    /* JADX INFO: renamed from: a */
    public abstract InterfaceC3430pc mo14898a(InterfaceC3428pa interfaceC3428pa, InterfaceC3436pi interfaceC3436pi);

    /* JADX INFO: renamed from: a */
    public abstract List<InterfaceC3422ov> mo14900a(ByteBuffer byteBuffer, boolean z10);

    /* JADX INFO: renamed from: a */
    public abstract void mo14901a(C3394nu c3394nu, InterfaceC3422ov interfaceC3422ov);

    /* JADX INFO: renamed from: af */
    public int m14903af(int i10) throws C3408oh {
        if (i10 >= 0) {
            return i10;
        }
        throw new C3408oh(1002, "Negative count");
    }

    /* JADX INFO: renamed from: b */
    public abstract InterfaceC3429pb mo14904b(InterfaceC3429pb interfaceC3429pb);

    /* JADX INFO: renamed from: b */
    public abstract ByteBuffer mo14905b(InterfaceC3422ov interfaceC3422ov);

    /* JADX INFO: renamed from: c */
    public List<ByteBuffer> m14907c(InterfaceC3433pf interfaceC3433pf) {
        return m14899a(interfaceC3433pf, true);
    }

    /* JADX INFO: renamed from: d */
    public int m14908d(InterfaceC3433pf interfaceC3433pf) {
        String strMo14995cJ = interfaceC3433pf.mo14995cJ("Sec-WebSocket-Version");
        if (strMo14995cJ.length() > 0) {
            try {
                return new Integer(strMo14995cJ.trim()).intValue();
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public abstract List<InterfaceC3422ov> mo14909d(String str, boolean z10);

    /* JADX INFO: renamed from: i */
    public abstract List<InterfaceC3422ov> mo14910i(ByteBuffer byteBuffer);

    /* JADX INFO: renamed from: j */
    public InterfaceC3433pf m14911j(ByteBuffer byteBuffer) {
        return m14891a(byteBuffer, this.f15884Id);
    }

    /* JADX INFO: renamed from: jj */
    public abstract EnumC3401oa mo14912jj();

    /* JADX INFO: renamed from: jk */
    public abstract AbstractC3398ny mo14913jk();

    public abstract void reset();

    public String toString() {
        return getClass().getSimpleName();
    }

    /* JADX INFO: renamed from: b */
    public boolean m14906b(InterfaceC3433pf interfaceC3433pf) {
        return interfaceC3433pf.mo14995cJ("Upgrade").equalsIgnoreCase("websocket") && interfaceC3433pf.mo14995cJ("Connection").toLowerCase(Locale.ENGLISH).contains("upgrade");
    }

    /* JADX INFO: renamed from: a */
    private static InterfaceC3430pc m14892a(String[] strArr, String str) throws C3411ok {
        if (!"GET".equalsIgnoreCase(strArr[0])) {
            throw new C3411ok(String.format("Invalid request method received: %s Status line: %s", strArr[0], str));
        }
        if (!"HTTP/1.1".equalsIgnoreCase(strArr[2])) {
            throw new C3411ok(String.format("Invalid status line received: %s Status line: %s", strArr[2], str));
        }
        C3431pd c3431pd = new C3431pd();
        c3431pd.mo14991cH(strArr[1]);
        return c3431pd;
    }

    /* JADX INFO: renamed from: a */
    public List<ByteBuffer> m14899a(InterfaceC3433pf interfaceC3433pf, boolean z10) {
        String strMo14994jL;
        StringBuilder sb2 = new StringBuilder(100);
        if (interfaceC3433pf instanceof InterfaceC3428pa) {
            sb2.append("GET ");
            sb2.append(((InterfaceC3428pa) interfaceC3433pf).mo14990jK());
            strMo14994jL = " HTTP/1.1";
        } else {
            if (!(interfaceC3433pf instanceof InterfaceC3435ph)) {
                C16412h0.m82600a("unknown role");
                return null;
            }
            sb2.append("HTTP/1.1 101 ");
            strMo14994jL = ((InterfaceC3435ph) interfaceC3433pf).mo14994jL();
        }
        sb2.append(strMo14994jL);
        sb2.append("\r\n");
        Iterator<String> itMo14997jM = interfaceC3433pf.mo14997jM();
        while (itMo14997jM.hasNext()) {
            String next = itMo14997jM.next();
            String strMo14995cJ = interfaceC3433pf.mo14995cJ(next);
            sb2.append(next);
            sb2.append(": ");
            sb2.append(strMo14995cJ);
            sb2.append("\r\n");
        }
        sb2.append("\r\n");
        byte[] bArrM15018cN = C3441pn.m15018cN(sb2.toString());
        byte[] bArrMo14998jN = z10 ? interfaceC3433pf.mo14998jN() : null;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((bArrMo14998jN == null ? 0 : bArrMo14998jN.length) + bArrM15018cN.length);
        byteBufferAllocate.put(bArrM15018cN);
        if (bArrMo14998jN != null) {
            byteBufferAllocate.put(bArrMo14998jN);
        }
        byteBufferAllocate.flip();
        return Collections.singletonList(byteBufferAllocate);
    }

    /* JADX INFO: renamed from: a */
    public void m14902a(EnumC3405oe enumC3405oe) {
        this.f15884Id = enumC3405oe;
    }
}
