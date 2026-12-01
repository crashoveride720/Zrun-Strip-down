package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class yk4 extends vi4 {

    /* JADX INFO: renamed from: a */
    public final al4 f60327a;

    /* JADX INFO: renamed from: b */
    public final a65 f60328b;

    /* JADX INFO: renamed from: c */
    public final Integer f60329c;

    public yk4(al4 al4Var, a65 a65Var, Integer num) {
        this.f60327a = al4Var;
        this.f60328b = a65Var;
        this.f60329c = num;
    }

    /* JADX INFO: renamed from: d */
    public static yk4 m58270d(al4 al4Var, Integer num) throws GeneralSecurityException {
        a65 a65VarM46047a;
        if (al4Var.m46341d() == zk4.f61125b) {
            if (num == null) {
                C3558d.m15416a("For given Variant TINK the value of idRequirement must be non-null");
                return null;
            }
            a65VarM46047a = a65.m46047a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        } else {
            if (al4Var.m46341d() != zk4.f61126c) {
                throw new GeneralSecurityException("Unknown Variant: ".concat(al4Var.m46341d().toString()));
            }
            if (num != null) {
                C3558d.m15416a("For given Variant NO_PREFIX the value of idRequirement must be null");
                return null;
            }
            a65VarM46047a = a65.m46047a(new byte[0]);
        }
        return new yk4(al4Var, a65VarM46047a, num);
    }

    @Override // com.google.android.gms.internal.ads.gh4
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yh4 mo46286a() {
        return this.f60327a;
    }

    @Override // com.google.android.gms.internal.ads.gh4
    /* JADX INFO: renamed from: b */
    public final Integer mo46287b() {
        return this.f60329c;
    }

    @Override // com.google.android.gms.internal.ads.vi4
    /* JADX INFO: renamed from: c */
    public final a65 mo46288c() {
        return this.f60328b;
    }

    /* JADX INFO: renamed from: e */
    public final al4 m58271e() {
        return this.f60327a;
    }
}
