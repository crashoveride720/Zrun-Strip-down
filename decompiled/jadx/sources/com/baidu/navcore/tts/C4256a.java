package com.baidu.navcore.tts;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.navisdk.embed.C4662R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navcore.tts.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4256a {

    /* JADX INFO: renamed from: a */
    private HashMap<String, C4257b> f20996a;

    /* JADX INFO: renamed from: b */
    private ArrayList<String> f20997b;

    /* JADX INFO: renamed from: b */
    private String m18771b(String str) {
        HashMap<String, C4257b> map;
        if (!TextUtils.isEmpty(str) && (map = this.f20996a) != null && !map.isEmpty()) {
            for (String str2 : this.f20996a.keySet()) {
                if (str.startsWith(str2)) {
                    return str2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m18774a(Context context) {
        this.f20996a = new HashMap<>();
        this.f20996a.put("嘟嘟嘟", new C4257b(context, C4662R.raw.exit_high_speed));
        this.f20996a.put("吁吁吁", new C4257b(context, C4662R.raw.serious_over_speed));
        ArrayList<String> arrayList = new ArrayList<>();
        this.f20997b = arrayList;
        arrayList.add("嘟嘟嘟");
        this.f20997b.add("吁吁吁");
    }

    /* JADX INFO: renamed from: a */
    public String m18772a(String str) {
        String strM18771b = m18771b(str);
        if (TextUtils.isEmpty(strM18771b)) {
            return str;
        }
        ArrayList<String> arrayList = this.f20997b;
        String strSubstring = (arrayList == null || !arrayList.contains(strM18771b)) ? null : str.substring(strM18771b.length());
        HashMap<String, C4257b> map = this.f20996a;
        C4257b c4257b = map != null ? map.get(strM18771b) : null;
        if (c4257b != null) {
            c4257b.m18776a();
        }
        return strSubstring;
    }

    /* JADX INFO: renamed from: a */
    public void m18773a() {
        HashMap<String, C4257b> map = this.f20996a;
        if (map == null || map.isEmpty()) {
            return;
        }
        Iterator<Map.Entry<String, C4257b>> it = this.f20996a.entrySet().iterator();
        while (it.hasNext()) {
            C4257b value = it.next().getValue();
            if (value != null) {
                value.m18777b();
            }
        }
    }
}
