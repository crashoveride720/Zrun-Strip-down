package com.baidu.navisdk.pronavi.p139hd;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.hd.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5625a extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a */
    private final int f27260a;

    /* JADX INFO: renamed from: b */
    private final boolean f27261b;

    static {
        new a(null);
    }

    public /* synthetic */ C5625a(int i10, boolean z10, int i11, C15509j c15509j) {
        this(i10, (i11 & 2) != 0 ? false : z10);
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNViewOutlineProvider", "getOutline: ");
        }
        Rect rect = new Rect();
        if (view != null) {
            view.getGlobalVisibleRect(rect);
        }
        boolean z10 = this.f27261b;
        int i10 = rect.bottom;
        Rect rect2 = new Rect(0, 0, rect.right - rect.left, z10 ? i10 - rect.top : (i10 - rect.top) + this.f27260a);
        if (outline != null) {
            outline.setRoundRect(rect2, this.f27260a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.hd.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    public C5625a(int i10, boolean z10) {
        this.f27260a = i10;
        this.f27261b = z10;
    }
}
