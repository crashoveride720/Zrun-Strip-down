package com.zijun.voicelib.retry;

import com.zijun.voicelib.common.VoiceError;
import com.zijun.voicelib.common.VoiceErrorException;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p508o6.C16666h;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RetryResult<T> {

    public static final class Failure extends RetryResult {
        private final int attempts;
        private final Throwable error;
        private final boolean isRetryExhausted;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(Throwable th2, int i10, boolean z10) {
            super(null);
            th2.getClass();
            this.error = th2;
            this.attempts = i10;
            this.isRetryExhausted = z10;
        }

        public static /* synthetic */ Failure copy$default(Failure failure, Throwable th2, int i10, boolean z10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                th2 = failure.error;
            }
            if ((i11 & 2) != 0) {
                i10 = failure.attempts;
            }
            if ((i11 & 4) != 0) {
                z10 = failure.isRetryExhausted;
            }
            return failure.copy(th2, i10, z10);
        }

        private final String getMessageForErrorCode(int i10) {
            if (i10 == 3004) {
                return "请求过于频繁，请稍后重试";
            }
            switch (i10) {
                case 1001:
                    return "服务未初始化，请重新启动应用";
                case 1002:
                    return "配置错误，请检查设置";
                case 1003:
                    return "网络错误，请检查网络连接";
                case 1004:
                    return "请求超时，请稍后重试";
                default:
                    return "操作失败，请稍后重试";
            }
        }

        public final Throwable component1() {
            return this.error;
        }

        public final int component2() {
            return this.attempts;
        }

        public final boolean component3() {
            return this.isRetryExhausted;
        }

        public final Failure copy(Throwable th2, int i10, boolean z10) {
            th2.getClass();
            return new Failure(th2, i10, z10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Failure)) {
                return false;
            }
            Failure failure = (Failure) obj;
            return C15526s.m79938b(this.error, failure.error) && this.attempts == failure.attempts && this.isRetryExhausted == failure.isRetryExhausted;
        }

        public final int getAttempts() {
            return this.attempts;
        }

        public final Throwable getError() {
            return this.error;
        }

        public final String getUserFriendlyMessage() {
            Throwable th2 = this.error;
            if (th2 instanceof VoiceError) {
                return getMessageForErrorCode(((VoiceError) th2).getCode());
            }
            if (th2 instanceof VoiceErrorException) {
                return getMessageForErrorCode(((VoiceErrorException) th2).getCode());
            }
            if (th2 instanceof SocketTimeoutException) {
                return "网络连接超时，请检查网络后重试";
            }
            if (th2 instanceof UnknownHostException) {
                return "无法连接到服务器，请检查网络连接";
            }
            if (th2 instanceof ConnectException) {
                return "连接失败，请检查网络后重试";
            }
            return th2 instanceof IOException ? "网络错误，请稍后重试" : "操作失败，请稍后重试";
        }

        public int hashCode() {
            return (((this.error.hashCode() * 31) + Integer.hashCode(this.attempts)) * 31) + Boolean.hashCode(this.isRetryExhausted);
        }

        public final boolean isRetryExhausted() {
            return this.isRetryExhausted;
        }

        public String toString() {
            return "Failure(error=" + this.error + ", attempts=" + this.attempts + ", isRetryExhausted=" + this.isRetryExhausted + ")";
        }
    }

    public static final class Success<T> extends RetryResult<T> {
        private final int attempts;
        private final T value;

        public Success(T t10, int i10) {
            super(null);
            this.value = t10;
            this.attempts = i10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, Object obj, int i10, int i11, Object obj2) {
            if ((i11 & 1) != 0) {
                obj = success.value;
            }
            if ((i11 & 2) != 0) {
                i10 = success.attempts;
            }
            return success.copy(obj, i10);
        }

        public final T component1() {
            return this.value;
        }

        public final int component2() {
            return this.attempts;
        }

        public final Success<T> copy(T t10, int i10) {
            return new Success<>(t10, i10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Success)) {
                return false;
            }
            Success success = (Success) obj;
            return C15526s.m79938b(this.value, success.value) && this.attempts == success.attempts;
        }

        public final int getAttempts() {
            return this.attempts;
        }

        public final T getValue() {
            return this.value;
        }

        public int hashCode() {
            T t10 = this.value;
            return ((t10 == null ? 0 : t10.hashCode()) * 31) + Integer.hashCode(this.attempts);
        }

        public String toString() {
            return "Success(value=" + this.value + ", attempts=" + this.attempts + ")";
        }
    }

    public /* synthetic */ RetryResult(C15509j c15509j) {
        this();
    }

    public final T getOrNull() {
        if (this instanceof Success) {
            return (T) ((Success) this).getValue();
        }
        if (this instanceof Failure) {
            return null;
        }
        C16666h.m83504a();
        return null;
    }

    public final T getOrThrow() throws Throwable {
        if (this instanceof Success) {
            return (T) ((Success) this).getValue();
        }
        if (this instanceof Failure) {
            throw ((Failure) this).getError();
        }
        C16666h.m83504a();
        return null;
    }

    public final boolean isSuccess() {
        return this instanceof Success;
    }

    private RetryResult() {
    }
}
