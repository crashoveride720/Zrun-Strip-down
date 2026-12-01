package com.google.android.gms.internal.consent_sdk;

import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;
import p614rp.C18227h;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.l2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9960l2 implements Iterable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CharSequence f61910a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C10000n2 f61911b;

    public C9960l2(C10000n2 c10000n2, CharSequence charSequence) {
        this.f61910a = charSequence;
        Objects.requireNonNull(c10000n2);
        this.f61911b = c10000n2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return C10000n2.m59214c(this.f61911b, this.f61910a);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        Iterator it = iterator();
        try {
            if (it.hasNext()) {
                sb2.append(C9881h2.m59108a(it.next(), ", "));
                while (it.hasNext()) {
                    sb2.append((CharSequence) ", ");
                    sb2.append(C9881h2.m59108a(it.next(), ", "));
                }
            }
            sb2.append(']');
            return sb2.toString();
        } catch (IOException e10) {
            C18227h.m88594a(e10);
            return null;
        }
    }
}
