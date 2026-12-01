package com.baidu.navisdk.pronavi.p154ui.guidepanel;

import android.view.View;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.style.AbstractC5950c;
import com.baidu.navisdk.pronavi.style.C5952e;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C6165d {

    /* JADX INFO: renamed from: a */
    private final String f28724a;

    /* JADX INFO: renamed from: b */
    private View f28725b;

    /* JADX INFO: renamed from: c */
    private int f28726c;

    /* JADX INFO: renamed from: d */
    private InterfaceC5953a f28727d;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.d$b */
    public static final class b extends AbstractC5950c {
        public b(Integer[] numArr) {
            super(numArr);
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: a */
        public String mo24560a() {
            return C6165d.this.f28724a;
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: b */
        public void mo24561b(String str) {
            C6165d.this.m30076b();
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: c */
        public void mo24562c() {
            mo28981a(C6165d.this.f28725b);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C6165d(String str, View view) {
        this(str, view, 0, 4, null);
        str.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m30076b() {
        View view = this.f28725b;
        if (view != null) {
            C7080b.m37787a(view, this.f28726c);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30078a() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSimpleGuideChangeStyle", "registerChangeStyleHelper: " + this.f28724a);
        }
        if (this.f28727d == null) {
            b bVar = new b(new Integer[0]);
            this.f28727d = bVar;
            C5952e.f28160a.m29024a("NormalSimpleGuidePanel", bVar);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.d$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    public C6165d(String str, View view, int i10) {
        str.getClass();
        this.f28724a = str;
        this.f28725b = view;
        this.f28726c = i10;
    }

    public /* synthetic */ C6165d(String str, View view, int i10, int i11, C15509j c15509j) {
        this(str, view, (i11 & 4) != 0 ? C4662R.drawable.bn_bg_rg_new_simple_guide_view : i10);
    }

    /* JADX INFO: renamed from: a */
    public final void m30079a(View view) {
        this.f28725b = view;
    }
}
