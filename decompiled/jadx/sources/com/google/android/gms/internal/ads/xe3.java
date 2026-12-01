package com.google.android.gms.internal.ads;

import com.efs.sdk.base.core.util.NetworkUtil;
import java.util.Locale;
import java.util.Objects;
import p515od.EnumC16748c;

/* JADX INFO: loaded from: classes4.dex */
public final class xe3 {

    /* JADX INFO: renamed from: a */
    public final String f59705a;

    /* JADX INFO: renamed from: b */
    public final EnumC16748c f59706b;

    /* JADX INFO: renamed from: c */
    public final String f59707c;

    public /* synthetic */ xe3(we3 we3Var, byte[] bArr) {
        this.f59705a = we3Var.m57375b();
        this.f59706b = we3Var.m57376c();
        this.f59707c = we3Var.m57377d();
    }

    /* JADX INFO: renamed from: a */
    public final String m57817a() {
        return this.f59705a;
    }

    /* JADX INFO: renamed from: b */
    public final String m57818b() {
        EnumC16748c enumC16748c = this.f59706b;
        return enumC16748c == null ? NetworkUtil.NETWORK_CLASS_UNKNOWN : enumC16748c.name().toLowerCase(Locale.ENGLISH);
    }

    /* JADX INFO: renamed from: c */
    public final String m57819c() {
        return this.f59707c;
    }

    public final boolean equals(Object obj) {
        EnumC16748c enumC16748c;
        EnumC16748c enumC16748c2;
        if (obj instanceof xe3) {
            xe3 xe3Var = (xe3) obj;
            if (this.f59705a.equals(xe3Var.f59705a) && (enumC16748c = this.f59706b) != null && (enumC16748c2 = xe3Var.f59706b) != null && enumC16748c.equals(enumC16748c2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f59705a, this.f59706b);
    }
}
