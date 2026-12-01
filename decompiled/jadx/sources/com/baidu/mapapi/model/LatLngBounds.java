package com.baidu.mapapi.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class LatLngBounds implements Parcelable {
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new C3842a();

    /* JADX INFO: renamed from: a */
    private LatLng f19266a;
    public final LatLng northeast;
    public final LatLng southwest;

    public LatLngBounds(Parcel parcel) {
        this.northeast = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
        this.southwest = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
    }

    public boolean contains(LatLng latLng) {
        if (latLng == null) {
            return false;
        }
        LatLng latLng2 = this.southwest;
        double d10 = latLng2.latitude;
        LatLng latLng3 = this.northeast;
        double d11 = latLng3.latitude;
        double d12 = latLng2.longitude;
        double d13 = latLng3.longitude;
        double d14 = latLng.latitude;
        double d15 = latLng.longitude;
        return d14 >= d10 && d14 <= d11 && d15 >= d12 && d15 <= d13;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LatLng getCenter() {
        LatLng latLng = this.f19266a;
        if (latLng != null) {
            return latLng;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.northeast);
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.southwest);
        LatLng latLngMc2ll = CoordUtil.mc2ll(new GeoPoint(((geoPointLl2mc.getLatitudeE6() - geoPointLl2mc2.getLatitudeE6()) / 2.0d) + geoPointLl2mc2.getLatitudeE6(), ((geoPointLl2mc.getLongitudeE6() - geoPointLl2mc2.getLongitudeE6()) / 2.0d) + geoPointLl2mc2.getLongitudeE6()));
        this.f19266a = latLngMc2ll;
        return latLngMc2ll;
    }

    public void setCenter(LatLng latLng) {
        this.f19266a = latLng;
    }

    public String toString() {
        return "southwest: " + this.southwest.latitude + ", " + this.southwest.longitude + "\nnortheast: " + this.northeast.latitude + ", " + this.northeast.longitude;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.northeast, i10);
        parcel.writeParcelable(this.southwest, i10);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.model.LatLngBounds$a */
    public static class C3842a implements Parcelable.Creator<LatLngBounds> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LatLngBounds createFromParcel(Parcel parcel) {
            return new LatLngBounds(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LatLngBounds[] newArray(int i10) {
            return new LatLngBounds[i10];
        }
    }

    public LatLngBounds(LatLng latLng, LatLng latLng2) {
        this.northeast = latLng;
        this.southwest = latLng2;
    }

    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private double f19267a;

        /* JADX INFO: renamed from: b */
        private double f19268b;

        /* JADX INFO: renamed from: c */
        private double f19269c;

        /* JADX INFO: renamed from: d */
        private double f19270d;

        /* JADX INFO: renamed from: e */
        private double f19271e;

        /* JADX INFO: renamed from: f */
        private double f19272f;

        /* JADX INFO: renamed from: g */
        private boolean f19273g = true;

        /* JADX INFO: renamed from: a */
        private void m16969a(LatLng latLng) {
            if (latLng == null) {
                return;
            }
            double d10 = latLng.latitude;
            double d11 = latLng.longitude;
            if (d10 < this.f19267a) {
                this.f19267a = d10;
            }
            if (d10 > this.f19268b) {
                this.f19268b = d10;
            }
            if (d11 < 0.0d) {
                if (d11 < this.f19272f) {
                    this.f19272f = d11;
                }
                if (d11 > this.f19271e) {
                    this.f19271e = d11;
                    return;
                }
                return;
            }
            if (d11 < this.f19269c) {
                this.f19269c = d11;
            }
            if (d11 > this.f19270d) {
                this.f19270d = d11;
                if (this.f19269c == 0.0d) {
                    this.f19269c = d11;
                }
            }
            if (d11 == 0.0d) {
                this.f19271e = d11;
            }
        }

        /* JADX INFO: renamed from: b */
        private void m16970b() {
            double d10 = this.f19270d;
            if (d10 > 180.0d) {
                double d11 = d10 - 360.0d;
                this.f19270d = d11;
                double d12 = this.f19269c;
                if (d11 < d12) {
                    this.f19270d = d12;
                    this.f19269c = d11;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        private void m16971c() {
            double d10 = this.f19272f + 360.0d;
            this.f19269c = d10;
            double d11 = this.f19270d;
            if (d10 > d11) {
                this.f19270d = d10;
                this.f19269c = d11;
            }
        }

        public LatLngBounds build() {
            double d10 = this.f19271e;
            if (d10 != 0.0d || this.f19272f != 0.0d) {
                double d11 = this.f19270d;
                if (d11 == 0.0d && this.f19269c == 0.0d) {
                    this.f19270d = d10;
                    this.f19269c = this.f19272f;
                } else if (Math.abs(d11) > 90.0d && Math.abs(this.f19272f) > 90.0d) {
                    m16971c();
                } else if (Math.abs(this.f19270d) >= 90.0d || Math.abs(this.f19272f) >= 90.0d) {
                    m16968a();
                } else {
                    m16971c();
                    m16970b();
                }
            }
            return new LatLngBounds(new LatLng(this.f19268b, this.f19270d), new LatLng(this.f19267a, this.f19269c));
        }

        public Builder include(List<LatLng> list) {
            if (list != null && list.size() != 0) {
                if (list.get(0) != null && this.f19273g) {
                    this.f19273g = false;
                    if (list.get(0).longitude >= 0.0d) {
                        double d10 = list.get(0).longitude;
                        this.f19269c = d10;
                        this.f19270d = d10;
                    } else {
                        double d11 = list.get(0).longitude;
                        this.f19272f = d11;
                        this.f19271e = d11;
                    }
                    double d12 = list.get(0).latitude;
                    this.f19267a = d12;
                    this.f19268b = d12;
                }
                Iterator<LatLng> it = list.iterator();
                while (it.hasNext()) {
                    m16969a(it.next());
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        private void m16968a() {
            if (Math.abs(this.f19270d) + Math.abs(this.f19272f) > 180.0d) {
                m16971c();
            } else {
                m16971c();
                m16970b();
            }
        }

        public Builder include(LatLng latLng) {
            if (latLng == null) {
                return this;
            }
            if (this.f19273g) {
                this.f19273g = false;
                double d10 = latLng.longitude;
                if (d10 >= 0.0d) {
                    this.f19269c = d10;
                    this.f19270d = d10;
                } else {
                    this.f19272f = d10;
                    this.f19271e = d10;
                }
                double d11 = latLng.latitude;
                this.f19267a = d11;
                this.f19268b = d11;
            }
            m16969a(latLng);
            return this;
        }
    }
}
