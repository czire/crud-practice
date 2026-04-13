package com.example.crudpractice.data.repositories;

import android.content.SharedPreferences;

import com.example.crudpractice.data.model.BaseModel;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class BaseRepo<T extends BaseModel> {
    private final String KEY_MODEL;
    private final String KEY_LATEST_ID;

    private final Gson gson;
    private final SharedPreferences prefs;
    private final Class<T> modelClass;

    private final List<T> cache;
    private int latestId;

    public BaseRepo(SharedPreferences prefs, Class<T> modelClass) {
        this.prefs = prefs;
        this.modelClass = modelClass;
        this.gson = new Gson();
        this.KEY_MODEL = modelClass.getSimpleName();
        this.KEY_LATEST_ID = KEY_MODEL + "_latest_id";
        this.cache = loadAll();
        this.latestId = prefs.getInt(KEY_LATEST_ID, 0);
    }

    public List<T> getAll() {
        return new ArrayList<>(cache);
    }

    public List<T> getAllWhere(Predicate<T> predicate) {
        List<T> result = new ArrayList<>();
        for (T model : cache) {
            if (predicate.test(model)) {
                result.add(model);
            }
        }

        return result;
    }

    public T getItemWhere(Predicate<T> predicate) {
        for (T model : cache) {
            if (predicate.test(model)) {
                return model;
            }
        }

        return null;
    }

    public void add(T model) {
        model.setId(++latestId);
        cache.add(model);
        persist();
    }

    public void update(T updated) {
        for (int i = 0; i < cache.size(); i++) {
            T model = cache.get(i);
            if (model.getId() == updated.getId()) {
                cache.set(i, updated);
                persist();
                return;
            }
        }
    }

    public void delete(int id) {
        cache.removeIf(t -> t.getId() == id);
        persist();
    }

    public void deleteWhere(Predicate<T> predicate) {
        cache.removeIf(predicate);
        persist();
    }


    private List<T> loadAll() {
        String json = prefs.getString(KEY_MODEL, "[]");
        Type type = TypeToken.getParameterized(List.class, modelClass).getType();
        List<T> data = gson.fromJson(json, type);
        return data != null ? data : new ArrayList<>();
    }

    private void persist() {
        String json = gson.toJson(cache);
        prefs.edit()
                .putString(KEY_MODEL, json)
                .putInt(KEY_LATEST_ID, latestId)
                .apply();
    }

    public void clear() {
        String json = gson.toJson(cache);
        prefs.edit()
                .remove(KEY_MODEL)
                .remove(KEY_LATEST_ID)
                .apply();
    }
}
