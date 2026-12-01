package com.google.android.gms.internal.ads;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class tr2 implements sh5 {
    /* JADX INFO: renamed from: a */
    public static tr2 m56326a() {
        return rr2.f55766a;
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object mo45900p() {
        List arrayList = new ArrayList();
        s30 s30Var = b40.f43449Fd;
        if (!((String) C19327a0.m93451c().m58502d(s30Var)).isEmpty()) {
            arrayList = Arrays.asList(((String) C19327a0.m93451c().m58502d(s30Var)).split(SystemInfoUtil.COMMA));
        }
        ai5.m46273b(arrayList);
        return arrayList;
    }
}
