package com.zijun.voicelib.conversation;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import p765yn.C20771a0;

/* JADX INFO: loaded from: classes5.dex */
public final class ConversationHistory {
    private final List<ConversationTurn> history;
    private final int maxSize;

    public ConversationHistory(int i10) {
        this.maxSize = i10;
        this.history = new ArrayList();
    }

    public final synchronized void addTurn(ConversationTurn conversationTurn) {
        conversationTurn.getClass();
        this.history.add(conversationTurn);
        if (this.history.size() > this.maxSize) {
            this.history.remove(0);
        }
    }

    public final synchronized void clear() {
        this.history.clear();
    }

    public final synchronized List<ConversationTurn> getHistory() {
        return C20771a0.m97515D0(this.history);
    }

    public final synchronized List<ConversationTurn> getRecentTurns(int i10) {
        int size;
        List<ConversationTurn> list;
        try {
            size = this.history.size();
            list = this.history;
        } catch (Throwable th2) {
            throw th2;
        }
        return i10 >= size ? C20771a0.m97515D0(list) : C20771a0.m97515D0(list.subList(size - i10, size));
    }

    public final synchronized int size() {
        return this.history.size();
    }

    public ConversationHistory() {
        this(0, 1, null);
    }

    public /* synthetic */ ConversationHistory(int i10, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 10 : i10);
    }
}
