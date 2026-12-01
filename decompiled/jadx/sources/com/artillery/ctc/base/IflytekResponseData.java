package com.artillery.ctc.base;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class IflytekResponseData {
    private final int code;
    private final IflytekData data;
    private final String message;
    private final String sid;
    private final String tid;

    public /* synthetic */ IflytekResponseData(int i10, String str, String str2, IflytekData iflytekData, String str3, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? "" : str, (i11 & 4) != 0 ? "" : str2, (i11 & 8) != 0 ? new IflytekData(0, null, 3, null) : iflytekData, (i11 & 16) != 0 ? "" : str3);
    }

    public static /* synthetic */ IflytekResponseData copy$default(IflytekResponseData iflytekResponseData, int i10, String str, String str2, IflytekData iflytekData, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = iflytekResponseData.code;
        }
        if ((i11 & 2) != 0) {
            str = iflytekResponseData.message;
        }
        if ((i11 & 4) != 0) {
            str2 = iflytekResponseData.sid;
        }
        if ((i11 & 8) != 0) {
            iflytekData = iflytekResponseData.data;
        }
        if ((i11 & 16) != 0) {
            str3 = iflytekResponseData.tid;
        }
        String str4 = str3;
        String str5 = str2;
        return iflytekResponseData.copy(i10, str, str5, iflytekData, str4);
    }

    public final int component1() {
        return this.code;
    }

    public final String component2() {
        return this.message;
    }

    public final String component3() {
        return this.sid;
    }

    public final IflytekData component4() {
        return this.data;
    }

    public final String component5() {
        return this.tid;
    }

    public final IflytekResponseData copy(int i10, String str, String str2, IflytekData iflytekData, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new IflytekResponseData(i10, str, str2, iflytekData, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IflytekResponseData)) {
            return false;
        }
        IflytekResponseData iflytekResponseData = (IflytekResponseData) obj;
        return this.code == iflytekResponseData.code && C15526s.m79938b(this.message, iflytekResponseData.message) && C15526s.m79938b(this.sid, iflytekResponseData.sid) && C15526s.m79938b(this.data, iflytekResponseData.data) && C15526s.m79938b(this.tid, iflytekResponseData.tid);
    }

    public final int getCode() {
        return this.code;
    }

    public final IflytekData getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getSid() {
        return this.sid;
    }

    public final String getTid() {
        return this.tid;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.code) * 31) + this.message.hashCode()) * 31) + this.sid.hashCode()) * 31;
        IflytekData iflytekData = this.data;
        return ((iHashCode + (iflytekData == null ? 0 : iflytekData.hashCode())) * 31) + this.tid.hashCode();
    }

    public String toString() {
        return "IflytekResponseData(code=" + this.code + ", message=" + this.message + ", sid=" + this.sid + ", data=" + this.data + ", tid=" + this.tid + ')';
    }

    public IflytekResponseData(int i10, String str, String str2, IflytekData iflytekData, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.code = i10;
        this.message = str;
        this.sid = str2;
        this.data = iflytekData;
        this.tid = str3;
    }

    public IflytekResponseData() {
        this(0, null, null, null, null, 31, null);
    }
}
