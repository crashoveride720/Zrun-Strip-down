package com.baidu.p055ar;

import java.nio.ByteBuffer;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.ar.ow */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3423ow implements InterfaceC3422ov {

    /* JADX INFO: renamed from: Jo */
    private EnumC3403oc f15928Jo;

    /* JADX INFO: renamed from: Jp */
    private ByteBuffer f15929Jp = C3440pm.m15014jR();

    /* JADX INFO: renamed from: Jn */
    private boolean f15927Jn = true;

    /* JADX INFO: renamed from: Jq */
    private boolean f15930Jq = false;

    /* JADX INFO: renamed from: Jr */
    private boolean f15931Jr = false;

    /* JADX INFO: renamed from: Js */
    private boolean f15932Js = false;

    /* JADX INFO: renamed from: Jt */
    private boolean f15933Jt = false;

    /* JADX INFO: renamed from: com.baidu.ar.ow$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: Ju */
        static final /* synthetic */ int[] f15934Ju;

        static {
            int[] iArr = new int[EnumC3403oc.values().length];
            f15934Ju = iArr;
            try {
                iArr[EnumC3403oc.PING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15934Ju[EnumC3403oc.PONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15934Ju[EnumC3403oc.TEXT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15934Ju[EnumC3403oc.BINARY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15934Ju[EnumC3403oc.CLOSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15934Ju[EnumC3403oc.CONTINUOUS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public AbstractC3423ow(EnumC3403oc enumC3403oc) {
        this.f15928Jo = enumC3403oc;
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC3423ow m14972b(EnumC3403oc enumC3403oc) {
        if (enumC3403oc == null) {
            C16412h0.m82600a("Supplied opcode cannot be null");
            return null;
        }
        switch (AnonymousClass1.f15934Ju[enumC3403oc.ordinal()]) {
            case 1:
                return new C3424ox();
            case 2:
                return new C3425oy();
            case 3:
                return new C3426oz();
            case 4:
                return new C3417oq();
            case 5:
                return new C3418or();
            case 6:
                return new C3419os();
            default:
                C16412h0.m82600a("Supplied opcode is invalid");
                return null;
        }
    }

    /* JADX INFO: renamed from: al */
    public void m14973al(boolean z10) {
        this.f15927Jn = z10;
    }

    /* JADX INFO: renamed from: am */
    public void m14974am(boolean z10) {
        this.f15931Jr = z10;
    }

    /* JADX INFO: renamed from: an */
    public void m14975an(boolean z10) {
        this.f15932Js = z10;
    }

    /* JADX INFO: renamed from: ao */
    public void m14976ao(boolean z10) {
        this.f15933Jt = z10;
    }

    /* JADX INFO: renamed from: ap */
    public void m14977ap(boolean z10) {
        this.f15930Jq = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AbstractC3423ow abstractC3423ow = (AbstractC3423ow) obj;
            if (this.f15927Jn != abstractC3423ow.f15927Jn || this.f15930Jq != abstractC3423ow.f15930Jq || this.f15931Jr != abstractC3423ow.f15931Jr || this.f15932Js != abstractC3423ow.f15932Js || this.f15933Jt != abstractC3423ow.f15933Jt || this.f15928Jo != abstractC3423ow.f15928Jo) {
                return false;
            }
            ByteBuffer byteBuffer = this.f15929Jp;
            ByteBuffer byteBuffer2 = abstractC3423ow.f15929Jp;
            if (byteBuffer != null) {
                return byteBuffer.equals(byteBuffer2);
            }
            if (byteBuffer2 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f15927Jn ? 1 : 0) * 31) + this.f15928Jo.hashCode()) * 31;
        ByteBuffer byteBuffer = this.f15929Jp;
        return ((((((((iHashCode + (byteBuffer != null ? byteBuffer.hashCode() : 0)) * 31) + (this.f15930Jq ? 1 : 0)) * 31) + (this.f15931Jr ? 1 : 0)) * 31) + (this.f15932Js ? 1 : 0)) * 31) + (this.f15933Jt ? 1 : 0);
    }

    /* JADX INFO: renamed from: jC */
    public abstract void mo14963jC();

    @Override // com.baidu.p055ar.InterfaceC3422ov
    /* JADX INFO: renamed from: jE */
    public ByteBuffer mo14964jE() {
        return this.f15929Jp;
    }

    @Override // com.baidu.p055ar.InterfaceC3422ov
    /* JADX INFO: renamed from: jF */
    public boolean mo14967jF() {
        return this.f15927Jn;
    }

    @Override // com.baidu.p055ar.InterfaceC3422ov
    /* JADX INFO: renamed from: jG */
    public boolean mo14968jG() {
        return this.f15931Jr;
    }

    @Override // com.baidu.p055ar.InterfaceC3422ov
    /* JADX INFO: renamed from: jH */
    public boolean mo14969jH() {
        return this.f15932Js;
    }

    @Override // com.baidu.p055ar.InterfaceC3422ov
    /* JADX INFO: renamed from: jI */
    public boolean mo14970jI() {
        return this.f15933Jt;
    }

    @Override // com.baidu.p055ar.InterfaceC3422ov
    /* JADX INFO: renamed from: jJ */
    public EnumC3403oc mo14971jJ() {
        return this.f15928Jo;
    }

    /* JADX INFO: renamed from: n */
    public void mo14966n(ByteBuffer byteBuffer) {
        this.f15929Jp = byteBuffer;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Framedata{ optcode:");
        sb2.append(mo14971jJ());
        sb2.append(", fin:");
        sb2.append(mo14967jF());
        sb2.append(", rsv1:");
        sb2.append(mo14968jG());
        sb2.append(", rsv2:");
        sb2.append(mo14969jH());
        sb2.append(", rsv3:");
        sb2.append(mo14970jI());
        sb2.append(", payloadlength:[pos:");
        sb2.append(this.f15929Jp.position());
        sb2.append(", len:");
        sb2.append(this.f15929Jp.remaining());
        sb2.append("], payload:");
        sb2.append(this.f15929Jp.remaining() > 1000 ? "(too big to display)" : new String(this.f15929Jp.array()));
        sb2.append('}');
        return sb2.toString();
    }
}
