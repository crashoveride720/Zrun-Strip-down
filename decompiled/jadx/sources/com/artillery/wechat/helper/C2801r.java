package com.artillery.wechat.helper;

import java.io.File;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.artillery.wechat.helper.r */
/* JADX INFO: loaded from: classes.dex */
public final class C2801r {

    /* JADX INFO: renamed from: a */
    public final File f13458a;

    /* JADX INFO: renamed from: b */
    public final int f13459b;

    public C2801r(File file, int i10) {
        file.getClass();
        this.f13458a = file;
        this.f13459b = i10;
    }

    /* JADX INFO: renamed from: a */
    public final File m12411a() {
        return this.f13458a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2801r)) {
            return false;
        }
        C2801r c2801r = (C2801r) obj;
        return C15526s.m79938b(this.f13458a, c2801r.f13458a) && this.f13459b == c2801r.f13459b;
    }

    public int hashCode() {
        return (this.f13458a.hashCode() * 31) + Integer.hashCode(this.f13459b);
    }

    public String toString() {
        return "LogArchive(file=" + this.f13458a + ", logFileCount=" + this.f13459b + ")";
    }
}
