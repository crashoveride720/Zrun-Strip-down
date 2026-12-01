package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16340s2;
import mp.C16360x2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class LoginQrCodeBody {
    public static final Companion Companion = new Companion(null);
    private final String appId;
    private final String proxyIp;
    private final String regionId;
    private final String type;

    public /* synthetic */ LoginQrCodeBody(int i10, String str, String str2, String str3, String str4, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.appId = null;
        } else {
            this.appId = str;
        }
        if ((i10 & 2) == 0) {
            this.proxyIp = null;
        } else {
            this.proxyIp = str2;
        }
        if ((i10 & 4) == 0) {
            this.regionId = "";
        } else {
            this.regionId = str3;
        }
        if ((i10 & 8) == 0) {
            this.type = "mac";
        } else {
            this.type = str4;
        }
    }

    public static /* synthetic */ LoginQrCodeBody copy$default(LoginQrCodeBody loginQrCodeBody, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = loginQrCodeBody.appId;
        }
        if ((i10 & 2) != 0) {
            str2 = loginQrCodeBody.proxyIp;
        }
        if ((i10 & 4) != 0) {
            str3 = loginQrCodeBody.regionId;
        }
        if ((i10 & 8) != 0) {
            str4 = loginQrCodeBody.type;
        }
        return loginQrCodeBody.copy(str, str2, str3, str4);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(LoginQrCodeBody loginQrCodeBody, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || loginQrCodeBody.appId != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16360x2.f85588a, loginQrCodeBody.appId);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || loginQrCodeBody.proxyIp != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16360x2.f85588a, loginQrCodeBody.proxyIp);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || !C15526s.m79938b(loginQrCodeBody.regionId, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 2, loginQrCodeBody.regionId);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 3) && C15526s.m79938b(loginQrCodeBody.type, "mac")) {
            return;
        }
        interfaceC15833d.mo80917F(interfaceC15559f, 3, loginQrCodeBody.type);
    }

    public final String component1() {
        return this.appId;
    }

    public final String component2() {
        return this.proxyIp;
    }

    public final String component3() {
        return this.regionId;
    }

    public final String component4() {
        return this.type;
    }

    public final LoginQrCodeBody copy(String str, String str2, String str3, String str4) {
        str3.getClass();
        str4.getClass();
        return new LoginQrCodeBody(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginQrCodeBody)) {
            return false;
        }
        LoginQrCodeBody loginQrCodeBody = (LoginQrCodeBody) obj;
        return C15526s.m79938b(this.appId, loginQrCodeBody.appId) && C15526s.m79938b(this.proxyIp, loginQrCodeBody.proxyIp) && C15526s.m79938b(this.regionId, loginQrCodeBody.regionId) && C15526s.m79938b(this.type, loginQrCodeBody.type);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getProxyIp() {
        return this.proxyIp;
    }

    public final String getRegionId() {
        return this.regionId;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.appId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.proxyIp;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.regionId.hashCode()) * 31) + this.type.hashCode();
    }

    public String toString() {
        return "LoginQrCodeBody(appId=" + this.appId + ", proxyIp=" + this.proxyIp + ", regionId=" + this.regionId + ", type=" + this.type + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<LoginQrCodeBody> serializer() {
            return LoginQrCodeBody$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public LoginQrCodeBody() {
        this((String) null, (String) null, (String) null, (String) null, 15, (C15509j) null);
    }

    public LoginQrCodeBody(String str, String str2, String str3, String str4) {
        str3.getClass();
        str4.getClass();
        this.appId = str;
        this.proxyIp = str2;
        this.regionId = str3;
        this.type = str4;
    }

    public /* synthetic */ LoginQrCodeBody(String str, String str2, String str3, String str4, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "mac" : str4);
    }
}
