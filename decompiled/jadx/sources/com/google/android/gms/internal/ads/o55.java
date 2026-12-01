package com.google.android.gms.internal.ads;

import com.baidu.p055ar.C3007c0;
import java.security.GeneralSecurityException;
import java.util.Objects;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes4.dex */
public final class o55 extends ThreadLocal {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ p55 f53677a;

    public o55(p55 p55Var) {
        Objects.requireNonNull(p55Var);
        this.f53677a = p55Var;
    }

    @Override // java.lang.ThreadLocal
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Mac initialValue() {
        try {
            z45 z45Var = z45.f60796c;
            p55 p55Var = this.f53677a;
            Mac mac = (Mac) z45Var.m58517b(p55Var.m54118b());
            mac.init(p55Var.m54119c());
            return mac;
        } catch (GeneralSecurityException e10) {
            C3007c0.m13286a(e10);
            return null;
        }
    }
}
