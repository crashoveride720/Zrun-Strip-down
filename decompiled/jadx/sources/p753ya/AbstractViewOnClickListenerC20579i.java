package p753ya;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.github.gzuliyujiang.dialog.R$id;
import com.github.gzuliyujiang.dialog.R$layout;
import com.github.gzuliyujiang.dialog.R$mipmap;
import com.github.gzuliyujiang.dialog.R$style;
import p447l1.C15608c;
import p490n6.C16412h0;

/* JADX INFO: renamed from: ya.i */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractViewOnClickListenerC20579i extends AbstractDialogC20575e implements View.OnClickListener {

    /* JADX INFO: renamed from: d */
    public View f101243d;

    /* JADX INFO: renamed from: e */
    public TextView f101244e;

    /* JADX INFO: renamed from: f */
    public TextView f101245f;

    /* JADX INFO: renamed from: g */
    public TextView f101246g;

    /* JADX INFO: renamed from: h */
    public View f101247h;

    /* JADX INFO: renamed from: i */
    public View f101248i;

    /* JADX INFO: renamed from: j */
    public View f101249j;

    /* JADX INFO: renamed from: ya.i$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ CharSequence f101250a;

        public a(CharSequence charSequence) {
            this.f101250a = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractViewOnClickListenerC20579i.this.f101245f.setText(this.f101250a);
        }
    }

    /* JADX INFO: renamed from: ya.i$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f101252a;

        public b(int i10) {
            this.f101252a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractViewOnClickListenerC20579i.this.f101245f.setText(this.f101252a);
        }
    }

    public AbstractViewOnClickListenerC20579i(Activity activity) {
        super(activity, C20577g.m97020b() == 3 ? R$style.DialogTheme_Fade : R$style.DialogTheme_Sheet);
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo797A();

    /* JADX INFO: renamed from: B */
    public abstract void mo798B();

    @Override // p753ya.AbstractDialogC20573c
    /* JADX INFO: renamed from: d */
    public View mo96994d() {
        LinearLayout linearLayout = new LinearLayout(this.f101229a);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, 0, 0, 0);
        View viewM97023x = m97023x();
        this.f101243d = viewM97023x;
        if (viewM97023x == null) {
            View view = new View(this.f101229a);
            this.f101243d = view;
            view.setLayoutParams(new LinearLayout.LayoutParams(0, 0));
        }
        linearLayout.addView(this.f101243d);
        View viewM97024y = m97024y();
        this.f101247h = viewM97024y;
        if (viewM97024y == null) {
            View view2 = new View(this.f101229a);
            this.f101247h = view2;
            view2.setLayoutParams(new LinearLayout.LayoutParams(0, 0));
        }
        linearLayout.addView(this.f101247h);
        View viewMo801v = mo801v();
        this.f101248i = viewMo801v;
        linearLayout.addView(viewMo801v, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        View viewM97022w = m97022w();
        this.f101249j = viewM97022w;
        if (viewM97022w == null) {
            View view3 = new View(this.f101229a);
            this.f101249j = view3;
            view3.setLayoutParams(new LinearLayout.LayoutParams(0, 0));
        }
        linearLayout.addView(this.f101249j);
        return linearLayout;
    }

    @Override // p753ya.AbstractDialogC20573c
    /* JADX INFO: renamed from: h */
    public void mo96998h() {
        super.mo96998h();
        int iM97014c = C20577g.m97019a().m97014c();
        int iM97020b = C20577g.m97020b();
        if (iM97020b == 1 || iM97020b == 2) {
            m97003m(1, iM97014c);
        } else if (iM97020b != 3) {
            m97003m(0, iM97014c);
        } else {
            m97003m(2, iM97014c);
        }
        TextView textView = (TextView) this.f101230b.findViewById(R$id.dialog_modal_cancel);
        this.f101244e = textView;
        if (textView == null) {
            C16412h0.m82600a("Cancel view id not found");
            return;
        }
        TextView textView2 = (TextView) this.f101230b.findViewById(R$id.dialog_modal_title);
        this.f101245f = textView2;
        if (textView2 == null) {
            C16412h0.m82600a("Title view id not found");
            return;
        }
        TextView textView3 = (TextView) this.f101230b.findViewById(R$id.dialog_modal_ok);
        this.f101246g = textView3;
        if (textView3 == null) {
            C16412h0.m82600a("Ok view id not found");
            return;
        }
        this.f101245f.setTextColor(C20577g.m97019a().m97017f());
        this.f101244e.setTextColor(C20577g.m97019a().m97013b());
        this.f101246g.setTextColor(C20577g.m97019a().m97016e());
        this.f101244e.setOnClickListener(this);
        this.f101246g.setOnClickListener(this);
        m97025z();
    }

    @Override // p753ya.AbstractDialogC20575e, p753ya.AbstractDialogC20573c
    /* JADX INFO: renamed from: k */
    public void mo97001k(Bundle bundle) {
        super.mo97001k(bundle);
        if (C20577g.m97020b() == 3) {
            m97006p((int) (this.f101229a.getResources().getDisplayMetrics().widthPixels * 0.8f));
            m97005o(17);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R$id.dialog_modal_cancel) {
            C20578h.m97021a("cancel clicked");
            mo797A();
            dismiss();
        } else if (id2 == R$id.dialog_modal_ok) {
            C20578h.m97021a("ok clicked");
            mo798B();
            dismiss();
        }
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        TextView textView = this.f101245f;
        if (textView != null) {
            textView.post(new a(charSequence));
        } else {
            super.setTitle(charSequence);
        }
    }

    @Override // p753ya.AbstractDialogC20575e
    /* JADX INFO: renamed from: t */
    public boolean mo97010t() {
        return C20577g.m97020b() != 3;
    }

    /* JADX INFO: renamed from: v */
    public abstract View mo801v();

    /* JADX INFO: renamed from: w */
    public View m97022w() {
        int iM97020b = C20577g.m97020b();
        if (iM97020b == 1) {
            return View.inflate(this.f101229a, R$layout.dialog_footer_style_1, null);
        }
        if (iM97020b == 2) {
            return View.inflate(this.f101229a, R$layout.dialog_footer_style_2, null);
        }
        if (iM97020b != 3) {
            return null;
        }
        return View.inflate(this.f101229a, R$layout.dialog_footer_style_3, null);
    }

    /* JADX INFO: renamed from: x */
    public View m97023x() {
        int iM97020b = C20577g.m97020b();
        if (iM97020b == 1) {
            return View.inflate(this.f101229a, R$layout.dialog_header_style_1, null);
        }
        if (iM97020b == 2) {
            return View.inflate(this.f101229a, R$layout.dialog_header_style_2, null);
        }
        Activity activity = this.f101229a;
        return iM97020b != 3 ? View.inflate(activity, R$layout.dialog_header_style_default, null) : View.inflate(activity, R$layout.dialog_header_style_3, null);
    }

    /* JADX INFO: renamed from: y */
    public View m97024y() {
        if (C20577g.m97020b() != 0) {
            return null;
        }
        View view = new View(this.f101229a);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) (this.f101229a.getResources().getDisplayMetrics().density * 1.0f)));
        view.setBackgroundColor(C20577g.m97019a().m97018g());
        return view;
    }

    /* JADX INFO: renamed from: z */
    public final void m97025z() {
        if (C20577g.m97020b() == 1 || C20577g.m97020b() == 2) {
            if (C20577g.m97020b() == 2) {
                Drawable background = this.f101244e.getBackground();
                if (background != null) {
                    background.setColorFilter(new PorterDuffColorFilter(C20577g.m97019a().m97012a(), PorterDuff.Mode.SRC_IN));
                    this.f101244e.setBackground(background);
                } else {
                    this.f101244e.setBackgroundResource(R$mipmap.dialog_close_icon);
                }
            } else {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(this.f101246g.getResources().getDisplayMetrics().density * 999.0f);
                gradientDrawable.setColor(C20577g.m97019a().m97012a());
                this.f101244e.setBackground(gradientDrawable);
                double dM80123d = C15608c.m80123d(C20577g.m97019a().m97012a());
                TextView textView = this.f101244e;
                if (dM80123d < 0.5d) {
                    textView.setTextColor(-1);
                } else {
                    textView.setTextColor(-10066330);
                }
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(this.f101246g.getResources().getDisplayMetrics().density * 999.0f);
            gradientDrawable2.setColor(C20577g.m97019a().m97015d());
            this.f101246g.setBackground(gradientDrawable2);
            double dM80123d2 = C15608c.m80123d(C20577g.m97019a().m97015d());
            TextView textView2 = this.f101246g;
            if (dM80123d2 < 0.5d) {
                textView2.setTextColor(-1);
            } else {
                textView2.setTextColor(-13421773);
            }
        }
    }

    @Override // android.app.Dialog
    public void setTitle(int i10) {
        TextView textView = this.f101245f;
        if (textView != null) {
            textView.post(new b(i10));
        } else {
            super.setTitle(i10);
        }
    }
}
