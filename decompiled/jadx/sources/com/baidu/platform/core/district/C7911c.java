package com.baidu.platform.core.district;

import com.baidu.nplatform.comapi.MapItem;
import com.baidu.platform.base.AbstractC7566c;
import com.baidu.platform.domain.InterfaceC7957b;
import com.iflytek.sparkchain.utils.DataUtil;

/* JADX INFO: renamed from: com.baidu.platform.core.district.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7911c extends AbstractC7566c {
    public C7911c(String str) {
        m42532b(str);
    }

    /* JADX INFO: renamed from: b */
    private void m42532b(String str) {
        this.f36397d.m42675a("qt", MapItem.KEY_EXT);
        this.f36397d.m42675a("num", "1000");
        this.f36397d.m42675a("l", "10");
        this.f36397d.m42675a("ie", DataUtil.UTF8);
        this.f36397d.m42675a("oue", "1");
        this.f36397d.m42675a("res", "api");
        this.f36397d.m42675a("fromproduct", "android_map_sdk");
        this.f36397d.m42675a("uid", str);
    }

    @Override // com.baidu.platform.base.AbstractC7566c
    /* JADX INFO: renamed from: a */
    public String mo40212a(InterfaceC7957b interfaceC7957b) {
        return interfaceC7957b.mo42666p();
    }
}
