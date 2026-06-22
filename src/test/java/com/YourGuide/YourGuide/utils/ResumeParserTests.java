package com.YourGuide.YourGuide.utils;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ResumeParserTests {

    @Test
    void testExtractExperienceYears() {
        assertEquals(5.0, ResumeParser.extractExperienceYears("I have 5 years of experience in Java."));
        assertEquals(10.0, ResumeParser.extractExperienceYears("Working as a lead developer for 10+ yrs."));
        assertEquals(0.0, ResumeParser.extractExperienceYears("Fresher with no experience."));
    }

    @Test
    void testExtractEducation() {
        assertEquals("PhD", ResumeParser.extractEducation("Completed my doctorate in CS."));
        assertEquals("Masters", ResumeParser.extractEducation("Holds a Masters degree."));
        assertEquals("Bachelors", ResumeParser.extractEducation("B.tech from college X."));
        assertEquals("Diploma", ResumeParser.extractEducation("Has a diploma in engineering."));
        assertEquals("Unknown", ResumeParser.extractEducation("High school graduate."));
    }

    @Test
    void testEducationScore() {
        assertEquals(1.0, ResumeParser.educationScore("PhD"));
        assertEquals(0.85, ResumeParser.educationScore("Masters"));
        assertEquals(0.70, ResumeParser.educationScore("Bachelors"));
        assertEquals(0.50, ResumeParser.educationScore("Diploma"));
        assertEquals(0.40, ResumeParser.educationScore("Unknown"));
    }
}
