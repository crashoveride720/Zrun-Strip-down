package com.artillery.wechat.exts;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes.dex */
@Keep
public abstract class ProxyType {
    public static final C2761a Companion = new C2761a(null);
    private final int type;

    @Keep
    public static final class SystemAgent extends ProxyType {
        public static final SystemAgent INSTANCE = new SystemAgent();

        private SystemAgent() {
            super(100, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SystemAgent);
        }

        public int hashCode() {
            return -1378883225;
        }

        public String toString() {
            return "SystemAgent";
        }
    }

    @Keep
    public static final class WeChatAgent extends ProxyType {
        public static final WeChatAgent INSTANCE = new WeChatAgent();

        private WeChatAgent() {
            super(8, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof WeChatAgent);
        }

        public int hashCode() {
            return 2023486128;
        }

        public String toString() {
            return "WeChatAgent";
        }
    }

    @Keep
    public static final class WhatsAppAgent extends ProxyType {
        public static final WhatsAppAgent INSTANCE = new WhatsAppAgent();

        private WhatsAppAgent() {
            super(9, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof WhatsAppAgent);
        }

        public int hashCode() {
            return 1028844484;
        }

        public String toString() {
            return "WhatsAppAgent";
        }
    }

    private ProxyType(int i10) {
        this.type = i10;
    }

    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: com.artillery.wechat.exts.ProxyType$a */
    public static final class C2761a {
        public /* synthetic */ C2761a(C15509j c15509j) {
            this();
        }

        public C2761a() {
        }
    }

    public /* synthetic */ ProxyType(int i10, C15509j c15509j) {
        this(i10);
    }
}
