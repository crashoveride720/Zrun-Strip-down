package se;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.HashMap;

/* JADX INFO: renamed from: se.m */
/* JADX INFO: loaded from: classes3.dex */
public class C18474m {
    /* JADX INFO: renamed from: a */
    public static void m89654a(StringBuilder sb2, HashMap<String, String> map) {
        sb2.append("{");
        boolean z10 = true;
        for (String str : map.keySet()) {
            if (!z10) {
                sb2.append(SystemInfoUtil.COMMA);
            }
            String str2 = map.get(str);
            sb2.append("\"");
            sb2.append(str);
            sb2.append("\":");
            if (str2 == null) {
                sb2.append("null");
            } else {
                sb2.append("\"");
                sb2.append(str2);
                sb2.append("\"");
            }
            z10 = false;
        }
        sb2.append("}");
    }
}
