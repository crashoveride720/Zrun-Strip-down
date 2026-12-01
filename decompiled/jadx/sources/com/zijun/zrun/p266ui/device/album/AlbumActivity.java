package com.zijun.zrun.p266ui.device.album;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.appcompat.app.AbstractC0506a;
import androidx.appcompat.app.ActivityC0509d;
import androidx.appcompat.widget.Toolbar;
import com.zijun.zrun.R;
import hm.C14387f;
import hm.C14392k;
import p789zl.C21327y;

/* JADX INFO: loaded from: classes5.dex */
public class AlbumActivity extends ActivityC0509d {

    /* JADX INFO: renamed from: a */
    public Toolbar f69890a;

    /* JADX INFO: renamed from: b */
    public C14392k f69891b;

    /* JADX INFO: renamed from: c */
    public C14387f f69892c;

    /* JADX INFO: renamed from: y */
    private void m67280y(String str, Toolbar toolbar) {
        ((TextView) toolbar.findViewById(R.id.toolbar_title)).setText(str);
        setSupportActionBar(toolbar);
        AbstractC0506a supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.mo1937t(false);
            supportActionBar.mo1935r(true);
        }
    }

    public void init() {
        this.f69890a = (Toolbar) findViewById(R.id.toolbar);
        m67280y(getString(R.string.qr_album), this.f69890a);
        m67281x();
    }

    @Override // p269d.ActivityC12919j, android.app.Activity
    /* JADX INFO: renamed from: onBackPressed */
    public void m63284t0() {
        if (this.f69891b.m75247N() == 0) {
            super.m63284t0();
        } else {
            this.f69892c.mo75189e("Transferring...");
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_stencil);
        init();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            if (this.f69891b.m75247N() == 0) {
                finish();
            } else {
                this.f69892c.mo75189e("Transferring...");
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* JADX INFO: renamed from: x */
    public void m67281x() {
        if (this.f69892c == null) {
            this.f69892c = C14387f.m75193A("");
            C21327y.m99404a(getSupportFragmentManager(), this.f69892c, R.id.fragment_activity_stencil);
        }
        this.f69891b = new C14392k(this.f69892c);
    }
}
