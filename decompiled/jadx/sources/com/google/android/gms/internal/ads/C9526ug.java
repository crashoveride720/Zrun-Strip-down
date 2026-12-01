package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ug */
/* JADX INFO: loaded from: classes4.dex */
public final class C9526ug {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9293o7 f57931a;

    /* JADX INFO: renamed from: b */
    public long f57932b;

    /* JADX INFO: renamed from: c */
    public boolean f57933c;

    /* JADX INFO: renamed from: d */
    public int f57934d;

    /* JADX INFO: renamed from: e */
    public long f57935e;

    /* JADX INFO: renamed from: f */
    public boolean f57936f;

    /* JADX INFO: renamed from: g */
    public boolean f57937g;

    /* JADX INFO: renamed from: h */
    public boolean f57938h;

    /* JADX INFO: renamed from: i */
    public boolean f57939i;

    /* JADX INFO: renamed from: j */
    public boolean f57940j;

    /* JADX INFO: renamed from: k */
    public long f57941k;

    /* JADX INFO: renamed from: l */
    public long f57942l;

    /* JADX INFO: renamed from: m */
    public boolean f57943m;

    public C9526ug(InterfaceC9293o7 interfaceC9293o7) {
        this.f57931a = interfaceC9293o7;
    }

    /* JADX INFO: renamed from: a */
    public final void m56585a() {
        this.f57936f = false;
        this.f57937g = false;
        this.f57938h = false;
        this.f57939i = false;
        this.f57940j = false;
    }

    /* JADX INFO: renamed from: b */
    public final void m56586b(long j10, int i10, int i11, long j11, boolean z10) {
        this.f57937g = false;
        this.f57938h = false;
        this.f57935e = j11;
        this.f57934d = 0;
        this.f57932b = j10;
        if (i11 >= 32 && i11 != 40) {
            if (this.f57939i && !this.f57940j) {
                if (z10) {
                    m56589e(i10);
                }
                this.f57939i = false;
            }
            if (i11 <= 35 || i11 == 39) {
                this.f57938h = !this.f57940j;
                this.f57940j = true;
            }
        }
        boolean z11 = i11 >= 16 && i11 <= 21;
        this.f57933c = z11;
        this.f57936f = z11 || i11 <= 9;
    }

    /* JADX INFO: renamed from: c */
    public final void m56587c(byte[] bArr, int i10, int i11) {
        if (this.f57936f) {
            int i12 = this.f57934d;
            int i13 = (i10 + 2) - i12;
            if (i13 >= i11) {
                this.f57934d = i12 + (i11 - i10);
            } else {
                this.f57937g = (bArr[i13] & 128) != 0;
                this.f57936f = false;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m56588d(long j10, int i10, boolean z10) {
        if (this.f57940j && this.f57937g) {
            this.f57943m = this.f57933c;
            this.f57940j = false;
        } else if (this.f57938h || this.f57937g) {
            if (z10 && this.f57939i) {
                m56589e(i10 + ((int) (j10 - this.f57932b)));
            }
            this.f57941k = this.f57932b;
            this.f57942l = this.f57935e;
            this.f57943m = this.f57933c;
            this.f57939i = true;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: e */
    public final void m56589e(int i10) {
        long j10 = this.f57942l;
        if (j10 != -9223372036854775807L) {
            long j11 = this.f57932b;
            long j12 = this.f57941k;
            if (j11 == j12) {
                return;
            }
            int i11 = (int) (j11 - j12);
            this.f57931a.mo47479e(j10, this.f57943m ? 1 : 0, i11, i10, null);
        }
    }
}
