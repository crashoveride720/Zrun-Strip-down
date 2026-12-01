package com.google.android.gms.internal.ads;

import com.jieli.jl_rcsp.constant.Command;

/* JADX INFO: loaded from: classes4.dex */
public final class df0 {

    /* JADX INFO: renamed from: d */
    public static final df0 f45924d = new df0(0, 0, 1.0f);

    /* JADX INFO: renamed from: a */
    public final int f45925a;

    /* JADX INFO: renamed from: b */
    public final int f45926b;

    /* JADX INFO: renamed from: c */
    public final float f45927c;

    static {
        String str = m93.f52494a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(3, 36);
    }

    public df0(int i10, int i11, float f10) {
        this.f45925a = i10;
        this.f45926b = i11;
        this.f45927c = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof df0) {
            df0 df0Var = (df0) obj;
            if (this.f45925a == df0Var.f45925a && this.f45926b == df0Var.f45926b && this.f45927c == df0Var.f45927c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f45925a + Command.CMD_GET_DEVICE_CONFIG_INFO) * 31) + this.f45926b) * 31) + Float.floatToRawIntBits(this.f45927c);
    }
}
