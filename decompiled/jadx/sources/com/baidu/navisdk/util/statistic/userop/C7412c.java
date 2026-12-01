package com.baidu.navisdk.util.statistic.userop;

import android.os.Bundle;
import com.baidu.navisdk.module.statistics.InterfaceC5338b;
import com.baidu.navisdk.util.statistic.datacheck.C7391a;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.userop.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7412c implements InterfaceC5338b {

    /* JADX INFO: renamed from: a */
    private Bundle f35566a;

    public C7412c(Map<String, String> map) {
        this.f35566a = null;
        this.f35566a = new Bundle();
        for (String str : map.keySet()) {
            this.f35566a.putString(str, map.get(str));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m39095a() {
        C7391a.m38971a().m38972a(this);
    }
}
