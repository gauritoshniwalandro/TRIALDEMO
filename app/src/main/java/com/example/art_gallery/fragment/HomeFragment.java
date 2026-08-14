package com.example.art_gallery.fragment;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.AnimationTypes;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.interfaces.ItemClickListener;
import com.denzcoskun.imageslider.models.SlideModel;
import com.example.art_gallery.ContactUsActivity;
import com.example.art_gallery.MoreActivity;
import com.example.art_gallery.R;
import com.example.art_gallery.textclick.ImageOneActivity;
import com.example.art_gallery.textclick.ImageThreeActivity;
import com.example.art_gallery.textclick.ImageTwoActivity;

import java.util.ArrayList;

public class HomeFragment extends Fragment {

    Button btnMore;

    ImageSlider imageSlider;

    TextView tvImageOneMoreInfo,tvImageTwoMoreInfo,tvImageThreeMoreInfo;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        btnMore = view.findViewById(R.id.btnMore);
        tvImageOneMoreInfo = view.findViewById(R.id.tvimageonemoreinfo);
        tvImageTwoMoreInfo = view.findViewById(R.id.tvimagetwomoreinfo);
        tvImageThreeMoreInfo = view.findViewById(R.id.tvimagethreemoreinfo);
        imageSlider = view.findViewById(R.id.isHomeImageSlider);

        ArrayList<SlideModel> slideModelArrayList = new ArrayList<>();
        slideModelArrayList.add(new SlideModel(R.drawable.homeimageeight, ScaleTypes.CENTER_CROP));
        slideModelArrayList.add(new SlideModel(R.drawable.homeimagefive, ScaleTypes.CENTER_CROP));
        slideModelArrayList.add(new SlideModel(R.drawable.homeimagefour, ScaleTypes.CENTER_CROP));
        slideModelArrayList.add(new SlideModel(R.drawable.homeimagenine, ScaleTypes.CENTER_CROP));
        slideModelArrayList.add(new SlideModel(R.drawable.homeimageroyaltyfree, ScaleTypes.CENTER_CROP));

        imageSlider.setImageList(slideModelArrayList);
        imageSlider.setSlideAnimation(AnimationTypes.ZOOM_OUT);

        imageSlider.setItemClickListener(new ItemClickListener() {
            @Override
            public void onItemSelected(int i) {
                Intent intent = new Intent(getActivity(), ContactUsActivity.class);
                startActivity(intent);
            }

            @Override
            public void doubleClick(int i) {

            }
        });


        btnMore.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(getActivity(), MoreActivity.class);
                startActivity(i);
            }
        });

        tvImageOneMoreInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(getActivity(), ImageOneActivity.class);
                startActivity(i);
            }
        });

        tvImageTwoMoreInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(getActivity(), ImageTwoActivity.class);
                startActivity(i);
            }
        });

        tvImageThreeMoreInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(getActivity(), ImageThreeActivity.class);
                startActivity(i);
            }
        });

        Toast.makeText(getActivity(),"Home Fragment Open",Toast.LENGTH_SHORT).show();

        return view;
    }
}