package com.baidu.navisdk.ugc.utils;

import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.utils.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C6623n {

    /* JADX INFO: renamed from: a */
    private StringBuilder f31317a;

    public C6623n(int i10) {
        if (EnumC7268i.UGC.m38120d()) {
            this.f31317a = new StringBuilder(i10);
        } else {
            this.f31317a = new StringBuilder(0);
        }
    }

    /* JADX INFO: renamed from: a */
    public StringBuilder m33296a(String str, int i10) {
        boolean zM38120d = EnumC7268i.UGC.m38120d();
        StringBuilder sb2 = this.f31317a;
        if (zM38120d) {
            sb2.append(str);
            sb2.append("=");
            sb2.append(String.valueOf(i10));
            sb2.append(", ");
        }
        return sb2;
    }

    public String toString() {
        StringBuilder sb2 = this.f31317a;
        return sb2 != null ? sb2.toString() : "null";
    }

    public C6623n() {
        this(32);
    }

    /* JADX INFO: renamed from: a */
    public StringBuilder m33297a(String str, String str2) {
        boolean zM38120d = EnumC7268i.UGC.m38120d();
        StringBuilder sb2 = this.f31317a;
        if (zM38120d) {
            sb2.append(str);
            sb2.append("=");
            sb2.append(str2);
            sb2.append(", ");
        }
        return sb2;
    }

    /* JADX INFO: renamed from: a */
    public StringBuilder m33295a(String str) {
        boolean zM38120d = EnumC7268i.UGC.m38120d();
        StringBuilder sb2 = this.f31317a;
        if (zM38120d) {
            sb2.append(str);
            sb2.append(", ");
        }
        return sb2;
    }
}
