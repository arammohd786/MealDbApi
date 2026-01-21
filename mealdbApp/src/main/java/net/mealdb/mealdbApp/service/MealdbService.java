package net.mealdb.mealdbApp.service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

@Service
public class MealdbService {

    private static final String API_URL =
            "https://www.themealdb.com/api/json/v1/1/search.php?s=Chicken";

    public JSONObject getMealWithLeastIngredients() {
        try {
            URL url = new URL(API_URL);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(con.getInputStream()));

            StringBuilder response = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                response.append(line);
            }
            br.close();

            JSONObject json = new JSONObject(response.toString());
            JSONArray meals = json.getJSONArray("meals");

            String mealName = "";
            int minIngredients = Integer.MAX_VALUE;

            for (int i = 0; i < meals.length(); i++) {
                JSONObject meal = meals.getJSONObject(i);
                int count = 0;

                for (int j = 1; j <= 20; j++) {
                    String ingredient = meal.optString("strIngredient" + j);
                    if (ingredient != null && !ingredient.trim().isEmpty()) {
                        count++;
                    }
                }

                if (count < minIngredients) {
                    minIngredients = count;
                    mealName = meal.getString("strMeal");
                }
            }

            JSONObject result = new JSONObject();
            result.put("mealName", mealName);
            result.put("ingredientCount", minIngredients);

            return result;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
