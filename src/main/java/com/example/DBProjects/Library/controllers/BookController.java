package com.example.DBProjects.Library.controllers;

import com.example.DBProjects.Library.entities.Book;
import com.example.DBProjects.Library.services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.io.Serializable;

@Controller
@RequestMapping("/books")
public class BookController implements Serializable {

    @Autowired
    private BookService service;

    @GetMapping
    public String findAll(ModelMap model){
        model.addAttribute("books", service.findAll());
        model.addAttribute("totalBooks", service.count());
        return "books/list";
    }

    @GetMapping("{id}")
    public String findById(@PathVariable Long id, ModelMap model){
        model.addAttribute("book", service.findById(id));
        return "books/details";
    }

    @GetMapping("{id}/delete")
    public String Confirmation(@PathVariable Long id, ModelMap model){
        model.addAttribute("book", service.findById(id));
        return "books/confirm-delete";
    }

    @PostMapping("{id}/delete")
    public String delete(@PathVariable Long id){
        service.delete(id);
        return "redirect:/books";
    }
}
