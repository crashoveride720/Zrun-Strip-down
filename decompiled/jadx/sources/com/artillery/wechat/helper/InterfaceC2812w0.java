package com.artillery.wechat.helper;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.artillery.wechat.helper.w0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2812w0 {

    /* JADX INFO: renamed from: com.artillery.wechat.helper.w0$a */
    public static final class a implements InterfaceC2812w0 {

        /* JADX INFO: renamed from: a */
        public final String f13498a;

        public a(String str) {
            str.getClass();
            this.f13498a = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m12498a() {
            return this.f13498a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C15526s.m79938b(this.f13498a, ((a) obj).f13498a);
        }

        public int hashCode() {
            return this.f13498a.hashCode();
        }

        public String toString() {
            return "DirectUrl(url=" + this.f13498a + ")";
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.w0$b */
    public static final class b implements InterfaceC2812w0 {

        /* JADX INFO: renamed from: a */
        public final C2814x0 f13499a;

        public b(C2814x0 c2814x0) {
            c2814x0.getClass();
            this.f13499a = c2814x0;
        }

        /* JADX INFO: renamed from: a */
        public final C2814x0 m12499a() {
            return this.f13499a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C15526s.m79938b(this.f13499a, ((b) obj).f13499a);
        }

        public int hashCode() {
            return this.f13499a.hashCode();
        }

        public String toString() {
            return "MessageRequest(request=" + this.f13499a + ")";
        }
    }
}
