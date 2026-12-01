package com.baidu.navisdk.crash;

import android.text.TextUtils;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.crash.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4643b {

    /* JADX INFO: renamed from: a */
    private final int f22146a;

    /* JADX INFO: renamed from: b */
    private a f22147b;

    /* JADX INFO: renamed from: c */
    private final String f22148c;

    /* JADX INFO: renamed from: d */
    private final String f22149d;

    public C4643b(String str, String str2, String str3, int i10) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        if (TextUtils.isEmpty(str)) {
            this.f22147b = null;
        } else {
            this.f22147b = a.f22150b.m20814a(str);
        }
        this.f22148c = str2;
        this.f22149d = str3;
        this.f22146a = i10;
    }

    /* JADX INFO: renamed from: a */
    public final int m20808a() {
        return this.f22146a;
    }

    /* JADX INFO: renamed from: b */
    public final String m20809b() {
        return this.f22148c;
    }

    /* JADX INFO: renamed from: c */
    public final a m20810c() {
        return this.f22147b;
    }

    /* JADX INFO: renamed from: d */
    public final String m20811d() {
        return this.f22149d;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.crash.b$a */
    public enum a {
        EQUALS("equals"),
        CONTAINS("contains"),
        STARTSWITH("startswith");


        /* JADX INFO: renamed from: b */
        public static final C21513a f22150b = new C21513a(null);

        /* JADX INFO: renamed from: a */
        private final String f22155a;

        a(String str) {
            this.f22155a = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m20813a() {
            return this.f22155a;
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.crash.b$a$a, reason: collision with other inner class name */
        public static final class C21513a {
            public /* synthetic */ C21513a(C15509j c15509j) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final a m20814a(String str) {
                str.getClass();
                for (a aVar : a.values()) {
                    if (C15526s.m79938b(aVar.m20813a(), str)) {
                        return aVar;
                    }
                }
                return null;
            }

            private C21513a() {
            }
        }
    }
}
