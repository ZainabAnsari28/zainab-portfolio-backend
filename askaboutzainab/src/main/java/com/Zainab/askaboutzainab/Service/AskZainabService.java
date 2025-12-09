package com.Zainab.askaboutzainab.Service;

import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class AskZainabService {

    private final Map<String, String> faqMap = Map.of(
            "skills", "Zainab combines strong backend development skills in Java, Spring Boot, and MySQL with modern frontend capabilities using Angular, Angular Material, and Bootstrap to deliver seamless web applications.",
            "experience", "Zainab has 2+ years of professional experience as a Senior Analyst at Capgemini.",
            "education", "Zainab holds a Bachelor's degree in Computer Science, equipping her with a solid foundation in software engineering.",
            "projects", "Zainab has worked on a mix of personal and professional projects. Her personal portfolio includes FashionVibe, a full-stack e-commerce application, and her own portfolio website. Professionally, she has contributed to enterprise-level applications like Anael and Spill Wizard during her time at Capgemini.",
            "services", "Zainab offers end-to-end full-stack development, intuitive UI/UX design, and strategic freelance consulting tailored to client needs."
    );

    public String getAnswer(String query) {
        String lowerQuery = query.toLowerCase();
        for (String key : faqMap.keySet()) {
            if (lowerQuery.contains(key)) {
                return faqMap.get(key);
            }
        }
        return "That's a great question! Feel free to ask me about Zainab's skills, experience, education, projects, or services — or how to get in touch with her. I'm here to help you learn more about her professional background.";
    }
}
