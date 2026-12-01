package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.oo */
/* JADX INFO: loaded from: classes.dex */
public class C3415oo implements InterfaceC3416op {
    @Override // com.baidu.p055ar.InterfaceC3416op
    /* JADX INFO: renamed from: cE */
    public boolean mo14952cE(String str) {
        return true;
    }

    @Override // com.baidu.p055ar.InterfaceC3416op
    /* JADX INFO: renamed from: cF */
    public boolean mo14953cF(String str) {
        return true;
    }

    @Override // com.baidu.p055ar.InterfaceC3416op
    /* JADX INFO: renamed from: e */
    public void mo14954e(InterfaceC3422ov interfaceC3422ov) {
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return obj != null && getClass() == obj.getClass();
        }
        return true;
    }

    @Override // com.baidu.p055ar.InterfaceC3416op
    /* JADX INFO: renamed from: f */
    public void mo14955f(InterfaceC3422ov interfaceC3422ov) {
    }

    @Override // com.baidu.p055ar.InterfaceC3416op
    /* JADX INFO: renamed from: g */
    public void mo14956g(InterfaceC3422ov interfaceC3422ov) throws C3410oj {
        if (interfaceC3422ov.mo14968jG() || interfaceC3422ov.mo14969jH() || interfaceC3422ov.mo14970jI()) {
            throw new C3410oj("bad rsv RSV1: " + interfaceC3422ov.mo14968jG() + " RSV2: " + interfaceC3422ov.mo14969jH() + " RSV3: " + interfaceC3422ov.mo14970jI());
        }
    }

    public int hashCode() {
        return getClass().hashCode();
    }

    @Override // com.baidu.p055ar.InterfaceC3416op
    /* JADX INFO: renamed from: jA */
    public String mo14957jA() {
        return "";
    }

    @Override // com.baidu.p055ar.InterfaceC3416op
    /* JADX INFO: renamed from: jB */
    public InterfaceC3416op mo14958jB() {
        return new C3415oo();
    }

    @Override // com.baidu.p055ar.InterfaceC3416op
    /* JADX INFO: renamed from: jz */
    public String mo14959jz() {
        return "";
    }

    @Override // com.baidu.p055ar.InterfaceC3416op
    public void reset() {
    }

    @Override // com.baidu.p055ar.InterfaceC3416op
    public String toString() {
        return getClass().getSimpleName();
    }
}
