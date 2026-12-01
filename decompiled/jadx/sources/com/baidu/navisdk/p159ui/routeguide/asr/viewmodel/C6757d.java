package com.baidu.navisdk.p159ui.routeguide.asr.viewmodel;

import android.view.View;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.viewmodel.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C6757d {

    /* JADX INFO: renamed from: a */
    private final b f31991a;

    /* JADX INFO: renamed from: b */
    private String f31992b;

    /* JADX INFO: renamed from: c */
    private String f31993c;

    /* JADX INFO: renamed from: d */
    private int f31994d;

    /* JADX INFO: renamed from: e */
    private View f31995e;

    /* JADX INFO: renamed from: f */
    private boolean f31996f;

    /* JADX INFO: renamed from: g */
    private a f31997g;

    /* JADX INFO: renamed from: h */
    private boolean f31998h;

    /* JADX INFO: renamed from: i */
    private boolean f31999i;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.viewmodel.d$a */
    public enum a {
        NORMAL,
        REJECT
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.viewmodel.d$b */
    public enum b {
        TWO_LINE_RECOMMEND,
        NORMAL_TEXT,
        MINI_TEXT,
        PLAY_WITH_VIEW,
        EMPTY,
        REJECT_SPECIAL
    }

    public /* synthetic */ C6757d(b bVar, String str, String str2, int i10, View view, boolean z10, a aVar, boolean z11, boolean z12, int i11, C15509j c15509j) {
        this(bVar, (i11 & 2) != 0 ? "" : str, (i11 & 4) != 0 ? "" : str2, (i11 & 8) != 0 ? C7080b.m37796b(C4662R.color.xd_text_black) : i10, (i11 & 16) != 0 ? null : view, (i11 & 32) != 0 ? false : z10, (i11 & 64) != 0 ? a.NORMAL : aVar, (i11 & 128) != 0 ? false : z11, (i11 & 256) != 0 ? false : z12);
    }

    /* JADX INFO: renamed from: a */
    public final void m34025a(String str) {
        str.getClass();
        this.f31993c = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m34028b(String str) {
        str.getClass();
        this.f31992b = str;
    }

    /* JADX INFO: renamed from: c */
    public final String m34030c() {
        return this.f31992b;
    }

    /* JADX INFO: renamed from: d */
    public final int m34032d() {
        return this.f31994d;
    }

    /* JADX INFO: renamed from: e */
    public final b m34033e() {
        return this.f31991a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6757d)) {
            return false;
        }
        C6757d c6757d = (C6757d) obj;
        return this.f31991a == c6757d.f31991a && C15526s.m79938b(this.f31992b, c6757d.f31992b) && C15526s.m79938b(this.f31993c, c6757d.f31993c) && this.f31994d == c6757d.f31994d && C15526s.m79938b(this.f31995e, c6757d.f31995e) && this.f31996f == c6757d.f31996f && this.f31997g == c6757d.f31997g && this.f31998h == c6757d.f31998h && this.f31999i == c6757d.f31999i;
    }

    /* JADX INFO: renamed from: f */
    public final View m34034f() {
        return this.f31995e;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m34035g() {
        return this.f31998h;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m34036h() {
        return this.f31996f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    /* JADX WARN: Type inference failed for: r0v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14, types: [int] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = ((((((this.f31991a.hashCode() * 31) + this.f31992b.hashCode()) * 31) + this.f31993c.hashCode()) * 31) + Integer.hashCode(this.f31994d)) * 31;
        View view = this.f31995e;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        boolean z10 = this.f31996f;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int iHashCode3 = (((iHashCode2 + r10) * 31) + this.f31997g.hashCode()) * 31;
        boolean z11 = this.f31998h;
        ?? r11 = z11;
        if (z11) {
            r11 = 1;
        }
        int i10 = (iHashCode3 + r11) * 31;
        boolean z12 = this.f31999i;
        return i10 + (z12 ? 1 : z12);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m34037i() {
        return this.f31999i;
    }

    public String toString() {
        return "BNVoiceViewModel(type=" + this.f31991a + ", text=" + this.f31992b + ", hintText=" + this.f31993c + ", textColor=" + this.f31994d + ", view=" + this.f31995e + ", isShowIcon=" + this.f31996f + ", iconType=" + this.f31997g + ", isNeedTextLeft=" + this.f31998h + ", isTextBold=" + this.f31999i + ')';
    }

    /* JADX INFO: renamed from: c */
    public final void m34031c(boolean z10) {
        this.f31999i = z10;
    }

    /* JADX INFO: renamed from: a */
    public final String m34021a() {
        return this.f31993c;
    }

    /* JADX INFO: renamed from: b */
    public final a m34027b() {
        return this.f31997g;
    }

    /* JADX INFO: renamed from: a */
    public final void m34022a(int i10) {
        this.f31994d = i10;
    }

    /* JADX INFO: renamed from: b */
    public final void m34029b(boolean z10) {
        this.f31996f = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m34023a(View view) {
        this.f31995e = view;
    }

    /* JADX INFO: renamed from: a */
    public final void m34024a(a aVar) {
        aVar.getClass();
        this.f31997g = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m34026a(boolean z10) {
        this.f31998h = z10;
    }

    public C6757d(b bVar, String str, String str2, int i10, View view, boolean z10, a aVar, boolean z11, boolean z12) {
        bVar.getClass();
        str.getClass();
        str2.getClass();
        aVar.getClass();
        this.f31991a = bVar;
        this.f31992b = str;
        this.f31993c = str2;
        this.f31994d = i10;
        this.f31995e = view;
        this.f31996f = z10;
        this.f31997g = aVar;
        this.f31998h = z11;
        this.f31999i = z12;
    }
}
