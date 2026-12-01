package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class lv5 {

    /* JADX INFO: renamed from: S */
    public static final /* synthetic */ int f52247S = 0;

    /* JADX INFO: renamed from: A */
    public final float f52248A;

    /* JADX INFO: renamed from: B */
    public final int f52249B;

    /* JADX INFO: renamed from: C */
    public final boolean f52250C;

    /* JADX INFO: renamed from: D */
    public final float f52251D;

    /* JADX INFO: renamed from: E */
    public final byte[] f52252E;

    /* JADX INFO: renamed from: F */
    public final int f52253F;

    /* JADX INFO: renamed from: G */
    public final y15 f52254G;

    /* JADX INFO: renamed from: H */
    public final int f52255H;

    /* JADX INFO: renamed from: I */
    public final int f52256I;

    /* JADX INFO: renamed from: J */
    public final int f52257J;

    /* JADX INFO: renamed from: K */
    public final int f52258K;

    /* JADX INFO: renamed from: L */
    public final int f52259L;

    /* JADX INFO: renamed from: M */
    public final int f52260M;

    /* JADX INFO: renamed from: N */
    public final int f52261N;

    /* JADX INFO: renamed from: O */
    public final int f52262O;

    /* JADX INFO: renamed from: P */
    public final int f52263P;

    /* JADX INFO: renamed from: Q */
    public final int f52264Q;

    /* JADX INFO: renamed from: R */
    public int f52265R;

    /* JADX INFO: renamed from: a */
    public final String f52266a;

    /* JADX INFO: renamed from: b */
    public final String f52267b;

    /* JADX INFO: renamed from: c */
    public final List f52268c;

    /* JADX INFO: renamed from: d */
    public final String f52269d;

    /* JADX INFO: renamed from: e */
    public final int f52270e;

    /* JADX INFO: renamed from: f */
    public final int f52271f;

    /* JADX INFO: renamed from: g */
    public final int f52272g;

    /* JADX INFO: renamed from: h */
    public final int f52273h;

    /* JADX INFO: renamed from: i */
    public final int f52274i;

    /* JADX INFO: renamed from: j */
    public final int f52275j;

    /* JADX INFO: renamed from: k */
    public final String f52276k;

    /* JADX INFO: renamed from: l */
    public final C9524ue f52277l;

    /* JADX INFO: renamed from: m */
    public final Object f52278m;

    /* JADX INFO: renamed from: n */
    public final String f52279n;

    /* JADX INFO: renamed from: o */
    public final String f52280o;

    /* JADX INFO: renamed from: p */
    public final String f52281p;

    /* JADX INFO: renamed from: q */
    public final int f52282q;

    /* JADX INFO: renamed from: r */
    public final int f52283r;

    /* JADX INFO: renamed from: s */
    public final List f52284s;

    /* JADX INFO: renamed from: t */
    public final zzq f52285t;

    /* JADX INFO: renamed from: u */
    public final long f52286u;

    /* JADX INFO: renamed from: v */
    public final boolean f52287v;

    /* JADX INFO: renamed from: w */
    public final int f52288w;

    /* JADX INFO: renamed from: x */
    public final int f52289x;

    /* JADX INFO: renamed from: y */
    public final int f52290y;

    /* JADX INFO: renamed from: z */
    public final int f52291z;

    static {
        new lv5(new gt5());
        String str = m93.f52494a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
        Integer.toString(8, 36);
        Integer.toString(9, 36);
        Integer.toString(10, 36);
        Integer.toString(11, 36);
        Integer.toString(12, 36);
        Integer.toString(13, 36);
        Integer.toString(14, 36);
        Integer.toString(15, 36);
        Integer.toString(16, 36);
        Integer.toString(17, 36);
        Integer.toString(18, 36);
        Integer.toString(19, 36);
        Integer.toString(20, 36);
        Integer.toString(21, 36);
        Integer.toString(22, 36);
        Integer.toString(23, 36);
        Integer.toString(24, 36);
        Integer.toString(25, 36);
        Integer.toString(26, 36);
        Integer.toString(27, 36);
        Integer.toString(28, 36);
        Integer.toString(29, 36);
        Integer.toString(30, 36);
        Integer.toString(31, 36);
        Integer.toString(32, 36);
        Integer.toString(33, 36);
        Integer.toString(34, 36);
        Integer.toString(35, 36);
        Integer.toString(36, 36);
        Integer.toString(37, 36);
        Integer.toString(38, 36);
        Integer.toString(39, 36);
        Integer.toString(40, 36);
        Integer.toString(41, 36);
    }

    public lv5(gt5 gt5Var) {
        boolean z10;
        String str;
        this.f52266a = gt5Var.m50015r();
        String strM52688I = m93.m52688I(gt5Var.m50021u());
        this.f52269d = strM52688I;
        if (gt5Var.m50019t().isEmpty() && gt5Var.m50017s() != null) {
            this.f52268c = m94.m52736s(new ox5(strM52688I, gt5Var.m50017s()));
            this.f52267b = gt5Var.m50017s();
        } else if (gt5Var.m50019t().isEmpty() || gt5Var.m50017s() != null) {
            if (!gt5Var.m50019t().isEmpty() || gt5Var.m50017s() != null) {
                int i10 = 0;
                while (true) {
                    if (i10 >= gt5Var.m50019t().size()) {
                        z10 = false;
                        break;
                    } else {
                        if (((ox5) gt5Var.m50019t().get(i10)).f54110b.equals(gt5Var.m50017s())) {
                            z10 = true;
                            break;
                        }
                        i10++;
                    }
                }
            } else {
                z10 = true;
                break;
            }
            g64.m49637h(z10);
            this.f52268c = gt5Var.m50019t();
            this.f52267b = gt5Var.m50017s();
        } else {
            this.f52268c = gt5Var.m50019t();
            List listM50019t = gt5Var.m50019t();
            Iterator it = listM50019t.iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = ((ox5) listM50019t.get(0)).f54110b;
                    break;
                }
                ox5 ox5Var = (ox5) it.next();
                if (TextUtils.equals(ox5Var.f54109a, strM52688I)) {
                    str = ox5Var.f54110b;
                    break;
                }
            }
            this.f52267b = str;
        }
        this.f52270e = gt5Var.m50023v();
        g64.m49638i(gt5Var.m50027x() == 0 || (gt5Var.m50025w() & 32768) != 0, "Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set");
        this.f52271f = gt5Var.m50025w();
        this.f52272g = gt5Var.m50027x();
        int iM50029y = gt5Var.m50029y();
        this.f52273h = iM50029y;
        int iM50031z = gt5Var.m50031z();
        this.f52274i = iM50031z;
        this.f52275j = iM50031z != -1 ? iM50031z : iM50029y;
        this.f52276k = gt5Var.m49962H();
        this.f52277l = gt5Var.m49963I();
        this.f52278m = null;
        this.f52279n = gt5Var.m49964J();
        this.f52280o = gt5Var.m49965K();
        this.f52281p = gt5Var.m49966L();
        this.f52282q = gt5Var.m49967M();
        this.f52283r = gt5Var.m49968N();
        this.f52284s = gt5Var.m49969O() == null ? Collections.EMPTY_LIST : gt5Var.m49969O();
        zzq zzqVarM49970P = gt5Var.m49970P();
        this.f52285t = zzqVarM49970P;
        this.f52286u = gt5Var.m49971Q();
        this.f52287v = gt5Var.m49972R();
        this.f52288w = gt5Var.m49973S();
        this.f52289x = gt5Var.m49974T();
        this.f52290y = gt5Var.m49975U();
        this.f52291z = gt5Var.m49976V();
        this.f52248A = gt5Var.m49977W();
        this.f52249B = gt5Var.m49978X() == -1 ? 0 : gt5Var.m49978X();
        this.f52250C = gt5Var.m49979Y();
        this.f52251D = gt5Var.m49980Z() == -1.0f ? 1.0f : gt5Var.m49980Z();
        this.f52252E = gt5Var.m49982a0();
        this.f52253F = gt5Var.m49984b0();
        this.f52254G = gt5Var.m49986c0();
        this.f52255H = gt5Var.m49988d0();
        int iM49990e0 = gt5Var.m49990e0();
        this.f52256I = iM49990e0;
        int iM49992f0 = gt5Var.m49992f0();
        this.f52257J = iM49992f0;
        if (iM49990e0 != -1 && iM49992f0 != -1 && Integer.bitCount(iM49992f0) != iM49990e0) {
            C18248r0.m88772a(y64.m58148d("channelCount and channelMask are inconsistent. channelCount=%s, channelMask=%s", Integer.valueOf(iM49990e0), Integer.valueOf(iM49992f0)));
            throw null;
        }
        this.f52258K = gt5Var.m49994g0();
        this.f52259L = gt5Var.m49951B();
        this.f52260M = gt5Var.m49953C() == -1 ? 0 : gt5Var.m49953C();
        this.f52261N = gt5Var.m49955D() != -1 ? gt5Var.m49955D() : 0;
        this.f52262O = gt5Var.m49957E();
        this.f52263P = gt5Var.m49959F();
        if (gt5Var.m49961G() != 0 || zzqVarM49970P == null) {
            this.f52264Q = gt5Var.m49961G();
        } else {
            this.f52264Q = 1;
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m52484e(lv5 lv5Var) {
        String str;
        int i10;
        int i11;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("id=");
        sb2.append(lv5Var.f52266a);
        sb2.append(", mimeType=");
        sb2.append(lv5Var.f52281p);
        String str2 = lv5Var.f52280o;
        if (str2 != null) {
            sb2.append(", container=");
            sb2.append(str2);
        }
        String str3 = lv5Var.f52279n;
        if (str3 != null) {
            sb2.append(", primaryGroupId=");
            sb2.append(str3);
        }
        int i12 = lv5Var.f52275j;
        if (i12 != -1) {
            sb2.append(", bitrate=");
            sb2.append(i12);
        }
        String str4 = lv5Var.f52276k;
        if (str4 != null) {
            sb2.append(", codecs=");
            sb2.append(str4);
        }
        zzq zzqVar = lv5Var.f52285t;
        if (zzqVar != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (int i13 = 0; i13 < zzqVar.zzb; i13++) {
                UUID uuid = zzqVar.zza(i13).zza;
                if (uuid.equals(wj3.f59132b)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(wj3.f59133c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(wj3.f59135e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(wj3.f59134d)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(wj3.f59131a)) {
                    linkedHashSet.add("universal");
                } else {
                    String string = uuid.toString();
                    StringBuilder sb3 = new StringBuilder(string.length() + 10);
                    sb3.append("unknown (");
                    sb3.append(string);
                    sb3.append(")");
                    linkedHashSet.add(sb3.toString());
                }
            }
            sb2.append(", drm=[");
            a64.m46044b(sb2, linkedHashSet, SystemInfoUtil.COMMA);
            sb2.append(']');
        }
        int i14 = lv5Var.f52288w;
        if (i14 != -1 && (i11 = lv5Var.f52289x) != -1) {
            sb2.append(", res=");
            sb2.append(i14);
            sb2.append("x");
            sb2.append(i11);
        }
        int i15 = lv5Var.f52290y;
        if (i15 != -1 && (i10 = lv5Var.f52291z) != -1) {
            sb2.append(", decRes=");
            sb2.append(i15);
            sb2.append("x");
            sb2.append(i10);
        }
        float f10 = lv5Var.f52251D;
        int i16 = uc4.f57890a;
        double d10 = f10;
        if (Math.copySign((-1.0d) + d10, 1.0d) > 0.001d && d10 != 1.0d && (!Double.isNaN(d10) || !Double.isNaN(1.0d))) {
            sb2.append(", par=");
            Object[] objArr = {Float.valueOf(f10)};
            String str5 = m93.f52494a;
            sb2.append(String.format(Locale.US, "%.3f", objArr));
        }
        y15 y15Var = lv5Var.f52254G;
        if (y15Var != null && (y15Var.m58070e() || y15Var.m58071f())) {
            sb2.append(", color=");
            sb2.append(y15Var.m58072g());
        }
        float f11 = lv5Var.f52248A;
        if (f11 != -1.0f) {
            sb2.append(", fps=");
            sb2.append(f11);
        }
        int i17 = lv5Var.f52249B;
        if (i17 != 0) {
            sb2.append(", rotation=");
            sb2.append(i17);
        }
        if (lv5Var.f52250C) {
            sb2.append(", mirrorHorizontal");
        }
        int i18 = lv5Var.f52255H;
        if (i18 != -1) {
            sb2.append(", maxSubLayers=");
            sb2.append(i18);
        }
        int i19 = lv5Var.f52256I;
        if (i19 != -1) {
            sb2.append(", channels=");
            sb2.append(i19);
        }
        int i20 = lv5Var.f52257J;
        if (i20 != -1) {
            sb2.append(", channel_mask=");
            sb2.append(i20);
        }
        int i21 = lv5Var.f52258K;
        if (i21 != -1) {
            sb2.append(", sample_rate=");
            sb2.append(i21);
        }
        String str6 = lv5Var.f52269d;
        if (str6 != null) {
            sb2.append(", language=");
            sb2.append(str6);
        }
        List list = lv5Var.f52268c;
        if (!list.isEmpty()) {
            sb2.append(", labels=[");
            a64.m46044b(sb2, oa4.m53778c(list, new x54() { // from class: com.google.android.gms.internal.ads.iu5
                @Override // com.google.android.gms.internal.ads.x54
                public final /* synthetic */ Object apply(Object obj) {
                    ox5 ox5Var = (ox5) obj;
                    int i22 = lv5.f52247S;
                    String str7 = ox5Var.f54109a;
                    String str8 = ox5Var.f54110b;
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str7).length() + 2 + String.valueOf(str8).length());
                    sb4.append(str7);
                    sb4.append(": ");
                    sb4.append(str8);
                    return sb4.toString();
                }
            }), SystemInfoUtil.COMMA);
            sb2.append("]");
        }
        int i22 = lv5Var.f52270e;
        if (i22 != 0) {
            sb2.append(", selectionFlags=[");
            String str7 = m93.f52494a;
            ArrayList arrayList = new ArrayList();
            if ((i22 & 1) != 0) {
                arrayList.add("default");
            }
            if ((i22 & 2) != 0) {
                arrayList.add("forced");
            }
            a64.m46044b(sb2, arrayList, SystemInfoUtil.COMMA);
            sb2.append("]");
        }
        int i23 = lv5Var.f52271f;
        if (i23 != 0) {
            sb2.append(", roleFlags=[");
            int i24 = i23 & 32768;
            String str8 = m93.f52494a;
            ArrayList arrayList2 = new ArrayList();
            if ((i23 & 1) != 0) {
                arrayList2.add("main");
            }
            if ((i23 & 2) != 0) {
                arrayList2.add("alt");
            }
            if ((i23 & 4) != 0) {
                arrayList2.add("supplementary");
            }
            if ((i23 & 8) != 0) {
                arrayList2.add("commentary");
            }
            if ((i23 & 16) != 0) {
                arrayList2.add("dub");
            }
            if ((i23 & 32) != 0) {
                arrayList2.add("emergency");
            }
            if ((i23 & 64) != 0) {
                arrayList2.add("caption");
            }
            if ((i23 & 128) != 0) {
                arrayList2.add("subtitle");
            }
            if ((i23 & 256) != 0) {
                arrayList2.add(HttpConstants.SIGN);
            }
            if ((i23 & 512) != 0) {
                arrayList2.add("describes-video");
            }
            if ((i23 & 1024) != 0) {
                arrayList2.add("describes-music");
            }
            if ((i23 & 2048) != 0) {
                arrayList2.add("enhanced-intelligibility");
            }
            if ((i23 & 4096) != 0) {
                arrayList2.add("transcribes-dialog");
            }
            if ((i23 & 8192) != 0) {
                arrayList2.add("easy-read");
            }
            if ((i23 & 16384) != 0) {
                arrayList2.add("trick-play");
            }
            if (i24 != 0) {
                arrayList2.add("auxiliary");
            }
            a64.m46044b(sb2, arrayList2, SystemInfoUtil.COMMA);
            sb2.append("]");
        }
        if ((i23 & 32768) != 0) {
            sb2.append(", auxiliaryTrackType=");
            int i25 = lv5Var.f52272g;
            String str9 = m93.f52494a;
            if (i25 == 0) {
                str = "undefined";
            } else if (i25 == 1) {
                str = "original";
            } else if (i25 == 2) {
                str = "depth-linear";
            } else if (i25 == 3) {
                str = "depth-inverse";
            } else {
                if (i25 != 4) {
                    C18248r0.m88772a("Unsupported auxiliary track type");
                    return null;
                }
                str = "depth metadata";
            }
            sb2.append(str);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public final gt5 m52485a() {
        return new gt5(this, null);
    }

    /* JADX INFO: renamed from: b */
    public final lv5 m52486b(int i10) {
        gt5 gt5Var = new gt5(this, null);
        gt5Var.m50011p(i10);
        return new lv5(gt5Var);
    }

    /* JADX INFO: renamed from: c */
    public final int m52487c() {
        int i10;
        int i11 = this.f52288w;
        if (i11 == -1 || (i10 = this.f52289x) == -1) {
            return -1;
        }
        return i11 * i10;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m52488d(lv5 lv5Var) {
        List list = this.f52284s;
        int size = list.size();
        List list2 = lv5Var.f52284s;
        if (size != list2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!Arrays.equals((byte[]) list.get(i10), (byte[]) list2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        int i10;
        if (this == obj) {
            return true;
        }
        if (obj != null && lv5.class == obj.getClass()) {
            lv5 lv5Var = (lv5) obj;
            int i11 = this.f52265R;
            if ((i11 == 0 || (i10 = lv5Var.f52265R) == 0 || i11 == i10) && this.f52270e == lv5Var.f52270e && this.f52271f == lv5Var.f52271f && this.f52272g == lv5Var.f52272g && this.f52273h == lv5Var.f52273h && this.f52274i == lv5Var.f52274i && this.f52282q == lv5Var.f52282q && this.f52286u == lv5Var.f52286u && this.f52288w == lv5Var.f52288w && this.f52289x == lv5Var.f52289x && this.f52290y == lv5Var.f52290y && this.f52291z == lv5Var.f52291z && this.f52249B == lv5Var.f52249B && this.f52250C == lv5Var.f52250C && this.f52253F == lv5Var.f52253F && this.f52255H == lv5Var.f52255H && this.f52256I == lv5Var.f52256I && this.f52257J == lv5Var.f52257J && this.f52258K == lv5Var.f52258K && this.f52259L == lv5Var.f52259L && this.f52260M == lv5Var.f52260M && this.f52261N == lv5Var.f52261N && this.f52262O == lv5Var.f52262O && this.f52264Q == lv5Var.f52264Q && Float.compare(this.f52248A, lv5Var.f52248A) == 0 && Float.compare(-1.0f, -1.0f) == 0 && Float.compare(this.f52251D, lv5Var.f52251D) == 0 && Objects.equals(this.f52266a, lv5Var.f52266a) && Objects.equals(this.f52267b, lv5Var.f52267b) && this.f52268c.equals(lv5Var.f52268c) && Objects.equals(this.f52276k, lv5Var.f52276k) && Objects.equals(this.f52279n, lv5Var.f52279n) && Objects.equals(this.f52280o, lv5Var.f52280o) && Objects.equals(this.f52281p, lv5Var.f52281p) && Objects.equals(this.f52269d, lv5Var.f52269d) && Arrays.equals(this.f52252E, lv5Var.f52252E) && Objects.equals(this.f52277l, lv5Var.f52277l) && Objects.equals(this.f52254G, lv5Var.f52254G) && Objects.equals(this.f52285t, lv5Var.f52285t) && m52488d(lv5Var)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f52265R;
        if (i10 != 0) {
            return i10;
        }
        String str = this.f52266a;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.f52267b;
        int iHashCode2 = ((((iHashCode + 527) * 31) + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f52268c.hashCode();
        String str3 = this.f52269d;
        int iHashCode3 = ((((((((((((((iHashCode2 * 31) + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f52270e) * 31) + this.f52271f) * 31) + Float.floatToIntBits(-1.0f)) * 31) + this.f52272g) * 31) + this.f52273h) * 31) + this.f52274i) * 31;
        String str4 = this.f52276k;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C9524ue c9524ue = this.f52277l;
        int iHashCode5 = iHashCode4 + (c9524ue == null ? 0 : c9524ue.hashCode());
        String str5 = this.f52279n;
        int iHashCode6 = ((iHashCode5 * 961) + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f52280o;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f52281p;
        int iHashCode8 = ((((((((((((((((((((((((((((((((((((((((((((((iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.f52282q) * 31) + ((int) this.f52286u)) * 31) + this.f52288w) * 31) + this.f52289x) * 31) - 1) * 31) + this.f52290y) * 31) + this.f52291z) * 31) + Float.floatToIntBits(this.f52248A)) * 31) + this.f52249B) * 31) + (this.f52250C ? 1 : 0)) * 31) + Float.floatToIntBits(this.f52251D)) * 31) + this.f52253F) * 31) + this.f52255H) * 31) + this.f52256I) * 31) + this.f52257J) * 31) + this.f52258K) * 31) + this.f52259L) * 31) + this.f52260M) * 31) + this.f52261N) * 31) + this.f52262O) * 31) - 1) * 31) - 1) * 31) + this.f52264Q;
        this.f52265R = iHashCode8;
        return iHashCode8;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f52254G);
        String str = this.f52266a;
        int length = String.valueOf(str).length();
        String str2 = this.f52267b;
        int length2 = String.valueOf(str2).length();
        String str3 = this.f52280o;
        int length3 = String.valueOf(str3).length();
        String str4 = this.f52281p;
        int length4 = String.valueOf(str4).length();
        String str5 = this.f52276k;
        int length5 = String.valueOf(str5).length();
        int i10 = this.f52275j;
        int length6 = String.valueOf(i10).length();
        String str6 = this.f52269d;
        int length7 = String.valueOf(str6).length();
        int i11 = this.f52288w;
        int length8 = String.valueOf(i11).length();
        int i12 = this.f52289x;
        int length9 = String.valueOf(i12).length();
        float f10 = this.f52248A;
        int length10 = String.valueOf(f10).length();
        int length11 = strValueOf.length();
        int i13 = this.f52256I;
        int length12 = String.valueOf(i13).length();
        int i14 = this.f52257J;
        int length13 = String.valueOf(i14).length();
        int i15 = this.f52258K;
        StringBuilder sb2 = new StringBuilder(length + 9 + length2 + 2 + length3 + 2 + length4 + 2 + length5 + 2 + length6 + 2 + length7 + 3 + length8 + 2 + length9 + 2 + length10 + 2 + length11 + 4 + length12 + 2 + length13 + 2 + String.valueOf(i15).length() + 2);
        sb2.append("Format(");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(str2);
        sb2.append(", ");
        sb2.append(str3);
        sb2.append(", ");
        sb2.append(str4);
        sb2.append(", ");
        sb2.append(str5);
        sb2.append(", ");
        sb2.append(i10);
        sb2.append(", ");
        sb2.append(str6);
        sb2.append(", [");
        sb2.append(i11);
        sb2.append(", ");
        sb2.append(i12);
        sb2.append(", ");
        sb2.append(f10);
        sb2.append(", ");
        sb2.append(strValueOf);
        sb2.append("], [");
        sb2.append(i13);
        sb2.append(", ");
        sb2.append(i14);
        sb2.append(", ");
        sb2.append(i15);
        sb2.append("])");
        return sb2.toString();
    }

    public /* synthetic */ lv5(gt5 gt5Var, byte[] bArr) {
        this(gt5Var);
    }
}
