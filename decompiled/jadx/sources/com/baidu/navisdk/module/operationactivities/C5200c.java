package com.baidu.navisdk.module.operationactivities;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.module.operationactivities.c */
/* JADX INFO: loaded from: classes2.dex */
class C5200c {

    /* JADX INFO: renamed from: b */
    public String f25340b;

    /* JADX INFO: renamed from: d */
    public String f25342d;

    /* JADX INFO: renamed from: e */
    public String f25343e;

    /* JADX INFO: renamed from: a */
    public int f25339a = -1;

    /* JADX INFO: renamed from: c */
    public int f25341c = -1;

    /* JADX INFO: renamed from: f */
    public boolean f25344f = false;

    /* JADX INFO: renamed from: a */
    public boolean m24610a() {
        return this.f25339a > -1 && !TextUtils.isEmpty(this.f25340b) && this.f25341c > -1;
    }

    public String toString() {
        return "OperationData{taskId=" + this.f25339a + ", token='" + this.f25340b + "', activityId=" + this.f25341c + ", src='" + this.f25342d + "', isPosting='" + this.f25344f + "', source='" + this.f25343e + "'}";
    }
}
