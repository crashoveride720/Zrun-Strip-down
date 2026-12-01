package com.baidu.navisdk.pronavi.smallscreen.debug;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.utils.C7051c;
import com.baidu.navisdk.p159ui.routeguide.utils.C7052d;
import com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.debug.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5929a {

    /* JADX INFO: renamed from: a */
    public static final boolean f28119a = LogUtil.LOGGABLE;

    /* JADX INFO: renamed from: b */
    private static C7051c.f3<String, InterfaceC7053e> f28120b = new C7051c.f3<>();

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.debug.a$a */
    public class a implements C7052d.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C7052d f28121a;

        public a(C7052d c7052d) {
            this.f28121a = c7052d;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.utils.C7052d.b
        /* JADX INFO: renamed from: a */
        public void mo28843a(View view, int i10) {
            this.f28121a.m37672a().get(this.f28121a.m37675b().get(i10)).mo28844a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.debug.a$b */
    public class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ViewGroup f28122a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Button f28123b;

        public b(ViewGroup viewGroup, Button button) {
            this.f28122a = viewGroup;
            this.f28123b = button;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int visibility = this.f28122a.getVisibility();
            ViewGroup viewGroup = this.f28122a;
            if (visibility == 8) {
                viewGroup.setVisibility(0);
                this.f28123b.setText("Debug收起");
            } else {
                viewGroup.setVisibility(8);
                this.f28123b.setText("Debug");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.debug.a$c */
    public class c implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.debug.a$d */
    public class d implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C6784b.m34169g0().m34223d().m28795m();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m28840a(Activity activity, ViewGroup viewGroup, int... iArr) {
        boolean z10 = f28119a;
        if (z10 && viewGroup != null) {
            ViewStub viewStub = (ViewStub) viewGroup.findViewById(C4662R.id.small_screen_debug_layout);
            if (viewStub == null) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGSSDebugGate", "debug: stub == null");
                    return;
                }
                return;
            }
            try {
                viewStub.inflate();
                Button button = (Button) viewGroup.findViewById(C4662R.id.debug_gate_btn);
                ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(C4662R.id.debug_gate_layout);
                m28841a((Context) activity, viewGroup, iArr);
                RecyclerView recyclerView = (RecyclerView) viewGroup.findViewById(C4662R.id.debug_recyclerview);
                C7052d c7052d = new C7052d(f28120b);
                recyclerView.setAdapter(c7052d);
                recyclerView.setLayoutManager(new LinearLayoutManager(viewGroup.getContext()));
                c7052d.m37673a(new a(c7052d));
                button.setOnClickListener(new b(viewGroup2, button));
                if (m28842a(iArr, 3)) {
                    TextView textView = (TextView) viewGroup.findViewById(C4662R.id.open_the_door);
                    textView.setVisibility(z10 ? 0 : 8);
                    textView.setOnClickListener(new c());
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m28841a(Context context, ViewGroup viewGroup, int[] iArr) {
        f28120b.m37670a("大小屏上层UI切换", new d());
    }

    /* JADX INFO: renamed from: a */
    private static boolean m28842a(int[] iArr, int i10) {
        if (i10 == 0) {
            return true;
        }
        for (int i11 : iArr) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }
}
