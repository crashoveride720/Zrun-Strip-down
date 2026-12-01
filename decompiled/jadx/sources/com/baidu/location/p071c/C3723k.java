package com.baidu.location.p071c;

import android.net.wifi.ScanResult;
import android.text.TextUtils;
import com.baidu.location.p071c.p072a.C3677b;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.location.c.k */
/* JADX INFO: loaded from: classes2.dex */
public class C3723k {

    /* JADX INFO: renamed from: a */
    public List<ScanResult> f17645a;

    /* JADX INFO: renamed from: b */
    public long f17646b;

    /* JADX INFO: renamed from: c */
    public long f17647c;

    /* JADX INFO: renamed from: e */
    public boolean f17649e;

    /* JADX INFO: renamed from: d */
    public boolean f17648d = false;

    /* JADX INFO: renamed from: f */
    public String f17650f = null;

    /* JADX INFO: renamed from: g */
    public String f17651g = null;

    public C3723k(List<ScanResult> list, long j10) {
        this.f17647c = 0L;
        this.f17646b = j10;
        this.f17645a = list;
        this.f17647c = System.currentTimeMillis();
        try {
            m16398d();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: d */
    private void m16398d() {
        /*
            r7 = this;
            int r0 = r7.m16399a()
            r1 = 1
            if (r0 >= r1) goto L8
            goto L60
        L8:
            java.util.List<android.net.wifi.ScanResult> r0 = r7.f17645a
            int r0 = r0.size()
            int r0 = r0 - r1
            r2 = r1
        L10:
            if (r0 < r1) goto L60
            if (r2 == 0) goto L60
            r2 = 0
            r3 = r2
        L16:
            if (r2 >= r0) goto L5c
            java.util.List<android.net.wifi.ScanResult> r4 = r7.f17645a
            java.lang.Object r4 = r4.get(r2)
            if (r4 == 0) goto L59
            java.util.List<android.net.wifi.ScanResult> r4 = r7.f17645a
            int r5 = r2 + 1
            java.lang.Object r4 = r4.get(r5)
            if (r4 == 0) goto L59
            java.util.List<android.net.wifi.ScanResult> r4 = r7.f17645a
            java.lang.Object r4 = r4.get(r2)
            android.net.wifi.ScanResult r4 = (android.net.wifi.ScanResult) r4
            int r4 = r4.level
            java.util.List<android.net.wifi.ScanResult> r6 = r7.f17645a
            java.lang.Object r6 = r6.get(r5)
            android.net.wifi.ScanResult r6 = (android.net.wifi.ScanResult) r6
            int r6 = r6.level
            if (r4 >= r6) goto L59
            java.util.List<android.net.wifi.ScanResult> r3 = r7.f17645a
            java.lang.Object r3 = r3.get(r5)
            android.net.wifi.ScanResult r3 = (android.net.wifi.ScanResult) r3
            java.util.List<android.net.wifi.ScanResult> r4 = r7.f17645a
            java.lang.Object r6 = r4.get(r2)
            android.net.wifi.ScanResult r6 = (android.net.wifi.ScanResult) r6
            r4.set(r5, r6)
            java.util.List<android.net.wifi.ScanResult> r4 = r7.f17645a
            r4.set(r2, r3)
            r3 = r1
        L59:
            int r2 = r2 + 1
            goto L16
        L5c:
            int r0 = r0 + (-1)
            r2 = r3
            goto L10
        L60:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.p071c.C3723k.m16398d():void");
    }

    /* JADX INFO: renamed from: a */
    public boolean m16400a(C3723k c3723k) {
        List<ScanResult> list = this.f17645a;
        if (list == null || c3723k == null || c3723k.f17645a == null) {
            return false;
        }
        int iMin = Math.min(list.size(), c3723k.f17645a.size());
        for (int i10 = 0; i10 < iMin; i10++) {
            if (this.f17645a.get(i10) != null) {
                String str = this.f17645a.get(i10).BSSID;
                int i11 = this.f17645a.get(i10).level;
                String str2 = c3723k.f17645a.get(i10).BSSID;
                int i12 = c3723k.f17645a.get(i10).level;
                if ((!TextUtils.isEmpty(str) && !str.equals(str2)) || i11 != i12) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m16402b() {
        return System.currentTimeMillis() - this.f17647c > 0 && System.currentTimeMillis() - this.f17647c < 5000;
    }

    /* JADX INFO: renamed from: c */
    public boolean m16403c() {
        return System.currentTimeMillis() - this.f17646b > 0 && System.currentTimeMillis() - this.f17646b < 5000;
    }

    /* JADX INFO: renamed from: a */
    public int m16399a() {
        List<ScanResult> list = this.f17645a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX INFO: renamed from: a */
    public boolean m16401a(C3723k c3723k, float f10) {
        return C3677b.m16164a(c3723k, this, f10);
    }
}
