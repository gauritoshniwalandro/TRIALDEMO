package com.example.art_gallery.fragment;

import android.net.Uri;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.MediaController;
import android.widget.Toast;
import android.widget.VideoView;

import com.example.art_gallery.R;

public class UploadFragment extends Fragment {

    VideoView videoView;
    ListView listView;

    String[] videoNames = {
            "Video One",
            "Video Two",
            "Video Three",
            "Video Four"
    };

    int[] videoFiles ={
            R.raw.videoone,
            R.raw.videotwo,
            R.raw.videothree,
            R.raw.videofour
    };

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_upload, container, false);

        videoView = view.findViewById(R.id.vvUploadVideo);
        listView = view.findViewById(R.id.lvUploadVideoList);

//        String videoPath = "android.resource://"+ getActivity().getPackageName()+"/raw/videoone";
//
//        videoView.setVideoPath(videoPath);
//        videoView.start();

        MediaController mediaController = new MediaController(getActivity());
        videoView.setMediaController(mediaController);
        mediaController.setAnchorView(videoView);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(getActivity(), android.R.layout.simple_list_item_1, videoNames);
        listView.setAdapter(adapter);

        playVideo(0);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                playVideo(position);
                Toast.makeText(getActivity(), "playing : " + videoNames[position], Toast.LENGTH_SHORT).show();
            }
        });


        Toast.makeText(getActivity(),"Upload Fragment Open",Toast.LENGTH_SHORT).show();

        return view;

    }

    private void playVideo(int position)
    {
       String videoPath = "android.resource://"+ getActivity().getPackageName() + "/"+videoFiles[position];
       videoView.setVideoURI(Uri.parse(videoPath));
       videoView.requestFocus();
       videoView.start();
    }
}