package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* JADX INFO: renamed from: com.umeng.commonsdk.statistics.idtracking.d */
/* JADX INFO: loaded from: classes3.dex */
public class C11968d extends AbstractC11965a {

    /* JADX INFO: renamed from: a */
    private static final String f68295a = "idfa";

    /* JADX INFO: renamed from: b */
    private Context f68296b;

    public C11968d(Context context) {
        super(f68295a);
        this.f68296b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC11965a
    /* JADX INFO: renamed from: f */
    public String mo65678f() {
        return DeviceConfig.getIdfa(this.f68296b);
    }
}
