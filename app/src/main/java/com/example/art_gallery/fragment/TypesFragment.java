package com.example.art_gallery.fragment;

import android.app.ProgressDialog;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.art_gallery.AdapterClass.GetAllTypesAdapterClass;
import com.example.art_gallery.R;
import com.example.art_gallery.common.Urls;
import com.example.art_gallery.pojo.AllArtistsPojoClass;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import cz.msebera.android.httpclient.Header;

public class TypesFragment extends Fragment {

    ListView lvAllArtists;
    TextView tvNoArtistsAvailable;
    List<AllArtistsPojoClass> allArtistsPojoClasses;
    GetAllTypesAdapterClass getAllTypesAdapterClass;
    ProgressDialog progressDialog;
    SearchView svArtistSearch;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_types, container, false);

        progressDialog = new ProgressDialog(getActivity());
        progressDialog.setTitle("Famous Artists");
        progressDialog.setMessage("Please Wait");
        progressDialog.setCanceledOnTouchOutside(false);
        progressDialog.show();

        lvAllArtists = view.findViewById(R.id.lvAllArtistsList);
        tvNoArtistsAvailable = view.findViewById(R.id.tvAllArtistsNoArtistsFound);
        allArtistsPojoClasses = new ArrayList<>();
        allArtists();

        svArtistSearch = view.findViewById(R.id.svArtistsFragmentSearchArtist);

        svArtistSearch.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextChange(String query) {
                searchArtists(query);
                return false;
            }

            @Override
            public boolean onQueryTextSubmit(String query) {
                searchArtists(query);
                return false;
            }
        });

        return view;
    }

    private void searchArtists(String query) {

        List<AllArtistsPojoClass> tempSearchArtist = new ArrayList<>();
        tempSearchArtist.clear();

        for(AllArtistsPojoClass obj:allArtistsPojoClasses)
        {
            if(obj.getName().toUpperCase().contains(query.toUpperCase()))
            {
                tempSearchArtist.add(obj);
            }

            getAllTypesAdapterClass = new GetAllTypesAdapterClass(tempSearchArtist,getActivity());
            lvAllArtists.setAdapter(getAllTypesAdapterClass);
        }
    }

    private void allArtists() {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        client.post(Urls.getAllArtists,params,new JsonHttpResponseHandler(){
            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                super.onSuccess(statusCode, headers, response);

                try {
                    progressDialog.dismiss();
                    JSONArray jsonArray = response.getJSONArray("getCourse");

                    for(int i=0;i<jsonArray.length();i++)
                    {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);

                        String strId = jsonObject.getString("id");
                        String strImage = jsonObject.getString("image");
                        String strName = jsonObject.getString("name");
                        String strCountry = jsonObject.getString("country");
                        String strYearsActive = jsonObject.getString("yearsactive");
                        String strFamousArtwork = jsonObject.getString("famousartwork");

                        allArtistsPojoClasses.add(new AllArtistsPojoClass(strId,strImage,strName,strCountry,strYearsActive,strFamousArtwork));
                    }

                    getAllTypesAdapterClass = new GetAllTypesAdapterClass(allArtistsPojoClasses,getActivity());
                    lvAllArtists.setAdapter(getAllTypesAdapterClass);

                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }

            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                super.onFailure(statusCode, headers, throwable, errorResponse);
                Toast.makeText(getActivity(), "Server Error", Toast.LENGTH_SHORT).show();
                progressDialog.dismiss();
            }
        });
    }
}