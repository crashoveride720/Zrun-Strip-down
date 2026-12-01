package com.baidu.p055ar.arplay.core.engine.rotate;

/* JADX INFO: loaded from: classes.dex */
public enum Orientation {
    UNKNOWN(-1),
    PORTRAIT(0),
    PORTRAIT_REVERSE(180),
    LANDSCAPE(90),
    LANDSCAPE_REVERSE(-90);

    private int mDegree;

    Orientation(int i10) {
        this.mDegree = i10;
    }

    public static Orientation valueOf(int i10) {
        Orientation orientation = PORTRAIT;
        if (i10 == orientation.getDegree()) {
            return orientation;
        }
        Orientation orientation2 = PORTRAIT_REVERSE;
        if (i10 == orientation2.getDegree()) {
            return orientation2;
        }
        Orientation orientation3 = LANDSCAPE;
        if (i10 == orientation3.getDegree()) {
            return orientation3;
        }
        Orientation orientation4 = LANDSCAPE_REVERSE;
        return i10 == orientation4.getDegree() ? orientation4 : UNKNOWN;
    }

    public int getDegree() {
        return this.mDegree;
    }

    @Override // java.lang.Enum
    public String toString() {
        return String.valueOf(this.mDegree);
    }
}
