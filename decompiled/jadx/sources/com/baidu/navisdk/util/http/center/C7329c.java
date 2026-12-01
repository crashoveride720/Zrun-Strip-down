package com.baidu.navisdk.util.http.center;

import com.baidu.navisdk.util.common.LogUtil;
import com.iflytek.sparkchain.utils.DataUtil;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.util.http.center.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7329c {
    /* JADX INFO: renamed from: a */
    public static String m38541a(HashMap<String, String> map) {
        if (map == null || map.size() <= 0) {
            return null;
        }
        int size = map.size();
        String[] strArr = new String[size];
        int i10 = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                try {
                    strArr[i10] = (URLEncoder.encode(entry.getKey(), DataUtil.UTF8) + "=") + URLEncoder.encode(entry.getValue(), DataUtil.UTF8);
                    i10++;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("sortSequenceWithAscendingOder", "position 2,e:" + e10);
                    }
                    return null;
                }
            } catch (Exception e11) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("sortSequenceWithAscendingOder", "position 1,e:" + e11);
                }
                e11.printStackTrace();
                return null;
            }
        }
        Arrays.sort(strArr);
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < size; i11++) {
            sb2.append(strArr[i11]);
            if (i11 != size - 1) {
                sb2.append("&");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m38543b(List<InterfaceC7339m> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        int size = list.size();
        String[] strArr = new String[size];
        for (int i10 = 0; i10 < list.size(); i10++) {
            try {
                try {
                    strArr[i10] = (URLEncoder.encode(list.get(i10).mo38582a(), DataUtil.UTF8) + "=") + URLEncoder.encode(list.get(i10).mo38583b(), DataUtil.UTF8);
                } catch (Exception e10) {
                    e10.printStackTrace();
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("sortSequenceWithAscendingOder", "position 2,e:" + e10);
                    }
                    return null;
                }
            } catch (Exception e11) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("sortSequenceWithAscendingOder", "position 1,e:" + e11);
                }
                e11.printStackTrace();
                return null;
            }
        }
        Arrays.sort(strArr);
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < size; i11++) {
            stringBuffer.append(strArr[i11]);
            if (i11 != size - 1) {
                stringBuffer.append("&");
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public static HashMap<String, String> m38542a(List<InterfaceC7339m> list) {
        StringBuffer stringBuffer;
        if (LogUtil.LOGGABLE) {
            stringBuffer = new StringBuffer();
            stringBuffer.append("hch.formatParams() ");
        } else {
            stringBuffer = null;
        }
        HashMap<String, String> map = new HashMap<>();
        if (list != null) {
            for (InterfaceC7339m interfaceC7339m : list) {
                if (interfaceC7339m != null) {
                    map.put(interfaceC7339m.mo38582a(), interfaceC7339m.mo38583b());
                    if (LogUtil.LOGGABLE && stringBuffer != null) {
                        stringBuffer.append(", " + interfaceC7339m.mo38582a() + "=" + interfaceC7339m.mo38583b());
                    }
                }
            }
        }
        if (LogUtil.LOGGABLE && stringBuffer != null) {
            LogUtil.m37974e("HCH", stringBuffer.toString());
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static String m38540a(String str, List<InterfaceC7339m> list) {
        StringBuffer stringBuffer = new StringBuffer(str);
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                stringBuffer.append(URLEncoder.encode(list.get(i10).mo38582a(), DataUtil.UTF8));
                stringBuffer.append("=");
                stringBuffer.append(URLEncoder.encode(list.get(i10).mo38583b(), DataUtil.UTF8));
                if (i10 != size - 1) {
                    stringBuffer.append("&");
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                return null;
            }
        }
        return stringBuffer.toString();
    }
}
