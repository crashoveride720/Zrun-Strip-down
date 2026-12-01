package com.baidu.platform.core.share;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.search.share.LocationShareURLOption;
import com.baidu.platform.base.AbstractC7566c;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.domain.InterfaceC7957b;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: renamed from: com.baidu.platform.core.share.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7944a extends AbstractC7566c {
    public C7944a(LocationShareURLOption locationShareURLOption) {
        m42629a(locationShareURLOption);
    }

    /* JADX INFO: renamed from: a */
    private void m42629a(LocationShareURLOption locationShareURLOption) {
        this.f36397d.m42675a("qt", "cs");
        Point pointLl2point = CoordUtil.ll2point(locationShareURLOption.mLocation);
        this.f36397d.m42675a("geo", pointLl2point.f36417x + "|" + pointLl2point.f36418y);
        this.f36397d.m42675a(C11807bt.f67031aO, locationShareURLOption.mName);
        this.f36397d.m42675a("cnt", locationShareURLOption.mSnippet);
        m40215b(false);
        m40213a(false);
    }

    @Override // com.baidu.platform.base.AbstractC7566c
    /* JADX INFO: renamed from: a */
    public String mo40212a(InterfaceC7957b interfaceC7957b) {
        return interfaceC7957b.mo42658h();
    }
}
