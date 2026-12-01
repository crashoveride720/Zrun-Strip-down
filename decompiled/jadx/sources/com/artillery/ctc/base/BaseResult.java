package com.artillery.ctc.base;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class BaseResult {
    public String type;

    public BaseResult(String str) {
        str.getClass();
        this.type = str;
    }

    public static /* synthetic */ BaseResult copy$default(BaseResult baseResult, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = baseResult.type;
        }
        return baseResult.copy(str);
    }

    public final String component1() {
        return this.type;
    }

    public final BaseResult copy(String str) {
        str.getClass();
        return new BaseResult(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BaseResult) && C15526s.m79938b(this.type, ((BaseResult) obj).type);
    }

    public int hashCode() {
        return this.type.hashCode();
    }

    public String toString() {
        return "BaseResult(type=" + this.type + ')';
    }
}
