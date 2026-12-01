package com.baidu.navisdk;

/* JADX INFO: renamed from: com.baidu.navisdk.m */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC4863m {
    INVALID(Integer.MIN_VALUE),
    UI(3001),
    UI_DATA(3002),
    BRULE(3003);


    /* JADX INFO: renamed from: a */
    private int f22914a;

    EnumC4863m(int i10) {
        this.f22914a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC4863m m21994a(int i10) {
        for (EnumC4863m enumC4863m : values()) {
            if (enumC4863m.m21995a() == i10) {
                return enumC4863m;
            }
        }
        return INVALID;
    }

    /* JADX INFO: renamed from: a */
    public int m21995a() {
        return this.f22914a;
    }
}
