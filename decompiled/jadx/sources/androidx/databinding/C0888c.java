package androidx.databinding;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: androidx.databinding.c */
/* JADX INFO: loaded from: classes.dex */
public class C0888c<C, T, A> implements Cloneable {

    /* JADX INFO: renamed from: a */
    public List<C> f3903a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public long f3904b = 0;

    /* JADX INFO: renamed from: c */
    public long[] f3905c;

    /* JADX INFO: renamed from: d */
    public int f3906d;

    /* JADX INFO: renamed from: e */
    public final a<C, T, A> f3907e;

    /* JADX INFO: renamed from: androidx.databinding.c$a */
    public static abstract class a<C, T, A> {
        /* JADX INFO: renamed from: a */
        public abstract void mo4498a(C c10, T t10, int i10, A a10);
    }

    public C0888c(a<C, T, A> aVar) {
        this.f3907e = aVar;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m4487a(C c10) {
        try {
            if (c10 == null) {
                throw new IllegalArgumentException("callback cannot be null");
            }
            int iLastIndexOf = this.f3903a.lastIndexOf(c10);
            if (iLastIndexOf < 0 || m4489c(iLastIndexOf)) {
                this.f3903a.add(c10);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public synchronized C0888c<C, T, A> clone() {
        C0888c<C, T, A> c0888c;
        CloneNotSupportedException e10;
        try {
            c0888c = (C0888c) super.clone();
            try {
                c0888c.f3904b = 0L;
                c0888c.f3905c = null;
                c0888c.f3906d = 0;
                c0888c.f3903a = new ArrayList();
                int size = this.f3903a.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (!m4489c(i10)) {
                        c0888c.f3903a.add(this.f3903a.get(i10));
                    }
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
            }
        } catch (CloneNotSupportedException e12) {
            c0888c = null;
            e10 = e12;
        }
        return c0888c;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4489c(int i10) {
        int i11;
        if (i10 < 64) {
            return ((1 << i10) & this.f3904b) != 0;
        }
        long[] jArr = this.f3905c;
        if (jArr != null && (i11 = (i10 / 64) - 1) < jArr.length) {
            return ((1 << (i10 % 64)) & jArr[i11]) != 0;
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m4490d(T t10, int i10, A a10) {
        try {
            this.f3906d++;
            m4493h(t10, i10, a10);
            int i11 = this.f3906d - 1;
            this.f3906d = i11;
            if (i11 == 0) {
                long[] jArr = this.f3905c;
                if (jArr != null) {
                    for (int length = jArr.length - 1; length >= 0; length--) {
                        long j10 = this.f3905c[length];
                        if (j10 != 0) {
                            m4496k((length + 1) * 64, j10);
                            this.f3905c[length] = 0;
                        }
                    }
                }
                long j11 = this.f3904b;
                if (j11 != 0) {
                    m4496k(0, j11);
                    this.f3904b = 0L;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: f */
    public final void m4491f(T t10, int i10, A a10, int i11, int i12, long j10) {
        long j11 = 1;
        while (i11 < i12) {
            if ((j10 & j11) == 0) {
                this.f3907e.mo4498a(this.f3903a.get(i11), t10, i10, a10);
            }
            j11 <<= 1;
            i11++;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m4492g(T t10, int i10, A a10) {
        m4491f(t10, i10, a10, 0, Math.min(64, this.f3903a.size()), this.f3904b);
    }

    /* JADX INFO: renamed from: h */
    public final void m4493h(T t10, int i10, A a10) {
        int size = this.f3903a.size();
        long[] jArr = this.f3905c;
        int length = jArr == null ? -1 : jArr.length - 1;
        m4494i(t10, i10, a10, length);
        m4491f(t10, i10, a10, (length + 2) * 64, size, 0L);
    }

    /* JADX INFO: renamed from: i */
    public final void m4494i(T t10, int i10, A a10, int i11) {
        if (i11 < 0) {
            m4492g(t10, i10, a10);
            return;
        }
        long j10 = this.f3905c[i11];
        int i12 = (i11 + 1) * 64;
        int iMin = Math.min(this.f3903a.size(), i12 + 64);
        m4494i(t10, i10, a10, i11 - 1);
        m4491f(t10, i10, a10, i12, iMin, j10);
    }

    /* JADX INFO: renamed from: j */
    public synchronized void m4495j(C c10) {
        try {
            int i10 = this.f3906d;
            List<C> list = this.f3903a;
            if (i10 == 0) {
                list.remove(c10);
            } else {
                int iLastIndexOf = list.lastIndexOf(c10);
                if (iLastIndexOf >= 0) {
                    m4497l(iLastIndexOf);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m4496k(int i10, long j10) {
        long j11 = Long.MIN_VALUE;
        for (int i11 = i10 + 63; i11 >= i10; i11--) {
            if ((j10 & j11) != 0) {
                this.f3903a.remove(i11);
            }
            j11 >>>= 1;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m4497l(int i10) {
        if (i10 < 64) {
            this.f3904b = (1 << i10) | this.f3904b;
            return;
        }
        int i11 = (i10 / 64) - 1;
        long[] jArr = this.f3905c;
        if (jArr == null) {
            this.f3905c = new long[this.f3903a.size() / 64];
        } else if (jArr.length <= i11) {
            long[] jArr2 = new long[this.f3903a.size() / 64];
            long[] jArr3 = this.f3905c;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.f3905c = jArr2;
        }
        long j10 = 1 << (i10 % 64);
        long[] jArr4 = this.f3905c;
        jArr4[i11] = j10 | jArr4[i11];
    }
}
