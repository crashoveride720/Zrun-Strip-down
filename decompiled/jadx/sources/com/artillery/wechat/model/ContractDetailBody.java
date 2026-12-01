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
public final class ContractDetailBody {
    public static final Companion Companion = new Companion(null);
    private final String ChatRoom;
    private final String Towxids;
    private final String Wxid;

    public /* synthetic */ ContractDetailBody(int i10, String str, String str2, String str3, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.ChatRoom = null;
        } else {
            this.ChatRoom = str;
        }
        if ((i10 & 2) == 0) {
            this.Towxids = null;
        } else {
            this.Towxids = str2;
        }
        if ((i10 & 4) == 0) {
            this.Wxid = null;
        } else {
            this.Wxid = str3;
        }
    }

    public static /* synthetic */ ContractDetailBody copy$default(ContractDetailBody contractDetailBody, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = contractDetailBody.ChatRoom;
        }
        if ((i10 & 2) != 0) {
            str2 = contractDetailBody.Towxids;
        }
        if ((i10 & 4) != 0) {
            str3 = contractDetailBody.Wxid;
        }
        return contractDetailBody.copy(str, str2, str3);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(ContractDetailBody contractDetailBody, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || contractDetailBody.ChatRoom != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16360x2.f85588a, contractDetailBody.ChatRoom);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || contractDetailBody.Towxids != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16360x2.f85588a, contractDetailBody.Towxids);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 2) && contractDetailBody.Wxid == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 2, C16360x2.f85588a, contractDetailBody.Wxid);
    }

    public final String component1() {
        return this.ChatRoom;
    }

    public final String component2() {
        return this.Towxids;
    }

    public final String component3() {
        return this.Wxid;
    }

    public final ContractDetailBody copy(String str, String str2, String str3) {
        return new ContractDetailBody(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContractDetailBody)) {
            return false;
        }
        ContractDetailBody contractDetailBody = (ContractDetailBody) obj;
        return C15526s.m79938b(this.ChatRoom, contractDetailBody.ChatRoom) && C15526s.m79938b(this.Towxids, contractDetailBody.Towxids) && C15526s.m79938b(this.Wxid, contractDetailBody.Wxid);
    }

    public final String getChatRoom() {
        return this.ChatRoom;
    }

    public final String getTowxids() {
        return this.Towxids;
    }

    public final String getWxid() {
        return this.Wxid;
    }

    public int hashCode() {
        String str = this.ChatRoom;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.Towxids;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.Wxid;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "ContractDetailBody(ChatRoom=" + this.ChatRoom + ", Towxids=" + this.Towxids + ", Wxid=" + this.Wxid + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<ContractDetailBody> serializer() {
            return ContractDetailBody$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public ContractDetailBody() {
        this((String) null, (String) null, (String) null, 7, (C15509j) null);
    }

    public ContractDetailBody(String str, String str2, String str3) {
        this.ChatRoom = str;
        this.Towxids = str2;
        this.Wxid = str3;
    }

    public /* synthetic */ ContractDetailBody(String str, String str2, String str3, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }
}
