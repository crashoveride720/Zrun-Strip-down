package com.zijun.voicelib.interpretation;

import com.zijun.voicelib.common.VoiceError;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public abstract class InterpretationState {

    public static final class Error extends InterpretationState {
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

    public static final class Idle extends InterpretationState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }
    }

    public static final class Listening extends InterpretationState {
        public static final Listening INSTANCE = new Listening();

        private Listening() {
            super(null);
        }
    }

    public static final class Playing extends InterpretationState {
        public static final Playing INSTANCE = new Playing();

        private Playing() {
            super(null);
        }
    }

    public static final class Synthesizing extends InterpretationState {
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Synthesizing(String str) {
            super(null);
            str.getClass();
            this.text = str;
        }

        public static /* synthetic */ Synthesizing copy$default(Synthesizing synthesizing, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = synthesizing.text;
            }
            return synthesizing.copy(str);
        }

        public final String component1() {
            return this.text;
        }

        public final Synthesizing copy(String str) {
            str.getClass();
            return new Synthesizing(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Synthesizing) && C15526s.m79938b(this.text, ((Synthesizing) obj).text);
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return "Synthesizing(text=" + this.text + ")";
        }
    }

    public static final class Transcribing extends InterpretationState {
        private final String partialText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Transcribing(String str) {
            super(null);
            str.getClass();
            this.partialText = str;
        }

        public static /* synthetic */ Transcribing copy$default(Transcribing transcribing, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = transcribing.partialText;
            }
            return transcribing.copy(str);
        }

        public final String component1() {
            return this.partialText;
        }

        public final Transcribing copy(String str) {
            str.getClass();
            return new Transcribing(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Transcribing) && C15526s.m79938b(this.partialText, ((Transcribing) obj).partialText);
        }

        public final String getPartialText() {
            return this.partialText;
        }

        public int hashCode() {
            return this.partialText.hashCode();
        }

        public String toString() {
            return "Transcribing(partialText=" + this.partialText + ")";
        }
    }

    public static final class Translated extends InterpretationState {
        private final String translatedText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Translated(String str) {
            super(null);
            str.getClass();
            this.translatedText = str;
        }

        public static /* synthetic */ Translated copy$default(Translated translated, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = translated.translatedText;
            }
            return translated.copy(str);
        }

        public final String component1() {
            return this.translatedText;
        }

        public final Translated copy(String str) {
            str.getClass();
            return new Translated(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Translated) && C15526s.m79938b(this.translatedText, ((Translated) obj).translatedText);
        }

        public final String getTranslatedText() {
            return this.translatedText;
        }

        public int hashCode() {
            return this.translatedText.hashCode();
        }

        public String toString() {
            return "Translated(translatedText=" + this.translatedText + ")";
        }
    }

    public static final class Translating extends InterpretationState {
        private final String sourceText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Translating(String str) {
            super(null);
            str.getClass();
            this.sourceText = str;
        }

        public static /* synthetic */ Translating copy$default(Translating translating, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = translating.sourceText;
            }
            return translating.copy(str);
        }

        public final String component1() {
            return this.sourceText;
        }

        public final Translating copy(String str) {
            str.getClass();
            return new Translating(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Translating) && C15526s.m79938b(this.sourceText, ((Translating) obj).sourceText);
        }

        public final String getSourceText() {
            return this.sourceText;
        }

        public int hashCode() {
            return this.sourceText.hashCode();
        }

        public String toString() {
            return "Translating(sourceText=" + this.sourceText + ")";
        }
    }

    public /* synthetic */ InterpretationState(C15509j c15509j) {
        this();
    }

    private InterpretationState() {
    }

    public static final class Transcribed extends InterpretationState {
        private final String sid;
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Transcribed(String str, String str2) {
            super(null);
            str.getClass();
            this.text = str;
            this.sid = str2;
        }

        public static /* synthetic */ Transcribed copy$default(Transcribed transcribed, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = transcribed.text;
            }
            if ((i10 & 2) != 0) {
                str2 = transcribed.sid;
            }
            return transcribed.copy(str, str2);
        }

        public final String component1() {
            return this.text;
        }

        public final String component2() {
            return this.sid;
        }

        public final Transcribed copy(String str, String str2) {
            str.getClass();
            return new Transcribed(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Transcribed)) {
                return false;
            }
            Transcribed transcribed = (Transcribed) obj;
            return C15526s.m79938b(this.text, transcribed.text) && C15526s.m79938b(this.sid, transcribed.sid);
        }

        public final String getSid() {
            return this.sid;
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            String str = this.sid;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Transcribed(text=" + this.text + ", sid=" + this.sid + ")";
        }

        public /* synthetic */ Transcribed(String str, String str2, int i10, C15509j c15509j) {
            this(str, (i10 & 2) != 0 ? null : str2);
        }
    }
}
