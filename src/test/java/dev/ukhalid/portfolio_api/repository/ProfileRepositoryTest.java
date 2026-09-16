package dev.ukhalid.portfolio_api.repository;

import dev.ukhalid.portfolio_api.model.Profile;
import dev.ukhalid.portfolio_api.model.enums.ProfileStatus;
import dev.ukhalid.portfolio_api.repository.ProfileRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class ProfileRepositoryTest {

    @Autowired
    private ProfileRepository profileRepository;

    Profile seedProfile() {
        Profile profile = new Profile();

        profile.setId(1);
        profile.setName("Usman Khalid");
        profile.setRole("Software Engineer");
        profile.setLocation("Birmingham, United Kingdom");
        profile.setStatus(ProfileStatus.OPEN_TO_WORK);
        profile.setEmail("usman@example.com");
        profile.setProfileUrl("https://ukhalid.dev");
        profile.setGithubUrl("https://github.com/ukhalid");
        profile.setLinkedinUrl("https://linkedin.com/in/ukhalid");
        profile.setCvUrl("/uploads/cv.pdf");

        return profileRepository.save(profile);
    }

    @Test
    void shouldReturnEmptyWhenProfileDoesNotExist() {
        // Arrange
        int nonExistentId = 999;

        // Act
        Optional<Profile> retrievedProfile =
                this.profileRepository.findById(nonExistentId);

        // Assert
        assertTrue(retrievedProfile.isEmpty());
    }

    @Test
    void shouldRetrieveProfile() {
        //Arrange
        Profile profile = this.seedProfile();

        //Act
        Optional<Profile> retrievedProfileOptional = this.profileRepository.findById(profile.getId());

        //Assert
        assertTrue(retrievedProfileOptional.isPresent());

        Profile retrievedProfile = retrievedProfileOptional.get();

        assertEquals(profile.getId(), retrievedProfile.getId());
        assertEquals(profile.getName(), retrievedProfile.getName());
        assertEquals(profile.getRole(), retrievedProfile.getRole());
        assertEquals(profile.getLocation(), retrievedProfile.getLocation());
        assertEquals(profile.getStatus(), retrievedProfile.getStatus());
        assertEquals(profile.getEmail(), retrievedProfile.getEmail());
        assertEquals(profile.getProfileUrl(), retrievedProfile.getProfileUrl());
        assertEquals(profile.getGithubUrl(), retrievedProfile.getGithubUrl());
        assertEquals(profile.getLinkedinUrl(), retrievedProfile.getLinkedinUrl());
        assertEquals(profile.getCvUrl(), retrievedProfile.getCvUrl());
    }

    @Test
    void shouldUpdateProfile() {
        //Arrange
        Profile profile = this.seedProfile();

        //Act
        profile.setName("Test Value");
        this.profileRepository.save(profile);

        Optional<Profile> retrievedProfileOptional = this.profileRepository.findById(profile.getId());

        //Assert
        assertTrue(retrievedProfileOptional.isPresent());
        Profile retrievedProfile = retrievedProfileOptional.get();

        assertEquals("Test Value", retrievedProfile.getName());
    }
}
