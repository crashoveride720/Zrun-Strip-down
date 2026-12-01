package p400j;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$bool;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$styleable;

/* JADX INFO: renamed from: j.a */
/* JADX INFO: loaded from: classes.dex */
public class C14701a {

    /* JADX INFO: renamed from: a */
    public Context f80234a;

    public C14701a(Context context) {
        this.f80234a = context;
    }

    /* JADX INFO: renamed from: b */
    public static C14701a m76351b(Context context) {
        return new C14701a(context);
    }

    /* JADX INFO: renamed from: a */
    public boolean m76352a() {
        return this.f80234a.getApplicationInfo().targetSdkVersion < 14;
    }

    /* JADX INFO: renamed from: c */
    public int m76353c() {
        return this.f80234a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    /* JADX INFO: renamed from: d */
    public int m76354d() {
        Configuration configuration = this.f80234a.getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i10 > 600) {
            return 5;
        }
        if (i10 > 960 && i11 > 720) {
            return 5;
        }
        if (i10 > 720 && i11 > 960) {
            return 5;
        }
        if (i10 >= 500) {
            return 4;
        }
        if (i10 > 640 && i11 > 480) {
            return 4;
        }
        if (i10 <= 480 || i11 <= 640) {
            return i10 >= 360 ? 3 : 2;
        }
        return 4;
    }

    /* JADX INFO: renamed from: e */
    public int m76355e() {
        return this.f80234a.getResources().getDimensionPixelSize(R$dimen.abc_action_bar_stacked_tab_max_width);
    }

    /* JADX INFO: renamed from: f */
    public int m76356f() {
        TypedArray typedArrayObtainStyledAttributes = this.f80234a.obtainStyledAttributes(null, R$styleable.ActionBar, R$attr.actionBarStyle, 0);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ActionBar_height, 0);
        Resources resources = this.f80234a.getResources();
        if (!m76357g()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(R$dimen.abc_action_bar_stacked_max_height));
        }
        typedArrayObtainStyledAttributes.recycle();
        return layoutDimension;
    }

    /* JADX INFO: renamed from: g */
    public boolean m76357g() {
        return this.f80234a.getResources().getBoolean(R$bool.abc_action_bar_embed_tabs);
    }

    /* JADX INFO: renamed from: h */
    public boolean m76358h() {
        return true;
    }
}
