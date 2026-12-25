package com.kindred_backend.dto;

import com.kindred_backend.entity.User;
import java.util.Set;

public record UserResponse(
        Long id,
        String name,
        Integer age,
        String city,
        String country,
        String region,
        String timezone,
        String connectionGoal,
        String bio,
        Set<String> interests,
        String nativeLanguage,
        String learningLanguage,
        Integer compatibilityScore
) {
    public static UserResponse from(User user, Integer compatibilityScore) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getAge(),
                user.getCity(),
                user.getCountry(),
                user.getRegion(),
                user.getTimezone(),
                user.getConnectionGoal(),
                user.getBio(),
                user.getInterests(),
                user.getNativeLanguage(),
                user.getLearningLanguage(),
                compatibilityScore
        );
    }
}