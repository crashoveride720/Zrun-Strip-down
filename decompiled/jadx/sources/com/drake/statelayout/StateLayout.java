package com.drake.statelayout;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Looper;
import android.util.ArrayMap;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.drake.statelayout.StateLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p508o6.C16666h;
import p614rp.C18237m;
import p739xn.C20221e0;
import va.C19278b;
import va.C19281e;
import va.C19282f;
import va.EnumC19280d;
import va.InterfaceC19277a;

/* JADX INFO: loaded from: classes3.dex */
public final class StateLayout extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final ArrayMap<EnumC19280d, C19281e> f40031a;

    /* JADX INFO: renamed from: b */
    public boolean f40032b;

    /* JADX INFO: renamed from: c */
    public boolean f40033c;

    /* JADX INFO: renamed from: d */
    public int[] f40034d;

    /* JADX INFO: renamed from: e */
    public InterfaceC16571p<? super View, Object, C20221e0> f40035e;

    /* JADX INFO: renamed from: f */
    public InterfaceC16571p<? super View, Object, C20221e0> f40036f;

    /* JADX INFO: renamed from: g */
    public InterfaceC16571p<? super View, Object, C20221e0> f40037g;

    /* JADX INFO: renamed from: h */
    public InterfaceC16571p<? super View, Object, C20221e0> f40038h;

    /* JADX INFO: renamed from: i */
    public InterfaceC16571p<? super StateLayout, Object, C20221e0> f40039i;

    /* JADX INFO: renamed from: j */
    public EnumC19280d f40040j;

    /* JADX INFO: renamed from: k */
    public boolean f40041k;

    /* JADX INFO: renamed from: l */
    public long f40042l;

    /* JADX INFO: renamed from: m */
    public InterfaceC19277a f40043m;

    /* JADX INFO: renamed from: n */
    public int f40044n;

    /* JADX INFO: renamed from: o */
    public int f40045o;

    /* JADX INFO: renamed from: p */
    public int f40046p;

    /* JADX INFO: renamed from: com.drake.statelayout.StateLayout$a */
    public /* synthetic */ class C8261a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f40047a;

        static {
            int[] iArr = new int[EnumC19280d.values().length];
            iArr[EnumC19280d.EMPTY.ordinal()] = 1;
            iArr[EnumC19280d.ERROR.ordinal()] = 2;
            iArr[EnumC19280d.LOADING.ordinal()] = 3;
            iArr[EnumC19280d.CONTENT.ordinal()] = 4;
            f40047a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.drake.statelayout.StateLayout$b */
    public static final class C8262b extends AbstractC15528u implements InterfaceC16556a<C20221e0> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ EnumC19280d f40049g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ Object f40050h;

        /* JADX INFO: renamed from: com.drake.statelayout.StateLayout$b$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l<View, C20221e0> {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ StateLayout f40051f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(StateLayout stateLayout) {
                super(1);
                this.f40051f = stateLayout;
            }

            /* JADX INFO: renamed from: b */
            public final void m43908b(View view) {
                view.getClass();
                StateLayout stateLayout = this.f40051f;
                C19281e c19281e = (C19281e) stateLayout.f40031a.get(EnumC19280d.LOADING);
                StateLayout.m43899s(stateLayout, c19281e != null ? c19281e.m93133a() : null, false, false, 6, null);
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ C20221e0 invoke(View view) {
                m43908b(view);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.drake.statelayout.StateLayout$b$b */
        public /* synthetic */ class b {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f40052a;

            static {
                int[] iArr = new int[EnumC19280d.values().length];
                iArr[EnumC19280d.EMPTY.ordinal()] = 1;
                iArr[EnumC19280d.ERROR.ordinal()] = 2;
                iArr[EnumC19280d.LOADING.ordinal()] = 3;
                iArr[EnumC19280d.CONTENT.ordinal()] = 4;
                f40052a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8262b(EnumC19280d enumC19280d, Object obj) {
            super(0);
            this.f40049g = enumC19280d;
            this.f40050h = obj;
        }

        /* JADX INFO: renamed from: b */
        public final void m43907b() {
            int[] retryIds;
            InterfaceC16571p onContent;
            try {
                View viewM43900j = StateLayout.this.m43900j(this.f40049g, this.f40050h);
                ArrayMap arrayMap = StateLayout.this.f40031a;
                EnumC19280d enumC19280d = this.f40049g;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : arrayMap.entrySet()) {
                    if (entry.getKey() != enumC19280d) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                StateLayout stateLayout = StateLayout.this;
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    C19281e c19281e = (C19281e) entry2.getValue();
                    if (entry2.getKey() == stateLayout.getStatus()) {
                        InterfaceC19277a stateChangedHandler = stateLayout.getStateChangedHandler();
                        View viewM93134b = c19281e.m93134b();
                        Object key = entry2.getKey();
                        key.getClass();
                        stateChangedHandler.mo93118a(stateLayout, viewM93134b, (EnumC19280d) key, c19281e.m93133a());
                    }
                }
                StateLayout.this.getStateChangedHandler().mo93119b(StateLayout.this, viewM43900j, this.f40049g, this.f40050h);
                EnumC19280d enumC19280d2 = this.f40049g;
                if ((enumC19280d2 == EnumC19280d.EMPTY || enumC19280d2 == EnumC19280d.ERROR) && (retryIds = StateLayout.this.getRetryIds()) != null) {
                    StateLayout stateLayout2 = StateLayout.this;
                    for (int i10 : retryIds) {
                        View viewFindViewById = viewM43900j.findViewById(i10);
                        if (viewFindViewById != null) {
                            C19282f.m93137b(viewFindViewById, stateLayout2.getClickThrottle(), null, new a(stateLayout2), 2, null);
                        }
                    }
                }
                int i11 = b.f40052a[this.f40049g.ordinal()];
                if (i11 == 1) {
                    InterfaceC16571p onEmpty = StateLayout.this.getOnEmpty();
                    if (onEmpty != null) {
                        onEmpty.invoke(viewM43900j, this.f40050h);
                    }
                } else if (i11 == 2) {
                    InterfaceC16571p onError = StateLayout.this.getOnError();
                    if (onError != null) {
                        onError.invoke(viewM43900j, this.f40050h);
                    }
                } else if (i11 == 3) {
                    InterfaceC16571p onLoading = StateLayout.this.getOnLoading();
                    if (onLoading != null) {
                        onLoading.invoke(viewM43900j, this.f40050h);
                    }
                } else if (i11 == 4 && (onContent = StateLayout.this.getOnContent()) != null) {
                    onContent.invoke(viewM43900j, this.f40050h);
                }
                StateLayout.this.f40040j = this.f40049g;
            } catch (Exception e10) {
                Log.e(StateLayout.this.getClass().getSimpleName(), "", e10);
            }
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ C20221e0 invoke() {
            m43907b();
            return C20221e0.f100007a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StateLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        this.f40031a = new ArrayMap<>();
        this.f40040j = EnumC19280d.CONTENT;
        this.f40042l = C19278b.m93122a();
        this.f40043m = C19278b.m93126j();
        this.f40044n = -1;
        this.f40045o = -1;
        this.f40046p = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.StateLayout);
        typedArrayObtainStyledAttributes.getClass();
        try {
            setEmptyLayout(typedArrayObtainStyledAttributes.getResourceId(R$styleable.StateLayout_empty_layout, -1));
            setErrorLayout(typedArrayObtainStyledAttributes.getResourceId(R$styleable.StateLayout_error_layout, -1));
            setLoadingLayout(typedArrayObtainStyledAttributes.getResourceId(R$styleable.StateLayout_loading_layout, -1));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC16571p<View, Object, C20221e0> getOnContent() {
        InterfaceC16571p interfaceC16571p = this.f40037g;
        return interfaceC16571p == null ? C19278b.f97389a.m93127e() : interfaceC16571p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC16571p<View, Object, C20221e0> getOnEmpty() {
        InterfaceC16571p interfaceC16571p = this.f40035e;
        return interfaceC16571p == null ? C19278b.f97389a.m93128f() : interfaceC16571p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC16571p<View, Object, C20221e0> getOnError() {
        InterfaceC16571p interfaceC16571p = this.f40036f;
        return interfaceC16571p == null ? C19278b.f97389a.m93129g() : interfaceC16571p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC16571p<View, Object, C20221e0> getOnLoading() {
        InterfaceC16571p interfaceC16571p = this.f40038h;
        return interfaceC16571p == null ? C19278b.f97389a.m93130h() : interfaceC16571p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int[] getRetryIds() {
        int[] iArr = this.f40034d;
        return iArr == null ? C19278b.f97389a.m93131i() : iArr;
    }

    /* JADX INFO: renamed from: m */
    public static final void m43896m(InterfaceC16556a interfaceC16556a) {
        interfaceC16556a.getClass();
        interfaceC16556a.invoke();
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m43897o(StateLayout stateLayout, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = null;
        }
        stateLayout.m43903n(obj);
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m43898q(StateLayout stateLayout, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = null;
        }
        stateLayout.m43904p(obj);
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m43899s(StateLayout stateLayout, Object obj, boolean z10, boolean z11, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = null;
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        stateLayout.m43905r(obj, z10, z11);
    }

    public final long getClickThrottle() {
        return this.f40042l;
    }

    public final int getEmptyLayout() {
        int i10 = this.f40045o;
        return i10 == -1 ? C19278b.m93123b() : i10;
    }

    public final int getErrorLayout() {
        int i10 = this.f40044n;
        return i10 == -1 ? C19278b.m93124c() : i10;
    }

    public final boolean getLoaded() {
        return this.f40041k;
    }

    public final int getLoadingLayout() {
        int i10 = this.f40046p;
        return i10 == -1 ? C19278b.m93125d() : i10;
    }

    public final InterfaceC19277a getStateChangedHandler() {
        return this.f40043m;
    }

    public final EnumC19280d getStatus() {
        return this.f40040j;
    }

    /* JADX INFO: renamed from: j */
    public final View m43900j(EnumC19280d enumC19280d, Object obj) throws NullPointerException {
        int emptyLayout;
        C19281e c19281e = this.f40031a.get(enumC19280d);
        if (c19281e != null) {
            c19281e.m93135c(obj);
            return c19281e.m93134b();
        }
        int[] iArr = C8261a.f40047a;
        int i10 = iArr[enumC19280d.ordinal()];
        if (i10 == 1) {
            emptyLayout = getEmptyLayout();
        } else if (i10 == 2) {
            emptyLayout = getErrorLayout();
        } else if (i10 == 3) {
            emptyLayout = getLoadingLayout();
        } else {
            if (i10 != 4) {
                C16666h.m83504a();
                return null;
            }
            emptyLayout = -1;
        }
        if (emptyLayout != -1) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(emptyLayout, (ViewGroup) this, false);
            ArrayMap<EnumC19280d, C19281e> arrayMap = this.f40031a;
            viewInflate.getClass();
            arrayMap.put(enumC19280d, new C19281e(viewInflate, obj));
            return viewInflate;
        }
        int i11 = iArr[enumC19280d.ordinal()];
        if (i11 == 1) {
            throw new Resources.NotFoundException("No StateLayout emptyLayout is set");
        }
        if (i11 == 2) {
            throw new Resources.NotFoundException("No StateLayout errorLayout is set");
        }
        if (i11 == 3) {
            throw new Resources.NotFoundException("No StateLayout loadingLayout is set");
        }
        if (i11 == 4) {
            throw new Resources.NotFoundException("No StateLayout contentView is set");
        }
        C16666h.m83504a();
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final void m43901k(EnumC19280d enumC19280d) {
        this.f40031a.remove(enumC19280d);
    }

    /* JADX INFO: renamed from: l */
    public final void m43902l(final InterfaceC16556a<C20221e0> interfaceC16556a) {
        if (C15526s.m79938b(Looper.myLooper(), Looper.getMainLooper())) {
            interfaceC16556a.invoke();
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: va.c
                @Override // java.lang.Runnable
                public final void run() {
                    StateLayout.m43896m(interfaceC16556a);
                }
            });
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m43903n(Object obj) {
        if (this.f40033c && this.f40032b) {
            return;
        }
        m43906t(EnumC19280d.CONTENT, obj);
        this.f40041k = true;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() > 1 || getChildCount() == 0) {
            C18237m.m88688a("StateLayout only have one child view");
        } else if (this.f40031a.size() == 0) {
            View childAt = getChildAt(0);
            childAt.getClass();
            setContent(childAt);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m43904p(Object obj) {
        m43906t(EnumC19280d.EMPTY, obj);
    }

    /* JADX INFO: renamed from: r */
    public final void m43905r(Object obj, boolean z10, boolean z11) {
        InterfaceC16571p<? super StateLayout, Object, C20221e0> interfaceC16571p;
        if (!z10) {
            m43906t(EnumC19280d.LOADING, obj);
        }
        if (!z11 || (interfaceC16571p = this.f40039i) == null) {
            return;
        }
        interfaceC16571p.invoke(this, obj);
    }

    public final void setClickThrottle(long j10) {
        this.f40042l = j10;
    }

    public final void setContent(View view) {
        view.getClass();
        this.f40031a.put(EnumC19280d.CONTENT, new C19281e(view, null));
    }

    public final void setEmptyLayout(int i10) {
        if (this.f40045o != i10) {
            m43901k(EnumC19280d.EMPTY);
            this.f40045o = i10;
        }
    }

    public final void setErrorLayout(int i10) {
        if (this.f40044n != i10) {
            m43901k(EnumC19280d.ERROR);
            this.f40044n = i10;
        }
    }

    public final void setLoaded(boolean z10) {
        this.f40041k = z10;
    }

    public final void setLoadingLayout(int i10) {
        if (this.f40046p != i10) {
            m43901k(EnumC19280d.LOADING);
            this.f40046p = i10;
        }
    }

    public final void setStateChangedHandler(InterfaceC19277a interfaceC19277a) {
        interfaceC19277a.getClass();
        this.f40043m = interfaceC19277a;
    }

    /* JADX INFO: renamed from: t */
    public final void m43906t(EnumC19280d enumC19280d, Object obj) {
        if (this.f40033c) {
            this.f40032b = true;
        }
        EnumC19280d enumC19280d2 = this.f40040j;
        if (enumC19280d2 == enumC19280d) {
            C19281e c19281e = this.f40031a.get(enumC19280d2);
            if (C15526s.m79938b(c19281e != null ? c19281e.m93133a() : null, obj)) {
                return;
            }
        }
        m43902l(new C8262b(enumC19280d, obj));
    }

    public /* synthetic */ StateLayout(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StateLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }
}
