package com.google.android.gms.internal.ads;

import com.qix.library.command.CommandCode;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.qg */
/* JADX INFO: loaded from: classes4.dex */
public final class C9377qg {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9293o7 f54966a;

    /* JADX INFO: renamed from: b */
    public boolean f54967b;

    /* JADX INFO: renamed from: c */
    public boolean f54968c;

    /* JADX INFO: renamed from: d */
    public boolean f54969d;

    /* JADX INFO: renamed from: e */
    public int f54970e;

    /* JADX INFO: renamed from: f */
    public int f54971f;

    /* JADX INFO: renamed from: g */
    public long f54972g;

    /* JADX INFO: renamed from: h */
    public long f54973h;

    public C9377qg(InterfaceC9293o7 interfaceC9293o7) {
        this.f54966a = interfaceC9293o7;
    }

    /* JADX INFO: renamed from: a */
    public final void m54689a() {
        this.f54967b = false;
        this.f54968c = false;
        this.f54969d = false;
        this.f54970e = -1;
    }

    /* JADX INFO: renamed from: b */
    public final void m54690b(int i10, long j10) {
        boolean z10;
        this.f54970e = i10;
        this.f54969d = false;
        if (i10 == 182) {
            z10 = true;
        } else if (i10 == 179) {
            i10 = 179;
            z10 = true;
        } else {
            z10 = false;
        }
        this.f54967b = z10;
        this.f54968c = i10 == 182;
        this.f54971f = 0;
        this.f54973h = j10;
    }

    /* JADX INFO: renamed from: c */
    public final void m54691c(byte[] bArr, int i10, int i11) {
        if (this.f54968c) {
            int i12 = this.f54971f;
            int i13 = (i10 + 1) - i12;
            if (i13 >= i11) {
                this.f54971f = i12 + (i11 - i10);
            } else {
                this.f54969d = ((bArr[i13] & CommandCode.COMMAND_REQ_UPDATE) >> 6) == 0;
                this.f54968c = false;
            }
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
    /* JADX INFO: renamed from: d */
    public final void m54692d(long j10, int i10, boolean z10) {
        g64.m49637h(this.f54973h != -9223372036854775807L);
        if (this.f54970e == 182 && z10 && this.f54967b) {
            this.f54966a.mo47479e(this.f54973h, this.f54969d ? 1 : 0, (int) (j10 - this.f54972g), i10, null);
        }
        if (this.f54970e != 179) {
            this.f54972g = j10;
        }
    }
}
