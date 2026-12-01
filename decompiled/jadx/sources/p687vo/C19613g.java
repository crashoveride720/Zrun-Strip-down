package p687vo;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: vo.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C19613g {
    /* JADX INFO: renamed from: b */
    public static final boolean m93863b(String str) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (C15526s.m79939c(cCharAt, 128) >= 0 || Character.isLetter(cCharAt)) {
                return true;
            }
        }
        return false;
    }
}
