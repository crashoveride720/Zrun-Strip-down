package com.zijun.baidu.p263ui.navigation;

import android.R;
import android.content.Intent;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.recyclerview.widget.C1164i;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.MapStatusUpdate;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.map.MapView;
import com.baidu.mapapi.map.MyLocationData;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.route.BikingRouteLine;
import com.baidu.mapapi.search.route.DrivingRouteLine;
import com.baidu.mapapi.search.route.WalkingRouteLine;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.kongzue.dialogx.dialogs.MessageDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.OnDialogButtonClickListener;
import com.zijun.baidu.R$id;
import com.zijun.baidu.R$layout;
import com.zijun.baidu.R$mipmap;
import com.zijun.baidu.R$string;
import com.zijun.baidu.base.BaiduBaseActivity;
import com.zijun.baidu.base.NavBarInsetKt;
import com.zijun.baidu.util.BaiduContextProvider;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import lk.AbstractC15749a;
import lk.AbstractC15751c;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p508o6.C16666h;
import p583qj.C17709h;
import p610rk.InterfaceC18152a;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p687vo.C19620j0;
import p700wa.C19685a;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p765yn.C20803r;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
public final class NavigationActivity extends BaiduBaseActivity<AbstractC15749a> {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "NavigationActivity";
    private BaiduMap mBaiduMap;
    private MapView mMapView;
    private final InterfaceC20227i viewModel$delegate = new C1066y0(C15512k0.m79893b(NavigationViewModel.class), new NavigationActivity$special$$inlined$viewModels$default$2(this), new NavigationActivity$special$$inlined$viewModels$default$1(this), new NavigationActivity$special$$inlined$viewModels$default$3(null, this));
    private final InterfaceC18152a deviceNavController = (InterfaceC18152a) C17709h.m86337d(InterfaceC18152a.class, new Object[0]);

    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NavigationType.values().length];
            try {
                iArr[NavigationType.WALK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NavigationType.BIKE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NavigationType.DRIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationActivity$observeLocationData$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationActivity$observeLocationData$1", m71961f = "NavigationActivity.kt", m71962l = {BNMapObserver.EventMapView.EVENT_MAP_GLRENDER}, m71963m = "invokeSuspend")
    public static final class C121851 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C121851(InterfaceC2014e<? super C121851> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationActivity.this.new C121851(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C121851) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<LocationInfo> currentLocation = NavigationActivity.this.getViewModel().getCurrentLocation();
                final NavigationActivity navigationActivity = NavigationActivity.this;
                InterfaceC2028e<? super LocationInfo> interfaceC2028e = new InterfaceC2028e() { // from class: com.zijun.baidu.ui.navigation.NavigationActivity.observeLocationData.1.1
                    public final Object emit(LocationInfo locationInfo, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        if (locationInfo != null) {
                            NavigationActivity navigationActivity2 = navigationActivity;
                            MyLocationData myLocationDataBuild = new MyLocationData.Builder().latitude(locationInfo.getLatLng().latitude).longitude(locationInfo.getLatLng().longitude).build();
                            BaiduMap baiduMap = navigationActivity2.mBaiduMap;
                            BaiduMap baiduMap2 = null;
                            if (baiduMap == null) {
                                C15526s.m79949m("mBaiduMap");
                                baiduMap = null;
                            }
                            baiduMap.setMyLocationData(myLocationDataBuild);
                            if (navigationActivity2.getViewModel().shouldFollowGps()) {
                                BaiduMap baiduMap3 = navigationActivity2.mBaiduMap;
                                if (baiduMap3 == null) {
                                    C15526s.m79949m("mBaiduMap");
                                } else {
                                    baiduMap2 = baiduMap3;
                                }
                                baiduMap2.setMapStatus(MapStatusUpdateFactory.newLatLng(locationInfo.getLatLng()));
                            }
                        }
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, InterfaceC2014e interfaceC2014e) {
                        return emit((LocationInfo) obj2, (InterfaceC2014e<? super C20221e0>) interfaceC2014e);
                    }
                };
                this.label = 1;
                if (currentLocation.mo1397a(interfaceC2028e, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationActivity$observeLocationData$2 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationActivity$observeLocationData$2", m71961f = "NavigationActivity.kt", m71962l = {293}, m71963m = "invokeSuspend")
    public static final class C121862 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C121862(InterfaceC2014e<? super C121862> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationActivity.this.new C121862(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C121862) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<LocationInfo> startPoint = NavigationActivity.this.getViewModel().getStartPoint();
                final NavigationActivity navigationActivity = NavigationActivity.this;
                InterfaceC2028e<? super LocationInfo> interfaceC2028e = new InterfaceC2028e() { // from class: com.zijun.baidu.ui.navigation.NavigationActivity.observeLocationData.2.1
                    public final Object emit(LocationInfo locationInfo, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        if (locationInfo != null) {
                            navigationActivity.getMBind().f83976E.setText(locationInfo.getAddress());
                        }
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, InterfaceC2014e interfaceC2014e) {
                        return emit((LocationInfo) obj2, (InterfaceC2014e<? super C20221e0>) interfaceC2014e);
                    }
                };
                this.label = 1;
                if (startPoint.mo1397a(interfaceC2028e, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationActivity$observeLocationData$3 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationActivity$observeLocationData$3", m71961f = "NavigationActivity.kt", m71962l = {301}, m71963m = "invokeSuspend")
    public static final class C121873 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C121873(InterfaceC2014e<? super C121873> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationActivity.this.new C121873(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C121873) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<LocationInfo> endPoint = NavigationActivity.this.getViewModel().getEndPoint();
                final NavigationActivity navigationActivity = NavigationActivity.this;
                InterfaceC2028e<? super LocationInfo> interfaceC2028e = new InterfaceC2028e() { // from class: com.zijun.baidu.ui.navigation.NavigationActivity.observeLocationData.3.1
                    public final Object emit(LocationInfo locationInfo, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        if (locationInfo != null) {
                            navigationActivity.getMBind().f83975D.setText(locationInfo.getAddress());
                        }
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, InterfaceC2014e interfaceC2014e) {
                        return emit((LocationInfo) obj2, (InterfaceC2014e<? super C20221e0>) interfaceC2014e);
                    }
                };
                this.label = 1;
                if (endPoint.mo1397a(interfaceC2028e, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationActivity$observeNavigationType$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationActivity$observeNavigationType$1", m71961f = "NavigationActivity.kt", m71962l = {314}, m71963m = "invokeSuspend")
    public static final class C121881 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C121881(InterfaceC2014e<? super C121881> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationActivity.this.new C121881(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C121881) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<NavigationType> navigationType = NavigationActivity.this.getViewModel().getNavigationType();
                final NavigationActivity navigationActivity = NavigationActivity.this;
                InterfaceC2028e<? super NavigationType> interfaceC2028e = new InterfaceC2028e() { // from class: com.zijun.baidu.ui.navigation.NavigationActivity.observeNavigationType.1.1
                    public final Object emit(NavigationType navigationType2, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        navigationActivity.updateNavigationTypeUI(navigationType2);
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, InterfaceC2014e interfaceC2014e) {
                        return emit((NavigationType) obj2, (InterfaceC2014e<? super C20221e0>) interfaceC2014e);
                    }
                };
                this.label = 1;
                if (navigationType.mo1397a(interfaceC2028e, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationActivity$observePoiResults$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationActivity$observePoiResults$1", m71961f = "NavigationActivity.kt", m71962l = {326}, m71963m = "invokeSuspend")
    public static final class C121891 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C121891(InterfaceC2014e<? super C121891> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationActivity.this.new C121891(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C121891) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<PoiItem>> poiSearchResults = NavigationActivity.this.getViewModel().getPoiSearchResults();
                final NavigationActivity navigationActivity = NavigationActivity.this;
                InterfaceC2028e<? super List<PoiItem>> interfaceC2028e = new InterfaceC2028e() { // from class: com.zijun.baidu.ui.navigation.NavigationActivity.observePoiResults.1.1
                    public final Object emit(List<PoiItem> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        SearchField value = navigationActivity.getViewModel().getCurrentSearchField().getValue();
                        SearchField searchField = SearchField.START;
                        NavigationActivity navigationActivity2 = navigationActivity;
                        navigationActivity.updatePoiListDisplay(value == searchField ? navigationActivity2.getMBind().f83976E.getText().toString() : navigationActivity2.getMBind().f83975D.getText().toString());
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, InterfaceC2014e interfaceC2014e) {
                        return emit((List<PoiItem>) obj2, (InterfaceC2014e<? super C20221e0>) interfaceC2014e);
                    }
                };
                this.label = 1;
                if (poiSearchResults.mo1397a(interfaceC2028e, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationActivity$observePoiResults$2 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationActivity$observePoiResults$2", m71961f = "NavigationActivity.kt", m71962l = {339}, m71963m = "invokeSuspend")
    public static final class C121902 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C121902(InterfaceC2014e<? super C121902> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationActivity.this.new C121902(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C121902) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<PoiItem>> historyList = NavigationActivity.this.getViewModel().getHistoryList();
                final NavigationActivity navigationActivity = NavigationActivity.this;
                InterfaceC2028e<? super List<PoiItem>> interfaceC2028e = new InterfaceC2028e() { // from class: com.zijun.baidu.ui.navigation.NavigationActivity.observePoiResults.2.1
                    public final Object emit(List<PoiItem> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        SearchField value = navigationActivity.getViewModel().getCurrentSearchField().getValue();
                        SearchField searchField = SearchField.START;
                        NavigationActivity navigationActivity2 = navigationActivity;
                        navigationActivity.updatePoiListDisplay(value == searchField ? navigationActivity2.getMBind().f83976E.getText().toString() : navigationActivity2.getMBind().f83975D.getText().toString());
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, InterfaceC2014e interfaceC2014e) {
                        return emit((List<PoiItem>) obj2, (InterfaceC2014e<? super C20221e0>) interfaceC2014e);
                    }
                };
                this.label = 1;
                if (historyList.mo1397a(interfaceC2028e, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationActivity$observeRouteResults$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationActivity$observeRouteResults$1", m71961f = "NavigationActivity.kt", m71962l = {365}, m71963m = "invokeSuspend")
    public static final class C121911 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C121911(InterfaceC2014e<? super C121911> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationActivity.this.new C121911(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C121911) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<BikingRouteLine> bikeRouteLine = NavigationActivity.this.getViewModel().getBikeRouteLine();
                final NavigationActivity navigationActivity = NavigationActivity.this;
                InterfaceC2028e<? super BikingRouteLine> interfaceC2028e = new InterfaceC2028e() { // from class: com.zijun.baidu.ui.navigation.NavigationActivity.observeRouteResults.1.1
                    public final Object emit(BikingRouteLine bikingRouteLine, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        if (bikingRouteLine != null) {
                            navigationActivity.drawBikeRoute(bikingRouteLine);
                        }
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, InterfaceC2014e interfaceC2014e) {
                        return emit((BikingRouteLine) obj2, (InterfaceC2014e<? super C20221e0>) interfaceC2014e);
                    }
                };
                this.label = 1;
                if (bikeRouteLine.mo1397a(interfaceC2028e, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationActivity$observeRouteResults$2 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationActivity$observeRouteResults$2", m71961f = "NavigationActivity.kt", m71962l = {371}, m71963m = "invokeSuspend")
    public static final class C121922 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C121922(InterfaceC2014e<? super C121922> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationActivity.this.new C121922(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C121922) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<WalkingRouteLine> walkRouteLine = NavigationActivity.this.getViewModel().getWalkRouteLine();
                final NavigationActivity navigationActivity = NavigationActivity.this;
                InterfaceC2028e<? super WalkingRouteLine> interfaceC2028e = new InterfaceC2028e() { // from class: com.zijun.baidu.ui.navigation.NavigationActivity.observeRouteResults.2.1
                    public final Object emit(WalkingRouteLine walkingRouteLine, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        if (walkingRouteLine != null) {
                            navigationActivity.drawWalkRoute(walkingRouteLine);
                        }
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, InterfaceC2014e interfaceC2014e) {
                        return emit((WalkingRouteLine) obj2, (InterfaceC2014e<? super C20221e0>) interfaceC2014e);
                    }
                };
                this.label = 1;
                if (walkRouteLine.mo1397a(interfaceC2028e, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationActivity$observeRouteResults$3 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationActivity$observeRouteResults$3", m71961f = "NavigationActivity.kt", m71962l = {377}, m71963m = "invokeSuspend")
    public static final class C121933 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C121933(InterfaceC2014e<? super C121933> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationActivity.this.new C121933(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C121933) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<DrivingRouteLine> driveRouteLine = NavigationActivity.this.getViewModel().getDriveRouteLine();
                final NavigationActivity navigationActivity = NavigationActivity.this;
                InterfaceC2028e<? super DrivingRouteLine> interfaceC2028e = new InterfaceC2028e() { // from class: com.zijun.baidu.ui.navigation.NavigationActivity.observeRouteResults.3.1
                    public final Object emit(DrivingRouteLine drivingRouteLine, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        if (drivingRouteLine != null) {
                            navigationActivity.drawDriveRoute(drivingRouteLine);
                        }
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, InterfaceC2014e interfaceC2014e) {
                        return emit((DrivingRouteLine) obj2, (InterfaceC2014e<? super C20221e0>) interfaceC2014e);
                    }
                };
                this.label = 1;
                if (driveRouteLine.mo1397a(interfaceC2028e, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationActivity$observeUiEvents$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationActivity$observeUiEvents$1", m71961f = "NavigationActivity.kt", m71962l = {388}, m71963m = "invokeSuspend")
    public static final class C121941 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C121941(InterfaceC2014e<? super C121941> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationActivity.this.new C121941(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C121941) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<NavigationViewModel.UiEvent> uiEvents = NavigationActivity.this.getViewModel().getUiEvents();
                final NavigationActivity navigationActivity = NavigationActivity.this;
                InterfaceC2028e<? super NavigationViewModel.UiEvent> interfaceC2028e = new InterfaceC2028e() { // from class: com.zijun.baidu.ui.navigation.NavigationActivity.observeUiEvents.1.1
                    public final Object emit(NavigationViewModel.UiEvent uiEvent, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        navigationActivity.handleUiEvent(uiEvent);
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, InterfaceC2014e interfaceC2014e) {
                        return emit((NavigationViewModel.UiEvent) obj2, (InterfaceC2014e<? super C20221e0>) interfaceC2014e);
                    }
                };
                this.label = 1;
                if (uiEvents.mo1397a(interfaceC2028e, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: A */
    public static void m66783A(NavigationActivity navigationActivity, View view) {
        navigationActivity.finish();
    }

    /* JADX INFO: renamed from: B */
    public static boolean m66784B(NavigationActivity navigationActivity, MessageDialog messageDialog, View view) {
        navigationActivity.requestNavigationPermissions();
        return false;
    }

    /* JADX INFO: renamed from: C */
    public static boolean m66785C(NavigationActivity navigationActivity, MessageDialog messageDialog, View view) {
        InterfaceC18152a interfaceC18152a = navigationActivity.deviceNavController;
        if (interfaceC18152a != null) {
            interfaceC18152a.mo70760c(0);
        }
        navigationActivity.getViewModel().startNavigation(0);
        return false;
    }

    /* JADX INFO: renamed from: D */
    public static int m66786D(PoiItem poiItem, int i10) {
        poiItem.getClass();
        return R$layout.item_poi;
    }

    /* JADX INFO: renamed from: E */
    public static void m66787E(NavigationActivity navigationActivity, View view) {
        navigationActivity.hidePoiView();
    }

    /* JADX INFO: renamed from: F */
    public static C20221e0 m66788F(C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        PoiItem poiItem = (PoiItem) aVar.m93082k();
        AbstractC15751c abstractC15751c = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC15751c.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC15751c)) {
                    objInvoke = null;
                }
                AbstractC15751c abstractC15751c2 = (AbstractC15751c) objInvoke;
                aVar.m93086o(abstractC15751c2);
                abstractC15751c = abstractC15751c2;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC15751c = (AbstractC15751c) (interfaceC18964aM93084m instanceof AbstractC15751c ? interfaceC18964aM93084m : null);
        }
        if (abstractC15751c != null) {
            abstractC15751c.f83999D.setText(poiItem.getName());
            abstractC15751c.f83998C.setText(poiItem.getAddress());
            boolean zIsHistory = poiItem.isHistory();
            ImageView imageView = abstractC15751c.f83996A;
            if (zIsHistory) {
                imageView.setImageResource(R.drawable.ic_menu_recent_history);
            } else {
                imageView.setImageResource(R.drawable.ic_dialog_map);
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: G */
    public static void m66789G(NavigationActivity navigationActivity, View view) {
        navigationActivity.getViewModel().switchNavigationType(NavigationType.WALK);
    }

    /* JADX INFO: renamed from: H */
    public static C20221e0 m66790H(final NavigationActivity navigationActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: com.zijun.baidu.ui.navigation.m
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(NavigationActivity.m66786D((PoiItem) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(PoiItem.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(PoiItem.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(PoiItem.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: com.zijun.baidu.ui.navigation.n
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return NavigationActivity.m66788F((C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R$id.poi_item, new InterfaceC16571p() { // from class: com.zijun.baidu.ui.navigation.o
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return NavigationActivity.m66798Q(this.f69415a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: I */
    public static void m66791I(NavigationActivity navigationActivity, View view) {
        navigationActivity.getViewModel().onStartNavigationClicked();
    }

    /* JADX INFO: renamed from: J */
    public static C20221e0 m66792J(NavigationActivity navigationActivity) {
        DriveNaviEngineCoordinator.INSTANCE.preWarm(navigationActivity.getApplicationContext());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: K */
    public static void m66793K(NavigationActivity navigationActivity, View view, boolean z10) {
        if (z10) {
            navigationActivity.getViewModel().setCurrentSearchField(SearchField.START);
            navigationActivity.updatePoiListDisplay(navigationActivity.getMBind().f83976E.getText().toString());
        }
    }

    /* JADX INFO: renamed from: M */
    public static boolean m66794M(NavigationActivity navigationActivity, MessageDialog messageDialog, View view) {
        InterfaceC18152a interfaceC18152a = navigationActivity.deviceNavController;
        if (interfaceC18152a != null) {
            interfaceC18152a.mo70760c(1);
        }
        navigationActivity.getViewModel().startNavigation(1);
        return false;
    }

    /* JADX INFO: renamed from: N */
    public static void m66795N(NavigationActivity navigationActivity, View view) {
        navigationActivity.getViewModel().setCurrentSearchField(SearchField.START);
        navigationActivity.updatePoiListDisplay(navigationActivity.getMBind().f83976E.getText().toString());
    }

    /* JADX INFO: renamed from: O */
    public static void m66796O(NavigationActivity navigationActivity, View view) {
        navigationActivity.getViewModel().switchNavigationType(NavigationType.DRIVE);
    }

    /* JADX INFO: renamed from: P */
    public static void m66797P(NavigationActivity navigationActivity, View view) {
        navigationActivity.getViewModel().switchNavigationType(NavigationType.BIKE);
    }

    /* JADX INFO: renamed from: Q */
    public static C20221e0 m66798Q(NavigationActivity navigationActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        navigationActivity.getViewModel().onPoiItemClicked((PoiItem) aVar.m93082k());
        return C20221e0.f100007a;
    }

    private final void checkPermissions() {
        XXPermissions.with(this).permission(Permission.ACCESS_FINE_LOCATION, Permission.ACCESS_COARSE_LOCATION, Permission.RECORD_AUDIO, Permission.READ_MEDIA_IMAGES).request(new OnPermissionCallback() { // from class: com.zijun.baidu.ui.navigation.NavigationActivity.checkPermissions.1
            @Override // com.hjq.permissions.OnPermissionCallback
            public void onDenied(List<String> list, boolean z10) {
                list.getClass();
                NavigationActivity.this.notifyLocationPermissionState();
                NavigationActivity.this.showDeniedPermissionTip(list);
            }

            @Override // com.hjq.permissions.OnPermissionCallback
            public void onGranted(List<String> list, boolean z10) {
                list.getClass();
                NavigationActivity.this.notifyLocationPermissionState();
                if (z10) {
                    return;
                }
                NavigationActivity navigationActivity = NavigationActivity.this;
                navigationActivity.showDeniedPermissionTip(navigationActivity.collectDeniedRequestedPermissions());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> collectDeniedRequestedPermissions() {
        List listM97728o = C20803r.m97728o(Permission.ACCESS_FINE_LOCATION, Permission.ACCESS_COARSE_LOCATION, Permission.RECORD_AUDIO, Permission.READ_MEDIA_IMAGES);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM97728o) {
            if (!XXPermissions.isGrantedPermissions(this, (String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void drawBikeRoute(BikingRouteLine bikingRouteLine) {
        BaiduMap baiduMap = this.mBaiduMap;
        BaiduMap baiduMap2 = null;
        if (baiduMap == null) {
            C15526s.m79949m("mBaiduMap");
            baiduMap = null;
        }
        baiduMap.clear();
        BaiduMap baiduMap3 = this.mBaiduMap;
        if (baiduMap3 == null) {
            C15526s.m79949m("mBaiduMap");
        } else {
            baiduMap2 = baiduMap3;
        }
        BikingRouteOverlay bikingRouteOverlay = new BikingRouteOverlay(baiduMap2);
        bikingRouteOverlay.setData(bikingRouteLine);
        bikingRouteOverlay.addToMap();
        bikingRouteOverlay.zoomToSpan();
        C15836a.f84054a.m80962q(getTAG()).mo80953a("绘制骑行路线完成", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void drawDriveRoute(DrivingRouteLine drivingRouteLine) {
        BaiduMap baiduMap = this.mBaiduMap;
        BaiduMap baiduMap2 = null;
        if (baiduMap == null) {
            C15526s.m79949m("mBaiduMap");
            baiduMap = null;
        }
        baiduMap.clear();
        BaiduMap baiduMap3 = this.mBaiduMap;
        if (baiduMap3 == null) {
            C15526s.m79949m("mBaiduMap");
        } else {
            baiduMap2 = baiduMap3;
        }
        DrivingRouteOverlay drivingRouteOverlay = new DrivingRouteOverlay(baiduMap2);
        drivingRouteOverlay.setData(drivingRouteLine);
        drivingRouteOverlay.addToMap();
        drivingRouteOverlay.zoomToSpan();
        C15836a.f84054a.m80962q(getTAG()).mo80953a("绘制驾车路线预览完成", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void drawWalkRoute(WalkingRouteLine walkingRouteLine) {
        BaiduMap baiduMap = this.mBaiduMap;
        BaiduMap baiduMap2 = null;
        if (baiduMap == null) {
            C15526s.m79949m("mBaiduMap");
            baiduMap = null;
        }
        baiduMap.clear();
        BaiduMap baiduMap3 = this.mBaiduMap;
        if (baiduMap3 == null) {
            C15526s.m79949m("mBaiduMap");
        } else {
            baiduMap2 = baiduMap3;
        }
        WalkingRouteOverlay walkingRouteOverlay = new WalkingRouteOverlay(baiduMap2);
        walkingRouteOverlay.setData(walkingRouteLine);
        walkingRouteOverlay.addToMap();
        walkingRouteOverlay.zoomToSpan();
        C15836a.f84054a.m80962q(getTAG()).mo80953a("绘制步行路线完成", new Object[0]);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final String getPermissionDisplayName(String str) {
        switch (str.hashCode()) {
            case -1888586689:
                if (!str.equals(Permission.ACCESS_FINE_LOCATION)) {
                    return null;
                }
                break;
            case -63024214:
                if (!str.equals(Permission.ACCESS_COARSE_LOCATION)) {
                    return null;
                }
                break;
            case 175802396:
                if (str.equals(Permission.READ_MEDIA_IMAGES)) {
                    return getString(R$string.navigation_permission_name_photos);
                }
                return null;
            case 1831139720:
                if (str.equals(Permission.RECORD_AUDIO)) {
                    return getString(R$string.navigation_permission_name_microphone);
                }
                return null;
            default:
                return null;
        }
        return getString(R$string.navigation_permission_name_location);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavigationViewModel getViewModel() {
        return (NavigationViewModel) this.viewModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleUiEvent(NavigationViewModel.UiEvent uiEvent) {
        if (uiEvent instanceof NavigationViewModel.UiEvent.ShowToast) {
            PopTip.show(((NavigationViewModel.UiEvent.ShowToast) uiEvent).getMessage());
            return;
        }
        if (uiEvent instanceof NavigationViewModel.UiEvent.ShowError) {
            PopTip.show(((NavigationViewModel.UiEvent.ShowError) uiEvent).getMessage()).iconError();
            return;
        }
        if (C15526s.m79938b(uiEvent, NavigationViewModel.UiEvent.RequestPermissions.INSTANCE)) {
            requestNavigationPermissions();
            return;
        }
        if (C15526s.m79938b(uiEvent, NavigationViewModel.UiEvent.ShowPermissionDialog.INSTANCE)) {
            showPermissionDialog();
            return;
        }
        if (uiEvent instanceof NavigationViewModel.UiEvent.NavigateToGuide) {
            NavigationViewModel.UiEvent.NavigateToGuide navigateToGuide = (NavigationViewModel.UiEvent.NavigateToGuide) uiEvent;
            navigateToGuideActivity(navigateToGuide.getNaviType(), navigateToGuide.getNaviMode());
            return;
        }
        if (C15526s.m79938b(uiEvent, NavigationViewModel.UiEvent.ShowNaviModeDialog.INSTANCE)) {
            showNaviModeDialog();
            return;
        }
        if (C15526s.m79938b(uiEvent, NavigationViewModel.UiEvent.HideKeyboard.INSTANCE)) {
            hideKeyboard();
            return;
        }
        if (uiEvent instanceof NavigationViewModel.UiEvent.UpdateMapRoute) {
            return;
        }
        if (uiEvent instanceof NavigationViewModel.UiEvent.ZoomMapToLocation) {
            NavigationViewModel.UiEvent.ZoomMapToLocation zoomMapToLocation = (NavigationViewModel.UiEvent.ZoomMapToLocation) uiEvent;
            zoomToLocation(zoomMapToLocation.getLatLng(), zoomMapToLocation.getZoom());
        } else if (C15526s.m79938b(uiEvent, NavigationViewModel.UiEvent.ShowPoiView.INSTANCE)) {
            showPoiView();
        } else if (C15526s.m79938b(uiEvent, NavigationViewModel.UiEvent.HidePoiView.INSTANCE)) {
            hidePoiView();
        } else {
            C16666h.m83504a();
        }
    }

    private final void hideKeyboard() {
        Object systemService = getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            View currentFocus = getCurrentFocus();
            inputMethodManager.hideSoftInputFromWindow(currentFocus != null ? currentFocus.getWindowToken() : null, 2);
        }
    }

    private final void hidePoiView() {
        getMBind().f83984M.setVisibility(8);
        getMBind().f83985N.setVisibility(0);
        getMBind().f83973B.setVisibility(8);
        hideKeyboard();
    }

    private final void initMapView() {
        MapView mapView = getMBind().f83986O;
        mapView.getClass();
        this.mMapView = mapView;
        BaiduMap baiduMap = null;
        if (mapView == null) {
            C15526s.m79949m("mMapView");
            mapView = null;
        }
        BaiduMap map = mapView.getMap();
        map.getClass();
        this.mBaiduMap = map;
        if (map == null) {
            C15526s.m79949m("mBaiduMap");
        } else {
            baiduMap = map;
        }
        baiduMap.setMyLocationEnabled(true);
        C15836a.f84054a.m80962q(getTAG()).mo80953a("地图初始化完成", new Object[0]);
    }

    private final void navigateToGuideActivity(NavigationType navigationType, int i10) {
        Intent intent;
        InterfaceC18152a interfaceC18152a = this.deviceNavController;
        if (interfaceC18152a != null) {
            interfaceC18152a.mo70758a(navigationType.getValue());
        }
        C15836a.f84054a.m80962q(getTAG()).mo80953a("设置导航类型: %s (值: %d)", navigationType.name(), Integer.valueOf(navigationType.getValue()));
        int i11 = WhenMappings.$EnumSwitchMapping$0[navigationType.ordinal()];
        if (i11 == 1) {
            intent = new Intent(this, (Class<?>) WNaviGuideActivity.class);
        } else if (i11 == 2) {
            intent = new Intent(this, (Class<?>) BNaviGuideActivity.class);
        } else {
            if (i11 != 3) {
                C16666h.m83504a();
                return;
            }
            intent = new Intent(this, (Class<?>) DNaviGuideActivity.class);
        }
        intent.putExtra("navi_mode", i10);
        intent.putExtra("navi_type", navigationType.getValue());
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyLocationPermissionState() {
        getViewModel().onPermissionResult(XXPermissions.isGrantedPermissions(this, Permission.ACCESS_FINE_LOCATION));
    }

    private final void observeLocationData() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C121851(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C121862(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C121873(null), 3, null);
    }

    private final void observeNavigationType() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C121881(null), 3, null);
    }

    private final void observePoiResults() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C121891(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C121902(null), 3, null);
    }

    private final void observeRouteResults() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C121911(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C121922(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C121933(null), 3, null);
    }

    private final void observeUiEvents() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C121941(null), 3, null);
    }

    private final void observeViewModel() {
        observeLocationData();
        observeNavigationType();
        observePoiResults();
        observeRouteResults();
        observeUiEvents();
    }

    private final void requestNavigationPermissions() {
        XXPermissions.with(this).permission(Permission.ACCESS_FINE_LOCATION, Permission.ACCESS_COARSE_LOCATION).request(new OnPermissionCallback() { // from class: com.zijun.baidu.ui.navigation.NavigationActivity.requestNavigationPermissions.1
            @Override // com.hjq.permissions.OnPermissionCallback
            public void onDenied(List<String> list, boolean z10) {
                list.getClass();
                PopTip.show(NavigationActivity.this.getString(R$string.navigation_location_permission_required)).iconError();
            }

            @Override // com.hjq.permissions.OnPermissionCallback
            public void onGranted(List<String> list, boolean z10) {
                list.getClass();
                if (z10) {
                    PopTip.show(NavigationActivity.this.getString(R$string.navigation_location_permission_granted));
                    NavigationActivity.this.getViewModel().onPermissionResult(true);
                }
            }
        });
    }

    private final void setupNavigationTypeUI() {
        getMBind().f83983L.setOnClickListener(new View.OnClickListener() { // from class: com.zijun.baidu.ui.navigation.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigationActivity.m66789G(this.f69419a, view);
            }
        });
        getMBind().f83981J.setOnClickListener(new View.OnClickListener() { // from class: com.zijun.baidu.ui.navigation.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigationActivity.m66797P(this.f69420a, view);
            }
        });
        getMBind().f83982K.setOnClickListener(new View.OnClickListener() { // from class: com.zijun.baidu.ui.navigation.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigationActivity.m66796O(this.f69421a, view);
            }
        });
        getMBind().f83974C.setOnClickListener(new View.OnClickListener() { // from class: com.zijun.baidu.ui.navigation.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigationActivity.m66791I(this.f69422a, view);
            }
        });
    }

    private final void setupPoiRecyclerView() {
        RecyclerView recyclerView = getMBind().f83987P;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), new InterfaceC16571p() { // from class: com.zijun.baidu.ui.navigation.r
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return NavigationActivity.m66790H(this.f69418a, (C19275e) obj, (RecyclerView) obj2);
            }
        }).m93064a0(C20803r.m97725l());
        getMBind().f83987P.addItemDecoration(new C1164i(this, 1));
    }

    private final void setupSearchUI() {
        getMBind().f83976E.setOnClickListener(new View.OnClickListener() { // from class: com.zijun.baidu.ui.navigation.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigationActivity.m66795N(this.f69424a, view);
            }
        });
        getMBind().f83975D.setOnClickListener(new View.OnClickListener() { // from class: com.zijun.baidu.ui.navigation.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigationActivity.m66800y(this.f69409a, view);
            }
        });
        getMBind().f83976E.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.zijun.baidu.ui.navigation.h
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                NavigationActivity.m66793K(this.f69410a, view, z10);
            }
        });
        getMBind().f83975D.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.zijun.baidu.ui.navigation.i
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                NavigationActivity.m66799x(this.f69411a, view, z10);
            }
        });
        getMBind().f83976E.addTextChangedListener(new TextWatcher() { // from class: com.zijun.baidu.ui.navigation.NavigationActivity.setupSearchUI.5
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
                String strValueOf = String.valueOf(charSequence);
                NavigationActivity.this.getViewModel().searchPoi(strValueOf);
                NavigationActivity.this.updatePoiListDisplay(strValueOf);
            }
        });
        getMBind().f83975D.addTextChangedListener(new TextWatcher() { // from class: com.zijun.baidu.ui.navigation.NavigationActivity.setupSearchUI.6
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
                String strValueOf = String.valueOf(charSequence);
                NavigationActivity.this.getViewModel().searchPoi(strValueOf);
                NavigationActivity.this.updatePoiListDisplay(strValueOf);
            }
        });
        getMBind().f83980I.setOnClickListener(new View.OnClickListener() { // from class: com.zijun.baidu.ui.navigation.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigationActivity.m66801z(this.f69412a, view);
            }
        });
        getMBind().f83973B.setOnClickListener(new View.OnClickListener() { // from class: com.zijun.baidu.ui.navigation.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigationActivity.m66787E(this.f69413a, view);
            }
        });
        getMBind().f83972A.setOnClickListener(new View.OnClickListener() { // from class: com.zijun.baidu.ui.navigation.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigationActivity.m66783A(this.f69414a, view);
            }
        });
    }

    private final void setupUI() {
        setupSearchUI();
        setupNavigationTypeUI();
        setupPoiRecyclerView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDeniedPermissionTip(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            String permissionDisplayName = getPermissionDisplayName((String) it.next());
            if (permissionDisplayName != null) {
                arrayList.add(permissionDisplayName);
            }
        }
        Set setM97519H0 = C20771a0.m97519H0(arrayList);
        if (setM97519H0.isEmpty()) {
            return;
        }
        PopTip.show(getString(R$string.navigation_permission_denied_template, C20771a0.m97542h0(setM97519H0, "、", null, null, 0, null, null, 62, null))).iconError();
    }

    private final void showNaviModeDialog() {
        MessageDialog.build().setTitle(getString(R$string.navigation_mode_type)).setMessage(getString(R$string.navigation_mode_select_prompt)).setOkButton(getString(R$string.navigation_map_mode), new OnDialogButtonClickListener() { // from class: com.zijun.baidu.ui.navigation.f
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return NavigationActivity.m66794M(this.f69408a, (MessageDialog) baseDialog, view);
            }
        }).setCancelButton(getString(R$string.navigation_text_mode), new OnDialogButtonClickListener() { // from class: com.zijun.baidu.ui.navigation.p
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return NavigationActivity.m66785C(this.f69416a, (MessageDialog) baseDialog, view);
            }
        }).show();
    }

    private final void showPermissionDialog() {
        MessageDialog.build().setTitle(getString(R$string.location_permission_explanation)).setMessage(getString(R$string.location_permission_explanation_detail)).setOkButton(getString(R$string.common_confirm), new OnDialogButtonClickListener() { // from class: com.zijun.baidu.ui.navigation.w
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return NavigationActivity.m66784B(this.f69423a, (MessageDialog) baseDialog, view);
            }
        }).show();
    }

    private final void showPoiView() {
        getMBind().f83984M.setVisibility(0);
        getMBind().f83985N.setVisibility(8);
        getMBind().f83973B.setVisibility(0);
    }

    private final void updateMyLocation(LocationInfo locationInfo) {
        MyLocationData myLocationDataBuild = new MyLocationData.Builder().latitude(locationInfo.getLatLng().latitude).longitude(locationInfo.getLatLng().longitude).build();
        BaiduMap baiduMap = this.mBaiduMap;
        BaiduMap baiduMap2 = null;
        if (baiduMap == null) {
            C15526s.m79949m("mBaiduMap");
            baiduMap = null;
        }
        baiduMap.setMyLocationData(myLocationDataBuild);
        BaiduMap baiduMap3 = this.mBaiduMap;
        if (baiduMap3 == null) {
            C15526s.m79949m("mBaiduMap");
        } else {
            baiduMap2 = baiduMap3;
        }
        baiduMap2.setMapStatus(MapStatusUpdateFactory.newLatLng(locationInfo.getLatLng()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateNavigationTypeUI(NavigationType navigationType) {
        getMBind().f83983L.setBackground(null);
        getMBind().f83981J.setBackground(null);
        getMBind().f83982K.setBackground(null);
        getMBind().f83991T.setTextColor(-16777216);
        getMBind().f83989R.setTextColor(-16777216);
        getMBind().f83990S.setTextColor(-16777216);
        getMBind().f83979H.setBackgroundResource(R$mipmap.icon_walk);
        getMBind().f83977F.setBackgroundResource(R$mipmap.icon_bike);
        getMBind().f83978G.setBackgroundResource(R$mipmap.icon_car);
        int i10 = WhenMappings.$EnumSwitchMapping$0[navigationType.ordinal()];
        if (i10 == 1) {
            getMBind().f83983L.setBackgroundResource(R$mipmap.bg_navi_select);
            getMBind().f83991T.setTextColor(-1);
            getMBind().f83979H.setBackgroundResource(R$mipmap.icon_walk_white);
        } else if (i10 == 2) {
            getMBind().f83981J.setBackgroundResource(R$mipmap.bg_navi_select);
            getMBind().f83989R.setTextColor(-1);
            getMBind().f83977F.setBackgroundResource(R$mipmap.icon_bike_white);
        } else {
            if (i10 != 3) {
                C16666h.m83504a();
                return;
            }
            getMBind().f83982K.setBackgroundResource(R$mipmap.bg_navi_select);
            getMBind().f83990S.setTextColor(-1);
            getMBind().f83978G.setBackgroundResource(R$mipmap.icon_car_white);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updatePoiListDisplay(String str) {
        List<PoiItem> displayPoiList = getViewModel().getDisplayPoiList(str);
        RecyclerView recyclerView = getMBind().f83987P;
        recyclerView.getClass();
        C1571b.m8230o(recyclerView, displayPoiList);
        C15836a.f84054a.m80962q(getTAG()).mo80953a("更新POI列表: " + displayPoiList.size() + " 条, 关键词: " + str, new Object[0]);
    }

    /* JADX INFO: renamed from: x */
    public static void m66799x(NavigationActivity navigationActivity, View view, boolean z10) {
        if (z10) {
            navigationActivity.getViewModel().setCurrentSearchField(SearchField.END);
            navigationActivity.updatePoiListDisplay(navigationActivity.getMBind().f83975D.getText().toString());
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m66800y(NavigationActivity navigationActivity, View view) {
        navigationActivity.getViewModel().setCurrentSearchField(SearchField.END);
        navigationActivity.updatePoiListDisplay(navigationActivity.getMBind().f83975D.getText().toString());
    }

    /* JADX INFO: renamed from: z */
    public static void m66801z(NavigationActivity navigationActivity, View view) {
        navigationActivity.getViewModel().swapStartEndPoints();
    }

    private final void zoomToLocation(LatLng latLng, float f10) {
        MapStatusUpdate mapStatusUpdateNewLatLngZoom = MapStatusUpdateFactory.newLatLngZoom(latLng, f10);
        BaiduMap baiduMap = this.mBaiduMap;
        if (baiduMap == null) {
            C15526s.m79949m("mBaiduMap");
            baiduMap = null;
        }
        baiduMap.animateMapStatus(mapStatusUpdateNewLatLngZoom);
    }

    @Override // com.zijun.baidu.base.BaiduBaseActivity
    public int getLayoutID() {
        return R$layout.activity_navigation;
    }

    @Override // com.zijun.baidu.base.BaiduBaseActivity
    public void init() {
        BaiduContextProvider.INSTANCE.init(this);
        C19685a.m94166e(this, 0, Boolean.TRUE, 1, null);
        getWindow().addFlags(128);
        View viewM4557s = getMBind().m4557s();
        viewM4557s.getClass();
        NavBarInsetKt.applyNavBarInset(viewM4557s);
        Companion.triggerDriveEnginePreWarmForTest(new InterfaceC16556a() { // from class: com.zijun.baidu.ui.navigation.q
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return NavigationActivity.m66792J(this.f69417a);
            }
        });
        initMapView();
        setupUI();
        observeViewModel();
        if (XXPermissions.isGrantedPermissions(this, Permission.ACCESS_FINE_LOCATION)) {
            C15836a.f84054a.m80962q(getTAG()).mo80953a("权限已授予，立即初始化定位", new Object[0]);
            getViewModel().initLocation();
        }
        checkPermissions();
        InterfaceC18152a interfaceC18152a = this.deviceNavController;
        if (interfaceC18152a != null) {
            interfaceC18152a.mo70763f((byte) 1);
        }
        InterfaceC18152a interfaceC18152a2 = this.deviceNavController;
        if (interfaceC18152a2 != null) {
            interfaceC18152a2.mo70759b(1);
        }
        getViewModel().initTTS(this);
        C15836a.f84054a.m80962q(getTAG()).mo80953a("NavigationActivity 初始化完成", new Object[0]);
    }

    @Override // com.zijun.baidu.base.BaiduBaseActivity, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C15836a.f84054a.m80962q(getTAG()).mo80953a("onDestroy", new Object[0]);
        getViewModel().cleanup();
        MapView mapView = this.mMapView;
        if (mapView == null) {
            C15526s.m79949m("mMapView");
            mapView = null;
        }
        mapView.onDestroy();
        InterfaceC18152a interfaceC18152a = this.deviceNavController;
        if (interfaceC18152a != null) {
            interfaceC18152a.mo70759b(0);
        }
        InterfaceC18152a interfaceC18152a2 = this.deviceNavController;
        if (interfaceC18152a2 != null) {
            interfaceC18152a2.mo70763f((byte) 0);
        }
        if (this.mBind != 0) {
            getMBind().m4550K();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        MapView mapView = this.mMapView;
        if (mapView == null) {
            C15526s.m79949m("mMapView");
            mapView = null;
        }
        mapView.onPause();
        C15836a.f84054a.m80962q(getTAG()).mo80953a("onPause", new Object[0]);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        MapView mapView = this.mMapView;
        if (mapView == null) {
            C15526s.m79949m("mMapView");
            mapView = null;
        }
        mapView.onResume();
        C15836a.f84054a.m80962q(getTAG()).mo80953a("onResume", new Object[0]);
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        public final void triggerDriveEnginePreWarmForTest(InterfaceC16556a<C20221e0> interfaceC16556a) {
            interfaceC16556a.getClass();
            interfaceC16556a.invoke();
        }

        private Companion() {
        }
    }
}
