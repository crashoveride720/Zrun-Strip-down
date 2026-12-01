package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.ot */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3420ot extends AbstractC3423ow {
    public AbstractC3420ot(EnumC3403oc enumC3403oc) {
        super(enumC3403oc);
    }

    @Override // com.baidu.p055ar.AbstractC3423ow
    /* JADX INFO: renamed from: jC */
    public void mo14963jC() throws C3410oj {
        if (!mo14967jF()) {
            throw new C3410oj("Control frame cant have fin==false set");
        }
        if (mo14968jG()) {
            throw new C3410oj("Control frame cant have rsv1==true set");
        }
        if (mo14969jH()) {
            throw new C3410oj("Control frame cant have rsv2==true set");
        }
        if (mo14970jI()) {
            throw new C3410oj("Control frame cant have rsv3==true set");
        }
    }
}
