package p009a8;

import com.efs.sdk.base.core.util.NetworkUtil;

/* JADX INFO: renamed from: a8.a */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC0147a {
    ABI_ARMV7A_NEON("armeabi-v7a-neon"),
    ABI_ARMV7A("armeabi-v7a"),
    ABI_ARM("armeabi"),
    ABI_X86("x86"),
    ABI_X86_64("x86_64"),
    ABI_ARM64_V8A("arm64-v8a"),
    ABI_UNKNOWN(NetworkUtil.NETWORK_CLASS_UNKNOWN);


    /* JADX INFO: renamed from: a */
    public final String f604a;

    EnumC0147a(String str) {
        this.f604a = str;
    }

    /* JADX INFO: renamed from: b */
    public String m736b() {
        return this.f604a;
    }
}
