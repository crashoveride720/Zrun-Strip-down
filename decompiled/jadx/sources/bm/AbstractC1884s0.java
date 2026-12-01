package bm;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.AbstractC0901o;
import com.google.android.gms.ads.AdView;
import com.zijun.zrun.p266ui.view.ThemeButton;

/* JADX INFO: renamed from: bm.s0 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1884s0 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final AdView f8703A;

    /* JADX INFO: renamed from: B */
    public final ThemeButton f8704B;

    /* JADX INFO: renamed from: C */
    public final ImageView f8705C;

    /* JADX INFO: renamed from: D */
    public final ThemeButton f8706D;

    /* JADX INFO: renamed from: E */
    public final AbstractC1939w3 f8707E;

    public AbstractC1884s0(Object obj, View view, int i10, AdView adView, ThemeButton themeButton, ImageView imageView, ThemeButton themeButton2, AbstractC1939w3 abstractC1939w3) {
        super(obj, view, i10);
        this.f8703A = adView;
        this.f8704B = themeButton;
        this.f8705C = imageView;
        this.f8706D = themeButton2;
        this.f8707E = abstractC1939w3;
    }
}
