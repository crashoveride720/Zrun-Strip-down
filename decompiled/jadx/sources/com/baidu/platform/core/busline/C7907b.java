package com.baidu.platform.core.busline;

import android.text.TextUtils;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.search.base.LanguageType;
import com.baidu.mapapi.search.busline.BusLineSearchOption;
import com.baidu.platform.base.AbstractC7566c;
import com.baidu.platform.domain.InterfaceC7957b;
import com.baidu.platform.util.C7959a;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: renamed from: com.baidu.platform.core.busline.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7907b extends AbstractC7566c {
    public C7907b(BusLineSearchOption busLineSearchOption) {
        m42527a(busLineSearchOption);
    }

    /* JADX INFO: renamed from: a */
    private void m42527a(BusLineSearchOption busLineSearchOption) {
        this.f36397d.m42675a("uid", busLineSearchOption.mUid);
        if (!TextUtils.isEmpty(busLineSearchOption.mStartUid)) {
            this.f36397d.m42675a("suid", busLineSearchOption.mStartUid);
        }
        if (!TextUtils.isEmpty(busLineSearchOption.mEndUid)) {
            this.f36397d.m42675a("euid", busLineSearchOption.mEndUid);
        }
        if (busLineSearchOption.mLanguageType == LanguageType.LanguageTypeEnglish) {
            this.f36397d.m42675a(C11807bt.f67003N, "en");
        }
        CoordType coordType = SDKInitializer.getCoordType();
        CoordType coordType2 = CoordType.GCJ02;
        C7959a c7959a = this.f36397d;
        if (coordType == coordType2) {
            c7959a.m42675a("ret_coordtype", "gcj02ll");
        } else {
            c7959a.m42675a("ret_coordtype", "bd09ll");
        }
    }

    @Override // com.baidu.platform.base.AbstractC7566c
    /* JADX INFO: renamed from: a */
    public String mo40212a(InterfaceC7957b interfaceC7957b) {
        return interfaceC7957b.mo42656f();
    }
}
