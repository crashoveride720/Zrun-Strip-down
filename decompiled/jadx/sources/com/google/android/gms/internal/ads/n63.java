package com.google.android.gms.internal.ads;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class n63 {

    /* JADX INFO: renamed from: a */
    public final Pattern f53143a;

    public n63() {
        Pattern patternCompile;
        try {
            patternCompile = Pattern.compile((String) C19327a0.m93451c().m58502d(b40.f43819b8));
        } catch (PatternSyntaxException unused) {
            patternCompile = null;
        }
        this.f53143a = patternCompile;
    }

    /* JADX INFO: renamed from: a */
    public final String m53290a(String str) {
        Pattern pattern = this.f53143a;
        if (pattern == null || str == null) {
            return null;
        }
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return matcher.group();
        }
        return null;
    }
}
