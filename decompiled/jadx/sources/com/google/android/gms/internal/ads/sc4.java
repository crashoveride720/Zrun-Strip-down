package com.google.android.gms.internal.ads;

import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class sc4 implements FilenameFilter {

    /* JADX INFO: renamed from: a */
    public final Pattern f56376a;

    public sc4(Pattern pattern) {
        pattern.getClass();
        this.f56376a = pattern;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return this.f56376a.matcher(str).matches();
    }
}
