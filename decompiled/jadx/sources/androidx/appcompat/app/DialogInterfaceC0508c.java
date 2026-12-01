package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.R$attr;

/* JADX INFO: renamed from: androidx.appcompat.app.c */
/* JADX INFO: loaded from: classes.dex */
public class DialogInterfaceC0508c extends DialogC0521p implements DialogInterface {

    /* JADX INFO: renamed from: f */
    public final AlertController f1893f;

    public DialogInterfaceC0508c(Context context, int i10) {
        super(context, m1947j(context, i10));
        this.f1893f = new AlertController(getContext(), this, getWindow());
    }

    /* JADX INFO: renamed from: j */
    public static int m1947j(Context context, int i10) {
        if (((i10 >>> 24) & 255) >= 1) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    /* JADX INFO: renamed from: i */
    public ListView m1948i() {
        return this.f1893f.m1764d();
    }

    @Override // androidx.appcompat.app.DialogC0521p, p269d.DialogC12927r, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1893f.m1765e();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (this.f1893f.m1766f(i10, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (this.f1893f.m1767g(i10, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // androidx.appcompat.app.DialogC0521p, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f1893f.m1776p(charSequence);
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final AlertController.C0483b f1894a;

        /* JADX INFO: renamed from: b */
        public final int f1895b;

        public a(Context context, int i10) {
            this.f1894a = new AlertController.C0483b(new ContextThemeWrapper(context, DialogInterfaceC0508c.m1947j(context, i10)));
            this.f1895b = i10;
        }

        /* JADX INFO: renamed from: a */
        public a m1949a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0483b c0483b = this.f1894a;
            c0483b.f1772w = listAdapter;
            c0483b.f1773x = onClickListener;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public a m1950b(View view) {
            this.f1894a.f1756g = view;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m1951c(Drawable drawable) {
            this.f1894a.f1753d = drawable;
            return this;
        }

        public DialogInterfaceC0508c create() {
            DialogInterfaceC0508c dialogInterfaceC0508c = new DialogInterfaceC0508c(this.f1894a.f1750a, this.f1895b);
            this.f1894a.m1786a(dialogInterfaceC0508c.f1893f);
            dialogInterfaceC0508c.setCancelable(this.f1894a.f1767r);
            if (this.f1894a.f1767r) {
                dialogInterfaceC0508c.setCanceledOnTouchOutside(true);
            }
            dialogInterfaceC0508c.setOnCancelListener(this.f1894a.f1768s);
            dialogInterfaceC0508c.setOnDismissListener(this.f1894a.f1769t);
            DialogInterface.OnKeyListener onKeyListener = this.f1894a.f1770u;
            if (onKeyListener != null) {
                dialogInterfaceC0508c.setOnKeyListener(onKeyListener);
            }
            return dialogInterfaceC0508c;
        }

        /* JADX INFO: renamed from: d */
        public a m1952d(CharSequence charSequence) {
            this.f1894a.f1757h = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public a m1953e(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0483b c0483b = this.f1894a;
            c0483b.f1761l = charSequence;
            c0483b.f1763n = onClickListener;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public a m1954f(DialogInterface.OnKeyListener onKeyListener) {
            this.f1894a.f1770u = onKeyListener;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public a m1955g(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0483b c0483b = this.f1894a;
            c0483b.f1758i = charSequence;
            c0483b.f1760k = onClickListener;
            return this;
        }

        public Context getContext() {
            return this.f1894a.f1750a;
        }

        /* JADX INFO: renamed from: h */
        public a m1956h(ListAdapter listAdapter, int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0483b c0483b = this.f1894a;
            c0483b.f1772w = listAdapter;
            c0483b.f1773x = onClickListener;
            c0483b.f1743I = i10;
            c0483b.f1742H = true;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public DialogInterfaceC0508c m1957i() {
            DialogInterfaceC0508c dialogInterfaceC0508cCreate = create();
            dialogInterfaceC0508cCreate.show();
            return dialogInterfaceC0508cCreate;
        }

        public a setNegativeButton(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0483b c0483b = this.f1894a;
            c0483b.f1761l = c0483b.f1750a.getText(i10);
            this.f1894a.f1763n = onClickListener;
            return this;
        }

        public a setPositiveButton(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0483b c0483b = this.f1894a;
            c0483b.f1758i = c0483b.f1750a.getText(i10);
            this.f1894a.f1760k = onClickListener;
            return this;
        }

        public a setTitle(CharSequence charSequence) {
            this.f1894a.f1755f = charSequence;
            return this;
        }

        public a setView(View view) {
            AlertController.C0483b c0483b = this.f1894a;
            c0483b.f1775z = view;
            c0483b.f1774y = 0;
            c0483b.f1739E = false;
            return this;
        }

        public a(Context context) {
            this(context, DialogInterfaceC0508c.m1947j(context, 0));
        }
    }
}
