package com.baidu.navisdk.skyeye.util;

import com.baidu.navisdk.debug.C4653b;
import com.baidu.navisdk.debug.SDKDebugFileUtil;
import com.baidu.navisdk.util.common.C7291t0;
import com.baidu.navisdk.util.common.LogUtil;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/* JADX INFO: renamed from: com.baidu.navisdk.skyeye.util.a */
/* JADX INFO: loaded from: classes2.dex */
public class C6446a implements C7291t0.b {

    /* JADX INFO: renamed from: a */
    private boolean f29771a = false;

    /* JADX INFO: renamed from: b */
    private C7291t0 f29772b = null;

    /* JADX INFO: renamed from: c */
    private String f29773c;

    /* JADX INFO: renamed from: d */
    private SDKDebugFileUtil f29774d;

    public C6446a() {
        this.f29773c = null;
        String strM20879d = C4653b.m20865k().m20879d();
        this.f29773c = strM20879d;
        this.f29774d = SDKDebugFileUtil.get(strM20879d, "eyespy_systemlog", false, false);
    }

    /* JADX INFO: renamed from: c */
    private void m31438c() {
        LogUtil.m37974e("BNEyeSpyPaperSystemLog", "writeAndUploadSystemLog: --> start");
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("logcat -d -v time").getInputStream()));
            int length = 0;
            do {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                this.f29774d.add(line);
                length += line.length();
                if (length > 1048576) {
                    break;
                }
            } while (this.f29771a);
            bufferedReader.close();
        } catch (Exception e10) {
            e10.printStackTrace();
        } finally {
            SDKDebugFileUtil.end(this.f29773c, "eyespy_systemlog");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31439a() {
        this.f29771a = false;
        this.f29772b.m38301a();
    }

    /* JADX INFO: renamed from: b */
    public void m31440b() {
        this.f29771a = true;
        C7291t0 c7291t0 = new C7291t0();
        this.f29772b = c7291t0;
        c7291t0.m38302a(3);
        m31438c();
    }

    @Override // com.baidu.navisdk.util.common.C7291t0.b
    public void onTick(int i10) {
        if (i10 == 0) {
            m31439a();
        }
    }
}
