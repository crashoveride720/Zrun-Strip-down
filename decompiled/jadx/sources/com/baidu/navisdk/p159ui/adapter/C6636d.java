package com.baidu.navisdk.p159ui.adapter;

import android.content.Context;
import android.view.View;
import com.baidu.navisdk.model.datastruct.C4899e;
import com.baidu.navisdk.p159ui.adapter.base.C6634a;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6637a;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.HashMap;
import p739xn.C20232n;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.adapter.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C6636d implements InterfaceC6637a {

    /* JADX INFO: renamed from: a */
    private int f31362a;

    /* JADX INFO: renamed from: b */
    private final HashMap<String, C4899e> f31363b;

    /* JADX INFO: renamed from: c */
    private final C6634a f31364c;

    public C6636d(Context context, int i10, boolean z10, HashMap<String, C4899e> map, C20232n<Float, Float> c20232n) {
        context.getClass();
        this.f31362a = i10;
        this.f31363b = map;
        this.f31364c = new C6634a(context, this.f31362a, z10, c20232n);
    }

    /* JADX INFO: renamed from: d */
    private final float m33342d(String str, int i10) {
        HashMap<String, C4899e> map;
        float fM22354a;
        if (str != null && str.length() != 0 && (map = this.f31363b) != null && !map.isEmpty()) {
            C4899e c4899e = this.f31363b.get(str);
            if (c4899e != null) {
                fM22354a = i10 == 2 ? c4899e.m22354a() : c4899e.m22355b();
            } else {
                fM22354a = 1.0f;
            }
            if (fM22354a > LlmConfig.TEMPERATURE_MIN && fM22354a <= 10.0f) {
                return fM22354a;
            }
        }
        return 1.0f;
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6637a
    /* JADX INFO: renamed from: a */
    public int mo26157a(String str, int i10) {
        int iM33343a;
        int iM33339b = this.f31364c.m33339b(i10);
        return (str == null || str.length() == 0 || (iM33343a = (int) (((float) iM33339b) * m33343a(str))) == 0) ? iM33339b : iM33343a;
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6637a
    /* JADX INFO: renamed from: b */
    public int mo26171b(String str, int i10) {
        int iM33343a;
        int iM33337a = this.f31364c.m33337a(i10);
        return (str == null || str.length() == 0 || (iM33343a = (int) (((float) iM33337a) * m33343a(str))) == 0) ? iM33337a : iM33343a;
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6637a
    /* JADX INFO: renamed from: c */
    public int mo26173c(String str, int i10) {
        int iM33343a;
        int iM33340c = this.f31364c.m33340c(i10);
        return (str == null || str.length() == 0 || (iM33343a = (int) (((float) iM33340c) * m33343a(str))) == 0) ? iM33340c : iM33343a;
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6637a
    /* JADX INFO: renamed from: a */
    public void mo26162a(Context context, int i10) {
        context.getClass();
        this.f31362a = i10;
        this.f31364c.m33338a(context, i10);
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6637a
    /* JADX INFO: renamed from: b */
    public int mo26170b(int i10) {
        return this.f31364c.m33339b(i10);
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6637a
    /* JADX INFO: renamed from: a */
    public int mo26156a(int i10) {
        return this.f31364c.m33337a(i10);
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6637a
    /* JADX INFO: renamed from: a */
    public float mo26154a(float f10) {
        return this.f31364c.m33336a(f10);
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6637a
    /* JADX INFO: renamed from: a */
    public void mo26168a(String str, View view, int i10) {
        InterfaceC6637a.a.m33344a(this, str, view, i10);
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6637a
    /* JADX INFO: renamed from: a */
    public float mo26155a(String str, float f10) {
        float fM33336a = this.f31364c.m33336a(f10);
        return (str == null || str.length() == 0) ? fM33336a : fM33336a * m33343a(str);
    }

    /* JADX INFO: renamed from: a */
    public float m33343a(String str) {
        return m33342d(str, this.f31362a);
    }
}
