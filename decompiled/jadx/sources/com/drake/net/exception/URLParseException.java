package com.drake.net.exception;

import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes3.dex */
public class URLParseException extends Exception {
    private String occurred;

    public /* synthetic */ URLParseException(String str, Throwable th2, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : th2);
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return super.getLocalizedMessage() + this.occurred;
    }

    public final String getOccurred() {
        return this.occurred;
    }

    public final void setOccurred(String str) {
        str.getClass();
        this.occurred = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public URLParseException() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public URLParseException(String str, Throwable th2) {
        super(str, th2);
        this.occurred = "";
    }
}
