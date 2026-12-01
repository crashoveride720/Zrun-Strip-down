package com.artillery.ctc.base;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class ChatResponseResult {
    private final ChatResponseAnswer data;
    private final int ended;
    private final String path;
    private final String qid;
    private final String type;

    public /* synthetic */ ChatResponseResult(String str, String str2, String str3, ChatResponseAnswer chatResponseAnswer, int i10, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? "" : str3, (i11 & 8) != 0 ? new ChatResponseAnswer(null, null, 0, 7, null) : chatResponseAnswer, (i11 & 16) != 0 ? 0 : i10);
    }

    public static /* synthetic */ ChatResponseResult copy$default(ChatResponseResult chatResponseResult, String str, String str2, String str3, ChatResponseAnswer chatResponseAnswer, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = chatResponseResult.type;
        }
        if ((i11 & 2) != 0) {
            str2 = chatResponseResult.path;
        }
        if ((i11 & 4) != 0) {
            str3 = chatResponseResult.qid;
        }
        if ((i11 & 8) != 0) {
            chatResponseAnswer = chatResponseResult.data;
        }
        if ((i11 & 16) != 0) {
            i10 = chatResponseResult.ended;
        }
        int i12 = i10;
        String str4 = str3;
        return chatResponseResult.copy(str, str2, str4, chatResponseAnswer, i12);
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.path;
    }

    public final String component3() {
        return this.qid;
    }

    public final ChatResponseAnswer component4() {
        return this.data;
    }

    public final int component5() {
        return this.ended;
    }

    public final ChatResponseResult copy(String str, String str2, String str3, ChatResponseAnswer chatResponseAnswer, int i10) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new ChatResponseResult(str, str2, str3, chatResponseAnswer, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatResponseResult)) {
            return false;
        }
        ChatResponseResult chatResponseResult = (ChatResponseResult) obj;
        return C15526s.m79938b(this.type, chatResponseResult.type) && C15526s.m79938b(this.path, chatResponseResult.path) && C15526s.m79938b(this.qid, chatResponseResult.qid) && C15526s.m79938b(this.data, chatResponseResult.data) && this.ended == chatResponseResult.ended;
    }

    public final ChatResponseAnswer getData() {
        return this.data;
    }

    public final int getEnded() {
        return this.ended;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getQid() {
        return this.qid;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((this.type.hashCode() * 31) + this.path.hashCode()) * 31) + this.qid.hashCode()) * 31;
        ChatResponseAnswer chatResponseAnswer = this.data;
        return ((iHashCode + (chatResponseAnswer == null ? 0 : chatResponseAnswer.hashCode())) * 31) + Integer.hashCode(this.ended);
    }

    public String toString() {
        return "ChatResponseResult(type=" + this.type + ", path=" + this.path + ", qid=" + this.qid + ", data=" + this.data + ", ended=" + this.ended + ')';
    }

    public ChatResponseResult(String str, String str2, String str3, ChatResponseAnswer chatResponseAnswer, int i10) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.type = str;
        this.path = str2;
        this.qid = str3;
        this.data = chatResponseAnswer;
        this.ended = i10;
    }

    public ChatResponseResult() {
        this(null, null, null, null, 0, 31, null);
    }
}
