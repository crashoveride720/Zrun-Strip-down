package com.zijun.voicelib.common;

import p687vo.C19606c0;
import p687vo.C19626o;

/* JADX INFO: loaded from: classes5.dex */
public final class MarkdownCleaner {
    public static final MarkdownCleaner INSTANCE = new MarkdownCleaner();
    private static final C19626o HEADING_REGEX = new C19626o("(?m)^\\s*#{1,6}\\s+");

    private MarkdownCleaner() {
    }

    public final String clean(String str) {
        str.getClass();
        return C19606c0.m93824Q(C19606c0.m93824Q(C19606c0.m93824Q(HEADING_REGEX.m93976h(str, ""), "**", "", false, 4, null), "__", "", false, 4, null), "`", "", false, 4, null);
    }
}
