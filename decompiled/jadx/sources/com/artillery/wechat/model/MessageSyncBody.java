package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16340s2;
import mp.C16354w0;
import mp.C16360x2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class MessageSyncBody {
    public static final Companion Companion = new Companion(null);
    private final Integer Scene;
    private final String Synckey;
    private final String Wxid;

    public /* synthetic */ MessageSyncBody(int i10, String str, Integer num, String str2, C16340s2 c16340s2) {
        this.Wxid = (i10 & 1) == 0 ? null : str;
        if ((i10 & 2) == 0) {
            this.Scene = 0;
        } else {
            this.Scene = num;
        }
        if ((i10 & 4) == 0) {
            this.Synckey = "";
        } else {
            this.Synckey = str2;
        }
    }

    public static /* synthetic */ MessageSyncBody copy$default(MessageSyncBody messageSyncBody, String str, Integer num, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = messageSyncBody.Wxid;
        }
        if ((i10 & 2) != 0) {
            num = messageSyncBody.Scene;
        }
        if ((i10 & 4) != 0) {
            str2 = messageSyncBody.Synckey;
        }
        return messageSyncBody.copy(str, num, str2);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(MessageSyncBody messageSyncBody, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        Integer num;
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || messageSyncBody.Wxid != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16360x2.f85588a, messageSyncBody.Wxid);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || (num = messageSyncBody.Scene) == null || num.intValue() != 0) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16354w0.f85579a, messageSyncBody.Scene);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 2) && C15526s.m79938b(messageSyncBody.Synckey, "")) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 2, C16360x2.f85588a, messageSyncBody.Synckey);
    }

    public final String component1() {
        return this.Wxid;
    }

    public final Integer component2() {
        return this.Scene;
    }

    public final String component3() {
        return this.Synckey;
    }

    public final MessageSyncBody copy(String str, Integer num, String str2) {
        return new MessageSyncBody(str, num, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MessageSyncBody)) {
            return false;
        }
        MessageSyncBody messageSyncBody = (MessageSyncBody) obj;
        return C15526s.m79938b(this.Wxid, messageSyncBody.Wxid) && C15526s.m79938b(this.Scene, messageSyncBody.Scene) && C15526s.m79938b(this.Synckey, messageSyncBody.Synckey);
    }

    public final Integer getScene() {
        return this.Scene;
    }

    public final String getSynckey() {
        return this.Synckey;
    }

    public final String getWxid() {
        return this.Wxid;
    }

    public int hashCode() {
        String str = this.Wxid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.Scene;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.Synckey;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "MessageSyncBody(Wxid=" + this.Wxid + ", Scene=" + this.Scene + ", Synckey=" + this.Synckey + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<MessageSyncBody> serializer() {
            return MessageSyncBody$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public MessageSyncBody() {
        this((String) null, (Integer) null, (String) null, 7, (C15509j) null);
    }

    public MessageSyncBody(String str, Integer num, String str2) {
        this.Wxid = str;
        this.Scene = num;
        this.Synckey = str2;
    }

    public /* synthetic */ MessageSyncBody(String str, Integer num, String str2, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? 0 : num, (i10 & 4) != 0 ? "" : str2);
    }
}
