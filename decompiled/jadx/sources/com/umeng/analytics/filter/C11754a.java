package com.umeng.analytics.filter;

import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;

/* JADX INFO: renamed from: com.umeng.analytics.filter.a */
/* JADX INFO: loaded from: classes3.dex */
public class C11754a extends EventList {

    /* JADX INFO: renamed from: a */
    private C11757d f66759a;

    /* JADX INFO: renamed from: b */
    private Object f66760b;

    public C11754a(String str, String str2) {
        super(str, str2);
        this.f66760b = new Object();
    }

    @Override // com.umeng.analytics.filter.EventList
    public void eventListChange() {
        if (TextUtils.isEmpty(this.mEventList)) {
            return;
        }
        synchronized (this.f66760b) {
            this.f66759a = null;
            this.f66759a = new C11757d(false, this.mEventList);
        }
    }

    @Override // com.umeng.analytics.filter.EventList
    public boolean matchHit(String str) {
        boolean zM64497a;
        if (TextUtils.isEmpty(this.mEventList)) {
            return false;
        }
        synchronized (this.f66760b) {
            try {
                if (this.f66759a == null) {
                    this.f66759a = new C11757d(false, this.mEventList);
                }
                zM64497a = this.f66759a.m64497a(str);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zM64497a;
    }

    @Override // com.umeng.analytics.filter.EventList
    public void setMD5ClearFlag(boolean z10) {
        AnalyticsConfig.CLEAR_EKV_BL = z10;
    }
}
