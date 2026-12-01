package com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5289c;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.route.C5295a;
import com.baidu.navisdk.util.jar.JarUtils;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5310c extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private Context f25956a;

    /* JADX INFO: renamed from: b */
    private c f25957b;

    /* JADX INFO: renamed from: c */
    private d f25958c;

    public C5310c(Context context) {
        super(context);
        this.f25956a = context;
        m25327a();
    }

    /* JADX INFO: renamed from: e */
    private b m25328e(boolean z10) {
        return z10 ? this.f25957b : this.f25958c;
    }

    /* JADX INFO: renamed from: a */
    public void m25330a(boolean z10, C5295a c5295a, int i10) {
        if (c5295a == null) {
            return;
        }
        b bVarM25328e = m25328e(z10);
        bVarM25328e.m25335a(m25325a(i10, z10));
        bVarM25328e.mo25338a(m25326a(z10, c5295a));
        boolean z11 = c5295a.f25858e;
        if (z10) {
            this.f25957b.m25342b(C5289c.m25153d(c5295a.f25856c));
            this.f25957b.m25343c(C5289c.m25141a(c5295a.f25855b));
        } else {
            d dVar = this.f25958c;
            if (z11) {
                dVar.m25344b("");
            } else {
                dVar.m25344b("国道");
            }
        }
        m25333d(z10);
    }

    /* JADX INFO: renamed from: b */
    public Bundle m25331b(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putInt("l", 0);
        bundle.putInt("r", m25332c(z10));
        bundle.putInt(C11807bt.f67031aO, 0);
        bundle.putInt("b", m25329a(z10));
        return bundle;
    }

    /* JADX INFO: renamed from: c */
    public int m25332c(boolean z10) {
        b bVarM25328e = m25328e(z10);
        if (bVarM25328e != null) {
            return bVarM25328e.m25339b();
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public void m25333d(boolean z10) {
        c cVar = this.f25957b;
        if (cVar == null || this.f25958c == null) {
            return;
        }
        if (z10) {
            cVar.m25341d();
            this.f25958c.m25340c();
        } else {
            cVar.m25340c();
            this.f25958c.m25341d();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view.c$b */
    public abstract class b {

        /* JADX INFO: renamed from: a */
        private View f25959a;

        private b() {
        }

        /* JADX INFO: renamed from: a */
        public void m25337a(View view, boolean z10) {
            if (z10) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo25338a(String str);

        /* JADX INFO: renamed from: b */
        public int m25339b() {
            return this.f25959a.getMeasuredWidth();
        }

        /* JADX INFO: renamed from: c */
        public void m25340c() {
            this.f25959a.setVisibility(8);
        }

        /* JADX INFO: renamed from: d */
        public void m25341d() {
            this.f25959a.setVisibility(0);
        }

        /* JADX INFO: renamed from: a */
        public void mo25336a(View view) {
            this.f25959a = view;
        }

        /* JADX INFO: renamed from: a */
        public void m25335a(Drawable drawable) {
            this.f25959a.setBackgroundDrawable(drawable);
        }

        /* JADX INFO: renamed from: a */
        public int m25334a() {
            return this.f25959a.getMeasuredHeight();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view.c$d */
    public class d extends b {

        /* JADX INFO: renamed from: c */
        private TextView f25965c;

        /* JADX INFO: renamed from: d */
        private TextView f25966d;

        private d() {
            super();
        }

        @Override // com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view.C5310c.b
        /* JADX INFO: renamed from: a */
        public void mo25336a(View view) {
            super.mo25336a(view);
            this.f25965c = (TextView) view.findViewById(C4662R.id.guodao_label);
            this.f25966d = (TextView) view.findViewById(C4662R.id.guodao_tx);
        }

        /* JADX INFO: renamed from: b */
        public void m25344b(String str) {
            m25337a(this.f25965c, TextUtils.isEmpty(str));
            this.f25965c.setText(str);
        }

        @Override // com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view.C5310c.b
        /* JADX INFO: renamed from: a */
        public void mo25338a(String str) {
            this.f25966d.setText(str);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view.c$c */
    public class c extends b {

        /* JADX INFO: renamed from: c */
        private TextView f25961c;

        /* JADX INFO: renamed from: d */
        private TextView f25962d;

        /* JADX INFO: renamed from: e */
        private TextView f25963e;

        private c() {
            super();
        }

        @Override // com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view.C5310c.b
        /* JADX INFO: renamed from: a */
        public void mo25336a(View view) {
            super.mo25336a(view);
            this.f25962d = (TextView) view.findViewById(C4662R.id.pass_route_tx);
            this.f25961c = (TextView) view.findViewById(C4662R.id.pass_route_num_tx);
            this.f25963e = (TextView) view.findViewById(C4662R.id.pass_speed_tx);
        }

        /* JADX INFO: renamed from: b */
        public void m25342b(String str) {
            m25337a(this.f25963e, TextUtils.isEmpty(str));
            this.f25963e.setText("限速 " + str + "km/h");
        }

        /* JADX INFO: renamed from: c */
        public void m25343c(String str) {
            m25337a(this.f25961c, TextUtils.isEmpty(str));
            this.f25961c.setText(str + "车道");
        }

        @Override // com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view.C5310c.b
        /* JADX INFO: renamed from: a */
        public void mo25338a(String str) {
            this.f25962d.setText(str);
        }
    }

    /* JADX INFO: renamed from: a */
    private Drawable m25325a(int i10, boolean z10) {
        if (i10 % 2 == 0) {
            if (z10) {
                return JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_rr_pass_road_right_big);
            }
            return JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_rr_pass_road_right_small);
        }
        if (z10) {
            return JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_rr_pass_road_left_big);
        }
        return JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_rr_pass_road_left_small);
    }

    /* JADX INFO: renamed from: a */
    private String m25326a(boolean z10, C5295a c5295a) {
        boolean z11 = c5295a.f25858e;
        String str = c5295a.f25854a;
        if (z11) {
            return C5289c.m25147b(str, z10);
        }
        return C5289c.m25142a(str, z10);
    }

    /* JADX INFO: renamed from: a */
    private void m25327a() {
        ((LayoutInflater) this.f25956a.getSystemService("layout_inflater")).inflate(C4662R.layout.nsdk_layout_rr_navi_pass_route_info, this);
        View viewFindViewById = findViewById(C4662R.id.pass_route_detail_rl);
        c cVar = new c();
        this.f25957b = cVar;
        cVar.mo25336a(viewFindViewById);
        View viewFindViewById2 = findViewById(C4662R.id.navi_guodao_rl);
        d dVar = new d();
        this.f25958c = dVar;
        dVar.mo25336a(viewFindViewById2);
    }

    /* JADX INFO: renamed from: a */
    public int m25329a(boolean z10) {
        b bVarM25328e = m25328e(z10);
        if (bVarM25328e != null) {
            return bVarM25328e.m25334a();
        }
        return 0;
    }
}
