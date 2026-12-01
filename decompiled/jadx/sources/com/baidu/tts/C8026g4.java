package com.baidu.tts;

/* JADX INFO: renamed from: com.baidu.tts.g4 */
/* JADX INFO: loaded from: classes3.dex */
public class C8026g4 {

    /* JADX INFO: renamed from: d */
    public static final String f38845d = "g4";

    /* JADX INFO: renamed from: e */
    public static C8026g4 f38846e;

    /* JADX INFO: renamed from: a */
    public int f38847a = 0;

    /* JADX INFO: renamed from: b */
    public int f38848b = 0;

    /* JADX INFO: renamed from: c */
    public boolean f38849c = false;

    /* JADX INFO: renamed from: a */
    public static C8026g4 m42927a() {
        if (f38846e == null) {
            synchronized (C8026g4.class) {
                try {
                    if (f38846e == null) {
                        f38846e = new C8026g4();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f38846e;
    }

    /* JADX INFO: renamed from: b */
    public int m42928b() {
        if (!this.f38849c) {
            return 0;
        }
        int i10 = this.f38847a;
        if (i10 == 1) {
            return 10;
        }
        if (i10 == 9) {
            return 11;
        }
        int i11 = this.f38848b;
        if (i11 == 1 || i11 == 2 || i11 == 4 || i11 == 7 || i11 == 11) {
            return 2;
        }
        if (i11 == 3 || i11 == 5 || i11 == 6 || i11 == 8 || i11 == 9 || i11 == 10 || i11 == 12 || i11 == 14 || i11 == 15) {
            return 3;
        }
        if (i11 == 13) {
            return 4;
        }
        return i11 == 20 ? 5 : 0;
    }
}
