package com.artillery.wechat.model;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16272f;
import mp.C16340s2;
import no.InterfaceC16556a;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class MessageSyncData {
    private final List<MsgData> AddMsgs;
    public static final Companion Companion = new Companion(null);
    private static final InterfaceC20227i<InterfaceC14675b<Object>>[] $childSerializers = {C20228j.m95604b(EnumC20229k.PUBLICATION, new InterfaceC16556a() { // from class: com.artillery.wechat.model.a
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return MessageSyncData._childSerializers$_anonymous_();
        }
    })};

    public /* synthetic */ MessageSyncData(int i10, List list, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.AddMsgs = null;
        } else {
            this.AddMsgs = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC14675b _childSerializers$_anonymous_() {
        return new C16272f(MsgData$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MessageSyncData copy$default(MessageSyncData messageSyncData, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = messageSyncData.AddMsgs;
        }
        return messageSyncData.copy(list);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(MessageSyncData messageSyncData, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        InterfaceC20227i<InterfaceC14675b<Object>>[] interfaceC20227iArr = $childSerializers;
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 0) && messageSyncData.AddMsgs == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 0, interfaceC20227iArr[0].getValue(), messageSyncData.AddMsgs);
    }

    public final List<MsgData> component1() {
        return this.AddMsgs;
    }

    public final MessageSyncData copy(List<MsgData> list) {
        return new MessageSyncData(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MessageSyncData) && C15526s.m79938b(this.AddMsgs, ((MessageSyncData) obj).AddMsgs);
    }

    public final List<MsgData> getAddMsgs() {
        return this.AddMsgs;
    }

    public int hashCode() {
        List<MsgData> list = this.AddMsgs;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "MessageSyncData(AddMsgs=" + this.AddMsgs + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<MessageSyncData> serializer() {
            return MessageSyncData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MessageSyncData() {
        this((List) null, 1, (C15509j) (0 == true ? 1 : 0));
    }

    public MessageSyncData(List<MsgData> list) {
        this.AddMsgs = list;
    }

    public /* synthetic */ MessageSyncData(List list, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : list);
    }
}
