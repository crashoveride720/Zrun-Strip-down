package p416jg;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: jg.r */
/* JADX INFO: loaded from: classes4.dex */
public final class C14895r {

    /* JADX INFO: renamed from: a */
    public final AbstractC14881d f81067a;

    /* JADX INFO: renamed from: b */
    public final boolean f81068b;

    /* JADX INFO: renamed from: c */
    public final c f81069c;

    /* JADX INFO: renamed from: d */
    public final int f81070d;

    /* JADX INFO: renamed from: jg.r$a */
    public class a implements c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC14881d f81071a;

        /* JADX INFO: renamed from: jg.r$a$a, reason: collision with other inner class name */
        public class C21724a extends b {
            public C21724a(C14895r c14895r, CharSequence charSequence) {
                super(c14895r, charSequence);
            }

            @Override // p416jg.C14895r.b
            /* JADX INFO: renamed from: e */
            public int mo77315e(int i10) {
                return i10 + 1;
            }

            @Override // p416jg.C14895r.b
            /* JADX INFO: renamed from: f */
            public int mo77316f(int i10) {
                return a.this.f81071a.mo77258c(this.f81073c, i10);
            }
        }

        public a(AbstractC14881d abstractC14881d) {
            this.f81071a = abstractC14881d;
        }

        @Override // p416jg.C14895r.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b mo77313a(C14895r c14895r, CharSequence charSequence) {
            return new C21724a(c14895r, charSequence);
        }
    }

    /* JADX INFO: renamed from: jg.r$b */
    public static abstract class b extends AbstractC14879b<String> {

        /* JADX INFO: renamed from: c */
        public final CharSequence f81073c;

        /* JADX INFO: renamed from: d */
        public final AbstractC14881d f81074d;

        /* JADX INFO: renamed from: e */
        public final boolean f81075e;

        /* JADX INFO: renamed from: f */
        public int f81076f = 0;

        /* JADX INFO: renamed from: g */
        public int f81077g;

        public b(C14895r c14895r, CharSequence charSequence) {
            this.f81074d = c14895r.f81067a;
            this.f81075e = c14895r.f81068b;
            this.f81077g = c14895r.f81070d;
            this.f81073c = charSequence;
        }

        @Override // p416jg.AbstractC14879b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public String mo77243a() {
            int i10 = this.f81076f;
            while (true) {
                int i11 = this.f81076f;
                if (i11 == -1) {
                    return m77244b();
                }
                int iMo77316f = mo77316f(i11);
                if (iMo77316f == -1) {
                    iMo77316f = this.f81073c.length();
                    this.f81076f = -1;
                } else {
                    this.f81076f = mo77315e(iMo77316f);
                }
                int i12 = this.f81076f;
                if (i12 == i10) {
                    int i13 = i12 + 1;
                    this.f81076f = i13;
                    if (i13 > this.f81073c.length()) {
                        this.f81076f = -1;
                    }
                } else {
                    while (i10 < iMo77316f && this.f81074d.mo77259e(this.f81073c.charAt(i10))) {
                        i10++;
                    }
                    while (iMo77316f > i10 && this.f81074d.mo77259e(this.f81073c.charAt(iMo77316f - 1))) {
                        iMo77316f--;
                    }
                    if (!this.f81075e || i10 != iMo77316f) {
                        int i14 = this.f81077g;
                        if (i14 == 1) {
                            iMo77316f = this.f81073c.length();
                            this.f81076f = -1;
                            while (iMo77316f > i10 && this.f81074d.mo77259e(this.f81073c.charAt(iMo77316f - 1))) {
                                iMo77316f--;
                            }
                        } else {
                            this.f81077g = i14 - 1;
                        }
                        return this.f81073c.subSequence(i10, iMo77316f).toString();
                    }
                    i10 = this.f81076f;
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public abstract int mo77315e(int i10);

        /* JADX INFO: renamed from: f */
        public abstract int mo77316f(int i10);
    }

    /* JADX INFO: renamed from: jg.r$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        Iterator<String> mo77313a(C14895r c14895r, CharSequence charSequence);
    }

    public C14895r(c cVar) {
        this(cVar, false, AbstractC14881d.m77255f(), Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: d */
    public static C14895r m77309d(char c10) {
        return m77310e(AbstractC14881d.m77254d(c10));
    }

    /* JADX INFO: renamed from: e */
    public static C14895r m77310e(AbstractC14881d abstractC14881d) {
        C14892o.m77294l(abstractC14881d);
        return new C14895r(new a(abstractC14881d));
    }

    /* JADX INFO: renamed from: f */
    public List<String> m77311f(CharSequence charSequence) {
        C14892o.m77294l(charSequence);
        Iterator<String> itM77312g = m77312g(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itM77312g.hasNext()) {
            arrayList.add(itM77312g.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: g */
    public final Iterator<String> m77312g(CharSequence charSequence) {
        return this.f81069c.mo77313a(this, charSequence);
    }

    public C14895r(c cVar, boolean z10, AbstractC14881d abstractC14881d, int i10) {
        this.f81069c = cVar;
        this.f81068b = z10;
        this.f81067a = abstractC14881d;
        this.f81070d = i10;
    }
}
