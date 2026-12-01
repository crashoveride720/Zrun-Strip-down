package com.watchchat.whatsapp.sdk;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class WaLoginRecords {

    /* JADX INFO: renamed from: a */
    public final HashSet f68870a = new HashSet();

    public synchronized void clear(String str) {
        this.f68870a.remove(str);
    }

    public synchronized void confirm(String str) {
        if (str != null) {
            if (!str.isEmpty()) {
                this.f68870a.add(str);
            }
        }
        throw new IllegalArgumentException("missing account slot");
    }

    public synchronized Set<String> confirmedSlotIds() {
        return Collections.unmodifiableSet(new HashSet(this.f68870a));
    }

    public synchronized boolean isConfirmed(String str) {
        return this.f68870a.contains(str);
    }
}
