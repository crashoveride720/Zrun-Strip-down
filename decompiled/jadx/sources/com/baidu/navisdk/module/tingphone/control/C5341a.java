package com.baidu.navisdk.module.tingphone.control;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p169vi.VDeviceAPI;
import com.baidu.navisdk.util.common.C7282p;
import com.baidu.navisdk.util.common.C7285q0;
import com.baidu.navisdk.util.common.LogUtil;
import java.io.File;

/* JADX INFO: renamed from: com.baidu.navisdk.module.tingphone.control.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5341a {

    /* JADX INFO: renamed from: a */
    public static final String f26128a = "a";

    /* JADX INFO: renamed from: a */
    private static boolean m25479a(File file) {
        if (file == null) {
            return false;
        }
        if (file.isDirectory()) {
            String[] list = file.list();
            if (list == null) {
                return false;
            }
            for (String str : list) {
                if (!m25479a(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static boolean m25481c() {
        String strM25484f = m25484f();
        String str = f26128a;
        LogUtil.m37974e(str, "module path = " + strM25484f);
        if (TextUtils.isEmpty(strM25484f)) {
            LogUtil.m37974e(str, "module path is null or empty");
            return false;
        }
        File file = new File(strM25484f);
        if (file.exists()) {
            return m25479a(file);
        }
        LogUtil.m37974e(str, "module path tingphone floder no exist");
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static void m25482d() {
        C7282p.m38198d().m38201a(new a());
        C7282p.m38198d().m38202a(20, 0, 0, null, 3000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static boolean m25483e() {
        String strM25485g = m25485g();
        String str = f26128a;
        LogUtil.m37974e(str, "sdcard path = " + strM25485g);
        if (TextUtils.isEmpty(strM25485g)) {
            LogUtil.m37974e(str, "sdcard path is null or empty");
            return false;
        }
        File file = new File(strM25485g);
        if (file.exists()) {
            return m25479a(file);
        }
        LogUtil.m37974e(str, "sdcard tingphone floder no exist");
        return false;
    }

    /* JADX INFO: renamed from: f */
    private static String m25484f() {
        File externalFilesDir;
        Context contextM20959a = C4665a.m20958c().m20959a();
        if (contextM20959a == null || (externalFilesDir = contextM20959a.getExternalFilesDir(VDeviceAPI.APP_NAME_BAIDU_MAP)) == null) {
            return null;
        }
        String absolutePath = externalFilesDir.getAbsolutePath();
        if (TextUtils.isEmpty(absolutePath)) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(absolutePath);
        String str = File.separator;
        sb2.append(str);
        sb2.append("bnav");
        sb2.append(str);
        sb2.append("tingphone");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: g */
    private static String m25485g() {
        String strM38247c = C7285q0.m38240j().m38247c();
        if (TextUtils.isEmpty(strM38247c)) {
            return null;
        }
        return strM38247c + File.separator + "tingphone";
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.tingphone.control.a$a */
    public class a extends C7282p.b {
        @Override // com.baidu.navisdk.util.common.C7282p.b
        /* JADX INFO: renamed from: a */
        public void mo20556a(Message message) {
            if (message.what == 20) {
                try {
                    C5341a.m25483e();
                    C5341a.m25481c();
                } catch (Throwable unused) {
                }
            }
        }

        @Override // com.baidu.navisdk.util.common.C7282p.b
        /* JADX INFO: renamed from: b */
        public String mo22646b() {
            return "TingPhone";
        }

        @Override // com.baidu.navisdk.util.common.C7282p.b
        /* JADX INFO: renamed from: a */
        public void mo20555a() {
            m38206a(20);
        }
    }
}
