package p756yd;

import ae.C0186f;
import ae.C0195o;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.google.android.gms.ads.impl.R$drawable;
import com.google.android.gms.internal.ads.b40;
import com.zijun.voicelib.llm.LlmConfig;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.C19466x;
import p781zd.C21183m1;

/* JADX INFO: renamed from: yd.f0 */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewOnClickListenerC20632f0 extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final ImageButton f101478a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20637i f101479b;

    public ViewOnClickListenerC20632f0(Context context, C20630e0 c20630e0, InterfaceC20637i interfaceC20637i) {
        super(context);
        this.f101479b = interfaceC20637i;
        setOnClickListener(this);
        ImageButton imageButton = new ImageButton(context);
        this.f101478a = imageButton;
        m97221c();
        imageButton.setBackgroundColor(0);
        imageButton.setOnClickListener(this);
        C19466x.m93622a();
        int iM854e = C0186f.m854e(context, c20630e0.f101474a);
        C19466x.m93622a();
        int iM854e2 = C0186f.m854e(context, 0);
        C19466x.m93622a();
        int iM854e3 = C0186f.m854e(context, c20630e0.f101475b);
        C19466x.m93622a();
        imageButton.setPadding(iM854e, iM854e2, iM854e3, C0186f.m854e(context, c20630e0.f101476c));
        imageButton.setContentDescription("Interstitial close button");
        C19466x.m93622a();
        int iM854e4 = C0186f.m854e(context, c20630e0.f101477d + c20630e0.f101474a + c20630e0.f101475b);
        C19466x.m93622a();
        addView(imageButton, new FrameLayout.LayoutParams(iM854e4, C0186f.m854e(context, c20630e0.f101477d + c20630e0.f101476c), 17));
        long jLongValue = ((Long) C19327a0.m93451c().m58502d(b40.f43726W1)).longValue();
        if (jLongValue <= 0) {
            return;
        }
        C20628d0 c20628d0 = ((Boolean) C19327a0.m93451c().m58502d(b40.f43743X1)).booleanValue() ? new C20628d0(this) : null;
        imageButton.setAlpha(LlmConfig.TEMPERATURE_MIN);
        imageButton.animate().alpha(1.0f).setDuration(jLongValue).setListener(c20628d0);
    }

    /* JADX INFO: renamed from: a */
    public final void m97219a(boolean z10) {
        ImageButton imageButton = this.f101478a;
        if (!z10) {
            imageButton.setVisibility(0);
            return;
        }
        imageButton.setVisibility(8);
        if (((Long) C19327a0.m93451c().m58502d(b40.f43726W1)).longValue() > 0) {
            imageButton.animate().cancel();
            imageButton.clearAnimation();
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ImageButton m97220b() {
        return this.f101478a;
    }

    /* JADX INFO: renamed from: c */
    public final void m97221c() {
        String str = (String) C19327a0.m93451c().m58502d(b40.f43709V1);
        if (TextUtils.isEmpty(str) || "default".equals(str)) {
            this.f101478a.setImageResource(R.drawable.btn_dialog);
            return;
        }
        Resources resourcesM57510k = C19070s.m92446l().m57510k();
        if (resourcesM57510k == null) {
            this.f101478a.setImageResource(R.drawable.btn_dialog);
            return;
        }
        Drawable drawable = null;
        try {
            if ("white".equals(str)) {
                drawable = resourcesM57510k.getDrawable(R$drawable.admob_close_button_white_circle_black_cross);
            } else if ("black".equals(str)) {
                drawable = resourcesM57510k.getDrawable(R$drawable.admob_close_button_black_circle_white_cross);
            }
        } catch (Resources.NotFoundException unused) {
            int i10 = C21183m1.f102850b;
            C0195o.m902a("Close button resource not found, falling back to default.");
        }
        ImageButton imageButton = this.f101478a;
        if (drawable == null) {
            imageButton.setImageResource(R.drawable.btn_dialog);
        } else {
            imageButton.setImageDrawable(drawable);
            imageButton.setScaleType(ImageView.ScaleType.CENTER);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC20637i interfaceC20637i = this.f101479b;
        if (interfaceC20637i != null) {
            interfaceC20637i.zzc();
        }
    }
}
