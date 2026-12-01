package androidx.core.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.text.Editable;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import p490n6.C16412h0;
import p617s1.C18335p;
import p630t1.C18595i;

/* JADX INFO: renamed from: androidx.core.widget.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0872i {

    /* JADX INFO: renamed from: androidx.core.widget.i$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static int m4439a(TextView textView) {
            return textView.getBreakStrategy();
        }

        /* JADX INFO: renamed from: b */
        public static int m4440b(TextView textView) {
            return textView.getHyphenationFrequency();
        }

        /* JADX INFO: renamed from: c */
        public static void m4441c(TextView textView, int i10) {
            textView.setBreakStrategy(i10);
        }

        /* JADX INFO: renamed from: d */
        public static void m4442d(TextView textView, ColorStateList colorStateList) {
            textView.setCompoundDrawableTintList(colorStateList);
        }

        /* JADX INFO: renamed from: e */
        public static void m4443e(TextView textView, PorterDuff.Mode mode) {
            textView.setCompoundDrawableTintMode(mode);
        }

        /* JADX INFO: renamed from: f */
        public static void m4444f(TextView textView, int i10) {
            textView.setHyphenationFrequency(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.i$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static DecimalFormatSymbols m4445a(Locale locale) {
            return DecimalFormatSymbols.getInstance(locale);
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.i$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static CharSequence m4446a(PrecomputedText precomputedText) {
            return precomputedText;
        }

        /* JADX INFO: renamed from: b */
        public static String[] m4447b(DecimalFormatSymbols decimalFormatSymbols) {
            return decimalFormatSymbols.getDigitStrings();
        }

        /* JADX INFO: renamed from: c */
        public static PrecomputedText.Params m4448c(TextView textView) {
            return textView.getTextMetricsParams();
        }

        /* JADX INFO: renamed from: d */
        public static void m4449d(TextView textView, int i10) {
            textView.setFirstBaselineToTopHeight(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.i$d */
    public static class d {
        /* JADX INFO: renamed from: a */
        public static void m4450a(TextView textView, int i10, float f10) {
            textView.setLineHeight(i10, f10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.i$e */
    public static class e implements ActionMode.Callback {

        /* JADX INFO: renamed from: a */
        public final ActionMode.Callback f3893a;

        /* JADX INFO: renamed from: b */
        public final TextView f3894b;

        /* JADX INFO: renamed from: c */
        public Class<?> f3895c;

        /* JADX INFO: renamed from: d */
        public Method f3896d;

        /* JADX INFO: renamed from: e */
        public boolean f3897e;

        /* JADX INFO: renamed from: f */
        public boolean f3898f = false;

        public e(ActionMode.Callback callback, TextView textView) {
            this.f3893a = callback;
            this.f3894b = textView;
        }

        /* JADX INFO: renamed from: a */
        public final Intent m4451a() {
            return new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
        }

        /* JADX INFO: renamed from: b */
        public final Intent m4452b(ResolveInfo resolveInfo, TextView textView) {
            Intent intentPutExtra = m4451a().putExtra("android.intent.extra.PROCESS_TEXT_READONLY", !m4455e(textView));
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            return intentPutExtra.setClassName(activityInfo.packageName, activityInfo.name);
        }

        /* JADX INFO: renamed from: c */
        public final List<ResolveInfo> m4453c(Context context, PackageManager packageManager) {
            ArrayList arrayList = new ArrayList();
            if (context instanceof Activity) {
                for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(m4451a(), 0)) {
                    if (m4456f(resolveInfo, context)) {
                        arrayList.add(resolveInfo);
                    }
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: d */
        public ActionMode.Callback m4454d() {
            return this.f3893a;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m4455e(TextView textView) {
            return (textView instanceof Editable) && textView.onCheckIsTextEditor() && textView.isEnabled();
        }

        /* JADX INFO: renamed from: f */
        public final boolean m4456f(ResolveInfo resolveInfo, Context context) {
            if (context.getPackageName().equals(resolveInfo.activityInfo.packageName)) {
                return true;
            }
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if (!activityInfo.exported) {
                return false;
            }
            String str = activityInfo.permission;
            return str == null || context.checkSelfPermission(str) == 0;
        }

        /* JADX INFO: renamed from: g */
        public final void m4457g(Menu menu) {
            Context context = this.f3894b.getContext();
            PackageManager packageManager = context.getPackageManager();
            boolean z10 = this.f3898f;
            Class cls = Integer.TYPE;
            if (!z10) {
                this.f3898f = true;
                try {
                    Class<?> cls2 = Class.forName("com.android.internal.view.menu.MenuBuilder");
                    this.f3895c = cls2;
                    this.f3896d = cls2.getDeclaredMethod("removeItemAt", cls);
                    this.f3897e = true;
                } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    this.f3895c = null;
                    this.f3896d = null;
                    this.f3897e = false;
                }
            }
            try {
                Method declaredMethod = (this.f3897e && this.f3895c.isInstance(menu)) ? this.f3896d : menu.getClass().getDeclaredMethod("removeItemAt", cls);
                for (int size = menu.size() - 1; size >= 0; size--) {
                    MenuItem item = menu.getItem(size);
                    if (item.getIntent() != null && "android.intent.action.PROCESS_TEXT".equals(item.getIntent().getAction())) {
                        declaredMethod.invoke(menu, Integer.valueOf(size));
                    }
                }
                List<ResolveInfo> listM4453c = m4453c(context, packageManager);
                for (int i10 = 0; i10 < listM4453c.size(); i10++) {
                    ResolveInfo resolveInfo = listM4453c.get(i10);
                    menu.add(0, 0, i10 + 100, resolveInfo.loadLabel(packageManager)).setIntent(m4452b(resolveInfo, this.f3894b)).setShowAsAction(1);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            }
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return this.f3893a.onActionItemClicked(actionMode, menuItem);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return this.f3893a.onCreateActionMode(actionMode, menu);
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            this.f3893a.onDestroyActionMode(actionMode);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            m4457g(menu);
            return this.f3893a.onPrepareActionMode(actionMode, menu);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static Drawable[] m4420a(TextView textView) {
        return textView.getCompoundDrawablesRelative();
    }

    /* JADX INFO: renamed from: b */
    public static int m4421b(TextView textView) {
        return textView.getPaddingTop() - textView.getPaint().getFontMetricsInt().top;
    }

    /* JADX INFO: renamed from: c */
    public static int m4422c(TextView textView) {
        return textView.getPaddingBottom() + textView.getPaint().getFontMetricsInt().bottom;
    }

    @Deprecated
    /* JADX INFO: renamed from: d */
    public static int m4423d(TextView textView) {
        return textView.getMaxLines();
    }

    /* JADX INFO: renamed from: e */
    public static int m4424e(TextDirectionHeuristic textDirectionHeuristic) {
        TextDirectionHeuristic textDirectionHeuristic2;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        if (textDirectionHeuristic == textDirectionHeuristic3 || textDirectionHeuristic == (textDirectionHeuristic2 = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            return 1;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
            return 2;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
            return 3;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
            return 4;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
            return 5;
        }
        if (textDirectionHeuristic == textDirectionHeuristic2) {
            return 6;
        }
        return textDirectionHeuristic == textDirectionHeuristic3 ? 7 : 1;
    }

    /* JADX INFO: renamed from: f */
    public static TextDirectionHeuristic m4425f(TextView textView) {
        if (textView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            return TextDirectionHeuristics.LTR;
        }
        if (Build.VERSION.SDK_INT >= 28 && (textView.getInputType() & 15) == 3) {
            byte directionality = Character.getDirectionality(c.m4447b(b.m4445a(textView.getTextLocale()))[0].codePointAt(0));
            return (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        boolean z10 = textView.getLayoutDirection() == 1;
        switch (textView.getTextDirection()) {
            case 2:
                return TextDirectionHeuristics.ANYRTL_LTR;
            case 3:
                return TextDirectionHeuristics.LTR;
            case 4:
                return TextDirectionHeuristics.RTL;
            case 5:
                return TextDirectionHeuristics.LOCALE;
            case 6:
                return TextDirectionHeuristics.FIRSTSTRONG_LTR;
            case 7:
                return TextDirectionHeuristics.FIRSTSTRONG_RTL;
            default:
                return z10 ? TextDirectionHeuristics.FIRSTSTRONG_RTL : TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
    }

    /* JADX INFO: renamed from: g */
    public static C18335p.a m4426g(TextView textView) {
        if (Build.VERSION.SDK_INT >= 28) {
            return new C18335p.a(c.m4448c(textView));
        }
        C18335p.a.C21773a c21773a = new C18335p.a.C21773a(new TextPaint(textView.getPaint()));
        c21773a.m88992b(a.m4439a(textView));
        c21773a.m88993c(a.m4440b(textView));
        c21773a.m88994d(m4425f(textView));
        return c21773a.m88991a();
    }

    /* JADX INFO: renamed from: h */
    public static void m4427h(TextView textView, ColorStateList colorStateList) {
        C18595i.m90007g(textView);
        a.m4442d(textView, colorStateList);
    }

    /* JADX INFO: renamed from: i */
    public static void m4428i(TextView textView, PorterDuff.Mode mode) {
        C18595i.m90007g(textView);
        a.m4443e(textView, mode);
    }

    @Deprecated
    /* JADX INFO: renamed from: j */
    public static void m4429j(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        textView.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    /* JADX INFO: renamed from: k */
    public static void m4430k(TextView textView, int i10) {
        C18595i.m90004d(i10);
        if (Build.VERSION.SDK_INT >= 28) {
            c.m4449d(textView, i10);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i11 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i10 > Math.abs(i11)) {
            textView.setPadding(textView.getPaddingLeft(), i10 + i11, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m4431l(TextView textView, int i10) {
        C18595i.m90004d(i10);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i11 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i10 > Math.abs(i11)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i10 - i11);
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m4432m(TextView textView, int i10) {
        C18595i.m90004d(i10);
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i10 != fontMetricsInt) {
            textView.setLineSpacing(i10 - fontMetricsInt, 1.0f);
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m4433n(TextView textView, int i10, float f10) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.m4450a(textView, i10, f10);
        } else {
            m4432m(textView, Math.round(TypedValue.applyDimension(i10, f10, textView.getResources().getDisplayMetrics())));
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m4434o(TextView textView, C18335p c18335p) {
        if (Build.VERSION.SDK_INT >= 29) {
            textView.setText(c.m4446a(c18335p.m88985b()));
        } else if (m4426g(textView).m88986a(c18335p.m88984a())) {
            textView.setText(c18335p);
        } else {
            C16412h0.m82600a("Given text can not be applied to TextView.");
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m4435p(TextView textView, int i10) {
        textView.setTextAppearance(i10);
    }

    /* JADX INFO: renamed from: q */
    public static void m4436q(TextView textView, C18335p.a aVar) {
        textView.setTextDirection(m4424e(aVar.m88989d()));
        textView.getPaint().set(aVar.m88990e());
        a.m4441c(textView, aVar.m88987b());
        a.m4444f(textView, aVar.m88988c());
    }

    /* JADX INFO: renamed from: r */
    public static ActionMode.Callback m4437r(ActionMode.Callback callback) {
        return callback instanceof e ? ((e) callback).m4454d() : callback;
    }

    /* JADX INFO: renamed from: s */
    public static ActionMode.Callback m4438s(TextView textView, ActionMode.Callback callback) {
        return (Build.VERSION.SDK_INT > 27 || (callback instanceof e) || callback == null) ? callback : new e(callback, textView);
    }
}
