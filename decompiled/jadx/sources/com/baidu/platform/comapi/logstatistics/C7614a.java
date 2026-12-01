package com.baidu.platform.comapi.logstatistics;

/* JADX INFO: renamed from: com.baidu.platform.comapi.logstatistics.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7614a {
    public String appendLogTag(String str, String str2, String str3) {
        if (str == null || str.length() <= 0 || str2 == null || str2.length() <= 0 || str3 == null || str3.length() <= 0) {
            return "";
        }
        return str + "." + str2 + "." + str3;
    }
}
