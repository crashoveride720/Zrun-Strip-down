package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$color;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$drawable;
import p355h.C14083a;
import p447l1.C15608c;

/* JADX INFO: renamed from: androidx.appcompat.widget.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0617i {

    /* JADX INFO: renamed from: b */
    public static final PorterDuff.Mode f2574b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c */
    public static C0617i f2575c;

    /* JADX INFO: renamed from: a */
    public C0626m0 f2576a;

    /* JADX INFO: renamed from: androidx.appcompat.widget.i$a */
    public class a implements C0626m0.c {

        /* JADX INFO: renamed from: a */
        public final int[] f2577a = {R$drawable.abc_textfield_search_default_mtrl_alpha, R$drawable.abc_textfield_default_mtrl_alpha, R$drawable.abc_ab_share_pack_mtrl_alpha};

        /* JADX INFO: renamed from: b */
        public final int[] f2578b = {R$drawable.abc_ic_commit_search_api_mtrl_alpha, R$drawable.abc_seekbar_tick_mark_material, R$drawable.abc_ic_menu_share_mtrl_alpha, R$drawable.abc_ic_menu_copy_mtrl_am_alpha, R$drawable.abc_ic_menu_cut_mtrl_alpha, R$drawable.abc_ic_menu_selectall_mtrl_alpha, R$drawable.abc_ic_menu_paste_mtrl_am_alpha};

        /* JADX INFO: renamed from: c */
        public final int[] f2579c = {R$drawable.abc_textfield_activated_mtrl_alpha, R$drawable.abc_textfield_search_activated_mtrl_alpha, R$drawable.abc_cab_background_top_mtrl_alpha, R$drawable.abc_text_cursor_material, R$drawable.abc_text_select_handle_left_mtrl, R$drawable.abc_text_select_handle_middle_mtrl, R$drawable.abc_text_select_handle_right_mtrl};

        /* JADX INFO: renamed from: d */
        public final int[] f2580d = {R$drawable.abc_popup_background_mtrl_mult, R$drawable.abc_cab_background_internal_bg, R$drawable.abc_menu_hardkey_panel_mtrl_mult};

        /* JADX INFO: renamed from: e */
        public final int[] f2581e = {R$drawable.abc_tab_indicator_material, R$drawable.abc_textfield_search_material};

        /* JADX INFO: renamed from: f */
        public final int[] f2582f = {R$drawable.abc_btn_check_material, R$drawable.abc_btn_radio_material, R$drawable.abc_btn_check_material_anim, R$drawable.abc_btn_radio_material_anim};

        @Override // androidx.appcompat.widget.C0626m0.c
        /* JADX INFO: renamed from: a */
        public Drawable mo2586a(C0626m0 c0626m0, Context context, int i10) {
            if (i10 == R$drawable.abc_cab_background_top_material) {
                return new LayerDrawable(new Drawable[]{c0626m0.m2679i(context, R$drawable.abc_cab_background_internal_bg), c0626m0.m2679i(context, R$drawable.abc_cab_background_top_mtrl_alpha)});
            }
            if (i10 == R$drawable.abc_ratingbar_material) {
                return m2597l(c0626m0, context, R$dimen.abc_star_big);
            }
            if (i10 == R$drawable.abc_ratingbar_indicator_material) {
                return m2597l(c0626m0, context, R$dimen.abc_star_medium);
            }
            if (i10 == R$drawable.abc_ratingbar_small_material) {
                return m2597l(c0626m0, context, R$dimen.abc_star_small);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.C0626m0.c
        /* JADX INFO: renamed from: b */
        public ColorStateList mo2587b(Context context, int i10) {
            if (i10 == R$drawable.abc_edit_text_material) {
                return C14083a.m74068a(context, R$color.abc_tint_edittext);
            }
            if (i10 == R$drawable.abc_switch_track_mtrl_alpha) {
                return C14083a.m74068a(context, R$color.abc_tint_switch_track);
            }
            if (i10 == R$drawable.abc_switch_thumb_material) {
                return m2596k(context);
            }
            if (i10 == R$drawable.abc_btn_default_mtrl_shape) {
                return m2595j(context);
            }
            if (i10 == R$drawable.abc_btn_borderless_material) {
                return m2592g(context);
            }
            if (i10 == R$drawable.abc_btn_colored_material) {
                return m2594i(context);
            }
            if (i10 == R$drawable.abc_spinner_mtrl_am_alpha || i10 == R$drawable.abc_spinner_textfield_background_material) {
                return C14083a.m74068a(context, R$color.abc_tint_spinner);
            }
            if (m2591f(this.f2578b, i10)) {
                return C0636r0.m2758e(context, R$attr.colorControlNormal);
            }
            if (m2591f(this.f2581e, i10)) {
                return C14083a.m74068a(context, R$color.abc_tint_default);
            }
            if (m2591f(this.f2582f, i10)) {
                return C14083a.m74068a(context, R$color.abc_tint_btn_checkable);
            }
            if (i10 == R$drawable.abc_seekbar_thumb_material) {
                return C14083a.m74068a(context, R$color.abc_tint_seek_thumb);
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0050  */
        /* JADX WARN: Code duplicated, block: B:25:0x0061  */
        /* JADX WARN: Code duplicated, block: B:27:0x0065 A[RETURN] */
        @Override // androidx.appcompat.widget.C0626m0.c
        /* JADX INFO: renamed from: c */
        public boolean mo2588c(Context context, int i10, Drawable drawable) {
            int i11;
            boolean z10;
            int iRound;
            Drawable drawableMutate;
            PorterDuff.Mode mode = C0617i.f2574b;
            if (!m2591f(this.f2577a, i10)) {
                if (m2591f(this.f2579c, i10)) {
                    i11 = R$attr.colorControlActivated;
                } else {
                    if (m2591f(this.f2580d, i10)) {
                        mode = PorterDuff.Mode.MULTIPLY;
                    } else {
                        if (i10 == R$drawable.abc_list_divider_mtrl_alpha) {
                            iRound = Math.round(40.8f);
                            i11 = 16842800;
                            mode = mode;
                        } else if (i10 != R$drawable.abc_dialog_material_background) {
                            i11 = 0;
                            z10 = false;
                            iRound = -1;
                        }
                        z10 = true;
                    }
                    mode = mode;
                    iRound = -1;
                    i11 = 16842801;
                    z10 = true;
                }
                if (z10) {
                    return false;
                }
                drawableMutate = drawable.mutate();
                drawableMutate.setColorFilter(C0617i.m2579e(C0636r0.m2756c(context, i11), mode));
                if (iRound != -1) {
                    drawableMutate.setAlpha(iRound);
                }
                return true;
            }
            i11 = R$attr.colorControlNormal;
            z10 = true;
            iRound = -1;
            if (z10) {
                return false;
            }
            drawableMutate = drawable.mutate();
            drawableMutate.setColorFilter(C0617i.m2579e(C0636r0.m2756c(context, i11), mode));
            if (iRound != -1) {
                drawableMutate.setAlpha(iRound);
            }
            return true;
        }

        @Override // androidx.appcompat.widget.C0626m0.c
        /* JADX INFO: renamed from: d */
        public PorterDuff.Mode mo2589d(int i10) {
            if (i10 == R$drawable.abc_switch_thumb_material) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.C0626m0.c
        /* JADX INFO: renamed from: e */
        public boolean mo2590e(Context context, int i10, Drawable drawable) {
            if (i10 == R$drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                m2598m(layerDrawable.findDrawableByLayerId(R.id.background), C0636r0.m2756c(context, R$attr.colorControlNormal), C0617i.f2574b);
                m2598m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), C0636r0.m2756c(context, R$attr.colorControlNormal), C0617i.f2574b);
                m2598m(layerDrawable.findDrawableByLayerId(R.id.progress), C0636r0.m2756c(context, R$attr.colorControlActivated), C0617i.f2574b);
                return true;
            }
            if (i10 != R$drawable.abc_ratingbar_material && i10 != R$drawable.abc_ratingbar_indicator_material && i10 != R$drawable.abc_ratingbar_small_material) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m2598m(layerDrawable2.findDrawableByLayerId(R.id.background), C0636r0.m2755b(context, R$attr.colorControlNormal), C0617i.f2574b);
            m2598m(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), C0636r0.m2756c(context, R$attr.colorControlActivated), C0617i.f2574b);
            m2598m(layerDrawable2.findDrawableByLayerId(R.id.progress), C0636r0.m2756c(context, R$attr.colorControlActivated), C0617i.f2574b);
            return true;
        }

        /* JADX INFO: renamed from: f */
        public final boolean m2591f(int[] iArr, int i10) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: g */
        public final ColorStateList m2592g(Context context) {
            return m2593h(context, 0);
        }

        /* JADX INFO: renamed from: h */
        public final ColorStateList m2593h(Context context, int i10) {
            int iM2756c = C0636r0.m2756c(context, R$attr.colorControlHighlight);
            return new ColorStateList(new int[][]{C0636r0.f2728b, C0636r0.f2731e, C0636r0.f2729c, C0636r0.f2735i}, new int[]{C0636r0.m2755b(context, R$attr.colorButtonNormal), C15608c.m80126g(iM2756c, i10), C15608c.m80126g(iM2756c, i10), i10});
        }

        /* JADX INFO: renamed from: i */
        public final ColorStateList m2594i(Context context) {
            return m2593h(context, C0636r0.m2756c(context, R$attr.colorAccent));
        }

        /* JADX INFO: renamed from: j */
        public final ColorStateList m2595j(Context context) {
            return m2593h(context, C0636r0.m2756c(context, R$attr.colorButtonNormal));
        }

        /* JADX INFO: renamed from: k */
        public final ColorStateList m2596k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListM2758e = C0636r0.m2758e(context, R$attr.colorSwitchThumbNormal);
            if (colorStateListM2758e == null || !colorStateListM2758e.isStateful()) {
                iArr[0] = C0636r0.f2728b;
                iArr2[0] = C0636r0.m2755b(context, R$attr.colorSwitchThumbNormal);
                iArr[1] = C0636r0.f2732f;
                iArr2[1] = C0636r0.m2756c(context, R$attr.colorControlActivated);
                iArr[2] = C0636r0.f2735i;
                iArr2[2] = C0636r0.m2756c(context, R$attr.colorSwitchThumbNormal);
            } else {
                int[] iArr3 = C0636r0.f2728b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListM2758e.getColorForState(iArr3, 0);
                iArr[1] = C0636r0.f2732f;
                iArr2[1] = C0636r0.m2756c(context, R$attr.colorControlActivated);
                iArr[2] = C0636r0.f2735i;
                iArr2[2] = colorStateListM2758e.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        /* JADX INFO: renamed from: l */
        public final LayerDrawable m2597l(C0626m0 c0626m0, Context context, int i10) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
            Drawable drawableM2679i = c0626m0.m2679i(context, R$drawable.abc_star_black_48dp);
            Drawable drawableM2679i2 = c0626m0.m2679i(context, R$drawable.abc_star_half_black_48dp);
            if ((drawableM2679i instanceof BitmapDrawable) && drawableM2679i.getIntrinsicWidth() == dimensionPixelSize && drawableM2679i.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableM2679i;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableM2679i.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableM2679i.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableM2679i2 instanceof BitmapDrawable) && drawableM2679i2.getIntrinsicWidth() == dimensionPixelSize && drawableM2679i2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableM2679i2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableM2679i2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableM2679i2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        /* JADX INFO: renamed from: m */
        public final void m2598m(Drawable drawable, int i10, PorterDuff.Mode mode) {
            Drawable drawableMutate = drawable.mutate();
            if (mode == null) {
                mode = C0617i.f2574b;
            }
            drawableMutate.setColorFilter(C0617i.m2579e(i10, mode));
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C0617i m2578b() {
        try {
            if (f2575c == null) {
                m2580h();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f2575c;
    }

    /* JADX INFO: renamed from: e */
    public static synchronized PorterDuffColorFilter m2579e(int i10, PorterDuff.Mode mode) {
        return C0626m0.m2670k(i10, mode);
    }

    /* JADX INFO: renamed from: h */
    public static synchronized void m2580h() {
        if (f2575c == null) {
            C0617i c0617i = new C0617i();
            f2575c = c0617i;
            c0617i.f2576a = C0626m0.m2669g();
            f2575c.f2576a.m2687t(new a());
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m2581i(Drawable drawable, C0642u0 c0642u0, int[] iArr) {
        C0626m0.m2673v(drawable, c0642u0, iArr);
    }

    /* JADX INFO: renamed from: c */
    public synchronized Drawable m2582c(Context context, int i10) {
        return this.f2576a.m2679i(context, i10);
    }

    /* JADX INFO: renamed from: d */
    public synchronized Drawable m2583d(Context context, int i10, boolean z10) {
        return this.f2576a.m2680j(context, i10, z10);
    }

    /* JADX INFO: renamed from: f */
    public synchronized ColorStateList m2584f(Context context, int i10) {
        return this.f2576a.m2681l(context, i10);
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m2585g(Context context) {
        this.f2576a.m2685r(context);
    }
}
