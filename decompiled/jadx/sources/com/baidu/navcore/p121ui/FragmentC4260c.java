package com.baidu.navcore.p121ui;

import android.app.Fragment;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4693i;
import com.baidu.navisdk.framework.interfaces.diyspeak.InterfaceC4685a;
import com.baidu.navisdk.framework.interfaces.diyspeak.InterfaceC4687c;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4759g;
import com.baidu.navisdk.p159ui.routeguide.navicenter.C7007b;

/* JADX INFO: renamed from: com.baidu.navcore.ui.c */
/* JADX INFO: loaded from: classes2.dex */
public class FragmentC4260c extends Fragment {

    /* JADX INFO: renamed from: a */
    InterfaceC4687c f21006a = null;

    /* JADX INFO: renamed from: b */
    private final C4751a.a f21007b = new a(this);

    /* JADX INFO: renamed from: com.baidu.navcore.ui.c$a */
    public class a implements C4751a.a {
        public a(FragmentC4260c fragmentC4260c) {
        }

        @Override // com.baidu.navisdk.framework.message.C4751a.a
        public void onEvent(Object obj) {
            if ((obj instanceof C4759g) && "com.baidu.navisdk.BNDiySpeakView".equals(((C4759g) obj).f22438a)) {
                C7007b.m37235b().m37237a();
            }
        }
    }

    @Override // android.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        this.f21006a.onActivityResult(i10, i11, intent);
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f21006a.onConfigurationChanged(configuration);
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        InterfaceC4693i interfaceC4693iM21149a = C4678c.m21147p().m21149a("DiySpeak");
        if (interfaceC4693iM21149a == null || !(interfaceC4693iM21149a instanceof InterfaceC4685a)) {
            return;
        }
        this.f21006a = ((InterfaceC4685a) interfaceC4693iM21149a).mo21173c0();
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        return this.f21006a.mo21220a(getActivity(), getArguments(), viewGroup);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f21006a.onDestroy();
    }

    @Override // android.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        this.f21006a.onPause();
        C4751a.m21395a().m21399a(this.f21007b);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        this.f21006a.onResume();
        C4751a.m21395a().m21400a(this.f21007b, C4759g.class, new Class[0]);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f21006a.onStart();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f21006a.onStop();
    }
}
