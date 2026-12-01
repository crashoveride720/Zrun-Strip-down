package com.baidu.navisdk.module.cloudconfig.config;

import android.util.SparseArray;

/* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.config.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5037c {

    /* JADX INFO: renamed from: a */
    private SparseArray<a> f24059a = new SparseArray<>();

    public C5037c() {
        a aVar = new a();
        aVar.m23142a("");
        aVar.m23141a(1, "https://lbsnavi.cdn.bcebos.com/base/online/20211215101849/nsdk_ne_bottom_tip_battery_green.png");
        aVar.m23141a(2, "https://lbsnavi.cdn.bcebos.com/base/online/20211215102324/nsdk_ne_bottom_tip_battery_yellow.png");
        aVar.m23141a(3, "https://lbsnavi.cdn.bcebos.com/base/online/20211215101912/nsdk_ne_bottom_tip_battery_red.png");
        this.f24059a.put(0, aVar);
        a aVar2 = new a();
        aVar2.m23142a("https://lbsnavi.cdn.bcebos.com/base/online/20220317170359/ne_brand_icon_tesla_white.png");
        aVar2.m23141a(1, "https://lbsnavi.cdn.bcebos.com/base/online/20220329115959/ne_bottom_tip_tesla_green.png");
        aVar2.m23141a(2, "https://lbsnavi.cdn.bcebos.com/base/online/20220329120032/ne_bottom_tip_tesla_yellow.png");
        aVar2.m23141a(3, "https://lbsnavi.cdn.bcebos.com/base/online/20220329120017/ne_bottom_tip_tesla_red.png");
        this.f24059a.put(1, aVar2);
        a aVar3 = new a();
        aVar3.m23142a("https://lbsnavi.cdn.bcebos.com/base/online/20220317170439/ne_brand_icon_weilai_white.png");
        aVar3.m23141a(1, "https://lbsnavi.cdn.bcebos.com/base/online/20220329120059/ne_bottom_tip_weilai_green.png");
        aVar3.m23141a(2, "https://lbsnavi.cdn.bcebos.com/base/online/20220329120132/ne_bottom_tip_weilai_yellow.png");
        aVar3.m23141a(3, "https://lbsnavi.cdn.bcebos.com/base/online/20220329120115/ne_bottom_tip_weilai_red.png");
        this.f24059a.put(2, aVar3);
        a aVar4 = new a();
        aVar4.m23142a("https://lbsnavi.cdn.bcebos.com/base/online/20220317170439/ne_brand_icon_weilai_white.png");
        aVar4.m23141a(1, "https://lbsnavi.cdn.bcebos.com/base/online/20220329120145/ne_bottom_tip_xiaopeng_green.png");
        aVar4.m23141a(2, "https://lbsnavi.cdn.bcebos.com/base/online/20220329120207/ne_bottom_tip_xiaopeng_yellow.png");
        aVar4.m23141a(3, "https://lbsnavi.cdn.bcebos.com/base/online/20220329120156/ne_bottom_tip_xiaopeng_red.png");
        this.f24059a.put(3, aVar4);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized a m23138a(int i10) {
        a aVar;
        aVar = this.f24059a.get(i10);
        if (aVar == null) {
            aVar = new a();
            aVar.m23142a("");
            aVar.m23141a(1, "https://lbsnavi.cdn.bcebos.com/base/online/20211215101849/nsdk_ne_bottom_tip_battery_green.png");
            aVar.m23141a(2, "https://lbsnavi.cdn.bcebos.com/base/online/20211215102324/nsdk_ne_bottom_tip_battery_yellow.png");
            aVar.m23141a(3, "https://lbsnavi.cdn.bcebos.com/base/online/20211215101912/nsdk_ne_bottom_tip_battery_red.png");
        }
        return aVar;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.config.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final SparseArray<String> f24060a = new SparseArray<>();

        /* JADX INFO: renamed from: a */
        public final String m23140a(int i10) {
            String str = this.f24060a.get(i10);
            return (str == null || str.length() == 0) ? this.f24060a.get(0) : str;
        }

        /* JADX INFO: renamed from: a */
        public final void m23141a(int i10, String str) {
            str.getClass();
            this.f24060a.put(i10, str);
        }

        /* JADX INFO: renamed from: a */
        public final void m23142a(String str) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m23139a(SparseArray<a> sparseArray) {
        sparseArray.getClass();
        this.f24059a = sparseArray;
    }
}
