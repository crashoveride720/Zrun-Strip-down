package androidx.databinding;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.library.R$id;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.InterfaceC1020c0;
import androidx.lifecycle.InterfaceC1047p;
import androidx.lifecycle.LifecycleOwner;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import p490n6.C16412h0;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;

/* JADX INFO: renamed from: androidx.databinding.o */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0901o extends C0886a implements InterfaceC18964a {

    /* JADX INFO: renamed from: r */
    public static final int f3914r = 8;

    /* JADX INFO: renamed from: a */
    public final Runnable f3923a;

    /* JADX INFO: renamed from: b */
    public boolean f3924b;

    /* JADX INFO: renamed from: c */
    public boolean f3925c;

    /* JADX INFO: renamed from: d */
    public C0902p[] f3926d;

    /* JADX INFO: renamed from: e */
    public final View f3927e;

    /* JADX INFO: renamed from: f */
    public C0888c<AbstractC0899m, AbstractC0901o, Void> f3928f;

    /* JADX INFO: renamed from: g */
    public boolean f3929g;

    /* JADX INFO: renamed from: h */
    public Choreographer f3930h;

    /* JADX INFO: renamed from: i */
    public final Choreographer.FrameCallback f3931i;

    /* JADX INFO: renamed from: j */
    public Handler f3932j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC0891f f3933k;

    /* JADX INFO: renamed from: l */
    public AbstractC0901o f3934l;

    /* JADX INFO: renamed from: m */
    public LifecycleOwner f3935m;

    /* JADX INFO: renamed from: n */
    public k f3936n;

    /* JADX INFO: renamed from: o */
    public boolean f3937o;

    /* JADX INFO: renamed from: p */
    public boolean f3938p;

    /* JADX INFO: renamed from: q */
    public static int f3913q = Build.VERSION.SDK_INT;

    /* JADX INFO: renamed from: s */
    public static final boolean f3915s = true;

    /* JADX INFO: renamed from: t */
    public static final InterfaceC0889d f3916t = new a();

    /* JADX INFO: renamed from: u */
    public static final InterfaceC0889d f3917u = new b();

    /* JADX INFO: renamed from: v */
    public static final InterfaceC0889d f3918v = new c();

    /* JADX INFO: renamed from: w */
    public static final InterfaceC0889d f3919w = new d();

    /* JADX INFO: renamed from: x */
    public static final C0888c.a<AbstractC0899m, AbstractC0901o, Void> f3920x = new e();

    /* JADX INFO: renamed from: y */
    public static final ReferenceQueue<AbstractC0901o> f3921y = new ReferenceQueue<>();

    /* JADX INFO: renamed from: z */
    public static final View.OnAttachStateChangeListener f3922z = new f();

    /* JADX INFO: renamed from: androidx.databinding.o$a */
    public class a implements InterfaceC0889d {
        @Override // androidx.databinding.InterfaceC0889d
        /* JADX INFO: renamed from: a */
        public C0902p mo4499a(AbstractC0901o abstractC0901o, int i10, ReferenceQueue<AbstractC0901o> referenceQueue) {
            return new n(abstractC0901o, i10, referenceQueue).m4574f();
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.o$b */
    public class b implements InterfaceC0889d {
        @Override // androidx.databinding.InterfaceC0889d
        /* JADX INFO: renamed from: a */
        public C0902p mo4499a(AbstractC0901o abstractC0901o, int i10, ReferenceQueue<AbstractC0901o> referenceQueue) {
            return new l(abstractC0901o, i10, referenceQueue).m4568e();
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.o$c */
    public class c implements InterfaceC0889d {
        @Override // androidx.databinding.InterfaceC0889d
        /* JADX INFO: renamed from: a */
        public C0902p mo4499a(AbstractC0901o abstractC0901o, int i10, ReferenceQueue<AbstractC0901o> referenceQueue) {
            return new m(abstractC0901o, i10, referenceQueue).m4571e();
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.o$d */
    public class d implements InterfaceC0889d {
        @Override // androidx.databinding.InterfaceC0889d
        /* JADX INFO: renamed from: a */
        public C0902p mo4499a(AbstractC0901o abstractC0901o, int i10, ReferenceQueue<AbstractC0901o> referenceQueue) {
            return new j(abstractC0901o, i10, referenceQueue).m4565f();
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.o$e */
    public class e extends C0888c.a<AbstractC0899m, AbstractC0901o, Void> {
        @Override // androidx.databinding.C0888c.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4498a(AbstractC0899m abstractC0899m, AbstractC0901o abstractC0901o, int i10, Void r10) {
            if (i10 == 1) {
                if (abstractC0899m.m4521c(abstractC0901o)) {
                    return;
                }
                abstractC0901o.f3925c = true;
            } else if (i10 == 2) {
                abstractC0899m.m4520b(abstractC0901o);
            } else {
                if (i10 != 3) {
                    return;
                }
                abstractC0899m.m4519a(abstractC0901o);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.o$f */
    public class f implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        @TargetApi(19)
        public void onViewAttachedToWindow(View view) {
            AbstractC0901o.m4537q(view).f3923a.run();
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.o$g */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                AbstractC0901o.this.f3924b = false;
            }
            AbstractC0901o.m4524C();
            boolean zIsAttachedToWindow = AbstractC0901o.this.f3927e.isAttachedToWindow();
            AbstractC0901o abstractC0901o = AbstractC0901o.this;
            if (zIsAttachedToWindow) {
                abstractC0901o.m4556n();
            } else {
                abstractC0901o.f3927e.removeOnAttachStateChangeListener(AbstractC0901o.f3922z);
                AbstractC0901o.this.f3927e.addOnAttachStateChangeListener(AbstractC0901o.f3922z);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.o$h */
    public class h implements Choreographer.FrameCallback {
        public h() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            AbstractC0901o.this.f3923a.run();
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.o$i */
    public static class i {

        /* JADX INFO: renamed from: a */
        public final String[][] f3941a;

        /* JADX INFO: renamed from: b */
        public final int[][] f3942b;

        /* JADX INFO: renamed from: c */
        public final int[][] f3943c;

        public i(int i10) {
            this.f3941a = new String[i10][];
            this.f3942b = new int[i10][];
            this.f3943c = new int[i10][];
        }

        /* JADX INFO: renamed from: a */
        public void m4562a(int i10, String[] strArr, int[] iArr, int[] iArr2) {
            this.f3941a[i10] = strArr;
            this.f3942b[i10] = iArr;
            this.f3943c[i10] = iArr2;
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.o$j */
    public static class j implements InterfaceC1017b0, InterfaceC0897l<AbstractC1063x<?>> {

        /* JADX INFO: renamed from: a */
        public final C0902p<AbstractC1063x<?>> f3944a;

        /* JADX INFO: renamed from: b */
        public WeakReference<LifecycleOwner> f3945b = null;

        public j(AbstractC0901o abstractC0901o, int i10, ReferenceQueue<AbstractC0901o> referenceQueue) {
            this.f3944a = new C0902p<>(abstractC0901o, i10, this, referenceQueue);
        }

        @Override // androidx.databinding.InterfaceC0897l
        /* JADX INFO: renamed from: a */
        public void mo4516a(LifecycleOwner lifecycleOwner) {
            LifecycleOwner lifecycleOwnerM4564e = m4564e();
            AbstractC1063x<?> abstractC1063xM4577b = this.f3944a.m4577b();
            if (abstractC1063xM4577b != null) {
                if (lifecycleOwnerM4564e != null) {
                    abstractC1063xM4577b.removeObserver(this);
                }
                if (lifecycleOwner != null) {
                    abstractC1063xM4577b.observe(lifecycleOwner, this);
                }
            }
            if (lifecycleOwner != null) {
                this.f3945b = new WeakReference<>(lifecycleOwner);
            }
        }

        @Override // androidx.databinding.InterfaceC0897l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo4518c(AbstractC1063x<?> abstractC1063x) {
            LifecycleOwner lifecycleOwnerM4564e = m4564e();
            if (lifecycleOwnerM4564e != null) {
                abstractC1063x.observe(lifecycleOwnerM4564e, this);
            }
        }

        /* JADX INFO: renamed from: e */
        public final LifecycleOwner m4564e() {
            WeakReference<LifecycleOwner> weakReference = this.f3945b;
            if (weakReference == null) {
                return null;
            }
            return weakReference.get();
        }

        /* JADX INFO: renamed from: f */
        public C0902p<AbstractC1063x<?>> m4565f() {
            return this.f3944a;
        }

        @Override // androidx.databinding.InterfaceC0897l
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo4517b(AbstractC1063x<?> abstractC1063x) {
            abstractC1063x.removeObserver(this);
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        public void onChanged(Object obj) {
            AbstractC0901o abstractC0901oM4576a = this.f3944a.m4576a();
            if (abstractC0901oM4576a != null) {
                C0902p<AbstractC1063x<?>> c0902p = this.f3944a;
                abstractC0901oM4576a.m4558t(c0902p.f3951b, c0902p.m4577b(), 0);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.o$l */
    public static class l extends InterfaceC0895j.a implements InterfaceC0897l<InterfaceC0895j> {

        /* JADX INFO: renamed from: a */
        public final C0902p<InterfaceC0895j> f3947a;

        public l(AbstractC0901o abstractC0901o, int i10, ReferenceQueue<AbstractC0901o> referenceQueue) {
            this.f3947a = new C0902p<>(abstractC0901o, i10, this, referenceQueue);
        }

        @Override // androidx.databinding.InterfaceC0897l
        /* JADX INFO: renamed from: a */
        public void mo4516a(LifecycleOwner lifecycleOwner) {
        }

        @Override // androidx.databinding.InterfaceC0897l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo4518c(InterfaceC0895j interfaceC0895j) {
            interfaceC0895j.m4513n(this);
        }

        /* JADX INFO: renamed from: e */
        public C0902p<InterfaceC0895j> m4568e() {
            return this.f3947a;
        }

        @Override // androidx.databinding.InterfaceC0897l
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo4517b(InterfaceC0895j interfaceC0895j) {
            interfaceC0895j.m4512a(this);
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.o$m */
    public static class m extends InterfaceC0896k.a implements InterfaceC0897l<InterfaceC0896k> {

        /* JADX INFO: renamed from: a */
        public final C0902p<InterfaceC0896k> f3948a;

        public m(AbstractC0901o abstractC0901o, int i10, ReferenceQueue<AbstractC0901o> referenceQueue) {
            this.f3948a = new C0902p<>(abstractC0901o, i10, this, referenceQueue);
        }

        @Override // androidx.databinding.InterfaceC0897l
        /* JADX INFO: renamed from: a */
        public void mo4516a(LifecycleOwner lifecycleOwner) {
        }

        @Override // androidx.databinding.InterfaceC0897l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo4518c(InterfaceC0896k interfaceC0896k) {
            interfaceC0896k.m4514g(this);
        }

        /* JADX INFO: renamed from: e */
        public C0902p<InterfaceC0896k> m4571e() {
            return this.f3948a;
        }

        @Override // androidx.databinding.InterfaceC0897l
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo4517b(InterfaceC0896k interfaceC0896k) {
            interfaceC0896k.m4515h(this);
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.o$n */
    public static class n extends InterfaceC0893h.a implements InterfaceC0897l<InterfaceC0893h> {

        /* JADX INFO: renamed from: a */
        public final C0902p<InterfaceC0893h> f3949a;

        public n(AbstractC0901o abstractC0901o, int i10, ReferenceQueue<AbstractC0901o> referenceQueue) {
            this.f3949a = new C0902p<>(abstractC0901o, i10, this, referenceQueue);
        }

        @Override // androidx.databinding.InterfaceC0897l
        /* JADX INFO: renamed from: a */
        public void mo4516a(LifecycleOwner lifecycleOwner) {
        }

        @Override // androidx.databinding.InterfaceC0893h.a
        /* JADX INFO: renamed from: d */
        public void mo4486d(InterfaceC0893h interfaceC0893h, int i10) {
            AbstractC0901o abstractC0901oM4576a = this.f3949a.m4576a();
            if (abstractC0901oM4576a != null && this.f3949a.m4577b() == interfaceC0893h) {
                abstractC0901oM4576a.m4558t(this.f3949a.f3951b, interfaceC0893h, i10);
            }
        }

        @Override // androidx.databinding.InterfaceC0897l
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo4518c(InterfaceC0893h interfaceC0893h) {
            interfaceC0893h.addOnPropertyChangedCallback(this);
        }

        /* JADX INFO: renamed from: f */
        public C0902p<InterfaceC0893h> m4574f() {
            return this.f3949a;
        }

        @Override // androidx.databinding.InterfaceC0897l
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo4517b(InterfaceC0893h interfaceC0893h) {
            interfaceC0893h.removeOnPropertyChangedCallback(this);
        }
    }

    public AbstractC0901o(InterfaceC0891f interfaceC0891f, View view, int i10) {
        this.f3923a = new g();
        this.f3924b = false;
        this.f3925c = false;
        this.f3933k = interfaceC0891f;
        this.f3926d = new C0902p[i10];
        this.f3927e = view;
        if (Looper.myLooper() == null) {
            C18248r0.m88772a("DataBinding must be created in view's UI Thread");
            throw null;
        }
        if (f3915s) {
            this.f3930h = Choreographer.getInstance();
            this.f3931i = new h();
        } else {
            this.f3931i = null;
            this.f3932j = new Handler(Looper.myLooper());
        }
    }

    /* JADX INFO: renamed from: B */
    public static int m4523B(String str, int i10) {
        int length = str.length();
        int iCharAt = 0;
        while (i10 < length) {
            iCharAt = (iCharAt * 10) + (str.charAt(i10) - '0');
            i10++;
        }
        return iCharAt;
    }

    /* JADX INFO: renamed from: C */
    public static void m4524C() {
        while (true) {
            Reference<? extends AbstractC0901o> referencePoll = f3921y.poll();
            if (referencePoll == null) {
                return;
            }
            if (referencePoll instanceof C0902p) {
                ((C0902p) referencePoll).m4580e();
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public static boolean m4525F(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC0901o m4532i(Object obj, View view, int i10) {
        return C0892g.m4503c(m4533j(obj), view, i10);
    }

    /* JADX INFO: renamed from: j */
    public static InterfaceC0891f m4533j(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof InterfaceC0891f) {
            return (InterfaceC0891f) obj;
        }
        C16412h0.m82600a("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static void m4534m(AbstractC0901o abstractC0901o) {
        abstractC0901o.m4555l();
    }

    /* JADX INFO: renamed from: o */
    public static int m4535o(String str, int i10, i iVar, int i11) {
        CharSequence charSequenceSubSequence = str.subSequence(str.indexOf(47) + 1, str.length() - 2);
        String[] strArr = iVar.f3941a[i11];
        int length = strArr.length;
        while (i10 < length) {
            if (TextUtils.equals(charSequenceSubSequence, strArr[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: p */
    public static int m4536p(ViewGroup viewGroup, int i10) {
        String str = (String) viewGroup.getChildAt(i10).getTag();
        String strSubstring = str.substring(0, str.length() - 1);
        int length = strSubstring.length();
        int childCount = viewGroup.getChildCount();
        for (int i11 = i10 + 1; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            String str2 = childAt.getTag() instanceof String ? (String) childAt.getTag() : null;
            if (str2 != null && str2.startsWith(strSubstring)) {
                if (str2.length() == str.length() && str2.charAt(str2.length() - 1) == '0') {
                    break;
                }
                if (m4540x(str2, length)) {
                    i10 = i11;
                }
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: q */
    public static AbstractC0901o m4537q(View view) {
        if (view != null) {
            return (AbstractC0901o) view.getTag(R$id.dataBinding);
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public static int m4538r(View view, int i10) {
        return view.getContext().getColor(i10);
    }

    /* JADX INFO: renamed from: v */
    public static <T extends AbstractC0901o> T m4539v(LayoutInflater layoutInflater, int i10, ViewGroup viewGroup, boolean z10, Object obj) {
        return (T) C0892g.m4509i(layoutInflater, i10, viewGroup, z10, m4533j(obj));
    }

    /* JADX INFO: renamed from: x */
    public static boolean m4540x(String str, int i10) {
        int length = str.length();
        if (length == i10) {
            return false;
        }
        while (i10 < length) {
            if (!Character.isDigit(str.charAt(i10))) {
                return false;
            }
            i10++;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0048  */
    /* JADX WARN: Code duplicated, block: B:68:0x010b  */
    /* JADX INFO: renamed from: y */
    public static void m4541y(InterfaceC0891f interfaceC0891f, View view, Object[] objArr, i iVar, SparseIntArray sparseIntArray, boolean z10) {
        int i10;
        boolean z11;
        boolean z12;
        int i11;
        int i12;
        boolean z13;
        int iM4535o;
        int id2;
        int i13;
        int iM4523B;
        boolean z14;
        i iVar2 = iVar;
        SparseIntArray sparseIntArray2 = sparseIntArray;
        if (m4537q(view) != null) {
            return;
        }
        Object tag = view.getTag();
        String str = tag instanceof String ? (String) tag : null;
        boolean z15 = true;
        if (z10 && str != null && str.startsWith("layout")) {
            int iLastIndexOf = str.lastIndexOf(95);
            if (iLastIndexOf > 0) {
                int i14 = iLastIndexOf + 1;
                if (m4540x(str, i14)) {
                    iM4523B = m4523B(str, i14);
                    if (objArr[iM4523B] == null) {
                        objArr[iM4523B] = view;
                    }
                    if (iVar2 == null) {
                        iM4523B = -1;
                    }
                    z14 = true;
                } else {
                    iM4523B = -1;
                    z14 = false;
                }
            } else {
                iM4523B = -1;
                z14 = false;
            }
            boolean z16 = z14;
            i10 = iM4523B;
            z11 = z16;
        } else if (str == null || !str.startsWith("binding_")) {
            i10 = -1;
            z11 = false;
        } else {
            int iM4523B2 = m4523B(str, f3914r);
            if (objArr[iM4523B2] == null) {
                objArr[iM4523B2] = view;
            }
            if (iVar2 == null) {
                iM4523B2 = -1;
            }
            i10 = iM4523B2;
            z11 = true;
        }
        if (!z11 && (id2 = view.getId()) > 0 && sparseIntArray2 != null && (i13 = sparseIntArray2.get(id2, -1)) >= 0 && objArr[i13] == null) {
            objArr[i13] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            int i15 = 0;
            int i16 = 0;
            while (i15 < childCount) {
                View childAt = viewGroup.getChildAt(i15);
                if (i10 < 0 || !(childAt.getTag() instanceof String)) {
                    z12 = z15;
                    i11 = i15;
                    i12 = i16;
                    z13 = false;
                } else {
                    String str2 = (String) childAt.getTag();
                    if (!str2.endsWith("_0") || !str2.startsWith("layout") || str2.indexOf(47) <= 0 || (iM4535o = m4535o(str2, i16, iVar2, i10)) < 0) {
                        z12 = z15;
                        i11 = i15;
                        i12 = i16;
                        z13 = false;
                    } else {
                        int i17 = iM4535o + 1;
                        int i18 = iVar2.f3942b[i10][iM4535o];
                        int i19 = iVar2.f3943c[i10][iM4535o];
                        int iM4536p = m4536p(viewGroup, i15);
                        if (iM4536p == i15) {
                            objArr[i18] = C0892g.m4503c(interfaceC0891f, childAt, i19);
                            i11 = i15;
                            z13 = z15;
                            z12 = z13;
                            i12 = i17;
                        } else {
                            int i20 = iM4536p - i15;
                            int i21 = i20 + 1;
                            View[] viewArr = new View[i21];
                            z12 = z15;
                            int i22 = 0;
                            while (i22 < i21) {
                                int i23 = i15;
                                viewArr[i22] = viewGroup.getChildAt(i23 + i22);
                                i22++;
                                i15 = i23;
                            }
                            objArr[i18] = C0892g.m4504d(interfaceC0891f, viewArr, i19);
                            i11 = i15 + i20;
                            i12 = i17;
                            z13 = z12;
                        }
                    }
                }
                if (!z13) {
                    m4541y(interfaceC0891f, childAt, objArr, iVar2, sparseIntArray2, false);
                }
                i15 = i11 + 1;
                iVar2 = iVar;
                sparseIntArray2 = sparseIntArray;
                i16 = i12;
                z15 = z12;
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public static Object[] m4542z(InterfaceC0891f interfaceC0891f, View view, int i10, i iVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i10];
        m4541y(interfaceC0891f, view, objArr, iVar, sparseIntArray, true);
        return objArr;
    }

    /* JADX INFO: renamed from: A */
    public abstract boolean mo4543A(int i10, Object obj, int i11);

    /* JADX INFO: renamed from: D */
    public void m4544D(int i10, Object obj, InterfaceC0889d interfaceC0889d) {
        if (obj == null) {
            return;
        }
        C0902p c0902pMo4499a = this.f3926d[i10];
        if (c0902pMo4499a == null) {
            c0902pMo4499a = interfaceC0889d.mo4499a(this, i10, f3921y);
            this.f3926d[i10] = c0902pMo4499a;
            LifecycleOwner lifecycleOwner = this.f3935m;
            if (lifecycleOwner != null) {
                c0902pMo4499a.m4578c(lifecycleOwner);
            }
        }
        c0902pMo4499a.m4579d(obj);
    }

    /* JADX INFO: renamed from: E */
    public void m4545E() {
        AbstractC0901o abstractC0901o = this.f3934l;
        if (abstractC0901o != null) {
            abstractC0901o.m4545E();
            return;
        }
        LifecycleOwner lifecycleOwner = this.f3935m;
        if (lifecycleOwner == null || lifecycleOwner.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.STARTED)) {
            synchronized (this) {
                try {
                    if (this.f3924b) {
                        return;
                    }
                    this.f3924b = true;
                    if (f3915s) {
                        this.f3930h.postFrameCallback(this.f3931i);
                    } else {
                        this.f3932j.post(this.f3923a);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public void m4546G(AbstractC0901o abstractC0901o) {
        if (abstractC0901o != null) {
            abstractC0901o.f3934l = this;
        }
    }

    /* JADX INFO: renamed from: H */
    public void mo4547H(LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner instanceof Fragment) {
            Log.w("DataBinding", "Setting the fragment as the LifecycleOwner might cause memory leaks because views lives shorter than the Fragment. Consider using Fragment's view lifecycle");
        }
        LifecycleOwner lifecycleOwner2 = this.f3935m;
        if (lifecycleOwner2 == lifecycleOwner) {
            return;
        }
        if (lifecycleOwner2 != null) {
            lifecycleOwner2.getLifecycle().mo5296d(this.f3936n);
        }
        this.f3935m = lifecycleOwner;
        if (lifecycleOwner != null) {
            if (this.f3936n == null) {
                this.f3936n = new k(this, null);
            }
            lifecycleOwner.getLifecycle().mo5293a(this.f3936n);
        }
        for (C0902p c0902p : this.f3926d) {
            if (c0902p != null) {
                c0902p.m4578c(lifecycleOwner);
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public void m4548I(View view) {
        view.setTag(R$id.dataBinding, this);
    }

    /* JADX INFO: renamed from: J */
    public abstract boolean mo4549J(int i10, Object obj);

    /* JADX INFO: renamed from: K */
    public void m4550K() {
        for (C0902p c0902p : this.f3926d) {
            if (c0902p != null) {
                c0902p.m4580e();
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public boolean m4551L(int i10) {
        C0902p c0902p = this.f3926d[i10];
        if (c0902p != null) {
            return c0902p.m4580e();
        }
        return false;
    }

    /* JADX INFO: renamed from: M */
    public boolean m4552M(int i10, InterfaceC0893h interfaceC0893h) {
        return m4553N(i10, interfaceC0893h, f3916t);
    }

    /* JADX INFO: renamed from: N */
    public boolean m4553N(int i10, Object obj, InterfaceC0889d interfaceC0889d) {
        if (obj == null) {
            return m4551L(i10);
        }
        C0902p c0902p = this.f3926d[i10];
        if (c0902p == null) {
            m4544D(i10, obj, interfaceC0889d);
            return true;
        }
        if (c0902p.m4577b() == obj) {
            return false;
        }
        m4551L(i10);
        m4544D(i10, obj, interfaceC0889d);
        return true;
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo4554k();

    /* JADX INFO: renamed from: l */
    public final void m4555l() {
        if (this.f3929g) {
            m4545E();
            return;
        }
        if (mo4559u()) {
            this.f3929g = true;
            this.f3925c = false;
            C0888c<AbstractC0899m, AbstractC0901o, Void> c0888c = this.f3928f;
            if (c0888c != null) {
                c0888c.m4490d(this, 1, null);
                if (this.f3925c) {
                    this.f3928f.m4490d(this, 2, null);
                }
            }
            if (!this.f3925c) {
                mo4554k();
                C0888c<AbstractC0899m, AbstractC0901o, Void> c0888c2 = this.f3928f;
                if (c0888c2 != null) {
                    c0888c2.m4490d(this, 3, null);
                }
            }
            this.f3929g = false;
        }
    }

    /* JADX INFO: renamed from: n */
    public void m4556n() {
        AbstractC0901o abstractC0901o = this.f3934l;
        if (abstractC0901o == null) {
            m4555l();
        } else {
            abstractC0901o.m4556n();
        }
    }

    /* JADX INFO: renamed from: s */
    public View m4557s() {
        return this.f3927e;
    }

    /* JADX INFO: renamed from: t */
    public void m4558t(int i10, Object obj, int i11) {
        if (this.f3937o || this.f3938p || !mo4543A(i10, obj, i11)) {
            return;
        }
        m4545E();
    }

    /* JADX INFO: renamed from: u */
    public abstract boolean mo4559u();

    /* JADX INFO: renamed from: w */
    public abstract void mo4560w();

    /* JADX INFO: renamed from: androidx.databinding.o$k */
    public static class k implements InterfaceC1047p {

        /* JADX INFO: renamed from: a */
        public final WeakReference<AbstractC0901o> f3946a;

        public k(AbstractC0901o abstractC0901o) {
            this.f3946a = new WeakReference<>(abstractC0901o);
        }

        @InterfaceC1020c0(AbstractC1035j.a.ON_START)
        public void onStart() {
            AbstractC0901o abstractC0901o = this.f3946a.get();
            if (abstractC0901o != null) {
                abstractC0901o.m4556n();
            }
        }

        public /* synthetic */ k(AbstractC0901o abstractC0901o, a aVar) {
            this(abstractC0901o);
        }
    }

    public AbstractC0901o(Object obj, View view, int i10) {
        this(m4533j(obj), view, i10);
    }
}
