package com.baidu.mapauto.auth.net.format;

import java.io.File;
import java.util.HashMap;
import java.util.UUID;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.net.format.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3943a {

    /* JADX INFO: renamed from: a */
    public static final String f19957a;

    /* JADX INFO: renamed from: b */
    public static final String f19958b;

    /* JADX INFO: renamed from: c */
    public static final String f19959c;

    static {
        String string = UUID.randomUUID().toString();
        f19957a = string;
        f19958b = "\r\n--" + string + "\r\n";
        f19959c = "\r\n--" + string + "--\r\n";
    }

    /* JADX INFO: renamed from: a */
    public final String m17306a(HashMap map) {
        StringBuilder sb2 = new StringBuilder();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj instanceof File) {
                throw new UnsupportedOperationException();
            }
            if (obj != null) {
                String string = obj.toString();
                sb2.append(f19958b);
                sb2.append("Content-Disposition: form-data; name=\"");
                sb2.append(str);
                sb2.append("\"\r\n\r\n");
                sb2.append(string);
            }
        }
        sb2.append(f19959c);
        return sb2.toString();
    }
}
