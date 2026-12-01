package com.zijun.voicelib.iflytek.summarization;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SummarizationState {

    public static final class Failed extends SummarizationState {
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

    public static final class Idle extends SummarizationState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }
    }

    public static final class Parsing extends SummarizationState {
        public static final Parsing INSTANCE = new Parsing();

        private Parsing() {
            super(null);
        }
    }

    public static final class Success extends SummarizationState {
        public static final Success INSTANCE = new Success();

        private Success() {
            super(null);
        }
    }

    public static final class Summarizing extends SummarizationState {
        public static final Summarizing INSTANCE = new Summarizing();

        private Summarizing() {
            super(null);
        }
    }

    public /* synthetic */ SummarizationState(C15509j c15509j) {
        this();
    }

    private SummarizationState() {
    }
}
