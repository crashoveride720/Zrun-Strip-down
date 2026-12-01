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
public final class ProxyBody {
    public static final Companion Companion = new Companion(null);
    private final String ProxyIp;
    private final String ProxyPassword;
    private final String ProxyUser;

    public /* synthetic */ ProxyBody(int i10, String str, String str2, String str3, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.ProxyIp = null;
        } else {
            this.ProxyIp = str;
        }
        if ((i10 & 2) == 0) {
            this.ProxyPassword = null;
        } else {
            this.ProxyPassword = str2;
        }
        if ((i10 & 4) == 0) {
            this.ProxyUser = null;
        } else {
            this.ProxyUser = str3;
        }
    }

    public static /* synthetic */ ProxyBody copy$default(ProxyBody proxyBody, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = proxyBody.ProxyIp;
        }
        if ((i10 & 2) != 0) {
            str2 = proxyBody.ProxyPassword;
        }
        if ((i10 & 4) != 0) {
            str3 = proxyBody.ProxyUser;
        }
        return proxyBody.copy(str, str2, str3);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(ProxyBody proxyBody, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || proxyBody.ProxyIp != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16360x2.f85588a, proxyBody.ProxyIp);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || proxyBody.ProxyPassword != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16360x2.f85588a, proxyBody.ProxyPassword);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 2) && proxyBody.ProxyUser == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 2, C16360x2.f85588a, proxyBody.ProxyUser);
    }

    public final String component1() {
        return this.ProxyIp;
    }

    public final String component2() {
        return this.ProxyPassword;
    }

    public final String component3() {
        return this.ProxyUser;
    }

    public final ProxyBody copy(String str, String str2, String str3) {
        return new ProxyBody(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProxyBody)) {
            return false;
        }
        ProxyBody proxyBody = (ProxyBody) obj;
        return C15526s.m79938b(this.ProxyIp, proxyBody.ProxyIp) && C15526s.m79938b(this.ProxyPassword, proxyBody.ProxyPassword) && C15526s.m79938b(this.ProxyUser, proxyBody.ProxyUser);
    }

    public final String getProxyIp() {
        return this.ProxyIp;
    }

    public final String getProxyPassword() {
        return this.ProxyPassword;
    }

    public final String getProxyUser() {
        return this.ProxyUser;
    }

    public int hashCode() {
        String str = this.ProxyIp;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ProxyPassword;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ProxyUser;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "ProxyBody(ProxyIp=" + this.ProxyIp + ", ProxyPassword=" + this.ProxyPassword + ", ProxyUser=" + this.ProxyUser + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<ProxyBody> serializer() {
            return ProxyBody$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public ProxyBody() {
        this((String) null, (String) null, (String) null, 7, (C15509j) null);
    }

    public ProxyBody(String str, String str2, String str3) {
        this.ProxyIp = str;
        this.ProxyPassword = str2;
        this.ProxyUser = str3;
    }

    public /* synthetic */ ProxyBody(String str, String str2, String str3, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }
}
