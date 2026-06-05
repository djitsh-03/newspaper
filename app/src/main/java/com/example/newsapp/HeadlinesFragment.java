package com.example.newsapp;


import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.ListFragment;

import android.text.Layout;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import java.util.Objects;
import static com.example.newsapp.MainActivity.TAG;

public class HeadlinesFragment extends ListFragment {

    public interface OnHeadLineSelected{
        void onArticleSelected(int position);
    }

    private OnHeadLineSelected callBack;

    public HeadlinesFragment() {
        // Required empty public constructor
    }


    @Override
    public void onAttach(@NonNull Context context) {
        try{
            callBack = (OnHeadLineSelected) context;
        }catch (ClassCastException e){
            Log.e(TAG, Objects.requireNonNull(e.getMessage()));
        }

        super.onAttach(context);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        int layout = android.R.layout.simple_list_item_activated_1;

        setListAdapter(new ArrayAdapter<String>(requireActivity(), layout, Newspaper.Headlines));
        super.onCreate(savedInstanceState);

    }

    @Override
    public void onListItemClick(@NonNull ListView l, @NonNull View v, int position, long id) {

        callBack.onArticleSelected(position);

        getListView().setItemChecked(position, true);
    }
}