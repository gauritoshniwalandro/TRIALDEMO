package com.example.art_gallery.AdapterClass;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.art_gallery.R;
import com.example.art_gallery.pojo.AllArtistsPojoClass;

import java.util.List;

public class GetAllTypesAdapterClass extends BaseAdapter {

    List<AllArtistsPojoClass> allArtistsPojoClasses;
    Activity activity;

    public GetAllTypesAdapterClass(List<AllArtistsPojoClass> allArtistsPojoClasses, Activity activity) {
        this.allArtistsPojoClasses = allArtistsPojoClasses;
        this.activity = activity;
    }

    @Override
    public int getCount() {
        return allArtistsPojoClasses.size();
    }

    @Override
    public Object getItem(int position) {
        return allArtistsPojoClasses.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View view, ViewGroup parent) {

        final ViewHolder holder;
        LayoutInflater inflater = (LayoutInflater) activity.getSystemService(Activity.LAYOUT_INFLATER_SERVICE);

        if(view == null)
        {
            holder = new ViewHolder();
            view = inflater.inflate(R.layout.artistslist,null);

            holder.ivArtistImage = view.findViewById(R.id.ivArtistsListArtistImage);
            holder.tvArtistName = view.findViewById(R.id.tvArtistsListArtistName);
            holder.tvArtistCountry = view.findViewById(R.id.tvArtistsListArtistCountry);
            holder.tvArtistYearsActive = view.findViewById(R.id.tvArtistsListArtistYearsActive);
            holder.tvArtistFamousWork = view.findViewById(R.id.tvArtistsListArtistFamousWork);

            view.setTag(holder);
        }
        else
        {
            holder =  (ViewHolder) view.getTag();
        }

        final AllArtistsPojoClass obj = allArtistsPojoClasses.get(position);

        holder.tvArtistName.setText(obj.getName());
        holder.tvArtistCountry.setText(obj.getCountry());
        holder.tvArtistYearsActive.setText(obj.getYearsactive());
        holder.tvArtistFamousWork.setText(obj.getFamouswork());

        return view;
    }

    class ViewHolder
    {
        ImageView ivArtistImage;
        TextView tvArtistName, tvArtistCountry, tvArtistYearsActive, tvArtistFamousWork;


    }
}
