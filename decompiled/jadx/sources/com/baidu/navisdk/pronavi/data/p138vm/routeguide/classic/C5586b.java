package com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic;

import com.baidu.navisdk.p159ui.routeguide.model.C6940k;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.routeguide.classic.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5586b {

    /* JADX INFO: renamed from: b */
    private int f27136b;

    /* JADX INFO: renamed from: c */
    private int f27137c;

    /* JADX INFO: renamed from: d */
    private String f27138d;

    /* JADX INFO: renamed from: e */
    private String f27139e;

    /* JADX INFO: renamed from: f */
    private String f27140f;

    /* JADX INFO: renamed from: g */
    private String f27141g;

    /* JADX INFO: renamed from: h */
    private String f27142h;

    /* JADX INFO: renamed from: i */
    private String f27143i;

    /* JADX INFO: renamed from: j */
    private String f27144j;

    /* JADX INFO: renamed from: k */
    private String f27145k;

    /* JADX INFO: renamed from: l */
    private int f27146l;

    /* JADX INFO: renamed from: n */
    private boolean f27148n;

    /* JADX INFO: renamed from: o */
    private boolean f27149o;

    /* JADX INFO: renamed from: p */
    private String f27150p;

    /* JADX INFO: renamed from: q */
    private a f27151q;

    /* JADX INFO: renamed from: r */
    private boolean f27152r;

    /* JADX INFO: renamed from: s */
    private C6940k f27153s;

    /* JADX INFO: renamed from: a */
    private boolean f27135a = true;

    /* JADX INFO: renamed from: m */
    private String f27147m = "";

    static {
        new b(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m27214a(String str, String str2) {
        if (this.f27151q == null) {
            this.f27151q = new a();
        }
        a aVar = this.f27151q;
        if (aVar != null) {
            aVar.m27249a(str);
            aVar.m27251b(str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m27217b(int i10) {
        this.f27137c = i10;
    }

    /* JADX INFO: renamed from: c */
    public final void m27223c(boolean z10) {
        this.f27135a = z10;
    }

    /* JADX INFO: renamed from: d */
    public final String m27224d() {
        return this.f27139e;
    }

    /* JADX INFO: renamed from: e */
    public final void m27228e(String str) {
        this.f27141g = str;
    }

    /* JADX INFO: renamed from: f */
    public final String m27229f() {
        return this.f27141g;
    }

    /* JADX INFO: renamed from: g */
    public final void m27232g(String str) {
        this.f27144j = str;
    }

    /* JADX INFO: renamed from: h */
    public final void m27234h(String str) {
        str.getClass();
        this.f27147m = str;
    }

    /* JADX INFO: renamed from: i */
    public final String m27235i() {
        return this.f27144j;
    }

    /* JADX INFO: renamed from: j */
    public final int m27237j() {
        return this.f27136b;
    }

    /* JADX INFO: renamed from: k */
    public final String m27239k() {
        return this.f27147m;
    }

    /* JADX INFO: renamed from: l */
    public final String m27240l() {
        return this.f27150p;
    }

    /* JADX INFO: renamed from: m */
    public final String m27241m() {
        return this.f27140f;
    }

    /* JADX INFO: renamed from: n */
    public final int m27242n() {
        return this.f27137c;
    }

    /* JADX INFO: renamed from: o */
    public final int m27243o() {
        return this.f27146l;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m27244p() {
        return this.f27149o;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m27245q() {
        return this.f27152r;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m27246r() {
        return this.f27148n;
    }

    /* JADX INFO: renamed from: s */
    public void mo27247s() {
        this.f27135a = true;
        this.f27136b = 0;
        this.f27139e = null;
        this.f27137c = 0;
        this.f27145k = null;
        this.f27144j = null;
        this.f27138d = null;
        this.f27140f = null;
        this.f27141g = null;
        this.f27142h = null;
        this.f27149o = false;
        this.f27148n = false;
        this.f27147m = "";
        this.f27146l = 0;
        this.f27150p = null;
        this.f27143i = null;
        this.f27151q = null;
        this.f27152r = false;
        this.f27153s = null;
    }

    public String toString() {
        return "RGDefaultGuidePanelShowModel(isShowGuidePanel=" + this.f27135a + ", guidePanelStyle=" + this.f27136b + ", turnIconRes=" + this.f27137c + ", distance=" + this.f27138d + ", distanceUnit=" + this.f27139e + ", nextRoadName=" + this.f27140f + ", exitId=" + this.f27141g + ", exitDirectionName=" + this.f27142h + ", gotoContent=" + this.f27144j + ", directionContent=" + this.f27145k + ", turnKind=" + this.f27146l + ", indoorParkFloor='" + this.f27147m + "', isYawing=" + this.f27148n + ", isHighWayAlongMode=" + this.f27149o + ", loadingContent=" + this.f27150p + ')';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.routeguide.classic.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private String f27154a;

        /* JADX INFO: renamed from: b */
        private String f27155b;

        /* JADX INFO: renamed from: a */
        public final String m27248a() {
            return this.f27154a;
        }

        /* JADX INFO: renamed from: b */
        public final String m27250b() {
            return this.f27155b;
        }

        /* JADX INFO: renamed from: a */
        public final void m27249a(String str) {
            this.f27154a = str;
        }

        /* JADX INFO: renamed from: b */
        public final void m27251b(String str) {
            this.f27155b = str;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.routeguide.classic.b$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m27218b(String str) {
        this.f27138d = str;
    }

    /* JADX INFO: renamed from: c */
    public final String m27220c() {
        return this.f27138d;
    }

    /* JADX INFO: renamed from: d */
    public final void m27225d(String str) {
        this.f27142h = str;
    }

    /* JADX INFO: renamed from: e */
    public final String m27227e() {
        return this.f27142h;
    }

    /* JADX INFO: renamed from: f */
    public final void m27230f(String str) {
        this.f27143i = str;
    }

    /* JADX INFO: renamed from: g */
    public final C6940k m27231g() {
        return this.f27153s;
    }

    /* JADX INFO: renamed from: i */
    public final void m27236i(String str) {
        this.f27150p = str;
    }

    /* JADX INFO: renamed from: j */
    public final void m27238j(String str) {
        this.f27140f = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m27216b() {
        return this.f27145k;
    }

    /* JADX INFO: renamed from: c */
    public final void m27222c(String str) {
        this.f27139e = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m27226d(boolean z10) {
        this.f27148n = z10;
    }

    /* JADX INFO: renamed from: b */
    public final void m27219b(boolean z10) {
        this.f27152r = z10;
    }

    /* JADX INFO: renamed from: c */
    public final void m27221c(int i10) {
        this.f27146l = i10;
    }

    /* JADX INFO: renamed from: h */
    public final String m27233h() {
        return this.f27143i;
    }

    /* JADX INFO: renamed from: a */
    public final void m27213a(String str) {
        this.f27145k = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m27215a(boolean z10) {
        this.f27149o = z10;
    }

    /* JADX INFO: renamed from: a */
    public final a m27210a() {
        return this.f27151q;
    }

    /* JADX INFO: renamed from: a */
    public final void m27212a(C6940k c6940k) {
        this.f27153s = c6940k;
    }

    /* JADX INFO: renamed from: a */
    public final void m27211a(int i10) {
        this.f27136b = i10;
    }
}
