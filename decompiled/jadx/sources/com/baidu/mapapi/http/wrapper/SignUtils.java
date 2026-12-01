package com.baidu.mapapi.http.wrapper;

import android.text.TextUtils;
import com.baidu.mapapi.http.wrapper.annotation.Properties;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class SignUtils {
    public static String signParams(BaseParams baseParams, Map<String, String> map, boolean z10) throws IllegalAccessException {
        StringBuilder sb2 = new StringBuilder();
        for (Field field : baseParams.getClass().getFields()) {
            Properties properties = (Properties) field.getAnnotation(Properties.class);
            String name = properties == null ? field.getName() : properties.name();
            Object obj = field.get(baseParams);
            if (!HttpConstants.SIGN.equals(name) && obj != null && !TextUtils.isEmpty(String.valueOf(obj))) {
                sb2.append(name);
                sb2.append("=");
                sb2.append(toValue(obj, z10));
                sb2.append("&");
            }
        }
        for (Field field2 : baseParams.getClass().getDeclaredFields()) {
            field2.setAccessible(true);
            Properties properties2 = (Properties) field2.getAnnotation(Properties.class);
            String name2 = properties2 == null ? field2.getName() : properties2.name();
            Object obj2 = field2.get(baseParams);
            if (!HttpConstants.SIGN.equals(name2) && obj2 != null && !TextUtils.isEmpty(String.valueOf(obj2))) {
                sb2.append(name2);
                sb2.append("=");
                sb2.append(toValue(obj2, z10));
                sb2.append("&");
            }
            field2.setAccessible(false);
        }
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb2.append(entry.getKey());
                sb2.append("=");
                sb2.append(toValue(entry.getValue(), z10));
                sb2.append("&");
            }
        }
        if (sb2.length() > 0 && sb2.charAt(sb2.length() - 1) == '&') {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        return AppMD5.getSignMD5StringUTF8(sb2.toString());
    }

    public static String toValue(Object obj, boolean z10) {
        if (obj == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        if (obj.getClass().isArray()) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                int length = objArr.length;
                while (i10 < length) {
                    sb2.append(ParamsUtils.getValue(objArr[i10], z10));
                    sb2.append(SystemInfoUtil.COMMA);
                    i10++;
                }
                sb2.deleteCharAt(sb2.length() - 1);
            }
        } else if (obj instanceof List) {
            List list = (List) obj;
            if (!list.isEmpty()) {
                while (i10 < list.size()) {
                    sb2.append(ParamsUtils.getValue(list.get(i10), z10));
                    sb2.append(SystemInfoUtil.COMMA);
                    i10++;
                }
                sb2.deleteCharAt(sb2.length() - 1);
            }
        } else if (obj instanceof Set) {
            Set set = (Set) obj;
            if (!set.isEmpty()) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    sb2.append(ParamsUtils.getValue(it.next(), z10));
                    sb2.append(SystemInfoUtil.COMMA);
                }
                sb2.deleteCharAt(sb2.length() - 1);
            }
        } else {
            sb2.append(ParamsUtils.getValue(obj, z10));
        }
        return sb2.toString();
    }
}
