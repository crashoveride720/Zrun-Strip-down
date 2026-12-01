package com.zijun.voicelib.llm;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public final class LlmResult {
    private final String content;
    private final boolean isComplete;
    private final boolean isStreaming;
    private final String sid;
    private final int totalTokens;

    public /* synthetic */ LlmResult(String str, boolean z10, boolean z11, int i10, String str2, int i11, C15509j c15509j) {
        this(str, z10, z11, (i11 & 8) != 0 ? 0 : i10, (i11 & 16) != 0 ? null : str2);
    }

    public static /* synthetic */ LlmResult copy$default(LlmResult llmResult, String str, boolean z10, boolean z11, int i10, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = llmResult.content;
        }
        if ((i11 & 2) != 0) {
            z10 = llmResult.isStreaming;
        }
        if ((i11 & 4) != 0) {
            z11 = llmResult.isComplete;
        }
        if ((i11 & 8) != 0) {
            i10 = llmResult.totalTokens;
        }
        if ((i11 & 16) != 0) {
            str2 = llmResult.sid;
        }
        String str3 = str2;
        boolean z12 = z11;
        return llmResult.copy(str, z10, z12, i10, str3);
    }

    public final String component1() {
        return this.content;
    }

    public final boolean component2() {
        return this.isStreaming;
    }

    public final boolean component3() {
        return this.isComplete;
    }

    public final int component4() {
        return this.totalTokens;
    }

    public final String component5() {
        return this.sid;
    }

    public final LlmResult copy(String str, boolean z10, boolean z11, int i10, String str2) {
        str.getClass();
        return new LlmResult(str, z10, z11, i10, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LlmResult)) {
            return false;
        }
        LlmResult llmResult = (LlmResult) obj;
        return C15526s.m79938b(this.content, llmResult.content) && this.isStreaming == llmResult.isStreaming && this.isComplete == llmResult.isComplete && this.totalTokens == llmResult.totalTokens && C15526s.m79938b(this.sid, llmResult.sid);
    }

    public final String getContent() {
        return this.content;
    }

    public final String getSid() {
        return this.sid;
    }

    public final int getTotalTokens() {
        return this.totalTokens;
    }

    public int hashCode() {
        int iHashCode = ((((((this.content.hashCode() * 31) + Boolean.hashCode(this.isStreaming)) * 31) + Boolean.hashCode(this.isComplete)) * 31) + Integer.hashCode(this.totalTokens)) * 31;
        String str = this.sid;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final boolean isComplete() {
        return this.isComplete;
    }

    public final boolean isStreaming() {
        return this.isStreaming;
    }

    public String toString() {
        return "LlmResult(content=" + this.content + ", isStreaming=" + this.isStreaming + ", isComplete=" + this.isComplete + ", totalTokens=" + this.totalTokens + ", sid=" + this.sid + ")";
    }

    public LlmResult(String str, boolean z10, boolean z11, int i10, String str2) {
        str.getClass();
        this.content = str;
        this.isStreaming = z10;
        this.isComplete = z11;
        this.totalTokens = i10;
        this.sid = str2;
    }
}
