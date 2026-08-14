package com.example.art_gallery.googlemap;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;

import android.Manifest;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;

import com.example.art_gallery.MainActivity;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.example.art_gallery.databinding.ActivityMyLocationBinding;
import com.example.art_gallery.R;
import com.google.android.gms.maps.model.PolylineOptions;

import java.io.IOException;
import java.util.List;

public class MyLocationActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private ActivityMyLocationBinding binding;

    LocationManager locationManager;

    public final int  REQUEST_LOCATION_SERVICE_CODE = 999;

    double latitude, longitude;

    String address;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityMyLocationBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Obtain the SupportMapFragment and get notified when the map is ready to be used.
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);

        locationManager = (LocationManager) getSystemService(LOCATION_SERVICE);

        if(ActivityCompat.checkSelfPermission(MyLocationActivity.this,Manifest.permission.ACCESS_FINE_LOCATION)
           != PackageManager.PERMISSION_GRANTED)
        {
            ActivityCompat.requestPermissions(MyLocationActivity.this, new String[]
                    {Manifest.permission.ACCESS_FINE_LOCATION},REQUEST_LOCATION_SERVICE_CODE);
        }

        else if(ActivityCompat.checkSelfPermission(MyLocationActivity.this, Manifest.permission.ACCESS_COARSE_LOCATION)
               != PackageManager.PERMISSION_GRANTED)
        {
            ActivityCompat.requestPermissions(MyLocationActivity.this, new String[]
                    {Manifest.permission.ACCESS_COARSE_LOCATION},REQUEST_LOCATION_SERVICE_CODE);
        }

        if(locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER))
        {
            locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 5000, 10,
                    new LocationListener() {
                        @Override
                        public void onLocationChanged(@NonNull Location location) {
                            latitude = location.getLatitude();
                            longitude = location.getLongitude();

                            Geocoder geocoder = new Geocoder(MyLocationActivity.this);
                            try
                            {
                                List<Address> addressList = geocoder.getFromLocation(latitude,longitude,1);
                                address = addressList.get(0).getAddressLine(0)+", "+addressList.get(0).getLocality()+
                                        addressList.get(0).getCountryName();

                                LatLng myCountryLocation = new LatLng(latitude,longitude);
                                mMap.addMarker(new MarkerOptions().position(myCountryLocation).title(address).
                                        icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
                                mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(myCountryLocation,16),5000,
                                        null);
                                Toast.makeText(MyLocationActivity.this,"GPS PROVIDER "+address,Toast.LENGTH_SHORT).
                                        show();
                            }
                            catch (IOException e)
                            {
                                throw new RuntimeException(e);
                            }
                        }
                    });
        }

        else  if(locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER))
        {
            locationManager.requestLocationUpdates(LocationManager.NETWORK_PROVIDER, 5000, 10,
                    new LocationListener() {
                        @Override
                        public void onLocationChanged(@NonNull Location location) {
                            latitude = location.getLatitude();
                            longitude = location.getLongitude();

                            Geocoder geocoder = new Geocoder(MyLocationActivity.this);
                            try
                            {
                                List<Address> addressList = geocoder.getFromLocation(latitude,longitude,1);
                                address = addressList.get(0).getAddressLine(0)+", "+addressList.get(0).getLocality()+
                                        addressList.get(0).getCountryName();

                                LatLng myCountryLocation = new LatLng(latitude,longitude);
                                mMap.addMarker(new MarkerOptions().position(myCountryLocation).title(address).
                                        icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
                                mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(myCountryLocation,16),
                                        5000,null);
                                Toast.makeText(MyLocationActivity.this,"Network Provider "+address,Toast.LENGTH_SHORT)
                                        .show();
                            }
                            catch (IOException e)
                            {
                                throw new RuntimeException(e);
                            }
                        }
                    });
        }
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        if(ActivityCompat.checkSelfPermission(MyLocationActivity.this,
                Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
        || ActivityCompat.checkSelfPermission(MyLocationActivity.this,
                Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED)

        {
            mMap.setMyLocationEnabled(true);
        }

        // Add a marker in Sydney and move the camera
//        LatLng location = new LatLng(20.111408851871193, 77.13020795146872);
//        mMap.addMarker(new MarkerOptions().position(location).title("Patni Chowk"));
////        mMap.moveCamera(CameraUpdateFactory.newLatLng(location));
//        mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(location,20),3000,null);
//
//        // Add circle on map
//        mMap.addCircle(new CircleOptions()
//                .center(location)
//                .radius(50)
//                .strokeWidth(4)
//                .strokeColor(Color.BLUE)
//                .fillColor(0x220000FF));
//
//        LatLng locationTwo  = new LatLng(20.11130575063793, 77.12694972448439);
//        mMap.addMarker(new MarkerOptions().position(locationTwo).title("Patni Commerical"));
//        mMap.addPolyline(new PolylineOptions().add(location,locationTwo).color(Color.BLUE).width(4));
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.map_type,menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        if(item.getItemId() == R.id.mapTypeNormal)
        {
            mMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);
        }
        else if (item.getItemId() == R.id.mapTypeSatellite)
        {
            mMap.setMapType(GoogleMap.MAP_TYPE_SATELLITE);
        }
        else if (item.getItemId() == R.id.mapTypeTerrian)
        {
            mMap.setMapType(GoogleMap.MAP_TYPE_TERRAIN);
        }
        else if (item.getItemId() ==  R.id.mapTypeHybrid)
        {
            mMap.setMapType(GoogleMap.MAP_TYPE_HYBRID);
        }
        else if (item.getItemId() == R.id.mapTypeNone)
        {
            mMap.setMapType(GoogleMap.MAP_TYPE_NONE);
        }

        return true;
    }

}
