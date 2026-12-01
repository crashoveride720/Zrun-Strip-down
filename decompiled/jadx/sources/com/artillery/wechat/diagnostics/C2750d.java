package com.artillery.wechat.diagnostics;

import kotlin.jvm.internal.C15509j;
import p687vo.C19614g0;

/* JADX INFO: renamed from: com.artillery.wechat.diagnostics.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2750d {

    /* JADX INFO: renamed from: c */
    public static final a f13087c = new a(null);

    /* JADX INFO: renamed from: a */
    public final String f13088a;

    /* JADX INFO: renamed from: b */
    public final String f13089b;

    public C2750d(String str, String str2) {
        this.f13088a = str;
        this.f13089b = str2;
    }

    /* JADX INFO: renamed from: a */
    public final String m11893a() {
        return this.f13089b;
    }

    /* JADX INFO: renamed from: b */
    public final String m11894b() {
        return this.f13088a;
    }

    /* JADX INFO: renamed from: com.artillery.wechat.diagnostics.d$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m11896a(String str) {
            if (str == null || str.length() > 256 || C19614g0.m93923o0(str)) {
                return null;
            }
            for (int i10 = 0; i10 < str.length(); i10++) {
                if (Character.isISOControl(str.charAt(i10))) {
                    return null;
                }
            }
            return str;
        }

        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final C2750d m11895a(String str, String str2) {
            return new C2750d(m11896a(str), m11896a(str2), null);
        }
    }

    public /* synthetic */ C2750d(String str, String str2, C15509j c15509j) {
        this(str, str2);
    }
}
