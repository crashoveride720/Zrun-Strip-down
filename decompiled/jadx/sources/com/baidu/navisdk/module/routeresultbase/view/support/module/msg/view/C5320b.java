package com.baidu.navisdk.module.routeresultbase.view.support.module.msg.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.routeresultbase.view.support.module.msg.bean.C5317c;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.widget.utils.ScrollTextViewUtils;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.msg.view.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5320b extends AbstractC5319a<C5317c> {
    static {
        new a(null);
    }

    @Override // com.baidu.navisdk.module.routeresultbase.view.support.module.msg.view.AbstractC5319a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public View mo25397a(Context context, C5317c c5317c) {
        View viewM37781a = C7080b.m37781a(context, C4662R.layout.bnav_layout_common_text_message);
        viewM37781a.getClass();
        TextView textView = (TextView) viewM37781a.findViewById(C4662R.id.bnav_common_message_tv);
        ScrollTextViewUtils scrollTextViewUtils = new ScrollTextViewUtils(130, textView);
        textView.setTextColor(C7080b.m37796b(C4662R.color.nsdk_j_opeate_view_main_title));
        if (c5317c.m25393e() != 2) {
            textView.setMaxLines(c5317c.m25393e());
        }
        if (c5317c.m25394f()) {
            scrollTextViewUtils.start(c5317c.m25396h());
            return viewM37781a;
        }
        textView.setText(c5317c.m25396h());
        return viewM37781a;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.msg.view.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }
}
