package com.umeng.analytics.pro;

import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.commonsdk.debug.UMRTLog;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.umeng.analytics.pro.am */
/* JADX INFO: loaded from: classes3.dex */
public class C11772am implements InterfaceC11762ac {

    /* JADX INFO: renamed from: a */
    private Set<Integer> f66810a;

    public C11772am(Set<Integer> set) {
        this.f66810a = null;
        this.f66810a = new HashSet(set);
    }

    @Override // com.umeng.analytics.pro.InterfaceC11762ac
    /* JADX INFO: renamed from: a */
    public boolean mo64539a() {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i10 = 7;
            int i11 = calendar.get(7) - 1;
            if (i11 != 0) {
                i10 = i11;
            }
            Set<Integer> set = this.f66810a;
            if (set != null && set.contains(Integer.valueOf(i10))) {
                return true;
            }
            String str = "";
            Iterator<Integer> it = this.f66810a.iterator();
            while (it.hasNext()) {
                str = str + it.next() + SystemInfoUtil.COMMA;
            }
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "WeekOn skipped. day of week: " + i10 + "; config: " + str);
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC11762ac
    /* JADX INFO: renamed from: b */
    public boolean mo64540b() {
        return !mo64539a();
    }

    @Override // com.umeng.analytics.pro.InterfaceC11762ac
    /* JADX INFO: renamed from: c */
    public long mo64541c() {
        return 0L;
    }
}
