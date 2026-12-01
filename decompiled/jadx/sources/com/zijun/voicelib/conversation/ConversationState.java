package com.zijun.voicelib.conversation;

import com.zijun.voicelib.common.VoiceError;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ConversationState {

    public static final class Error extends ConversationState {
        private final VoiceError error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(VoiceError voiceError) {
            super(null);
            voiceError.getClass();
            this.error = voiceError;
        }

        public static /* synthetic */ Error copy$default(Error error, VoiceError voiceError, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                voiceError = error.error;
            }
            return error.copy(voiceError);
        }

        public final VoiceError component1() {
            return this.error;
        }

        public final Error copy(VoiceError voiceError) {
            voiceError.getClass();
            return new Error(voiceError);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Error) && C15526s.m79938b(this.error, ((Error) obj).error);
        }

        public final VoiceError getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "Error(error=" + this.error + ")";
        }
    }

    public static final class Idle extends ConversationState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }
    }

    public static final class Listening extends ConversationState {
        public static final Listening INSTANCE = new Listening();

        private Listening() {
            super(null);
        }
    }

    public static final class Playing extends ConversationState {
        public static final Playing INSTANCE = new Playing();

        private Playing() {
            super(null);
        }
    }

    public static final class Recognized extends ConversationState {
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Recognized(String str) {
            super(null);
            str.getClass();
            this.text = str;
        }

        public static /* synthetic */ Recognized copy$default(Recognized recognized, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = recognized.text;
            }
            return recognized.copy(str);
        }

        public final String component1() {
            return this.text;
        }

        public final Recognized copy(String str) {
            str.getClass();
            return new Recognized(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Recognized) && C15526s.m79938b(this.text, ((Recognized) obj).text);
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return "Recognized(text=" + this.text + ")";
        }
    }

    public static final class Recognizing extends ConversationState {
        private final String partialText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Recognizing(String str) {
            super(null);
            str.getClass();
            this.partialText = str;
        }

        public static /* synthetic */ Recognizing copy$default(Recognizing recognizing, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = recognizing.partialText;
            }
            return recognizing.copy(str);
        }

        public final String component1() {
            return this.partialText;
        }

        public final Recognizing copy(String str) {
            str.getClass();
            return new Recognizing(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Recognizing) && C15526s.m79938b(this.partialText, ((Recognizing) obj).partialText);
        }

        public final String getPartialText() {
            return this.partialText;
        }

        public int hashCode() {
            return this.partialText.hashCode();
        }

        public String toString() {
            return "Recognizing(partialText=" + this.partialText + ")";
        }
    }

    public static final class Synthesizing extends ConversationState {
        public static final Synthesizing INSTANCE = new Synthesizing();

        private Synthesizing() {
            super(null);
        }
    }

    public static final class Thinking extends ConversationState {
        public static final Thinking INSTANCE = new Thinking();

        private Thinking() {
            super(null);
        }
    }

    public /* synthetic */ ConversationState(C15509j c15509j) {
        this();
    }

    private ConversationState() {
    }

    public static final class Answered extends ConversationState {
        private final String answer;
        private final String chatId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Answered(String str, String str2) {
            super(null);
            str.getClass();
            this.answer = str;
            this.chatId = str2;
        }

        public static /* synthetic */ Answered copy$default(Answered answered, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = answered.answer;
            }
            if ((i10 & 2) != 0) {
                str2 = answered.chatId;
            }
            return answered.copy(str, str2);
        }

        public final String component1() {
            return this.answer;
        }

        public final String component2() {
            return this.chatId;
        }

        public final Answered copy(String str, String str2) {
            str.getClass();
            return new Answered(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Answered)) {
                return false;
            }
            Answered answered = (Answered) obj;
            return C15526s.m79938b(this.answer, answered.answer) && C15526s.m79938b(this.chatId, answered.chatId);
        }

        public final String getAnswer() {
            return this.answer;
        }

        public final String getChatId() {
            return this.chatId;
        }

        public int hashCode() {
            int iHashCode = this.answer.hashCode() * 31;
            String str = this.chatId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Answered(answer=" + this.answer + ", chatId=" + this.chatId + ")";
        }

        public /* synthetic */ Answered(String str, String str2, int i10, C15509j c15509j) {
            this(str, (i10 & 2) != 0 ? null : str2);
        }
    }

    public static final class Answering extends ConversationState {
        private final String chatId;
        private final String partialAnswer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Answering(String str, String str2) {
            super(null);
            str.getClass();
            this.partialAnswer = str;
            this.chatId = str2;
        }

        public static /* synthetic */ Answering copy$default(Answering answering, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = answering.partialAnswer;
            }
            if ((i10 & 2) != 0) {
                str2 = answering.chatId;
            }
            return answering.copy(str, str2);
        }

        public final String component1() {
            return this.partialAnswer;
        }

        public final String component2() {
            return this.chatId;
        }

        public final Answering copy(String str, String str2) {
            str.getClass();
            return new Answering(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Answering)) {
                return false;
            }
            Answering answering = (Answering) obj;
            return C15526s.m79938b(this.partialAnswer, answering.partialAnswer) && C15526s.m79938b(this.chatId, answering.chatId);
        }

        public final String getChatId() {
            return this.chatId;
        }

        public final String getPartialAnswer() {
            return this.partialAnswer;
        }

        public int hashCode() {
            int iHashCode = this.partialAnswer.hashCode() * 31;
            String str = this.chatId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Answering(partialAnswer=" + this.partialAnswer + ", chatId=" + this.chatId + ")";
        }

        public /* synthetic */ Answering(String str, String str2, int i10, C15509j c15509j) {
            this(str, (i10 & 2) != 0 ? null : str2);
        }
    }
}
