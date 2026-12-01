package com.umeng.analytics.pro;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.umeng.analytics.pro.al */
/* JADX INFO: loaded from: classes3.dex */
public class C11771al {

    /* JADX INFO: renamed from: a */
    private String f66805a;

    /* JADX INFO: renamed from: e */
    private boolean f66809e = false;

    /* JADX INFO: renamed from: d */
    private int f66808d = -1;

    /* JADX INFO: renamed from: c */
    private int f66807c = -1;

    /* JADX INFO: renamed from: b */
    private int f66806b = -1;

    public C11771al(String str) {
        this.f66805a = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m64562a();
    }

    /* JADX INFO: renamed from: a */
    private void m64562a() {
        try {
            boolean zContains = this.f66805a.contains("-");
            String str = this.f66805a;
            if (!zContains) {
                this.f66808d = Integer.valueOf(str).intValue();
                this.f66809e = false;
                return;
            }
            String[] strArrSplit = str.split("-");
            if (strArrSplit.length == 2) {
                this.f66806b = Integer.valueOf(strArrSplit[0]).intValue();
                int iIntValue = Integer.valueOf(strArrSplit[1]).intValue();
                this.f66807c = iIntValue;
                if (this.f66806b < 1) {
                    this.f66806b = 1;
                }
                if (iIntValue > 24) {
                    this.f66807c = 24;
                }
            }
            this.f66809e = true;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m64563a(int i10) {
        int i11;
        if (this.f66809e) {
            int i12 = this.f66806b;
            return i12 != -1 && (i11 = this.f66807c) != -1 && i10 >= i12 && i10 <= i11;
        }
        int i13 = this.f66808d;
        return i13 != -1 && i10 == i13;
    }
}
