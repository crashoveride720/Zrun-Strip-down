package com.efs.sdk.memleaksdk.monitor.internal;

import java.io.Serializable;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bx */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8399bx implements Serializable {

    /* JADX INFO: renamed from: a */
    public static final a f40862a = new a(0);
    private static final long serialVersionUID = -5113635523713591133L;

    private AbstractC8399bx() {
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bx$b */
    public static final class b extends AbstractC8399bx {

        /* JADX INFO: renamed from: d */
        public static final a f40863d = new a(0);
        private static final long serialVersionUID = 6649791455204159802L;

        /* JADX INFO: renamed from: b */
        public final String f40864b;

        /* JADX INFO: renamed from: c */
        public final String f40865c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2) {
            super((byte) 0);
            str.getClass();
            str2.getClass();
            this.f40864b = str;
            this.f40865c = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C15526s.m79938b(this.f40864b, bVar.f40864b) && C15526s.m79938b(this.f40865c, bVar.f40865c);
        }

        public int hashCode() {
            String str = this.f40864b;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.f40865c;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "instance field " + this.f40864b + '#' + this.f40865c;
        }

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bx$b$a */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(byte b10) {
                this();
            }
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bx$c */
    public static final class c extends AbstractC8399bx {

        /* JADX INFO: renamed from: c */
        public static final a f40866c = new a(0);
        private static final long serialVersionUID = -8985446122829543654L;

        /* JADX INFO: renamed from: b */
        public final String f40867b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super((byte) 0);
            str.getClass();
            this.f40867b = str;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof c) && C15526s.m79938b(this.f40867b, ((c) obj).f40867b);
            }
            return true;
        }

        public int hashCode() {
            String str = this.f40867b;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "local variable on thread " + this.f40867b;
        }

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bx$c$a */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(byte b10) {
                this();
            }
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bx$d */
    public static final class d extends AbstractC8399bx {

        /* JADX INFO: renamed from: c */
        public static final a f40868c = new a(0);
        private static final long serialVersionUID = -2651328076202244933L;

        /* JADX INFO: renamed from: b */
        public final String f40869b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super((byte) 0);
            str.getClass();
            this.f40869b = str;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof d) && C15526s.m79938b(this.f40869b, ((d) obj).f40869b);
            }
            return true;
        }

        public int hashCode() {
            String str = this.f40869b;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "native global variable referencing " + this.f40869b;
        }

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bx$d$a */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(byte b10) {
                this();
            }
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bx$e */
    public static final class e extends AbstractC8399bx {

        /* JADX INFO: renamed from: d */
        public static final a f40870d = new a(0);
        private static final long serialVersionUID = 7656908128775899611L;

        /* JADX INFO: renamed from: b */
        public final String f40871b;

        /* JADX INFO: renamed from: c */
        public final String f40872c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, String str2) {
            super((byte) 0);
            str.getClass();
            str2.getClass();
            this.f40871b = str;
            this.f40872c = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return C15526s.m79938b(this.f40871b, eVar.f40871b) && C15526s.m79938b(this.f40872c, eVar.f40872c);
        }

        public int hashCode() {
            String str = this.f40871b;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.f40872c;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "static field " + this.f40871b + '#' + this.f40872c;
        }

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bx$e$a */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(byte b10) {
                this();
            }
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bx$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b10) {
            this();
        }
    }

    public /* synthetic */ AbstractC8399bx(byte b10) {
        this();
    }
}
