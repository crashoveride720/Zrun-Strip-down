package com.baidu.navisdk.pronavi.logic.driving;

import androidx.lifecycle.AbstractC1062w0;
import androidx.lifecycle.AbstractC1063x;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.driving.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5763c extends AbstractC1062w0 {

    /* JADX INFO: renamed from: a */
    private C4750d<C5761a> f27698a = new C4750d<>();

    public C5763c() {
        this.f27698a.setValue(new C5761a());
    }

    /* JADX INFO: renamed from: a */
    public void m28099a(C5761a c5761a) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDrivingDistanceTimeVi", "updateData: " + c5761a);
        }
        this.f27698a.setValue(c5761a);
    }

    /* JADX INFO: renamed from: a */
    public AbstractC1063x<C5761a> m28098a() {
        return this.f27698a;
    }
}
