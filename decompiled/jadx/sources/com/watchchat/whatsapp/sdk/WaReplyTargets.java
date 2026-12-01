package com.watchchat.whatsapp.sdk;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class WaReplyTargets {

    /* JADX INFO: renamed from: a */
    public final HashMap f68873a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final HashMap f68874b = new HashMap();

    public static final class Target {
        public final String chatJid;
        public final String preview;
        public final String senderJid;
        public final String slotId;
        public final String sourceMessageId;

        public Target(String str, String str2, String str3, String str4, String str5) {
            this.slotId = str;
            this.chatJid = str2;
            this.senderJid = str3;
            this.sourceMessageId = str4;
            this.preview = str5;
        }
    }

    public synchronized void clear(String str) {
        this.f68873a.remove(str);
        this.f68874b.remove(str);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0012  */
    public synchronized boolean isActive(Target target) {
        boolean z10;
        if (target == null) {
            z10 = false;
        } else if (resolve(target.slotId, target.sourceMessageId) == target) {
            z10 = true;
        } else {
            z10 = false;
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0012  */
    public synchronized boolean isCurrent(Target target) {
        boolean z10;
        if (target == null) {
            z10 = false;
        } else if (this.f68873a.get(target.slotId) == target) {
            z10 = true;
        } else {
            z10 = false;
        }
        return z10;
    }

    public synchronized Target latest(String str) {
        return (Target) this.f68873a.get(str);
    }

    public synchronized Target recordInbound(String str, String str2, String str3, String str4, String str5) {
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    if (!WaChatIds.isChat(str2)) {
                        throw new IllegalArgumentException("invalid chat JID");
                    }
                    if (str4 == null || str4.isEmpty()) {
                        throw new IllegalArgumentException("missing source message ID");
                    }
                    String strCanonicalSender = WaChatIds.canonicalSender(str3);
                    String str6 = !WaChatIds.isChat(strCanonicalSender) ? str2 : strCanonicalSender;
                    LinkedHashMap linkedHashMap = (LinkedHashMap) this.f68874b.get(str);
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap();
                        this.f68874b.put(str, linkedHashMap);
                    }
                    Target target = (Target) linkedHashMap.get(str4);
                    if (target != null) {
                        if (target.chatJid.equals(str2) && target.senderJid.equals(str6)) {
                            return target;
                        }
                        throw new IllegalArgumentException("message ID reused for another reply target");
                    }
                    Target target2 = new Target(str, str2, str6, str4, str5 == null ? "" : str5.substring(0, Math.min(160, str5.length())));
                    linkedHashMap.put(str4, target2);
                    if (linkedHashMap.size() > 256) {
                        linkedHashMap.remove(linkedHashMap.keySet().iterator().next());
                    }
                    this.f68873a.put(str, target2);
                    return target2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        throw new IllegalArgumentException("missing account slot");
    }

    public synchronized Target resolve(String str, String str2) {
        Map map;
        map = (Map) this.f68874b.get(str);
        return map == null ? null : (Target) map.get(str2);
    }
}
