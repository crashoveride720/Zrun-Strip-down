package com.umeng.analytics.filter;

import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;

/* JADX INFO: renamed from: com.umeng.analytics.filter.b */
/* JADX INFO: loaded from: classes3.dex */
public class C11755b extends EventList {

    /* JADX INFO: renamed from: a */
    private C11757d f66761a;

    /* JADX INFO: renamed from: b */
    private Object f66762b;

    public C11755b(String str, String str2) {
        super(str, str2);
        this.f66762b = new Object();
    }

    @Override // com.umeng.analytics.filter.EventList
    public void eventListChange() {
        if (TextUtils.isEmpty(this.mEventList)) {
            return;
        }
        synchronized (this.f66762b) {
            this.f66761a = null;
            this.f66761a = new C11757d(true, this.mEventList);
        }
    }

    @Override // com.umeng.analytics.filter.EventList
    public boolean matchHit(String str) {
        boolean zM64497a;
        if (TextUtils.isEmpty(this.mEventList)) {
            return true;
        }
        synchronized (this.f66762b) {
            try {
                if (this.f66761a == null) {
                    this.f66761a = new C11757d(true, this.mEventList);
                }
                zM64497a = this.f66761a.m64497a(str);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zM64497a;
    }

    @Override // com.umeng.analytics.filter.EventList
    public void setMD5ClearFlag(boolean z10) {
        AnalyticsConfig.CLEAR_EKV_WL = z10;
    }
}
