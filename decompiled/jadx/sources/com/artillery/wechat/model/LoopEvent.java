package com.artillery.wechat.model;

import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes.dex */
public abstract class LoopEvent {
    private final int type;

    public static final class Continue extends LoopEvent {
        public static final Continue INSTANCE = new Continue();

        private Continue() {
            super(1, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Continue);
        }

        public int hashCode() {
            return -1395060393;
        }

        public String toString() {
            return "Continue";
        }
    }

    public static final class End extends LoopEvent {
        public static final End INSTANCE = new End();

        private End() {
            super(0, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof End);
        }

        public int hashCode() {
            return -892766677;
        }

        public String toString() {
            return "End";
        }
    }

    public static final class FAIL extends LoopEvent {
        public static final FAIL INSTANCE = new FAIL();

        private FAIL() {
            super(2, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof FAIL);
        }

        public int hashCode() {
            return -1905977426;
        }

        public String toString() {
            return "FAIL";
        }
    }

    public static final class LoginCanceled extends LoopEvent {
        public static final LoginCanceled INSTANCE = new LoginCanceled();

        private LoginCanceled() {
            super(3, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof LoginCanceled);
        }

        public int hashCode() {
            return 1079437426;
        }

        public String toString() {
            return "LoginCanceled";
        }
    }

    private LoopEvent(int i10) {
        this.type = i10;
    }

    public final int getType() {
        return this.type;
    }

    public /* synthetic */ LoopEvent(int i10, C15509j c15509j) {
        this(i10);
    }
}
