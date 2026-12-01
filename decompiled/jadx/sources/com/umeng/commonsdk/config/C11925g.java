package com.umeng.commonsdk.config;

import com.umeng.commonsdk.debug.UMRTLog;

/* JADX INFO: renamed from: com.umeng.commonsdk.config.g */
/* JADX INFO: loaded from: classes3.dex */
public class C11925g implements InterfaceC11923e {
    @Override // com.umeng.commonsdk.config.InterfaceC11923e
    /* JADX INFO: renamed from: a */
    public void mo65369a(String str, Object obj, String[] strArr) {
        if (str == null || str.length() <= 0) {
            return;
        }
        try {
            long j10 = Long.parseLong(str);
            if (j10 == -1) {
                UMRTLog.m65379e("Config", "--->>> SensitiveFieldHandler: handleConfigItem: invalid config value.");
                return;
            }
            UMRTLog.m65380i("Config", "--->>> CollectFieldJudgment: handleConfigItem: item : ".concat(str));
            if (obj == null || !(obj instanceof C11920b)) {
                return;
            }
            for (int i10 = 0; i10 < strArr.length; i10++) {
                try {
                    String str2 = strArr[i10];
                    if (C11922d.m65370a(str2)) {
                        ((C11920b) obj).mo65367a(str2, Boolean.valueOf(C11919a.m65359a(j10, i10)));
                    }
                } catch (Throwable unused) {
                    return;
                }
            }
        } catch (Throwable unused2) {
            UMRTLog.m65379e("Config", "--->>> SensitiveFieldHandler: handleConfigItem: parseLong exception.");
        }
    }
}
