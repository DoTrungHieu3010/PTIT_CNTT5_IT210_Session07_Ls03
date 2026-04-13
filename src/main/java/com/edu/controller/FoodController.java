package com.edu.controller;

import com.edu.model.Food;
import com.edu.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/food")
public class FoodController {
    @Autowired
    private FoodService foodService;

    @ModelAttribute("categories")
    public List<String> categories() {
        return Arrays.asList("Khai vị", "Món chính", "Đồ uống");
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("food", new Food());
        return "food-add";
    }

    @PostMapping("/add")
    public String addFood(
            @RequestParam("name") String name,
            @RequestParam("price") double price,
            @RequestParam("category") String category,
            @RequestParam("image") MultipartFile file,
            Model model
    ) {

        if (file.isEmpty()) {
            model.addAttribute("error", "Vui lòng chọn ảnh");
            return "food-add";
        }

        String fileName = file.getOriginalFilename();
        if (fileName == null ||
                !(fileName.endsWith(".jpg") ||
                        fileName.endsWith(".png") ||
                        fileName.endsWith(".jpeg"))) {

            model.addAttribute("error", "Chỉ chọn file ảnh");
            return "food-add";
        }

        if (price < 0) {
            model.addAttribute("error", "Giá phải lớn hơn 0");
            return "food-add";
        }

        try {
            String uploadDir = "C:/RikkeiFood_Temp/";
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            File dest = new File(uploadDir + fileName);
            file.transferTo(dest);

            Food food = new Food(name, price, category, dest.getAbsolutePath());

            foodService.add(food);

            System.out.println("Đã thêm món: " + food.getName());
            System.out.println("Tổng số món: " + foodService.getAll().size());

        } catch (IOException e) {
            e.printStackTrace();
        }

        return "redirect:/food/add";
    }
}
