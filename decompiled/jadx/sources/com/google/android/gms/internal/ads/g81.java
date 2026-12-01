package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class g81 {

    /* JADX INFO: renamed from: A */
    public static final String f48189A;

    /* JADX INFO: renamed from: B */
    public static final String f48190B;

    /* JADX INFO: renamed from: C */
    public static final String f48191C;

    /* JADX INFO: renamed from: D */
    public static final String f48192D;

    /* JADX INFO: renamed from: E */
    public static final String f48193E;

    /* JADX INFO: renamed from: F */
    public static final String f48194F;

    /* JADX INFO: renamed from: G */
    public static final String f48195G;

    /* JADX INFO: renamed from: H */
    public static final String f48196H;

    /* JADX INFO: renamed from: I */
    public static final String f48197I;

    /* JADX INFO: renamed from: q */
    public static final String f48198q;

    /* JADX INFO: renamed from: r */
    public static final String f48199r;

    /* JADX INFO: renamed from: s */
    public static final String f48200s;

    /* JADX INFO: renamed from: t */
    public static final String f48201t;

    /* JADX INFO: renamed from: u */
    public static final String f48202u;

    /* JADX INFO: renamed from: v */
    public static final String f48203v;

    /* JADX INFO: renamed from: w */
    public static final String f48204w;

    /* JADX INFO: renamed from: x */
    public static final String f48205x;

    /* JADX INFO: renamed from: y */
    public static final String f48206y;

    /* JADX INFO: renamed from: z */
    public static final String f48207z;

    /* JADX INFO: renamed from: a */
    public final CharSequence f48208a;

    /* JADX INFO: renamed from: b */
    public final Layout.Alignment f48209b;

    /* JADX INFO: renamed from: c */
    public final Layout.Alignment f48210c;

    /* JADX INFO: renamed from: d */
    public final Bitmap f48211d;

    /* JADX INFO: renamed from: e */
    public final float f48212e;

    /* JADX INFO: renamed from: f */
    public final int f48213f;

    /* JADX INFO: renamed from: g */
    public final int f48214g;

    /* JADX INFO: renamed from: h */
    public final float f48215h;

    /* JADX INFO: renamed from: i */
    public final int f48216i;

    /* JADX INFO: renamed from: j */
    public final float f48217j;

    /* JADX INFO: renamed from: k */
    public final float f48218k;

    /* JADX INFO: renamed from: l */
    public final int f48219l;

    /* JADX INFO: renamed from: m */
    public final float f48220m;

    /* JADX INFO: renamed from: n */
    public final int f48221n;

    /* JADX INFO: renamed from: o */
    public final float f48222o;

    /* JADX INFO: renamed from: p */
    public final int f48223p;

    static {
        f71 f71Var = new f71();
        f71Var.m49071a("");
        f71Var.m49088r();
        String str = m93.f52494a;
        f48198q = Integer.toString(0, 36);
        f48199r = Integer.toString(17, 36);
        f48200s = Integer.toString(1, 36);
        f48201t = Integer.toString(2, 36);
        Integer.toString(3, 36);
        f48202u = Integer.toString(18, 36);
        f48203v = Integer.toString(4, 36);
        f48204w = Integer.toString(5, 36);
        f48205x = Integer.toString(6, 36);
        f48206y = Integer.toString(7, 36);
        f48207z = Integer.toString(8, 36);
        f48189A = Integer.toString(9, 36);
        f48190B = Integer.toString(10, 36);
        f48191C = Integer.toString(11, 36);
        f48192D = Integer.toString(12, 36);
        f48193E = Integer.toString(13, 36);
        f48194F = Integer.toString(14, 36);
        f48195G = Integer.toString(15, 36);
        f48196H = Integer.toString(16, 36);
        f48197I = Integer.toString(19, 36);
    }

    public /* synthetic */ g81(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f10, int i10, int i11, float f11, int i12, int i13, float f12, float f13, float f14, boolean z10, int i14, int i15, float f15, int i16, byte[] bArr) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            g64.m49630a(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f48208a = SpannedString.valueOf(charSequence);
        } else {
            this.f48208a = charSequence != null ? charSequence.toString() : null;
        }
        this.f48209b = alignment;
        this.f48210c = alignment2;
        this.f48211d = bitmap;
        this.f48212e = f10;
        this.f48213f = i10;
        this.f48214g = i11;
        this.f48215h = f11;
        this.f48216i = i12;
        this.f48217j = f13;
        this.f48218k = f14;
        this.f48219l = i13;
        this.f48220m = f12;
        this.f48221n = i15;
        this.f48222o = f15;
        this.f48223p = i16;
    }

    /* JADX INFO: renamed from: a */
    public final f71 m49654a() {
        return new f71(this, null);
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m49655b() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f48208a;
        if (charSequence != null) {
            bundle.putCharSequence(f48198q, charSequence);
            if (charSequence instanceof Spanned) {
                ArrayList<? extends Parcelable> arrayListM52233a = lb1.m52233a((Spanned) charSequence);
                if (!arrayListM52233a.isEmpty()) {
                    bundle.putParcelableArrayList(f48199r, arrayListM52233a);
                }
            }
        }
        bundle.putSerializable(f48200s, this.f48209b);
        bundle.putSerializable(f48201t, this.f48210c);
        bundle.putFloat(f48203v, this.f48212e);
        bundle.putInt(f48204w, this.f48213f);
        bundle.putInt(f48205x, this.f48214g);
        bundle.putFloat(f48206y, this.f48215h);
        bundle.putInt(f48207z, this.f48216i);
        bundle.putInt(f48189A, this.f48219l);
        bundle.putFloat(f48190B, this.f48220m);
        bundle.putFloat(f48191C, this.f48217j);
        bundle.putFloat(f48192D, this.f48218k);
        bundle.putBoolean(f48194F, false);
        bundle.putInt(f48193E, -16777216);
        bundle.putInt(f48195G, this.f48221n);
        bundle.putFloat(f48196H, this.f48222o);
        bundle.putInt(f48197I, this.f48223p);
        Bitmap bitmap = this.f48211d;
        if (bitmap != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            g64.m49637h(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
            bundle.putByteArray(f48202u, byteArrayOutputStream.toByteArray());
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g81.class == obj.getClass()) {
            g81 g81Var = (g81) obj;
            if (TextUtils.equals(this.f48208a, g81Var.f48208a) && this.f48209b == g81Var.f48209b && this.f48210c == g81Var.f48210c) {
                Bitmap bitmap = this.f48211d;
                Bitmap bitmap2 = g81Var.f48211d;
                if (bitmap != null ? !(bitmap2 == null || !bitmap.sameAs(bitmap2)) : bitmap2 == null) {
                    if (this.f48212e == g81Var.f48212e && this.f48213f == g81Var.f48213f && this.f48214g == g81Var.f48214g && this.f48215h == g81Var.f48215h && this.f48216i == g81Var.f48216i && this.f48217j == g81Var.f48217j && this.f48218k == g81Var.f48218k && this.f48219l == g81Var.f48219l && this.f48220m == g81Var.f48220m && this.f48221n == g81Var.f48221n && this.f48222o == g81Var.f48222o && this.f48223p == g81Var.f48223p) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f48208a, this.f48209b, this.f48210c, this.f48211d, Float.valueOf(this.f48212e), Integer.valueOf(this.f48213f), Integer.valueOf(this.f48214g), Float.valueOf(this.f48215h), Integer.valueOf(this.f48216i), Float.valueOf(this.f48217j), Float.valueOf(this.f48218k), Boolean.FALSE, -16777216, Integer.valueOf(this.f48219l), Float.valueOf(this.f48220m), Integer.valueOf(this.f48221n), Float.valueOf(this.f48222o), Integer.valueOf(this.f48223p));
    }
}
