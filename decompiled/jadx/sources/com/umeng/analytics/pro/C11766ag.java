package com.umeng.analytics.pro;

import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.commonsdk.debug.UMRTLog;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ag */
/* JADX INFO: loaded from: classes3.dex */
public class C11766ag implements InterfaceC11762ac {

    /* JADX INFO: renamed from: a */
    private Set<Integer> f66799a;

    public C11766ag(Set<Integer> set) {
        this.f66799a = null;
        this.f66799a = new HashSet(set);
    }

    @Override // com.umeng.analytics.pro.InterfaceC11762ac
    /* JADX INFO: renamed from: a */
    public boolean mo64539a() {
        try {
            int i10 = Calendar.getInstance().get(11);
            Set<Integer> set = this.f66799a;
            if (set != null && set.contains(Integer.valueOf(i10))) {
                return true;
            }
            String str = "";
            Iterator<Integer> it = this.f66799a.iterator();
            while (it.hasNext()) {
                str = str + it.next() + SystemInfoUtil.COMMA;
            }
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "HourOn skipped. hour of day: " + i10 + "; config: " + str);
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
