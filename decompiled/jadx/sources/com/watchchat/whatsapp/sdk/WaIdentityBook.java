package com.watchchat.whatsapp.sdk;

import com.watchchat.whatsapp.sdk.internal.obfuscated.C12106j0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class WaIdentityBook {

    /* JADX INFO: renamed from: a */
    public final HashMap f68869a = new HashMap();

    public synchronized void clear(String str) {
        this.f68869a.remove(str);
    }

    public synchronized boolean hasName(String str, String str2) {
        Map map;
        map = (Map) this.f68869a.get(str);
        return map != null && map.containsKey(WaChatIds.canonicalSender(str2));
    }

    public synchronized String label(String str, String str2) {
        C12106j0 c12106j0;
        if (str2 != null) {
            if (!str2.isEmpty()) {
                Map map = (Map) this.f68869a.get(str);
                return (map == null || (c12106j0 = (C12106j0) map.get(WaChatIds.canonicalSender(str2))) == null) ? WaChatIds.fallbackLabel(str2) : c12106j0.f69117a;
            }
        }
        return WaChatIds.fallbackLabel(str2);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    public synchronized void remember(String str, String str2, String str3, List<String> list, int i10) {
        String strTrim;
        C12106j0 c12106j0;
        C12106j0 c12106j1;
        if (str3 == null) {
            strTrim = "";
        } else {
            try {
                strTrim = str3.replaceAll("[\\p{Cntrl}\\p{Z}]+", " ").trim();
                if (strTrim.isEmpty() || strTrim.equals(str2) || strTrim.equals("未知") || strTrim.equals("未命名")) {
                    strTrim = "";
                } else if (strTrim.length() > 80) {
                    strTrim = strTrim.substring(0, 80).concat("…");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (str != null && !str.isEmpty() && !strTrim.isEmpty()) {
            Map map = (Map) this.f68869a.get(str);
            if (map == null) {
                map = new HashMap();
                this.f68869a.put(str, map);
            }
            String strCanonicalSender = WaChatIds.canonicalSender(str2);
            if (WaChatIds.isChat(strCanonicalSender) && ((c12106j0 = (C12106j0) map.get(strCanonicalSender)) == null || i10 >= c12106j0.f69118b)) {
                map.put(strCanonicalSender, new C12106j0(strTrim, i10));
            }
            if (list != null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    String strCanonicalSender2 = WaChatIds.canonicalSender(it.next());
                    if (WaChatIds.isChat(strCanonicalSender2) && ((c12106j1 = (C12106j0) map.get(strCanonicalSender2)) == null || i10 >= c12106j1.f69118b)) {
                        map.put(strCanonicalSender2, new C12106j0(strTrim, i10));
                    }
                }
            }
        }
    }
}
