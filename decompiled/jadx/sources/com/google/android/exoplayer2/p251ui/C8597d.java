package com.google.android.exoplayer2.p251ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.google.android.exoplayer2.p251ui.C8597d;
import com.zijun.baidu.location.BaiduLocationProvider;
import com.zijun.voicelib.llm.LlmConfig;
import id.C14609w;
import id.C14612z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import kg.AbstractC15357e0;
import kg.AbstractC15407z;
import p414jd.C14848e0;
import p414jd.C14849f;
import p414jd.InterfaceC14858j0;
import p426k1.C15182h;
import p456ld.C15678a;
import p456ld.C15687e0;
import p456ld.C15703m0;
import p603rc.C18077o0;
import p640tb.AbstractC18809l3;
import p640tb.C18807l1;
import p640tb.C18832q1;
import p640tb.C18834q3;
import p640tb.InterfaceC18838r2;

/* JADX INFO: renamed from: com.google.android.exoplayer2.ui.d */
/* JADX INFO: loaded from: classes3.dex */
public class C8597d extends FrameLayout {

    /* JADX INFO: renamed from: v0 */
    public static final float[] f42051v0;

    /* JADX INFO: renamed from: A */
    public final Drawable f42052A;

    /* JADX INFO: renamed from: B */
    public final Drawable f42053B;

    /* JADX INFO: renamed from: C */
    public final float f42054C;

    /* JADX INFO: renamed from: D */
    public final float f42055D;

    /* JADX INFO: renamed from: E */
    public final String f42056E;

    /* JADX INFO: renamed from: F */
    public final String f42057F;

    /* JADX INFO: renamed from: G */
    public final Drawable f42058G;

    /* JADX INFO: renamed from: H */
    public final Drawable f42059H;

    /* JADX INFO: renamed from: I */
    public final String f42060I;

    /* JADX INFO: renamed from: J */
    public final String f42061J;

    /* JADX INFO: renamed from: K */
    public final Drawable f42062K;

    /* JADX INFO: renamed from: L */
    public final Drawable f42063L;

    /* JADX INFO: renamed from: M */
    public final String f42064M;

    /* JADX INFO: renamed from: N */
    public final String f42065N;

    /* JADX INFO: renamed from: O */
    public InterfaceC18838r2 f42066O;

    /* JADX INFO: renamed from: P */
    public boolean f42067P;

    /* JADX INFO: renamed from: Q */
    public boolean f42068Q;

    /* JADX INFO: renamed from: R */
    public boolean f42069R;

    /* JADX INFO: renamed from: S */
    public boolean f42070S;

    /* JADX INFO: renamed from: T */
    public int f42071T;

    /* JADX INFO: renamed from: U */
    public int f42072U;

    /* JADX INFO: renamed from: V */
    public int f42073V;

    /* JADX INFO: renamed from: W */
    public long[] f42074W;

    /* JADX INFO: renamed from: a */
    public final c f42075a;

    /* JADX INFO: renamed from: a0 */
    public boolean[] f42076a0;

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList<m> f42077b;

    /* JADX INFO: renamed from: b0 */
    public long[] f42078b0;

    /* JADX INFO: renamed from: c */
    public final View f42079c;

    /* JADX INFO: renamed from: c0 */
    public boolean[] f42080c0;

    /* JADX INFO: renamed from: d */
    public final View f42081d;

    /* JADX INFO: renamed from: d0 */
    public long f42082d0;

    /* JADX INFO: renamed from: e */
    public final View f42083e;

    /* JADX INFO: renamed from: e0 */
    public C14848e0 f42084e0;

    /* JADX INFO: renamed from: f */
    public final View f42085f;

    /* JADX INFO: renamed from: f0 */
    public Resources f42086f0;

    /* JADX INFO: renamed from: g */
    public final View f42087g;

    /* JADX INFO: renamed from: g0 */
    public RecyclerView f42088g0;

    /* JADX INFO: renamed from: h */
    public final TextView f42089h;

    /* JADX INFO: renamed from: h0 */
    public h f42090h0;

    /* JADX INFO: renamed from: i */
    public final TextView f42091i;

    /* JADX INFO: renamed from: i0 */
    public e f42092i0;

    /* JADX INFO: renamed from: j */
    public final ImageView f42093j;

    /* JADX INFO: renamed from: j0 */
    public PopupWindow f42094j0;

    /* JADX INFO: renamed from: k */
    public final ImageView f42095k;

    /* JADX INFO: renamed from: k0 */
    public boolean f42096k0;

    /* JADX INFO: renamed from: l */
    public final View f42097l;

    /* JADX INFO: renamed from: l0 */
    public int f42098l0;

    /* JADX INFO: renamed from: m */
    public final TextView f42099m;

    /* JADX INFO: renamed from: m0 */
    public j f42100m0;

    /* JADX INFO: renamed from: n */
    public final TextView f42101n;

    /* JADX INFO: renamed from: n0 */
    public b f42102n0;

    /* JADX INFO: renamed from: o */
    public final InterfaceC8598e f42103o;

    /* JADX INFO: renamed from: o0 */
    public InterfaceC14858j0 f42104o0;

    /* JADX INFO: renamed from: p */
    public final StringBuilder f42105p;

    /* JADX INFO: renamed from: p0 */
    public ImageView f42106p0;

    /* JADX INFO: renamed from: q */
    public final Formatter f42107q;

    /* JADX INFO: renamed from: q0 */
    public ImageView f42108q0;

    /* JADX INFO: renamed from: r */
    public final AbstractC18809l3.b f42109r;

    /* JADX INFO: renamed from: r0 */
    public ImageView f42110r0;

    /* JADX INFO: renamed from: s */
    public final AbstractC18809l3.d f42111s;

    /* JADX INFO: renamed from: s0 */
    public View f42112s0;

    /* JADX INFO: renamed from: t */
    public final Runnable f42113t;

    /* JADX INFO: renamed from: t0 */
    public View f42114t0;

    /* JADX INFO: renamed from: u */
    public final Drawable f42115u;

    /* JADX INFO: renamed from: u0 */
    public View f42116u0;

    /* JADX INFO: renamed from: v */
    public final Drawable f42117v;

    /* JADX INFO: renamed from: w */
    public final Drawable f42118w;

    /* JADX INFO: renamed from: x */
    public final String f42119x;

    /* JADX INFO: renamed from: y */
    public final String f42120y;

    /* JADX INFO: renamed from: z */
    public final String f42121z;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.d$b */
    public final class b extends l {
        public b() {
            super();
        }

        /* JADX INFO: renamed from: k */
        public static /* synthetic */ void m45502k(b bVar, View view) {
            if (C8597d.this.f42066O == null) {
                return;
            }
            C14612z c14612zMo91522E = C8597d.this.f42066O.mo91522E();
            C14609w c14609wM76086a = c14612zMo91522E.f80012x.m76084b().m76087b(1).m76086a();
            HashSet hashSet = new HashSet(c14612zMo91522E.f80013y);
            hashSet.remove(1);
            ((InterfaceC18838r2) C15703m0.m80634j(C8597d.this.f42066O)).mo91555x(c14612zMo91522E.mo76000c().mo76023G(c14609wM76086a).mo76021D(hashSet).mo76050z());
            C8597d.this.f42090h0.m45521d(1, C8597d.this.getResources().getString(R$string.exo_track_selection_auto));
            C8597d.this.f42094j0.dismiss();
        }

