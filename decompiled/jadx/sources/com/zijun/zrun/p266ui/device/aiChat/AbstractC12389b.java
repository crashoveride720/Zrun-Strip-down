package com.zijun.zrun.p266ui.device.aiChat;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.b */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12389b {

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.b$a */
    public static final class a extends AbstractC12389b {

        /* JADX INFO: renamed from: a */
        public final String f69841a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(null);
            str.getClass();
            this.f69841a = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m67225a() {
            return this.f69841a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C15526s.m79938b(this.f69841a, ((a) obj).f69841a);
        }

        public int hashCode() {
            return this.f69841a.hashCode();
        }

        public String toString() {
            return "Error(message=" + this.f69841a + ")";
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.b$b */
    public static final class b extends AbstractC12389b {

        /* JADX INFO: renamed from: a */
        public static final b f69842a = new b();

        public b() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return 1317368790;
        }

        public String toString() {
            return "Idle";
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.b$c */
    public static final class c extends AbstractC12389b {

        /* JADX INFO: renamed from: a */
        public static final c f69843a = new c();

        public c() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return -1361874920;
        }

        public String toString() {
            return "Sending";
        }
    }

    public /* synthetic */ AbstractC12389b(C15509j c15509j) {
        this();
    }

    public AbstractC12389b() {
    }
}
