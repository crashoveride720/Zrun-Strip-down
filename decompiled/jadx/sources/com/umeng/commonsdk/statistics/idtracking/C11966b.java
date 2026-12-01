package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* JADX INFO: renamed from: com.umeng.commonsdk.statistics.idtracking.b */
/* JADX INFO: loaded from: classes3.dex */
public class C11966b extends AbstractC11965a {

    /* JADX INFO: renamed from: a */
    private static final String f68289a = "android_id";

    /* JADX INFO: renamed from: b */
    private Context f68290b;

    public C11966b(Context context) {
        super(f68289a);
        this.f68290b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC11965a
    /* JADX INFO: renamed from: f */
    public String mo65678f() {
        return DeviceConfig.getAndroidId(this.f68290b);
    }
}
