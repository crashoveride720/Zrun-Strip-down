package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16265d2;
import mp.C16340s2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class WxLoginRecord {
    public static final Companion Companion = new Companion(null);
    public final String appId;
    public final String headUrl;
    public final boolean isLoggedIn;
    public final String nickName;
    public final String wxid;

    public /* synthetic */ WxLoginRecord(int i10, String str, String str2, String str3, String str4, boolean z10, C16340s2 c16340s2) {
        if (3 != (i10 & 3)) {
            C16265d2.m82246a(i10, 3, WxLoginRecord$$serializer.INSTANCE.getDescriptor());
        }
        this.wxid = str;
        this.appId = str2;
        if ((i10 & 4) == 0) {
            this.nickName = "";
        } else {
            this.nickName = str3;
        }
        if ((i10 & 8) == 0) {
            this.headUrl = "";
        } else {
            this.headUrl = str4;
        }
        if ((i10 & 16) == 0) {
            this.isLoggedIn = false;
        } else {
            this.isLoggedIn = z10;
        }
    }

    public static /* synthetic */ WxLoginRecord copy$default(WxLoginRecord wxLoginRecord, String str, String str2, String str3, String str4, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = wxLoginRecord.wxid;
        }
        if ((i10 & 2) != 0) {
            str2 = wxLoginRecord.appId;
        }
        if ((i10 & 4) != 0) {
            str3 = wxLoginRecord.nickName;
        }
        if ((i10 & 8) != 0) {
            str4 = wxLoginRecord.headUrl;
        }
        if ((i10 & 16) != 0) {
            z10 = wxLoginRecord.isLoggedIn;
        }
        boolean z11 = z10;
        String str5 = str3;
        return wxLoginRecord.copy(str, str2, str5, str4, z11);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(WxLoginRecord wxLoginRecord, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        interfaceC15833d.mo80917F(interfaceC15559f, 0, wxLoginRecord.wxid);
        interfaceC15833d.mo80917F(interfaceC15559f, 1, wxLoginRecord.appId);
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || !C15526s.m79938b(wxLoginRecord.nickName, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 2, wxLoginRecord.nickName);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || !C15526s.m79938b(wxLoginRecord.headUrl, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 3, wxLoginRecord.headUrl);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 4) || wxLoginRecord.isLoggedIn) {
            interfaceC15833d.mo80915C(interfaceC15559f, 4, wxLoginRecord.isLoggedIn);
        }
    }

    public final String component1() {
        return this.wxid;
    }

    public final String component2() {
        return this.appId;
    }

    public final String component3() {
        return this.nickName;
    }

    public final String component4() {
        return this.headUrl;
    }

    public final boolean component5() {
        return this.isLoggedIn;
    }

    public final WxLoginRecord copy(String str, String str2, String str3, String str4, boolean z10) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new WxLoginRecord(str, str2, str3, str4, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WxLoginRecord)) {
            return false;
        }
        WxLoginRecord wxLoginRecord = (WxLoginRecord) obj;
        return C15526s.m79938b(this.wxid, wxLoginRecord.wxid) && C15526s.m79938b(this.appId, wxLoginRecord.appId) && C15526s.m79938b(this.nickName, wxLoginRecord.nickName) && C15526s.m79938b(this.headUrl, wxLoginRecord.headUrl) && this.isLoggedIn == wxLoginRecord.isLoggedIn;
    }

    public int hashCode() {
        return (((((((this.wxid.hashCode() * 31) + this.appId.hashCode()) * 31) + this.nickName.hashCode()) * 31) + this.headUrl.hashCode()) * 31) + Boolean.hashCode(this.isLoggedIn);
    }

    public String toString() {
        return "WxLoginRecord(wxid=" + this.wxid + ", appId=" + this.appId + ", nickName=" + this.nickName + ", headUrl=" + this.headUrl + ", isLoggedIn=" + this.isLoggedIn + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<WxLoginRecord> serializer() {
            return WxLoginRecord$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public WxLoginRecord(String str, String str2, String str3, String str4, boolean z10) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.wxid = str;
        this.appId = str2;
        this.nickName = str3;
        this.headUrl = str4;
        this.isLoggedIn = z10;
    }

    public /* synthetic */ WxLoginRecord(String str, String str2, String str3, String str4, boolean z10, int i10, C15509j c15509j) {
        this(str, str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? false : z10);
    }
}
