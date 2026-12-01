package com.baidu.navisdk.module.cloudconfig.config;

import com.baidu.navisdk.model.datastruct.C4902h;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.config.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5036b {

    /* JADX INFO: renamed from: a */
    private LinkedHashMap<Integer, C4902h> f24058a = new LinkedHashMap<>();

    public C5036b() {
        C4902h c4902h = new C4902h(1, "优选", "优选", "", "");
        this.f24058a.put(Integer.valueOf(c4902h.m22359a()), c4902h);
        C4902h c4902h2 = new C4902h(2, "特斯拉超充", "超充", "https://lbsnavi.cdn.bcebos.com/base/online/20220317170359/ne_brand_icon_tesla_white.png", "https://lbsnavi.cdn.bcebos.com/base/online/20220330155501/ne_brand_icon_tesla.png");
        this.f24058a.put(Integer.valueOf(c4902h2.m22359a()), c4902h2);
        C4902h c4902h3 = new C4902h(4, "蔚来换电", "换电", "https://lbsnavi.cdn.bcebos.com/base/online/20220317170439/ne_brand_icon_weilai_white.png", "https://lbsnavi.cdn.bcebos.com/base/online/20220317170420/ne_brand_icon_weilai.png");
        this.f24058a.put(Integer.valueOf(c4902h3.m22359a()), c4902h3);
        C4902h c4902h4 = new C4902h(8, "小鹏超充", "超充", "https://lbsnavi.cdn.bcebos.com/base/online/20220317170535/ne_brand_icon_xiaopeng_white.png", "https://lbsnavi.cdn.bcebos.com/base/online/20220317170519/ne_brand_icon_xiaopeng.png");
        this.f24058a.put(Integer.valueOf(c4902h4.m22359a()), c4902h4);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C4902h m23136a(int i10) {
        return this.f24058a.get(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m23137a(LinkedHashMap<Integer, C4902h> linkedHashMap) {
        linkedHashMap.getClass();
        this.f24058a = linkedHashMap;
    }
}
