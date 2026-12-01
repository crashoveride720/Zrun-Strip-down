package com.google.android.gms.common.internal;

import android.content.Context;
import android.util.SparseIntArray;
import com.google.android.gms.common.C8648d;
import com.google.android.gms.common.api.C8623a;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.a0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8664a0 {

    /* JADX INFO: renamed from: a */
    public final SparseIntArray f42262a = new SparseIntArray();

    /* JADX INFO: renamed from: b */
    public C8648d f42263b;

    public C8664a0(C8648d c8648d) {
        C8690k.m45797i(c8648d);
        this.f42263b = c8648d;
    }

    /* JADX INFO: renamed from: a */
    public final int m45684a(Context context, int i10) {
        return this.f42262a.get(i10, -1);
    }

    /* JADX INFO: renamed from: b */
    public final int m45685b(Context context, C8623a.f fVar) {
        C8690k.m45797i(context);
        C8690k.m45797i(fVar);
        int iMo45649h = 0;
        if (!fVar.m45608c()) {
            return 0;
        }
        int iM45613i = fVar.m45613i();
        int iM45684a = m45684a(context, iM45613i);
        if (iM45684a != -1) {
            return iM45684a;
        }
        int i10 = 0;
        while (true) {
            if (i10 >= this.f42262a.size()) {
                iMo45649h = -1;
                break;
            }
            int iKeyAt = this.f42262a.keyAt(i10);
            if (iKeyAt > iM45613i && this.f42262a.get(iKeyAt) == 0) {
                break;
            }
            i10++;
        }
        if (iMo45649h == -1) {
            iMo45649h = this.f42263b.mo45649h(context, iM45613i);
        }
        this.f42262a.put(iM45613i, iMo45649h);
        return iMo45649h;
    }

    /* JADX INFO: renamed from: c */
    public final void m45686c() {
        this.f42262a.clear();
    }
}
