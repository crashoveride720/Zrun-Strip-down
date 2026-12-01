package com.baidu.navisdk.pronavi.newenergy.p151ui.bucket.component;

import com.baidu.navisdk.pronavi.newenergy.p151ui.bucket.config.C5904a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.RGRightBucketComponent;
import com.baidu.navisdk.pronavi.p154ui.bucket.factory.C6004b;

/* JADX INFO: loaded from: classes2.dex */
public class RGNewEnergyRightBuckComponent extends RGRightBucketComponent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGNewEnergyRightBuckComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.RGBaseBucketComponent
    /* JADX INFO: renamed from: M */
    public void mo28715M() {
        if (this.f28219t == null) {
            C c10 = this.f22320i;
            c10.getClass();
            this.f28219t = new C5904a((C5978b) c10);
        }
        if (this.f28218s == null) {
            this.f28218s = new C6004b();
        }
    }
}
