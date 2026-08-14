package com.example.art_gallery;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.FrameLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;

import com.example.art_gallery.fragment.FavoriteFragment;
import com.example.art_gallery.fragment.HomeFragment;
import com.example.art_gallery.fragment.SearchFragment;
import com.example.art_gallery.fragment.TypesFragment;
import com.example.art_gallery.fragment.UploadFragment;
import com.example.art_gallery.googlemap.MyLocationActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeActivity extends AppCompatActivity implements BottomNavigationView.OnNavigationItemSelectedListener {

    boolean doubleTab = false;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    FrameLayout homeFrameLayout;
    BottomNavigationView homeBottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);


        homeBottomNavigationView = findViewById(R.id.homeBottomNav);
        homeBottomNavigationView.setOnNavigationItemSelectedListener(this);
        homeBottomNavigationView.setSelectedItemId(R.id.homeBottomMenuHome);

        preferences = PreferenceManager.getDefaultSharedPreferences(HomeActivity.this);
        editor = preferences.edit();

        boolean isFirstTime = preferences.getBoolean("isFirstTime",true);
        if(isFirstTime)
        {
            welcome();
        }
    }

    private void welcome() {
        AlertDialog.Builder ad=new AlertDialog.Builder(HomeActivity.this);
        ad.setTitle("Art Gallery");
        ad.setMessage("Welcome to Art Gallery app");
        ad.setPositiveButton("Thank You", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        }).show().create();

        editor.putBoolean("isFirstTime",false).commit();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.home_menu,menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        if(item.getItemId()==R.id.menuHomeMyProfile)
        {
            Intent i=new Intent(HomeActivity.this, MyProfileActivity.class);
            startActivity(i);
        }

        else if(item.getItemId() == R.id.menuHomeEntertainment)
        {
            Intent i= new Intent(HomeActivity.this, EntertainmentActivity.class);
            startActivity(i);
        }

        else if(item.getItemId() == R.id.menuHomeMyLocation)
        {
            Intent i= new Intent(HomeActivity.this, MyLocationActivity.class);
            startActivity(i);
        }

        else if(item.getItemId() == R.id.menuHomeSettings)
        {
            Intent i= new Intent(HomeActivity.this, SettingsActivity.class);
            startActivity(i);
        }

        else if(item.getItemId() == R.id.menuHomeContactUS)
        {
            Intent i= new Intent(HomeActivity.this, SettingsActivity.class);
            startActivity(i);
        }

        else if(item.getItemId() == R.id.menuHomeAboutUs)
        {
            Intent i= new Intent(HomeActivity.this, AboutUsActivity.class);
            startActivity(i);
        }

        else if(item.getItemId() == R.id.menuHomeLogout)
        {
            logout();
        }
        return true;
    }

    private void logout() {
        AlertDialog.Builder ad =new AlertDialog.Builder(HomeActivity.this);
        ad.setTitle("Logout");
        ad.setMessage("Are you want to Logout");
        ad.setPositiveButton("cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        }).show().create();

        ad.setNegativeButton("Logout", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Intent i= new Intent(HomeActivity.this, LoginActivity.class);
                editor.putBoolean("isLogin",false).commit();
                startActivity(i);
                finishAffinity();
            }
        }).show().create();
    }

    @Override
    public void onBackPressed() {
        if(doubleTab)
        {
            finishAffinity();
        }
        else
        {
            Toast.makeText(HomeActivity.this,"Double Tab to exit app",Toast.LENGTH_SHORT).show();
            doubleTab = true;
            Handler h = new Handler();
            h.postDelayed(new Runnable() {
                @Override
                public void run() {
                    doubleTab = false;
                }
            },2000);
        }
    }

    HomeFragment homeFragment = new HomeFragment();
    SearchFragment searchFragment = new SearchFragment();
    UploadFragment uploadFragment = new UploadFragment();
    TypesFragment typesFragment = new TypesFragment();
    FavoriteFragment favoriteFragment = new FavoriteFragment();

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {

        if(item.getItemId() == R.id.homeBottomMenuHome)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFrameLayout,homeFragment).commit();
            setTitle("Home Activity");
        }

        else if(item.getItemId() == R.id.homeBottomMenuSearch)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFrameLayout,searchFragment).commit();
            setTitle("Search Activity");
        }

        else if (item.getItemId() == R.id.homeBottomMenuUpload)
        {
           getSupportFragmentManager().beginTransaction().replace(R.id.homeFrameLayout,uploadFragment).commit();
           setTitle("Upload activity");
        }

        else if (item.getItemId() == R.id.homeBottomMenuArtist)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFrameLayout,typesFragment).commit();
            setTitle("Types activity");
        }

        else if (item.getItemId() == R.id.homeBottomMenuFavorite)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFrameLayout,favoriteFragment).commit();
            setTitle("Favorite Activity");
        }
        return true;
    }
}