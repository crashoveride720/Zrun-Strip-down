package vg;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.EnumMap;
import java.util.Map;
import java.util.regex.Pattern;
import p580qg.EnumC17670e;

/* JADX INFO: renamed from: vg.g */
/* JADX INFO: loaded from: classes4.dex */
public final class C19508g {

    /* JADX INFO: renamed from: a */
    public static final String f97962a = "g";

    /* JADX INFO: renamed from: b */
    public static final Pattern f97963b = Pattern.compile(SystemInfoUtil.COMMA);

    /* JADX INFO: renamed from: a */
    public static Map<EnumC17670e, Object> m93696a(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null || extras.isEmpty()) {
            return null;
        }
        EnumMap enumMap = new EnumMap(EnumC17670e.class);
        for (EnumC17670e enumC17670e : EnumC17670e.values()) {
            if (enumC17670e != EnumC17670e.CHARACTER_SET && enumC17670e != EnumC17670e.NEED_RESULT_POINT_CALLBACK && enumC17670e != EnumC17670e.POSSIBLE_FORMATS) {
                String strName = enumC17670e.name();
                if (extras.containsKey(strName)) {
                    if (enumC17670e.m86236a().equals(Void.class)) {
                        enumMap.put(enumC17670e, Boolean.TRUE);
                    } else {
                        Object obj = extras.get(strName);
                        if (enumC17670e.m86236a().isInstance(obj)) {
                            enumMap.put(enumC17670e, obj);
                        } else {
                            Log.w(f97962a, "Ignoring hint " + enumC17670e + " because it is not assignable from " + obj);
                        }
                    }
                }
            }
        }
        Log.i(f97962a, "Hints from the Intent: " + enumMap);
        return enumMap;
    }
}
