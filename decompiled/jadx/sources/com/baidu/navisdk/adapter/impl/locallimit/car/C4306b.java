package com.baidu.navisdk.adapter.impl.locallimit.car;

import com.baidu.navisdk.adapter.impl.locallimit.AbstractC4307d;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.locallimit.car.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4306b extends AbstractC4307d {
    public C4306b() {
        super("NavCarLocalLimitModel");
    }

    @Override // com.baidu.navisdk.adapter.impl.locallimit.AbstractC4307d
    /* JADX INFO: renamed from: a */
    public void mo19057a(int i10, List<InterfaceC7339m> list) {
        if (i10 == 0 || i10 == 1) {
            list.add(new C7336j("vehicle_type", Integer.toString(1)));
        } else if (i10 == 2 || i10 == 3) {
            list.add(new C7336j("vehicle_type", Integer.toString(1)));
            list.add(new C7336j("car_type", "0"));
        }
    }
}
