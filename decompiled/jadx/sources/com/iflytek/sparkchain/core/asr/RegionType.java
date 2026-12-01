package com.iflytek.sparkchain.core.asr;

import com.iflytek.sparkchain.core.Const;

/* JADX INFO: loaded from: classes4.dex */
public enum RegionType implements Const {
    DEFAULT_TYPE(0),
    SG_TYPE(1),
    EU_TYPE(2),
    CN_LLM_TYPE(3);

    private final int value;

    RegionType(int i10) {
        this.value = i10;
    }

    public static RegionType valueOf(int i10) {
        if (i10 == 2) {
            return EU_TYPE;
        }
        if (i10 == 3) {
            return CN_LLM_TYPE;
        }
        return null;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.value;
    }
}
