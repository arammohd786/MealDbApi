package net.mealdb.mealdbApp.conroller;

import net.mealdb.mealdbApp.service.MealdbService;
import org.json.JSONObject;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MealDbController {

    private final MealdbService mealdbService;

    public MealDbController(MealdbService mealdbService) {
        this.mealdbService = mealdbService;
    }

    @GetMapping("/meal/least-ingredients")
    public String getMealWithLeastIngredients() {
        JSONObject result = mealdbService.getMealWithLeastIngredients();
        return result.toString();
    }
}
