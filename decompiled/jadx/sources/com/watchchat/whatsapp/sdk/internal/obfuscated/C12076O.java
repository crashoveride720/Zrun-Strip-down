package com.watchchat.whatsapp.sdk.internal.obfuscated;

import java.io.IOException;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.O */
/* JADX INFO: loaded from: classes5.dex */
public final class C12076O extends IOException {

    /* JADX INFO: renamed from: a */
    public final int f69045a;

    public C12076O(int i10) {
        super("installation identity ".concat(AbstractC12077P.m66461a(i10)));
        this.f69045a = i10;
    }

    public C12076O(int i10, Exception exc) {
        super("installation identity ".concat(AbstractC12077P.m66461a(i10)), exc);
        this.f69045a = i10;
    }
}
