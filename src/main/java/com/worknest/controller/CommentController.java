

package com.worknest.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;

import com.worknest.model.User;
import com.worknest.model.Task;
import com.worknest.model.Comment;
import com.worknest.dao.TaskDAO;
import com.worknest.service.CommentService;

@Controller
public class CommentController {

    private final TaskDAO taskDAO;
    private final CommentService commentService;

    // Constructor injection (Spring Boot will auto-inject the beans)
    public CommentController(TaskDAO taskDAO, CommentService commentService) {
        this.taskDAO = taskDAO;
        this.commentService = commentService;
    }

    @PostMapping("/comments/add")
    public String add(@RequestParam("taskId") Long taskId, 
                      @RequestParam("text") String text, 
                      HttpSession session, 
                      RedirectAttributes ra) {

        User current = (User) session.getAttribute("loggedInUser");
        if (current == null) {
            ra.addFlashAttribute("error", "Please login.");
            return "redirect:/user/login";
        }

        Task t = taskDAO.findById(taskId);
        if (t == null) {
            ra.addFlashAttribute("error", "Task not found.");
            return "redirect:/";
        }

        Comment c = new Comment();
        c.setTask(t);
        c.setAuthor(current);
        c.setText(text);
        commentService.add(c);

        return "redirect:/tasks/view/" + taskId;
    }
}

