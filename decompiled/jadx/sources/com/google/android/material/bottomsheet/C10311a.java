package com.google.android.material.bottomsheet;

import android.view.View;
import androidx.core.view.C0758b2;
import androidx.core.view.C0812o1;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;
import p333ff.C13670a;

/* JADX INFO: renamed from: com.google.android.material.bottomsheet.a */
/* JADX INFO: loaded from: classes4.dex */
public class C10311a extends C0812o1.b {

    /* JADX INFO: renamed from: a */
    public final View f62510a;

    /* JADX INFO: renamed from: b */
    public int f62511b;

    /* JADX INFO: renamed from: c */
    public int f62512c;

    /* JADX INFO: renamed from: d */
    public final int[] f62513d;

    public C10311a(View view) {
        super(0);
        this.f62513d = new int[2];
        this.f62510a = view;
    }

    @Override // androidx.core.view.C0812o1.b
    public void onEnd(C0812o1 c0812o1) {
        this.f62510a.setTranslationY(LlmConfig.TEMPERATURE_MIN);
    }

    @Override // androidx.core.view.C0812o1.b
    public void onPrepare(C0812o1 c0812o1) {
        this.f62510a.getLocationOnScreen(this.f62513d);
        this.f62511b = this.f62513d[1];
    }

    @Override // androidx.core.view.C0812o1.b
    public C0758b2 onProgress(C0758b2 c0758b2, List<C0812o1> list) {
        for (C0812o1 c0812o1 : list) {
            if ((c0812o1.m4242c() & C0758b2.l.m3923b()) != 0) {
                this.f62510a.setTranslationY(C13670a.m72988c(this.f62512c, 0, c0812o1.m4241b()));
                break;
            }
        }
        return c0758b2;
    }

    @Override // androidx.core.view.C0812o1.b
    public C0812o1.a onStart(C0812o1 c0812o1, C0812o1.a aVar) {
        this.f62510a.getLocationOnScreen(this.f62513d);
        int i10 = this.f62511b - this.f62513d[1];
        this.f62512c = i10;
        this.f62510a.setTranslationY(i10);
        return aVar;
    }
}
