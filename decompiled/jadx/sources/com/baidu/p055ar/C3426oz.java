package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.oz */
/* JADX INFO: loaded from: classes.dex */
public class C3426oz extends AbstractC3421ou {
    public C3426oz() {
        super(EnumC3403oc.TEXT);
    }

    @Override // com.baidu.p055ar.AbstractC3421ou, com.baidu.p055ar.AbstractC3423ow
    /* JADX INFO: renamed from: jC */
    public void mo14963jC() throws C3408oh {
        super.mo14963jC();
        if (!C3441pn.m15020p(mo14964jE())) {
            throw new C3408oh(1007, "Received text is no valid utf8 string!");
        }
    }
}
