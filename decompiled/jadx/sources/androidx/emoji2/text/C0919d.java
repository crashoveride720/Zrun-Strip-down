package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import java.util.Arrays;
import java.util.Set;
import p320f2.AbstractC13491f;
import p320f2.C13494i;
import p320f2.C13495j;
import p320f2.C13497l;

/* JADX INFO: renamed from: androidx.emoji2.text.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0919d {

    /* JADX INFO: renamed from: a */
    public final C0918c.j f4051a;

    /* JADX INFO: renamed from: b */
    public final C0921f f4052b;

    /* JADX INFO: renamed from: c */
    public C0918c.e f4053c;

    /* JADX INFO: renamed from: d */
    public final boolean f4054d;

    /* JADX INFO: renamed from: e */
    public final int[] f4055e;

    /* JADX INFO: renamed from: androidx.emoji2.text.d$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static int m4711a(CharSequence charSequence, int i10, int i11) {
            int length = charSequence.length();
            if (i10 < 0 || length < i10 || i11 < 0) {
                return -1;
            }
            while (true) {
                boolean z10 = false;
                while (i11 != 0) {
                    i10--;
                    if (i10 < 0) {
                        return z10 ? -1 : 0;
                    }
                    char cCharAt = charSequence.charAt(i10);
                    if (z10) {
                        if (!Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        i11--;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i11--;
                    } else {
                        if (Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        z10 = true;
                    }
                }
                return i10;
            }
        }

        /* JADX INFO: renamed from: b */
        public static int m4712b(CharSequence charSequence, int i10, int i11) {
            int length = charSequence.length();
            if (i10 < 0 || length < i10 || i11 < 0) {
                return -1;
            }
            while (true) {
                boolean z10 = false;
                while (i11 != 0) {
                    if (i10 >= length) {
                        if (z10) {
                            return -1;
                        }
                        return length;
                    }
                    char cCharAt = charSequence.charAt(i10);
                    if (z10) {
                        if (!Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i11--;
                        i10++;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i11--;
                        i10++;
                    } else {
                        if (Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i10++;
                        z10 = true;
                    }
                }
                return i10;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.d$b */
    public static class b implements c<C13497l> {

        /* JADX INFO: renamed from: a */
        public C13497l f4056a;

        /* JADX INFO: renamed from: b */
        public final C0918c.j f4057b;

        public b(C13497l c13497l, C0918c.j jVar) {
            this.f4056a = c13497l;
            this.f4057b = jVar;
        }

        @Override // androidx.emoji2.text.C0919d.c
        /* JADX INFO: renamed from: a */
        public boolean mo4713a(CharSequence charSequence, int i10, int i11, C13495j c13495j) {
            if (c13495j.m72220k()) {
                return true;
            }
            if (this.f4056a == null) {
                this.f4056a = new C13497l(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            this.f4056a.setSpan(this.f4057b.mo4699a(c13495j), i10, i11, 33);
            return true;
        }

        @Override // androidx.emoji2.text.C0919d.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C13497l getResult() {
            return this.f4056a;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.d$c */
    public interface c<T> {
        /* JADX INFO: renamed from: a */
        boolean mo4713a(CharSequence charSequence, int i10, int i11, C13495j c13495j);

        T getResult();
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.d$d */
    public static class d implements c<d> {

        /* JADX INFO: renamed from: a */
        public final String f4058a;

        public d(String str) {
            this.f4058a = str;
        }

        @Override // androidx.emoji2.text.C0919d.c
        /* JADX INFO: renamed from: a */
        public boolean mo4713a(CharSequence charSequence, int i10, int i11, C13495j c13495j) {
            if (!TextUtils.equals(charSequence.subSequence(i10, i11), this.f4058a)) {
                return true;
            }
            c13495j.m72221l(true);
            return false;
        }

        @Override // androidx.emoji2.text.C0919d.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d getResult() {
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.d$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public int f4059a = 1;

        /* JADX INFO: renamed from: b */
        public final C0921f.a f4060b;

        /* JADX INFO: renamed from: c */
        public C0921f.a f4061c;

        /* JADX INFO: renamed from: d */
        public C0921f.a f4062d;

        /* JADX INFO: renamed from: e */
        public int f4063e;

        /* JADX INFO: renamed from: f */
        public int f4064f;

        /* JADX INFO: renamed from: g */
        public final boolean f4065g;

        /* JADX INFO: renamed from: h */
        public final int[] f4066h;

        public e(C0921f.a aVar, boolean z10, int[] iArr) {
            this.f4060b = aVar;
            this.f4061c = aVar;
            this.f4065g = z10;
            this.f4066h = iArr;
        }

        /* JADX INFO: renamed from: d */
        public static boolean m4716d(int i10) {
            return i10 == 65039;
        }

        /* JADX INFO: renamed from: f */
        public static boolean m4717f(int i10) {
            return i10 == 65038;
        }

        /* JADX INFO: renamed from: a */
        public int m4718a(int i10) {
            C0921f.a aVarM4741a = this.f4061c.m4741a(i10);
            int iM4722g = 2;
            if (this.f4059a != 2) {
                if (aVarM4741a == null) {
                    iM4722g = m4722g();
                } else {
                    this.f4059a = 2;
                    this.f4061c = aVarM4741a;
                    this.f4064f = 1;
                }
            } else if (aVarM4741a != null) {
                this.f4061c = aVarM4741a;
                this.f4064f++;
            } else if (m4717f(i10)) {
                iM4722g = m4722g();
            } else if (!m4716d(i10)) {
                if (this.f4061c.m4742b() != null) {
                    iM4722g = 3;
                    if (this.f4064f != 1 || m4723h()) {
                        this.f4062d = this.f4061c;
                        m4722g();
                    } else {
                        iM4722g = m4722g();
                    }
                } else {
                    iM4722g = m4722g();
                }
            }
            this.f4063e = i10;
            return iM4722g;
        }

        /* JADX INFO: renamed from: b */
        public C13495j m4719b() {
            return this.f4061c.m4742b();
        }

        /* JADX INFO: renamed from: c */
        public C13495j m4720c() {
            return this.f4062d.m4742b();
        }

        /* JADX INFO: renamed from: e */
        public boolean m4721e() {
            if (this.f4059a != 2 || this.f4061c.m4742b() == null) {
                return false;
            }
            return this.f4064f > 1 || m4723h();
        }

        /* JADX INFO: renamed from: g */
        public final int m4722g() {
            this.f4059a = 1;
            this.f4061c = this.f4060b;
            this.f4064f = 0;
            return 1;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m4723h() {
            if (this.f4061c.m4742b().m72219j() || m4716d(this.f4063e)) {
                return true;
            }
            if (this.f4065g) {
                if (this.f4066h == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.f4066h, this.f4061c.m4742b().m72211b(0)) < 0) {
                    return true;
                }
            }
            return false;
        }
    }

    public C0919d(C0921f c0921f, C0918c.j jVar, C0918c.e eVar, boolean z10, int[] iArr, Set<int[]> set) {
        this.f4051a = jVar;
        this.f4052b = c0921f;
        this.f4053c = eVar;
        this.f4054d = z10;
        this.f4055e = iArr;
        m4708g(set);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4702a(Editable editable, KeyEvent keyEvent, boolean z10) {
        AbstractC13491f[] abstractC13491fArr;
        if (m4706f(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!m4705e(selectionStart, selectionEnd) && (abstractC13491fArr = (AbstractC13491f[]) editable.getSpans(selectionStart, selectionEnd, AbstractC13491f.class)) != null && abstractC13491fArr.length > 0) {
            for (AbstractC13491f abstractC13491f : abstractC13491fArr) {
                int spanStart = editable.getSpanStart(abstractC13491f);
                int spanEnd = editable.getSpanEnd(abstractC13491f);
                if ((z10 && spanStart == selectionStart) || ((!z10 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4703b(InputConnection inputConnection, Editable editable, int i10, int i11, boolean z10) {
        int iMax;
        int iMin;
        if (editable != null && inputConnection != null && i10 >= 0 && i11 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (m4705e(selectionStart, selectionEnd)) {
                return false;
            }
            if (z10) {
                iMax = a.m4711a(editable, selectionStart, Math.max(i10, 0));
                iMin = a.m4712b(editable, selectionEnd, Math.max(i11, 0));
                if (iMax == -1 || iMin == -1) {
                    return false;
                }
            } else {
                iMax = Math.max(selectionStart - i10, 0);
                iMin = Math.min(selectionEnd + i11, editable.length());
            }
            AbstractC13491f[] abstractC13491fArr = (AbstractC13491f[]) editable.getSpans(iMax, iMin, AbstractC13491f.class);
            if (abstractC13491fArr != null && abstractC13491fArr.length > 0) {
                for (AbstractC13491f abstractC13491f : abstractC13491fArr) {
                    int spanStart = editable.getSpanStart(abstractC13491f);
                    int spanEnd = editable.getSpanEnd(abstractC13491f);
                    iMax = Math.min(spanStart, iMax);
                    iMin = Math.max(spanEnd, iMin);
                }
                int iMax2 = Math.max(iMax, 0);
                int iMin2 = Math.min(iMin, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(iMax2, iMin2);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m4704c(Editable editable, int i10, KeyEvent keyEvent) {
        boolean zM4702a;
        if (i10 != 67) {
            zM4702a = i10 != 112 ? false : m4702a(editable, keyEvent, true);
        } else {
            zM4702a = m4702a(editable, keyEvent, false);
        }
        if (!zM4702a) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m4705e(int i10, int i11) {
        return i10 == -1 || i11 == -1 || i10 != i11;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m4706f(KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    /* JADX INFO: renamed from: d */
    public final boolean m4707d(CharSequence charSequence, int i10, int i11, C13495j c13495j) {
        if (c13495j.m72213d() == 0) {
            c13495j.m72222m(this.f4053c.mo4670a(charSequence, i10, i11, c13495j.m72217h()));
        }
        return c13495j.m72213d() == 2;
    }

    /* JADX INFO: renamed from: g */
    public final void m4708g(Set<int[]> set) {
        if (set.isEmpty()) {
            return;
        }
        for (int[] iArr : set) {
            String str = new String(iArr, 0, iArr.length);
            m4710i(str, 0, str.length(), 1, true, new d(str));
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004b A[Catch: all -> 0x002a, TryCatch #2 {all -> 0x002a, blocks: (B:7:0x000e, B:10:0x0013, B:12:0x0017, B:14:0x0024, B:22:0x003c, B:24:0x0044, B:26:0x0047, B:28:0x004b, B:30:0x0057, B:31:0x005a, B:41:0x0078), top: B:70:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0057 A[Catch: all -> 0x002a, TryCatch #2 {all -> 0x002a, blocks: (B:7:0x000e, B:10:0x0013, B:12:0x0017, B:14:0x0024, B:22:0x003c, B:24:0x0044, B:26:0x0047, B:28:0x004b, B:30:0x0057, B:31:0x005a, B:41:0x0078), top: B:70:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:37:0x006f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:73:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: h */
    public CharSequence m4709h(CharSequence charSequence, int i10, int i11, int i12, boolean z10) throws Throwable {
        C13497l c13497l;
        CharSequence charSequence2;
        Throwable th2;
        int i13;
        int i14;
        C13494i c13494i;
        AbstractC13491f[] abstractC13491fArr;
        int i15;
        int spanStart;
        boolean z11 = charSequence instanceof C13494i;
        if (z11) {
            ((C13494i) charSequence).m72199a();
        }
        if (z11) {
            c13497l = new C13497l((Spannable) charSequence);
            if (c13497l != null) {
                for (AbstractC13491f abstractC13491f : abstractC13491fArr) {
                    spanStart = c13497l.getSpanStart(abstractC13491f);
                    int spanEnd = c13497l.getSpanEnd(abstractC13491f);
                    if (spanStart != i11) {
                        c13497l.removeSpan(abstractC13491f);
                    }
                    i10 = Math.min(spanStart, i10);
                    i11 = Math.max(spanEnd, i11);
                }
            }
            i13 = i10;
            i14 = i11;
            if (i13 == i14) {
                charSequence2 = charSequence;
                if (!z11) {
                    return charSequence2;
                }
                c13494i = (C13494i) charSequence2;
                c13494i.m72201d();
            } else {
                charSequence2 = charSequence;
                if (!z11) {
                    return charSequence2;
                }
                c13494i = (C13494i) charSequence2;
                c13494i.m72201d();
            }
            return charSequence2;
        }
        try {
            if (charSequence instanceof Spannable) {
                try {
                    c13497l = new C13497l((Spannable) charSequence);
                } catch (Throwable th3) {
                    th = th3;
                    charSequence2 = charSequence;
                    th2 = th;
                    if (!z11) {
                        throw th2;
                    }
                    ((C13494i) charSequence2).m72201d();
                    throw th2;
                }
            } else {
                c13497l = (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i10 + (-1), i11 + 1, AbstractC13491f.class) > i11) ? null : new C13497l(charSequence);
            }
            if (c13497l != null && (abstractC13491fArr = (AbstractC13491f[]) c13497l.getSpans(i10, i11, AbstractC13491f.class)) != null && abstractC13491fArr.length > 0) {
                while (i15 < r5) {
                    spanStart = c13497l.getSpanStart(abstractC13491f);
                    int spanEnd2 = c13497l.getSpanEnd(abstractC13491f);
                    if (spanStart != i11) {
                        c13497l.removeSpan(abstractC13491f);
                    }
                    i10 = Math.min(spanStart, i10);
                    i11 = Math.max(spanEnd2, i11);
                }
            }
            i13 = i10;
            i14 = i11;
            if (i13 == i14 && i13 < charSequence.length()) {
                if (i12 != Integer.MAX_VALUE && c13497l != null) {
                    i12 -= ((AbstractC13491f[]) c13497l.getSpans(0, c13497l.length(), AbstractC13491f.class)).length;
                }
                charSequence2 = charSequence;
                try {
                    C13497l c13497l2 = (C13497l) m4710i(charSequence2, i13, i14, i12, z10, new b(c13497l, this.f4051a));
                    if (c13497l2 == null) {
                        if (z11) {
                            c13494i = (C13494i) charSequence2;
                        }
                        return charSequence2;
                    }
                    Spannable spannableM72228b = c13497l2.m72228b();
                    if (z11) {
                        ((C13494i) charSequence2).m72201d();
                    }
                    return spannableM72228b;
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    if (!z11) {
                        throw th2;
                    }
                    ((C13494i) charSequence2).m72201d();
                    throw th2;
                }
            }
            charSequence2 = charSequence;
            if (!z11) {
                return charSequence2;
            }
            c13494i = (C13494i) charSequence2;
            c13494i.m72201d();
            return charSequence2;
        } catch (Throwable th5) {
            th2 = th5;
            charSequence2 = charSequence;
        }
        if (!z11) {
            throw th2;
        }
        ((C13494i) charSequence2).m72201d();
        throw th2;
    }

    /* JADX INFO: renamed from: i */
    public final <T> T m4710i(CharSequence charSequence, int i10, int i11, int i12, boolean z10, c<T> cVar) {
        int iCharCount;
        e eVar = new e(this.f4052b.m4738f(), this.f4054d, this.f4055e);
        int i13 = 0;
        boolean zMo4713a = true;
        int iCodePointAt = Character.codePointAt(charSequence, i10);
        loop0: while (true) {
            iCharCount = i10;
            while (true) {
                if (i10 >= i11 || i13 >= i12 || !zMo4713a) {
                    break loop0;
                }
                int iM4718a = eVar.m4718a(iCodePointAt);
                if (iM4718a == 1) {
                    iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                    if (iCharCount < i11) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                    i10 = iCharCount;
                } else if (iM4718a == 2) {
                    i10 += Character.charCount(iCodePointAt);
                    if (i10 < i11) {
                        iCodePointAt = Character.codePointAt(charSequence, i10);
                    }
                } else if (iM4718a != 3) {
                }
            }
            if (z10 || !m4707d(charSequence, iCharCount, i10, eVar.m4720c())) {
                zMo4713a = cVar.mo4713a(charSequence, iCharCount, i10, eVar.m4720c());
                i13++;
            }
        }
        if (eVar.m4721e() && i13 < i12 && zMo4713a && (z10 || !m4707d(charSequence, iCharCount, i10, eVar.m4719b()))) {
            cVar.mo4713a(charSequence, iCharCount, i10, eVar.m4719b());
        }
        return cVar.getResult();
    }
}
