package com.umeng.commonsdk.vchannel;

/* JADX INFO: renamed from: com.umeng.commonsdk.vchannel.a */
/* JADX INFO: loaded from: classes3.dex */
public class C11997a {

    /* JADX INFO: renamed from: a */
    public static String f68543a = "https://pslog.umeng.com";

    /* JADX INFO: renamed from: b */
    public static String f68544b = "https://pslog.umeng.com/";

    /* JADX INFO: renamed from: c */
    public static String f68545c = "explog";

    /* JADX INFO: renamed from: d */
    public static final String f68546d = "analytics";

    /* JADX INFO: renamed from: e */
    public static final String f68547e = "ekv";

    /* JADX INFO: renamed from: f */
    public static final String f68548f = "id";

    /* JADX INFO: renamed from: g */
    public static final String f68549g = "ts";

    /* JADX INFO: renamed from: h */
    public static final String f68550h = "ds";

    /* JADX INFO: renamed from: i */
    public static final String f68551i = "pn";

    /* JADX INFO: renamed from: j */
    public static String f68552j = "";

    static {
        String str = "SUB" + System.currentTimeMillis();
        f68552j = str.concat(String.format("%0" + (32 - str.length()) + "d", 0));
    }
}
