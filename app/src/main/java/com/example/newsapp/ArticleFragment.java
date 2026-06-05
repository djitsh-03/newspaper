package com.example.newsapp;

import static com.example.newsapp.MainActivity.ARG_POSITION;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class ArticleFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER

    private int currentPosition = -1;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null){
            currentPosition = savedInstanceState.getInt(ARG_POSITION);
        }

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.article_view, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        if (savedInstanceState != null){
            currentPosition = savedInstanceState.getInt(ARG_POSITION);
        }
        super.onViewCreated(view, savedInstanceState);
    }

    @Override
    public void onStart() {
        Bundle args = getArguments();
        if (args != null){
            assert getView() != null;
            updateArticleView(args.getInt(ARG_POSITION));
        }else  if (currentPosition != -1){
            updateArticleView(currentPosition);
        }
        super.onStart();
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        outState.putInt(ARG_POSITION, currentPosition);
        super.onSaveInstanceState(outState);
    }

    private void updateArticleView(int position){
        TextView article = requireActivity().findViewById(R.id.articleContent);
        article.setText(Newspaper.Articles[position]);
        currentPosition = position;
    }
}