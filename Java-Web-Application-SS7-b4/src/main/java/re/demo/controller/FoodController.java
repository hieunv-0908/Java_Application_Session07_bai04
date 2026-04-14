package re.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import re.demo.model.Food;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/food")
public class FoodController {

    private static final String UPLOAD_DIR = "C:/RikkeiFood_Temp/";

    private List<Food> foodList = new ArrayList<>();
    private int currentId = 1;

    @GetMapping("")
    public String home() {
        return "home";
    }

    @PostMapping("/add")
    public String addFood(
            @RequestParam("name") String name,
            @RequestParam("description") String description,
            @RequestParam("image") MultipartFile file,
            RedirectAttributes redirectAttributes
    ) {

        try {
            if (file.isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "File không được để trống");
                return "redirect:/food";
            }

            String originalFileName = file.getOriginalFilename();

            String newFileName = UUID.randomUUID().toString() + "_" + originalFileName;

            File dir = new File(UPLOAD_DIR);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            File destination = new File(UPLOAD_DIR + newFileName);

            file.transferTo(destination);

            Food food = new Food();
            food.setId(currentId++);
            food.setName(name);
            food.setDescription(description);
            food.setImagePath(destination.getAbsolutePath());

            foodList.add(food);

            redirectAttributes.addFlashAttribute("success", "Thêm món ăn thành công!");
            redirectAttributes.addAttribute("id", food.getId());

            return "redirect:/food/detail";

        } catch (Exception e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "Upload thất bại!");
            return "redirect:/food";
        }
    }

    @GetMapping("/detail")
    public String detail(@RequestParam("id") int id, Model model) {

        for (Food f : foodList) {
            if (f.getId() == id) {
                model.addAttribute("food", f);
                return "food-detail";
            }
        }

        return "redirect:/food";
    }
}