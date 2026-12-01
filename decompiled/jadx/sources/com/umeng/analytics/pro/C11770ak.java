package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ak */
/* JADX INFO: loaded from: classes3.dex */
public class C11770ak {

    /* JADX INFO: renamed from: a */
    private String f66803a;

    /* JADX INFO: renamed from: b */
    private ArrayList<C11771al> f66804b = new ArrayList<>();

    public C11770ak(String str) {
        this.f66803a = "";
        this.f66803a = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m64560a();
    }

    /* JADX INFO: renamed from: a */
    private void m64560a() {
        try {
            boolean zContains = this.f66803a.contains(SystemInfoUtil.COMMA);
            String str = this.f66803a;
            if (!zContains) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                String strTrim = str.trim();
                if (this.f66804b != null) {
                    this.f66804b.add(new C11771al(strTrim));
                    return;
                }
                return;
            }
            String[] strArrSplit = str.split(SystemInfoUtil.COMMA);
            for (String str2 : strArrSplit) {
                if (!TextUtils.isEmpty(str2)) {
                    String strTrim2 = str2.trim();
                    if (this.f66804b != null) {
                        this.f66804b.add(new C11771al(strTrim2));
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m64561a(int i10) {
        try {
            ArrayList<C11771al> arrayList = this.f66804b;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    C11771al c11771al = this.f66804b.get(i11);
                    if (c11771al != null && c11771al.m64563a(i10)) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
