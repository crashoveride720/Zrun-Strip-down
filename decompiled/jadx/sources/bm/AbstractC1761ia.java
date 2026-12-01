package bm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.ia */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1761ia extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ImageButton f8160A;

    /* JADX INFO: renamed from: B */
    public final ImageView f8161B;

    /* JADX INFO: renamed from: C */
    public final TextView f8162C;

    /* JADX INFO: renamed from: D */
    public final TextView f8163D;

    /* JADX INFO: renamed from: E */
    public final TextView f8164E;

    public AbstractC1761ia(Object obj, View view, int i10, ImageButton imageButton, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.f8160A = imageButton;
        this.f8161B = imageView;
        this.f8162C = textView;
        this.f8163D = textView2;
        this.f8164E = textView3;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1761ia m8412O(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return m8413P(layoutInflater, viewGroup, z10, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1761ia m8413P(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (AbstractC1761ia) AbstractC0901o.m4539v(layoutInflater, R.layout.item_log_file, viewGroup, z10, obj);
    }
}
