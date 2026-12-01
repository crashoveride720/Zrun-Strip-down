package com.watchchat.whatsapp.sdk;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C12145r {

    /* JADX INFO: renamed from: a */
    public final List f69193a;

    /* JADX INFO: renamed from: b */
    public final Map f69194b;

    /* JADX INFO: renamed from: c */
    public final Map f69195c;

    public C12145r(List list) {
        String str;
        this.f69193a = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        HashSet hashSet2 = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            WaEmojiCatalog.Entry entry = (WaEmojiCatalog.Entry) it.next();
            hashSet2.add(entry.emoji);
            map.put(entry.emoji, "");
            if (!hashSet.contains(entry.label) && (str = (String) linkedHashMap.put(entry.label, entry.emoji)) != null && !str.equals(entry.emoji)) {
                linkedHashMap.remove(entry.label);
                hashSet.add(entry.label);
            }
        }
        String[][] strArr = {new String[]{"笑脸", "😊"}, new String[]{"点赞", "👍"}, new String[]{"爱心", "❤️"}, new String[]{"大笑", "😂"}, new String[]{"笑哭", "😂"}, new String[]{"庆祝", "🎉"}, new String[]{"挥手", "👋"}, new String[]{"祈祷", "🙏"}, new String[]{"OK", "👌"}};
        for (int i10 = 0; i10 < 9; i10++) {
            String[] strArr2 = strArr[i10];
            if (!hashSet2.contains(strArr2[1])) {
                C18248r0.m88772a("Emoji alias sequence missing");
                throw null;
            }
            String str2 = "[" + strArr2[0] + "]";
            String str3 = (String) linkedHashMap.get(str2);
            if ("笑脸".equals(strArr2[0]) || (!hashSet.contains(str2) && (str3 == null || str3.equals(strArr2[1])))) {
                linkedHashMap.put(str2, strArr2[1]);
                map.put(strArr2[1], ((String) map.get(strArr2[1])) + str2);
            }
        }
        this.f69194b = Collections.unmodifiableMap(linkedHashMap);
        this.f69195c = Collections.unmodifiableMap(map);
    }
}
