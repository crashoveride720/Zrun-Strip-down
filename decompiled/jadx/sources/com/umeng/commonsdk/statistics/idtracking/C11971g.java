package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* JADX INFO: renamed from: com.umeng.commonsdk.statistics.idtracking.g */
/* JADX INFO: loaded from: classes3.dex */
public class C11971g extends AbstractC11965a {

    /* JADX INFO: renamed from: a */
    private static final String f68311a = "imei";

    /* JADX INFO: renamed from: b */
    private Context f68312b;

    public C11971g(Context context) {
        super(f68311a);
        this.f68312b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC11965a
    /* JADX INFO: renamed from: f */
    public String mo65678f() {
        return DeviceConfig.getImeiNew(this.f68312b);
    }
}
