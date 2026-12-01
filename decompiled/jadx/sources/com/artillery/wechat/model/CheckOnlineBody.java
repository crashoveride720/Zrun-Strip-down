package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import mp.C16265d2;
import mp.C16340s2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class CheckOnlineBody {
    public static final Companion Companion = new Companion(null);
    private final String appId;

    public /* synthetic */ CheckOnlineBody(int i10, String str, C16340s2 c16340s2) {
        if (1 != (i10 & 1)) {
            C16265d2.m82246a(i10, 1, CheckOnlineBody$$serializer.INSTANCE.getDescriptor());
        }
        this.appId = str;
    }

    public static /* synthetic */ CheckOnlineBody copy$default(CheckOnlineBody checkOnlineBody, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = checkOnlineBody.appId;
        }
        return checkOnlineBody.copy(str);
    }

    public final String component1() {
        return this.appId;
    }

    public final CheckOnlineBody copy(String str) {
        str.getClass();
        return new CheckOnlineBody(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CheckOnlineBody) && C15526s.m79938b(this.appId, ((CheckOnlineBody) obj).appId);
    }

    public final String getAppId() {
        return this.appId;
    }

    public int hashCode() {
        return this.appId.hashCode();
    }

    public String toString() {
        return "CheckOnlineBody(appId=" + this.appId + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<CheckOnlineBody> serializer() {
            return CheckOnlineBody$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public CheckOnlineBody(String str) {
        str.getClass();
        this.appId = str;
    }
}
