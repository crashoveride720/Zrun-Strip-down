package com.kongzue.dialogx.interfaces;

import android.app.Activity;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.ActivityC0509d;
import androidx.fragment.app.AbstractC0994q0;
import androidx.fragment.app.Fragment;
import com.kongzue.dialogx.DialogX;
import com.kongzue.dialogx.util.views.ExtendChildLayoutParamsFrameLayout;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes2.dex */
public abstract class OnBindView<D> {
    View customView;
    private int dialogHash;
    private Fragment fragment;
    int layoutResId;
    private int parentViewHash;
    private android.app.Fragment supportFragment;
    private Runnable waitBindRunnable;
    private final int PARENT_FLAG = -109;
    private int fragmentParentId = -1;

    public OnBindView(final int i10, boolean z10) {
        if (BaseDialog.getTopActivity() == null) {
            DialogX.error(DialogX.ERROR_INIT_TIPS);
            return;
        }
        this.layoutResId = i10;
        if (z10) {
            new Thread() { // from class: com.kongzue.dialogx.interfaces.OnBindView.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    super.run();
                    synchronized (OnBindView.this) {
                        try {
                            OnBindView.this.customView = LayoutInflater.from(BaseDialog.getTopActivity()).inflate(i10, (ViewGroup) new RelativeLayout(BaseDialog.getTopActivity()), false);
                            if (OnBindView.this.waitBindRunnable != null) {
                                OnBindView.this.waitBindRunnable.run();
                                OnBindView.this.waitBindRunnable = null;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }.start();
        } else {
            this.customView = LayoutInflater.from(BaseDialog.getTopActivity()).inflate(i10, (ViewGroup) new RelativeLayout(BaseDialog.getTopActivity()), false);
        }
    }

    private void callSetEvent(D d10, View view) {
        if (d10.hashCode() == this.dialogHash && view.hashCode() == this.parentViewHash) {
            return;
        }
        this.dialogHash = d10.hashCode();
        this.parentViewHash = view.hashCode();
        setEvent(d10, getCustomView());
    }

    private int createFragmentParentId() {
        this.fragmentParentId = new SecureRandom().nextInt();
        return BaseDialog.getTopActivity().findViewById(this.fragmentParentId) != null ? createFragmentParentId() : this.fragmentParentId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getFragmentParentId() {
        if (this.fragmentParentId == -1) {
            this.fragmentParentId = createFragmentParentId();
        }
        return this.fragmentParentId;
    }

    private void waitBind(final ViewGroup viewGroup, final BaseDialog baseDialog) {
        this.waitBindRunnable = new Runnable() { // from class: com.kongzue.dialogx.interfaces.OnBindView.3
            @Override // java.lang.Runnable
            public void run() {
                if (OnBindView.this.getCustomView() == null) {
                    BaseDialog baseDialog2 = baseDialog;
                    OnBindView onBindView = OnBindView.this;
                    if (baseDialog2 == null) {
                        onBindView.bindParent(viewGroup);
                    } else {
                        onBindView.bindParent(viewGroup, baseDialog2);
                    }
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void bindParent(ViewGroup viewGroup, final BaseDialog baseDialog) {
        if (getCustomView() == null) {
            waitBind(viewGroup, null);
            return;
        }
        if (getCustomView().getParent() == viewGroup || viewGroup.getTag(-109) == getCustomView().toString()) {
            return;
        }
        if (getCustomView().getParent() != null) {
            ((ViewGroup) getCustomView().getParent()).removeView(getCustomView());
        }
        ViewGroup.LayoutParams layoutParams = getCustomView().getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        }
        viewGroup.addView(getCustomView(), layoutParams);
        onBind(baseDialog, getCustomView());
        callSetEvent(baseDialog, getCustomView());
        if (this.fragment == null && this.supportFragment == null) {
            return;
        }
        if (baseDialog.getDialogImplMode() == DialogX.IMPL_MODE.VIEW) {
            getCustomView().post(new Runnable() { // from class: com.kongzue.dialogx.interfaces.OnBindView.2
                @Override // java.lang.Runnable
                public void run() {
                    if (OnBindView.this.fragment != null && (OnBindView.this.getCustomView() instanceof FrameLayout) && (baseDialog.getOwnActivity() instanceof ActivityC0509d)) {
                        ActivityC0509d activityC0509d = (ActivityC0509d) baseDialog.getOwnActivity();
                        AbstractC0994q0 abstractC0994q0M4873p = activityC0509d.getSupportFragmentManager().m4873p();
                        abstractC0994q0M4873p.m5113b(OnBindView.this.getFragmentParentId(), OnBindView.this.fragment);
                        abstractC0994q0M4873p.mo4963h();
                        OnBindView onBindView = OnBindView.this;
                        onBindView.onFragmentBind(baseDialog, onBindView.getCustomView(), OnBindView.this.fragment, activityC0509d.getSupportFragmentManager());
                    }
                    if (OnBindView.this.supportFragment == null || !(OnBindView.this.getCustomView() instanceof FrameLayout) || baseDialog.getOwnActivity() == null) {
                        return;
                    }
                    Activity ownActivity = baseDialog.getOwnActivity();
                    FragmentTransaction fragmentTransactionBeginTransaction = ownActivity.getFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction.add(OnBindView.this.getFragmentParentId(), OnBindView.this.supportFragment);
                    fragmentTransactionBeginTransaction.commit();
                    OnBindView onBindView2 = OnBindView.this;
                    onBindView2.onFragmentBind(baseDialog, onBindView2.getCustomView(), OnBindView.this.supportFragment, ownActivity.getFragmentManager());
                }
            });
            return;
        }
        BaseDialog.error(baseDialog.dialogKey() + "非 VIEW 实现模式不支持 fragment 作为子布局显示。\n其原因为 Window 中不存在 FragmentManager，无法对子布局中的 fragment 进行管理。");
    }

    public void clean() {
        this.layoutResId = 0;
        this.customView = null;
    }

    public View getCustomView() {
        if (this.customView == null) {
            this.customView = LayoutInflater.from(BaseDialog.getTopActivity()).inflate(this.layoutResId, (ViewGroup) new RelativeLayout(BaseDialog.getTopActivity()), false);
        }
        return this.customView;
    }

    public int getLayoutResId() {
        return this.layoutResId;
    }

    public abstract void onBind(D d10, View view);

    public void onFragmentBind(D d10, View view, android.app.Fragment fragment, FragmentManager fragmentManager) {
    }

    public void onFragmentBind(D d10, View view, Fragment fragment, androidx.fragment.app.FragmentManager fragmentManager) {
    }

    public OnBindView<D> setCustomView(View view) {
        this.customView = view;
        return this;
    }

    public void setEvent(D d10, View view) {
    }

    public OnBindView<D> setLayoutResId(int i10) {
        this.layoutResId = i10;
        return this;
    }

    public OnBindView(int i10) {
        if (BaseDialog.getTopActivity() == null) {
            DialogX.error(DialogX.ERROR_INIT_TIPS);
        } else {
            this.layoutResId = i10;
            this.customView = LayoutInflater.from(BaseDialog.getTopActivity()).inflate(i10, (ViewGroup) new RelativeLayout(BaseDialog.getTopActivity()), false);
        }
    }

    public OnBindView(View view) {
        this.customView = view;
    }

    public OnBindView(Fragment fragment) {
        if (BaseDialog.getTopActivity() == null) {
            return;
        }
        ExtendChildLayoutParamsFrameLayout extendChildLayoutParamsFrameLayout = new ExtendChildLayoutParamsFrameLayout(BaseDialog.getTopActivity());
        this.customView = extendChildLayoutParamsFrameLayout;
        extendChildLayoutParamsFrameLayout.setId(getFragmentParentId());
        this.fragment = fragment;
        this.supportFragment = null;
    }

    public OnBindView(android.app.Fragment fragment) {
        if (BaseDialog.getTopActivity() == null) {
            return;
        }
        ExtendChildLayoutParamsFrameLayout extendChildLayoutParamsFrameLayout = new ExtendChildLayoutParamsFrameLayout(BaseDialog.getTopActivity());
        this.customView = extendChildLayoutParamsFrameLayout;
        extendChildLayoutParamsFrameLayout.setId(getFragmentParentId());
        this.supportFragment = fragment;
        this.fragment = null;
    }

    @Deprecated
    public void bindParent(ViewGroup viewGroup) {
        if (getCustomView() == null) {
            waitBind(viewGroup, null);
            return;
        }
        if (getCustomView().getParent() != null) {
            if (getCustomView().getParent() == viewGroup) {
                return;
            } else {
                ((ViewGroup) getCustomView().getParent()).removeView(getCustomView());
            }
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        }
        viewGroup.addView(getCustomView(), layoutParams);
    }
}
