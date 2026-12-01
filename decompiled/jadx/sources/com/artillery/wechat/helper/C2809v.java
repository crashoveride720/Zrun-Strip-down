package com.artillery.wechat.helper;

import com.zijun.baidu.location.BaiduLocationProvider;
import to.C18912h;

/* JADX INFO: renamed from: com.artillery.wechat.helper.v */
/* JADX INFO: loaded from: classes.dex */
public final class C2809v {

    /* JADX INFO: renamed from: a */
    public Long f13480a;

    /* JADX INFO: renamed from: b */
    public int f13481b;

    /* JADX INFO: renamed from: a */
    public final long m12444a(long j10, Long l10) {
        return Math.min(BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS, l10 == null ? m12450e(j10) : C18912h.m91893e(30000 - C18912h.m91893e(j10 - l10.longValue(), 0L), 0L));
    }

    /* JADX INFO: renamed from: b */
    public final void m12447b(long j10) {
        Long l10 = this.f13480a;
        this.f13480a = l10 != null ? Long.valueOf(l10.longValue() + C18912h.m91893e(j10, 0L)) : null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m12448c(long j10) {
        return this.f13481b >= 3 || m12450e(j10) == 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m12449d(long j10) {
        m12445a(j10);
        this.f13481b++;
    }

    /* JADX INFO: renamed from: e */
    public final long m12450e(long j10) {
        Long l10 = this.f13480a;
        if (l10 != null) {
            return C18912h.m91893e(60000 - C18912h.m91893e(j10 - l10.longValue(), 0L), 0L);
        }
        return 60000L;
    }

    /* JADX INFO: renamed from: b */
    public final void m12446b() {
        this.f13480a = null;
        this.f13481b = 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m12445a(long j10) {
        if (this.f13480a == null) {
            this.f13480a = Long.valueOf(j10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m12443a() {
        return this.f13481b;
    }
}
