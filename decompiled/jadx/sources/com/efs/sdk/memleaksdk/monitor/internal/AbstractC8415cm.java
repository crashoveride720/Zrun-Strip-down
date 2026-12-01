package com.efs.sdk.memleaksdk.monitor.internal;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cm */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8415cm {

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cm$a */
    public static final class a extends AbstractC8415cm {

        /* JADX INFO: renamed from: a */
        public final long f40977a;

        /* JADX INFO: renamed from: b */
        public final int f40978b;

        /* JADX INFO: renamed from: c */
        final int f40979c;

        /* JADX INFO: renamed from: d */
        private final long f40980d;

        /* JADX INFO: renamed from: e */
        private final long f40981e;

        public a(long j10, long j11, int i10, long j12, int i11) {
            super((byte) 0);
            this.f40980d = j10;
            this.f40977a = j11;
            this.f40978b = i10;
            this.f40981e = j12;
            this.f40979c = i11;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8415cm
        /* JADX INFO: renamed from: a */
        public long mo44489a() {
            return this.f40980d;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8415cm
        /* JADX INFO: renamed from: b */
        public long mo44490b() {
            return this.f40981e;
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cm$b */
    public static final class b extends AbstractC8415cm {

        /* JADX INFO: renamed from: a */
        public final long f40982a;

        /* JADX INFO: renamed from: b */
        private final long f40983b;

        /* JADX INFO: renamed from: c */
        private final long f40984c;

        public b(long j10, long j11, long j12) {
            super((byte) 0);
            this.f40983b = j10;
            this.f40982a = j11;
            this.f40984c = j12;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8415cm
        /* JADX INFO: renamed from: a */
        public long mo44489a() {
            return this.f40983b;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8415cm
        /* JADX INFO: renamed from: b */
        public long mo44490b() {
            return this.f40984c;
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cm$c */
    public static final class c extends AbstractC8415cm {

        /* JADX INFO: renamed from: a */
        public final long f40985a;

        /* JADX INFO: renamed from: b */
        private final long f40986b;

        /* JADX INFO: renamed from: c */
        private final long f40987c;

        public c(long j10, long j11, long j12) {
            super((byte) 0);
            this.f40986b = j10;
            this.f40985a = j11;
            this.f40987c = j12;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8415cm
        /* JADX INFO: renamed from: a */
        public long mo44489a() {
            return this.f40986b;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8415cm
        /* JADX INFO: renamed from: b */
        public long mo44490b() {
            return this.f40987c;
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cm$d */
    public static final class d extends AbstractC8415cm {

        /* JADX INFO: renamed from: a */
        private final byte f40988a;

        /* JADX INFO: renamed from: b */
        private final long f40989b;

        /* JADX INFO: renamed from: c */
        private final long f40990c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j10, EnumC8393br enumC8393br, long j11) {
            super((byte) 0);
            enumC8393br.getClass();
            this.f40989b = j10;
            this.f40990c = j11;
            this.f40988a = (byte) enumC8393br.ordinal();
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8415cm
        /* JADX INFO: renamed from: a */
        public long mo44489a() {
            return this.f40989b;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8415cm
        /* JADX INFO: renamed from: b */
        public long mo44490b() {
            return this.f40990c;
        }

        /* JADX INFO: renamed from: c */
        public final EnumC8393br m44491c() {
            return EnumC8393br.values()[this.f40988a];
        }
    }

    private AbstractC8415cm() {
    }

    /* JADX INFO: renamed from: a */
    public abstract long mo44489a();

    /* JADX INFO: renamed from: b */
    public abstract long mo44490b();

    public /* synthetic */ AbstractC8415cm(byte b10) {
        this();
    }
}
