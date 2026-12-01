package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.mw */
/* JADX INFO: loaded from: classes.dex */
public class C3341mw extends C3325mg {

    /* JADX INFO: renamed from: FD */
    private InterfaceC3336mr f15753FD;

    public C3341mw(String str, int i10) {
        super(str, i10);
    }

    /* JADX INFO: renamed from: a */
    public void m14733a(C3344mz c3344mz) {
        this.f15718Fs = true;
        this.f15719Ft = c3344mz;
        InterfaceC3336mr interfaceC3336mr = this.f15753FD;
        if (interfaceC3336mr != null) {
            interfaceC3336mr.mo14729a(this);
        }
    }

    public void updateHeading(float f10, float f11) {
        this.f15720Fu = true;
        this.f15721Fv = f10;
        this.f15722Fw = f11;
        InterfaceC3336mr interfaceC3336mr = this.f15753FD;
        if (interfaceC3336mr != null) {
            interfaceC3336mr.mo14729a(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m14732a(InterfaceC3336mr interfaceC3336mr) {
        this.f15753FD = interfaceC3336mr;
    }
}
