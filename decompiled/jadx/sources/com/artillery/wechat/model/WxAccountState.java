package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class WxAccountState {
    private final String appId;
    private final WxAccountStatus status;
    private final String wxid;

    public /* synthetic */ WxAccountState(WxAccountStatus wxAccountStatus, String str, String str2, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? WxAccountStatus.IDLE : wxAccountStatus, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2);
    }

    public static /* synthetic */ WxAccountState copy$default(WxAccountState wxAccountState, WxAccountStatus wxAccountStatus, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            wxAccountStatus = wxAccountState.status;
        }
        if ((i10 & 2) != 0) {
            str = wxAccountState.wxid;
        }
        if ((i10 & 4) != 0) {
            str2 = wxAccountState.appId;
        }
        return wxAccountState.copy(wxAccountStatus, str, str2);
    }

    public final WxAccountStatus component1() {
        return this.status;
    }

    public final String component2() {
        return this.wxid;
    }

    public final String component3() {
        return this.appId;
    }

    public final WxAccountState copy(WxAccountStatus wxAccountStatus, String str, String str2) {
        wxAccountStatus.getClass();
        str.getClass();
        str2.getClass();
        return new WxAccountState(wxAccountStatus, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WxAccountState)) {
            return false;
        }
        WxAccountState wxAccountState = (WxAccountState) obj;
        return this.status == wxAccountState.status && C15526s.m79938b(this.wxid, wxAccountState.wxid) && C15526s.m79938b(this.appId, wxAccountState.appId);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final WxAccountStatus getStatus() {
        return this.status;
    }

    public final String getWxid() {
        return this.wxid;
    }

    public int hashCode() {
        return (((this.status.hashCode() * 31) + this.wxid.hashCode()) * 31) + this.appId.hashCode();
    }

    public String toString() {
        return "WxAccountState(status=" + this.status + ", wxid=" + this.wxid + ", appId=" + this.appId + ")";
    }

    public WxAccountState(WxAccountStatus wxAccountStatus, String str, String str2) {
        wxAccountStatus.getClass();
        str.getClass();
        str2.getClass();
        this.status = wxAccountStatus;
        this.wxid = str;
        this.appId = str2;
    }

    public WxAccountState() {
        this(null, null, null, 7, null);
    }
}
