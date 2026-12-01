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
public final class SetProxyBody {
    public static final Companion Companion = new Companion(null);
    private final ProxyBody Proxy;
    private final String Wxid;

    public /* synthetic */ SetProxyBody(int i10, ProxyBody proxyBody, String str, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.Proxy = null;
        } else {
            this.Proxy = proxyBody;
        }
        if ((i10 & 2) == 0) {
            this.Wxid = null;
        } else {
            this.Wxid = str;
        }
    }

    public static /* synthetic */ SetProxyBody copy$default(SetProxyBody setProxyBody, ProxyBody proxyBody, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            proxyBody = setProxyBody.Proxy;
        }
        if ((i10 & 2) != 0) {
            str = setProxyBody.Wxid;
        }
        return setProxyBody.copy(proxyBody, str);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(SetProxyBody setProxyBody, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || setProxyBody.Proxy != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, ProxyBody$$serializer.INSTANCE, setProxyBody.Proxy);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 1) && setProxyBody.Wxid == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 1, C16360x2.f85588a, setProxyBody.Wxid);
    }

    public final ProxyBody component1() {
        return this.Proxy;
    }

    public final String component2() {
        return this.Wxid;
    }

    public final SetProxyBody copy(ProxyBody proxyBody, String str) {
        return new SetProxyBody(proxyBody, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SetProxyBody)) {
            return false;
        }
        SetProxyBody setProxyBody = (SetProxyBody) obj;
        return C15526s.m79938b(this.Proxy, setProxyBody.Proxy) && C15526s.m79938b(this.Wxid, setProxyBody.Wxid);
    }

    public final ProxyBody getProxy() {
        return this.Proxy;
    }

    public final String getWxid() {
        return this.Wxid;
    }

    public int hashCode() {
        ProxyBody proxyBody = this.Proxy;
        int iHashCode = (proxyBody == null ? 0 : proxyBody.hashCode()) * 31;
        String str = this.Wxid;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "SetProxyBody(Proxy=" + this.Proxy + ", Wxid=" + this.Wxid + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<SetProxyBody> serializer() {
            return SetProxyBody$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SetProxyBody() {
        this((ProxyBody) null, (String) (0 == true ? 1 : 0), 3, (C15509j) (0 == true ? 1 : 0));
    }

    public SetProxyBody(ProxyBody proxyBody, String str) {
        this.Proxy = proxyBody;
        this.Wxid = str;
    }

    public /* synthetic */ SetProxyBody(ProxyBody proxyBody, String str, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : proxyBody, (i10 & 2) != 0 ? null : str);
    }
}
