package com.zijun.voicelib.interpretation;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public abstract class InterpretationTranslateResult {

    public static final class Error extends InterpretationTranslateResult {
        private final int code;
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(int i10, String str) {
            super(null);
            str.getClass();
            this.code = i10;
            this.message = str;
        }

        public static /* synthetic */ Error copy$default(Error error, int i10, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = error.code;
            }
            if ((i11 & 2) != 0) {
                str = error.message;
            }
            return error.copy(i10, str);
        }

        public final int component1() {
            return this.code;
        }

        public final String component2() {
            return this.message;
        }

        public final Error copy(int i10, String str) {
            str.getClass();
            return new Error(i10, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Error)) {
                return false;
            }
            Error error = (Error) obj;
            return this.code == error.code && C15526s.m79938b(this.message, error.message);
        }

        public final int getCode() {
            return this.code;
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return (Integer.hashCode(this.code) * 31) + this.message.hashCode();
        }

        public String toString() {
            return "Error(code=" + this.code + ", message=" + this.message + ")";
        }
    }

    public static final class Success extends InterpretationTranslateResult {
        private final String translatedText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(String str) {
            super(null);
            str.getClass();
            this.translatedText = str;
        }

        public static /* synthetic */ Success copy$default(Success success, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = success.translatedText;
            }
            return success.copy(str);
        }

        public final String component1() {
            return this.translatedText;
        }

        public final Success copy(String str) {
            str.getClass();
            return new Success(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Success) && C15526s.m79938b(this.translatedText, ((Success) obj).translatedText);
        }

        public final String getTranslatedText() {
            return this.translatedText;
        }

        public int hashCode() {
            return this.translatedText.hashCode();
        }

        public String toString() {
            return "Success(translatedText=" + this.translatedText + ")";
        }
    }

    public /* synthetic */ InterpretationTranslateResult(C15509j c15509j) {
        this();
    }

    private InterpretationTranslateResult() {
    }
}
