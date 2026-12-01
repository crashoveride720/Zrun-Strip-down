package com.watchchat.whatsapp.sdk.internal.obfuscated;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.n0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C12114n0 extends LinkedHashMap {
    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        return size() > 512;
    }
}
