package com.efs.sdk.memleaksdk.monitor.internal;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cb */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8404cb {

    /* JADX INFO: renamed from: a */
    public static final d f40884a = new d(0);

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cb$a */
    public static final class a extends AbstractC8404cb {

        /* JADX INFO: renamed from: b */
        final boolean f40885b;

        public a(boolean z10) {
            super((byte) 0);
            this.f40885b = z10;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof a) && this.f40885b == ((a) obj).f40885b;
            }
            return true;
        }

        public int hashCode() {
            boolean z10 = this.f40885b;
            if (z10) {
                return 1;
            }
            return z10 ? 1 : 0;
        }

        public String toString() {
            return "BooleanHolder(value=" + this.f40885b + ")";
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cb$b */
    public static final class b extends AbstractC8404cb {

        /* JADX INFO: renamed from: b */
        private final byte f40886b;

        public b(byte b10) {
            super((byte) 0);
            this.f40886b = b10;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof b) && this.f40886b == ((b) obj).f40886b;
            }
            return true;
        }

        public int hashCode() {
            return Byte.hashCode(this.f40886b);
        }

        public String toString() {
            return "ByteHolder(value=" + ((int) this.f40886b) + ")";
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cb$c */
    public static final class c extends AbstractC8404cb {

        /* JADX INFO: renamed from: b */
        private final char f40887b;

        public c(char c10) {
            super((byte) 0);
            this.f40887b = c10;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof c) && this.f40887b == ((c) obj).f40887b;
            }
            return true;
        }

        public int hashCode() {
            return Character.hashCode(this.f40887b);
        }

        public String toString() {
            return "CharHolder(value=" + this.f40887b + ")";
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cb$e */
    public static final class e extends AbstractC8404cb {

        /* JADX INFO: renamed from: b */
        private final double f40888b;

        public e(double d10) {
            super((byte) 0);
            this.f40888b = d10;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof e) && Double.compare(this.f40888b, ((e) obj).f40888b) == 0;
            }
            return true;
        }

        public int hashCode() {
            return Double.hashCode(this.f40888b);
        }

        public String toString() {
            return "DoubleHolder(value=" + this.f40888b + ")";
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cb$f */
    public static final class f extends AbstractC8404cb {

        /* JADX INFO: renamed from: b */
        private final float f40889b;

        public f(float f10) {
            super((byte) 0);
            this.f40889b = f10;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof f) && Float.compare(this.f40889b, ((f) obj).f40889b) == 0;
            }
            return true;
        }

        public int hashCode() {
            return Float.hashCode(this.f40889b);
        }

        public String toString() {
            return "FloatHolder(value=" + this.f40889b + ")";
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cb$g */
    public static final class g extends AbstractC8404cb {

        /* JADX INFO: renamed from: b */
        final int f40890b;

        public g(int i10) {
            super((byte) 0);
            this.f40890b = i10;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof g) && this.f40890b == ((g) obj).f40890b;
            }
            return true;
        }

        public int hashCode() {
            return Integer.hashCode(this.f40890b);
        }

        public String toString() {
            return "IntHolder(value=" + this.f40890b + ")";
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cb$h */
    public static final class h extends AbstractC8404cb {

        /* JADX INFO: renamed from: b */
        final long f40891b;

        public h(long j10) {
            super((byte) 0);
            this.f40891b = j10;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof h) && this.f40891b == ((h) obj).f40891b;
            }
            return true;
        }

        public int hashCode() {
            return Long.hashCode(this.f40891b);
        }

        public String toString() {
            return "LongHolder(value=" + this.f40891b + ")";
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cb$i */
    public static final class i extends AbstractC8404cb {

        /* JADX INFO: renamed from: b */
        public final long f40892b;

        public i(long j10) {
            super((byte) 0);
            this.f40892b = j10;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m44431a() {
            return this.f40892b == 0;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof i) && this.f40892b == ((i) obj).f40892b;
            }
            return true;
        }

        public int hashCode() {
            return Long.hashCode(this.f40892b);
        }

        public String toString() {
            return "ReferenceHolder(value=" + this.f40892b + ")";
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cb$j */
    public static final class j extends AbstractC8404cb {

        /* JADX INFO: renamed from: b */
        private final short f40893b;

        public j(short s10) {
            super((byte) 0);
            this.f40893b = s10;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof j) && this.f40893b == ((j) obj).f40893b;
            }
            return true;
        }

        public int hashCode() {
            return Short.hashCode(this.f40893b);
        }

        public String toString() {
            return "ShortHolder(value=" + ((int) this.f40893b) + ")";
        }
    }

    private AbstractC8404cb() {
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cb$d */
    public static final class d {
        private d() {
        }

        public /* synthetic */ d(byte b10) {
            this();
        }
    }

    public /* synthetic */ AbstractC8404cb(byte b10) {
        this();
    }
}
