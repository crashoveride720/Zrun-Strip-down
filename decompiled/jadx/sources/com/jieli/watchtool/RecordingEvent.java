package com.jieli.watchtool;

import java.util.Arrays;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes4.dex */
public abstract class RecordingEvent {

    public static final class DecodeCompleted extends RecordingEvent {
        private final String outputPath;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DecodeCompleted(String str) {
            super(null);
            str.getClass();
            this.outputPath = str;
        }

        public static /* synthetic */ DecodeCompleted copy$default(DecodeCompleted decodeCompleted, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = decodeCompleted.outputPath;
            }
            return decodeCompleted.copy(str);
        }

        public final String component1() {
            return this.outputPath;
        }

        public final DecodeCompleted copy(String str) {
            str.getClass();
            return new DecodeCompleted(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DecodeCompleted) && C15526s.m79938b(this.outputPath, ((DecodeCompleted) obj).outputPath);
        }

        public final String getOutputPath() {
            return this.outputPath;
        }

        public int hashCode() {
            return this.outputPath.hashCode();
        }

        public String toString() {
            return "DecodeCompleted(outputPath=" + this.outputPath + ")";
        }
    }

    public static final class DecodeStarted extends RecordingEvent {
        private final String inputPath;
        private final String outputPath;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DecodeStarted(String str, String str2) {
            super(null);
            str.getClass();
            str2.getClass();
            this.inputPath = str;
            this.outputPath = str2;
        }

        public static /* synthetic */ DecodeStarted copy$default(DecodeStarted decodeStarted, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = decodeStarted.inputPath;
            }
            if ((i10 & 2) != 0) {
                str2 = decodeStarted.outputPath;
            }
            return decodeStarted.copy(str, str2);
        }

        public final String component1() {
            return this.inputPath;
        }

        public final String component2() {
            return this.outputPath;
        }

        public final DecodeStarted copy(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new DecodeStarted(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DecodeStarted)) {
                return false;
            }
            DecodeStarted decodeStarted = (DecodeStarted) obj;
            return C15526s.m79938b(this.inputPath, decodeStarted.inputPath) && C15526s.m79938b(this.outputPath, decodeStarted.outputPath);
        }

        public final String getInputPath() {
            return this.inputPath;
        }

        public final String getOutputPath() {
            return this.outputPath;
        }

        public int hashCode() {
            return (this.inputPath.hashCode() * 31) + this.outputPath.hashCode();
        }

        public String toString() {
            return "DecodeStarted(inputPath=" + this.inputPath + ", outputPath=" + this.outputPath + ")";
        }
    }

    public static final class FileSaved extends RecordingEvent {
        private final String opusFilePath;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FileSaved(String str) {
            super(null);
            str.getClass();
            this.opusFilePath = str;
        }

        public static /* synthetic */ FileSaved copy$default(FileSaved fileSaved, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = fileSaved.opusFilePath;
            }
            return fileSaved.copy(str);
        }

        public final String component1() {
            return this.opusFilePath;
        }

        public final FileSaved copy(String str) {
            str.getClass();
            return new FileSaved(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FileSaved) && C15526s.m79938b(this.opusFilePath, ((FileSaved) obj).opusFilePath);
        }

        public final String getOpusFilePath() {
            return this.opusFilePath;
        }

        public int hashCode() {
            return this.opusFilePath.hashCode();
        }

        public String toString() {
            return "FileSaved(opusFilePath=" + this.opusFilePath + ")";
        }
    }

    public static final class Started extends RecordingEvent {
        public static final Started INSTANCE = new Started();

        private Started() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Started);
        }

        public int hashCode() {
            return -1647699909;
        }

        public String toString() {
            return "Started";
        }
    }

    public static final class Stopped extends RecordingEvent {
        private final byte[] voiceData;

        public Stopped(byte[] bArr) {
            super(null);
            this.voiceData = bArr;
        }

        public static /* synthetic */ Stopped copy$default(Stopped stopped, byte[] bArr, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bArr = stopped.voiceData;
            }
            return stopped.copy(bArr);
        }

        public final byte[] component1() {
            return this.voiceData;
        }

        public final Stopped copy(byte[] bArr) {
            return new Stopped(bArr);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Stopped) && C15526s.m79938b(this.voiceData, ((Stopped) obj).voiceData);
        }

        public final byte[] getVoiceData() {
            return this.voiceData;
        }

        public int hashCode() {
            byte[] bArr = this.voiceData;
            if (bArr == null) {
                return 0;
            }
            return Arrays.hashCode(bArr);
        }

        public String toString() {
            return "Stopped(voiceData=" + Arrays.toString(this.voiceData) + ")";
        }
    }

    public static final class Working extends RecordingEvent {
        private final byte[] voiceData;

        public Working(byte[] bArr) {
            super(null);
            this.voiceData = bArr;
        }

        public static /* synthetic */ Working copy$default(Working working, byte[] bArr, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bArr = working.voiceData;
            }
            return working.copy(bArr);
        }

        public final byte[] component1() {
            return this.voiceData;
        }

        public final Working copy(byte[] bArr) {
            return new Working(bArr);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Working) && C15526s.m79938b(this.voiceData, ((Working) obj).voiceData);
        }

        public final byte[] getVoiceData() {
            return this.voiceData;
        }

        public int hashCode() {
            byte[] bArr = this.voiceData;
            if (bArr == null) {
                return 0;
            }
            return Arrays.hashCode(bArr);
        }

        public String toString() {
            return "Working(voiceData=" + Arrays.toString(this.voiceData) + ")";
        }
    }

    public /* synthetic */ RecordingEvent(C15509j c15509j) {
        this();
    }

    private RecordingEvent() {
    }

    public static final class Error extends RecordingEvent {
        private final Throwable exception;
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(String str, Throwable th2) {
            super(null);
            str.getClass();
            this.message = str;
            this.exception = th2;
        }

        public static /* synthetic */ Error copy$default(Error error, String str, Throwable th2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = error.message;
            }
            if ((i10 & 2) != 0) {
                th2 = error.exception;
            }
            return error.copy(str, th2);
        }

        public final String component1() {
            return this.message;
        }

        public final Throwable component2() {
            return this.exception;
        }

        public final Error copy(String str, Throwable th2) {
            str.getClass();
            return new Error(str, th2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Error)) {
                return false;
            }
            Error error = (Error) obj;
            return C15526s.m79938b(this.message, error.message) && C15526s.m79938b(this.exception, error.exception);
        }

        public final Throwable getException() {
            return this.exception;
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            int iHashCode = this.message.hashCode() * 31;
            Throwable th2 = this.exception;
            return iHashCode + (th2 == null ? 0 : th2.hashCode());
        }

        public String toString() {
            return "Error(message=" + this.message + ", exception=" + this.exception + ")";
        }

        public /* synthetic */ Error(String str, Throwable th2, int i10, C15509j c15509j) {
            this(str, (i10 & 2) != 0 ? null : th2);
        }
    }
}
