package com.artillery.ctc.base;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class AsrModel {
    public AsrLanguage dev_pid;

    public /* synthetic */ AsrModel(AsrLanguage asrLanguage, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? AsrLanguage.ZhPlus.INSTANCE : asrLanguage);
    }

    public static /* synthetic */ AsrModel copy$default(AsrModel asrModel, AsrLanguage asrLanguage, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            asrLanguage = asrModel.dev_pid;
        }
        return asrModel.copy(asrLanguage);
    }

    public final AsrLanguage component1() {
        return this.dev_pid;
    }

    public final AsrModel copy(AsrLanguage asrLanguage) {
        asrLanguage.getClass();
        return new AsrModel(asrLanguage);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AsrModel) && C15526s.m79938b(this.dev_pid, ((AsrModel) obj).dev_pid);
    }

    public int hashCode() {
        return this.dev_pid.hashCode();
    }

    public String toString() {
        return "AsrModel(dev_pid=" + this.dev_pid + ')';
    }

    public AsrModel(AsrLanguage asrLanguage) {
        asrLanguage.getClass();
        this.dev_pid = asrLanguage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AsrModel() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
