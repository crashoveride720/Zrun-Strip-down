package com.zijun.voicelib.iflytek.summarization;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SummarizationEvent {

    public static final class Completed extends SummarizationEvent {
        private final SummarizationResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Completed(SummarizationResult summarizationResult) {
            super(null);
            summarizationResult.getClass();
            this.result = summarizationResult;
        }

        public static /* synthetic */ Completed copy$default(Completed completed, SummarizationResult summarizationResult, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                summarizationResult = completed.result;
            }
            return completed.copy(summarizationResult);
        }

        public final SummarizationResult component1() {
            return this.result;
        }

        public final Completed copy(SummarizationResult summarizationResult) {
            summarizationResult.getClass();
            return new Completed(summarizationResult);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Completed) && C15526s.m79938b(this.result, ((Completed) obj).result);
        }

        public final SummarizationResult getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "Completed(result=" + this.result + ")";
        }
    }

    public static final class Failed extends SummarizationEvent {
        private final String error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failed(String str) {
            super(null);
            str.getClass();
            this.error = str;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = failed.error;
            }
            return failed.copy(str);
        }

        public final String component1() {
            return this.error;
        }

        public final Failed copy(String str) {
            str.getClass();
            return new Failed(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Failed) && C15526s.m79938b(this.error, ((Failed) obj).error);
        }

        public final String getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "Failed(error=" + this.error + ")";
        }
    }

    public static final class Progress extends SummarizationEvent {
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Progress(String str) {
            super(null);
            str.getClass();
            this.text = str;
        }

        public static /* synthetic */ Progress copy$default(Progress progress, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = progress.text;
            }
            return progress.copy(str);
        }

        public final String component1() {
            return this.text;
        }

        public final Progress copy(String str) {
            str.getClass();
            return new Progress(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Progress) && C15526s.m79938b(this.text, ((Progress) obj).text);
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return "Progress(text=" + this.text + ")";
        }
    }

    public static final class Started extends SummarizationEvent {
        public static final Started INSTANCE = new Started();

        private Started() {
            super(null);
        }
    }

    public /* synthetic */ SummarizationEvent(C15509j c15509j) {
        this();
    }

    private SummarizationEvent() {
    }
}
