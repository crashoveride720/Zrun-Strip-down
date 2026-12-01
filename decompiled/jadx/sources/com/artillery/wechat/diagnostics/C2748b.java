package com.artillery.wechat.diagnostics;

import kotlin.jvm.internal.C15509j;
import p687vo.C19614g0;

/* JADX INFO: renamed from: com.artillery.wechat.diagnostics.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2748b {

    /* JADX INFO: renamed from: c */
    public static final a f13060c = new a(null);

    /* JADX INFO: renamed from: a */
    public final String f13061a;

    /* JADX INFO: renamed from: b */
    public final String f13062b;

    public C2748b(String str, String str2) {
        this.f13061a = str;
        this.f13062b = str2;
    }

    /* JADX INFO: renamed from: a */
    public final String m11868a() {
        return this.f13062b;
    }

    /* JADX INFO: renamed from: b */
    public final String m11869b() {
        return this.f13061a;
    }

    /* JADX INFO: renamed from: com.artillery.wechat.diagnostics.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m11871a(String str) {
            String string;
            if (str != null) {
                if (str.length() > 256) {
                    str = null;
                }
                if (str != null && (string = C19614g0.m93920m1(str).toString()) != null && string.length() > 0) {
                    for (int i10 = 0; i10 < string.length(); i10++) {
                        if (!Character.isISOControl(string.charAt(i10))) {
                        }
                    }
                    return string;
                }
            }
            return null;
        }

        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final C2748b m11870a(String str, String str2) {
            return new C2748b(m11871a(str), m11871a(str2), null);
        }
    }

    public /* synthetic */ C2748b(String str, String str2, C15509j c15509j) {
        this(str, str2);
    }
}
