package com.baidu.p055ar;

import com.baidu.tts.client.SpeechSynthesizer;
import java.text.DecimalFormat;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.ar.lw */
/* JADX INFO: loaded from: classes.dex */
public class C3311lw {
    /* JADX INFO: renamed from: d */
    public static String m14661d(Map map) {
        String strValueOf;
        DecimalFormat decimalFormat = new DecimalFormat("0.00000");
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : map.keySet()) {
            if ((map.get(str) instanceof Float) || (map.get(str) instanceof Double)) {
                strValueOf = decimalFormat.format(map.get(str));
            } else {
                boolean z10 = map.get(str) instanceof Boolean;
                Object obj = map.get(str);
                strValueOf = z10 ? ((Boolean) obj).booleanValue() ? SpeechSynthesizer.PARAM_OPEN_UPLOG : SpeechSynthesizer.PARAM_CLOSE_UPLOG : String.valueOf(obj);
            }
            stringBuffer.append(strValueOf);
        }
        stringBuffer.append("313d1d593314c7bff96422b0f29432d9c50a");
        return C3274kp.m14506cp(stringBuffer.toString());
    }
}
