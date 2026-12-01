package p574q9;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.control.mndialoglibrary.R$id;
import com.control.mndialoglibrary.R$layout;
import p600r9.C18024a;
import p625s9.C18443a;

/* JADX INFO: renamed from: q9.b */
/* JADX INFO: loaded from: classes3.dex */
public class C17648b {

    /* JADX INFO: renamed from: a */
    public static Toast f90224a;

    /* JADX INFO: renamed from: b */
    public static TextView f90225b;

    /* JADX INFO: renamed from: c */
    public static ImageView f90226c;

    /* JADX INFO: renamed from: d */
    public static LinearLayout f90227d;

    /* JADX INFO: renamed from: a */
    public static Toast m86176a(C18024a c18024a, Context context, CharSequence charSequence, int i10) {
        if (f90224a == null) {
            f90224a = new Toast(context);
        }
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R$layout.mn_toast_layout, (ViewGroup) null);
        f90225b = (TextView) viewInflate.findViewById(R$id.tvShowToast);
        f90226c = (ImageView) viewInflate.findViewById(R$id.ivStartShow);
        f90227d = (LinearLayout) viewInflate.findViewById(R$id.toastBackgroundView);
        f90224a.setView(viewInflate);
        if (c18024a == null) {
            c18024a = new C18024a.a().m87894a();
        }
        C18024a.b bVar = c18024a.f92606f;
        int i11 = c18024a.f92601a;
        int i12 = c18024a.f92602b;
        float f10 = c18024a.f92603c;
        Drawable drawable = c18024a.f92607g;
        int i13 = c18024a.f92605e;
        float f11 = c18024a.f92604d;
        if (drawable == null) {
            f90226c.setVisibility(8);
        } else {
            f90226c.setVisibility(0);
            f90226c.setImageDrawable(drawable);
        }
        f90225b.setTextColor(i11);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(C18443a.m89470a(context, f10));
        gradientDrawable.setColor(i12);
        gradientDrawable.setStroke(C18443a.m89470a(context, f11), i13);
        f90227d.setBackground(gradientDrawable);
        f90225b.setText(charSequence);
        f90224a.setDuration(i10);
        if (bVar == C18024a.b.CENTRE) {
            f90224a.setGravity(17, 0, 0);
        } else {
            f90224a.setGravity(80, 0, C18443a.m89470a(context, 80.0f));
        }
        return f90224a;
    }

    /* JADX INFO: renamed from: b */
    public static void m86177b(Context context, CharSequence charSequence) {
        m86176a(null, context, charSequence, 0).show();
    }
}
