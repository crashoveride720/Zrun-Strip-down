package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes.dex */
@Keep
public abstract class ReceiveType {
    public static final Companion Companion = new Companion(null);
    private final int type;

    @Keep
    public static final class Receive extends ReceiveType {
        public static final Receive INSTANCE = new Receive();

        private Receive() {
            super(1, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Receive);
        }

        public int hashCode() {
            return -983905894;
        }

        public String toString() {
            return "Receive";
        }
    }

    @Keep
    public static final class SDKSend extends ReceiveType {
        public static final SDKSend INSTANCE = new SDKSend();

        private SDKSend() {
            super(3, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SDKSend);
        }

        public int hashCode() {
            return -1063869031;
        }

        public String toString() {
            return "SDKSend";
        }
    }

    @Keep
    public static final class Send extends ReceiveType {
        public static final Send INSTANCE = new Send();

        private Send() {
            super(2, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Send);
        }

        public int hashCode() {
            return 1593363505;
        }

        public String toString() {
            return "Send";
        }
    }

    private ReceiveType(int i10) {
        this.type = i10;
    }

    public final int getType() {
        return this.type;
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        public static /* synthetic */ ReceiveType of$default(Companion companion, Integer num, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                num = null;
            }
            return companion.m12556of(num);
        }

        @Keep
        /* JADX INFO: renamed from: of */
        public final ReceiveType m12556of(Integer num) {
            Receive receive = Receive.INSTANCE;
            int type = receive.getType();
            if (num == null || num.intValue() != type) {
                if (num == null || num.intValue() != 0) {
                    int type2 = Send.INSTANCE.getType();
                    if (num == null || num.intValue() != type2) {
                        SDKSend sDKSend = SDKSend.INSTANCE;
                        int type3 = sDKSend.getType();
                        if (num != null && num.intValue() == type3) {
                            return sDKSend;
                        }
                    }
                }
                return Send.INSTANCE;
            }
            return receive;
        }

        private Companion() {
        }
    }

    public /* synthetic */ ReceiveType(int i10, C15509j c15509j) {
        this(i10);
    }
}
