package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class InitNotice {
    private final Boolean isSuccess;
    private final String msg;
    private final String uuid;

    public /* synthetic */ InitNotice(String str, Boolean bool, String str2, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? null : str2);
    }

    public static /* synthetic */ InitNotice copy$default(InitNotice initNotice, String str, Boolean bool, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = initNotice.uuid;
        }
        if ((i10 & 2) != 0) {
            bool = initNotice.isSuccess;
        }
        if ((i10 & 4) != 0) {
            str2 = initNotice.msg;
        }
        return initNotice.copy(str, bool, str2);
    }

    public final String component1() {
        return this.uuid;
    }

    public final Boolean component2() {
        return this.isSuccess;
    }

    public final String component3() {
        return this.msg;
    }

    public final InitNotice copy(String str, Boolean bool, String str2) {
        return new InitNotice(str, bool, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InitNotice)) {
            return false;
        }
        InitNotice initNotice = (InitNotice) obj;
        return C15526s.m79938b(this.uuid, initNotice.uuid) && C15526s.m79938b(this.isSuccess, initNotice.isSuccess) && C15526s.m79938b(this.msg, initNotice.msg);
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        String str = this.uuid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isSuccess;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.msg;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final Boolean isSuccess() {
        return this.isSuccess;
    }

    public String toString() {
        return "InitNotice(uuid=" + this.uuid + ", isSuccess=" + this.isSuccess + ", msg=" + this.msg + ")";
    }

    public InitNotice(String str, Boolean bool, String str2) {
        this.uuid = str;
        this.isSuccess = bool;
        this.msg = str2;
    }

    public InitNotice() {
        this(null, null, null, 7, null);
    }
}
