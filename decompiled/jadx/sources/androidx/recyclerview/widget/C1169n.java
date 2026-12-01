package androidx.recyclerview.widget;

import android.graphics.Canvas;
import android.view.View;
import androidx.core.view.C0762c1;
import androidx.recyclerview.R$id;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: androidx.recyclerview.widget.n */
/* JADX INFO: loaded from: classes.dex */
public class C1169n implements InterfaceC1168m {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC1168m f5459a = new C1169n();

    /* JADX INFO: renamed from: e */
    public static float m6354e(RecyclerView recyclerView, View view) {
        int childCount = recyclerView.getChildCount();
        float f10 = LlmConfig.TEMPERATURE_MIN;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = recyclerView.getChildAt(i10);
            if (childAt != view) {
                float fM4032v = C0762c1.m4032v(childAt);
                if (fM4032v > f10) {
                    f10 = fM4032v;
                }
            }
        }
        return f10;
    }

    @Override // androidx.recyclerview.widget.InterfaceC1168m
    /* JADX INFO: renamed from: a */
    public void mo6350a(View view) {
        Object tag = view.getTag(R$id.item_touch_helper_previous_elevation);
        if (tag instanceof Float) {
            C0762c1.m4035w0(view, ((Float) tag).floatValue());
        }
        view.setTag(R$id.item_touch_helper_previous_elevation, null);
        view.setTranslationX(LlmConfig.TEMPERATURE_MIN);
        view.setTranslationY(LlmConfig.TEMPERATURE_MIN);
    }

    @Override // androidx.recyclerview.widget.InterfaceC1168m
    /* JADX INFO: renamed from: b */
    public void mo6351b(View view) {
    }

    @Override // androidx.recyclerview.widget.InterfaceC1168m
    /* JADX INFO: renamed from: c */
    public void mo6352c(Canvas canvas, RecyclerView recyclerView, View view, float f10, float f11, int i10, boolean z10) {
        if (z10 && view.getTag(R$id.item_touch_helper_previous_elevation) == null) {
            Float fValueOf = Float.valueOf(C0762c1.m4032v(view));
            C0762c1.m4035w0(view, m6354e(recyclerView, view) + 1.0f);
            view.setTag(R$id.item_touch_helper_previous_elevation, fValueOf);
        }
        view.setTranslationX(f10);
        view.setTranslationY(f11);
    }

    @Override // androidx.recyclerview.widget.InterfaceC1168m
    /* JADX INFO: renamed from: d */
    public void mo6353d(Canvas canvas, RecyclerView recyclerView, View view, float f10, float f11, int i10, boolean z10) {
    }
}
