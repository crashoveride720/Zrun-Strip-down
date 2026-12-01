package com.artillery.wechat.model;

import androidx.annotation.Keep;
import com.baidu.tts.client.SpeechSynthesizer;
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
public final class QueryQRBody {
    public static final Companion Companion = new Companion(null);
    private final String DeviceID;
    private final String DeviceName;
    private final ProxyBody Proxy;
    private final String Type;

    public /* synthetic */ QueryQRBody(int i10, String str, String str2, ProxyBody proxyBody, String str3, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.DeviceID = null;
        } else {
            this.DeviceID = str;
        }
        if ((i10 & 2) == 0) {
            this.DeviceName = null;
        } else {
            this.DeviceName = str2;
        }
        if ((i10 & 4) == 0) {
            this.Proxy = null;
        } else {
            this.Proxy = proxyBody;
        }
        if ((i10 & 8) == 0) {
            this.Type = SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
        } else {
            this.Type = str3;
        }
    }

    public static /* synthetic */ QueryQRBody copy$default(QueryQRBody queryQRBody, String str, String str2, ProxyBody proxyBody, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = queryQRBody.DeviceID;
        }
        if ((i10 & 2) != 0) {
            str2 = queryQRBody.DeviceName;
        }
        if ((i10 & 4) != 0) {
            proxyBody = queryQRBody.Proxy;
        }
        if ((i10 & 8) != 0) {
            str3 = queryQRBody.Type;
        }
        return queryQRBody.copy(str, str2, proxyBody, str3);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(QueryQRBody queryQRBody, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || queryQRBody.DeviceID != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16360x2.f85588a, queryQRBody.DeviceID);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || queryQRBody.DeviceName != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16360x2.f85588a, queryQRBody.DeviceName);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || queryQRBody.Proxy != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 2, ProxyBody$$serializer.INSTANCE, queryQRBody.Proxy);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 3) && C15526s.m79938b(queryQRBody.Type, SpeechSynthesizer.REQUEST_HTTP_DNS_ON)) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 3, C16360x2.f85588a, queryQRBody.Type);
    }

    public final String component1() {
        return this.DeviceID;
    }

    public final String component2() {
        return this.DeviceName;
    }

    public final ProxyBody component3() {
        return this.Proxy;
    }

    public final String component4() {
        return this.Type;
    }

    public final QueryQRBody copy(String str, String str2, ProxyBody proxyBody, String str3) {
        return new QueryQRBody(str, str2, proxyBody, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryQRBody)) {
            return false;
        }
        QueryQRBody queryQRBody = (QueryQRBody) obj;
        return C15526s.m79938b(this.DeviceID, queryQRBody.DeviceID) && C15526s.m79938b(this.DeviceName, queryQRBody.DeviceName) && C15526s.m79938b(this.Proxy, queryQRBody.Proxy) && C15526s.m79938b(this.Type, queryQRBody.Type);
    }

    public final String getDeviceID() {
        return this.DeviceID;
    }

    public final String getDeviceName() {
        return this.DeviceName;
    }

    public final ProxyBody getProxy() {
        return this.Proxy;
    }

    public final String getType() {
        return this.Type;
    }

    public int hashCode() {
        String str = this.DeviceID;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.DeviceName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ProxyBody proxyBody = this.Proxy;
        int iHashCode3 = (iHashCode2 + (proxyBody == null ? 0 : proxyBody.hashCode())) * 31;
        String str3 = this.Type;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "QueryQRBody(DeviceID=" + this.DeviceID + ", DeviceName=" + this.DeviceName + ", Proxy=" + this.Proxy + ", Type=" + this.Type + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<QueryQRBody> serializer() {
            return QueryQRBody$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public QueryQRBody() {
        this((String) null, (String) null, (ProxyBody) null, (String) null, 15, (C15509j) null);
    }

    public QueryQRBody(String str, String str2, ProxyBody proxyBody, String str3) {
        this.DeviceID = str;
        this.DeviceName = str2;
        this.Proxy = proxyBody;
        this.Type = str3;
    }

    public /* synthetic */ QueryQRBody(String str, String str2, ProxyBody proxyBody, String str3, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : proxyBody, (i10 & 8) != 0 ? SpeechSynthesizer.REQUEST_HTTP_DNS_ON : str3);
    }
}
