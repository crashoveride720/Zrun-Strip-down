package com.artillery.ctc.base;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class ChatResponseAnswer {
    private final String answer;
    private final int index;
    private final String part;

    public /* synthetic */ ChatResponseAnswer(String str, String str2, int i10, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? 0 : i10);
    }

    public static /* synthetic */ ChatResponseAnswer copy$default(ChatResponseAnswer chatResponseAnswer, String str, String str2, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = chatResponseAnswer.answer;
        }
        if ((i11 & 2) != 0) {
            str2 = chatResponseAnswer.part;
        }
        if ((i11 & 4) != 0) {
            i10 = chatResponseAnswer.index;
        }
        return chatResponseAnswer.copy(str, str2, i10);
    }

    public final String component1() {
        return this.answer;
    }

    public final String component2() {
        return this.part;
    }

    public final int component3() {
        return this.index;
    }

    public final ChatResponseAnswer copy(String str, String str2, int i10) {
        str2.getClass();
        return new ChatResponseAnswer(str, str2, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatResponseAnswer)) {
            return false;
        }
        ChatResponseAnswer chatResponseAnswer = (ChatResponseAnswer) obj;
        return C15526s.m79938b(this.answer, chatResponseAnswer.answer) && C15526s.m79938b(this.part, chatResponseAnswer.part) && this.index == chatResponseAnswer.index;
    }

    public final String getAnswer() {
        return this.answer;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getPart() {
        return this.part;
    }

    public int hashCode() {
        String str = this.answer;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.part.hashCode()) * 31) + Integer.hashCode(this.index);
    }

    public String toString() {
        return "ChatResponseAnswer(answer=" + this.answer + ", part=" + this.part + ", index=" + this.index + ')';
    }

    public ChatResponseAnswer(String str, String str2, int i10) {
        str2.getClass();
        this.answer = str;
        this.part = str2;
        this.index = i10;
    }

    public ChatResponseAnswer() {
        this(null, null, 0, 7, null);
    }
}
