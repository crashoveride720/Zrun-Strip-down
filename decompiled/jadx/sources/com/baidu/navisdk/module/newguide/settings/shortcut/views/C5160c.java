package com.baidu.navisdk.module.newguide.settings.shortcut.views;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.shortcut.views.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5160c extends RecyclerView.AbstractC1133o {

    /* JADX INFO: renamed from: a */
    private final int f24941a;

    /* JADX INFO: renamed from: b */
    private final int f24942b = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_15dp);

    public C5160c(int i10) {
        this.f24941a = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1133o
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0) {
        if (recyclerView.getChildAdapterPosition(view) >= this.f24941a) {
            rect.top = this.f24942b;
        }
    }
}
