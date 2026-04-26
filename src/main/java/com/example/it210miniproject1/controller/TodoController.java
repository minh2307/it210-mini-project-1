package com.example.it210miniproject1.controller;

import com.example.it210miniproject1.model.Todo;
import com.example.it210miniproject1.service.ITodoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
    @RequestMapping("/todos")
@RequiredArgsConstructor
public class TodoController {

    private final ITodoService todoService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("todos", todoService.findAll());
        model.addAttribute("todo", new Todo());
        return "todo";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("todo") Todo todo,
                       BindingResult result,
                       Model model,
                       RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            model.addAttribute("todos", todoService.findAll());
            return "todo";
        }

        todoService.save(todo);
        redirectAttributes.addFlashAttribute("message", "Lưu thành công!");
        return "redirect:/todos";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id,
                       Model model,
                       RedirectAttributes redirectAttributes) {

        Optional<Todo> optional = todoService.findById(id);

        if (optional.isEmpty()) {
            redirectAttributes.addFlashAttribute("message", "Không tìm thấy task!");
            return "redirect:/todos";
        }

        model.addAttribute("todo", optional.get());
        model.addAttribute("todos", todoService.findAll());

        return "todo";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id,
                         RedirectAttributes redirectAttributes) {

        if (!todoService.existsById(id)) {
            redirectAttributes.addFlashAttribute("message", "Task không tồn tại!");
            return "redirect:/todos";
        }

        todoService.deleteById(id);
        redirectAttributes.addFlashAttribute("message", "Xóa thành công!");
        return "redirect:/todos";
    }
}