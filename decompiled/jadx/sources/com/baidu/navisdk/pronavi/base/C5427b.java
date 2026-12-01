package com.baidu.navisdk.pronavi.base;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.model.datastruct.C4899e;
import com.baidu.navisdk.p159ui.adapter.C6636d;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6637a;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.jar.style.BNInflaterFactory;
import java.util.HashMap;
import kotlin.jvm.internal.C15509j;
import p739xn.C20232n;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.base.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5427b implements InterfaceC6638b {

    /* JADX INFO: renamed from: c */
    public static final a f26470c = new a(null);

    /* JADX INFO: renamed from: a */
    private final C6636d f26471a;

    /* JADX INFO: renamed from: b */
    private final C5426a f26472b;

    public C5427b(C5978b c5978b, int i10, boolean z10, boolean z11, HashMap<String, C4899e> map, C20232n<Float, Float> c20232n) {
        c5978b.getClass();
        Context contextMo20774a = c5978b.mo20774a();
        contextMo20774a.getClass();
        C6636d c6636d = new C6636d(contextMo20774a, i10, z10, map, c20232n);
        this.f26471a = c6636d;
        this.f26472b = new C5426a(c5978b, c6636d, z11);
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6637a
    /* JADX INFO: renamed from: a */
    public void mo26168a(String str, View view, int i10) {
        if (view != null) {
            Drawable background = view.getBackground();
            if (background instanceof GradientDrawable) {
                ((GradientDrawable) background).setCornerRadius(mo26170b(i10));
            }
        }
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b
    /* JADX INFO: renamed from: b */
    public void mo26172b() {
        InterfaceC6638b.a.m33346a(this);
        this.f26472b.m26150a();
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b
    /* JADX INFO: renamed from: c */
    public void mo26174c() {
        InterfaceC6638b.a.m33348b(this);
        this.f26472b.m26152b();
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b
    public void onDestroy() {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.base.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C5427b m26175a(C5978b c5978b, int i10, boolean z10, boolean z11, HashMap<String, C4899e> map, C20232n<Float, Float> c20232n) {
            c5978b.getClass();
            return new C5427b(c5978b, i10, z10, z11, map, c20232n);
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6637a
    /* JADX INFO: renamed from: b */
    public int mo26170b(int i10) {
        return this.f26471a.mo26170b(i10);
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6637a
    /* JADX INFO: renamed from: c */
    public int mo26173c(String str, int i10) {
        return this.f26471a.mo26173c(str, i10);
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6637a
    /* JADX INFO: renamed from: b */
    public int mo26171b(String str, int i10) {
        return this.f26471a.mo26171b(str, i10);
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6637a
    /* JADX INFO: renamed from: a */
    public int mo26156a(int i10) {
        return this.f26471a.mo26156a(i10);
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6637a
    /* JADX INFO: renamed from: a */
    public float mo26154a(float f10) {
        return this.f26471a.mo26154a(f10);
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6637a
    /* JADX INFO: renamed from: a */
    public int mo26157a(String str, int i10) {
        return this.f26471a.mo26157a(str, i10);
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6637a
    /* JADX INFO: renamed from: a */
    public float mo26155a(String str, float f10) {
        return this.f26471a.mo26155a(str, f10);
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b
    /* JADX INFO: renamed from: a */
    public View mo26160a(Context context, int i10, String str) {
        View viewInflateStyle = JarUtils.inflateStyle(context, i10, (ViewGroup) null, this.f26472b);
        m26165a(viewInflateStyle, str);
        return viewInflateStyle;
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b
    /* JADX INFO: renamed from: a */
    public View mo26158a(Context context, int i10, ViewGroup viewGroup, String str) {
        View viewInflateStyle = JarUtils.inflateStyle(context, i10, viewGroup, this.f26472b);
        m26165a(viewInflateStyle, str);
        return viewInflateStyle;
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b
    /* JADX INFO: renamed from: a */
    public View mo26159a(Context context, int i10, ViewGroup viewGroup, boolean z10, String str) {
        View viewInflateStyle = JarUtils.inflateStyle(context, i10, viewGroup, z10, this.f26472b);
        m26165a(viewInflateStyle, str);
        return viewInflateStyle;
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b
    /* JADX INFO: renamed from: a */
    public void mo26164a(View view, int i10) {
        C7080b.m37788a(view, i10, this.f26472b);
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b
    /* JADX INFO: renamed from: a */
    public void mo26167a(TextView textView, int i10) {
        C7080b.m37794a(textView, i10, (BNInflaterFactory) this.f26472b);
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b
    /* JADX INFO: renamed from: a */
    public void mo26166a(ImageView imageView, int i10) {
        C7080b.m37790a(imageView, i10, (BNInflaterFactory) this.f26472b);
    }

    /* JADX INFO: renamed from: a */
    public void m26165a(View view, String str) {
        this.f26472b.m26153b(view, str);
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b
    /* JADX INFO: renamed from: a */
    public void mo26163a(View view) {
        if (view != null) {
            this.f26472b.removeFromCache(view);
        }
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b
    /* JADX INFO: renamed from: a */
    public InterfaceC6637a mo26161a() {
        return this.f26471a;
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b
    /* JADX INFO: renamed from: a */
    public void mo26169a(boolean z10) {
        InterfaceC6638b.a.m33347a(this, z10);
        this.f26472b.updateStyle(z10);
    }

    @Override // com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6637a
    /* JADX INFO: renamed from: a */
    public void mo26162a(Context context, int i10) {
        context.getClass();
        this.f26471a.mo26162a(context, i10);
    }
}
