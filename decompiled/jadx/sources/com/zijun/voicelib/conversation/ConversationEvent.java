package com.zijun.voicelib.conversation;

import com.zijun.voicelib.common.VoiceError;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ConversationEvent {

    public static final class AnswerCompleted extends ConversationEvent {
        private final String chatId;
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnswerCompleted(String str, String str2) {
            super(null);
            str.getClass();
            this.text = str;
            this.chatId = str2;
        }

        public static /* synthetic */ AnswerCompleted copy$default(AnswerCompleted answerCompleted, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = answerCompleted.text;
            }
            if ((i10 & 2) != 0) {
                str2 = answerCompleted.chatId;
            }
            return answerCompleted.copy(str, str2);
        }

        public final String component1() {
            return this.text;
        }

        public final String component2() {
            return this.chatId;
        }

        public final AnswerCompleted copy(String str, String str2) {
            str.getClass();
            return new AnswerCompleted(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AnswerCompleted)) {
                return false;
            }
            AnswerCompleted answerCompleted = (AnswerCompleted) obj;
            return C15526s.m79938b(this.text, answerCompleted.text) && C15526s.m79938b(this.chatId, answerCompleted.chatId);
        }

        public final String getChatId() {
            return this.chatId;
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            String str = this.chatId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "AnswerCompleted(text=" + this.text + ", chatId=" + this.chatId + ")";
        }
    }

    public static final class AnswerStreaming extends ConversationEvent {
        private final String chatId;
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnswerStreaming(String str, String str2) {
            super(null);
            str.getClass();
            this.text = str;
            this.chatId = str2;
        }

        public static /* synthetic */ AnswerStreaming copy$default(AnswerStreaming answerStreaming, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = answerStreaming.text;
            }
            if ((i10 & 2) != 0) {
                str2 = answerStreaming.chatId;
            }
            return answerStreaming.copy(str, str2);
        }

        public final String component1() {
            return this.text;
        }

        public final String component2() {
            return this.chatId;
        }

        public final AnswerStreaming copy(String str, String str2) {
            str.getClass();
            return new AnswerStreaming(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AnswerStreaming)) {
                return false;
            }
            AnswerStreaming answerStreaming = (AnswerStreaming) obj;
            return C15526s.m79938b(this.text, answerStreaming.text) && C15526s.m79938b(this.chatId, answerStreaming.chatId);
        }

        public final String getChatId() {
            return this.chatId;
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            String str = this.chatId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "AnswerStreaming(text=" + this.text + ", chatId=" + this.chatId + ")";
        }
    }

    public static final class Error extends ConversationEvent {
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

    public static final class Idle extends ConversationEvent {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }
    }

    public static final class ListeningStarted extends ConversationEvent {
        public static final ListeningStarted INSTANCE = new ListeningStarted();

        private ListeningStarted() {
            super(null);
        }
    }

    public static final class PlaybackFinished extends ConversationEvent {
        public static final PlaybackFinished INSTANCE = new PlaybackFinished();

        private PlaybackFinished() {
            super(null);
        }
    }

    public static final class Playing extends ConversationEvent {
        public static final Playing INSTANCE = new Playing();

        private Playing() {
            super(null);
        }
    }

    public static final class RecognizedFinal extends ConversationEvent {
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecognizedFinal(String str) {
            super(null);
            str.getClass();
            this.text = str;
        }

        public static /* synthetic */ RecognizedFinal copy$default(RecognizedFinal recognizedFinal, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = recognizedFinal.text;
            }
            return recognizedFinal.copy(str);
        }

        public final String component1() {
            return this.text;
        }

        public final RecognizedFinal copy(String str) {
            str.getClass();
            return new RecognizedFinal(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RecognizedFinal) && C15526s.m79938b(this.text, ((RecognizedFinal) obj).text);
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return "RecognizedFinal(text=" + this.text + ")";
        }
    }

    public static final class RecognizingPartial extends ConversationEvent {
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecognizingPartial(String str) {
            super(null);
            str.getClass();
            this.text = str;
        }

        public static /* synthetic */ RecognizingPartial copy$default(RecognizingPartial recognizingPartial, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = recognizingPartial.text;
            }
            return recognizingPartial.copy(str);
        }

        public final String component1() {
            return this.text;
        }

        public final RecognizingPartial copy(String str) {
            str.getClass();
            return new RecognizingPartial(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RecognizingPartial) && C15526s.m79938b(this.text, ((RecognizingPartial) obj).text);
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return "RecognizingPartial(text=" + this.text + ")";
        }
    }

    public static final class Synthesizing extends ConversationEvent {
        public static final Synthesizing INSTANCE = new Synthesizing();

        private Synthesizing() {
            super(null);
        }
    }

    public static final class Thinking extends ConversationEvent {
        public static final Thinking INSTANCE = new Thinking();

        private Thinking() {
            super(null);
        }
    }

    public /* synthetic */ ConversationEvent(C15509j c15509j) {
        this();
    }

    private ConversationEvent() {
    }
}
