package com.stock.pignon;


import android.os.Environment;
import android.util.Log;

import com.google.gson.Gson;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class Stats {
    private int totalWeight = 0;
    private static final String TAG = "WeigthStats"; // For readable logs
    private static final String EXTERNAL_DIR = Config.EXTERNAL_DIR_NAME;
    private static final String STOCK_FILE = Config.OUTPUT_JSON_NAME;
    private static List<Category> cachedCategories = new ArrayList<>();
    private static List<Item> cachedGlobals = new ArrayList<>();

    private static List<StockItem> cachedStock = new ArrayList<>();
    private List<Item> CachedGlobals;
    private List<Category> CachedCategory;


    public  Stats(List<Item> getCachedGlobals, List<Category> CachedCategory)
    {
    this.CachedGlobals=getCachedGlobals;
    this.CachedCategory=CachedCategory;
    }

    private static class StockItem {
        String date;
        String name;
        int qty;
    }


    public void AddWeight(int weight)
    {
        this.totalWeight+=weight;
    }

    public void AddWeight(String ObjectName,int Quantity)
    {

    }
    public void AddAllWeightFromJson()
    {
        File dir = new File(Environment.getExternalStorageDirectory(), EXTERNAL_DIR);
        File jsonFile = new File(dir, STOCK_FILE);

        if (!jsonFile.exists()) {
            Log.e(TAG, "File doesn't exist : " + jsonFile.getAbsolutePath());
            return;
        }

        try (FileInputStream fis = new FileInputStream(jsonFile);
             InputStreamReader reader = new InputStreamReader(fis, "UTF-8")) {

            // From json to java object
            Gson gson = new Gson();
            Stats.StockItem[] wrapper = gson.fromJson(reader, StockItem[].class);
            // Internal class needed for Gson
            if (wrapper != null)
            {
                for(int i=0; i< wrapper.length;i++)
                {
                    cachedStock.add(wrapper[i]);
                }
            }


    } catch (java.io.FileNotFoundException e) {
        Log.e(TAG, "Can't find file", e);
    } catch (java.io.IOException e) {
        Log.e(TAG, "Read error (I/O)", e);
    } catch (Exception e) {
        Log.e(TAG, "Parsing JSON error", e);
    }
    boolean itemFound;
    for (StockItem item : cachedStock)
    {
        Log.e(TAG, "name : " + item.name + " " +item.qty);
        itemFound= false;
        for (Item it :  CachedGlobals )
        {
            if (Objects.equals(item.name, it.getName()))
            {
                Log.e(TAG, "Item found : " + it.getName() );
                Log.e(TAG, "Item weight :" + it.getWeight());
                this.totalWeight+=it.getWeight()*item.qty;
                itemFound=true;
                break;
            }
        }
        for(Category cat :CachedCategory)
        {
            for(Item it : cat.getItems())
            {
                if (Objects.equals(item.name, it.getName()))
                {
                    Log.e(TAG, "Item found : " + it.getName() );
                    Log.e(TAG, "Item weight :" + it.getWeight());
                    this.totalWeight+=it.getWeight()*item.qty;
                    itemFound=true;
                    break;
                }
            }
        }
        if (!itemFound)
        {
            Log.e(TAG, "Item not found !!");
            itemFound=false;
        }
        Log.e(TAG, "Total Weight : "+this.totalWeight);

    }













             // on récupère le nom de la picèe
             // on cherche le poids dans la pièce.json associé.


    }

}



