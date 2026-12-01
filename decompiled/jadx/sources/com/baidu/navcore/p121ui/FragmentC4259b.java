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
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4727l;
import com.baidu.navisdk.p159ui.routeguide.navicenter.C7007b;

/* JADX INFO: renamed from: com.baidu.navcore.ui.b */
/* JADX INFO: loaded from: classes2.dex */
public class FragmentC4259b extends Fragment {

    /* JADX INFO: renamed from: a */
    InterfaceC4727l f21005a = null;

    /* JADX INFO: renamed from: com.baidu.navcore.ui.b$a */
    public class a implements InterfaceC4707m {
        public a(FragmentC4259b fragmentC4259b) {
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
        InterfaceC4727l interfaceC4727l = this.f21005a;
        if (interfaceC4727l != null) {
            interfaceC4727l.onActivityResult(i10, i11, intent);
        }
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        InterfaceC4727l interfaceC4727l = this.f21005a;
        if (interfaceC4727l != null) {
            interfaceC4727l.onConfigurationChanged(configuration);
        }
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        InterfaceC4727l interfaceC4727lM21164n = C4678c.m21147p().m21164n();
        this.f21005a = interfaceC4727lM21164n;
        if (interfaceC4727lM21164n != null) {
            interfaceC4727lM21164n.mo21329a(new a(this));
            this.f21005a.mo21221a(getActivity(), bundle);
        }
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        InterfaceC4727l interfaceC4727l = this.f21005a;
        return interfaceC4727l != null ? interfaceC4727l.mo21220a(getActivity(), getArguments(), viewGroup) : new LinearLayout(getActivity());
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        InterfaceC4727l interfaceC4727l = this.f21005a;
        if (interfaceC4727l != null) {
            interfaceC4727l.onDestroy();
        }
    }

    @Override // android.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        InterfaceC4727l interfaceC4727l = this.f21005a;
        if (interfaceC4727l != null) {
            interfaceC4727l.onPause();
        }
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        InterfaceC4727l interfaceC4727l = this.f21005a;
        if (interfaceC4727l != null) {
            interfaceC4727l.onResume();
        }
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        InterfaceC4727l interfaceC4727l = this.f21005a;
        if (interfaceC4727l != null) {
            interfaceC4727l.onStart();
        }
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        InterfaceC4727l interfaceC4727l = this.f21005a;
        if (interfaceC4727l != null) {
            interfaceC4727l.onStop();
        }
    }
}
