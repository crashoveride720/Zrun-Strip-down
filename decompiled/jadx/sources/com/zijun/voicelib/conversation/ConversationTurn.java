package com.zijun.voicelib.conversation;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public final class ConversationTurn {
    private final String assistantMessage;
    private final long timestamp;
    private final String userMessage;

    public ConversationTurn(String str, String str2, long j10) {
        str.getClass();
        str2.getClass();
        this.userMessage = str;
        this.assistantMessage = str2;
        this.timestamp = j10;
    }

    public static /* synthetic */ ConversationTurn copy$default(ConversationTurn conversationTurn, String str, String str2, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = conversationTurn.userMessage;
        }
        if ((i10 & 2) != 0) {
            str2 = conversationTurn.assistantMessage;
        }
        if ((i10 & 4) != 0) {
            j10 = conversationTurn.timestamp;
        }
        return conversationTurn.copy(str, str2, j10);
    }

    public final String component1() {
        return this.userMessage;
    }

    public final String component2() {
        return this.assistantMessage;
    }

    public final long component3() {
        return this.timestamp;
    }

    public final ConversationTurn copy(String str, String str2, long j10) {
        str.getClass();
        str2.getClass();
        return new ConversationTurn(str, str2, j10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationTurn)) {
            return false;
        }
        ConversationTurn conversationTurn = (ConversationTurn) obj;
        return C15526s.m79938b(this.userMessage, conversationTurn.userMessage) && C15526s.m79938b(this.assistantMessage, conversationTurn.assistantMessage) && this.timestamp == conversationTurn.timestamp;
    }

    public final String getAssistantMessage() {
        return this.assistantMessage;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getUserMessage() {
        return this.userMessage;
    }

    public int hashCode() {
        return (((this.userMessage.hashCode() * 31) + this.assistantMessage.hashCode()) * 31) + Long.hashCode(this.timestamp);
    }

    public String toString() {
        return "ConversationTurn(userMessage=" + this.userMessage + ", assistantMessage=" + this.assistantMessage + ", timestamp=" + this.timestamp + ")";
    }

    public /* synthetic */ ConversationTurn(String str, String str2, long j10, int i10, C15509j c15509j) {
        this(str, str2, (i10 & 4) != 0 ? System.currentTimeMillis() : j10);
    }
}
