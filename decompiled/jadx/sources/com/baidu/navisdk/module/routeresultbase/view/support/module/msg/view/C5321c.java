package com.baidu.navisdk.module.routeresultbase.view.support.module.msg.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.routeresultbase.view.support.module.msg.bean.C5317c;
import com.baidu.navisdk.p159ui.util.C7080b;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.msg.view.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5321c extends AbstractC5319a<C5317c> {

    /* JADX INFO: renamed from: a */
    private TextView f25997a;

    /* JADX INFO: renamed from: b */
    private TextView f25998b;

    static {
        new a(null);
    }

    @Override // com.baidu.navisdk.module.routeresultbase.view.support.module.msg.view.AbstractC5319a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public View mo25397a(Context context, C5317c c5317c) {
        View viewM37781a = C7080b.m37781a(context, C4662R.layout.bnav_layout_xd_recommend_message);
        viewM37781a.getClass();
        this.f25997a = (TextView) viewM37781a.findViewById(C4662R.id.title);
        this.f25998b = (TextView) viewM37781a.findViewById(C4662R.id.subTitle);
        TextView textView = this.f25997a;
        textView.getClass();
        textView.setText(c5317c.m25396h());
        TextView textView2 = this.f25998b;
        textView2.getClass();
        textView2.setText(c5317c.m25395g());
        return viewM37781a;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.msg.view.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }
}
