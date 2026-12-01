package com.baidu.p055ar;

import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.ar.pd */
/* JADX INFO: loaded from: classes.dex */
public class C3431pd extends C3434pg implements InterfaceC3429pb {

    /* JADX INFO: renamed from: Ij */
    private String f15943Ij = "*";

    @Override // com.baidu.p055ar.InterfaceC3429pb
    /* JADX INFO: renamed from: cH */
    public void mo14991cH(String str) {
        if (str != null) {
            this.f15943Ij = str;
        } else {
            C16412h0.m82600a("http resource descriptor must not be null");
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3428pa
    /* JADX INFO: renamed from: jK */
    public String mo14990jK() {
        return this.f15943Ij;
    }
}
