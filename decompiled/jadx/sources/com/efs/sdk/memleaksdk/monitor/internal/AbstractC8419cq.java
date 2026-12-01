package com.efs.sdk.memleaksdk.monitor.internal;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cq */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8419cq {

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cq$b */
    public interface b {
        /* JADX INFO: renamed from: f */
        C8389bn mo44524f();
    }

    private AbstractC8419cq() {
    }

    /* JADX INFO: renamed from: a */
    public abstract long mo44519a();

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cq$a */
    public static abstract class a extends AbstractC8419cq {
        private a() {
            super((byte) 0);
        }

        /* JADX INFO: renamed from: b */
        public abstract AbstractC8419cq mo44520b();

        /* JADX INFO: renamed from: c */
        public abstract C8386bk.b mo44521c();

        /* JADX INFO: renamed from: d */
        public abstract String mo44522d();

        /* JADX INFO: renamed from: e */
        public abstract long mo44523e();

        public /* synthetic */ a(byte b10) {
            this();
        }

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cq$a$b */
        public static final class b extends a {

            /* JADX INFO: renamed from: a */
            private final long f41037a;

            /* JADX INFO: renamed from: b */
            private final AbstractC8419cq f41038b;

            /* JADX INFO: renamed from: c */
            private final C8386bk.b f41039c;

            /* JADX INFO: renamed from: d */
            private final String f41040d;

            /* JADX INFO: renamed from: e */
            private final long f41041e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j10, AbstractC8419cq abstractC8419cq, C8386bk.b bVar, String str, long j11) {
                super((byte) 0);
                abstractC8419cq.getClass();
                bVar.getClass();
                str.getClass();
                this.f41037a = j10;
                this.f41038b = abstractC8419cq;
                this.f41039c = bVar;
                this.f41040d = str;
                this.f41041e = j11;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8419cq
            /* JADX INFO: renamed from: a */
            public long mo44519a() {
                return this.f41037a;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8419cq.a
            /* JADX INFO: renamed from: b */
            public AbstractC8419cq mo44520b() {
                return this.f41038b;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8419cq.a
            /* JADX INFO: renamed from: c */
            public C8386bk.b mo44521c() {
                return this.f41039c;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8419cq.a
            /* JADX INFO: renamed from: d */
            public String mo44522d() {
                return this.f41040d;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8419cq.a
            /* JADX INFO: renamed from: e */
            public long mo44523e() {
                return this.f41041e;
            }

            public /* synthetic */ b(long j10, AbstractC8419cq abstractC8419cq, C8386bk.b bVar, String str, long j11, int i10) {
                this(j10, abstractC8419cq, bVar, str, (i10 & 16) != 0 ? 0L : j11);
            }
        }

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cq$a$a, reason: collision with other inner class name */
        public static final class C21555a extends a implements b {

            /* JADX INFO: renamed from: a */
            private final long f41031a;

            /* JADX INFO: renamed from: b */
            private final AbstractC8419cq f41032b;

            /* JADX INFO: renamed from: c */
            private final C8386bk.b f41033c;

            /* JADX INFO: renamed from: d */
            private final String f41034d;

            /* JADX INFO: renamed from: e */
            private final C8389bn f41035e;

            /* JADX INFO: renamed from: f */
            private final long f41036f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21555a(long j10, AbstractC8419cq abstractC8419cq, C8386bk.b bVar, String str, C8389bn c8389bn, long j11) {
                super((byte) 0);
                abstractC8419cq.getClass();
                bVar.getClass();
                str.getClass();
                c8389bn.getClass();
                this.f41031a = j10;
                this.f41032b = abstractC8419cq;
                this.f41033c = bVar;
                this.f41034d = str;
                this.f41035e = c8389bn;
                this.f41036f = j11;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8419cq
            /* JADX INFO: renamed from: a */
            public long mo44519a() {
                return this.f41031a;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8419cq.a
            /* JADX INFO: renamed from: b */
            public AbstractC8419cq mo44520b() {
                return this.f41032b;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8419cq.a
            /* JADX INFO: renamed from: c */
            public C8386bk.b mo44521c() {
                return this.f41033c;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8419cq.a
            /* JADX INFO: renamed from: d */
            public String mo44522d() {
                return this.f41034d;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8419cq.a
            /* JADX INFO: renamed from: e */
            public long mo44523e() {
                return this.f41036f;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8419cq.b
            /* JADX INFO: renamed from: f */
            public C8389bn mo44524f() {
                return this.f41035e;
            }

            public /* synthetic */ C21555a(long j10, AbstractC8419cq abstractC8419cq, C8386bk.b bVar, String str, C8389bn c8389bn, long j11, int i10) {
                this(j10, abstractC8419cq, bVar, str, c8389bn, (i10 & 32) != 0 ? 0L : j11);
            }
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cq$c */
    public static abstract class c extends AbstractC8419cq {

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cq$c$a */
        public static final class a extends c implements b {

            /* JADX INFO: renamed from: a */
            private final long f41042a;

            /* JADX INFO: renamed from: b */
            private final AbstractC8363ap f41043b;

            /* JADX INFO: renamed from: c */
            private final C8389bn f41044c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j10, AbstractC8363ap abstractC8363ap, C8389bn c8389bn) {
                super((byte) 0);
                abstractC8363ap.getClass();
                c8389bn.getClass();
                this.f41042a = j10;
                this.f41043b = abstractC8363ap;
                this.f41044c = c8389bn;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8419cq
            /* JADX INFO: renamed from: a */
            public long mo44519a() {
                return this.f41042a;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8419cq.c
            /* JADX INFO: renamed from: b */
            public AbstractC8363ap mo44525b() {
                return this.f41043b;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8419cq.b
            /* JADX INFO: renamed from: f */
            public C8389bn mo44524f() {
                return this.f41044c;
            }
        }

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cq$c$b */
        public static final class b extends c {

            /* JADX INFO: renamed from: a */
            private final long f41045a;

            /* JADX INFO: renamed from: b */
            private final AbstractC8363ap f41046b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j10, AbstractC8363ap abstractC8363ap) {
                super((byte) 0);
                abstractC8363ap.getClass();
                this.f41045a = j10;
                this.f41046b = abstractC8363ap;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8419cq
            /* JADX INFO: renamed from: a */
            public long mo44519a() {
                return this.f41045a;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8419cq.c
            /* JADX INFO: renamed from: b */
            public AbstractC8363ap mo44525b() {
                return this.f41046b;
            }
        }

        private c() {
            super((byte) 0);
        }

        /* JADX INFO: renamed from: b */
        public abstract AbstractC8363ap mo44525b();

        public /* synthetic */ c(byte b10) {
            this();
        }
    }

    public /* synthetic */ AbstractC8419cq(byte b10) {
        this();
    }
}
