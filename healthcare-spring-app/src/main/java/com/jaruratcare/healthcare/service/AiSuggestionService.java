package com.jaruratcare.healthcare.service;

import org.springframework.stereotype.Service;

@Service
public class AiSuggestionService {
    public String generateSuggestion(String role, String category, String urgency, String message) {
        String text = (message == null ? "" : message.toLowerCase());
        String userRole = role == null ? "" : role.toLowerCase();
        String supportCategory = category == null ? "" : category.toLowerCase();
        String priority = urgency == null ? "" : urgency.toLowerCase();

        if (priority.contains("emergency") || text.contains("emergency") || text.contains("critical") || text.contains("urgent")) {
            return "AI Priority: HIGH. Trigger immediate callback, notify emergency support volunteers, and mark this case for fastest NGO response.";
        }
        if (supportCategory.contains("cancer") || text.contains("cancer") || text.contains("chemo") || text.contains("chemotherapy")) {
            return "AI Routing: Cancer Care Support. Connect with a care mentor, share appointment guidance, nutrition resources, and emotional support.";
        }
        if (supportCategory.contains("blood") || text.contains("blood") || text.contains("donor") || text.contains("donation")) {
            return "AI Routing: Blood Support. Notify nearby donor volunteers, collect blood group details, and prioritize hospital coordination.";
        }
        if (supportCategory.contains("medicine") || text.contains("medicine") || text.contains("medicines") || text.contains("tablet")) {
            return "AI Routing: Medicine Help. Send this to the medicine assistance team for availability check and patient guidance.";
        }
        if (supportCategory.contains("appointment") || text.contains("appointment") || text.contains("doctor") || text.contains("hospital")) {
            return "AI Routing: Appointment Guidance. Assign this request to a coordinator for hospital, doctor, and follow-up appointment support.";
        }
        if (userRole.contains("volunteer") || supportCategory.contains("volunteer")) {
            return "AI Routing: Volunteer Onboarding. Add this person to the volunteer list and share healthcare support tasks and awareness activities.";
        }
        return "AI Routing: General Healthcare Support. Store request, send auto-response, and assign to a support coordinator for follow-up.";
    }
}
