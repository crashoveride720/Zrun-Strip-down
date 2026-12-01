package org.bouncycastle.math.p539ec;

/* JADX INFO: loaded from: classes5.dex */
public interface ECLookupTable {
    int getSize();

    ECPoint lookup(int i10);

    ECPoint lookupVar(int i10);
}