        @Override // com.google.android.exoplayer2.p251ui.C8597d.l
        /* JADX INFO: renamed from: h */
        public void mo45503h(i iVar) {
            iVar.f42136G.setText(R$string.exo_track_selection_auto);
            iVar.f42137H.setVisibility(m45505l(((InterfaceC18838r2) C15678a.m80393e(C8597d.this.f42066O)).mo91522E().f80012x) ? 4 : 0);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: jd.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C8597d.b.m45502k(this.f80988a, view);
                }
            });
        }

        @Override // com.google.android.exoplayer2.p251ui.C8597d.l
        /* JADX INFO: renamed from: j */
        public void mo45504j(String str) {
            C8597d.this.f42090h0.m45521d(1, str);
        }

        /* JADX INFO: renamed from: l */
        public final boolean m45505l(C14609w c14609w) {
            for (int i10 = 0; i10 < this.f42142q.size(); i10++) {
                if (c14609w.m76085c(this.f42142q.get(i10).f42139a.m91506b()) != null) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: m */
        public void m45506m(List<k> list) {
            this.f42142q = list;
            C14612z c14612zMo91522E = ((InterfaceC18838r2) C15678a.m80393e(C8597d.this.f42066O)).mo91522E();
            if (list.isEmpty()) {
                C8597d.this.f42090h0.m45521d(1, C8597d.this.getResources().getString(R$string.exo_track_selection_none));
                return;
            }
            if (!m45505l(c14612zMo91522E.f80012x)) {
                C8597d.this.f42090h0.m45521d(1, C8597d.this.getResources().getString(R$string.exo_track_selection_auto));
                return;
            }
            for (int i10 = 0; i10 < list.size(); i10++) {
                k kVar = list.get(i10);
                if (kVar.m45525a()) {
                    C8597d.this.f42090h0.m45521d(1, kVar.f42141c);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.d$c */
    public final class c implements InterfaceC18838r2.d, InterfaceC8598e.a, View.OnClickListener, PopupWindow.OnDismissListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            InterfaceC18838r2 interfaceC18838r2 = C8597d.this.f42066O;
            if (interfaceC18838r2 == null) {
                return;
            }
            C8597d.this.f42084e0.m77140S();
            if (C8597d.this.f42081d == view) {
                interfaceC18838r2.mo91058F();
                return;
            }
            if (C8597d.this.f42079c == view) {
                interfaceC18838r2.mo91075z();
                return;
            }
            if (C8597d.this.f42085f == view) {
                if (interfaceC18838r2.getPlaybackState() != 4) {
                    interfaceC18838r2.mo91059U();
                    return;
                }
                return;
            }
            if (C8597d.this.f42087g == view) {
                interfaceC18838r2.mo91060V();
                return;
            }
            View view2 = C8597d.this.f42083e;
            C8597d c8597d = C8597d.this;
            if (view2 == view) {
                c8597d.m45477X(interfaceC18838r2);
                return;
            }
            if (c8597d.f42093j == view) {
                interfaceC18838r2.mo91533R(C15687e0.m80492a(interfaceC18838r2.mo91553u(), C8597d.this.f42073V));
                return;
            }
            if (C8597d.this.f42095k == view) {
                interfaceC18838r2.mo91526K(!interfaceC18838r2.mo91554v());
                return;
            }
            View view3 = C8597d.this.f42112s0;
            C8597d c8597d2 = C8597d.this;
            if (view3 == view) {
                c8597d2.f42084e0.m77139R();
                C8597d c8597d3 = C8597d.this;
                c8597d3.m45478Y(c8597d3.f42090h0);
                return;
            }
            View view4 = c8597d2.f42114t0;
            C8597d c8597d4 = C8597d.this;
            if (view4 == view) {
                c8597d4.f42084e0.m77139R();
                C8597d c8597d5 = C8597d.this;
                c8597d5.m45478Y(c8597d5.f42092i0);
                return;
            }
            View view5 = c8597d4.f42116u0;
            C8597d c8597d6 = C8597d.this;
            if (view5 == view) {
                c8597d6.f42084e0.m77139R();
                C8597d c8597d7 = C8597d.this;
                c8597d7.m45478Y(c8597d7.f42102n0);
            } else if (c8597d6.f42106p0 == view) {
                C8597d.this.f42084e0.m77139R();
                C8597d c8597d8 = C8597d.this;
                c8597d8.m45478Y(c8597d8.f42100m0);
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (C8597d.this.f42096k0) {
                C8597d.this.f42084e0.m77140S();
            }
        }

        @Override // p640tb.InterfaceC18838r2.d
        public void onEvents(InterfaceC18838r2 interfaceC18838r2, InterfaceC18838r2.c cVar) {
            if (cVar.m91568b(4, 5)) {
                C8597d.this.m45499x0();
            }
            if (cVar.m91568b(4, 5, 7)) {
                C8597d.this.m45501z0();
            }
            if (cVar.m91567a(8)) {
                C8597d.this.m45467A0();
            }
            if (cVar.m91567a(9)) {
                C8597d.this.m45470D0();
            }
            if (cVar.m91568b(8, 9, 11, 0, 16, 17, 13)) {
                C8597d.this.m45498w0();
            }
            if (cVar.m91568b(11, 0)) {
                C8597d.this.m45471E0();
            }
            if (cVar.m91567a(12)) {
                C8597d.this.m45500y0();
            }
            if (cVar.m91567a(2)) {
                C8597d.this.m45472F0();
            }
        }

        @Override // com.google.android.exoplayer2.p251ui.InterfaceC8598e.a
        /* JADX INFO: renamed from: p */
        public void mo45507p(InterfaceC8598e interfaceC8598e, long j10) {
            if (C8597d.this.f42101n != null) {
                C8597d.this.f42101n.setText(C15703m0.m80619b0(C8597d.this.f42105p, C8597d.this.f42107q, j10));
            }
        }

        @Override // com.google.android.exoplayer2.p251ui.InterfaceC8598e.a
        /* JADX INFO: renamed from: q */
        public void mo45508q(InterfaceC8598e interfaceC8598e, long j10, boolean z10) {
            C8597d.this.f42070S = false;
            if (!z10 && C8597d.this.f42066O != null) {
                C8597d c8597d = C8597d.this;
                c8597d.m45492p0(c8597d.f42066O, j10);
            }
            C8597d.this.f42084e0.m77140S();
        }

        @Override // com.google.android.exoplayer2.p251ui.InterfaceC8598e.a
        /* JADX INFO: renamed from: r */
        public void mo45509r(InterfaceC8598e interfaceC8598e, long j10) {
            C8597d.this.f42070S = true;
            if (C8597d.this.f42101n != null) {
                C8597d.this.f42101n.setText(C15703m0.m80619b0(C8597d.this.f42105p, C8597d.this.f42107q, j10));
            }
            C8597d.this.f42084e0.m77139R();
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.d$d */
    public interface d {
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.d$e */
    public final class e extends RecyclerView.AbstractC1126h<i> {

        /* JADX INFO: renamed from: q */
        public final String[] f42124q;

        /* JADX INFO: renamed from: r */
        public final float[] f42125r;

        /* JADX INFO: renamed from: s */
        public int f42126s;

        public e(String[] strArr, float[] fArr) {
            this.f42124q = strArr;
            this.f42125r = fArr;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m45510b(e eVar, int i10, View view) {
            if (i10 != eVar.f42126s) {
                C8597d.this.setPlaybackSpeed(eVar.f42125r[i10]);
            }
            C8597d.this.f42094j0.dismiss();
        }

        /* JADX INFO: renamed from: f */
        public String m45511f() {
            return this.f42124q[this.f42126s];
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(i iVar, final int i10) {
            String[] strArr = this.f42124q;
            if (i10 < strArr.length) {
                iVar.f42136G.setText(strArr[i10]);
            }
            iVar.f42137H.setVisibility(i10 == this.f42126s ? 0 : 4);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: jd.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C8597d.e.m45510b(this.f80989a, i10, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        public int getItemCount() {
            return this.f42124q.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public i onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return new i(LayoutInflater.from(C8597d.this.getContext()).inflate(R$layout.exo_styled_sub_settings_list_item, viewGroup, false));
        }

        /* JADX INFO: renamed from: i */
        public void m45514i(float f10) {
            int i10 = 0;
            float f11 = Float.MAX_VALUE;
            int i11 = 0;
            while (true) {
                float[] fArr = this.f42125r;
                if (i10 >= fArr.length) {
                    this.f42126s = i11;
                    return;
                }
                float fAbs = Math.abs(f10 - fArr[i10]);
                if (fAbs < f11) {
                    i11 = i10;
                    f11 = fAbs;
                }
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.d$f */
    public interface f {
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.d$g */
    public final class g extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: G */
        public final TextView f42128G;

        /* JADX INFO: renamed from: H */
        public final TextView f42129H;

        /* JADX INFO: renamed from: I */
        public final ImageView f42130I;

        public g(View view) {
            super(view);
            if (C15703m0.f83822a < 26) {
                view.setFocusable(true);
            }
            this.f42128G = (TextView) view.findViewById(R$id.exo_main_text);
            this.f42129H = (TextView) view.findViewById(R$id.exo_sub_text);
            this.f42130I = (ImageView) view.findViewById(R$id.exo_icon);
            view.setOnClickListener(new View.OnClickListener() { // from class: jd.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C8597d.g gVar = this.f80991a;
                    C8597d.this.m45488l0(gVar.getAdapterPosition());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.d$h */
    public class h extends RecyclerView.AbstractC1126h<g> {

        /* JADX INFO: renamed from: q */
        public final String[] f42132q;

        /* JADX INFO: renamed from: r */
        public final String[] f42133r;

        /* JADX INFO: renamed from: s */
        public final Drawable[] f42134s;

        public h(String[] strArr, Drawable[] drawableArr) {
            this.f42132q = strArr;
            this.f42133r = new String[strArr.length];
            this.f42134s = drawableArr;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(g gVar, int i10) {
            gVar.f42128G.setText(this.f42132q[i10]);
            if (this.f42133r[i10] == null) {
                gVar.f42129H.setVisibility(8);
            } else {
                gVar.f42129H.setText(this.f42133r[i10]);
            }
            if (this.f42134s[i10] == null) {
                gVar.f42130I.setVisibility(8);
            } else {
                gVar.f42130I.setImageDrawable(this.f42134s[i10]);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public g onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return C8597d.this.new g(LayoutInflater.from(C8597d.this.getContext()).inflate(R$layout.exo_styled_settings_list_item, viewGroup, false));
        }

        /* JADX INFO: renamed from: d */
        public void m45521d(int i10, String str) {
            this.f42133r[i10] = str;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        public int getItemCount() {
            return this.f42132q.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        public long getItemId(int i10) {
            return i10;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.d$i */
    public static class i extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: G */
        public final TextView f42136G;

        /* JADX INFO: renamed from: H */
        public final View f42137H;

        public i(View view) {
            super(view);
            if (C15703m0.f83822a < 26) {
                view.setFocusable(true);
            }
            this.f42136G = (TextView) view.findViewById(R$id.exo_text);
            this.f42137H = view.findViewById(R$id.exo_check);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.d$j */
    public final class j extends l {
        public j() {
            super();
        }

        /* JADX INFO: renamed from: k */
        public static /* synthetic */ void m45522k(j jVar, View view) {
            if (C8597d.this.f42066O != null) {
                C14612z c14612zMo91522E = C8597d.this.f42066O.mo91522E();
                C8597d.this.f42066O.mo91555x(c14612zMo91522E.mo76000c().mo76021D(new AbstractC15357e0.a().m79457k(c14612zMo91522E.f80013y).mo79454a(3).m79459m()).mo76050z());
                C8597d.this.f42094j0.dismiss();
            }
        }

        @Override // com.google.android.exoplayer2.p251ui.C8597d.l, androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(i iVar, int i10) {
            super.onBindViewHolder(iVar, i10);
            if (i10 > 0) {
                iVar.f42137H.setVisibility(this.f42142q.get(i10 + (-1)).m45525a() ? 0 : 4);
            }
        }

        @Override // com.google.android.exoplayer2.p251ui.C8597d.l
        /* JADX INFO: renamed from: h */
        public void mo45503h(i iVar) {
            boolean z10;
            iVar.f42136G.setText(R$string.exo_track_selection_none);
            int i10 = 0;
            while (true) {
                if (i10 >= this.f42142q.size()) {
                    z10 = true;
                    break;
                } else {
                    if (this.f42142q.get(i10).m45525a()) {
                        z10 = false;
                        break;
                    }
                    i10++;
                }
            }
            iVar.f42137H.setVisibility(z10 ? 0 : 4);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: jd.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C8597d.j.m45522k(this.f80992a, view);
                }
            });
        }

        @Override // com.google.android.exoplayer2.p251ui.C8597d.l
        /* JADX INFO: renamed from: j */
        public void mo45504j(String str) {
        }

        /* JADX INFO: renamed from: l */
        public void m45524l(List<k> list) {
            boolean z10 = false;
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (list.get(i10).m45525a()) {
                    z10 = true;
                    break;
                }
            }
            if (C8597d.this.f42106p0 != null) {
                ImageView imageView = C8597d.this.f42106p0;
                C8597d c8597d = C8597d.this;
                imageView.setImageDrawable(z10 ? c8597d.f42058G : c8597d.f42059H);
                ImageView imageView2 = C8597d.this.f42106p0;
                C8597d c8597d2 = C8597d.this;
                imageView2.setContentDescription(z10 ? c8597d2.f42060I : c8597d2.f42061J);
            }
            this.f42142q = list;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.d$k */
    public static final class k {

        /* JADX INFO: renamed from: a */
        public final C18834q3.a f42139a;

        /* JADX INFO: renamed from: b */
        public final int f42140b;

        /* JADX INFO: renamed from: c */
        public final String f42141c;

        public k(C18834q3 c18834q3, int i10, int i11, String str) {
            this.f42139a = c18834q3.m91502b().get(i10);
            this.f42140b = i11;
            this.f42141c = str;
        }

        /* JADX INFO: renamed from: a */
        public boolean m45525a() {
            return this.f42139a.m91509e(this.f42140b);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.d$l */
    public abstract class l extends RecyclerView.AbstractC1126h<i> {

        /* JADX INFO: renamed from: q */
        public List<k> f42142q = new ArrayList();

        public l() {
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m45526b(l lVar, C18077o0 c18077o0, k kVar, View view) {
            if (C8597d.this.f42066O == null) {
                return;
            }
            C14612z c14612zMo91522E = C8597d.this.f42066O.mo91522E();
            C14609w c14609wM76086a = c14612zMo91522E.f80012x.m76084b().m76088c(new C14609w.c(c18077o0, AbstractC15407z.m79720D(Integer.valueOf(kVar.f42140b)))).m76086a();
            HashSet hashSet = new HashSet(c14612zMo91522E.f80013y);
            hashSet.remove(Integer.valueOf(kVar.f42139a.m91507c()));
            ((InterfaceC18838r2) C15678a.m80393e(C8597d.this.f42066O)).mo91555x(c14612zMo91522E.mo76000c().mo76023G(c14609wM76086a).mo76021D(hashSet).mo76050z());
            lVar.mo45504j(kVar.f42141c);
            C8597d.this.f42094j0.dismiss();
        }

        /* JADX INFO: renamed from: f */
        public void m45527f() {
            this.f42142q = Collections.EMPTY_LIST;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        /* JADX INFO: renamed from: g */
        public void onBindViewHolder(i iVar, int i10) {
            if (C8597d.this.f42066O == null) {
                return;
            }
            if (i10 == 0) {
                mo45503h(iVar);
                return;
            }
            final k kVar = this.f42142q.get(i10 - 1);
            final C18077o0 c18077o0M91506b = kVar.f42139a.m91506b();
            boolean z10 = ((InterfaceC18838r2) C15678a.m80393e(C8597d.this.f42066O)).mo91522E().f80012x.m76085c(c18077o0M91506b) != null && kVar.m45525a();
            iVar.f42136G.setText(kVar.f42141c);
            iVar.f42137H.setVisibility(z10 ? 0 : 4);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: jd.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C8597d.l.m45526b(this.f80993a, c18077o0M91506b, kVar, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        public int getItemCount() {
            if (this.f42142q.isEmpty()) {
                return 0;
            }
            return this.f42142q.size() + 1;
        }

        /* JADX INFO: renamed from: h */
        public abstract void mo45503h(i iVar);

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public i onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return new i(LayoutInflater.from(C8597d.this.getContext()).inflate(R$layout.exo_styled_sub_settings_list_item, viewGroup, false));
        }

        /* JADX INFO: renamed from: j */
        public abstract void mo45504j(String str);
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.d$m */
    public interface m {
        /* JADX INFO: renamed from: p */
        void mo45360p(int i10);
    }

    static {
        C18807l1.m91339a("goog.exo.ui");
        f42051v0 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    public C8597d(Context context, AttributeSet attributeSet, int i10, AttributeSet attributeSet2) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        TextView textView;
        boolean z19;
        super(context, attributeSet, i10);
        int resourceId = R$layout.exo_styled_player_control_view;
        this.f42071T = 5000;
        this.f42073V = 0;
        this.f42072U = 200;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, R$styleable.StyledPlayerControlView, i10, 0);
            try {
                resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.StyledPlayerControlView_controller_layout_id, resourceId);
                this.f42071T = typedArrayObtainStyledAttributes.getInt(R$styleable.StyledPlayerControlView_show_timeout, this.f42071T);
                this.f42073V = m45438a0(typedArrayObtainStyledAttributes, this.f42073V);
                boolean z20 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.StyledPlayerControlView_show_rewind_button, true);
                boolean z21 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.StyledPlayerControlView_show_fastforward_button, true);
                boolean z22 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.StyledPlayerControlView_show_previous_button, true);
                boolean z23 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.StyledPlayerControlView_show_next_button, true);
                boolean z24 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.StyledPlayerControlView_show_shuffle_button, false);
                boolean z25 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.StyledPlayerControlView_show_subtitle_button, false);
                boolean z26 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.StyledPlayerControlView_show_vr_button, false);
                setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(R$styleable.StyledPlayerControlView_time_bar_min_update_interval, this.f42072U));
                boolean z27 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.StyledPlayerControlView_animation_enabled, true);
                typedArrayObtainStyledAttributes.recycle();
                z11 = z24;
                z12 = z25;
                z10 = z26;
                z14 = z20;
                z15 = z21;
                z16 = z22;
                z13 = z27;
                z17 = z23;
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        } else {
            z10 = false;
            z11 = false;
            z12 = false;
            z13 = true;
            z14 = true;
            z15 = true;
            z16 = true;
            z17 = true;
        }
        LayoutInflater.from(context).inflate(resourceId, this);
        setDescendantFocusability(RouteGuideParams.EnlargeMapHideType.HIDE_FRONT);
        c cVar = new c();
        this.f42075a = cVar;
        this.f42077b = new CopyOnWriteArrayList<>();
        this.f42109r = new AbstractC18809l3.b();
        this.f42111s = new AbstractC18809l3.d();
        StringBuilder sb2 = new StringBuilder();
        this.f42105p = sb2;
        this.f42107q = new Formatter(sb2, Locale.getDefault());
        this.f42074W = new long[0];
        this.f42076a0 = new boolean[0];
        this.f42078b0 = new long[0];
        this.f42080c0 = new boolean[0];
        this.f42113t = new Runnable() { // from class: jd.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f80985a.m45501z0();
            }
        };
        this.f42099m = (TextView) findViewById(R$id.exo_duration);
        this.f42101n = (TextView) findViewById(R$id.exo_position);
        ImageView imageView = (ImageView) findViewById(R$id.exo_subtitle);
        this.f42106p0 = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(cVar);
        }
        ImageView imageView2 = (ImageView) findViewById(R$id.exo_fullscreen);
        this.f42108q0 = imageView2;
        m45443e0(imageView2, new View.OnClickListener() { // from class: jd.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f80986a.m45486j0(view);
            }
        });
        ImageView imageView3 = (ImageView) findViewById(R$id.exo_minimal_fullscreen);
        this.f42110r0 = imageView3;
        m45443e0(imageView3, new View.OnClickListener() { // from class: jd.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f80986a.m45486j0(view);
            }
        });
        View viewFindViewById = findViewById(R$id.exo_settings);
        this.f42112s0 = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(cVar);
        }
        View viewFindViewById2 = findViewById(R$id.exo_playback_speed);
        this.f42114t0 = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(cVar);
        }
        View viewFindViewById3 = findViewById(R$id.exo_audio_track);
        this.f42116u0 = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(cVar);
        }
        InterfaceC8598e interfaceC8598e = (InterfaceC8598e) findViewById(R$id.exo_progress);
        View viewFindViewById4 = findViewById(R$id.exo_progress_placeholder);
        if (interfaceC8598e != null) {
            this.f42103o = interfaceC8598e;
            z18 = z10;
            textView = null;
        } else if (viewFindViewById4 != null) {
            z18 = z10;
            textView = null;
            C8595b c8595b = new C8595b(context, null, 0, attributeSet2, R$style.ExoStyledControls_TimeBar);
            c8595b.setId(R$id.exo_progress);
            c8595b.setLayoutParams(viewFindViewById4.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById4.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById4);
            viewGroup.removeView(viewFindViewById4);
            viewGroup.addView(c8595b, iIndexOfChild);
            this.f42103o = c8595b;
        } else {
            z18 = z10;
            textView = null;
            this.f42103o = null;
        }
        InterfaceC8598e interfaceC8598e2 = this.f42103o;
        if (interfaceC8598e2 != null) {
            interfaceC8598e2.mo45385a(cVar);
        }
        View viewFindViewById5 = findViewById(R$id.exo_play_pause);
        this.f42083e = viewFindViewById5;
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(cVar);
        }
        View viewFindViewById6 = findViewById(R$id.exo_prev);
        this.f42079c = viewFindViewById6;
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(cVar);
        }
        View viewFindViewById7 = findViewById(R$id.exo_next);
        this.f42081d = viewFindViewById7;
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(cVar);
        }
        Typeface typefaceM78403h = C15182h.m78403h(context, R$font.roboto_medium_numbers);
        View viewFindViewById8 = findViewById(R$id.exo_rew);
        TextView textView2 = viewFindViewById8 == null ? (TextView) findViewById(R$id.exo_rew_with_amount) : textView;
        this.f42091i = textView2;
        if (textView2 != null) {
            textView2.setTypeface(typefaceM78403h);
        }
        viewFindViewById8 = viewFindViewById8 == null ? textView2 : viewFindViewById8;
        this.f42087g = viewFindViewById8;
        if (viewFindViewById8 != null) {
            viewFindViewById8.setOnClickListener(cVar);
        }
        View viewFindViewById9 = findViewById(R$id.exo_ffwd);
        TextView textView3 = viewFindViewById9 == null ? (TextView) findViewById(R$id.exo_ffwd_with_amount) : null;
        this.f42089h = textView3;
        if (textView3 != null) {
            textView3.setTypeface(typefaceM78403h);
        }
        viewFindViewById9 = viewFindViewById9 == null ? textView3 : viewFindViewById9;
        this.f42085f = viewFindViewById9;
        if (viewFindViewById9 != null) {
            viewFindViewById9.setOnClickListener(cVar);
        }
        ImageView imageView4 = (ImageView) findViewById(R$id.exo_repeat_toggle);
        this.f42093j = imageView4;
        if (imageView4 != null) {
            imageView4.setOnClickListener(cVar);
        }
        ImageView imageView5 = (ImageView) findViewById(R$id.exo_shuffle);
        this.f42095k = imageView5;
        if (imageView5 != null) {
            imageView5.setOnClickListener(cVar);
        }
        Resources resources = context.getResources();
        this.f42086f0 = resources;
        this.f42054C = resources.getInteger(R$integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.f42055D = this.f42086f0.getInteger(R$integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        View viewFindViewById10 = findViewById(R$id.exo_vr);
        this.f42097l = viewFindViewById10;
        if (viewFindViewById10 != null) {
            m45496t0(false, viewFindViewById10);
        }
        C14848e0 c14848e0 = new C14848e0(this);
        this.f42084e0 = c14848e0;
        c14848e0.m77141T(z13);
        boolean z28 = z12;
        this.f42090h0 = new h(new String[]{this.f42086f0.getString(R$string.exo_controls_playback_speed), this.f42086f0.getString(R$string.exo_track_selection_title_audio)}, new Drawable[]{this.f42086f0.getDrawable(R$drawable.exo_styled_controls_speed), this.f42086f0.getDrawable(R$drawable.exo_styled_controls_audiotrack)});
        this.f42098l0 = this.f42086f0.getDimensionPixelSize(R$dimen.exo_settings_offset);
        RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context).inflate(R$layout.exo_styled_settings_list, (ViewGroup) null);
        this.f42088g0 = recyclerView;
        recyclerView.setAdapter(this.f42090h0);
        this.f42088g0.setLayoutManager(new LinearLayoutManager(getContext()));
        PopupWindow popupWindow = new PopupWindow((View) this.f42088g0, -2, -2, true);
        this.f42094j0 = popupWindow;
        if (C15703m0.f83822a < 23) {
            z19 = false;
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        } else {
            z19 = false;
        }
        this.f42094j0.setOnDismissListener(cVar);
        this.f42096k0 = true;
        this.f42104o0 = new C14849f(getResources());
        this.f42058G = this.f42086f0.getDrawable(R$drawable.exo_styled_controls_subtitle_on);
        this.f42059H = this.f42086f0.getDrawable(R$drawable.exo_styled_controls_subtitle_off);
        this.f42060I = this.f42086f0.getString(R$string.exo_controls_cc_enabled_description);
        this.f42061J = this.f42086f0.getString(R$string.exo_controls_cc_disabled_description);
        this.f42100m0 = new j();
        this.f42102n0 = new b();
        this.f42092i0 = new e(this.f42086f0.getStringArray(R$array.exo_controls_playback_speeds), f42051v0);
        this.f42062K = this.f42086f0.getDrawable(R$drawable.exo_styled_controls_fullscreen_exit);
        this.f42063L = this.f42086f0.getDrawable(R$drawable.exo_styled_controls_fullscreen_enter);
        this.f42115u = this.f42086f0.getDrawable(R$drawable.exo_styled_controls_repeat_off);
        this.f42117v = this.f42086f0.getDrawable(R$drawable.exo_styled_controls_repeat_one);
        this.f42118w = this.f42086f0.getDrawable(R$drawable.exo_styled_controls_repeat_all);
        this.f42052A = this.f42086f0.getDrawable(R$drawable.exo_styled_controls_shuffle_on);
        this.f42053B = this.f42086f0.getDrawable(R$drawable.exo_styled_controls_shuffle_off);
        this.f42064M = this.f42086f0.getString(R$string.exo_controls_fullscreen_exit_description);
        this.f42065N = this.f42086f0.getString(R$string.exo_controls_fullscreen_enter_description);
        this.f42119x = this.f42086f0.getString(R$string.exo_controls_repeat_off_description);
        this.f42120y = this.f42086f0.getString(R$string.exo_controls_repeat_one_description);
        this.f42121z = this.f42086f0.getString(R$string.exo_controls_repeat_all_description);
        this.f42056E = this.f42086f0.getString(R$string.exo_controls_shuffle_on_description);
        this.f42057F = this.f42086f0.getString(R$string.exo_controls_shuffle_off_description);
        this.f42084e0.m77142U((ViewGroup) findViewById(R$id.exo_bottom_bar), true);
        this.f42084e0.m77142U(viewFindViewById9, z15);
        this.f42084e0.m77142U(viewFindViewById8, z14);
        this.f42084e0.m77142U(viewFindViewById6, z16);
        this.f42084e0.m77142U(viewFindViewById7, z17);
        this.f42084e0.m77142U(imageView5, z11);
        this.f42084e0.m77142U(this.f42106p0, z28);
        this.f42084e0.m77142U(viewFindViewById10, z18);
        this.f42084e0.m77142U(imageView4, this.f42073V != 0 ? true : z19);
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: jd.l
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                this.f80987a.m45487k0(view, i11, i12, i13, i14, i15, i16, i17, i18);
            }
        });
    }

    /* JADX INFO: renamed from: T */
    public static boolean m45436T(AbstractC18809l3 abstractC18809l3, AbstractC18809l3.d dVar) {
        if (abstractC18809l3.mo88175t() > 100) {
            return false;
        }
        int iMo88175t = abstractC18809l3.mo88175t();
        for (int i10 = 0; i10 < iMo88175t; i10++) {
            if (abstractC18809l3.m91353r(i10, dVar).f95567n == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a0 */
    public static int m45438a0(TypedArray typedArray, int i10) {
        return typedArray.getInt(R$styleable.StyledPlayerControlView_repeat_toggle_modes, i10);
    }

    /* JADX INFO: renamed from: e0 */
    public static void m45443e0(View view, View.OnClickListener onClickListener) {
        if (view == null) {
            return;
        }
        view.setVisibility(8);
        view.setOnClickListener(onClickListener);
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: g0 */
    public static boolean m45446g0(int i10) {
        return i10 == 90 || i10 == 89 || i10 == 85 || i10 == 79 || i10 == 126 || i10 == 127 || i10 == 87 || i10 == 88;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f10) {
        InterfaceC18838r2 interfaceC18838r2 = this.f42066O;
        if (interfaceC18838r2 == null) {
            return;
        }
        interfaceC18838r2.mo91543g(interfaceC18838r2.mo91542e().m91499d(f10));
    }

    /* JADX INFO: renamed from: v0 */
    public static void m45462v0(View view, boolean z10) {
        if (view == null) {
            return;
        }
        if (z10) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: A0 */
    public final void m45467A0() {
        ImageView imageView;
        if (m45484h0() && this.f42067P && (imageView = this.f42093j) != null) {
            if (this.f42073V == 0) {
                m45496t0(false, imageView);
                return;
            }
            InterfaceC18838r2 interfaceC18838r2 = this.f42066O;
            if (interfaceC18838r2 == null) {
                m45496t0(false, imageView);
                this.f42093j.setImageDrawable(this.f42115u);
                this.f42093j.setContentDescription(this.f42119x);
                return;
            }
            m45496t0(true, imageView);
            int iMo91553u = interfaceC18838r2.mo91553u();
            if (iMo91553u == 0) {
                this.f42093j.setImageDrawable(this.f42115u);
                this.f42093j.setContentDescription(this.f42119x);
            } else if (iMo91553u == 1) {
                this.f42093j.setImageDrawable(this.f42117v);
                this.f42093j.setContentDescription(this.f42120y);
            } else {
                if (iMo91553u != 2) {
                    return;
                }
                this.f42093j.setImageDrawable(this.f42118w);
                this.f42093j.setContentDescription(this.f42121z);
            }
        }
    }

    /* JADX INFO: renamed from: B0 */
    public final void m45468B0() {
        InterfaceC18838r2 interfaceC18838r2 = this.f42066O;
        int iMo91537X = (int) ((interfaceC18838r2 != null ? interfaceC18838r2.mo91537X() : 5000L) / 1000);
        TextView textView = this.f42091i;
        if (textView != null) {
            textView.setText(String.valueOf(iMo91537X));
        }
        View view = this.f42087g;
        if (view != null) {
            view.setContentDescription(this.f42086f0.getQuantityString(R$plurals.exo_controls_rewind_by_amount_description, iMo91537X, Integer.valueOf(iMo91537X)));
        }
    }

    /* JADX INFO: renamed from: C0 */
    public final void m45469C0() {
        this.f42088g0.measure(0, 0);
        this.f42094j0.setWidth(Math.min(this.f42088g0.getMeasuredWidth(), getWidth() - (this.f42098l0 * 2)));
        this.f42094j0.setHeight(Math.min(getHeight() - (this.f42098l0 * 2), this.f42088g0.getMeasuredHeight()));
    }

    /* JADX INFO: renamed from: D0 */
    public final void m45470D0() {
        ImageView imageView;
        if (m45484h0() && this.f42067P && (imageView = this.f42095k) != null) {
            InterfaceC18838r2 interfaceC18838r2 = this.f42066O;
            if (!this.f42084e0.m77124A(imageView)) {
                m45496t0(false, this.f42095k);
                return;
            }
            ImageView imageView2 = this.f42095k;
            if (interfaceC18838r2 == null) {
                m45496t0(false, imageView2);
                this.f42095k.setImageDrawable(this.f42053B);
                this.f42095k.setContentDescription(this.f42057F);
            } else {
                m45496t0(true, imageView2);
                this.f42095k.setImageDrawable(interfaceC18838r2.mo91554v() ? this.f42052A : this.f42053B);
                this.f42095k.setContentDescription(interfaceC18838r2.mo91554v() ? this.f42056E : this.f42057F);
            }
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final void m45471E0() {
        int i10;
        AbstractC18809l3.d dVar;
        long j10;
        InterfaceC18838r2 interfaceC18838r2 = this.f42066O;
        if (interfaceC18838r2 == null) {
            return;
        }
        boolean z10 = true;
        this.f42069R = this.f42068Q && m45436T(interfaceC18838r2.mo91547m(), this.f42111s);
        long j11 = 0;
        this.f42082d0 = 0L;
        AbstractC18809l3 abstractC18809l3Mo91547m = interfaceC18838r2.mo91547m();
        if (abstractC18809l3Mo91547m.m91354u()) {
            i10 = 0;
        } else {
            int iMo91552t = interfaceC18838r2.mo91552t();
            boolean z11 = this.f42069R;
            int i11 = z11 ? 0 : iMo91552t;
            int iMo88175t = z11 ? abstractC18809l3Mo91547m.mo88175t() - 1 : iMo91552t;
            i10 = 0;
            long j12 = 0;
            while (i11 <= iMo88175t) {
                if (i11 == iMo91552t) {
                    this.f42082d0 = C15703m0.m80602N0(j12);
                }
                abstractC18809l3Mo91547m.m91353r(i11, this.f42111s);
                AbstractC18809l3.d dVar2 = this.f42111s;
                if (dVar2.f95567n == -9223372036854775807L) {
                    C15678a.m80394f(this.f42069R ^ z10);
                    break;
                }
                int i12 = dVar2.f95568o;
                while (true) {
                    dVar = this.f42111s;
                    if (i12 <= dVar.f95569p) {
                        abstractC18809l3Mo91547m.m91350j(i12, this.f42109r);
                        int iM91374r = this.f42109r.m91374r();
                        int iM91362f = this.f42109r.m91362f();
                        while (iM91374r < iM91362f) {
                            long jM91365i = this.f42109r.m91365i(iM91374r);
                            if (jM91365i == Long.MIN_VALUE) {
                                j10 = j11;
                                long j13 = this.f42109r.f95542d;
                                if (j13 != -9223372036854775807L) {
                                    jM91365i = j13;
                                }
                                iM91374r++;
                                j11 = j10;
                            } else {
                                j10 = j11;
                            }
                            long jM91373q = jM91365i + this.f42109r.m91373q();
                            if (jM91373q >= j10) {
                                long[] jArr = this.f42074W;
                                if (i10 == jArr.length) {
                                    int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                    this.f42074W = Arrays.copyOf(jArr, length);
                                    this.f42076a0 = Arrays.copyOf(this.f42076a0, length);
                                }
                                this.f42074W[i10] = C15703m0.m80602N0(j12 + jM91373q);
                                this.f42076a0[i10] = this.f42109r.m91375s(iM91374r);
                                i10++;
                            }
                            iM91374r++;
                            j11 = j10;
                        }
                        i12++;
                    }
                }
                j12 += dVar.f95567n;
                i11++;
                j11 = j11;
                z10 = true;
            }
            j11 = j12;
        }
        long jM80602N0 = C15703m0.m80602N0(j11);
        TextView textView = this.f42099m;
        if (textView != null) {
            textView.setText(C15703m0.m80619b0(this.f42105p, this.f42107q, jM80602N0));
        }
        InterfaceC8598e interfaceC8598e = this.f42103o;
        if (interfaceC8598e != null) {
            interfaceC8598e.setDuration(jM80602N0);
            int length2 = this.f42078b0.length;
            int i13 = i10 + length2;
            long[] jArr2 = this.f42074W;
            if (i13 > jArr2.length) {
                this.f42074W = Arrays.copyOf(jArr2, i13);
                this.f42076a0 = Arrays.copyOf(this.f42076a0, i13);
            }
            System.arraycopy(this.f42078b0, 0, this.f42074W, i10, length2);
            System.arraycopy(this.f42080c0, 0, this.f42076a0, i10, length2);
            this.f42103o.mo45386b(this.f42074W, this.f42076a0, i13);
        }
        m45501z0();
    }

    /* JADX INFO: renamed from: F0 */
    public final void m45472F0() {
        m45482d0();
        m45496t0(this.f42100m0.getItemCount() > 0, this.f42106p0);
    }

    /* JADX INFO: renamed from: S */
    public void m45473S(m mVar) {
        C15678a.m80393e(mVar);
        this.f42077b.add(mVar);
    }

    /* JADX INFO: renamed from: U */
    public boolean m45474U(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        InterfaceC18838r2 interfaceC18838r2 = this.f42066O;
        if (interfaceC18838r2 == null || !m45446g0(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (interfaceC18838r2.getPlaybackState() == 4) {
                return true;
            }
            interfaceC18838r2.mo91059U();
            return true;
        }
        if (keyCode == 89) {
            interfaceC18838r2.mo91060V();
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            m45477X(interfaceC18838r2);
            return true;
        }
        if (keyCode == 87) {
            interfaceC18838r2.mo91058F();
            return true;
        }
        if (keyCode == 88) {
            interfaceC18838r2.mo91075z();
            return true;
        }
        if (keyCode == 126) {
            m45476W(interfaceC18838r2);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        m45475V(interfaceC18838r2);
        return true;
    }

    /* JADX INFO: renamed from: V */
    public final void m45475V(InterfaceC18838r2 interfaceC18838r2) {
        interfaceC18838r2.pause();
    }

    /* JADX INFO: renamed from: W */
    public final void m45476W(InterfaceC18838r2 interfaceC18838r2) {
        int playbackState = interfaceC18838r2.getPlaybackState();
        if (playbackState == 1) {
            interfaceC18838r2.mo91538a();
        } else if (playbackState == 4) {
            m45491o0(interfaceC18838r2, interfaceC18838r2.mo91552t(), -9223372036854775807L);
        }
        interfaceC18838r2.play();
    }

    /* JADX INFO: renamed from: X */
    public final void m45477X(InterfaceC18838r2 interfaceC18838r2) {
        int playbackState = interfaceC18838r2.getPlaybackState();
        if (playbackState == 1 || playbackState == 4 || !interfaceC18838r2.mo91548n()) {
            m45476W(interfaceC18838r2);
        } else {
            m45475V(interfaceC18838r2);
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m45478Y(RecyclerView.AbstractC1126h<?> abstractC1126h) {
        this.f42088g0.setAdapter(abstractC1126h);
        m45469C0();
        this.f42096k0 = false;
        this.f42094j0.dismiss();
        this.f42096k0 = true;
        this.f42094j0.showAsDropDown(this, (getWidth() - this.f42094j0.getWidth()) - this.f42098l0, (-this.f42094j0.getHeight()) - this.f42098l0);
    }

    /* JADX INFO: renamed from: Z */
    public final AbstractC15407z<k> m45479Z(C18834q3 c18834q3, int i10) {
        AbstractC15407z.a aVar = new AbstractC15407z.a();
        AbstractC15407z<C18834q3.a> abstractC15407zM91502b = c18834q3.m91502b();
        for (int i11 = 0; i11 < abstractC15407zM91502b.size(); i11++) {
            C18834q3.a aVar2 = abstractC15407zM91502b.get(i11);
            if (aVar2.m91507c() == i10) {
                C18077o0 c18077o0M91506b = aVar2.m91506b();
                for (int i12 = 0; i12 < c18077o0M91506b.f92957a; i12++) {
                    if (aVar2.m91510f(i12)) {
                        aVar.mo79454a(new k(c18834q3, i11, i12, this.f42104o0.mo77151a(c18077o0M91506b.m88217b(i12))));
                    }
                }
            }
        }
        return aVar.m79747m();
    }

    /* JADX INFO: renamed from: b0 */
    public void m45480b0() {
        this.f42084e0.m77125C();
    }

    /* JADX INFO: renamed from: c0 */
    public void m45481c0() {
        this.f42084e0.m77128F();
    }

    /* JADX INFO: renamed from: d0 */
    public final void m45482d0() {
        this.f42100m0.m45527f();
        this.f42102n0.m45527f();
        InterfaceC18838r2 interfaceC18838r2 = this.f42066O;
        if (interfaceC18838r2 != null && interfaceC18838r2.mo91057B(30) && this.f42066O.mo91057B(29)) {
            C18834q3 c18834q3Mo91520C = this.f42066O.mo91520C();
            this.f42102n0.m45506m(m45479Z(c18834q3Mo91520C, 1));
            boolean zM77124A = this.f42084e0.m77124A(this.f42106p0);
            j jVar = this.f42100m0;
            if (zM77124A) {
                jVar.m45524l(m45479Z(c18834q3Mo91520C, 3));
            } else {
                jVar.m45524l(AbstractC15407z.m79719C());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return m45474U(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    /* JADX INFO: renamed from: f0 */
    public boolean m45483f0() {
        return this.f42084e0.m77131I();
    }

    public InterfaceC18838r2 getPlayer() {
        return this.f42066O;
    }

    public int getRepeatToggleModes() {
        return this.f42073V;
    }

    public boolean getShowShuffleButton() {
        return this.f42084e0.m77124A(this.f42095k);
    }

    public boolean getShowSubtitleButton() {
        return this.f42084e0.m77124A(this.f42106p0);
    }

    public int getShowTimeoutMs() {
        return this.f42071T;
    }

    public boolean getShowVrButton() {
        return this.f42084e0.m77124A(this.f42097l);
    }

    /* JADX INFO: renamed from: h0 */
    public boolean m45484h0() {
        return getVisibility() == 0;
    }

    /* JADX INFO: renamed from: i0 */
    public void m45485i0() {
        Iterator<m> it = this.f42077b.iterator();
        while (it.hasNext()) {
            it.next().mo45360p(getVisibility());
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final void m45486j0(View view) {
    }

    /* JADX INFO: renamed from: k0 */
    public final void m45487k0(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int i18 = i13 - i11;
        int i19 = i17 - i15;
        if (!(i12 - i10 == i16 - i14 && i18 == i19) && this.f42094j0.isShowing()) {
            m45469C0();
            this.f42094j0.update(view, (getWidth() - this.f42094j0.getWidth()) - this.f42098l0, (-this.f42094j0.getHeight()) - this.f42098l0, -1, -1);
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final void m45488l0(int i10) {
        if (i10 == 0) {
            m45478Y(this.f42092i0);
        } else if (i10 == 1) {
            m45478Y(this.f42102n0);
        } else {
            this.f42094j0.dismiss();
        }
    }

    /* JADX INFO: renamed from: m0 */
    public void m45489m0(m mVar) {
        this.f42077b.remove(mVar);
    }

    /* JADX INFO: renamed from: n0 */
    public void m45490n0() {
        View view = this.f42083e;
        if (view != null) {
            view.requestFocus();
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m45491o0(InterfaceC18838r2 interfaceC18838r2, int i10, long j10) {
        interfaceC18838r2.mo91524H(i10, j10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f42084e0.m77132K();
        this.f42067P = true;
        if (m45483f0()) {
            this.f42084e0.m77140S();
        }
        m45495s0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f42084e0.m77133L();
        this.f42067P = false;
        removeCallbacks(this.f42113t);
        this.f42084e0.m77139R();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f42084e0.m77134M(z10, i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: p0 */
    public final void m45492p0(InterfaceC18838r2 interfaceC18838r2, long j10) {
        int iMo91552t;
        AbstractC18809l3 abstractC18809l3Mo91547m = interfaceC18838r2.mo91547m();
        if (this.f42069R && !abstractC18809l3Mo91547m.m91354u()) {
            int iMo88175t = abstractC18809l3Mo91547m.mo88175t();
            iMo91552t = 0;
            while (true) {
                long jM91385f = abstractC18809l3Mo91547m.m91353r(iMo91552t, this.f42111s).m91385f();
                if (j10 < jM91385f) {
                    break;
                }
                if (iMo91552t == iMo88175t - 1) {
                    j10 = jM91385f;
                    break;
                } else {
                    j10 -= jM91385f;
                    iMo91552t++;
                }
            }
        } else {
            iMo91552t = interfaceC18838r2.mo91552t();
        }
        m45491o0(interfaceC18838r2, iMo91552t, j10);
        m45501z0();
    }

    /* JADX INFO: renamed from: q0 */
    public final boolean m45493q0() {
        InterfaceC18838r2 interfaceC18838r2 = this.f42066O;
        return (interfaceC18838r2 == null || interfaceC18838r2.getPlaybackState() == 4 || this.f42066O.getPlaybackState() == 1 || !this.f42066O.mo91548n()) ? false : true;
    }

    /* JADX INFO: renamed from: r0 */
    public void m45494r0() {
        this.f42084e0.m77145X();
    }

    /* JADX INFO: renamed from: s0 */
    public void m45495s0() {
        m45499x0();
        m45498w0();
        m45467A0();
        m45470D0();
        m45472F0();
        m45500y0();
        m45471E0();
    }

    public void setAnimationEnabled(boolean z10) {
        this.f42084e0.m77141T(z10);
    }

    public void setOnFullScreenModeChangedListener(d dVar) {
        m45462v0(this.f42108q0, dVar != null);
        m45462v0(this.f42110r0, dVar != null);
    }

    public void setPlayer(InterfaceC18838r2 interfaceC18838r2) {
        C15678a.m80394f(Looper.myLooper() == Looper.getMainLooper());
        C15678a.m80389a(interfaceC18838r2 == null || interfaceC18838r2.mo91521D() == Looper.getMainLooper());
        InterfaceC18838r2 interfaceC18838r3 = this.f42066O;
        if (interfaceC18838r3 == interfaceC18838r2) {
            return;
        }
        if (interfaceC18838r3 != null) {
            interfaceC18838r3.mo91532Q(this.f42075a);
        }
        this.f42066O = interfaceC18838r2;
        if (interfaceC18838r2 != null) {
            interfaceC18838r2.mo91530O(this.f42075a);
        }
        if (interfaceC18838r2 instanceof C18832q1) {
            ((C18832q1) interfaceC18838r2).m91495Y();
        }
        m45495s0();
    }

    public void setProgressUpdateListener(f fVar) {
    }

    public void setRepeatToggleModes(int i10) {
        this.f42073V = i10;
        InterfaceC18838r2 interfaceC18838r2 = this.f42066O;
        if (interfaceC18838r2 != null) {
            int iMo91553u = interfaceC18838r2.mo91553u();
            if (i10 == 0 && iMo91553u != 0) {
                this.f42066O.mo91533R(0);
            } else if (i10 == 1 && iMo91553u == 2) {
                this.f42066O.mo91533R(1);
            } else if (i10 == 2 && iMo91553u == 1) {
                this.f42066O.mo91533R(2);
            }
        }
        this.f42084e0.m77142U(this.f42093j, i10 != 0);
        m45467A0();
    }

    public void setShowFastForwardButton(boolean z10) {
        this.f42084e0.m77142U(this.f42085f, z10);
        m45498w0();
    }

    public void setShowMultiWindowTimeBar(boolean z10) {
        this.f42068Q = z10;
        m45471E0();
    }

    public void setShowNextButton(boolean z10) {
        this.f42084e0.m77142U(this.f42081d, z10);
        m45498w0();
    }

    public void setShowPreviousButton(boolean z10) {
        this.f42084e0.m77142U(this.f42079c, z10);
        m45498w0();
    }

    public void setShowRewindButton(boolean z10) {
        this.f42084e0.m77142U(this.f42087g, z10);
        m45498w0();
    }

    public void setShowShuffleButton(boolean z10) {
        this.f42084e0.m77142U(this.f42095k, z10);
        m45470D0();
    }

    public void setShowSubtitleButton(boolean z10) {
        this.f42084e0.m77142U(this.f42106p0, z10);
    }

    public void setShowTimeoutMs(int i10) {
        this.f42071T = i10;
        if (m45483f0()) {
            this.f42084e0.m77140S();
        }
    }

    public void setShowVrButton(boolean z10) {
        this.f42084e0.m77142U(this.f42097l, z10);
    }

    public void setTimeBarMinUpdateInterval(int i10) {
        this.f42072U = C15703m0.m80646p(i10, 16, 1000);
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        View view = this.f42097l;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            m45496t0(onClickListener != null, this.f42097l);
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m45496t0(boolean z10, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z10);
        view.setAlpha(z10 ? this.f42054C : this.f42055D);
    }

    /* JADX INFO: renamed from: u0 */
    public final void m45497u0() {
        InterfaceC18838r2 interfaceC18838r2 = this.f42066O;
        int iMo91531P = (int) ((interfaceC18838r2 != null ? interfaceC18838r2.mo91531P() : BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS) / 1000);
        TextView textView = this.f42089h;
        if (textView != null) {
            textView.setText(String.valueOf(iMo91531P));
        }
        View view = this.f42085f;
        if (view != null) {
            view.setContentDescription(this.f42086f0.getQuantityString(R$plurals.exo_controls_fastforward_by_amount_description, iMo91531P, Integer.valueOf(iMo91531P)));
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final void m45498w0() {
        boolean zMo91057B;
        boolean zMo91057B2;
        boolean zMo91057B3;
        boolean zMo91057B4;
        boolean zMo91057B5;
        if (m45484h0() && this.f42067P) {
            InterfaceC18838r2 interfaceC18838r2 = this.f42066O;
            if (interfaceC18838r2 != null) {
                zMo91057B = interfaceC18838r2.mo91057B(5);
                zMo91057B3 = interfaceC18838r2.mo91057B(7);
                zMo91057B4 = interfaceC18838r2.mo91057B(11);
                zMo91057B5 = interfaceC18838r2.mo91057B(12);
                zMo91057B2 = interfaceC18838r2.mo91057B(9);
            } else {
                zMo91057B = false;
                zMo91057B2 = false;
                zMo91057B3 = false;
                zMo91057B4 = false;
                zMo91057B5 = false;
            }
            if (zMo91057B4) {
                m45468B0();
            }
            if (zMo91057B5) {
                m45497u0();
            }
            m45496t0(zMo91057B3, this.f42079c);
            m45496t0(zMo91057B4, this.f42087g);
            m45496t0(zMo91057B5, this.f42085f);
            m45496t0(zMo91057B2, this.f42081d);
            InterfaceC8598e interfaceC8598e = this.f42103o;
            if (interfaceC8598e != null) {
                interfaceC8598e.setEnabled(zMo91057B);
            }
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final void m45499x0() {
        if (m45484h0() && this.f42067P && this.f42083e != null) {
            boolean zM45493q0 = m45493q0();
            View view = this.f42083e;
            if (zM45493q0) {
                ((ImageView) view).setImageDrawable(this.f42086f0.getDrawable(R$drawable.exo_styled_controls_pause));
                this.f42083e.setContentDescription(this.f42086f0.getString(R$string.exo_controls_pause_description));
            } else {
                ((ImageView) view).setImageDrawable(this.f42086f0.getDrawable(R$drawable.exo_styled_controls_play));
                this.f42083e.setContentDescription(this.f42086f0.getString(R$string.exo_controls_play_description));
            }
        }
    }

    /* JADX INFO: renamed from: y0 */
    public final void m45500y0() {
        InterfaceC18838r2 interfaceC18838r2 = this.f42066O;
        if (interfaceC18838r2 == null) {
            return;
        }
        this.f42092i0.m45514i(interfaceC18838r2.mo91542e().f95690a);
        this.f42090h0.m45521d(0, this.f42092i0.m45511f());
    }

    /* JADX INFO: renamed from: z0 */
    public final void m45501z0() {
        long jMo91551r;
        long jMo91535T;
        if (m45484h0() && this.f42067P) {
            InterfaceC18838r2 interfaceC18838r2 = this.f42066O;
            if (interfaceC18838r2 != null) {
                jMo91551r = this.f42082d0 + interfaceC18838r2.mo91551r();
                jMo91535T = this.f42082d0 + interfaceC18838r2.mo91535T();
            } else {
                jMo91551r = 0;
                jMo91535T = 0;
            }
            TextView textView = this.f42101n;
            if (textView != null && !this.f42070S) {
                textView.setText(C15703m0.m80619b0(this.f42105p, this.f42107q, jMo91551r));
            }
            InterfaceC8598e interfaceC8598e = this.f42103o;
            if (interfaceC8598e != null) {
                interfaceC8598e.setPosition(jMo91551r);
                this.f42103o.setBufferedPosition(jMo91535T);
            }
            removeCallbacks(this.f42113t);
            int playbackState = interfaceC18838r2 == null ? 1 : interfaceC18838r2.getPlaybackState();
            if (interfaceC18838r2 == null || !interfaceC18838r2.isPlaying()) {
                if (playbackState == 4 || playbackState == 1) {
                    return;
                }
                postDelayed(this.f42113t, 1000L);
                return;
            }
            InterfaceC8598e interfaceC8598e2 = this.f42103o;
            long jMin = Math.min(interfaceC8598e2 != null ? interfaceC8598e2.getPreferredUpdateDelay() : 1000L, 1000 - (jMo91551r % 1000));
            float f10 = interfaceC18838r2.mo91542e().f95690a;
            postDelayed(this.f42113t, C15703m0.m80648q(f10 > LlmConfig.TEMPERATURE_MIN ? (long) (jMin / f10) : 1000L, this.f42072U, 1000L));
        }
    }
}
