package com.baidu.navisdk.util.statistic;

/* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.r */
/* JADX INFO: loaded from: classes3.dex */
public class C7405r {
    /* JADX INFO: renamed from: a */
    public static void m39029a(int i10, String str, long j10, boolean z10) {
        if (str == null || str.length() == 0) {
            return;
        }
        if (z10 || !C7404q.f35483a.containsKey(str)) {
            C7404q.f35483a.put(str, Long.valueOf(j10));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m39028a(int i10, String str, long j10) {
        m39029a(i10, str, j10, true);
    }

    /* JADX INFO: renamed from: a */
    public static long m39027a(String str) {
        Long l10;
        if (str == null || !C7404q.f35483a.containsKey(str) || (l10 = C7404q.f35483a.get(str)) == null) {
            return 0L;
        }
        return l10.longValue();
    }
}
