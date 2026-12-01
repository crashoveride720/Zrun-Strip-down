package androidx.core.view;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.Log;
import android.view.MenuItem;
import p485n1.InterfaceMenuItemC16376b;

/* JADX INFO: renamed from: androidx.core.view.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0756b0 {

    /* JADX INFO: renamed from: androidx.core.view.b0$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static MenuItem m3852a(MenuItem menuItem, char c10, int i10) {
            return menuItem.setAlphabeticShortcut(c10, i10);
        }

        /* JADX INFO: renamed from: b */
        public static MenuItem m3853b(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setContentDescription(charSequence);
        }

        /* JADX INFO: renamed from: c */
        public static MenuItem m3854c(MenuItem menuItem, ColorStateList colorStateList) {
            return menuItem.setIconTintList(colorStateList);
        }

        /* JADX INFO: renamed from: d */
        public static MenuItem m3855d(MenuItem menuItem, PorterDuff.Mode mode) {
            return menuItem.setIconTintMode(mode);
        }

        /* JADX INFO: renamed from: e */
        public static MenuItem m3856e(MenuItem menuItem, char c10, int i10) {
            return menuItem.setNumericShortcut(c10, i10);
        }

        /* JADX INFO: renamed from: f */
        public static MenuItem m3857f(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setTooltipText(charSequence);
        }
    }

    /* JADX INFO: renamed from: a */
    public static MenuItem m3845a(MenuItem menuItem, AbstractC0755b abstractC0755b) {
        if (menuItem instanceof InterfaceMenuItemC16376b) {
            return ((InterfaceMenuItemC16376b) menuItem).mo2208b(abstractC0755b);
        }
        Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
        return menuItem;
    }

    /* JADX INFO: renamed from: b */
    public static void m3846b(MenuItem menuItem, char c10, int i10) {
        if (menuItem instanceof InterfaceMenuItemC16376b) {
            ((InterfaceMenuItemC16376b) menuItem).setAlphabeticShortcut(c10, i10);
        } else {
            a.m3852a(menuItem, c10, i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m3847c(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof InterfaceMenuItemC16376b) {
            ((InterfaceMenuItemC16376b) menuItem).setContentDescription(charSequence);
        } else {
            a.m3853b(menuItem, charSequence);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m3848d(MenuItem menuItem, ColorStateList colorStateList) {
        if (menuItem instanceof InterfaceMenuItemC16376b) {
            ((InterfaceMenuItemC16376b) menuItem).setIconTintList(colorStateList);
        } else {
            a.m3854c(menuItem, colorStateList);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m3849e(MenuItem menuItem, PorterDuff.Mode mode) {
        if (menuItem instanceof InterfaceMenuItemC16376b) {
            ((InterfaceMenuItemC16376b) menuItem).setIconTintMode(mode);
        } else {
            a.m3855d(menuItem, mode);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m3850f(MenuItem menuItem, char c10, int i10) {
        if (menuItem instanceof InterfaceMenuItemC16376b) {
            ((InterfaceMenuItemC16376b) menuItem).setNumericShortcut(c10, i10);
        } else {
            a.m3856e(menuItem, c10, i10);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m3851g(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof InterfaceMenuItemC16376b) {
            ((InterfaceMenuItemC16376b) menuItem).setTooltipText(charSequence);
        } else {
            a.m3857f(menuItem, charSequence);
        }
    }
}
