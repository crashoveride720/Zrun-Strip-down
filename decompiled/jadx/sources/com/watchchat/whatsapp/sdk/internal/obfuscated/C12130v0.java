package com.watchchat.whatsapp.sdk.internal.obfuscated;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.v0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C12130v0 {

    /* JADX INFO: renamed from: a */
    public final boolean f69149a;

    /* JADX INFO: renamed from: b */
    public final int f69150b;

    /* JADX INFO: renamed from: c */
    public final int f69151c;

    /* JADX INFO: renamed from: d */
    public final List f69152d;

    public C12130v0(boolean z10, int i10, ArrayList arrayList) {
        this.f69149a = z10;
        this.f69150b = i10;
        this.f69152d = Collections.unmodifiableList(arrayList);
        this.f69151c = arrayList.size();
    }
}
