package com.baidu.navisdk.p159ui.routeguide.subview.util;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.subview.util.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7035b {

    /* JADX INFO: renamed from: a */
    private static final int[] f34248a = {C4662R.drawable.nsdk_drawable_rg_ic_turn_back, C4662R.drawable.nsdk_drawable_rg_ic_turn_ring, C4662R.drawable.nsdk_drawable_rg_ic_turn_ring_out, C4662R.drawable.nsdk_drawable_rg_ic_turn_ring_front, C4662R.drawable.nsdk_drawable_rg_ic_turn_ring_left, C4662R.drawable.nsdk_drawable_rg_ic_turn_ring_leftback, C4662R.drawable.nsdk_drawable_rg_ic_turn_ring_leftfront, C4662R.drawable.nsdk_drawable_rg_ic_turn_ring_right, C4662R.drawable.nsdk_drawable_rg_ic_turn_ring_rightback, C4662R.drawable.nsdk_drawable_rg_ic_turn_ring_rightfront, C4662R.drawable.nsdk_drawable_rg_ic_turn_ring_turnback, C4662R.drawable.nsdk_drawable_rg_hud_turn_back};

    /* JADX INFO: renamed from: a */
    public static Drawable m37502a(Drawable drawable) {
        Bitmap bitmap;
        if (drawable != null) {
            try {
                if ((drawable instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) drawable).getBitmap()) != null && bitmap.getWidth() != 0 && bitmap.getHeight() != 0) {
                    Matrix matrix = new Matrix();
                    matrix.postScale(-1.0f, 1.0f);
                    return new BitmapDrawable(JarUtils.getResources(), Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false));
                }
                return drawable;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return drawable;
    }

    /* JADX INFO: renamed from: b */
    private static final int m37504b(int i10) {
        return m37505b() ? m37506c(i10) : i10;
    }

    /* JADX INFO: renamed from: c */
    private static final int m37506c(int i10) {
        int i11 = C4662R.drawable.nsdk_drawable_rg_ic_turn_ring_right;
        if (i10 == i11) {
            return C4662R.drawable.nsdk_drawable_rg_ic_turn_ring_left;
        }
        int i12 = C4662R.drawable.nsdk_drawable_rg_ic_turn_ring_rightback;
        if (i10 == i12) {
            return C4662R.drawable.nsdk_drawable_rg_ic_turn_ring_leftback;
        }
        int i13 = C4662R.drawable.nsdk_drawable_rg_ic_turn_ring_rightfront;
        if (i10 == i13) {
            return C4662R.drawable.nsdk_drawable_rg_ic_turn_ring_leftfront;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_ring_left) {
            return i11;
        }
        if (i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_ring_leftback) {
            return i12;
        }
        return i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_ring_leftfront ? i13 : i10;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m37507d(int i10) {
        for (int i11 : f34248a) {
            if (i10 == i11) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m37505b() {
        return C6929b0.m36405D().m36452u();
    }

    /* JADX INFO: renamed from: a */
    public static final Drawable m37501a(int i10) {
        int iM37504b = m37504b(i10);
        Drawable drawable = JarUtils.getResources().getDrawable(iM37504b);
        return (drawable != null && m37505b() && m37507d(iM37504b)) ? m37502a(drawable) : drawable;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m37503a() {
        return !m37505b();
    }
}
