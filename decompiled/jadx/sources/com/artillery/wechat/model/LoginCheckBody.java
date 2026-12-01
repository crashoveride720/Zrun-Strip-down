package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16265d2;
import mp.C16340s2;
import mp.C16360x2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class LoginCheckBody {
    public static final Companion Companion = new Companion(null);
    private final String appId;
    private final boolean autoSliding;
    private final String proxyIp;
    private final String uuid;

    public /* synthetic */ LoginCheckBody(int i10, String str, String str2, boolean z10, String str3, C16340s2 c16340s2) {
        if (7 != (i10 & 7)) {
            C16265d2.m82246a(i10, 7, LoginCheckBody$$serializer.INSTANCE.getDescriptor());
        }
        this.appId = str;
        this.uuid = str2;
        this.autoSliding = z10;
        if ((i10 & 8) == 0) {
            this.proxyIp = null;
        } else {
            this.proxyIp = str3;
        }
    }

    public static /* synthetic */ LoginCheckBody copy$default(LoginCheckBody loginCheckBody, String str, String str2, boolean z10, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = loginCheckBody.appId;
        }
        if ((i10 & 2) != 0) {
            str2 = loginCheckBody.uuid;
        }
        if ((i10 & 4) != 0) {
            z10 = loginCheckBody.autoSliding;
        }
        if ((i10 & 8) != 0) {
            str3 = loginCheckBody.proxyIp;
        }
        return loginCheckBody.copy(str, str2, z10, str3);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(LoginCheckBody loginCheckBody, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        interfaceC15833d.mo80917F(interfaceC15559f, 0, loginCheckBody.appId);
        interfaceC15833d.mo80917F(interfaceC15559f, 1, loginCheckBody.uuid);
        interfaceC15833d.mo80915C(interfaceC15559f, 2, loginCheckBody.autoSliding);
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 3) && loginCheckBody.proxyIp == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 3, C16360x2.f85588a, loginCheckBody.proxyIp);
    }

    public final String component1() {
        return this.appId;
    }

    public final String component2() {
        return this.uuid;
    }

    public final boolean component3() {
        return this.autoSliding;
    }

    public final String component4() {
        return this.proxyIp;
    }

    public final LoginCheckBody copy(String str, String str2, boolean z10, String str3) {
        str.getClass();
        str2.getClass();
        return new LoginCheckBody(str, str2, z10, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginCheckBody)) {
            return false;
        }
        LoginCheckBody loginCheckBody = (LoginCheckBody) obj;
        return C15526s.m79938b(this.appId, loginCheckBody.appId) && C15526s.m79938b(this.uuid, loginCheckBody.uuid) && this.autoSliding == loginCheckBody.autoSliding && C15526s.m79938b(this.proxyIp, loginCheckBody.proxyIp);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final boolean getAutoSliding() {
        return this.autoSliding;
    }

    public final String getProxyIp() {
        return this.proxyIp;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        int iHashCode = ((((this.appId.hashCode() * 31) + this.uuid.hashCode()) * 31) + Boolean.hashCode(this.autoSliding)) * 31;
        String str = this.proxyIp;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LoginCheckBody(appId=" + this.appId + ", uuid=" + this.uuid + ", autoSliding=" + this.autoSliding + ", proxyIp=" + this.proxyIp + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<LoginCheckBody> serializer() {
            return LoginCheckBody$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public LoginCheckBody(String str, String str2, boolean z10, String str3) {
        str.getClass();
        str2.getClass();
        this.appId = str;
        this.uuid = str2;
        this.autoSliding = z10;
        this.proxyIp = str3;
    }

    public /* synthetic */ LoginCheckBody(String str, String str2, boolean z10, String str3, int i10, C15509j c15509j) {
        this(str, str2, z10, (i10 & 8) != 0 ? null : str3);
    }
}
