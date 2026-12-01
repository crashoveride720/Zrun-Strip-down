package com.baidu.navisdk.p159ui.routeguide.asr.viewmodel;

import android.view.View;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.viewmodel.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C6759f {

    /* JADX INFO: renamed from: a */
    private final EnumC6760g f32015a;

    /* JADX INFO: renamed from: b */
    private String f32016b;

    /* JADX INFO: renamed from: c */
    private String f32017c;

    /* JADX INFO: renamed from: d */
    private View f32018d;

    /* JADX INFO: renamed from: e */
    private int f32019e;

    /* JADX INFO: renamed from: f */
    private String f32020f;

    public /* synthetic */ C6759f(EnumC6760g enumC6760g, String str, String str2, View view, int i10, String str3, int i11, C15509j c15509j) {
        this(enumC6760g, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : view, (i11 & 16) != 0 ? 0 : i10, (i11 & 32) != 0 ? null : str3);
    }

    /* JADX INFO: renamed from: a */
    public final String m34052a() {
        return this.f32020f;
    }

    /* JADX INFO: renamed from: b */
    public final String m34053b() {
        return this.f32016b;
    }

    /* JADX INFO: renamed from: c */
    public final String m34054c() {
        return this.f32017c;
    }

    /* JADX INFO: renamed from: d */
    public final EnumC6760g m34055d() {
        return this.f32015a;
    }

    /* JADX INFO: renamed from: e */
    public final View m34056e() {
        return this.f32018d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6759f)) {
            return false;
        }
        C6759f c6759f = (C6759f) obj;
        return this.f32015a == c6759f.f32015a && C15526s.m79938b(this.f32016b, c6759f.f32016b) && C15526s.m79938b(this.f32017c, c6759f.f32017c) && C15526s.m79938b(this.f32018d, c6759f.f32018d) && this.f32019e == c6759f.f32019e && C15526s.m79938b(this.f32020f, c6759f.f32020f);
    }

    public int hashCode() {
        int iHashCode = this.f32015a.hashCode() * 31;
        String str = this.f32016b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f32017c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        View view = this.f32018d;
        int iHashCode4 = (((iHashCode3 + (view == null ? 0 : view.hashCode())) * 31) + Integer.hashCode(this.f32019e)) * 31;
        String str3 = this.f32020f;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "Event(type=" + this.f32015a + ", mainText=" + this.f32016b + ", multiPlayListenText=" + this.f32017c + ", view=" + this.f32018d + ", volume=" + this.f32019e + ", hintText=" + this.f32020f + ')';
    }

    public C6759f(EnumC6760g enumC6760g, String str, String str2, View view, int i10, String str3) {
        enumC6760g.getClass();
        this.f32015a = enumC6760g;
        this.f32016b = str;
        this.f32017c = str2;
        this.f32018d = view;
        this.f32019e = i10;
        this.f32020f = str3;
    }
}
