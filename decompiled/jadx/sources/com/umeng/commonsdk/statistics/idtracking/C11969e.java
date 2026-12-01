package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* JADX INFO: renamed from: com.umeng.commonsdk.statistics.idtracking.e */
/* JADX INFO: loaded from: classes3.dex */
public class C11969e extends AbstractC11965a {

    /* JADX INFO: renamed from: a */
    private static final String f68297a = "idmd5";

    /* JADX INFO: renamed from: b */
    private Context f68298b;

    public C11969e(Context context) {
        super("idmd5");
        this.f68298b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC11965a
    /* JADX INFO: renamed from: f */
    public String mo65678f() {
        return DeviceConfig.getDeviceIdUmengMD5(this.f68298b);
    }
}
