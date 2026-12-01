package com.baidu.p055ar;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.baidu.ar.or */
/* JADX INFO: loaded from: classes.dex */
public class C3418or extends AbstractC3420ot {

    /* JADX INFO: renamed from: Jm */
    private String f15926Jm;
    private int code;

    public C3418or() {
        super(EnumC3403oc.CLOSING);
        m14962cG("");
        setCode(1000);
    }

    /* JADX INFO: renamed from: b */
    private void m14960b(ByteBuffer byteBuffer, int i10) {
        try {
            try {
                byteBuffer.position(byteBuffer.position() + 2);
                this.f15926Jm = C3441pn.m15019o(byteBuffer);
                byteBuffer.position(i10);
            } catch (IllegalArgumentException unused) {
                throw new C3408oh(1007);
            }
        } catch (Throwable th2) {
            byteBuffer.position(i10);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: jD */
    private void m14961jD() {
        byte[] bArrM15017cM = C3441pn.m15017cM(this.f15926Jm);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(this.code);
        byteBufferAllocate.position(2);
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bArrM15017cM.length + 2);
        byteBufferAllocate2.put(byteBufferAllocate);
        byteBufferAllocate2.put(bArrM15017cM);
        byteBufferAllocate2.rewind();
        super.mo14966n(byteBufferAllocate2);
    }

    /* JADX INFO: renamed from: cG */
    public void m14962cG(String str) {
        if (str == null) {
            str = "";
        }
        this.f15926Jm = str;
        m14961jD();
    }

    @Override // com.baidu.p055ar.AbstractC3423ow
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        C3418or c3418or = (C3418or) obj;
        if (this.code != c3418or.code) {
            return false;
        }
        String str = this.f15926Jm;
        String str2 = c3418or.f15926Jm;
        if (str != null) {
            return str.equals(str2);
        }
        return str2 == null;
    }

    public String getMessage() {
        return this.f15926Jm;
    }

    @Override // com.baidu.p055ar.AbstractC3423ow
    public int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + this.code) * 31;
        String str = this.f15926Jm;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // com.baidu.p055ar.AbstractC3420ot, com.baidu.p055ar.AbstractC3423ow
    /* JADX INFO: renamed from: jC */
    public void mo14963jC() throws C3408oh {
        super.mo14963jC();
        if (this.code == 1007 && this.f15926Jm.isEmpty()) {
            throw new C3408oh(1007, "Received text is no valid utf8 string!");
        }
        if (this.code == 1005 && this.f15926Jm.length() > 0) {
            throw new C3408oh(1002, "A close frame must have a closecode if it has a reason");
        }
        int i10 = this.code;
        if (i10 > 1015 && i10 < 3000) {
            throw new C3408oh(1002, "Trying to send an illegal close code!");
        }
        if (i10 == 1006 || i10 == 1015 || i10 == 1005 || i10 > 4999 || i10 < 1000 || i10 == 1004) {
            throw new C3410oj("closecode must not be sent over the wire: " + this.code);
        }
    }

    @Override // com.baidu.p055ar.AbstractC3423ow, com.baidu.p055ar.InterfaceC3422ov
    /* JADX INFO: renamed from: jE */
    public ByteBuffer mo14964jE() {
        return this.code == 1005 ? C3440pm.m15014jR() : super.mo14964jE();
    }

    /* JADX INFO: renamed from: jy */
    public int m14965jy() {
        return this.code;
    }

    @Override // com.baidu.p055ar.AbstractC3423ow
    /* JADX INFO: renamed from: n */
    public void mo14966n(ByteBuffer byteBuffer) {
        this.code = 1005;
        this.f15926Jm = "";
        byteBuffer.mark();
        if (byteBuffer.remaining() == 0) {
            this.code = 1000;
            return;
        }
        if (byteBuffer.remaining() == 1) {
            this.code = 1002;
            return;
        }
        if (byteBuffer.remaining() >= 2) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.position(2);
            byteBufferAllocate.putShort(byteBuffer.getShort());
            byteBufferAllocate.position(0);
            this.code = byteBufferAllocate.getInt();
        }
        byteBuffer.reset();
        try {
            m14960b(byteBuffer, byteBuffer.position());
        } catch (C3408oh unused) {
            this.code = 1007;
            this.f15926Jm = null;
        }
    }

    public void setCode(int i10) {
        this.code = i10;
        if (i10 == 1015) {
            this.code = 1005;
            this.f15926Jm = "";
        }
        m14961jD();
    }

    @Override // com.baidu.p055ar.AbstractC3423ow
    public String toString() {
        return super.toString() + "code: " + this.code;
    }
}
