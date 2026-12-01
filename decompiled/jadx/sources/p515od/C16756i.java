package p515od;

import ae.C0186f;
import android.content.Context;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.C1167l;
import com.baidu.platform.comapi.UIMsg;
import com.google.android.gms.ads.internal.client.zzr;
import p680vd.C19466x;

/* JADX INFO: renamed from: od.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C16756i {

    /* JADX INFO: renamed from: j */
    public static final C16756i f87008j = new C16756i(320, 50, "320x50_mb");

    /* JADX INFO: renamed from: k */
    public static final C16756i f87009k = new C16756i(468, 60, "468x60_as");

    /* JADX INFO: renamed from: l */
    public static final C16756i f87010l = new C16756i(320, 100, "320x100_as");

    /* JADX INFO: renamed from: m */
    public static final C16756i f87011m = new C16756i(728, 90, "728x90_as");

    /* JADX INFO: renamed from: n */
    public static final C16756i f87012n = new C16756i(300, C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION, "300x250_as");

    /* JADX INFO: renamed from: o */
    public static final C16756i f87013o = new C16756i(160, UIMsg.MSG_MAP_PANO_DATA, "160x600_as");

    /* JADX INFO: renamed from: p */
    @Deprecated
    public static final C16756i f87014p = new C16756i(-1, -2, "smart_banner");

    /* JADX INFO: renamed from: q */
    public static final C16756i f87015q = new C16756i(-3, -4, "fluid");

    /* JADX INFO: renamed from: r */
    public static final C16756i f87016r = new C16756i(0, 0, "invalid");

    /* JADX INFO: renamed from: s */
    public static final C16756i f87017s = new C16756i(50, 50, "50x50_mb");

    /* JADX INFO: renamed from: a */
    public final int f87018a;

    /* JADX INFO: renamed from: b */
    public final int f87019b;

    /* JADX INFO: renamed from: c */
    public final String f87020c;

    /* JADX INFO: renamed from: d */
    public boolean f87021d;

    /* JADX INFO: renamed from: e */
    public boolean f87022e;

    /* JADX INFO: renamed from: f */
    public boolean f87023f;

    /* JADX INFO: renamed from: g */
    public int f87024g;

    /* JADX INFO: renamed from: h */
    public boolean f87025h;

    /* JADX INFO: renamed from: i */
    public int f87026i;

    public C16756i(int i10, int i11) {
        String strValueOf = i10 == -1 ? "FULL" : String.valueOf(i10);
        String strValueOf2 = i11 == -2 ? "AUTO" : String.valueOf(i11);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf).length() + 1 + String.valueOf(strValueOf2).length() + 3);
        sb2.append(strValueOf);
        sb2.append("x");
        sb2.append(strValueOf2);
        sb2.append("_as");
        this(i10, i11, sb2.toString());
    }

    /* JADX INFO: renamed from: a */
    public int m83888a() {
        return this.f87019b;
    }

    /* JADX INFO: renamed from: b */
    public int m83889b(Context context) {
        int i10 = this.f87019b;
        if (i10 == -4 || i10 == -3) {
            return -1;
        }
        if (i10 == -2) {
            return zzr.zza(context.getResources().getDisplayMetrics());
        }
        C19466x.m93622a();
        return C0186f.m854e(context, i10);
    }

    /* JADX INFO: renamed from: c */
    public int m83890c() {
        return this.f87018a;
    }

    /* JADX INFO: renamed from: d */
    public int m83891d(Context context) {
        int i10 = this.f87018a;
        if (i10 == -3) {
            return -1;
        }
        if (i10 != -1) {
            C19466x.m93622a();
            return C0186f.m854e(context, i10);
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        Parcelable.Creator<zzr> creator = zzr.CREATOR;
        return displayMetrics.widthPixels;
    }

    /* JADX INFO: renamed from: e */
    public boolean m83892e() {
        return this.f87018a == -3 && this.f87019b == -4;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C16756i)) {
            return false;
        }
        C16756i c16756i = (C16756i) obj;
        return this.f87018a == c16756i.f87018a && this.f87019b == c16756i.f87019b && this.f87020c.equals(c16756i.f87020c);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m83893f() {
        return this.f87021d;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m83894g() {
        return this.f87022e;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m83895h() {
        return this.f87023f;
    }

    public int hashCode() {
        return this.f87020c.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final void m83896i(boolean z10) {
        this.f87023f = true;
    }

    /* JADX INFO: renamed from: j */
    public final void m83897j(int i10) {
        this.f87024g = i10;
    }

    /* JADX INFO: renamed from: k */
    public final int m83898k() {
        return this.f87024g;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m83899l() {
        return this.f87025h;
    }

    /* JADX INFO: renamed from: m */
    public final void m83900m(boolean z10) {
        this.f87025h = true;
    }

    /* JADX INFO: renamed from: n */
    public final int m83901n() {
        return this.f87026i;
    }

    /* JADX INFO: renamed from: o */
    public final void m83902o(int i10) {
        this.f87026i = i10;
    }

    public String toString() {
        return this.f87020c;
    }

    public C16756i(int i10, int i11, String str) {
        if (i10 < 0 && i10 != -1 && i10 != -3) {
            C16755h.m83887a(String.valueOf(i10).length() + 26, "Invalid width for AdSize: ", i10);
            throw null;
        }
        if (i11 < 0 && i11 != -2 && i11 != -4) {
            C16755h.m83887a(String.valueOf(i11).length() + 27, "Invalid height for AdSize: ", i11);
            throw null;
        }
        this.f87018a = i10;
        this.f87019b = i11;
        this.f87020c = str;
    }
}
