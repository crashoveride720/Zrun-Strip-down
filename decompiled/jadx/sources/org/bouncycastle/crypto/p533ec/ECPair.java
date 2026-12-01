package org.bouncycastle.crypto.p533ec;

import org.bouncycastle.math.p539ec.ECPoint;

/* JADX INFO: loaded from: classes5.dex */
public class ECPair {

    /* JADX INFO: renamed from: x */
    private final ECPoint f87942x;

    /* JADX INFO: renamed from: y */
    private final ECPoint f87943y;

    public ECPair(ECPoint eCPoint, ECPoint eCPoint2) {
        this.f87942x = eCPoint;
        this.f87943y = eCPoint2;
    }

    public boolean equals(ECPair eCPair) {
        return eCPair.getX().equals(getX()) && eCPair.getY().equals(getY());
    }

    public ECPoint getX() {
        return this.f87942x;
    }

    public ECPoint getY() {
        return this.f87943y;
    }

    public int hashCode() {
        return this.f87942x.hashCode() + (this.f87943y.hashCode() * 37);
    }

    public boolean equals(Object obj) {
        if (obj instanceof ECPair) {
            return equals((ECPair) obj);
        }
        return false;
    }
}
