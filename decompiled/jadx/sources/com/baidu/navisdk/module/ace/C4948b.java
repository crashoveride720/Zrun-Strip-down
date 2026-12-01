package com.baidu.navisdk.module.ace;

import android.os.Bundle;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.module.ace.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4948b {

    /* JADX INFO: renamed from: a */
    public List<C7505c> f23720a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public static List<C4948b> m22660a(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ACEAoiModel", "parseData(), bundle = " + bundle);
        }
        if (bundle == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Bundle[] bundleArr = (Bundle[]) bundle.getParcelableArray("area_array");
        if (bundleArr == null) {
            return null;
        }
        for (Bundle bundle2 : bundleArr) {
            C4948b c4948b = new C4948b();
            bundle2.getLong("id");
            Bundle[] bundleArr2 = (Bundle[]) bundle2.getParcelableArray("point_array");
            if (bundleArr2 != null) {
                for (Bundle bundle3 : bundleArr2) {
                    Bundle bundleM38260b = C7286r.m38260b(bundle3.getDouble("pointX"), bundle3.getDouble("pointY"));
                    c4948b.f23720a.add(new C7505c(bundleM38260b.getInt("MCx"), bundleM38260b.getInt("MCy")));
                }
                arrayList.add(c4948b);
            }
        }
        return arrayList;
    }
}
