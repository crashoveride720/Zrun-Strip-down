package com.baidu.mshield.p102x0.jni;

import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p102x0.EngineImpl;
import com.baidu.mshield.p102x0.p104d.C4179d;
import com.baidu.mshield.p102x0.p113l.C4198a;
import com.baidu.mshield.p114x6.p119f.C4227j;

/* JADX INFO: loaded from: classes2.dex */
public class Native {
    public static String doExecNonStaticMethod(String str, String str2, String str3, String str4) {
        try {
            return C4227j.m18660a(str, str2, str3, str4);
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            return "";
        }
    }

    public static String doExecStaticMethod(String str, String str2, String str3, String str4) {
        try {
            return C4227j.m18664b(str, str2, str3, str4);
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            return "";
        }
    }

    public static String nsctl(String str, int i10) {
        C4134a.m17967b("native shell, cmd: " + str + ", max: " + i10);
        try {
            if (C4179d.m18272a(EngineImpl.mContext, "plc62", false) && new C4198a(EngineImpl.mContext).m18414l() == 1) {
                return "#NULL";
            }
            return null;
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            return "#NULL";
        }
    }
}
