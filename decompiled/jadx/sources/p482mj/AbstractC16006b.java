package p482mj;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import p419jj.InterfaceC14920a;
import p419jj.InterfaceC14922c;
import p419jj.InterfaceC14923d;
import p419jj.InterfaceC14924e;
import p419jj.InterfaceC14925f;
import p440kj.C15422c;
import p440kj.EnumC15421b;

/* JADX INFO: renamed from: mj.b */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC16006b extends RelativeLayout implements InterfaceC14920a {

    /* JADX INFO: renamed from: a */
    public View f84739a;

    /* JADX INFO: renamed from: b */
    public C15422c f84740b;

    /* JADX INFO: renamed from: c */
    public InterfaceC14920a f84741c;

    public AbstractC16006b(View view, InterfaceC14920a interfaceC14920a) {
        super(view.getContext(), null, 0);
        this.f84739a = view;
        this.f84741c = interfaceC14920a;
        if ((this instanceof InterfaceC14922c) && (interfaceC14920a instanceof InterfaceC14923d) && interfaceC14920a.getSpinnerStyle() == C15422c.f83223h) {
            interfaceC14920a.getView().setScaleY(-1.0f);
            return;
        }
        if (this instanceof InterfaceC14923d) {
            InterfaceC14920a interfaceC14920a2 = this.f84741c;
            if ((interfaceC14920a2 instanceof InterfaceC14922c) && interfaceC14920a2.getSpinnerStyle() == C15422c.f83223h) {
                interfaceC14920a.getView().setScaleY(-1.0f);
            }
        }
    }

    @SuppressLint({"RestrictedApi"})
    /* JADX INFO: renamed from: a */
    public boolean mo63855a(boolean z10) {
        InterfaceC14920a interfaceC14920a = this.f84741c;
        return (interfaceC14920a instanceof InterfaceC14922c) && ((InterfaceC14922c) interfaceC14920a).mo63855a(z10);
    }

    /* JADX INFO: renamed from: b */
    public void mo63856b(InterfaceC14925f interfaceC14925f, EnumC15421b enumC15421b, EnumC15421b enumC15421b2) {
        InterfaceC14920a interfaceC14920a = this.f84741c;
        if (interfaceC14920a == null || interfaceC14920a == this) {
            return;
        }
        if ((this instanceof InterfaceC14922c) && (interfaceC14920a instanceof InterfaceC14923d)) {
            if (enumC15421b.f83213b) {
                enumC15421b = enumC15421b.m79824b();
            }
            if (enumC15421b2.f83213b) {
                enumC15421b2 = enumC15421b2.m79824b();
            }
        } else if ((this instanceof InterfaceC14923d) && (interfaceC14920a instanceof InterfaceC14922c)) {
            if (enumC15421b.f83212a) {
                enumC15421b = enumC15421b.m79823a();
            }
            if (enumC15421b2.f83212a) {
                enumC15421b2 = enumC15421b2.m79823a();
            }
        }
        InterfaceC14920a interfaceC14920a2 = this.f84741c;
        if (interfaceC14920a2 != null) {
            interfaceC14920a2.mo63856b(interfaceC14925f, enumC15421b, enumC15421b2);
        }
    }

    @Override // p419jj.InterfaceC14920a
    /* JADX INFO: renamed from: c */
    public void mo77380c(float f10, int i10, int i11) {
        InterfaceC14920a interfaceC14920a = this.f84741c;
        if (interfaceC14920a == null || interfaceC14920a == this) {
            return;
        }
        interfaceC14920a.mo77380c(f10, i10, i11);
    }

    @Override // p419jj.InterfaceC14920a
    /* JADX INFO: renamed from: d */
    public boolean mo77381d() {
        InterfaceC14920a interfaceC14920a = this.f84741c;
        return (interfaceC14920a == null || interfaceC14920a == this || !interfaceC14920a.mo77381d()) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public int mo63857e(InterfaceC14925f interfaceC14925f, boolean z10) {
        InterfaceC14920a interfaceC14920a = this.f84741c;
        if (interfaceC14920a == null || interfaceC14920a == this) {
            return 0;
        }
        return interfaceC14920a.mo63857e(interfaceC14925f, z10);
    }

    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        return (obj instanceof InterfaceC14920a) && getView() == ((InterfaceC14920a) obj).getView();
    }

    /* JADX INFO: renamed from: f */
    public void mo76175f(InterfaceC14925f interfaceC14925f, int i10, int i11) {
        InterfaceC14920a interfaceC14920a = this.f84741c;
        if (interfaceC14920a == null || interfaceC14920a == this) {
            return;
        }
        interfaceC14920a.mo76175f(interfaceC14925f, i10, i11);
    }

    @Override // p419jj.InterfaceC14920a
    /* JADX INFO: renamed from: g */
    public void mo77382g(boolean z10, float f10, int i10, int i11, int i12) {
        InterfaceC14920a interfaceC14920a = this.f84741c;
        if (interfaceC14920a == null || interfaceC14920a == this) {
            return;
        }
        interfaceC14920a.mo77382g(z10, f10, i10, i11, i12);
    }

    @Override // p419jj.InterfaceC14920a
    public C15422c getSpinnerStyle() {
        int i10;
        C15422c c15422c = this.f84740b;
        if (c15422c != null) {
            return c15422c;
        }
        InterfaceC14920a interfaceC14920a = this.f84741c;
        if (interfaceC14920a != null && interfaceC14920a != this) {
            return interfaceC14920a.getSpinnerStyle();
        }
        View view = this.f84739a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.C11722k) {
                C15422c c15422c2 = ((SmartRefreshLayout.C11722k) layoutParams).f66424b;
                this.f84740b = c15422c2;
                if (c15422c2 != null) {
                    return c15422c2;
                }
            }
            if (layoutParams != null && ((i10 = layoutParams.height) == 0 || i10 == -1)) {
                for (C15422c c15422c3 : C15422c.f83224i) {
                    if (c15422c3.f83227c) {
                        this.f84740b = c15422c3;
                        return c15422c3;
                    }
                }
            }
        }
        C15422c c15422c4 = C15422c.f83219d;
        this.f84740b = c15422c4;
        return c15422c4;
    }

    @Override // p419jj.InterfaceC14920a
    public View getView() {
        View view = this.f84739a;
        return view == null ? this : view;
    }

    /* JADX INFO: renamed from: h */
    public void mo76176h(InterfaceC14925f interfaceC14925f, int i10, int i11) {
        InterfaceC14920a interfaceC14920a = this.f84741c;
        if (interfaceC14920a == null || interfaceC14920a == this) {
            return;
        }
        interfaceC14920a.mo76176h(interfaceC14925f, i10, i11);
    }

    /* JADX INFO: renamed from: i */
    public void mo76177i(InterfaceC14924e interfaceC14924e, int i10, int i11) {
        InterfaceC14920a interfaceC14920a = this.f84741c;
        if (interfaceC14920a != null && interfaceC14920a != this) {
            interfaceC14920a.mo76177i(interfaceC14924e, i10, i11);
            return;
        }
        View view = this.f84739a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.C11722k) {
                interfaceC14924e.mo63888d(this, ((SmartRefreshLayout.C11722k) layoutParams).f66423a);
            }
        }
    }

    public void setPrimaryColors(int... iArr) {
        InterfaceC14920a interfaceC14920a = this.f84741c;
        if (interfaceC14920a == null || interfaceC14920a == this) {
            return;
        }
        interfaceC14920a.setPrimaryColors(iArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC16006b(View view) {
        this(view, view instanceof InterfaceC14920a ? (InterfaceC14920a) view : null);
    }

    public AbstractC16006b(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
