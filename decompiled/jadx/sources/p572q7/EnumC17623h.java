package p572q7;

import p447l1.EnumC15606a;

/* JADX INFO: renamed from: q7.h */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC17623h {
    NORMAL,
    MULTIPLY,
    SCREEN,
    OVERLAY,
    DARKEN,
    LIGHTEN,
    COLOR_DODGE,
    COLOR_BURN,
    HARD_LIGHT,
    SOFT_LIGHT,
    DIFFERENCE,
    EXCLUSION,
    HUE,
    SATURATION,
    COLOR,
    LUMINOSITY,
    ADD,
    HARD_MIX;

    /* JADX INFO: renamed from: b */
    public EnumC15606a m86062b() {
        int iOrdinal = ordinal();
        if (iOrdinal == 1) {
            return EnumC15606a.MODULATE;
        }
        if (iOrdinal == 2) {
            return EnumC15606a.SCREEN;
        }
        if (iOrdinal == 3) {
            return EnumC15606a.OVERLAY;
        }
        if (iOrdinal == 4) {
            return EnumC15606a.DARKEN;
        }
        if (iOrdinal == 5) {
            return EnumC15606a.LIGHTEN;
        }
        if (iOrdinal != 16) {
            return null;
        }
        return EnumC15606a.PLUS;
    }
}
