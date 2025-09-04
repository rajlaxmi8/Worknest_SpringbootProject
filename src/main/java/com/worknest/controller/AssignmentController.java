package com.worknest.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;

import java.util.ArrayList;
import java.util.List;

import com.worknest.dao.TaskDAO;
import com.worknest.dao.UserDAO;
import com.worknest.model.Task;
import com.worknest.model.User;
import com.worknest.service.TaskAssigneeService;

@Controller
public class AssignmentController {
    @org.springframework.beans.factory.annotation.Autowired
    private TaskDAO taskDAO;
    @org.springframework.beans.factory.annotation.Autowired
    private UserDAO userDAO;
    private final TaskAssigneeService assigneeService = new TaskAssigneeService();

    @PostMapping("/tasks/{id}/assignees")
    public String setAssignees(@PathVariable("id") Long id,
                               @RequestParam(value="assigneeIds", required=false) List<Long> assigneeIds,
                               HttpSession session,
                               RedirectAttributes ra) {
        User current = (User) session.getAttribute("loggedInUser");
        if (current == null) {
            ra.addFlashAttribute("error", "Please login.");
            return "redirect:/user/login";
        }
        Task t = taskDAO.findById(id);
        if (t == null) {
            ra.addFlashAttribute("error", "Task not found.");
            return "redirect:/";
        }
        if ("COMPLETED".equalsIgnoreCase(t.getStatus())) {
            ra.addFlashAttribute("error", "Task is completed and cannot be reassigned.");
            return "redirect:/tasks/view/" + id;
        }
        if (assigneeIds == null) assigneeIds = new ArrayList<>();
        assigneeService.setAssignees(t, assigneeIds);
        ra.addFlashAttribute("success", "Assignees updated.");
        return "redirect:/tasks/view/" + id;
    }

    @PostMapping("/tasks/{id}/delegate")
    public String delegateAssignment(@PathVariable("id") Long id,
                                     @RequestParam("targetUserId") Long targetUserId,
                                     @RequestParam(value="mode", required=false, defaultValue="add") String mode,
                                     HttpSession session,
                                     RedirectAttributes ra) {
        User current = (User) session.getAttribute("loggedInUser");
        if (current == null) {
            ra.addFlashAttribute("error", "Please login.");
            return "redirect:/user/login";
        }
        Task t = taskDAO.findById(id);
        if (t == null) {
            ra.addFlashAttribute("error", "Task not found.");
            return "redirect:/";
        }
        if ("COMPLETED".equalsIgnoreCase(t.getStatus())) {
            ra.addFlashAttribute("error", "Task is completed and cannot be modified.");
            return "redirect:/tasks/view/" + id;
        }
        boolean isAssignee = false;
        java.util.List<User> assignees = assigneeService.getAssignees(t);
        for (User u : assignees) {
            if (u.getUserId().equals(current.getUserId())) { isAssignee = true; break; }
        }
        if (!isAssignee && !"ADMIN".equalsIgnoreCase(current.getRole())) {
            ra.addFlashAttribute("error", "Only assignees or admin can delegate.");
            return "redirect:/tasks/view/" + id;
        }
        if ("transfer".equalsIgnoreCase(mode)) {
            java.util.List<Long> newIds = new java.util.ArrayList<>();
            for (User u : assignees) {
                if (!u.getUserId().equals(current.getUserId())) newIds.add(u.getUserId());
            }
            if (!newIds.contains(targetUserId)) newIds.add(targetUserId);
            assigneeService.setAssignees(t, newIds);
            ra.addFlashAttribute("success", "Assignment transferred.");
        } else {
            java.util.List<Long> newIds = new java.util.ArrayList<>();
            for (User u : assignees) newIds.add(u.getUserId());
            if (!newIds.contains(targetUserId)) newIds.add(targetUserId);
            assigneeService.setAssignees(t, newIds);
            ra.addFlashAttribute("success", "User added to assignees.");
        }
        return "redirect:/tasks/view/" + id;
    }

}