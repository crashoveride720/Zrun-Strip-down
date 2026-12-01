package com.baidu.navisdk.p159ui.bubble;

import android.text.TextUtils;
import android.view.View;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.bubble.b */
/* JADX INFO: loaded from: classes3.dex */
public class C6650b {

    /* JADX INFO: renamed from: a */
    private int f31428a;

    /* JADX INFO: renamed from: b */
    private int f31429b;

    /* JADX INFO: renamed from: d */
    private View f31431d;

    /* JADX INFO: renamed from: e */
    private CharSequence f31432e;

    /* JADX INFO: renamed from: g */
    private InterfaceC6653e f31434g;

    /* JADX INFO: renamed from: c */
    private int f31430c = -1;

    /* JADX INFO: renamed from: f */
    private int f31433f = 5000;

    /* JADX INFO: renamed from: h */
    private a f31435h = new a(this);

    /* JADX INFO: renamed from: i */
    private int f31436i = 1;

    /* JADX INFO: renamed from: k */
    private String m33444k() {
        if (!LogUtil.LOGGABLE) {
            return null;
        }
        switch (this.f31430c) {
            case 0:
                return "TOP";
            case 1:
                return "LEFT";
            case 2:
                return "DOWN";
            case 3:
                return "RIGHT";
            case 4:
                return "TOP_LEFT";
            case 5:
                return "TOP_RIGHT";
            case 6:
                return "DOWN_LEFT";
            case 7:
                return "DOWN_RIGHT";
            default:
                return "INVALID";
        }
    }

    /* JADX INFO: renamed from: a */
    public View m33445a() {
        return this.f31431d;
    }

    /* JADX INFO: renamed from: b */
    public void m33452b(int i10) {
        this.f31430c = i10;
    }

    /* JADX INFO: renamed from: c */
    public void m33454c(int i10) {
        this.f31429b = i10;
    }

    /* JADX INFO: renamed from: d */
    public void m33456d(int i10) {
        this.f31428a = i10;
    }

    /* JADX INFO: renamed from: e */
    public a m33457e() {
        return this.f31435h;
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC6653e m33458f() {
        return this.f31434g;
    }

    /* JADX INFO: renamed from: g */
    public int m33459g() {
        return this.f31436i;
    }

    /* JADX INFO: renamed from: h */
    public int m33460h() {
        return this.f31429b;
    }

    /* JADX INFO: renamed from: i */
    public int m33461i() {
        return this.f31428a;
    }

    /* JADX INFO: renamed from: j */
    public boolean m33462j() {
        return (this.f31430c == -1 || TextUtils.isEmpty(this.f31432e) || this.f31431d == null) ? false : true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Bubble{mType=");
        sb2.append(this.f31428a);
        sb2.append(", mPriority=");
        sb2.append(this.f31429b);
        sb2.append(", mDirection=");
        sb2.append(TextUtils.isEmpty(m33444k()) ? Integer.valueOf(this.f31430c) : m33444k());
        sb2.append(", mContent='");
        sb2.append((Object) this.f31432e);
        sb2.append(", mAnchorView=");
        sb2.append(this.f31431d);
        sb2.append(", mListener=");
        sb2.append(this.f31434g);
        sb2.append(", mExtraParams=");
        sb2.append(this.f31435h);
        sb2.append('}');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.bubble.b$a */
    public class a {

        /* JADX INFO: renamed from: a */
        private int f31437a;

        /* JADX INFO: renamed from: b */
        private int f31438b;

        /* JADX INFO: renamed from: c */
        private int f31439c = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: d */
        private int f31440d = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: e */
        private int[] f31441e;

        public a(C6650b c6650b) {
        }

        /* JADX INFO: renamed from: a */
        public void m33463a(int i10) {
            this.f31439c = i10;
        }

        /* JADX INFO: renamed from: b */
        public int m33466b() {
            return this.f31438b;
        }

        /* JADX INFO: renamed from: c */
        public int m33468c() {
            return this.f31439c;
        }

        /* JADX INFO: renamed from: d */
        public int m33469d() {
            return this.f31440d;
        }

        /* JADX INFO: renamed from: e */
        public int m33470e() {
            return this.f31437a;
        }

        public String toString() {
            return "ExtraParams{mWidth=" + this.f31437a + ", mHeight=" + this.f31438b + ", mHorizontalOffset=" + this.f31439c + ", mVerticalOffset=" + this.f31440d + '}';
        }

        /* JADX INFO: renamed from: a */
        public int[] m33465a() {
            return this.f31441e;
        }

        /* JADX INFO: renamed from: b */
        public void m33467b(int i10) {
            this.f31440d = i10;
        }

        /* JADX INFO: renamed from: a */
        public void m33464a(int[] iArr) {
            this.f31441e = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33447a(View view) {
        this.f31431d = view;
    }

    /* JADX INFO: renamed from: b */
    public int m33451b() {
        return this.f31433f;
    }

    /* JADX INFO: renamed from: c */
    public CharSequence m33453c() {
        return this.f31432e;
    }

    /* JADX INFO: renamed from: d */
    public int m33455d() {
        return this.f31430c;
    }

    /* JADX INFO: renamed from: a */
    public void m33450a(CharSequence charSequence) {
        this.f31432e = charSequence;
    }

    /* JADX INFO: renamed from: a */
    public void m33446a(int i10) {
        this.f31433f = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m33449a(InterfaceC6653e interfaceC6653e) {
        this.f31434g = interfaceC6653e;
    }

    /* JADX INFO: renamed from: a */
    public void m33448a(a aVar) {
        this.f31435h = aVar;
    }
}
