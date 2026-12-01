package com.baidu.navisdk.util.common;

import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.l0 */
/* JADX INFO: loaded from: classes3.dex */
public class C7275l0 {
    /* JADX INFO: renamed from: a */
    public static String m38167a() {
        return C7285q0.m38240j().m38249e();
    }

    /* JADX INFO: renamed from: b */
    public static long m38168b() {
        try {
            if (m38170d() != 0) {
                return 0L;
            }
            StatFs statFsM38169c = m38169c();
            return statFsM38169c.getBlockSizeLong() * statFsM38169c.getFreeBlocksLong();
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: c */
    private static StatFs m38169c() {
        if (TextUtils.isEmpty(C7285q0.m38240j().m38249e())) {
            return new StatFs(Environment.getExternalStorageDirectory().getPath());
        }
        try {
            return new StatFs(C7285q0.m38240j().m38249e());
        } catch (Exception unused) {
            return new StatFs(Environment.getExternalStorageDirectory().getPath());
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m38170d() {
        String externalStorageState = Environment.getExternalStorageState();
        if (externalStorageState == null || "bad_removal".equals(externalStorageState)) {
            return 2;
        }
        if ("checking".equals(externalStorageState) || "mounted".equals(externalStorageState)) {
            return 0;
        }
        if ("mounted_ro".equals(externalStorageState) || "nofs".equals(externalStorageState)) {
            return 2;
        }
        if ("removed".equals(externalStorageState) || "shared".equals(externalStorageState)) {
            return 3;
        }
        if ("unmountable".equals(externalStorageState)) {
            return 2;
        }
        return "unmounted".equals(externalStorageState) ? 3 : 0;
    }
}
