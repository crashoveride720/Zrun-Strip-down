package com.umeng.commonsdk.statistics.idtracking;

import android.annotation.TargetApi;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* JADX INFO: renamed from: com.umeng.commonsdk.statistics.idtracking.j */
/* JADX INFO: loaded from: classes3.dex */
public class C11974j extends AbstractC11965a {

    /* JADX INFO: renamed from: a */
    private static final String f68320a = "serial";

    public C11974j() {
        super(f68320a);
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC11965a
    @TargetApi(9)
    /* JADX INFO: renamed from: f */
    public String mo65678f() {
        return DeviceConfig.getSerial();
    }
}
