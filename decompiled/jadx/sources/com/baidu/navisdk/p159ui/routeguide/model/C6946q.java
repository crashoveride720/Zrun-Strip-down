package com.baidu.navisdk.p159ui.routeguide.model;

import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15518n0;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.q */
/* JADX INFO: loaded from: classes3.dex */
public final class C6946q {

    /* JADX INFO: renamed from: l */
    public static final a f33757l = new a(null);

    /* JADX INFO: renamed from: b */
    private int f33759b;

    /* JADX INFO: renamed from: c */
    private int f33760c;

    /* JADX INFO: renamed from: d */
    private int f33761d;

    /* JADX INFO: renamed from: e */
    private int f33762e;

    /* JADX INFO: renamed from: f */
    private boolean f33763f;

    /* JADX INFO: renamed from: g */
    private boolean f33764g;

    /* JADX INFO: renamed from: j */
    private int f33767j;

    /* JADX INFO: renamed from: k */
    private int f33768k;

    /* JADX INFO: renamed from: a */
    private RGLineItem[] f33758a = new RGLineItem[16];

    /* JADX INFO: renamed from: h */
    private ArrayList<Integer> f33765h = new ArrayList<>();

    /* JADX INFO: renamed from: i */
    private ArrayList<Integer> f33766i = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public final void m36742a(RGLineItem[] rGLineItemArr) {
        if (rGLineItemArr != null) {
            int length = rGLineItemArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                this.f33758a[i10] = rGLineItemArr[i10];
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m36747b(RGLineItem[] rGLineItemArr) {
        rGLineItemArr.getClass();
        this.f33758a = rGLineItemArr;
    }

    /* JADX INFO: renamed from: c */
    public final void m36749c(int i10) {
        this.f33761d = i10;
    }

    /* JADX INFO: renamed from: d */
    public final void m36751d(int i10) {
        this.f33759b = i10;
    }

    /* JADX INFO: renamed from: e */
    public final RGLineItem[] m36753e() {
        return this.f33758a;
    }

    /* JADX INFO: renamed from: f */
    public final int m36754f() {
        return this.f33759b;
    }

    /* JADX INFO: renamed from: g */
    public final int m36756g() {
        return this.f33767j;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m36758h() {
        return this.f33763f;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m36759i() {
        return this.f33764g;
    }

    public String toString() {
        C15518n0 c15518n0 = C15518n0.f83341a;
        return String.format("[%d,%d,%d,%b,%d]", Arrays.copyOf(new Object[]{Integer.valueOf(this.f33759b), Integer.valueOf(this.f33760c), Integer.valueOf(this.f33761d), Boolean.valueOf(this.f33763f), Integer.valueOf(this.f33767j)}, 5));
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.q$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C6946q m36760a(RGLaneInfoModel rGLaneInfoModel) {
            if (rGLaneInfoModel == null) {
                return null;
            }
            C6946q c6946q = new C6946q();
            c6946q.m36751d(rGLaneInfoModel.mLineNumber);
            c6946q.m36755f(rGLaneInfoModel.mStartDist);
            c6946q.m36752e(rGLaneInfoModel.mRemainDist);
            c6946q.m36740a(rGLaneInfoModel.getDriveHabbit());
            c6946q.m36745b(rGLaneInfoModel.mAceUpdate);
            c6946q.m36757g(rGLaneInfoModel.needDisplay);
            c6946q.m36741a(rGLaneInfoModel.isLaneShow);
            c6946q.m36749c(rGLaneInfoModel.mID);
            c6946q.m36739a(rGLaneInfoModel.f33507mX);
            c6946q.m36744b(rGLaneInfoModel.f33508mY);
            c6946q.m36746b(rGLaneInfoModel.isShow);
            ArrayList<Integer> arrayList = rGLaneInfoModel.mImageIdList;
            if (arrayList != null) {
                c6946q.m36750d().addAll(arrayList);
            }
            RGLineItem[] rGLineItemArr = rGLaneInfoModel.mLaneLineList;
            if (rGLineItemArr != null) {
                int length = rGLineItemArr.length;
                for (int i10 = 0; i10 < length; i10++) {
                    c6946q.m36753e()[i10] = rGLineItemArr[i10];
                }
            }
            return c6946q;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m36748c() {
        return this.f33768k;
    }

    /* JADX INFO: renamed from: d */
    public final ArrayList<Integer> m36750d() {
        return this.f33765h;
    }

    /* JADX INFO: renamed from: e */
    public final void m36752e(int i10) {
    }

    /* JADX INFO: renamed from: f */
    public final void m36755f(int i10) {
        this.f33760c = i10;
    }

    /* JADX INFO: renamed from: g */
    public final void m36757g(int i10) {
        this.f33767j = i10;
    }

    /* JADX INFO: renamed from: b */
    public final void m36744b(double d10) {
    }

    /* JADX INFO: renamed from: b */
    public final void m36746b(boolean z10) {
        this.f33764g = z10;
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList<Integer> m36743b() {
        return this.f33766i;
    }

    /* JADX INFO: renamed from: b */
    public final void m36745b(int i10) {
        this.f33768k = i10;
    }

    /* JADX INFO: renamed from: a */
    public final int m36738a() {
        return this.f33762e;
    }

    /* JADX INFO: renamed from: a */
    public final void m36740a(int i10) {
        this.f33762e = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m36741a(boolean z10) {
        this.f33763f = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m36739a(double d10) {
    }
}
