package com.zijun.voicelib.interpretation;

import com.zijun.voicelib.common.VoiceError;
import java.util.Arrays;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public abstract class InterpretationEvent {

    public static final class AudioDataReady extends InterpretationEvent {
        private final byte[] audioData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AudioDataReady(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.audioData = bArr;
        }

        public static /* synthetic */ AudioDataReady copy$default(AudioDataReady audioDataReady, byte[] bArr, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bArr = audioDataReady.audioData;
            }
            return audioDataReady.copy(bArr);
        }

        public final byte[] component1() {
            return this.audioData;
        }

        public final AudioDataReady copy(byte[] bArr) {
            bArr.getClass();
            return new AudioDataReady(bArr);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AudioDataReady) && C15526s.m79938b(this.audioData, ((AudioDataReady) obj).audioData);
        }

        public final byte[] getAudioData() {
            return this.audioData;
        }

        public int hashCode() {
            return Arrays.hashCode(this.audioData);
        }

        public String toString() {
            return "AudioDataReady(audioData=" + Arrays.toString(this.audioData) + ")";
        }
    }

    public static final class Error extends InterpretationEvent {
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

    public static final class PlaybackCompleted extends InterpretationEvent {
        public static final PlaybackCompleted INSTANCE = new PlaybackCompleted();

        private PlaybackCompleted() {
            super(null);
        }
    }

    public static final class PlaybackStarted extends InterpretationEvent {
        public static final PlaybackStarted INSTANCE = new PlaybackStarted();

        private PlaybackStarted() {
            super(null);
        }
    }

    public static final class Started extends InterpretationEvent {
        public static final Started INSTANCE = new Started();

        private Started() {
            super(null);
        }
    }

    public static final class Stopped extends InterpretationEvent {
        public static final Stopped INSTANCE = new Stopped();

        private Stopped() {
            super(null);
        }
    }

    public static final class SynthesisStarted extends InterpretationEvent {
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SynthesisStarted(String str) {
            super(null);
            str.getClass();
            this.text = str;
        }

        public static /* synthetic */ SynthesisStarted copy$default(SynthesisStarted synthesisStarted, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = synthesisStarted.text;
            }
            return synthesisStarted.copy(str);
        }

        public final String component1() {
            return this.text;
        }

        public final SynthesisStarted copy(String str) {
            str.getClass();
            return new SynthesisStarted(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SynthesisStarted) && C15526s.m79938b(this.text, ((SynthesisStarted) obj).text);
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return "SynthesisStarted(text=" + this.text + ")";
        }
    }

    public static final class TranscribingPartial extends InterpretationEvent {
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TranscribingPartial(String str) {
            super(null);
            str.getClass();
            this.text = str;
        }

        public static /* synthetic */ TranscribingPartial copy$default(TranscribingPartial transcribingPartial, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = transcribingPartial.text;
            }
            return transcribingPartial.copy(str);
        }

        public final String component1() {
            return this.text;
        }

        public final TranscribingPartial copy(String str) {
            str.getClass();
            return new TranscribingPartial(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TranscribingPartial) && C15526s.m79938b(this.text, ((TranscribingPartial) obj).text);
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return "TranscribingPartial(text=" + this.text + ")";
        }
    }

    public static final class TranslationCompleted extends InterpretationEvent {
        private final String translatedText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TranslationCompleted(String str) {
            super(null);
            str.getClass();
            this.translatedText = str;
        }

        public static /* synthetic */ TranslationCompleted copy$default(TranslationCompleted translationCompleted, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = translationCompleted.translatedText;
            }
            return translationCompleted.copy(str);
        }

        public final String component1() {
            return this.translatedText;
        }

        public final TranslationCompleted copy(String str) {
            str.getClass();
            return new TranslationCompleted(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TranslationCompleted) && C15526s.m79938b(this.translatedText, ((TranslationCompleted) obj).translatedText);
        }

        public final String getTranslatedText() {
            return this.translatedText;
        }

        public int hashCode() {
            return this.translatedText.hashCode();
        }

        public String toString() {
            return "TranslationCompleted(translatedText=" + this.translatedText + ")";
        }
    }

    public static final class TranslationStarted extends InterpretationEvent {
        private final String sourceText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TranslationStarted(String str) {
            super(null);
            str.getClass();
            this.sourceText = str;
        }

        public static /* synthetic */ TranslationStarted copy$default(TranslationStarted translationStarted, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = translationStarted.sourceText;
            }
            return translationStarted.copy(str);
        }

        public final String component1() {
            return this.sourceText;
        }

        public final TranslationStarted copy(String str) {
            str.getClass();
            return new TranslationStarted(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TranslationStarted) && C15526s.m79938b(this.sourceText, ((TranslationStarted) obj).sourceText);
        }

        public final String getSourceText() {
            return this.sourceText;
        }

        public int hashCode() {
            return this.sourceText.hashCode();
        }

        public String toString() {
            return "TranslationStarted(sourceText=" + this.sourceText + ")";
        }
    }

    public /* synthetic */ InterpretationEvent(C15509j c15509j) {
        this();
    }

    private InterpretationEvent() {
    }

    public static final class TranscribedSentence extends InterpretationEvent {
        private final String sid;
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TranscribedSentence(String str, String str2) {
            super(null);
            str.getClass();
            this.text = str;
            this.sid = str2;
        }

        public static /* synthetic */ TranscribedSentence copy$default(TranscribedSentence transcribedSentence, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = transcribedSentence.text;
            }
            if ((i10 & 2) != 0) {
                str2 = transcribedSentence.sid;
            }
            return transcribedSentence.copy(str, str2);
        }

        public final String component1() {
            return this.text;
        }

        public final String component2() {
            return this.sid;
        }

        public final TranscribedSentence copy(String str, String str2) {
            str.getClass();
            return new TranscribedSentence(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TranscribedSentence)) {
                return false;
            }
            TranscribedSentence transcribedSentence = (TranscribedSentence) obj;
            return C15526s.m79938b(this.text, transcribedSentence.text) && C15526s.m79938b(this.sid, transcribedSentence.sid);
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
            return "TranscribedSentence(text=" + this.text + ", sid=" + this.sid + ")";
        }

        public /* synthetic */ TranscribedSentence(String str, String str2, int i10, C15509j c15509j) {
            this(str, (i10 & 2) != 0 ? null : str2);
        }
    }
}
