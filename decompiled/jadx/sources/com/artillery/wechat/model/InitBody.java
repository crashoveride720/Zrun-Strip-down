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
public final class InitBody {
    public static final Companion Companion = new Companion(null);
    public final String channle;
    public final String mac;
    public final String type;

    public /* synthetic */ InitBody(int i10, String str, String str2, String str3, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.mac = null;
        } else {
            this.mac = str;
        }
        if ((i10 & 2) == 0) {
            this.channle = null;
        } else {
            this.channle = str2;
        }
        if ((i10 & 4) == 0) {
            this.type = ResultKt.QUERY_DEVICE_TYPE;
        } else {
            this.type = str3;
        }
    }

    public static /* synthetic */ InitBody copy$default(InitBody initBody, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = initBody.mac;
        }
        if ((i10 & 2) != 0) {
            str2 = initBody.channle;
        }
        if ((i10 & 4) != 0) {
            str3 = initBody.type;
        }
        return initBody.copy(str, str2, str3);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(InitBody initBody, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || initBody.mac != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16360x2.f85588a, initBody.mac);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || initBody.channle != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16360x2.f85588a, initBody.channle);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 2) && C15526s.m79938b(initBody.type, ResultKt.QUERY_DEVICE_TYPE)) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 2, C16360x2.f85588a, initBody.type);
    }

    public final String component1() {
        return this.mac;
    }

    public final String component2() {
        return this.channle;
    }

    public final String component3() {
        return this.type;
    }

    public final InitBody copy(String str, String str2, String str3) {
        return new InitBody(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InitBody)) {
            return false;
        }
        InitBody initBody = (InitBody) obj;
        return C15526s.m79938b(this.mac, initBody.mac) && C15526s.m79938b(this.channle, initBody.channle) && C15526s.m79938b(this.type, initBody.type);
    }

    public int hashCode() {
        String str = this.mac;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.channle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.type;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "InitBody(mac=" + this.mac + ", channle=" + this.channle + ", type=" + this.type + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<InitBody> serializer() {
            return InitBody$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public InitBody(String str) {
        this(str, (String) null, (String) null, 6, (C15509j) null);
    }

    public InitBody(String str, String str2) {
        this(str, str2, (String) null, 4, (C15509j) null);
    }

    public InitBody() {
        this((String) null, (String) null, (String) null, 7, (C15509j) null);
    }

    public InitBody(String str, String str2, String str3) {
        this.mac = str;
        this.channle = str2;
        this.type = str3;
    }

    public /* synthetic */ InitBody(String str, String str2, String str3, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? ResultKt.QUERY_DEVICE_TYPE : str3);
    }
}
