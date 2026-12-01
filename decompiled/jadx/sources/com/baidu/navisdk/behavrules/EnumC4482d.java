package com.baidu.navisdk.behavrules;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.d */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC4482d {
    SUCCESS("Success"),
    FALSE("False"),
    ERROR_STOP("error_stop"),
    ERROR_WAIT("error_wait"),
    ERROR_RESETVALUE("error_resetvalue"),
    FALSE_MATCH_ONCE("false_match_once");


    /* JADX INFO: renamed from: a */
    private String f21603a;

    EnumC4482d(String str) {
        this.f21603a = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f21603a;
    }
}
