package com.barik.jobapp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.barik.jobapp.model.JobPost;
import com.barik.jobapp.service.JobService;



@Controller
public class JobController {

    @Autowired
    private JobService service; 

    @GetMapping({"/", "home"})
    public String home() {
        return "home"; // This will resolve to /views/home.jsp
    }

    @GetMapping("/addjob")
    public String addJob() {
        return "addjob"; // This will resolve to /views/addJob.jsp
    }

    @PostMapping("handleForm")
    public String handleForm(JobPost jobPost) {
        service.addJob(jobPost);
        return "success";

    }

    @GetMapping("/viewalljobs")
    public String viewJobs(Model model) {
        List<JobPost> jobs = service.getAllJobs();
        model.addAttribute("jobPosts", jobs);
        return "viewalljobs"; // This will resolve to /views/viewJobs.jsp
    }
}