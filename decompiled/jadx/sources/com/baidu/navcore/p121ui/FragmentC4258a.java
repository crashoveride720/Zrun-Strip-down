package com.baidu.navcore.p121ui;

import android.app.Fragment;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4707m;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4716d;
import com.baidu.navisdk.p159ui.routeguide.navicenter.C7007b;

/* JADX INFO: renamed from: com.baidu.navcore.ui.a */
/* JADX INFO: loaded from: classes2.dex */
public class FragmentC4258a extends Fragment {

    /* JADX INFO: renamed from: a */
    private InterfaceC4716d f21004a = null;

    /* JADX INFO: renamed from: com.baidu.navcore.ui.a$a */
    public class a implements InterfaceC4707m {
        public a(FragmentC4258a fragmentC4258a) {
        }

        @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4707m
        /* JADX INFO: renamed from: a */
        public void mo18778a() {
            C7007b.m37235b().m37237a();
        }
    }

    @Override // android.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        InterfaceC4716d interfaceC4716d = this.f21004a;
        if (interfaceC4716d != null) {
            interfaceC4716d.onActivityResult(i10, i11, intent);
        }
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        InterfaceC4716d interfaceC4716d = this.f21004a;
        if (interfaceC4716d != null) {
            interfaceC4716d.onConfigurationChanged(configuration);
        }
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        InterfaceC4716d interfaceC4716dM21155e = C4678c.m21147p().m21155e();
        this.f21004a = interfaceC4716dM21155e;
        if (interfaceC4716dM21155e != null) {
            interfaceC4716dM21155e.mo21253a(new a(this));
            this.f21004a.mo21221a(getActivity(), bundle);
        }
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        InterfaceC4716d interfaceC4716d = this.f21004a;
        return interfaceC4716d != null ? interfaceC4716d.mo21220a(getActivity(), getArguments(), viewGroup) : new LinearLayout(getActivity());
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        InterfaceC4716d interfaceC4716d = this.f21004a;
        if (interfaceC4716d != null) {
            interfaceC4716d.onDestroy();
        }
    }

    @Override // android.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        InterfaceC4716d interfaceC4716d = this.f21004a;
        if (interfaceC4716d != null) {
            interfaceC4716d.onPause();
        }
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        InterfaceC4716d interfaceC4716d = this.f21004a;
        if (interfaceC4716d != null) {
            interfaceC4716d.onResume();
        }
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        InterfaceC4716d interfaceC4716d = this.f21004a;
        if (interfaceC4716d != null) {
            interfaceC4716d.onStart();
        }
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        InterfaceC4716d interfaceC4716d = this.f21004a;
        if (interfaceC4716d != null) {
            interfaceC4716d.onStop();
        }
    }
}
