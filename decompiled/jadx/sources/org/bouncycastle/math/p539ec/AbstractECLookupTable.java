package org.bouncycastle.math.p539ec;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractECLookupTable implements ECLookupTable {
    @Override // org.bouncycastle.math.p539ec.ECLookupTable
    public ECPoint lookupVar(int i10) {
        return lookup(i10);
    }
}
