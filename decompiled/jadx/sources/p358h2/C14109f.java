package p358h2;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.emoji2.text.C0918c;
import p630t1.C18595i;

/* JADX INFO: renamed from: h2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C14109f {

    /* JADX INFO: renamed from: a */
    public final b f77911a;

    /* JADX INFO: renamed from: h2.f$a */
    public static class a extends b {

        /* JADX INFO: renamed from: a */
        public final TextView f77912a;

        /* JADX INFO: renamed from: b */
        public final C14107d f77913b;

        /* JADX INFO: renamed from: c */
        public boolean f77914c = true;

        public a(TextView textView) {
            this.f77912a = textView;
            this.f77913b = new C14107d(textView);
        }

        @Override // p358h2.C14109f.b
        /* JADX INFO: renamed from: a */
        public InputFilter[] mo74311a(InputFilter[] inputFilterArr) {
            return !this.f77914c ? m74317g(inputFilterArr) : m74315e(inputFilterArr);
        }

        @Override // p358h2.C14109f.b
        /* JADX INFO: renamed from: b */
        public boolean mo74312b() {
            return this.f77914c;
        }

        @Override // p358h2.C14109f.b
        /* JADX INFO: renamed from: c */
        public void mo74313c(boolean z10) {
            if (z10) {
                m74321k();
            }
        }

        @Override // p358h2.C14109f.b
        /* JADX INFO: renamed from: d */
        public void mo74314d(boolean z10) {
            this.f77914c = z10;
            m74321k();
            m74320j();
        }

        /* JADX INFO: renamed from: e */
        public final InputFilter[] m74315e(InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f77913b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f77913b;
            return inputFilterArr2;
        }

        /* JADX INFO: renamed from: f */
        public final SparseArray<InputFilter> m74316f(InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArray = new SparseArray<>(1);
            for (int i10 = 0; i10 < inputFilterArr.length; i10++) {
                InputFilter inputFilter = inputFilterArr[i10];
                if (inputFilter instanceof C14107d) {
                    sparseArray.put(i10, inputFilter);
                }
            }
            return sparseArray;
        }

        /* JADX INFO: renamed from: g */
        public final InputFilter[] m74317g(InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArrayM74316f = m74316f(inputFilterArr);
            if (sparseArrayM74316f.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArrayM74316f.size()];
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                if (sparseArrayM74316f.indexOfKey(i11) < 0) {
                    inputFilterArr2[i10] = inputFilterArr[i11];
                    i10++;
                }
            }
            return inputFilterArr2;
        }

        /* JADX INFO: renamed from: h */
        public void m74318h(boolean z10) {
            this.f77914c = z10;
        }

        /* JADX INFO: renamed from: i */
        public final TransformationMethod m74319i(TransformationMethod transformationMethod) {
            return transformationMethod instanceof C14111h ? ((C14111h) transformationMethod).m74329a() : transformationMethod;
        }

        /* JADX INFO: renamed from: j */
        public final void m74320j() {
            this.f77912a.setFilters(mo74311a(this.f77912a.getFilters()));
        }

        /* JADX INFO: renamed from: k */
        public void m74321k() {
            this.f77912a.setTransformationMethod(m74323m(this.f77912a.getTransformationMethod()));
        }

        /* JADX INFO: renamed from: l */
        public final TransformationMethod m74322l(TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof C14111h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new C14111h(transformationMethod);
        }

        /* JADX INFO: renamed from: m */
        public TransformationMethod m74323m(TransformationMethod transformationMethod) {
            return this.f77914c ? m74322l(transformationMethod) : m74319i(transformationMethod);
        }
    }

    /* JADX INFO: renamed from: h2.f$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public InputFilter[] mo74311a(InputFilter[] inputFilterArr) {
            throw null;
        }

        /* JADX INFO: renamed from: b */
        public boolean mo74312b() {
            throw null;
        }

        /* JADX INFO: renamed from: c */
        public void mo74313c(boolean z10) {
            throw null;
        }

        /* JADX INFO: renamed from: d */
        public void mo74314d(boolean z10) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: h2.f$c */
    public static class c extends b {

        /* JADX INFO: renamed from: a */
        public final a f77915a;

        public c(TextView textView) {
            this.f77915a = new a(textView);
        }

        @Override // p358h2.C14109f.b
        /* JADX INFO: renamed from: a */
        public InputFilter[] mo74311a(InputFilter[] inputFilterArr) {
            return m74324e() ? inputFilterArr : this.f77915a.mo74311a(inputFilterArr);
        }

        @Override // p358h2.C14109f.b
        /* JADX INFO: renamed from: b */
        public boolean mo74312b() {
            return this.f77915a.mo74312b();
        }

        @Override // p358h2.C14109f.b
        /* JADX INFO: renamed from: c */
        public void mo74313c(boolean z10) {
            if (m74324e()) {
                return;
            }
            this.f77915a.mo74313c(z10);
        }

        @Override // p358h2.C14109f.b
        /* JADX INFO: renamed from: d */
        public void mo74314d(boolean z10) {
            boolean zM74324e = m74324e();
            a aVar = this.f77915a;
            if (zM74324e) {
                aVar.m74318h(z10);
            } else {
                aVar.mo74314d(z10);
            }
        }

        /* JADX INFO: renamed from: e */
        public final boolean m74324e() {
            return !C0918c.m4677i();
        }
    }

    public C14109f(TextView textView, boolean z10) {
        C18595i.m90008h(textView, "textView cannot be null");
        if (z10) {
            this.f77911a = new a(textView);
        } else {
            this.f77911a = new c(textView);
        }
    }

    /* JADX INFO: renamed from: a */
    public InputFilter[] m74307a(InputFilter[] inputFilterArr) {
        return this.f77911a.mo74311a(inputFilterArr);
    }

    /* JADX INFO: renamed from: b */
    public boolean m74308b() {
        return this.f77911a.mo74312b();
    }

    /* JADX INFO: renamed from: c */
    public void m74309c(boolean z10) {
        this.f77911a.mo74313c(z10);
    }

    /* JADX INFO: renamed from: d */
    public void m74310d(boolean z10) {
        this.f77911a.mo74314d(z10);
    }
}
